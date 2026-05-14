package com.kushal.arogyasahaya.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.kushal.arogyasahaya.dao.AshaVisitDao;
import com.kushal.arogyasahaya.dao.MedicineDao;
import com.kushal.arogyasahaya.dao.ProfileDao;
import com.kushal.arogyasahaya.dao.VitalLogDao;
import com.kushal.arogyasahaya.database.ArogyaDatabase;
import com.kushal.arogyasahaya.entities.AshaVisitEntity;
import com.kushal.arogyasahaya.entities.MedicineEntity;
import com.kushal.arogyasahaya.entities.ProfileEntity;
import com.kushal.arogyasahaya.entities.VitalLogEntity;

import java.util.List;

public class ArogyaRepository {
    private ProfileDao profileDao;
    private MedicineDao medicineDao;
    private VitalLogDao vitalLogDao;
    private AshaVisitDao ashaVisitDao;

    public ArogyaRepository(Application application) {
        ArogyaDatabase db = ArogyaDatabase.getDatabase(application);
        profileDao = db.profileDao();
        medicineDao = db.medicineDao();
        vitalLogDao = db.vitalLogDao();
        ashaVisitDao = db.ashaVisitDao();
    }

    // Profile
    public LiveData<ProfileEntity> getProfile() {
        return profileDao.getProfile();
    }

    public void insertProfile(ProfileEntity profile) {
        ArogyaDatabase.databaseWriteExecutor.execute(() -> {
            profileDao.insert(profile);
        });
    }

    // Medicines
    public LiveData<List<MedicineEntity>> getAllMedicines() {
        return medicineDao.getAllMedicines();
    }

    public void insertMedicine(MedicineEntity medicine) {
        ArogyaDatabase.databaseWriteExecutor.execute(() -> {
            medicineDao.insert(medicine);
        });
    }

    public void deleteMedicine(MedicineEntity medicine) {
        ArogyaDatabase.databaseWriteExecutor.execute(() -> {
            medicineDao.delete(medicine);
        });
    }

    // Vitals
    public LiveData<List<VitalLogEntity>> getAllVitals() {
        return vitalLogDao.getAllVitals();
    }
    
    public LiveData<List<VitalLogEntity>> getLast7DaysVitals() {
        return vitalLogDao.getLast7DaysVitals();
    }

    public void insertVitalLog(VitalLogEntity vitalLog) {
        ArogyaDatabase.databaseWriteExecutor.execute(() -> {
            vitalLogDao.insert(vitalLog);
        });
    }

    // ASHA Visits
    public LiveData<List<AshaVisitEntity>> getAllVisits() {
        return ashaVisitDao.getAllVisits();
    }

    public void insertAshaVisit(AshaVisitEntity visit) {
        ArogyaDatabase.databaseWriteExecutor.execute(() -> {
            ashaVisitDao.insert(visit);
        });
    }
}
