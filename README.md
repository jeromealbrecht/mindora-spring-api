# Mindora - Mind Mapping API

A REST API for creating and managing mind maps with nodes and hierarchical relationships.

Une API REST pour créer et gérer des cartes mentales avec des nœuds et des relations hiérarchiques.

---

## Tech Stack

- Java 21
- Spring Boot 3.5.7
- PostgreSQL (NeonTech)
- Maven
- Lombok
- Swagger/OpenAPI

---

## Architecture

```
Models (Entities)
├── User: Application users
├── MindMap: Mind map containers
└── Node: Individual nodes in mind maps

Repositories (Data Access)
├── UserRepository
├── MindMapRepository
└── NodeRepository

Services (Business Logic)
├── UserService
├── MindMapService
└── NodeService

Controllers (REST API)
├── UserController
├── MindMapController
└── NodeController
```

---

## Setup

1. Clone the repository
2. Copy `application.properties.example` to `application.properties`:
   ```bash
   cp src/main/resources/application.properties.example src/main/resources/application.properties
   ```
3. Edit `application.properties` with your database credentials:
   ```properties
   spring.datasource.url=jdbc:postgresql://your-host:5432/your-database
   spring.datasource.username=your-username
   spring.datasource.password=your-password
   ```

---

## Run the Application

```bash
# With Maven wrapper
./mvnw spring-boot:run

# Or on Windows
.\mvnw.cmd spring-boot:run
```

Application runs on `http://localhost:8080`

---

## API Endpoints

### Users - `/api/users`

- `POST /api/users` - Create a user
- `GET /api/users` - Get all users
- `GET /api/users/{id}` - Get user by ID
- `GET /api/users/username/{username}` - Get user by username
- `PUT /api/users/{id}` - Update a user
- `DELETE /api/users/{id}` - Delete a user

### MindMaps - `/api/mindmaps`

- `POST /api/mindmaps` - Create a mind map (auto-creates root node)
- `GET /api/mindmaps/{id}` - Get mind map by ID
- `GET /api/mindmaps/user/{userId}` - Get all mind maps for a user
- `PUT /api/mindmaps/{id}` - Update a mind map
- `DELETE /api/mindmaps/{id}` - Delete a mind map (deletes all nodes)

### Nodes - `/api/nodes`

- `POST /api/nodes` - Create a node
- `GET /api/nodes/{id}` - Get node by ID
- `GET /api/nodes/mindmap/{mindMapId}` - Get all nodes for a mind map
- `GET /api/nodes/parent/{parentId}` - Get child nodes
- `PUT /api/nodes/{id}` - Update a node
- `DELETE /api/nodes/{id}` - Delete a node

---

## API Documentation

Swagger UI available at: `http://localhost:8080/swagger-ui/index.html`

You can test all endpoints directly from the Swagger interface.

---

## Data Models

### User

```json
{
  "id": 1,
  "username": "john_doe",
  "email": "john@example.com",
  "password": "encrypted",
  "activity": "developer",
  "createdAt": "2025-01-01T12:00:00"
}
```

### MindMap

```json
{
  "id": 1,
  "title": "My Project",
  "userId": 1,
  "rootNodeId": 1,
  "description": "Project description",
  "createdAt": "2025-01-01T12:00:00",
  "updatedAt": "2025-01-01T12:00:00"
}
```

### Node

```json
{
  "id": 1,
  "content": "Main Idea",
  "mindMapId": 1,
  "parentId": null,
  "x": 0.0,
  "y": 0.0,
  "color": "#FF5733",
  "size": 20,
  "style": "rounded"
}
```

---

## Usage Example

1. Create a user:

```bash
POST /api/users
{
  "username": "alice",
  "email": "alice@mindora.com",
  "password": "password123",
  "activity": "student"
}
```

2. Create a mind map (root node created automatically):

```bash
POST /api/mindmaps
{
  "userId": 1,
  "title": "My Ideas",
  "description": "Brainstorming session"
}
```

3. Add nodes to the mind map:

```bash
POST /api/nodes
{
  "content": "Branch 1",
  "mindMapId": 1,
  "parentId": 1,
  "x": 100.0,
  "y": 200.0
}
```

---

## Relationships

- One User can have multiple MindMaps
- One MindMap contains multiple Nodes
- Nodes can have parent-child relationships (hierarchical tree)

Relations:

- Un User peut avoir plusieurs MindMaps
- Une MindMap contient plusieurs Nodes
- Les Nodes peuvent avoir des relations parent-enfant (arbre hiérarchique)

---

## Development

```bash
# Build without tests
./mvnw clean package -DskipTests

# Run tests
./mvnw test

# Clean build
./mvnw clean install
```

---

## Notes

- Root nodes are automatically created when creating a MindMap
- Deleting a MindMap deletes all associated Nodes
- Passwords should be encrypted in production (add Spring Security)
- CORS is enabled for all origins (configure for production)

Les nœuds racines sont créés automatiquement lors de la création d'une MindMap
La suppression d'une MindMap supprime tous les Nodes associés
Les mots de passe doivent être chiffrés en production (ajouter Spring Security)
CORS est activé pour toutes les origines (à configurer pour la production)

---

## License

This project is for educational purposes.
