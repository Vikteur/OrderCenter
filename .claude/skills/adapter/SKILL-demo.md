````skill
---
name: adapter
description: Use when creating or reviewing controllers, repository implementations, or bean configs.
---

# Adapter Layer — Spring lives here, no business logic

```java
@RequiredArgsConstructor
@Controller
public class OrderController implements OrderApi { // implement generated interface, never @RequestMapping
    private final GetAllOrdersUseCase getAllOrdersUseCase;
    private final CreateOrderUseCase createOrderUseCase;
    private final OrderMapper mapper;

    @Override @ResponseBody
    public ResponseEntity<List<OrderDTO>> getOrders() {
        return ResponseEntity.ok(mapper.map(getAllOrdersUseCase.execute()));
    }

    @Override @ResponseBody
    public ResponseEntity<Void> createOrder(CreateOrderDTO dto) {
        var notification = createOrderUseCase.execute(mapper.map(dto));
        if (notification.hasErrors()) return ResponseEntity.badRequest().build();
        return ResponseEntity.status(201).build();
    }
}

@Repository @RequiredArgsConstructor
public class DefaultOrderRepository implements OrderRepository { // Default prefix, pure delegation
    private final OrderExternalGateway gateway;
    public List<Order> getAll() { return gateway.getAll(); }
    public void save(Order order) { gateway.save(order); }
}
```

- Never pass DTOs to use cases — map to a domain request first
- Tests: `@WebMvcTest` + `@MockitoBean` (not `@MockBean`)
````
