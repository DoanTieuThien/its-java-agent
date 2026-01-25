package vn.its.agent.app.core.configurations;

import java.lang.instrument.Instrumentation;

import vn.its.agent.app.anotations.AgentAutowired;
import vn.its.agent.app.anotations.AgentBean;
import vn.its.agent.app.anotations.AgentConfiguration;
import vn.its.agent.app.anotations.AgentPostConstructor;
import vn.its.agent.app.core.monitor.entities.EventCommand;
import vn.its.agent.app.core.utils.LinkQueue;

@AgentConfiguration
public class AgentInstallConfiguration {

	@AgentAutowired
	private Instrumentation instrumentation;

	@AgentPostConstructor
	public void init() {

	}

	@AgentBean(name = "mlqEventCommandQueue")
	public LinkQueue<EventCommand> osInfoQueue() {
		return new LinkQueue<>(500000, "mlqEventCommandQueue");
	}
}
