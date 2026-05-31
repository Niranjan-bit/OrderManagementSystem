// controller is responsible for Receiving HTTP requests, Returning HTTP responses 
package P1.OrderManagementSys.controller;

import org.springframework.web.bind.annotation.RestController;

import P1.OrderManagementSys.dto.DealerRequest;
import P1.OrderManagementSys.dto.DealerResponse;
import P1.OrderManagementSys.service.DealerService;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;


@RestController
@RequestMapping("/dealers")
@RequiredArgsConstructor
public class DealerController {

    private final DealerService dealerService;

    @PostMapping
    public ResponseEntity<DealerResponse> createDealer(
        @RequestBody DealerRequest request){

            DealerResponse response = dealerService.createDealer(request);
            return ResponseEntity.ok(response);
        }
    @GetMapping
public ResponseEntity<List<DealerResponse>>
getAllDealers() {

    return ResponseEntity.ok(
            dealerService.getAllDealers());
}@GetMapping("/{id}")
public ResponseEntity<DealerResponse>
getDealerById(@PathVariable Long id) {

    return ResponseEntity.ok(
            dealerService.getDealerById(id));
}@DeleteMapping("/{id}")
public ResponseEntity<String>
deleteDealer(@PathVariable Long id) {

    dealerService.deleteDealer(id);

    return ResponseEntity.ok(
            "Dealer deleted successfully");
}
}
