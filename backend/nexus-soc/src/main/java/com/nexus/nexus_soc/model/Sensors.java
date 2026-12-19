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
@Table(name = "sensors")
public class Sensors {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "sensor_id")
	private Long id;
	
	@ManyToOne(targetEntity = Organizations.class, fetch = FetchType.LAZY)
	@JoinColumn(name = "org_id", referencedColumnName = "org_id", nullable = false,
				foreignKey = @ForeignKey(name = "fk_sensors_organizations"
				)
	)
	private Organizations orgId;
	
	@ManyToOne(targetEntity = Devices.class, fetch = FetchType.LAZY)
	@JoinColumn(name = "device_id", referencedColumnName = "device_id",
				foreignKey = @ForeignKey(name = "fk_sensors_devices"
				)
	)
	private Devices deviceId;
	
	@Column(name = "name", length = 150, nullable = false)
	private String name;
	
	@Column(name = "engine", length = 20, nullable = false,
			check = @CheckConstraint(
					name = "check_engine",
					constraint = "engine IN ('Suricata', 'Zeek', 'Both')"
					)
	)
	private String engine;
	
	@Column(name = "interface", length = 100)
	private String interfaces;
	
	@Column(name = "status", length = 30, nullable = false)
	@ColumnDefault("'Pending'")
	private String status = "Pending";
	
	@Column(name = "last_seen_at")
	private Instant lastSeenAt;
	
	@OneToMany(mappedBy = "sensorId", targetEntity = RawEvents.class, fetch = FetchType.LAZY)
	private Set<RawEvents> rawEventId;
	
	@OneToMany(mappedBy = "sensorId", targetEntity = Events.class, fetch = FetchType.LAZY)
	private Set<Events> eventId;
	
	@OneToMany(mappedBy = "sensorId", targetEntity = NetworkFlows.class, fetch = FetchType.LAZY)
	private Set<NetworkFlows> networkFlowId;
	
}
