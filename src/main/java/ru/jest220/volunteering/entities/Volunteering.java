package ru.jest220.volunteering.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.validator.constraints.Length;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Set;

@Data
@NoArgsConstructor
@Entity
@Table(name = "volunteering")
public class Volunteering {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotBlank(message = "Название не должно быть пустым")
    @Length(max = 255, message = "Название должно быть меньше 255 символов")
    @Column(name = "title")
    private String title;

    @Column(name = "description")
    private String description;

    @Column(name = "location")
    private String location;

    @NotNull(message = "Начало мероприятия не должно быть пустым")
    @FutureOrPresent(message = "Начало мероприятия не может быть в прошлом")
    @Column(name = "start_date")
    private LocalDateTime startDate;

    @Column(name = "end_date")
    private LocalDateTime endDate;

    @Min(value = 0, message = "Количество участников не может быть отрицательным")
    @Column(name = "need")
    private Integer need;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private VolunteeringStatus status;

    @OneToMany(mappedBy = "volunteering")
    private Set<ApplicationEntity> applications;

    @AssertTrue(message = "Дата окончания должна быть позже даты начала")
    public boolean isEndDateAfterStartDate() {
        return endDate == null || endDate.isAfter(startDate);
    }
}

