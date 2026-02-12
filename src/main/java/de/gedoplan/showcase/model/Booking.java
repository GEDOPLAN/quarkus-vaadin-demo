package de.gedoplan.showcase.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@ToString
public class Booking {
  @Id
  @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "booking_seq")
  @SequenceGenerator(name = "booking_seq", sequenceName = "booking_seq", initialValue = 100, allocationSize = 1)
  private Long id;
  @ManyToOne
  private Customer customer;
  private LocalDateTime orderDate;
}
