package com.realestate.housing.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
@Table(name = "houses")
public class House {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = false)
    @Column(precision = 12, scale = 2)
    private BigDecimal price;

    @NotNull
    @Min(1)
    private Integer bedrooms;

    @NotBlank
    private String location;

    @NotBlank
    private String state;

    @NotBlank
    @Pattern(regexp = "\\d{5}")
    private String zipCode;

    @Enumerated(EnumType.STRING)
    private Status status = Status.AVAILABLE;

    private String description;

    public enum Status {
        AVAILABLE, PENDING, SOLD
    }

    // Constructors
    public House() {}

    public House(BigDecimal price, Integer bedrooms, String location, String state, String zipCode) {
        this.price = price;
        this.bedrooms = bedrooms;
        this.location = location;
        this.state = state;
        this.zipCode = zipCode;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public Integer getBedrooms() { return bedrooms; }
    public void setBedrooms(Integer bedrooms) { this.bedrooms = bedrooms; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getZipCode() { return zipCode; }
    public void setZipCode(String zipCode) { this.zipCode = zipCode; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}