package io.iridium4j.demo.hello;

import io.iridium4j.config.Value;
import io.iridium4j.core.component.Component;
import io.iridium4j.event.ShutdownEvent;
import io.iridium4j.event.Subscribe;

/**
 * Example component that builds greeting messages from configuration.
 */
@Component
public final class GreetingService {

  private final GreetingConfig config;
  private final String suffix;

  /**
   * Creates the greeting service.
   *
   * @param config the greeting configuration properties
   * @param suffix the suffix appended to every greeting
   */
  public GreetingService(
      final GreetingConfig config,
      final @Value("${greeting.suffix:!}") String suffix) {
    this.config = config;
    this.suffix = suffix;
  }

  /**
   * Builds a greeting for the given name.
   *
   * @param name the name to greet
   * @return the formatted greeting
   */
  public String greet(final String name) {
    return config.prefix() + ", " + name + suffix;
  }

  /**
   * Logs a farewell message when the application shuts down.
   *
   * @param event the shutdown event
   */
  @Subscribe
  public void onShutdown(final ShutdownEvent event) {
    System.out.println("Goodbye!");
  }
}
