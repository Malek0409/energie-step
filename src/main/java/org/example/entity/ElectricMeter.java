package org.example.entity;


import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import javax.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "ELECTRIC_METERS")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ElectricMeter {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "meter_seq")
    @SequenceGenerator(name = "meter_seq", sequenceName = "METER_SEQ", allocationSize = 1)
    @Column(name = "ID")
    private Long id;

    @Column(name = "METER_NUMBER", nullable = false, unique = true, length = 20)
    private String meterNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "METER_TYPE", length = 20)
    private MeterType meterType;

    @Column(name = "LOCATION", length = 255)
    private String location;

    @Column(name = "INSTALLATION_DATE", nullable = false)
    private LocalDate installationDate;

    @Column(name = "ACTIVE", nullable = false)
    private Boolean active = true;

    @OneToOne
    @JoinColumn(name = "CONTRACT_ID", unique = true)
    private Contract contract;

    @OneToMany(mappedBy = "electricMeter", cascade = CascadeType.ALL)
    private List<MeterReading> readings;

    @OneToMany(mappedBy = "electricMeter", cascade = CascadeType.ALL)
    private List<Consumption> consumptions;
}

enum MeterType {
    ANALOGIQUE, NUMERIQUE, LINKY
}