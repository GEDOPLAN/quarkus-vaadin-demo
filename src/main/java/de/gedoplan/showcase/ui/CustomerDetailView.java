package de.gedoplan.showcase.ui;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.MultiSelectComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.quarkus.annotation.RouteScoped;
import de.gedoplan.showcase.event.Created;
import de.gedoplan.showcase.model.Customer;
import de.gedoplan.showcase.model.Interest;
import de.gedoplan.showcase.service.CustomerService;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.event.Event;
import jakarta.inject.Inject;

import java.time.LocalDate;
import java.util.logging.Logger;

@RouteScoped
public class CustomerDetailView extends HorizontalLayout {
  @Inject
  Logger logger;

  private TextField firstName = new TextField("First name");
  private TextField lastName = new TextField("Last name");
  private DatePicker dateOfBirth = new DatePicker("Date of Birth");
  private MultiSelectComboBox<Interest> interests = new MultiSelectComboBox<>("Interests");
  private Button saveButton = new Button("Save");

  private Binder<Customer> binder = new Binder<>(Customer.class);

  @Inject
  CustomerService customerService;

  @Inject
  @Created
  Event<Customer> customerCreatedEvent;

  public CustomerDetailView() {
    binder.bindInstanceFields(this);
    binder.setBean(new Customer());
    setAlignItems(Alignment.END);
    dateOfBirth.setInitialPosition(LocalDate.now());
    interests.setItems(Interest.values());
    interests.setItemLabelGenerator(Interest::getDisplayName);
    add(firstName, lastName, dateOfBirth, interests, saveButton);
  }

  @PostConstruct
  void init() {
    saveButton.addClickListener(event -> {
      customerService.create(binder.getBean());
      customerCreatedEvent.fire(binder.getBean());
      binder.setBean(new Customer());
    });
  }
}
