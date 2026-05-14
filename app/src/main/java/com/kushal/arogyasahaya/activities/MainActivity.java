package com.kushal.arogyasahaya.activities;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.kushal.arogyasahaya.R;
import com.kushal.arogyasahaya.fragments.CalendarFragment;
import com.kushal.arogyasahaya.fragments.HomeFragment;
import com.kushal.arogyasahaya.fragments.MedicineFragment;
import com.kushal.arogyasahaya.fragments.ProfileFragment;
import com.kushal.arogyasahaya.fragments.VitalFragment;
import com.kushal.arogyasahaya.viewmodel.SharedViewModel;

public class MainActivity extends AppCompatActivity {

    private SharedViewModel viewModel;
    private BottomNavigationView bottomNav;
    private FloatingActionButton fabSos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        viewModel = new ViewModelProvider(this).get(SharedViewModel.class);
        bottomNav = findViewById(R.id.bottom_navigation);
        fabSos = findViewById(R.id.fab_sos);

        bottomNav.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = null;
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                selectedFragment = new HomeFragment();
            } else if (itemId == R.id.nav_medicines) {
                selectedFragment = new MedicineFragment();
            } else if (itemId == R.id.nav_vitals) {
                selectedFragment = new VitalFragment();
            } else if (itemId == R.id.nav_calendar) {
                selectedFragment = new CalendarFragment();
            } else if (itemId == R.id.nav_profile) {
                selectedFragment = new ProfileFragment();
            }

            if (selectedFragment != null) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, selectedFragment)
                        .commit();
            }
            return true;
        });

        // Set default fragment
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new HomeFragment())
                    .commit();
        }

        fabSos.setOnClickListener(v -> showSosDialog());
    }

    private void showSosDialog() {
        new AlertDialog.Builder(this)
                .setTitle("EMERGENCY SOS")
                .setMessage("Are you sure you want to trigger an emergency alert?")
                .setPositiveButton("YES, CALL", (dialog, which) -> triggerEmergency())
                .setNegativeButton("CANCEL", null)
                .setIcon(android.R.drawable.ic_dialog_alert)
                .show();
    }

    private void triggerEmergency() {
        Toast.makeText(this, "Emergency SOS Triggered!", Toast.LENGTH_LONG).show();
        // Fallback or simulate call
        viewModel.getProfile().observe(this, profile -> {
            if (profile != null && profile.emergencyContact != null) {
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel:" + profile.emergencyContact));
                startActivity(intent);
            } else {
                Toast.makeText(MainActivity.this, "No emergency contact found in profile", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
