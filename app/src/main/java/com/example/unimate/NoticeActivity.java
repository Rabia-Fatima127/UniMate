package com.example.unimate;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class NoticeActivity extends AppCompatActivity {

    ListView listViewNotices;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notice);

        listViewNotices =
                findViewById(R.id.listViewNotices);

        DatabaseHelper helper =
                new DatabaseHelper(this);

        SQLiteDatabase db =
                helper.getReadableDatabase();

        Cursor cursor =
                db.rawQuery(
                        "SELECT * FROM notices",
                        null);

        ArrayList<String> notices =
                new ArrayList<>();

        while (cursor.moveToNext()) {

            notices.add(
                    cursor.getString(1));
        }

        cursor.close();

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_list_item_1,
                        notices);

        listViewNotices.setAdapter(adapter);
    }
}