package de.gedoplan.showcase.ui;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import jakarta.inject.Inject;

@Route("")
public class MainView extends VerticalLayout {
  @Inject
  public MainView(CustomerDetailView customerDetailView, CustomerListView customerListView) {
    add(customerDetailView, customerListView);
  }
}
