package com.example

import io.quarkus.hibernate.orm.panache.kotlin.PanacheRepository
import jakarta.enterprise.context.ApplicationScoped

@ApplicationScoped
class PersonRepository : PanacheRepository<Person>{
    fun findByName(name:String)=find("name",name).firstResult()
    fun findAlive()=list("status",Status.Alive)
    fun deleteStefs() = delete("name","Stef")

}