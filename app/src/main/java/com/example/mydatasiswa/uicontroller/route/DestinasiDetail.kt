package com.example.mydatasiswa.uicontroller.route

object DestinasiDetail : DestinasiNavigasi {
    override val route = "detail"
    const val idSiswa = "id"
    val routeWithArgs = "$route/{$idSiswa}"
    override val titleRes = 0
}
