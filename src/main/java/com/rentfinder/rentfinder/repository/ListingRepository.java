package com.rentfinder.rentfinder.repository;

import com.rentfinder.rentfinder.model.Listing;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ListingRepository extends JpaRepository<Listing, Long> {

    List<Listing> findByActiveOrderByNeighborhoodAscPriceMonthlyAsc(boolean active);

    @Query("SELECT DISTINCT l.neighborhood FROM Listing l WHERE l.active = true ORDER BY l.neighborhood")
    List<String> findDistinctActiveNeighborhoods();
}
