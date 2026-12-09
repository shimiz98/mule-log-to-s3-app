package mymodule.internal;

import static org.mule.sdk.api.annotation.param.MediaType.ANY;

import java.io.InputStream;

// import org.mule.extension.http.api.HttpRequestAttributes;
import org.mule.sdk.api.annotation.param.MediaType;
import org.mule.sdk.api.runtime.operation.Result;
import org.mule.sdk.api.annotation.param.Content;

public class MyWarmUpOperations {

	// 
	/*
	@MediaType(value = ANY, strict = false)
	public Result<InputStream, HttpRequestAttributes> setHttpReqAttr(@Content InputStream payload, HttpRequestAttributes attrs) {
		return Result.<InputStream, HttpRequestAttributes>builder().output(payload).attributes(attrs).build();
	}
	*/

	@MediaType(value = ANY, strict = false)
	public Result<InputStream, String> setStringAttr(@Content InputStream payload, String attrs) {
		return Result.<InputStream, String>builder().output(payload).attributes(attrs).build();
	}
}
