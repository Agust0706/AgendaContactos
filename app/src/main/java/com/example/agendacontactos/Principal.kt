package com.example.agendacontactos

fun main() {
    val agenda = Agenda()
    var salir = false

    while (!salir) {
        println("***Mi Agenda***")
        println("1.- Añadir nuevo contacto ")
        println("2.- Mostrar todos los contactos ")
        println("3.- Buscar contacto ")
        println("4.- Salir")
        println("Elige una opcion: ")

        val opcion = readLine()

        when (opcion) {
            "1" -> {
                println("Ingresa el nombre: ")
                val nombre = readLine().orEmpty()
                println("Ingresa el telefono: ")
                val telefono = readLine().orEmpty()
                agenda.agregarContacto(nombre, telefono)
            }

            "2" -> {
                agenda.mostrarTodosLosContactos()
            }

            "3" -> {
                println("Ingresa el nombre: ")
                val nombre = readLine().orEmpty()
                val contacto = agenda.buscarContacto(nombre)
                if (contacto != null) {
                    println("Contacto encontrado: ${contacto.nombre} - Teléfono: ${contacto.telefono}")
                } else {
                    println("No se encontro el contacto")
                }
            }

            "4" -> {
                println("salir de la agenda...")
                salir = true
            }

            else -> println("Opcion invalido")
        }
        println()
    }
}
