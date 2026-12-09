
# Ashari — Development Milestones

> Organization: Vangelroc
>
> Product: Ashari
>
> Project Type: Solana-Powered Desktop Trading Application
>
> Technology: Java, JavaFX, Spring, Maven, Solana
>
> Document Status: Proposed
>
> Planning Duration: 12 Months

---

## 1. Overview

Ashari is a Solana-powered desktop trading application being developed under Vangelroc.

The project aims to establish a modular, extensible, and maintainable desktop application architecture with Java-based application components and integrated Solana blockchain capabilities.

This document defines the proposed development milestones, implementation objectives, expected deliverables, acceptance criteria, and verification requirements.

The milestone structure serves as a foundation for:

- Technical development planning.
- Grant application preparation.
- Project progress monitoring.
- Deliverable verification.
- Financial accountability.
- Development transparency.

## 2. Project Objectives

The primary development objectives are:

1. Establish a functional Java desktop application.
2. Implement a modular application architecture.
3. Integrate Spring application management.
4. Establish reliable Solana RPC connectivity.
5. Implement foundational wallet and account interactions.
6. Develop transaction construction and submission capabilities.
7. Implement the initial trading application interface.
8. Provide documented and reusable Solana integration components where appropriate.
9. Establish automated testing and release procedures.

## 3. Proposed Development Timeline

| Milestone | Duration | Primary Objective |
|---|---|---|
| M1 | Months 1–2 | Application Foundation |
| M2 | Months 3–4 | Solana Integration |
| M3 | Months 5–7 | Wallet and Transaction Infrastructure |
| M4 | Months 8–10 | Trading Application Implementation |
| M5 | Months 11–12 | Testing, Documentation and Initial Release |

The timeline is a planning estimate and is subject to revision based on implementation progress and the final grant agreement.

---

# 4. Development Milestones

## MILESTONE 1 — Application Foundation

### Objective

Establish the foundational application architecture and implement a functional desktop application bootstrap.

### Scope of Work

- Complete Maven multi-module organization.
- Establish JavaFX application initialization.
- Establish Spring application initialization.
- Implement application configuration management.
- Establish module boundaries and dependency management.
- Implement logging and exception handling.
- Establish application lifecycle management.
- Implement the initial application interface.

### Expected Deliverables

| ID | Deliverable |
|---|---|
| M1-D01 | Functional Maven multi-module project |
| M1-D02 | Working JavaFX desktop bootstrap |
| M1-D03 | Spring application context initialization |
| M1-D04 | Configuration management implementation |
| M1-D05 | Initial desktop application interface |
| M1-D06 | Architecture documentation |
| M1-D07 | Initial automated tests |

### Acceptance Criteria

- The application builds successfully.
- The desktop application launches successfully.
- Spring-managed components initialize correctly.
- Configuration values can be loaded from supported configuration sources.
- Module dependencies follow the documented architecture.
- Initial automated tests pass.
- Build and launch instructions are documented.

### Verification Evidence

- GitHub repository.
- Maven build logs.
- Application screenshots.
- Application startup logs.
- Automated test reports.
- Architecture documentation.

---

## MILESTONE 2 — Solana Integration Foundation

### Objective

Establish reliable communication between Ashari and the Solana blockchain through RPC infrastructure.

### Scope of Work

- Implement Solana RPC client integration.
- Establish Solana Devnet connectivity.
- Implement JSON-RPC request handling.
- Implement response deserialization.
- Implement structured RPC error handling.
- Implement request timeout management.
- Implement connection and request logging.
- Implement RPC connectivity checks.

### Expected Deliverables

| ID | Deliverable |
|---|---|
| M2-D01 | Solana RPC client |
| M2-D02 | HTTP transport implementation |
| M2-D03 | JSON-RPC request and response handling |
| M2-D04 | RPC error handling |
| M2-D05 | Devnet connectivity verification |
| M2-D06 | RPC integration tests |
| M2-D07 | Solana integration documentation |

### Acceptance Criteria

- Ashari can connect to Solana Devnet.
- RPC requests can be constructed and submitted.
- Responses can be parsed into application-level objects.
- RPC errors are handled consistently.
- Network failures and timeouts are handled.
- Integration tests demonstrate successful RPC communication.

### Verification Evidence

- RPC request and response examples.
- Integration test reports.
- Devnet connectivity logs.
- Source code.
- Technical documentation.

---

## MILESTONE 3 — Wallet and Transaction Infrastructure

### Objective

Implement foundational wallet-related and transaction-processing capabilities.

### Scope of Work

- Implement wallet connection abstractions.
- Implement public key representation and validation.
- Implement account information retrieval.
- Implement SOL balance retrieval.
- Implement transaction construction.
- Implement transaction serialization.
- Implement transaction submission.
- Implement transaction signature tracking.
- Implement confirmation-status retrieval.
- Establish wallet security boundaries.

### Expected Deliverables

| ID | Deliverable |
|---|---|
| M3-D01 | Wallet integration abstraction |
| M3-D02 | Public key handling |
| M3-D03 | Account information retrieval |
| M3-D04 | SOL balance retrieval |
| M3-D05 | Transaction construction |
| M3-D06 | Transaction submission |
| M3-D07 | Transaction confirmation handling |
| M3-D08 | Wallet and transaction tests |
| M3-D09 | Security documentation |

### Acceptance Criteria

- Account information can be retrieved through Solana RPC.
- SOL balances can be retrieved and displayed.
- Transactions can be constructed correctly.
- Transactions can be submitted through the selected integration.
- Transaction signatures can be tracked.
- Confirmation status can be retrieved.
- Signing authority remains under the user's control.
- Private keys and seed phrases are not transmitted to application servers.

### Verification Evidence

- Devnet account information.
- Transaction submission logs.
- Transaction signatures.
- Confirmation results.
- Automated integration tests.
- Security documentation.

---

## MILESTONE 4 — Trading Application Implementation

### Objective

Develop the initial functional Ashari trading application interface and connect its components to the underlying Solana integration infrastructure.

### Scope of Work

- Implement authentication and application session management where applicable.
- Implement finance application layout.
- Implement dashboard.
- Implement wallet overview.
- Implement portfolio overview.
- Implement transaction history.
- Implement token information presentation.
- Implement initial trading workflows.
- Integrate trading-related Solana services.
- Implement application-level error handling.

### Expected Deliverables

| ID | Deliverable |
|---|---|
| M4-D01 | Functional application dashboard |
| M4-D02 | Wallet overview |
| M4-D03 | Portfolio overview |
| M4-D04 | Transaction history |
| M4-D05 | Token information interface |
| M4-D06 | Initial trading workflow |
| M4-D07 | Solana service integration |
| M4-D08 | User interface tests |
| M4-D09 | Functional prototype |

### Acceptance Criteria

- The application provides a usable desktop interface.
- Wallet information is displayed correctly.
- Account and transaction information can be retrieved.
- Trading workflows perform their documented operations.
- Transaction states are presented accurately.
- Errors are communicated to users.
- The prototype can be demonstrated using Devnet.

### Verification Evidence

- Application screenshots.
- Demonstration recordings.
- Functional test reports.
- Devnet transaction references.
- Source code.
- User documentation.

---

## MILESTONE 5 — Testing, Documentation and Initial Release

### Objective

Prepare Ashari for an initial documented and testable release.

### Scope of Work

- Complete integration testing.
- Complete critical application tests.
- Review security boundaries.
- Review error handling.
- Improve application stability.
- Establish release configuration.
- Prepare installation and execution instructions.
- Complete developer documentation.
- Publish appropriate open-source components.
- Prepare final milestone report.

### Expected Deliverables

| ID | Deliverable |
|---|---|
| M5-D01 | Automated test suite |
| M5-D02 | Integration test report |
| M5-D03 | Security review documentation |
| M5-D04 | Release configuration |
| M5-D05 | Installation instructions |
| M5-D06 | Developer documentation |
| M5-D07 | Initial application release |
| M5-D08 | Final milestone report |

### Acceptance Criteria

- Critical application workflows pass testing.
- Solana integration tests pass.
- Installation and execution instructions are available.
- Security limitations are documented.
- Release artifacts are reproducible.
- Applicable open-source components are published under their declared licenses.
- Final deliverables are documented and verifiable.

### Verification Evidence

- GitHub release.
- Build artifacts.
- Automated test reports.
- Documentation.
- Application demonstration.
- Final milestone report.

---

# 5. Milestone Dependencies

The proposed implementation sequence follows these dependencies:

```text
MILESTONE 1
Application Foundation
       |
       v
MILESTONE 2
Solana Integration
       |
       v
MILESTONE 3
Wallet and Transaction Infrastructure
       |
       v
MILESTONE 4
Trading Application
       |
       v
MILESTONE 5
Testing and Initial Release
```

Documentation, testing, and certain infrastructure activities may proceed concurrently.

# 6. Progress Tracking

Each milestone must have an explicit development status.

| Status | Meaning |
|---|---|
| NOT_STARTED | Work has not started |
| IN_PROGRESS | Implementation is ongoing |
| BLOCKED | Work is blocked by a dependency |
| UNDER_REVIEW | Deliverables are awaiting review |
| COMPLETED | Acceptance criteria are satisfied |

A milestone must not be marked COMPLETED merely because its source files have been committed.

Completion requires verifiable implementation and acceptance evidence.

# 7. Progress Reporting

For each milestone, maintain:

- Milestone objective.
- Completed deliverables.
- Outstanding deliverables.
- Technical challenges.
- GitHub commits and pull requests.
- Test results.
- Demonstration evidence.
- Budget utilization.
- Remaining work.

# 8. Scope Management

Changes to milestone scope must be documented.

Substantial changes involving:

- Technical architecture.
- Deliverable definitions.
- Budget allocation.
- Development duration.
- Public-good commitments.

Must be reviewed and documented before being treated as approved project changes.

# 9. Public-Good Contribution

Ashari is intended to be a commercial Solana-powered application.

The project must separately identify its contributions to the wider Solana ecosystem.

Potential contributions include:

- Reusable Solana integration components.
- RPC integration examples.
- Developer documentation.
- Integration guides.
- Testing examples.
- Open-source infrastructure where appropriate.

The actual public-good deliverables and licensing arrangements must be explicitly defined in the final grant proposal.

# 10. Important Notice

This document represents a proposed development plan.

It does not represent an approved Solana Foundation grant, a funding commitment, or an agreement concerning milestone acceptance.

Official deliverables, funding amounts, reporting requirements, and schedules are subject to evaluation and agreement with the funding provider.

---

**Organization:** Vangelroc

**Product:** Ashari

**Document:** Development Milestones

**Status:** Proposed
