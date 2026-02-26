package AdCampaignManagementApi.controller;

import AdCampaignManagementApi.model.Interest;
import AdCampaignManagementApi.service.InterestService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Clasa controller pentru maparea endpoint-urilor entitatii Interes
 */
@RestController
@RequestMapping("/api/interests")
public class InterestController {
    @Autowired
    private InterestService interestService;

    /**
     * Metoda endpoint pentru obtinerea tuturor intereselor
     * @return Lista de interese
     */
    @GetMapping
    public List<Interest> getAllInterests () {
        return interestService.getAllInterests();
    }

    /**
     * Metoda pentru obtinerea unui interes
     * @param id Id-ul Interesului
     * @return Interesul cautat
     */
    @GetMapping("{id}")
    public Interest getInterestById (@PathVariable long id) {
        return interestService.getInterestById(id);
    }

    /**
     * Metoda pentru crearea unui Interes
     * @param interest Interesul nou
     * @return Interesul creat
     */
    @PostMapping
    public Interest addInterest (@Valid @RequestBody Interest interest) {
        return interestService.addInterest(interest);
    }

    /**
     * Metoda pentru actualizarea unui Interes
     * @param id Id-ul interesului
     * @param interest Interesul nou
     * @return Interesul Actualizat
     */
    @PutMapping("{id}")
    public Interest updateInterest (@PathVariable long id, @Valid @RequestBody Interest interest) {
        return interestService.updateInterest(id, interest);
    }

    /**
     * Metoda pentru steregerea unui interes
     * @param id Id-ul interesului
     */
    @DeleteMapping("{id}")
    public void deleteInterest (@PathVariable long id) {
        interestService.deleteInterest(id);
    }
}
