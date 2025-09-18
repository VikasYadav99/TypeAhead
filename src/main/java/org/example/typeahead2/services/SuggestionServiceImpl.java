package org.example.typeahead2.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class SuggestionServiceImpl implements SuggestionService{
    final static int SUGGESTION_COUNT = 5;
    private StringRedisTemplate redisTemplate;

    @Autowired
    public SuggestionServiceImpl(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @Override
    public boolean logSearch(String searchQuery) {
        searchQuery = searchQuery.toLowerCase();
        Long count = redisTemplate.opsForValue().increment("frequency:" + searchQuery);

        for(int i=0; i<searchQuery.length(); i++){
            String prefix = searchQuery.substring(0, i+1);
            List<String> list = redisTemplate.opsForList().range("suggestion:" + prefix, 0, -1);

            if(list.contains(searchQuery))  continue;

            if(list.size() < SUGGESTION_COUNT)
                redisTemplate.opsForList().rightPush("suggestion:" + prefix, searchQuery);
            else{
                for(int j=0; j<list.size(); j++){
                    long temp = Long.parseLong(Objects.requireNonNull(redisTemplate.opsForValue().get("frequency:" + list.get(j))));
                    if(temp < count){
                        redisTemplate.opsForList().set("suggestion:" + prefix, j, searchQuery);
                        break;
                    }
                }
            }
        }
        return true;
    }

    @Override
    public String getCount(String searchQuery) {
        return redisTemplate.opsForValue().get("frequency:" + searchQuery.toLowerCase());
    }

    @Override
    public List<String> getSuggestions(String prefix) {
        return redisTemplate.opsForList().range("suggestion:" + prefix, 0, -1);
    }
}
