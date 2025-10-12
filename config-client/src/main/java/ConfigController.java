import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RefreshScope
public class ConfigController {

    @Value("${app.name:Default App Name}")
    private String appName;

    @Value("${app.description:Default Description}")
    private String appDescription;

    @Value("${app.config.message:Default Message}")
    private String configMessage;

    @Value("${app.config.secret:Default Secret}")
    private String configSecret;

    @Value("${app.common.message:Default Common Message}")
    private String commonMessage;

    @GetMapping("/config")
    public Map<String, String> getConfig() {
        Map<String, String> config = new HashMap<>();
        config.put("appName", appName);
        config.put("appDescription", appDescription);
        config.put("configMessage", configMessage);
        config.put("configSecret", configSecret);
        config.put("commonMessage", commonMessage);

        return config;
    }

    @GetMapping("/message")
    public String getMessage() {
        return configMessage;
    }
}