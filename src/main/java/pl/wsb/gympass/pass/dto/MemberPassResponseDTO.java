package pl.wsb.gympass.pass.dto;

import pl.wsb.gympass.pass.entity.MemberPass;

import java.math.BigDecimal;
import java.time.LocalDate;

/** DTO odpowiedzi: sprzedany karnet. Zamiast całych encji klubowicza i rodzaju karnetu tylko ich id i nazwy. */
public class MemberPassResponseDTO {

    private final Long id;
    private final Long memberId;
    private final String memberName;
    private final String passType;
    private final LocalDate purchasedOn;
    private final LocalDate validFrom;
    private final LocalDate validUntil;
    private final Integer entriesLeft;
    private final BigDecimal pricePaid;

    public MemberPassResponseDTO(Long id, Long memberId, String memberName, String passType, LocalDate purchasedOn,
                                 LocalDate validFrom, LocalDate validUntil, Integer entriesLeft, BigDecimal pricePaid) {
        this.id = id;
        this.memberId = memberId;
        this.memberName = memberName;
        this.passType = passType;
        this.purchasedOn = purchasedOn;
        this.validFrom = validFrom;
        this.validUntil = validUntil;
        this.entriesLeft = entriesLeft;
        this.pricePaid = pricePaid;
    }

    // mapowanie encja → DTO; woła je serwis w transakcji, więc leniwe relacje (member, passType) się doczytają
    public static MemberPassResponseDTO from(MemberPass p) {
        return new MemberPassResponseDTO(p.getId(), p.getMember().getId(), p.getMember().getFullName(), p.getPassType().getName(),
                p.getPurchasedOn(), p.getValidFrom(), p.getValidUntil(), p.getEntriesLeft(), p.getPricePaid());
    }

    public Long getId() {
        return id;
    }

    public Long getMemberId() {
        return memberId;
    }

    public String getMemberName() {
        return memberName;
    }

    public String getPassType() {
        return passType;
    }

    public LocalDate getPurchasedOn() {
        return purchasedOn;
    }

    public LocalDate getValidFrom() {
        return validFrom;
    }

    public LocalDate getValidUntil() {
        return validUntil;
    }

    public Integer getEntriesLeft() {
        return entriesLeft;
    }

    public BigDecimal getPricePaid() {
        return pricePaid;
    }
}
