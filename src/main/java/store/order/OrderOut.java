package store.order;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import java.util.List;

@Builder
public record OrderOut(
    String id,
    String date,
    @JsonInclude(JsonInclude.Include.NON_NULL)
    List<OrderItemOut> items,
    Double total) {
}