package GestionDesSalles

import java.time.LocalDate
import java.time.LocalTime

data class Salle(var nom: String, var date: LocalDate,var heureDebut: LocalTime,var heureFin:LocalTime )