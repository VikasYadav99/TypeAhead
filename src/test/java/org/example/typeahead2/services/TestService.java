package org.example.typeahead2.services;

import org.example.typeahead2.controllers.SuggestionController;
import org.example.typeahead2.dtos.LogSearchRequestDto;
import org.example.typeahead2.dtos.LogSearchResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import org.junit.jupiter.api.Assertions.*;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.util.StopWatch;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class TestService {
    @Autowired
    private SuggestionService suggestionService;
    @Autowired
    private StringRedisTemplate redisTemplate;


    @org.junit.jupiter.api.Test
    void logSearchTest(){
        String key = "why is earth round?";

        suggestionService.logSearch(key);
        String count = suggestionService.getCount(key);
        String expected = "1";

        String query = "why is space dark?";
        final int N = 100;

        for(int I=0; I<10; I++) {
            StopWatch watch = new StopWatch();
            watch.start();
            for (int i = 0; i < N; i++) {
                suggestionService.logSearch(query);
            }
            watch.stop();
            System.out.println("Time taken: " + watch.getTotalTimeMillis());
        }
        count = suggestionService.getCount(query);
        assertEquals(N + "", count);

//        able to log searches,
//                next is prefix match and suggestion making
    }

    @org.junit.jupiter.api.Test
    void logSearchControllerTest(){
        final SuggestionController controller = new SuggestionController(suggestionService);

        String query = "why is space dark?";
        LogSearchRequestDto request = new LogSearchRequestDto();
        request.setSearchQuery(query);

        final int N = 100;

        for(int I=0; I<10; I++) {
            StopWatch watch = new StopWatch();
            watch.start();
            for (int i = 0; i < N; i++) {
                controller.logSearchController(request);
//                controller.logSearchController2(query);
            }
            watch.stop();

            System.out.println("Time taken: " + watch.getTotalTimeMillis());
        }
        String count = suggestionService.getCount(query);

        assertEquals(N + "", count);


    }

    @org.junit.jupiter.api.Test
    void listTest(){
        final String name = "list2";
        List<String> l = redisTemplate.opsForList().range(name, 0, -1);

        System.out.println(l);

        List<String> values = List.of("a", "b", "c");

        for(String elem: values){
            redisTemplate.opsForList().rightPush(name, elem);
        }

        redisTemplate.opsForList().set(name, 1, "A");

        l = redisTemplate.opsForList().range(name, 0, -1);
        System.out.println(l);

        assertEquals(values, l);

    }

    @org.junit.jupiter.api.Test
    void getSuggestionsTest(){
        final String prefix = "wh";
        final List<String> suggestions = suggestionService.getSuggestions(prefix);

        System.out.println(suggestions);
    }
}