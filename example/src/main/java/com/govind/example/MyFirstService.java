package com.govind.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.PropertySources;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

@Service
//@PropertySource("classpath:custom.properties") // path of another properties file ie custom.properties

// if more than one property source
@PropertySources({
        @PropertySource("classpath:custom.properties"),
        @PropertySource("classpath:custom2.properties")
})
public class MyFirstService {

    // field injection
//    @Autowired
//    @Qualifier("mySecondBean")
    private MyFirstClass myFirstClass;

    // Environment bean for reading the system properties
    private Environment environment;


    // using @Value annotation for getting different properties
    @Value("${my.custom.property}")
    private String customProperties;

    @Value("${my.prop}")
    private String customPropertiesFromAnotherFile;

    @Value("${my.prop2}")
    private String customPropertyFromCustomProperties;


    // injecting dependency using constructor
//    public MyFirstService(MyFirstClass myFirstClass) {
//        this.myFirstClass = myFirstClass;
//    }


    // method injection using qualifier for the name of bean whichever we want
//    @Autowired
//    public void injectDependencies(@Qualifier("myFirstClass") MyFirstClass myFirstClass) {
//        this.myFirstClass = myFirstClass;
//    }


    // setter injection
    @Autowired
    public void setMyFirstClass(@Qualifier("myFirstClass") MyFirstClass myFirstClass) {
        this.myFirstClass = myFirstClass;
    }

    @Autowired
    public void setEnvironment(Environment environment) {
        this.environment = environment;
    }


    public String getJavaVersion() {
        return environment.getProperty("java.version");
    }

    public String getOsName() {
        return environment.getProperty("os.name");
    }

    public String readProperty() {
        return environment.getProperty("my.custom.property");
    }

    public String tellStory() {
        return "getting from the dependency: " + myFirstClass.hello();
    }


    @Override
    public String toString() {
        return "MyFirstService{" +
                "customProperties='" + customProperties + '\'' +
                ", customPropertiesFromAnotherFile='" + customPropertiesFromAnotherFile + '\'' +
                ", customPropertyFromCustomProperties='" + customPropertyFromCustomProperties + '\'' +
                '}';
    }
}
