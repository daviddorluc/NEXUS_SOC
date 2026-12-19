package com.nexus.nexus_soc.model;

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
@Table(name = "role_permissions")
public class RolePermissions {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "role_permission_id")
	private Long id;
	
	@ManyToOne(targetEntity = Roles.class, fetch = FetchType.LAZY)
	@JoinColumn(name = "role_id", referencedColumnName = "role_id", nullable = false, unique = true,
			foreignKey = @ForeignKey(name = "fk_roles_permissions"))
	private Roles roleId;
	
	@ManyToOne(targetEntity = Permissions.class, fetch = FetchType.LAZY)
	@JoinColumn(name = "permission_id", referencedColumnName = "permission_id", nullable = false, unique = true,
	foreignKey = @ForeignKey(name = "fk_permissions_roles"))
	private Permissions permissionId;
	
}
