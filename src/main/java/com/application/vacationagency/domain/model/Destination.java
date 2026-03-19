package com.application.vacationagency.domain.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "destination")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Destination {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, length = 120)
    private String name;

    @Column(nullable = false, length = 120)
    private String country;

    @Column(nullable = false, length = 120)
    private String city;

    @Column(nullable = false, length = 200)
    private String headline;

    @Column(nullable = false, length = 2000)
    private String description;

    @Column(nullable = false, length = 500)
    private String heroImageUrl;

    @Column(nullable = false)
    private Boolean featured;

    @OneToMany(mappedBy = "destination")
    @Builder.Default
    private List<VacationPackage> packages = new ArrayList<>();

    @PrePersist
    void prePersist() {
        if (featured == null) {
            featured = false;
        }
    }
}
