package com.example.Login_System.service;

import com.example.Login_System.entity.StudentAuth;
import com.example.Login_System.entity.User;
import com.example.Login_System.repository.UnifiedRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired private UserRepository userRepo;
    @Autowired private StudentRepository studentRepo;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User u = userRepo.findByEmail(email).orElse(null);
        if (u != null) {
            return new org.springframework.security.core.userdetails.User(
                    u.getEmail(), u.getPassword(),
                    List.of(new SimpleGrantedAuthority(u.getRole()))
            );
        }

        StudentAuth s = studentRepo.findByEmail(email).orElse(null);
        if (s != null) {
            return new org.springframework.security.core.userdetails.User(
                    s.getEmail(), s.getPassword(),
                    List.of(new SimpleGrantedAuthority("ROLE_STUDENT"))
            );
        }

        throw new UsernameNotFoundException("User not found: " + email);
    }
}