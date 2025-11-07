package GestionDesSalles

import java.time.LocalDate
import java.time.LocalTime

data class Reservation(var salle:Salle, var date: LocalDate, var heureDebut: LocalTime, var heureFin:LocalTime)