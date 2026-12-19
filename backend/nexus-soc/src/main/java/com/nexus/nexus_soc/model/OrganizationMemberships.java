package com.nexus.nexus_soc.model;

import java.time.Instant;
import java.util.Set;

import org.hibernate.annotations.ColumnDefault;

import jakarta.persistence.CheckConstraint;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "organization_memberships")
public class OrganizationMemberships {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "membership_id")
	private Long id;
	
	@ManyToOne(targetEntity = Organizations.class, fetch = FetchType.LAZY)
	@JoinColumn(name = "org_id", referencedColumnName = "org_id", nullable = false, unique = true,
	foreignKey = @ForeignKey(name = "fk_membership_organizations"))
	private Organizations orgId;
	
	@ManyToOne(targetEntity = Users.class,fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id", referencedColumnName = "user_id", nullable = false, unique = true,
	foreignKey = @ForeignKey(name = "fk_membership_users"))
	private Users userId;
	
	@Column(name = "status", nullable = false, length = 20,
			check = @CheckConstraint(constraint = "status IN ('Active', 'Suspended', 'Removed')"))
	@ColumnDefault("'Active'")
	private String status = "Active";
	
	@Column(name = "joined_at", nullable = false)
	@ColumnDefault("now()")
	private Instant joinedAt = Instant.now();
	
	@OneToMany(mappedBy = "membershipId", targetEntity = MembershipRoles.class, fetch = FetchType.LAZY)
	private Set<MembershipRoles> membershipRoleId;
	
	@OneToMany(mappedBy = "membershipId", targetEntity = Alerts.class, fetch = FetchType.LAZY)
	private Set<Alerts> alertId;
	
}
