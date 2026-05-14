package com.kushal.arogyasahaya.viewmodel;

import android.app.Application;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.kushal.arogyasahaya.entities.AshaVisitEntity;
import com.kushal.arogyasahaya.entities.MedicineEntity;
import com.kushal.arogyasahaya.entities.ProfileEntity;
import com.kushal.arogyasahaya.entities.VitalLogEntity;
import com.kushal.arogyasahaya.repository.ArogyaRepository;

import java.util.List;

public class SharedViewModel extends AndroidViewModel {
    private ArogyaRepository repository;
    private LiveData<ProfileEntity> profile;
    private LiveData<List<MedicineEntity>> allMedicines;
    private LiveData<List<VitalLogEntity>> allVitals;
    private LiveData<List<VitalLogEntity>> last7DaysVitals;
    private LiveData<List<AshaVisitEntity>> allVisits;

    public SharedViewModel(Application application) {
        super(application);
        repository = new ArogyaRepository(application);
        profile = repository.getProfile();
        allMedicines = repository.getAllMedicines();
        allVitals = repository.getAllVitals();
        last7DaysVitals = repository.getLast7DaysVitals();
        allVisits = repository.getAllVisits();
    }

    // Profile
    public LiveData<ProfileEntity> getProfile() { return profile; }
    public void insertProfile(ProfileEntity p) { repository.insertProfile(p); }

    // Medicines
    public LiveData<List<MedicineEntity>> getAllMedicines() { return allMedicines; }
    public void insertMedicine(MedicineEntity m) { repository.insertMedicine(m); }
    public void deleteMedicine(MedicineEntity m) { repository.deleteMedicine(m); }

    // Vitals
    public LiveData<List<VitalLogEntity>> getAllVitals() { return allVitals; }
    public LiveData<List<VitalLogEntity>> getLast7DaysVitals() { return last7DaysVitals; }
    public void insertVitalLog(VitalLogEntity v) { repository.insertVitalLog(v); }

    // ASHA
    public LiveData<List<AshaVisitEntity>> getAllVisits() { return allVisits; }
    public void insertAshaVisit(AshaVisitEntity a) { repository.insertAshaVisit(a); }
}
