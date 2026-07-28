package com.donald.notesmcp;

import java.time.Instant;

public record Note(Long id, String content, Instant createdAt) {
}
