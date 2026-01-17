package com.example.Library.Management.service;
import com.example.Library.Management.enums.TransactionStatus;
import com.example.Library.Management.exception.BookNotFoundException;
import com.example.Library.Management.exception.CardNotFoundException;
import com.example.Library.Management.exception.TransactionNotFoundException;
import com.example.Library.Management.model.Book;
import com.example.Library.Management.model.Card;
import com.example.Library.Management.model.Transaction;
import com.example.Library.Management.repository.BookRepo;
import com.example.Library.Management.repository.CardRepo;
import com.example.Library.Management.repository.TransactionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionServiceImpl implements TransactionService{

    @Autowired
    private TransactionRepo transactionRepo;

    @Autowired
    private BookRepo bookRepo;

    @Autowired
    private CardRepo cardRepo;

    @Override
    public String issueBook(int cardId, int bookId) {
        Card card = cardRepo.findById(cardId)
                .orElseThrow(() -> new CardNotFoundException("Card not found with id: " + cardId));

        Book book = bookRepo.findById(bookId)
                .orElseThrow(() -> new BookNotFoundException("Book not found with id: " + bookId));

        Transaction ts = new Transaction();
        ts.setCard(card);
        ts.setBook(book);
        ts.setTransactionStatus(TransactionStatus.ISSUED);
        transactionRepo.save(ts);
        return "Transaction created successfully.";
    }

    @Override
    public Transaction findTransaction(int transactionId) {
        return transactionRepo.findById(transactionId).orElseThrow(() -> new TransactionNotFoundException("Transaction not found with id: " +transactionId));
    }

    @Override
    public List<Transaction> findAll() {
        return transactionRepo.findAll();
    }

    @Override
    public Transaction returnBook(int bookId, int cardId) {
        Card card = cardRepo.findById(cardId)
                .orElseThrow(() -> new CardNotFoundException("Card not found with id: " + cardId));

        Book book = bookRepo.findById(bookId)
                .orElseThrow(() -> new BookNotFoundException("Book not found with id: " + bookId));

        Transaction ts = new Transaction();
        ts.setCard(card);
        ts.setBook(book);
        ts.setTransactionStatus(TransactionStatus.SUBMITTED);
        transactionRepo.save(ts);
        return ts;
    }
}
