package vn.its.agent.app.core.monitor.entities;

import java.lang.management.MemoryUsage;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JvmMemoryInfo {
	private MemoryUsage heap;
	private MemoryUsage nonHeap;
}
