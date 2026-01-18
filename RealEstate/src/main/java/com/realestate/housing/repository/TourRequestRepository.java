package com.realestate.housing.repository;

import com.realestate.housing.entity.TourRequest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TourRequestRepository extends JpaRepository<TourRequest, Long> {
}