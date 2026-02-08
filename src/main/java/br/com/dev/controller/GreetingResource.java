package br.com.dev.controller;

import br.com.dev.entity.Person;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.core.MediaType;

@Path("/hello")
public class GreetingResource {

    @Path("/{teste}")
    @GET
    @Produces(MediaType.TEXT_PLAIN)
    @Transactional
    public String hello(@PathParam("teste") Integer teste) {
        Person p = new Person();
        p.persist();

        return "Oi Mychel: " + teste;
        // return "Hello from Quarkus REST";
    }
}
