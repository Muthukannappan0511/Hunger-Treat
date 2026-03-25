package com.rvz.app.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "food")
@JsonIgnoreProperties({"hotel"}) 
public class FoodInformation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String itemName;

    private String description;

    private double price;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hotel_id")
    @JsonBackReference(value = "hotel-food")
    private HotelInformation hotel;  // hotelId reference
    public FoodInformation(Long id, String itemName, String description, double price, HotelInformation hotel) {
		super();
		this.id = id;
		this.itemName = itemName;
		this.description = description;
		this.price = price;
		this.hotel = hotel;
	}

	public FoodInformation() {
		super();
	}

	public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public HotelInformation getHotel() { return hotel; }
    public void setHotel(HotelInformation hotel) { this.hotel = hotel; }
}