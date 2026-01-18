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
import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {
    
    @Autowired
    private HouseService houseService;
    
    @Autowired
    private TourRequestService tourRequestService;
    
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        List<House> houses = houseService.getAllHouses();
        List<TourRequest> tourRequests = tourRequestService.getAllTourRequests();
        model.addAttribute("houses", houses);
        model.addAttribute("tourRequests", tourRequests);
        return "admin/dashboard";
    }
    
    @GetMapping("/houses")
    public String listHouses(Model model) {
        List<House> houses = houseService.getAllHouses();
        model.addAttribute("houses", houses);
        return "admin/houses";
    }
    
    @GetMapping("/houses/add")
    public String addHouseForm(Model model) {
        model.addAttribute("house", new House());
        return "admin/add-house";
    }
    
    @PostMapping("/houses/add")
    public String addHouse(@Valid @ModelAttribute House house, BindingResult result) {
        if (result.hasErrors()) {
            return "admin/add-house";
        }
        houseService.saveHouse(house);
        return "redirect:/admin/houses";
    }
    
    @GetMapping("/houses/edit/{id}")
    public String editHouseForm(@PathVariable Long id, Model model) {
        House house = houseService.getHouseById(id).orElse(null);
        if (house == null) {
            return "redirect:/admin/houses";
        }
        model.addAttribute("house", house);
        return "admin/edit-house";
    }
    
    @PostMapping("/houses/edit/{id}")
    public String editHouse(@PathVariable Long id, @Valid @ModelAttribute House house, BindingResult result) {
        if (result.hasErrors()) {
            return "admin/edit-house";
        }
        house.setId(id);
        houseService.saveHouse(house);
        return "redirect:/admin/houses";
    }
    
    @PostMapping("/houses/delete/{id}")
    public String deleteHouse(@PathVariable Long id) {
        houseService.deleteHouse(id);
        return "redirect:/admin/houses";
    }
    
    @PostMapping("/houses/updatePrice/{id}")
    public String updatePrice(@PathVariable Long id, @RequestParam("price") String priceStr) {
        try {
            House house = houseService.getHouseById(id).orElse(null);
            if (house != null) {
                house.setPrice(new java.math.BigDecimal(priceStr));
                houseService.saveHouse(house);
            }
        } catch (Exception e) {
            // Handle invalid price format
        }
        return "redirect:/admin/houses";
    }
}