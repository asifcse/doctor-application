package com.asif.cse.doctor_prescription;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AppUserServiceImplement implements AppUserServices {

    @Autowired private AppUserRepository appUserRepository;

    //get all user
    @Override 
    public List<AppUser> getAllAppUser(){
        return appUserRepository.findAll();
    }

    @Override
    public void save(AppUser appUser) {
        appUserRepository.save(appUser);
    }

    @Override
    public AppUser getById(Long id) {
        
        Optional<AppUser> optional = appUserRepository.findById(id);
        AppUser appUser = null;
        if (optional.isPresent())
            appUser = optional.get();
        else
            throw new RuntimeException(
                    "user not found for id : " + id);
        return appUser;
    }

    @Override
    public void deleteUsingId(long id) {
        appUserRepository.deleteById(id);
    }
    
    @Override 
    public AppUser getIndividualUser(String userName){

        AppUser appUser = appUserRepository.findAppUserByUserName(userName);
       
        if(appUser !=null){
            return appUser;
        }else{ 
            throw new RuntimeException(
                    "user not found for id : " + userName);
        }
    }
}
