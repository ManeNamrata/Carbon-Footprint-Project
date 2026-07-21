package com.example.carbon_footprint.service;

import com.example.carbon_footprint.dto.FootprintRequest;
import com.example.carbon_footprint.dto.FootprintResponse;
import com.example.carbon_footprint.model.FootprintRecord;
import com.example.carbon_footprint.repository.FootprintRepository;
import org.springframework.stereotype.Service;

@Service
public class FootprintService {

    private final FootprintRepository repo;

    public FootprintService(FootprintRepository repo) {
        this.repo = repo;
    }

    public FootprintResponse calculate(FootprintRequest req) {

        double car = req.isHasCar() ? req.getCarDistance() * 0.21 : 0;
        double bike = req.isHasBike() ? req.getBikeDistance() * 0.05 : 0;
        double laptop = req.getLaptopHours() * 0.05;
        double mobile = req.getMobileHours() * 0.01;

        double daily = car + bike + laptop + mobile;
        double weekly = daily * 7;

        FootprintRecord r = new FootprintRecord();
        r.setUsername(req.getUsername());
        r.setHasCar(req.isHasCar());
        r.setCarDistance(req.getCarDistance());
        r.setHasBike(req.isHasBike());
        r.setBikeDistance(req.getBikeDistance());
        r.setLaptopHours(req.getLaptopHours());
        r.setMobileHours(req.getMobileHours());
        r.setDailyFootprint(daily);
        r.setWeeklyFootprint(weekly);

        repo.save(r);

        return new FootprintResponse(
                req.getUsername(),
                daily,
                weekly,
                "Calculation successful"
        );
    }
}
