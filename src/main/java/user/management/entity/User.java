package user.management.entity;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Entity
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Long userId;
    
    @EqualsAndHashCode.Exclude
    private String username;
    
    @EqualsAndHashCode.Exclude
    private String email;
    
    @EqualsAndHashCode.Exclude
    private String department;
    
    @EqualsAndHashCode.Exclude
    private String role;
    
    @EqualsAndHashCode.Exclude
    @Column(name = "created_date")
    private LocalDateTime createdDate;
    
    @EqualsAndHashCode.Exclude
    @Column(name = "user_is_active")
    private Boolean userIsActive;
    
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<AuditLog> auditLogs = new HashSet<>();
    
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    @ManyToMany(cascade = CascadeType.PERSIST)
    @JoinTable(
        name = "user_password_policy",
        joinColumns = @JoinColumn(name = "user_id"),
        inverseJoinColumns = @JoinColumn(name = "policy_id")
    )
    private Set<PasswordPolicy> passwordPolicies = new HashSet<>();
}
