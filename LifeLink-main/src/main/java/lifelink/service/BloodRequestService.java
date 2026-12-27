package lifelink.service;

import lifelink.model.BloodRequest;
import lifelink.repository.BloodRequestRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BloodRequestService {

    private final BloodRequestRepository repository;

    public BloodRequestService(BloodRequestRepository repository) {
        this.repository = repository;
    }

    public BloodRequest createRequest(BloodRequest request) {
        return repository.save(request);
    }

    public List<BloodRequest> getAllRequests() {
        return repository.findAll();
    }

    public BloodRequest updateRequestStatus(Long id, String status) {

        if (!List.of("PENDING", "APPROVED", "FULFILLED", "REJECTED")
                .contains(status)) {
            throw new IllegalArgumentException("Invalid request status");
        }

        BloodRequest request = repository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Blood request not found"));

        request.setStatus(status);

        return repository.save(request);
    }
}