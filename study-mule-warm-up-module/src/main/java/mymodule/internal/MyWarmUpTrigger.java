package mymodule.internal;

import org.mule.runtime.api.exception.MuleException;
import org.mule.runtime.api.scheduler.Scheduler;
import org.mule.runtime.api.scheduler.SchedulerService;
import org.mule.sdk.api.annotation.param.MediaType;
import org.mule.sdk.api.annotation.param.Optional;
import org.mule.sdk.api.annotation.param.Parameter;
import org.mule.sdk.api.annotation.source.ClusterSupport;
import org.mule.sdk.api.annotation.source.SourceClusterSupport;
import org.mule.sdk.api.runtime.operation.Result;
import org.mule.sdk.api.runtime.source.Source;
import org.mule.sdk.api.runtime.source.SourceCallback;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;

import javax.inject.Inject;

@MediaType(value = MediaType.ANY, strict = false)
@ClusterSupport(SourceClusterSupport.DEFAULT_ALL_NODES)
public class MyWarmUpTrigger extends Source<InputStream, Object> {
	@Inject
	private SchedulerService schedulerService;

	private Scheduler scheduler;

	@Parameter
	@Optional(defaultValue = "3000")
	private int initialDelay;

	@Override
    public void onStart(SourceCallback<InputStream, Object> sourceCallback) throws MuleException {
        System.out.println("Hello from " + this.getClass().getName() + ".onStart() method!!");
        
        scheduler = schedulerService.cpuLightScheduler();
        scheduler.schedule(new WarmUp(sourceCallback)::start, initialDelay, TimeUnit.MILLISECONDS);
    }

	@Override
	public void onStop() {
		System.out.println("Good by from " + this.getClass().getName() + ".onStop() method!!");
		if (scheduler != null) {
			scheduler.shutdownNow();
		}
	}
	
	private class WarmUp {
		private final SourceCallback<InputStream, Object> sourceCallback;
		
		public WarmUp(SourceCallback<InputStream, Object> sourceCallback) {
			this.sourceCallback = sourceCallback;
		}

		public void start() {
			System.out.println("Hello from " + this.getClass().getName() + ".startWarmUp() method!!");
			InputStream dummyPayload = new ByteArrayInputStream("Hello world!!".getBytes(StandardCharsets.UTF_8));
			Object dummyAttributes = "dummyAttributes";
			
			Result.Builder<InputStream, Object> resultBuilder = Result.<InputStream, Object>builder();
			Result<InputStream, Object> result = resultBuilder.output(dummyPayload).attributes(dummyAttributes).build();
			sourceCallback.handle(result);
			System.out.println("Good by from " + this.getClass().getName() + ".startWarmUp() method!!");
		}
	}
}