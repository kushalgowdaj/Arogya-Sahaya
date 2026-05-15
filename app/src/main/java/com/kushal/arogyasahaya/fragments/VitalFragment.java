package com.kushal.arogyasahaya.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import android.app.AlertDialog;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.Description;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.kushal.arogyasahaya.R;
import com.kushal.arogyasahaya.adapters.VitalAdapter;
import com.kushal.arogyasahaya.entities.VitalLogEntity;
import com.kushal.arogyasahaya.viewmodel.SharedViewModel;

import java.util.ArrayList;
import java.util.List;

public class VitalFragment extends Fragment {

    private SharedViewModel viewModel;
    private VitalAdapter adapter;
    private LineChart lineChart;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_vital, container, false);
        
        lineChart = view.findViewById(R.id.chart_vitals);
        setupChart();

        RecyclerView recyclerView = view.findViewById(R.id.recycler_vitals);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setHasFixedSize(true);
        
        adapter = new VitalAdapter();
        recyclerView.setAdapter(adapter);
        
        viewModel = new ViewModelProvider(requireActivity()).get(SharedViewModel.class);
        
        viewModel.getAllVitals().observe(getViewLifecycleOwner(), vitals -> {
            adapter.setVitals(vitals);
        });

        viewModel.getLast7DaysVitals().observe(getViewLifecycleOwner(), this::updateChart);
        
        view.findViewById(R.id.btn_add_vital).setOnClickListener(v -> showAddVitalDialog());

        return view;
    }

    private void showAddVitalDialog() {
        View dialogView = LayoutInflater.from(getContext()).inflate(R.layout.dialog_add_vital, null);
        EditText etSysBp = dialogView.findViewById(R.id.et_sys_bp);
        EditText etDiaBp = dialogView.findViewById(R.id.et_dia_bp);
        EditText etHr = dialogView.findViewById(R.id.et_heart_rate);
        EditText etGlucose = dialogView.findViewById(R.id.et_glucose);

        new AlertDialog.Builder(getContext())
                .setView(dialogView)
                .setPositiveButton("Save", (dialog, which) -> {
                    VitalLogEntity vital = new VitalLogEntity();
                    vital.timestamp = System.currentTimeMillis();
                    
                    try { vital.systolicBp = Integer.parseInt(etSysBp.getText().toString()); } catch (Exception ignored){}
                    try { vital.diastolicBp = Integer.parseInt(etDiaBp.getText().toString()); } catch (Exception ignored){}
                    try { vital.heartRate = Integer.parseInt(etHr.getText().toString()); } catch (Exception ignored){}
                    try { vital.bloodGlucose = Integer.parseInt(etGlucose.getText().toString()); } catch (Exception ignored){}
                    
                    if (vital.systolicBp == 0 && vital.heartRate == 0 && vital.bloodGlucose == 0) {
                        Toast.makeText(getContext(), "Please enter at least one value", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    
                    viewModel.insertVitalLog(vital);
                    Toast.makeText(getContext(), "Vitals Saved", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void setupChart() {
        Description desc = new Description();
        desc.setText("Systolic BP (Last 7 Logs)");
        lineChart.setDescription(desc);
        lineChart.setNoDataText("No vitals data available");
    }

    private void updateChart(List<VitalLogEntity> vitals) {
        if (vitals == null || vitals.isEmpty()) return;

        List<Entry> entries = new ArrayList<>();
        // Chart typically graphs left to right, Room sorts DESC. We should reverse for chart.
        for (int i = 0; i < vitals.size(); i++) {
            VitalLogEntity vital = vitals.get(vitals.size() - 1 - i);
            entries.add(new Entry(i, vital.systolicBp));
        }

        LineDataSet dataSet = new LineDataSet(entries, "Systolic BP");
        dataSet.setColor(getResources().getColor(R.color.primaryColor, null));
        dataSet.setCircleColor(getResources().getColor(R.color.primaryDarkColor, null));
        dataSet.setLineWidth(2f);
        dataSet.setCircleRadius(4f);
        dataSet.setDrawValues(true);

        LineData lineData = new LineData(dataSet);
        lineChart.setData(lineData);
        lineChart.invalidate(); // refresh
    }
}
