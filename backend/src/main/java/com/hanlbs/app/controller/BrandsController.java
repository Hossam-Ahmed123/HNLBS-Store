package com.hanlbs.app.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hanlbs.app.model.Brands;
import com.hanlbs.app.model.Category;
import com.hanlbs.app.service.BrandService;
import com.hanlbs.app.service.CategoryService;

import io.swagger.annotations.ApiOperation;

@RestController
@CrossOrigin
@RequestMapping("/brands")
public class BrandsController {
	private static final Logger logger = LoggerFactory.getLogger(BrandsController.class);

	@Autowired
	private BrandService service;

	

	@GetMapping("/getBrands")
	@ApiOperation(value = "List All Brands")

	public ResponseEntity<List<Brands>> getBrands() {

		if (logger.isDebugEnabled()) {
			logger.debug("Hello from Log4j 2 - num : {}");
		}

		// java 8 lambda, no need to check log level
		logger.debug("Hello from Log4j 2 - num : {}");

		return new ResponseEntity<>(service.getbrands(), HttpStatus.OK);
	}

}
