package com.nexus.nexus_soc.model;

import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
@Table(name = "permissions")
public class Permissions {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "permission_id")
	private Long id;
	
	@Column(name = "code", length = 100, nullable = false, unique = true)
	private String code;
	
	@Column(name = "description", length = 255)
	private String description;
	
	@OneToMany(mappedBy = "permissionId", targetEntity = RolePermissions.class, fetch = FetchType.LAZY)
	private Set<RolePermissions> rolePermissionId;
	
}
