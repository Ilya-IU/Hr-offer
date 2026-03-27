package com.service.model.dto.request;

import com.service.model.enumeration.Level;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CandidateRequestDto {

    @NotBlank(message = "Имя не может быть пустым")
    @Size(min = 2, max = 100, message = "Имя должно содержать от 2 до 100 символов")
    @Pattern(regexp = "^[а-яА-Яa-zA-Z\\s-]+$", message = "Имя может содержать только буквы, пробелы и дефисы")
    private String name;

    @NotNull(message = "Уровень обязателен")
    private Level level;

    @Min(value = 0, message = "Опыт не может быть отрицательным")
    @Max(value = 50, message = "Опыт не может превышать 50 лет")
    private Integer experienceYears;

    @NotNull(message = "Текущая зарплата обязательна")
    @Positive(message = "Зарплата должна быть положительной")
    @DecimalMin(value = "10000.00", message = "Минимальная зарплата 10 000")
    @DecimalMax(value = "1000000.00", message = "Максимальная зарплата 1 000 000")
    private BigDecimal currentSalary;
}
