package de.gedoplan.showcase.ui.customer;

import com.vaadin.flow.component.confirmdialog.ConfirmDialog;
import com.vaadin.quarkus.annotation.RouteScoped;
import de.gedoplan.showcase.model.Customer;
import de.gedoplan.showcase.service.CustomerService;
import jakarta.inject.Inject;

@RouteScoped
public class CustomerDeleteDialogComponent extends ConfirmDialog {
  CustomerService customerService;
  private Customer customer;

  @Inject
  public CustomerDeleteDialogComponent(CustomerService customerService) {
    this.customerService = customerService;

    setHeader("Kunde löschen");
    setConfirmText("Löschen");
    setCancelText("Abbrechen");
    setCancelable(true);
    addConfirmListener(event -> {
      customerService.delete(customer);
      close();
    });
  }

  public void open(Customer customer) {
    this.customer = customer;
    if (customerService.hasBookings(customer)) {
      setText(String.format("Sind sie sicher, dass sie den Kunden %s und alle seine Buchungen löschen möchten?", customer.getFullName()));
    } else {
      setText(String.format("Sind sie sicher, dass sie den Kunden %s löschen möchten?", customer.getFullName()));
    }
    open();
  }
}
