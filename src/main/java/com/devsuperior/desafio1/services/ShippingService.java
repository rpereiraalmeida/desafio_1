package com.devsuperior.desafio1.services;

import com.devsuperior.desafio1.entities.Order;
import org.springframework.stereotype.Service;

@Service
public class ShippingService {

    public double shipment(Order order) {
        double basicValue = order.getBasic();

        if(basicValue < 100.00)
            return 20.00;
        if (basicValue >= 100.00 && basicValue < 200.00)
            return 12.00;
        return 0;
    }
}
