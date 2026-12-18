package com.example.unimate;

import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.navigation.NavigationView;

public class DashboardActivity extends AppCompatActivity {
    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private ListView listView;
    private String[] services;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        drawerLayout = findViewById(R.id.drawerLayout);
        navigationView = findViewById(R.id.navigationView);
        findViewById(R.id.btnMenu).setOnClickListener(v ->
                drawerLayout.openDrawer(GravityCompat.START));

        SharedPreferencesData();
        setupServicesList();
        setupButtons();
        setupDrawer();
    }

    private void SharedPreferencesData() {
        String name = getSharedPreferences("UniMateUser", MODE_PRIVATE)
                .getString("name", "Student");
        TextView tvStudent = findViewById(R.id.tvStudent);
        tvStudent.setText(name);
    }

    private void setupServicesList() {
        listView = findViewById(R.id.listViewCampus);
        services = getResources().getStringArray(R.array.services_array);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_list_item_1, services);
        listView.setAdapter(adapter);
        listView.setOnItemClickListener((parent, view, position, id) ->
                Toast.makeText(this, services[position], Toast.LENGTH_SHORT).show());
        registerForContextMenu(listView);
    }

    private void setupButtons() {
        findViewById(R.id.btnProfile).setOnClickListener(v ->
                startActivity(new Intent(this, ProfileActivity.class)));
        findViewById(R.id.btnLogout).setOnClickListener(v -> logout());
        findViewById(R.id.btnNotices).setOnClickListener(v ->
                startActivity(new Intent(this, NoticeActivity.class)));
        findViewById(R.id.btnWebsite).setOnClickListener(v ->
                startActivity(new Intent(this, WebViewActivity.class)));

        findViewById(R.id.btnPopup).setOnClickListener(anchor -> {
            PopupMenu popup = new PopupMenu(this, anchor);
            popup.getMenuInflater().inflate(R.menu.popup_menu, popup.getMenu());
            popup.setOnMenuItemClickListener(item -> {
                if (item.getItemId() == R.id.about) {
                    Toast.makeText(this, "UniMate – Smart Campus Companion", Toast.LENGTH_SHORT).show();
                    return true;
                } else if (item.getItemId() == R.id.help) {
                    Toast.makeText(this, "Choose a campus service from the list.", Toast.LENGTH_SHORT).show();
                    return true;
                }
                return false;
            });
            popup.show();
        });
    }

    private void setupDrawer() {
        navigationView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_dashboard) {
                drawerLayout.closeDrawer(GravityCompat.START);
            } else if (id == R.id.nav_profile) {
                startActivity(new Intent(this, ProfileActivity.class));
            } else if (id == R.id.nav_services) {
                drawerLayout.closeDrawer(GravityCompat.START);
                listView.smoothScrollToPosition(0);
            } else if (id == R.id.nav_about) {
                Toast.makeText(this, "UniMate – Smart Campus Companion", Toast.LENGTH_SHORT).show();
            } else if (id == R.id.nav_logout) {
                logout();
            }
            drawerLayout.closeDrawer(GravityCompat.START);
            return true;
        });
    }

    private void logout() {
        SessionManager.logout(this);
        Intent intent = new Intent(this, LoginActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.options_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.menu_profile) {
            startActivity(new Intent(this, ProfileActivity.class));
            return true;
        }
        if (item.getItemId() == R.id.menu_logout) {
            logout();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View view,
                                    ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, view, menuInfo);
        getMenuInflater().inflate(R.menu.context_menu, menu);
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.edit) {
            Toast.makeText(this, "Editing this service is not available yet.", Toast.LENGTH_SHORT).show();
            return true;
        }
        if (item.getItemId() == R.id.delete) {
            Toast.makeText(this, "The sample service list is read-only.", Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onContextItemSelected(item);
    }
}
