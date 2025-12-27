// package com.examly.springapp.model;

// import jakarta.persistence.Entity;
// import jakarta.persistence.Id;

// @Entity
// public class Warehouse {

//     @Id
//     private Long warehouseId;
//     private String name;
//     private String location;

//     public Warehouse() {
//         //
//     }

//     public Long getWarehouseId() {
//         return warehouseId;
//     }

//     public void setWarehouseId(Long warehouseId) {
//         this.warehouseId = warehouseId;
//     }

//     public String getName() {
//         return name;
//     }

//     public void setName(String name) {
//         this.name = name;
//     }

//     public String getLocation() {
//         return location;
//     }

//     public void setLocation(String location) {
//         this.location = location;
//     }
// }

package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
public class Warehouse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int warehouseId;

    private String name;
    private String location;

    public Warehouse() {}

    public int getWarehouseId() {
        return warehouseId;
    }

    public void setWarehouseId(int warehouseId) {
        this.warehouseId = warehouseId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}

