package vn.its.agent.app.core;

import java.util.HashMap;
import java.util.Map;

public class AgentContext {
	private final Map<Class<?>, Object> beans = new HashMap<>();
	private final Map<String, String> properties = new HashMap<>();

	public void addBean(Class<?> type, Object instance) {
		beans.put(type, instance);
	}

	public <T> T getBean(Class<T> type) {
		return type.cast(beans.get(type));
	}

	public boolean contains(Class<?> type) {
		return beans.containsKey(type);
	}

	public void addProperty(String key, String value) {
		properties.put(key, value);
	}

	public String getProperty(String key) {
		return properties.getOrDefault(key, System.getProperty(key, System.getenv(key)));
	}
}
