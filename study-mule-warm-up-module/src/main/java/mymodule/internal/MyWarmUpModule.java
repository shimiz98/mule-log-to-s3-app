package mymodule.internal;

import org.mule.sdk.api.annotation.Extension;

import static org.mule.sdk.api.meta.JavaVersion.JAVA_17;
import static org.mule.sdk.api.meta.JavaVersion.JAVA_21;

import org.mule.sdk.api.annotation.dsl.xml.Xml;
import org.mule.sdk.api.annotation.JavaVersionSupport;
import org.mule.sdk.api.annotation.Operations;
import org.mule.sdk.api.annotation.Sources;

@Xml(prefix = "my-warm-up-module")
@Extension(name = "My-warm-up-module")
@Sources(MyWarmUpTrigger.class)
@Operations(MyWarmUpOperations.class)
@JavaVersionSupport({JAVA_17, JAVA_21})
public class MyWarmUpModule {

}
