package com.flashsale.flashsale;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class OrderController {

    private final CheckoutService service;

    public OrderController(CheckoutService service){
        this.service=service;
    }
    @PostMapping("/orders")
    public Integer placeOrder(@RequestBody PurchaseRequest request) {
        return service.purchase(request.sku(), request.requestKey());
    }

    public record PurchaseRequest(String sku, String requestKey){

    }

}

