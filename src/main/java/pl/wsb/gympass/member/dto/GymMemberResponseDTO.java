package pl.wsb.gympass.member.dto;

import pl.wsb.gympass.member.entity.GymMember;

import java.time.LocalDate;

/** DTO odpowiedzi: klubowicz bez relacji (karnety, zapisy, konto), więc bez pętli i leniwego ładowania w JSON. */
public class GymMemberResponseDTO {

    private final Long id;
    private final String fullName;
    private final String email;
    private final String phone;
    private final LocalDate joinedOn;
    private final String city;

    public GymMemberResponseDTO(Long id, String fullName, String email, String phone, LocalDate joinedOn, String city) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.joinedOn = joinedOn;
        this.city = city;
    }

    // mapowanie encja → DTO; woła je serwis
    public static GymMemberResponseDTO from(GymMember m) {
        String city = m.getAddress() == null ? null : m.getAddress().getCity();
        return new GymMemberResponseDTO(m.getId(), m.getFullName(), m.getEmail(), m.getPhone(), m.getJoinedOn(), city);
    }

    public Long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public LocalDate getJoinedOn() {
        return joinedOn;
    }

    public String getCity() {
        return city;
    }
}
