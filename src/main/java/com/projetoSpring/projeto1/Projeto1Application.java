package com.projetoSpring.projeto1;

import com.projetoSpring.projeto1.entity.Order;
import com.projetoSpring.projeto1.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;


import java.util.Scanner;

@SpringBootApplication
@ComponentScan({"com.projetoSpring.projeto1"})
public class Projeto1Application implements CommandLineRunner {


    public static void main(String[] args) {

        SpringApplication.run(Projeto1Application.class, args);
	}

    @Autowired
    OrderService orderService;

    @Override
    public void run(String... args) throws Exception {
        Order order = new Order(1034, 150.00 ,20.0);

        System.out.println("Pedido código: "+ order.getCode());
        System.out.println("Valor Total: "+ orderService.total(order));

        Order order2 = new Order(2282, 800.00, 10.0);
        System.out.println("Pedido código: "+ order2.getCode());
        System.out.println("Valor Total: "+ orderService.total(order2));

        Order order3 = new Order(1309, 95.90, 0.0);
        System.out.println("Pedido código: "+ order3.getCode());
        System.out.println("Valor Total: "+ orderService.total(order3));
    }
}
