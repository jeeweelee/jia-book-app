package com.booksai.booksai.services;

import com.booksai.booksai.dto.BookDto;
import com.booksai.booksai.response.GoogleBookItem;
import com.booksai.booksai.response.GoogleBooksResponse;
import com.booksai.booksai.response.VolumeInfo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class GoogleBooksService {

    private final RestTemplate restTemplate;

    @Value("${google.books.api.url}")
    private String googleBooksApiUrl;

    @Value("${google.books.api.key}")
    private String apiKey;

    public GoogleBooksService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<BookDto> searchBooks(String query) {
        String url = UriComponentsBuilder.fromUriString(googleBooksApiUrl)
                .queryParam("q", query)
                .queryParam("key", apiKey)
                .toUriString();

        GoogleBooksResponse response = restTemplate.getForObject(url, GoogleBooksResponse.class);

        if (response == null || response.getItems() == null) {
            return Collections.emptyList();
        }

        List<BookDto> books = new ArrayList<>();

        for (GoogleBookItem item : response.getItems()) {
            VolumeInfo volumeInfo = item.getVolumeInfo();
            if (volumeInfo == null) {
                continue;
            }

            String thumbnail = null;
            if (volumeInfo.getImageLinks() != null) {
                thumbnail = volumeInfo.getImageLinks().getThumbnail();
            }

            BookDto book = new BookDto(
                    volumeInfo.getTitle(),
                    volumeInfo.getAuthors(),
                    volumeInfo.getDescription(),
                    thumbnail
            );

            books.add(book);
        }

        return books;
    }
}
