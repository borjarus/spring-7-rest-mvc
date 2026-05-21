package com.mila.spring7restmvc.services;

import com.mila.spring7restmvc.model.Beer;

import java.util.List;
import java.util.UUID;

public interface BeerService {
    List<Beer> listBeers();
    Beer getBeerById(UUID id);

    Beer saveNewBeer(Beer beer);

    void updateBeer(UUID beerId, Beer beer);
}
