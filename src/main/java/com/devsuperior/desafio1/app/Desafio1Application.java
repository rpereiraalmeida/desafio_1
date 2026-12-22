package com.devsuperior.desafio1.app;

import com.devsuperior.desafio1.services.OrderService;
import org.aspectj.weaver.ast.Or;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import com.devsuperior.desafio1.entities.Order;

import java.util.Locale;
import java.util.Scanner;

@SpringBootApplication
@ComponentScan({"com.devsuperior.desafio1"})
public class Desafio1Application implements CommandLineRunner {

    private final OrderService orderService;

    public Desafio1Application(OrderService orderService) {
	    this.orderService = orderService;
    }

    public static void main(String[] args) {

		SpringApplication.run(Desafio1Application.class, args);

	}

	@Override
	public void run(String... args) throws Exception {
		// Garante o uso do (.) como separador decimal na leitura
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		Integer code = sc.nextInt();
		Double basicValue = sc.nextDouble();
		Double discountAmount = sc.nextDouble();

		Order order = new Order(code, basicValue, discountAmount);


		System.out.println("Pedido código " + order.getCode());
		System.out.println("Valor total: " +  orderService.total(order));

		sc.close();
	}
}
