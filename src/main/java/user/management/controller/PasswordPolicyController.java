package user.management.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import user.management.controller.model.PasswordPolicyData;
import user.management.service.PasswordPolicyService;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/user_management")
@Slf4j
public class PasswordPolicyController {
    
    @Autowired
    private PasswordPolicyService passwordPolicyService;
    
    @PostMapping("/policy")
    @ResponseStatus(code = HttpStatus.CREATED)
    public PasswordPolicyData createPasswordPolicy(@RequestBody PasswordPolicyData passwordPolicyData) {
        log.info("Creating password policy {}", passwordPolicyData);
        return passwordPolicyService.savePasswordPolicy(passwordPolicyData);
    }
    
    @PutMapping("/policy/{policyId}")
    public PasswordPolicyData updatePasswordPolicy(@PathVariable Long policyId,
            @RequestBody PasswordPolicyData passwordPolicyData) {
        passwordPolicyData.setPolicyId(policyId);
        log.info("Updating password policy {}", passwordPolicyData);
        return passwordPolicyService.savePasswordPolicy(passwordPolicyData);
    }
    
    @GetMapping("/policy/{policyId}")
    public PasswordPolicyData retrievePasswordPolicy(@PathVariable Long policyId) {
        log.info("Retrieving password policy with ID={}", policyId);
        return passwordPolicyService.retrievePasswordPolicyById(policyId);
    }
    
    @GetMapping("/policy")
    public List<PasswordPolicyData> retrieveAllPasswordPolicies() {
        log.info("Retrieving all password policies");
        return passwordPolicyService.retrieveAllPasswordPolicies();
    }
    
    @DeleteMapping("/policy/{policyId}")
    public Map<String, String> deletePasswordPolicy(@PathVariable Long policyId) {
        log.info("Deleting password policy with ID={}", policyId);
        passwordPolicyService.deletePasswordPolicy(policyId);
        return Map.of("message", "Password policy with ID=" + policyId + " was deleted successfully.");
    }
}