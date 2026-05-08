package com.ncapas.lab2.mares.service;

import com.ncapas.lab2.mares.domain.entity.Pirate;

import java.util.List;
import java.util.UUID;

public interface PirateService {
    Pirate getPirateById(UUID id);
    void createPirate(Pirate pirate);
    List<Pirate> getAllPirates();
    public void updatePirate(UUID id, Pirate pirate);
    public Pirate deletePirate(UUID id);
}
