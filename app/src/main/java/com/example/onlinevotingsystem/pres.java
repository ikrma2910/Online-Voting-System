package com.example.onlinevotingsystem;
import android.content.ContentValues;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class pres extends AppCompatActivity {

    TextView finalresult;
    SQLiteDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pres);

        finalresult = findViewById(R.id.resulttext);
        finalresult.setEnabled(false);

        // Initialize SQLite database
        DatabaseHelper dbHelper = new DatabaseHelper(this);
        database = dbHelper.getWritableDatabase();
    }

    public void SelectPres(View view) {
        boolean checked = ((RadioButton) view).isChecked();

        // Use if-else to handle candidate selection
        if (checked) {
            if (view.getId() == R.id.rb1) {
                finalresult.setText("Imran Khan");
                finalresult.setEnabled(true);
            } else if (view.getId() == R.id.rb2) {
                finalresult.setText("Fazl ur Rehman");
                finalresult.setEnabled(true);
            }
        }
    }

    public void sendvote(View view) {
        String selectedCandidate = finalresult.getText().toString();

        // Insert vote into SQLite database
        if (!selectedCandidate.isEmpty()) {
            ContentValues values = new ContentValues();
            values.put("candidate", selectedCandidate);
            database.insert("votes", null, values);

            // Navigate to the next activity
            Intent startnew = new Intent(this, gov.class);
            startActivity(startnew);
        }
    }

    // SQLiteOpenHelper class for managing the database
    static class DatabaseHelper extends SQLiteOpenHelper {

        private static final String DATABASE_NAME = "VotingSystem.db";
        private static final int DATABASE_VERSION = 1;
        private static final String TABLE_VOTES = "votes";

        // SQL command to create the votes table
        private static final String CREATE_TABLE = "CREATE TABLE " + TABLE_VOTES +
                " (id INTEGER PRIMARY KEY AUTOINCREMENT, candidate TEXT NOT NULL);";

        DatabaseHelper(android.content.Context context) {
            super(context, DATABASE_NAME, null, DATABASE_VERSION);
        }

        @Override
        public void onCreate(SQLiteDatabase db) {
            db.execSQL(CREATE_TABLE); // Create votes table
        }

        @Override
        public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_VOTES); // Drop the table if it exists
            onCreate(db); // Recreate the table
        }
    }
}
