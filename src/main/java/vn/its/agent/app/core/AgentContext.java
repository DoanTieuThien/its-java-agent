package vn.its.agent.app.core;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import vn.its.agent.app.props.YamlConfigLoader;

public class AgentContext {
	private final Map<String, Object> beansByName = new HashMap<>();
	private final Map<Class<?>, List<Object>> beansByType = new HashMap<>();
	private final YamlConfigLoader yamlConfigLoader = new YamlConfigLoader(new File("config/agent.yaml").toPath());
	
	public void addBean(Class<?> type, Object bean) {
		beansByType.computeIfAbsent(bean.getClass(), k -> new ArrayList<>()).add(bean);
	}

	public void addBean(String name, Object bean) {
		beansByName.put(name, bean);
	}

	public Object getBean(String name) {
		return beansByName.get(name);
	}

	public <T> T getBean(Class<T> type) {
		List<Object> list = beansByType.get(type);
		if (list == null || list.isEmpty())
			return null;
		if (list.size() > 1)
			throw new IllegalStateException("Multiple beans found for type: " + type);
		return type.cast(list.get(0));
	}

	public boolean contains(Class<?> type) {
		return beansByType.containsKey(type);
	}

	public String getProperty(String key) {
		return yamlConfigLoader.getString(key);
	}
	
	public Map getMap(String key) {
		return yamlConfigLoader.getMap(key);
	}
	
	public List getList(String key) {
		return yamlConfigLoader.getStringList(key);
	}
}
