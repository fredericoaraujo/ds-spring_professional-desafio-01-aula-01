package br.com.fredericoaraujo.desafio_aula_01.service;

import br.com.fredericoaraujo.desafio_aula_01.entity.Order;
import org.springframework.stereotype.Service;

@Service
public class ShippingService {

    public double shipment(Order order) {
        if (order.basic() < 100.0) {
            return 20.0;
        }
        if (order.basic() < 200.0) {
            return 12.0;
        }
        return 0.0;
    }
}
