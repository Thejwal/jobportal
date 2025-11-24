package com.practice.jobportal.services;

import com.practice.jobportal.entity.Users;
import com.practice.jobportal.repository.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.practice.jobportal.Util.CustomUserDetails;
@Service
public class CustomUserDetailsSerivce implements UserDetailsService {

    private final UsersRepository usersRepository;
    @Autowired
    public CustomUserDetailsSerivce(UsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users user = usersRepository.findByEmail(username).orElseThrow(
                () -> new UsernameNotFoundException("User not found"));
        return new CustomUserDetails(user);
    }
}
