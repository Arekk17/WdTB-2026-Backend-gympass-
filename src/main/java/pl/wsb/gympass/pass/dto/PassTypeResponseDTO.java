package pl.wsb.gympass.pass.dto;

import pl.wsb.gympass.pass.entity.PassKind;
import pl.wsb.gympass.pass.entity.PassType;

import java.math.BigDecimal;

/** DTO odpowiedzi: pozycja cennika karnetów. */
public class PassTypeResponseDTO {

    private final Long id;
    private final String name;
    private final PassKind kind;
    private final BigDecimal price;
    private final Integer durationDays;
    private final Integer entryLimit;

    public PassTypeResponseDTO(Long id, String name, PassKind kind, BigDecimal price, Integer durationDays, Integer entryLimit) {
        this.id = id;
        this.name = name;
        this.kind = kind;
        this.price = price;
        this.durationDays = durationDays;
        this.entryLimit = entryLimit;
    }

    // mapowanie encja → DTO w jednym miejscu; woła je serwis
    public static PassTypeResponseDTO from(PassType t) {
        return new PassTypeResponseDTO(t.getId(), t.getName(), t.getKind(), t.getPrice(), t.getDurationDays(), t.getEntryLimit());
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public PassKind getKind() {
        return kind;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Integer getDurationDays() {
        return durationDays;
    }

    public Integer getEntryLimit() {
        return entryLimit;
    }
}
