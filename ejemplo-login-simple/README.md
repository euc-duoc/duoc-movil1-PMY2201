# Ejemplo de login simple

Aplicación Android de práctica para la semana 7 de Apps Móviles I. Usa Jetpack Compose, LiveData y corrutinas para mostrar un flujo de autenticación con MVVM.

## Arquitectura MVVM

![Arquitectura MVVM del login, desde las pantallas Compose hasta el repositorio local](./docs/arquitectura-mvvm.png)

| Parte | Responsabilidad |
| --- | --- |
| **Vista** | `MainActivity` muestra `AppLogin`. Este observa el estado con `observeAsState`, conecta los eventos de `PantallaLogin` y `PantallaBienvenida` y coordina las animaciones. |
| **ViewModel** | `LoginViewModel` expone `LiveData<EstadoLogin>`. El estado contiene el usuario activo, el total de ingresos, el indicador de validación y el error de credenciales. |
| **Modelo** | `UsuarioRepository` declara `suspend fun autenticar(nombreUsuario: String, contrasena: String): Usuario?`. `UsuarioRepositoryLocal` consulta credenciales en memoria y devuelve un `Usuario` si coinciden o `null` si son incorrectas. |

### Flujo de ingreso

1. `PantallaLogin` comprueba que ambos campos estén completos. Si lo están, el callback conectado por `AppLogin` llama a `LoginViewModel.ingresar`.
2. El ViewModel publica `validando = true`. Dentro de `viewModelScope`, espera un segundo para mostrar el estado de carga y llama a `repository.autenticar`.
3. Si recibe un `Usuario`, guarda su `nombreUsuario` e incrementa `totalIngresos`. Si recibe `null`, publica el error. En ambos casos termina la validación.
4. Si hay un usuario activo, `AppLogin` muestra la bienvenida después de la animación de salida del formulario. Al volver al login, `volverAlLogin` limpia el usuario activo y conserva el contador.

### Principios de diseño

- **Responsabilidad única.** El repositorio verifica credenciales, el ViewModel actualiza el estado y la vista muestra ese estado y gestiona las animaciones.
- **Inversión de dependencias.** `LoginViewModel` recibe `UsuarioRepository` por constructor. La fábrica `loginViewModelFactory`, declarada en `MainActivity.kt`, le pasa un `UsuarioRepositoryLocal`. El mismo constructor permite pasar una implementación de prueba.
- **KISS.** El contrato ofrece una sola operación, suficiente para el flujo de autenticación del ejemplo.
