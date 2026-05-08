# Ticket Manager Backend

Este proyecto es el backend de un sistema de gestión de tickets de reclamos, desarrollado en Java con Spring Boot. Permite a usuarios (agentes) gestionar reclamos y a clientes (reclamantes) realizar y dar seguimiento a sus reclamos sin necesidad de registrarse.

## Descripción General
- **Reclamante**: Puede crear un reclamo (ticket) llenando un formulario. Al enviarlo, recibe un número de ticket y un PIN, que le permiten acceder a una plataforma de seguimiento y comunicarse con el agente asignado mediante un chat asíncrono.
- **Agente**: Usuario registrado que accede a una plataforma de gestión, donde puede ver, responder y resolver tickets, así como comunicarse con los reclamantes.

## Principales Entidades
- **Ticket**: Representa el reclamo. Incluye datos del cliente, descripción, prioridad, estado, categoría, agente asignado y fecha de creación.
- **User**: Representa a los agentes del sistema.
- **Category**: Categoría del reclamo.
- **TicketInteraction**: Mensajes del chat entre agente y reclamante. Si el mensaje tiene authorId, es del agente; si es null, es del reclamante.

## Endpoints Principales

### Tickets
- `POST /api/tickets` — Crea un nuevo ticket (reclamo) público. Devuelve el número de ticket y el PIN en texto plano.
- `POST /api/tickets/access` — Permite al reclamante consultar su ticket usando número de ticket y PIN.
- `GET /api/tickets` — Lista todos los tickets (solo para agentes).

### TicketInteraction (Chat)
- `GET /api/tickets/{ticketId}/interactions` — Obtiene todas las interacciones (mensajes) de un ticket.
- `POST /api/tickets/{ticketId}/interactions/public?pin=...` — El reclamante agrega un mensaje al chat (requiere ticketId y pin).
- `POST /api/tickets/{ticketId}/interactions/agent?authorId=...` — El agente agrega un mensaje al chat (requiere ticketId y authorId).

### Usuarios (Agentes)
- `POST /api/users/register` — Registra un nuevo agente.

### Categorías
- `GET /api/categories` — Lista todas las categorías de reclamos.

## DTOs (Data Transfer Objects)
- **TicketRequestDTO**: Datos requeridos para crear un ticket.
- **TicketResponseDTO**: Respuesta con los datos del ticket (sin exponer el pin).
- **TicketAccessDTO**: Usado para consultar un ticket con id y pin.
- **CategoryDTO**: Datos de una categoría.
- **UserRegisterRequestDTO**: Datos para registrar un agente.
- **UserResponseDTO**: Datos de respuesta al registrar un agente.
- **InteractionRequestDTO**: Datos para enviar un mensaje en el chat.
- **InteractionResponseDTO**: Respuesta de un mensaje en el chat.

## Seguridad
- Los agentes se autentican mediante registro y login.
- El reclamante accede a su ticket y chat usando el número de ticket y el pin, sin registro.
- El pin se almacena en la base de datos de forma hasheada.

## Lógica de negocio destacada
- El reclamante nunca se registra: accede solo con ticketId y pin.
- El chat es asíncrono y distingue mensajes de agente y reclamante según el authorId.
- El pin solo se muestra una vez al crear el ticket.

## Estructura del proyecto
- `controller/`: Controladores REST.
- `service/`: Lógica de negocio.
- `repository/`: Acceso a datos (Spring Data JPA).
- `model/entity/`: Entidades JPA.
- `model/dto/`: DTOs para entrada/salida de datos.
- `mapper/`: Conversión entre entidades y DTOs.

---

Para más detalles, revisa los controladores y servicios en el código fuente.

