package com.nexus.nexus_soc.model;

import java.time.Instant;
import java.util.Map;

import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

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
@Table(name = "alert_evidence")
public class AlertEvidence {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "evidence_id")
	private Long id;
	
	@ManyToOne(targetEntity = Alerts.class, fetch = FetchType.LAZY)
	@JoinColumn(name = "alert_id", referencedColumnName = "alert_id", nullable = false, unique = true,
				foreignKey = @ForeignKey(name = "fk_alert_evidence_alerts"
				)
	)
	private Alerts alertId;
	
	@ManyToOne(targetEntity = Events.class, fetch = FetchType.LAZY)
	@JoinColumn(name = "event_id", referencedColumnName = "event_id", nullable = false, unique = true,
				foreignKey = @ForeignKey(name = "fk_alert_evidence_events"
				)
	)
	private Events eventId;
	
	@Column(name = "event_snapshot", columnDefinition = "jsonb")
	@JdbcTypeCode(SqlTypes.JSON)
	private Map<String, Object> eventSnapshot;
	
	@Column(name = "added_at", nullable = false)
	@ColumnDefault("now()")
	private Instant addedAt = Instant.now();
	
}
