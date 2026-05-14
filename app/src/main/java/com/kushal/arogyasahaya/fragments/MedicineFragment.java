package com.kushal.arogyasahaya.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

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
        
        view.findViewById(R.id.btn_add_medicine).setOnClickListener(v -> {
            // Simulated adding medicine for dummy data
            MedicineEntity med = new MedicineEntity();
            med.medicineName = "Paracetamol";
            med.dosage = "500mg";
            med.morning = true;
            med.night = true;
            viewModel.insertMedicine(med);
        });

        return view;
    }
}
