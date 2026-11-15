package pl.wsb.gympass.schedule.entity;

import jakarta.persistence.*;
import pl.wsb.gympass.member.entity.GymMember;

import java.time.LocalDateTime;

/**
 * Zapis klubowicza na zajęcia: encja łącząca gym_member ↔ gym_class (wiele-do-wielu) z własnymi danymi.
 */
@Entity
@Table(name = "class_booking")
public class ClassBooking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "gym_member_id", nullable = false)
    private GymMember member;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "gym_class_id", nullable = false)
    private GymClass gymClass;

    @Column(name = "booked_at", nullable = false)
    private LocalDateTime bookedAt;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private BookingStatus status;       // CONFIRMED, WAITLIST albo CANCELLED

    @Column(name = "waitlist_position")
    private Integer waitlistPosition;   // tylko dla WAITLIST: 1, 2, …

    protected ClassBooking() {
    }

    public ClassBooking(GymMember member, GymClass gymClass, LocalDateTime bookedAt, BookingStatus status, Integer waitlistPosition) {
        this.member = member;
        this.gymClass = gymClass;
        this.bookedAt = bookedAt;
        this.status = status;
        this.waitlistPosition = waitlistPosition;
    }

    public Long getId() {
        return id;
    }

    public GymMember getMember() {
        return member;
    }

    public GymClass getGymClass() {
        return gymClass;
    }

    public LocalDateTime getBookedAt() {
        return bookedAt;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public Integer getWaitlistPosition() {
        return waitlistPosition;
    }
}
