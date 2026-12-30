/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.stackhotel.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

/**
 *
 * @author asola
 */
@Entity
@Table(name = "Reservation")
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column
    private int amount;

    @Column
    private LocalDate StartDate;

    @Column
    private LocalDate endDate;

    @Column
    private float totalPrice;

    @ManyToOne()
    @JoinColumn(name = "room_num")
    private Room room;

    // @OneToMany(mappedBy = "reservation", cascade = CascadeType.ALL)
    // private List<Book> books = new ArrayList<Book>();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public LocalDate getStartDate() {
        return StartDate;
    }

    public void setStartDate(LocalDate startDate) {
        StartDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public float getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(float totalPrice) {
        this.totalPrice = totalPrice;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    // public List<Book> getBooks() {
    //     return books;
    // }

    // public void setBooks(List<Book> books) {
    //     this.books = books;
    // }

    public Reservation() {
    }

    // public Reservation(int id, int amount, LocalDate startDate, LocalDate endDate, float totalPrice, Room room,
    //         List<Book> books) {
    //     this.id = id;
    //     this.amount = amount;
    //     StartDate = startDate;
    //     this.endDate = endDate;
    //     this.totalPrice = totalPrice;
    //     this.room = room;
    //     this.books = books;
    // }

    // @Override
    // public String toString() {
    //     return "Reservation [id=" + id + ", amount=" + amount + ", StartDate=" + StartDate + ", endDate=" + endDate
    //             + ", totalPrice=" + totalPrice + ", room=" + room + ", books=" + books + "]";
    // }

    

}
