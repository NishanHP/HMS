package com.example.HMS.identity.internal;

import com.example.HMS.identity.SubscriptionTier;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.util.UUID;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(unique = true, nullable = false)
    private String iamSubject;

    private String email;
    private String displayName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SubscriptionTier subscriptionTier;

    @CreationTimestamp
    private Instant createdAt;
    @UpdateTimestamp
    private Instant updatedAt;


    public User(String iamSubject, String email, String displayName){
        this.iamSubject = iamSubject;
        this.email = email;
        this.displayName = displayName;
        this.subscriptionTier = SubscriptionTier.STANDARD;
    }

    public void updateProfile(String email, String displayName){
        this.email = email;
        this.displayName = displayName;
    }

    public void  changeSubscription(SubscriptionTier subscription){
        this.subscriptionTier = subscription;
    }
}
