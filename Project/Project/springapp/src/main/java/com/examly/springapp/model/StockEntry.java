// package com.examly.springapp.model;

// import jakarta.persistence.Entity;
// import jakarta.persistence.Id;

// @Entity
// public class StockEntry {

//     @Id
//     private Long stockEntryId;
//     private Long productId;
//     private Long warehouseId;
//     private Integer quantity;

//     // Default constructor required by JPA
//     public StockEntry() {
//     }

//     public Long getStockEntryId() {
//         return stockEntryId;
//     }

//     public void setStockEntryId(Long stockEntryId) {
//         this.stockEntryId = stockEntryId;
//     }

//     public Long getProductId() {
//         return productId;
//     }

//     public void setProductId(Long productId) {
//         this.productId = productId;
//     }

//     public Long getWarehouseId() {
//         return warehouseId;
//     }

//     public void setWarehouseId(Long warehouseId) {
//         this.warehouseId = warehouseId;
//     }

//     public Integer getQuantity() {
//         return quantity;
//     }

//     public void setQuantity(Integer quantity) {
//         this.quantity = quantity;
//     }
// }

package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
public class StockEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int stockEntryId;
}

