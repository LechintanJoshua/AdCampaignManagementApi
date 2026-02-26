package repository;

import AdCampaignManagementApi.AdCampaignManagementApiApplication;
import AdCampaignManagementApi.model.Advertiser;
import AdCampaignManagementApi.repository.AdvertiserRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ContextConfiguration;

import java.util.ArrayList;

@DataJpaTest
@ContextConfiguration(classes = AdCampaignManagementApiApplication.class)
public class AdvertiserRepositoryTest {
    @Autowired
    private AdvertiserRepository advertiserRepository;

    @Test
    @DisplayName("Test pentru advertiserii in functie de industrie")
    public void shouldGetAdvertisersByIndustry () {
        Advertiser ad1 = new Advertiser(0L, "Nike", "nike@test.com", "Sport", new ArrayList<>());
        Advertiser ad2 = new Advertiser(0L, "Adidas", "adidas@test.com", "Sport", new ArrayList<>());
        Advertiser ad3 = new Advertiser(0L, "KFC", "kfc@test.com", "Food", new ArrayList<>());

        advertiserRepository.save(ad1);
        advertiserRepository.save(ad2);
        advertiserRepository.save(ad3);

        Long sport = advertiserRepository.getAdvertisersByIndustry("Sport");
        Long food = advertiserRepository.getAdvertisersByIndustry("Food");
        Long it = advertiserRepository.getAdvertisersByIndustry("IT");

        Assertions.assertEquals(0L, it);
        Assertions.assertEquals(1L, food);
        Assertions.assertEquals(2L, sport);
    }
}
