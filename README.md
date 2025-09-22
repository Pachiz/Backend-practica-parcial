# Enunciado trabajo con Spring - Servicios Web

## Propósio

Este laboratorio tiene por objectivo desarrollar un servicio web completo, con accesos a repositorios, usando bases de datos H2 y toda la potencia del Framework Spring para trabajar. El enunciado se trabajará en clases, pero se recomienda a los estudiantes que puedan realizar el paso a paso en sus casas para reforzar la práctica del mismo. 

La resolución del mismo se proveerá mediante un repositorio de GitLab, los alumnos pueden y deben para no romper dicho repositorio, clonarlo y hacer un branch, o clonarlo y luego desconectarlo de git borrando la carpter .git del directorio

## Pasos a desarrollar por el Alumno

1. Crear un repositorio, en caso de que no deseen clonar el que se proveerá, debe crearlo con vacio sin en REDAME ya que linkeará un folder del proyecto. (Se proveera el folder inicial comprimido)
    
2. Crear un proyecto web usando spring boot initializer con esta url __https://start.spring.io/__, su proyecto debe quedar como indica la imagen
    ![Inicialización Projecto ](src/main/resources/static/sringboot.png)
    
3. Necesitamos agregar un par de dependencias al archivo __pom.xml__ para luego poder usar la siguiente url _http://localhost:8080/swagger-ui.html_, tambien se puede usar _http://localhost:8080/swagger-ui/index.html_ o _http://localhost:8080/v3/api-docs_

```xml
        <dependency>
			<groupId>org.springdoc</groupId>
			<artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
			<version>2.8.6</version>
		</dependency>
```

4. Necesitamos tambien agregar todas las dependencias para trabajar con hibernate y Java Persistence API

```xml
        <dependency>
			<groupId>org.hibernate</groupId>
			<artifactId>hibernate-core</artifactId>
			<version>7.0.2.Final</version>
		</dependency>
		<dependency>
			<groupId>io.ebean</groupId>
			<artifactId>jakarta-persistence-api</artifactId>
			<version>3.1</version>
		</dependency>
```

5. Likear el folder del proyecto al repositorio de ejecutando los siguientes comandos
   1. Inicializar el repositorio local  
        > __git init --initial-branch=main__
   2. Asociar el repositorio local al remoto que se creó el punto 1 
        > git remote add origin __SU_URL_GENERADA__
   3. Luego hacer el commit and push normalmente desde VS code o con los siguientes comandos
      1. > git add .
      2. > git commit -m "Initial commit"
      3. > git push --set-upstream origin main
   
6. Generar las siguientes entidades en en un sobfolder llamados _entidades_, recuerde que al ser una aplicación Spring los subfolder deben estar creados en el mismo lugar donde se encuentra el archivo _Application.java_
   
```mermaid
    classDiagram
        class Venta {
            Integer id,
            LocalData fechaVenta,
            Double precioVenta,
            String NombreCliente,
            String cuitCliente,
            String condicionFiscalCliente,
            String ciudad
        }
        class Vendedor {
            Integer id, 
            String nombre,
            Double comision
        }
        class Fabricante {
            Integer id, 
            String nombre
        }
        class Auto {
            Integer id, 
            String marca, 
            String modelo,
            String version,
            String anioModelo,
            String numeroChasis, 
            String numberoMotor, 
            String patente
        }
        Vendedor"1" --> "*" Venta
        Venta "1" --> "1" Auto
        Auto "1" --> "*" Fabricante
```

7. Una vez seteado resolver el siguiente enunciado

## Enunciado Tipo Parcial

Una consecionaria de autos de diferentes marcas necesita un sistema que le permita generar una serie de información estadistica, para ello nos presenta un archivo csv el cual debemos importar en nuestar aplicacion Spring (no es tema de parcial) y una vez estando los datos en memoeria resolver una serie de puntos(en el parcial deberan hacer un menu de opciones pueden revisar y analizar este ejercicio https://labsys.frc.utn.edu.ar/gitlab/backend-app/profes/german-romani/fintech-app/-/tree/main?ref_type=heads o bien cualquiera de los que se han trabajado las ultimas 3 semanas en clases).

1. Cargar todos los datos representados en el CSV en las clases propuestas, tenga en cuenta que los Vendedores no puede haber mas de un referencia en memoria, al igual que los Fabricantes
   
2. Informar el nombre del Vendedor, Marca, Modelo, Version del auto vendido, Precio de Venta y comision que cobro por dicha venta ordenado por marca del automovil
   
3. Informar por cada vendedor la cantidad de ventas que realizo, y el total de comisiones que cobrara por dichas ventas
   
4. Informar para un nombre de fabricante que debe pasar por parametro, la cantidad de autos que se vendieron
   
5. Informar la cantidad de ventas de por ciudad y el total de esas ventas
   
6. Generar un informe con todas la ventas del mes de agosto, mostrando Nombre, cuit, condicion fiscal, modelo y version del auto y precio de venta
   
7. Grabar toda la informacion en la base de datos