package cl.duoc.mpazpro.data.remote

import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.ResponseBody
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import java.util.concurrent.TimeUnit
import kotlin.jvm.java
import cl.duoc.mpazpro.ui.ajustes.AjustesEstado

const val TOKEN_LOCAL_PRUEBAS = "token_local_pruebas"

interface ApiService {
    @POST("api/auth/login")
    suspend fun login(@Body b: LoginRequest): Response<LoginResponse>

    @POST("api/auth/registro")
    suspend fun registro(@Body b: RegistroRequest): Response<ResponseBody>

    @DELETE("api/usuarios/{id_user}")
    suspend fun eliminarCuenta(@Path("id_user") idUser: Int): Response<ResponseBody>

    @GET("api/medallas/{id_user}")
    suspend fun obtenerMedallas(@Path("id_user") idUser: Int): Response<List<MedallaDto>>

    @POST("api/medallas/desbloquear")
    suspend fun desbloquearMedalla(@Body request: MedallaDto): Response<DesbloquearMedallaResponse>

    @POST("api/user-img")
    suspend fun guardarFotoPerfil(@Body request: UserImgRequest): Response<Unit>

    @GET("api/user-img/{id_user}")
    suspend fun obtenerFotoPerfil(@Path("id_user") idUser: Int): Response<UserImgResponse>

    @GET("api/usuarios/{id_user}/ajustes")
    suspend fun obtenerAjustes(@Path("id_user") idUser: Int): Response<AjustesEstado>

    @PUT("api/usuarios/{id_user}/ajustes")
    suspend fun guardarAjustes(
        @Path("id_user") idUser: Int,
        @Body ajustes: AjustesEstado
    ): Response<AjustesEstado>
}

object RetrofitClient {
    private const val BASE_URL = "http://54.234.154.115:3000/"

    @Volatile
    var tokenProvider: () -> String? = { null }
    @Volatile
    var onSesionExpirada: () -> Unit = {}

    private val authInterceptor = Interceptor { chain ->
        val token = tokenProvider()?.takeIf { it.isNotBlank() && it != TOKEN_LOCAL_PRUEBAS }
        val request = if (token != null) {
            chain.request().newBuilder()
                .header("Authorization", "Bearer $token")
                .build()
        } else {
            chain.request()
        }
        val response = chain.proceed(request)
        if (token != null && response.code == 401) onSesionExpirada()
        response
    }

    private val logging = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
        redactHeader("Authorization")
    }

    private val client = OkHttpClient.Builder()
        .addInterceptor(authInterceptor)
        .addInterceptor(logging)
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(15, TimeUnit.SECONDS)
        .build()

    val api: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}
