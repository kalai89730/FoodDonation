//package com.zerowasteconnect.fooddonation.model;
//
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//import org.springframework.security.core.userdetails.UserDetails;
//
//import java.util.Collection;
//import java.util.Collections;
//import java.util.List;
//import java.util.Set;
//
//public class UserPrincipal implements UserDetails {
//    private Users user;
//    public UserPrincipal(Users user){
//        this.user=user;
//    }
//
//
////    @Override
////    public Collection<? extends GrantedAuthority> getAuthorities() {
////        return Collections.singleton(new SimpleGrantedAuthority("ROLE_"+user.getRole().name()));
////
////    }
//    @Override
//    public Collection<? extends GrantedAuthority> getAuthorities() {
//        return List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().name()));
//    }
//
////@Override
////public Collection<? extends GrantedAuthority> getAuthorities() {
////    // You can return roles here if needed
////    return Collections.emptyList(); // No roles yet
////}
//
//    @Override
//    public String getPassword() {
//        return user.getPassword();
//    }
//
//    @Override
//    public String getUsername() {
//        return user.getName();
//    }
//}
package com.zerowasteconnect.fooddonation.model;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

public class UserPrincipal implements UserDetails {
    private final Users user;

    public UserPrincipal(Users user) {
        this.user = user;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().name()));
    }


    @Override
    public String getPassword() {
        return user.getPassword();
    }

    @Override
    public String getUsername() {
        // ✅ FIXED: Spring Security should use email as username
        return user.getEmail();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return Status.APPROVED.equals(user.getStatus());
    }


    // Getter for accessing User object if needed
    public Users getUser() {
        return user;
    }
}
