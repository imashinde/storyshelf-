package com.storyshelf.catalog.mapper;

import com.storyshelf.catalog.dto.CatalogDtos.AuthorResponse;
import com.storyshelf.catalog.dto.CatalogDtos.BookSummaryResponse;
import com.storyshelf.catalog.dto.CatalogDtos.CategoryResponse;
import com.storyshelf.catalog.dto.CatalogDtos.PublisherResponse;
import com.storyshelf.catalog.entity.Author;
import com.storyshelf.catalog.entity.Book;
import com.storyshelf.catalog.entity.Category;
import com.storyshelf.catalog.entity.Publisher;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface CatalogMapper {

    DateTimeFormatter DELIVERY_FORMATTER = DateTimeFormatter.ofPattern("EEE, dd MMM", Locale.ENGLISH);

    CategoryResponse toCategoryResponse(Category category);

    AuthorResponse toAuthorResponse(Author author);

    PublisherResponse toPublisherResponse(Publisher publisher);

    @Mapping(target = "isBestseller", source = "bestseller")
    @Mapping(target = "isNewLaunch", source = "newLaunch")
    @Mapping(target = "isRecommended", source = "recommended")
    @Mapping(target = "publisherName", expression = "java(book.getPublisher() != null ? book.getPublisher().getName() : null)")
    @Mapping(target = "deliveryEstimateLabel", expression = "java(formatDeliveryEstimate(book.getDeliveryDays()))")
    BookSummaryResponse toBookSummaryResponse(Book book);

    default String formatDeliveryEstimate(Integer deliveryDays) {
        int days = deliveryDays != null ? deliveryDays : 4;
        return "Delivery by " + LocalDate.now().plusDays(days).format(DELIVERY_FORMATTER);
    }
}
