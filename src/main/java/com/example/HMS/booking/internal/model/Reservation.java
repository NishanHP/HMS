package com.example.HMS.booking.internal.model;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.type.SqlTypes;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Map;
import java.util.UUID;

@Entity
@Table(name = "reservations")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private UUID userId;

    @Column(nullable = false)
    private LocalDate checkIn;

    @Column(nullable = false)
    private LocalDate checkOut;

    @Column(nullable = false)
    private short roomCount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ReservationStatus status;

    @Column(nullable = false)
    private Integer priorityScore;

    private Instant expiresAt;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(nullable = false)
    private Map<String, Object> priceSnapshot;

    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(nullable = false, length = 3)
    private String currency;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal totalAmount;

    @Version
    private Long version;

    @CreationTimestamp
    private Instant createdAt;

    @UpdateTimestamp
    private Instant updatedAt;

    public Reservation(UUID userId, LocalDate checkInDate, LocalDate checkOutDate, Short roomCount, Map<String, Object> priceSnapshot, Instant expiresAt, BigDecimal totalAmount, String currency) {
        if ( checkInDate == null || checkOutDate == null ) {
            throw new IllegalArgumentException("checkInDate and checkOutDate must not be null");
        }

        if( roomCount < 1 || roomCount > 3) {
            throw new IllegalArgumentException("roomCount must be between 1 and 3");
        }

        if( priceSnapshot == null || expiresAt == null ) {
            throw new IllegalArgumentException("priceSnapshot and expiresAt must not be null");
        }

        if(!checkOutDate.isAfter(checkInDate) ) {
            throw new IllegalArgumentException("checkOut must be after checkIn");
        }

        if ( userId == null || totalAmount == null || currency == null ) {
            throw new IllegalArgumentException("userId or totalAmount and currency must not be null");
        }

        this.userId = userId;
        this.checkIn = checkInDate;
        this.checkOut = checkOutDate;
        this.roomCount = roomCount;
        this.expiresAt = expiresAt;
        this.status = ReservationStatus.HELD;
        this.priceSnapshot = Map.copyOf(priceSnapshot);
        this.priorityScore = 0;
        this.totalAmount = totalAmount;
        this.currency = currency;
    }

}
