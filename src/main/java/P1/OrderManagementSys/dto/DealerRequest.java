// dto is responsible for Data entering/leaving the API

package P1.OrderManagementSys.dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DealerRequest {

    private String name;
    private String email;
    private String address;
    
}
