package org.example.entity;


import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "CONSUMPTIONS")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Consumption {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "consumption_seq")
    @SequenceGenerator(name = "consumption_seq", sequenceName = "CONSUMPTION_SEQ", allocationSize = 1)
    @Column(name = "ID")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "METER_ID", nullable = false)
    private ElectricMeter electricMeter;

    @Column(name = "TIMESTAMP", nullable = false)
    private LocalDateTime timestamp;

    @Column(name = "CONSUMPTION_KWH", nullable = false, precision = 10, scale = 3)
    private BigDecimal consumptionKwh;

    @Column(name = "POWER_KW", precision = 8, scale = 3)
    private BigDecimal powerKw;

    @Enumerated(EnumType.STRING)
    @Column(name = "TIME_SLOT", length = 15)
    private TimeSlot timeSlot;

    @Enumerated(EnumType.STRING)
    @Column(name = "PERIOD", length = 20)
    private Period period;
}

enum TimeSlot {
    HEURE_PLEINE, HEURE_CREUSE
}

enum Period {
    QUOTIDIEN, MENSUEL, ANNUEL
}