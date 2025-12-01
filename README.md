# 💱 Currency Converter CLI

> Una aplicación de consola interactiva para convertir divisas en tiempo real, construida con **Java 17** y consumiendo la API de **ExchangeRate-API**.

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-3.8-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white)
![Gson](https://img.shields.io/badge/Gson-2.10-4285F4?style=for-the-badge&logo=google&logoColor=white)

## Descripción

Este proyecto es un desafío backend que implementa un cliente HTTP para realizar conversiones de moneda dinámicas. Utiliza las características modernas de Java (como `Records` y `HttpClient`) para manejar peticiones web y procesar respuestas JSON de manera eficiente.

## Tecnologías Utilizadas

* **Java 17:** Uso de `Records` para DTOs (Data Transfer Objects).
* **Maven:** Gestión de dependencias y construcción del proyecto.
* **Google Gson:** Librería para deserialización de JSON a objetos Java.
* **Java HttpClient:** Para realizar las peticiones a la API externa.
* **ExchangeRate-API:** Servicio proveedor de tasas de cambio en tiempo real.

## Configuración e Instalación

### 1. Prerrequisitos
* Java JDK 17 o superior.
* Maven instalado.
* Una API Key gratuita de [ExchangeRate-API](https://www.exchangerate-api.com/).

### 2. Clonar el repositorio
```bash
git clone [https://github.com/tu-usuario/currency-converter.git](https://github.com/tu-usuario/currency-converter.git)
cd currency-converter