````skill
---
name: openapi-contract
description: Use before implementing any endpoint, DTO, or controller change. The contract is the single source of truth.
---

# OpenAPI Contract

1. **Read** the contract from `openapi.yaml` in the project root and read the relevant `paths` + `components/schemas`
2. **Find generated files** in `target/generated-sources/openapi` — never create DTOs manually
3. **Implement** the generated `*Api` interface in the controller — never use `@RequestMapping`
4. **If the endpoint doesn't exist yet**: write a `contract-proposal.yaml` and stop — don't implement until the contract is updated and sources are regenerated
````
