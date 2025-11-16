package com.tnsif.placementservice.repository;

import com.tnsif.placementservice.entity.Placement;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlacementRepository extends JpaRepository<Placement,Long> {
	
}
