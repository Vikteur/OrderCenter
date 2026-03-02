#!/bin/bash
# Reads the OpenAPI contract from the project root and optionally lists generated files for a capability.
# Usage: ./fetch-contract.sh [capability]
# Example: ./fetch-contract.sh therapeutic-relation

CAPABILITY=${1:-""}

# Resolve project root (two levels up from this script's location)
SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
PROJECT_ROOT="$(cd "$SCRIPT_DIR/../../../.." && pwd)"

OPENAPI_FILE="$PROJECT_ROOT/openapi.yaml"

if [ ! -f "$OPENAPI_FILE" ]; then
    echo "ERROR: OpenAPI contract not found at $OPENAPI_FILE" >&2
    exit 1
fi

echo "=== Reading OpenAPI contract from project root ==="
cat "$OPENAPI_FILE"

if [ -n "$CAPABILITY" ]; then
    echo ""
    echo "=== Generated API interfaces for: $CAPABILITY ==="
    find . -path "*/target/generated-sources/openapi*" -name "*Api.java" | grep -i "$CAPABILITY"

    echo ""
    echo "=== Generated DTOs for: $CAPABILITY ==="
    find . -path "*/target/generated-sources/openapi*" -name "*DTO.java" | grep -i "$CAPABILITY"
fi
