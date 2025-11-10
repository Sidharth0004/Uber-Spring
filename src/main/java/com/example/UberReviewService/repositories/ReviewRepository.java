package com.example.UberReviewService.repositories;



import com.example.UberReviewService.models.Driver;
import com.example.UberReviewService.models.Passenger;
import com.example.UberReviewService.models.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review , Long> {


Integer countAllByRatingIsLessThanEqual(Integer givenRating);

List<Review> findAllByRatingIsLessThanEqual(Integer givenRating);

List<Review> findAllByCreatedAtBefore(Date date);

    //    @Query("SELECT r from  Booking b inner join Review r on b.review = r where b.id = :bookingId")
    @Query("SELECT r from  Booking b inner join Review r  where b.id = :bookingId")
    Review findReviewByBookingId(Long bookingId);




//    @Query("select new com.example.UberReviewService.repositories() from Booking  b inner  join  Passenger  p inner  join  Driver  d")
//    custom findDriverPassengerReviewByBookingId(Long bookingId);


}
//class custom{
//    public  Review review;
//    public Passenger passenger;
//    public Driver driver;
//
//    public custom(Review review,Passenger passenger,Driver driver){
//        this.review=review;
//        this.passenger=passenger;
//        this.driver=driver;
//    }

}
