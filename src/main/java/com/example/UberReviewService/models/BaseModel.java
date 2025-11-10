package com.example.UberReviewService.models;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.util.Date;


@EntityListeners(AuditingEntityListener.class)
@MappedSuperclass
@Getter
@Setter
public abstract class BaseModel {

    @Id     // this annotations makes id a primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // identity means auto increment
    private  Long id;

    @Column(nullable = false)
    @Temporal(TemporalType.TIMESTAMP) // format of date
    @CreatedDate // this anatations tells the spring that only handle it for oblect update
   protected Date createdAt;

    @Column(nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    @LastModifiedDate
    protected Date updatedAt;


}
