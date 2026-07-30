package leave_management.leave_management.controller;

import leave_management.leave_management.entity.Leave;
import leave_management.leave_management.service.LeaveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/leave")
public class LeaveController {

    @Autowired
    private LeaveService leaveService;

    // Apply Leave
    @PostMapping("/apply")
    public Leave applyLeave(@RequestBody Leave leave) {
        return leaveService.applyLeave(leave);
    }

    // Leave History
    @GetMapping("/history/{employeeId}")
    public List<Leave> getLeaveHistory(@PathVariable Long employeeId) {
        return leaveService.getLeaveHistory(employeeId);
    }

    // Leave Status
    @GetMapping("/status/{leaveId}")
    public Optional<Leave> getLeaveStatus(@PathVariable Long leaveId) {
        return leaveService.getLeaveStatus(leaveId);
    }

    // Cancel Leave
    @DeleteMapping("/cancel/{leaveId}")
    public String cancelLeave(@PathVariable Long leaveId) {
        return leaveService.cancelLeave(leaveId);
    }
}