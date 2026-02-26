package AdCampaignManagementApi.controller;

import AdCampaignManagementApi.exceptions.CampaignIdNotFoundException;
import AdCampaignManagementApi.model.Campaign;
import AdCampaignManagementApi.service.CampaignService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Clasa controller pentru maparea endpoint-urilor entitatii Campaign
 */
@RestController
@RequestMapping("/api")
public class CampaignController {
    @Autowired
    private CampaignService campaignService;

    /**
     * Metoda endpoint pentru obtinerea campaniilor detinute de un Advertiser
     * @param advertiserId Id-ul Advertiser-ului
     * @return Lista de campanii detinute de acesta
     */
    @GetMapping("/advertiser/{advertiserId}/campaigns")
    public List<Campaign> getAllCampaigns (@PathVariable long advertiserId) {
        return campaignService.getCampaignsByAdvertiser(advertiserId);
    }

    /**
     * Metoda endpoint pentru obtinerea unei campanii
     * @param id Id-ul campaniei
     * @return Campania gasita
     * @throws CampaignIdNotFoundException Exceptie daca id-ul nu exista
     */
    @GetMapping("/campaigns/{id}")
    public Campaign getCampaign (@PathVariable long id)
        throws CampaignIdNotFoundException {
        return campaignService.getCampaign(id);
    }

    /**
     * Metoda endpoint pentru crearea unei Campanii noi
     * @param advertiserId Id-ul Advertiser-ului care detine campania
     * @param campaign Campania care va fi creata (datele ei)
     * @return Campania creata
     */
    @PostMapping("/advertiser/{advertiserId}/campaigns")
    public Campaign addCampaign (@PathVariable long advertiserId, @Valid @RequestBody Campaign campaign) {
        return campaignService.createCampaign(advertiserId, campaign);
    }

    /**
     * Metoda endpoint pentru actualizarea unei campanii
     * @param id Id-ul campaniei care va fi actualizata
     * @param campaign Campania noua (datele ei)
     * @return Campania actualizata
     */
    @PutMapping("/campaigns/{id}")
    public Campaign updateCampaign (@PathVariable long id, @Valid @RequestBody Campaign campaign) {
        return campaignService.updateCampaign(id, campaign);
    }

    /**
     * Metoda endpoint pentru stergerea unei campanii
     * @param id Id-ul campaniei care va fi sterse
     */
    @DeleteMapping("/campaigns/{id}")
    public void deleteCampaign (@PathVariable long id) {
        campaignService.deleteCampaign(id);
    }

    /**
     * Metoda endpoint pentru gasirea campaniilor create dupa o anumita data
     * @param date Data dupa care se va cauta
     * @return Lista de Campanii create dupa acea data
     */
    // Formatul standard iso
    // 2025-12-07T00:00:00
    @GetMapping("/campaigns/recent")
    public List<Campaign> getRecentCampaigns (
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)LocalDateTime date) {
        return campaignService.getAllCampaignsCreatedAfter(date);
    }

    /**
     * Metoda endpoint pentru obtinerea campaniilor recomandate unui AppUser
     * @param userId Id-ul userului
     * @return Lista de Campanii ce pot fi recomandate unui AppUser
     */
    @GetMapping("/recommendations/{userId}")
    public List<Campaign> getRecommendedCampaigns (@PathVariable long userId) {
        return campaignService.getRecommandationFromUser(userId);
    }
}
