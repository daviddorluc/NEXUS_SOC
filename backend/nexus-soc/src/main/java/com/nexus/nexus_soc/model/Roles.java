package com.nexus.nexus_soc.model;

import java.util.Set;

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
@Table(name = "roles")
public class Roles {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "role_id")
	private Long id;
	
	@ManyToOne(targetEntity = Organizations.class, fetch = FetchType.LAZY)
	@JoinColumn(name = "org_id", referencedColumnName = "org_id", nullable = false, unique = true,
	foreignKey = @ForeignKey(name = "fk_roles_organizations"))
	private Organizations orgId;
	
	@Column(name = "name", length = 50, nullable = false, unique = true)
	private String name;
	
	@Column(name = "description", length = 255)
	private String description;
	
	@OneToMany(mappedBy = "roleId", targetEntity = RolePermissions.class, fetch = FetchType.LAZY)
	private Set<RolePermissions> rolePermissionsId;
	
	@OneToMany(mappedBy = "roleId", targetEntity = MembershipRoles.class, fetch = FetchType.LAZY)
	private Set<MembershipRoles> membershipRoleId;
	
}
