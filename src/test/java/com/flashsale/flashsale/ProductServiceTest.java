package com.flashsale.flashsale;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ProductServiceTest {

    @Test
    void zmniejszIloscTowaru(){
        ProductInventory magazyn = new ProductInventory();

        magazyn.zmniejszilosc(3);

        assertEquals(7,magazyn.pobierzilosc());

    }
}
