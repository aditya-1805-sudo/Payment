package org.example.payment.models;


import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
public class User extends BaseModel{
    private String userName;
    private BigDecimal balance;

}
