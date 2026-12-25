package com.hanlbs.app.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.OrderBy;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

 
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "orders_event")

public class OrderEvents {
	

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	Long id;
	@OrderBy("created_at ASC")
	java.sql.Timestamp created_at;
	String order_key;
	String status;
	

 
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getOrder_key() {
		return order_key;
	}

	public void setOrder_key(String order_key) {
		this.order_key = order_key;
	}

	public java.sql.Timestamp getCreated_at() {
		return created_at;
	}

	public void setCreated_at(java.sql.Timestamp created_at) {
		this.created_at = created_at;
	}
 

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {

		this.status = status;
	}

}
