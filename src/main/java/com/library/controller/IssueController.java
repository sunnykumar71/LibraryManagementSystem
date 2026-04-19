package com.library.controller;

import com.library.entity.IssueRecord;
import com.library.service.IssueService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/issue")
public class IssueController {

    private final IssueService issueService;

    public IssueController(IssueService issueService) {
        this.issueService = issueService;
    }

    // 📚 Issue book (USER)
    @PostMapping("/book")
    public IssueRecord issueBook(@RequestParam Long userId,
                                 @RequestParam Long bookId) {
        return issueService.issueBook(userId, bookId);
    }

    // 🔄 Return book (LIBRARIAN)
    @PostMapping("/return/{issueId}")
    public IssueRecord returnBook(@PathVariable Long issueId) {
        return issueService.returnBook(issueId);
    }

    // 👤 User issued books
    @GetMapping("/user/{userId}")
    public List<IssueRecord> getUserBooks(@PathVariable Long userId) {
        return issueService.getUserIssuedBooks(userId);
    }
}