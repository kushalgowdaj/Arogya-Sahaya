package com.kushal.arogyasahaya.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.app.AlertDialog;
import android.widget.CalendarView;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.kushal.arogyasahaya.R;
import com.kushal.arogyasahaya.entities.AshaVisitEntity;
import com.kushal.arogyasahaya.viewmodel.SharedViewModel;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class CalendarFragment extends Fragment {

    private SharedViewModel viewModel;
    private TextView tvEventDetails;
    private long selectedDateMillis;
    private List<AshaVisitEntity> allVisits;
    private SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_calendar, container, false);
        
        CalendarView calendarView = view.findViewById(R.id.calendar_asha);
        tvEventDetails = view.findViewById(R.id.tv_event_details);
        
        // Initialize with today
        Calendar c = Calendar.getInstance();
        c.set(Calendar.HOUR_OF_DAY, 0);
        c.set(Calendar.MINUTE, 0);
        c.set(Calendar.SECOND, 0);
        c.set(Calendar.MILLISECOND, 0);
        selectedDateMillis = c.getTimeInMillis();
        
        viewModel = new ViewModelProvider(requireActivity()).get(SharedViewModel.class);
        
        viewModel.getAllVisits().observe(getViewLifecycleOwner(), visits -> {
            allVisits = visits;
            updateEventDetails();
        });
        
        calendarView.setOnDateChangeListener((view1, year, month, dayOfMonth) -> {
            Calendar selected = Calendar.getInstance();
            selected.set(year, month, dayOfMonth, 0, 0, 0);
            selected.set(Calendar.MILLISECOND, 0);
            selectedDateMillis = selected.getTimeInMillis();
            updateEventDetails();
        });

        view.findViewById(R.id.btn_add_event).setOnClickListener(v -> showAddEventDialog());

        return view;
    }

    private void updateEventDetails() {
        if (allVisits == null) return;
        StringBuilder sb = new StringBuilder();
        String dateStr = sdf.format(new Date(selectedDateMillis));
        
        for (AshaVisitEntity visit : allVisits) {
            // Compare dates (ignoring time)
            Calendar vCal = Calendar.getInstance();
            vCal.setTimeInMillis(visit.visitDate);
            vCal.set(Calendar.HOUR_OF_DAY, 0);
            vCal.set(Calendar.MINUTE, 0);
            vCal.set(Calendar.SECOND, 0);
            vCal.set(Calendar.MILLISECOND, 0);
            
            if (vCal.getTimeInMillis() == selectedDateMillis) {
                sb.append("• ").append(visit.visitType).append("\n");
                if (visit.notes != null && !visit.notes.isEmpty()) {
                    sb.append("  ").append(visit.notes).append("\n");
                }
                sb.append("\n");
            }
        }
        
        if (sb.length() == 0) {
            tvEventDetails.setText("No events on " + dateStr);
        } else {
            tvEventDetails.setText("Events on " + dateStr + ":\n\n" + sb.toString());
        }
    }

    private void showAddEventDialog() {
        View dialogView = LayoutInflater.from(getContext()).inflate(R.layout.dialog_add_event, null);
        EditText etType = dialogView.findViewById(R.id.et_event_type);
        EditText etNotes = dialogView.findViewById(R.id.et_event_notes);

        new AlertDialog.Builder(getContext())
                .setView(dialogView)
                .setPositiveButton("Save", (dialog, which) -> {
                    String type = etType.getText().toString().trim();
                    if (type.isEmpty()) {
                        Toast.makeText(getContext(), "Event title is required", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    AshaVisitEntity visit = new AshaVisitEntity();
                    visit.visitDate = selectedDateMillis;
                    visit.visitType = type;
                    visit.notes = etNotes.getText().toString().trim();
                    
                    viewModel.insertAshaVisit(visit);
                    Toast.makeText(getContext(), "Event Added", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
