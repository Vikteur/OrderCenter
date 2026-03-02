````markdown
# Domain Layer Patterns — Key Rules

## Entity setup
```java
// ❌ Bad — @Builder makes constructor public; @Component adds Spring dependency
@Builder @Component
public class <Entity> { ... }

// ✅ Good — only these three Lombok annotations
@Getter @EqualsAndHashCode @ToString
public class <Entity> { ... }
```

## Constructor — package-private only
```java
// ❌ Bad — any class can bypass the factory
public <Entity>(Create<Entity>Request request) { ... }

// ✅ Good — only the factory (same package) can call this
<Entity>(Create<Entity>Request request) { ... }
```

## validate() — collect, never throw
```java
// ❌ Bad
if (StringUtils.isBlank(name)) throw new IllegalArgumentException("<Entity>.name is required");

// ✅ Good
public Notification validate() {
    var n = new Notification();
    StringValidator.notBlank("<Entity>.name", name, n);
    ObjectValidator.notNull("<Entity>.type", type, n);
    return n;
}
```

## Factory — create first, then validate
```java
// ✅ Good
public Creation<<Entity>> create(Create<Entity>Request request) {
    var entity = new <Entity>(request); // create unconditionally
    return Creation.of(entity, entity.validate());
}
```
````
