package com.example.Library.Management.service;

import com.example.Library.Management.model.Transaction;

import java.util.List;

public interface TransactionService {
    String issueBook(int cardId, int bookId);
    Transaction findTransaction(int transactionId);
    List<Transaction> findAll();
    Transaction returnBook(int bookId, int cardId);
}
