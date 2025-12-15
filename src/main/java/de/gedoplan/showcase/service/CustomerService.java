package de.gedoplan.showcase.service;

import de.gedoplan.showcase.model.Customer;
import de.gedoplan.showcase.repository.CustomerRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.logging.Logger;

@ApplicationScoped
public class CustomerService {
  @Inject
  Logger logger;

  @Inject
  CustomerRepository customerRepository;

  @Transactional
  public void create(Customer customer) {
    customerRepository.persist(customer);
  }

  public List<Customer> listAll() {
    return customerRepository.listAll();
  }
}
