package com.nexus.nexus_soc.model;

import java.time.Instant;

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
@Table(name = "network_flows")
public class NetworkFlows {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "flow_id")
	private Long id;
	
	@ManyToOne(targetEntity = Organizations.class, fetch = FetchType.LAZY)
	@JoinColumn(name = "org_id", referencedColumnName = "org_id", nullable = false,
				foreignKey = @ForeignKey(name = "fk_network_flows_organizations"
				)
	)
	private Organizations orgId;
	
	@Column(name = "timestamp_start", nullable = false)
	private Instant timestampStart;
	
	@Column(name = "timestamp_end")
	private Instant timestampEnd;
	
	@Column(name = "flow_source", length = 30, nullable = false,
			check = @CheckConstraint(
					name = "check_flow_source",
					constraint = "flow_source IN ('Netflow', 'Ipfix', 'Zeek', 'Suricata')"
					)
	)
	private String flowSource;
	
	@ManyToOne(targetEntity = Sensors.class, fetch = FetchType.LAZY)
	@JoinColumn(name = "sensor_id", referencedColumnName = "sensor_id",
				foreignKey = @ForeignKey(name = "fk_network_flows_sensors"
				)
	)
	private Sensors sensorId;
	
	@ManyToOne(targetEntity = Collectors.class, fetch = FetchType.LAZY)
	@JoinColumn(name = "collector_id", referencedColumnName = "collector_id",
				foreignKey = @ForeignKey(name = "fk_network_flows_collectors"
				)
	)
	private Collectors collectorId;
	
	@ManyToOne(targetEntity = Devices.class, fetch = FetchType.LAZY)
	@JoinColumn(name = "device_id", referencedColumnName = "device_id",
				foreignKey = @ForeignKey(name = "fk_network_flows_devices"
				)
	)
	private Devices deviceId;
	
	@Column(name = "src_ip", length = 25, nullable = false)
	private String srcIp;
	
	@Column(name = "src_port")
	private Integer srcPort;
	
	@Column(name = "dst_ip", length = 25, nullable = false)
	private String dstIp;
	
	@Column(name = "dst_port")
	private Integer dstPort;
	
	@Column(name = "protocol", length = 30)
	private String protocol;
	
	@Column(name = "bytes_in")
	private Integer bytesIn;
	
	@Column(name = "bytes_out")
	private Integer bytes_out;
	
	@Column(name = "packets")
	private Integer packets;
	
}
