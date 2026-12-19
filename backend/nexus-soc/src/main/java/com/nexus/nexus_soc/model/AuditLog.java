package com.nexus.nexus_soc.model;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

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
@Table(name = "audit_log")
public class AuditLog {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "audit_id")
	private Long id;
	
	@ManyToOne(targetEntity = Organizations.class, fetch = FetchType.LAZY)
	@JoinColumn(name = "org_id", referencedColumnName = "org_id",
				foreignKey = @ForeignKey(name = "fk_audit_log_organizations"
				)
	)
	private Organizations orgId;
	
	@ManyToOne(targetEntity = Users.class, fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id", referencedColumnName = "user_id",
				foreignKey = @ForeignKey(name = "fk_audit_log_users"
				)
	)
	private Users userId;
	
	@Column(name = "ocurred_at", nullable = false)
	@ColumnDefault("now()")
	private Instant ocurredAt = Instant.now();
	
	@Column(name = "action", length = 100, nullable = false)
	private String action;
	
	@Column(name = "target_type", length = 100)
	private String targetType;
	
	@Column(name = "target_id")
	private UUID targetId;
	
	@Column(name = "ip_address", length = 25)
	private String ipAddress;
	
	@Column(name = "details", columnDefinition = "jsonb")
	@JdbcTypeCode(SqlTypes.JSON)
	private Map<String, Object> details;

}
