package com.kushal.arogyasahaya.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.kushal.arogyasahaya.R;
import com.kushal.arogyasahaya.entities.VitalLogEntity;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class VitalAdapter extends RecyclerView.Adapter<VitalAdapter.VitalViewHolder> {

    private List<VitalLogEntity> vitals = new ArrayList<>();
    private SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy HH:mm", Locale.getDefault());

    @NonNull
    @Override
    public VitalViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_vital, parent, false);
        return new VitalViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull VitalViewHolder holder, int position) {
        VitalLogEntity current = vitals.get(position);
        
        holder.tvDate.setText(sdf.format(new Date(current.timestamp)));
        holder.tvBp.setText("BP: " + current.systolicBp + "/" + current.diastolicBp);
        holder.tvHr.setText("HR: " + current.heartRate + " bpm");
        holder.tvGlucose.setText("Glucose: " + current.bloodGlucose + " mg/dL");
    }

    @Override
    public int getItemCount() {
        return vitals.size();
    }

    public void setVitals(List<VitalLogEntity> vitals) {
        this.vitals = vitals;
        notifyDataSetChanged();
    }

    class VitalViewHolder extends RecyclerView.ViewHolder {
        private TextView tvDate;
        private TextView tvBp;
        private TextView tvHr;
        private TextView tvGlucose;

        public VitalViewHolder(View itemView) {
            super(itemView);
            tvDate = itemView.findViewById(R.id.tv_vital_date);
            tvBp = itemView.findViewById(R.id.tv_vital_bp);
            tvHr = itemView.findViewById(R.id.tv_vital_hr);
            tvGlucose = itemView.findViewById(R.id.tv_vital_glucose);
        }
    }
}
