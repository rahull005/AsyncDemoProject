package com.example.AsyncCommunication_Project.service;

import com.example.AsyncCommunication_Project.entities.Order;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class PaymentService {
    public void processPayment(Order order) throws InterruptedException {
        log.info("Intiating the Payment Processing with the product id :"+order.getProductId());

        Thread.sleep(1000);

        log.info("Completed the payment for the product with Id :"+order.getProductId());

    }
}
