package pl.vistula.firstjavacrudrest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InfoController {

    @GetMapping("/api/info")
    public ApplicationInfo getInfo() {
        return new ApplicationInfo("73497", "First Java CRUD REST", "0.0.1-SNAPSHOT");
    }

    public record ApplicationInfo(String studentId, String applicationName, String version) {
    }
}