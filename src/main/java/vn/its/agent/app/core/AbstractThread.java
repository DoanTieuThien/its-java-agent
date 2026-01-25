package vn.its.agent.app.core;

import java.util.UUID;

import lombok.Getter;

@Getter
public abstract class AbstractThread implements Runnable {
	private String workName = UUID.randomUUID().toString();
	private int miThreadStart = 1;

	/**
	 * abstract main functrion
	 * 
	 * @throws Exception
	 */
	protected abstract void init() throws Exception;

	protected abstract void process() throws Exception;

	protected abstract void end() throws Exception;

	/**
	 * start runnable thread
	 */
	public void start() {
		this.miThreadStart = 1;
		Thread t = new Thread(this);

		t.start();
	}

	/**
	 * stop thread
	 */
	public void stop() {
		this.miThreadStart = 0;
	}

	/**
	 * process run thread
	 */
	@Override
	public void run() {
		try {
			init();
			process();
		} catch (Exception exp) {
			System.err.format("AbstractThread - error process %s", exp);
		}

		try {
			end();
		} catch (Exception exp) {
			System.err.format("AbstractThread - error end process", exp);
		}
	}

	/**
	 * util function
	 */
	protected void sleepTime(long sleepTime) {
		try {
			Thread.sleep(sleepTime);
		} catch (Exception exp) {
		}
	}

}
