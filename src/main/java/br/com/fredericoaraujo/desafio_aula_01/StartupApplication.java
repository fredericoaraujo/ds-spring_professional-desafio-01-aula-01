package br.com.fredericoaraujo.desafio_aula_01;

import br.com.fredericoaraujo.desafio_aula_01.entity.Order;
import br.com.fredericoaraujo.desafio_aula_01.service.OrderService;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Locale;

@SpringBootApplication
public class StartupApplication implements CommandLineRunner {

    private final OrderService orderService;

    public StartupApplication(OrderService orderService) {
        this.orderService = orderService;
    }

    static void main(String[] args) {
        SpringApplication.run(StartupApplication.class, args);
    }

    @Override
    public void run(String @NonNull ... args) {

        Locale.setDefault(Locale.US);

        List<Order> orders = List.of(
            new Order(1034, 150.00, 20.0),
            new Order(2282, 800.00, 10.0),
            new Order(1309, 95.90, 0.0)
        );

        for (Order order : orders) {
            System.out.printf("Pedido código %d%n", order.code());
            System.out.printf("Valor total: R$ %.2f%n", orderService.total(order));
        }

    }
}
