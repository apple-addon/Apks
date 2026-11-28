.class public Lorg/bytedeco/javacpp/tools/BuildMojo;
.super Lorg/apache/maven/plugin/AbstractMojo;
.source "MusicApp"


# annotations
.annotation build Lorg/apache/maven/plugins/annotations/Mojo;
    defaultPhase = .enum Lorg/apache/maven/plugins/annotations/LifecyclePhase;->PROCESS_CLASSES:Lorg/apache/maven/plugins/annotations/LifecyclePhase;
    name = "build"
    threadSafe = true
.end annotation


# instance fields
.field buildCommand:[Ljava/lang/String;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        property = "javacpp.buildCommand"
    .end annotation
.end field

.field buildPath:Ljava/lang/String;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        property = "javacpp.buildPath"
    .end annotation
.end field

.field buildPaths:[Ljava/lang/String;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        property = "javacpp.buildPaths"
    .end annotation
.end field

.field buildResource:Ljava/lang/String;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        property = "javacpp.buildResource"
    .end annotation
.end field

.field buildResources:[Ljava/lang/String;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        property = "javacpp.buildResources"
    .end annotation
.end field

.field classOrPackageName:Ljava/lang/String;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        property = "javacpp.classOrPackageName"
    .end annotation
.end field

.field classOrPackageNames:[Ljava/lang/String;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        property = "javacpp.classOrPackageNames"
    .end annotation
.end field

.field classPath:Ljava/lang/String;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        defaultValue = "${project.build.outputDirectory}"
        property = "javacpp.classPath"
    .end annotation
.end field

.field classPaths:[Ljava/lang/String;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        property = "javacpp.classPaths"
    .end annotation
.end field

.field clean:Z
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        defaultValue = "false"
        property = "javacpp.clean"
    .end annotation
.end field

.field compile:Z
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        defaultValue = "true"
        property = "javacpp.compile"
    .end annotation
.end field

.field compilerOptions:[Ljava/lang/String;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        property = "javacpp.compilerOptions"
    .end annotation
.end field

.field configDirectory:Ljava/lang/String;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        property = "javacpp.configDirectory"
    .end annotation
.end field

.field copyLibs:Z
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        defaultValue = "false"
        property = "javacpp.copyLibs"
    .end annotation
.end field

.field copyResources:Z
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        defaultValue = "false"
        property = "javacpp.copyResources"
    .end annotation
.end field

.field deleteJniFiles:Z
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        defaultValue = "true"
        property = "javacpp.deleteJniFiles"
    .end annotation
.end field

.field encoding:Ljava/lang/String;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        property = "javacpp.encoding"
    .end annotation
.end field

.field environmentVariables:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        property = "javacpp.environmentVariables"
    .end annotation
.end field

.field executablePath:Ljava/lang/String;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        property = "javacpp.executablePath"
    .end annotation
.end field

.field executablePaths:[Ljava/lang/String;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        property = "javacpp.executablePaths"
    .end annotation
.end field

.field generate:Z
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        defaultValue = "true"
        property = "javacpp.generate"
    .end annotation
.end field

.field header:Z
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        defaultValue = "false"
        property = "javacpp.header"
    .end annotation
.end field

.field includePath:Ljava/lang/String;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        property = "javacpp.includePath"
    .end annotation
.end field

.field includePaths:[Ljava/lang/String;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        property = "javacpp.includePaths"
    .end annotation
.end field

.field includeResource:Ljava/lang/String;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        property = "javacpp.includeResource"
    .end annotation
.end field

.field includeResources:[Ljava/lang/String;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        property = "javacpp.includeResources"
    .end annotation
.end field

.field jarPrefix:Ljava/lang/String;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        property = "javacpp.jarPrefix"
    .end annotation
.end field

.field linkPath:Ljava/lang/String;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        property = "javacpp.linkPath"
    .end annotation
.end field

.field linkPaths:[Ljava/lang/String;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        property = "javacpp.linkPaths"
    .end annotation
.end field

.field linkResource:Ljava/lang/String;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        property = "javacpp.linkResource"
    .end annotation
.end field

.field linkResources:[Ljava/lang/String;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        property = "javacpp.linkResources"
    .end annotation
.end field

.field outputDirectory:Ljava/io/File;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        property = "javacpp.outputDirectory"
    .end annotation
.end field

.field outputName:Ljava/lang/String;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        property = "javacpp.outputName"
    .end annotation
.end field

.field plugin:Lorg/apache/maven/plugin/descriptor/PluginDescriptor;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        defaultValue = "${plugin}"
        readonly = true
        required = true
    .end annotation
.end field

.field preloadPath:Ljava/lang/String;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        property = "javacpp.preloadPath"
    .end annotation
.end field

.field preloadPaths:[Ljava/lang/String;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        property = "javacpp.preloadPaths"
    .end annotation
.end field

.field preloadResource:Ljava/lang/String;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        property = "javacpp.preloadResource"
    .end annotation
.end field

.field preloadResources:[Ljava/lang/String;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        property = "javacpp.preloadResources"
    .end annotation
.end field

.field project:Lorg/apache/maven/project/MavenProject;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        defaultValue = "${project}"
        readonly = true
        required = true
    .end annotation
.end field

.field properties:Ljava/lang/String;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        property = "javacpp.properties"
    .end annotation
.end field

.field propertyFile:Ljava/io/File;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        property = "javacpp.propertyFile"
    .end annotation
.end field

.field propertyKeysAndValues:Ljava/util/Properties;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        property = "javacpp.propertyKeysAndValues"
    .end annotation
.end field

.field resourcePath:Ljava/lang/String;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        property = "javacpp.resourcePath"
    .end annotation
.end field

.field resourcePaths:[Ljava/lang/String;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        property = "javacpp.resourcePaths"
    .end annotation
.end field

.field skip:Z
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        defaultValue = "false"
        property = "javacpp.skip"
    .end annotation
.end field

.field targetDirectories:[Ljava/lang/String;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        property = "javacpp.targetDirectories"
    .end annotation
.end field

.field targetDirectory:Ljava/lang/String;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        property = "javacpp.targetDirectory"
    .end annotation
.end field

.field workingDirectory:Ljava/io/File;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        property = "javacpp.workingDirectory"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Lorg/apache/maven/plugin/AbstractMojo;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->classPath:Ljava/lang/String;

    .line 6
    .line 7
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->classPaths:[Ljava/lang/String;

    .line 8
    .line 9
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->includePath:Ljava/lang/String;

    .line 10
    .line 11
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->includePaths:[Ljava/lang/String;

    .line 12
    .line 13
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->includeResource:Ljava/lang/String;

    .line 14
    .line 15
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->includeResources:[Ljava/lang/String;

    .line 16
    .line 17
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->buildPath:Ljava/lang/String;

    .line 18
    .line 19
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->buildPaths:[Ljava/lang/String;

    .line 20
    .line 21
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->buildResource:Ljava/lang/String;

    .line 22
    .line 23
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->buildResources:[Ljava/lang/String;

    .line 24
    .line 25
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->linkPath:Ljava/lang/String;

    .line 26
    .line 27
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->linkPaths:[Ljava/lang/String;

    .line 28
    .line 29
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->linkResource:Ljava/lang/String;

    .line 30
    .line 31
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->linkResources:[Ljava/lang/String;

    .line 32
    .line 33
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->preloadPath:Ljava/lang/String;

    .line 34
    .line 35
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->preloadPaths:[Ljava/lang/String;

    .line 36
    .line 37
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->preloadResource:Ljava/lang/String;

    .line 38
    .line 39
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->preloadResources:[Ljava/lang/String;

    .line 40
    .line 41
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->resourcePath:Ljava/lang/String;

    .line 42
    .line 43
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->resourcePaths:[Ljava/lang/String;

    .line 44
    .line 45
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->executablePath:Ljava/lang/String;

    .line 46
    .line 47
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->executablePaths:[Ljava/lang/String;

    .line 48
    .line 49
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->encoding:Ljava/lang/String;

    .line 50
    .line 51
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->outputDirectory:Ljava/io/File;

    .line 52
    .line 53
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->outputName:Ljava/lang/String;

    .line 54
    .line 55
    const/4 v1, 0x0

    .line 56
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->clean:Z

    .line 57
    .line 58
    const/4 v2, 0x1

    .line 59
    iput-boolean v2, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->generate:Z

    .line 60
    .line 61
    iput-boolean v2, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->compile:Z

    .line 62
    .line 63
    iput-boolean v2, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->deleteJniFiles:Z

    .line 64
    .line 65
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->header:Z

    .line 66
    .line 67
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->copyLibs:Z

    .line 68
    .line 69
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->copyResources:Z

    .line 70
    .line 71
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->configDirectory:Ljava/lang/String;

    .line 72
    .line 73
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->jarPrefix:Ljava/lang/String;

    .line 74
    .line 75
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->properties:Ljava/lang/String;

    .line 76
    .line 77
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->propertyFile:Ljava/io/File;

    .line 78
    .line 79
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->propertyKeysAndValues:Ljava/util/Properties;

    .line 80
    .line 81
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->classOrPackageName:Ljava/lang/String;

    .line 82
    .line 83
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->classOrPackageNames:[Ljava/lang/String;

    .line 84
    .line 85
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->buildCommand:[Ljava/lang/String;

    .line 86
    .line 87
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->targetDirectory:Ljava/lang/String;

    .line 88
    .line 89
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->targetDirectories:[Ljava/lang/String;

    .line 90
    .line 91
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->workingDirectory:Ljava/io/File;

    .line 92
    .line 93
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->environmentVariables:Ljava/util/Map;

    .line 94
    .line 95
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->compilerOptions:[Ljava/lang/String;

    .line 96
    .line 97
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/BuildMojo;->skip:Z

    .line 98
    .line 99
    return-void
.end method

.method public static merge([Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    array-length v2, p0

    .line 8
    add-int/2addr v2, v1

    .line 9
    invoke-static {p0, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, [Ljava/lang/String;

    .line 14
    .line 15
    array-length v2, p0

    .line 16
    sub-int/2addr v2, v1

    .line 17
    aput-object p1, p0, v2

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    if-eqz p1, :cond_1

    .line 21
    .line 22
    new-array p0, v1, [Ljava/lang/String;

    .line 23
    .line 24
    aput-object p1, p0, v0

    .line 25
    .line 26
    :cond_1
    :goto_0
    if-eqz p0, :cond_2

    .line 27
    .line 28
    return-object p0

    .line 29
    :cond_2
    new-array p0, v0, [Ljava/lang/String;

    .line 30
    .line 31
    return-object p0
.end method


# virtual methods
.method public execute()V
    .locals 61
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/apache/maven/plugin/MojoExecutionException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "platform.executablepath"

    .line 4
    .line 5
    const-string v2, "platform.resourcepath"

    .line 6
    .line 7
    const-string v3, "platform.preloadresource"

    .line 8
    .line 9
    const-string v4, "platform.preloadpath"

    .line 10
    .line 11
    const-string v5, "platform.linkresource"

    .line 12
    .line 13
    const-string v6, "platform.linkpath"

    .line 14
    .line 15
    const-string v7, "platform.includeresource"

    .line 16
    .line 17
    const-string v8, "platform.includepath"

    .line 18
    .line 19
    const-string v9, "platform.buildresource"

    .line 20
    .line 21
    const-string v10, "platform.buildpath"

    .line 22
    .line 23
    const-string v11, "platform"

    .line 24
    .line 25
    const-string v12, "platform.artifacts"

    .line 26
    .line 27
    const-string v13, "\""

    .line 28
    .line 29
    const-string v14, "skip: "

    .line 30
    .line 31
    const-string v15, "compilerOptions: "

    .line 32
    .line 33
    move-object/from16 v16, v12

    .line 34
    .line 35
    const-string v12, "environmentVariables: "

    .line 36
    .line 37
    move-object/from16 v17, v1

    .line 38
    .line 39
    const-string v1, "workingDirectory: "

    .line 40
    .line 41
    move-object/from16 v18, v2

    .line 42
    .line 43
    const-string v2, "targetDirectory: "

    .line 44
    .line 45
    move-object/from16 v19, v3

    .line 46
    .line 47
    const-string v3, "buildCommand: "

    .line 48
    .line 49
    move-object/from16 v20, v4

    .line 50
    .line 51
    const-string v4, "classOrPackageNames: "

    .line 52
    .line 53
    move-object/from16 v21, v5

    .line 54
    .line 55
    const-string v5, "classOrPackageName: "

    .line 56
    .line 57
    move-object/from16 v22, v6

    .line 58
    .line 59
    const-string v6, "propertyKeysAndValues: "

    .line 60
    .line 61
    move-object/from16 v23, v7

    .line 62
    .line 63
    const-string v7, "propertyFile: "

    .line 64
    .line 65
    move-object/from16 v24, v8

    .line 66
    .line 67
    const-string v8, "properties: "

    .line 68
    .line 69
    move-object/from16 v25, v9

    .line 70
    .line 71
    const-string v9, "jarPrefix: "

    .line 72
    .line 73
    move-object/from16 v26, v10

    .line 74
    .line 75
    const-string v10, "configDirectory: "

    .line 76
    .line 77
    move-object/from16 v27, v11

    .line 78
    .line 79
    const-string v11, "copyResources: "

    .line 80
    .line 81
    move-object/from16 v28, v13

    .line 82
    .line 83
    const-string v13, "copyLibs: "

    .line 84
    .line 85
    move-object/from16 v29, v14

    .line 86
    .line 87
    const-string v14, "header: "

    .line 88
    .line 89
    move-object/from16 v30, v15

    .line 90
    .line 91
    const-string v15, "deleteJniFiles: "

    .line 92
    .line 93
    move-object/from16 v31, v12

    .line 94
    .line 95
    const-string v12, "compile: "

    .line 96
    .line 97
    move-object/from16 v32, v1

    .line 98
    .line 99
    const-string v1, "generate: "

    .line 100
    .line 101
    move-object/from16 v33, v2

    .line 102
    .line 103
    const-string v2, "clean: "

    .line 104
    .line 105
    move-object/from16 v34, v3

    .line 106
    .line 107
    const-string v3, "outputName: "

    .line 108
    .line 109
    move-object/from16 v35, v4

    .line 110
    .line 111
    const-string v4, "outputDirectory: "

    .line 112
    .line 113
    move-object/from16 v36, v5

    .line 114
    .line 115
    const-string v5, "encoding: "

    .line 116
    .line 117
    move-object/from16 v37, v6

    .line 118
    .line 119
    const-string v6, "executablePaths: "

    .line 120
    .line 121
    move-object/from16 v38, v7

    .line 122
    .line 123
    const-string v7, "executablePath: "

    .line 124
    .line 125
    move-object/from16 v39, v8

    .line 126
    .line 127
    const-string v8, "resourcePaths: "

    .line 128
    .line 129
    move-object/from16 v40, v9

    .line 130
    .line 131
    const-string v9, "resourcePath: "

    .line 132
    .line 133
    move-object/from16 v41, v10

    .line 134
    .line 135
    const-string v10, "preloadResources: "

    .line 136
    .line 137
    move-object/from16 v42, v11

    .line 138
    .line 139
    const-string v11, "preloadResource: "

    .line 140
    .line 141
    move-object/from16 v43, v13

    .line 142
    .line 143
    const-string v13, "preloadPaths: "

    .line 144
    .line 145
    move-object/from16 v44, v14

    .line 146
    .line 147
    const-string v14, "preloadPath: "

    .line 148
    .line 149
    move-object/from16 v45, v15

    .line 150
    .line 151
    const-string v15, "linkResources: "

    .line 152
    .line 153
    move-object/from16 v46, v12

    .line 154
    .line 155
    const-string v12, "linkResource: "

    .line 156
    .line 157
    move-object/from16 v47, v1

    .line 158
    .line 159
    const-string v1, "linkPaths: "

    .line 160
    .line 161
    move-object/from16 v48, v2

    .line 162
    .line 163
    const-string v2, "linkPath: "

    .line 164
    .line 165
    move-object/from16 v49, v3

    .line 166
    .line 167
    const-string v3, "includeResources: "

    .line 168
    .line 169
    move-object/from16 v50, v4

    .line 170
    .line 171
    const-string v4, "includeResource: "

    .line 172
    .line 173
    move-object/from16 v51, v5

    .line 174
    .line 175
    const-string v5, "includePaths: "

    .line 176
    .line 177
    move-object/from16 v52, v6

    .line 178
    .line 179
    const-string v6, "includePath: "

    .line 180
    .line 181
    move-object/from16 v53, v7

    .line 182
    .line 183
    const-string v7, "buildResources: "

    .line 184
    .line 185
    move-object/from16 v54, v8

    .line 186
    .line 187
    const-string v8, "buildResource: "

    .line 188
    .line 189
    move-object/from16 v55, v9

    .line 190
    .line 191
    const-string v9, "buildPaths: "

    .line 192
    .line 193
    move-object/from16 v56, v10

    .line 194
    .line 195
    const-string v10, "buildPath: "

    .line 196
    .line 197
    move-object/from16 v57, v11

    .line 198
    .line 199
    const-string v11, "classPaths: "

    .line 200
    .line 201
    move-object/from16 v58, v13

    .line 202
    .line 203
    const-string v13, "classPath: "

    .line 204
    .line 205
    move-object/from16 v59, v14

    .line 206
    .line 207
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/BuildMojo;->getLog()Lorg/apache/maven/plugin/logging/Log;

    .line 208
    .line 209
    .line 210
    move-result-object v14

    .line 211
    :try_start_0
    invoke-interface {v14}, Lorg/apache/maven/plugin/logging/Log;->isDebugEnabled()Z

    .line 212
    .line 213
    .line 214
    move-result v60

    .line 215
    if-eqz v60, :cond_0

    .line 216
    .line 217
    move-object/from16 v60, v15

    .line 218
    .line 219
    new-instance v15, Ljava/lang/StringBuilder;

    .line 220
    .line 221
    invoke-direct {v15, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    iget-object v13, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->classPath:Ljava/lang/String;

    .line 225
    .line 226
    invoke-virtual {v15, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 227
    .line 228
    .line 229
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v13

    .line 233
    invoke-interface {v14, v13}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 234
    .line 235
    .line 236
    new-instance v13, Ljava/lang/StringBuilder;

    .line 237
    .line 238
    invoke-direct {v13, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    iget-object v11, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->classPaths:[Ljava/lang/String;

    .line 242
    .line 243
    invoke-static {v11}, Ljava/util/Arrays;->deepToString([Ljava/lang/Object;)Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v11

    .line 247
    invoke-virtual {v13, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 248
    .line 249
    .line 250
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v11

    .line 254
    invoke-interface {v14, v11}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 255
    .line 256
    .line 257
    new-instance v11, Ljava/lang/StringBuilder;

    .line 258
    .line 259
    invoke-direct {v11, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 260
    .line 261
    .line 262
    iget-object v10, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->buildPath:Ljava/lang/String;

    .line 263
    .line 264
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 265
    .line 266
    .line 267
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object v10

    .line 271
    invoke-interface {v14, v10}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 272
    .line 273
    .line 274
    new-instance v10, Ljava/lang/StringBuilder;

    .line 275
    .line 276
    invoke-direct {v10, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 277
    .line 278
    .line 279
    iget-object v9, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->buildPaths:[Ljava/lang/String;

    .line 280
    .line 281
    invoke-static {v9}, Ljava/util/Arrays;->deepToString([Ljava/lang/Object;)Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v9

    .line 285
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 286
    .line 287
    .line 288
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object v9

    .line 292
    invoke-interface {v14, v9}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 293
    .line 294
    .line 295
    new-instance v9, Ljava/lang/StringBuilder;

    .line 296
    .line 297
    invoke-direct {v9, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 298
    .line 299
    .line 300
    iget-object v8, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->buildResource:Ljava/lang/String;

    .line 301
    .line 302
    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 303
    .line 304
    .line 305
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v8

    .line 309
    invoke-interface {v14, v8}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 310
    .line 311
    .line 312
    new-instance v8, Ljava/lang/StringBuilder;

    .line 313
    .line 314
    invoke-direct {v8, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 315
    .line 316
    .line 317
    iget-object v7, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->buildResources:[Ljava/lang/String;

    .line 318
    .line 319
    invoke-static {v7}, Ljava/util/Arrays;->deepToString([Ljava/lang/Object;)Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object v7

    .line 323
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 324
    .line 325
    .line 326
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object v7

    .line 330
    invoke-interface {v14, v7}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 331
    .line 332
    .line 333
    new-instance v7, Ljava/lang/StringBuilder;

    .line 334
    .line 335
    invoke-direct {v7, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 336
    .line 337
    .line 338
    iget-object v6, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->includePath:Ljava/lang/String;

    .line 339
    .line 340
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 341
    .line 342
    .line 343
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 344
    .line 345
    .line 346
    move-result-object v6

    .line 347
    invoke-interface {v14, v6}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 348
    .line 349
    .line 350
    new-instance v6, Ljava/lang/StringBuilder;

    .line 351
    .line 352
    invoke-direct {v6, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 353
    .line 354
    .line 355
    iget-object v5, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->includePaths:[Ljava/lang/String;

    .line 356
    .line 357
    invoke-static {v5}, Ljava/util/Arrays;->deepToString([Ljava/lang/Object;)Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object v5

    .line 361
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 362
    .line 363
    .line 364
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object v5

    .line 368
    invoke-interface {v14, v5}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 369
    .line 370
    .line 371
    new-instance v5, Ljava/lang/StringBuilder;

    .line 372
    .line 373
    invoke-direct {v5, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 374
    .line 375
    .line 376
    iget-object v4, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->includeResource:Ljava/lang/String;

    .line 377
    .line 378
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 379
    .line 380
    .line 381
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 382
    .line 383
    .line 384
    move-result-object v4

    .line 385
    invoke-interface {v14, v4}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 386
    .line 387
    .line 388
    new-instance v4, Ljava/lang/StringBuilder;

    .line 389
    .line 390
    invoke-direct {v4, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 391
    .line 392
    .line 393
    iget-object v3, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->includeResources:[Ljava/lang/String;

    .line 394
    .line 395
    invoke-static {v3}, Ljava/util/Arrays;->deepToString([Ljava/lang/Object;)Ljava/lang/String;

    .line 396
    .line 397
    .line 398
    move-result-object v3

    .line 399
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 400
    .line 401
    .line 402
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 403
    .line 404
    .line 405
    move-result-object v3

    .line 406
    invoke-interface {v14, v3}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 407
    .line 408
    .line 409
    new-instance v3, Ljava/lang/StringBuilder;

    .line 410
    .line 411
    invoke-direct {v3, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 412
    .line 413
    .line 414
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->linkPath:Ljava/lang/String;

    .line 415
    .line 416
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 417
    .line 418
    .line 419
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 420
    .line 421
    .line 422
    move-result-object v2

    .line 423
    invoke-interface {v14, v2}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 424
    .line 425
    .line 426
    new-instance v2, Ljava/lang/StringBuilder;

    .line 427
    .line 428
    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 429
    .line 430
    .line 431
    iget-object v1, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->linkPaths:[Ljava/lang/String;

    .line 432
    .line 433
    invoke-static {v1}, Ljava/util/Arrays;->deepToString([Ljava/lang/Object;)Ljava/lang/String;

    .line 434
    .line 435
    .line 436
    move-result-object v1

    .line 437
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 438
    .line 439
    .line 440
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 441
    .line 442
    .line 443
    move-result-object v1

    .line 444
    invoke-interface {v14, v1}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 445
    .line 446
    .line 447
    new-instance v1, Ljava/lang/StringBuilder;

    .line 448
    .line 449
    invoke-direct {v1, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 450
    .line 451
    .line 452
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->linkResource:Ljava/lang/String;

    .line 453
    .line 454
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 455
    .line 456
    .line 457
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 458
    .line 459
    .line 460
    move-result-object v1

    .line 461
    invoke-interface {v14, v1}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 462
    .line 463
    .line 464
    new-instance v1, Ljava/lang/StringBuilder;

    .line 465
    .line 466
    move-object/from16 v2, v60

    .line 467
    .line 468
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 469
    .line 470
    .line 471
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->linkResources:[Ljava/lang/String;

    .line 472
    .line 473
    invoke-static {v2}, Ljava/util/Arrays;->deepToString([Ljava/lang/Object;)Ljava/lang/String;

    .line 474
    .line 475
    .line 476
    move-result-object v2

    .line 477
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 478
    .line 479
    .line 480
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 481
    .line 482
    .line 483
    move-result-object v1

    .line 484
    invoke-interface {v14, v1}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 485
    .line 486
    .line 487
    new-instance v1, Ljava/lang/StringBuilder;

    .line 488
    .line 489
    move-object/from16 v2, v59

    .line 490
    .line 491
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 492
    .line 493
    .line 494
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->preloadPath:Ljava/lang/String;

    .line 495
    .line 496
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 497
    .line 498
    .line 499
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 500
    .line 501
    .line 502
    move-result-object v1

    .line 503
    invoke-interface {v14, v1}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 504
    .line 505
    .line 506
    new-instance v1, Ljava/lang/StringBuilder;

    .line 507
    .line 508
    move-object/from16 v2, v58

    .line 509
    .line 510
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 511
    .line 512
    .line 513
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->preloadPaths:[Ljava/lang/String;

    .line 514
    .line 515
    invoke-static {v2}, Ljava/util/Arrays;->deepToString([Ljava/lang/Object;)Ljava/lang/String;

    .line 516
    .line 517
    .line 518
    move-result-object v2

    .line 519
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 520
    .line 521
    .line 522
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 523
    .line 524
    .line 525
    move-result-object v1

    .line 526
    invoke-interface {v14, v1}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 527
    .line 528
    .line 529
    new-instance v1, Ljava/lang/StringBuilder;

    .line 530
    .line 531
    move-object/from16 v2, v57

    .line 532
    .line 533
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 534
    .line 535
    .line 536
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->preloadResource:Ljava/lang/String;

    .line 537
    .line 538
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 539
    .line 540
    .line 541
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 542
    .line 543
    .line 544
    move-result-object v1

    .line 545
    invoke-interface {v14, v1}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 546
    .line 547
    .line 548
    new-instance v1, Ljava/lang/StringBuilder;

    .line 549
    .line 550
    move-object/from16 v2, v56

    .line 551
    .line 552
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 553
    .line 554
    .line 555
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->preloadResources:[Ljava/lang/String;

    .line 556
    .line 557
    invoke-static {v2}, Ljava/util/Arrays;->deepToString([Ljava/lang/Object;)Ljava/lang/String;

    .line 558
    .line 559
    .line 560
    move-result-object v2

    .line 561
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 562
    .line 563
    .line 564
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 565
    .line 566
    .line 567
    move-result-object v1

    .line 568
    invoke-interface {v14, v1}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 569
    .line 570
    .line 571
    new-instance v1, Ljava/lang/StringBuilder;

    .line 572
    .line 573
    move-object/from16 v2, v55

    .line 574
    .line 575
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 576
    .line 577
    .line 578
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->resourcePath:Ljava/lang/String;

    .line 579
    .line 580
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 581
    .line 582
    .line 583
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 584
    .line 585
    .line 586
    move-result-object v1

    .line 587
    invoke-interface {v14, v1}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 588
    .line 589
    .line 590
    new-instance v1, Ljava/lang/StringBuilder;

    .line 591
    .line 592
    move-object/from16 v2, v54

    .line 593
    .line 594
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 595
    .line 596
    .line 597
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->resourcePaths:[Ljava/lang/String;

    .line 598
    .line 599
    invoke-static {v2}, Ljava/util/Arrays;->deepToString([Ljava/lang/Object;)Ljava/lang/String;

    .line 600
    .line 601
    .line 602
    move-result-object v2

    .line 603
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 604
    .line 605
    .line 606
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 607
    .line 608
    .line 609
    move-result-object v1

    .line 610
    invoke-interface {v14, v1}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 611
    .line 612
    .line 613
    new-instance v1, Ljava/lang/StringBuilder;

    .line 614
    .line 615
    move-object/from16 v2, v53

    .line 616
    .line 617
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 618
    .line 619
    .line 620
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->executablePath:Ljava/lang/String;

    .line 621
    .line 622
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 623
    .line 624
    .line 625
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 626
    .line 627
    .line 628
    move-result-object v1

    .line 629
    invoke-interface {v14, v1}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 630
    .line 631
    .line 632
    new-instance v1, Ljava/lang/StringBuilder;

    .line 633
    .line 634
    move-object/from16 v2, v52

    .line 635
    .line 636
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 637
    .line 638
    .line 639
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->executablePaths:[Ljava/lang/String;

    .line 640
    .line 641
    invoke-static {v2}, Ljava/util/Arrays;->deepToString([Ljava/lang/Object;)Ljava/lang/String;

    .line 642
    .line 643
    .line 644
    move-result-object v2

    .line 645
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 646
    .line 647
    .line 648
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 649
    .line 650
    .line 651
    move-result-object v1

    .line 652
    invoke-interface {v14, v1}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 653
    .line 654
    .line 655
    new-instance v1, Ljava/lang/StringBuilder;

    .line 656
    .line 657
    move-object/from16 v2, v51

    .line 658
    .line 659
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 660
    .line 661
    .line 662
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->encoding:Ljava/lang/String;

    .line 663
    .line 664
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 665
    .line 666
    .line 667
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 668
    .line 669
    .line 670
    move-result-object v1

    .line 671
    invoke-interface {v14, v1}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 672
    .line 673
    .line 674
    new-instance v1, Ljava/lang/StringBuilder;

    .line 675
    .line 676
    move-object/from16 v2, v50

    .line 677
    .line 678
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 679
    .line 680
    .line 681
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->outputDirectory:Ljava/io/File;

    .line 682
    .line 683
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 684
    .line 685
    .line 686
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 687
    .line 688
    .line 689
    move-result-object v1

    .line 690
    invoke-interface {v14, v1}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 691
    .line 692
    .line 693
    new-instance v1, Ljava/lang/StringBuilder;

    .line 694
    .line 695
    move-object/from16 v2, v49

    .line 696
    .line 697
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 698
    .line 699
    .line 700
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->outputName:Ljava/lang/String;

    .line 701
    .line 702
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 703
    .line 704
    .line 705
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 706
    .line 707
    .line 708
    move-result-object v1

    .line 709
    invoke-interface {v14, v1}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 710
    .line 711
    .line 712
    new-instance v1, Ljava/lang/StringBuilder;

    .line 713
    .line 714
    move-object/from16 v2, v48

    .line 715
    .line 716
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 717
    .line 718
    .line 719
    iget-boolean v2, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->clean:Z

    .line 720
    .line 721
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 722
    .line 723
    .line 724
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 725
    .line 726
    .line 727
    move-result-object v1

    .line 728
    invoke-interface {v14, v1}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 729
    .line 730
    .line 731
    new-instance v1, Ljava/lang/StringBuilder;

    .line 732
    .line 733
    move-object/from16 v2, v47

    .line 734
    .line 735
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 736
    .line 737
    .line 738
    iget-boolean v2, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->generate:Z

    .line 739
    .line 740
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 741
    .line 742
    .line 743
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 744
    .line 745
    .line 746
    move-result-object v1

    .line 747
    invoke-interface {v14, v1}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 748
    .line 749
    .line 750
    new-instance v1, Ljava/lang/StringBuilder;

    .line 751
    .line 752
    move-object/from16 v2, v46

    .line 753
    .line 754
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 755
    .line 756
    .line 757
    iget-boolean v2, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->compile:Z

    .line 758
    .line 759
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 760
    .line 761
    .line 762
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 763
    .line 764
    .line 765
    move-result-object v1

    .line 766
    invoke-interface {v14, v1}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 767
    .line 768
    .line 769
    new-instance v1, Ljava/lang/StringBuilder;

    .line 770
    .line 771
    move-object/from16 v2, v45

    .line 772
    .line 773
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 774
    .line 775
    .line 776
    iget-boolean v2, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->deleteJniFiles:Z

    .line 777
    .line 778
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 779
    .line 780
    .line 781
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 782
    .line 783
    .line 784
    move-result-object v1

    .line 785
    invoke-interface {v14, v1}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 786
    .line 787
    .line 788
    new-instance v1, Ljava/lang/StringBuilder;

    .line 789
    .line 790
    move-object/from16 v2, v44

    .line 791
    .line 792
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 793
    .line 794
    .line 795
    iget-boolean v2, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->header:Z

    .line 796
    .line 797
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 798
    .line 799
    .line 800
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 801
    .line 802
    .line 803
    move-result-object v1

    .line 804
    invoke-interface {v14, v1}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 805
    .line 806
    .line 807
    new-instance v1, Ljava/lang/StringBuilder;

    .line 808
    .line 809
    move-object/from16 v2, v43

    .line 810
    .line 811
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 812
    .line 813
    .line 814
    iget-boolean v2, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->copyLibs:Z

    .line 815
    .line 816
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 817
    .line 818
    .line 819
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 820
    .line 821
    .line 822
    move-result-object v1

    .line 823
    invoke-interface {v14, v1}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 824
    .line 825
    .line 826
    new-instance v1, Ljava/lang/StringBuilder;

    .line 827
    .line 828
    move-object/from16 v2, v42

    .line 829
    .line 830
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 831
    .line 832
    .line 833
    iget-boolean v2, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->copyResources:Z

    .line 834
    .line 835
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 836
    .line 837
    .line 838
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 839
    .line 840
    .line 841
    move-result-object v1

    .line 842
    invoke-interface {v14, v1}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 843
    .line 844
    .line 845
    new-instance v1, Ljava/lang/StringBuilder;

    .line 846
    .line 847
    move-object/from16 v2, v41

    .line 848
    .line 849
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 850
    .line 851
    .line 852
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->configDirectory:Ljava/lang/String;

    .line 853
    .line 854
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 855
    .line 856
    .line 857
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 858
    .line 859
    .line 860
    move-result-object v1

    .line 861
    invoke-interface {v14, v1}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 862
    .line 863
    .line 864
    new-instance v1, Ljava/lang/StringBuilder;

    .line 865
    .line 866
    move-object/from16 v2, v40

    .line 867
    .line 868
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 869
    .line 870
    .line 871
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->jarPrefix:Ljava/lang/String;

    .line 872
    .line 873
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 874
    .line 875
    .line 876
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 877
    .line 878
    .line 879
    move-result-object v1

    .line 880
    invoke-interface {v14, v1}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 881
    .line 882
    .line 883
    new-instance v1, Ljava/lang/StringBuilder;

    .line 884
    .line 885
    move-object/from16 v2, v39

    .line 886
    .line 887
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 888
    .line 889
    .line 890
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->properties:Ljava/lang/String;

    .line 891
    .line 892
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 893
    .line 894
    .line 895
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 896
    .line 897
    .line 898
    move-result-object v1

    .line 899
    invoke-interface {v14, v1}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 900
    .line 901
    .line 902
    new-instance v1, Ljava/lang/StringBuilder;

    .line 903
    .line 904
    move-object/from16 v2, v38

    .line 905
    .line 906
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 907
    .line 908
    .line 909
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->propertyFile:Ljava/io/File;

    .line 910
    .line 911
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 912
    .line 913
    .line 914
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 915
    .line 916
    .line 917
    move-result-object v1

    .line 918
    invoke-interface {v14, v1}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 919
    .line 920
    .line 921
    new-instance v1, Ljava/lang/StringBuilder;

    .line 922
    .line 923
    move-object/from16 v2, v37

    .line 924
    .line 925
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 926
    .line 927
    .line 928
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->propertyKeysAndValues:Ljava/util/Properties;

    .line 929
    .line 930
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 931
    .line 932
    .line 933
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 934
    .line 935
    .line 936
    move-result-object v1

    .line 937
    invoke-interface {v14, v1}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 938
    .line 939
    .line 940
    new-instance v1, Ljava/lang/StringBuilder;

    .line 941
    .line 942
    move-object/from16 v2, v36

    .line 943
    .line 944
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 945
    .line 946
    .line 947
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->classOrPackageName:Ljava/lang/String;

    .line 948
    .line 949
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 950
    .line 951
    .line 952
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 953
    .line 954
    .line 955
    move-result-object v1

    .line 956
    invoke-interface {v14, v1}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 957
    .line 958
    .line 959
    new-instance v1, Ljava/lang/StringBuilder;

    .line 960
    .line 961
    move-object/from16 v2, v35

    .line 962
    .line 963
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 964
    .line 965
    .line 966
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->classOrPackageNames:[Ljava/lang/String;

    .line 967
    .line 968
    invoke-static {v2}, Ljava/util/Arrays;->deepToString([Ljava/lang/Object;)Ljava/lang/String;

    .line 969
    .line 970
    .line 971
    move-result-object v2

    .line 972
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 973
    .line 974
    .line 975
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 976
    .line 977
    .line 978
    move-result-object v1

    .line 979
    invoke-interface {v14, v1}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 980
    .line 981
    .line 982
    new-instance v1, Ljava/lang/StringBuilder;

    .line 983
    .line 984
    move-object/from16 v2, v34

    .line 985
    .line 986
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 987
    .line 988
    .line 989
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->buildCommand:[Ljava/lang/String;

    .line 990
    .line 991
    invoke-static {v2}, Ljava/util/Arrays;->deepToString([Ljava/lang/Object;)Ljava/lang/String;

    .line 992
    .line 993
    .line 994
    move-result-object v2

    .line 995
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 996
    .line 997
    .line 998
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 999
    .line 1000
    .line 1001
    move-result-object v1

    .line 1002
    invoke-interface {v14, v1}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 1003
    .line 1004
    .line 1005
    new-instance v1, Ljava/lang/StringBuilder;

    .line 1006
    .line 1007
    move-object/from16 v2, v33

    .line 1008
    .line 1009
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1010
    .line 1011
    .line 1012
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->buildCommand:[Ljava/lang/String;

    .line 1013
    .line 1014
    invoke-static {v2}, Ljava/util/Arrays;->deepToString([Ljava/lang/Object;)Ljava/lang/String;

    .line 1015
    .line 1016
    .line 1017
    move-result-object v2

    .line 1018
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1019
    .line 1020
    .line 1021
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1022
    .line 1023
    .line 1024
    move-result-object v1

    .line 1025
    invoke-interface {v14, v1}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 1026
    .line 1027
    .line 1028
    new-instance v1, Ljava/lang/StringBuilder;

    .line 1029
    .line 1030
    move-object/from16 v2, v32

    .line 1031
    .line 1032
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1033
    .line 1034
    .line 1035
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->workingDirectory:Ljava/io/File;

    .line 1036
    .line 1037
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1038
    .line 1039
    .line 1040
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1041
    .line 1042
    .line 1043
    move-result-object v1

    .line 1044
    invoke-interface {v14, v1}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 1045
    .line 1046
    .line 1047
    new-instance v1, Ljava/lang/StringBuilder;

    .line 1048
    .line 1049
    move-object/from16 v2, v31

    .line 1050
    .line 1051
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1052
    .line 1053
    .line 1054
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->environmentVariables:Ljava/util/Map;

    .line 1055
    .line 1056
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1057
    .line 1058
    .line 1059
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1060
    .line 1061
    .line 1062
    move-result-object v1

    .line 1063
    invoke-interface {v14, v1}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 1064
    .line 1065
    .line 1066
    new-instance v1, Ljava/lang/StringBuilder;

    .line 1067
    .line 1068
    move-object/from16 v2, v30

    .line 1069
    .line 1070
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1071
    .line 1072
    .line 1073
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->compilerOptions:[Ljava/lang/String;

    .line 1074
    .line 1075
    invoke-static {v2}, Ljava/util/Arrays;->deepToString([Ljava/lang/Object;)Ljava/lang/String;

    .line 1076
    .line 1077
    .line 1078
    move-result-object v2

    .line 1079
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1080
    .line 1081
    .line 1082
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1083
    .line 1084
    .line 1085
    move-result-object v1

    .line 1086
    invoke-interface {v14, v1}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 1087
    .line 1088
    .line 1089
    new-instance v1, Ljava/lang/StringBuilder;

    .line 1090
    .line 1091
    move-object/from16 v2, v29

    .line 1092
    .line 1093
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1094
    .line 1095
    .line 1096
    iget-boolean v2, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->skip:Z

    .line 1097
    .line 1098
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 1099
    .line 1100
    .line 1101
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1102
    .line 1103
    .line 1104
    move-result-object v1

    .line 1105
    invoke-interface {v14, v1}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V

    .line 1106
    .line 1107
    .line 1108
    goto :goto_0

    .line 1109
    :catch_0
    move-exception v0

    .line 1110
    goto/16 :goto_31

    .line 1111
    .line 1112
    :cond_0
    :goto_0
    iget-object v1, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->targetDirectory:Ljava/lang/String;

    .line 1113
    .line 1114
    if-eqz v1, :cond_1

    .line 1115
    .line 1116
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->project:Lorg/apache/maven/project/MavenProject;

    .line 1117
    .line 1118
    invoke-virtual {v2, v1}, Lorg/apache/maven/project/MavenProject;->addCompileSourceRoot(Ljava/lang/String;)V

    .line 1119
    .line 1120
    .line 1121
    :cond_1
    iget-object v1, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->targetDirectories:[Ljava/lang/String;

    .line 1122
    .line 1123
    const/4 v2, 0x0

    .line 1124
    if-eqz v1, :cond_2

    .line 1125
    .line 1126
    array-length v3, v1

    .line 1127
    move v4, v2

    .line 1128
    :goto_1
    if-ge v4, v3, :cond_2

    .line 1129
    .line 1130
    aget-object v5, v1, v4

    .line 1131
    .line 1132
    iget-object v6, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->project:Lorg/apache/maven/project/MavenProject;

    .line 1133
    .line 1134
    invoke-virtual {v6, v5}, Lorg/apache/maven/project/MavenProject;->addCompileSourceRoot(Ljava/lang/String;)V

    .line 1135
    .line 1136
    .line 1137
    add-int/lit8 v4, v4, 0x1

    .line 1138
    .line 1139
    goto :goto_1

    .line 1140
    :cond_2
    iget-boolean v1, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->skip:Z

    .line 1141
    .line 1142
    if-eqz v1, :cond_3

    .line 1143
    .line 1144
    const-string v0, "Skipping execution of JavaCPP Builder"

    .line 1145
    .line 1146
    invoke-interface {v14, v0}, Lorg/apache/maven/plugin/logging/Log;->info(Ljava/lang/CharSequence;)V

    .line 1147
    .line 1148
    .line 1149
    return-void

    .line 1150
    :cond_3
    iget-object v1, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->classPaths:[Ljava/lang/String;

    .line 1151
    .line 1152
    iget-object v3, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->classPath:Ljava/lang/String;

    .line 1153
    .line 1154
    invoke-static {v1, v3}, Lorg/bytedeco/javacpp/tools/BuildMojo;->merge([Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    .line 1155
    .line 1156
    .line 1157
    move-result-object v1

    .line 1158
    iput-object v1, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->classPaths:[Ljava/lang/String;

    .line 1159
    .line 1160
    iget-object v1, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->classOrPackageNames:[Ljava/lang/String;

    .line 1161
    .line 1162
    iget-object v3, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->classOrPackageName:Ljava/lang/String;

    .line 1163
    .line 1164
    invoke-static {v1, v3}, Lorg/bytedeco/javacpp/tools/BuildMojo;->merge([Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    .line 1165
    .line 1166
    .line 1167
    move-result-object v1

    .line 1168
    iput-object v1, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->classOrPackageNames:[Ljava/lang/String;

    .line 1169
    .line 1170
    new-instance v1, Lorg/bytedeco/javacpp/tools/BuildMojo$1;

    .line 1171
    .line 1172
    invoke-direct {v1, v0, v14}, Lorg/bytedeco/javacpp/tools/BuildMojo$1;-><init>(Lorg/bytedeco/javacpp/tools/BuildMojo;Lorg/apache/maven/plugin/logging/Log;)V

    .line 1173
    .line 1174
    .line 1175
    new-instance v3, Lorg/bytedeco/javacpp/tools/Builder;

    .line 1176
    .line 1177
    invoke-direct {v3, v1}, Lorg/bytedeco/javacpp/tools/Builder;-><init>(Lorg/bytedeco/javacpp/tools/Logger;)V

    .line 1178
    .line 1179
    .line 1180
    iget-object v1, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->classPaths:[Ljava/lang/String;

    .line 1181
    .line 1182
    invoke-virtual {v3, v1}, Lorg/bytedeco/javacpp/tools/Builder;->classPaths([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Builder;

    .line 1183
    .line 1184
    .line 1185
    move-result-object v1

    .line 1186
    iget-object v3, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->encoding:Ljava/lang/String;

    .line 1187
    .line 1188
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Builder;->encoding(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Builder;

    .line 1189
    .line 1190
    .line 1191
    move-result-object v1

    .line 1192
    iget-object v3, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->outputDirectory:Ljava/io/File;

    .line 1193
    .line 1194
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Builder;->outputDirectory(Ljava/io/File;)Lorg/bytedeco/javacpp/tools/Builder;

    .line 1195
    .line 1196
    .line 1197
    move-result-object v1

    .line 1198
    iget-object v3, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->outputName:Ljava/lang/String;

    .line 1199
    .line 1200
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Builder;->outputName(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Builder;

    .line 1201
    .line 1202
    .line 1203
    move-result-object v1

    .line 1204
    iget-boolean v3, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->clean:Z

    .line 1205
    .line 1206
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Builder;->clean(Z)Lorg/bytedeco/javacpp/tools/Builder;

    .line 1207
    .line 1208
    .line 1209
    move-result-object v1

    .line 1210
    iget-boolean v3, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->generate:Z

    .line 1211
    .line 1212
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Builder;->generate(Z)Lorg/bytedeco/javacpp/tools/Builder;

    .line 1213
    .line 1214
    .line 1215
    move-result-object v1

    .line 1216
    iget-boolean v3, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->compile:Z

    .line 1217
    .line 1218
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Builder;->compile(Z)Lorg/bytedeco/javacpp/tools/Builder;

    .line 1219
    .line 1220
    .line 1221
    move-result-object v1

    .line 1222
    iget-boolean v3, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->deleteJniFiles:Z

    .line 1223
    .line 1224
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Builder;->deleteJniFiles(Z)Lorg/bytedeco/javacpp/tools/Builder;

    .line 1225
    .line 1226
    .line 1227
    move-result-object v1

    .line 1228
    iget-boolean v3, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->header:Z

    .line 1229
    .line 1230
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Builder;->header(Z)Lorg/bytedeco/javacpp/tools/Builder;

    .line 1231
    .line 1232
    .line 1233
    move-result-object v1

    .line 1234
    iget-boolean v3, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->copyLibs:Z

    .line 1235
    .line 1236
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Builder;->copyLibs(Z)Lorg/bytedeco/javacpp/tools/Builder;

    .line 1237
    .line 1238
    .line 1239
    move-result-object v1

    .line 1240
    iget-boolean v3, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->copyResources:Z

    .line 1241
    .line 1242
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Builder;->copyResources(Z)Lorg/bytedeco/javacpp/tools/Builder;

    .line 1243
    .line 1244
    .line 1245
    move-result-object v1

    .line 1246
    iget-object v3, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->configDirectory:Ljava/lang/String;

    .line 1247
    .line 1248
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Builder;->configDirectory(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Builder;

    .line 1249
    .line 1250
    .line 1251
    move-result-object v1

    .line 1252
    iget-object v3, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->jarPrefix:Ljava/lang/String;

    .line 1253
    .line 1254
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Builder;->jarPrefix(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Builder;

    .line 1255
    .line 1256
    .line 1257
    move-result-object v1

    .line 1258
    iget-object v3, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->properties:Ljava/lang/String;

    .line 1259
    .line 1260
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Builder;->properties(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Builder;

    .line 1261
    .line 1262
    .line 1263
    move-result-object v1

    .line 1264
    iget-object v3, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->propertyFile:Ljava/io/File;

    .line 1265
    .line 1266
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Builder;->propertyFile(Ljava/io/File;)Lorg/bytedeco/javacpp/tools/Builder;

    .line 1267
    .line 1268
    .line 1269
    move-result-object v1

    .line 1270
    iget-object v3, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->propertyKeysAndValues:Ljava/util/Properties;

    .line 1271
    .line 1272
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Builder;->properties(Ljava/util/Properties;)Lorg/bytedeco/javacpp/tools/Builder;

    .line 1273
    .line 1274
    .line 1275
    move-result-object v1

    .line 1276
    iget-object v3, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->classOrPackageNames:[Ljava/lang/String;

    .line 1277
    .line 1278
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Builder;->classesOrPackages([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Builder;

    .line 1279
    .line 1280
    .line 1281
    move-result-object v1

    .line 1282
    iget-object v3, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->buildCommand:[Ljava/lang/String;

    .line 1283
    .line 1284
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Builder;->buildCommand([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Builder;

    .line 1285
    .line 1286
    .line 1287
    move-result-object v1

    .line 1288
    iget-object v3, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->workingDirectory:Ljava/io/File;

    .line 1289
    .line 1290
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Builder;->workingDirectory(Ljava/io/File;)Lorg/bytedeco/javacpp/tools/Builder;

    .line 1291
    .line 1292
    .line 1293
    move-result-object v1

    .line 1294
    iget-object v3, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->environmentVariables:Ljava/util/Map;

    .line 1295
    .line 1296
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Builder;->environmentVariables(Ljava/util/Map;)Lorg/bytedeco/javacpp/tools/Builder;

    .line 1297
    .line 1298
    .line 1299
    move-result-object v1

    .line 1300
    iget-object v3, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->compilerOptions:[Ljava/lang/String;

    .line 1301
    .line 1302
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Builder;->compilerOptions([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Builder;

    .line 1303
    .line 1304
    .line 1305
    move-result-object v1

    .line 1306
    iget-object v3, v1, Lorg/bytedeco/javacpp/tools/Builder;->properties:Ljava/util/Properties;

    .line 1307
    .line 1308
    const-string v4, "platform.extension"

    .line 1309
    .line 1310
    invoke-virtual {v3, v4}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 1311
    .line 1312
    .line 1313
    move-result-object v4

    .line 1314
    new-instance v5, Ljava/lang/StringBuilder;

    .line 1315
    .line 1316
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 1317
    .line 1318
    .line 1319
    const-string v6, "Detected platform \""

    .line 1320
    .line 1321
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1322
    .line 1323
    .line 1324
    invoke-static {}, Lorg/bytedeco/javacpp/Loader;->getPlatform()Ljava/lang/String;

    .line 1325
    .line 1326
    .line 1327
    move-result-object v6

    .line 1328
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1329
    .line 1330
    .line 1331
    move-object/from16 v6, v28

    .line 1332
    .line 1333
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1334
    .line 1335
    .line 1336
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1337
    .line 1338
    .line 1339
    move-result-object v5

    .line 1340
    invoke-interface {v14, v5}, Lorg/apache/maven/plugin/logging/Log;->info(Ljava/lang/CharSequence;)V

    .line 1341
    .line 1342
    .line 1343
    new-instance v5, Ljava/lang/StringBuilder;

    .line 1344
    .line 1345
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 1346
    .line 1347
    .line 1348
    const-string v7, "Building platform \""

    .line 1349
    .line 1350
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1351
    .line 1352
    .line 1353
    move-object/from16 v7, v27

    .line 1354
    .line 1355
    invoke-virtual {v3, v7}, Ljava/util/Properties;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1356
    .line 1357
    .line 1358
    move-result-object v8

    .line 1359
    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1360
    .line 1361
    .line 1362
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/NoClassDefFoundError; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Lorg/bytedeco/javacpp/tools/ParserException; {:try_start_0 .. :try_end_0} :catch_0

    .line 1363
    .line 1364
    .line 1365
    const-string v8, ""

    .line 1366
    .line 1367
    if-eqz v4, :cond_4

    .line 1368
    .line 1369
    :try_start_1
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 1370
    .line 1371
    .line 1372
    move-result v9

    .line 1373
    if-lez v9, :cond_4

    .line 1374
    .line 1375
    new-instance v9, Ljava/lang/StringBuilder;

    .line 1376
    .line 1377
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 1378
    .line 1379
    .line 1380
    const-string v10, " with extension \""

    .line 1381
    .line 1382
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1383
    .line 1384
    .line 1385
    invoke-virtual {v9, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1386
    .line 1387
    .line 1388
    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1389
    .line 1390
    .line 1391
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1392
    .line 1393
    .line 1394
    move-result-object v6

    .line 1395
    goto :goto_2

    .line 1396
    :cond_4
    move-object v6, v8

    .line 1397
    :goto_2
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1398
    .line 1399
    .line 1400
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1401
    .line 1402
    .line 1403
    move-result-object v5

    .line 1404
    invoke-interface {v14, v5}, Lorg/apache/maven/plugin/logging/Log;->info(Ljava/lang/CharSequence;)V

    .line 1405
    .line 1406
    .line 1407
    const-string v5, "platform.host"

    .line 1408
    .line 1409
    invoke-static {}, Lorg/bytedeco/javacpp/Loader;->getPlatform()Ljava/lang/String;

    .line 1410
    .line 1411
    .line 1412
    move-result-object v6

    .line 1413
    invoke-virtual {v3, v5, v6}, Ljava/util/Properties;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 1414
    .line 1415
    .line 1416
    new-instance v5, Ljava/lang/StringBuilder;

    .line 1417
    .line 1418
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 1419
    .line 1420
    .line 1421
    invoke-virtual {v3, v7}, Ljava/util/Properties;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1422
    .line 1423
    .line 1424
    move-result-object v6

    .line 1425
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1426
    .line 1427
    .line 1428
    if-eqz v4, :cond_5

    .line 1429
    .line 1430
    goto :goto_3

    .line 1431
    :cond_5
    move-object v4, v8

    .line 1432
    :goto_3
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1433
    .line 1434
    .line 1435
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1436
    .line 1437
    .line 1438
    move-result-object v4

    .line 1439
    const-string v5, "platform.module"

    .line 1440
    .line 1441
    const/16 v6, 0x2d

    .line 1442
    .line 1443
    const/16 v7, 0x2e

    .line 1444
    .line 1445
    invoke-virtual {v4, v6, v7}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 1446
    .line 1447
    .line 1448
    move-result-object v4

    .line 1449
    invoke-virtual {v3, v5, v4}, Ljava/util/Properties;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 1450
    .line 1451
    .line 1452
    const-string v4, "platform.path.separator"

    .line 1453
    .line 1454
    invoke-virtual {v3, v4}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 1455
    .line 1456
    .line 1457
    move-result-object v4

    .line 1458
    iget-object v5, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->buildPaths:[Ljava/lang/String;

    .line 1459
    .line 1460
    iget-object v6, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->buildPath:Ljava/lang/String;

    .line 1461
    .line 1462
    invoke-static {v5, v6}, Lorg/bytedeco/javacpp/tools/BuildMojo;->merge([Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    .line 1463
    .line 1464
    .line 1465
    move-result-object v5

    .line 1466
    array-length v6, v5

    .line 1467
    move v7, v2

    .line 1468
    :goto_4
    if-ge v7, v6, :cond_8

    .line 1469
    .line 1470
    aget-object v9, v5, v7

    .line 1471
    .line 1472
    move-object/from16 v10, v26

    .line 1473
    .line 1474
    invoke-virtual {v3, v10, v8}, Ljava/util/Properties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1475
    .line 1476
    .line 1477
    move-result-object v11

    .line 1478
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 1479
    .line 1480
    .line 1481
    move-result v12

    .line 1482
    if-eqz v12, :cond_7

    .line 1483
    .line 1484
    invoke-virtual {v11, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 1485
    .line 1486
    .line 1487
    move-result v12

    .line 1488
    if-eqz v12, :cond_6

    .line 1489
    .line 1490
    goto :goto_6

    .line 1491
    :cond_6
    new-instance v12, Ljava/lang/StringBuilder;

    .line 1492
    .line 1493
    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    .line 1494
    .line 1495
    .line 1496
    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1497
    .line 1498
    .line 1499
    invoke-virtual {v12, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1500
    .line 1501
    .line 1502
    invoke-virtual {v12, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1503
    .line 1504
    .line 1505
    :goto_5
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1506
    .line 1507
    .line 1508
    move-result-object v9

    .line 1509
    goto :goto_7

    .line 1510
    :cond_7
    :goto_6
    new-instance v12, Ljava/lang/StringBuilder;

    .line 1511
    .line 1512
    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    .line 1513
    .line 1514
    .line 1515
    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1516
    .line 1517
    .line 1518
    invoke-virtual {v12, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1519
    .line 1520
    .line 1521
    goto :goto_5

    .line 1522
    :goto_7
    invoke-virtual {v3, v10, v9}, Ljava/util/Properties;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 1523
    .line 1524
    .line 1525
    add-int/lit8 v7, v7, 0x1

    .line 1526
    .line 1527
    move-object/from16 v26, v10

    .line 1528
    .line 1529
    goto :goto_4

    .line 1530
    :cond_8
    iget-object v5, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->buildResources:[Ljava/lang/String;

    .line 1531
    .line 1532
    iget-object v6, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->buildResource:Ljava/lang/String;

    .line 1533
    .line 1534
    invoke-static {v5, v6}, Lorg/bytedeco/javacpp/tools/BuildMojo;->merge([Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    .line 1535
    .line 1536
    .line 1537
    move-result-object v5

    .line 1538
    array-length v6, v5

    .line 1539
    move v7, v2

    .line 1540
    :goto_8
    if-ge v7, v6, :cond_b

    .line 1541
    .line 1542
    aget-object v9, v5, v7

    .line 1543
    .line 1544
    move-object/from16 v10, v25

    .line 1545
    .line 1546
    invoke-virtual {v3, v10, v8}, Ljava/util/Properties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1547
    .line 1548
    .line 1549
    move-result-object v11

    .line 1550
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 1551
    .line 1552
    .line 1553
    move-result v12

    .line 1554
    if-eqz v12, :cond_a

    .line 1555
    .line 1556
    invoke-virtual {v11, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 1557
    .line 1558
    .line 1559
    move-result v12

    .line 1560
    if-eqz v12, :cond_9

    .line 1561
    .line 1562
    goto :goto_a

    .line 1563
    :cond_9
    new-instance v12, Ljava/lang/StringBuilder;

    .line 1564
    .line 1565
    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    .line 1566
    .line 1567
    .line 1568
    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1569
    .line 1570
    .line 1571
    invoke-virtual {v12, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1572
    .line 1573
    .line 1574
    invoke-virtual {v12, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1575
    .line 1576
    .line 1577
    :goto_9
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1578
    .line 1579
    .line 1580
    move-result-object v9

    .line 1581
    goto :goto_b

    .line 1582
    :cond_a
    :goto_a
    new-instance v12, Ljava/lang/StringBuilder;

    .line 1583
    .line 1584
    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    .line 1585
    .line 1586
    .line 1587
    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1588
    .line 1589
    .line 1590
    invoke-virtual {v12, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1591
    .line 1592
    .line 1593
    goto :goto_9

    .line 1594
    :goto_b
    invoke-virtual {v3, v10, v9}, Ljava/util/Properties;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 1595
    .line 1596
    .line 1597
    add-int/lit8 v7, v7, 0x1

    .line 1598
    .line 1599
    move-object/from16 v25, v10

    .line 1600
    .line 1601
    goto :goto_8

    .line 1602
    :cond_b
    iget-object v5, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->includePaths:[Ljava/lang/String;

    .line 1603
    .line 1604
    iget-object v6, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->includePath:Ljava/lang/String;

    .line 1605
    .line 1606
    invoke-static {v5, v6}, Lorg/bytedeco/javacpp/tools/BuildMojo;->merge([Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    .line 1607
    .line 1608
    .line 1609
    move-result-object v5

    .line 1610
    array-length v6, v5

    .line 1611
    move v7, v2

    .line 1612
    :goto_c
    if-ge v7, v6, :cond_e

    .line 1613
    .line 1614
    aget-object v9, v5, v7

    .line 1615
    .line 1616
    move-object/from16 v10, v24

    .line 1617
    .line 1618
    invoke-virtual {v3, v10, v8}, Ljava/util/Properties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1619
    .line 1620
    .line 1621
    move-result-object v11

    .line 1622
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 1623
    .line 1624
    .line 1625
    move-result v12

    .line 1626
    if-eqz v12, :cond_d

    .line 1627
    .line 1628
    invoke-virtual {v11, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 1629
    .line 1630
    .line 1631
    move-result v12

    .line 1632
    if-eqz v12, :cond_c

    .line 1633
    .line 1634
    goto :goto_e

    .line 1635
    :cond_c
    new-instance v12, Ljava/lang/StringBuilder;

    .line 1636
    .line 1637
    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    .line 1638
    .line 1639
    .line 1640
    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1641
    .line 1642
    .line 1643
    invoke-virtual {v12, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1644
    .line 1645
    .line 1646
    invoke-virtual {v12, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1647
    .line 1648
    .line 1649
    :goto_d
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1650
    .line 1651
    .line 1652
    move-result-object v9

    .line 1653
    goto :goto_f

    .line 1654
    :cond_d
    :goto_e
    new-instance v12, Ljava/lang/StringBuilder;

    .line 1655
    .line 1656
    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    .line 1657
    .line 1658
    .line 1659
    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1660
    .line 1661
    .line 1662
    invoke-virtual {v12, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1663
    .line 1664
    .line 1665
    goto :goto_d

    .line 1666
    :goto_f
    invoke-virtual {v3, v10, v9}, Ljava/util/Properties;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 1667
    .line 1668
    .line 1669
    add-int/lit8 v7, v7, 0x1

    .line 1670
    .line 1671
    move-object/from16 v24, v10

    .line 1672
    .line 1673
    goto :goto_c

    .line 1674
    :cond_e
    iget-object v5, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->includeResources:[Ljava/lang/String;

    .line 1675
    .line 1676
    iget-object v6, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->includeResource:Ljava/lang/String;

    .line 1677
    .line 1678
    invoke-static {v5, v6}, Lorg/bytedeco/javacpp/tools/BuildMojo;->merge([Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    .line 1679
    .line 1680
    .line 1681
    move-result-object v5

    .line 1682
    array-length v6, v5

    .line 1683
    move v7, v2

    .line 1684
    :goto_10
    if-ge v7, v6, :cond_11

    .line 1685
    .line 1686
    aget-object v9, v5, v7

    .line 1687
    .line 1688
    move-object/from16 v10, v23

    .line 1689
    .line 1690
    invoke-virtual {v3, v10, v8}, Ljava/util/Properties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1691
    .line 1692
    .line 1693
    move-result-object v11

    .line 1694
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 1695
    .line 1696
    .line 1697
    move-result v12

    .line 1698
    if-eqz v12, :cond_10

    .line 1699
    .line 1700
    invoke-virtual {v11, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 1701
    .line 1702
    .line 1703
    move-result v12

    .line 1704
    if-eqz v12, :cond_f

    .line 1705
    .line 1706
    goto :goto_12

    .line 1707
    :cond_f
    new-instance v12, Ljava/lang/StringBuilder;

    .line 1708
    .line 1709
    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    .line 1710
    .line 1711
    .line 1712
    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1713
    .line 1714
    .line 1715
    invoke-virtual {v12, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1716
    .line 1717
    .line 1718
    invoke-virtual {v12, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1719
    .line 1720
    .line 1721
    :goto_11
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1722
    .line 1723
    .line 1724
    move-result-object v9

    .line 1725
    goto :goto_13

    .line 1726
    :cond_10
    :goto_12
    new-instance v12, Ljava/lang/StringBuilder;

    .line 1727
    .line 1728
    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    .line 1729
    .line 1730
    .line 1731
    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1732
    .line 1733
    .line 1734
    invoke-virtual {v12, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1735
    .line 1736
    .line 1737
    goto :goto_11

    .line 1738
    :goto_13
    invoke-virtual {v3, v10, v9}, Ljava/util/Properties;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 1739
    .line 1740
    .line 1741
    add-int/lit8 v7, v7, 0x1

    .line 1742
    .line 1743
    move-object/from16 v23, v10

    .line 1744
    .line 1745
    goto :goto_10

    .line 1746
    :cond_11
    iget-object v5, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->linkPaths:[Ljava/lang/String;

    .line 1747
    .line 1748
    iget-object v6, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->linkPath:Ljava/lang/String;

    .line 1749
    .line 1750
    invoke-static {v5, v6}, Lorg/bytedeco/javacpp/tools/BuildMojo;->merge([Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    .line 1751
    .line 1752
    .line 1753
    move-result-object v5

    .line 1754
    array-length v6, v5

    .line 1755
    move v7, v2

    .line 1756
    :goto_14
    if-ge v7, v6, :cond_14

    .line 1757
    .line 1758
    aget-object v9, v5, v7

    .line 1759
    .line 1760
    move-object/from16 v10, v22

    .line 1761
    .line 1762
    invoke-virtual {v3, v10, v8}, Ljava/util/Properties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1763
    .line 1764
    .line 1765
    move-result-object v11

    .line 1766
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 1767
    .line 1768
    .line 1769
    move-result v12

    .line 1770
    if-eqz v12, :cond_13

    .line 1771
    .line 1772
    invoke-virtual {v11, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 1773
    .line 1774
    .line 1775
    move-result v12

    .line 1776
    if-eqz v12, :cond_12

    .line 1777
    .line 1778
    goto :goto_16

    .line 1779
    :cond_12
    new-instance v12, Ljava/lang/StringBuilder;

    .line 1780
    .line 1781
    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    .line 1782
    .line 1783
    .line 1784
    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1785
    .line 1786
    .line 1787
    invoke-virtual {v12, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1788
    .line 1789
    .line 1790
    invoke-virtual {v12, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1791
    .line 1792
    .line 1793
    :goto_15
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1794
    .line 1795
    .line 1796
    move-result-object v9

    .line 1797
    goto :goto_17

    .line 1798
    :cond_13
    :goto_16
    new-instance v12, Ljava/lang/StringBuilder;

    .line 1799
    .line 1800
    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    .line 1801
    .line 1802
    .line 1803
    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1804
    .line 1805
    .line 1806
    invoke-virtual {v12, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1807
    .line 1808
    .line 1809
    goto :goto_15

    .line 1810
    :goto_17
    invoke-virtual {v3, v10, v9}, Ljava/util/Properties;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 1811
    .line 1812
    .line 1813
    add-int/lit8 v7, v7, 0x1

    .line 1814
    .line 1815
    move-object/from16 v22, v10

    .line 1816
    .line 1817
    goto :goto_14

    .line 1818
    :cond_14
    iget-object v5, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->linkResources:[Ljava/lang/String;

    .line 1819
    .line 1820
    iget-object v6, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->linkResource:Ljava/lang/String;

    .line 1821
    .line 1822
    invoke-static {v5, v6}, Lorg/bytedeco/javacpp/tools/BuildMojo;->merge([Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    .line 1823
    .line 1824
    .line 1825
    move-result-object v5

    .line 1826
    array-length v6, v5

    .line 1827
    move v7, v2

    .line 1828
    :goto_18
    if-ge v7, v6, :cond_17

    .line 1829
    .line 1830
    aget-object v9, v5, v7

    .line 1831
    .line 1832
    move-object/from16 v10, v21

    .line 1833
    .line 1834
    invoke-virtual {v3, v10, v8}, Ljava/util/Properties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1835
    .line 1836
    .line 1837
    move-result-object v11

    .line 1838
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 1839
    .line 1840
    .line 1841
    move-result v12

    .line 1842
    if-eqz v12, :cond_16

    .line 1843
    .line 1844
    invoke-virtual {v11, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 1845
    .line 1846
    .line 1847
    move-result v12

    .line 1848
    if-eqz v12, :cond_15

    .line 1849
    .line 1850
    goto :goto_1a

    .line 1851
    :cond_15
    new-instance v12, Ljava/lang/StringBuilder;

    .line 1852
    .line 1853
    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    .line 1854
    .line 1855
    .line 1856
    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1857
    .line 1858
    .line 1859
    invoke-virtual {v12, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1860
    .line 1861
    .line 1862
    invoke-virtual {v12, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1863
    .line 1864
    .line 1865
    :goto_19
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1866
    .line 1867
    .line 1868
    move-result-object v9

    .line 1869
    goto :goto_1b

    .line 1870
    :cond_16
    :goto_1a
    new-instance v12, Ljava/lang/StringBuilder;

    .line 1871
    .line 1872
    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    .line 1873
    .line 1874
    .line 1875
    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1876
    .line 1877
    .line 1878
    invoke-virtual {v12, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1879
    .line 1880
    .line 1881
    goto :goto_19

    .line 1882
    :goto_1b
    invoke-virtual {v3, v10, v9}, Ljava/util/Properties;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 1883
    .line 1884
    .line 1885
    add-int/lit8 v7, v7, 0x1

    .line 1886
    .line 1887
    move-object/from16 v21, v10

    .line 1888
    .line 1889
    goto :goto_18

    .line 1890
    :cond_17
    iget-object v5, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->preloadPaths:[Ljava/lang/String;

    .line 1891
    .line 1892
    iget-object v6, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->preloadPath:Ljava/lang/String;

    .line 1893
    .line 1894
    invoke-static {v5, v6}, Lorg/bytedeco/javacpp/tools/BuildMojo;->merge([Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    .line 1895
    .line 1896
    .line 1897
    move-result-object v5

    .line 1898
    array-length v6, v5

    .line 1899
    move v7, v2

    .line 1900
    :goto_1c
    if-ge v7, v6, :cond_1a

    .line 1901
    .line 1902
    aget-object v9, v5, v7

    .line 1903
    .line 1904
    move-object/from16 v10, v20

    .line 1905
    .line 1906
    invoke-virtual {v3, v10, v8}, Ljava/util/Properties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1907
    .line 1908
    .line 1909
    move-result-object v11

    .line 1910
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 1911
    .line 1912
    .line 1913
    move-result v12

    .line 1914
    if-eqz v12, :cond_19

    .line 1915
    .line 1916
    invoke-virtual {v11, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 1917
    .line 1918
    .line 1919
    move-result v12

    .line 1920
    if-eqz v12, :cond_18

    .line 1921
    .line 1922
    goto :goto_1e

    .line 1923
    :cond_18
    new-instance v12, Ljava/lang/StringBuilder;

    .line 1924
    .line 1925
    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    .line 1926
    .line 1927
    .line 1928
    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1929
    .line 1930
    .line 1931
    invoke-virtual {v12, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1932
    .line 1933
    .line 1934
    invoke-virtual {v12, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1935
    .line 1936
    .line 1937
    :goto_1d
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1938
    .line 1939
    .line 1940
    move-result-object v9

    .line 1941
    goto :goto_1f

    .line 1942
    :cond_19
    :goto_1e
    new-instance v12, Ljava/lang/StringBuilder;

    .line 1943
    .line 1944
    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    .line 1945
    .line 1946
    .line 1947
    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1948
    .line 1949
    .line 1950
    invoke-virtual {v12, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1951
    .line 1952
    .line 1953
    goto :goto_1d

    .line 1954
    :goto_1f
    invoke-virtual {v3, v10, v9}, Ljava/util/Properties;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 1955
    .line 1956
    .line 1957
    add-int/lit8 v7, v7, 0x1

    .line 1958
    .line 1959
    move-object/from16 v20, v10

    .line 1960
    .line 1961
    goto :goto_1c

    .line 1962
    :cond_1a
    iget-object v5, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->preloadResources:[Ljava/lang/String;

    .line 1963
    .line 1964
    iget-object v6, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->preloadResource:Ljava/lang/String;

    .line 1965
    .line 1966
    invoke-static {v5, v6}, Lorg/bytedeco/javacpp/tools/BuildMojo;->merge([Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    .line 1967
    .line 1968
    .line 1969
    move-result-object v5

    .line 1970
    array-length v6, v5

    .line 1971
    move v7, v2

    .line 1972
    :goto_20
    if-ge v7, v6, :cond_1d

    .line 1973
    .line 1974
    aget-object v9, v5, v7

    .line 1975
    .line 1976
    move-object/from16 v10, v19

    .line 1977
    .line 1978
    invoke-virtual {v3, v10, v8}, Ljava/util/Properties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1979
    .line 1980
    .line 1981
    move-result-object v11

    .line 1982
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 1983
    .line 1984
    .line 1985
    move-result v12

    .line 1986
    if-eqz v12, :cond_1c

    .line 1987
    .line 1988
    invoke-virtual {v11, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 1989
    .line 1990
    .line 1991
    move-result v12

    .line 1992
    if-eqz v12, :cond_1b

    .line 1993
    .line 1994
    goto :goto_22

    .line 1995
    :cond_1b
    new-instance v12, Ljava/lang/StringBuilder;

    .line 1996
    .line 1997
    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    .line 1998
    .line 1999
    .line 2000
    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2001
    .line 2002
    .line 2003
    invoke-virtual {v12, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2004
    .line 2005
    .line 2006
    invoke-virtual {v12, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2007
    .line 2008
    .line 2009
    :goto_21
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2010
    .line 2011
    .line 2012
    move-result-object v9

    .line 2013
    goto :goto_23

    .line 2014
    :cond_1c
    :goto_22
    new-instance v12, Ljava/lang/StringBuilder;

    .line 2015
    .line 2016
    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    .line 2017
    .line 2018
    .line 2019
    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2020
    .line 2021
    .line 2022
    invoke-virtual {v12, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2023
    .line 2024
    .line 2025
    goto :goto_21

    .line 2026
    :goto_23
    invoke-virtual {v3, v10, v9}, Ljava/util/Properties;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 2027
    .line 2028
    .line 2029
    add-int/lit8 v7, v7, 0x1

    .line 2030
    .line 2031
    move-object/from16 v19, v10

    .line 2032
    .line 2033
    goto :goto_20

    .line 2034
    :cond_1d
    iget-object v5, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->resourcePaths:[Ljava/lang/String;

    .line 2035
    .line 2036
    iget-object v6, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->resourcePath:Ljava/lang/String;

    .line 2037
    .line 2038
    invoke-static {v5, v6}, Lorg/bytedeco/javacpp/tools/BuildMojo;->merge([Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    .line 2039
    .line 2040
    .line 2041
    move-result-object v5

    .line 2042
    array-length v6, v5

    .line 2043
    move v7, v2

    .line 2044
    :goto_24
    if-ge v7, v6, :cond_20

    .line 2045
    .line 2046
    aget-object v9, v5, v7

    .line 2047
    .line 2048
    move-object/from16 v10, v18

    .line 2049
    .line 2050
    invoke-virtual {v3, v10, v8}, Ljava/util/Properties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 2051
    .line 2052
    .line 2053
    move-result-object v11

    .line 2054
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 2055
    .line 2056
    .line 2057
    move-result v12

    .line 2058
    if-eqz v12, :cond_1f

    .line 2059
    .line 2060
    invoke-virtual {v11, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 2061
    .line 2062
    .line 2063
    move-result v12

    .line 2064
    if-eqz v12, :cond_1e

    .line 2065
    .line 2066
    goto :goto_26

    .line 2067
    :cond_1e
    new-instance v12, Ljava/lang/StringBuilder;

    .line 2068
    .line 2069
    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    .line 2070
    .line 2071
    .line 2072
    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2073
    .line 2074
    .line 2075
    invoke-virtual {v12, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2076
    .line 2077
    .line 2078
    invoke-virtual {v12, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2079
    .line 2080
    .line 2081
    :goto_25
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2082
    .line 2083
    .line 2084
    move-result-object v9

    .line 2085
    goto :goto_27

    .line 2086
    :cond_1f
    :goto_26
    new-instance v12, Ljava/lang/StringBuilder;

    .line 2087
    .line 2088
    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    .line 2089
    .line 2090
    .line 2091
    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2092
    .line 2093
    .line 2094
    invoke-virtual {v12, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2095
    .line 2096
    .line 2097
    goto :goto_25

    .line 2098
    :goto_27
    invoke-virtual {v3, v10, v9}, Ljava/util/Properties;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 2099
    .line 2100
    .line 2101
    add-int/lit8 v7, v7, 0x1

    .line 2102
    .line 2103
    move-object/from16 v18, v10

    .line 2104
    .line 2105
    goto :goto_24

    .line 2106
    :cond_20
    iget-object v5, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->executablePaths:[Ljava/lang/String;

    .line 2107
    .line 2108
    iget-object v6, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->executablePath:Ljava/lang/String;

    .line 2109
    .line 2110
    invoke-static {v5, v6}, Lorg/bytedeco/javacpp/tools/BuildMojo;->merge([Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    .line 2111
    .line 2112
    .line 2113
    move-result-object v5

    .line 2114
    array-length v6, v5

    .line 2115
    :goto_28
    if-ge v2, v6, :cond_23

    .line 2116
    .line 2117
    aget-object v7, v5, v2

    .line 2118
    .line 2119
    move-object/from16 v9, v17

    .line 2120
    .line 2121
    invoke-virtual {v3, v9, v8}, Ljava/util/Properties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 2122
    .line 2123
    .line 2124
    move-result-object v10

    .line 2125
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 2126
    .line 2127
    .line 2128
    move-result v11

    .line 2129
    if-eqz v11, :cond_22

    .line 2130
    .line 2131
    invoke-virtual {v10, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 2132
    .line 2133
    .line 2134
    move-result v11

    .line 2135
    if-eqz v11, :cond_21

    .line 2136
    .line 2137
    goto :goto_2a

    .line 2138
    :cond_21
    new-instance v11, Ljava/lang/StringBuilder;

    .line 2139
    .line 2140
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 2141
    .line 2142
    .line 2143
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2144
    .line 2145
    .line 2146
    invoke-virtual {v11, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2147
    .line 2148
    .line 2149
    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2150
    .line 2151
    .line 2152
    :goto_29
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2153
    .line 2154
    .line 2155
    move-result-object v7

    .line 2156
    goto :goto_2b

    .line 2157
    :cond_22
    :goto_2a
    new-instance v11, Ljava/lang/StringBuilder;

    .line 2158
    .line 2159
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 2160
    .line 2161
    .line 2162
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2163
    .line 2164
    .line 2165
    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2166
    .line 2167
    .line 2168
    goto :goto_29

    .line 2169
    :goto_2b
    invoke-virtual {v3, v9, v7}, Ljava/util/Properties;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 2170
    .line 2171
    .line 2172
    add-int/lit8 v2, v2, 0x1

    .line 2173
    .line 2174
    move-object/from16 v17, v9

    .line 2175
    .line 2176
    goto :goto_28

    .line 2177
    :cond_23
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->project:Lorg/apache/maven/project/MavenProject;

    .line 2178
    .line 2179
    invoke-virtual {v2}, Lorg/apache/maven/project/MavenProject;->getBuild()Lorg/apache/maven/model/Build;

    .line 2180
    .line 2181
    .line 2182
    move-result-object v2

    .line 2183
    invoke-virtual {v2}, Lorg/apache/maven/model/Build;->getOutputDirectory()Ljava/lang/String;

    .line 2184
    .line 2185
    .line 2186
    move-result-object v2

    .line 2187
    move-object/from16 v5, v16

    .line 2188
    .line 2189
    invoke-virtual {v3, v5, v2}, Ljava/util/Properties;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 2190
    .line 2191
    .line 2192
    iget-object v2, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->plugin:Lorg/apache/maven/plugin/descriptor/PluginDescriptor;

    .line 2193
    .line 2194
    invoke-virtual {v2}, Lorg/apache/maven/plugin/descriptor/PluginDescriptor;->getArtifacts()Ljava/util/List;

    .line 2195
    .line 2196
    .line 2197
    move-result-object v2

    .line 2198
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2199
    .line 2200
    .line 2201
    move-result-object v2

    .line 2202
    :goto_2c
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 2203
    .line 2204
    .line 2205
    move-result v6

    .line 2206
    if-eqz v6, :cond_26

    .line 2207
    .line 2208
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 2209
    .line 2210
    .line 2211
    move-result-object v6

    .line 2212
    check-cast v6, Lorg/apache/maven/artifact/Artifact;

    .line 2213
    .line 2214
    invoke-interface {v6}, Lorg/apache/maven/artifact/Artifact;->getFile()Ljava/io/File;

    .line 2215
    .line 2216
    .line 2217
    move-result-object v6

    .line 2218
    invoke-static {v6}, Lorg/bytedeco/javacpp/Loader;->getCanonicalPath(Ljava/io/File;)Ljava/lang/String;

    .line 2219
    .line 2220
    .line 2221
    move-result-object v6

    .line 2222
    invoke-virtual {v3, v5, v8}, Ljava/util/Properties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 2223
    .line 2224
    .line 2225
    move-result-object v7

    .line 2226
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 2227
    .line 2228
    .line 2229
    move-result v9

    .line 2230
    if-eqz v9, :cond_25

    .line 2231
    .line 2232
    invoke-virtual {v7, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 2233
    .line 2234
    .line 2235
    move-result v9

    .line 2236
    if-eqz v9, :cond_24

    .line 2237
    .line 2238
    goto :goto_2e

    .line 2239
    :cond_24
    new-instance v9, Ljava/lang/StringBuilder;

    .line 2240
    .line 2241
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 2242
    .line 2243
    .line 2244
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2245
    .line 2246
    .line 2247
    invoke-virtual {v9, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2248
    .line 2249
    .line 2250
    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2251
    .line 2252
    .line 2253
    :goto_2d
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2254
    .line 2255
    .line 2256
    move-result-object v6

    .line 2257
    goto :goto_2f

    .line 2258
    :cond_25
    :goto_2e
    new-instance v9, Ljava/lang/StringBuilder;

    .line 2259
    .line 2260
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 2261
    .line 2262
    .line 2263
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2264
    .line 2265
    .line 2266
    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2267
    .line 2268
    .line 2269
    goto :goto_2d

    .line 2270
    :goto_2f
    invoke-virtual {v3, v5, v6}, Ljava/util/Properties;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 2271
    .line 2272
    .line 2273
    goto :goto_2c

    .line 2274
    :cond_26
    iget-object v0, v0, Lorg/bytedeco/javacpp/tools/BuildMojo;->project:Lorg/apache/maven/project/MavenProject;

    .line 2275
    .line 2276
    invoke-virtual {v0}, Lorg/apache/maven/project/MavenProject;->getProperties()Ljava/util/Properties;

    .line 2277
    .line 2278
    .line 2279
    move-result-object v0

    .line 2280
    invoke-virtual {v3}, Ljava/util/Properties;->stringPropertyNames()Ljava/util/Set;

    .line 2281
    .line 2282
    .line 2283
    move-result-object v2

    .line 2284
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 2285
    .line 2286
    .line 2287
    move-result-object v2

    .line 2288
    :goto_30
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 2289
    .line 2290
    .line 2291
    move-result v4

    .line 2292
    if-eqz v4, :cond_27

    .line 2293
    .line 2294
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 2295
    .line 2296
    .line 2297
    move-result-object v4

    .line 2298
    check-cast v4, Ljava/lang/String;

    .line 2299
    .line 2300
    new-instance v5, Ljava/lang/StringBuilder;

    .line 2301
    .line 2302
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 2303
    .line 2304
    .line 2305
    const-string v6, "javacpp."

    .line 2306
    .line 2307
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2308
    .line 2309
    .line 2310
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2311
    .line 2312
    .line 2313
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2314
    .line 2315
    .line 2316
    move-result-object v5

    .line 2317
    invoke-virtual {v3, v4}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 2318
    .line 2319
    .line 2320
    move-result-object v4

    .line 2321
    invoke-virtual {v0, v5, v4}, Ljava/util/Properties;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    .line 2322
    .line 2323
    .line 2324
    goto :goto_30

    .line 2325
    :cond_27
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Builder;->build()[Ljava/io/File;

    .line 2326
    .line 2327
    .line 2328
    move-result-object v0

    .line 2329
    invoke-interface {v14}, Lorg/apache/maven/plugin/logging/Log;->isDebugEnabled()Z

    .line 2330
    .line 2331
    .line 2332
    move-result v1

    .line 2333
    if-eqz v1, :cond_28

    .line 2334
    .line 2335
    new-instance v1, Ljava/lang/StringBuilder;

    .line 2336
    .line 2337
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 2338
    .line 2339
    .line 2340
    const-string v2, "outputFiles: "

    .line 2341
    .line 2342
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2343
    .line 2344
    .line 2345
    invoke-static {v0}, Ljava/util/Arrays;->deepToString([Ljava/lang/Object;)Ljava/lang/String;

    .line 2346
    .line 2347
    .line 2348
    move-result-object v0

    .line 2349
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2350
    .line 2351
    .line 2352
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2353
    .line 2354
    .line 2355
    move-result-object v0

    .line 2356
    invoke-interface {v14, v0}, Lorg/apache/maven/plugin/logging/Log;->debug(Ljava/lang/CharSequence;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/NoClassDefFoundError; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Lorg/bytedeco/javacpp/tools/ParserException; {:try_start_1 .. :try_end_1} :catch_0

    .line 2357
    .line 2358
    .line 2359
    :cond_28
    return-void

    .line 2360
    :goto_31
    new-instance v1, Ljava/lang/StringBuilder;

    .line 2361
    .line 2362
    const-string v2, "Failed to execute JavaCPP Builder: "

    .line 2363
    .line 2364
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 2365
    .line 2366
    .line 2367
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 2368
    .line 2369
    .line 2370
    move-result-object v2

    .line 2371
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2372
    .line 2373
    .line 2374
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 2375
    .line 2376
    .line 2377
    move-result-object v1

    .line 2378
    invoke-interface {v14, v1}, Lorg/apache/maven/plugin/logging/Log;->error(Ljava/lang/CharSequence;)V

    .line 2379
    .line 2380
    .line 2381
    new-instance v1, Lorg/apache/maven/plugin/MojoExecutionException;

    .line 2382
    .line 2383
    const-string v2, "Failed to execute JavaCPP Builder"

    .line 2384
    .line 2385
    invoke-direct {v1, v2, v0}, Lorg/apache/maven/plugin/MojoExecutionException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 2386
    .line 2387
    .line 2388
    throw v1
.end method
