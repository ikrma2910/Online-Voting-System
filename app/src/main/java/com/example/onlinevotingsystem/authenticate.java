package com.example.onlinevotingsystem;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class authenticate extends AppCompatActivity {

    private EditText txtemaillogin;
    private EditText txtpwd;
    private SQLiteDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_authenticate);

        txtemaillogin = findViewById(R.id.emaillog);
        txtpwd = findViewById(R.id.pwdlog);

        // Create or open SQLite database
        database = openOrCreateDatabase("UserAuth", MODE_PRIVATE, null);
        database.execSQL("CREATE TABLE IF NOT EXISTS Users (id INTEGER PRIMARY KEY AUTOINCREMENT, email TEXT, password TEXT);");

        // Add a sample user for testing (remove this in production)
        database.execSQL("INSERT OR IGNORE INTO Users (email, password) VALUES ('test@example.com', 'password123');");
    }

    public void btnuserlog(View v) {
        String email = txtemaillogin.getText().toString().trim();
        String password = txtpwd.getText().toString().trim();

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(authenticate.this, "Please enter both email and password", Toast.LENGTH_LONG).show();
            return;
        }

        Cursor cursor = database.rawQuery("SELECT * FROM Users WHERE email = ? AND password = ?", new String[]{email, password});

        if (cursor.moveToFirst()) {
            Toast.makeText(authenticate.this, "Login successful", Toast.LENGTH_LONG).show();
            Intent i = new Intent(authenticate.this, navhome.class);
            i.putExtra("Email", email);
            startActivity(i);
        } else {
            Toast.makeText(authenticate.this, "Invalid email or password", Toast.LENGTH_LONG).show();
        }

        cursor.close();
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
