package com.projetoSpring.projeto1.services;

import com.projetoSpring.projeto1.entity.Order;
import org.springframework.stereotype.Service;

@Service
public class ShippingService {

    public double shipment(Order order){
        double freight;

        if (order.getBasic() < 100){
            freight = 20;
        } else if (order.getBasic() < 200) {
            freight = 12;

        }
        else freight = 0.0;
        return freight;
    }
}
