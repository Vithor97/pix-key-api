package com.pixmanager.pix_key_api.adapters.in.rest;


import com.pixmanager.pix_key_api.adapters.in.rest.dto.CreatePixKeyRequest;
import com.pixmanager.pix_key_api.adapters.in.rest.dto.PixKeyResponse;
import com.pixmanager.pix_key_api.application.ports.in.CreatePixKeyUseCase;
import com.pixmanager.pix_key_api.application.ports.in.FindPixKeyUseCase;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/pix-keys")
public class PixKeyController {

    private static final Logger log = LoggerFactory.getLogger(PixKeyController.class);

    private final CreatePixKeyUseCase createPixKeyUseCase;
    private final FindPixKeyUseCase findPixKeyUseCase;

    public PixKeyController(CreatePixKeyUseCase createPixKeyUseCase,
                            FindPixKeyUseCase findPixKeyUseCase) {
        this.createPixKeyUseCase = createPixKeyUseCase;
        this.findPixKeyUseCase = findPixKeyUseCase;
    }

    @PostMapping
    public ResponseEntity<PixKeyResponse> create(@Valid @RequestBody CreatePixKeyRequest request) {
        var command = new CreatePixKeyUseCase.CreatePixKeyCommand(
                request.type(),
                request.key(),
                request.holderName(),
                request.holderDocument()
        );

        var pixKey = createPixKeyUseCase.execute(command);
        var response = PixKeyResponse.from(pixKey);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{key}")
    public ResponseEntity<PixKeyResponse> findByKey(@PathVariable String key) {

        Thread currentThread = Thread.currentThread();

        log.info("🔍 GET /api/v1/pix-keys/{} - Thread: {} | Type: {} | Virtual: {}",
                key,
                currentThread.getName(),
                currentThread.isVirtual() ? "Virtual" : "Platform",
                currentThread.isVirtual() ? "✓" : "✗"
        );

        var pixKey = findPixKeyUseCase.findByKey(key);
        var response = PixKeyResponse.from(pixKey);
        return ResponseEntity.ok(response);
    }
}
