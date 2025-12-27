// package com.examly.springapp.model;

// import jakarta.persistence.Entity;
// import jakarta.persistence.Id;

// @Entity
// public class StockMovement {

//     @Id
//     private Long movementId;
//     private Long productId;
//     private Long warehouseId;
//     private Integer quantity;
//     private String movementType;

//     // Default constructor required by JPA
//     public StockMovement() {
//     }

//     public Long getMovementId() {
//         return movementId;
//     }

//     public void setMovementId(Long movementId) {
//         this.movementId = movementId;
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

//     public String getMovementType() {
//         return movementType;
//     }

//     public void setMovementType(String movementType) {
//         this.movementType = movementType;
//     }
// }

package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
public class StockMovement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int stockMovementId;
}

