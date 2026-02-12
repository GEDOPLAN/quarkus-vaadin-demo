package de.gedoplan.showcase.service;

import de.gedoplan.showcase.model.Booking;
import de.gedoplan.showcase.model.Customer;
import de.gedoplan.showcase.repository.BookingRepository;
import de.gedoplan.showcase.repository.CustomerRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.List;

@ApplicationScoped
public class CustomerService {
  @Inject
  CustomerRepository customerRepository;

  @Inject
  BookingRepository bookingRepository;

  @Transactional
  public void create(Customer customer) {
    customerRepository.persist(customer);
  }

  public List<Customer> listAll() {
    return customerRepository.listAll();
  }

  public boolean hasBookings(Customer customer) {
    return bookingRepository.count("customer", customer) > 0;
  }

  public List<Booking> getBookingsForCustomer(Customer customer) {
    return bookingRepository.list("customer", customer);
  }

  @Transactional
  public void delete(Customer customer) {
    bookingRepository.delete("customer", customer);
    customerRepository.delete(customer);
  }
}
