package com.flashsale.flashsale;
//dodajemy importy po to aby program wiedział z kąd ma pobrać odpowiednie nazwy
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

//dodajemy repository aby Spring wiedział , że musi utworzyć obiekt tej klasy
@Repository
public class CheckoutRepository {
    private int id;
    private String sku;
    private int available_quantity;


    //tworzy pole, w którym repozytorium przechowa narzędzie do wykonywania SQL.
    private final JdbcTemplate jdbcTemplate;

    //to konstruktor, gdy Spring tworzy obiekt repozytorium, przekaże mu gotowy JdbcTemplate
    public CheckoutRepository(JdbcTemplate jdbcTemplate) {

        this.jdbcTemplate = jdbcTemplate;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public int getAvailable_quantity() {
        return available_quantity;
    }

    public void setAvailable_quantity(int available_quantity) {
        this.available_quantity = available_quantity;
    }


    public Integer getAvailableQuantity(String sku) {
        //użyj obiektu jdbcTemplate i wykonaj na nim metodę queryForObject
        return jdbcTemplate.queryForObject(
                "SELECT available_quantity FROM stock WHERE sku = ?", Integer.class, sku);
    }

    public Integer reserveOne(String sku){
        return jdbcTemplate.update(
                "UPDATE stock SET available_quantity=available_quantity -1 WHERE sku = ? AND available_quantity>0"
                ,sku);

    }

    //Optional<Integer> oznacza, że może zwórcic int ale może go też nie być
    public Optional<Integer> findOrderIdByRequestKey(String requestKey){
        List<Integer> orderId = jdbcTemplate.queryForList("SELECT id_order FROM orders WHERE request_key = ?", Integer.class, requestKey);

        if(orderId.isEmpty()){
            return Optional.empty();
        }
        return Optional.of(orderId.get(0));
    }

    public Integer createOrder(int stockId, String requestKey){
        return jdbcTemplate.queryForObject("INSERT INTO orders(stock_id,quantity, request_key) VALUES( ?, 1, ?) RETURNING id_order",
                Integer.class, stockId, requestKey);
    }

    public Integer getStockBySku(String sku){
        return jdbcTemplate.queryForObject("SELECT id FROM stock WHERE sku = ?", Integer.class, sku);
    }


}
