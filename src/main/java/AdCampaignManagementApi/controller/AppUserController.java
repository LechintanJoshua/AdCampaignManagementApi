package AdCampaignManagementApi.controller;

import AdCampaignManagementApi.model.AppUser;
import AdCampaignManagementApi.model.Interest;
import AdCampaignManagementApi.service.AppUserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Clasa controller pentru maparea endpoint-urilor entitatii AppUser
 */
@RestController
@RequestMapping("/api/users")
public class AppUserController {
    @Autowired
    private AppUserService appUserService;

    /**
     * Metoda endpoint pentru gasirea tuturor AppUser0ilor
     * @return
     */
    @GetMapping
    public List<AppUser> getAllUsers () {
        return appUserService.getAllUsers();
    }

    /**
     * Metoda endpoint pentru gasirea unui AppUser
     * @param id Id-ul AppUser-ului
     * @return AppUser-ul gasit
     */
    @GetMapping("/{id}")
    public AppUser getUserById (@PathVariable long id) {
        return appUserService.getAppUser(id);
    }

    /**
     * Metoda endpoint pentru crearea unui AppUser
     * @param user AppUser-ul care va fi creat (datele sale)
     * @return AppUser-ul creat
     */
    @PostMapping
    public AppUser addUser (@Valid @RequestBody AppUser user) {
        return appUserService.addUser(user);
    }

    /**
     * Metoda endpoint pentru actualizarea unui AppUser
     * @param id Id-ul AppUser-ului
     * @param user AppUser-ul nou
     * @return AppUser-ul actualizat
     */
    @PutMapping("/{id}")
    public AppUser updateUser (@PathVariable long id, @Valid @RequestBody AppUser user) {
        return appUserService.updateUser(id, user);
    }

    /**
     * Metoda endpoint pentru stergerea unui AppUser
     * @param id Id-ul AppUser-ului
     */
    @DeleteMapping("/{id}")
    public void deleteUser (@PathVariable long id) {
        appUserService.deleteUser(id);
    }

    /**
     * Metoda endpoint pentru adaugarea unui interes AppUser-ului
     * @param userId Id-ul AppUser-ului
     * @param interestId Id-ul Interesului
     * @return AppUser-ul cu Interesul adaugat
     */
    @PutMapping("/{userId}/interests/{interestId}")
    public AppUser addInterest (@PathVariable long userId, @PathVariable long interestId) {
        return appUserService.addInterestToUser(userId, interestId);
    }
}
