package AdCampaignManagementApi.repository;

import AdCampaignManagementApi.model.Campaign;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Interfata repository pentru gestionarea operatiilor asupra entitatii Campaign
 */
public interface CampaignRepository extends JpaRepository<Campaign, Long> {
    /**
     * Interogare pentru gasirea campaniilor asociate unui advertiser
     * @param advertiserId Id-ul advertiser-ului pentru care se va cauta
     * @return Lista de campanii detinute de un advertiser
     */
    public List<Campaign> findByAdvertiserId (Long advertiserId);

    /**
     * Interogare pentru calcularea bugetului total
     * @param advertiserId Id-ul advertiser-ului pentru care se va calcula
     * @return Suma bugetelor campaniilor sale
     */
    @Query("SELECT COALESCE(SUM(c.budget), 0) " +
            "FROM Campaign c " +
            "WHERE c.advertiser.id = :advertiserId")
    public Double calculateBudgetByAdvertiser (Long advertiserId);

    /**
     * Interogare pentru calcularea bugetului total in functie de statusul campaniei
     * @param advertiserId Id-ul advertiser-ului pentru care se va calcula
     * @param status Statusul campaniei pentru case se va calcula
     * @return Suma bugetelor campaniilor sale care au un anumit status
     */
    @Query("SELECT COALESCE(SUM(c.budget), 0) " +
            "FROM Campaign c " +
            "WHERE c.advertiser.id = :advertiserId AND c.status = :status")
    public Double calculateBudgetByAdvertiserAndStatus (Long advertiserId, Campaign.Status status);

    /**
     * Interogare pentru gasirea campaniilor publicate dupa anumita data
     * @param date Data de publicare pentru care se va cauta
     * @return Lista de campanii publicate in dupa acea data
     */
    public List<Campaign> findByDateAfter (LocalDateTime date);

    /**
     * Interogare pentru gasirea campaniilor din anumite industrii care au un anumit status
     * @param industries Lista de industrii
     * @param status Statusul campaniei
     * @return Lista de campanii care aparint acelor industrii si acelui status
     */
    public List<Campaign> findByAdvertiserIndustryInAndStatus (List<String> industries, Campaign.Status status);
}
