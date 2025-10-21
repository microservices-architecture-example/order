package store.order;

import lombok.Builder;
import store.product.ProductOut;

@Builder
public record ItemOut(
    String id,
    ProductOut product,
    Integer quantity,
    Double total
) {}
