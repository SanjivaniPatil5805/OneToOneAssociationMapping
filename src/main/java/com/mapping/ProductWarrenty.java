package com.mapping;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class ProductWarrenty {
	
	@Id
	private int warrantyId;
	private String warrantyNumber;
	private String warrantyType;
	private int warrantyPeriod;
	private LocalDate warrantyStartDate;
	private LocalDate warrantyEndDate;
	private String coverageDetails;
	private String termsConditions;
	private String serviceCenter;
	private String serviceContact;
	private boolean replacementAvailable;
	private boolean repairAvailable;
	private String warrantyStatus;
	private LocalDateTime registeredAt;
	
	@JoinColumn(name = "productId")
	@OneToOne
	private Product product;
	
	public ProductWarrenty() {
		super();
	}

	public ProductWarrenty(int warrantyId, String warrantyNumber, String warrantyType, int warrantyPeriod,
			LocalDate warrantyStartDate, LocalDate warrantyEndDate, String coverageDetails, String termsConditions,
			String serviceCenter, String serviceContact, boolean replacementAvailable, boolean repairAvailable,
			String warrantyStatus, LocalDateTime registeredAt, Product product) {
		super();
		this.warrantyId = warrantyId;
		this.warrantyNumber = warrantyNumber;
		this.warrantyType = warrantyType;
		this.warrantyPeriod = warrantyPeriod;
		this.warrantyStartDate = warrantyStartDate;
		this.warrantyEndDate = warrantyEndDate;
		this.coverageDetails = coverageDetails;
		this.termsConditions = termsConditions;
		this.serviceCenter = serviceCenter;
		this.serviceContact = serviceContact;
		this.replacementAvailable = replacementAvailable;
		this.repairAvailable = repairAvailable;
		this.warrantyStatus = warrantyStatus;
		this.registeredAt = registeredAt;
		this.product = product;
	}

	public int getWarrantyId() {
		return warrantyId;
	}

	public void setWarrantyId(int warrantyId) {
		this.warrantyId = warrantyId;
	}

	public String getWarrantyNumber() {
		return warrantyNumber;
	}

	public void setWarrantyNumber(String warrantyNumber) {
		this.warrantyNumber = warrantyNumber;
	}

	public String getWarrantyType() {
		return warrantyType;
	}

	public void setWarrantyType(String warrantyType) {
		this.warrantyType = warrantyType;
	}

	public int getWarrantyPeriod() {
		return warrantyPeriod;
	}

	public void setWarrantyPeriod(int warrantyPeriod) {
		this.warrantyPeriod = warrantyPeriod;
	}

	public LocalDate getWarrantyStartDate() {
		return warrantyStartDate;
	}

	public void setWarrantyStartDate(LocalDate warrantyStartDate) {
		this.warrantyStartDate = warrantyStartDate;
	}

	public LocalDate getWarrantyEndDate() {
		return warrantyEndDate;
	}

	public void setWarrantyEndDate(LocalDate warrantyEndDate) {
		this.warrantyEndDate = warrantyEndDate;
	}

	public String getCoverageDetails() {
		return coverageDetails;
	}

	public void setCoverageDetails(String coverageDetails) {
		this.coverageDetails = coverageDetails;
	}

	public String getTermsConditions() {
		return termsConditions;
	}

	public void setTermsConditions(String termsConditions) {
		this.termsConditions = termsConditions;
	}

	public String getServiceCenter() {
		return serviceCenter;
	}

	public void setServiceCenter(String serviceCenter) {
		this.serviceCenter = serviceCenter;
	}

	public String getServiceContact() {
		return serviceContact;
	}

	public void setServiceContact(String serviceContact) {
		this.serviceContact = serviceContact;
	}

	public boolean isReplacementAvailable() {
		return replacementAvailable;
	}

	public void setReplacementAvailable(boolean replacementAvailable) {
		this.replacementAvailable = replacementAvailable;
	}

	public boolean isRepairAvailable() {
		return repairAvailable;
	}

	public void setRepairAvailable(boolean repairAvailable) {
		this.repairAvailable = repairAvailable;
	}

	public String getWarrantyStatus() {
		return warrantyStatus;
	}

	public void setWarrantyStatus(String warrantyStatus) {
		this.warrantyStatus = warrantyStatus;
	}

	public LocalDateTime getRegisteredAt() {
		return registeredAt;
	}

	public void setRegisteredAt(LocalDateTime registeredAt) {
		this.registeredAt = registeredAt;
	}

	public Product getProduct() {
		return product;
	}

	public void setProduct(Product product) {
		this.product = product;
	}

	@Override
	public String toString() {
		return "ProductWarrenty [warrantyId=" + warrantyId + ", warrantyNumber=" + warrantyNumber + ", warrantyType="
				+ warrantyType + ", warrantyPeriod=" + warrantyPeriod + ", warrantyStartDate=" + warrantyStartDate
				+ ", warrantyEndDate=" + warrantyEndDate + ", coverageDetails=" + coverageDetails + ", termsConditions="
				+ termsConditions + ", serviceCenter=" + serviceCenter + ", serviceContact=" + serviceContact
				+ ", replacementAvailable=" + replacementAvailable + ", repairAvailable=" + repairAvailable
				+ ", warrantyStatus=" + warrantyStatus + ", registeredAt=" + registeredAt + ", product=" + product
				+ "]";
	}

}
