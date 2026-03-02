```skill
---
name: code-reviewer
description: Use after writing or modifying code, or when a code review is explicitly requested.
---

# Code Reviewer

Run `git diff HEAD`, read each changed file, then check:

- [ ] Entity constructor is **package-private** — only the Factory instantiates entities
- [ ] `validate()` uses `Notification`, never throws
- [ ] No Spring in domain or usecase modules
- [ ] Use case has a single `execute()`, returns `Notification` or domain type
- [ ] Repository interface is in `-usecase`, not `-adapter`
- [ ] Controller implements the generated `*Api` interface
- [ ] Test names: `given*_when*_then*`, `@MockitoBean` not `@MockBean`

🔴 Critical — layer violations, missing validation  
🟡 Warning — wrong annotations, bad test names  
🟢 Suggestion — style, Object Mother
```
