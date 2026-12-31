package com.mapping;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;


@Entity
public class Product {
	
	@Id
	private int productId;
	private String productName;
	private String brand;
	private String category;
	private String modelNumber;
	private double price;
	private int quantity;
	private String color;
	private String description;
	private LocalDate manufactureDate;
	private LocalDate expiryDate;
	private String supplierName;
	private String supplierEmail;
	private String productStatus;
	private LocalDateTime createdAt;
	
	public Product() {
		super();
	}

	public Product(int productId, String productName, String brand, String category, String modelNumber, double price,
			int quantity, String color, String description, LocalDate manufactureDate, LocalDate expiryDate,
			String supplierName, String supplierEmail, String productStatus, LocalDateTime createdAt) {
		super();
		this.productId = productId;
		this.productName = productName;
		this.brand = brand;
		this.category = category;
		this.modelNumber = modelNumber;
		this.price = price;
		this.quantity = quantity;
		this.color = color;
		this.description = description;
		this.manufactureDate = manufactureDate;
		this.expiryDate = expiryDate;
		this.supplierName = supplierName;
		this.supplierEmail = supplierEmail;
		this.productStatus = productStatus;
		this.createdAt = createdAt;
	}

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getModelNumber() {
		return modelNumber;
	}

	public void setModelNumber(String modelNumber) {
		this.modelNumber = modelNumber;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public LocalDate getManufactureDate() {
		return manufactureDate;
	}

	public void setManufactureDate(LocalDate manufactureDate) {
		this.manufactureDate = manufactureDate;
	}

	public LocalDate getExpiryDate() {
		return expiryDate;
	}

	public void setExpiryDate(LocalDate expiryDate) {
		this.expiryDate = expiryDate;
	}

	public String getSupplierName() {
		return supplierName;
	}

	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}

	public String getSupplierEmail() {
		return supplierEmail;
	}

	public void setSupplierEmail(String supplierEmail) {
		this.supplierEmail = supplierEmail;
	}

	public String getProductStatus() {
		return productStatus;
	}

	public void setProductStatus(String productStatus) {
		this.productStatus = productStatus;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	@Override
	public String toString() {
		return "Product [productId=" + productId + ", productName=" + productName + ", brand=" + brand + ", category="
				+ category + ", modelNumber=" + modelNumber + ", price=" + price + ", quantity=" + quantity + ", color="
				+ color + ", description=" + description + ", manufactureDate=" + manufactureDate + ", expiryDate="
				+ expiryDate + ", supplierName=" + supplierName + ", supplierEmail=" + supplierEmail
				+ ", productStatus=" + productStatus + ", createdAt=" + createdAt + "]";
	}
	
	

}
