package com.example.UberReviewService.models;


import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.sql.Timestamp;
import java.util.Date;


@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
//@EntityListeners(AuditingEntityListener.class)
@Table(name = "booking_review")
@Inheritance(strategy = InheritanceType.JOINED)
public class Review extends  BaseModel {

//    @Id     // this annotations makes id a primary key
//    @GeneratedValue(strategy = GenerationType.IDENTITY) // identity means auto increment
//    private  Long id;

    @Column(nullable = false)
    private   String content;

    private Double rating;




    @Override
    public String toString(){
        return "Review" + this.content + " " +this.rating + " " +this.createdAt;
    }

}


