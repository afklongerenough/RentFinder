package com.rentfinder.rentfinder.service;

import com.rentfinder.rentfinder.model.Listing;
import com.rentfinder.rentfinder.repository.ListingRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class ListingService {

    private final ListingRepository repo;

    public ListingService(ListingRepository repo) {
        this.repo = repo;
    }

    public List<Listing> getAllActiveListings() {
        return repo.findByActiveOrderByNeighborhoodAscPriceMonthlyAsc(true);
    }

    public LinkedHashMap<String, List<Listing>> getListingsGroupedByNeighborhood() {
        List<Listing> all = repo.findByActiveOrderByNeighborhoodAscPriceMonthlyAsc(true);
        LinkedHashMap<String, List<Listing>> grouped = new LinkedHashMap<>();
        for (Listing l : all) {
            grouped.computeIfAbsent(l.getNeighborhood(), k -> new ArrayList<>()).add(l);
        }
        return grouped;
    }

    public Listing getListingById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Listing not found: " + id));
    }

    public Listing save(Listing listing) {
        listing.setActive(true);
        return repo.save(listing);
    }

    public Listing update(Long id, Listing form) {
        Listing existing = getListingById(id);
        existing.setTitle(form.getTitle());
        existing.setNeighborhood(form.getNeighborhood());
        existing.setAddress(form.getAddress());
        existing.setPriceMonthly(form.getPriceMonthly());
        existing.setUtilitiesDescription(form.getUtilitiesDescription());
        existing.setBedrooms(form.getBedrooms());
        existing.setBathrooms(form.getBathrooms());
        existing.setSquareFeet(form.getSquareFeet());
        existing.setFloor(form.getFloor());
        existing.setNearestTransit(form.getNearestTransit());
        existing.setHighlights(form.getHighlights());
        existing.setAvailableDate(form.getAvailableDate());
        existing.setCraigslistId(form.getCraigslistId());
        existing.setMapsUrl(form.getMapsUrl());
        return repo.save(existing);
    }

    public void softDelete(Long id) {
        Listing listing = getListingById(id);
        listing.setActive(false);
        repo.save(listing);
    }

    public List<String> getNeighborhoods() {
        return repo.findDistinctActiveNeighborhoods();
    }
}
