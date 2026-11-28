package br.com.fredericoaraujo.desafio_aula_01.service;

import br.com.fredericoaraujo.desafio_aula_01.entity.Order;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final ShippingService shippingService;

    public OrderService(ShippingService shippingService) {
        this.shippingService = shippingService;
    }

    public double total(Order order) {
        double discountAmount = order.basic() * (order.discount() / 100);
        return (order.basic() - discountAmount) + shippingService.shipment(order);
    }
}
