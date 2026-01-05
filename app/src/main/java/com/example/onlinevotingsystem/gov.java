package com.example.onlinevotingsystem;

import android.content.ContentValues;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class gov extends AppCompatActivity {

    TextView result;
    SQLiteDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gov);

        result = findViewById(R.id.resulttxt);
        result.setEnabled(false);

        // Initialize SQLite database
        DatabaseHelper dbHelper = new DatabaseHelper(this);
        database = dbHelper.getWritableDatabase();
    }

    public void select(View view) {
        boolean check = ((RadioButton) view).isChecked();

        if (view.getId() == R.id.rb9) {
            if (check) {
                result.setText("Baligh ur Rehman");
                result.setEnabled(true);
            } else {
                result.setEnabled(false);
            }
        } else if (view.getId() == R.id.rb10) {
            if (check) {
                result.setText("Saleem Khan");
                result.setEnabled(true);
            } else {
                result.setEnabled(false);
            }
        }
    }


    public void finalbtn(View view) {
        String selectedCandidate = result.getText().toString();

        // Insert vote into SQLite database
        if (!selectedCandidate.isEmpty()) {
            ContentValues values = new ContentValues();
            values.put("candidate", selectedCandidate);
            database.insert("votes", null, values);

            // Navigate to the success activity
            Intent finalact = new Intent(this, success.class);
            startActivity(finalact);
        }
    }

    // Helper class for SQLite database management
    static class DatabaseHelper extends android.database.sqlite.SQLiteOpenHelper {

        private static final String DATABASE_NAME = "VotingSystem.db";
        private static final int DATABASE_VERSION = 1;
        private static final String TABLE_VOTES = "votes";

        DatabaseHelper(android.content.Context context) {
            super(context, DATABASE_NAME, null, DATABASE_VERSION);
        }

        @Override
        public void onCreate(SQLiteDatabase db) {
            // Create the votes table if it does not already exist
            String CREATE_TABLE = "CREATE TABLE " + TABLE_VOTES +
                    " (id INTEGER PRIMARY KEY AUTOINCREMENT, candidate TEXT NOT NULL);";
            db.execSQL(CREATE_TABLE);
        }

        @Override
        public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_VOTES);
            onCreate(db);
        }
    }
}
