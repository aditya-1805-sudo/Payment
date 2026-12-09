package org.example.payment.services;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.example.payment.models.Transaction;
import org.example.payment.models.TransactionStatus;
import org.example.payment.models.TransactionType;
import org.example.payment.models.User;
import org.example.payment.repository.TransactionRepository;
import org.example.payment.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final TransactionRepository transactionRepository;
    public UserService(UserRepository userRepository,TransactionRepository transactionRepository){
        this.userRepository=userRepository;
        this.transactionRepository=transactionRepository;
    }

    @Transactional()
    public BigDecimal checkBalance(Long Id){
        User user=userRepository.getUserById(Id)
                .orElseThrow(()->new EntityNotFoundException("User not found:"+Id));
        return user.getBalance();
    }
    @Transactional public Transaction execute(Transaction transaction) throws IllegalAccessException {
        if(transaction.getAmount()==null || transaction.getAmount().compareTo(BigDecimal.ZERO)<=0)
        {
            throw new IllegalAccessException("Amount must be positive");
        }
        Optional<Transaction> tr=transactionRepository.findTransactionByIdempotenceKey(transaction.getIdempotenceKey());
        if(tr.isPresent()){
            return tr.get();
        }
        User user=userRepository.getByIdForUpdate(transaction.getFromUser().getId())
                .orElseThrow(()->new EntityNotFoundException("User not found:"+transaction.getFromUser().getId()));
        BigDecimal currenBalance=user.getBalance();
        TransactionType transactionType=transaction.getTransactionType();
        if(transactionType== TransactionType.DEBIT && currenBalance.compareTo(transaction.getAmount())<0){
            throw new IllegalAccessException("Insufficient Balance");
        }
        BigDecimal updatedBalance=transactionType== TransactionType.DEBIT
                ? currenBalance.subtract(transaction.getAmount())
                :currenBalance.add(transaction.getAmount());
        user.setBalance(updatedBalance);
        userRepository.save(user);
        transaction.setTransactionStatus(TransactionStatus.COMPLETE);
        return transactionRepository.save(transaction);

    }

}
