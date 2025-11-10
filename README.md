📘 Project Description

This project demonstrates a simple Spring Boot application secured with Spring Security using in-memory authentication.
It defines different REST endpoints (/public, /user, /admin) with role-based access control:

/public/** → accessible by anyone

/user/** → accessible by users with roles USER or ADMIN

/admin/** → accessible only by users with role ADMIN

The project uses HTTP Basic Authentication and BCrypt password encoding to secure the endpoints.
It’s a minimal example to understand how Spring Security handles authentication and authorization in a REST API.
