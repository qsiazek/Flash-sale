package com.flashsale.flashsale;



public class ProductService {

    // ten obiekt ma za zadanie połączyć klase ProductService z Productinventory
    private ProductInventory inventory;



        private boolean reserveProduct(int id, int quantity) {

            Product product = inventory.findProductsById(id);

            if (product != null) {
                if (quantity > 0) {
                    if (quantity <= product.getAvailability()) {
                        product.decreaseAvailibility(quantity);
                        return true;
                    } else {
                        return false;
                    }
                }
                else{
                    return false;
                }
            }
            else{
                return false;
            }

        }

}
