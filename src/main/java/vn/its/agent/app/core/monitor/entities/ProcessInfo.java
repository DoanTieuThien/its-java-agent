package vn.its.agent.app.core.monitor.entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProcessInfo {
	private long pid;
	private long uptimeMs;
	private long startTime;
	private String vmName;
}
