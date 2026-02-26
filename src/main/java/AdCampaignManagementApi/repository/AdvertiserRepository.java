package AdCampaignManagementApi.repository;

import AdCampaignManagementApi.model.Advertiser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

/**
 * Interfata repository pentru gestionarea operatiilor asupra entitatii Advertiser
 */
@Repository
public interface AdvertiserRepository extends JpaRepository<Advertiser, Long> {
    /**
     * Interogare care calculeaza numarul de advertiseri dintr-o anumita industrie
     * @param industry Industria pentru care se va calcula
     * @return Numarul de advertiseri care fac parte dintr-o industrie
     */
    @Query("SELECT COUNT(a.industry) " +
            "FROM Advertiser a " +
            "WHERE a.industry = :industry")
    public Long getAdvertisersByIndustry (String industry);
}