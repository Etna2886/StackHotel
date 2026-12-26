/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package com.mycompany.stackhotel.model;

/**
 *
 * @author asola
 */
public enum RoomType {
    SINGLE("Single"),
    DOUBLE("Double"),
    TWIN("Twin"),
    TRIPLE("Triple"),
    FAMILY("Family"),
    STUDIO("Studio"),
    JUNIOR_SUITE("Junior Suite"),
    SUITE("Suite"),
    DELUXE("Deluxe"),
    PRESIDENTIAL_SUITE("Presidential Suite");

    private final String label;

    RoomType(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return label;
    }
}
