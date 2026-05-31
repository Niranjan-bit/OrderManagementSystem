package P1.OrderManagementSys.serviceimpl;

import P1.OrderManagementSys.entity.Dealer;
import P1.OrderManagementSys.dto.DealerRequest;
import P1.OrderManagementSys.dto.DealerResponse;
import P1.OrderManagementSys.repository.DealerRepository;
import P1.OrderManagementSys.service.DealerService;

import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DealerServiceImpl implements DealerService {

    private final DealerRepository dealerRepository;

    @Override
    public DealerResponse createDealer(
            DealerRequest request) {

        Dealer dealer = new Dealer();

        dealer.setName(request.getName());
        dealer.setEmail(request.getEmail());
        dealer.setAddress(request.getAddress());

        Dealer savedDealer =
                dealerRepository.save(dealer);

        return new DealerResponse(
                savedDealer.getDealerId(),
                savedDealer.getName(),
                savedDealer.getEmail(),
                savedDealer.getAddress()
        );
    }
    @Override
public List<DealerResponse> getAllDealers() {

    List<Dealer> dealers = dealerRepository.findAll();

    List<DealerResponse> responses = new ArrayList<>();

    for (Dealer dealer : dealers) {

        responses.add(
            new DealerResponse(
                dealer.getDealerId(),
                dealer.getName(),
                dealer.getEmail(),
                dealer.getAddress()
            )
        );
    }

    return responses;
}@Override
public DealerResponse getDealerById(Long id) {

    Dealer dealer = dealerRepository.findById(id)
            .orElseThrow(() ->
                    new RuntimeException("Dealer not found"));

    return new DealerResponse(
            dealer.getDealerId(),
            dealer.getName(),
            dealer.getEmail(),
            dealer.getAddress()
    );
}@Override
public void deleteDealer(Long id) {

    dealerRepository.deleteById(id);
}
}