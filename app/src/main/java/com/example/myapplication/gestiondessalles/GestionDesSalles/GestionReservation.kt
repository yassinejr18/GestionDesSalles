package GestionDesSalles

import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter

object GestionReservation {
    var salles:MutableList<Salle> = mutableListOf()
    var reservations:MutableList<Reservation> = mutableListOf()
    fun ajouterReservation(reservation:Reservation) {
        if(reservations.any{it==reservation}){
            throw Exception("Reservation already exists")
        }else{
            reservations.add(reservation)
        }
    }
    fun afficherReservation() {
        reservations.forEach {
            println("Salle : ${it.salle}\nDate: ${it.date}\nHeureDebut : ${it.heureDebut}\nHeureFin : : ${it.heureFin}")
        }
    }
    private fun verifierReservation(reservation:Reservation) {
        if(reservations.any{it==reservation}){
            throw Exception("Reservation already exists")
        }
    }
}


fun main() {
    var salle= Salle("gym", LocalDate.of(2025,11,6), LocalTime.of(13,0),LocalTime.of(6,0))
    var reservation= Reservation(salle, LocalDate.of(2025,11,6), LocalTime.of(13,0),LocalTime.of(18,0))
    GestionReservation.ajouterReservation(reservation)
    GestionReservation.afficherReservation()
}