package com.realestate.housing.service;

import com.realestate.housing.entity.House;
import com.realestate.housing.repository.HouseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class HouseService {
    
    @Autowired
    private HouseRepository houseRepository;
    
    public List<House> getAllHouses() {
        return houseRepository.findAll();
    }
    
    public Optional<House> getHouseById(Long id) {
        return houseRepository.findById(id);
    }
    
    public House saveHouse(House house) {
        return houseRepository.save(house);
    }
    
    public void deleteHouse(Long id) {
        houseRepository.deleteById(id);
    }
    
    public List<House> searchHouses(String location, String state, String zipCode, 
                                  BigDecimal minPrice, BigDecimal maxPrice, Integer bedrooms) {
        return houseRepository.searchHouses(location, state, zipCode, minPrice, maxPrice, bedrooms);
    }
}