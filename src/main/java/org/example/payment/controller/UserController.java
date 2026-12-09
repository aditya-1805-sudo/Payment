package org.example.payment.controller;

import org.example.payment.models.Transaction;
import org.example.payment.models.User;
import org.example.payment.services.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
@RequestMapping("/payments")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService){
        this.userService=userService;
    }

    @PostMapping("/checkBalance")
    public BigDecimal checkBalance(@RequestParam Long Id){
        return userService.checkBalance(Id);
    }
    @PostMapping("/applyAmount")
    public Transaction applyAmount(Transaction transaction) throws IllegalAccessException {
        return userService.execute(transaction);
    }
}
