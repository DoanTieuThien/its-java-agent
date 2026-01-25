package vn.its.agent;

import java.io.File;
import java.lang.instrument.Instrumentation;

import vn.its.agent.app.core.AgentAnnotationLoader;
import vn.its.agent.app.core.AgentContext;
import vn.its.agent.app.props.YamlConfigLoader;

public class AgentApplication {
	public static AgentContext run(Class<?> primarySource,Instrumentation inst) {
		String basePackage = primarySource.getPackage().getName();

		System.out.println("===> Agent starting...");
		System.out.println("Scan base package: " + basePackage);

		long start = System.currentTimeMillis();
		AgentContext context = AgentAnnotationLoader.load(basePackage);

		 // ⚠️ register Instrumentation như 1 bean
        context.addBean(Instrumentation.class, inst);
		long took = System.currentTimeMillis() - start;
		System.out.println("===> Agent started in " + took + " ms");

		return context;
	}
}
