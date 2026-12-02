# GastoLite

Aplicación móvil Android para administrar gastos personales. El usuario registra cada gasto con una descripción y un monto, y la app muestra la lista y el total acumulado.

Este repositorio se creó para la actividad AVS.04.01.01 Herramientas para empaquetado y despliegue, de la asignatura Desarrollo de Aplicaciones Móviles.

## Datos del proyecto

- Paquete: `com.meow.gastolite`
- Versión: 1.0 (versionCode 1)
- Lenguaje: Kotlin con Jetpack Compose
- Versión mínima de Android: API 33
- Formato de distribución: Android App Bundle (.aab) firmado

## Estructura del repositorio

```
GastoLite/
├── app/                      Código fuente de la aplicación
├── empaquetado/              Paquete firmado listo para subir a Google Play
│   └── GastoLite-1.0.aab
├── docs/
│   └── documentacion-tecnica.md
├── .gitignore
└── README.md
```

## Cómo generar el paquete

1. Abrir el proyecto en Android Studio.
2. Ir a Build > Generate Signed App Bundle / APK.
3. Elegir Android App Bundle y seleccionar el keystore.
4. Elegir la variante release y dar clic en Create.

El archivo se genera en `app/release/app-release.aab`.

## Sobre el keystore

El archivo `.jks` no se incluye en el repositorio por seguridad. Está excluido en el `.gitignore`. Quien tenga ese archivo y su contraseña puede firmar actualizaciones de la app, por eso se guarda fuera del proyecto y con respaldo.

## Documentación

Los detalles del empaquetado, la plataforma, los canales y los requisitos de publicación están en [docs/documentacion-tecnica.md](docs/documentacion-tecnica.md).

## Autor

Eduardo Daniel Martínez Hernández
Universidad Tecnológica Emiliano Zapata del Estado de Morelos
