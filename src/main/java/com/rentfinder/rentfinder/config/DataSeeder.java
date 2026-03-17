package com.rentfinder.rentfinder.config;

import com.rentfinder.rentfinder.model.Listing;
import com.rentfinder.rentfinder.repository.ListingRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataSeeder implements ApplicationRunner {

    private final ListingRepository repo;

    public DataSeeder(ListingRepository repo) {
        this.repo = repo;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (repo.count() > 0) return;

        repo.saveAll(List.of(

            new Listing(
                "4876 Earles St \u2013 Upper Floor Suite",
                "East Vancouver",
                "4876 Earles St, Vancouver, BC",
                2300,
                "All utilities included",
                null, null, null,
                "Upper floor",
                "8 min walk to 29th Ave SkyTrain",
                "All utilities included, W/D in unit, renovated. No pets/smoking. 1-year lease required.",
                "Immediately",
                "7915247967",
                null
            ),

            new Listing(
                "3403 E 26th Ave \u2013 Renfrew-Collingwood Ground Level",
                "Renfrew-Collingwood",
                "3403 E 26th Ave, Vancouver, BC",
                2450,
                "All utilities included",
                3, "1", null,
                "Ground level",
                "10\u201315 min by bus to Joyce-Collingwood Station (bus 27); buses 25 & 27 along E 29th Ave & Rupert St",
                "All utilities included, private entrance, shared laundry. Available March 1, 2026. 1-year lease.",
                "March 1, 2026",
                "7917815193",
                null
            ),

            new Listing(
                "3576 E 29th Ave \u2013 3 Bedroom Suite",
                "East Vancouver",
                "3576 E 29th Ave, Vancouver, BC V5V 3R3",
                2450,
                "+ hydro only (tenant pays)",
                3, "2", 1000,
                "Suite",
                "10-min walk/transit to Joyce-Collingwood SkyTrain",
                "New paint, laminate flooring, private entrance, W/D in unit (own laundry). Available now or April 1.",
                "Now or April 1",
                "7921576191",
                null
            ),

            new Listing(
                "Near Rupert St & Kingsway \u2013 3 Bed 1.5 Bath",
                "Joyce-Collingwood",
                "Near Rupert St & Kingsway, Vancouver, BC",
                2500,
                "Utilities included (internet not included)",
                3, "1.5", 1000,
                "Above-ground",
                "15-min walk to Joyce-Collingwood SkyTrain; R4 Rupert bus 10 min walk",
                "Above-ground level, private entrance, W/D on site. No smoking. 1-year lease. Available mid-March or April 1.",
                "Mid-March or April 1",
                "7918497525",
                "https://www.google.com/maps/search/49.235934,-123.041771"
            ),

            new Listing(
                "Near Victoria Dr & E 41st Ave \u2013 Killarney Main Floor",
                "Killarney",
                "Near Victoria Drive & E 41st Ave, Vancouver, BC (Killarney)",
                2200,
                "+ utilities + WiFi (tenant pays separately)",
                3, "1", 1050,
                "Main floor (above-ground, not basement)",
                "Short walk + bus to Joyce-Collingwood SkyTrain (access to Metrotown); #41 bus at doorstep",
                "W/D available, hardwood floors, full kitchen with appliances, quiet street. 1 month deposit. No pets/smoking.",
                "Immediately",
                "7913321281",
                null
            ),

            new Listing(
                "3044 Clark Drive \u2013 Newly Renovated Main Floor",
                "Grandview-Woodland",
                "3044 Clark Drive near 14th Ave, Vancouver, BC (Grandview-Woodland)",
                2550,
                "Utilities included. Note: top floor unit also available at same price but utilities NOT included.",
                3, "1", 1007,
                "Main floor",
                "~12-min walk or bus to Nanaimo SkyTrain; close to Commercial Drive; 18-min walk to 99 bus at Commercial",
                "Newly renovated, new floors/windows/appliances, bright & nice kitchen. Available March 22. No pets/smoking.",
                "March 22",
                "7921307714",
                null
            ),

            new Listing(
                "Rupert & 41st Ave \u2013 3BR Upper Floor Suite",
                "Killarney",
                "Rupert Street & East 41st Ave, Vancouver, BC (Killarney)",
                2600,
                "Shared utilities",
                3, "1", null,
                "Upper floor",
                "Close to Joyce-Collingwood commercial strip; #26 bus at door \u2192 Joyce-Collingwood SkyTrain; R4 Rupert next to it",
                "Unfurnished, private upper floor, laundry on site, street parking. Family-friendly. 1-year lease. No pets/smoking.",
                "Immediately",
                "7919783315",
                null
            )

        ));
    }
}
