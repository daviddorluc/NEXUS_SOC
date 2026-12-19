package com.nexus.nexus_soc.model;

import java.time.Instant;
import java.util.Map;
import java.util.Set;

import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import jakarta.persistence.CheckConstraint;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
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
@Table(name = "detection_rules")
public class DetectionRules {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "rule_id")
	private Long id;
	
	@ManyToOne(targetEntity = Organizations.class, fetch = FetchType.LAZY)
	@JoinColumn(name = "org_id", referencedColumnName = "org_id", nullable = false,
				foreignKey = @ForeignKey(name = "fk_detection_rules_organizations"
				)
	)
	private Organizations orgId;
	
	@Column(name = "name", length = 150, nullable = false)
	private String name;
	
	@Lob
	@Column(name = "description")
	private String description;
	
	@Column(name = "rule_type", length = 30, nullable = false,
			check = @CheckConstraint(
					name = "check_rule_type",
					constraint = "rule_type IN ('Sigma', 'Custom', 'Behavioral')"
			)
	)
	private String ruleType;
	
	@Column(name = "definition", columnDefinition = "jsonb")
	@JdbcTypeCode(SqlTypes.JSON)
	private Map<String, Object> definition;
	
	@Column(name = "severity", nullable = false,
			check = @CheckConstraint(
					name = "check_severity",
					constraint = "severity BETWEEN 0 AND 4"
					)
	)
	private Integer severity;
	
	@Column(name = "status", length = 20, nullable = false,
			check = @CheckConstraint(
					name = "status",
					constraint = "status IN ('Disabled', 'Testing', 'Enabled')"
					)
	)
	@ColumnDefault("'Disabled'")
	private String status = "Disabled";
	
	@ManyToOne(targetEntity = Users.class, fetch = FetchType.LAZY)
	@JoinColumn(name = "created_by", referencedColumnName = "user_id",
				foreignKey = @ForeignKey(name = "fk_detection_rules_users"
				)
	)
	private Users userId;
	
	@Column(name = "created_at", nullable = false)
	@ColumnDefault("now()")
	private Instant createdAt = Instant.now();
	
	@Column(name = "updated_at", nullable = false)
	@ColumnDefault("now()")
	private Instant updatedAt = Instant.now();
	
	@OneToMany(mappedBy = "ruleId", targetEntity = Alerts.class, fetch = FetchType.LAZY)
	private Set<Alerts> alertId;
	
}
