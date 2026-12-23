package com.typestar.typestar_backend.controller;

import com.typestar.typestar_backend.model.TypingResult;
import com.typestar.typestar_backend.model.repository.TypingResultRepository;
import com.typestar.typestar_backend.service.TypingService;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.Map;

@RestController
@RequestMapping("/api/typing")
@CrossOrigin(origins = "*")
public class TypingController {

    private final TypingService typingService;
    private final TypingResultRepository repository;

    public TypingController(
            TypingService typingService,
            TypingResultRepository repository) {
        this.typingService = typingService;
        this.repository = repository;
    }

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

    @PostMapping("/result")
    public ResponseEntity<?> submitResult(
            @RequestBody Map<String, Object> request) {

        String originalText =
                (String) request.get("originalText");

        String typedText =
                (String) request.get("typedText");

        Object timeValue = request.get("timeSeconds");

        if (originalText == null || originalText.isBlank()
                || typedText == null
                || !(timeValue instanceof Number)
                || ((Number) timeValue).intValue() <= 0) {

            return ResponseEntity.badRequest()
                    .body("Invalid typing data");
        }

        int timeSeconds =
                ((Number) timeValue).intValue();

        double wpm =
                typingService.calculateWPM(
                        typedText, timeSeconds);

        double accuracy =
                typingService.calculateAccuracy(
                        originalText, typedText);

        TypingResult result = new TypingResult();

        result.setWpm(wpm);
        result.setAccuracy(accuracy);
        result.setTimeSeconds(timeSeconds);
        result.setTypedText(typedText);

        TypingResult savedResult =
                repository.save(result);

        return ResponseEntity.ok(savedResult);
    }
}
