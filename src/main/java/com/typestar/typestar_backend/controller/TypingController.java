package com.typestar.typestar_backend.controller;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/typing")
@CrossOrigin(origins = "*")
public class TypingController {

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Type Star Typing Speed Test!";
    }

    @GetMapping("/sample-text")
    public Map<String, String> getSampleText() {
        String text = "Practice makes a person perfect. "
                + "Keep typing to improve your speed and accuracy.";

        return Map.of("text", text);
    }
}
