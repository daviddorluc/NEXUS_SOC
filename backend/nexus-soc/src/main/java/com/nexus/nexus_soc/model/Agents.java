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
@Table(name = "agents")
public class Agents {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "agent_id")
	private Long id;
	
	@ManyToOne(targetEntity = Devices.class, fetch = FetchType.LAZY)
	@JoinColumn(name = "device_id", referencedColumnName = "device_id", nullable = false,
	foreignKey = @ForeignKey(name = "fk_agents_devices"))
	private Devices deviceId;
	
	@Column(name = "current_version", length = 50)
	private String currentVersion;
	
	@Column(name = "status", length = 20, nullable = false,
			check = @CheckConstraint(
					name = "check_status",
					constraint = "status IN ('Active', 'Disabled', 'Retired')"
					)
	)
	@ColumnDefault("'Active'")
	private String status = "Active";
	
	@Column(name = "last_heartbeat")
	private Instant lastHeartbeat;
	
	@Column(name = "installed_at", nullable = false)
	@ColumnDefault("now()")
	private Instant installedAt = Instant.now();
	
	@OneToMany(mappedBy = "agentId", targetEntity = AgentHeartbeats.class, fetch = FetchType.LAZY)
	private Set<AgentHeartbeats> agentHeartbeatId;
	
}
