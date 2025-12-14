package org.example.service;

import org.example.model.Book;
import org.example.model.BorrowingRecord;
import org.example.model.Patron;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;
import java.util.stream.Collectors;

public class RecommendationService {
    private static final Logger logger = LoggerFactory.getLogger(RecommendationService.class);

    public List<Book> generateRecommendations(Patron patron, List<Book> allBooks, Map<String, Patron> allPatrons) {
        logger.info("Generating recommendations for patron: {}", patron.getPatronId());
        
        Map<String, Integer> authorFrequency = new HashMap<>();
        Map<String, Integer> genreFrequency = new HashMap<>();
        
        for (BorrowingRecord record : patron.getBorrowingHistory()) {
            for (Book book : allBooks) {
                if (book.getIsbn().equals(record.getIsbn())) {
                    authorFrequency.put(book.getAuthor(), 
                        authorFrequency.getOrDefault(book.getAuthor(), 0) + 1);
                }
            }
        }
        
        for (String preference : patron.getPreferences()) {
            genreFrequency.put(preference, genreFrequency.getOrDefault(preference, 0) + 1);
        }
        
        String preferredAuthor = authorFrequency.entrySet().stream()
            .max(Map.Entry.comparingByValue())
            .map(Map.Entry::getKey)
            .orElse(null);
        
        Set<String> borrowedIsbns = patron.getBorrowingHistory().stream()
            .map(BorrowingRecord::getIsbn)
            .collect(Collectors.toSet());
        
        List<Book> recommendations = new ArrayList<>();
        
        for (Book book : allBooks) {
            if (!borrowedIsbns.contains(book.getIsbn()) && book.isAvailable()) {
                boolean shouldRecommend = false;
                
                if (preferredAuthor != null && book.getAuthor().equals(preferredAuthor)) {
                    shouldRecommend = true;
                }
                
                if (!patron.getPreferences().isEmpty()) {
                    for (String preference : patron.getPreferences()) {
                        if (book.getTitle().toLowerCase().contains(preference.toLowerCase()) ||
                            book.getAuthor().toLowerCase().contains(preference.toLowerCase())) {
                            shouldRecommend = true;
                            break;
                        }
                    }
                }
                
                if (shouldRecommend) {
                    recommendations.add(book);
                }
            }
        }
        
        recommendations.sort((b1, b2) -> {
            int score1 = calculateScore(b1, preferredAuthor, patron.getPreferences());
            int score2 = calculateScore(b2, preferredAuthor, patron.getPreferences());
            return Integer.compare(score2, score1);
        });
        
        return recommendations.stream().limit(10).collect(Collectors.toList());
    }
    
    private int calculateScore(Book book, String preferredAuthor, List<String> preferences) {
        int score = 0;
        if (preferredAuthor != null && book.getAuthor().equals(preferredAuthor)) {
            score += 10;
        }
        for (String preference : preferences) {
            if (book.getTitle().toLowerCase().contains(preference.toLowerCase()) ||
                book.getAuthor().toLowerCase().contains(preference.toLowerCase())) {
                score += 5;
            }
        }
        return score;
    }
}

