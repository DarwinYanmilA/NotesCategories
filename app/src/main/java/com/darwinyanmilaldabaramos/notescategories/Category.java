package com.darwinyanmilaldabaramos.notescategories;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "categories")
public class Category {
    @PrimaryKey(autoGenerate = true)
    public int category_id;

    public String category_name;

    public Category(String category_name) {
        this.category_name = category_name;
    }
}
