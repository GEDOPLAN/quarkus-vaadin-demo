package de.gedoplan.showcase.model;

import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import lombok.*;

import java.time.LocalDate;
import java.util.Set;

@Entity
@Getter
@Setter
@ToString
public class Customer {
  @Id
  @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "customer_seq")
  @SequenceGenerator(name = "customer_seq", sequenceName = "customer_seq", initialValue = 100, allocationSize = 1)
  @Setter(AccessLevel.NONE)
  private Long id;
  @NotNull
  @NotBlank
  private String firstName;
  @NotNull
  @NotBlank
  private String lastName;
  @Past
  private LocalDate dateOfBirth;
  private Set<Interest> interests;

  public String getFullName() {
    return String.format("%s %s", firstName, lastName);
  }
}
