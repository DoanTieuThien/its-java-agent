package vn.its.agent.app.core.monitor.entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OsInfo {
	private String name;
	private String version;
	private String arch;
	private int cpuCores;
	private double loadAverage;
}
