package pl.wsb.gympass.member.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.gympass.member.entity.GymMember;
import pl.wsb.gympass.schedule.entity.BookingStatus;

import java.util.List;

/**
 * Repozytorium klubowiczów. Odpowiada na pytanie inwestora o aktywność klubowiczów (P2).
 */
public interface GymMemberRepository extends JpaRepository<GymMember, Long> {

    // P2: klubowicze z co najmniej jednym zapisem o podanym statusie, każdy raz.
    // Zapytanie wychodzi od zapisu (ClassBooking ma @ManyToOne do klubowicza), distinct usuwa powtórzenia,
    // gdy klubowicz ma kilka pasujących zapisów.
    @Query("""
            select distinct m
            from ClassBooking b join b.member m
            where b.status = :status
            """)
    List<GymMember> membersWithBookingStatus(@Param("status") BookingStatus status);
}
