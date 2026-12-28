package com.luiz.dscommerce.entities;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_order_item")
public class OrderItem {

    @EmbeddedId
    private OrderItemPK id = new OrderItemPK();
    private Double price;
    private  Integer quantity;

    public OrderItem(Products products, Order order, Double price, Integer quantity) {
        id.setProducts(products);
        id.setOrder(order);
        this.price = price;
        this.quantity = quantity;
    }

    public Products getProducts() {
        return id.getProducts();
    }

    public void setProducts(Products products) {
        id.setProducts(products);
    }

    public Order getOrder() {
        return id.getOrder();
    }

    public void setOrder(Order order) {
        id.setOrder(order);
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

}
