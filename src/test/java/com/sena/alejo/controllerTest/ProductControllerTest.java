package com.sena.alejo.controllerTest;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;

import com.sena.alejo.controller.ProductController;
import com.sena.alejo.dto.ProductDTO;
import com.sena.alejo.service.CategoryService;
import com.sena.alejo.service.ProductService;

@ExtendWith(MockitoExtension.class)
public class ProductControllerTest {
	
	@InjectMocks
	private ProductController productController;
	
	@Mock
	private ProductService productService;
	
	@Mock
	private CategoryService categoryService;
	
	@Mock
	private Model model;
	
	@Mock
	private BindingResult bindingResult;
	
	@Mock
	private RedirectAttributes attributes;

	/**
	 * PRUEBA 1: VISUALIZACIÓN DEL INVENTARIO
	 */
	@Test
	public void testGetAllProductsReturnsCorrectViewAndModel() {
		PageRequest pageRequest = PageRequest.of(0, 5);
		List<ProductDTO> productList = new ArrayList<>();
		productList.add(new ProductDTO(1L, "Punta de Anca", new BigDecimal("35000.00"), 20, "Corte premium de res", 1L));
		productList.add(new ProductDTO(2L, "Costilla de Cerdo", new BigDecimal("22000.00"), 15, "Costilla seleccionada", 1L));
		productList.add(new ProductDTO(3L, "Chorizo Antioqueño", new BigDecimal("12000.00"), 50, "Chorizo artesanal", 1L));
		
		Page<ProductDTO> productsPage = new PageImpl<>(productList, pageRequest, 3);
		
		when(productService.getAllProducts(pageRequest)).thenReturn(productsPage);
		
		String viewName = productController.getAllProduct(model, 0);
		
		assertEquals("product/list-product", viewName);
		verify(model, atLeastOnce()).addAttribute("products", productsPage);
	}
	
	/**
	 * PRUEBA 2: REGISTRO EXITOSO DE NUEVO PRODUCTO
	 */
	@Test
	public void testCreateProductSuccessfully() {
		ProductDTO newProduct = new ProductDTO();
		newProduct.setProductId(1L);
		newProduct.setName("Lomo Fino");
		newProduct.setDescription("Lomo de res tierno");
		newProduct.setPrice(new BigDecimal("45000.00"));
		newProduct.setStock(10);
		newProduct.setCategoryId(1L);
		
		when(bindingResult.hasErrors()).thenReturn(false);
		doNothing().when(productService).createProduct(newProduct);
		
		String redirectUrl = productController.postCreateProduct(newProduct, bindingResult, attributes, model);
		
		assertEquals("redirect:/product/list", redirectUrl);
		verify(productService, times(1)).createProduct(newProduct);
		verify(attributes, times(1)).addFlashAttribute("message", "Producto agregado con éxito!");
	}

}