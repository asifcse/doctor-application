
package com.asif.cse.doctor_prescription;

import java.util.List;

public interface PrescriptionServices {
    List<Prescription> getAllPrescription();
    void save(Prescription prescription);
    Prescription getById(Long id);
   // List<Prescription> getPrescriptionByDate(String date);
   // long countPrescription();
    void deleteViaId(long id);
}
