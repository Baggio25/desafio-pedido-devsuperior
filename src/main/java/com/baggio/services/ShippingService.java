package com.baggio.services;

import org.springframework.stereotype.Service;

import com.baggio.entities.Order;

@Service
public class ShippingService {

	
	public double shipment(Order order) {
		double result = 0.0;
		
		if (order.getBasic() < 100) {
			result = 20;
		} else if ((order.getBasic() >= 100) && (order.getBasic() < 200)) {
			result = 12;
		} 
		
		return result;
	}
	
}
