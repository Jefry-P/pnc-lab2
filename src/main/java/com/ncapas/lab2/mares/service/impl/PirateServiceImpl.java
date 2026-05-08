package com.ncapas.lab2.mares.service.impl;

import com.ncapas.lab2.mares.domain.entity.Pirate;
import com.ncapas.lab2.mares.repository.PirateRepository;
import com.ncapas.lab2.mares.service.PirateService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PirateServiceImpl implements PirateService {
    private final PirateRepository pirateRepository;


    @Override
    public void createPirate(Pirate pirate) {
        pirateRepository.save(pirate);
    }
    @Override
    public Pirate getPirateById(UUID id) {
        return pirateRepository.findById(id).orElse(null);
    }
    public List<Pirate> getAllPirates() {
        return pirateRepository.findAll();
    }
    @Override
    public void updatePirate(UUID id, Pirate pirate) {
        Pirate existPirate = pirateRepository.findById(id).orElse(null);
        existPirate.setName(pirate.getName());
        existPirate.setBounty(pirate.getBounty());
        existPirate.setCrew(pirate.getCrew());
        existPirate.setIsAlive(pirate.getIsAlive());
        pirateRepository.save(existPirate);
    }
    @Override
    public Pirate deletePirate(UUID id) {
        Pirate existPirate = pirateRepository.findById(id).orElse(null);
        pirateRepository.deleteById(id);
        return existPirate;
    }
}
