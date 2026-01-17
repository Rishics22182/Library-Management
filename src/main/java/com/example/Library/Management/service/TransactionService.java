package com.example.Library.Management.service;

import com.example.Library.Management.model.Transaction;

import java.util.List;

public interface TransactionService {
    String createTransaction(int cardId, int bookId);
    Transaction findTransaction(int transactionId);
    List<Transaction> findAll();
}
