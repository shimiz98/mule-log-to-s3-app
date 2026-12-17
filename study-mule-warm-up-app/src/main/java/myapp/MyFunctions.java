package myapp;

import org.mule.extension.http.api.HttpRequestAttributes;
import org.mule.extension.http.api.HttpRequestAttributesBuilder;

public class MyFunctions {
	public static HttpRequestAttributes createHttpRequestAttrs(String method, String listenerPath, String relativePath) {
		return createHttpRequestAttrs(method, listenerPath, relativePath, null);
	}

	public static HttpRequestAttributes createHttpRequestAttrs(String method, String listenerPath, String relativePath, String requestPath) {
		return new HttpRequestAttributesBuilder() //
				.listenerPath(listenerPath == null ? "listenerPathDummy" : listenerPath) //
				.relativePath(relativePath == null ? "relativePathDummy" : relativePath).version("HTTP/1.1").scheme("http").method(method) //
				.requestPath(requestPath == null ? "requestPathDummy" : requestPath).requestUri("requestUriDummy") // path
				.localAddress("localAddressDummy").remoteAddress("remoteAddressDummy").build(); // address
	}
}
