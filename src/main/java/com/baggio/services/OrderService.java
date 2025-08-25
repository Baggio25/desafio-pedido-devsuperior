package com.baggio.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baggio.entities.Order;

@Service
public class OrderService {
	
	@Autowired
	private ShippingService shippingService;
	
	public double total(Order order) {
		var discount = (order.getBasic() * (order.getDiscount() / 100));
		return order.getBasic() - discount + shippingService.shipment(order);
	}
	

}
