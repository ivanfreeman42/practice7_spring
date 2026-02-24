package org.example;

import java.util.logging.Level;
import java.util.logging.Logger;

public class OrderService {
    private static Logger logger = Logger.getLogger(OrderService.class.getName());

    public static void checkout(Order order) {
        try{
            process(order);
            logger.log(Level.INFO, "Order processing succeeded");
        }catch (NullPointerException e){
            logger.log(Level.WARNING, "Order processing failed for order with id" + order.id() + "and eMail " + order.eMail());
            throw new OrderProcessingException(e.getMessage());
        }
    }
    private static void process(Order order){
        if(order == null){
            throw new NullPointerException("order is null");
        }
    }
}
