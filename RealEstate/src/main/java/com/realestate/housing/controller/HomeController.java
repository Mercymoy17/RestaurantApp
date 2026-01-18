package com.realestate.housing.controller;

import com.realestate.housing.entity.House;
import com.realestate.housing.entity.TourRequest;
import com.realestate.housing.service.HouseService;
import com.realestate.housing.service.TourRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.math.BigDecimal;
import java.util.List;

@Controller
public class HomeController {
    
    @Autowired
    private HouseService houseService;
    
    @Autowired
    private TourRequestService tourRequestService;
    
    @GetMapping("/")
    public String home(Model model) {
        List<House> houses = houseService.getAllHouses();
        model.addAttribute("houses", houses);
        return "index";
    }
    
    @GetMapping("/search")
    public String search(@RequestParam(required = false) String location,
                        @RequestParam(required = false) String state,
                        @RequestParam(required = false) String zipCode,
                        @RequestParam(required = false) BigDecimal minPrice,
                        @RequestParam(required = false) BigDecimal maxPrice,
                        @RequestParam(required = false) Integer bedrooms,
                        Model model) {
        List<House> houses = houseService.searchHouses(location, state, zipCode, minPrice, maxPrice, bedrooms);
        model.addAttribute("houses", houses);
        return "search-results";
    }
    
    @GetMapping("/house/{id}")
    public String houseDetails(@PathVariable Long id, Model model) {
        House house = houseService.getHouseById(id).orElse(null);
        if (house == null) {
            return "redirect:/";
        }
        model.addAttribute("house", house);
        model.addAttribute("tourRequest", new TourRequest());
        return "house-details";
    }
    
    @PostMapping("/tour-request")
    public String submitTourRequest(@Valid @ModelAttribute TourRequest tourRequest,
                                  BindingResult result, Model model) {
        if (result.hasErrors()) {
            House house = houseService.getHouseById(tourRequest.getHouse().getId()).orElse(null);
            model.addAttribute("house", house);
            return "house-details";
        }
        
        // Get the house and set it to the tour request
        House house = houseService.getHouseById(tourRequest.getHouse().getId()).orElse(null);
        if (house != null) {
            tourRequest.setHouse(house);
            tourRequestService.saveTourRequest(tourRequest);
        }
        
        return "redirect:/tour-success";
    }
    
    @GetMapping("/tour-success")
    public String tourSuccess() {
        return "tour-success";
    }
}