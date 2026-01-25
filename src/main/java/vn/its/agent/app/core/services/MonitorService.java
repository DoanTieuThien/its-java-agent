package vn.its.agent.app.core.services;

import java.io.File;
import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.lang.management.OperatingSystemMXBean;
import java.lang.management.RuntimeMXBean;
import java.util.ArrayList;
import java.util.List;

import vn.its.agent.app.anotations.AgentService;
import vn.its.agent.app.core.monitor.entities.CpuInfo;
import vn.its.agent.app.core.monitor.entities.DiskInfo;
import vn.its.agent.app.core.monitor.entities.JvmMemoryInfo;
import vn.its.agent.app.core.monitor.entities.MemoryInfo;
import vn.its.agent.app.core.monitor.entities.OsInfo;
import vn.its.agent.app.core.monitor.entities.OsSnapshot;
import vn.its.agent.app.core.monitor.entities.ProcessInfo;

@AgentService
@SuppressWarnings("restriction")
public class MonitorService {
	public CpuInfo cpu() {
		com.sun.management.OperatingSystemMXBean os = (com.sun.management.OperatingSystemMXBean) ManagementFactory
				.getOperatingSystemMXBean();

		CpuInfo info = new CpuInfo();
		info.setCores(os.getAvailableProcessors());
		info.setSystemLoad(os.getSystemCpuLoad());
		info.setProcessLoad(os.getProcessCpuLoad());
		return info;
	}

	public MemoryInfo memory() {
		com.sun.management.OperatingSystemMXBean os = (com.sun.management.OperatingSystemMXBean) ManagementFactory
				.getOperatingSystemMXBean();

		MemoryInfo m = new MemoryInfo();
		m.setTotal(os.getTotalPhysicalMemorySize());
		m.setFree(os.getFreePhysicalMemorySize());
		m.setUsed(m.getTotal() - m.getFree());
		return m;
	}

	public JvmMemoryInfo jvmMemory() {
		MemoryMXBean mem = ManagementFactory.getMemoryMXBean();

		JvmMemoryInfo jvm = new JvmMemoryInfo();
		jvm.setHeap(mem.getHeapMemoryUsage());
		jvm.setNonHeap(mem.getNonHeapMemoryUsage());
		return jvm;
	}

	public List<DiskInfo> disks() {
		List<DiskInfo> list = new ArrayList<>();

		File[] roots = File.listRoots();
		if (roots != null) {
			for (File root : roots) {
				DiskInfo d = new DiskInfo();
				d.setPath(root.getAbsolutePath());
				d.setTotal(root.getTotalSpace());
				d.setFree(root.getFreeSpace());
				d.setUsable(root.getUsableSpace());
				list.add(d);
			}
		}
		return list;
	}

	public OsInfo os() {
		OperatingSystemMXBean os = ManagementFactory.getOperatingSystemMXBean();

		OsInfo info = new OsInfo();
		info.setName(os.getName());
		info.setVersion(os.getVersion());
		info.setArch(os.getArch());
		info.setCpuCores(os.getAvailableProcessors());
		info.setLoadAverage(os.getSystemLoadAverage());
		return info;
	}

	public ProcessInfo process() {
		RuntimeMXBean rt = ManagementFactory.getRuntimeMXBean();

		ProcessInfo p = new ProcessInfo();
		p.setPid(parsePid(rt.getName()));
		p.setUptimeMs(rt.getUptime());
		p.setStartTime(rt.getStartTime());
		p.setVmName(rt.getVmName());
		return p;
	}

	public OsSnapshot snapshot() {
		OsSnapshot s = new OsSnapshot();
		s.setOs(os());
		s.setCpu(cpu());
		s.setMemory(memory());
		s.setJvmMemory(jvmMemory());
		s.setDisks(disks());
		s.setProcess(process());
		return s;
	}

	private long parsePid(String name) {
		try {
			int idx = name.indexOf('@');
			if (idx > 0) {
				return Long.parseLong(name.substring(0, idx));
			}
		} catch (Exception ignored) {
		}
		return -1;
	}
}
