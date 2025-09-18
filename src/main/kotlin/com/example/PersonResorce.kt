package com.example

import jakarta.inject.Inject
import jakarta.transaction.Transactional
import jakarta.ws.rs.Consumes
import jakarta.ws.rs.GET
import jakarta.ws.rs.POST
import jakarta.ws.rs.Path
import jakarta.ws.rs.Produces
import jakarta.ws.rs.core.MediaType
import jakarta.ws.rs.core.Response

@Path("/persons")
class PersonResource{
    @Inject
    lateinit var personRepository: PersonRepository

    @GET
    @Path("/count")
    fun count() = personRepository.count()

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    fun getAllPersons(): List<Person> {
        return personRepository.listAll()
    }

    @POST
    @Transactional
    @Consumes(MediaType.APPLICATION_JSON)
    fun createPerson(person: Person): Response {
        personRepository.persist(person)
        return Response.status(Response.Status.CREATED).entity(person).build()
    }
}