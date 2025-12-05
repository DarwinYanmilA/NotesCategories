package com.darwinyanmilaldabaramos.notescategories;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    AppDatabase db;
    LinearLayout container;
    Button btnOpenAddItem;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        container = findViewById(R.id.container);
        btnOpenAddItem = findViewById(R.id.btnOpenAddItem);


        db = Room.databaseBuilder(getApplicationContext(), AppDatabase.class, "notes-db")
                .allowMainThreadQueries()
                .build();

        btnOpenAddItem.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddItemActivity.class);
            startActivity(intent);
        });


        displayCategoriesWithNotes();
    }

    @Override
    protected void onResume() {
        super.onResume();

        displayCategoriesWithNotes();
    }

    private void displayCategoriesWithNotes() {
        container.removeAllViews();


        container.addView(btnOpenAddItem);

        List<Category> categories = db.categoryDao().getAllCategories();

        for (Category c : categories) {

            TextView categoryText = new TextView(this);
            categoryText.setText("📂 " + c.category_name);
            categoryText.setTextSize(20);
            categoryText.setTextColor(getResources().getColor(android.R.color.black));
            categoryText.setPadding(0, 16, 0, 8);
            container.addView(categoryText);

            List<Note> notes = db.noteDao().getNotesForCategory(c.category_id);
            for (Note n : notes) {
                TextView noteText = new TextView(this);
                noteText.setText("   – " + n.note_title + ": " + n.note_content);
                noteText.setTextSize(16);
                noteText.setTextColor(getResources().getColor(android.R.color.black));
                noteText.setPadding(16, 4, 0, 4);
                container.addView(noteText);
            }
        }
    }
}
