package com.library.service;

import com.library.entity.IssueRecord;

import java.util.List;

public interface IssueService {

    // 📚 Book issue करना
    IssueRecord issueBook(Long userId, Long bookId);

    // 🔄 Book return करना
    IssueRecord returnBook(Long issueId);

    // 👤 किसी user की issued books
    List<IssueRecord> getUserIssuedBooks(Long userId);

    // 📖 सभी issued records (ADMIN / LIBRARIAN)
    List<IssueRecord> getAllIssuedRecords();
}