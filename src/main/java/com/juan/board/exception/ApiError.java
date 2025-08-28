package com.juan.board.exception;

import java.time.OffsetDateTime;

public class ApiError {
    public String path;
    public String message;
    public int status;
    public OffsetDateTime timestamp = OffsetDateTime.now();
}
