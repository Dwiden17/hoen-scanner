package com.hoen.scanner;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hoen.scanner.api.SearchResult;
import com.hoen.scanner.resources.SearchResource;
import io.dropwizard.Application;
import io.dropwizard.setup.Bootstrap;
import io.dropwizard.setup.Environment;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class HoenScannerApplication extends Application<HoenScannerConfiguration> {

    public static void main(final String[] args) throws Exception {
        new HoenScannerApplication().run(args);
    }

    @Override
    public void initialize(final Bootstrap<HoenScannerConfiguration> bootstrap) {
        // nothing to do here
    }

    @Override
    public void run(final HoenScannerConfiguration configuration,
                    final Environment environment) throws IOException {
        // Load both JSON files from resources into a single list
        ObjectMapper mapper = new ObjectMapper();
        List<SearchResult> allResults = new ArrayList<>();

        try (InputStream hotelsStream = getClass().getClassLoader().getResourceAsStream("hotels.json")) {
            if (hotelsStream != null) {
                List<SearchResult> hotels = mapper.readValue(hotelsStream, new TypeReference<List<SearchResult>>() {});
                allResults.addAll(hotels);
            }
        }

        try (InputStream carsStream = getClass().getClassLoader().getResourceAsStream("rental_cars.json")) {
            if (carsStream != null) {
                List<SearchResult> cars = mapper.readValue(carsStream, new TypeReference<List<SearchResult>>() {});
                allResults.addAll(cars);
            }
        }

        // Register the resource exposing /search
        final SearchResource searchResource = new SearchResource(allResults);
        environment.jersey().register(searchResource);
    }
}
