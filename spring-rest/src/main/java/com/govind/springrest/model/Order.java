package com.govind.springrest.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class Order {
    @JsonProperty("cname")
    private String customerName;
    private String productName;
    private int quantity;

}
