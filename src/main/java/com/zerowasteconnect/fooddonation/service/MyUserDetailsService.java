package com.zerowasteconnect.fooddonation.service;

import com.zerowasteconnect.fooddonation.model.UserPrincipal;
import com.zerowasteconnect.fooddonation.model.Users;
import com.zerowasteconnect.fooddonation.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {
    @Autowired
   UserRepository repo;
//    @Override
//    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//        Users user=repo.getByName(username);
//        if(user==null){
//            throw new UsernameNotFoundException("User Not Found");
//        }
//        return new UserPrincipal(user);
//
//    }
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Users user = repo.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));
        return new UserPrincipal(user);
    }
}
