package com.asif.cse.doctor_prescription;


import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PrescriptionServiceImplement  implements PrescriptionServices {
    
    @Autowired private PrescriptionRepository prescriptionReop;
    
    //get all prescription
    @Override 
    public List<Prescription> getAllPrescription()
    {
        return prescriptionReop.findAll();
    }
    
    //Save One prescription
    @Override 
    public void save(Prescription prescription)
    {
        prescriptionReop.save(prescription);
    }
    
    //get Prescription by id 
    @Override 
    public Prescription getById(Long id)
    {
        Optional<Prescription> optional = prescriptionReop.findById(id);
        Prescription prescription = null;
        if (optional.isPresent())
            prescription = optional.get();
        else
            throw new RuntimeException(
                    "Prescription not found for id : " + id);
        return prescription;
    }
    
//    @Override 
//    public List<Prescription> getPrescriptionByDate(String date)
//    {
       
      //  List<Prescription> listPrescriptionByDate = prescriptionReop.findAllByPrescriptionDate(date);
        //Prescription prescription = null;
//        if (!aList.isEmpty())
//            prescription = optional.get();
//        else
//            throw new RuntimeException(
//                    "prescription not found for id : " + id);
//        implement letter
//        return prescription;
//        return null;
//    }
    @Override 
    public void deleteViaId(long id)
    {
        prescriptionReop.deleteById(id);
    }

//    @Override
//    public long countPrescription() {
//        
//        return prescriptionReop.count();
//    }


}
