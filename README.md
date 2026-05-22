# ServidorChat

Aplicación servidor de un chat por sockets en Java. Acepta conexiones de clientes y permite intercambio de mensajes en tiempo real mediante hilos concurrentes.

## 📋 Descripción

Este proyecto forma parte de un laboratorio de Arquitectura de Software. Implementa el lado **servidor** de un sistema de chat distribuido que atiende a clientes implementados en [ClienteChat](https://github.com/Antonella217/ClienteChat) a través de sockets TCP.

## ⚙️ Funcionalidades

- Escucha en un puerto específico esperando conexiones entrantes.
- Cuando un cliente se conecta, lanza un nuevo hilo para atenderlo.
- Usa dos hilos para permitir comunicación bidireccional simultánea:
  - **Hilo ManejadorCliente:** recibe mensajes del cliente y los imprime.
  - **Hilo EmisorServidor:** lee del teclado del servidor y envía mensajes al cliente.

## 🏗️ Arquitectura

SERVIDOR
├─ ManejadorCliente (hilo)
│  ├─ lee mensajes del cliente
│  └─ imprime en consola
└─ EmisorServidor (hilo daemon)
└─ lee teclado → envía al cliente

## 🚀 Ejecución

### Requisitos
- Java JDK 8 o superior

### Compilar
```bash
javac ServidorChat.java
```

### Ejecutar
```bash
java ServidorChat
```

El servidor quedará escuchando en el puerto configurado (por defecto 5000). Luego puedes conectar uno o varios clientes desde otra terminal usando [ClienteChat](https://github.com/Antonella217/ClienteChat).

## 🛠️ Tecnologías

- Java
- Sockets TCP (ServerSocket)
- Hilos (Threads)

## 👤 Autora

Antonella — Taller de programacion

## foto

<img width="1313" height="507" alt="image" src="https://github.com/user-attachments/assets/4f910110-6c73-489e-9d5a-886599b5fd00" />

