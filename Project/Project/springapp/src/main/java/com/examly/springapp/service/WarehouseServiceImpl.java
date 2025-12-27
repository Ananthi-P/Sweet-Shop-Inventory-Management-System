package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Warehouse;
import com.examly.springapp.repository.WarehouseRepo;

@Service
public class WarehouseServiceImpl implements WarehouseService {

    private final WarehouseRepo repo;

    public WarehouseServiceImpl(WarehouseRepo repo) {
        this.repo = repo;
    }

    @Override
    public Warehouse save(Warehouse warehouse) {
        return repo.save(warehouse);
    }

    @Override
    public List<Warehouse> findAll() {
        return repo.findAll();
    }

    @Override
    public Warehouse GetById(int id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public Warehouse Update(int id, Warehouse warehouse) {
        Warehouse existing = repo.findById(id).orElse(null);
        if (existing == null) {
            return null;
        }
        existing.setName(warehouse.getName());
        existing.setLocation(warehouse.getLocation());
        return repo.save(existing);
    }

    @Override
    public List<Warehouse> GetWarehouseByLocationAndName(String location, String name) {
        return repo.findByLocationAndName(location, name);
    }

    @Override
    public List<Warehouse> GetWarehouseByLocation(String location) {
        return repo.findByLocation(location);
    }
}

