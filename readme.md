## 🚀 Features

- **Session Management**: Create, update, delete, and retrieve chat sessions
- **Message Storage**: Store chat messages with sender information and retrieved context
- **Favorites**: Mark/unmark sessions as favorites
- **Search**: Search sessions by title
- **Pagination**: Paginated APIs for better performance
- **Security**: API key authentication and rate limiting using Redis Bucket based algo used.
- **Documentation**: Swagger/OpenAPI documentation
- **Health Checks**: Comprehensive health monitoring
- **Database Management**: Dockerized MySQL with Adminer
- **Redis Cache**: Redis for rate limiting and caching
- **CORS Support**: CORS settings

## Scope for Improvements 
- Configurable CORS settings
- User Plans (Additional feature - refinement can be done.)
- Implement Full API Key and API Secret Authentication (Database Driven) 
- Add Claims in JWT and add RBAC 
- Docker env file
- Soft Delete for Session Deletion
- Implement Encryption and Descryption for PCI Data
- Centralised Logging (Splunk / ELK)
- Performace Monitoring Dashboard (Grafana + Prom Stack)
- Unit Testing Coverage 
- Complete CD Implementation (Ci Is Done CD is Pending)
- Code Cleanup
- Staic Code Analysis tool integration in CICD (Veracode / PMD)
- Cloud Configs for Deployment

## 📋 Prerequisites

- Java 17 
- Docker and Docker Compose
- Redis Open Source 
- MySQL
- Maven 3.6+ (for local development)

## 🏗️ Architecture

- **Framework**: Spring Boot 3.2.0
- **Database**: MySQL 8.0
- **Cache**: Redis 7
- **Authentication**: API Key based
- **Documentation**: Swagger/OpenAPI 3
- **Containerization**: Docker & Docker Compose

1. Clone the repository:
```bash
git clone https://github.com/Gaurav9969351313/chat-sessions-svc.git
cd chat-sessions-svc
```

2. Copy environment file and configure: (Skip This Step for now)
```bash
cp .env.example .env
# Edit .env file with your configuration
```

3. Start all services:
```bash
docker-compose up -d
```

4. Verify services are running:
```bash
docker-compose ps
```

The application will be available at if docker is a profile:
- **API**: http://localhost:8081
- **Swagger UI**: http://localhost:8081/swagger-ui/index.html
- **Adminer (MySQL Workbench Alternative UI)**: http://localhost:8082
- **Redis Commander**: http://localhost:8083

## Test Queries: 
```sql
create database chatSessionsDB;
use  chatSessionsDB;
show tables;

select * from tbl_plans;
select * from tbl_users;
select * from tbl_chat_sessions;
select * from tbl_chat_messages;

select upm.plan_id, p.name, p.limit_per_hour, u.id, u.user_id 
from tbl_user_plan_mappings as upm, tbl_users as u, tbl_plans as p
where u.id = upm.user_id and upm.plan_id = p.id;
```