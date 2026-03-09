package com.otto.product.services;

import java.util.List;
import java.util.Optional;

import com.otto.product.model.Product;
import com.otto.product.model.ProductRequest;
import com.otto.product.model.ProductResponse;

/**
 * Service interface for managing product business logic
 * @author Lokeswara Jangam
 *
 */

public interface ProductService {
	
	ProductResponse addProduct(ProductRequest product);
	void deleteProduct(String name);
	Optional<Product> getProduct(String id);
	List<Product> getAll();	
	ProductResponse updateProduct(String id,ProductRequest product);

}
