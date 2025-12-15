package de.gedoplan.showcase.ui;

import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.HeaderRow;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.data.renderer.LitRenderer;
import com.vaadin.flow.data.renderer.Renderer;
import com.vaadin.quarkus.annotation.RouteScoped;
import de.gedoplan.showcase.event.Created;
import de.gedoplan.showcase.model.Customer;
import de.gedoplan.showcase.model.Interest;
import de.gedoplan.showcase.service.CustomerService;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;

import java.util.logging.Logger;

@RouteScoped
public class CustomerListView extends Grid<Customer> {
  @Inject
  Logger logger;

  @Inject
  CustomerService customerService;

  public CustomerListView() {
    Column<Customer> firstNameCol = addColumn(Customer::getFirstName).setHeader("First name");
    Column<Customer> lastNameCol = addColumn(Customer::getLastName).setHeader("Last name");
    Column<Customer> dobCol = addColumn(Customer::getDateOfBirth).setHeader("Date of Birth");
    Column<Customer> interestsCol = addColumn(createInterestsRenderer()).setHeader("Interests");

    HeaderRow titleRow = prependHeaderRow();
    H3 title = new H3("Customer List");
    titleRow.join(firstNameCol, lastNameCol, dobCol, interestsCol).setComponent(title);
  }

  private static Renderer<Customer> createInterestsRenderer() {
    return LitRenderer.<Customer> of(
            "<div>${item.interests}</div>")
        .withProperty("interests", customer -> String.join(", ", customer.getInterests().stream().map(Interest::getDisplayName).toList()));
  }

  @PostConstruct
  void init() {
    setItems(customerService.listAll());
  }

  void refresh(@Observes @Created Customer customer) {
    setItems(customerService.listAll());
  }
}
