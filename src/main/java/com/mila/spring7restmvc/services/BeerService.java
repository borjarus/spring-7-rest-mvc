package com.mila.spring7restmvc.services;

import com.mila.spring7restmvc.model.Beer;

import java.util.UUID;

public interface BeerService {
    Beer getBeerById(UUID id);
}
