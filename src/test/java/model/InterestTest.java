package model;

import AdCampaignManagementApi.model.AppUser;
import AdCampaignManagementApi.model.Interest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

public class InterestTest {
    private Interest in;
    private AppUser us;

    @BeforeEach
    public void setup () {
        us = new AppUser(1L, "Ion Popescu", "ion@test.com", new ArrayList<>());
        in = new Interest(1L, "Sport", new ArrayList<>());
    }

    @Test
    @DisplayName("Test Object instance")
    public void objectShouldBeCreated () {
        Interest i = new Interest();

        Assertions.assertNotNull(i);
        Assertions.assertNotNull(in);
    }

    @Test
    @DisplayName("Test getters")
    public void shouldGetObjectDetails () {
        Assertions.assertEquals(1L, in.getId());
        Assertions.assertEquals("Sport", in.getName());
        Assertions.assertTrue(in.getUsers().isEmpty());
    }

    @Test
    @DisplayName("Test setters")
    public void shouldSetObjectDetails () {
        in.setId(2L);
        in.setName("Technology");

        List<AppUser> users = new ArrayList<>();
        users.add(us);

        in.setUsers(users);

        Assertions.assertEquals(2L, in.getId());
        Assertions.assertEquals("Technology", in.getName());
        Assertions.assertEquals("Ion Popescu", in.getUsers().get(0).getName());
    }

}
