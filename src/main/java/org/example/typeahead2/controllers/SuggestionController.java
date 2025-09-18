package org.example.typeahead2.controllers;

import org.example.typeahead2.dtos.GetSuggestionResponseDto;
import org.example.typeahead2.dtos.LogSearchRequestDto;
import org.example.typeahead2.dtos.LogSearchResponseDto;
import org.example.typeahead2.dtos.ResponseStatus;
import org.example.typeahead2.services.SuggestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SuggestionController {
    private SuggestionService service;

    @Autowired
    public SuggestionController(SuggestionService service) {
        this.service = service;
    }

    @PostMapping("/logSearch")
    public LogSearchResponseDto logSearchController(LogSearchRequestDto requestDto) {
        LogSearchResponseDto responseDto = new LogSearchResponseDto();

        try{
            responseDto.setSucess(service.logSearch(requestDto.getSearchQuery()));
            responseDto.setStatus(ResponseStatus.SUCCESS);
        }
        catch(Exception e){
            responseDto.setStatus(ResponseStatus.FAILURE);
        }
        return responseDto;
    }

    public boolean logSearchController2(String query){
        try{
            service.logSearch(query);
            return true;
        }
        catch(Exception e){
            return false;
        }
    }

    @GetMapping("/getSuggestions")
    private GetSuggestionResponseDto getSuggestionsController(String prefix) {
        GetSuggestionResponseDto responseDto = new GetSuggestionResponseDto();

        try{
            responseDto.setSuggestions(service.getSuggestions(prefix));
            responseDto.setStatus(ResponseStatus.SUCCESS);
        }
        catch(Exception e){
            responseDto.setStatus(ResponseStatus.FAILURE);
        }
        return responseDto;
    }
}
