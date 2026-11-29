package pl.wsb.gympass.member.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.gympass.member.entity.GymMember;
import pl.wsb.gympass.schedule.entity.BookingStatus;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2GymMemberRepositoryTest {

    @Autowired
    private GymMemberRepository members;

    @Test
    @DisplayName("P2 Którzy klubowicze mają co najmniej jedną rezerwację na zajęcia o podanym statusie? Każdy klubowicz tylko raz.")
    void p2MembersWithBookingStatus() {
        List<GymMember> confirmed = members.membersWithBookingStatus(BookingStatus.CONFIRMED);
        List<GymMember> waitlist = members.membersWithBookingStatus(BookingStatus.WAITLIST);

        // data.sql, class_booking:
        //   Katarzyna Nowak: CONFIRMED (Crossfit), CONFIRMED (Spinning)
        //   Magda Kamińska:  CONFIRMED (Crossfit), CANCELLED (Joga poranna)
        //   Paweł Wójcik:    WAITLIST  (Crossfit)
        // dwie osoby, nie trzy: Katarzyna ma dwa potwierdzone zapisy, a distinct zostawia ją raz
        assertThat(confirmed)
                .extracting(GymMember::getFullName)
                .containsExactlyInAnyOrder("Katarzyna Nowak", "Magda Kamińska");
        assertThat(waitlist)
                .extracting(GymMember::getFullName)
                .containsExactly("Paweł Wójcik");
    }
}
