package com.organization.leavemanagement.repository;

import com.organization.leavemanagement.model.LeaveRequest;
import java.util.ArrayList;
import java.util.List;

public class LeaveRequestRepository {

    // Aggregation: repository holds list of requests
    private final List<LeaveRequest> requests = new ArrayList<>();

    public void save(LeaveRequest request) {
        requests.add(request);
    }

    public List<LeaveRequest> findAll() {
        return new ArrayList<>(requests);
    }
}