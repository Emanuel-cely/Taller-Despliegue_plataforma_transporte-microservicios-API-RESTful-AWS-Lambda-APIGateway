Cordial saludo.
# 🚀 Taller: Despliegue de plataforma de transporte con microservicios, API RESTful, AWS Lambda y API Gateway
- Emanuel Orlando Cely Rincon

> 📘 **Resumen:**
> Este proyecto consiste en crear una plataforma web usando microservicios donde su función es comunicarse de forma confiable entre sí en tiempo real, Continuando, se va a construir una función en AWS Lambda, luego se crea una API Gateway en AWS donde se permite crear y gestionar APIs RESTful actuando como un punto de entrada, también documentar el proceso completo de compilación y despliegue de una **plataforma de transporte** utilizando **microservicios**, **API RESTful** y **AWS Lambda**.

### ✅ Requisitos para realizar el proyecto
- Conocimientos en el lenguaje de programación Java y la herramienta Maven.
- Contar con una cuenta en AWS y creditos necesarios.

A continuación, se explicará lo realizado:

Se crea un proyecto Java usando maven con el siguiente comando:
- mvn archetype:generate -DgroupId=edu.escuelaing.transport-app -DartifactId=transport -DarchetypeArtifactId=maven-archetype-quickstart -DinteractiveMode=false

Se crea una aplicación de transporte donde se requiere crear diferentes carpetas: SRC (Controller, Model y Service) y resources/static (Uso en aplicativo web).

Se importa las dependencias de Spring Boot Web, WebSocket, Base de datos H2, AWS Lambda Core y adaptador AWS Lambda para Spring Boot 3 donde se agrega el código en el file pom.xml
![alt text](image.png)

Además, es necesario agregar algunos plugin para poder compilar las dependencias en un JAR compatible con Lambda.
![alt text](image-1.png)

Se asegura que el proyecto copile con la versión 17 de Java

![alt text](image-3.png)

Se asegura que el proyecto compile con el siguiente comando:
- mvn clean install
![alt text](image-2.png)

Se inicializa Spring boot en este caso con el siguiente comando para usarlo desde el terminal:
- mvn spring-boot:run

Dando como resultado de la siguiente manera donde se puede observar los 2 formularios donde se puede crear el Usuario y el conductor:

![alt text](image-4.png)

![alt text](image-5.png)

También se puede observar los 2 formularios donde se crea el viaje y se registra información sobre el pago (La información del usuario y del conducto ya está almacenada por ende el usuario solo debe de seleccionar y ya).

![alt text](image-7.png)

![alt text](image-6.png)


Quedando en la web de la siguiente manera:
- http://localhost:8080/ 

--- 

**Funciones en AWS Lambda:**

Se crea una función en Lambda de la siguiente manera:

![alt text](image-8.png)

Al momento de crear la función se verá una pantalla de la siguiente forma:

![alt text](image-9.png)

Es necesario cambiar el controlador base al que está en el proyecto quedando de la siguiente forma:

![alt text](image-10.png)

Para saber cuál sería el control ideal, es necesario usar el siguiente comando donde nos dará la respuesta de forma exacta:
- jar tf target/transport-app-1.0-SNAPSHOT.jar | findstr StreamLambdaHandler 

![alt text](image-11.png)

Se sube el archivo .JAR:

![alt text](image-12.png)

---

**Se crea un evento de prueba:**

Se crea la evento de prueba configurado de la siguiente forma:

![alt text](image-13.png)

Se da en guardar y probar dando como resultado un statusCode 200 permitiendo entender que hay una conneccion:

![alt text](image-14.png)

**Muchas gracias.**