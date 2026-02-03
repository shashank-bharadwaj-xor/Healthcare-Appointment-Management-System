
package com.hams.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.hams.entity.Doctor;
import com.hams.entity.Patient;
import com.hams.entity.Receptionist;
import com.hams.entity.User;
import com.hams.repository.DoctorRepository;
import com.hams.repository.PatientRepository;
import com.hams.repository.ReceptionistRepository;
import com.hams.repository.UserRepository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
public class UserService implements UserDetailsService {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private ReceptionistRepository receptionistRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserRepository userRepository;

    public Doctor registerDoctor(Doctor doctor) {
        doctor.setPassword(passwordEncoder.encode(doctor.getPassword()));
        doctor.setRole("ROLE_DOCTOR"); // Important!
        return doctorRepository.save(doctor);
    }


    public Patient registerPatient(Patient patient) {
        patient.setPassword(passwordEncoder.encode(patient.getPassword()));
        patient.setRole("ROLE_PATIENT");
        return patientRepository.save(patient);
    }
    public Receptionist registerReceptionist(Receptionist receptionist) {
        receptionist.setPassword(passwordEncoder.encode(receptionist.getPassword()));
        receptionist.setRole("ROLE_RECEPTIONIST");
        return receptionistRepository.save(receptionist);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException("User not found");
        }

        String role = user.getRole();
        if (role == null || role.isBlank()) {
            role = "ROLE_USER"; // default role
        }

        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                Collections.singletonList(new SimpleGrantedAuthority(role))
        );
    }


    public User getUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    public User registerUser(User user){
        // if(userRepository.existsByByEmail(user.getEmail())){
        //     throw new UserExistsException("User Already exists with email "+user.getEmail());
        // }
        // else if(userRepository.existsByUsername(user.getUsername())){
        //     throw new UserExistsException("User Already exists with the Username "+user.getUsername());
        // }
        // else{
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            return userRepository.save(user);
        // }
    }

    public boolean existsByUsername(String username){
        return userRepository.existsByUsername(username);
    }
}
