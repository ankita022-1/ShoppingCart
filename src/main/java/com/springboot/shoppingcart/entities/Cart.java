package com.springboot.shoppingcart.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Cart {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int cId;
    private int totalPrice;
    private int totalQuantity;

    public Cart() {}

    public int getcId() {
        return cId;
    }

    public void setcId(int cId) {
        this.cId = cId;
    }

    public int getcPrice() {
        return totalPrice;
    }

    public void setcPrice(int TotalPrice) {
        this.totalPrice = TotalPrice;
    }

    public int getcQuantity() {
        return totalQuantity;
    }

    public void setcQuantity(int TotalQuantity) {
        this.totalQuantity = TotalQuantity;
    }

    @Override
    public String toString() {
        return "Cart{" +
                "cId=" + cId +
                ", cPrice=" + totalPrice +
                ", cQuantity=" + totalQuantity +
                '}';
    }
}
