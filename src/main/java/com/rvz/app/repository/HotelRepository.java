package com.rvz.app.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.rvz.app.entity.HotelInformation;

@Repository
public interface HotelRepository extends JpaRepository<HotelInformation, Long> {

	List<HotelInformation> findByHotelNameIgnoreCase(String hotelName);
	@Query("select h from HotelInformation h where lower(h.type) = lower(:type)")
	List<HotelInformation> findByTypeIgnoreCase(@Param("type") String type);

}
