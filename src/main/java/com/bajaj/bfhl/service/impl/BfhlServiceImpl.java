package com.bajaj.bfhl.service.impl;

import com.bajaj.bfhl.dto.BfhlRequest;
import com.bajaj.bfhl.dto.BfhlResponse;
import com.bajaj.bfhl.service.BfhlService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BfhlServiceImpl implements BfhlService {

    // User details based on instructions
    private static final String USER_ID = "anchal_modi_16092026";
    private static final String EMAIL = "anchalmodi230886@acropolis.in";
    private static final String ROLL_NUMBER = "ACROPOLIS230886";

    @Override
    public BfhlResponse processRequest(BfhlRequest request) {
        List<String> data = request.getData();
        if (data == null) {
            data = new ArrayList<>();
        }

        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();
        long sum = 0;

        for (String item : data) {
            if (item == null || item.isEmpty()) continue;
            
            // Check if item is a number (integer or negative)
            if (item.matches("-?\\d+")) {
                try {
                    long num = Long.parseLong(item);
                    sum += num;
                    if (num % 2 == 0) {
                        evenNumbers.add(item); // retain string representation
                    } else {
                        oddNumbers.add(item);
                    }
                } catch (NumberFormatException e) {
                    // It's a very large number, fallback to digit inspection
                    char lastDigit = item.charAt(item.length() - 1);
                    if (lastDigit == '0' || lastDigit == '2' || lastDigit == '4' || lastDigit == '6' || lastDigit == '8') {
                        evenNumbers.add(item);
                    } else {
                        oddNumbers.add(item);
                    }
                }
            } 
            // Check if item is purely alphabetic
            else if (item.matches("[a-zA-Z]+")) {
                alphabets.add(item.toUpperCase()); // convert to uppercase
            } 
            // Otherwise consider it a special character or mixed
            else {
                specialCharacters.add(item);
            }
        }

        String concatString = generateConcatString(data);

        return BfhlResponse.builder()
                .isSuccess(true)
                .userId(USER_ID)
                .email(EMAIL)
                .rollNumber(ROLL_NUMBER)
                .oddNumbers(oddNumbers)
                .evenNumbers(evenNumbers)
                .alphabets(alphabets)
                .specialCharacters(specialCharacters)
                .sum(String.valueOf(sum))
                .concatString(concatString)
                .build();
    }

    private String generateConcatString(List<String> data) {
        // Take all alphabetical characters from input
        List<String> originalAlphabets = data.stream()
                .filter(item -> item != null && item.matches("[a-zA-Z]+"))
                .collect(Collectors.toList());
        
        // Combined
        String combined = String.join("", originalAlphabets);
        
        // Reverse them
        String reversed = new StringBuilder(combined).reverse().toString();
        
        // Convert alternating caps (first letter capital, second lowercase, etc.)
        StringBuilder alternatingCaps = new StringBuilder();
        for (int i = 0; i < reversed.length(); i++) {
            char c = reversed.charAt(i);
            if (i % 2 == 0) {
                alternatingCaps.append(Character.toUpperCase(c));
            } else {
                alternatingCaps.append(Character.toLowerCase(c));
            }
        }
        
        return alternatingCaps.toString();
    }
}
