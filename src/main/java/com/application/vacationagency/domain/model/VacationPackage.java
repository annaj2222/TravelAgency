package com.application.vacationagency.domain.model;

import com.application.vacationagency.domain.enums.PackageCategory;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "vacation_package")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VacationPackage {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, length = 160)
    private String title;

    @Column(nullable = false, length = 2000)
    private String description;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "destination_id", nullable = false)
    private Destination destination;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal pricePerNight;

    @Column(nullable = false)
    private Integer maxGuests;

    @Column(nullable = false)
    private LocalDate availableFrom;

    @Column(nullable = false)
    private LocalDate availableTo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private PackageCategory category;

    @Column(nullable = false)
    private Boolean active;

    @OneToMany(mappedBy = "vacationPackage")
    @Builder.Default
    private List<Booking> bookings = new ArrayList<>();

    @PrePersist
    void prePersist() {
        if (active == null) {
            active = true;
        }
    }
}
