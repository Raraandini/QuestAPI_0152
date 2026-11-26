package com.example.mydatasiswa.uicontroller.route

object DestinasiEdit : DestinasiNavigasi {
    override val route = "edit"
    const val idSiswa = "id"
    val routeWithArgs = "$route/{$idSiswa}"
    override val titleRes = 0
}
