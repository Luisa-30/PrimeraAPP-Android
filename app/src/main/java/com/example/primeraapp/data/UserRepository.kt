package com.example.primeraapp.data

import com.example.primeraapp.model.User

class UserRepository {

    fun getUser(): User {

        return User(
            "Luisa Gonzalez",
            "Análisis y Desarrollo de Software",
            "Sena"
        )

    }

}






