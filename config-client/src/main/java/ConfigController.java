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

    @Value("${app.common.version:1.0.0}")
    private String commonVersion;

    @GetMapping("/config")
    public Map<String, String> getConfig() {
        Map<String, String> config = new HashMap<>();
        config.put("appName", appName);
        config.put("appDescription", appDescription);
        config.put("configMessage", configMessage);
        config.put("configSecret", configSecret);
        config.put("commonMessage", commonMessage);
        config.put("commonVersion", commonVersion);

        return config;
    }

    @GetMapping("/message")
    public String getMessage() {
        return configMessage;
    }

    @GetMapping("/info")
    public Map<String, String> getInfo() {
        Map<String, String> info = new HashMap<>();
        info.put("name", appName);
        info.put("version", commonVersion);
        info.put("description", appDescription);
        return info;
    }
}