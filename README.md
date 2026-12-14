# PulseXMPP — Real-Time Android Instant Messaging Client

A native Android real-time messaging application engineered on the **Extensible Messaging and Presence Protocol (XMPP)**. Built from the ground up to demonstrate stateful TCP socket communication, asynchronous concurrency, and event-driven mobile architecture.

> *Originally developed as a graduate software engineering project at **Santa Clara University**, refactored and maintained as a portfolio showcase for real-time mobile and distributed systems development.*

---

## Key Features

- **In-Band Account Registration (`XEP-0077`):** Dynamic user provisioning directly against the XMPP server using phone-number-based Jabber IDs (`JID`).
- **Stateful Authentication & Session Lifecycle:** Persistent TCP connection management (`Port 5222`) with clean connect, authenticate, and teardown hooks tied to Android `Activity` lifecycles.
- **Contact Roster Management:** Server-synchronized contact discovery and subscription management via XMPP `Roster` stanzas.
- **Low-Latency Bidirectional Chat:** Real-time, push-based message delivery and reception without HTTP polling overhead.
- **Virtualized Message Feed:** Smooth, memory-efficient conversation rendering powered by `RecyclerView` and custom `ViewHolder` recycling.

---

## Computer Science & Architectural Highlights

This project applies core systems and software engineering principles to mobile development:

| Concept | Implementation in PulseXMPP |
| :--- | :--- |
| **Network Protocols & Distributed Systems** | Implements client-side **XMPP (RFC 6120 / 6121)** over persistent TCP sockets using the Smack stack, handling `BareJid`/`EntityBareJid` resolution, XML stanza routing, and containerized server communication. |
| **Concurrency & Thread Safety** | Isolates blocking socket I/O onto background worker threads (`Thread` / `AsyncTask`) while safely marshaling incoming network callbacks onto the Android Main Thread via `runOnUiThread()`. |
| **Event-Driven & Observer Patterns** | Leverages push-based `IncomingChatMessageListener` event hooks for real-time packet arrival and `RecyclerView.AdapterDataObserver` to decouple data state mutations from UI rendering. |
| **Object-Oriented & Component Design** | Separates domain models (`User`, `MessagesData`), UI controllers (`AppCompatActivity`), and list virtualization (`Adapter` / `ViewHolder`), passing serialized state cleanly across `Intent` boundaries. |

---

## System Architecture

```text
┌─────────────────────────────┐         TCP / Port 5222          ┌─────────────────────────────┐
│      Android Client         │ ◄──────────────────────────────► │   XMPP Server (Container)   │
│  (Java / Smack XMPP SDK)    │      XML Stanzas & Presence      │  (Openfire / ejabberd)      │
└──────────────┬──────────────┘                                  └─────────────────────────────┘
               │
       ┌───────┴───────┐
       ▼               ▼
┌─────────────┐ ┌─────────────┐
│ UI Thread   │ │ Worker      │
│ (Activities │ │ Threads     │
│ & Adapter)  │ │ (Socket I/O)│
└─────────────┘ └─────────────┘

```

## Project Structure
```text
app/src/main/
├── java/
│   ├── Classes/
│   │   ├── Adapter.java               # RecyclerView Adapter & ViewHolder pattern
│   │   ├── MessagesData.java          # Immutable message payload model
│   │   └── User.java                  # Serializable user & contact domain entity
│   └── com/example/mychatapp/
│       ├── LoginActivity.java         # XMPP connection initialization & authentication
│       ├── RegisterActivity.java      # In-band XMPP account creation
│       ├── SelecttContactActivity.java# Session routing & chat initiation
│       ├── AddContactsActivity.java   # XMPP Roster entry & subscription creation
│       └── ChatActivity.java          # Full-duplex chat session & listener management
└── res/
├── layout/                        # XML view hierarchies & item templates
└── values/                        # String resources, themes & server configuration
```
## Tech Stack

* Language: Java 8

* Platform: Android SDK (Min SDK 31 / Target SDK 32)

* Messaging Protocol & SDK: XMPP via Ignite Realtime Smack 4.2.0 (smack-tcp, smack-android, smack-experimental)

* UI & Architecture Components: AndroidX AppCompat, Material Components, ConstraintLayout, RecyclerView, ViewBinding

* Backend Infrastructure: Docker-hosted XMPP server (Openfire / ejabberd)


## Getting Started
### Prerequisites
* Android Studio (Arctic Fox or newer) with JDK 8+.

* A running XMPP Server (e.g., Openfire or ejabberd via Docker) accessible on port 5222 with In-Band Registration enabled.

### Configuration & Build

1. Clone the repository:

```code
git clone [https://github.com/](https://github.com/)<your-username>/pulse-xmpp-android.git`
cd pulse-xmpp-android`
```

2. Configure the XMPP Server IP:

Open `app/src/main/res/values/strings.xml` and update `ipAddress` to point to your XMPP server host (use `10.0.2.2` when running on the Android Emulator against `localhost`):

```code
<string name="ipAddress">10.0.2.2</string>`
```
3. Build and Run:

* Open the project in Android Studio and allow Gradle to sync dependencies.

* Run the app configuration on an Android emulator or physical device (API 31+).

## Screenshots
![image alt](https://github.com/drashtymajmudar/ecovend-sim/blob/e6eff4956723a8eeccfcb286385fd3905411655d/assets/Screenshot%202026-12-07%20185008.png)

## Demo
[![PulseXMPP Demo video](https://img.youtube.com/vi/SBzlvKCKOv0/0.jpg)](https://www.youtube.com/watch?v=SBzlvKCKOv0)

## Roadmap & Future Enhancements
* [ ] Transport Layer Security: Enable TLS certificate validation and SASL SCRAM-SHA-1 authentication for production deployments.
* [ ] Modern Concurrency: Migrate legacy AsyncTask workers to ExecutorService / Kotlin Coroutines with LiveData / StateFlow.
* [ ] Local Persistence: Integrate Room (SQLite) for offline message caching and chat history retrieval.
* [ ] End-to-End Encryption: Enable Smack's OMEMO module (smack-omemo) for multi-device E2EE messaging.

## License
This project is available for portfolio review and educational reference. Contact the author for commercial inquiries or custom mobile/real-time systems development.