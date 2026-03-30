/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package vit.devops.macse639.ticketreservationsystem.test;
import vit.devops.macse639.ticketreservationsystem.*;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Micro
 */

public class TestCases {

    @Test
    public void testPassenger() {
        Passenger p = new Passenger("Pranav", 21, "India");
        assertNotNull(p);
    }

    @Test
    public void testTicket() {
        Ticket t = new Ticket(101, "Chennai", "Delhi", 1);
        assertEquals(101, t.getTicketNo());
    }

    @Test
    public void testPayment() {
        Payment p = new Payment(500);
        assertNotNull(p);   // UPDATED (no getAmount)
    }

    @Test
    public void testTrain() {
        Train t = new Train("Express", 101);
        assertNotNull(t);
    }

    @Test
    public void testClerk() {
        TicketClerk c = new TicketClerk("Smita", "Station A");
        assertNotNull(c);
    }
}
