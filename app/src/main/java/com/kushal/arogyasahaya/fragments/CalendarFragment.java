package com.kushal.arogyasahaya.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CalendarView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.kushal.arogyasahaya.R;
import com.kushal.arogyasahaya.entities.AshaVisitEntity;
import com.kushal.arogyasahaya.viewmodel.SharedViewModel;

public class CalendarFragment extends Fragment {

    private SharedViewModel viewModel;
    private TextView tvEventDetails;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_calendar, container, false);
        
        CalendarView calendarView = view.findViewById(R.id.calendar_asha);
        tvEventDetails = view.findViewById(R.id.tv_event_details);
        
        viewModel = new ViewModelProvider(requireActivity()).get(SharedViewModel.class);
        
        calendarView.setOnDateChangeListener((view1, year, month, dayOfMonth) -> {
            String date = dayOfMonth + "/" + (month + 1) + "/" + year;
            Toast.makeText(getContext(), "Selected: " + date, Toast.LENGTH_SHORT).show();
            // In a real app, query database for events on this date
            tvEventDetails.setText("No events on " + date);
        });

        // Add dummy event button
        view.findViewById(R.id.btn_add_event).setOnClickListener(v -> {
            AshaVisitEntity visit = new AshaVisitEntity();
            visit.visitDate = System.currentTimeMillis();
            visit.visitType = "Routine ASHA Visit";
            visit.notes = "Check blood pressure and medicine stock.";
            viewModel.insertAshaVisit(visit);
            Toast.makeText(getContext(), "Event Added", Toast.LENGTH_SHORT).show();
        });

        return view;
    }
}
