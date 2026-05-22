package com.bank.bankapp.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import com.bank.bankapp.validation.ValidClient;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

@ValidClient
@Entity
@Table(name = "clients")
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Enumerated(EnumType.STRING)
    private ClientType type;

    // INDIVIDUAL
    private String firstName;
    private String lastName;

    @Column(unique = true, nullable = false)
    @Pattern(regexp = "\\d{10}", message = "EGN must be exactly 10 digits")
    private String egn;

    // COMPANY
    private String companyName;

    private String ownerFirstName;
    private String ownerLastName;

    @Pattern(
            regexp = "^$|\\d{9,13}$",
            message = "EIK must be between 9 and 13 digits"
    )
    private String eik;

    @OneToMany(mappedBy = "client")
    private java.util.List<BankAccount> accounts;

    public java.util.List<BankAccount> getAccounts() {
        return accounts;
    }

    public void setAccounts(java.util.List<BankAccount> accounts) {
        this.accounts = accounts;
    }

    // getters and setters (keep all existing ones + add new ones)

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public ClientType getType() { return type; }
    public void setType(ClientType type) { this.type = type; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEgn() { return egn; }
    public void setEgn(String egn) { this.egn = egn; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public String getOwnerFirstName() { return ownerFirstName; }
    public void setOwnerFirstName(String ownerFirstName) { this.ownerFirstName = ownerFirstName; }

    public String getOwnerLastName() { return ownerLastName; }
    public void setOwnerLastName(String ownerLastName) { this.ownerLastName = ownerLastName; }

    public String getEik() { return eik; }
    public void setEik(String eik) { this.eik = eik; }
}