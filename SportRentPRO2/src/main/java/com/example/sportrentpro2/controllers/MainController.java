package com.example.sportrentpro2.controllers;

import com.example.sportrentpro2.entities.*;
import com.example.sportrentpro2.repositories.*;
import com.example.sportrentpro2.services.CustomerService;
import com.example.sportrentpro2.services.RentalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
public class MainController {

    @Autowired private EquipmentRepository equipmentRepo;
    @Autowired private BranchRepository branchRepo;
    @Autowired private CategoryRepository categoryRepo;
    @Autowired private ReviewRepository reviewRepo;
    @Autowired private EquipmentItemRepository equipmentItemRepo;
    @Autowired private CustomerRepository customerRepo;
    @Autowired private RentalRepository rentalRepo;
    @Autowired private CustomerService customerService;
    @Autowired private RentalService rentalService;

    // ---- Dashboard ----
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("items", equipmentRepo.findAll());
        model.addAttribute("branches", branchRepo.findAll());
        model.addAttribute("reviews", reviewRepo.findAll());
        model.addAttribute("customerCount", customerRepo.count());
        model.addAttribute("rentalCount", rentalRepo.count());
        model.addAttribute("equipmentCount", equipmentRepo.count());
        model.addAttribute("availableCount", equipmentItemRepo.findAll().stream().filter(EquipmentItem::isFunctional).count());
        return "dashboard";
    }

    // ---- Equipment ----
    @GetMapping("/equipment")
    public String equipment(Model model) {
        model.addAttribute("items", equipmentRepo.findAll());
        model.addAttribute("categories", categoryRepo.findAll());
        model.addAttribute("newEquipment", new Equipment());
        return "equipment";
    }

    @GetMapping("/add-equipment")
    public String showAddEquipment(Model model) {
        model.addAttribute("newEquipment", new Equipment());
        model.addAttribute("categories", categoryRepo.findAll());
        return "add-equipment";
    }

    @PostMapping("/save-equipment")
    public String saveEquipment(@ModelAttribute("newEquipment") Equipment equipment,
                                 @RequestParam(required = false) Long categoryId) {
        if (categoryId != null) {
            categoryRepo.findById(categoryId).ifPresent(equipment::setCategory);
        }
        equipmentRepo.save(equipment);
        return "redirect:/equipment";
    }

    @PostMapping("/delete-equipment/{id}")
    public String deleteEquipment(@PathVariable Long id) {
        equipmentRepo.deleteById(id);
        return "redirect:/equipment";
    }

    // ---- Equipment Items ----
    @GetMapping("/equipment-items")
    public String equipmentItems(Model model) {
        model.addAttribute("equipmentItems", equipmentItemRepo.findAll());
        model.addAttribute("equipmentList", equipmentRepo.findAll());
        model.addAttribute("branches", branchRepo.findAll());
        model.addAttribute("newItem", new EquipmentItem());
        return "equipment-items";
    }

    @PostMapping("/save-equipment-item")
    public String saveEquipmentItem(@RequestParam String serialNumber,
                                     @RequestParam Long equipmentId,
                                     @RequestParam(required = false) Long branchId) {
        EquipmentItem item = new EquipmentItem();
        item.setSerialNumber(serialNumber);
        equipmentRepo.findById(equipmentId).ifPresent(item::setEquipment);
        if (branchId != null) branchRepo.findById(branchId).ifPresent(item::setBranch);
        equipmentItemRepo.save(item);
        return "redirect:/equipment-items";
    }

    @PostMapping("/delete-equipment-item/{id}")
    public String deleteEquipmentItem(@PathVariable Long id) {
        equipmentItemRepo.deleteById(id);
        return "redirect:/equipment-items";
    }

    // ---- Customers ----
    @GetMapping("/customers")
    public String customers(Model model) {
        model.addAttribute("customers", customerService.getAllCustomers());
        model.addAttribute("newCustomer", new Customer());
        return "customers";
    }

    @PostMapping("/save-customer")
    public String saveCustomer(@ModelAttribute("newCustomer") Customer customer) {
        customerService.saveCustomer(customer);
        return "redirect:/customers";
    }

    @PostMapping("/delete-customer/{id}")
    public String deleteCustomer(@PathVariable Long id) {
        customerService.deleteCustomer(id);
        return "redirect:/customers";
    }

    // ---- Rentals ----
    @GetMapping("/rentals")
    public String rentals(Model model) {
        model.addAttribute("rentals", rentalService.getAllRentals());
        model.addAttribute("customers", customerRepo.findAll());
        model.addAttribute("availableItems", equipmentItemRepo.findAll()
                .stream().filter(EquipmentItem::isFunctional).toList());
        model.addAttribute("today", LocalDate.now().toString());
        model.addAttribute("tomorrow", LocalDate.now().plusDays(1).toString());
        return "rentals";
    }

    @PostMapping("/create-rental")
    public String createRental(
            @RequestParam Long customerId,
            @RequestParam Long equipmentItemId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateFrom,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateTo) {
        rentalService.createRental(customerId, equipmentItemId, dateFrom, dateTo);
        return "redirect:/rentals";
    }

    @PostMapping("/return-rental/{id}")
    public String returnRental(@PathVariable Long id) {
        rentalService.returnRental(id);
        return "redirect:/rentals";
    }

    // ---- Reviews ----
    @GetMapping("/reviews")
    public String reviews(Model model) {
        model.addAttribute("reviews", reviewRepo.findAll());
        model.addAttribute("equipmentList", equipmentRepo.findAll());
        model.addAttribute("customers", customerRepo.findAll());
        model.addAttribute("newReview", new Review());
        return "reviews";
    }

    @PostMapping("/save-review")
    public String saveReview(@RequestParam int stars,
                              @RequestParam String comment,
                              @RequestParam Long equipmentId,
                              @RequestParam Long customerId) {
        Review review = new Review();
        review.setStars(stars);
        review.setComment(comment);
        equipmentRepo.findById(equipmentId).ifPresent(review::setEquipment);
        customerRepo.findById(customerId).ifPresent(review::setCustomer);
        reviewRepo.save(review);
        return "redirect:/reviews";
    }

    @PostMapping("/delete-review/{id}")
    public String deleteReview(@PathVariable Long id) {
        reviewRepo.deleteById(id);
        return "redirect:/reviews";
    }

    // ---- Branches ----
    @GetMapping("/branches")
    public String branches(Model model) {
        model.addAttribute("branches", branchRepo.findAll());
        model.addAttribute("newBranch", new Branch());
        return "branches";
    }

    @PostMapping("/save-branch")
    public String saveBranch(@ModelAttribute("newBranch") Branch branch) {
        branchRepo.save(branch);
        return "redirect:/branches";
    }

    @PostMapping("/delete-branch/{id}")
    public String deleteBranch(@PathVariable Long id) {
        branchRepo.deleteById(id);
        return "redirect:/branches";
    }
}
