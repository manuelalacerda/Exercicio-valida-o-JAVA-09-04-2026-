package br.fiap.com.rpg.character.controller;

import br.fiap.com.rpg.character.validation.Character;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/characters")
public class CharacterController {

    @PostMapping
    public ResponseEntity<?> create(@RequestBody @Valid Character character) {
        return ResponseEntity.ok("Personagem criado com sucesso!");
    }
}