package ru.jest220.volunteering.entities;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("ADMIN")
public class Admin extends User {
    @Override
    public String getRoleName() {
        return "ADMIN";
    }
}
