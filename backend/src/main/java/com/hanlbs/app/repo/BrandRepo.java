package com.hanlbs.app.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hanlbs.app.model.Brands;

@Repository
public interface BrandRepo extends JpaRepository<Brands, Integer> {

}
