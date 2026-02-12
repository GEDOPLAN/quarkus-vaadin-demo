package de.gedoplan.showcase.ui;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import de.gedoplan.showcase.ui.common.HeaderComponent;
import de.gedoplan.showcase.ui.customer.CustomerDetailComponent;
import de.gedoplan.showcase.ui.customer.CustomerListComponent;
import jakarta.inject.Inject;

@Route("")
public class MainView extends VerticalLayout {
  @Inject
  public MainView(CustomerDetailComponent customerDetailComponent,
      CustomerListComponent customerListComponent) {
    add(new HeaderComponent(), customerDetailComponent, customerListComponent);
  }
}
