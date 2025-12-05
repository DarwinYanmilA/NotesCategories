package com.darwinyanmilaldabaramos.notescategories;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "notes")
public class Note {
    @PrimaryKey(autoGenerate = true)
    public int note_id;

    public String note_title;
    public String note_content;
    public int category_id;

    public Note(String note_title, String note_content, int category_id) {
        this.note_title = note_title;
        this.note_content = note_content;
        this.category_id = category_id;
    }
}
