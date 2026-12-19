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
@Table(name = "events")
public class Events {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "event_id")
	private Long id;
	
	@ManyToOne(targetEntity = Organizations.class, fetch = FetchType.LAZY)
	@JoinColumn(name = "org_id", referencedColumnName = "org_id", nullable = false,
				foreignKey = @ForeignKey(name = "fk_events_organizations"
				)
	)
	private Organizations orgId;
	
	@ManyToOne(targetEntity = RawEvents.class, fetch = FetchType.LAZY)
	@JoinColumn(name = "raw_id", referencedColumnName = "raw_id",
				foreignKey = @ForeignKey(name = "fk_events_raw_events"
				)
	)
	private RawEvents rawId;
	
	@Column(name = "timestamp", nullable = false)
	private Instant timestamp;
	
	@Column(name = "received_at", nullable = false)
	@ColumnDefault("now()")
	private Instant receivedAt = Instant.now();
	
	@Column(name = "source", length = 30, nullable = false)
	private String source;
	
	@ManyToOne(targetEntity = Devices.class, fetch = FetchType.LAZY)
	@JoinColumn(name = "device_id", referencedColumnName = "device_id",
				foreignKey = @ForeignKey(name = "fk_events_devices"
				)
	)
	private Devices deviceId;
	
	@ManyToOne(targetEntity = Sensors.class, fetch = FetchType.LAZY)
	@JoinColumn(name = "sensor_id", referencedColumnName = "sensor_id",
				foreignKey = @ForeignKey(name = "fk_events_sensors"
				)
	)
	private Sensors sensorId;
	
	@Column(name = "category", length = 30, nullable = false,
			check = @CheckConstraint(
					name = "check_category",
					constraint = "category IN ('Authentication', 'Network', 'Process', 'System', 'DNS', 'Web')"
					)
	)
	private String category;
	
	
	@Column(name = "action", length = 100)
	private String action;
	
	@Column(name = "outcome", length = 20,
			check = @CheckConstraint(
					name = "check_outcome",
					constraint = "outcome IN ('Success', 'Failure', 'Unknown')"
					)
	)
	private String outcome;
	
	@Column(name = "src_ip", length = 25)
	private String srcIp;
	
	@Column(name = "dst_ip", length = 25)
	private String dstIp;
	
	@Column(name = "protocol", length = 30,
			check = @CheckConstraint(
					name = "check_protocol",
					constraint = "protocol IN ('TCP', 'UDP', 'ICMP')"
					)
	)
	private String protocol;
	
	@Lob
	@Column(name = "description")
	private String description;
	
	@Column(name = "severity", nullable = false,
			check = @CheckConstraint(
					name = "check_severity",
					constraint = "severity BETWEEN 0 AND 4"
					)
	)
	private Integer severity = 0;
	
	@Column(name = "event_data", columnDefinition = "jsonb")
	@JdbcTypeCode(SqlTypes.JSON)
	private Map<String, Object> eventData;
	
	@OneToMany(mappedBy = "eventId", targetEntity = AlertEvidence.class, fetch = FetchType.LAZY)
	private Set<AlertEvidence> evidenceId;
	
}
