package vn.its.agent.app.core.monitor.entities;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OsSnapshot {
	private OsInfo os;
	private CpuInfo cpu;
	private MemoryInfo memory;
	private JvmMemoryInfo jvmMemory;
	private List<DiskInfo> disks;
	private ProcessInfo process;
}
