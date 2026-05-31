
package P1.OrderManagementSys.service;

import java.util.List;

import P1.OrderManagementSys.dto.DealerRequest;
import P1.OrderManagementSys.dto.DealerResponse;

public interface DealerService {

    DealerResponse createDealer(DealerRequest request);
    List<DealerResponse> getAllDealers();
    DealerResponse getDealerById(Long id);
    void deleteDealer(Long id);//
}