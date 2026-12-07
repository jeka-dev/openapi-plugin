package _dev;

import dev.jeka.core.api.tooling.git.JkGit;
import dev.jeka.core.tool.JkDep;
import dev.jeka.core.tool.JkJekaVersionRanges;
import dev.jeka.core.tool.JkPostInit;
import dev.jeka.core.tool.KBean;
import dev.jeka.core.tool.builtins.base.BaseKBean;

@JkDep("org.junit.platform:junit-platform-launcher:6.1.3")
@JkDep("org.junit.jupiter:junit-jupiter:6.1.3")
@JkDep("org.projectlombok:lombok:1.18.48")

class Custom extends KBean {

    @JkPostInit
    private void postInit(BaseKBean baseKBean) {
        // getManifest() returns a new manifest at each call: the range must be added by a customizer to reach the jar.
        baseKBean.manifestCustomizers.append(JkJekaVersionRanges.manifestCustomizer(
                "0.11.77",
                "https://raw.githubusercontent.com/jeka-dev/openapi-plugin/master/breaking_versions.txt"));
        baseKBean.setVersionSupplier(JkGit.of()::getJkVersionFromTag);
    }

}
