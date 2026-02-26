package model;

import AdCampaignManagementApi.model.AppUser;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

public class AppUserTest {
    private AppUser us;

    @BeforeEach
    public void setup () {
        us = new AppUser(1L, "Ion Popescu", "ion@test.com", new ArrayList<>());
    }

    @Test
    @DisplayName("Test Object instance")
    public void objectShouldBeCreated () {
        AppUser a = new AppUser();

        Assertions.assertNotNull(a);
        Assertions.assertNotNull(us);
    }

    @Test
    @DisplayName("Test getters")
    public void shouldGetObjectDetails () {
        Assertions.assertEquals(1L, us.getId());
        Assertions.assertEquals("Ion Popescu", us.getName());
        Assertions.assertEquals("ion@test.com", us.getEmail());
        Assertions.assertTrue(us.getInterests().isEmpty());
    }

    @Test
    @DisplayName("Test setters")
    public void shouldSetObjectDetails () {
        us.setId(2L);
        us.setName("Marian");
        us.setEmail("marian@test.com");
        us.setInterests(null);

        Assertions.assertEquals(2L, us.getId());
        Assertions.assertEquals("Marian", us.getName());
        Assertions.assertEquals("marian@test.com", us.getEmail());
        Assertions.assertEquals(null, us.getInterests());
    }
}
