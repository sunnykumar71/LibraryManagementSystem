package com.library.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class IssueResponse {

    private Long id;
    private String username;
    private String bookTitle;
    private LocalDate issueDate;
    private LocalDate returnDate;
}
