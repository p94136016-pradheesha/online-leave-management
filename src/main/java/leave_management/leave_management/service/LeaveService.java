package leave_management.leave_management.service;

import leave_management.leave_management.entity.Leave;
import leave_management.leave_management.repository.LeaveRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class LeaveService {

    @Autowired
    private LeaveRepository leaveRepository;

    // Apply Leave
    public Leave applyLeave(Leave leave) {
        leave.setStatus("Pending");
        leave.setAppliedDate(LocalDate.now());
        return leaveRepository.save(leave);
    }

    // Get Leave History
    public List<Leave> getLeaveHistory(Long employeeId) {
        return leaveRepository.findByEmployeeId(employeeId);
    }

    // Get Leave Status
    public Optional<Leave> getLeaveStatus(Long leaveId) {
        return leaveRepository.findById(leaveId);
    }

    // Cancel Leave
    public String cancelLeave(Long leaveId) {
        Optional<Leave> leave = leaveRepository.findById(leaveId);

        if (leave.isPresent()) {
            leaveRepository.deleteById(leaveId);
            return "Leave cancelled successfully";
        }

        return "Leave not found";
    }
}