package de.eisner.recipemanagementsystemspringboot.recipes.service;

import de.eisner.recipemanagementsystemspringboot.recipes.domain.Account;
import de.eisner.recipemanagementsystemspringboot.recipes.domain.UserRegisterDTO;
import de.eisner.recipemanagementsystemspringboot.recipes.persistence.AccountRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AccountService {

    private final AccountRepository accountRepository;
    private final PasswordEncoder passwordEncoder;

    public AccountService(AccountRepository accountRepository, PasswordEncoder passwordEncoder) {
        this.accountRepository = accountRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public boolean registerNewUser(UserRegisterDTO registrationData) {
        if (accountRepository.findByEmail(registrationData.email()).isPresent()) {
            return false;
        }

        Account newUser = new Account();
        newUser.setEmail(registrationData.email());

        String encodedPassword = passwordEncoder.encode(registrationData.password());
        newUser.setPassword(encodedPassword);
        newUser.setAuthority("ROLE_USER");

        accountRepository.save(newUser);

        return true;
    }
}
