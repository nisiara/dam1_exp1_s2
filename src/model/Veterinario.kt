package model

import kotlin.collections.List

class Veterinario(
  nombre: String,
//val disponibilidad: Map<String, List<String>>
  val turno: List<String>
): Usuario(nombre) {


}