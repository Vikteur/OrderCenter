````markdown
# Code Review Patterns — Quick Reference

## Top anti-patterns to catch

### Entity created outside its Factory
```java
// ❌ Bad — bypasses validation
var entity = new <Entity>(request);

// ✅ Good
var creation = factory.create(request);
if (creation.getNotification().hasErrors()) return creation.getNotification();
```

### Throwing instead of collecting validation errors
```java
// ❌ Bad
throw new IllegalArgumentException("<Entity>.name is blank");

// ✅ Good
StringValidator.notBlank("<Entity>.name", name, notification);
```

### Spring in domain or usecase
```java
// ❌ Bad
@Service public class <Entity>Factory { ... }

// ✅ Good — plain Java, wired via BeanConfig in adapter
public class <Entity>Factory { ... }
```

### DTOs crossing layer boundaries
```java
// ❌ Bad — DTO passed to use case
useCase.execute(dto);

// ✅ Good
useCase.execute(Domain<Entity>Request.builder()...build());
```

## Severity guide
🔴 Critical — layer violations, skipped validation, missing Factory  
🟡 Warning — wrong annotations, DTO leaking, bad method name  
🟢 Suggestion — test naming, Object Mother, style
````
