package vn.its.agent.app.core.services;

import vn.its.agent.app.anotations.AgentAutowired;
import vn.its.agent.app.anotations.AgentService;
import vn.its.agent.app.core.AbstractThread;
import vn.its.agent.app.core.monitor.entities.EventCommand;
import vn.its.agent.app.core.monitor.entities.OsSnapshot;
import vn.its.agent.app.core.utils.LinkQueue;

@AgentService
public class MonitorOSInfoService extends AbstractThread {

	@AgentAutowired
	private MonitorService monitorService;
	@AgentAutowired(value = "mlqEventCommandQueue")
	public LinkQueue<EventCommand> osInfoQueue;

	@Override
	protected void init() throws Exception {
		// TODO Auto-generated method stub
	}

	@Override
	protected void process() throws Exception {
		while (getMiThreadStart() != 0) {
			try {
				OsSnapshot osSnapshot = this.monitorService.snapshot();
				this.osInfoQueue.enqueueNotify(EventCommand.builder().eventName("OS-INFO")
						.eventStartTime(System.currentTimeMillis()).payload(osSnapshot).build());
			} catch (Exception exp) {
			}
			sleepTime(1000);
		}
	}

	@Override
	protected void end() throws Exception {
		// TODO Auto-generated method stub
	}
}
