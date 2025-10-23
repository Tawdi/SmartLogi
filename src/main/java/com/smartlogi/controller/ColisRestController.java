package com.smartlogi.controller;

import com.smartlogi.service.ColisService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/colis")
public class ColisRestController {

    ColisService colisService;

    public void setColisService(ColisService colisService) {
        this.colisService = colisService;
    }

}
