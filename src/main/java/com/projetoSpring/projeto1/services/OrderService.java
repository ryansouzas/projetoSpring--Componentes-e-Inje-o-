package com.projetoSpring.projeto1.services;

import com.projetoSpring.projeto1.entity.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    @Autowired
    ShippingService shippingService;

    public double total(Order order){
        double discount = order.getDiscount() / 100.0;
        double basicWithDiscount = order.getBasic() - (order.getBasic() * discount);
        double freight = shippingService.shipment(order);

        return basicWithDiscount + freight;
    }
}
