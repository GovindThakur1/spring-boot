package com.govind.jpa.models.embeddeddemo;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderId implements Serializable {

    private String username;
    private LocalDateTime orderDate;

}
