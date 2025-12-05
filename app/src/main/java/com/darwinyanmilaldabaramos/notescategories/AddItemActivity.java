package com.darwinyanmilaldabaramos.notescategories;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

public class AddItemActivity extends AppCompatActivity {

    EditText etCategoryName, etNoteTitle, etNoteContent;
    Button btnAddCategory, btnAddNote;

    AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_item);

        db = Room.databaseBuilder(getApplicationContext(), AppDatabase.class, "notes-db")
                .allowMainThreadQueries() // solo para pruebas, no usar en producción
                .build();

        etCategoryName = findViewById(R.id.etCategoryName);
        etNoteTitle = findViewById(R.id.etNoteTitle);
        etNoteContent = findViewById(R.id.etNoteContent);
        btnAddCategory = findViewById(R.id.btnAddCategory);
        btnAddNote = findViewById(R.id.btnAddNote);

        btnAddCategory.setOnClickListener(v -> {
            String name = etCategoryName.getText().toString().trim();
            if (!name.isEmpty()) {
                db.categoryDao().insertCategory(new Category(name));
                Toast.makeText(this, "Categoría agregada", Toast.LENGTH_SHORT).show();
                etCategoryName.setText("");
            }
        });

        btnAddNote.setOnClickListener(v -> {
            String title = etNoteTitle.getText().toString().trim();
            String content = etNoteContent.getText().toString().trim();


            Category lastCategory = db.categoryDao().getAllCategories()
                    .get(db.categoryDao().getAllCategories().size() - 1);

            if (!title.isEmpty() && !content.isEmpty() && lastCategory != null) {
                db.noteDao().insertNote(new Note(title, content, lastCategory.category_id));
                Toast.makeText(this, "Nota agregada", Toast.LENGTH_SHORT).show();
                etNoteTitle.setText("");
                etNoteContent.setText("");
            }
        });
    }
}
