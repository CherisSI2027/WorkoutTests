package edu.meredith.cs301.intro;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class InsertionSortTest {

    static private final String[] unsortedNames = { "Fighting Squirrels", "Avenging Angels", "Battling Bishops"};
    static String[] javaSortedNames;

    static private Team[] unsortedTeams = new Team[4];
    static private Team[] javaSortedTeams;

    @BeforeEach void setup() {
        javaSortedNames = Arrays.copyOf(unsortedNames, unsortedNames.length);
        // Use Java's sort routine here.  
        // It will be a good test to see if our insertion sort routine produces the same result.
        Arrays.sort(javaSortedNames);

        Team cougars = new Team("Averett","Cougars", 2022);
        cougars.setRecord(12, 5);
        unsortedTeams[0] = cougars;

        Team mc = new Team("Meredith","Avenging Angels", 2022);
        mc.setRecord(15, 6);
        unsortedTeams[1] = mc;

        Team wp = new Team("William Peace","Pacers", 2022);
        wp.setRecord(2, 12);
        unsortedTeams[2] = wp;

        Team bb = new Team("N.C. Wesleyan","Battling Bishops", 2022);
        bb.setRecord(4, 13);
        unsortedTeams[3] = bb;

        javaSortedTeams = Arrays.copyOf(unsortedTeams, unsortedTeams.length);

        // This will not work correctly until you have fully implemented compareTo()
        Arrays.sort(javaSortedTeams);

    }

    @Test
    void arrayOfString() 
    {
        String[] insertionSortedNames = Arrays.copyOf(unsortedNames, unsortedNames.length);
        InsertionSort.sort(insertionSortedNames);
        assertArrayEquals(javaSortedNames, insertionSortedNames);

        // Here is one extra sanity check. Make sure the highest alphabetically is last
        assertEquals("Fighting Squirrels", insertionSortedNames[insertionSortedNames.length-1]);
    }

    // DONE: Write a test of sorting Team objects. Include two assertions like those above.
    //    The Avenging Angels (who won the conference), had the best record. So they should be
    //    last in a sort by ascending win ratio.
    @Test
    void arrayOfTeams() 
    {
        Team[] insertionSortedTeams = Arrays.copyOf(unsortedTeams, unsortedTeams.length);
        InsertionSort.sort(insertionSortedTeams);
        assertArrayEquals(javaSortedTeams, insertionSortedTeams);

        // Extra sanity check
        assertEquals("Meredith", insertionSortedTeams[insertionSortedTeams.length-1].getCollegeName());

    }


}