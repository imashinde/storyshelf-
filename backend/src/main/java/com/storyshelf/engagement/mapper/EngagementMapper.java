package com.storyshelf.engagement.mapper;

import com.storyshelf.engagement.dto.EngagementDtos.ReviewResponse;
import com.storyshelf.engagement.entity.Review;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface EngagementMapper {

    @Mapping(target = "bookId", source = "book.id")
    ReviewResponse toReviewResponse(Review review);
}
