package pl.wsb.gympass.member.entity;

import jakarta.persistence.*;
import pl.wsb.gympass.account.domain.UserAccount;
import pl.wsb.gympass.pass.entity.MemberPass;
import pl.wsb.gympass.schedule.entity.ClassBooking;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "gym_member")
public class GymMember {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name", nullable = false, length = 80)
    private String fullName;

    @Column(name = "email", nullable = false, unique = true, length = 120)
    private String email;

    @Column(name = "phone", length = 20)
    private String phone;               // opcjonalny

    @Column(name = "joined_on", nullable = false)
    private LocalDate joinedOn;

    @Embedded
    private Address address;            // kolumny street, city, postal_code w tabeli gym_member

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_account_id")
    private UserAccount account;        // opcjonalne: klubowicz zapisany w recepcji może nie mieć konta

    @OneToMany(mappedBy = "member")
    private List<MemberPass> passes = new ArrayList<>();

    @OneToMany(mappedBy = "member")
    private List<ClassBooking> bookings = new ArrayList<>();

    protected GymMember() {
    }

    public GymMember(String fullName, String email, String phone, LocalDate joinedOn, Address address, UserAccount account) {
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.joinedOn = joinedOn;
        this.address = address;
        this.account = account;
    }

    // LAB 05: zmiana numeru telefonu (PATCH /api/members/{id}/phone); null usuwa numer
    public void changePhone(String phone) {
        this.phone = phone;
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

    public Address getAddress() {
        return address;
    }

    public UserAccount getAccount() {
        return account;
    }

    public List<MemberPass> getPasses() {
        return passes;
    }

    public List<ClassBooking> getBookings() {
        return bookings;
    }
}
