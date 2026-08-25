package se.yrgo.selenium;

import static io.cucumber.junit.platform.engine.Constants.FEATURES_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.ConfigurationParameters;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.Suite;

@Suite
@IncludeEngines("cucumber")
@ConfigurationParameters({
    @ConfigurationParameter(key = FEATURES_PROPERTY_NAME, value = "src/test/resources/selenium"),
    @ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "se.yrgo.selenium"),
    @ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty")
})
public class RunCucumberTests {
}