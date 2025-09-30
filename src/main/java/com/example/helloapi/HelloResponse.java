package com.example.helloapi;

import java.time.ZonedDateTime;

public class HelloResponse {
    private ZonedDateTime koreaTime;
    private long timestamp;
    private String message;

    public HelloResponse(ZonedDateTime koreaTime, long timestamp, String message) {
        this.koreaTime = koreaTime;
        this.timestamp = timestamp;
        this.message = message;
    }

    public ZonedDateTime getKoreaTime() { return koreaTime; }
    public long getTimestamp() { return timestamp; }
    public String getMessage() { return message; }
}