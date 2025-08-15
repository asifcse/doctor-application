package com.asif.cse.doctor_prescription;

import java.util.List;


public interface AppUserServices {
    
    List<AppUser> getAllAppUser();
    void save(AppUser appUser);
    AppUser getById(Long id);
    void deleteUsingId(long id);
    AppUser getIndividualUser(String userName);
}
