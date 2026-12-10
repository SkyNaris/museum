package com.college;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface MuseumExhibitionRepository extends MongoRepository<MuseumExhibition, String> {
}