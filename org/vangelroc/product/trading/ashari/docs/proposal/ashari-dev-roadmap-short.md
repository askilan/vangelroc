# ASHARI — DEVELOPMENT ROADMAP

## 1. Project Metadata

| Property                 | Description                                               |
| ------------------------ | --------------------------------------------------------- |
| Product                  | Ashari                                                    |
| Organization             | Vangelroc                                                 |
| Author                   | @askilan                                                  |
| Category                 | Financial Technology / Cryptocurrency Trading             |
| Blockchain Ecosystem     | Solana                                                    |
| Project Type             | Multi-Platform Desktop Application                        |
| Architecture             | Independent Desktop Client and Platform Server            |
| Primary Technologies     | Java, JavaFX, Spring Framework, Maven, Netty, Jetty, Sava |
| Target Platforms         | Windows, macOS, Linux, and future supported platforms     |
| Development Duration     | 15 Months                                                 |
| Development Start        | Month 4                                                   |
| Final Deadline           | End of Month 18                                           |
| Total Development Budget | **$285,000 USD**                                          |
| Development Objective    | Production-Grade Release                                  |
| Funding Status           | Proposed                                                  |
| Document Status          | PROPOSED                                                  |
| Version                  | 1.0                                                       |

---

## 2. Project Overview

Ashari is a multi-platform cryptocurrency trading desktop application developed under Vangelroc.

The application is designed to provide users with access to the Solana blockchain, wallet connectivity, cryptocurrency market information, trading and swap execution, portfolio management, and transaction tracking.

Ashari consists of two independent but interconnected components:

1. **Ashari Client** — The user-facing desktop application.
2. **Ashari Server** — The independent backend platform responsible for APIs, application services, data management, security, and external integrations.

The application targets Windows, macOS, and Linux, with platform-specific builds and distribution.

The primary objective is to deliver a functional, tested, documented, maintainable, and production-grade application within the proposed 15-month development period.

---

## 3. Development Budget

| Development Tier                |      Duration |       Budget |
| ------------------------------- | ------------: | -----------: |
| Tier 1 — Foundation             |      3 Months |      $60,000 |
| Tier 2 — Core Platform          |      4 Months |      $75,000 |
| Tier 3 — Product Capabilities   |      5 Months |      $85,000 |
| Tier 4 — Production Engineering |      5 Months |      $65,000 |
| **Total**                       | **15 Months** | **$285,000** |

The budget covers the development of the Ashari desktop client, independent server, blockchain integrations, application features, security, testing, and production distribution.

---

## 4. Development Schedule

| Stage                           | Development Period | Deadline        |
| ------------------------------- | ------------------ | --------------- |
| Tier 1 — Foundation             | Months 4–6         | End of Month 6  |
| Tier 2 — Core Platform          | Months 7–10        | End of Month 10 |
| Tier 3 — Product Capabilities   | Months 10–14       | End of Month 14 |
| Tier 4 — Production Engineering | Months 14–18       | End of Month 18 |

**Final deadline:** End of Month 18.

Some milestones will be developed concurrently where technical dependencies allow.

---

# 5. Ashari Development Milestones

## TIER 1 — FOUNDATION

\<badge color="info">Months 4–6\</badge>

\<row justify="between" align="center">   \*\*Tier Budget\*\*   \<title size="xl" color="success" tabularNums>$60,000\</title> \</row>

**Objective:** Establish Ashari's product requirements, architecture, desktop application, independent server, and shared engineering infrastructure.

| Milestone ID  | Milestone                                         |      Budget |
| ------------- | ------------------------------------------------- | ----------: |
| ashari-t1-001 | Product Requirements and Engineering Architecture |     $12,000 |
| ashari-t1-002 | Multi-Platform Desktop Foundation                 |     $18,000 |
| ashari-t1-003 | Server Foundation and API Architecture            |     $15,000 |
| ashari-t1-004 | Shared Infrastructure and Development Automation  |     $15,000 |
| **Total**     |                                                   | **$60,000** |

### Milestone Deliverables

- Product Requirements Document.
- Software Architecture Document.
- Client and Server Architecture.
- JavaFX Desktop Application Foundation.
- Spring Integration.
- Application Lifecycle Management.
- Server Bootstrap and API Gateway.
- Client/Server Communication.
- Shared Engineering Components.
- Maven Build Infrastructure.
- CI Foundation.
- Development Configuration.
- Initial Technical Documentation.

**Tier 1 Completion:** End of Month 6.

---

## TIER 2 — CORE PLATFORM

\<badge color="info">Months 7–10\</badge>

\<row justify="between" align="center">   \*\*Tier Budget\*\*   \<title size="xl" color="success" tabularNums>$75,000\</title> \</row>

**Objective:** Implement the essential backend, database, security, wallet, and Solana blockchain infrastructure.

| Milestone ID  | Milestone                                  |      Budget |
| ------------- | ------------------------------------------ | ----------: |
| ashari-t2-001 | Server Platform and Data Infrastructure    |     $20,000 |
| ashari-t2-002 | Solana Integration and RPC Infrastructure  |     $20,000 |
| ashari-t2-003 | Wallet Connectivity and Account Management |     $15,000 |
| ashari-t2-004 | Blockchain Transaction Infrastructure      |     $20,000 |
| **Total**     |                                            | **$75,000** |

### Milestone Deliverables

- Server Application Services.
- Database Architecture and Migrations.
- Persistence Components.
- User Infrastructure Foundation.
- Solana Integration Architecture.
- Solana RPC Client.
- RPC Transport and Method Implementations.
- Account and Balance Retrieval.
- Wallet Connectivity.
- Wallet Account Management.
- Transaction Construction.
- Transaction Submission.
- Transaction Confirmation.
- Transaction Status Management.
- Solana Devnet Integration Tests.

**Security Requirement:** Ashari must not collect users' seed phrases or private keys through ordinary wallet connectivity. Transaction authorization must remain under the user's control.

**Tier 2 Completion:** End of Month 10.

---

## TIER 3 — PRODUCT CAPABILITIES

\<badge color="info">Months 10–14\</badge>

\<row justify="between" align="center">   \*\*Tier Budget\*\*   \<title size="xl" color="success" tabularNums>$85,000\</title> \</row>

**Objective:** Implement Ashari's primary trading, financial, market information, and desktop application capabilities.

| Milestone ID  | Milestone                              |      Budget |
| ------------- | -------------------------------------- | ----------: |
| ashari-t3-001 | Market Data and Token Discovery        |     $18,000 |
| ashari-t3-002 | Trading and Swap Execution Engine      |     $30,000 |
| ashari-t3-003 | Portfolio and Asset Management         |     $12,000 |
| ashari-t3-004 | Complete Desktop Application Interface |     $25,000 |
| **Total**     |                                        | **$85,000** |

### Milestone Deliverables

- Market Data Architecture.
- Token Discovery.
- Token Metadata and Search.
- Price and Trading Pair Information.
- Market Data Integrations.
- Trading Engine Architecture.
- Swap Quote Retrieval.
- Route Evaluation.
- Slippage and Price Impact Calculations.
- Transaction Fee Estimation.
- Swap Transaction Construction and Execution.
- Portfolio Management.
- Asset Holdings and Valuation.
- Transaction History.
- Ashari Design System.
- Desktop Dashboard.
- Wallet Interface.
- Portfolio Interface.
- Market Information Interface.
- Trading and Swap Interface.
- Application Settings and Notifications.

**Tier 3 Completion:** End of Month 14.

---

## TIER 4 — PRODUCTION ENGINEERING

\<badge color="info">Months 14–18\</badge>

\<row justify="between" align="center">   \*\*Tier Budget\*\*   \<title size="xl" color="success" tabularNums>$65,000\</title> \</row>

**Objective:** Harden Ashari, validate its functionality, establish multi-platform distribution, and prepare the application for production release.

| Milestone ID  | Milestone                                   |      Budget |
| ------------- | ------------------------------------------- | ----------: |
| ashari-t4-001 | Authentication and Application Security     |     $15,000 |
| ashari-t4-002 | Quality Assurance and Automated Testing     |     $15,000 |
| ashari-t4-003 | Performance, Reliability, and Observability |     $12,000 |
| ashari-t4-004 | Multi-Platform Packaging and Distribution   |     $13,000 |
| ashari-t4-005 | Production Readiness and Initial Release    |     $10,000 |
| **Total**     |                                             | **$65,000** |

### Milestone Deliverables

- Authentication and Authorization.
- Session Management.
- Secure Configuration.
- Application Security Architecture.
- Threat Model and Security Review.
- Unit and Integration Tests.
- Client/Server Testing.
- Trading Workflow Testing.
- Security and Regression Testing.
- Performance Benchmarking.
- Structured Logging and Monitoring.
- Reliability and Diagnostic Components.
- Windows Distribution Package.
- macOS Distribution Package.
- Linux Distribution Package.
- Production Build Configuration.
- Installation Documentation.
- Production Readiness Checklist.
- Technical Documentation.
- User Guide.
- Release Notes.
- Production Release Packages.

**Tier 4 Completion:** End of Month 18.

**Ashari Initial Production-Grade Release:** End of Month 18.

---

# 6. Complete Ashari Milestone Register

| Milestone ID  | Milestone                                         |       Budget |
| ------------- | ------------------------------------------------- | -----------: |
| ashari-t1-001 | Product Requirements and Engineering Architecture |      $12,000 |
| ashari-t1-002 | Multi-Platform Desktop Foundation                 |      $18,000 |
| ashari-t1-003 | Server Foundation and API Architecture            |      $15,000 |
| ashari-t1-004 | Shared Infrastructure and Development Automation  |      $15,000 |
| ashari-t2-001 | Server Platform and Data Infrastructure           |      $20,000 |
| ashari-t2-002 | Solana Integration and RPC Infrastructure         |      $20,000 |
| ashari-t2-003 | Wallet Connectivity and Account Management        |      $15,000 |
| ashari-t2-004 | Blockchain Transaction Infrastructure             |      $20,000 |
| ashari-t3-001 | Market Data and Token Discovery                   |      $18,000 |
| ashari-t3-002 | Trading and Swap Execution Engine                 |      $30,000 |
| ashari-t3-003 | Portfolio and Asset Management                    |      $12,000 |
| ashari-t3-004 | Complete Desktop Application Interface            |      $25,000 |
| ashari-t4-001 | Authentication and Application Security           |      $15,000 |
| ashari-t4-002 | Quality Assurance and Automated Testing           |      $15,000 |
| ashari-t4-003 | Performance, Reliability, and Observability       |      $12,000 |
| ashari-t4-004 | Multi-Platform Packaging and Distribution         |      $13,000 |
| ashari-t4-005 | Production Readiness and Initial Release          |      $10,000 |
| **Total**     | **17 Milestones**                                 | **$285,000** |

---

## 7. Multi-Platform Support

Ashari is designed as a multi-platform desktop application.

| Operating System | Target Architecture | Priority             |
| ---------------- | ------------------- | -------------------- |
| Windows          | x64                 | Primary              |
| macOS            | Apple Silicon ARM64 | Primary              |
| macOS            | Intel x64           | Secondary            |
| Linux            | x64                 | Primary              |
| Linux            | ARM64               | Future Compatibility |

Each supported operating system requires independent build verification, packaging, installation testing, and compatibility validation.

The initial development prioritizes 64-bit environments. Additional architectures may be evaluated separately.

---

## 8. Production-Grade Requirements

Before the initial production release, Ashari must demonstrate:

1. **Architecture:** Maintainable client/server separation and documented module boundaries.
2. **Blockchain:** Reliable Solana RPC communication and transaction lifecycle management.
3. **Wallet:** Secure wallet connectivity and user-controlled transaction authorization.
4. **Trading:** Validated swap quotes, execution, fees, slippage, and transaction verification.
5. **Portfolio:** Asset balances, portfolio valuation, and transaction history.
6. **Security:** Authentication, authorization, secure configuration, and protection of sensitive information.
7. **Quality Assurance:** Unit, integration, security, regression, and platform compatibility testing.
8. **Reliability:** Performance measurement, diagnostics, logging, and failure handling.
9. **Distribution:** Verified Windows, macOS, and Linux installation packages.
10. **Documentation:** Technical documentation, user guides, deployment procedures, and release notes.

Production-grade status must be established through actual implementation and verification evidence.

---

## 9. Future Development

The initial four tiers establish Ashari's first production-grade release.

Future development may introduce additional engineering tiers:

- **Tier 5:** Advanced Trading Infrastructure.
- **Tier 6:** Advanced Platform Infrastructure.
- **Tier 7:** Advanced Security and Reliability.
- **Tier 8:** Extended Multi-Platform Support.
- **Tier 9:** Ecosystem and Integration Expansion.

Future tiers require independently approved milestones, budgets, deadlines, deliverables, and acceptance criteria.

They are not included in the initial $285,000 development allocation.

---

## 10. Final Project Commitment

| Property                 | Commitment                                     |
| ------------------------ | ---------------------------------------------- |
| Organization             | Vangelroc                                      |
| Product                  | Ashari                                         |
| Product Category         | Financial Technology / Cryptocurrency Trading  |
| Blockchain               | Solana                                         |
| Architecture             | Independent Desktop Client and Platform Server |
| Total Development Budget | **$285,000 USD**                               |
| Development Duration     | **15 Months**                                  |
| Development Start        | Month 4                                        |
| Final Deadline           | End of Month 18                                |
| Total Tiers              | 4                                              |
| Total Milestones         | 17                                             |
| Target Platforms         | Windows, macOS, Linux                          |
| Primary Objective        | Production-Grade Release                       |
| Future Development       | Separate T5+ milestones                        |

**Ashari's initial development objective is to deliver a production-grade, multi-platform Solana trading application with an independent backend platform within the proposed development schedule and budget.**

---

**Document:** Ashari Development Roadmap
**Organization:** Vangelroc
**Version:** 1.0
**Status:** PROPOSED
**Last Updated:** 2026-12-11
