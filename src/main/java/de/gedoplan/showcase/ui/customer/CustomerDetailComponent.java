package de.gedoplan.showcase.ui.customer;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.MultiSelectComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.BeanValidationBinder;
import com.vaadin.quarkus.annotation.RouteScoped;
import de.gedoplan.showcase.event.Created;
import de.gedoplan.showcase.model.Customer;
import de.gedoplan.showcase.model.Interest;
import de.gedoplan.showcase.service.CustomerService;
import jakarta.enterprise.event.Event;
import jakarta.inject.Inject;
import lombok.extern.jbosslog.JBossLog;

import java.time.LocalDate;

@JBossLog
@RouteScoped
public class CustomerDetailComponent extends VerticalLayout {
  // Input components
  private final TextField firstName = new TextField();
  private final TextField lastName = new TextField();
  private final DatePicker dateOfBirth = new DatePicker();
  private final MultiSelectComboBox<Interest> interests = new MultiSelectComboBox<>();

  // Binder
  private final BeanValidationBinder<Customer> binder = new BeanValidationBinder<>(Customer.class);

  @Inject
  @Created
  Event<Customer> customerCreatedEvent;

  @Inject
  public CustomerDetailComponent(CustomerService customerService) {
    binder.setBean(new Customer());

    binder.forField(firstName)
        .asRequired("Bitte Vornamen eingeben")
        .bind(Customer::getFirstName, Customer::setFirstName);

    binder.forField(lastName)
        .asRequired("Bitte Nachnamen eingeben")
        .bind(Customer::getLastName, Customer::setLastName);

    binder.forField(dateOfBirth)
        .withValidator(dateOfBirth -> dateOfBirth == null || dateOfBirth.isBefore(LocalDate.now()), "Das Geburtsdatum muss in der Vergangenheit liegen")
        .bind(Customer::getDateOfBirth, Customer::setDateOfBirth);

    binder.forField(interests)
        .bind(Customer::getInterests, Customer::setInterests);

    FormLayout formLayout = new FormLayout();

    formLayout.setAutoResponsive(true);
    formLayout.setLabelsAside(true);

    formLayout.addFormItem(firstName, "Vorname");
    formLayout.addFormItem(lastName, "Nachname");
    formLayout.addFormItem(dateOfBirth, "Geburtsdatum");
    formLayout.addFormItem(interests, "Interessen");

    dateOfBirth.setInitialPosition(LocalDate.now());

    interests.setItems(Interest.values());
    interests.setItemLabelGenerator(Interest::getDisplayName);

    Button saveButton = new Button("Speichern", new Icon(VaadinIcon.CHECK));
    saveButton.addClickListener(event -> {
      var status = binder.validate();
      if (status.isOk()) {
        customerService.create(binder.getBean());
        customerCreatedEvent.fire(binder.getBean());
        binder.setBean(new Customer());
      }
    });
    add(formLayout, saveButton);
  }
}
