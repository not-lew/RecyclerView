package com.example.myapplication

/**
 * Modelo imutável de uma unidade de trabalho exibida na lista.
 * O campo [isDone] permite marcar itens como finalizados sem removê-los da coleção.
 */
data class WorkItem(
    val heading: String,
    val details: String,
    var isDone: Boolean = false
)
