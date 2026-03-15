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

import com.sena.alejo.controller.CustomerController;
import com.sena.alejo.dto.CustomerDTO;
import com.sena.alejo.service.CustomerService;

@ExtendWith(MockitoExtension.class)
public class CustomerControllerTest {
	
	@InjectMocks
	private CustomerController customerController;
	
	@Mock
	private CustomerService customerService;
	
	@Mock
	private Model model;
	
	@Mock
	private BindingResult bindingResult;
	
	@Mock
	private RedirectAttributes attributes;
	
	/**
	 * Test 1: Verifica la lista de clientes frecuentes de la carnicería
	 */
	@Test
	public void testListCustomersReturnsCorrectViewAndModel() {
		PageRequest pageRequest = PageRequest.of(0, 5);
		List<CustomerDTO> customerList = new ArrayList<>();
		// Clientes de ejemplo para el sistema POS
		customerList.add(new CustomerDTO(1L, "Don", "Everardo", "3101234567", "everardo@carne.com", "Barrio Centro"));
		customerList.add(new CustomerDTO(2L, "Doña", "Martha", "3209876543", "martha@gmail.com", "Vereda El Carmen"));
		
		Page<CustomerDTO> customersPage = new PageImpl<>(customerList, pageRequest, 2);
		
		when(customerService.findAllDtosPages(pageRequest)).thenReturn(customersPage);
		
		String viewName = customerController.listCustomers(0, model);
		
		assertEquals("customer/list-customer", viewName, "Debe cargar la vista de lista de clientes");
		verify(model, atLeastOnce()).addAttribute("customers", customersPage);
		verify(customerService, times(1)).findAllDtosPages(any(PageRequest.class));
	}
	
	/**
	 * Test 2: Simula el registro de un cliente nuevo que llega a comprar
	 */
	@Test
	public void testCreateCustomerSuccessfully() {
		CustomerDTO newCustomer = new CustomerDTO();
		newCustomer.setCustomerId(10L);
		newCustomer.setFirstName("Pedro");
		newCustomer.setLastName("PicaPiedra");
		newCustomer.setEmail("pedro@asados.com");
		newCustomer.setTel("3154445566");
		newCustomer.setAddress("Avenida Principal #45");
		
		when(bindingResult.hasErrors()).thenReturn(false);
		doNothing().when(customerService).save(newCustomer);
		
		String redirectUrl = customerController.createCustomer(newCustomer, bindingResult, model, attributes);
		
		assertEquals("redirect:/customer/list", redirectUrl);
		verify(customerService, times(1)).save(newCustomer);
		verify(attributes, times(1)).addFlashAttribute("message", "Customer added successfully!");
	}
	
	/**
	 * Test 3: Verifica qué pasa si buscamos un cliente que nunca ha comprado
	 */
	@Test
	public void testUpdateCustomerNotFound() {
		Long nonExistentCustomerId = 999L;
		
		when(customerService.findById(nonExistentCustomerId)).thenReturn(null);
		
		String viewName = customerController.updateCustomer(nonExistentCustomerId, model);
		
		assertEquals("customer/edit-customer", viewName);
		verify(model, times(1)).addAttribute("customer", null);
	}
}