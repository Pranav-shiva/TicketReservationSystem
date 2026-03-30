/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vit.devops.macse639.ticketreservationsystem;

/**
 *
 * @author hp
 */
public class RailwayDatabase {
     private int id;

    public RailwayDatabase(int id) {
        this.id = id;
    }

    public void saveTicket(Ticket t) {
        System.out.println("Saved ticket: " + t.getTicketNo());
    }

    public void deleteTicket(Ticket t) {
        System.out.println("Deleted ticket: " + t.getTicketNo());
    }
}
