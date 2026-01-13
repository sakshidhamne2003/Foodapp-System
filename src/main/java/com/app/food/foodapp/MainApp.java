package com.app.food.foodapp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.app.food.foodapp.config.AppConfig;
import com.app.food.foodapp.delivery.DeliveryPartner;
import com.app.food.foodapp.order.Order;
import com.app.food.foodapp.resturant.Resturant;

public class MainApp{

    public static void main(String[] args) {

        ApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        Resturant resturant = context.getBean(Resturant.class);
        DeliveryPartner deliveryPartner = new DeliveryPartner();

        Order order = new Order(resturant, deliveryPartner);
        order.addOrder();
        order.getDeliveryPartner();

    }
}
