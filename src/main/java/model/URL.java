package model;

import java.time.LocalDateTime;
import java.util.UUID;

public class URL {
    private String url;
    private final UUID shortCode;
    private final LocalDateTime createdAt;

    URL(String url){
        this.url = url;
        this.shortCode = UUID.randomUUID();
        this.createdAt = LocalDateTime.now();
    }

    public String getUrl() {
        return url;
    }

    public UUID getShortCode() {
        return shortCode;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    void setUrl(String url) {
        this.url = url;
    }

}
