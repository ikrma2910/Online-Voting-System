package com.example.onlinevotingsystem;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class quesview extends AppCompatActivity {

    private SQLiteDatabase database;
    private TextView mquestionview;
    private RadioButton moption1;
    private RadioButton moption2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quesview);

        mquestionview = findViewById(R.id.question);
        moption1 = findViewById(R.id.rbd1);
        moption2 = findViewById(R.id.rbd2);

        // Open or create SQLite database
        database = openOrCreateDatabase("QuizDB", MODE_PRIVATE, null);
        database.execSQL("CREATE TABLE IF NOT EXISTS Questions (id INTEGER PRIMARY KEY AUTOINCREMENT, question TEXT, option1 TEXT, option2 TEXT);");

        // Add sample data if the table is empty (for testing purposes)
        Cursor cursor = database.rawQuery("SELECT COUNT(*) FROM Questions", null);
        if (cursor.moveToFirst() && cursor.getInt(0) == 0) {
            database.execSQL("INSERT INTO Questions (question, option1, option2) VALUES ('Who is the President?', 'Option A', 'Option B');");
        }
        cursor.close();

        // Fetch question and options from the database
        Cursor questionCursor = database.rawQuery("SELECT question, option1, option2 FROM Questions LIMIT 1", null);
        if (questionCursor.moveToFirst()) {
            String question = questionCursor.getString(0);
            String option1 = questionCursor.getString(1);
            String option2 = questionCursor.getString(2);

            mquestionview.setText(question);
            moption1.setText(option1);
            moption2.setText(option2);
        }
        questionCursor.close();
    }

    public void back(View view) {
        Intent backopen = new Intent(this, question.class);
        startActivity(backopen);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Close the database when the activity is destroyed
        if (database != null) {
            database.close();
        }
    }
}
