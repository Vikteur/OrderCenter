````skill
---
name: domain
description: Use when creating or reviewing domain layer classes — entities, factories, or create requests.
---

# Domain Layer — No Spring, pure Java

```java
@Getter @EqualsAndHashCode
public class Order {
    private final UUID id;
    private final String name;
    private final String description;

    Order(CreateOrderRequest request) { // package-private constructor
        this.id = UUID.randomUUID();
        this.name = request.getName();
        this.description = request.getDescription();
    }

    Notification validate() {
        var n = new Notification();
        StringValidator.notBlank("Order.name", name, n);
        StringValidator.notBlank("Order.description", description, n);
        return n; // collect ALL errors, never throw
    }
}

public class OrderFactory {
    public Creation<Order> create(CreateOrderRequest request) {
        var order = new Order(request); // always create first, then validate
        return Creation.of(order, order.validate());
    }
}
```

- Request object: `@Builder @Getter` record/class, no logic
- Tests: `given*_when*_then*`, AssertJ, Object Mother
````
