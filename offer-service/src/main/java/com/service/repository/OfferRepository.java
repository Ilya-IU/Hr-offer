package com.service.repository;

import com.service.model.entity.Offer;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface OfferRepository extends MongoRepository<Offer, String> {

    List<Offer> findByCandidateIdOrderByCreatedAtDesc(UUID candidateId);
}