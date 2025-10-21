package store.order;

import lombok.Builder;

@Builder
public record ItemIn(
    String productId, 
    Integer quantity
) {}