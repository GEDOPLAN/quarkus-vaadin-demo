package de.gedoplan.showcase.util;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.enterprise.inject.spi.InjectionPoint;

import java.util.logging.Logger;

@ApplicationScoped
public class LoggerProducer {
  @Produces
  public Logger produceLogger(InjectionPoint injectionPoint) {
    String className = injectionPoint.getMember().getDeclaringClass().getName();
    return Logger.getLogger(className);
  }
}
