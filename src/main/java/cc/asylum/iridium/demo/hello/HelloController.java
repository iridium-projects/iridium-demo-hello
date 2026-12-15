package cc.asylum.iridium.demo.hello;

import cc.asylum.iridium.validation.Valid;
import cc.asylum.iridium.web.controller.RestController;
import cc.asylum.iridium.web.controller.mapping.GET;
import cc.asylum.iridium.web.controller.mapping.POST;
import cc.asylum.iridium.web.controller.parameter.PathVariable;
import cc.asylum.iridium.web.controller.parameter.RequestBody;
import cc.asylum.iridium.web.controller.parameter.RequestParam;
import cc.asylum.iridium.web.response.Response;

/**
 * Example REST controller demonstrating query, path and body parameters.
 */
@RestController("/api")
public final class HelloController {

  private final GreetingService service;

  /**
   * Creates the controller.
   *
   * @param service the greeting service used to build responses
   */
  public HelloController(final GreetingService service) {
    this.service = service;
  }

  /**
   * Greets a name supplied as a query parameter.
   *
   * @param name the name to greet, defaulting to {@code world}
   * @return the greeting wrapped in a successful response
   */
  @GET("/hello")
  public Response<String> hello(final @RequestParam(defaultValue = "world") String name) {
    return Response.ok(service.greet(name));
  }

  /**
   * Greets a name supplied as a path variable.
   *
   * @param name the name to greet
   * @return the greeting wrapped in a successful response
   */
  @GET("/hello/{name}")
  public Response<String> helloPath(final @PathVariable("name") String name) {
    return Response.ok(service.greet(name));
  }

  /**
   * Echoes and validates the request body.
   *
   * @param helloDto the validated request payload
   * @return the same payload wrapped in a successful response
   */
  @POST("/echo")
  public Response<HelloDto> echo(final @RequestBody @Valid HelloDto helloDto) {
    return Response.ok(helloDto);
  }
}
