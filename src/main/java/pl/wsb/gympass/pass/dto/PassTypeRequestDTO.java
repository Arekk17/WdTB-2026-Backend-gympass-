package pl.wsb.gympass.pass.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import pl.wsb.gympass.pass.entity.PassKind;

import java.math.BigDecimal;

/**
 * DTO żądania: nowy rodzaj karnetu (POST /api/pass-types). Bez id, nadaje je baza.
 * Konstruktor bezargumentowy i settery są potrzebne Jacksonowi do odczytu JSON.
 */
public class PassTypeRequestDTO {

    @NotBlank(message = "nazwa jest wymagana")
    @Size(max = 60, message = "nazwa ma najwyżej 60 znaków")
    private String name;

    @NotNull(message = "rodzaj jest wymagany: TIME albo ENTRIES")
    private PassKind kind;

    @NotNull(message = "cena jest wymagana")
    @DecimalMin(value = "0.01", message = "cena musi być większa od zera")
    @Digits(integer = 8, fraction = 2, message = "cena ma najwyżej 2 miejsca po przecinku")
    private BigDecimal price;

    @Positive(message = "liczba dni musi być dodatnia")
    private Integer durationDays;   // tylko dla TIME

    @Positive(message = "limit wejść musi być dodatni")
    private Integer entryLimit;     // tylko dla ENTRIES

    public PassTypeRequestDTO() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public PassKind getKind() {
        return kind;
    }

    public void setKind(PassKind kind) {
        this.kind = kind;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getDurationDays() {
        return durationDays;
    }

    public void setDurationDays(Integer durationDays) {
        this.durationDays = durationDays;
    }

    public Integer getEntryLimit() {
        return entryLimit;
    }

    public void setEntryLimit(Integer entryLimit) {
        this.entryLimit = entryLimit;
    }
}
