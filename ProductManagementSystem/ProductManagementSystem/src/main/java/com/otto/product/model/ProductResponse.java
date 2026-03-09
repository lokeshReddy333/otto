package com.otto.product.model;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;
/**
 * DTO(data transfer object) for receiving product information form the client
 * including system generated attributes
 * @author Lokeswara Jangam
 */
@Data
public class ProductResponse {
    private String id;
    private String name;
    private String description;
    private Double price;
    private Boolean available;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
