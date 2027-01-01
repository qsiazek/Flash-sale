package com.flashsale.flashsale;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class CheckoutService {

    private final CheckoutRepository repository;

    public CheckoutService(CheckoutRepository repository){
        this.repository = repository;
    }

    @Transactional
    public Integer purchase(String sku, String requestKey){
        Optional<Integer> orderId= repository.findOrderIdByRequestKey(requestKey);
        if(orderId.isPresent()){
            return orderId.get();
        }
        int updatedRows = repository.reserveOne(sku);
        if(updatedRows==0){
            throw new IllegalStateException("Produkt niedostępny");
        }

        int stockId = repository.getStockBySku(sku);
        return repository.createOrder(stockId, requestKey);
    }


}
