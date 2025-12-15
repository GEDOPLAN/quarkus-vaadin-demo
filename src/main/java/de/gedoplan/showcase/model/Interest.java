package de.gedoplan.showcase.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
public enum Interest {
  JAVA("Java"),
  JAVASCRIPT("JavaScript"),
  DATABASES("Databases"),
  DEVOPS("DevOps"),
  CLOUD("Cloud"),
  AI("Artificial Intelligence");

  @Getter
  private final String displayName;
}
