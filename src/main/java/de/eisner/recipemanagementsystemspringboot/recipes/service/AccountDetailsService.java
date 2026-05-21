package de.eisner.recipemanagementsystemspringboot.recipes.service;

import de.eisner.recipemanagementsystemspringboot.recipes.adapter.UserDetailsAdapter;
import de.eisner.recipemanagementsystemspringboot.recipes.domain.Account;
import de.eisner.recipemanagementsystemspringboot.recipes.persistence.AccountRepository;
import org.jspecify.annotations.NullMarked;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class AccountDetailsService implements UserDetailsService {
    private final AccountRepository userRepository;

    public AccountDetailsService(AccountRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    @NullMarked
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Account user = userRepository
                .findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + email));

        return new UserDetailsAdapter(user);
    }
}
