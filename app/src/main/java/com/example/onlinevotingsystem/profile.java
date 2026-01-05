package com.example.onlinevotingsystem;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.io.IOException;

public class profile extends AppCompatActivity implements View.OnClickListener {

    private static final int PICK_IMAGE_REQUEST = 234;
    private Button btnchoose, btnupload;
    private ImageView imageView;
    private Uri filepath;

    private SQLiteDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        imageView = findViewById(R.id.imgview);
        btnchoose = findViewById(R.id.choosebtn);
        btnupload = findViewById(R.id.uploadbtn);

        btnchoose.setOnClickListener(this);
        btnupload.setOnClickListener(this);

        // Initialize SQLite database
        DatabaseHelper dbHelper = new DatabaseHelper(this);
        database = dbHelper.getWritableDatabase();
    }

    private void showfilechooser() {
        Intent intent = new Intent();
        intent.setType("image/*");
        intent.setAction(Intent.ACTION_GET_CONTENT);
        startActivityForResult(Intent.createChooser(intent, "Select Image"), PICK_IMAGE_REQUEST);
    }

    private void saveFilePathToDatabase(String filePath) {
        ContentValues values = new ContentValues();
        values.put("image_path", filePath);

        long id = database.insert("images", null, values);
        if (id != -1) {
            Toast.makeText(this, "Image path saved to database!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Failed to save image path.", Toast.LENGTH_SHORT).show();
        }
    }

    private void displaySavedImage() {
        Cursor cursor = database.query("images", null, null, null, null, null, "id DESC", "1");
        if (cursor.moveToFirst()) {
            String imagePath = cursor.getString(cursor.getColumnIndexOrThrow("image_path"));

            Bitmap bitmap = BitmapFactory.decodeFile(imagePath);
            imageView.setImageBitmap(bitmap);
        }
        cursor.close();
    }

    private void uploadfile() {
        if (filepath != null) {
            String filePath = filepath.getPath();
            saveFilePathToDatabase(filePath);
            displaySavedImage();
        } else {
            Toast.makeText(this, "No file selected!", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null) {
            filepath = data.getData();
            try {
                Bitmap bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), filepath);
                imageView.setImageBitmap(bitmap);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void onClick(View v) {
        if (v == btnchoose) {
            showfilechooser();
        } else if (v == btnupload) {
            uploadfile();
        }
    }

    // Helper class for SQLite database management
    static class DatabaseHelper extends SQLiteOpenHelper {

        private static final String DATABASE_NAME = "ImageDatabase.db";
        private static final int DATABASE_VERSION = 1;
        private static final String TABLE_IMAGES = "images";
        private static final String CREATE_TABLE = "CREATE TABLE " + TABLE_IMAGES +
                " (id INTEGER PRIMARY KEY AUTOINCREMENT, image_path TEXT NOT NULL);";

        DatabaseHelper(Context context) {
            super(context, DATABASE_NAME, null, DATABASE_VERSION);
        }

        @Override
        public void onCreate(SQLiteDatabase db) {
            db.execSQL(CREATE_TABLE);
        }

        @Override
        public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_IMAGES);
            onCreate(db);
        }
    }
}
