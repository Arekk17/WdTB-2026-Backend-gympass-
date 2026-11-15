package pl.wsb.gympass.pass.entity;

import jakarta.persistence.*;
import pl.wsb.gympass.member.entity.GymMember;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "member_pass")
public class MemberPass {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "gym_member_id", nullable = false)
    private GymMember member;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "pass_type_id", nullable = false)
    private PassType passType;

    @Column(name = "purchased_on", nullable = false)
    private LocalDate purchasedOn;

    @Column(name = "valid_from", nullable = false)
    private LocalDate validFrom;

    @Column(name = "valid_until")
    private LocalDate validUntil;       // tylko dla TIME

    @Column(name = "entries_left")
    private Integer entriesLeft;        // tylko dla ENTRIES

    @Column(name = "price_paid", nullable = false, precision = 10, scale = 2)
    private BigDecimal pricePaid;       // cena z dnia zakupu, cennik w pass_type może się zmienić

    protected MemberPass() {
    }

    public MemberPass(GymMember member, PassType passType, LocalDate purchasedOn, LocalDate validFrom,
                      LocalDate validUntil, Integer entriesLeft, BigDecimal pricePaid) {
        this.member = member;
        this.passType = passType;
        this.purchasedOn = purchasedOn;
        this.validFrom = validFrom;
        this.validUntil = validUntil;
        this.entriesLeft = entriesLeft;
        this.pricePaid = pricePaid;
    }

    public Long getId() {
        return id;
    }

    public GymMember getMember() {
        return member;
    }

    public PassType getPassType() {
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
