package com.rbglobal.dockscheduling.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "appointments")
@Getter
@Setter
@NoArgsConstructor
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "dock_id")
    @NotNull
    private Dock dock;

    @NotBlank
    private String carrierId;

    @NotBlank
    private String carrierName;

    @Enumerated(EnumType.STRING)
    private DockType trailerType;

    @NotNull
    private LocalDateTime startTime;

    @NotNull
    private LocalDateTime endTime;

    @Enumerated(EnumType.STRING)
    private AppointmentStatus status;

    public Appointment(Dock dock, String carrierId, String carrierName, DockType trailerType,
            LocalDateTime startTime, LocalDateTime endTime, AppointmentStatus status) {
        this.dock = dock;
        this.carrierId = carrierId;
        this.carrierName = carrierName;
        this.trailerType = trailerType;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = status;
    }
}
