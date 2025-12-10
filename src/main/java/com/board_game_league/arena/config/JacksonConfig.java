package com.board_game_league.arena.config;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class JacksonConfig {

    @Bean
    @Primary
    public ObjectMapper objectMapper() {
        ObjectMapper mapper = new ObjectMapper();

        // Регистрируем модуль для работы с Java 8 Date/Time API
        mapper.registerModule(new JavaTimeModule());

        // Отключаем запись дат как timestamp (будет в ISO формате)
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

        // Отключаем ошибку при пустых бинах
        mapper.disable(SerializationFeature.FAIL_ON_EMPTY_BEANS);

        // Отключаем ошибку при неизвестных свойствах в JSON
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);

        // Настраиваем видимость полей
        mapper.setVisibility(PropertyAccessor.FIELD, JsonAutoDetect.Visibility.ANY);
        mapper.setVisibility(PropertyAccessor.GETTER, JsonAutoDetect.Visibility.NONE);
        mapper.setVisibility(PropertyAccessor.SETTER, JsonAutoDetect.Visibility.NONE);
        mapper.setVisibility(PropertyAccessor.CREATOR, JsonAutoDetect.Visibility.ANY);

        // Включаем pretty print для удобства чтения (опционально)
        mapper.enable(SerializationFeature.INDENT_OUTPUT);

        return mapper;
    }
}