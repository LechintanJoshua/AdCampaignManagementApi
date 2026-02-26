package AdCampaignManagementApi.service;

import AdCampaignManagementApi.exceptions.AdvertiserIdNotFoundException;
import AdCampaignManagementApi.exceptions.AppUserIdNotFoundException;
import AdCampaignManagementApi.exceptions.CampaignIdNotFoundException;
import AdCampaignManagementApi.model.Advertiser;
import AdCampaignManagementApi.model.AppUser;
import AdCampaignManagementApi.model.Campaign;
import AdCampaignManagementApi.repository.AdvertiserRepository;
import AdCampaignManagementApi.repository.AppUserRepository;
import AdCampaignManagementApi.repository.CampaignRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Clasa Service responsabila de logica pentru entitatea Campaign
 */
@Service
public class    CampaignService {
    @Autowired
    private AdvertiserRepository advertiserRepository;

    @Autowired
    private CampaignRepository campaignRepository;

    @Autowired
    private AppUserRepository appUserRepository;

    /**
     * Metoda pentru gasirea tuturor campaniilor
     * @return
     */
    public List<Campaign> getAllCampaigns () {
        return campaignRepository.findAll();
    }

    /**
     * Metoda pentru gasirea unei campanii in functie de id-ul ei
     * @param id Id-ul pentur care va fi cautata campania
     * @return Campania corespunzatoare
     * @throws CampaignIdNotFoundException Exceptie daca id-ul nu exsita
     */
    public Campaign getCampaign (long id)
        throws CampaignIdNotFoundException {
        return campaignRepository.findById(id)
                .orElseThrow(() -> new CampaignIdNotFoundException("Campania cu id-ul: " + id + " nu exista"));
    }

    /**
     * Metoda pentru crearea unei campanii
     * @param advertiserId Id-ul advertiser-ului care detine campania
     * @param campaign Campania care va fi adaugata
     * @return Campania creata
     * @throws AdvertiserIdNotFoundException Exceptie daca id-ul nu exista
     */
    public Campaign createCampaign (Long advertiserId, Campaign campaign)
        throws AdvertiserIdNotFoundException {
        Advertiser ad = advertiserRepository.findById(advertiserId)
                .orElseThrow(() -> new AdvertiserIdNotFoundException("Nu exita agentul-ul cu id-ul: " + advertiserId));

        campaign.setAdvertiser(ad);

        return campaignRepository.save(campaign);
    }

    /**
     * Metoda pentru gasirea campaniilor detinute de un anumit Advertiser
     * @param advertisedId Id-ul advertiser-ului care detine campaniilor
     * @return Lista de campanii detinute
     * @throws AdvertiserIdNotFoundException Exceptie daca id-ul nu exista
     */
    public List<Campaign> getCampaignsByAdvertiser (Long advertisedId)
        throws  AdvertiserIdNotFoundException {

        if (!advertiserRepository.existsById(advertisedId)) {
            throw new AdvertiserIdNotFoundException("Clientul cu id-ul: " + advertisedId + " nu exista");
        }

        return campaignRepository.findByAdvertiserId(advertisedId);
    }

    /**
     * Metoda pentru updatarea campaniei
     * @param campaignId Id-ul campaniei care va fi updatata
     * @param campaign Campania noua
     * @return Noua campanie
     * @throws CampaignIdNotFoundException Exceptie daca id-ul campaniei nu exista
     */
    public Campaign updateCampaign (Long campaignId, Campaign campaign)
        throws CampaignIdNotFoundException {
        Campaign c = campaignRepository.findById(campaignId)
                .orElseThrow(() -> new CampaignIdNotFoundException("Campania cu id-ul: " + campaignId + " nu exista"));

        c.setName(campaign.getName());
        c.setBudget(campaign.getBudget());
        c.setStatus(campaign.getStatus());

        return campaignRepository.save(c);
    }

    /**
     * Metoda pentru stergerea unei campanii
     * @param campaignId Id-ul campaniei care va fi sterse
     */
    public void deleteCampaign (Long campaignId) {
        campaignRepository.deleteById(campaignId);
    }

    /**
     * Metoda pentru calcularea bugetului total al campaniilor detinute de un Advertiser
     * @param advertiserId Id-ul advertiser-ului
     * @return Bugetul total al campaniilor
     */
    public Double getTotalBudgetFromAdvertiser (Long advertiserId) {
        return campaignRepository.calculateBudgetByAdvertiser(advertiserId);
    }

    /**
     * Metoda pentru calcularea bugetului total al campaniilor detinute de un Advertiser
     * Si care au un anume status
     * @param advertiserId Id-ul advertiser-ului
     * @param status Statusul campaniei
     * @return Bugetul total al campaniilor
     */
    public Double getTotalBudgetFromAdvertiserAndStatus (Long advertiserId, Campaign.Status status) {
        return campaignRepository.calculateBudgetByAdvertiserAndStatus(advertiserId, status);
    }

    /**
     * Metoda pentru gasirea tuturor campaniilor create dupa o anumita data
     * @param date Data pentru care se va cauta
     * @return Lista de campanii publicate dupa acea data
     */
    public List<Campaign> getAllCampaignsCreatedAfter (LocalDateTime date) {
        return campaignRepository.findByDateAfter(date);
    }

    /**
     * Metoda pentru gasirea campaniilor care pot fi recomandate unui AppUser
     * @param userId Id-ul appuser-ului
     * @return Lista de campanii care pot fi recomandate
     */
    public List<Campaign> getRecommandationFromUser (Long userId) {
        AppUser user = appUserRepository.findById(userId)
                .orElseThrow(() ->
                        new AppUserIdNotFoundException("Utilizatorul cu id-ul: " + userId + " nu exista"));

        List<String> interests = user.getInterests().stream().map(i -> i.getName()).toList();

        if (interests.isEmpty()) {
            return List.of();
        }

        return campaignRepository.findByAdvertiserIndustryInAndStatus(interests, Campaign.Status.ACTIVE);
    }
}