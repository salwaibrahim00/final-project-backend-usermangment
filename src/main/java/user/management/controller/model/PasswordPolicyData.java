package user.management.controller.model;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class PasswordPolicyData {
    private Long policyId;
    private String policyName;
    private Integer minLength;
    private Boolean requireUpper;
    private Boolean requireSpecial;
    private Integer maxAgeDays;
    private Boolean policyIsActive;
    
    public PasswordPolicyData(user.management.entity.PasswordPolicy policy) {
        this.policyId = policy.getPolicyId();
        this.policyName = policy.getPolicyName();
        this.minLength = policy.getMinLength();
        this.requireUpper = policy.getRequireUpper();
        this.requireSpecial = policy.getRequireSpecial();
        this.maxAgeDays = policy.getMaxAgeDays();
        this.policyIsActive = policy.getPolicyIsActive();
    }
}