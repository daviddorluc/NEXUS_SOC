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
@Table(name = "collectors")
public class Collectors {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "collector_id")
	private Long id;
	
	@ManyToOne(targetEntity = Organizations.class, fetch = FetchType.LAZY)
	@JoinColumn(name = "org_id", referencedColumnName = "org_id", nullable = false,
				foreignKey = @ForeignKey(name = "fk_collectors_organizations"
				)
	)
	private Organizations orgId;
	
	@Column(name = "name", length = 150, nullable = false)
	private String name;
	
	@Column(name = "type", length = 30, nullable = false,
			check = @CheckConstraint(
					name = "check_type",
					constraint = "type IN ('Syslog', 'Netflow', 'Wef', 'Api_firewall', 'Api_cloud')"
					)
	)
	private String type;
	
	@Column(name = "listen_addr", length = 255)
	private String listenAddr;
	
	@Column(name = "listen_port")
	private Integer listenPort;
	
	@Column(name = "protocol", length = 20)
	private String protocol;
	
	@Column(name = "enabled", nullable = false)
	@ColumnDefault("true")
	private Boolean enabled = true;
	
	@Column(name = "last_event_at")
	private Instant lastEventAt;
	
	@Column(name = "status", length = 30, nullable = false)
	@ColumnDefault("'Pending'")
	private String status = "Pending";
	
	@OneToMany(mappedBy = "collectorId", targetEntity = RawEvents.class, fetch = FetchType.LAZY)
	private Set<RawEvents> rawEventId;
	
	@OneToMany(mappedBy = "collectorId", targetEntity = NetworkFlows.class, fetch = FetchType.LAZY)
	private Set<NetworkFlows> networkFlowId;
	
}
