![Android CI](https://github.com/JaquelineCamarillo/SmartHealthMonitor/actions/workflows/build.yml/badge.svg)
![Android](https://img.shields.io/badge/Android-API30+-green)
![Compose](https://img.shields.io/badge/Jetpack%20Compose-MD3-blue)

# SmartHealth Monitor

Aplicación Android de monitoreo de salud personal en tiempo real.  
Desarrollada como proyecto integrador — UTNG 9° Cuatrimestre 2025.

## Stack tecnológico
| Tecnología | Uso |
|---|---|
| Kotlin + Jetpack Compose | UI declarativa con Material Design 3 |
| Wearable Data Layer API | Comunicación reloj ↔ teléfono (BLE) |
| Health Services API | Sensor FC real en background (Wear OS) |
| Room Database | Historial persistente de lecturas FC |
| Jetpack Navigation | NavHost entre 4 pantallas |
| GitHub + Conventional Commits | Control de versiones profesional |

## Pantallas
| Pantalla | Descripción |
|---|---|
| LoginScreen | Autenticación con validación y State |
| DashboardScreen | FC, Pasos y SpO2 en tiempo real del wearable |
| HistorialScreen | Lecturas persistidas en Room con Flow reactivo |
| AlertaScreen | AlertDialog MD3 + Snackbar de confirmación |

## Capturas de pantalla
![Login](screenshots/login.png)
![Dashboard](screenshots/dashboard.png)
![Historial](screenshots/historial.png)
![Alerta](screenshots/alerta.png)

## Autor
Camarillo Olaez Juana Jaqueline — UTNG — Ing. en Desarrollo y Gestión de Software