package de.gedoplan.showcase.ui.order;

import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.data.renderer.LocalDateTimeRenderer;
import com.vaadin.quarkus.annotation.RouteScoped;
import de.gedoplan.showcase.model.Booking;

import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;

@RouteScoped
public class OrderListComponent extends Grid<Booking> {
  public OrderListComponent() {
    addColumn(Booking::getId).setHeader("Id");
    addColumn(new LocalDateTimeRenderer<>(
        Booking::getOrderDate,
        () -> DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM))
    ).setHeader("Datum");
  }
}
