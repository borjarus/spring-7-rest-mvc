package com.mila.spring7restmvc.controller;

import com.mila.spring7restmvc.model.Beer;
import com.mila.spring7restmvc.model.BeerStyle;
import com.mila.spring7restmvc.services.BeerService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@Slf4j
@AllArgsConstructor
@RestController
public class BeerController {
    private final BeerService beerService;

    @RequestMapping("/api/v1/beer")
    public List<Beer> listBeers() {
        log.debug("List Beers - in controller ");
        return beerService.listBeers();
    }

    public Beer getBeerById(UUID id) {
        log.debug("Get Beer by id - in controller ");
        return beerService.getBeerById(id);
    }
}
