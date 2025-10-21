package store.order;

import java.util.List;

import lombok.Builder;

@Builder
public record OrderOut(
    String id,
    String date,
    List<ItemOut> items,
    Double total
) {
    
}