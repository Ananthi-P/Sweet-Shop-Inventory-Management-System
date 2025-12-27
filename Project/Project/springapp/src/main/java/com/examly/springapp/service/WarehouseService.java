package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.Warehouse;

public interface WarehouseService {

    Warehouse save(Warehouse warehouse);

    List<Warehouse> findAll();

    Warehouse GetById(int id);

    Warehouse Update(int id, Warehouse warehouse);

    List<Warehouse> GetWarehouseByLocationAndName(String location, String name);

    List<Warehouse> GetWarehouseByLocation(String location);
}

