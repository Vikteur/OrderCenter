#!/bin/bash
# Fetches the OpenAPI contract and optionally lists generated files for a capability.
# Usage: ./fetch-contract.sh [capability]
# Example: ./fetch-contract.sh widget

CAPABILITY=${1:-""}

echo "=== Fetching OpenAPI contract ==="
gh api "repos/{org}/{project}-api-contracts/contents/{project}-openapi.yaml" \
    --jq '.content' | base64 -d

if [ -n "$CAPABILITY" ]; then
    echo ""
    echo "=== Generated API interfaces for: $CAPABILITY ==="
    find . -path "*/target/generated-sources/openapi*" -name "*Api.java" | grep -i "$CAPABILITY"

    echo ""
    echo "=== Generated DTOs for: $CAPABILITY ==="
    find . -path "*/target/generated-sources/openapi*" -name "*DTO.java" | grep -i "$CAPABILITY"
fi
