package com.app.food.foodapp.order;

import com.app.food.foodapp.delivery.DeliveryPartner;
import com.app.food.foodapp.resturant.Resturant;

public class Order {
    private Resturant resturant;
    private DeliveryPartner deliveryPartner;

    public Order(Resturant resturant, DeliveryPartner deliveryPartner) {
        this.resturant = resturant;
        this.deliveryPartner = deliveryPartner;
    }

    public Resturant getResturant() {
        return resturant;
    }

    public void setResturant(Resturant resturant) {
        this.resturant = resturant;
    }

    public DeliveryPartner getDeliveryPartner() {
        return deliveryPartner;
    }

    public void setDeliveryPartner(DeliveryPartner deliveryPartner) {
        this.deliveryPartner = deliveryPartner;
    }

    public void processOrder() {
        System.out.println(resturant.prepareFood());
        System.out.println(deliveryPartner.deliverOrder());
    }
    public void addOrder() {
        System.out.println("Order added successfully");
        processOrder();
    }
}

