package org.example.payment.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
public class Transaction extends BaseModel {
    @ManyToOne
    private User fromUser;
    @ManyToOne
    private User toUser;
    private BigDecimal amount;
    private TransactionType transactionType;
    private TransactionStatus transactionStatus;
    private String IdempotenceKey;

    public Transaction(Transaction transaction) {
        super();
    }

    public Transaction() {

    }
}
