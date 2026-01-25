package vn.its.agent.app.core.monitor.entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EventCommand {
	private String eventName;
	private long eventStartTime;
	private Object payload;
}
