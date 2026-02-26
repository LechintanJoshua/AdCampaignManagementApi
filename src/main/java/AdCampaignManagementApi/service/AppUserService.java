package AdCampaignManagementApi.service;

import AdCampaignManagementApi.exceptions.AppUserIdNotFoundException;
import AdCampaignManagementApi.exceptions.InterestIdNotFoundException;
import AdCampaignManagementApi.model.AppUser;
import AdCampaignManagementApi.model.Interest;
import AdCampaignManagementApi.repository.AppUserRepository;
import AdCampaignManagementApi.repository.InterestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Clasa Service responsabila de logica pentru entitatea AppUser
 */
@Service
public class AppUserService {
    @Autowired
    private AppUserRepository appUserRepository;

    @Autowired
    private InterestRepository interestRepository;

    /**
     * Metoda pentru gasirea tuturor AppUser-ilor
     * @return Lista de AppUsers
     */
    public List<AppUser> getAllUsers () {
        return appUserRepository.findAll();
    }

    /**
     * Metoda pentru gasirea unui AppUser in functie de Id
     * @param id Id-ul AppUser-ului
     * @return AppUser-ul gasit
     * @throws AppUserIdNotFoundException Exceptie daca id-ul nu exista
     */
    public AppUser getAppUser (Long id)
        throws AppUserIdNotFoundException {
        return appUserRepository.findById(id)
                .orElseThrow(() -> new AppUserIdNotFoundException("Utilizatorul cu id-ul: " + id + " nu exista"));
    }

    /**
     * Metoda pentru adaugarea unui AppUser nou
     * @param user Noul AppUser
     * @return AppUser nou creat
     */
    public AppUser addUser (AppUser user) {
        return appUserRepository.save(user);
    }

    /**
     * Metoda pentru updatarea unui AppUser
     * @param id Id-ul AppUser-ului care va fi updatat
     * @param user Noul AppUser
     * @return AppUser-ul updatat
     */
    public AppUser updateUser (Long id, AppUser user) {
        AppUser u = appUserRepository.findById(id)
                .orElseThrow(() -> new AppUserIdNotFoundException("Utilizatorul cu id-ul: " + id + " nu exista"));

        u.setName(user.getName());
        u.setEmail(user.getEmail());

        return appUserRepository.save(u);
    }

    /**
     * Metoda pentru stergerea unui AppUser
     * @param id Id-ul AppUser0ului
     */
    public void deleteUser (Long id) {
        appUserRepository.deleteById(id);
    }

    /**
     * Metoda pentru adaugarea unui Interes AppUser-ului
     * @param userId Id-ul AppUser-ului
     * @param interestId Id-ul Interesului
     * @return AppUser-ul cu interesul adaugat
     * @throws AppUserIdNotFoundException Exceptie daca id-ul AppUser-ului nu exista
     * @throws InterestIdNotFoundException Exceptie daca id0ul interesului nu exista
     */
    public AppUser addInterestToUser (Long userId, Long interestId)
        throws AppUserIdNotFoundException, InterestIdNotFoundException {
        AppUser user = appUserRepository.findById(userId)
                .orElseThrow(() ->
                        new AppUserIdNotFoundException("Utilizatorul cu id-ul: " + userId + " nu exista"));

        Interest interest = interestRepository.findById(interestId)
                .orElseThrow(() ->
                        new InterestIdNotFoundException("Interesul cu id-ul: " + interestId + " nu exista."));

        user.getInterests().add(interest);

        return appUserRepository.save(user);
    }
}
