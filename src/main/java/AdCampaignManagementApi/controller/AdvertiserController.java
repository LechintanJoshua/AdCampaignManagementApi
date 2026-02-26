package AdCampaignManagementApi.controller;

import AdCampaignManagementApi.exceptions.AdvertiserIdNotFoundException;
import AdCampaignManagementApi.model.Advertiser;
import AdCampaignManagementApi.model.Campaign;
import AdCampaignManagementApi.service.AdvertiserService;
import AdCampaignManagementApi.service.CampaignService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Clasa controller pentru maparea endpoint-urilor entitatii Advertiser
 */
@RestController
@RequestMapping("/api/advertiser")
public class AdvertiserController {
    @Autowired
    private AdvertiserService advertiserService;

    @Autowired
    private CampaignService campaignService;

    /**
     * Metoda endpoint pentru obtinerea tuturor Advertiser-ilor
     * @return
     */
    @GetMapping
    public List<Advertiser> getAllAdvertisers () {
        return advertiserService.getAllAdvertisers();
    }

    /**
     * Metoda endpoint pentru obtinerea unui Advertiser in functie de id
     * @param id Id-ul advertiser-ului
     * @return Advertiser-ul gasit
     * @throws AdvertiserIdNotFoundException Exceptie daca id-ul nu exista
     */
    @GetMapping("/{id}")
    public Advertiser getAdvertiser (@PathVariable long id)
        throws AdvertiserIdNotFoundException {
        return advertiserService.getAdvertiser(id);
    }

    /**
     * Metoda endpoint pentru crearea unui Advertiser
     * @param advertiser Advertiser-ul care va fi creat
     * @return Advertiser-ul creat
     */
    @PostMapping
    public Advertiser addAdvertiser (@Valid @RequestBody Advertiser advertiser) {
        return advertiserService.addAdvertiser(advertiser);
    }

    /**
     * Metoda endpoint pentru actualizarea unui Advertiser
     * @param advertiser Advertiser-ul nou
     * @param id Id-ul advertiser-ului care va fi actualizat
     * @return Advertiser-ul actualizat
     */
    @PutMapping("/{id}")
    public Advertiser updateAdvertiser (@Valid @RequestBody Advertiser advertiser, @PathVariable long id) {
        return advertiserService.updateAdvertiser(id, advertiser);
    }

    /**
     * Metoda endpoint pentru stergerea unui Advertiser
     * @param id Id-ul Advertiser-ului
     */
    @DeleteMapping("/{id}")
    public void deleteAdvertiser (@PathVariable long id) {
        advertiserService.deleteAdvertiser(id);
    }

    /**
     * Metoda endpoint pentru calcularea bugetului total al unui Advertiser
     * @param id Id-ul advertiser-ului
     * @return Bugetul total calculat
     */
    @GetMapping("{id}/budget")
    public Double getAdvertiserTotalBudget (@PathVariable long id) {
        advertiserService.getAdvertiser(id);

        return campaignService.getTotalBudgetFromAdvertiser(id);
    }

    /**
     * Metoda pentru calcularea bugetului total al unui Advertiser
     * In functie de statusul campaniilor
     * @param id Id-ul Advertiser-ului
     * @param status Statusul campaniei
     * @return Bugetul total calculat
     */
    @GetMapping(value = "{id}/budget", params = "status")
    public Double getAdvertiserBudgetByStatus (@PathVariable long id, @RequestParam Campaign.Status status) {
        advertiserService.getAdvertiser(id);

        return campaignService.getTotalBudgetFromAdvertiserAndStatus(id, status);
    }

    /**
     * Metoda endpoint epntru obtinerea numarului de Advertisers dintr-o industrie
     * @param industry Industrie pentru care se va calcula
     * @return Numarul de Advertisers care fac parte din acea industrie
     */
    @GetMapping(value ="/count", params = "industry")
    public Long getAdvertisersByIndustry (@RequestParam String industry) {
        return advertiserService.getNumOfAdvertisersByIndustry(industry);
    }
}
