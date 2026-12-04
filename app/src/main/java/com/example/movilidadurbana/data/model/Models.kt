package com.example.movilidadurbana.data.model

import com.google.gson.annotations.SerializedName

// Petición de Login
data class LoginRequest(
    @SerializedName("p_email") val email: String,
    @SerializedName("p_clave") val clave: String
)

// Respuesta de Login
data class LoginResponse(
    @SerializedName("exito") val exito: Boolean,
    @SerializedName("mensaje") val mensaje: String?,
    @SerializedName("id_usuario") val idUsuario: Int?,
    @SerializedName("nombre") val nombre: String?
)

// Petición de Registro de Usuario
data class RegistroUsuarioRequest(
    @SerializedName("p_nombre") val nombre: String,
    @SerializedName("p_email") val email: String,
    @SerializedName("p_clave") val clave: String
)

// Modelos anteriores
data class ViajeRequest(
    @SerializedName("p_id_usuario") val idUsuario: Int,
    @SerializedName("p_id_medio") val idMedio: Int,
    @SerializedName("p_distancia_km") val distanciaKm: Double,
    @SerializedName("p_paradas") val paradasRuta: List<String>
)

data class PuntosResponse(
    @SerializedName("puntos") val puntos: Int
)

data class CanjeRequest(
    @SerializedName("p_id_usuario") val idUsuario: Int,
    @SerializedName("p_id_incentivo") val idIncentivo: Int
)

data class ApiResponse(
    @SerializedName("exito") val exito: Boolean,
    @SerializedName("mensaje") val mensaje: String?
)

// --- Modelos MongoDB: Alertas de Movilidad ---
data class Ubicacion(
    @SerializedName("zona") val zona: String,
    @SerializedName("direccion") val direccion: String,
    @SerializedName("lat") val lat: Double,
    @SerializedName("lng") val lng: Double
)

data class AlertaMovilidad(
    @SerializedName("_id") val id: String?,
    @SerializedName("id_usuario_oracle") val idUsuarioOracle: Int,
    @SerializedName("tipo") val tipo: String,
    @SerializedName("mensaje") val mensaje: String,
    @SerializedName("nivel_severidad") val nivelSeveridad: String,
    @SerializedName("estado") val estado: String,
    @SerializedName("ubicacion") val ubicacion: Ubicacion,
    @SerializedName("detalles") val detalles: String,
    @SerializedName("observaciones") val observaciones: List<String>?,
    @SerializedName("fecha_alerta") val fechaAlerta: String?,
    @SerializedName("fecha_actualizacion") val fechaActualizacion: String?,
    @SerializedName("cantidad_actualizaciones") val cantidadActualizaciones: Int?
)

data class AlertaCreateRequest(
    @SerializedName("id_usuario_oracle") val idUsuarioOracle: Int,
    @SerializedName("tipo") val tipo: String,
    @SerializedName("mensaje") val mensaje: String,
    @SerializedName("nivel_severidad") val nivelSeveridad: String,
    @SerializedName("estado") val estado: String,
    @SerializedName("ubicacion") val ubicacion: Ubicacion,
    @SerializedName("detalles") val detalles: String,
    @SerializedName("observaciones") val observaciones: List<String>
)

data class MongoApiResponse(
    @SerializedName("exito") val exito: Boolean?,
    @SerializedName("mensaje") val mensaje: String?,
    @SerializedName("insertedId") val insertedId: String?
)