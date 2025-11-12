package org.example.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import javax.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "CLIENTS")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "client_seq")
    @SequenceGenerator(name = "client_seq", sequenceName = "CLIENT_SEQ", allocationSize = 1)
    @Column(name = "ID")
    private Long id;

    @OneToOne
    @JoinColumn(name = "USER_ID", nullable = false, unique = true)
    private User user;

    @Column(name = "CLIENT_NUMBER", nullable = false, unique = true, length = 20)
    private String clientNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "CONTRACT_TYPE", length = 20)
    private ContractType contractType;

    @Column(name = "SUBSCRIPTION_DATE", nullable = false)
    private LocalDate subscriptionDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "PAYMENT_METHOD", length = 30)
    private PaymentMethod paymentMethod;

    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL)
    private List<Contract> contracts;

    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL)
    private List<Invoice> invoices;


}

enum ContractType {
    PARTICULIER, PROFESSIONNEL
}

enum PaymentMethod {
    CARTE_BANCAIRE, PRELEVEMENT, VIREMENT
}
