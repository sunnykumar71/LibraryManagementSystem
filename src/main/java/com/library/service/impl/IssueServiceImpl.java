package com.library.service.impl;

import com.library.entity.Book;
import com.library.entity.IssueRecord;
import com.library.entity.User;
import com.library.repository.BookRepository;
import com.library.repository.IssueRecordRepository;
import com.library.repository.UserRepository;
import com.library.service.IssueService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class IssueServiceImpl implements IssueService {

    private final IssueRecordRepository issueRepository;
    private final UserRepository userRepository;
    private final BookRepository bookRepository;

    // ✅ Constructor Injection
    public IssueServiceImpl(IssueRecordRepository issueRepository,
                            UserRepository userRepository,
                            BookRepository bookRepository) {
        this.issueRepository = issueRepository;
        this.userRepository = userRepository;
        this.bookRepository = bookRepository;
    }

    // 📚 Issue Book
    @Override
    public IssueRecord issueBook(Long userId, Long bookId) {

        // 🔍 1. Fetch user
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 🔍 2. Fetch book
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        // ❌ 3. Validation: availability
        if (!book.isAvailable()) {
            throw new RuntimeException("Book is not available");
        }

        // 🔄 4. Update book status
        book.setAvailable(false);

        // 📖 5. Create issue record
        IssueRecord record = IssueRecord.builder()
                .user(user)
                .book(book)
                .issueDate(LocalDate.now())
                .build();

        return issueRepository.save(record);
    }

    // 🔄 Return Book
    @Override
    public IssueRecord returnBook(Long issueId) {

        // 🔍 1. Fetch record
        IssueRecord record = issueRepository.findById(issueId)
                .orElseThrow(() -> new RuntimeException("Issue record not found"));

        // ❌ 2. Already returned check
        if (record.getReturnDate() != null) {
            throw new RuntimeException("Book already returned");
        }

        // 🔄 3. Update return date
        record.setReturnDate(LocalDate.now());

        // 🔄 4. Make book available again
        Book book = record.getBook();
        book.setAvailable(true);

        return issueRepository.save(record);
    }

    // 👤 Get user issued books
    @Override
    public List<IssueRecord> getUserIssuedBooks(Long userId) {

        return issueRepository.findByUserId(userId);
    }

    // 📖 Get all records
    @Override
    public List<IssueRecord> getAllIssuedRecords() {

        return issueRepository.findAll();
    }
}