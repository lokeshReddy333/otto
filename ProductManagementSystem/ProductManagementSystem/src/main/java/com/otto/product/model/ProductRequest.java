package com.otto.product.model;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * DTO(data transfer object) for receiving product information form the client
 * @author Lokeswara Jangam
 */
@Data
public class ProductRequest {

    private String name;
    private String description;
    private Double price;
    private Boolean available;


}
