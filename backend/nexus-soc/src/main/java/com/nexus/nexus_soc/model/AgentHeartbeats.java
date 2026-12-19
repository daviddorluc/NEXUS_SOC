package com.nexus.nexus_soc.model;

import java.time.Instant;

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
@Table(name = "agent_heartbeats")
public class AgentHeartbeats {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "agent_heartbeat_id")
	private Long id;
	
	@ManyToOne(targetEntity = Agents.class, fetch = FetchType.LAZY)
	@JoinColumn(name = "agent_id", referencedColumnName = "agent_id", nullable = false,
				foreignKey = @ForeignKey(name = "fk_agent_heartbeats_agents"
				)
	)
	private Agents agentId;
	
	@Column(name = "timestamp", nullable = false)
	private Instant timestamp;
	
	@Column(name = "status", length = 30, nullable = false)
	private String status;
	
	@Column(name = "source_ip")
	private String sourceIp;
	
	@Column(name = "agent_version", length = 50)
	private String agentVersion;
	
}
