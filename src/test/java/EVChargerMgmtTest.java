import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import evCharger.ChargerSession;
import evCharger.ChargerStatus;
import evCharger.EVChargerMgmt;

public class EVChargerMgmtTest {

    @Test
    public void addChargerSessionTestFunction1() {

        // Step 1: Instantiate management object
        EVChargerMgmt mgmt = new EVChargerMgmt();

        // Step 2: Instantiate charger sessions
        ChargerSession s1 = new ChargerSession(501);
        ChargerSession s2 = new ChargerSession(502);
        ChargerSession s3 = new ChargerSession(503);

        s2.setStatus(ChargerStatus.CHARGING);
        s3.setStatus(ChargerStatus.FAULTED);

        // Step 3: Record initial state counts
        int countBefore = mgmt.getSessionCount();
        assertEquals(0, countBefore);

        // Step 4: Add sessions and assert results
        mgmt.addChargerSession(s1);
        mgmt.addChargerSession(s2);
        mgmt.addChargerSession(s3);

        int countAfter = mgmt.getSessionCount();
        int available = mgmt.countNumberOf(ChargerStatus.AVAILABLE);
        int charging = mgmt.countNumberOf(ChargerStatus.CHARGING);
        int faulted = mgmt.countNumberOf(ChargerStatus.FAULTED);

        assertEquals(3, countAfter);
        assertEquals(1, available);
        assertEquals(1, charging);
        assertEquals(1, faulted);

        // Display results
        System.out.println("TEST FUNCTION 1:");
        System.out.println("Initial session count: " + countBefore);
        System.out.println("Expected session count: 3");
        System.out.println("Actual session count: " + countAfter);
        System.out.println("Available sessions: " + available);
        System.out.println("Charging sessions: " + charging);
        System.out.println("Faulted sessions: " + faulted);
        System.out.println();
    }

    @Test
    public void addChargerSessionTestFunction2() {

        // Step 1: Instantiate management object
        EVChargerMgmt mgmt = new EVChargerMgmt();

        // Step 2: Instantiate charger sessions
        ChargerSession s1 = new ChargerSession(601);
        ChargerSession s2 = new ChargerSession(602);

        s2.setStatus(ChargerStatus.CHARGING);

        mgmt.addChargerSession(s1);
        mgmt.addChargerSession(s2);

        // Step 3: Record initial state counts
        int countBefore = mgmt.getSessionCount();
        int availableBefore =
                mgmt.countNumberOf(ChargerStatus.AVAILABLE);
        int chargingBefore =
                mgmt.countNumberOf(ChargerStatus.CHARGING);

        assertEquals(2, countBefore);
        assertEquals(1, availableBefore);
        assertEquals(1, chargingBefore);

        // Step 4: Add invalid sessions and assert results
        mgmt.addChargerSession(null);
        mgmt.addChargerSession(null);

        int countAfter = mgmt.getSessionCount();
        int availableAfter =
                mgmt.countNumberOf(ChargerStatus.AVAILABLE);
        int chargingAfter =
                mgmt.countNumberOf(ChargerStatus.CHARGING);

        assertEquals(countBefore, countAfter);
        assertEquals(availableBefore, availableAfter);
        assertEquals(chargingBefore, chargingAfter);

        // Display results
        System.out.println("TEST FUNCTION 2:");
        System.out.println("Initial session count: " + countBefore);
        System.out.println("Expected session count: 2");
        System.out.println("Actual session count: " + countAfter);
        System.out.println("Available sessions: " + availableAfter);
        System.out.println("Charging sessions: " + chargingAfter);
        System.out.println();
    }

    @Test
    public void updateChargerStatusTestFunction1() {

        // Step 1: Instantiate management object
        EVChargerMgmt mgmt = new EVChargerMgmt();

        // Step 2: Instantiate charger sessions
        ChargerSession s1 = new ChargerSession(701);
        ChargerSession s2 = new ChargerSession(702);
        ChargerSession s3 = new ChargerSession(703);

        s2.setStatus(ChargerStatus.CHARGING);
        s3.setStatus(ChargerStatus.CHARGING);

        mgmt.addChargerSession(s1);
        mgmt.addChargerSession(s2);
        mgmt.addChargerSession(s3);

        // Step 3: Record initial state counts
        int chargingBefore =
                mgmt.countNumberOf(ChargerStatus.CHARGING);
        int faultedBefore =
                mgmt.countNumberOf(ChargerStatus.FAULTED);

        assertEquals(2, chargingBefore);
        assertEquals(0, faultedBefore);

        // Step 4: Update status and assert results
        mgmt.updateChargerStatus(702, ChargerStatus.FAULTED);

        int chargingAfter =
                mgmt.countNumberOf(ChargerStatus.CHARGING);
        int faultedAfter =
                mgmt.countNumberOf(ChargerStatus.FAULTED);

        assertEquals(1, chargingAfter);
        assertEquals(1, faultedAfter);
        assertEquals(3, mgmt.getSessionCount());

        // Verify individual session statuses
        assertEquals(ChargerStatus.AVAILABLE, s1.getStatus());
        assertEquals(ChargerStatus.FAULTED, s2.getStatus());
        assertEquals(ChargerStatus.CHARGING, s3.getStatus());

        // Display results
        System.out.println("TEST FUNCTION 3:");
        System.out.println("Initial charging count: " + chargingBefore);
        System.out.println("Expected charging count: 1");
        System.out.println("Actual charging count: " + chargingAfter);
        System.out.println("Expected faulted count: 1");
        System.out.println("Actual faulted count: " + faultedAfter);
        System.out.println("Session 702 status: " + s2.getStatus());
        System.out.println();
    }

    @Test
    public void updateChargerStatusTestFunction2() {

        // Step 1: Instantiate management object
        EVChargerMgmt mgmt = new EVChargerMgmt();

        // Step 2: Instantiate charger sessions
        ChargerSession s1 = new ChargerSession(801);
        ChargerSession s2 = new ChargerSession(802);
        ChargerSession s3 = new ChargerSession(803);

        s2.setStatus(ChargerStatus.COMPLETED);
        s3.setStatus(ChargerStatus.SUSPENDED);

        mgmt.addChargerSession(s1);
        mgmt.addChargerSession(s2);
        mgmt.addChargerSession(s3);

        // Step 3: Record initial state counts
        int countBefore = mgmt.getSessionCount();
        int availableBefore =
                mgmt.countNumberOf(ChargerStatus.AVAILABLE);
        int completedBefore =
                mgmt.countNumberOf(ChargerStatus.COMPLETED);
        int suspendedBefore =
                mgmt.countNumberOf(ChargerStatus.SUSPENDED);
        int offlineBefore =
                mgmt.countNumberOf(ChargerStatus.OFFLINE);

        assertEquals(3, countBefore);
        assertEquals(1, availableBefore);
        assertEquals(1, completedBefore);
        assertEquals(1, suspendedBefore);
        assertEquals(0, offlineBefore);

        // Step 4: Update nonexistent session and assert results
        mgmt.updateChargerStatus(999, ChargerStatus.OFFLINE);

        int countAfter = mgmt.getSessionCount();
        int availableAfter =
                mgmt.countNumberOf(ChargerStatus.AVAILABLE);
        int completedAfter =
                mgmt.countNumberOf(ChargerStatus.COMPLETED);
        int suspendedAfter =
                mgmt.countNumberOf(ChargerStatus.SUSPENDED);
        int offlineAfter =
                mgmt.countNumberOf(ChargerStatus.OFFLINE);

        assertEquals(countBefore, countAfter);
        assertEquals(availableBefore, availableAfter);
        assertEquals(completedBefore, completedAfter);
        assertEquals(suspendedBefore, suspendedAfter);
        assertEquals(offlineBefore, offlineAfter);

        // Verify individual session statuses
        assertEquals(ChargerStatus.AVAILABLE, s1.getStatus());
        assertEquals(ChargerStatus.COMPLETED, s2.getStatus());
        assertEquals(ChargerStatus.SUSPENDED, s3.getStatus());

        // Display results
        System.out.println("TEST FUNCTION 4:");
        System.out.println("Target session ID: 999");
        System.out.println("Initial session count: " + countBefore);
        System.out.println("Expected session count: 3");
        System.out.println("Actual session count: " + countAfter);
        System.out.println("Available sessions: " + availableAfter);
        System.out.println("Completed sessions: " + completedAfter);
        System.out.println("Suspended sessions: " + suspendedAfter);
        System.out.println("Offline sessions: " + offlineAfter);
        System.out.println();
    }
}

