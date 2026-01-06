package vn.its.agent.app.core.configurations;

import java.lang.instrument.Instrumentation;

import vn.its.agent.app.anotations.AgentAutowired;
import vn.its.agent.app.anotations.AgentConfiguration;
import vn.its.agent.app.anotations.AgentPostConstructor;

@AgentConfiguration
public class AgentInstallConfiguration {

	@AgentAutowired
	private Instrumentation instrumentation;

	@AgentPostConstructor
	public void init() {
		
	}
}
