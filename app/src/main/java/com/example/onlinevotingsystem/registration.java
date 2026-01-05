package com.example.onlinevotingsystem;

import android.content.ContentValues;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class registration extends AppCompatActivity {

    private EditText txtemailaddr;
    private EditText txtpwd;
    private SQLiteDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);

        txtemailaddr = findViewById(R.id.emailreg);
        txtpwd = findViewById(R.id.pwdreg);

        // Create or open SQLite database
        database = openOrCreateDatabase("UserAuth", MODE_PRIVATE, null);
        database.execSQL("CREATE TABLE IF NOT EXISTS Users (id INTEGER PRIMARY KEY AUTOINCREMENT, email TEXT UNIQUE, password TEXT);");
    }

    public void btnuserreg(View v) {
        String email = txtemailaddr.getText().toString().trim();
        String password = txtpwd.getText().toString().trim();

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(registration.this, "Please enter both email and password", Toast.LENGTH_LONG).show();
            return;
        }

        try {
            ContentValues values = new ContentValues();
            values.put("email", email);
            values.put("password", password);

            long result = database.insert("Users", null, values);

            if (result != -1) {
                Toast.makeText(registration.this, "Registration Successful", Toast.LENGTH_LONG).show();
                Intent i = new Intent(registration.this, authenticate.class);
                startActivity(i);
            } else {
                Toast.makeText(registration.this, "Registration Failed: Email already exists", Toast.LENGTH_LONG).show();
            }
        } catch (Exception e) {
            Log.e("Error", e.toString());
            Toast.makeText(registration.this, "Registration Failed: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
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
