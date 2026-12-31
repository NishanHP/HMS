package com.example.HMS.inventory.internel.model;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "room_allocations")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class RoomAllocation {

    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private UUID reservationId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "room_id")
    private Room room;

    @Column(nullable = false)
    private LocalDate checkIn;

    @Column(nullable = false)
    private LocalDate checkOut;

    private Short pairGroup;

    @Column(nullable = false)
    private boolean active;

    @CreationTimestamp
    private Instant createdAt;

    public RoomAllocation(UUID reservationId, Room room, LocalDate checkIn, LocalDate checkOut, Short pairGroup) {
        if(reservationId == null) throw new IllegalArgumentException("reservationId cannot be null");
        if(room == null) throw new IllegalArgumentException("room cannot be null");
        if(checkIn == null) throw new IllegalArgumentException("checkIn cannot be null");
        if(checkOut == null) throw new IllegalArgumentException("checkOut cannot be null");
        if( pairGroup != null && pairGroup <= 0) throw new IllegalArgumentException("pairGroup cannot be 0");
        if(!checkOut.isAfter(checkIn)) throw new IllegalArgumentException("checkIn cannot be before checkOut");

        this.reservationId = reservationId;
        this.room = room;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.active = true;
        this.pairGroup = pairGroup;
    }

    public void roomDeactive(){
        this.active = false;
    }
}
