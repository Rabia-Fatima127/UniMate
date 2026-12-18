package com.example.unimate;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME =
            "UniMate.db";

    private static final int DATABASE_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(
                context,
                DATABASE_NAME,
                null,
                DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL(
                "CREATE TABLE notices (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "title TEXT)"
        );

        db.execSQL(
                "INSERT INTO notices(title) VALUES('Mid Exam Schedule Released')"
        );

        db.execSQL(
                "INSERT INTO notices(title) VALUES('Fee Submission Deadline: 15 Dec')"
        );

        db.execSQL(
                "INSERT INTO notices(title) VALUES('Winter Vacations Announced')"
        );
    }

    @Override
    public void onUpgrade(
            SQLiteDatabase db,
            int oldVersion,
            int newVersion) {

        db.execSQL(
                "DROP TABLE IF EXISTS notices");

        onCreate(db);
    }
}