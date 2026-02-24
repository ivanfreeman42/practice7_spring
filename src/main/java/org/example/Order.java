package org.example;

public record Order(String eMail, int id, int totalCents) {
     public Order {
        if(id <= 0) throw new IllegalArgumentException("Illegal order id" + id );
        if(totalCents < 0) throw new IllegalArgumentException("Illegal total cents" + totalCents);
        if (eMail.indexOf('@') <= 0)  throw new IllegalArgumentException("Illegal email" + eMail);
         System.out.println("Order has been created: " + this.toString());
    }
    @Override
    public String toString() {
         return "Order with id " + id + ", total cents " + totalCents + ", eMail of the client: " + eMail;
    }
}
