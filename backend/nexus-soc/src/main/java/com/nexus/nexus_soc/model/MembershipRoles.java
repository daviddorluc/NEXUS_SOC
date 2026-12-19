package com.nexus.nexus_soc.model;

import java.time.Instant;

import org.hibernate.annotations.ColumnDefault;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
@Table(name = "membership_roles")
public class MembershipRoles {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "membership_role_id")
	private Long id;
	
	@ManyToOne(targetEntity = OrganizationMemberships.class, fetch = FetchType.LAZY)
	@JoinColumn(name = "membership_id", referencedColumnName = "membership_id", nullable = false, unique = true,
	foreignKey = @ForeignKey(name = "fk_membership_roles_memberorganization"))
	private OrganizationMemberships membershipId;
	
	@ManyToOne(targetEntity = Roles.class, fetch = FetchType.LAZY)
	@JoinColumn(name = "role_id", referencedColumnName = "role_id", nullable = false, unique = true,
	foreignKey = @ForeignKey(name = "fk_membership_roles_roles"))
	private Roles roleId;
	
	@Column(name = "assigned_at", nullable = false)
	@ColumnDefault("now()")
	private Instant assignedAt;
	
	@ManyToOne(targetEntity = Users.class, fetch = FetchType.LAZY)
	@JoinColumn(name = "assigned_by", referencedColumnName = "user_id",
	foreignKey = @ForeignKey(name = "fk_membership_roles_users"))
	private Users userId;

}
