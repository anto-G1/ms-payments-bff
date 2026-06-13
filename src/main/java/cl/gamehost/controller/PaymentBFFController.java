package cl.gamehost.controller;

import cl.gamehost.client.PaymentBSClient;
import cl.gamehost.model.dto.PaymentDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentBFFController {

    private final PaymentBSClient paymentBSClient;

    @GetMapping
    public ResponseEntity<List<PaymentDTO>> findAll() {
        return ResponseEntity.ok(paymentBSClient.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PaymentDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(paymentBSClient.findById(id));
    }

    @GetMapping("/server/{serverId}")
    public ResponseEntity<List<PaymentDTO>> findByServerId(@PathVariable Long serverId) {
        return ResponseEntity.ok(paymentBSClient.findByServerId(serverId));
    }

    @PostMapping
    public ResponseEntity<PaymentDTO> create(@Valid @RequestBody PaymentDTO paymentDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(paymentBSClient.create(paymentDTO));
    }

    @PutMapping("/{id}/cancel")
    public ResponseEntity<PaymentDTO> cancel(@PathVariable Long id) {
        return ResponseEntity.ok(paymentBSClient.cancel(id));
    }
}