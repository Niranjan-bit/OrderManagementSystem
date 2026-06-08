package P1.OrderManagementSys.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor

public class ProductResponse {
    

    private Long productId;
    private String partName;
    private String description;
    private Integer quantity;
    private Double price;
    
}
