package org.example.typeahead2.dtos;

import lombok.Data;

import java.util.List;

@Data
public class GetSuggestionResponseDto {
    private List<String> suggestions;
    private ResponseStatus status;
}
