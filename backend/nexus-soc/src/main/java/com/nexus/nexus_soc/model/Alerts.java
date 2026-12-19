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
@Table(name = "alerts")
public class Alerts {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "alert_id")
	private Long id;
	
	@ManyToOne(targetEntity = Organizations.class, fetch = FetchType.LAZY)
	@JoinColumn(name = "org_id", referencedColumnName = "org_id", nullable = false,
				foreignKey = @ForeignKey(name = "fk_alerts_organizations"
				)
	)
	private Organizations orgId;
	
	@ManyToOne(targetEntity = DetectionRules.class, fetch = FetchType.LAZY)
	@JoinColumn(name = "rule_id", referencedColumnName = "rule_id",
				foreignKey = @ForeignKey(name = "fk_alerts_detection_rules"
				)
	)
	private DetectionRules ruleId;

	@ManyToOne(targetEntity = Devices.class, fetch = FetchType.LAZY)
	@JoinColumn(name = "device_id", referencedColumnName = "device_id",
				foreignKey = @ForeignKey(name = "fk_alerts_devices"
				)
	)
	private Devices deviceId;
	
	@Column(name = "title", length = 200, nullable = false)
	private String title;
	
	@Lob
	@Column(name = "description")
	private String description;
	
	@Column(name = "severity", nullable = false,
			check = @CheckConstraint(
					name = "check_severity",
					constraint = "severity BETWEEN 0 AND 4"
					)
	)
	private Integer severity;
	
	@Column(name = "status", length = 30, nullable = false,
			check = @CheckConstraint(
					name = "check_status",
					constraint = "status IN ('New', 'Ivestigating', 'Resolved', 'False_positive')"
					)
	)
	@ColumnDefault("'New'")
	private String status = "New";
	
	@Column(name = "src_ip", length = 25)
	private String srcIp;
	
	@Column(name = "dst_ip", length = 25)
	private String dstIp;
	
	@ManyToOne(targetEntity = OrganizationMemberships.class, fetch = FetchType.LAZY)
	@JoinColumn(name = "assigned_to", referencedColumnName = "membership_id",
				foreignKey = @ForeignKey(name = "fk_alerts_organization_memberships"
				)
	)
	private OrganizationMemberships membershipId;
	
	@Column(name = "detected_at", nullable = false)
	private Instant detectedAt;
	
	@Column(name = "created_at", nullable = false)
	@ColumnDefault("now()")
	private Instant createdAt = Instant.now();
	
	@Column(name = "closed_at")
	private Instant closedAt;
	
	@OneToMany(mappedBy = "alertId", targetEntity = AlertEvidence.class, fetch = FetchType.LAZY)
	private Set<AlertEvidence> evidenceId;
	
}
