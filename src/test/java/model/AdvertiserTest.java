package model;

import AdCampaignManagementApi.model.Advertiser;
import AdCampaignManagementApi.model.Campaign;
import org.checkerframework.checker.units.qual.A;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AdvertiserTest {
    private Advertiser ad;

    @BeforeEach
    public void setup () {
        ad = new Advertiser(1L, "Nike", "contact_nike@gmail.com", "Sport", null);
    }

    @Test
    @DisplayName("Test Object instance")
    public void objectShouldBeCreated () {
        Advertiser a = new Advertiser();

        Assertions.assertNotNull(a);
        Assertions.assertNotNull(ad);
    }

    @Test
    @DisplayName("Test getters")
    public void shouldGetObjectDetails () {
        Assertions.assertEquals(1L, ad.getId());
        Assertions.assertEquals("Nike", ad.getName());
        Assertions.assertEquals("contact_nike@gmail.com", ad.getEmail());
        Assertions.assertEquals("Sport", ad.getIndustry());
        Assertions.assertEquals(null, ad.getCampaigns());
    }

    @Test
    @DisplayName("Test setters")
    public void shouldSetObjectDetails () {
        ad.setId(100L);
        ad.setName("Adidas");
        ad.setEmail("contact_adidas@gmail.com");
        ad.setIndustry("Swimwear");

        Campaign c = new Campaign();
        c.setName("Summer Sale");

        List<Campaign> campaignsList = new ArrayList<>();
        campaignsList.add(c);

        ad.setCampaigns(campaignsList);

        Assertions.assertEquals(100L, ad.getId());
        Assertions.assertEquals("Adidas", ad.getName());
        Assertions.assertEquals("contact_adidas@gmail.com", ad.getEmail());
        Assertions.assertEquals("Swimwear", ad.getIndustry());
        Assertions.assertNotNull(ad.getCampaigns());
        Assertions.assertEquals(1, ad.getCampaigns().size());
        Assertions.assertEquals("Summer Sale", ad.getCampaigns().get(0).getName());
    }
}
