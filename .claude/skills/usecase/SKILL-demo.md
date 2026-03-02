````skill
---
name: usecase
description: Use when creating or reviewing use case classes or repository interfaces.
---

# UseCase Layer — No Spring, one `execute()` method

```java
@RequiredArgsConstructor // only annotation allowed
public class CreateOrderUseCase {
    private final OrderFactory factory;
    private final OrderRepository repository; // interface defined here, implemented in adapter

    public Notification execute(CreateOrderRequest request) {
        var creation = factory.create(request);
        if (creation.getNotification().hasErrors()) return creation.getNotification(); // fail fast
        repository.save(creation.getValue());
        return Notification.empty();
    }
}

@RequiredArgsConstructor
public class GetAllOrdersUseCase {
    private final OrderRepository repository;

    public List<Order> execute() {
        return repository.getAll();
    }
}
```

- Mutations return `Notification`, queries return domain type
- Tests: `@ExtendWith(MockitoExtension.class)`, `verifyNoInteractions(repository)` on failure
````
