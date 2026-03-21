package com.app.userservice.model;

/*import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;*/
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
/*import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;*/

import java.time.LocalDateTime;

/*@Entity(name = "user_table")*/
@Data
//@NoArgsConstructor
@Document(collection = "users")
public class User {

/*    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)*/
    @Id
    private String id;

    private String firstName;
    private String lastName;

    @Indexed(unique = true)
    private String email;
    private String phone;

//    @Enumerated(EnumType.STRING)
    private UserRole role = UserRole.CUSTOMER;

/*    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "address_id", referencedColumnName = "id")*/
    private Address address;

//    @CreationTimestamp
    @CreatedDate
    private LocalDateTime createdAt;

//    @UpdateTimestamp
    @LastModifiedDate
    private LocalDateTime updatedAt;
}
