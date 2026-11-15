# Schemat bazy danych

Plik generują reguły projektu (panel Maven → Lifecycle → verify). Nie edytujcie go ręcznie.

Tabele: 6 · kolumny: 40 · relacje: 4 × @ManyToOne, 3 × @OneToMany, 1 × @OneToOne, 0 × @ManyToMany

| Tabela | Encja | Kolumny | Klucze obce |
|---|---|---|---|
| class_booking | ClassBooking | 6 | gym_class_id, gym_member_id |
| gym_class | GymClass | 6 | — |
| gym_member | GymMember | 9 | user_account_id |
| member_pass | MemberPass | 8 | gym_member_id, pass_type_id |
| pass_type | PassType | 6 | — |
| user_account | UserAccount | 5 | — |

```mermaid
erDiagram
    class_booking {
        Long id PK
        LocalDateTime booked_at
        Long gym_class_id FK
        Long gym_member_id FK
        BookingStatus status
        Integer waitlist_position
    }
    gym_class {
        Long id PK
        Integer capacity
        Integer duration_minutes
        String instructor
        String name
        LocalDateTime starts_at
    }
    gym_member {
        Long id PK
        String city
        String email
        String full_name
        LocalDate joined_on
        String phone
        String postal_code
        String street
        Long user_account_id FK
    }
    member_pass {
        Long id PK
        Integer entries_left
        Long gym_member_id FK
        Long pass_type_id FK
        BigDecimal price_paid
        LocalDate purchased_on
        LocalDate valid_from
        LocalDate valid_until
    }
    pass_type {
        Long id PK
        Integer duration_days
        Integer entry_limit
        PassKind kind
        String name
        BigDecimal price
    }
    user_account {
        Long id PK
        LocalDateTime created_at
        String display_name
        String email
        AccountRole role
    }
    gym_class ||--o{ class_booking : "gym_class_id"
    gym_member ||--o{ class_booking : "gym_member_id"
    gym_member ||--o{ member_pass : "gym_member_id"
    pass_type ||--o{ member_pass : "pass_type_id"
    user_account |o--o| gym_member : "user_account_id"
```
