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