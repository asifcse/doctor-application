
package com.asif.cse.doctor_prescription;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PrescriptionRepository extends JpaRepository<Prescription,Long>{
    
 //   List<Prescription> findAllByPrescriptionDate(String date);
}
