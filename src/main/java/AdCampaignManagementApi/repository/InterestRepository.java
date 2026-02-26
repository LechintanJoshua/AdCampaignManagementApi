package AdCampaignManagementApi.repository;

import AdCampaignManagementApi.model.Interest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Interfata repository pentru gestionarea operatiilor asupra entitatii Interest
 */
@Repository
public interface InterestRepository extends JpaRepository<Interest, Long> {

}
