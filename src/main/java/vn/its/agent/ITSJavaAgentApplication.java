package vn.its.agent;

import java.lang.instrument.Instrumentation;

/**
 * @author tuannx
 *
 */
public class ITSJavaAgentApplication {
	public static void premain(String[] agentArgs, Instrumentation inst)  {
		AgentApplication.run(ITSJavaAgentApplication.class,inst);
	}
}
