package com.example.demo;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.util.*;

@Service
public class BookingService {

    private final Map<String, Set<String>> bookedSeats = new HashMap<>();
    private final File file = new File("booked-seats.json");
    private final ObjectMapper objectMapper = new ObjectMapper();

    // ✅ Load previously booked seats when app starts
    @PostConstruct
    public void loadBookedSeats() {
        if (file.exists()) {
            try {
                Map<String, List<String>> loadedData =
                        objectMapper.readValue(file, Map.class);
                for (Map.Entry<String, List<String>> entry : loadedData.entrySet()) {
                    bookedSeats.put(entry.getKey(), new HashSet<>(entry.getValue()));
                }
                System.out.println("✅ Loaded booked seats from file: " + file.getAbsolutePath());
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    // ✅ Save booked seats before app stops (or manually after each booking)
    @PreDestroy
    public void saveBookedSeats() {
        try {
            Map<String, List<String>> dataToSave = new HashMap<>();
            for (Map.Entry<String, Set<String>> entry : bookedSeats.entrySet()) {
                dataToSave.put(entry.getKey(), new ArrayList<>(entry.getValue()));
            }
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(file, dataToSave);
            System.out.println("💾 Saved booked seats to file.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public Set<String> getBookedSeats(String movieName) {
        return bookedSeats.getOrDefault(movieName, new HashSet<>());
    }

    public void bookSeats(String movieName, List<String> seats) {
        bookedSeats.putIfAbsent(movieName, new HashSet<>());
        bookedSeats.get(movieName).addAll(seats);
        saveBookedSeats(); // 👈 Save immediately after booking
    }
}
