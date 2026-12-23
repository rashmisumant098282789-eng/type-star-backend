package com.typestar.typestar_backend.service;

import org.springframework.stereotype.Service;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class TypingService {

    public Map<String, Object> calculateResult(
            String originalText,
            String typedText,
            long durationSeconds) {

        if (durationSeconds <= 0) {
            throw new IllegalArgumentException(
                "Duration must be greater than zero");
        }

        if (originalText == null) originalText = "";
        if (typedText == null) typedText = "";

        int correctCharacters = 0;
        int maxLength = Math.max(
            originalText.length(), typedText.length());

        for (int i = 0; i < Math.min(
                originalText.length(), typedText.length()); i++) {

            if (originalText.charAt(i) == typedText.charAt(i)) {
                correctCharacters++;
            }
        }

        int incorrectCharacters = maxLength - correctCharacters;

        double accuracy = maxLength == 0 ? 0 :
            (correctCharacters * 100.0 / maxLength);

        double wpm = (correctCharacters / 5.0)
                / (durationSeconds / 60.0);

        Map<String, Object> result = new LinkedHashMap<>();

        result.put("wpm", Math.round(wpm * 100.0) / 100.0);
        result.put("accuracy",
            Math.round(accuracy * 100.0) / 100.0);
        result.put("correctCharacters", correctCharacters);
        result.put("incorrectCharacters", incorrectCharacters);
        result.put("durationSeconds", durationSeconds);

        return result;
    }
}
