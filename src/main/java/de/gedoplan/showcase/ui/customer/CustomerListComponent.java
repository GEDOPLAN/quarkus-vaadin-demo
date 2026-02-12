package de.gedoplan.showcase.ui.customer;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.HeaderRow;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.data.renderer.ComponentRenderer;
import com.vaadin.flow.data.renderer.LitRenderer;
import com.vaadin.flow.data.renderer.LocalDateRenderer;
import com.vaadin.flow.data.renderer.Renderer;
import com.vaadin.quarkus.annotation.RouteScoped;
import de.gedoplan.showcase.event.Created;
import de.gedoplan.showcase.model.Customer;
import de.gedoplan.showcase.model.Interest;
import de.gedoplan.showcase.service.CustomerService;
import de.gedoplan.showcase.ui.order.OrderDialogComponent;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import lombok.extern.jbosslog.JBossLog;

import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;

@JBossLog
@RouteScoped
public class CustomerListComponent extends Grid<Customer> {
  CustomerService customerService;

  @Inject
  public CustomerListComponent(OrderDialogComponent orderDialogComponent,
      CustomerDeleteDialogComponent customerDeleteDialogComponent,
      CustomerService customerService) {
    this.customerService = customerService;

    Column<Customer> firstNameCol = addColumn(Customer::getFirstName).setHeader("Vorname");
    Column<Customer> lastNameCol = addColumn(Customer::getLastName).setHeader("Nachname");
    Column<Customer> dobCol = addColumn(new LocalDateRenderer<>(
        Customer::getDateOfBirth,
        () -> DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM))
    ).setHeader("Geburtsdatum");
    Column<Customer> interestsCol = addColumn(createInterestsRenderer()).setHeader("Interessen");
    addColumn(new ComponentRenderer<>(customer -> {
      var commandLayout = new HorizontalLayout();

      Button editButton = new Button(new Icon(VaadinIcon.EDIT));
      editButton.addClickListener(event -> orderDialogComponent.open(customer));

      Button deleteButton = new Button(new Icon(VaadinIcon.TRASH));
      deleteButton.addClickListener(event -> customerDeleteDialogComponent.open(customer));

      commandLayout.add(editButton);
      commandLayout.add(deleteButton);
      return commandLayout;
    }));

    customerDeleteDialogComponent.addConfirmListener(event -> refresh(null));

    setItems(customerService.listAll());

    HeaderRow titleRow = prependHeaderRow();
    H3 title = new H3("Kundenliste");
    titleRow.join(firstNameCol, lastNameCol, dobCol, interestsCol).setComponent(title);
  }

  private static Renderer<Customer> createInterestsRenderer() {
    return LitRenderer.<Customer> of(
            "<div>${item.interests}</div>")
        .withProperty("interests",
            customer -> String.join(", ", customer.getInterests().stream().map(Interest::getDisplayName).toList()));
  }

  void refresh(@Observes @Created Customer customer) {
    setItems(customerService.listAll());
  }
}
