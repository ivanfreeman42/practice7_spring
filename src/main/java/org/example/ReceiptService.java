package org.example;

public class ReceiptService {
    public static void generateReceipt(String receipt) {
        try (ReceiptWriter rw = new ReceiptWriter()){
            rw.write_receipt(receipt);
        }catch (ReceiptGenerationException e){
            System.out.println("Error writing receipt.");
        }catch (Exception e){
            System.out.println("Error closing receipt.");
        }
    }
}
