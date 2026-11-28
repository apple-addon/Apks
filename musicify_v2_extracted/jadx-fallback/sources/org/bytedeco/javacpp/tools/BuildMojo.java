package org.bytedeco.javacpp.tools;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@org.apache.maven.plugins.annotations.Mojo(defaultPhase = org.apache.maven.plugins.annotations.LifecyclePhase.PROCESS_CLASSES, name = "build", threadSafe = true)
public class BuildMojo extends org.apache.maven.plugin.AbstractMojo {

    @org.apache.maven.plugins.annotations.Parameter(property = "javacpp.buildCommand")
    java.lang.String[] buildCommand;

    @org.apache.maven.plugins.annotations.Parameter(property = "javacpp.buildPath")
    java.lang.String buildPath;

    @org.apache.maven.plugins.annotations.Parameter(property = "javacpp.buildPaths")
    java.lang.String[] buildPaths;

    @org.apache.maven.plugins.annotations.Parameter(property = "javacpp.buildResource")
    java.lang.String buildResource;

    @org.apache.maven.plugins.annotations.Parameter(property = "javacpp.buildResources")
    java.lang.String[] buildResources;

    @org.apache.maven.plugins.annotations.Parameter(property = "javacpp.classOrPackageName")
    java.lang.String classOrPackageName;

    @org.apache.maven.plugins.annotations.Parameter(property = "javacpp.classOrPackageNames")
    java.lang.String[] classOrPackageNames;

    @org.apache.maven.plugins.annotations.Parameter(defaultValue = "${project.build.outputDirectory}", property = "javacpp.classPath")
    java.lang.String classPath;

    @org.apache.maven.plugins.annotations.Parameter(property = "javacpp.classPaths")
    java.lang.String[] classPaths;

    @org.apache.maven.plugins.annotations.Parameter(defaultValue = "false", property = "javacpp.clean")
    boolean clean;

    @org.apache.maven.plugins.annotations.Parameter(defaultValue = "true", property = "javacpp.compile")
    boolean compile;

    @org.apache.maven.plugins.annotations.Parameter(property = "javacpp.compilerOptions")
    java.lang.String[] compilerOptions;

    @org.apache.maven.plugins.annotations.Parameter(property = "javacpp.configDirectory")
    java.lang.String configDirectory;

    @org.apache.maven.plugins.annotations.Parameter(defaultValue = "false", property = "javacpp.copyLibs")
    boolean copyLibs;

    @org.apache.maven.plugins.annotations.Parameter(defaultValue = "false", property = "javacpp.copyResources")
    boolean copyResources;

    @org.apache.maven.plugins.annotations.Parameter(defaultValue = "true", property = "javacpp.deleteJniFiles")
    boolean deleteJniFiles;

    @org.apache.maven.plugins.annotations.Parameter(property = "javacpp.encoding")
    java.lang.String encoding;

    @org.apache.maven.plugins.annotations.Parameter(property = "javacpp.environmentVariables")
    java.util.Map<java.lang.String, java.lang.String> environmentVariables;

    @org.apache.maven.plugins.annotations.Parameter(property = "javacpp.executablePath")
    java.lang.String executablePath;

    @org.apache.maven.plugins.annotations.Parameter(property = "javacpp.executablePaths")
    java.lang.String[] executablePaths;

    @org.apache.maven.plugins.annotations.Parameter(defaultValue = "true", property = "javacpp.generate")
    boolean generate;

    @org.apache.maven.plugins.annotations.Parameter(defaultValue = "false", property = "javacpp.header")
    boolean header;

    @org.apache.maven.plugins.annotations.Parameter(property = "javacpp.includePath")
    java.lang.String includePath;

    @org.apache.maven.plugins.annotations.Parameter(property = "javacpp.includePaths")
    java.lang.String[] includePaths;

    @org.apache.maven.plugins.annotations.Parameter(property = "javacpp.includeResource")
    java.lang.String includeResource;

    @org.apache.maven.plugins.annotations.Parameter(property = "javacpp.includeResources")
    java.lang.String[] includeResources;

    @org.apache.maven.plugins.annotations.Parameter(property = "javacpp.jarPrefix")
    java.lang.String jarPrefix;

    @org.apache.maven.plugins.annotations.Parameter(property = "javacpp.linkPath")
    java.lang.String linkPath;

    @org.apache.maven.plugins.annotations.Parameter(property = "javacpp.linkPaths")
    java.lang.String[] linkPaths;

    @org.apache.maven.plugins.annotations.Parameter(property = "javacpp.linkResource")
    java.lang.String linkResource;

    @org.apache.maven.plugins.annotations.Parameter(property = "javacpp.linkResources")
    java.lang.String[] linkResources;

    @org.apache.maven.plugins.annotations.Parameter(property = "javacpp.outputDirectory")
    java.io.File outputDirectory;

    @org.apache.maven.plugins.annotations.Parameter(property = "javacpp.outputName")
    java.lang.String outputName;

    @org.apache.maven.plugins.annotations.Parameter(defaultValue = "${plugin}", readonly = true, required = true)
    org.apache.maven.plugin.descriptor.PluginDescriptor plugin;

    @org.apache.maven.plugins.annotations.Parameter(property = "javacpp.preloadPath")
    java.lang.String preloadPath;

    @org.apache.maven.plugins.annotations.Parameter(property = "javacpp.preloadPaths")
    java.lang.String[] preloadPaths;

    @org.apache.maven.plugins.annotations.Parameter(property = "javacpp.preloadResource")
    java.lang.String preloadResource;

    @org.apache.maven.plugins.annotations.Parameter(property = "javacpp.preloadResources")
    java.lang.String[] preloadResources;

    @org.apache.maven.plugins.annotations.Parameter(defaultValue = "${project}", readonly = true, required = true)
    org.apache.maven.project.MavenProject project;

    @org.apache.maven.plugins.annotations.Parameter(property = "javacpp.properties")
    java.lang.String properties;

    @org.apache.maven.plugins.annotations.Parameter(property = "javacpp.propertyFile")
    java.io.File propertyFile;

    @org.apache.maven.plugins.annotations.Parameter(property = "javacpp.propertyKeysAndValues")
    java.util.Properties propertyKeysAndValues;

    @org.apache.maven.plugins.annotations.Parameter(property = "javacpp.resourcePath")
    java.lang.String resourcePath;

    @org.apache.maven.plugins.annotations.Parameter(property = "javacpp.resourcePaths")
    java.lang.String[] resourcePaths;

    @org.apache.maven.plugins.annotations.Parameter(defaultValue = "false", property = "javacpp.skip")
    boolean skip;

    @org.apache.maven.plugins.annotations.Parameter(property = "javacpp.targetDirectories")
    java.lang.String[] targetDirectories;

    @org.apache.maven.plugins.annotations.Parameter(property = "javacpp.targetDirectory")
    java.lang.String targetDirectory;

    @org.apache.maven.plugins.annotations.Parameter(property = "javacpp.workingDirectory")
    java.io.File workingDirectory;


    public BuildMojo() {
            r3 = this;
            r3.<init>()
            r0 = 0
            r3.classPath = r0
            r3.classPaths = r0
            r3.includePath = r0
            r3.includePaths = r0
            r3.includeResource = r0
            r3.includeResources = r0
            r3.buildPath = r0
            r3.buildPaths = r0
            r3.buildResource = r0
            r3.buildResources = r0
            r3.linkPath = r0
            r3.linkPaths = r0
            r3.linkResource = r0
            r3.linkResources = r0
            r3.preloadPath = r0
            r3.preloadPaths = r0
            r3.preloadResource = r0
            r3.preloadResources = r0
            r3.resourcePath = r0
            r3.resourcePaths = r0
            r3.executablePath = r0
            r3.executablePaths = r0
            r3.encoding = r0
            r3.outputDirectory = r0
            r3.outputName = r0
            r1 = 0
            r3.clean = r1
            r2 = 1
            r3.generate = r2
            r3.compile = r2
            r3.deleteJniFiles = r2
            r3.header = r1
            r3.copyLibs = r1
            r3.copyResources = r1
            r3.configDirectory = r0
            r3.jarPrefix = r0
            r3.properties = r0
            r3.propertyFile = r0
            r3.propertyKeysAndValues = r0
            r3.classOrPackageName = r0
            r3.classOrPackageNames = r0
            r3.buildCommand = r0
            r3.targetDirectory = r0
            r3.targetDirectories = r0
            r3.workingDirectory = r0
            r3.environmentVariables = r0
            r3.compilerOptions = r0
            r3.skip = r1
            return
    }

    public static java.lang.String[] merge(java.lang.String[] r3, java.lang.String r4) {
            r0 = 0
            r1 = 1
            if (r3 == 0) goto L13
            if (r4 == 0) goto L13
            int r2 = r3.length
            int r2 = r2 + r1
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r2)
            java.lang.String[] r3 = (java.lang.String[]) r3
            int r2 = r3.length
            int r2 = r2 - r1
            r3[r2] = r4
            goto L19
        L13:
            if (r4 == 0) goto L19
            java.lang.String[] r3 = new java.lang.String[r1]
            r3[r0] = r4
        L19:
            if (r3 == 0) goto L1c
            return r3
        L1c:
            java.lang.String[] r3 = new java.lang.String[r0]
            return r3
    }

    public void execute() throws org.apache.maven.plugin.MojoExecutionException {
            r61 = this;
            r0 = r61
            java.lang.String r1 = "platform.executablepath"
            java.lang.String r2 = "platform.resourcepath"
            java.lang.String r3 = "platform.preloadresource"
            java.lang.String r4 = "platform.preloadpath"
            java.lang.String r5 = "platform.linkresource"
            java.lang.String r6 = "platform.linkpath"
            java.lang.String r7 = "platform.includeresource"
            java.lang.String r8 = "platform.includepath"
            java.lang.String r9 = "platform.buildresource"
            java.lang.String r10 = "platform.buildpath"
            java.lang.String r11 = "platform"
            java.lang.String r12 = "platform.artifacts"
            java.lang.String r13 = "\""
            java.lang.String r14 = "skip: "
            java.lang.String r15 = "compilerOptions: "
            r16 = r12
            java.lang.String r12 = "environmentVariables: "
            r17 = r1
            java.lang.String r1 = "workingDirectory: "
            r18 = r2
            java.lang.String r2 = "targetDirectory: "
            r19 = r3
            java.lang.String r3 = "buildCommand: "
            r20 = r4
            java.lang.String r4 = "classOrPackageNames: "
            r21 = r5
            java.lang.String r5 = "classOrPackageName: "
            r22 = r6
            java.lang.String r6 = "propertyKeysAndValues: "
            r23 = r7
            java.lang.String r7 = "propertyFile: "
            r24 = r8
            java.lang.String r8 = "properties: "
            r25 = r9
            java.lang.String r9 = "jarPrefix: "
            r26 = r10
            java.lang.String r10 = "configDirectory: "
            r27 = r11
            java.lang.String r11 = "copyResources: "
            r28 = r13
            java.lang.String r13 = "copyLibs: "
            r29 = r14
            java.lang.String r14 = "header: "
            r30 = r15
            java.lang.String r15 = "deleteJniFiles: "
            r31 = r12
            java.lang.String r12 = "compile: "
            r32 = r1
            java.lang.String r1 = "generate: "
            r33 = r2
            java.lang.String r2 = "clean: "
            r34 = r3
            java.lang.String r3 = "outputName: "
            r35 = r4
            java.lang.String r4 = "outputDirectory: "
            r36 = r5
            java.lang.String r5 = "encoding: "
            r37 = r6
            java.lang.String r6 = "executablePaths: "
            r38 = r7
            java.lang.String r7 = "executablePath: "
            r39 = r8
            java.lang.String r8 = "resourcePaths: "
            r40 = r9
            java.lang.String r9 = "resourcePath: "
            r41 = r10
            java.lang.String r10 = "preloadResources: "
            r42 = r11
            java.lang.String r11 = "preloadResource: "
            r43 = r13
            java.lang.String r13 = "preloadPaths: "
            r44 = r14
            java.lang.String r14 = "preloadPath: "
            r45 = r15
            java.lang.String r15 = "linkResources: "
            r46 = r12
            java.lang.String r12 = "linkResource: "
            r47 = r1
            java.lang.String r1 = "linkPaths: "
            r48 = r2
            java.lang.String r2 = "linkPath: "
            r49 = r3
            java.lang.String r3 = "includeResources: "
            r50 = r4
            java.lang.String r4 = "includeResource: "
            r51 = r5
            java.lang.String r5 = "includePaths: "
            r52 = r6
            java.lang.String r6 = "includePath: "
            r53 = r7
            java.lang.String r7 = "buildResources: "
            r54 = r8
            java.lang.String r8 = "buildResource: "
            r55 = r9
            java.lang.String r9 = "buildPaths: "
            r56 = r10
            java.lang.String r10 = "buildPath: "
            r57 = r11
            java.lang.String r11 = "classPaths: "
            r58 = r13
            java.lang.String r13 = "classPath: "
            r59 = r14
            org.apache.maven.plugin.logging.Log r14 = r0.getLog()
            boolean r60 = r14.isDebugEnabled()     // Catch: java.lang.Throwable -> L454
            if (r60 == 0) goto L457
            r60 = r15
            java.lang.StringBuilder r15 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r15.<init>(r13)     // Catch: java.lang.Throwable -> L454
            java.lang.String r13 = r0.classPath     // Catch: java.lang.Throwable -> L454
            r15.append(r13)     // Catch: java.lang.Throwable -> L454
            java.lang.String r13 = r15.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r13)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r13.<init>(r11)     // Catch: java.lang.Throwable -> L454
            java.lang.String[] r11 = r0.classPaths     // Catch: java.lang.Throwable -> L454
            java.lang.String r11 = java.util.Arrays.deepToString(r11)     // Catch: java.lang.Throwable -> L454
            r13.append(r11)     // Catch: java.lang.Throwable -> L454
            java.lang.String r11 = r13.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r11)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r11.<init>(r10)     // Catch: java.lang.Throwable -> L454
            java.lang.String r10 = r0.buildPath     // Catch: java.lang.Throwable -> L454
            r11.append(r10)     // Catch: java.lang.Throwable -> L454
            java.lang.String r10 = r11.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r10)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r10.<init>(r9)     // Catch: java.lang.Throwable -> L454
            java.lang.String[] r9 = r0.buildPaths     // Catch: java.lang.Throwable -> L454
            java.lang.String r9 = java.util.Arrays.deepToString(r9)     // Catch: java.lang.Throwable -> L454
            r10.append(r9)     // Catch: java.lang.Throwable -> L454
            java.lang.String r9 = r10.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r9)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L454
            java.lang.String r8 = r0.buildResource     // Catch: java.lang.Throwable -> L454
            r9.append(r8)     // Catch: java.lang.Throwable -> L454
            java.lang.String r8 = r9.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r8)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r8.<init>(r7)     // Catch: java.lang.Throwable -> L454
            java.lang.String[] r7 = r0.buildResources     // Catch: java.lang.Throwable -> L454
            java.lang.String r7 = java.util.Arrays.deepToString(r7)     // Catch: java.lang.Throwable -> L454
            r8.append(r7)     // Catch: java.lang.Throwable -> L454
            java.lang.String r7 = r8.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r7)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r7.<init>(r6)     // Catch: java.lang.Throwable -> L454
            java.lang.String r6 = r0.includePath     // Catch: java.lang.Throwable -> L454
            r7.append(r6)     // Catch: java.lang.Throwable -> L454
            java.lang.String r6 = r7.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r6)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r6.<init>(r5)     // Catch: java.lang.Throwable -> L454
            java.lang.String[] r5 = r0.includePaths     // Catch: java.lang.Throwable -> L454
            java.lang.String r5 = java.util.Arrays.deepToString(r5)     // Catch: java.lang.Throwable -> L454
            r6.append(r5)     // Catch: java.lang.Throwable -> L454
            java.lang.String r5 = r6.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r5)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L454
            java.lang.String r4 = r0.includeResource     // Catch: java.lang.Throwable -> L454
            r5.append(r4)     // Catch: java.lang.Throwable -> L454
            java.lang.String r4 = r5.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r4)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L454
            java.lang.String[] r3 = r0.includeResources     // Catch: java.lang.Throwable -> L454
            java.lang.String r3 = java.util.Arrays.deepToString(r3)     // Catch: java.lang.Throwable -> L454
            r4.append(r3)     // Catch: java.lang.Throwable -> L454
            java.lang.String r3 = r4.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r3)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r2 = r0.linkPath     // Catch: java.lang.Throwable -> L454
            r3.append(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r2 = r3.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L454
            java.lang.String[] r1 = r0.linkPaths     // Catch: java.lang.Throwable -> L454
            java.lang.String r1 = java.util.Arrays.deepToString(r1)     // Catch: java.lang.Throwable -> L454
            r2.append(r1)     // Catch: java.lang.Throwable -> L454
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r1)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r1.<init>(r12)     // Catch: java.lang.Throwable -> L454
            java.lang.String r2 = r0.linkResource     // Catch: java.lang.Throwable -> L454
            r1.append(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r1)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r2 = r60
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String[] r2 = r0.linkResources     // Catch: java.lang.Throwable -> L454
            java.lang.String r2 = java.util.Arrays.deepToString(r2)     // Catch: java.lang.Throwable -> L454
            r1.append(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r1)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r2 = r59
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r2 = r0.preloadPath     // Catch: java.lang.Throwable -> L454
            r1.append(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r1)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r2 = r58
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String[] r2 = r0.preloadPaths     // Catch: java.lang.Throwable -> L454
            java.lang.String r2 = java.util.Arrays.deepToString(r2)     // Catch: java.lang.Throwable -> L454
            r1.append(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r1)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r2 = r57
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r2 = r0.preloadResource     // Catch: java.lang.Throwable -> L454
            r1.append(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r1)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r2 = r56
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String[] r2 = r0.preloadResources     // Catch: java.lang.Throwable -> L454
            java.lang.String r2 = java.util.Arrays.deepToString(r2)     // Catch: java.lang.Throwable -> L454
            r1.append(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r1)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r2 = r55
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r2 = r0.resourcePath     // Catch: java.lang.Throwable -> L454
            r1.append(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r1)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r2 = r54
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String[] r2 = r0.resourcePaths     // Catch: java.lang.Throwable -> L454
            java.lang.String r2 = java.util.Arrays.deepToString(r2)     // Catch: java.lang.Throwable -> L454
            r1.append(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r1)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r2 = r53
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r2 = r0.executablePath     // Catch: java.lang.Throwable -> L454
            r1.append(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r1)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r2 = r52
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String[] r2 = r0.executablePaths     // Catch: java.lang.Throwable -> L454
            java.lang.String r2 = java.util.Arrays.deepToString(r2)     // Catch: java.lang.Throwable -> L454
            r1.append(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r1)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r2 = r51
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r2 = r0.encoding     // Catch: java.lang.Throwable -> L454
            r1.append(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r1)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r2 = r50
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L454
            java.io.File r2 = r0.outputDirectory     // Catch: java.lang.Throwable -> L454
            r1.append(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r1)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r2 = r49
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r2 = r0.outputName     // Catch: java.lang.Throwable -> L454
            r1.append(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r1)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r2 = r48
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L454
            boolean r2 = r0.clean     // Catch: java.lang.Throwable -> L454
            r1.append(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r1)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r2 = r47
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L454
            boolean r2 = r0.generate     // Catch: java.lang.Throwable -> L454
            r1.append(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r1)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r2 = r46
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L454
            boolean r2 = r0.compile     // Catch: java.lang.Throwable -> L454
            r1.append(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r1)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r2 = r45
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L454
            boolean r2 = r0.deleteJniFiles     // Catch: java.lang.Throwable -> L454
            r1.append(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r1)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r2 = r44
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L454
            boolean r2 = r0.header     // Catch: java.lang.Throwable -> L454
            r1.append(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r1)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r2 = r43
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L454
            boolean r2 = r0.copyLibs     // Catch: java.lang.Throwable -> L454
            r1.append(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r1)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r2 = r42
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L454
            boolean r2 = r0.copyResources     // Catch: java.lang.Throwable -> L454
            r1.append(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r1)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r2 = r41
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r2 = r0.configDirectory     // Catch: java.lang.Throwable -> L454
            r1.append(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r1)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r2 = r40
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r2 = r0.jarPrefix     // Catch: java.lang.Throwable -> L454
            r1.append(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r1)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r2 = r39
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r2 = r0.properties     // Catch: java.lang.Throwable -> L454
            r1.append(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r1)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r2 = r38
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L454
            java.io.File r2 = r0.propertyFile     // Catch: java.lang.Throwable -> L454
            r1.append(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r1)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r2 = r37
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L454
            java.util.Properties r2 = r0.propertyKeysAndValues     // Catch: java.lang.Throwable -> L454
            r1.append(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r1)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r2 = r36
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r2 = r0.classOrPackageName     // Catch: java.lang.Throwable -> L454
            r1.append(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r1)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r2 = r35
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String[] r2 = r0.classOrPackageNames     // Catch: java.lang.Throwable -> L454
            java.lang.String r2 = java.util.Arrays.deepToString(r2)     // Catch: java.lang.Throwable -> L454
            r1.append(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r1)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r2 = r34
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String[] r2 = r0.buildCommand     // Catch: java.lang.Throwable -> L454
            java.lang.String r2 = java.util.Arrays.deepToString(r2)     // Catch: java.lang.Throwable -> L454
            r1.append(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r1)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r2 = r33
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String[] r2 = r0.buildCommand     // Catch: java.lang.Throwable -> L454
            java.lang.String r2 = java.util.Arrays.deepToString(r2)     // Catch: java.lang.Throwable -> L454
            r1.append(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r1)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r2 = r32
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L454
            java.io.File r2 = r0.workingDirectory     // Catch: java.lang.Throwable -> L454
            r1.append(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r1)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r2 = r31
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L454
            java.util.Map<java.lang.String, java.lang.String> r2 = r0.environmentVariables     // Catch: java.lang.Throwable -> L454
            r1.append(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r1)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r2 = r30
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String[] r2 = r0.compilerOptions     // Catch: java.lang.Throwable -> L454
            java.lang.String r2 = java.util.Arrays.deepToString(r2)     // Catch: java.lang.Throwable -> L454
            r1.append(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r1)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r2 = r29
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L454
            boolean r2 = r0.skip     // Catch: java.lang.Throwable -> L454
            r1.append(r2)     // Catch: java.lang.Throwable -> L454
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L454
            r14.debug(r1)     // Catch: java.lang.Throwable -> L454
            goto L457
        L454:
            r0 = move-exception
            goto L937
        L457:
            java.lang.String r1 = r0.targetDirectory     // Catch: java.lang.Throwable -> L454
            if (r1 == 0) goto L460
            org.apache.maven.project.MavenProject r2 = r0.project     // Catch: java.lang.Throwable -> L454
            r2.addCompileSourceRoot(r1)     // Catch: java.lang.Throwable -> L454
        L460:
            java.lang.String[] r1 = r0.targetDirectories     // Catch: java.lang.Throwable -> L454
            r2 = 0
            if (r1 == 0) goto L473
            int r3 = r1.length     // Catch: java.lang.Throwable -> L454
            r4 = r2
        L467:
            if (r4 >= r3) goto L473
            r5 = r1[r4]     // Catch: java.lang.Throwable -> L454
            org.apache.maven.project.MavenProject r6 = r0.project     // Catch: java.lang.Throwable -> L454
            r6.addCompileSourceRoot(r5)     // Catch: java.lang.Throwable -> L454
            int r4 = r4 + 1
            goto L467
        L473:
            boolean r1 = r0.skip     // Catch: java.lang.Throwable -> L454
            if (r1 == 0) goto L47d
            java.lang.String r0 = "Skipping execution of JavaCPP Builder"
            r14.info(r0)     // Catch: java.lang.Throwable -> L454
            return
        L47d:
            java.lang.String[] r1 = r0.classPaths     // Catch: java.lang.Throwable -> L454
            java.lang.String r3 = r0.classPath     // Catch: java.lang.Throwable -> L454
            java.lang.String[] r1 = merge(r1, r3)     // Catch: java.lang.Throwable -> L454
            r0.classPaths = r1     // Catch: java.lang.Throwable -> L454
            java.lang.String[] r1 = r0.classOrPackageNames     // Catch: java.lang.Throwable -> L454
            java.lang.String r3 = r0.classOrPackageName     // Catch: java.lang.Throwable -> L454
            java.lang.String[] r1 = merge(r1, r3)     // Catch: java.lang.Throwable -> L454
            r0.classOrPackageNames = r1     // Catch: java.lang.Throwable -> L454
            org.bytedeco.javacpp.tools.BuildMojo$1 r1 = new org.bytedeco.javacpp.tools.BuildMojo$1     // Catch: java.lang.Throwable -> L454
            r1.<init>(r0, r14)     // Catch: java.lang.Throwable -> L454
            org.bytedeco.javacpp.tools.Builder r3 = new org.bytedeco.javacpp.tools.Builder     // Catch: java.lang.Throwable -> L454
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L454
            java.lang.String[] r1 = r0.classPaths     // Catch: java.lang.Throwable -> L454
            org.bytedeco.javacpp.tools.Builder r1 = r3.classPaths(r1)     // Catch: java.lang.Throwable -> L454
            java.lang.String r3 = r0.encoding     // Catch: java.lang.Throwable -> L454
            org.bytedeco.javacpp.tools.Builder r1 = r1.encoding(r3)     // Catch: java.lang.Throwable -> L454
            java.io.File r3 = r0.outputDirectory     // Catch: java.lang.Throwable -> L454
            org.bytedeco.javacpp.tools.Builder r1 = r1.outputDirectory(r3)     // Catch: java.lang.Throwable -> L454
            java.lang.String r3 = r0.outputName     // Catch: java.lang.Throwable -> L454
            org.bytedeco.javacpp.tools.Builder r1 = r1.outputName(r3)     // Catch: java.lang.Throwable -> L454
            boolean r3 = r0.clean     // Catch: java.lang.Throwable -> L454
            org.bytedeco.javacpp.tools.Builder r1 = r1.clean(r3)     // Catch: java.lang.Throwable -> L454
            boolean r3 = r0.generate     // Catch: java.lang.Throwable -> L454
            org.bytedeco.javacpp.tools.Builder r1 = r1.generate(r3)     // Catch: java.lang.Throwable -> L454
            boolean r3 = r0.compile     // Catch: java.lang.Throwable -> L454
            org.bytedeco.javacpp.tools.Builder r1 = r1.compile(r3)     // Catch: java.lang.Throwable -> L454
            boolean r3 = r0.deleteJniFiles     // Catch: java.lang.Throwable -> L454
            org.bytedeco.javacpp.tools.Builder r1 = r1.deleteJniFiles(r3)     // Catch: java.lang.Throwable -> L454
            boolean r3 = r0.header     // Catch: java.lang.Throwable -> L454
            org.bytedeco.javacpp.tools.Builder r1 = r1.header(r3)     // Catch: java.lang.Throwable -> L454
            boolean r3 = r0.copyLibs     // Catch: java.lang.Throwable -> L454
            org.bytedeco.javacpp.tools.Builder r1 = r1.copyLibs(r3)     // Catch: java.lang.Throwable -> L454
            boolean r3 = r0.copyResources     // Catch: java.lang.Throwable -> L454
            org.bytedeco.javacpp.tools.Builder r1 = r1.copyResources(r3)     // Catch: java.lang.Throwable -> L454
            java.lang.String r3 = r0.configDirectory     // Catch: java.lang.Throwable -> L454
            org.bytedeco.javacpp.tools.Builder r1 = r1.configDirectory(r3)     // Catch: java.lang.Throwable -> L454
            java.lang.String r3 = r0.jarPrefix     // Catch: java.lang.Throwable -> L454
            org.bytedeco.javacpp.tools.Builder r1 = r1.jarPrefix(r3)     // Catch: java.lang.Throwable -> L454
            java.lang.String r3 = r0.properties     // Catch: java.lang.Throwable -> L454
            org.bytedeco.javacpp.tools.Builder r1 = r1.properties(r3)     // Catch: java.lang.Throwable -> L454
            java.io.File r3 = r0.propertyFile     // Catch: java.lang.Throwable -> L454
            org.bytedeco.javacpp.tools.Builder r1 = r1.propertyFile(r3)     // Catch: java.lang.Throwable -> L454
            java.util.Properties r3 = r0.propertyKeysAndValues     // Catch: java.lang.Throwable -> L454
            org.bytedeco.javacpp.tools.Builder r1 = r1.properties(r3)     // Catch: java.lang.Throwable -> L454
            java.lang.String[] r3 = r0.classOrPackageNames     // Catch: java.lang.Throwable -> L454
            org.bytedeco.javacpp.tools.Builder r1 = r1.classesOrPackages(r3)     // Catch: java.lang.Throwable -> L454
            java.lang.String[] r3 = r0.buildCommand     // Catch: java.lang.Throwable -> L454
            org.bytedeco.javacpp.tools.Builder r1 = r1.buildCommand(r3)     // Catch: java.lang.Throwable -> L454
            java.io.File r3 = r0.workingDirectory     // Catch: java.lang.Throwable -> L454
            org.bytedeco.javacpp.tools.Builder r1 = r1.workingDirectory(r3)     // Catch: java.lang.Throwable -> L454
            java.util.Map<java.lang.String, java.lang.String> r3 = r0.environmentVariables     // Catch: java.lang.Throwable -> L454
            org.bytedeco.javacpp.tools.Builder r1 = r1.environmentVariables(r3)     // Catch: java.lang.Throwable -> L454
            java.lang.String[] r3 = r0.compilerOptions     // Catch: java.lang.Throwable -> L454
            org.bytedeco.javacpp.tools.Builder r1 = r1.compilerOptions(r3)     // Catch: java.lang.Throwable -> L454
            java.util.Properties r3 = r1.properties     // Catch: java.lang.Throwable -> L454
            java.lang.String r4 = "platform.extension"
            java.lang.String r4 = r3.getProperty(r4)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r5.<init>()     // Catch: java.lang.Throwable -> L454
            java.lang.String r6 = "Detected platform \""
            r5.append(r6)     // Catch: java.lang.Throwable -> L454
            java.lang.String r6 = org.bytedeco.javacpp.Loader.getPlatform()     // Catch: java.lang.Throwable -> L454
            r5.append(r6)     // Catch: java.lang.Throwable -> L454
            r6 = r28
            r5.append(r6)     // Catch: java.lang.Throwable -> L454
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L454
            r14.info(r5)     // Catch: java.lang.Throwable -> L454
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454
            r5.<init>()     // Catch: java.lang.Throwable -> L454
            java.lang.String r7 = "Building platform \""
            r5.append(r7)     // Catch: java.lang.Throwable -> L454
            r7 = r27
            java.lang.Object r8 = r3.get(r7)     // Catch: java.lang.Throwable -> L454
            r5.append(r8)     // Catch: java.lang.Throwable -> L454
            r5.append(r6)     // Catch: java.lang.Throwable -> L454
            java.lang.String r8 = ""
            if (r4 == 0) goto L573
            int r9 = r4.length()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            if (r9 <= 0) goto L573
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r9.<init>()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.String r10 = " with extension \""
            r9.append(r10)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r9.append(r4)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r9.append(r6)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.String r6 = r9.toString()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            goto L574
        L573:
            r6 = r8
        L574:
            r5.append(r6)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r14.info(r5)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.String r5 = "platform.host"
            java.lang.String r6 = org.bytedeco.javacpp.Loader.getPlatform()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r3.setProperty(r5, r6)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r5.<init>()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.Object r6 = r3.get(r7)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r5.append(r6)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            if (r4 == 0) goto L596
            goto L597
        L596:
            r4 = r8
        L597:
            r5.append(r4)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.String r4 = r5.toString()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.String r5 = "platform.module"
            r6 = 45
            r7 = 46
            java.lang.String r4 = r4.replace(r6, r7)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r3.setProperty(r5, r4)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.String r4 = "platform.path.separator"
            java.lang.String r4 = r3.getProperty(r4)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.String[] r5 = r0.buildPaths     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.String r6 = r0.buildPath     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.String[] r5 = merge(r5, r6)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            int r6 = r5.length     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r7 = r2
        L5bb:
            if (r7 >= r6) goto L5f9
            r9 = r5[r7]     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r10 = r26
            java.lang.String r11 = r3.getProperty(r10, r8)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            int r12 = r11.length()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            if (r12 == 0) goto L5e5
            boolean r12 = r11.endsWith(r4)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            if (r12 == 0) goto L5d2
            goto L5e5
        L5d2:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.<init>()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r11)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r4)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r9)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
        L5e0:
            java.lang.String r9 = r12.toString()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            goto L5f1
        L5e5:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.<init>()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r11)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r9)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            goto L5e0
        L5f1:
            r3.setProperty(r10, r9)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            int r7 = r7 + 1
            r26 = r10
            goto L5bb
        L5f9:
            java.lang.String[] r5 = r0.buildResources     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.String r6 = r0.buildResource     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.String[] r5 = merge(r5, r6)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            int r6 = r5.length     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r7 = r2
        L603:
            if (r7 >= r6) goto L641
            r9 = r5[r7]     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r10 = r25
            java.lang.String r11 = r3.getProperty(r10, r8)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            int r12 = r11.length()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            if (r12 == 0) goto L62d
            boolean r12 = r11.endsWith(r4)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            if (r12 == 0) goto L61a
            goto L62d
        L61a:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.<init>()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r11)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r4)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r9)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
        L628:
            java.lang.String r9 = r12.toString()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            goto L639
        L62d:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.<init>()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r11)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r9)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            goto L628
        L639:
            r3.setProperty(r10, r9)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            int r7 = r7 + 1
            r25 = r10
            goto L603
        L641:
            java.lang.String[] r5 = r0.includePaths     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.String r6 = r0.includePath     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.String[] r5 = merge(r5, r6)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            int r6 = r5.length     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r7 = r2
        L64b:
            if (r7 >= r6) goto L689
            r9 = r5[r7]     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r10 = r24
            java.lang.String r11 = r3.getProperty(r10, r8)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            int r12 = r11.length()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            if (r12 == 0) goto L675
            boolean r12 = r11.endsWith(r4)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            if (r12 == 0) goto L662
            goto L675
        L662:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.<init>()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r11)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r4)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r9)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
        L670:
            java.lang.String r9 = r12.toString()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            goto L681
        L675:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.<init>()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r11)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r9)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            goto L670
        L681:
            r3.setProperty(r10, r9)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            int r7 = r7 + 1
            r24 = r10
            goto L64b
        L689:
            java.lang.String[] r5 = r0.includeResources     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.String r6 = r0.includeResource     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.String[] r5 = merge(r5, r6)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            int r6 = r5.length     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r7 = r2
        L693:
            if (r7 >= r6) goto L6d1
            r9 = r5[r7]     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r10 = r23
            java.lang.String r11 = r3.getProperty(r10, r8)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            int r12 = r11.length()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            if (r12 == 0) goto L6bd
            boolean r12 = r11.endsWith(r4)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            if (r12 == 0) goto L6aa
            goto L6bd
        L6aa:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.<init>()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r11)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r4)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r9)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
        L6b8:
            java.lang.String r9 = r12.toString()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            goto L6c9
        L6bd:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.<init>()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r11)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r9)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            goto L6b8
        L6c9:
            r3.setProperty(r10, r9)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            int r7 = r7 + 1
            r23 = r10
            goto L693
        L6d1:
            java.lang.String[] r5 = r0.linkPaths     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.String r6 = r0.linkPath     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.String[] r5 = merge(r5, r6)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            int r6 = r5.length     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r7 = r2
        L6db:
            if (r7 >= r6) goto L719
            r9 = r5[r7]     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r10 = r22
            java.lang.String r11 = r3.getProperty(r10, r8)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            int r12 = r11.length()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            if (r12 == 0) goto L705
            boolean r12 = r11.endsWith(r4)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            if (r12 == 0) goto L6f2
            goto L705
        L6f2:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.<init>()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r11)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r4)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r9)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
        L700:
            java.lang.String r9 = r12.toString()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            goto L711
        L705:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.<init>()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r11)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r9)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            goto L700
        L711:
            r3.setProperty(r10, r9)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            int r7 = r7 + 1
            r22 = r10
            goto L6db
        L719:
            java.lang.String[] r5 = r0.linkResources     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.String r6 = r0.linkResource     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.String[] r5 = merge(r5, r6)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            int r6 = r5.length     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r7 = r2
        L723:
            if (r7 >= r6) goto L761
            r9 = r5[r7]     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r10 = r21
            java.lang.String r11 = r3.getProperty(r10, r8)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            int r12 = r11.length()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            if (r12 == 0) goto L74d
            boolean r12 = r11.endsWith(r4)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            if (r12 == 0) goto L73a
            goto L74d
        L73a:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.<init>()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r11)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r4)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r9)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
        L748:
            java.lang.String r9 = r12.toString()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            goto L759
        L74d:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.<init>()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r11)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r9)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            goto L748
        L759:
            r3.setProperty(r10, r9)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            int r7 = r7 + 1
            r21 = r10
            goto L723
        L761:
            java.lang.String[] r5 = r0.preloadPaths     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.String r6 = r0.preloadPath     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.String[] r5 = merge(r5, r6)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            int r6 = r5.length     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r7 = r2
        L76b:
            if (r7 >= r6) goto L7a9
            r9 = r5[r7]     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r10 = r20
            java.lang.String r11 = r3.getProperty(r10, r8)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            int r12 = r11.length()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            if (r12 == 0) goto L795
            boolean r12 = r11.endsWith(r4)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            if (r12 == 0) goto L782
            goto L795
        L782:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.<init>()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r11)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r4)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r9)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
        L790:
            java.lang.String r9 = r12.toString()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            goto L7a1
        L795:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.<init>()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r11)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r9)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            goto L790
        L7a1:
            r3.setProperty(r10, r9)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            int r7 = r7 + 1
            r20 = r10
            goto L76b
        L7a9:
            java.lang.String[] r5 = r0.preloadResources     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.String r6 = r0.preloadResource     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.String[] r5 = merge(r5, r6)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            int r6 = r5.length     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r7 = r2
        L7b3:
            if (r7 >= r6) goto L7f1
            r9 = r5[r7]     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r10 = r19
            java.lang.String r11 = r3.getProperty(r10, r8)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            int r12 = r11.length()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            if (r12 == 0) goto L7dd
            boolean r12 = r11.endsWith(r4)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            if (r12 == 0) goto L7ca
            goto L7dd
        L7ca:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.<init>()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r11)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r4)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r9)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
        L7d8:
            java.lang.String r9 = r12.toString()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            goto L7e9
        L7dd:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.<init>()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r11)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r9)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            goto L7d8
        L7e9:
            r3.setProperty(r10, r9)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            int r7 = r7 + 1
            r19 = r10
            goto L7b3
        L7f1:
            java.lang.String[] r5 = r0.resourcePaths     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.String r6 = r0.resourcePath     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.String[] r5 = merge(r5, r6)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            int r6 = r5.length     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r7 = r2
        L7fb:
            if (r7 >= r6) goto L839
            r9 = r5[r7]     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r10 = r18
            java.lang.String r11 = r3.getProperty(r10, r8)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            int r12 = r11.length()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            if (r12 == 0) goto L825
            boolean r12 = r11.endsWith(r4)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            if (r12 == 0) goto L812
            goto L825
        L812:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.<init>()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r11)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r4)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r9)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
        L820:
            java.lang.String r9 = r12.toString()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            goto L831
        L825:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.<init>()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r11)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r12.append(r9)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            goto L820
        L831:
            r3.setProperty(r10, r9)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            int r7 = r7 + 1
            r18 = r10
            goto L7fb
        L839:
            java.lang.String[] r5 = r0.executablePaths     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.String r6 = r0.executablePath     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.String[] r5 = merge(r5, r6)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            int r6 = r5.length     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
        L842:
            if (r2 >= r6) goto L880
            r7 = r5[r2]     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r9 = r17
            java.lang.String r10 = r3.getProperty(r9, r8)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            int r11 = r10.length()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            if (r11 == 0) goto L86c
            boolean r11 = r10.endsWith(r4)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            if (r11 == 0) goto L859
            goto L86c
        L859:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r11.<init>()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r11.append(r10)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r11.append(r4)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r11.append(r7)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
        L867:
            java.lang.String r7 = r11.toString()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            goto L878
        L86c:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r11.<init>()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r11.append(r10)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r11.append(r7)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            goto L867
        L878:
            r3.setProperty(r9, r7)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            int r2 = r2 + 1
            r17 = r9
            goto L842
        L880:
            org.apache.maven.project.MavenProject r2 = r0.project     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            org.apache.maven.model.Build r2 = r2.getBuild()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.String r2 = r2.getOutputDirectory()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r5 = r16
            r3.setProperty(r5, r2)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            org.apache.maven.plugin.descriptor.PluginDescriptor r2 = r0.plugin     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.util.List r2 = r2.getArtifacts()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
        L899:
            boolean r6 = r2.hasNext()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            if (r6 == 0) goto L8e1
            java.lang.Object r6 = r2.next()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            org.apache.maven.artifact.Artifact r6 = (org.apache.maven.artifact.Artifact) r6     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.io.File r6 = r6.getFile()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.String r6 = org.bytedeco.javacpp.Loader.getCanonicalPath(r6)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.String r7 = r3.getProperty(r5, r8)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            int r9 = r7.length()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            if (r9 == 0) goto L8d1
            boolean r9 = r7.endsWith(r4)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            if (r9 == 0) goto L8be
            goto L8d1
        L8be:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r9.<init>()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r9.append(r7)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r9.append(r4)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r9.append(r6)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
        L8cc:
            java.lang.String r6 = r9.toString()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            goto L8dd
        L8d1:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r9.<init>()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r9.append(r7)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r9.append(r6)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            goto L8cc
        L8dd:
            r3.setProperty(r5, r6)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            goto L899
        L8e1:
            org.apache.maven.project.MavenProject r0 = r0.project     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.util.Properties r0 = r0.getProperties()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.util.Set r2 = r3.stringPropertyNames()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
        L8ef:
            boolean r4 = r2.hasNext()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            if (r4 == 0) goto L914
            java.lang.Object r4 = r2.next()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r5.<init>()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.String r6 = "javacpp."
            r5.append(r6)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r5.append(r4)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.String r4 = r3.getProperty(r4)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r0.setProperty(r5, r4)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            goto L8ef
        L914:
            java.io.File[] r0 = r1.build()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            boolean r1 = r14.isDebugEnabled()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            if (r1 == 0) goto L936
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r1.<init>()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.String r2 = "outputFiles: "
            r1.append(r2)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.String r0 = java.util.Arrays.deepToString(r0)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r1.append(r0)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
            r14.debug(r0)     // Catch: java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454 java.lang.Throwable -> L454
        L936:
            return
        L937:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Failed to execute JavaCPP Builder: "
            r1.<init>(r2)
            java.lang.String r2 = r0.getMessage()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r14.error(r1)
            org.apache.maven.plugin.MojoExecutionException r1 = new org.apache.maven.plugin.MojoExecutionException
            java.lang.String r2 = "Failed to execute JavaCPP Builder"
            r1.<init>(r2, r0)
            throw r1
    }
}
