package lifelink.controller;

import lifelink.model.BloodRequest;
import lifelink.service.BloodRequestService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/requests")
@CrossOrigin(origins = "*")
public class BloodRequestController {

    private final BloodRequestService service;

    public BloodRequestController(BloodRequestService service) {
        this.service = service;
    }

    @PostMapping
    public BloodRequest createRequest(@RequestBody BloodRequest request) {
        return service.createRequest(request);
    }

    @GetMapping
    public List<BloodRequest> getAllRequests() {
        return service.getAllRequests();
    }

    @PostMapping("/{id}/status")
    public BloodRequest updateRequestStatus(
            @PathVariable Long id,
            @RequestBody StatusUpdate statusUpdate) {

        return service.updateRequestStatus(id, statusUpdate.getStatus());
    }

    public static class StatusUpdate {
        private String status;

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }
    }
}