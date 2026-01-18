package com.realestate.housing.service;

import com.realestate.housing.entity.TourRequest;
import com.realestate.housing.repository.TourRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TourRequestService {
    
    @Autowired
    private TourRequestRepository tourRequestRepository;
    
    public TourRequest saveTourRequest(TourRequest tourRequest) {
        return tourRequestRepository.save(tourRequest);
    }
    
    public List<TourRequest> getAllTourRequests() {
        return tourRequestRepository.findAll();
    }
}