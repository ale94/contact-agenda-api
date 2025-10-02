# 📒 API Agenda de Contactos

API REST construida con **Spring Boot** para gestionar una agenda de contactos.  
Proyecto de práctica para aprender **Spring Security Basic**.  

## 🚀 Funcionalidades
- 📌 **GET** → públicos (listar y consultar contactos)  
- ✏️ **POST** → solo **ADMIN** (crear contactos)  
- 🔄 **PUT** → solo **ADMIN** (actualizar contactos)  
- 🗑️ **DELETE** → solo **ADMIN** (eliminar contactos)  

## 🔐 Seguridad
- Todos los **GET** son públicos ✅  
- **POST / PUT / DELETE** requieren **rol ADMIN** 🔑  
- Autenticación: **Basic Auth**  

Ejemplo de credenciales:
- 👤 Usuario: `user` → solo lectura  
- 👤 Admin: `admin` → acceso completo  

Ejemplo con `curl`:
```bash
curl -u admin:123 http://localhost:8080/api/contacts
```

## 🛠️ Tecnologías

- Java 17 ☕

- Spring Boot 3 🌱

- Spring Security 🔒

- Spring Data JPA 🗄️

- H2 Database 💾

## ▶️ Ejecución

1. Clonar el repo:

```
git clone https://github.com/ale94/contact-agenda-api.git
cd contact-agenda-api
```
2. Ejecutar con Maven:
```
./mvnw spring-boot:run
```
3. Acceder a la API:
```
👉 http://localhost:8080/api/contacts
```
### ⚡ Proyecto creado con fines de aprendizaje y práctica sobre Spring Security.
