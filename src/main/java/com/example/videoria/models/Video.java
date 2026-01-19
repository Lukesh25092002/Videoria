package com.example.videoria.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Setter;

@Entity
@Data
@AllArgsConstructor
public class Video {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Long id;

    private String title;
    private String director;
    private String genre;

    private VideoAvailabilityStatus availabilityStatus;

    protected Video() {}
    public Video(String title, String director, String genre) {
        this.title = title;
        this.director = director;
        this.genre = genre;
        availabilityStatus = VideoAvailabilityStatus.AVAILABLE;
    }
}
