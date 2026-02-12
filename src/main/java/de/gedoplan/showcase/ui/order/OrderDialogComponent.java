package de.gedoplan.showcase.ui.order;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.quarkus.annotation.RouteScoped;
import de.gedoplan.showcase.model.Customer;
import de.gedoplan.showcase.service.CustomerService;
import jakarta.inject.Inject;
import lombok.extern.jbosslog.JBossLog;

@JBossLog
@RouteScoped
public class OrderDialogComponent extends Dialog {
  private CustomerService customerService;
  OrderListComponent orderListComponent;

  @Inject
  public OrderDialogComponent(OrderListComponent orderListComponent, CustomerService customerService) {
    this.orderListComponent = orderListComponent;
    this.customerService = customerService;

    setWidth("500px");

    add(orderListComponent);

    Button closeButton = new Button("Schließen", new Icon(VaadinIcon.CLOSE), e -> close());
    getFooter().add(closeButton);
  }

  public void open(Customer customer) {
    setHeaderTitle(customer != null ? customer.getFullName() : "");
    orderListComponent.setItems(customerService.getBookingsForCustomer(customer));
    open();
  }
}
