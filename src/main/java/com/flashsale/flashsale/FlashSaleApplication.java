package com.flashsale.flashsale;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class FlashSaleApplication {

    public static void main(String[] args) {
        SpringApplication.run(FlashSaleApplication.class, args);
    }


    // Bean mówi springowi aby wziął pod uwagę tę metodę podczas uruchamiania i zachował jej wynik
    @Bean
    //CommandLineRunner to jest typ zwracanej wartości(w tym przypadku jest to wykonanie zadaia)
    CommandLineRunner sprawdzPolaczenie(CheckoutRepository repository) {
        return args -> {
            Integer zapas = repository.getAvailableQuantity("iPhone16");
            System.out.println("Zapas iPhone16: " + zapas);
        };
    }
}
