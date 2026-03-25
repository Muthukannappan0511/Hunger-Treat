package com.rvz.app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.rvz.app.entity.FoodInformation;

@Repository
public interface FoodRepository extends JpaRepository<FoodInformation, Long> {

	@Query("select f from FoodInformation f where f.hotel.id = :hotelId")
	List<FoodInformation> findByHotelId(@Param("hotelId") Long hotelId);
	List<FoodInformation> findByItemNameContainingIgnoreCase(String name);

}
