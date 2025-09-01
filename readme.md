# Users Microservice

Este microservicio proporciona autenticación y gestión de usuarios para el sistema de Laboratorios de una Clinica.

## 🚀 Características

- Registro de nuevos usuarios
- Autenticación mediante JWT
- Renovación de tokens
- Validación de tokens
- Base de datos MySQL para persistencia

## 🛠️ Tecnologías Utilizadas

* ![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=java&logoColor=white)
* ![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
* ![MySQL](https://img.shields.io/badge/MySQL-00000F?style=for-the-badge&logo=mysql&logoColor=white)
* ![JWT](https://img.shields.io/badge/JWT-black?style=for-the-badge&logo=JSON%20web%20tokens)

## 📋 Prerrequisitos

* JDK 17 [https://jdk.java.net/java-se-ri/17](https://jdk.java.net/java-se-ri/17)
* MySQL 8.0+ [https://dev.mysql.com/downloads/installer/](https://dev.mysql.com/downloads/installer/)
* Gradle [https://gradle.org/install/](https://gradle.org/install/) (opcional, el proyecto incluye wrapper)

## 🔧 Instalación y Configuración

1. **Clonar ambos repositorio**
   ```sh
   git clone https://github.com/Cdsabogal196/laboratorio-users
   git clone https://github.com/Cdsabogal196/laboratorio-clinic
   cd users-microservice
# Base de datos
Crear  base de datos MySQL
```sh
CREATE DATABASE users;
Configurar conexión a base de datos

CREATE TABLE roles (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    email VARCHAR(255) NOT NULL UNIQUE,
    username VARCHAR(100) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    id_rol INT NOT NULL,
    CONSTRAINT fk_usuario_rol FOREIGN KEY (id_rol) REFERENCES roles(id)
);
```
# Advertencia
* Ejecutar Ambos Proyectos al mismo Tiempo

## 👥 Roles del Sistema

El sistema incluye los siguientes roles predefinidos:

| Rol ID | Nombre          | Descripción                                                           |
|--------|-----------------|-----------------------------------------------------------------------|
| 1      | ADMIN           | Administrador del sistema con acceso completo                         |
| 2      | DOCTOR          | Médico con permisos para gestionar pacientes y diagnósticos           |
| 3      | LAB_TECHNICIAN  | Técnico de laboratorio con acceso a resultados de pruebas             |
| 4      | AFFILIATE       | Afiliado/Usuario regular del sistema                                  |

## Consultas SQL para Insertar Roles

Para insertar los roles en la base de datos, puedes ejecutar las siguientes consultas:

```sql
INSERT INTO roles (name) VALUES ('ADMIN');
INSERT INTO roles (name) VALUES ('DOCTOR');
INSERT INTO roles (name) VALUES ('LAB_TECHNICIAN');
INSERT INTO roles (name) VALUES ('AFFILIATE');
properties
# Puerto del servidor
server.port=8080


# Configuración de MySQL
```sh
   spring.datasource.url=jdbc:mysql://localhost:3306/users?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
    spring.datasource.username=root
   spring.datasource.password=12345
```


# 📊 Endpoints de la API
Autenticación
POST /auth/register - Registrar nuevo usuario

* POST /auth/login - Iniciar sesión

* POST /auth/refresh - Renovar token JWT

* GET /auth/authenticate - Validar token JWT

## Ejemplo de uso
# Registro de usuario:


POST http://localhost:8080/auth/register

```sh
{
    "email": "usuario@ejemplo.com",
    "username": "juanperez",
    "password": "contraseñaSegura123",
    "rolId": 1
  }
  ```
## Resultado

Respuesta exitosa:

```sh
{
    "accessToken": "eyJhbGciOiJIUzM4NCJ9.eyJ1c2VySWQiOjEyLCJ1c2VybmFtZSI6ImFzYWFhYSIsInN1YiI6Im1hcmlvYXNhc2RhQGVqZW1wbG8uY29tIiwiaWF0IjoxNzU2Njg5NzI1LCJleHAiOjE3NTY3NzYxMjV9.Nq7o2GUQzLb8kFo6vKhGvvD7HivJN6TypxQIUYAOjRSdIV6vFWXXYINm-_eD7qt5",
   
    "refreshToken": "eyJhbGciOiJIUzM4NCJ9.eyJ1c2VySWQiOjEyLCJ1c2VybmFtZSI6ImFzYWFhYSIsInN1YiI6Im1hcmlvYXNhc2RhQGVqZW1wbG8uY29tIiwiaWF0IjoxNzU2Njg5NzI1LCJleHAiOjE3NTcyOTQ1MjV9.DVZnQBXFUHPJ1JYzcw05KE_ibXMeDXwLdWJ_wnoMvQuT4rJsH3UCBVfVp8JK_duT"
}
```
# Inicio de sesión:

POST http://localhost:8080/auth/login \
```sh
   '{
    "username": "juanperez",
    "password": "contraseñaSegura123"
  }'
  ```
## Resultado

Respuesta exitosa:

```sh
{
    "accessToken": "eyJhbGciOiJIUzM4NCJ9.eyJ1c2VySWQiOjEyLCJ1c2VybmFtZSI6ImFzYWFhYSIsInN1YiI6Im1hcmlvYXNhc2RhQGVqZW1wbG8uY29tIiwiaWF0IjoxNzU2Njg5NzI1LCJleHAiOjE3NTY3NzYxMjV9.Nq7o2GUQzLb8kFo6vKhGvvD7HivJN6TypxQIUYAOjRSdIV6vFWXXYINm-_eD7qt5",
   
    "refreshToken": "eyJhbGciOiJIUzM4NCJ9.eyJ1c2VySWQiOjEyLCJ1c2VybmFtZSI6ImFzYWFhYSIsInN1YiI6Im1hcmlvYXNhc2RhQGVqZW1wbG8uY29tIiwiaWF0IjoxNzU2Njg5NzI1LCJleHAiOjE3NTcyOTQ1MjV9.DVZnQBXFUHPJ1JYzcw05KE_ibXMeDXwLdWJ_wnoMvQuT4rJsH3UCBVfVp8JK_duT"
}
```

# Validar token:

GET http://localhost:8080/auth/authenticate


```sh
 "Authorization: Bearer <your-jwt-token>
 ```
# Renovar token:

Para renovar el Token, se utilizará el siguiente procedimiento:

1. **Usar el `refressToken`** desde el proceso de autenticación.
2. **Incluir el `refressToken`** en el encabezado `Authorization` para

POST http://localhost:8080/auth/refresh \
```sh
"Authorization: Bearer <your-refresh-token>"
  ```
# 🔐 Configuración JWT
El servicio utiliza JSON Web Tokens para autenticación con las siguientes configuraciones:

# Properties
## Token de acceso válido por 24 horas
application.security.jwt.expiration=86400000

## Token de refresco válido por 7 días
application.security.jwt.refresh-token.expiration=604800000