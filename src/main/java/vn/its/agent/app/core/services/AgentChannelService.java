package vn.its.agent.app.core.services;

import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.HashMap;
import java.util.Map;

import com.fasterxml.jackson.databind.ObjectMapper;

import vn.its.agent.app.anotations.AgentAutowired;
import vn.its.agent.app.anotations.AgentService;
import vn.its.agent.app.anotations.AgentValue;
import vn.its.agent.app.core.AbstractThread;
import vn.its.agent.app.core.monitor.entities.EventCommand;
import vn.its.agent.app.core.utils.DDTP;
import vn.its.agent.app.core.utils.LinkQueue;
import vn.its.agent.app.core.utils.StreamUtil;
import vn.its.agent.app.props.SystemConfigKeys;

@AgentService
public class AgentChannelService extends AbstractThread {
	/**
	 * variables
	 */
	@AgentValue(value = SystemConfigKeys.Agent.AGENT_SERVER_HOST)
	private String agentServerHost;
	@AgentValue(value = SystemConfigKeys.Agent.AGENT_SERVER_PORT)
	private int agentServerPort = 8080;
	@AgentValue(value = SystemConfigKeys.Agent.AGENT_SERVER_TIMEOUT)
	private int agentServerTimeout = 10000;

	/**
	 * autowired
	 */
	@AgentAutowired(value = "mlqEventCommandQueue")
	public LinkQueue<EventCommand> osInfoQueue;

	/**
	 * private variables
	 */
	private Socket session = null;
	private OutputStream mChannel = null;
	private ObjectMapper objMapper = null;

	@Override
	protected void init() throws Exception {
		this.objMapper = new ObjectMapper();
	}

	@Override
	protected void process() throws Exception {
		while (getMiThreadStart() != 0) {
			try {
				if (!connectServer()) {
					sleepTime(5000);
					continue;
				}
				EventCommand event = this.osInfoQueue.dequeueWait(1);

				if (event != null) {
					Map m = this.objMapper.readValue(this.objMapper.writeValueAsBytes(event), HashMap.class);
					DDTP ddtp = new DDTP();
					ddtp.getData().putAll(m);
					ddtp.store(this.mChannel);
					continue;
				}
			} catch (Exception exp) {
			}
			sleepTime(1000);
		}
	}

	@Override
	protected void end() throws Exception {
		this.objMapper = null;
	}

	private boolean connectServer() {
		try {
			if (this.session == null || this.session.isClosed() || !this.session.isConnected()) {
				StreamUtil.closeStream(this.mChannel);
				StreamUtil.closeStream(this.session);

				/**
				 * re-connect server
				 */
				this.session = new Socket();
				this.session.setKeepAlive(true);
				this.session.setTcpNoDelay(true);

				this.session.connect(new InetSocketAddress(this.agentServerHost, this.agentServerPort),
						this.agentServerTimeout);
				this.session.setSoTimeout(this.agentServerTimeout);
				this.mChannel = this.session.getOutputStream();
				return true;
			}
		} catch (Exception exp) {
		}
		return false;
	}
}
