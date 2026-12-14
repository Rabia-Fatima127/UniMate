package com.example.unimate;

import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.PopupMenu;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

public class DashboardActivity extends AppCompatActivity {

    ListView listView;
    String[] services;

    DrawerLayout drawerLayout;
    NavigationView navigationView;
    Button btnMenu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Navigation Drawer
        drawerLayout = findViewById(R.id.drawerLayout);
        navigationView = findViewById(R.id.navigationView);
        btnMenu = findViewById(R.id.btnMenu);

        btnMenu.setOnClickListener(v -> {

            Toast.makeText(
                    this,
                    "Menu Button Clicked",
                    Toast.LENGTH_SHORT
            ).show();

            drawerLayout.openDrawer(GravityCompat.START);
        });

        navigationView.setNavigationItemSelectedListener(item -> {

            if (item.getItemId() == R.id.nav_profile) {

                startActivity(
                        new Intent(
                                DashboardActivity.this,
                                ProfileActivity.class));
            }

            else if (item.getItemId() == R.id.nav_logout) {

                startActivity(
                        new Intent(
                                DashboardActivity.this,
                                LoginActivity.class));

                finish();
            }

            else if (item.getItemId() == R.id.nav_about) {

                Toast.makeText(
                        DashboardActivity.this,
                        "UniMate Smart Campus Companion",
                        Toast.LENGTH_SHORT
                ).show();
            }

            else if (item.getItemId() == R.id.nav_dashboard) {

                Toast.makeText(
                        DashboardActivity.this,
                        "Dashboard",
                        Toast.LENGTH_SHORT
                ).show();
            }

            else if (item.getItemId() == R.id.nav_services) {

                Toast.makeText(
                        DashboardActivity.this,
                        "Campus Services",
                        Toast.LENGTH_SHORT
                ).show();
            }

            drawerLayout.closeDrawer(GravityCompat.START);

            return true;
        });

        // Profile Button
        findViewById(R.id.btnProfile)
                .setOnClickListener(v ->
                        startActivity(
                                new Intent(
                                        DashboardActivity.this,
                                        ProfileActivity.class)));

        // Logout Button
        findViewById(R.id.btnLogout)
                .setOnClickListener(v -> {

                    Intent intent =
                            new Intent(
                                    DashboardActivity.this,
                                    LoginActivity.class);

                    startActivity(intent);
                    finish();
                });

        // ListView & Adapter
        listView = findViewById(R.id.listViewCampus);

        services = getResources()
                .getStringArray(R.array.services_array);

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_list_item_1,
                        services);

        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) ->

                Toast.makeText(
                        DashboardActivity.this,
                        services[position],
                        Toast.LENGTH_SHORT).show());

        // Context Menu
        registerForContextMenu(listView);

        // Popup Menu
        Button btnPopup =
                findViewById(R.id.btnPopup);

        btnPopup.setOnClickListener(v -> {

            PopupMenu popup =
                    new PopupMenu(
                            DashboardActivity.this,
                            v);

            popup.getMenuInflater().inflate(
                    R.menu.popup_menu,
                    popup.getMenu());

            popup.show();
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        getMenuInflater().inflate(
                R.menu.options_menu,
                menu);

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        if (item.getItemId() == R.id.menu_profile) {

            startActivity(
                    new Intent(
                            DashboardActivity.this,
                            ProfileActivity.class));
        }

        else if (item.getItemId() == R.id.menu_logout) {

            finish();
        }

        return true;
    }

    @Override
    public void onCreateContextMenu(
            ContextMenu menu,
            View v,
            ContextMenu.ContextMenuInfo menuInfo) {

        super.onCreateContextMenu(
                menu,
                v,
                menuInfo);

        getMenuInflater().inflate(
                R.menu.context_menu,
                menu);
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {

        Toast.makeText(
                DashboardActivity.this,
                item.getTitle(),
                Toast.LENGTH_SHORT
        ).show();

        return true;
    }
}