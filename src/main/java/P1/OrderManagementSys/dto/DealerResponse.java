package P1.OrderManagementSys.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor

public class DealerResponse {

    private Long dealerId;
    private String name;
    private String email;
    private String address;
    
}
