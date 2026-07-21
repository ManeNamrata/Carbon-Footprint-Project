package com.example.carbon_footprint.controller;

import com.example.carbon_footprint.dto.FootprintRequest;
import com.example.carbon_footprint.dto.FootprintResponse;
import com.example.carbon_footprint.service.FootprintService;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/footprint")
public class FootprintController {

    private final FootprintService service;

    public FootprintController(FootprintService service) {
        this.service = service;
    }

    @PostMapping("/calculate")
    public FootprintResponse calculate(@RequestBody FootprintRequest req) {
        return service.calculate(req);
    }
}
