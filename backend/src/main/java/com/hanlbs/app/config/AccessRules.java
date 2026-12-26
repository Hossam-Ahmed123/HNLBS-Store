package com.hanlbs.app.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import com.hanlbs.app.model.Customer;
import com.hanlbs.app.repo.CustomerRepository;

/**
 * Checks used in WebSecurityConfig so that a customer can only reach their own data.
 */
@Component("accessRules")
public class AccessRules {

	@Autowired
	private CustomerRepository customerRepo;

	public boolean isCustomer(Authentication authentication, String customerId) {
		Customer customer = currentCustomer(authentication);
		return customer != null && String.valueOf(customer.getId()).equals(customerId);
	}

	public boolean ownsShipping(Authentication authentication, String shippingId) {
		Customer customer = currentCustomer(authentication);
		return customer != null && customer.getShipping() != null
				&& String.valueOf(customer.getShipping().getId()).equals(shippingId);
	}

	private Customer currentCustomer(Authentication authentication) {
		return authentication == null ? null : customerRepo.findByEmail(authentication.getName());
	}
}
