package model;

import AdCampaignManagementApi.model.Advertiser;
import AdCampaignManagementApi.model.Campaign;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class CampaignTest {
    private Campaign camp;
    private Advertiser ad;

    @BeforeEach
    public void setup () {
        ad = new Advertiser(1L, "Nike", "contact@nike.com", "Sport", new ArrayList<>());

        camp = new Campaign(10L, "Black Friday",5000.0, Campaign.Status.ACTIVE,
                LocalDateTime.now(), ad);
    }

    @Test
    @DisplayName("Test Object instance")
    public void objectShouldBeCreated () {
        Campaign c = new Campaign();

        Assertions.assertNotNull(camp);
        Assertions.assertNotNull(c);
    }

    @Test
    @DisplayName("Test getters")
    public void shouldGetObjectDetails () {
        Assertions.assertEquals(10L, camp.getId());
        Assertions.assertEquals("Black Friday", camp.getName());
        Assertions.assertEquals(5000.0, camp.getBudget());
        Assertions.assertEquals(Campaign.Status.ACTIVE, camp.getStatus());
        Assertions.assertEquals("Nike", camp.getAdvertiser().getName());
    }

    @Test
    @DisplayName("Test setters")
    public void shouldSetObjectDetails () {
        camp.setId(11L);
        camp.setName("Holiday");
        camp.setBudget(10000.0);
        camp.setStatus(Campaign.Status.PAUSED);

        Advertiser newAd = new Advertiser(2L, "Adidas", "adidas@gmail.com", "Sport", null);
        camp.setAdvertiser(newAd);

        Assertions.assertEquals("Holiday", camp.getName());
        Assertions.assertEquals(10000.0, camp.getBudget());
        Assertions.assertEquals(Campaign.Status.PAUSED, camp.getStatus());
        Assertions.assertEquals("Adidas", camp.getAdvertiser().getName());
    }
}
