````markdown
# UseCase Layer Patterns — Key Rules

## Class setup — only @RequiredArgsConstructor
```java
// ❌ Bad — no Spring stereotypes in use cases
@Service @RequiredArgsConstructor
public class Get<Entity>UseCase { ... }

// ✅ Good
@RequiredArgsConstructor
public class Get<Entity>UseCase {
    private final <Entity>Repository repository;
    public List<<Entity>> execute() { return repository.getAll(); }
}
```

## Single execute() method
```java
// ❌ Bad — two public methods
public class Create<Entity>UseCase {
    public Notification execute(Create<Entity>Request r) { ... }
    public void notifyUser(String email) { ... } // wrong
}

// ✅ Good — additional logic is private
public class Create<Entity>UseCase {
    public Notification execute(Create<Entity>Request r) {
        ...
        notifyUser(r.getEmail());
        return Notification.empty();
    }
    private void notifyUser(String email) { ... }
}
```

## Notification guard — fail fast
```java
// ❌ Bad — proceeds after validation failure
var creation = factory.create(request);
repository.save(creation.getValue()); // NPE or invalid state!

// ✅ Good
var creation = factory.create(request);
if (creation.getNotification().hasErrors()) return creation.getNotification();
repository.save(creation.getValue());
return Notification.empty();
```

## Return types
- Mutations → `Notification`
- Queries → domain type (e.g. `List<<Entity>>`)
- Never `return null;` or `return new Notification();` → use `Notification.empty()`
````
