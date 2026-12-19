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
@Table(name = "devices")
public class Devices {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "device_id")
	private Long id;
	
	@ManyToOne(targetEntity = Organizations.class, fetch = FetchType.LAZY)
	@JoinColumn(name = "org_id", referencedColumnName = "org_id",
				foreignKey = @ForeignKey(name = "fk_devices_organizations"))
	private Organizations orgId;
	
	@Column(name = "hostname", length = 255, nullable = false)
	private String hostname;
	
	@Column(name = "device_type", length = 30, nullable = false,
			check = @CheckConstraint(
					name = "check_device_type",
					constraint = "device_type IN ('Endpoint', 'Server', 'Network', 'VM', 'IOT')"
					)
			)
	private String deviceType;
	
	@Column(name = "os_family", length = 20,
			check = @CheckConstraint(
					name = "check_os_family",
					constraint = "os_family IN ('Windows', 'Linux', 'MacOs', 'Other')"
					)
			)
	private String osFamily;
	
	@Column(name = "os_name", length = 100)
	private String osName;
	
	@Column(name = "os_version", length = 100)
	private String osVersion;
	
	@Column(name = "criticality", nullable = false,
			check = @CheckConstraint(
					name = "check_criticality",
					constraint = "criticality BETWEEN 1 AND 4"
					)
			)
	@ColumnDefault("2")
	private Integer criticality = 2;
	
	@Column(name = "status", length = 20, nullable = false,
			check = @CheckConstraint(
					name = "check_status",
					constraint = "status IN ('Pending', 'Online', 'Offline', 'Revoked')"
					)
	)
	@ColumnDefault("'Pending'")
	private String status = "Pending";
	
	@Column(name = "last_seen_at")
	private Instant lastSeenAt;
	
	@Column(name = "first_seen_at", nullable = false)
	@ColumnDefault("now()")
	private Instant firstSeenAt = Instant.now();
	
	@Column(name = "created_at", nullable = false)
	@ColumnDefault("now()")
	private Instant createdAt = Instant.now();
	
	@OneToMany(mappedBy = "deviceId", targetEntity = Agents.class, fetch = FetchType.LAZY)
	private Set<Agents> agentId;
	
	@OneToMany(mappedBy = "deviceId", targetEntity = Sensors.class, fetch = FetchType.LAZY)
	private Set<Sensors> sensorId;
	
	@OneToMany(mappedBy = "deviceId", targetEntity = RawEvents.class, fetch = FetchType.LAZY)
	private Set<RawEvents> rawEventId;
	
	@OneToMany(mappedBy = "deviceId", targetEntity = Events.class, fetch = FetchType.LAZY)
	private Set<Events> eventId;
	
	@OneToMany(mappedBy = "deviceId", targetEntity = NetworkFlows.class, fetch = FetchType.LAZY)
	private Set<NetworkFlows> networkFlowId;
	
	@OneToMany(mappedBy = "deviceId", targetEntity = Alerts.class, fetch = FetchType.LAZY)
	private Set<Alerts> alertId;
	
}
