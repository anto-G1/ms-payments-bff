package cl.gamehost.client;

import cl.gamehost.model.dto.PaymentDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(
        name = "ms-payments-bs",
        url = "http://localhost:8183"
)
public interface PaymentBSClient {

    @GetMapping("/api/payments")
    List<PaymentDTO> findAll();

    @GetMapping("/api/payments/{id}")
    PaymentDTO findById(@PathVariable Long id);

    @GetMapping("/api/payments/server/{serverId}")
    List<PaymentDTO> findByServerId(@PathVariable Long serverId);

    @PostMapping("/api/payments")
    PaymentDTO create(@RequestBody PaymentDTO paymentDTO);

    @PutMapping("/api/payments/{id}/cancel")
    PaymentDTO cancel(@PathVariable Long id);
}