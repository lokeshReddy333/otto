package com.otto.product;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.otto.product.model.ProductRequest;
import com.otto.product.model.ProductResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.otto.product.advice.ProductNameNotFoundException;
import com.otto.product.advice.ProductPriceException;
import com.otto.product.model.Product;
import com.otto.product.repository.ProductRepository;
import com.otto.product.services.ProductServiceImpl;

/**
 * Unit test for ProductServiceImpl
 * Verifies business logic for product management, including
 * validation constraints and repository interactions
 * @author Lokeswara Jangam
 *
 */
public class ProductServiceImplTest {

	@Mock
	private ProductRepository productRepository;
	
	@InjectMocks
	private ProductServiceImpl productService;
	Product product;
	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
		product =new Product();
		product.setId("123");
		product.setName("mobile");
		product.setPrice(1000.0);
		
	}
	@Test
	void testAddProductSuccess() {
		
		when(productRepository.save(any(Product.class))).thenReturn(product);
		ProductResponse saveProduct = productService.addProduct(productRequestData(product));
		assertNotNull(saveProduct);
		assertEquals("mobile",saveProduct.getName());
	}
	@Test
	void testAddProuctNameEmpty() {
		product.setName("");
		assertThrows(ProductNameNotFoundException.class,()->{
			productService.addProduct(productRequestData(product));
		});
	}
	@Test
	void testAddProductPriceInvalid() {
		product.setPrice(-10.00);
		assertThrows(ProductPriceException.class,()->{
			productService.addProduct(productRequestData(product));
		});
	}
	@Test
	void testGetProduct() {
		when(productRepository.existsById("123")).thenReturn(true);
		when(productRepository.findById("123")).thenReturn(Optional.of(product));
		Optional<Product> result = productService.getProduct("123");
		assertTrue(result.isPresent());
		assertEquals("mobile", result.get().getName());
		
	}
	@Test
	void testDeleteProduct() {
		when(productRepository.existsById("123")).thenReturn(true);
		productService.deleteProduct("123");
		verify(productRepository,times(1)).deleteById("123");
	}
	
	@Test
	void testGetallProducts() {
		
		List<Product> productList =  new ArrayList<Product>();
		productList.add(product);
		when(productRepository.findAll()).thenReturn(productList);
		List<Product> result = productService.getAll();
		assertEquals(1, result.size());
		assertEquals("mobile",result.get(0).getName());
	}
	@Test
	void testUpdateProduct() {
		when(productRepository.existsById("123")).thenReturn(true);
		when(productRepository.save(any(Product.class))).thenReturn(product);
		ProductResponse updateProduct = productService.updateProduct("123", productRequestData(product));
		assertNotNull(updateProduct);
		assertEquals("mobile",product.getName());
	}
	private ProductRequest productRequestData(Product product){
		ProductRequest request =new ProductRequest();
		request.setName(product.getName());
		request.setDescription("AC");
		request.setAvailable(true);
		request.setPrice(product.getPrice());
		return request;
	}
}
