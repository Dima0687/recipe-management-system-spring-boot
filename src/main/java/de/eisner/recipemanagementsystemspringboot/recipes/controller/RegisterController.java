package de.eisner.recipemanagementsystemspringboot.recipes.controller;

import de.eisner.recipemanagementsystemspringboot.recipes.domain.UserRegisterDTO;
import de.eisner.recipemanagementsystemspringboot.recipes.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/register")
public class RegisterController {

    private final AccountService accountService;

    public RegisterController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    public ResponseEntity<?> register(@Valid @RequestBody UserRegisterDTO registerDTO) {
        boolean isRegistered = accountService.registerNewUser(registerDTO);

        if (!isRegistered) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok().build();
    }

}
