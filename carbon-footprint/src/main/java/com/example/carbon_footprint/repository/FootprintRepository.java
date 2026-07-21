package com.example.carbon_footprint.repository;

import com.example.carbon_footprint.model.FootprintRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FootprintRepository extends JpaRepository<FootprintRecord, Long> {
}
