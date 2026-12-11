# Ashari — Product Architecture and Component Structure

> **Organization:** Vangelroc  
> **Product:** Ashari  
> **Product Category:** Financial Technology / Cryptocurrency Trading  
> **Blockchain Ecosystem:** Solana  
> **Project Type:** Multi-Platform Desktop Application and Independent Backend Platform  
> **Primary Technologies:** Java, JavaFX, Spring Framework, Maven, PostgreSQL, jOOQ, Netty, HTTP, WebSocket  
> **Architecture:** Modular, Multi-Platform, Layered Application Architecture

---

# 1. Overview

Ashari is a multi-platform cryptocurrency trading application developed under Vangelroc.

Its architecture is divided into three primary components:

1. **Ashari Client** — Desktop applications and user-facing functionality.
2. **Ashari Server** — Backend application execution, business logic, APIs, and product services.
3. **Ashari Platform** — Shared technical capabilities, infrastructure, and reusable platform services.

The purpose of this architecture is to establish independent development boundaries, reusable technical capabilities, and a scalable foundation for future product expansion.

## 1.1 Architectural Principles

- Modular architecture.
- Separation of concerns.
- Independent component responsibilities.
- Reusable platform capabilities.
- Multi-platform desktop compatibility.
- Independent server and client development.
- Explicit dependency boundaries.
- Extensible integration architecture.
- Centralized dependency management.
- Independent testing and deployment capabilities.

---

# 2. Overall Product Structure

```text
vngroc-ashari/
│
├── pom.xml
│
├── vngroc-ashari-client/
│
├── vngroc-ashari-server/
│
└── vngroc-ashari-platform/
```

## 2.1 Product Components

| Component | Responsibility |
|---|---|
| Client | Desktop application and user experience. |
| Server | Backend application and business execution. |
| Platform | Shared technical and infrastructure capabilities. |

---

# 3. Ashari Client

**Maven Aggregator:** `vngroc-ashari-client`

The client component contains the desktop application implementations for supported operating systems and processor architectures.

```text
vngroc-ashari-client/
│
├── pom.xml
│
├── vngroc-ashari-client-windows/
│   ├── vngroc-ashari-windows-arm64/
│   └── vngroc-ashari-windows-x64/
│
├── vngroc-ashari-client-macos/
│   ├── vngroc-ashari-macos-arm64/
│   └── vngroc-ashari-macos-x64/
│
└── vngroc-ashari-client-linux/
    ├── vngroc-ashari-linux-arm64/
    └── vngroc-ashari-linux-x64/
```

Each architecture-specific application may contain its own Maven modules.

## 3.1 Client Foundation

```text
ashari-client/
│
├── ashari-boot/
├── ashari-application/
├── ashari-core/
├── ashari-domain/
├── ashari-configuration/
├── ashari-infrastructure/
├── ashari-spi/
├── ashari-observability/
└── ashari-deployment/
```

| Module | Responsibility |
|---|---|
| Boot | Application entry point and startup. |
| Application | Client application orchestration. |
| Core | Fundamental client abstractions. |
| Domain | Client-specific domain models. |
| Configuration | Client configuration management. |
| Infrastructure | Client-side technical implementations. |
| SPI | Service Provider Interfaces and extension contracts. |
| Observability | Client diagnostics and monitoring. |
| Deployment | Desktop packaging and distribution. |

## 3.2 Client UI

```text
ashari-ui/
│
├── ashari-ui-core/
├── ashari-ui-shell/
├── ashari-ui-layout/
├── ashari-ui-component/
├── ashari-ui-theme/
├── ashari-ui-navigation/
│
├── ashari-ui-auth/
│   ├── ashari-ui-auth-registration/
│   └── ashari-ui-auth-login/
│
├── ashari-ui-finance/
│   ├── ashari-ui-finance-dashboard/
│   ├── ashari-ui-finance-wallet/
│   ├── ashari-ui-finance-portfolio/
│   └── ashari-ui-finance-transactions/
│
├── ashari-ui-trading/
│   ├── ashari-ui-trading-terminal/
│   ├── ashari-ui-trading-swap/
│   ├── ashari-ui-trading-orders/
│   └── ashari-ui-trading-history/
│
├── ashari-ui-market/
│   ├── ashari-ui-market-overview/
│   ├── ashari-ui-market-discovery/
│   └── ashari-ui-market-charts/
│
├── ashari-ui-admin/
├── ashari-ui-settings/
├── ashari-ui-notification/
└── ashari-ui-profile/
```

### UI Responsibilities

| Module | Responsibility |
|---|---|
| Core | UI foundations and shared abstractions. |
| Shell | Main desktop application shell. |
| Layout | Application layouts and structural containers. |
| Component | Reusable UI components. |
| Theme | Styling, colors, typography, and visual identity. |
| Navigation | Navigation and routing. |
| Authentication | Registration and login interfaces. |
| Finance | Financial dashboards and account interfaces. |
| Trading | Trading interfaces and workflows. |
| Market | Market information and visualization. |
| Admin | Administrative interfaces. |
| Settings | Application preferences. |
| Notification | Notification interfaces. |
| Profile | User profile management. |

## 3.3 Client Wallet

```text
ashari-wallet/
│
├── ashari-wallet-core/
├── ashari-wallet-connection/
├── ashari-wallet-account/
└── ashari-wallet-provider/
```

Responsibilities:

- Wallet connection.
- Public-key management.
- Wallet account information.
- Wallet provider integration.
- Wallet connection state.
- Transaction signing integration.

Wallet private keys and seed phrases must be handled according to a carefully designed security model.

## 3.4 Client Integration

```text
ashari-client-integration/
│
├── ashari-client-integration-server/
├── ashari-client-integration-solana/
└── ashari-client-integration-external/
```

Responsibilities:

- Backend communication.
- Solana network integration.
- External service integration.
- Client-server communication.
- Provider-specific client adapters.

---

# 4. Ashari Server

**Maven Aggregator:** `vngroc-ashari-server`

The server component contains Ashari's backend execution environment.

Its responsibility is to provide application services, execute business workflows, expose APIs, and coordinate product-specific capabilities.

## 4.1 Server Architecture Profile

```text
vngroc-ashari-server/
│
└── vngroc-ashari-server-standard/
    │
    ├── pom.xml
    │
    ├── ashari-server-boot/
    ├── ashari-server-core/
    ├── ashari-server-application/
    ├── ashari-server-domain/
    ├── ashari-server-configuration/
    ├── ashari-server-runtime/
    ├── ashari-server-lifecycle/
    ├── ashari-server-module/
    ├── ashari-server-deployment/
    │
    ├── ashari-server-gateway/
    ├── ashari-server-security/
    ├── ashari-server-user/
    ├── ashari-server-finance/
    ├── ashari-server-solana/
    ├── ashari-server-market/
    ├── ashari-server-trading/
    ├── ashari-server-dex/
    ├── ashari-server-portfolio/
    ├── ashari-server-risk/
    ├── ashari-server-notification/
    ├── ashari-server-analytics/
    ├── ashari-server-administration/
    ├── ashari-server-compliance/
    ├── ashari-server-billing/
    ├── ashari-server-reporting/
    └── ashari-server-support/
```

`standard` identifies the server architecture profile.

It is independent of the software release version and deployment environment.

### Server Architecture Responsibilities

| Module | Responsibility |
|---|---|
| Boot | Server entry point and initialization. |
| Core | Server-specific foundational abstractions. |
| Application | Application orchestration and use cases. |
| Domain | Business entities and domain rules. |
| Configuration | Server configuration. |
| Runtime | Server runtime integration. |
| Lifecycle | Startup and shutdown coordination. |
| Module | Server feature registration and composition. |
| Deployment | Server packaging and deployment. |

---

# 5. Server Gateway

```text
ashari-server-gateway/
│
├── gateway-api/
├── gateway-rest/
├── gateway-websocket/
├── gateway-admin/
├── gateway-internal/
├── gateway-public/
├── gateway-filter/
├── gateway-interceptor/
├── gateway-validation/
├── gateway-error/
├── gateway-documentation/
└── gateway-versioning/
```

Responsibilities:

- REST API endpoints.
- WebSocket endpoints.
- Public API exposure.
- Internal API exposure.
- Administrative APIs.
- Request validation.
- Request filtering.
- Request interception.
- Error handling.
- API documentation.
- API versioning.

Recommended technology: Spring Web MVC and WebSocket integrations.

---

# 6. Server Security

```text
ashari-server-security/
│
├── ashari-server-security-authentication/
├── ashari-server-security-authorization/
├── ashari-server-security-session/
├── ashari-server-security-account/
├── ashari-server-security-access/
├── ashari-server-security-policy/
├── ashari-server-security-audit/
├── ashari-server-security-mfa/
├── ashari-server-security-rate-limit/
└── ashari-server-security-fraud/
```

Responsibilities:

- Authentication.
- Authorization.
- Session management.
- Account protection.
- Access control.
- Security policy evaluation.
- Security auditing.
- Multi-factor authentication.
- Rate limiting.
- Suspicious activity detection.

The underlying cryptographic capabilities should be provided by the platform.

---

# 7. Server User Management

```text
ashari-server-user/
│
├── ashari-server-user-profile/
├── ashari-server-user-preference/
├── ashari-server-user-credential/
├── ashari-server-user-registration/
├── ashari-server-user-verification/
├── ashari-server-user-session/
├── ashari-server-user-account/
├── ashari-server-user-role/
├── ashari-server-user-permission/
└── ashari-server-user-activity/
```

Responsibilities:

- User registration.
- User profiles.
- User preferences.
- Credentials.
- Email verification.
- Account management.
- User sessions.
- Roles and permissions.
- User activity history.

---

# 8. Server Finance

```text
ashari-server-finance/
│
├── ashari-server-finance-account/
├── ashari-server-finance-wallet/
├── ashari-server-finance-asset/
├── ashari-server-finance-balance/
├── ashari-server-finance-portfolio/
├── ashari-server-finance-transaction/
├── ashari-server-finance-history/
├── ashari-server-finance-valuation/
├── ashari-server-finance-ledger/
└── ashari-server-finance-reconciliation/
```

Responsibilities:

- Financial account management.
- Wallet information.
- Asset management.
- Balance management.
- Portfolio management.
- Financial transaction records.
- Transaction history.
- Asset valuation.
- Financial ledger.
- Financial reconciliation.

Internal accounting records, on-chain balances, and displayed portfolio valuations must remain conceptually distinct.

---

# 9. Server Solana Integration

```text
ashari-server-solana/
│
├── ashari-solana-core/
├── ashari-solana-client/
├── ashari-solana-rpc/
├── ashari-solana-http/
├── ashari-solana-websocket/
├── ashari-solana-account/
├── ashari-solana-wallet/
├── ashari-solana-transaction/
├── ashari-solana-signature/
├── ashari-solana-confirmation/
├── ashari-solana-block/
├── ashari-solana-slot/
├── ashari-solana-program/
├── ashari-solana-token/
├── ashari-solana-token-2022/
├── ashari-solana-associated-token/
├── ashari-solana-fee/
├── ashari-solana-network/
├── ashari-solana-cluster/
├── ashari-solana-indexer/
└── ashari-solana-observability/
```

Responsibilities:

- Solana RPC communication.
- HTTP integration.
- WebSocket subscriptions.
- Account retrieval.
- Wallet address management.
- Transaction construction and submission.
- Signature verification.
- Transaction confirmation.
- Block and slot information.
- Program interaction.
- SPL Token integration.
- Token-2022 integration.
- Associated token accounts.
- Fee information.
- Cluster configuration.
- On-chain data indexing.
- Solana integration diagnostics.

Supported network configurations may include:

- Mainnet-Beta.
- Devnet.
- Testnet.

Provider-specific RPC implementations should be isolated behind reusable integration contracts.

---

# 10. Server Market Data

```text
ashari-server-market/
│
├── ashari-server-market-core/
├── ashari-server-market-provider/
├── ashari-server-market-data/
├── ashari-server-market-price/
├── ashari-server-market-chart/
├── ashari-server-market-candle/
├── ashari-server-market-history/
├── ashari-server-market-stream/
├── ashari-server-market-token/
├── ashari-server-market-discovery/
├── ashari-server-market-liquidity/
├── ashari-server-market-volume/
├── ashari-server-market-pair/
├── ashari-server-market-aggregator/
└── ashari-server-market-cache/
```

Responsibilities:

- Market data retrieval.
- Price information.
- Candlestick information.
- Historical market data.
- Market streaming.
- Token discovery.
- Liquidity information.
- Trading pair information.
- Market aggregation.
- Market data caching.

---

# 11. Server Trading Engine

```text
ashari-server-trading/
│
├── ashari-server-trading-core/
├── ashari-server-trading-order/
├── ashari-server-trading-execution/
├── ashari-server-trading-swap/
├── ashari-server-trading-routing/
├── ashari-server-trading-quote/
├── ashari-server-trading-slippage/
├── ashari-server-trading-fee/
├── ashari-server-trading-validation/
├── ashari-server-trading-simulation/
├── ashari-server-trading-history/
├── ashari-server-trading-strategy/
└── ashari-server-trading-reconciliation/
```

Responsibilities:

- Trading order management.
- Transaction execution.
- Token swaps.
- Trading routes.
- Quote calculation.
- Slippage calculations.
- Fee calculations.
- Trade validation.
- Transaction simulation.
- Trading history.
- Trading strategy execution.
- Execution reconciliation.

Trading domain logic should remain independent of specific Solana RPC and DEX providers.

---

# 12. Server DEX Integration

```text
ashari-server-dex/
│
├── ashari-server-dex-core/
├── ashari-server-dex-provider/
├── ashari-server-dex-jupiter/
├── ashari-server-dex-raydium/
├── ashari-server-dex-orca/
├── ashari-server-dex-pumpfun/
├── ashari-server-dex-quote/
├── ashari-server-dex-routing/
└── ashari-server-dex-liquidity/
```

Potential integrations:

- Jupiter.
- Raydium.
- Orca.
- Pump.fun.

These are potential integrations rather than mandatory dependencies.

Provider implementations should conform to shared DEX contracts.

---

# 13. Server Portfolio Management

```text
ashari-server-portfolio/
│
├── ashari-server-portfolio-core/
├── ashari-server-portfolio-account/
├── ashari-server-portfolio-asset/
├── ashari-server-portfolio-balance/
├── ashari-server-portfolio-allocation/
├── ashari-server-portfolio-valuation/
├── ashari-server-portfolio-performance/
├── ashari-server-portfolio-history/
├── ashari-server-portfolio-profit-loss/
└── ashari-server-portfolio-analytics/
```

Responsibilities:

- Portfolio accounts.
- Portfolio assets.
- Asset balances.
- Asset allocation.
- Portfolio valuation.
- Performance measurement.
- Portfolio history.
- Profit and loss calculations.
- Portfolio analytics.

---

# 14. Server Risk Management

```text
ashari-server-risk/
│
├── ashari-server-risk-core/
├── ashari-server-risk-assessment/
├── ashari-server-risk-exposure/
├── ashari-server-risk-concentration/
├── ashari-server-risk-liquidity/
├── ashari-server-risk-volatility/
├── ashari-server-risk-transaction/
├── ashari-server-risk-limit/
├── ashari-server-risk-alert/
└── ashari-server-risk-monitoring/
```

Responsibilities:

- Risk assessment.
- Asset exposure.
- Portfolio concentration.
- Liquidity assessment.
- Volatility monitoring.
- Transaction risk checks.
- Trading limits.
- Risk alerts.
- Risk monitoring.

---

# 15. Additional Server Components

| Component Family | Potential Modules and Responsibilities |
|---|---|
| Notification | Email, Push, In-App, Templates, Delivery, Preferences, History. |
| Analytics | Aggregation, Metrics, Performance, User Analytics. |
| Administration | Admin Core, User Administration, Configuration Management, Operations. |
| Compliance | KYC Integration, AML Integration, Transaction Screening, Compliance Reporting. |
| Billing | Billing Core, Subscriptions, Invoices, Payments, Entitlements. |
| Subscription | Plans, Feature Access, Usage, Quotas. |
| Audit | Audit Trails, Activity History, Security Events. |
| Search | Search API, Indexing, Query Processing. |
| Reporting | Financial Reports, Transaction Reports, Export. |
| API Management | API Keys, API Usage, API Quotas, API Access. |
| Referral | Referral, Affiliate, Rewards. |
| Promotion | Campaigns, Discounts, Promotions. |
| Support | Support Tickets, Customer Support, Issue Tracking. |
| Feature Management | Feature Flags, Rollout, Feature Entitlements. |
| Import/Export | Data Import, Data Export, Backup Export. |
| Workflow | Workflow Engine, Task Management, Process Execution. |
| Data Processing | Event Processing, Stream Processing, Batch Processing. |
| Intelligence | Market Analysis, Asset Analysis, Signal Generation. |

These components should be implemented when supported by actual product requirements.

---

# 16. Ashari Platform

**Maven Aggregator:** `vngroc-ashari-platform`

The platform provides reusable capabilities consumed by the Ashari client, server, and other product components.

```text
vngroc-ashari-platform/
│
├── ashari-platform-core/
├── ashari-platform-infrastructure/
├── ashari-platform-security/
├── ashari-platform-identity/
├── ashari-platform-tenancy/
├── ashari-platform-configuration/
├── ashari-platform-messaging/
├── ashari-platform-observability/
├── ashari-platform-integration/
├── ashari-platform-api/
├── ashari-platform-data/
├── ashari-platform-extension/
├── ashari-platform-automation/
├── ashari-platform-management/
├── ashari-platform-development/
└── ashari-platform-testing/
```

| Component | Responsibility |
|---|---|
| Core | Shared platform abstractions. |
| Infrastructure | Technical infrastructure capabilities. |
| Security | Shared security architecture. |
| Identity | Identity and principal management. |
| Tenancy | Multi-tenant capabilities. |
| Configuration | Shared configuration management. |
| Messaging | Platform messaging contracts and capabilities. |
| Observability | Monitoring and diagnostics. |
| Integration | External integration management. |
| API | Shared API contracts and conventions. |
| Data | Shared data models and contracts. |
| Extension | Plugin and extension mechanisms. |
| Automation | Platform automation. |
| Management | Platform administration. |
| Development | Developer tooling. |
| Testing | Shared testing capabilities. |

---

# 17. Ashari Platform Infrastructure

**Maven Aggregator:** `ashari-platform-infrastructure`

This is the technical foundation of the Ashari platform.

It provides reusable implementations and integration capabilities for data, networking, security, messaging, caching, storage, and other technical requirements.

## 17.1 Core Infrastructure

```text
ashari-platform-infrastructure/
│
├── ashari-infra-core/
├── ashari-infra-common/
├── ashari-infra-configuration/
├── ashari-infra-bootstrap/
├── ashari-infra-lifecycle/
├── ashari-infra-context/
├── ashari-infra-resource/
└── ashari-infra-runtime/
```

| Module | Responsibility |
|---|---|
| Core | Fundamental infrastructure contracts. |
| Common | Shared technical utilities. |
| Configuration | Configuration loading and properties. |
| Bootstrap | Infrastructure initialization. |
| Lifecycle | Startup and shutdown management. |
| Context | Execution and request context propagation. |
| Resource | Resource allocation and management. |
| Runtime | Runtime environment integrations. |

## 17.2 Data Infrastructure

```text
ashari-infra-data/
│
├── ashari-infra-data-core/
├── ashari-infra-data-access/
├── ashari-infra-data-source/
├── ashari-infra-data-transaction/
├── ashari-infra-data-mapping/
├── ashari-infra-data-migration/
├── ashari-infra-data-schema/
└── ashari-infra-data-audit/
```

Responsibilities:

- Data access contracts.
- Repository abstractions.
- Data source management.
- Transaction management.
- Data mapping.
- Database migrations.
- Schema management.
- Data auditing.

## 17.3 Persistence Infrastructure

```text
ashari-infra-persistence/
│
├── ashari-infra-persistence-jdbc/
├── ashari-infra-persistence-jooq/
├── ashari-infra-persistence-postgresql/
└── ashari-infra-persistence-redis/
```

Responsibilities:

- JDBC integration.
- jOOQ integration.
- PostgreSQL persistence.
- Redis persistence integration.

## 17.4 Database Infrastructure

```text
ashari-infra-database/
│
├── ashari-infra-database-postgresql/
├── ashari-infra-database-redis/
└── ashari-infra-database-management/
```

Responsibilities:

- Database provider integration.
- Database configuration.
- Database lifecycle management.
- Database administration integrations.

## 17.5 Networking Infrastructure

```text
ashari-infra-network/
│
├── ashari-infra-network-core/
├── ashari-infra-network-http/
├── ashari-infra-network-tcp/
├── ashari-infra-network-udp/
├── ashari-infra-network-websocket/
├── ashari-infra-network-connection/
├── ashari-infra-network-pool/
└── ashari-infra-network-proxy/
```

Responsibilities:

- Network communication.
- HTTP networking.
- TCP and UDP communication.
- WebSocket connections.
- Connection management.
- Connection pooling.
- Proxy integrations.

## 17.6 HTTP Infrastructure

```text
ashari-infra-http/
│
├── ashari-infra-http-client/
├── ashari-infra-http-server/
├── ashari-infra-http-rest/
├── ashari-infra-http-filter/
└── ashari-infra-http-interceptor/
```

Responsibilities:

- HTTP clients.
- HTTP servers.
- REST integrations.
- HTTP filters.
- HTTP interceptors.

## 17.7 Serialization Infrastructure

```text
ashari-infra-serialization/
│
├── ashari-infra-serialization-json/
├── ashari-infra-serialization-binary/
└── ashari-infra-serialization-protobuf/
```

Responsibilities:

- JSON serialization.
- Binary serialization.
- Protocol Buffers integration.

## 17.8 Messaging Infrastructure

```text
ashari-infra-messaging/
│
├── ashari-infra-messaging-core/
├── ashari-infra-messaging-event/
├── ashari-infra-messaging-publisher/
├── ashari-infra-messaging-consumer/
├── ashari-infra-messaging-queue/
├── ashari-infra-messaging-stream/
├── ashari-infra-messaging-scheduler/
├── ashari-infra-messaging-kafka/
├── ashari-infra-messaging-rabbitmq/
└── ashari-infra-messaging-inmemory/
```

Responsibilities:

- Event publishing.
- Event consumption.
- Message queues.
- Message streaming.
- Scheduling.
- Kafka integration.
- RabbitMQ integration.
- In-memory messaging.

## 17.9 Caching Infrastructure

```text
ashari-infra-cache/
│
├── ashari-infra-cache-core/
├── ashari-infra-cache-manager/
├── ashari-infra-cache-local/
├── ashari-infra-cache-distributed/
├── ashari-infra-cache-redis/
├── ashari-infra-cache-expiration/
└── ashari-infra-cache-invalidation/
```

Responsibilities:

- Local caching.
- Distributed caching.
- Cache management.
- Redis integration.
- Cache expiration.
- Cache invalidation.

## 17.10 Storage Infrastructure

```text
ashari-infra-storage/
│
├── ashari-infra-storage-core/
├── ashari-infra-storage-file/
├── ashari-infra-storage-object/
├── ashari-infra-storage-document/
├── ashari-infra-storage-temporary/
├── ashari-infra-storage-archive/
├── ashari-infra-storage-encryption/
└── ashari-infra-storage-s3/
```

Responsibilities:

- File storage.
- Object storage.
- Document storage.
- Temporary storage.
- Archive management.
- Storage encryption.
- S3-compatible integrations.

## 17.11 Security Infrastructure

```text
ashari-infra-security/
│
├── ashari-infra-security-core/
├── ashari-infra-security-cryptography/
├── ashari-infra-security-encryption/
├── ashari-infra-security-hashing/
├── ashari-infra-security-signature/
├── ashari-infra-security-certificate/
├── ashari-infra-security-keystore/
├── ashari-infra-security-secret/
├── ashari-infra-security-token/
├── ashari-infra-security-key-management/
└── ashari-infra-security-policy/
```

Responsibilities:

- Cryptographic primitives.
- Data encryption.
- Secure hashing.
- Digital signatures.
- Certificate management.
- Keystore integration.
- Secret management.
- Token primitives.
- Key lifecycle management.
- Security policy evaluation.

## 17.12 Observability Infrastructure

```text
ashari-infra-observability/
│
├── ashari-infra-observability-core/
├── ashari-infra-observability-logging/
├── ashari-infra-observability-metrics/
├── ashari-infra-observability-tracing/
├── ashari-infra-observability-health/
├── ashari-infra-observability-monitoring/
├── ashari-infra-observability-alerting/
├── ashari-infra-observability-audit/
└── ashari-infra-observability-exporter/
```

Potential integrations:

- SLF4J.
- Logback.
- Micrometer.
- OpenTelemetry.
- Prometheus.
- Grafana.

## 17.13 Additional Infrastructure Families

| Family | Potential Modules |
|---|---|
| Scheduling | Scheduler, Task Executor, Job Management, Distributed Locks. |
| Concurrency | Thread Management, Executors, Async Execution, Synchronization. |
| Resilience | Retry, Circuit Breaker, Timeout, Bulkhead, Rate Limiting. |
| Identity | Identity Provider Adapters, Identity Resolution, Principal Abstractions. |
| Tenancy | Tenant Context, Tenant Resolution, Tenant Routing. |
| Validation | Validation Engine, Constraints, Validation Adapters. |
| Localization | Locale Resolution, Translations, Timezone Handling. |
| Notification | Email, SMS, Push, In-App Adapters. |
| Document | PDF Generation, Conversion, Templates. |
| Reporting | Report Generation, Export, Formatting. |
| Search | Search Abstractions, Indexing, Query Adapters. |
| Rules | Rule Evaluation, Expression Processing. |
| Workflow | Workflow Execution, State Transitions, Orchestration. |
| Integration | External Service Connectors and Adapters. |
| Cloud | Cloud Resource Integrations and Providers. |
| Backup | Backup Orchestration and Restoration. |

---

# 18. Engineering and Quality Assurance

Engineering and testing capabilities should have independent ownership rather than being mixed into application business modules.

## 18.1 Testing

```text
vngroc-ashari-testing/
│
├── ashari-testing-core/
├── ashari-testing-unit/
├── ashari-testing-integration/
├── ashari-testing-contract/
├── ashari-testing-acceptance/
├── ashari-testing-performance/
├── ashari-testing-load/
├── ashari-testing-security/
├── ashari-testing-fixtures/
├── ashari-testing-mock/
└── ashari-testing-container/
```

Responsibilities:

- Unit testing.
- Integration testing.
- Contract testing.
- Acceptance testing.
- Performance testing.
- Load testing.
- Security testing.
- Test fixtures.
- Mock implementations.
- Container-based testing.

## 18.2 Development Tooling

```text
vngroc-ashari-development/
│
├── ashari-development-cli/
├── ashari-development-codegen/
├── ashari-development-validation/
├── ashari-development-documentation/
├── ashari-development-migration/
├── ashari-development-diagnostics/
└── ashari-development-build/
```

Responsibilities:

- Developer command-line tools.
- Code generation.
- Code and configuration validation.
- Documentation generation.
- Migration tooling.
- Diagnostics.
- Build automation.

## 18.3 Deployment and Distribution

```text
vngroc-ashari-deployment/
│
├── ashari-deployment-package/
├── ashari-deployment-installer/
├── ashari-deployment-launcher/
├── ashari-deployment-update/
├── ashari-deployment-version/
├── ashari-deployment-signing/
├── ashari-deployment-release/
├── ashari-deployment-monitoring/
└── ashari-deployment-configuration/
```

Responsibilities:

- Application packaging.
- Native installers.
- Application launchers.
- Software updates.
- Version management.
- Release signing.
- Release management.
- Deployment monitoring.
- Deployment configuration.

---

# 19. Dependency Architecture

The architecture should enforce clear dependency boundaries.

## 19.1 General Dependency Direction

```text
              ASHARI PLATFORM
                     │
          ┌──────────┼──────────┐
          │          │          │
     Infrastructure Security Observability
          │          │          │
          └──────────┼──────────┘
                     │
              ASHARI SERVER
                     │
             Application Services
                     │
                ASHARI CLIENT
```

This is a conceptual architecture. Actual dependencies must be defined by module contracts and runtime responsibilities.

## 19.2 Dependency Rules

1. Platform infrastructure must not depend on Ashari server business modules.
2. Server domain must not depend on database implementations.
3. Server application should depend on domain abstractions and application contracts.
4. Infrastructure adapters should implement application-facing interfaces.
5. Boot should compose the application, infrastructure, and runtime.
6. Client UI should not directly depend on server implementation modules.
7. Solana provider integrations should not dictate the trading domain architecture.
8. Shared platform modules should avoid product-specific business logic.
9. External integrations should be isolated behind defined boundaries.
10. Modules should have explicit responsibilities and avoid circular dependencies.

## 19.3 Conceptual Trading Dependency

```text
ashari-server-trading
          │
          ▼
Trading Application Contracts
          │
          ▼
Trading Domain
          │
          ▼
Trading Execution Ports
          ▲
          │
ashari-server-dex-jupiter
          │
          ▼
ashari-server-solana
          │
          ▼
ashari-platform-infrastructure
```

The actual Maven dependency graph should follow the defined interfaces and implementation boundaries.

---

# 20. Maven Architecture and Naming Conventions

## 20.1 Maven Packaging

Use Maven packaging according to each module's responsibility.

| Packaging | Responsibility |
|---|---|
| `pom` | Aggregator and/or parent POM. |
| `jar` | Reusable Java library or application module. |
| `war` | Web application archive when required. |

A JAR module can have its own child modules if it is also configured as an aggregator. However, aggregator POMs should generally use `pom` packaging.

## 20.2 Parent POM vs Aggregator POM

| Concept | Responsibility |
|---|---|
| Parent POM | Inheritance of properties, dependency management, and plugin management. |
| Aggregator POM | Groups modules into a Maven reactor. |
| Parent + Aggregator | Performs both responsibilities. |

These are separate Maven concepts. A project can inherit from a parent without being aggregated by it, and a module can be aggregated without inheriting from the aggregator.

## 20.3 Naming Convention

| Prefix | Responsibility |
|---|---|
| `vngroc-ashari-*` | Product-level Maven components. |
| `ashari-platform-*` | Shared platform capabilities. |
| `ashari-infra-*` | Technical infrastructure components. |
| `ashari-server-*` | Backend server components. |
| `ashari-client-*` | Desktop client components. |
| `ashari-ui-*` | User interface components. |
| `ashari-testing-*` | Testing components. |
| `ashari-development-*` | Developer tooling. |
| `ashari-deployment-*` | Deployment and distribution. |

## 20.4 Server Architecture Identification

Recommended identifier:

```text
vngroc-ashari-server-standard
```

The architecture profile identifies the server architecture.

Keep these concepts independent:

| Concept | Example |
|---|---|
| Architecture Profile | `standard` |
| Product Version | `1.0.0` |
| Deployment Environment | `production` |
| Operating System | Linux |
| Processor Architecture | x64 |

Software version changes do not automatically require a new architecture profile.

---

# 21. Implementation Roadmap

The complete architecture is a long-term component inventory. Not every module should be created immediately.

Implementation should proceed according to actual product requirements.

## Stage 1 — Foundation

Establish the minimum architecture needed for a functioning Ashari product.

### Platform

- Platform Core.
- Platform Infrastructure.
- Infrastructure Core.
- Configuration.
- Data Access.
- Persistence.
- PostgreSQL.
- jOOQ.
- Database Migration.
- Networking.
- HTTP.
- Security Foundations.
- Observability.

### Server

- Server Boot.
- Server Core.
- Server Application.
- Server Domain.
- Server Configuration.
- Server Gateway.
- Server Security Foundations.
- Server User.
- Server Finance Foundations.
- Server Solana RPC.

### Client

- Client Boot.
- Client Application.
- Client Core.
- Client Configuration.
- Client UI Core.
- Client UI Shell.
- Client UI Layout.
- Authentication UI.
- Finance Dashboard.

### Engineering

- Unit Testing.
- Integration Testing.
- Build Configuration.
- Basic Deployment Packaging.

## Stage 2 — Product Capabilities

Develop Ashari's primary trading functionality.

- Wallet Integration.
- Market Data.
- Token Discovery.
- Trading Engine.
- DEX Integrations.
- Portfolio Management.
- Transaction Management.
- Notifications.
- Risk Management.
- Analytics.
- Trading UI.
- Market UI.
- Automated Testing.

## Stage 3 — Production Expansion

Expand the product's operational capabilities.

- Distributed Messaging.
- Distributed Caching.
- Advanced Monitoring.
- Compliance Integrations.
- Billing and Subscriptions.
- Enterprise Administration.
- Advanced Security.
- Disaster Recovery.
- Automated Deployment.
- Advanced Reporting.
- Horizontal Scaling.
- Operational Automation.

---

# 22. Component Creation Guidelines

Not every component listed in this specification needs to become an independent Maven module.

A component should become an independent module when it has a meaningful reason to exist independently.

Recommended criteria:

1. It has a clearly defined responsibility.
2. It has a meaningful dependency boundary.
3. It contains reusable functionality.
4. It requires independent testing.
5. It needs independent versioning or distribution.
6. It is consumed by multiple modules.
7. It has a sufficiently distinct implementation lifecycle.

A component can initially exist as a package inside an existing module and become a separate Maven module when its boundaries justify the separation.

Avoid creating empty Maven modules simply to make the architecture appear larger.

---

# 23. Final Architectural Direction

Ashari should maintain three primary architectural boundaries:

| Component | Primary Responsibility |
|---|---|
| Client | User-facing desktop application. |
| Server | Backend application and business execution. |
| Platform | Shared technical and infrastructure capabilities. |

The platform provides reusable capabilities.

The server implements product-specific backend services.

The client provides the desktop user experience.

The engineering, testing, development, and deployment components support the product lifecycle.

## Architectural Principle

> **Products contain applications and platforms. Platforms provide reusable capabilities. Applications consume those capabilities.**

This principle should guide future Vangelroc product architecture as additional products and platforms are developed.

---

**Organization:** Vangelroc  
**Product:** Ashari  
**Document:** Product Architecture and Component Structure  
**Document Type:** Technical Architecture Specification  
**Architecture Status:** Proposed  
**Version:** 1.0.0  
**Primary Architecture:** Modular Multi-Platform Application Architecture