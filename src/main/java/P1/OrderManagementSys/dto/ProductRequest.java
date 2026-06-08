package P1.OrderManagementSys.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class ProductRequest {

    private String partName;
    private String description;
    private Integer quantity;
    private Double price;
}
