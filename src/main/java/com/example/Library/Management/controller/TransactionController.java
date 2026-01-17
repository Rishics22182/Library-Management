package com.example.Library.Management.controller;

import com.example.Library.Management.exception.BookNotFoundException;
import com.example.Library.Management.exception.CardNotFoundException;
import com.example.Library.Management.exception.TransactionNotFoundException;
import com.example.Library.Management.model.Transaction;
import com.example.Library.Management.service.TransactionServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("transactions")
public class TransactionController {
    @Autowired
    TransactionServiceImpl transactionService;

    @PostMapping("/add/{cardId}/{bookId}")
    public ResponseEntity<String> issueBook(@PathVariable int cardId,@PathVariable int bookId){
        try {
            String msg = transactionService.issueBook(cardId, bookId);
            return ResponseEntity.status(HttpStatus.CREATED).body(msg);
        } catch (CardNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Card NOT FOUND");
        } catch (BookNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Book NOT FOUND");
        }
    }

    @GetMapping("/{transactionId}")
    public ResponseEntity <Transaction> findTransaction(@PathVariable int transactionId){
        try{
            Transaction transaction = transactionService.findTransaction(transactionId);
            return ResponseEntity.ok(transaction);
        }catch (TransactionNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @GetMapping("/getall")
    public ResponseEntity<List<Transaction>> getAllTransactions() {
        List<Transaction> transactions = transactionService.findAll();
        return ResponseEntity.ok(transactions);
    }
}
