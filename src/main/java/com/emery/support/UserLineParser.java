package com.emery.support;

import com.emery.pojo.User;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Component
public class UserLineParser {
    private static final String FIELD_SEPARATOR = ",";
    private static final int EXPECTED_FIELD_COUNT = 6;
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public User parse(String line) {
        String[] parts = line.split(FIELD_SEPARATOR);
        if (parts.length != EXPECTED_FIELD_COUNT) {
            throw new UserDataAccessException("Invalid user data line: " + line);
        }

        try {
            return new User(
                    Integer.parseInt(parts[0]),
                    parts[1],
                    parts[2],
                    parts[3],
                    Integer.parseInt(parts[4]),
                    LocalDateTime.parse(parts[5], DATE_TIME_FORMATTER)
            );
        } catch (RuntimeException ex) {
            throw new UserDataAccessException("Failed to parse user data line: " + line, ex);
        }
    }
}
