package com.kushal.arogyasahaya.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import android.app.AlertDialog;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.kushal.arogyasahaya.R;
import com.kushal.arogyasahaya.adapters.MedicineAdapter;
import com.kushal.arogyasahaya.entities.MedicineEntity;
import com.kushal.arogyasahaya.viewmodel.SharedViewModel;

public class MedicineFragment extends Fragment {

    private SharedViewModel viewModel;
    private MedicineAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_medicine, container, false);
        
        RecyclerView recyclerView = view.findViewById(R.id.recycler_medicines);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setHasFixedSize(true);
        
        adapter = new MedicineAdapter();
        recyclerView.setAdapter(adapter);
        
        viewModel = new ViewModelProvider(requireActivity()).get(SharedViewModel.class);
        viewModel.getAllMedicines().observe(getViewLifecycleOwner(), medicines -> {
            adapter.setMedicines(medicines);
        });
        
        view.findViewById(R.id.btn_add_medicine).setOnClickListener(v -> showAddMedicineDialog());

        return view;
    }

    private void showAddMedicineDialog() {
        View dialogView = LayoutInflater.from(getContext()).inflate(R.layout.dialog_add_medicine, null);
        EditText etName = dialogView.findViewById(R.id.et_med_name);
        EditText etDosage = dialogView.findViewById(R.id.et_med_dosage);
        CheckBox cbMorning = dialogView.findViewById(R.id.cb_morning);
        CheckBox cbAfternoon = dialogView.findViewById(R.id.cb_afternoon);
        CheckBox cbNight = dialogView.findViewById(R.id.cb_night);
        EditText etNotes = dialogView.findViewById(R.id.et_med_notes);

        new AlertDialog.Builder(getContext())
                .setView(dialogView)
                .setPositiveButton("Save", (dialog, which) -> {
                    String name = etName.getText().toString().trim();
                    if (name.isEmpty()) {
                        Toast.makeText(getContext(), "Medicine name is required", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    MedicineEntity med = new MedicineEntity();
                    med.medicineName = name;
                    med.dosage = etDosage.getText().toString().trim();
                    med.morning = cbMorning.isChecked();
                    med.afternoon = cbAfternoon.isChecked();
                    med.night = cbNight.isChecked();
                    med.notes = etNotes.getText().toString().trim();
                    
                    viewModel.insertMedicine(med);
                    Toast.makeText(getContext(), "Medicine Added", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
