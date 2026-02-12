package de.gedoplan.showcase.ui.common;

import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import lombok.extern.jbosslog.JBossLog;

@JBossLog
public class HeaderComponent extends HorizontalLayout {
  H1 title = new H1("Kundenverwaltung");

  public HeaderComponent() {
    setWidthFull();
    setSpacing(false);
    setAlignItems(FlexComponent.Alignment.CENTER);

    title.setText(getTranslation("app.title"));
    add(title);
    expand(title);

    add(new Image("images/gedoplan_logo.png", "Logo"));
  }
}
