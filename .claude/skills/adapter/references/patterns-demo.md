````markdown
# Adapter Layer Patterns — Key Rules

## Controller — implement generated interface, no @RequestMapping
```java
// ❌ Bad — defines own routes
@RestController
@RequestMapping("/api/entity")
public class <Entity>Controller {
    @GetMapping
    public ResponseEntity<List<<Entity>DTO>> get() { ... }
}

// ✅ Good
@RequiredArgsConstructor @Controller
public class <Entity>Controller implements <Entity>Api {
    @Override @ResponseBody
    public ResponseEntity<List<<Entity>DTO>> getAll() { ... }
}
```

## Controller — map DTO → domain request before calling use case
```java
// ❌ Bad — DTO crosses the layer boundary
useCase.execute(dto);

// ✅ Good
var request = Delete<Entity>Request.builder()
        .type(dto.getType())
        .build();
useCase.execute(request);
```

## Repository — Default prefix, pure delegation
```java
// ✅ Good
@Repository @RequiredArgsConstructor
public class Default<Entity>Repository implements <Entity>Repository {
    private final <Entity>ExternalGateway gateway;
    public List<<Entity>> getAll() { return gateway.getAll(); }
}
```

## Tests
- Controller: `@WebMvcTest` + `@MockitoBean` (not `@MockBean`)
- Repository: plain unit test, mock the gateway
````
