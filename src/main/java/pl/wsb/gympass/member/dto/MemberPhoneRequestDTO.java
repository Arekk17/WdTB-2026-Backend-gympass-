package pl.wsb.gympass.member.dto;

import jakarta.validation.constraints.Pattern;

/** DTO żądania PATCH /api/members/{id}/phone: nowy numer telefonu (9 cyfr) albo null, żeby go usunąć. */
public class MemberPhoneRequestDTO {

    @Pattern(regexp = "\\d{9}", message = "telefon to 9 cyfr bez spacji, np. 600111222")
    private String phone;

    public MemberPhoneRequestDTO() {
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
