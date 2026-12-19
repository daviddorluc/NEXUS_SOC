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
@Table(name = "raw_events")
public class RawEvents {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "raw_id")
	private Long id;
	
	@ManyToOne(targetEntity = Organizations.class, fetch = FetchType.LAZY)
	@JoinColumn(name = "org_id", referencedColumnName = "org_id", nullable = false,
				foreignKey = @ForeignKey(name = "fk_raw_events_organizations"
				)
	)
	private Organizations orgId;
	
	@Column(name = "received_at", nullable = false)
	@ColumnDefault("now()")
	private Instant receivedAt = Instant.now();
	
	@Column(name = "source", length = 30, nullable = false,
			check = @CheckConstraint(
					name = "check_source",
					constraint = "source in ('Agent', 'Suricata', 'Zeek', 'Syslog', 'Api')"
					)
	)
	private String source;
	
	@Column(name = "source_format", length = 50, nullable = false)
	private String sourceFormat;
	
	@ManyToOne(targetEntity = Devices.class, fetch = FetchType.LAZY)
	@JoinColumn(name = "device_id", referencedColumnName = "device_id",
				foreignKey = @ForeignKey(name = "fk_raw_events_device"
				)
	)
	private Devices deviceId;
	
	@ManyToOne(targetEntity = Sensors.class, fetch = FetchType.LAZY)
	@JoinColumn(name = "sensor_id", referencedColumnName = "sensor_id",
				foreignKey = @ForeignKey(name = "fk_raw_events_sensors"
				)
	)
	private Sensors sensorId;
	
	@ManyToOne(targetEntity = Collectors.class, fetch = FetchType.LAZY)
	@JoinColumn(name = "collector_id", referencedColumnName = "collector_id",
				foreignKey = @ForeignKey(name = "fk_raw_events_collectors"
				)
	)
	private Collectors collectorId;
	
	@Column(name = "payload", columnDefinition = "jsonb")
	@JdbcTypeCode(SqlTypes.JSON)
	private Map<String, Object> payload;
	
	@Lob
	@Column(name = "payload_text")
	private String payloadText;
	
	@OneToMany(mappedBy = "rawId", targetEntity = Events.class, fetch = FetchType.LAZY)
	private Set<Events> eventId;
	
}
