package com.realestate.housing.repository;

import com.realestate.housing.entity.House;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.math.BigDecimal;
import java.util.List;

public interface HouseRepository extends JpaRepository<House, Long> {
    
    @Query("SELECT h FROM House h WHERE " +
           "(:location IS NULL OR LOWER(h.location) LIKE LOWER(CONCAT('%', :location, '%'))) AND " +
           "(:state IS NULL OR LOWER(h.state) = LOWER(:state)) AND " +
           "(:zipCode IS NULL OR h.zipCode = :zipCode) AND " +
           "(:minPrice IS NULL OR h.price >= :minPrice) AND " +
           "(:maxPrice IS NULL OR h.price <= :maxPrice) AND " +
           "(:bedrooms IS NULL OR h.bedrooms = :bedrooms)")
    List<House> searchHouses(@Param("location") String location,
                           @Param("state") String state,
                           @Param("zipCode") String zipCode,
                           @Param("minPrice") BigDecimal minPrice,
                           @Param("maxPrice") BigDecimal maxPrice,
                           @Param("bedrooms") Integer bedrooms);
}