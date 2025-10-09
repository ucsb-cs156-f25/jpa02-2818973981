package edu.ucsb.cs156.spring.hello;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Arrays;

public class TeamTest {

    Team team;

    @BeforeEach
    public void setup() {
        team = new Team("test-team");    
    }

    @Test
    public void getName_returns_correct_name() {
       assert(team.getName().equals("test-team"));
    }

    @Test
    public void toString_returns_correct_string() {
     
        assertEquals("Team(name=test-team, members=[])", team.toString());
    }

    @Test
    public void testEquals_sameObject() {
        Team t = new Team("A");
        t.addMember("m1");
        t.addMember("m2");
        assertEquals(true, t.equals(t));
        }

   @Test
    public void testEquals_differentClass() {
        Team t = new Team("A");
        t.addMember("m1");
        String notATeam = "not a team";
        assertEquals(false, t.equals(notATeam));
        }

    @Test
    public void testEquals_sameName_sameMembers() {
        Team t1 = new Team("A");
        t1.addMember("m1"); t1.addMember("m2");
        Team t2 = new Team("A");
        t2.addMember("m1"); t2.addMember("m2");
        assertEquals(true, t1.equals(t2));
        }


    @Test
    public void testEquals_sameName_diffMembers() {
        Team t1 = new Team("A");
        t1.addMember("m1"); t1.addMember("m2");
        Team t2 = new Team("A");
        t2.addMember("x1"); t2.addMember("x2");
        assertEquals(false, t1.equals(t2));
        }
        
    @Test
    public void testEquals_diffName_sameMembers() {
        Team t1 = new Team("A");
        t1.addMember("m1"); t1.addMember("m2");
        Team t2 = new Team("B");
        t2.addMember("m1"); t2.addMember("m2");
        assertEquals(false, t1.equals(t2));
        }
        
    @Test
    public void testEquals_diffName_diffMembers() {
        Team t1 = new Team("A");
        t1.addMember("m1"); t1.addMember("m2");
        Team t2 = new Team("B");
        t2.addMember("x1"); t2.addMember("x2");
        assertEquals(false, t1.equals(t2));
        }

    @Test
public void testHashCode_returns_expected_value() {
    Team t = new Team();
    t.setName("foo");
    t.addMember("bar");
    int result = t.hashCode();
    int expectedResult = 130294; 
    assertEquals(expectedResult, result);
}
   
    // TODO: Add additional tests as needed to get to 100% jacoco line coverage, and
    // 100% mutation coverage (all mutants timed out or killed)

}
