package com.lipao.trabalhobackend.exception;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class StandardError {
    private String error;
    private String message;
    private List<ErrorDetail> details;
    private LocalDateTime timestamp;
    private String path;
    private String requestId;

    @Data
    public static class ErrorDetail {
        private String field;
        private String issue;

        public ErrorDetail(String field, String issue) {
            this.field = field;
            this.issue = issue;
        }
    }
}