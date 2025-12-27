package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Warehouse;
import com.examly.springapp.service.WarehouseService;

@RestController
@RequestMapping("/api/warehouses")
public class WarehouseController {

    private final WarehouseService wService;

    public WarehouseController(WarehouseService wService) {
        this.wService = wService;
    }

    @PostMapping
    public ResponseEntity<Warehouse> addWarehouse(@RequestBody Warehouse warehouse) {
        return new ResponseEntity<>(wService.save(warehouse), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Warehouse>> getAllWarehouse() {
        return ResponseEntity.ok(wService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Warehouse> getByWarehouseId(@PathVariable int id) {
        return ResponseEntity.ok(wService.GetById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Warehouse> updateWarehouse(
            @PathVariable int id,
            @RequestBody Warehouse warehouse) {

        Warehouse updated = wService.Update(id, warehouse);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/location/{location}")
    public ResponseEntity<?> getWarehousesByLocation(@PathVariable String location) {

        List<Warehouse> list = wService.GetWarehouseByLocation(location);

        if (list == null || list.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NO_CONTENT)
                    .body("No warehouses found at location: " + location);
        }

        return ResponseEntity.ok(list);
    }

    // ✅ THIS MUST RETURN LIST
    @GetMapping("/location/{location}/name/{name}")
    public ResponseEntity<List<Warehouse>> getWarehouseByLocationAndName(
            @PathVariable String location,
            @PathVariable String name) {

        return ResponseEntity.ok(
                wService.GetWarehouseByLocationAndName(location, name)
        );
    }
}

