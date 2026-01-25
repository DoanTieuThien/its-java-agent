package vn.its.agent.app.props;

/**
 * Centralized system configuration keys. Use these keys to access configuration
 * from YAML / Properties / Env.
 */
public final class SystemConfigKeys {

	private SystemConfigKeys() {
	}

	/*
	 * ========================================================= 1️⃣ Messaging:
	 * RabbitMQ / Kafka =========================================================
	 */
	public static final class Messaging {
		private Messaging() {
		}

		// Common
		public static final String ENABLED = "messaging.enabled";
		public static final String TYPE = "messaging.type"; // rabbitmq | kafka

		/* ---------- RabbitMQ ---------- */
		public static final class RabbitMQ {
			private RabbitMQ() {
			}

			public static final String HOST = "messaging.rabbitmq.host";
			public static final String PORT = "messaging.rabbitmq.port";
			public static final String USERNAME = "messaging.rabbitmq.username";
			public static final String PASSWORD = "messaging.rabbitmq.password";
			public static final String VIRTUAL_HOST = "messaging.rabbitmq.vhost";
			public static final String SSL_ENABLED = "messaging.rabbitmq.ssl.enabled";

			public static final String EXCHANGE = "messaging.rabbitmq.exchange";
			public static final String QUEUE = "messaging.rabbitmq.queue";
			public static final String ROUTING_KEY = "messaging.rabbitmq.routing-key";

			public static final String AUTO_RECONNECT = "messaging.rabbitmq.auto-reconnect";
			public static final String CONNECTION_TIMEOUT = "messaging.rabbitmq.connection-timeout-ms";
		}

		/* ---------- Kafka ---------- */
		public static final class Kafka {
			private Kafka() {
			}

			public static final String BOOTSTRAP_SERVERS = "messaging.kafka.bootstrap-servers";
			public static final String CLIENT_ID = "messaging.kafka.client-id";
			public static final String SECURITY_PROTOCOL = "messaging.kafka.security.protocol";

			// Producer
			public static final String PRODUCER_ENABLED = "messaging.kafka.producer.enabled";
			public static final String PRODUCER_ACKS = "messaging.kafka.producer.acks";
			public static final String PRODUCER_RETRIES = "messaging.kafka.producer.retries";

			// Consumer
			public static final String CONSUMER_ENABLED = "messaging.kafka.consumer.enabled";
			public static final String GROUP_ID = "messaging.kafka.consumer.group-id";
			public static final String AUTO_OFFSET_RESET = "messaging.kafka.consumer.auto-offset-reset";
		}
	}

	/*
	 * ========================================================= 2️⃣ Java Agent
	 * Advise Monitor Config
	 * =========================================================
	 */
	public static final class Agent {
		private Agent() {
		}

		public static final String ENABLED = "agent.enabled";
		public static final String NAME = "agent.name";
		public static final String VERSION = "agent.version";

		// Load / Instrumentation Behavior
		public static final String INSTRUMENT_ON_STARTUP = "agent.instrument.on-startup";
		public static final String DELAYED_START_MS = "agent.instrument.delay-ms";

		// Logging / Export
		public static final String LOGGING_ENABLED = "agent.logging.enabled";
		public static final String LOG_LEVEL = "agent.logging.level"; // INFO / DEBUG

		// Where to send monitor data
		public static final String EXPORT_ENABLED = "agent.export.enabled";
		public static final String EXPORT_ENDPOINT = "agent.export.endpoint";
		public static final String EXPORT_PROTOCOL = "agent.export.protocol"; // http / grpc
		
		//Server monitor
		public static final String AGENT_SERVER_HOST = "agent.server.host";
		public static final String AGENT_SERVER_PORT = "agent.server.port";
		public static final String AGENT_SERVER_TIMEOUT = "agent.server.time-out";
	}

	/*
	 * ========================================================= 3️⃣ Method
	 * Monitoring Config When System Loads
	 * =========================================================
	 */
	public static final class MethodMonitor {
		private MethodMonitor() {
		}

		public static final String ENABLED = "monitor.method.enabled";

		// Which package to scan
		public static final String BASE_PACKAGES = "monitor.method.base-packages";
		// example: com.example.service,com.example.repository

		// Match patterns
		public static final String INCLUDE_PATTERNS = "monitor.method.include-patterns";
		public static final String EXCLUDE_PATTERNS = "monitor.method.exclude-patterns";

		// Performance threshold
		public static final String SLOW_THRESHOLD_MS = "monitor.method.slow-threshold-ms";

		// Collect data
		public static final String CAPTURE_ARGS = "monitor.method.capture-args";
		public static final String CAPTURE_RETURN = "monitor.method.capture-return";
		public static final String CAPTURE_EXCEPTION = "monitor.method.capture-exception";

		// Output
		public static final String LOG_TO_CONSOLE = "monitor.method.log.console";
		public static final String LOG_TO_FILE = "monitor.method.log.file";
		public static final String LOG_TO_REMOTE = "monitor.method.log.remote";
	}
}
