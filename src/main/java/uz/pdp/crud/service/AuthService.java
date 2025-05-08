package uz.pdp.crud.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import uz.pdp.crud.repository.StudentRepository;

@Service
@RequiredArgsConstructor
public class AuthService implements UserDetailsService {
    private final StudentRepository studentRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return studentRepository.findByUsernameFetchRoles(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }
}
