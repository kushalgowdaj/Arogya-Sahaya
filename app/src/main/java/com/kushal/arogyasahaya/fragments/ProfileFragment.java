package com.kushal.arogyasahaya.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.kushal.arogyasahaya.R;
import com.kushal.arogyasahaya.entities.ProfileEntity;
import com.kushal.arogyasahaya.viewmodel.SharedViewModel;

public class ProfileFragment extends Fragment {

    private SharedViewModel viewModel;
    private EditText etName, etAge, etGender, etBloodGroup, etConditions, etEmergency;
    private ProfileEntity currentProfile;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        etName = view.findViewById(R.id.et_profile_name);
        etAge = view.findViewById(R.id.et_profile_age);
        etGender = view.findViewById(R.id.et_profile_gender);
        etBloodGroup = view.findViewById(R.id.et_profile_blood);
        etConditions = view.findViewById(R.id.et_profile_conditions);
        etEmergency = view.findViewById(R.id.et_profile_emergency);

        viewModel = new ViewModelProvider(requireActivity()).get(SharedViewModel.class);
        
        viewModel.getProfile().observe(getViewLifecycleOwner(), profile -> {
            if (profile != null) {
                currentProfile = profile;
                etName.setText(profile.name);
                etAge.setText(String.valueOf(profile.age));
                etGender.setText(profile.gender);
                etBloodGroup.setText(profile.bloodGroup);
                etConditions.setText(profile.chronicConditions);
                etEmergency.setText(profile.emergencyContact);
            } else {
                currentProfile = new ProfileEntity();
                currentProfile.id = 1;
            }
        });

        view.findViewById(R.id.btn_save_profile).setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            if (name.isEmpty()) {
                Toast.makeText(getContext(), "Name cannot be empty", Toast.LENGTH_SHORT).show();
                return;
            }
            currentProfile.name = name;
            try {
                currentProfile.age = Integer.parseInt(etAge.getText().toString());
            } catch (NumberFormatException e) {
                currentProfile.age = 0;
            }
            currentProfile.gender = etGender.getText().toString().trim();
            currentProfile.bloodGroup = etBloodGroup.getText().toString().trim();
            currentProfile.chronicConditions = etConditions.getText().toString().trim();
            currentProfile.emergencyContact = etEmergency.getText().toString().trim();

            viewModel.insertProfile(currentProfile);
            Toast.makeText(getContext(), "Profile Saved Successfully", Toast.LENGTH_SHORT).show();
        });

        return view;
    }
}
