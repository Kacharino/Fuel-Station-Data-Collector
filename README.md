# Fuel Station Data Collector ⚡

Verteiltes Backend-System zur automatischen Rechnungsgenerierung für 
Ladestationen von Elektroautos. Entwickelt als Prüfungsprojekt an der 
FH Technikum Wien.

---

## 🛠️ Tech Stack

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![RabbitMQ](https://img.shields.io/badge/RabbitMQ-FF6600?style=for-the-badge&logo=rabbitmq&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-316192?style=for-the-badge&logo=postgresql&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-2496ED?style=for-the-badge&logo=docker&logoColor=white)

---

## ✨ Was das System kann

- Rechnung für einen Kunden per REST-Aufruf generieren
- Ladedaten asynchron über mehrere Services sammeln und verarbeiten
- Fertige Rechnung als PDF speichern und abrufbar machen

**API Endpunkte:**
- `POST /invoices/<customer-id>` → startet den Rechnungsprozess
- `GET /invoices/<customer-id>` → gibt die fertige Rechnung zurück (oder 404)

---

## ⚙️ Architektur

Das System besteht aus 4 Services die über RabbitMQ kommunizieren:

| Service | Aufgabe |
|--------|---------|
| **API Service** | Nimmt REST-Anfragen entgegen, startet den Prozess |
| **Dispatcher Service** | Koordiniert den Datensammel-Job, kommuniziert mit Customer DB |
| **Station Data Collector** | Sammelt Ladedaten aus der Station DB |
| **Invoice Service** | Erstellt die PDF-Rechnung und speichert sie |

Jeder Service hat seine eigene Datenbank (Customer DB, Station DB) – 
alles läuft via Docker Compose.

---

## 💡 Was ich gelernt habe

- **RabbitMQ** – asynchrone Kommunikation zwischen Services, Message Queues in der Praxis
- **Microservice-Architektur** – wie man ein System sinnvoll in eigenständige Services aufteilt, 
  jeder mit seiner eigenen Datenbank
- **PostgreSQL mit Spring Boot** – mehrere Datenbanken gleichzeitig konfigurieren und verbinden
- **Docker Compose** – komplexe Multi-Service Umgebungen deployen und orchestrieren

---

## 🔧 Was man verbessern könnte

- Ein Frontend hinzufügen – aktuell läuft alles über Postman/REST-Client. 
  Eine einfache UI mit Buttons würde das System für Endnutzer zugänglich machen, 
  ohne JSON manuell eingeben zu müssen

---

## 🚀 How to Run

**Voraussetzungen:** Docker & Docker Compose installiert

```bash
# Repository klonen
git clone https://github.com/Kacharino/Fuel-Station-Data-Collector.git
cd Fuel-Station-Data-Collector

# Alle Services starten
docker-compose up

# Rechnung generieren (z.B. mit Postman oder curl)
POST http://localhost:8080/invoices/<customer-id>

# Rechnung abrufen
GET http://localhost:8080/invoices/<customer-id>
```
