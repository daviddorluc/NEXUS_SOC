package com.nexus.nexus_soc.model;

import java.time.Instant;

import org.hibernate.annotations.ColumnDefault;

import java.util.Set;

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
@Table(name = "organizations")
@Data
public class Organizations {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "org_id")
	private Long id;
	
	@Column(name = "name", nullable = false, length = 50)
	private String name;
	
	@Column(name = "legal_name", length = 50)
	private String legalName;
	
	@Column(name = "tax_id", length = 30, unique = true)
	private String taxId;
	
	@Column(name = "status", nullable = false, length = 20,
			check = @CheckConstraint(constraint = "status in ('Active', 'Suspended')"))
	private String status;
	
	@Column(name = "license_plan", length = 50)
	private String licensePlan;
	
	@Column(name = "license_expires")
	private Instant licenseExpires;
	
	@Column(name = "retention_raw_days", nullable = false)
	@ColumnDefault("7")
	private Integer retentionRawDays = 7;
	
	@Column(name = "retention_events_days", nullable = false)
	@ColumnDefault("30")
	private Integer retentionEventsDays = 30;
	
	@Column(name = "retention_flows_days", nullable = false)
	@ColumnDefault("30")
	private Integer retentionFlowsDays = 30;
	
	@Column(name = "retention_metrics_days", nullable = false)
	@ColumnDefault("30")
	private Integer retentionMetricsDays = 30;
	
	@Column(name = "retention_alerts_days", nullable = false)
	@ColumnDefault("730")
	private Integer retentionAlertsDays = 730;
	
	@Column(name = "retention_incidents_days")
	private Integer retentionIncidentsDays;
	
	@Column(name = "retention_audit_days")
	private Integer retentionAuditDays;
	
	@Column(name = "created_at", nullable = false)
	@ColumnDefault("now()")
	private Instant createdAt = Instant.now();
	
	@OneToMany(mappedBy = "orgId", targetEntity = OrganizationMemberships.class, fetch = FetchType.LAZY)
	private Set<OrganizationMemberships> membershipId;
	
	@OneToMany(mappedBy = "orgId", targetEntity = Roles.class, fetch = FetchType.LAZY)
	private Set<Roles> roleId;
	
	@OneToMany(mappedBy = "orgId", targetEntity = Devices.class, fetch = FetchType.LAZY)
	private Set<Devices> deviceId;
	
	@OneToMany(mappedBy = "orgId", targetEntity = EnrollmentTokens.class, fetch = FetchType.LAZY)
	private Set<EnrollmentTokens> enrollmentTokenId;
	
	@OneToMany(mappedBy = "orgId", targetEntity = Sensors.class, fetch = FetchType.LAZY)
	private Set<Sensors> sensorId;
	
	@OneToMany(mappedBy = "orgId", targetEntity = Collectors.class, fetch = FetchType.LAZY)
	private Set<Collectors> collectorId;
	
	@OneToMany(mappedBy = "orgId", targetEntity = RawEvents.class, fetch = FetchType.LAZY)
	private Set<RawEvents> rawEventId;
	
	@OneToMany(mappedBy = "orgId", targetEntity = Events.class, fetch = FetchType.LAZY)
	private Set<Events> eventId;
	
	@OneToMany(mappedBy = "orgId", targetEntity = NetworkFlows.class, fetch = FetchType.LAZY)
	private Set<NetworkFlows> networkFlowId;
	
	@OneToMany(mappedBy = "orgId", targetEntity = DetectionRules.class, fetch = FetchType.LAZY)
	private Set<DetectionRules> detectionRuleId;
	
	@OneToMany(mappedBy = "orgId", targetEntity = Alerts.class, fetch = FetchType.LAZY)
	private Set<Alerts> alertId;
	
	@OneToMany(mappedBy = "orgId", targetEntity = AuditLog.class, fetch = FetchType.LAZY)
	private Set<AuditLog> auditId;

}
