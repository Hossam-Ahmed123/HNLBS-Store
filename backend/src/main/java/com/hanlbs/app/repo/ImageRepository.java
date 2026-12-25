package com.hanlbs.app.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.hanlbs.app.model.Images;

@Repository
public interface ImageRepository extends JpaRepository<Images, Long> {

	@Modifying
	@Transactional

	@Query(value = "delete FROM images  WHERE productid =:c_id", nativeQuery = true)

	void deleteImage(@Param("c_id") long id);

	@Query(value = "SELECT * FROM images u WHERE u.productid =:c_id", nativeQuery = true)

	List<Images> findProductId(@Param("c_id") long id);
}
