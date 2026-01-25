package vn.its.agent.app.core.monitor.entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DiskInfo {
	private String path;
	private long total;
	private long free;
	private long usable;
}
