package com.govind.springrest;

public record OrderRecord(
        String customerName,
        String productName,
        int quality
) {

}
