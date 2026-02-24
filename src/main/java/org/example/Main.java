package org.example;

public class Main {
    static void main() {
//        try {
//            Order or = new Order("test.com", 123, 12345);
//        } catch (IllegalArgumentException e) {
//            System.out.println("Illegal order" + e.getMessage());
//        }
//        try {
//            Order or = new Order("test@.com", -123, 12345);
//        } catch (IllegalArgumentException e) {
//            System.out.println("Illegal order" + e.getMessage());
//        }
//        try {
//            Order or = new Order("test@.com", 123, -12345);
//        } catch (IllegalArgumentException e) {
//            System.out.println("Illegal order" + e.getMessage());
//        }
//        Order or = new Order("test@.com", 123, 12345);
//
   //          ReceiptService.generateReceipt(null);
            MySimpleLogger mySimpleLogger = MyLoggerFactory.getLogger(Main.class);
            mySimpleLogger.error("ERROR!");
            mySimpleLogger.info("INFO!");
            mySimpleLogger.warn("WARN!");
    }
}
