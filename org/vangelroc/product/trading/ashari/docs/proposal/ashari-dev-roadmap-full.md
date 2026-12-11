# VANGELROC — 18-MONTH DEVELOPMENT ROADMAP
## Corporate Website and Ashari Multi-Platform Trading Application

> **Organization:** Vangelroc  
> **Author:** @askilan  
> **Primary Product:** Ashari  
> **Product Category:** Financial Technology / Cryptocurrency Trading  
> **Blockchain Ecosystem:** Solana  
> **Project Type:** Multi-Platform Desktop Trading Application and Corporate Website  
> **Application Architecture:** Independent Desktop Client and Platform Server  
> **Primary Technologies:** Java, JavaFX, Vaadin, Spring Framework, Maven, Netty, Jetty, Sava etc.  
> **Corporate Website:** Vangelroc Early Platform  
> **Target Desktop Platforms:** Windows, macOS, Linux, and future supported platforms  
> **Development Duration:** 18 Months  
> **Total Proposed Budget:** $350,000 USD  
> **Corporate Website Development:** 3 Months  
> **Ashari Client and Server Development:** 15 Months  
> **Primary Development Objective:** Production-Grade Release  
> **Funding Status:** Proposed / Awaiting Solana Funding Decision  
> **Document Status:** PROPOSED  
> **Version:** 2.0  
> **Last Updated:** 2026-12-10  
> **Maintained By:** Vangelroc Engineering

---

# 1. Executive Summary

Vangelroc proposes an 18-month development program with a total funding allocation of **$350,000 USD**.

The program consists of two major development initiatives:

1. Establishing the official Vangelroc corporate website.
2. Developing Ashari into a production-grade, multi-platform Solana trading application, including its desktop client and independent platform server.

The development program is divided into two consecutive stages.

| Development Stage | Duration | Budget |
|---|---:|---:|
| Vangelroc Corporate Website | 3 Months | $35,000 |
| Ashari Application and Platform Server | 15 Months | $285,000 |
| Contingency Reserve | Throughout 18 Months | $30,000 |
| **Total** | **18 Months** | **$350,000** |

The corporate website establishes Vangelroc's public presence, provides an official location for product information, and introduces Ashari and other startup initiatives.

The remaining 15 months are dedicated to Ashari engineering, covering application architecture, platform infrastructure, blockchain integration, wallet connectivity, transaction execution, trading capabilities, security, quality assurance, multi-platform distribution, and production deployment.

The ultimate objective is to deliver a functioning, tested, documented, maintainable, and production-grade application.

This roadmap also establishes a foundation for future development beyond the initial production-grade release.

# 2. Development Objectives

The entire development program has the following objectives.

## 2.1 Vangelroc Corporate Website

Establish an official corporate website that represents Vangelroc and its products.

The website must provide:

- Official company information.
- Company overview and introduction.
- Product and platform presentations.
- Ashari product information.
- Additional startup and product pages.
- Company contact information.
- Documentation and announcement pages where applicable.
- Responsive desktop and mobile layouts.
- Basic search engine optimization.
- Secure website hosting.
- Maintainable website infrastructure.

## 2.2 Ashari Multi-Platform Desktop Application

Develop Ashari as a multi-platform cryptocurrency trading desktop application.

Ashari must eventually provide:

- Solana blockchain connectivity.
- RPC communication.
- Wallet connectivity.
- Account and asset information.
- Blockchain transaction management.
- Token discovery.
- Market information.
- Trading and swap execution.
- Portfolio management.
- Transaction history.
- Authentication and application security.
- Application configuration.
- Notifications and diagnostics.
- Multi-platform desktop distribution.
- Production-grade reliability and maintainability.

## 2.3 Ashari Platform Server

Develop an independent server-side platform that supports Ashari desktop clients.

The server must provide the necessary backend capabilities for:

- Application API communication.
- User and account management.
- Authentication and authorization.
- Session management.
- Data persistence.
- Platform configuration.
- External service integrations.
- Market information aggregation where appropriate.
- Application-level services.
- Operational monitoring.
- Security enforcement.
- API versioning.
- Future platform expansion.

The server and desktop client are separate development deliverables.

They must have clearly defined responsibilities and communication contracts.

# 3. Project Scope and Development Boundaries

## 3.1 Ashari Client

The Ashari client is the user-facing desktop application.

Its responsibility is to provide the interface and client-side functionality through which users interact with Ashari.

The client includes:

- Desktop application bootstrap.
- User interface.
- Navigation.
- Authentication interface.
- Trading interface.
- Wallet interface.
- Portfolio interface.
- Market information.
- Transaction history.
- Client-side application services.
- Secure communication with the Ashari server.
- Supported wallet integrations.
- Local application configuration.
- Desktop packaging and distribution.

## 3.2 Ashari Server

The Ashari server is the independent backend platform supporting Ashari clients.

Its responsibility is to provide server-side services, application APIs, data management, security enforcement, and integrations.

The server includes:

- Server bootstrap.
- API gateway.
- Application services.
- Domain services.
- Infrastructure integrations.
- Database and persistence.
- User infrastructure.
- Authentication and authorization.
- Security infrastructure.
- External service integrations.
- Solana integration services where appropriate.
- Logging and observability.
- Deployment and operational infrastructure.

## 3.3 Client and Server Relationship

The intended high-level communication architecture is:

```text
                 VANGELROC
                     |
          ASHARI APPLICATION PLATFORM
                     |
          +----------+----------+
          |                     |
     ASHARI CLIENT         ASHARI SERVER
          |                     |
     Desktop UI             API Gateway
          |                     |
     Application           Application
       Services               Services
          |                     |
     Client-Side             Domain
     Integration             Services
          |                     |
     Wallet Bridge         Infrastructure
          |                     |
     Server API       +----------+----------+
          |           |          |          |
          +--------> Database  Solana    External
                      |         RPC      Services
                      |          |          |
                      +----------+----------+
```

This diagram represents the intended responsibility boundaries, not a finalized implementation architecture.

The existing client and server repository structures are development foundations and are not considered finalized architectural decisions.

Their architecture may be reorganized throughout the project.

# 4. Multi-Platform Application Strategy

Ashari is not intended to be a Windows-only application.

It is designed as a multi-platform desktop product.

## 4.1 Initial Target Platforms

| Platform | Target Architecture | Priority |
|---|---|---|
| Windows | x64 | Primary |
| macOS | Apple Silicon ARM64 | Primary |
| macOS | Intel x64 | Secondary, subject to compatibility |
| Linux | x64 | Primary |
| Linux | ARM64 | Future compatibility target |
| Other desktop environments | Subject to evaluation | Future |

The actual platform support matrix must be verified through development, testing, packaging, and distribution.

## 4.2 Multi-Platform Engineering Requirements

The application must establish:

- Platform-independent business logic.
- Platform-independent domain models.
- Reusable application services.
- A consistent presentation architecture.
- Platform-specific runtime configurations.
- Platform-specific packaging.
- Platform-specific installation procedures.
- Platform compatibility testing.
- Operating-system-specific integration adapters where necessary.
- Consistent application behavior across supported environments.

## 4.3 Important Platform Considerations

Windows, macOS, and Linux have different runtime, packaging, security, and operating-system integration requirements.

Therefore, Ashari must not assume that a successful Windows build automatically means that macOS and Linux are supported.

Each target platform requires independent build verification and testing.

The project will prioritize 64-bit desktop environments.

32-bit compatibility will be evaluated separately and will not be promised unless the required Java runtime, JavaFX dependencies, libraries, and operating-system environments can support it reliably.

# 5. Development Duration and Deadlines

The complete program must be executed within 18 months.

The development schedule is divided into the following stages.

| Stage | Start | Deadline | Duration |
|---|---|---|---:|
| Vangelroc Website | Month 1 | Month 3 | 3 Months |
| Ashari Tier 1 | Month 4 | Month 6 | 3 Months |
| Ashari Tier 2 | Month 7 | Month 10 | 4 Months |
| Ashari Tier 3 | Month 10 | Month 14 | 5 Months |
| Ashari Tier 4 | Month 14 | Month 18 | 5 Months |
| **Total** | **Month 1** | **Month 18** | **18 Months** |

Some Ashari milestones will run concurrently.

The schedule is based on dependencies and expected engineering workloads rather than requiring every milestone to be completed sequentially.

**Final deadline:** End of Month 18.

All required initial production-release acceptance criteria must be completed within this period.

# 6. Complete Budget Allocation

## 6.1 Total Funding

<figure></figure>

| Budget Category | Allocation |
|---|---:|
| Vangelroc Website | $35,000 |
| Ashari Application Development | $285,000 |
| Contingency Reserve | $30,000 |
| **TOTAL** | **$350,000** |

The contingency reserve represents approximately 8.57% of the total funding.

It is reserved for approved unexpected engineering requirements, infrastructure expenses, compatibility issues, and other justified project risks.

It is not automatically available for discretionary spending.

## 6.2 Budget Allocation by Development Stage

| Development Stage | Budget |
|---|---:|
| Website Development | $35,000 |
| Ashari Tier 1 — Foundation | $60,000 |
| Ashari Tier 2 — Platform and Blockchain Infrastructure | $75,000 |
| Ashari Tier 3 — Trading and Application Capabilities | $85,000 |
| Ashari Tier 4 — Production Engineering and Release | $65,000 |
| Contingency Reserve | $30,000 |
| **Total** | **$350,000** |

## 6.3 Budget Management Principles

The budget must be managed through:

- Milestone-based allocation.
- Documented expenses.
- Engineering compensation.
- Infrastructure and hosting costs.
- Development tools and licenses.
- External service costs.
- Testing and quality assurance.
- Security assessment expenses.
- Distribution and release expenses.
- Approved contingency spending.

Every major expense should have a documented purpose and relationship to the development objectives.

# 7. Vangelroc Website Development

**Duration:** 3 Months  
**Budget:** $35,000 USD  
**Deadline:** End of Month 3

The initial stage establishes Vangelroc's public corporate presence.

The website is an independent development deliverable and is not considered part of the Ashari application itself.

## vngroc-web-001 — Corporate Identity and Website Requirements

**Schedule:** Month 1  
**Budget:** $8,000  
**Category:** Product and Web Planning  
**Status:** PROPOSED

### Objective

Establish the corporate website's identity, structure, content requirements, and visual direction.

### Scope

- Define the official website structure.
- Establish company introduction and overview.
- Define product presentation requirements.
- Establish Ashari product presentation.
- Define additional startup pages.
- Establish navigation and page hierarchy.
- Define responsive design requirements.
- Establish visual design standards.
- Define hosting and deployment requirements.
- Establish website security requirements.

### Deliverables

- Website Requirements Document.
- Website Architecture.
- Website Sitemap.
- Corporate Design Specification.
- Product Page Specification.
- Website Deployment Plan.

### Acceptance Criteria

- Corporate website requirements are approved.
- Page structure is documented.
- Product presentation requirements are defined.
- Design direction is established.

## vngroc-web-002 — Website Development and Integration

**Schedule:** Months 1–2  
**Budget:** $17,000  
**Category:** Web Engineering  
**Status:** PROPOSED

### Objective

Implement the official Vangelroc website.

### Scope

- Develop corporate landing page.
- Develop company information pages.
- Develop Ashari product page.
- Establish additional startup/product pages.
- Implement navigation.
- Implement responsive layouts.
- Implement contact functionality.
- Establish website content management where appropriate.
- Implement basic search engine optimization.
- Implement website security controls.
- Integrate analytics with appropriate privacy controls.
- Establish website performance optimization.

### Deliverables

- Vangelroc Corporate Website.
- Corporate Landing Page.
- Ashari Product Page.
- Additional Startup Pages.
- Responsive Website Interface.
- Contact Functionality.
- Website Configuration.
- Website Documentation.

### Acceptance Criteria

- Website pages are functional.
- Responsive layouts are verified.
- Navigation works correctly.
- Website security requirements are satisfied.
- Website performance is validated.

## vngroc-web-003 — Website Deployment and Public Release

**Schedule:** Month 3  
**Budget:** $10,000  
**Category:** Deployment and Release  
**Status:** PROPOSED

### Objective

Deploy and publish the official Vangelroc website.

### Scope

- Configure production hosting.
- Configure domain and DNS.
- Configure HTTPS.
- Implement production deployment.
- Establish backup procedures.
- Establish website monitoring.
- Verify all public pages.
- Establish basic maintenance procedures.
- Publish the official website.

### Deliverables

- Production Vangelroc Website.
- Deployment Configuration.
- Domain and DNS Configuration.
- HTTPS Configuration.
- Backup Procedures.
- Website Monitoring.
- Website Release Report.

### Acceptance Criteria

- Website is publicly accessible.
- Production configuration is verified.
- All approved pages are operational.
- Security and deployment requirements are satisfied.
- Website documentation is complete.

**Website stage completion:** End of Month 3.

---

# 8. Ashari Development Milestones

**Duration:** 15 Months  
**Budget:** $285,000 USD  
**Start:** Month 4  
**Deadline:** End of Month 18

Ashari development is organized into four engineering tiers.

Each tier represents a higher level of engineering capability and product maturity.

## Tier Definitions

| Tier | Name | Engineering Objective |
|---|---|---|
| T1 | Foundation | Establish the product, architecture, and engineering foundations. |
| T2 | Core Platform | Implement the client/server platform and essential blockchain infrastructure. |
| T3 | Product Capabilities | Implement trading, financial features, and complete application experiences. |
| T4 | Production Engineering | Validate, harden, distribute, and release production-grade Ashari. |

A tier is not merely a collection of folders, modules, or architectural documents.

Each tier must produce measurable engineering outcomes and verified deliverables.

---

# TIER 1 — FOUNDATION

**Schedule:** Months 4–6  
**Budget:** $60,000  
**Objective:** Establish the technical and architectural foundations of Ashari.

Tier 1 establishes the foundations necessary to develop both the desktop client and the independent platform server.

## ashari-t1-001 — Product Requirements and Engineering Architecture

**Schedule:** Month 4  
**Budget:** $12,000  
**Category:** Product Engineering and Architecture  
**Status:** PROPOSED

### Objective

Establish the product requirements and technical architecture governing Ashari.

### Scope

- Define Ashari product vision.
- Establish functional requirements.
- Establish non-functional requirements.
- Define intended users.
- Define supported desktop platforms.
- Establish client/server responsibilities.
- Define application boundaries.
- Establish architectural principles.
- Define module responsibilities.
- Establish dependency boundaries.
- Establish architecture decision records.
- Define security and reliability requirements.
- Establish the initial product roadmap.

### Deliverables

- Product Requirements Document.
- Software Architecture Document.
- Client Architecture Specification.
- Server Architecture Specification.
- Module Responsibility Specification.
- Architecture Decision Records.
- Platform Compatibility Strategy.
- Initial Risk Register.

### Acceptance Criteria

- Product requirements are documented.
- Client/server boundaries are established.
- Platform targets are defined.
- Major architectural decisions are recorded.
- Initial engineering scope is approved.

## ashari-t1-002 — Multi-Platform Desktop Foundation

**Schedule:** Months 4–5  
**Budget:** $18,000  
**Category:** Desktop Application Engineering  
**Status:** PROPOSED

### Objective

Establish the executable desktop application foundation for Windows, macOS, and Linux.

### Scope

- Establish Java application bootstrap.
- Integrate JavaFX.
- Integrate Spring where appropriate.
- Establish application lifecycle management.
- Establish dependency injection.
- Implement primary application window.
- Establish application navigation.
- Implement initial layouts.
- Establish platform abstraction boundaries.
- Configure platform-specific runtime requirements.
- Establish application configuration.
- Establish logging and exception handling.
- Establish platform-independent application services.

### Deliverables

- Executable Ashari Desktop Foundation.
- JavaFX Application Bootstrap.
- Spring Integration.
- Application Lifecycle Management.
- Initial Desktop Interface.
- Application Configuration.
- Platform Compatibility Foundation.
- Build Configuration.

### Acceptance Criteria

- Desktop application launches successfully.
- Application services initialize correctly.
- Application lifecycle works correctly.
- Windows development build is verified.
- macOS and Linux build compatibility is demonstrated through the agreed development environments.

## ashari-t1-003 — Server Foundation and API Architecture

**Schedule:** Months 5–6  
**Budget:** $15,000  
**Category:** Backend Engineering  
**Status:** PROPOSED

### Objective

Establish the independent Ashari server application and its communication architecture.

### Scope

- Establish server bootstrap.
- Establish Spring application configuration.
- Implement initial API gateway.
- Establish API versioning conventions.
- Define request and response contracts.
- Establish error response models.
- Implement request validation.
- Establish correlation identifiers.
- Implement health endpoints.
- Establish client/server communication.
- Define authentication integration boundaries.
- Establish service responsibilities.
- Define API documentation standards.

### Deliverables

- Ashari Server Foundation.
- Server Bootstrap.
- API Gateway Foundation.
- API Contract Specification.
- Request and Response Models.
- Error Handling Foundation.
- Health Endpoints.
- Client/Server Integration Specification.

### Acceptance Criteria

- Server starts successfully.
- API endpoints are accessible.
- API contracts are documented.
- Client can communicate with the server.
- Errors and invalid requests are handled consistently.

## ashari-t1-004 — Shared Infrastructure and Development Automation

**Schedule:** Months 5–6  
**Budget:** $15,000  
**Category:** Engineering Infrastructure  
**Status:** PROPOSED

### Objective

Establish the shared engineering infrastructure required for consistent client and server development.

### Scope

- Establish Maven project configuration.
- Establish shared components.
- Implement common models.
- Establish configuration conventions.
- Implement logging infrastructure.
- Establish environment configuration.
- Configure development profiles.
- Establish Git conventions.
- Configure build automation.
- Establish CI pipelines.
- Implement code quality checks.
- Establish dependency management.
- Establish development documentation.
- Define secrets management procedures.

### Deliverables

- Shared Engineering Components.
- Maven Build Infrastructure.
- Development Configuration.
- CI Foundation.
- Git Configuration.
- Logging Foundation.
- Environment Configuration Guide.
- Developer Setup Documentation.

### Acceptance Criteria

- Client and server can be built reproducibly.
- Shared components are independently testable.
- Development configuration is documented.
- Automated build processes work.
- Sensitive configuration is not committed to source control.

**Tier 1 completion:** End of Month 6.

---

# TIER 2 — CORE PLATFORM

**Schedule:** Months 7–10  
**Budget:** $75,000  
**Objective:** Implement the essential backend, data, security, and blockchain infrastructure.

## ashari-t2-001 — Server Platform and Data Infrastructure

**Schedule:** Months 7–8  
**Budget:** $20,000  
**Category:** Backend and Data Engineering  
**Status:** PROPOSED

### Objective

Develop the primary server-side platform infrastructure.

### Scope

- Implement application services.
- Establish domain services.
- Implement persistence architecture.
- Configure database connections.
- Implement database migrations.
- Establish repository abstractions.
- Implement transaction management.
- Establish user infrastructure.
- Implement data validation.
- Establish backup procedures.
- Implement database security.
- Establish server configuration management.
- Implement platform health monitoring.

### Deliverables

- Server Application Services.
- Domain Infrastructure.
- Database Architecture.
- Database Schema.
- Database Migration Scripts.
- Persistence Components.
- User Infrastructure Foundation.
- Backup and Recovery Specification.

### Acceptance Criteria

- Database integration works.
- Migrations execute successfully.
- Persistence operations are tested.
- Data integrity requirements are enforced.
- Server-side services are independently testable.

## ashari-t2-002 — Solana Integration and RPC Infrastructure

**Schedule:** Months 7–8  
**Budget:** $20,000  
**Category:** Blockchain Engineering  
**Status:** PROPOSED

### Objective

Implement the Solana integration infrastructure required by Ashari.

### Scope

- Establish Solana integration architecture.
- Implement JSON-RPC communication.
- Implement HTTP transport.
- Implement RPC request and response models.
- Implement account retrieval.
- Implement SOL balance retrieval.
- Implement blockhash retrieval.
- Implement transaction-related RPC methods.
- Implement transaction status retrieval.
- Implement confirmation tracking.
- Implement RPC error handling.
- Implement configurable RPC providers.
- Implement timeout and failure handling.
- Establish Devnet testing.
- Prepare Mainnet configuration.

### Deliverables

- Solana Integration Architecture.
- Solana RPC Client.
- RPC Transport Infrastructure.
- RPC Method Implementations.
- Account Information Components.
- Transaction Information Components.
- RPC Error Handling.
- Devnet Integration Tests.
- RPC Documentation.

### Acceptance Criteria

- Solana Devnet connectivity works.
- Account information can be retrieved.
- SOL balances can be retrieved.
- Blockhash retrieval works.
- RPC failures are handled appropriately.
- Integration tests pass.

## ashari-t2-003 — Wallet Connectivity and Account Management

**Schedule:** Months 8–9  
**Budget:** $15,000  
**Category:** Wallet Infrastructure  
**Status:** PROPOSED

### Objective

Implement secure wallet connectivity and wallet account management.

### Scope

- Establish wallet integration architecture.
- Implement wallet connection workflows.
- Implement wallet disconnection.
- Retrieve public wallet addresses.
- Implement account information retrieval.
- Implement balance synchronization.
- Implement wallet connection state management.
- Handle wallet authorization failures.
- Handle wallet switching.
- Validate wallet addresses.
- Establish supported wallet compatibility.
- Implement wallet integration testing.

### Deliverables

- Wallet Integration Architecture.
- Wallet Connectivity Components.
- Wallet Account Models.
- Wallet State Management.
- Wallet Validation.
- Wallet Integration Tests.
- Wallet Security Documentation.

### Acceptance Criteria

- Supported wallets can connect.
- Wallet addresses are validated.
- Account information is retrieved correctly.
- Wallet disconnection works.
- Unauthorized operations are rejected.

**Security requirement:** Ashari must not request or collect users' seed phrases or private keys through ordinary wallet connectivity. Transaction authorization must remain under the user's control.

## ashari-t2-004 — Blockchain Transaction Infrastructure

**Schedule:** Months 9–10  
**Budget:** $20,000  
**Category:** Blockchain Transaction Engineering  
**Status:** PROPOSED

### Objective

Implement the transaction infrastructure required to construct, authorize, submit, track, and verify Solana transactions.

### Scope

- Implement transaction construction.
- Implement transaction serialization.
- Implement transaction validation.
- Establish signing integration.
- Implement transaction submission.
- Implement signature tracking.
- Implement confirmation tracking.
- Implement transaction simulation.
- Handle expired blockhashes.
- Implement transaction failure handling.
- Establish safe retry policies.
- Prevent unintended duplicate submissions.
- Implement transaction lifecycle management.
- Implement transaction verification.

### Deliverables

- Transaction Architecture.
- Transaction Models.
- Transaction Construction.
- Transaction Submission.
- Transaction Confirmation.
- Transaction Status Management.
- Transaction Error Handling.
- Transaction Integration Tests.

### Acceptance Criteria

- Transactions can be constructed correctly.
- Signing authorization works.
- Transactions can be submitted to Devnet.
- Transaction signatures can be tracked.
- Confirmation results can be verified.
- Failure scenarios are handled correctly.

**Tier 2 completion:** End of Month 10.

---

# TIER 3 — PRODUCT CAPABILITIES

**Schedule:** Months 10–14  
**Budget:** $85,000  
**Objective:** Implement the primary trading, financial, and desktop application capabilities.

## ashari-t3-001 — Market Data and Token Discovery

**Schedule:** Months 10–11  
**Budget:** $18,000  
**Category:** Market Data Engineering  
**Status:** PROPOSED

### Objective

Implement the market information infrastructure required for cryptocurrency discovery and trading.

### Scope

- Implement token discovery.
- Retrieve token metadata.
- Implement token search.
- Retrieve token prices.
- Implement trading pair information.
- Retrieve liquidity information.
- Retrieve trading volume.
- Implement historical price retrieval.
- Establish market data providers.
- Validate external market data.
- Implement stale data detection.
- Establish market data caching.
- Handle unavailable data sources.

### Deliverables

- Market Data Architecture.
- Token Discovery Components.
- Token Metadata Models.
- Price Retrieval Components.
- Trading Pair Models.
- Market Data Integrations.
- Data Validation Components.
- Market Data Tests.

### Acceptance Criteria

- Supported tokens can be discovered.
- Token information is validated.
- Market information can be retrieved.
- Stale data is identified.
- External data failures are handled.

## ashari-t3-002 — Trading and Swap Execution Engine

**Schedule:** Months 11–13  
**Budget:** $30,000  
**Category:** Trading Engineering  
**Status:** PROPOSED

### Objective

Implement Ashari's core cryptocurrency trading and swap functionality.

### Scope

- Establish trading architecture.
- Implement token selection.
- Implement trading pair selection.
- Implement swap quote retrieval.
- Implement route evaluation.
- Calculate input and output amounts.
- Implement slippage configuration.
- Calculate price impact.
- Estimate transaction fees.
- Implement swap transaction construction.
- Implement transaction authorization.
- Implement swap execution.
- Implement swap confirmation.
- Implement trade result verification.
- Handle failed transactions.
- Integrate approved decentralized exchange infrastructure.

### Deliverables

- Trading Engine Architecture.
- Swap Models.
- Quote Retrieval Components.
- Route Evaluation.
- Trading Calculation Components.
- Swap Execution Components.
- Trading Transaction Workflows.
- Trading Integration Tests.

### Acceptance Criteria

- Valid swap quotes can be retrieved.
- Trading parameters are validated.
- Transactions are constructed correctly.
- User authorization is required.
- Successful swaps are verified.
- Failed swaps are handled appropriately.
- Fees, slippage, and price impact are communicated clearly.

## ashari-t3-003 — Portfolio and Asset Management

**Schedule:** Months 12–13  
**Budget:** $12,000  
**Category:** Financial Application Engineering  
**Status:** PROPOSED

### Objective

Implement portfolio management and asset tracking.

### Scope

- Implement portfolio account management.
- Retrieve token balances.
- Implement asset holdings.
- Calculate portfolio valuation.
- Implement asset allocation.
- Implement transaction history.
- Implement portfolio refresh.
- Calculate portfolio performance where supported.
- Establish valuation validation.
- Handle unavailable asset prices.

### Deliverables

- Portfolio Architecture.
- Portfolio Models.
- Asset Management Components.
- Portfolio Valuation.
- Token Holdings.
- Transaction History.
- Portfolio Integration Tests.

### Acceptance Criteria

- Supported wallet assets can be retrieved.
- Asset balances are accurate against their source.
- Portfolio valuation uses validated pricing.
- Transaction history is traceable.
- Unavailable pricing is communicated appropriately.

## ashari-t3-004 — Complete Desktop Application Interface

**Schedule:** Months 10–14  
**Budget:** $25,000  
**Category:** Desktop UI Engineering  
**Status:** PROPOSED

### Objective

Develop the primary user-facing Ashari desktop experience.

### Scope

- Establish the application design system.
- Implement primary navigation.
- Implement dashboard.
- Implement wallet interface.
- Implement portfolio interface.
- Implement token discovery interface.
- Implement market information interface.
- Implement trading interface.
- Implement swap interface.
- Implement transaction history.
- Implement application settings.
- Implement notifications.
- Implement loading and error states.
- Establish accessibility standards.
- Verify layouts across supported desktop platforms.

### Deliverables

- Ashari Design System.
- Desktop Application Layout.
- Trading Dashboard.
- Wallet Interface.
- Portfolio Interface.
- Market Data Interface.
- Swap Interface.
- Transaction History.
- Application Settings.
- Reusable UI Components.
- Desktop UI Verification Report.

### Acceptance Criteria

- All primary screens are functional.
- Client/server integration works.
- User actions provide appropriate feedback.
- Trading information is displayed clearly.
- Layouts are verified on supported operating systems.
- Critical application workflows are usable.

**Tier 3 completion:** End of Month 14.

---

# TIER 4 — PRODUCTION ENGINEERING

**Schedule:** Months 14–18  
**Budget:** $65,000  
**Objective:** Harden Ashari, validate its functionality, establish multi-platform distribution, and prepare the application for production release.

## ashari-t4-001 — Authentication and Application Security

**Schedule:** Months 14–15  
**Budget:** $15,000  
**Category:** Security Engineering  
**Status:** PROPOSED

### Objective

Establish and validate the security architecture protecting Ashari users and application operations.

### Scope

- Implement authentication workflows.
- Implement authorization.
- Implement session management.
- Establish secure credential handling.
- Protect sensitive user information.
- Establish secure configuration.
- Implement secure API communication.
- Validate incoming requests.
- Establish access control.
- Implement security event recording.
- Establish secure logging.
- Conduct threat modeling.
- Establish dependency vulnerability management.
- Review wallet and transaction security boundaries.

### Deliverables

- Security Architecture.
- Authentication Components.
- Authorization Components.
- Session Management.
- Secure Configuration.
- Threat Model.
- Security Test Cases.
- Security Review Report.

### Acceptance Criteria

- Authentication workflows work correctly.
- Unauthorized access is prevented.
- Sensitive information is protected.
- Security events are traceable.
- Secrets are excluded from logs.
- Critical security findings are addressed.

## ashari-t4-002 — Quality Assurance and Automated Testing

**Schedule:** Months 14–16  
**Budget:** $15,000  
**Category:** Quality Engineering  
**Status:** PROPOSED

### Objective

Establish comprehensive quality verification for the Ashari client and server.

### Scope

- Implement unit testing.
- Implement integration testing.
- Implement client/server communication tests.
- Implement Solana integration tests.
- Implement wallet integration tests.
- Implement transaction tests.
- Implement trading workflow tests.
- Implement persistence tests.
- Implement UI tests.
- Implement security tests.
- Implement regression testing.
- Implement failure scenario testing.
- Establish test coverage reporting.
- Establish automated testing pipelines.

### Deliverables

- Testing Strategy.
- Unit Test Suite.
- Integration Test Suite.
- Client/Server Test Suite.
- Trading Workflow Tests.
- Security Test Suite.
- Regression Test Suite.
- Test Coverage Reports.
- Quality Assurance Report.

### Acceptance Criteria

- Critical business logic is tested.
- Client/server integration is verified.
- Trading workflows pass testing.
- Failure scenarios are validated.
- Regression tests pass.
- Critical defects are resolved or formally documented.

## ashari-t4-003 — Performance, Reliability, and Observability

**Schedule:** Months 15–17  
**Budget:** $12,000  
**Category:** Reliability and Operations Engineering  
**Status:** PROPOSED

### Objective

Ensure Ashari is stable, responsive, observable, and maintainable under expected operating conditions.

### Scope

- Establish performance requirements.
- Optimize application startup.
- Optimize database operations.
- Implement connection management.
- Establish appropriate caching.
- Implement network timeout handling.
- Establish safe retry policies.
- Optimize memory consumption.
- Evaluate CPU utilization.
- Implement graceful degradation.
- Establish structured logging.
- Implement correlation identifiers.
- Implement health monitoring.
- Establish operational metrics.
- Implement diagnostic reporting.
- Establish incident investigation procedures.

### Deliverables

- Performance Requirements.
- Performance Test Suite.
- Reliability Architecture.
- Connection Management.
- Caching Components.
- Structured Logging.
- Operational Metrics.
- Diagnostic Components.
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

**Schedule:** Months 15–17  
**Budget:** $13,000  
**Category:** Release Engineering  
**Status:** PROPOSED

### Objective

Establish production build and distribution procedures for supported Ashari desktop platforms.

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
- Application launches outside development environments.
- Platform-specific compatibility is verified.
- Release artifacts can be validated.
- Installation documentation is complete.

## ashari-t4-005 — Production Readiness and Initial Release

**Schedule:** Months 17–18  
**Budget:** $10,000  
**Category:** Production Engineering and Product Release  
**Status:** PROPOSED

### Objective

Complete the production-readiness process and release the initial production-grade version of Ashari.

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
- Verify supported desktop distributions.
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

**Tier 4 completion:** End of Month 18.

**Ashari initial production-grade release deadline:** End of Month 18.

---

# 9. Complete Milestone Register

The following table provides the complete milestone inventory.

| Milestone ID   | Milestone | Budget |
|----------------|---|---:|
| vngroc-web-001 | Corporate Identity and Website Requirements | $8,000 |
| vngroc-web-002 | Website Development and Integration | $17,000 |
| vngroc-web-003 | Website Deployment and Public Release | $10,000 |
| ashari-t1-001  | Product Requirements and Engineering Architecture | $12,000 |
| ashari-t1-002  | Multi-Platform Desktop Foundation | $18,000 |
| ashari-t1-003  | Server Foundation and API Architecture | $15,000 |
| ashari-t1-004  | Shared Infrastructure and Development Automation | $15,000 |
| ashari-t2-001  | Server Platform and Data Infrastructure | $20,000 |
| ashari-t2-002  | Solana Integration and RPC Infrastructure | $20,000 |
| ashari-t2-003  | Wallet Connectivity and Account Management | $15,000 |
| ashari-t2-004  | Blockchain Transaction Infrastructure | $20,000 |
| ashari-t3-001  | Market Data and Token Discovery | $18,000 |
| ashari-t3-002  | Trading and Swap Execution Engine | $30,000 |
| ashari-t3-003  | Portfolio and Asset Management | $12,000 |
| ashari-t3-004  | Complete Desktop Application Interface | $25,000 |
| ashari-t4-001  | Authentication and Application Security | $15,000 |
| ashari-t4-002  | Quality Assurance and Automated Testing | $15,000 |
| ashari-t4-003  | Performance, Reliability, and Observability | $12,000 |
| ashari-t4-004  | Multi-Platform Packaging and Distribution | $13,000 |
| ashari-t4-005  | Production Readiness and Initial Release | $10,000 |
|                | **Total Development Allocation** | **$320,000** |

The $320,000 development allocation consists of:

- $35,000 for Vangelroc website development.
- $285,000 for Ashari development.

An additional $30,000 is maintained as the contingency reserve.

---

# 10. Eighteen-Month Development Schedule

The following schedule establishes the intended execution sequence.

| Month | Major Development Activities |
|---|---|
| Month 1 | Website requirements, design, and initial implementation |
| Month 2 | Website implementation and integration |
| Month 3 | Website deployment and public release |
| Month 4 | Ashari requirements, architecture, and desktop foundation |
| Month 5 | Client foundation, server foundation, and shared infrastructure |
| Month 6 | Client/server foundation verification and Tier 1 completion |
| Month 7 | Server platform, data infrastructure, and Solana RPC |
| Month 8 | Database, RPC, and wallet integration |
| Month 9 | Wallet management and transaction infrastructure |
| Month 10 | Transaction infrastructure completion and trading foundations |
| Month 11 | Market data, token discovery, and trading engine |
| Month 12 | Trading execution, portfolio, and desktop interface |
| Month 13 | Trading, portfolio, and application integration |
| Month 14 | Complete desktop experience and Tier 3 verification |
| Month 15 | Security, testing, performance, and packaging |
| Month 16 | Automated testing, reliability, and integration verification |
| Month 17 | Multi-platform distribution and production hardening |
| Month 18 | Final security review, production verification, and release |

The development schedule permits parallel work where dependencies allow.

For example, desktop interface implementation may proceed while the server's market data and trading services are still being developed, provided that the relevant API contracts are established.

---

# 11. Production-Grade Definition

Completing the scheduled milestones does not automatically establish production readiness.

Ashari must satisfy measurable engineering and product requirements.

## 11.1 Software Architecture

- Clear separation of responsibilities.
- Maintainable module boundaries.
- Controlled dependencies.
- Documented architectural decisions.
- Independently testable components.
- Consistent lifecycle management.
- Extensible integration architecture.

## 11.2 Multi-Platform Compatibility

- Windows x64 compatibility.
- macOS compatibility.
- Linux compatibility.
- Platform-specific packaging.
- Platform-specific installation verification.
- Consistent application functionality.
- Documented platform limitations.

## 11.3 Blockchain Infrastructure

- Reliable RPC communication.
- Correct account retrieval.
- Correct transaction construction.
- Secure transaction authorization.
- Transaction submission.
- Confirmation tracking.
- Failure recovery.
- Transaction verification.

## 11.4 Trading Quality

- Validated trading parameters.
- Accurate supported asset balances.
- Transparent transaction fees.
- Clear slippage information.
- Price impact visibility.
- Reliable quote retrieval.
- Transaction result verification.
- Protection against unintended duplicate submissions.
- Reliable transaction history.

## 11.5 Application Security

- Secure authentication.
- Appropriate authorization.
- Protected sensitive information.
- Secure configuration.
- No seed phrase collection.
- No unnecessary private key exposure.
- Secure client/server communication.
- Dependency vulnerability management.
- Security review and remediation.

## 11.6 Operational Reliability

- Structured logging.
- Diagnostic capabilities.
- Health monitoring.
- Performance monitoring.
- Failure recovery.
- Reproducible builds.
- Documented deployment procedures.
- Incident response procedures.
- Maintenance procedures.

## 11.7 Quality Assurance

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

# 12. Milestone Governance and Verification

Every milestone must have a unique identifier and documented completion requirements.

## 12.1 Milestone Identification Convention

Ashari milestones must use the following format:

`ashari-t{tier}-{sequence}`

Examples:

```text
ashari-t1-001
ashari-t1-002
ashari-t1-003

ashari-t2-001
ashari-t2-002

ashari-t3-001
ashari-t3-002

ashari-t4-001
ashari-t4-002
```

### Identifier Components

| Component | Meaning |
|---|---|
| ashari | Identifies the product. |
| t1 | Identifies Tier 1. |
| 001 | Identifies the milestone sequence. |

The tier number identifies the engineering maturity level, while the final sequence identifies an individual milestone within that tier.

Website milestones use their own namespace:

```text
vngroc-web-001
vngroc-web-002
vngroc-web-003
```

## 12.2 Milestone Status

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

## 12.3 Required Completion Evidence

Every completed milestone must have supporting evidence.

Examples include:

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

A module existing in a repository does not automatically mean that the module is complete.

A successful local build does not automatically mean that a product is production-ready.

---

# 13. Budget Governance and Financial Accountability

The $350,000 budget must be managed through a documented financial process.

## 13.1 Budget Principles

- Every allocation must have a defined purpose.
- Milestone budgets must be tracked independently.
- Development expenses must be documented.
- Compensation must be recorded.
- Infrastructure expenses must be recorded.
- External service expenses must be recorded.
- Contingency spending requires approval.
- Scope changes must be documented.
- Unused funding must not automatically be considered earned expenditure.

## 13.2 Contingency Reserve

The $30,000 contingency reserve is intended to address unforeseen requirements.

Potential uses include:

- Unexpected platform compatibility requirements.
- Critical security remediation.
- Additional testing infrastructure.
- Unanticipated external integration expenses.
- Infrastructure scaling requirements.
- Necessary technical replacements.
- Critical production blockers.

All reserve usage must be justified and recorded.

## 13.3 Financial Reporting

Recommended financial records include:

- Budget Allocation Register.
- Expense Register.
- Milestone Financial Reports.
- Compensation Records.
- Infrastructure Expense Reports.
- Contingency Approval Records.
- Remaining Budget Reports.
- Final Financial Report.

Financial accountability must be maintained throughout the entire development period.

---

# 14. Scope Management and Change Control

The 18-month roadmap defines the initial approved development scope.

However, new requirements may emerge during implementation.

These requirements must be evaluated before being added to the current program.

Each proposed scope change must identify:

- The requested change.
- Its business justification.
- Its technical impact.
- Its security implications.
- Its implementation cost.
- Its schedule impact.
- Its dependencies.
- Its acceptance criteria.
- Its approval status.

A requirement that cannot reasonably be completed within the existing schedule and budget should be evaluated for an extended milestone.

The initial production-grade release must not be indefinitely delayed by continuously adding new features.

---

# 15. Extended Development Milestones

## Beyond Initial Production Grade

The initial 18-month program is intended to establish a production-grade Ashari application.

However, production grade does not mean that the product has reached its maximum possible engineering maturity.

Ashari should remain upgradeable and extensible beyond the initial release.

Future improvements may include:

### 15.1 Advanced Trading Infrastructure

- Advanced order management.
- Additional decentralized exchange integrations.
- Advanced routing.
- Improved execution optimization.
- Advanced trading analytics.
- More sophisticated transaction simulation.
- Additional trading strategies.
- Advanced portfolio analytics.

### 15.2 Advanced Platform Infrastructure

- Distributed server architecture.
- Horizontal scaling.
- Advanced caching.
- High-availability infrastructure.
- Multi-region deployment.
- Advanced data processing.
- Additional RPC providers.
- Dedicated integration services.

### 15.3 Advanced Security

- Independent penetration testing.
- Additional security audits.
- Advanced fraud detection.
- Enhanced account protection.
- Advanced transaction risk analysis.
- Supply-chain security improvements.
- Advanced application integrity verification.

### 15.4 Additional Desktop Platforms

- Additional operating system support.
- ARM64 desktop optimization.
- Additional packaging formats.
- Advanced automatic update infrastructure.
- Platform-specific native integrations.

### 15.5 Ecosystem Expansion

- Additional Solana ecosystem integrations.
- Additional wallet providers.
- Additional market data providers.
- Developer-facing integration interfaces.
- Public APIs where appropriate.
- Potential open-source infrastructure contributions.
- Additional Vangelroc product integrations.

## 15.6 Extended Milestone Identification

Extended Ashari milestones must continue using the same identification convention.

For example:

```text
ashari-t5-001
ashari-t5-002
ashari-t5-003

ashari-t6-001
ashari-t6-002
```

These represent future engineering tiers.

They are not included in the initial $350,000 budget unless specifically approved through a scope or funding amendment.

Each extended milestone must have its own:

- Engineering objective.
- Development scope.
- Budget.
- Deadline.
- Deliverables.
- Acceptance criteria.
- Supporting evidence.

Future funding requests must be justified through completed engineering outcomes, demonstrated product capabilities, operational requirements, and an approved development proposal.

---

# 16. Project Success Criteria

The entire 18-month program will be evaluated against the following objectives.

| Objective | Required Outcome |
|---|---|
| Corporate Website | Official Vangelroc website publicly deployed. |
| Product Presentation | Ashari and additional startup/product pages published. |
| Desktop Client | Functional Ashari desktop application. |
| Platform Server | Functional independent Ashari backend platform. |
| Blockchain Integration | Validated Solana integration. |
| Wallet Connectivity | Supported wallet integration. |
| Transaction Infrastructure | Verified transaction lifecycle. |
| Trading | Functional and tested swap execution. |
| Portfolio | Asset and portfolio management capabilities. |
| Security | Verified application and transaction security controls. |
| Quality Assurance | Documented testing and verification. |
| Performance | Measured performance and reliability. |
| Multi-Platform Distribution | Verified supported Windows, macOS, and Linux packages. |
| Documentation | Technical and user documentation. |
| Production Release | Initial production-grade Ashari release. |

The project is considered successfully completed when the required acceptance criteria are satisfied and the final release is approved.

---

# 17. Final Development Commitment

Vangelroc's proposed initial development program consists of:

| Item | Commitment |
|---|---|
| Organization | Vangelroc |
| Primary Product | Ashari |
| Total Funding | $350,000 USD |
| Total Duration | 18 Months |
| Website Development | 3 Months |
| Ashari Development | 15 Months |
| Ashari Client | Included |
| Ashari Server | Included |
| Windows Support | Included |
| macOS Support | Included |
| Linux Support | Included |
| Initial Production-Grade Objective | Included |
| Extended Development | Separate future milestones and funding |

The initial objective is to establish Vangelroc's public corporate presence and deliver Ashari as a production-grade multi-platform Solana trading application.

The project must prioritize:

1. Engineering correctness.
2. Security.
3. Maintainability.
4. Platform compatibility.
5. Reliability.
6. Measurable product functionality.
7. Documented implementation evidence.
8. Long-term extensibility.

The 18-month program is the initial development commitment, not the end of Ashari's engineering lifecycle.

Ashari must be designed so that future engineering tiers can improve its architecture, infrastructure, security, performance, trading capabilities, and platform compatibility without requiring an unnecessary complete rewrite.

---

# 18. Document Information

| Property | Value |
|---|---|
| Document | Vangelroc 18-Month Development Roadmap |
| Organization | Vangelroc |
| Product | Ashari |
| Document Version | 2.0 |
| Document Status | PROPOSED |
| Total Budget | $350,000 USD |
| Development Duration | 18 Months |
| Website Deadline | Month 3 |
| Ashari Deadline | Month 18 |
| Initial Production Objective | Production-Grade |
| Maintained By | Vangelroc Engineering |
| Last Updated | 2026-12-10 |

**End of Document.**