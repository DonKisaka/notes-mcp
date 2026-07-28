package com.donald.notesmcp;

import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class NotesTool {

    private final Map<Long, Note> notes = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong();

    @McpTool(name = "addNote", description = "Add a new note and return it")
    public Note addNote(@McpToolParam(description = "The note content") String content) {
        Note note = new Note(idGenerator.incrementAndGet(), content, Instant.now());
        notes.put(note.id(), note);
        return note;
    }

    @McpTool(name = "listNotes", description = "List all stored notes")
    public List<Note> listNotes() {
        return List.copyOf(notes.values());
    }
}
