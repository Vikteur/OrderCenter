#!/bin/bash
# Gathers context for code review (Java/Maven/Clean Architecture project)

BLUE='\033[0;34m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m'

echo -e "${BLUE}=== Code Review ===${NC}\n"

if ! command -v git &> /dev/null; then
    echo "Error: git is not installed"; exit 1
fi
if ! git rev-parse --git-dir > /dev/null 2>&1; then
    echo "Error: Not in a git repository"; exit 1
fi

echo -e "${GREEN}Branch:${NC} $(git branch --show-current)"
echo -e "${GREEN}Status:${NC}"
git status --short

echo ""
echo -e "${GREEN}Changed files (vs main):${NC}"
git diff main...HEAD --name-status 2>/dev/null || git diff --name-status

echo ""
echo -e "${GREEN}Diff:${NC}"
git diff main...HEAD --unified=3 2>/dev/null || git diff --unified=3

echo ""
echo -e "${YELLOW}=== Project-Specific Checklist ===${NC}"

echo ""
echo -e "${YELLOW}Domain Layer:${NC}"
echo "  ☐ Entity constructor is package-private (not public)"
echo "  ☐ validate() returns Notification, does not throw"
echo "  ☐ Error messages follow: \"Field 'Xxx.field' should not ...\""
echo "  ☐ No Spring annotations (@Component, @Service) in domain"
echo "  ☐ Request objects use @Builder and are immutable"

echo ""
echo -e "${YELLOW}Use Case Layer:${NC}"
echo "  ☐ Single execute() method"
echo "  ☐ Early return on notification.hasErrors()"
echo "  ☐ Returns Notification or domain type (not ResponseEntity)"
echo "  ☐ Repository interface is in -usecase, not -adapter or -domain"

echo ""
echo -e "${YELLOW}Adapter Layer:${NC}"
echo "  ☐ Controller implements generated API interface"
echo "  ☐ @PreAuthorize present"
echo "  ☐ @LogUser(action = \"...\") on each controller method"
echo "  ☐ Sensitive fields decrypted before passing to use case"
echo "  ☐ Sensitive fields encrypted before returning in response"
echo "  ☐ notification.hasErrors() → 400 BAD REQUEST"

echo ""
echo -e "${YELLOW}Testing:${NC}"
echo "  ☐ Test names: givenXxx_whenYyy_thenZzz()"
echo "  ☐ @MockitoBean used (not deprecated @MockBean)"
echo "  ☐ @ParameterizedTest + @NullSource for blank/null validation"
echo "  ☐ AssertJ .extracting().containsExactly() for multi-field assertions"
echo "  ☐ ArgumentCaptor used to verify use case input"
echo "  ☐ Object Mothers used for test data"

echo ""
echo -e "${YELLOW}Security:${NC}"
echo "  ☐ No plaintext sensitive fields in logs or responses"
echo "  ☐ No hardcoded secrets or credentials"
echo "  ☐ No new dependencies added without approval"
