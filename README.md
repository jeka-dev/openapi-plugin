# OpenAPI plugin for JeKa: moved

**This repository is archived.** The OpenAPI plugin now lives in the JeKa repository, in
[plugins/plugins.openapi](https://github.com/jeka-dev/jeka/tree/master/plugins/plugins.openapi), and is released with
JeKa, in the same version as JeKa.

## Migrate

Drop the version of `dev.jeka:openapi-plugin`: it takes the version of the JeKa running it.

```properties
# Before
jeka.classpath=dev.jeka:openapi-plugin:0.11.80-0

# After (from the first JeKa release that includes the plugin)
jeka.classpath=dev.jeka:openapi-plugin
```

The same goes for `@JkDep("dev.jeka:openapi-plugin")` and `--classpath=dev.jeka:openapi-plugin`. The `openapi` KBean, its
properties and the `JkOpenApi*` API are unchanged.

Documentation, issues and contributions: see the [JeKa repository](https://github.com/jeka-dev/jeka).

## Former releases

The releases made from this repository, up to `0.11.80-0`, stay on
[Maven Central](https://central.sonatype.com/artifact/dev.jeka/openapi-plugin). Their manifest points JeKa to
[breaking_versions.txt](breaking_versions.txt), which stays here so that JeKa can still check their compatibility.
