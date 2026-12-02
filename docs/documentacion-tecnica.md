# Documentación técnica de empaquetado y despliegue

## 1. Formato de empaquetado

GastoLite se empaqueta como Android App Bundle (.aab). A diferencia del APK, el bundle no se instala directamente. Se sube a Google Play y la tienda genera un APK optimizado para cada dispositivo, con solo los recursos y la arquitectura que ese equipo necesita.

Razones de la elección:

- Google Play exige el formato AAB para apps nuevas.
- El tamaño de descarga para el usuario es menor.
- Permite usar Play App Signing, donde Google custodia la llave final de firma.

El APK se mantiene como alternativa para pruebas rápidas en un dispositivo, pero no para publicar en la tienda.

## 2. Herramientas

| Herramienta | Uso |
|---|---|
| Android Studio | Desarrollo, depuración y generación del paquete firmado |
| Gradle | Compilación del proyecto y control de versiones de la app |
| Keystore (.jks) | Llave con la que se firma el paquete |
| Google Play Console | Carga, revisión y publicación |
| bundletool | Prueba local del .aab antes de subirlo |
| Git y GitHub | Control de versiones y repositorio en la nube |

## 3. Datos de versión

Se definen en `app/build.gradle.kts`, dentro de `defaultConfig`:

- `applicationId = "com.meow.gastolite"`
- `versionCode = 1`
- `versionName = "1.0"`

El `versionCode` debe aumentar en cada nueva versión que se suba a Google Play. El `versionName` es el texto que ve el usuario.

## 4. Firma digital

El paquete se firma con un keystore propio de 25 años de validez, que es el mínimo que pide Google Play. El keystore y sus contraseñas se guardan fuera del repositorio. Si se pierde la llave de subida, el proceso de recuperación depende de Play App Signing.

## 5. Plataforma de distribución

La plataforma elegida es Google Play, porque la app es Android y es el canal oficial con mayor alcance y confianza para el usuario.

Requisitos técnicos:

- Cuenta de desarrollador de Google Play (pago único).
- Paquete en formato AAB, firmado.
- Versión de destino (targetSdk) vigente según la política de Google.
- applicationId único y versionCode mayor que cualquier versión anterior.

Políticas aplicables:

- Política de datos de usuario y formulario de seguridad de los datos (Data safety).
- Política de privacidad publicada en una URL accesible.
- Declaración de funciones financieras, porque GastoLite maneja información de dinero.
- Cuestionario de clasificación de contenido.

Las cuentas personales nuevas pueden tener que cumplir una fase de pruebas cerradas antes de pasar a producción. Conviene revisar el requisito vigente en la ayuda de Play Console.

## 6. Canales de distribución

| Canal | Ventajas | Desventajas |
|---|---|---|
| Pruebas internas | Disponible en minutos, hasta 100 testers, sin revisión larga | Solo para el equipo |
| Pruebas cerradas | Grupo controlado de testers, retroalimentación antes del lanzamiento | Requiere administrar la lista de testers |
| Pruebas abiertas | Más usuarios reales, detecta fallas de compatibilidad | La app es visible para cualquiera que use el enlace |
| Producción | Alcance total en la tienda | Un error llega a todos los usuarios |
| APK directo | Rápido, no depende de la tienda | El usuario debe permitir fuentes desconocidas, sin actualizaciones automáticas ni garantía de seguridad |

Canal elegido: pruebas internas primero y producción después. Así se valida el paquete firmado con el equipo y se corrigen errores antes de llegar a los usuarios.

## 7. Proceso de despliegue paso a paso

1. Verificar la versión en `build.gradle.kts`.
2. Generar el AAB firmado desde Android Studio.
3. Probar el paquete (en un equipo real o con bundletool).
4. Crear la app en Play Console con nombre, idioma y categoría.
5. Completar la ficha de la tienda y los formularios de políticas.
6. Subir el AAB a un canal de pruebas internas.
7. Revisar el informe previo al lanzamiento que genera Play Console.
8. Promover la versión a producción y enviarla a revisión.

## 8. Elementos obligatorios de la ficha

- Ícono de 512 x 512 px (PNG).
- Gráfico de funciones de 1024 x 500 px.
- Al menos dos capturas de pantalla.
- Descripción corta (hasta 80 caracteres) y completa (hasta 4000).
- Clasificación por edad mediante el cuestionario de contenido.
- URL de la política de privacidad.
- Correo de contacto del desarrollador.

## 9. Documentación técnica requerida

- AndroidManifest.xml con el paquete, los permisos y la actividad principal. GastoLite no solicita permisos especiales.
- Keystore y certificado de firma.
- Formulario Data safety.
- Declaración de funciones financieras.

## 10. Validaciones previas al envío

- La app abre y funciona en el emulador y en un dispositivo real con la variante release.
- No hay cierres inesperados al agregar gastos ni al capturar montos inválidos.
- El versionCode es el correcto.
- El paquete está firmado con el keystore de la app.
- La ficha y los formularios están completos sin advertencias.
- El informe previo al lanzamiento no muestra errores críticos.

## 11. Recomendaciones

- Activar la minimización de código (R8) antes de una versión de producción. En este proyecto está desactivada para simplificar la práctica.
- Respaldar el keystore en al menos dos lugares seguros.
- Etiquetar cada versión publicada en Git (por ejemplo `v1.0`).
- Subir cambios pequeños y con mensajes de commit claros.

## 12. Control de versiones

El proyecto se administra con Git y se aloja en GitHub. La rama principal es `main`. Los commits siguen el orden del trabajo: primero el proyecto base y después el paquete firmado. El keystore se excluye con `.gitignore`.
