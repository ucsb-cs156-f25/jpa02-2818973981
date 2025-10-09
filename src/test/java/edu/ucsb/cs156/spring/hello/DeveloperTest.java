package edu.ucsb.cs156.spring.hello;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;

import org.junit.jupiter.api.Test;

public class DeveloperTest {

    @Test
    public void testPrivateConstructor() throws Exception {
        // this hack is from https://www.timomeinen.de/2013/10/test-for-private-constructor-to-get-full-code-coverage/
        Constructor<Developer> constructor = Developer.class.getDeclaredConstructor();
        assertTrue(Modifier.isPrivate(constructor.getModifiers()),"Constructor is not private");

        constructor.setAccessible(true);
        constructor.newInstance();
    }

    @Test
    public void getName_returns_correct_name() {
        assertEquals("Sicheng X.", Developer.getName());
    }

    // TODO: Add additional tests as needed to get to 100% jacoco line coverage, and
    // 100% mutation coverage (all mutants timed out or killed)

    @Test
    public void getGithubId_returns_correct_githubId(){
        assertEquals("2818973981", Developer.getGithubId());
    }


    @Test
    public void getTeam_returns_team_with_correct_name() {
        Team  t = Developer.getTeam();
        assertEquals("f25-07", t.getName());
    }

    @Test
    public void getTeam_returns_team_with_correct_members() {
        Team  t = Developer.getTeam();
        assertTrue(t.getMembers().contains("JAKINDA"),"Team should contain Jakinda");
        assertTrue(t.getMembers().contains("SICHENG"),"Team should contain Evelyn");
        assertTrue(t.getMembers().contains("MATT ARTHUR"),"Team should contain Matthew");
        assertTrue(t.getMembers().contains("IAN KENTO IZUKA"),"Team should contain Ian");
        assertTrue(t.getMembers().contains("YUCHAO"),"Team should contain Yuchao");
        assertTrue(t.getMembers().contains("ARMAN EHSAN"),"Team should contain Arman");
    }
}
