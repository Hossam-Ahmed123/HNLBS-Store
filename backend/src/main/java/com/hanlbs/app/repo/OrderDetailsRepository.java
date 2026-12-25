package com.hanlbs.app.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.hanlbs.app.model.cart.CartItem;
import com.hanlbs.app.model.cart.CartItemPK;
import com.hanlbs.app.model.orderdetails.OrderDetails;
import com.hanlbs.app.model.orderdetails.OrderDetailsPK;

@Repository
public interface OrderDetailsRepository extends JpaRepository<OrderDetails, OrderDetailsPK> {

	@Modifying
	@Transactional
	@Query(value = "update order_details set is_ordered = 1 , order_key = :key WHERE customer_id =:c_id", nativeQuery = true)
	int updateCartOrder(@Param("key") String key, @Param("c_id") long id);

	@Query(value = "select *  from order_details where  order_key =:key", nativeQuery = true)
	List<OrderDetails> findAllByOrderKey(@Param("key") String orderkey);

}
