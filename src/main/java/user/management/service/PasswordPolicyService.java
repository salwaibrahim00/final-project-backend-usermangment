package user.management.service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import user.management.controller.model.PasswordPolicyData;
import user.management.dao.PasswordPolicyRepository;
import user.management.entity.PasswordPolicy;

@Service
public class PasswordPolicyService {
    
    @Autowired
    private PasswordPolicyRepository passwordPolicyRepository;
    
    @Transactional
    public PasswordPolicyData savePasswordPolicy(PasswordPolicyData passwordPolicyData) {
        PasswordPolicy policy = findOrCreatePasswordPolicy(passwordPolicyData.getPolicyId());
        copyPasswordPolicyFields(policy, passwordPolicyData);
        return new PasswordPolicyData(passwordPolicyRepository.save(policy));
    }
    
    private void copyPasswordPolicyFields(PasswordPolicy policy, PasswordPolicyData passwordPolicyData) {
        policy.setPolicyName(passwordPolicyData.getPolicyName());
        policy.setMinLength(passwordPolicyData.getMinLength());
        policy.setRequireUpper(passwordPolicyData.getRequireUpper());
        policy.setRequireSpecial(passwordPolicyData.getRequireSpecial());
        policy.setMaxAgeDays(passwordPolicyData.getMaxAgeDays());
        policy.setPolicyIsActive(passwordPolicyData.getPolicyIsActive());
    }
    
    private PasswordPolicy findOrCreatePasswordPolicy(Long policyId) {
        if (policyId == null) {
            return new PasswordPolicy();
        }
        return passwordPolicyRepository.findById(policyId)
            .orElseThrow(() -> new NoSuchElementException("PasswordPolicy with ID=" + policyId + " not found."));
    }
    
    @Transactional(readOnly = true)
    public PasswordPolicyData retrievePasswordPolicyById(Long policyId) {
        PasswordPolicy policy = passwordPolicyRepository.findById(policyId)
            .orElseThrow(() -> new NoSuchElementException("PasswordPolicy with ID=" + policyId + " not found."));
        return new PasswordPolicyData(policy);
    }
    
    @Transactional(readOnly = true)
    public List<PasswordPolicyData> retrieveAllPasswordPolicies() {
        return passwordPolicyRepository.findAll()
            .stream()
            .map(PasswordPolicyData::new)
            .collect(Collectors.toList());
    }
    
    @Transactional
    public void deletePasswordPolicy(Long policyId) {
        PasswordPolicy policy = passwordPolicyRepository.findById(policyId)
            .orElseThrow(() -> new NoSuchElementException("PasswordPolicy with ID=" + policyId + " not found."));
        passwordPolicyRepository.delete(policy);
    }
}