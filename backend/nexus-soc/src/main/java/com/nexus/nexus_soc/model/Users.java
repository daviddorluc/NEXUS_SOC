package com.nexus.nexus_soc.model;

import java.time.Instant;
import java.util.Set;

import org.hibernate.annotations.ColumnDefault;

import jakarta.persistence.CheckConstraint;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "USERS")
@Data
public class Users {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "user_id", nullable = false)
	private Long id;
	
	@Column(name = "email", nullable = false, unique = true, length = 150)
	private String email;
	
	@Column(name = "display_name", nullable = false, length = 150)
	private String displayName;
	
	@Column(name = "password_hash")
	private String passwordHash;
	
	@Column(name = "mfa_enabled", nullable = false)
	@ColumnDefault("false")
	private Boolean mfaEnabled = false;
	
	@Column(name = "mfa_secret_ref")
	private String mfaSecretRef;
	
	@Column(name = "sso_subject", length = 255)
	private String ssoSubject;
	
	@Column(name = "status", nullable = false, length = 20,
			check = @CheckConstraint(constraint = "status IN ('Active', 'Locked', 'Disabled')"))
	private String status;
	
	@Column(name = "failed_logins", nullable = false)
	@ColumnDefault("0")
	private Integer failedLogins = 0;
	
	@Column(name = "last_login_at")
	private Instant lastLoginAt;
	
	@Column(name = "created_at", nullable = false)
	@ColumnDefault("now()")
	private Instant createdAt = Instant.now();
	
	@OneToMany(mappedBy = "userId", targetEntity = OrganizationMemberships.class, fetch = FetchType.LAZY)
	private Set<OrganizationMemberships> membershipId;
	
	@OneToMany(mappedBy = "userId", targetEntity = MembershipRoles.class, fetch = FetchType.LAZY)
	private Set<MembershipRoles> membershipRoleId;
	
	@OneToMany(mappedBy = "userId", targetEntity = EnrollmentTokens.class, fetch = FetchType.LAZY)
	private Set<EnrollmentTokens> tokenId;
	
	@OneToMany(mappedBy = "userId", targetEntity = DetectionRules.class, fetch = FetchType.LAZY)
	private Set<DetectionRules> ruleId;
	
	@OneToMany(mappedBy = "userId", targetEntity = AuditLog.class, fetch = FetchType.LAZY)
	private Set<AuditLog> auditId;
	
}
