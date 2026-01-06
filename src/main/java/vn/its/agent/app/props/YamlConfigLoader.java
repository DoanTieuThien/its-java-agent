package vn.its.agent.app.props;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.constructor.SafeConstructor;

public class YamlConfigLoader {

	private final Map<String, Object> root;

	@SuppressWarnings("unchecked")
	public YamlConfigLoader(Path yamlPath) {
		try (InputStream in = Files.newInputStream(yamlPath)) {
			Yaml yaml = new Yaml(new SafeConstructor(new LoaderOptions()));
			Object data = yaml.load(in);

			if (data == null) {
				this.root = new HashMap<>();
			} else {
				this.root = (Map<String, Object>) data;
			}
		} catch (Exception e) {
			throw new RuntimeException("Failed to load yaml config: " + yamlPath, e);
		}
	}

	/*
	 * ======================= 1️⃣ Key - Value =======================
	 */

	public String getString(String key) {
		Object v = root.get(key);
		return v != null ? String.valueOf(v) : null;
	}

	public Integer getInt(String key) {
		Object v = root.get(key);
		return v instanceof Number ? ((Number) v).intValue() : null;
	}

	public Boolean getBoolean(String key) {
		Object v = root.get(key);
		return v instanceof Boolean ? (Boolean) v : null;
	}

	/*
	 * ======================= 2️⃣ List =======================
	 */

	public List<String> getStringList(String key) {
		Object v = root.get(key);
		if (v instanceof List<?>) {
			List<String> result = new ArrayList<>();
			for (Object o : (List<?>) v) {
				result.add(String.valueOf(o));
			}
			return result;
		}
		return Collections.emptyList();
	}

	/*
	 * ======================= 3️⃣ Map key-value =======================
	 */

	@SuppressWarnings("unchecked")
	public Map<String, Object> getMap(String key) {
		Object v = root.get(key);
		if (v instanceof Map<?, ?>) {
			return (Map<String, Object>) v;
		}
		return Collections.emptyMap();
	}

	/*
	 * ======================= Nested map helper =======================
	 */

	@SuppressWarnings("unchecked")
	public Map<String, Object> getNestedMap(String... path) {
		Object current = root;

		for (String p : path) {
			if (!(current instanceof Map)) {
				return Collections.emptyMap();
			}
			current = ((Map<String, Object>) current).get(p);
		}

		if (current instanceof Map<?, ?>) {
			return (Map<String, Object>) current;
		}
		return Collections.emptyMap();
	}
}
