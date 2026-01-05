package com.example.onlinevotingsystem;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class votes extends AppCompatActivity {

    private SQLiteDatabase database;
    private TextView status1;
    private TextView status2;
    private TextView status3;
    private TextView status4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_votes);

        // Initialize TextViews
        status1 = findViewById(R.id.viewcount);
        status2 = findViewById(R.id.viewcount1);
        status3 = findViewById(R.id.viewcount2);
        status4 = findViewById(R.id.viewcount3);

        // Initialize SQLite database
        DatabaseHelper dbHelper = new DatabaseHelper(this);
        database = dbHelper.getReadableDatabase();

        // Display vote counts
        displayVoteCount("Fazl ur Rehman", status1);
        displayVoteCount("Imran Khan", status2);
        displayVoteCount("Saleem Khan", status3);
        displayVoteCount("Baligh ur Rehman", status4);
    }

    private void displayVoteCount(String candidate, TextView statusView) {
        // Query to count votes for the given candidate
        String query = "SELECT COUNT(*) FROM votes WHERE candidate = ?";
        Cursor cursor = database.rawQuery(query, new String[]{candidate});

        if (cursor.moveToFirst()) {
            int count = cursor.getInt(0); // Get the vote count
            statusView.setText(String.valueOf(count));
        } else {
            statusView.setText("0"); // Default to 0 if no votes are found
        }

        cursor.close(); // Close the cursor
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
            // Create the votes table (if not already created)
            String CREATE_TABLE = "CREATE TABLE " + TABLE_VOTES +
                    " (id INTEGER PRIMARY KEY AUTOINCREMENT, candidate TEXT NOT NULL);";
            db.execSQL(CREATE_TABLE);
        }

        @Override
        public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
            // Drop the existing table and recreate it on upgrade
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_VOTES);
            onCreate(db);
        }
    }
}
