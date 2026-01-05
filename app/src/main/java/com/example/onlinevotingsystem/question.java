package com.example.onlinevotingsystem;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class question extends AppCompatActivity {

    TextView question;
    TextView option1;
    TextView option2;
    SQLiteDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_question);

        question = findViewById(R.id.ques);
        option1 = findViewById(R.id.op1);
        option2 = findViewById(R.id.op5);

        // Initialize SQLite database
        DatabaseHelper dbHelper = new DatabaseHelper(this);
        database = dbHelper.getWritableDatabase();
    }

    public void sendques(View view) {
        String quesText = question.getText().toString();
        String opt1Text = option1.getText().toString();
        String opt2Text = option2.getText().toString();

        if (quesText.isEmpty() || opt1Text.isEmpty() || opt2Text.isEmpty()) {
            Toast.makeText(this, "Please fill all fields!", Toast.LENGTH_SHORT).show();
            return;
        }

        ContentValues values = new ContentValues();
        values.put("question", quesText);
        values.put("option1", opt1Text);
        values.put("option2", opt2Text);

        long id = database.insert("questions", null, values);

        if (id != -1) {
            Toast.makeText(this, "Question saved successfully!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Failed to save question.", Toast.LENGTH_SHORT).show();
        }
    }

    public void openview(View view) {
        Intent startview = new Intent(this, quesview.class);
        startActivity(startview);
    }

    // SQLite Helper class for database management
    static class DatabaseHelper extends SQLiteOpenHelper {

        private static final String DATABASE_NAME = "QuestionDatabase.db";
        private static final int DATABASE_VERSION = 1;
        private static final String TABLE_QUESTIONS = "questions";
        private static final String CREATE_TABLE = "CREATE TABLE " + TABLE_QUESTIONS +
                " (id INTEGER PRIMARY KEY AUTOINCREMENT, question TEXT NOT NULL, option1 TEXT NOT NULL, option2 TEXT NOT NULL);";

        DatabaseHelper(Context context) {
            super(context, DATABASE_NAME, null, DATABASE_VERSION);
        }

        @Override
        public void onCreate(SQLiteDatabase db) {
            db.execSQL(CREATE_TABLE);
        }

        @Override
        public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_QUESTIONS);
            onCreate(db);
        }
    }
}
