package com.library.mapper;

import com.library.dto.IssueResponse;
import com.library.entity.IssueRecord;

public class IssueMapper {

    public static IssueResponse toResponse(IssueRecord record) {
        return new IssueResponse(
                record.getId(),
                record.getUser().getUsername(),
                record.getBook().getTitle(),
                record.getIssueDate(),
                record.getReturnDate()
        );
    }
}