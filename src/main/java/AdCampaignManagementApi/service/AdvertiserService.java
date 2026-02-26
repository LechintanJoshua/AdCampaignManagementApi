package AdCampaignManagementApi.service;

import AdCampaignManagementApi.exceptions.AdvertiserIdNotFoundException;
import AdCampaignManagementApi.model.Advertiser;
import AdCampaignManagementApi.repository.AdvertiserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Clasa Service responsabila de logica pentru entitatea Advertiser
 */
@Service
public class AdvertiserService {
    @Autowired
    private AdvertiserRepository advertiserRepository;

    /**
     * Metoda pentru gasirea tutoror advertiserilor
     * @return Lista de advertiseri
     */
    public List<Advertiser> getAllAdvertisers () {
        return advertiserRepository.findAll();
    }

    /**
     * Metoda pentru gasirea unui advertiser in functie de id
     * @param id Id-ul advertiser-ului cauta
     * @return Advertiserul id-ului corespunzator
     * @throws AdvertiserIdNotFoundException Exceptie daca id-ul nu a fost gasit
     */
    public Advertiser getAdvertiser (long id)
        throws AdvertiserIdNotFoundException {
        return advertiserRepository.findById(id)
                .orElseThrow(() -> new AdvertiserIdNotFoundException("Nu exista agentul cu id-ul: " + id));
    }

    /**
     * Metoda pentru adaugarea unui advertiser
     * @param advertiser Advertiser-ul care va fi adaugat
     * @return Advertiser-ul adaugat
     */
    public Advertiser addAdvertiser (Advertiser advertiser) {
        return advertiserRepository.save(advertiser);
    }

    /**
     * Metoda pentru actualizarea unui advertizer
     * @param id Id-ul advertiser-ului
     * @param advertiser Advertiser-ul nou care va fi updatat
     * @return Advertiser-ul nou
     */
    public Advertiser updateAdvertiser (long id, Advertiser advertiser) {
        advertiser.setId(id);

        if (!advertiserRepository.existsById(id)) {
            throw new AdvertiserIdNotFoundException("Nu pot face update, id-ul " + id + " nu exista");
        }

        return advertiserRepository.save(advertiser);
    }

    /**
     * Metoda pentru stergerea unui Advertiser
     * @param id Id-ul advertiser-ului
     */
    public void deleteAdvertiser (long id) {
        advertiserRepository.deleteById(id);
    }

    /**
     * Metoda pentru calcularea numarului de advertisers dintr-o industrie
     * @param industry Industria pentru care se va calcula
     * @return Numarul de advertiseri pentru acea industrie
     */
    public Long getNumOfAdvertisersByIndustry (String industry) {
        return advertiserRepository.getAdvertisersByIndustry(industry);
    }
}
