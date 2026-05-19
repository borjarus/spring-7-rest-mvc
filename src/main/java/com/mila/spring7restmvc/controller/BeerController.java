package com.mila.spring7restmvc.controller;

import com.mila.spring7restmvc.model.Beer;
import com.mila.spring7restmvc.model.BeerStyle;
import com.mila.spring7restmvc.services.BeerService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;

import java.util.UUID;

@Slf4j
@AllArgsConstructor
@Controller
public class BeerController {
    private final BeerService beerService;

    public Beer getBeerById(UUID id) {
        log.debug("Get Beer by id - in controller ");
        return beerService.getBeerById(id);
    }
}
