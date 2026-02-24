package org.example;

public class ReceiptWriter implements AutoCloseable {
    public ReceiptWriter() {}
    public void write_receipt(String receipt){
        if(receipt == null) {
            throw new ReceiptGenerationException("Receipt is null");
        }
        System.out.println("Writing receipt...");
    }
    @Override
    public void close() throws Exception {
        System.out.println("Automaticaly closing receipt...");
    }
}
