package com.fitcart.dao;

import com.fitcart.model.Review;
import java.util.List;

public interface ReviewDAO {

    boolean addReview(Review review);

    List<Review> getReviewsByProductId(int productId);

    boolean updateReview(Review review);

    boolean deleteReview(int id);
}