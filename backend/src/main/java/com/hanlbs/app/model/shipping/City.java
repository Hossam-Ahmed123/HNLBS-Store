package com.hanlbs.app.model.shipping;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.hanlbs.app.model.Brands;

@Entity
@Table(name = "city")
public class City {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String name;
	private double shippingFees;
	private boolean isActive;
	private boolean isAddBefore;
	private boolean edited;
	

	public boolean isEditBefore() {
		return edited;
	}

	public void setEditBefore(boolean isEditBefore) {
		this.edited = isEditBefore;
	}

	@ManyToOne
	@JoinColumn(name = "country_id")

	private Country country;

 
	 

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}



	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public boolean isActive() {
		return isActive;
	}

	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}

	public double getShippingFees() {
		return shippingFees;
	}

	public void setShippingFees(double shippingFees) {
		this.shippingFees = shippingFees;
	}

	@JsonIgnore
	public Country getCountry() {
		return country;
	}

	public void setCountry(Country country) {
		this.country = country;
	}

	public boolean isAddBefore() {
		return isAddBefore;
	}

	public void setAddBefore(boolean isAddBefore) {
		this.isAddBefore = isAddBefore;
	}
	
	
	
	
	
	

}
