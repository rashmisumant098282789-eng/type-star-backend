package com.typestar.typestar_backend.service;

import org.springframework.stereotype.Service;

@Service
public class TypingService {

    public double calculateWPM(String typedText, int timeInSeconds) {

        if (typedText == null || typedText.trim().isEmpty()
                || timeInSeconds <= 0) {
            return 0;
        }

        int words = typedText.trim().split("\\s+").length;
        double minutes = timeInSeconds / 60.0;

        return Math.round((words / minutes) * 100.0) / 100.0;
    }

    public double calculateAccuracy(String originalText, String typedText) {

        if (originalText == null || typedText == null
                || originalText.isEmpty()) {
            return 0;
        }

        int correct = 0;
        int length = Math.min(originalText.length(), typedText.length());

        for (int i = 0; i < length; i++) {
            if (originalText.charAt(i) == typedText.charAt(i)) {
                correct++;
            }
        }

        return Math.round(
            (correct * 100.0 / originalText.length()) * 100.0
        ) / 100.0;
    }
}
