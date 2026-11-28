.class public Lorg/bytedeco/javacpp/tools/CacheMojo;
.super Lorg/apache/maven/plugin/AbstractMojo;
.source "MusicApp"


# annotations
.annotation build Lorg/apache/maven/plugins/annotations/Mojo;
    defaultPhase = .enum Lorg/apache/maven/plugins/annotations/LifecyclePhase;->NONE:Lorg/apache/maven/plugins/annotations/LifecyclePhase;
    name = "cache"
    requiresDependencyResolution = .enum Lorg/apache/maven/plugins/annotations/ResolutionScope;->COMPILE_PLUS_RUNTIME:Lorg/apache/maven/plugins/annotations/ResolutionScope;
    threadSafe = true
.end annotation


# instance fields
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

.field plugin:Lorg/apache/maven/plugin/descriptor/PluginDescriptor;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        defaultValue = "${plugin}"
        readonly = true
        required = true
    .end annotation
.end field

.field project:Lorg/apache/maven/project/MavenProject;
    .annotation build Lorg/apache/maven/plugins/annotations/Parameter;
        defaultValue = "${project}"
        readonly = true
        required = true
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lorg/apache/maven/plugin/AbstractMojo;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/CacheMojo;->classOrPackageName:Ljava/lang/String;

    .line 6
    .line 7
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/CacheMojo;->classOrPackageNames:[Ljava/lang/String;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public execute()V
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/apache/maven/plugin/MojoExecutionException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/CacheMojo;->getLog()Lorg/apache/maven/plugin/logging/Log;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    new-instance v2, Lorg/bytedeco/javacpp/tools/CacheMojo$1;

    .line 7
    .line 8
    invoke-direct {v2, p0, v1}, Lorg/bytedeco/javacpp/tools/CacheMojo$1;-><init>(Lorg/bytedeco/javacpp/tools/CacheMojo;Lorg/apache/maven/plugin/logging/Log;)V

    .line 9
    .line 10
    .line 11
    new-instance v3, Lorg/bytedeco/javacpp/tools/CacheMojo$2;

    .line 12
    .line 13
    invoke-direct {v3, p0}, Lorg/bytedeco/javacpp/tools/CacheMojo$2;-><init>(Lorg/bytedeco/javacpp/tools/CacheMojo;)V

    .line 14
    .line 15
    .line 16
    :try_start_0
    iget-object v4, p0, Lorg/bytedeco/javacpp/tools/CacheMojo;->project:Lorg/apache/maven/project/MavenProject;

    .line 17
    .line 18
    invoke-virtual {v4}, Lorg/apache/maven/project/MavenProject;->getArtifacts()Ljava/util/Set;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    new-instance v5, Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 25
    .line 26
    .line 27
    new-instance v6, Lorg/bytedeco/javacpp/tools/UserClassLoader;

    .line 28
    .line 29
    invoke-direct {v6}, Lorg/bytedeco/javacpp/tools/UserClassLoader;-><init>()V

    .line 30
    .line 31
    .line 32
    new-instance v7, Lorg/bytedeco/javacpp/tools/ClassScanner;

    .line 33
    .line 34
    invoke-direct {v7, v2, v5, v6, v3}, Lorg/bytedeco/javacpp/tools/ClassScanner;-><init>(Lorg/bytedeco/javacpp/tools/Logger;Ljava/util/Collection;Lorg/bytedeco/javacpp/tools/UserClassLoader;Lorg/bytedeco/javacpp/tools/ClassFilter;)V

    .line 35
    .line 36
    .line 37
    iget-object v3, p0, Lorg/bytedeco/javacpp/tools/CacheMojo;->plugin:Lorg/apache/maven/plugin/descriptor/PluginDescriptor;

    .line 38
    .line 39
    invoke-virtual {v3}, Lorg/apache/maven/plugin/descriptor/PluginDescriptor;->getPluginArtifact()Lorg/apache/maven/artifact/Artifact;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    invoke-interface {v3}, Lorg/apache/maven/artifact/Artifact;->getFile()Ljava/io/File;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    invoke-virtual {v3}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    filled-new-array {v3}, [Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    invoke-virtual {v6, v3}, Lorg/bytedeco/javacpp/tools/UserClassLoader;->addPaths([Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 63
    .line 64
    .line 65
    move-result v4

    .line 66
    if-eqz v4, :cond_0

    .line 67
    .line 68
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    check-cast v4, Lorg/apache/maven/artifact/Artifact;

    .line 73
    .line 74
    invoke-interface {v4}, Lorg/apache/maven/artifact/Artifact;->getFile()Ljava/io/File;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    invoke-virtual {v4}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    filled-new-array {v4}, [Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    invoke-virtual {v6, v4}, Lorg/bytedeco/javacpp/tools/UserClassLoader;->addPaths([Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :catch_0
    move-exception p0

    .line 91
    goto/16 :goto_5

    .line 92
    .line 93
    :cond_0
    iget-object v3, p0, Lorg/bytedeco/javacpp/tools/CacheMojo;->classOrPackageNames:[Ljava/lang/String;

    .line 94
    .line 95
    iget-object v4, p0, Lorg/bytedeco/javacpp/tools/CacheMojo;->classOrPackageName:Ljava/lang/String;

    .line 96
    .line 97
    invoke-static {v3, v4}, Lorg/bytedeco/javacpp/tools/BuildMojo;->merge([Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    iput-object v3, p0, Lorg/bytedeco/javacpp/tools/CacheMojo;->classOrPackageNames:[Ljava/lang/String;

    .line 102
    .line 103
    const/4 v4, 0x0

    .line 104
    if-eqz v3, :cond_2

    .line 105
    .line 106
    array-length v8, v3

    .line 107
    if-nez v8, :cond_1

    .line 108
    .line 109
    goto :goto_2

    .line 110
    :cond_1
    array-length v8, v3

    .line 111
    move v9, v4

    .line 112
    :goto_1
    if-ge v9, v8, :cond_3

    .line 113
    .line 114
    aget-object v10, v3, v9

    .line 115
    .line 116
    invoke-virtual {v7, v10}, Lorg/bytedeco/javacpp/tools/ClassScanner;->addClassOrPackage(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    add-int/2addr v9, v0

    .line 120
    goto :goto_1

    .line 121
    :cond_2
    :goto_2
    const/4 v3, 0x0

    .line 122
    invoke-virtual {v7, v3, v0}, Lorg/bytedeco/javacpp/tools/ClassScanner;->addPackage(Ljava/lang/String;Z)V

    .line 123
    .line 124
    .line 125
    :cond_3
    new-instance v3, Ljava/util/LinkedHashSet;

    .line 126
    .line 127
    invoke-direct {v3}, Ljava/util/LinkedHashSet;-><init>()V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 131
    .line 132
    .line 133
    move-result-object v7

    .line 134
    :catch_1
    :cond_4
    :goto_3
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 135
    .line 136
    .line 137
    move-result v8

    .line 138
    if-eqz v8, :cond_5

    .line 139
    .line 140
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v8

    .line 144
    check-cast v8, Ljava/lang/Class;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/NoClassDefFoundError; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    .line 145
    .line 146
    :try_start_1
    const-string v9, "cachePackage"

    .line 147
    .line 148
    new-array v10, v4, [Ljava/lang/Class;

    .line 149
    .line 150
    invoke-virtual {v8, v9, v10}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 151
    .line 152
    .line 153
    move-result-object v9

    .line 154
    new-instance v10, Ljava/lang/StringBuilder;

    .line 155
    .line 156
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 157
    .line 158
    .line 159
    const-string v11, "Caching "

    .line 160
    .line 161
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v10

    .line 171
    invoke-virtual {v2, v10}, Lorg/bytedeco/javacpp/tools/CacheMojo$1;->info(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    new-array v10, v4, [Ljava/lang/Object;

    .line 175
    .line 176
    invoke-virtual {v9, v8, v10}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v8

    .line 180
    check-cast v8, Ljava/io/File;

    .line 181
    .line 182
    if-eqz v8, :cond_4

    .line 183
    .line 184
    invoke-static {v8}, Lorg/bytedeco/javacpp/Loader;->getCanonicalPath(Ljava/io/File;)Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v8

    .line 188
    invoke-virtual {v3, v8}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catch Ljava/lang/NoSuchMethodException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/NoClassDefFoundError; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_1 .. :try_end_1} :catch_0

    .line 189
    .line 190
    .line 191
    goto :goto_3

    .line 192
    :cond_5
    :try_start_2
    const-string v2, "org.bytedeco.javacpp.Loader"

    .line 193
    .line 194
    invoke-static {v2, v0, v6}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    .line 195
    .line 196
    .line 197
    move-result-object v2

    .line 198
    const-string v6, "load"

    .line 199
    .line 200
    const-class v7, [Ljava/lang/Class;

    .line 201
    .line 202
    filled-new-array {v7}, [Ljava/lang/Class;

    .line 203
    .line 204
    .line 205
    move-result-object v7

    .line 206
    invoke-virtual {v2, v6, v7}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 207
    .line 208
    .line 209
    move-result-object v6

    .line 210
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 211
    .line 212
    .line 213
    move-result v7

    .line 214
    new-array v7, v7, [Ljava/lang/Class;

    .line 215
    .line 216
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v5

    .line 220
    filled-new-array {v5}, [Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object v5

    .line 224
    invoke-virtual {v6, v2, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v2

    .line 228
    check-cast v2, [Ljava/lang/String;

    .line 229
    .line 230
    new-instance v5, Ljava/util/LinkedHashSet;

    .line 231
    .line 232
    invoke-direct {v5}, Ljava/util/LinkedHashSet;-><init>()V

    .line 233
    .line 234
    .line 235
    array-length v6, v2

    .line 236
    :goto_4
    if-ge v4, v6, :cond_7

    .line 237
    .line 238
    aget-object v7, v2, v4

    .line 239
    .line 240
    if-eqz v7, :cond_6

    .line 241
    .line 242
    new-instance v8, Ljava/io/File;

    .line 243
    .line 244
    invoke-direct {v8, v7}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {v8}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v7

    .line 251
    invoke-virtual {v5, v7}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 252
    .line 253
    .line 254
    :cond_6
    add-int/2addr v4, v0

    .line 255
    goto :goto_4

    .line 256
    :cond_7
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 257
    .line 258
    new-instance v2, Ljava/lang/StringBuilder;

    .line 259
    .line 260
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 261
    .line 262
    .line 263
    const-string v4, "PATH="

    .line 264
    .line 265
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 266
    .line 267
    .line 268
    sget-object v4, Ljava/io/File;->pathSeparator:Ljava/lang/String;

    .line 269
    .line 270
    invoke-virtual {p0, v4, v5}, Lorg/bytedeco/javacpp/tools/CacheMojo;->join(Ljava/lang/String;Ljava/lang/Iterable;)Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object v5

    .line 274
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 275
    .line 276
    .line 277
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v2

    .line 281
    invoke-virtual {v0, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 285
    .line 286
    new-instance v2, Ljava/lang/StringBuilder;

    .line 287
    .line 288
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 289
    .line 290
    .line 291
    const-string v5, "PACKAGEPATH="

    .line 292
    .line 293
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 294
    .line 295
    .line 296
    invoke-virtual {p0, v4, v3}, Lorg/bytedeco/javacpp/tools/CacheMojo;->join(Ljava/lang/String;Ljava/lang/Iterable;)Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object p0

    .line 300
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 301
    .line 302
    .line 303
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object p0

    .line 307
    invoke-virtual {v0, p0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/lang/NoClassDefFoundError; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_2 .. :try_end_2} :catch_0

    .line 308
    .line 309
    .line 310
    return-void

    .line 311
    :goto_5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 312
    .line 313
    const-string v2, "Failed to execute JavaCPP Loader: "

    .line 314
    .line 315
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 316
    .line 317
    .line 318
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 319
    .line 320
    .line 321
    move-result-object v2

    .line 322
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 323
    .line 324
    .line 325
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v0

    .line 329
    invoke-interface {v1, v0}, Lorg/apache/maven/plugin/logging/Log;->error(Ljava/lang/CharSequence;)V

    .line 330
    .line 331
    .line 332
    new-instance v0, Lorg/apache/maven/plugin/MojoExecutionException;

    .line 333
    .line 334
    const-string v1, "Failed to execute JavaCPP Loader"

    .line 335
    .line 336
    invoke-direct {v0, v1, p0}, Lorg/apache/maven/plugin/MojoExecutionException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 337
    .line 338
    .line 339
    throw v0
.end method

.method public join(Ljava/lang/String;Ljava/lang/Iterable;)Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/Iterable<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string p2, ""

    .line 6
    .line 7
    move-object v0, p2

    .line 8
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Ljava/lang/String;

    .line 19
    .line 20
    invoke-static {v0}, LG3/f;->c(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-lez v0, :cond_0

    .line 29
    .line 30
    move-object v0, p1

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    move-object v0, p2

    .line 33
    :goto_1
    invoke-static {v2, v0, v1}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    return-object v0
.end method
