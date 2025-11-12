package org.example.entity;


import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "CONTRACTS")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Contract {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "contract_seq")
    @SequenceGenerator(name = "contract_seq", sequenceName = "CONTRACT_SEQ", allocationSize = 1)
    @Column(name = "ID")
    private Long id;

    @Column(name = "CONTRACT_NUMBER", nullable = false, unique = true, length = 20)
    private String contractNumber;

    @ManyToOne
    @JoinColumn(name = "CLIENT_ID", nullable = false)
    private Client client;

    @Enumerated(EnumType.STRING)
    @Column(name = "ENERGY_TYPE", nullable = false, length = 15)
    private EnergyType energyType;

    @Column(name = "POWER", nullable = false, length = 10)
    private String power;

    @Column(name = "START_DATE", nullable = false)
    private LocalDate startDate;

    @Column(name = "END_DATE")
    private LocalDate endDate;

    @Column(name = "MONTHLY_PRICE", precision = 10, scale = 2)
    private BigDecimal monthlyPrice;

    @Enumerated(EnumType.STRING)
    @Column(name = "TARIFF_OPTION", length = 30)
    private TariffOption tariffOption;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS", nullable = false, length = 20)
    private ContractStatus status;

    @OneToMany(mappedBy = "contract", cascade = CascadeType.ALL)
    private List<MeterReading> meterReadings;

    @OneToMany(mappedBy = "contract", cascade = CascadeType.ALL)
    private List<Invoice> invoices;

    @OneToOne(mappedBy = "contract", cascade = CascadeType.ALL)
    private ElectricMeter electricMeter;
}

enum EnergyType {
    ELECTRICITY, GAS, DUAL
}

enum TariffOption {
    BASE, HEURES_CREUSES, TEMPO
}

enum ContractStatus {
    ACTIVE, PENDING, TERMINATED
}
