package org.example.typeahead2.services;

import java.util.List;

public interface SuggestionService {
    boolean logSearch(String searchQuery);
    List<String> getSuggestions(String prefix);
    String getCount(String searchQuery);
}
