package com.rentfinder.rentfinder.model;

import jakarta.persistence.*;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Entity
@Table(name = "listings")
public class Listing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String neighborhood;

    private String address;

    @Column(nullable = false)
    private Integer priceMonthly;

    private String utilitiesDescription;

    private Integer bedrooms;

    private String bathrooms;

    private Integer squareFeet;

    private String floor;

    @Column(length = 500)
    private String nearestTransit;

    @Column(length = 1000)
    private String highlights;

    private String availableDate;

    private String craigslistId;

    private String mapsUrl;

    private boolean active = true;

    // --- Constructors ---

    public Listing() {}

    public Listing(String title, String neighborhood, String address, Integer priceMonthly,
                   String utilitiesDescription, Integer bedrooms, String bathrooms,
                   Integer squareFeet, String floor, String nearestTransit,
                   String highlights, String availableDate, String craigslistId, String mapsUrl) {
        this.title = title;
        this.neighborhood = neighborhood;
        this.address = address;
        this.priceMonthly = priceMonthly;
        this.utilitiesDescription = utilitiesDescription;
        this.bedrooms = bedrooms;
        this.bathrooms = bathrooms;
        this.squareFeet = squareFeet;
        this.floor = floor;
        this.nearestTransit = nearestTransit;
        this.highlights = highlights;
        this.availableDate = availableDate;
        this.craigslistId = craigslistId;
        this.mapsUrl = mapsUrl;
        this.active = true;
    }

    // --- Computed (transient) URL helpers ---

    @Transient
    public String getCraigslistUrl() {
        if (craigslistId == null || craigslistId.isBlank()) return "#";
        return "https://vancouver.craigslist.org/van/apa/d/listing/" + craigslistId + ".html";
    }

    @Transient
    public String getGoogleMapsUrl() {
        if (mapsUrl != null && !mapsUrl.isBlank()) return mapsUrl;
        if (address == null || address.isBlank()) return "#";
        return "https://www.google.com/maps/search/" + URLEncoder.encode(address, StandardCharsets.UTF_8);
    }

    // --- Getters & Setters ---

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getNeighborhood() { return neighborhood; }
    public void setNeighborhood(String neighborhood) { this.neighborhood = neighborhood; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public Integer getPriceMonthly() { return priceMonthly; }
    public void setPriceMonthly(Integer priceMonthly) { this.priceMonthly = priceMonthly; }

    public String getUtilitiesDescription() { return utilitiesDescription; }
    public void setUtilitiesDescription(String utilitiesDescription) { this.utilitiesDescription = utilitiesDescription; }

    public Integer getBedrooms() { return bedrooms; }
    public void setBedrooms(Integer bedrooms) { this.bedrooms = bedrooms; }

    public String getBathrooms() { return bathrooms; }
    public void setBathrooms(String bathrooms) { this.bathrooms = bathrooms; }

    public Integer getSquareFeet() { return squareFeet; }
    public void setSquareFeet(Integer squareFeet) { this.squareFeet = squareFeet; }

    public String getFloor() { return floor; }
    public void setFloor(String floor) { this.floor = floor; }

    public String getNearestTransit() { return nearestTransit; }
    public void setNearestTransit(String nearestTransit) { this.nearestTransit = nearestTransit; }

    public String getHighlights() { return highlights; }
    public void setHighlights(String highlights) { this.highlights = highlights; }

    public String getAvailableDate() { return availableDate; }
    public void setAvailableDate(String availableDate) { this.availableDate = availableDate; }

    public String getCraigslistId() { return craigslistId; }
    public void setCraigslistId(String craigslistId) { this.craigslistId = craigslistId; }

    public String getMapsUrl() { return mapsUrl; }
    public void setMapsUrl(String mapsUrl) { this.mapsUrl = mapsUrl; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
