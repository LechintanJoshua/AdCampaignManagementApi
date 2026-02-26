package AdCampaignManagementApi.repository;

import AdCampaignManagementApi.model.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Interfata repository pentru gestionarea operatiilor asupra entitatii AppUser
 */
@Repository
public interface AppUserRepository extends JpaRepository<AppUser, Long> {

}
