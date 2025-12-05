package com.darwinyanmilaldabaramos.notescategories;

import androidx.room.Database;
import androidx.room.RoomDatabase;

@Database(entities = {Category.class, Note.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    public abstract CategoryDao categoryDao();
    public abstract NoteDao noteDao();
}
