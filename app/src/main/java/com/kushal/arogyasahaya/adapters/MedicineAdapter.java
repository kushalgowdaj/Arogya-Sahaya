package com.kushal.arogyasahaya.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.kushal.arogyasahaya.R;
import com.kushal.arogyasahaya.entities.MedicineEntity;

import java.util.ArrayList;
import java.util.List;

public class MedicineAdapter extends RecyclerView.Adapter<MedicineAdapter.MedicineViewHolder> {

    private List<MedicineEntity> medicines = new ArrayList<>();

    @NonNull
    @Override
    public MedicineViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_medicine, parent, false);
        return new MedicineViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull MedicineViewHolder holder, int position) {
        MedicineEntity current = medicines.get(position);
        holder.tvName.setText(current.medicineName);
        holder.tvDosage.setText("Dosage: " + current.dosage);
        
        StringBuilder timing = new StringBuilder();
        if (current.morning) timing.append("Morning • ");
        if (current.afternoon) timing.append("Afternoon • ");
        if (current.night) timing.append("Night • ");
        
        String timeStr = timing.toString();
        if (timeStr.endsWith(" • ")) {
            timeStr = timeStr.substring(0, timeStr.length() - 3);
        }
        holder.tvTiming.setText(timeStr);
    }

    @Override
    public int getItemCount() {
        return medicines.size();
    }

    public void setMedicines(List<MedicineEntity> medicines) {
        this.medicines = medicines;
        notifyDataSetChanged();
    }

    class MedicineViewHolder extends RecyclerView.ViewHolder {
        private TextView tvName;
        private TextView tvDosage;
        private TextView tvTiming;

        public MedicineViewHolder(View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_medicine_name);
            tvDosage = itemView.findViewById(R.id.tv_medicine_dosage);
            tvTiming = itemView.findViewById(R.id.tv_medicine_timing);
        }
    }
}
