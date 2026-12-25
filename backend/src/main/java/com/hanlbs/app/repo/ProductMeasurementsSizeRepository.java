package com.hanlbs.app.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.hanlbs.app.model.ProductMeasurementsSize;

@Repository
public interface ProductMeasurementsSizeRepository extends JpaRepository<ProductMeasurementsSize, Long> {

	@Modifying
	@Transactional
	@Query(value = "delete FROM product_measurements_size  WHERE productid =:c_id", nativeQuery = true)

	void deleteByProductID(@Param("c_id") long id);

}
