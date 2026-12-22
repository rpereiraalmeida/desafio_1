package com.devsuperior.desafio1.services;

import com.devsuperior.desafio1.entities.Order;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private final ShippingService shippingService;

    public OrderService(ShippingService shippingService) {
        this.shippingService = shippingService;
    }

    public double total(Order order){
        double discountAmount = order.getBasic() * (order.getDiscount()/100.0);
        return order.getBasic() - discountAmount + shippingService.shipment(order);
    }
}
