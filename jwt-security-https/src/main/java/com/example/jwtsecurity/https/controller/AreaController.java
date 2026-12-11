package com.example.jwtsecurity.https.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class AreaController {

    @GetMapping("/area-pubblica")
    public ResponseEntity<Map<String, String>> areaPubblica() {
        return ResponseEntity.ok(Map.of(
                "message", "Benvenuto nell'area pubblica (HTTPS)!"
        ));
    }

    @GetMapping("/area-protetta")
    public ResponseEntity<Map<String, String>> areaProtetta(Authentication authentication) {
        return ResponseEntity.ok(Map.of(
                "message", "Accesso consentito all'area protetta (HTTPS)!",
                "username", authentication.getName()
        ));
    }
}
