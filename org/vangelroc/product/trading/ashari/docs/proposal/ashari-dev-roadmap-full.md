# VANGELROC — 18-MONTH DEVELOPMENT ROADMAP
## Corporate Website and Ashari Multi-Platform Trading Application

> **Organization:** Vangelroc  
> **Author:** @askilan  
> **Primary Product:** Ashari  
> **Product Category:** Financial Technology / Cryptocurrency Trading  
> **Blockchain Ecosystem:** Solana  
> **Project Type:** Multi-Platform Desktop Application and Corporate Website  
> **Primary Architecture:** Modular Client, Server, and Platform Architecture  
> **Primary Technologies:** Java, JavaFX, Spring Framework, Maven, PostgreSQL, jOOQ, Netty, Jetty, HTTP, WebSocket, Sava  
> **Corporate Website:** Vangelroc Corporate Website  
> **Target Desktop Platforms:** Windows, macOS, Linux  
> **Development Duration:** 18 Months  
> **Corporate Website Development:** 3 Months  
> **Ashari Development:** 15 Months  
> **Total Proposed Budget:** $350,000 USD  
> **Primary Development Objective:** Initial Production-Grade Release  
> **Funding Status:** Proposed / Awaiting Funding Decision  
> **Document Status:** PROPOSED  
> **Version:** 3.0  
> **Last Updated:** 2026-12-11  
> **Maintained By:** Vangelroc Engineering

---

# 1. Executive Summary

Vangelroc proposes an 18-month development program with a total funding allocation of **$350,000 USD**.

The program consists of two primary development initiatives:

1. Establishing the official Vangelroc corporate website.
2. Developing Ashari into a production-grade, multi-platform Solana trading application.

Ashari will be developed using a modular architecture consisting of three primary architectural components:

- **Ashari Client:** Multi-platform desktop applications and user-facing functionality.
- **Ashari Server:** Independent backend application, APIs, and product-specific business services.
- **Ashari Platform:** Shared technical capabilities, reusable infrastructure, and platform services.

The corporate website will establish Vangelroc's public presence, introduce its products, and provide an official location for company information and future initiatives.

The Ashari development program will establish the technical foundations, implement the trading application, integrate Solana infrastructure, and prepare the product for production deployment.

## 1.1 Program Allocation

| Development Initiative | Duration | Budget |
|---|---:|---:|
| Vangelroc Corporate Website | 3 Months | $35,000 |
| Ashari Development | 15 Months | $285,000 |
| Contingency Reserve | Throughout 18 Months | $30,000 |
| **Total** | **18 Months** | **$350,000** |

## 1.2 Primary Objectives

The program aims to deliver:

- An officially deployed Vangelroc corporate website.
- An established Ashari product architecture.
- An executable multi-platform desktop application.
- An independent Ashari backend platform.
- Reusable platform infrastructure.
- Solana RPC and blockchain integration.
- Wallet connectivity and transaction management.
- Cryptocurrency market information and token discovery.
- Trading and swap execution capabilities.
- Portfolio and asset management.
- Application security and authentication.
- Automated testing and quality assurance.
- Production deployment and distribution.
- Technical and operational documentation.

The initial development commitment ends with a production-grade Ashari release, not the maximum possible maturity of every component listed in the long-term architecture.

---

# 2. Overall Development Architecture

## 2.1 Primary Architectural Structure

Ashari follows a three-component architecture.

```text
                         VANGELROC
                             |
                             |
                    ASHARI PRODUCT
                             |
               +-------------+-------------+
               |             |             |
               v             v             v
         ASHARI CLIENT  ASHARI SERVER  ASHARI PLATFORM
               |             |             |
               |             |             |
         Desktop UI      Backend API    Shared Services
         Application     Business       Infrastructure
         Wallet UI       Services       Security
         Trading UI      Domain         Networking
         Portfolio UI    Integration    Persistence
               |             |             |
               +-------------+-------------+
                             |
                       External Systems
                             |
                 +-----------+-----------+
                 |           |           |
                 v           v           v
              Solana      Market       External
               RPC         Data        Providers
```

This architecture establishes independent development boundaries while allowing the components to communicate through defined contracts.

## 2.2 Architectural Responsibilities

| Component | Primary Responsibility |
|---|---|
| Ashari Client | Desktop application, user experience, and client-side functionality. |
| Ashari Server | Backend execution, business logic, APIs, and product services. |
| Ashari Platform | Reusable technical infrastructure and shared platform capabilities. |

The three components represent the primary architectural ownership boundaries.

Individual modules, packages, and libraries are implementation details within these boundaries.

## 2.3 Architectural Principles

The architecture must follow these principles:

1. Separation of concerns.
2. Modular development.
3. Independent component responsibilities.
4. Explicit dependency boundaries.
5. Reusable platform capabilities.
6. Independent client and server development.
7. Platform-independent business logic where practical.
8. Extensible external integrations.
9. Independently testable components.
10. Maintainable dependency management.
11. Controlled application lifecycle management.
12. Long-term architectural extensibility.

---

# 3. Vangelroc Corporate Website

**Duration:** Months 1–3  
**Budget:** $35,000 USD  
**Deadline:** End of Month 3

The corporate website is an independent and mandatory deliverable within the initial development program.

It is not part of the Ashari desktop client, server, or platform.

Its purpose is to establish Vangelroc's public identity and provide an official presentation of its company, products, and development initiatives.

## 3.1 Website Requirements

The website should provide:

- Corporate landing page.
- Company overview.
- Company identity and introduction.
- Product and platform presentations.
- Ashari product presentation.
- Additional startup and product pages.
- Company contact information.
- Documentation pages where applicable.
- Announcements and updates where applicable.
- Responsive desktop and mobile layouts.
- Basic search engine optimization.
- Website security.
- Production hosting.
- Website monitoring.
- Maintainable deployment infrastructure.

## 3.2 Website Milestones

### vngroc-web-001 — Corporate Identity and Website Architecture

**Schedule:** Month 1  
**Budget:** $8,000

**Objective:** Establish the website's identity, structure, requirements, and visual direction.

**Scope:**

- Define corporate website requirements.
- Establish company introduction and overview.
- Define product presentation structure.
- Establish Ashari product presentation requirements.
- Define navigation and page hierarchy.
- Establish visual identity.
- Define responsive design requirements.
- Establish hosting and deployment requirements.
- Define website security requirements.

**Deliverables:**

- Website Requirements Document.
- Website Architecture.
- Website Sitemap.
- Corporate Design Specification.
- Product Presentation Specification.
- Website Deployment Plan.

### vngroc-web-002 — Corporate Website Development

**Schedule:** Months 1–2  
**Budget:** $17,000

**Objective:** Implement the official Vangelroc corporate website.

**Scope:**

- Develop corporate landing page.
- Develop company information pages.
- Develop Ashari product page.
- Develop additional startup and product pages.
- Implement website navigation.
- Implement responsive layouts.
- Implement contact functionality.
- Establish content management where appropriate.
- Implement basic SEO.
- Implement website security controls.
- Establish privacy-conscious analytics where appropriate.
- Optimize website performance.

**Deliverables:**

- Vangelroc Corporate Website.
- Corporate Landing Page.
- Ashari Product Page.
- Additional Product Pages.
- Responsive Website Interface.
- Contact Functionality.
- Website Configuration.
- Website Documentation.

### vngroc-web-003 — Website Deployment and Public Release

**Schedule:** Month 3  
**Budget:** $10,000

**Objective:** Deploy and publish the official Vangelroc website.

**Scope:**

- Configure production hosting.
- Configure domain and DNS.
- Configure HTTPS.
- Establish production deployment.
- Establish backup procedures.
- Establish website monitoring.
- Verify all approved public pages.
- Establish maintenance procedures.
- Publish the official website.

**Deliverables:**

- Production Vangelroc Website.
- Production Deployment Configuration.
- Domain and DNS Configuration.
- HTTPS Configuration.
- Backup Procedures.
- Website Monitoring.
- Website Release Report.

**Website Acceptance Criteria:**

- Website is publicly accessible.
- All approved pages are operational.
- Responsive layouts are verified.
- Navigation and contact functionality work.
- Production security is configured.
- Website performance is validated.
- Deployment documentation is complete.

**Corporate website completion: End of Month 3.**

---

# 4. Ashari Product Architecture

**Development Duration:** Months 4–18  
**Development Budget:** $285,000 USD

Ashari will be developed through three primary architectural components and supporting engineering capabilities.

## 4.1 Product-Level Structure

```text
vngroc-ashari/
|
+-- pom.xml
|
+-- vngroc-ashari-client/
|
+-- vngroc-ashari-server/
|
+-- vngroc-ashari-platform/
|
+-- vngroc-ashari-testing/
|
+-- vngroc-ashari-development/
|
+-- vngroc-ashari-deployment/
```

The exact Maven structure may evolve as the architecture becomes more mature.

The high-level architectural responsibilities must remain consistent even when individual packages or modules change.

## 4.2 Ashari Client

**Maven Aggregator:** `vngroc-ashari-client`

The client contains the desktop application implementations for supported operating systems and processor architectures.

### Target Platform Structure

```text
vngroc-ashari-client/
|
+-- vngroc-ashari-client-windows/
|   +-- vngroc-ashari-windows-arm64/
|   +-- vngroc-ashari-windows-x64/
|
+-- vngroc-ashari-client-macos/
|   +-- vngroc-ashari-macos-arm64/
|   +-- vngroc-ashari-macos-x64/
|
+-- vngroc-ashari-client-linux/
    +-- vngroc-ashari-linux-arm64/
    +-- vngroc-ashari-linux-x64/
```

The actual supported combinations will depend on runtime and dependency compatibility verification.

### Client Responsibilities

The client is responsible for:

- Desktop application bootstrap.
- Application lifecycle.
- User interface.
- Application navigation.
- Authentication interfaces.
- Wallet interfaces.
- Trading interfaces.
- Market information interfaces.
- Portfolio interfaces.
- Client-side application services.
- Wallet provider integration.
- Backend communication.
- Local application configuration.
- Desktop diagnostics.
- Platform-specific packaging.
- Installation and distribution.

### Client Architectural Capabilities

The client architecture may contain:

| Architectural Area | Responsibility |
|---|---|
| Client Foundation | Application bootstrap, lifecycle, configuration, and runtime. |
| Client Application | Client-side workflows and application orchestration. |
| Client Domain | Client-specific domain abstractions. |
| Client Infrastructure | Client-side technical implementations. |
| Client UI | Desktop interface, layouts, components, navigation, and themes. |
| Client Wallet | Wallet connectivity and account interaction. |
| Client Integration | Server, Solana, and external provider communication. |
| Client Observability | Diagnostics, logging, and application monitoring. |
| Client Deployment | Packaging, installers, updates, and distribution. |

### User Interface Capabilities

The application interface should support:

- Main application shell.
- Navigation and layouts.
- Registration and login.
- Dashboard.
- User profile.
- Wallet management.
- Portfolio management.
- Market overview.
- Token discovery.
- Trading terminal.
- Swap execution.
- Trading history.
- Transaction history.
- Notifications.
- Application settings.

---

## 4.3 Ashari Server

**Maven Aggregator:** `vngroc-ashari-server`  
**Architecture Profile:** `vngroc-ashari-server-standard`

The server is an independent backend application responsible for application APIs, business execution, data management, and product-specific services.

### Server Architecture Structure

```text
vngroc-ashari-server/
|
+-- vngroc-ashari-server-standard/
    |
    +-- Server Foundation
    +-- Server Gateway
    +-- Server Security
    +-- Server User
    +-- Server Finance
    +-- Server Solana
    +-- Server Market
    +-- Server Trading
    +-- Server DEX
    +-- Server Portfolio
    +-- Server Risk
    +-- Server Notification
    +-- Server Analytics
    +-- Server Administration
    +-- Server Compliance
    +-- Server Billing
    +-- Server Reporting
    +-- Server Support
```

The names represent high-level component families rather than a requirement to create every family as an independent Maven module.

### Server Responsibilities

| Architectural Area | Responsibility |
|---|---|
| Server Foundation | Bootstrap, application lifecycle, runtime, configuration, and composition. |
| Server Gateway | REST APIs, WebSocket APIs, validation, error handling, and API versioning. |
| Server Security | Authentication, authorization, sessions, access control, and security auditing. |
| Server User | Registration, profiles, preferences, credentials, and account management. |
| Server Finance | Financial accounts, assets, balances, transactions, and financial records. |
| Server Solana | Solana RPC, accounts, transactions, confirmations, and blockchain integration. |
| Server Market | Token discovery, market prices, liquidity, trading pairs, and market information. |
| Server Trading | Trading workflows, quotes, execution, swaps, routing, and transaction management. |
| Server DEX | Decentralized exchange provider integrations. |
| Server Portfolio | Asset holdings, allocation, valuation, and performance. |
| Server Risk | Transaction risk, exposure, liquidity, and risk assessment. |
| Server Notification | Email, in-app, and other notification capabilities. |
| Server Analytics | Product and operational analytics. |
| Server Administration | Administrative operations and configuration management. |
| Server Compliance | Potential compliance and screening integrations, subject to applicable requirements. |
| Server Billing | Potential billing and subscription capabilities. |
| Server Reporting | Financial, transaction, and operational reporting. |
| Server Support | Customer support and issue management. |

These responsibilities define the intended backend capabilities.

The actual implementation may combine related responsibilities where independent modules are not justified.

---

## 4.4 Ashari Platform

**Maven Aggregator:** `vngroc-ashari-platform`

The platform provides reusable technical capabilities consumed by the Ashari client, server, and other product components.

The platform is not the Ashari server.

It is an independent architectural component providing shared capabilities.

### Platform Structure

```text
vngroc-ashari-platform/
|
+-- ashari-platform-core/
|
+-- ashari-platform-infrastructure/
|
+-- ashari-platform-security/
|
+-- ashari-platform-identity/
|
+-- ashari-platform-tenancy/
|
+-- ashari-platform-configuration/
|
+-- ashari-platform-messaging/
|
+-- ashari-platform-observability/
|
+-- ashari-platform-integration/
|
+-- ashari-platform-api/
|
+-- ashari-platform-data/
|
+-- ashari-platform-extension/
|
+-- ashari-platform-automation/
|
+-- ashari-platform-management/
|
+-- ashari-platform-development/
|
+-- ashari-platform-testing/
```

### Platform Responsibilities

| Architectural Area | Responsibility |
|---|---|
| Platform Core | Shared abstractions and foundational capabilities. |
| Platform Infrastructure | Technical infrastructure implementations. |
| Platform Security | Reusable security capabilities. |
| Platform Identity | Identity and principal management. |
| Platform Tenancy | Tenant context and multi-tenant capabilities. |
| Platform Configuration | Shared configuration management. |
| Platform Messaging | Messaging contracts and capabilities. |
| Platform Observability | Logging, metrics, tracing, and diagnostics. |
| Platform Integration | External integration abstractions and adapters. |
| Platform API | Shared API contracts and conventions. |
| Platform Data | Shared data models and contracts. |
| Platform Extension | Extension and plugin mechanisms. |
| Platform Automation | Platform automation capabilities. |
| Platform Management | Platform-level administration. |
| Platform Development | Shared developer tooling. |
| Platform Testing | Reusable testing capabilities. |

---

# 5. Ashari Platform Infrastructure

**Parent Component:** `ashari-platform-infrastructure`

Platform Infrastructure is the technical foundation of Ashari's platform.

It provides reusable implementations for networking, persistence, security, storage, messaging, caching, observability, and other technical requirements.

Its responsibilities must remain independent of Ashari-specific business logic.

## 5.1 High-Level Infrastructure Architecture

| Infrastructure Family | Primary Responsibility |
|---|---|
| Core Infrastructure | Foundational contracts, utilities, lifecycle, and runtime. |
| Data Infrastructure | Data access, repositories, transactions, schemas, and migrations. |
| Persistence Infrastructure | JDBC, jOOQ, PostgreSQL, and other persistence integrations. |
| Database Infrastructure | Database providers, configuration, and management. |
| Networking Infrastructure | HTTP, TCP, UDP, WebSocket, and connection management. |
| HTTP Infrastructure | HTTP clients, servers, REST, filters, and interceptors. |
| Serialization Infrastructure | JSON, binary, and other serialization formats. |
| Messaging Infrastructure | Events, queues, streams, publishers, and consumers. |
| Caching Infrastructure | Local and distributed caching. |
| Storage Infrastructure | File, object, document, and archive storage. |
| Security Infrastructure | Cryptography, encryption, signatures, secrets, and key management. |
| Observability Infrastructure | Logging, metrics, tracing, health, monitoring, and alerting. |
| Scheduling Infrastructure | Scheduled tasks, jobs, and execution management. |
| Concurrency Infrastructure | Executors, asynchronous operations, and synchronization. |
| Resilience Infrastructure | Retry, circuit breakers, timeouts, and rate limiting. |
| Identity Infrastructure | Identity resolution and principal abstractions. |
| Tenancy Infrastructure | Tenant context and tenant resolution. |
| Validation Infrastructure | Validation contracts and adapters. |
| Integration Infrastructure | External service integrations. |
| Cloud Infrastructure | Cloud resource integrations. |
| Backup Infrastructure | Backup and restoration capabilities. |

## 5.2 Infrastructure Technology Direction

Potential technologies include:

| Area | Technologies |
|---|---|
| Application Runtime | Java, Spring Framework |
| Build and Dependency Management | Maven |
| Database | PostgreSQL |
| Data Access | JDBC, jOOQ |
| Database Migration | Flyway |
| Networking | Netty |
| HTTP | Spring Web, Jetty, or other appropriate implementations |
| Messaging | In-memory messaging and future provider integrations |
| Caching | Local caching and Redis where required |
| Logging | SLF4J and Logback |
| Metrics | Micrometer |
| Observability | OpenTelemetry |
| API Communication | HTTP, REST, WebSocket |

These are technology options and architectural directions, not commitments to implement every listed technology.

Technology selection must be based on actual runtime, performance, security, and operational requirements.

---

# 6. Engineering, Testing, and Deployment

These capabilities support the complete Ashari product lifecycle.

They are cross-cutting engineering responsibilities rather than additional business applications.

## 6.1 Testing and Quality Assurance

Testing must cover:

- Unit testing.
- Integration testing.
- API contract testing.
- Client/server communication testing.
- Solana integration testing.
- Wallet integration testing.
- Transaction testing.
- Trading workflow testing.
- Database and persistence testing.
- Security testing.
- Performance testing.
- Load testing where appropriate.
- Regression testing.
- Desktop compatibility testing.
- Acceptance testing.

## 6.2 Development Tooling

Development capabilities may include:

- Build automation.
- Code generation.
- Configuration validation.
- Documentation generation.
- Database migration tooling.
- Developer diagnostics.
- Development environment configuration.
- Dependency management.
- Code quality checks.

## 6.3 Deployment and Distribution

Deployment capabilities must support:

- Server packaging.
- Server deployment.
- Environment configuration.
- Desktop packaging.
- Native installers.
- Runtime packaging.
- Release versioning.
- Artifact generation.
- Code signing where required.
- Update distribution strategy.
- Release verification.
- Deployment monitoring.

---

# 7. Multi-Platform Development Strategy

Ashari is designed as a multi-platform desktop application.

## 7.1 Target Platforms

| Operating System | Architecture | Priority |
|---|---|---|
| Windows | x64 | Primary |
| Windows | ARM64 | Subject to compatibility verification |
| macOS | ARM64 | Primary |
| macOS | x64 | Secondary |
| Linux | x64 | Primary |
| Linux | ARM64 | Future compatibility target |

## 7.2 Compatibility Requirements

The project must establish:

- Platform-independent application logic.
- Platform-independent domain models.
- Reusable application services.
- Consistent presentation architecture.
- Platform-specific runtime configurations.
- Platform-specific packaging.
- Platform-specific installation procedures.
- Platform compatibility testing.
- Operating-system-specific adapters where required.

The project will prioritize 64-bit desktop environments.

32-bit compatibility is not included as a guaranteed production deliverable.

Each operating system and architecture combination must be verified independently.

A successful Windows build does not automatically establish macOS or Linux compatibility.

---

# 8. Development Tiers and Milestones

**Ashari Development Duration:** 15 Months  
**Ashari Development Budget:** $285,000 USD

The development program uses four engineering tiers.

Each tier represents a higher level of product and architectural maturity.

| Tier | Name | Primary Objective |
|---|---|---|
| T1 | Foundation | Establish product requirements, architecture, and initial application foundations. |
| T2 | Platform Foundation | Establish reusable platform infrastructure and core server capabilities. |
| T3 | Product Capabilities | Implement the functional client and backend trading application. |
| T4 | Production Engineering | Validate, secure, optimize, distribute, and release Ashari. |

A tier is not a collection of required Maven packages.

Its completion is determined by measurable engineering outcomes and acceptance criteria.

---

# 9. TIER 1 — FOUNDATION

**Schedule:** Months 4–6  
**Budget:** $45,000 USD  
**Milestone Prefix:** `ashari-t1`

## ashari-t1-001 — Product Architecture and Engineering Foundation

**Objective:** Establish the product requirements, architectural boundaries, and engineering direction.

### Scope

- Define Ashari product requirements.
- Establish functional requirements.
- Establish non-functional requirements.
- Define client responsibilities.
- Define server responsibilities.
- Define platform responsibilities.
- Establish the high-level architecture.
- Define dependency boundaries.
- Establish security requirements.
- Establish multi-platform requirements.
- Establish architectural decision records.
- Establish engineering governance.
- Establish the initial implementation roadmap.

### Deliverables

- Product Requirements Document.
- Software Architecture Document.
- Client Architecture Specification.
- Server Architecture Specification.
- Platform Architecture Specification.
- Architecture Decision Records.
- Dependency Boundary Specification.
- Platform Compatibility Strategy.
- Initial Risk Register.

### Acceptance Criteria

- Product requirements are documented.
- Three primary architectural components are established.
- Responsibilities are clearly defined.
- Major architectural decisions are recorded.
- Initial engineering scope is approved.

## ashari-t1-002 — Initial Client, Server, and Platform Foundations

**Objective:** Establish executable foundations for the three primary architectural components.

### Scope

**Client:**

- Establish desktop application bootstrap.
- Integrate JavaFX.
- Establish application lifecycle.
- Establish initial application window.
- Establish application navigation.
- Establish initial UI architecture.
- Establish application configuration.

**Server:**

- Establish server bootstrap.
- Establish server application runtime.
- Establish initial API architecture.
- Establish request and response contracts.
- Establish error handling.
- Establish health endpoints.
- Establish initial client/server communication.

**Platform:**

- Establish platform core.
- Establish initial infrastructure boundaries.
- Establish shared configuration.
- Establish logging foundations.
- Establish runtime and lifecycle foundations.
- Establish initial persistence and networking direction.

### Deliverables

- Executable Desktop Foundation.
- Server Foundation.
- Platform Foundation.
- Initial Client/Server Communication.
- Initial Build Configuration.
- Initial Engineering Documentation.

### Acceptance Criteria

- Desktop application launches.
- Server starts successfully.
- Platform components can be integrated.
- Client/server communication is demonstrated.
- Initial builds are reproducible.

## ashari-t1-003 — Engineering Environment and Development Automation

**Objective:** Establish the development environment required for continued engineering.

### Scope

- Establish Maven project management.
- Establish repository conventions.
- Establish development configuration.
- Establish environment profiles.
- Establish dependency management.
- Establish build automation.
- Establish CI foundations.
- Establish initial testing infrastructure.
- Establish code quality checks.
- Establish secrets management procedures.

### Deliverables

- Engineering Environment.
- Maven Build Foundation.
- Development Configuration.
- CI Foundation.
- Testing Foundation.
- Developer Setup Documentation.

### Acceptance Criteria

- Client and server builds are reproducible.
- Shared components are testable.
- Development procedures are documented.
- Automated build processes work.
- Secrets are not committed to source control.

**Tier 1 Completion:** End of Month 6.

---

# 10. TIER 2 — PLATFORM FOUNDATION

**Schedule:** Months 7–9  
**Budget:** $70,000 USD  
**Milestone Prefix:** `ashari-t2`

## ashari-t2-001 — Ashari Platform and Infrastructure Development

**Objective:** Establish the reusable technical infrastructure supporting the client and server.

### Scope

- Develop platform core capabilities.
- Establish infrastructure architecture.
- Implement configuration management.
- Establish data access architecture.
- Implement persistence integration.
- Establish database integration.
- Implement database migration capabilities.
- Establish networking infrastructure.
- Implement HTTP communication capabilities.
- Establish serialization capabilities.
- Implement logging and observability foundations.
- Establish security infrastructure.
- Establish reusable integration boundaries.
- Establish appropriate caching and resilience capabilities.

### Deliverables

- Ashari Platform Foundation.
- Platform Infrastructure Foundation.
- Data and Persistence Infrastructure.
- Database Integration.
- Networking and HTTP Infrastructure.
- Security Foundation.
- Configuration Management.
- Observability Foundation.
- Infrastructure Documentation.

### Acceptance Criteria

- Platform capabilities can be consumed by the server.
- Persistence integration works.
- Database migrations are verified.
- Networking and HTTP capabilities are functional.
- Security foundations are established.
- Shared infrastructure is independently testable.

## ashari-t2-002 — Server Platform and Application Foundations

**Objective:** Develop the primary server-side capabilities required by Ashari.

### Scope

- Develop server application architecture.
- Establish API gateway capabilities.
- Establish server domain boundaries.
- Implement application service foundations.
- Establish user infrastructure.
- Establish finance foundations.
- Establish authentication integration boundaries.
- Implement data persistence workflows.
- Establish server configuration management.
- Establish operational health capabilities.
- Establish external integration boundaries.

### Deliverables

- Ashari Server Foundation.
- API Gateway.
- Application Service Foundation.
- Domain Architecture.
- User Infrastructure Foundation.
- Finance Infrastructure Foundation.
- Persistence Integration.
- Server Integration Documentation.

### Acceptance Criteria

- Server APIs operate correctly.
- Application services can execute.
- Data persistence works.
- User and finance foundations are testable.
- Client/server contracts are documented.

## ashari-t2-003 — Solana and Blockchain Infrastructure

**Objective:** Establish the Solana integration capabilities required for the trading application.

### Scope

- Establish Solana integration architecture.
- Implement RPC communication.
- Establish HTTP transport.
- Implement account retrieval.
- Implement SOL balance retrieval.
- Implement token account retrieval where required.
- Establish blockhash retrieval.
- Implement transaction information retrieval.
- Establish confirmation tracking.
- Implement RPC error handling.
- Establish configurable RPC providers.
- Implement timeout and failure handling.
- Establish Devnet testing.
- Prepare Mainnet configuration.

### Deliverables

- Solana Integration Architecture.
- Solana RPC Foundation.
- Account Retrieval.
- Balance Retrieval.
- Transaction Information Integration.
- Confirmation Tracking.
- RPC Error Handling.
- Devnet Integration Tests.
- Solana Integration Documentation.

### Acceptance Criteria

- Solana Devnet connectivity works.
- Account information can be retrieved.
- SOL balances can be retrieved.
- Required RPC operations work.
- RPC failures are handled appropriately.
- Integration tests pass.

**Tier 2 Completion:** End of Month 9.

---

# 11. TIER 3 — PRODUCT CAPABILITIES

**Schedule:** Months 9–14  
**Budget:** $100,000 USD  
**Milestone Prefix:** `ashari-t3`

## ashari-t3-001 — Wallet and Transaction Capabilities

**Objective:** Establish wallet connectivity and the transaction lifecycle.

### Scope

- Implement wallet integration architecture.
- Implement wallet connection workflows.
- Implement wallet disconnection.
- Retrieve public wallet addresses.
- Implement wallet account information.
- Implement wallet state management.
- Establish transaction construction.
- Implement transaction serialization.
- Establish transaction signing integration.
- Implement transaction submission.
- Implement signature tracking.
- Implement confirmation tracking.
- Implement transaction validation.
- Establish safe retry policies.
- Implement transaction failure handling.

### Deliverables

- Wallet Integration.
- Wallet Account Management.
- Transaction Architecture.
- Transaction Construction.
- Transaction Submission.
- Transaction Confirmation.
- Transaction Lifecycle Management.
- Wallet and Transaction Integration Tests.

### Acceptance Criteria

- Supported wallets can connect.
- Wallet addresses are validated.
- Wallet accounts can be retrieved.
- Transactions can be constructed.
- User authorization is required.
- Transaction signatures can be tracked.
- Confirmation results can be verified.

**Security Requirement:** Ashari must not request or collect users' seed phrases or private keys through ordinary wallet connectivity. Transaction authorization must remain under the user's control.

## ashari-t3-002 — Market Data and Token Discovery

**Objective:** Implement the market information capabilities required for cryptocurrency discovery and trading.

### Scope

- Implement token discovery.
- Retrieve token metadata.
- Implement token search.
- Retrieve market prices.
- Implement trading pair information.
- Retrieve liquidity information.
- Retrieve trading volume.
- Establish historical market data retrieval.
- Integrate appropriate market data providers.
- Establish market data validation.
- Implement stale data detection.
- Establish appropriate caching.
- Handle unavailable data sources.

### Deliverables

- Market Data Architecture.
- Token Discovery.
- Token Metadata.
- Market Price Retrieval.
- Trading Pair Information.
- Liquidity and Volume Information.
- Market Data Integration.
- Market Data Tests.

### Acceptance Criteria

- Supported tokens can be discovered.
- Token information is validated.
- Market information can be retrieved.
- Stale information is identified.
- External provider failures are handled.

## ashari-t3-003 — Trading and DEX Integration

**Objective:** Implement Ashari's primary cryptocurrency trading and swap capabilities.

### Scope

- Establish trading architecture.
- Implement token selection.
- Implement trading pair selection.
- Implement swap quote retrieval.
- Establish route evaluation.
- Calculate input and output amounts.
- Implement slippage configuration.
- Calculate price impact.
- Estimate transaction fees.
- Implement transaction construction for swaps.
- Implement transaction authorization.
- Implement swap execution.
- Implement swap confirmation.
- Implement trade result verification.
- Integrate selected decentralized exchange infrastructure.
- Handle failed trading operations.

### Potential DEX Integrations

- Jupiter.
- Raydium.
- Orca.
- Other appropriate Solana decentralized exchange providers.

These are potential integrations, not mandatory dependencies.

### Deliverables

- Trading Engine.
- Trading Application Services.
- Swap Quote Integration.
- Route Evaluation.
- Trading Calculations.
- DEX Integration.
- Swap Execution.
- Trading Transaction Workflows.
- Trading Integration Tests.

### Acceptance Criteria

- Valid swap quotes can be retrieved.
- Trading parameters are validated.
- Transaction construction works.
- User authorization is required.
- Successful swaps can be verified.
- Failed transactions are handled appropriately.
- Fees, slippage, and price impact are communicated clearly.

## ashari-t3-004 — Portfolio and Financial Capabilities

**Objective:** Implement asset management and portfolio functionality.

### Scope

- Implement wallet asset retrieval.
- Implement asset holdings.
- Establish portfolio accounts.
- Implement token balance retrieval.
- Calculate portfolio valuation.
- Implement asset allocation.
- Establish transaction history.
- Implement portfolio refresh.
- Implement portfolio performance where supported.
- Establish valuation validation.
- Handle unavailable asset prices.

### Deliverables

- Portfolio Management.
- Asset Management.
- Portfolio Valuation.
- Token Holdings.
- Transaction History.
- Portfolio Integration Tests.

### Acceptance Criteria

- Supported wallet assets can be retrieved.
- Asset balances are accurate against their sources.
- Portfolio valuation uses validated pricing.
- Transaction history is traceable.
- Unavailable pricing is communicated appropriately.

## ashari-t3-005 — Complete Desktop Application Experience

**Objective:** Implement the primary user-facing Ashari desktop experience.

### Scope

- Establish the application design system.
- Implement primary navigation.
- Implement dashboard.
- Implement wallet interface.
- Implement portfolio interface.
- Implement token discovery interface.
- Implement market information interface.
- Implement trading terminal.
- Implement swap interface.
- Implement transaction history.
- Implement user profile.
- Implement application settings.
- Implement notifications.
- Establish loading and error states.
- Establish accessibility requirements.
- Integrate client/server workflows.
- Verify supported desktop environments.

### Deliverables

- Ashari Desktop Application.
- Design System.
- Main Application Shell.
- Dashboard.
- Wallet Interface.
- Portfolio Interface.
- Market Interface.
- Trading Interface.
- Transaction History.
- Settings and Profile.
- Reusable UI Components.
- Client/Server Integration Report.

### Acceptance Criteria

- Primary screens are functional.
- Client/server integration works.
- User actions provide appropriate feedback.
- Trading information is clearly displayed.
- Critical application workflows are usable.
- Supported desktop environments are verified.

**Tier 3 Completion:** End of Month 14.

---

# 12. TIER 4 — PRODUCTION ENGINEERING

**Schedule:** Months 14–18  
**Budget:** $70,000 USD  
**Milestone Prefix:** `ashari-t4`

## ashari-t4-001 — Authentication and Application Security

**Objective:** Establish and validate the security architecture protecting Ashari users and application operations.

### Scope

- Implement authentication workflows.
- Implement authorization.
- Implement session management.
- Establish secure credential handling.
- Protect sensitive user information.
- Establish secure configuration.
- Implement secure API communication.
- Establish access control.
- Implement security event recording.
- Establish secure logging.
- Conduct threat modeling.
- Establish dependency vulnerability management.
- Review wallet and transaction security boundaries.

### Deliverables

- Security Architecture.
- Authentication Capabilities.
- Authorization Capabilities.
- Session Management.
- Secure Configuration.
- Threat Model.
- Security Test Cases.
- Security Review Report.

### Acceptance Criteria

- Authentication workflows operate correctly.
- Unauthorized access is prevented.
- Sensitive information is protected.
- Security events are traceable.
- Secrets are excluded from logs.
- Critical security findings are addressed.

## ashari-t4-002 — Quality Assurance and Automated Testing

**Objective:** Verify the functionality and reliability of the Ashari client, server, and platform.

### Scope

- Implement unit testing.
- Implement integration testing.
- Implement client/server communication testing.
- Implement Solana integration testing.
- Implement wallet integration testing.
- Implement transaction testing.
- Implement trading workflow testing.
- Implement persistence testing.
- Implement UI testing.
- Implement security testing.
- Implement regression testing.
- Implement failure scenario testing.
- Establish test coverage reporting.
- Establish automated testing pipelines.

### Deliverables

- Testing Strategy.
- Automated Test Suites.
- Integration Test Reports.
- Client/Server Test Reports.
- Trading Workflow Test Reports.
- Security Test Reports.
- Regression Test Reports.
- Quality Assurance Report.

### Acceptance Criteria

- Critical business logic is tested.
- Client/server integration is verified.
- Trading workflows pass testing.
- Failure scenarios are validated.
- Regression tests pass.
- Critical defects are resolved or formally documented.

## ashari-t4-003 — Performance, Reliability, and Observability

**Objective:** Ensure Ashari is stable, responsive, observable, and maintainable under expected operating conditions.

### Scope

- Establish performance requirements.
- Optimize application startup.
- Evaluate database performance.
- Establish connection management.
- Implement appropriate caching.
- Implement network timeout handling.
- Establish safe retry policies.
- Evaluate memory consumption.
- Evaluate CPU utilization.
- Implement graceful degradation.
- Establish structured logging.
- Implement correlation identifiers.
- Establish health monitoring.
- Implement operational metrics.
- Establish diagnostic reporting.
- Establish incident investigation procedures.

### Deliverables

- Performance Requirements.
- Performance Test Suite.
- Reliability Architecture.
- Connection Management.
- Caching Capabilities.
- Structured Logging.
- Operational Metrics.
- Diagnostic Capabilities.
- Performance Benchmark Report.
- Reliability Assessment Report.

### Acceptance Criteria

- Performance targets are measured.
- Resource consumption is evaluated.
- Application failures can be diagnosed.
- Network interruptions are handled.
- Transaction retry behavior is safe.
- Long-running stability is verified.

## ashari-t4-004 — Multi-Platform Packaging and Distribution

**Objective:** Establish production build and distribution procedures for supported Ashari desktop platforms.

### Scope

- Establish production build profiles.
- Configure Java runtime packaging.
- Configure JavaFX runtime dependencies.
- Implement Windows packaging.
- Implement macOS packaging.
- Implement Linux packaging.
- Establish platform-specific installation procedures.
- Implement application versioning.
- Establish release artifact generation.
- Evaluate code signing requirements.
- Establish update distribution strategy.
- Verify platform compatibility.
- Document installation requirements.

### Deliverables

- Windows Distribution Package.
- macOS Distribution Package.
- Linux Distribution Package.
- Production Build Configuration.
- Installation Documentation.
- Release Versioning Policy.
- Packaging Automation.
- Release Artifact Verification Report.

### Acceptance Criteria

- Supported platform builds are reproducible.
- Installation packages are generated.
- Applications launch outside development environments.
- Platform-specific compatibility is verified.
- Release artifacts can be validated.
- Installation documentation is complete.

## ashari-t4-005 — Production Readiness and Initial Release

**Objective:** Complete production-readiness verification and release the initial production-grade Ashari application.

### Scope

- Conduct final architecture review.
- Conduct security review.
- Review dependency vulnerabilities.
- Validate transaction workflows.
- Validate wallet integrations.
- Conduct performance review.
- Conduct reliability review.
- Verify production configuration.
- Verify database integrity.
- Verify server deployment.
- Verify desktop distributions.
- Establish incident response procedures.
- Complete technical documentation.
- Complete user documentation.
- Prepare release notes.
- Establish initial support procedures.
- Resolve critical production blockers.
- Conduct final release verification.

### Deliverables

- Production Readiness Checklist.
- Architecture Review Report.
- Security Assessment Report.
- Performance Assessment Report.
- Reliability Assessment Report.
- Deployment Documentation.
- Technical Documentation.
- User Guide.
- Release Notes.
- Production Release Packages.
- Production Approval Record.
- Initial Release Report.

### Acceptance Criteria

- Critical security issues are resolved.
- Critical application workflows pass verification.
- Client/server integration is stable.
- Supported desktop packages are verified.
- Production configuration is validated.
- Operational procedures are documented.
- Release documentation is complete.
- Remaining risks are documented and accepted.

**Tier 4 Completion:** End of Month 18.

**Initial Ashari Production-Grade Release Deadline:** End of Month 18.

---

# 13. Budget Allocation and Financial Structure

**Total Proposed Budget: $350,000 USD**

The budget is allocated according to high-level architectural ownership and development outcomes.

It is not calculated from the number of Maven modules, Java packages, interfaces, classes, or individual implementation tasks.

This distinction is important because the technical implementation may evolve during development.

A component may be:

- Implemented as one Maven module.
- Split into multiple modules.
- Combined with another component.
- Refactored into different packages.
- Replaced with another implementation.
- Deferred when it is not required by the initial release.

These changes must not automatically change the approved architectural budget.

## 13.1 Primary Budget Allocation

| Budget Category | Allocation |
|---|---:|
| Vangelroc Corporate Website | $35,000 |
| Ashari Development | $285,000 |
| Contingency Reserve | $30,000 |
| **Total** | **$350,000** |

## 13.2 Ashari Budget by Engineering Tier

| Tier | Development Stage | Budget |
|---|---|---:|
| T1 | Foundation | $45,000 |
| T2 | Platform Foundation | $70,000 |
| T3 | Product Capabilities | $100,000 |
| T4 | Production Engineering | $70,000 |
| **Total Ashari Development** | | **$285,000** |

## 13.3 Ashari Budget by High-Level Architecture

The following table establishes architectural budget ownership.

| Architectural Component | Allocation |
|---|---:|
| Ashari Platform | $65,000 |
| Ashari Server | $85,000 |
| Ashari Client | $85,000 |
| Cross-Component Engineering, Quality, and Release | $50,000 |
| **Total Ashari Development** | **$285,000** |

This is a second view of the same $285,000 Ashari development allocation, not an additional budget.

### Architectural Budget Responsibilities

**Ashari Platform — $65,000**

Covers reusable platform foundations, infrastructure, data and persistence, networking, security, configuration, and shared technical capabilities.

**Ashari Server — $85,000**

Covers backend application architecture, APIs, server-side business capabilities, user and finance services, Solana integration, market data, trading, and portfolio services.

**Ashari Client — $85,000**

Covers desktop application architecture, multi-platform development, user interface, wallet interaction, trading experience, portfolio interfaces, and desktop integration.

**Cross-Component Engineering, Quality, and Release — $50,000**

Covers work that supports multiple architectural components, including:

- Integration engineering.
- Architecture verification.
- Automated testing.
- Security verification.
- Performance and reliability.
- Multi-platform release engineering.
- Production deployment.
- Documentation.
- Final production acceptance.

The architectural allocations are funding envelopes. They do not require every potential component or package to be independently implemented.

## 13.4 Budget Management Principle

> The approved budget belongs to the architectural deliverables and their measurable outcomes, not to the number or names of low-level implementation modules.

For example, if `ashari-infra-network-http` is eventually combined into another infrastructure module, its work remains part of the approved Platform Infrastructure scope.

Similarly, if a trading component is split into multiple modules, the total approved Server allocation does not automatically increase.

Any material scope expansion must go through formal change control.

## 13.5 Contingency Reserve — $30,000

The contingency reserve represents approximately 8.57% of the total program funding.

It is reserved for:

- Unexpected platform compatibility requirements.
- Critical security remediation.
- Additional testing infrastructure.
- Unanticipated external integration expenses.
- Necessary infrastructure replacements.
- Critical production blockers.
- Justified technical risks.

The reserve is not automatically available for discretionary spending.

All contingency spending requires documented justification and approval.

---

# 14. Eighteen-Month Development Schedule

The complete program must be executed within 18 months.

| Month | Major Development Activities |
|---|---|
| Month 1 | Corporate website architecture, design, and initial implementation. |
| Month 2 | Corporate website development and integration. |
| Month 3 | Website production deployment and public release. |
| Month 4 | Ashari requirements, architecture, and client foundation. |
| Month 5 | Client, server, and platform foundations. |
| Month 6 | Engineering automation and Tier 1 verification. |
| Month 7 | Platform infrastructure and server foundations. |
| Month 8 | Persistence, networking, security, and Solana integration. |
| Month 9 | Solana infrastructure completion and product capability preparation. |
| Month 10 | Wallet connectivity, transactions, and market data. |
| Month 11 | Market data, token discovery, and trading capabilities. |
| Month 12 | Trading engine, DEX integration, and portfolio functionality. |
| Month 13 | Trading workflows and desktop application integration. |
| Month 14 | Complete desktop experience and Tier 3 verification. |
| Month 15 | Security, quality assurance, and performance engineering. |
| Month 16 | Automated testing and multi-platform packaging. |
| Month 17 | Production deployment, compatibility, and reliability verification. |
| Month 18 | Final production review, documentation, and release. |

The schedule allows parallel development where dependencies permit.

For example, desktop interface development may proceed while backend market and trading services are being implemented, provided that the required API contracts have been established.

---

# 15. Architecture and Implementation Governance

## 15.1 Architectural Stability

The three primary Ashari components must remain the governing architectural boundaries:

1. Client.
2. Server.
3. Platform.

Their internal implementation may evolve.

The architecture does not require every listed component to become a separate Maven module.

## 15.2 Component Creation Policy

A component should become an independent Maven module when it has a meaningful architectural reason to exist independently.

Recommended criteria:

1. Clearly defined responsibility.
2. Meaningful dependency boundary.
3. Reusable functionality.
4. Independent testing requirements.
5. Independent versioning or distribution requirements.
6. Consumption by multiple modules.
7. Distinct implementation lifecycle.

A component may initially exist as a package within an existing module and become an independent module later.

Empty modules must not be created simply to make the architecture appear larger.

## 15.3 Dependency Rules

The implementation must maintain these boundaries:

1. Platform infrastructure must not depend on Ashari server business modules.
2. Server domain logic must not depend on database implementations.
3. Server application services should depend on domain abstractions and application contracts.
4. Infrastructure adapters should implement application-facing interfaces.
5. Boot components should compose applications, infrastructure, and runtime environments.
6. Client UI must not directly depend on server implementation modules.
7. Solana provider integrations must not dictate the trading domain architecture.
8. Shared platform modules must avoid product-specific business logic.
9. External integrations must be isolated behind defined boundaries.
10. Circular dependencies must be avoided.

## 15.4 Maven Architecture

Maven packaging should follow actual module responsibilities.

| Packaging | Purpose |
|---|---|
| `pom` | Aggregator and/or parent POM. |
| `jar` | Reusable Java library or application module. |
| `war` | Web application archive where required. |

Parent POM and aggregator POM responsibilities must remain conceptually separate.

A project may perform both responsibilities, but its packaging and module relationships must be designed correctly.

## 15.5 Naming Conventions

| Prefix | Responsibility |
|---|---|
| `vngroc-ashari-*` | Product-level components. |
| `ashari-platform-*` | Shared platform capabilities. |
| `ashari-infra-*` | Technical infrastructure. |
| `ashari-server-*` | Backend components. |
| `ashari-client-*` | Desktop client components. |
| `ashari-ui-*` | User interface components. |
| `ashari-testing-*` | Testing capabilities. |
| `ashari-development-*` | Developer tooling. |
| `ashari-deployment-*` | Deployment and distribution. |

The recommended server architecture profile is:

`vngroc-ashari-server-standard`

Architecture profile, software version, deployment environment, operating system, and processor architecture must remain independent concepts.

---

# 16. Production-Grade Acceptance Requirements

Completing a development tier does not automatically establish production readiness.

Ashari must satisfy measurable engineering and product requirements.

## 16.1 Software Architecture

- Clear separation of responsibilities.
- Maintainable architectural boundaries.
- Controlled dependencies.
- Documented architectural decisions.
- Independently testable components.
- Consistent lifecycle management.
- Extensible integration architecture.

## 16.2 Multi-Platform Compatibility

- Windows x64 compatibility.
- macOS ARM64 compatibility.
- Linux x64 compatibility.
- Additional verified target combinations where included.
- Platform-specific packaging.
- Platform-specific installation verification.
- Consistent application functionality.
- Documented platform limitations.

## 16.3 Blockchain Infrastructure

- Reliable RPC communication.
- Correct account retrieval.
- Correct transaction construction.
- Secure transaction authorization.
- Transaction submission.
- Confirmation tracking.
- Failure recovery.
- Transaction verification.

## 16.4 Trading Quality

- Validated trading parameters.
- Accurate supported asset balances.
- Transparent transaction fees.
- Clear slippage information.
- Price impact visibility.
- Reliable quote retrieval.
- Transaction result verification.
- Protection against unintended duplicate submissions.
- Traceable transaction history.

## 16.5 Application Security

- Secure authentication.
- Appropriate authorization.
- Protected sensitive information.
- Secure configuration.
- No seed phrase collection.
- No unnecessary private key exposure.
- Secure client/server communication.
- Dependency vulnerability management.
- Security review and remediation.

## 16.6 Operational Reliability

- Structured logging.
- Diagnostic capabilities.
- Health monitoring.
- Performance monitoring.
- Failure recovery.
- Reproducible builds.
- Documented deployment procedures.
- Incident response procedures.
- Maintenance procedures.

## 16.7 Quality Assurance

- Unit testing.
- Integration testing.
- End-to-end testing.
- Security testing.
- Regression testing.
- Platform compatibility testing.
- Trading workflow verification.
- Documented test results.

Production-grade status must be based on actual implementation evidence and verification results.

---

# 17. Milestone Governance and Verification

Every milestone must have a unique identifier and documented completion requirements.

## 17.1 Milestone Identification Convention

Ashari milestones use:

`ashari-t{tier}-{sequence}`

Examples:

```text
ashari-t1-001
ashari-t1-002
ashari-t1-003

ashari-t2-001
ashari-t2-002
ashari-t2-003

ashari-t3-001
ashari-t3-002
ashari-t3-003

ashari-t4-001
ashari-t4-002
ashari-t4-003
```

Website milestones use:

```text
vngroc-web-001
vngroc-web-002
vngroc-web-003
```

## 17.2 Milestone Status

| Status | Description |
|---|---|
| PROPOSED | Identified but not approved. |
| NOT_STARTED | Approved but not started. |
| IN_PROGRESS | Currently being implemented. |
| BLOCKED | Prevented by an identified issue or dependency. |
| UNDER_REVIEW | Awaiting verification. |
| COMPLETED | All acceptance criteria have been satisfied. |
| DEFERRED | Intentionally postponed. |
| CANCELLED | Removed from the approved scope. |

## 17.3 Completion Evidence

Completed milestones must have supporting evidence where applicable:

- Source code.
- Git commit history.
- Architecture documentation.
- Architectural Decision Records.
- Screenshots.
- Demonstration videos.
- Automated test results.
- Integration test reports.
- Security assessment reports.
- Build artifacts.
- Deployment evidence.
- Release packages.
- Technical reports.

A proposed architecture does not count as an implemented feature.

A Maven module existing in a repository does not automatically mean that the module is complete.

A successful local build does not automatically mean that a product is production-ready.

---

# 18. Budget Governance and Financial Accountability

The $350,000 program budget must be managed through documented financial procedures.

## 18.1 Financial Principles

- Every allocation must have a defined purpose.
- Architectural budget envelopes must be tracked.
- Milestone progress must be documented.
- Development expenses must be recorded.
- Compensation must be recorded.
- Infrastructure expenses must be recorded.
- External service expenses must be recorded.
- Contingency spending requires approval.
- Scope changes must be documented.
- Unused funding must not automatically be considered earned expenditure.

## 18.2 Financial Reporting

Recommended financial records include:

- Budget Allocation Register.
- Expense Register.
- Architectural Budget Reports.
- Milestone Progress Reports.
- Compensation Records.
- Infrastructure Expense Reports.
- Contingency Approval Records.
- Remaining Budget Reports.
- Final Financial Report.

Financial accountability must be maintained throughout the entire development period.

---

# 19. Scope Management and Change Control

The 18-month roadmap defines the initial approved development scope.

However, requirements may change as the product evolves.

Each proposed change must identify:

- Requested change.
- Business justification.
- Architectural impact.
- Technical impact.
- Security implications.
- Implementation cost.
- Schedule impact.
- Dependencies.
- Acceptance criteria.
- Approval status.

## 19.1 Low-Level Implementation Changes

Changes involving the following do not automatically require a budget amendment:

- Package restructuring.
- Maven module renaming.
- Module consolidation.
- Module separation.
- Internal interface changes.
- Implementation replacements.
- Refactoring.
- Changes in class organization.
- Changes in internal dependency arrangements.

These changes remain within the original architectural allocation when they do not materially expand the approved scope.

## 19.2 Material Scope Changes

A budget or schedule review may be necessary when a change introduces:

- A new major product capability.
- A new architectural component.
- An additional supported operating system.
- A substantial new external integration.
- Significant new security requirements.
- A new operational or compliance requirement.
- A major increase in expected production capacity.

Any approved change must preserve the overall funding limit unless an additional funding amendment is explicitly approved.

The initial production-grade release must not be indefinitely delayed by continuously expanding the feature scope.

---

# 20. Extended Development Roadmap

## Beyond Initial Production Grade

The initial 18-month program establishes the first production-grade Ashari release.

It does not mean every potential capability in the long-term architecture must be implemented.

Future engineering tiers may include:

### T5 — Advanced Trading Infrastructure

- Advanced order management.
- Additional DEX integrations.
- Advanced routing.
- Improved execution optimization.
- Advanced trading analytics.
- Improved transaction simulation.
- Additional trading strategies.
- Advanced portfolio analytics.

### T6 — Advanced Platform Infrastructure

- Distributed server architecture.
- Horizontal scaling.
- Advanced caching.
- High-availability infrastructure.
- Multi-region deployment.
- Advanced data processing.
- Additional RPC providers.
- Dedicated integration services.

### T7 — Advanced Security and Reliability

- Independent penetration testing.
- Additional security audits.
- Advanced fraud detection.
- Enhanced account protection.
- Advanced transaction risk analysis.
- Supply-chain security improvements.
- Disaster recovery improvements.

### T8 — Ecosystem and Product Expansion

- Additional Solana ecosystem integrations.
- Additional wallet providers.
- Additional market data providers.
- Developer-facing integration interfaces.
- Public APIs where appropriate.
- Potential open-source infrastructure contributions.
- Additional Vangelroc product integrations.

Extended milestones must use the existing identifier convention.

Examples:

```text
ashari-t5-001
ashari-t5-002

ashari-t6-001
ashari-t6-002

ashari-t7-001
ashari-t7-002

ashari-t8-001
ashari-t8-002
```

These milestones are outside the initial $350,000 program.

Each future milestone must have its own engineering objective, scope, budget, deadline, deliverables, acceptance criteria, and completion evidence.

---

# 21. Project Success Criteria

The entire 18-month development program will be evaluated against the following objectives.

| Objective | Required Outcome |
|---|---|
| Corporate Website | Official Vangelroc website publicly deployed. |
| Product Presentation | Ashari and other approved product pages published. |
| Product Architecture | Established Client, Server, and Platform boundaries. |
| Platform | Functional reusable technical infrastructure. |
| Desktop Client | Functional Ashari desktop application. |
| Backend Server | Functional independent Ashari server. |
| Blockchain Integration | Validated Solana integration. |
| Wallet Connectivity | Supported wallet integration. |
| Transaction Infrastructure | Verified transaction lifecycle. |
| Trading | Functional and tested swap execution. |
| Market Data | Validated market and token information. |
| Portfolio | Asset and portfolio management capabilities. |
| Security | Verified application and transaction security controls. |
| Quality Assurance | Documented testing and verification. |
| Performance | Measured performance and reliability. |
| Distribution | Verified supported desktop packages. |
| Documentation | Technical and user documentation. |
| Production Release | Initial production-grade Ashari release. |

The project is considered successfully completed when the required acceptance criteria are satisfied and the final release is approved.

---

# 22. Final Development Commitment

Vangelroc's proposed initial development program consists of:

| Item | Commitment |
|---|---|
| Organization | Vangelroc |
| Primary Product | Ashari |
| Total Funding | $350,000 USD |
| Total Duration | 18 Months |
| Corporate Website | Included |
| Website Development | 3 Months |
| Website Budget | $35,000 |
| Ashari Development | 15 Months |
| Ashari Budget | $285,000 |
| Contingency Reserve | $30,000 |
| Ashari Client | Included |
| Ashari Server | Included |
| Ashari Platform | Included |
| Platform Infrastructure | Included |
| Windows Support | Included, subject to target architecture verification |
| macOS Support | Included, subject to target architecture verification |
| Linux Support | Included, subject to target architecture verification |
| Initial Production-Grade Objective | Included |
| Extended Development | Separate future milestones and funding |

The initial objective is to establish Vangelroc's public corporate presence and deliver Ashari as a production-grade multi-platform Solana trading application.

The program must prioritize:

1. Engineering correctness.
2. Security.
3. Maintainability.
4. Architectural stability.
5. Platform compatibility.
6. Reliability.
7. Measurable product functionality.
8. Documented implementation evidence.
9. Financial accountability.
10. Long-term extensibility.

The 18-month program is the initial development commitment, not the end of Ashari's engineering lifecycle.

Ashari must be designed so that future engineering tiers can improve its architecture, infrastructure, security, performance, trading capabilities, and platform compatibility without requiring an unnecessary complete rewrite.

---

# 23. Document Information

| Property | Value |
|---|---|
| Document | Vangelroc 18-Month Development Roadmap |
| Organization | Vangelroc |
| Product | Ashari |
| Document Version | 3.0 |
| Document Status | PROPOSED |
| Total Budget | $350,000 USD |
| Development Duration | 18 Months |
| Website Deadline | Month 3 |
| Ashari Deadline | Month 18 |
| Initial Production Objective | Production-Grade |
| Architecture | Modular Client, Server, and Platform |
| Maintained By | Vangelroc Engineering |
| Last Updated | 2026-12-11 |

**End of Document.**