package com.example

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.Id
import java.time.LocalDate

enum class Status{
    Alive
}

@Entity
class Person {
    @Id
    @GeneratedValue
    var id:Long?= null
    lateinit var name: String
    lateinit var birth: LocalDate
    lateinit var status: Status
}
