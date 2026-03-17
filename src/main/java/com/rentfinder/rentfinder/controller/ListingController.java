package com.rentfinder.rentfinder.controller;

import com.rentfinder.rentfinder.model.Listing;
import com.rentfinder.rentfinder.service.ListingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ListingController {

    private final ListingService service;

    public ListingController(ListingService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/listings";
    }

    @GetMapping("/listings")
    public String index(Model model) {
        model.addAttribute("groupedListings", service.getListingsGroupedByNeighborhood());
        model.addAttribute("totalCount", service.getAllActiveListings().size());
        return "index";
    }

    // IMPORTANT: /listings/new must be declared before /listings/{id}
    @GetMapping("/listings/new")
    public String newForm(Model model) {
        model.addAttribute("listing", new Listing());
        return "form";
    }

    @PostMapping("/listings")
    public String create(@ModelAttribute Listing listing) {
        service.save(listing);
        return "redirect:/listings";
    }

    @GetMapping("/listings/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("listing", service.getListingById(id));
        return "detail";
    }

    @GetMapping("/listings/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("listing", service.getListingById(id));
        return "form";
    }

    @PostMapping("/listings/{id}")
    public String update(@PathVariable Long id, @ModelAttribute Listing listing) {
        service.update(id, listing);
        return "redirect:/listings/" + id;
    }

    @PostMapping("/listings/{id}/delete")
    public String delete(@PathVariable Long id) {
        service.softDelete(id);
        return "redirect:/listings";
    }
}
