package vn.its.agent.app.core;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.Set;

import org.reflections.Reflections;

import vn.its.agent.app.anotations.AgentAutowired;
import vn.its.agent.app.anotations.AgentBean;
import vn.its.agent.app.anotations.AgentConfiguration;
import vn.its.agent.app.anotations.AgentPostConstructor;
import vn.its.agent.app.anotations.AgentValue;

public class AgentAnnotationLoader {

	public static AgentContext load(String basePackage) {
		AgentContext ctx = new AgentContext();
		Reflections reflections = new Reflections(basePackage);

		Set<Class<?>> configClasses = reflections.getTypesAnnotatedWith(AgentConfiguration.class);

		for (Class<?> cfgClass : configClasses) {
			try {
				Object cfgInstance = cfgClass.getDeclaredConstructor().newInstance();

				injectValueFields(cfgInstance, ctx);
				injectAutowiredFields(cfgInstance, ctx);
				invokePostConstructor(cfgInstance);

				for (Method m : cfgClass.getDeclaredMethods()) {
					if (m.isAnnotationPresent(AgentBean.class)) {
						Object bean = createBeanMethod(m, cfgInstance, ctx);
						injectAutowiredFields(bean, ctx);
						ctx.addBean(m.getReturnType(), bean);
					}
				}

			} catch (Exception e) {
				throw new RuntimeException(e);
			}
		}

		return ctx;
	}

	private static void injectValueFields(Object instance, AgentContext ctx) throws Exception {
		for (Field f : instance.getClass().getDeclaredFields()) {
			AgentValue val = f.getAnnotation(AgentValue.class);
			if (val != null) {
				String key = extractKey(val.value());
				String v = ctx.getProperty(key);

				f.setAccessible(true);
				f.set(instance, convert(v, f.getType()));
			}
		}
	}

	private static void injectAutowiredFields(Object instance, AgentContext ctx) throws Exception {
		for (Field f : instance.getClass().getDeclaredFields()) {
			if (f.isAnnotationPresent(AgentAutowired.class)) {
				Object dep = ctx.getBean(f.getType());

				f.setAccessible(true);
				f.set(instance, dep);
			}
		}
	}

	private static Object createBeanMethod(Method m, Object cfgInstance, AgentContext ctx) throws Exception {
		Parameter[] params = m.getParameters();
		Object[] args = new Object[params.length];

		for (int i = 0; i < params.length; i++) {

			AgentValue val = params[i].getAnnotation(AgentValue.class);
			if (val != null) {
				String key = extractKey(val.value());
				String v = ctx.getProperty(key);
				args[i] = convert(v, params[i].getType());
				continue;
			}

			Class<?> dep = params[i].getType();
			if (!ctx.contains(dep))
				throw new RuntimeException("Missing bean dependency: " + dep);

			args[i] = ctx.getBean(dep);
		}

		return m.invoke(cfgInstance, args);
	}

	private static String extractKey(String expr) {
		if (expr.startsWith("${") && expr.endsWith("}"))
			return expr.substring(2, expr.length() - 1);
		return expr;
	}

	private static void invokePostConstructor(Object bean) {
		for (Method method : bean.getClass().getDeclaredMethods()) {
			if (method.isAnnotationPresent(AgentPostConstructor.class)) {
				method.setAccessible(true);
				try {
					if (method.getParameterCount() > 0) {
						throw new IllegalStateException(
								"@AgentPostConstructor method must have no params: " + method.getName());
					}
					method.invoke(bean);
				} catch (Exception e) {
					throw new RuntimeException("Failed to execute @AgentPostConstructor: " + method.getName(), e);
				}
			}
		}
	}

	private static Object convert(String v, Class<?> type) {
		if (v == null)
			return null;
		if (type == String.class)
			return v;
		if (type == int.class || type == Integer.class)
			return Integer.parseInt(v);
		if (type == long.class || type == Long.class)
			return Long.parseLong(v);
		if (type == boolean.class || type == Boolean.class)
			return Boolean.parseBoolean(v);
		return v;
	}
}
