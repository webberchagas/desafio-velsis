package br.com.velsis.tech_challenge.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class UserDomain {

    private Long id;
    private String name;
    private LocalDate birthDate;
    private String document;
    private String addressLine;
    private String addressNumber;
    private String city;
    private String state;
    private String zipCode;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public void createUserSave() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public void updateUserSave(UserDomain userDomain) {
        this.updatedAt = LocalDateTime.now();
        this.name = userDomain.getName();
        this.birthDate = userDomain.getBirthDate();
        this.document = userDomain.getDocument();
        this.addressLine = userDomain.getAddressLine();
        this.addressNumber = userDomain.getAddressNumber();
        this.city = userDomain.getCity();
        this.state = userDomain.getState();
        this.zipCode = userDomain.getZipCode();
    }
}
