.class public Lorg/bytedeco/javacpp/Loader;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/bytedeco/javacpp/Loader$Helper;,
        Lorg/bytedeco/javacpp/Loader$Detector;
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Properties;
    inherit = {
        Lorg/bytedeco/javacpp/presets/javacpp;
    }
.end annotation


# static fields
.field private static final PLATFORM:Ljava/lang/String;

.field private static final WINDOWS:Z

.field static cacheDir:Ljava/io/File;

.field static cacheLibraries:Z

.field static canCreateSymbolicLink:Z

.field private static final classStack:Ljava/lang/ThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ThreadLocal<",
            "Ljava/util/Deque<",
            "Ljava/lang/Class<",
            "*>;>;>;"
        }
    .end annotation
.end field

.field static findLibraries:Z

.field static foundLibraries:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "[",
            "Ljava/net/URL;",
            ">;"
        }
    .end annotation
.end field

.field static loadedLibraries:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final logger:Lorg/bytedeco/javacpp/tools/Logger;

.field static memberOffsets:Ljava/util/WeakHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/WeakHashMap<",
            "Ljava/lang/Class<",
            "+",
            "Lorg/bytedeco/javacpp/Pointer;",
            ">;",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;>;"
        }
    .end annotation
.end field

.field static pathsFirst:Z

.field private static platformProperties:Ljava/util/Properties;

.field static tempDir:Ljava/io/File;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    const-class v0, Lorg/bytedeco/javacpp/Loader;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/bytedeco/javacpp/tools/Logger;->create(Ljava/lang/Class;)Lorg/bytedeco/javacpp/tools/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 8
    .line 9
    invoke-static {}, Lorg/bytedeco/javacpp/Loader$Detector;->getPlatform()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Lorg/bytedeco/javacpp/Loader;->PLATFORM:Ljava/lang/String;

    .line 14
    .line 15
    const-string v1, "windows"

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    sput-boolean v0, Lorg/bytedeco/javacpp/Loader;->WINDOWS:Z

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    sput-object v1, Lorg/bytedeco/javacpp/Loader;->platformProperties:Ljava/util/Properties;

    .line 25
    .line 26
    new-instance v2, Lorg/bytedeco/javacpp/Loader$1;

    .line 27
    .line 28
    invoke-direct {v2}, Lorg/bytedeco/javacpp/Loader$1;-><init>()V

    .line 29
    .line 30
    .line 31
    sput-object v2, Lorg/bytedeco/javacpp/Loader;->classStack:Ljava/lang/ThreadLocal;

    .line 32
    .line 33
    sput-object v1, Lorg/bytedeco/javacpp/Loader;->cacheDir:Ljava/io/File;

    .line 34
    .line 35
    sput-object v1, Lorg/bytedeco/javacpp/Loader;->tempDir:Ljava/io/File;

    .line 36
    .line 37
    new-instance v1, Ljava/util/HashMap;

    .line 38
    .line 39
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 40
    .line 41
    .line 42
    sput-object v1, Lorg/bytedeco/javacpp/Loader;->foundLibraries:Ljava/util/Map;

    .line 43
    .line 44
    new-instance v1, Ljava/util/HashMap;

    .line 45
    .line 46
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 47
    .line 48
    .line 49
    sput-object v1, Lorg/bytedeco/javacpp/Loader;->loadedLibraries:Ljava/util/Map;

    .line 50
    .line 51
    xor-int/lit8 v1, v0, 0x1

    .line 52
    .line 53
    sput-boolean v1, Lorg/bytedeco/javacpp/Loader;->canCreateSymbolicLink:Z

    .line 54
    .line 55
    const/4 v1, 0x0

    .line 56
    sput-boolean v1, Lorg/bytedeco/javacpp/Loader;->pathsFirst:Z

    .line 57
    .line 58
    const/4 v2, 0x1

    .line 59
    sput-boolean v2, Lorg/bytedeco/javacpp/Loader;->cacheLibraries:Z

    .line 60
    .line 61
    sput-boolean v2, Lorg/bytedeco/javacpp/Loader;->findLibraries:Z

    .line 62
    .line 63
    const-string v3, "org.bytedeco.javacpp.pathsfirst"

    .line 64
    .line 65
    const-string v4, "false"

    .line 66
    .line 67
    invoke-static {v3, v4}, Ljava/lang/System;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    invoke-virtual {v3}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    const-string v5, "org.bytedeco.javacpp.pathsFirst"

    .line 76
    .line 77
    invoke-static {v5, v3}, Ljava/lang/System;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    invoke-virtual {v3}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    const-string v5, "true"

    .line 86
    .line 87
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v6

    .line 91
    const-string v7, ""

    .line 92
    .line 93
    const-string v8, "t"

    .line 94
    .line 95
    if-nez v6, :cond_1

    .line 96
    .line 97
    invoke-virtual {v3, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v6

    .line 101
    if-nez v6, :cond_1

    .line 102
    .line 103
    invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v3

    .line 107
    if-eqz v3, :cond_0

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_0
    move v3, v1

    .line 111
    goto :goto_1

    .line 112
    :cond_1
    :goto_0
    move v3, v2

    .line 113
    :goto_1
    sput-boolean v3, Lorg/bytedeco/javacpp/Loader;->pathsFirst:Z

    .line 114
    .line 115
    if-eqz v0, :cond_2

    .line 116
    .line 117
    goto :goto_2

    .line 118
    :cond_2
    move-object v4, v5

    .line 119
    :goto_2
    const-string v0, "org.bytedeco.javacpp.cancreatesymboliclink"

    .line 120
    .line 121
    invoke-static {v0, v4}, Ljava/lang/System;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    const-string v3, "org.bytedeco.javacpp.canCreateSymbolicLink"

    .line 130
    .line 131
    invoke-static {v3, v0}, Ljava/lang/System;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result v3

    .line 143
    if-nez v3, :cond_4

    .line 144
    .line 145
    invoke-virtual {v0, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result v3

    .line 149
    if-nez v3, :cond_4

    .line 150
    .line 151
    invoke-virtual {v0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    move-result v0

    .line 155
    if-eqz v0, :cond_3

    .line 156
    .line 157
    goto :goto_3

    .line 158
    :cond_3
    move v0, v1

    .line 159
    goto :goto_4

    .line 160
    :cond_4
    :goto_3
    move v0, v2

    .line 161
    :goto_4
    sput-boolean v0, Lorg/bytedeco/javacpp/Loader;->canCreateSymbolicLink:Z

    .line 162
    .line 163
    const-string v0, "org.bytedeco.javacpp.cachelibraries"

    .line 164
    .line 165
    invoke-static {v0, v5}, Ljava/lang/System;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    const-string v3, "org.bytedeco.javacpp.cacheLibraries"

    .line 174
    .line 175
    invoke-static {v3, v0}, Ljava/lang/System;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result v3

    .line 187
    if-nez v3, :cond_6

    .line 188
    .line 189
    invoke-virtual {v0, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v3

    .line 193
    if-nez v3, :cond_6

    .line 194
    .line 195
    invoke-virtual {v0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    move-result v0

    .line 199
    if-eqz v0, :cond_5

    .line 200
    .line 201
    goto :goto_5

    .line 202
    :cond_5
    move v0, v1

    .line 203
    goto :goto_6

    .line 204
    :cond_6
    :goto_5
    move v0, v2

    .line 205
    :goto_6
    sput-boolean v0, Lorg/bytedeco/javacpp/Loader;->cacheLibraries:Z

    .line 206
    .line 207
    const-string v0, "org.bytedeco.javacpp.findlibraries"

    .line 208
    .line 209
    invoke-static {v0, v5}, Ljava/lang/System;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    const-string v3, "org.bytedeco.javacpp.findLibraries"

    .line 218
    .line 219
    invoke-static {v3, v0}, Ljava/lang/System;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v0

    .line 223
    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    move-result v3

    .line 231
    if-nez v3, :cond_7

    .line 232
    .line 233
    invoke-virtual {v0, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 234
    .line 235
    .line 236
    move-result v3

    .line 237
    if-nez v3, :cond_7

    .line 238
    .line 239
    invoke-virtual {v0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 240
    .line 241
    .line 242
    move-result v0

    .line 243
    if-eqz v0, :cond_8

    .line 244
    .line 245
    :cond_7
    move v1, v2

    .line 246
    :cond_8
    sput-boolean v1, Lorg/bytedeco/javacpp/Loader;->findLibraries:Z

    .line 247
    .line 248
    new-instance v0, Ljava/util/WeakHashMap;

    .line 249
    .line 250
    invoke-direct {v0}, Ljava/util/WeakHashMap;-><init>()V

    .line 251
    .line 252
    .line 253
    sput-object v0, Lorg/bytedeco/javacpp/Loader;->memberOffsets:Ljava/util/WeakHashMap;

    .line 254
    .line 255
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$000()Lorg/bytedeco/javacpp/tools/Logger;
    .locals 1

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method public static accessGlobalRef(Lorg/bytedeco/javacpp/Pointer;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0}, Lorg/bytedeco/javacpp/Loader$Helper;->accessGlobalRef(Lorg/bytedeco/javacpp/Pointer;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static addressof(Ljava/lang/String;)Lorg/bytedeco/javacpp/Pointer;
    .locals 0

    .line 1
    invoke-static {p0}, Lorg/bytedeco/javacpp/Loader$Helper;->addressof(Ljava/lang/String;)Lorg/bytedeco/javacpp/Pointer;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static cacheResource(Ljava/lang/Class;Ljava/lang/String;)Ljava/io/File;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    invoke-static {p0, p1}, Lorg/bytedeco/javacpp/Loader;->findResource(Ljava/lang/Class;Ljava/lang/String;)Ljava/net/URL;

    move-result-object p0

    if-eqz p0, :cond_0

    .line 4
    invoke-static {p0}, Lorg/bytedeco/javacpp/Loader;->cacheResource(Ljava/net/URL;)Ljava/io/File;

    move-result-object p0

    return-object p0

    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public static cacheResource(Ljava/lang/String;)Ljava/io/File;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const/4 v0, 0x2

    .line 1
    invoke-static {v0}, Lorg/bytedeco/javacpp/Loader;->getCallerClass(I)Ljava/lang/Class;

    move-result-object v0

    .line 2
    invoke-static {v0, p0}, Lorg/bytedeco/javacpp/Loader;->cacheResource(Ljava/lang/Class;Ljava/lang/String;)Ljava/io/File;

    move-result-object p0

    return-object p0
.end method

.method public static cacheResource(Ljava/net/URL;)Ljava/io/File;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const/4 v0, 0x0

    .line 5
    invoke-static {p0, v0}, Lorg/bytedeco/javacpp/Loader;->cacheResource(Ljava/net/URL;Ljava/lang/String;)Ljava/io/File;

    move-result-object p0

    return-object p0
.end method

.method public static cacheResource(Ljava/net/URL;Ljava/lang/String;)Ljava/io/File;
    .locals 27
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    move-object/from16 v0, p1

    .line 6
    const-string v1, "Extracting "

    const-string v2, "Locking "

    const-string v3, "Could not create symbolic link "

    const-string v4, "Creating symbolic link "

    const-string v5, "Locking "

    const-string v6, "Failed to create symbolic link "

    const-string v7, "Creating symbolic link "

    const-string v8, "Locking "

    const-string v9, "/modules"

    invoke-virtual/range {p0 .. p0}, Ljava/net/URL;->toString()Ljava/lang/String;

    move-result-object v10

    const-string v11, "#"

    invoke-virtual {v10, v11}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v10

    const/4 v11, 0x0

    .line 7
    :try_start_0
    new-instance v12, Ljava/net/URL;

    aget-object v13, v10, v11

    invoke-direct {v12, v13}, Ljava/net/URL;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/net/URISyntaxException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    :try_start_1
    new-instance v13, Ljava/io/File;

    new-instance v14, Ljava/net/URI;

    aget-object v15, v10, v11

    invoke-direct {v14, v15}, Ljava/net/URI;-><init>(Ljava/lang/String;)V

    invoke-direct {v13, v14}, Ljava/io/File;-><init>(Ljava/net/URI;)V
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/net/URISyntaxException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_0

    :catch_0
    move-object/from16 v12, p0

    .line 9
    :catch_1
    new-instance v13, Ljava/io/File;

    invoke-virtual {v12}, Ljava/net/URL;->getPath()Ljava/lang/String;

    move-result-object v14

    invoke-direct {v13, v14}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 10
    :goto_0
    invoke-virtual {v13}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v14

    .line 11
    invoke-static {}, Lorg/bytedeco/javacpp/Loader;->getCacheDir()Ljava/io/File;

    move-result-object v15

    .line 12
    const-string v11, "org.bytedeco.javacpp.cachedir.nosubdir"

    move-object/from16 p0, v13

    const-string v13, "false"

    invoke-static {v11, v13}, Ljava/lang/System;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v11}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v11

    .line 13
    const-string v13, "true"

    invoke-virtual {v11, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v13

    move/from16 v17, v13

    if-nez v17, :cond_1

    const/16 v17, 0x1

    const-string v13, "t"

    invoke-virtual {v11, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_2

    const-string v13, ""

    invoke-virtual {v11, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_0

    goto :goto_1

    :cond_0
    const/4 v11, 0x0

    goto :goto_2

    :cond_1
    const/16 v17, 0x1

    :cond_2
    :goto_1
    move/from16 v11, v17

    .line 14
    :goto_2
    invoke-virtual {v12}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object v13

    move/from16 v18, v11

    .line 15
    instance-of v11, v13, Ljava/net/JarURLConnection;

    move/from16 v19, v11

    if-eqz v19, :cond_5

    .line 16
    check-cast v13, Ljava/net/JarURLConnection;

    invoke-virtual {v13}, Ljava/net/JarURLConnection;->getJarFile()Ljava/util/jar/JarFile;

    move-result-object v9

    .line 17
    invoke-virtual {v13}, Ljava/net/JarURLConnection;->getJarEntry()Ljava/util/jar/JarEntry;

    move-result-object v13

    .line 18
    new-instance v11, Ljava/io/File;

    invoke-virtual {v9}, Ljava/util/zip/ZipFile;->getName()Ljava/lang/String;

    move-result-object v9

    invoke-direct {v11, v9}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 19
    new-instance v9, Ljava/io/File;

    move-object/from16 v20, v11

    invoke-virtual {v13}, Ljava/util/zip/ZipEntry;->getName()Ljava/lang/String;

    move-result-object v11

    invoke-direct {v9, v11}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 20
    invoke-virtual {v13}, Ljava/util/zip/ZipEntry;->getSize()J

    move-result-wide v21

    .line 21
    invoke-virtual {v13}, Ljava/util/zip/ZipEntry;->getTime()J

    move-result-wide v23

    if-nez v18, :cond_4

    .line 22
    invoke-virtual/range {v20 .. v20}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v11

    .line 23
    invoke-virtual {v9}, Ljava/io/File;->getParent()Ljava/lang/String;

    move-result-object v9

    if-eqz v9, :cond_3

    .line 24
    invoke-static {v11}, LG3/f;->c(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    .line 25
    sget-object v13, Ljava/io/File;->separator:Ljava/lang/String;

    .line 26
    invoke-static {v11, v13, v9}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    .line 27
    :cond_3
    new-instance v9, Ljava/io/File;

    invoke-direct {v9, v15, v11}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    goto :goto_3

    :cond_4
    move-object v9, v15

    :goto_3
    move-object/from16 v20, v12

    :goto_4
    move-wide/from16 v11, v23

    move-object/from16 v23, v1

    goto/16 :goto_a

    .line 28
    :cond_5
    instance-of v11, v13, Ljava/net/HttpURLConnection;

    if-eqz v11, :cond_7

    .line 29
    invoke-virtual {v13}, Ljava/net/URLConnection;->getContentLength()I

    move-result v9

    move-object/from16 v20, v12

    int-to-long v11, v9

    .line 30
    invoke-virtual {v13}, Ljava/net/URLConnection;->getLastModified()J

    move-result-wide v23

    if-nez v18, :cond_6

    .line 31
    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual/range {v20 .. v20}, Ljava/net/URL;->getHost()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v9, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {v20 .. v20}, Ljava/net/URL;->getPath()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v9, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    .line 32
    new-instance v13, Ljava/io/File;

    move-wide/from16 v21, v11

    const/16 v11, 0x2f

    invoke-virtual {v9, v11}, Ljava/lang/String;->lastIndexOf(I)I

    move-result v11

    add-int/lit8 v11, v11, 0x1

    const/4 v12, 0x0

    invoke-virtual {v9, v12, v11}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v9

    invoke-direct {v13, v15, v9}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    move-object v9, v13

    goto :goto_4

    :cond_6
    move-wide/from16 v21, v11

    move-object v9, v15

    goto :goto_4

    :cond_7
    move-object/from16 v20, v12

    .line 33
    invoke-virtual/range {v20 .. v20}, Ljava/net/URL;->getProtocol()Ljava/lang/String;

    move-result-object v11

    const-string v12, "jrt"

    invoke-virtual {v11, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    const-wide/16 v21, 0x0

    if-eqz v11, :cond_8

    .line 34
    invoke-virtual/range {v20 .. v20}, Ljava/net/URL;->getPath()Ljava/lang/String;

    move-result-object v11

    .line 35
    :try_start_2
    new-instance v12, Ljava/net/URI;

    const-string v13, "jrt"
    :try_end_2
    .catch Ljava/net/URISyntaxException; {:try_start_2 .. :try_end_2} :catch_3

    move-object/from16 v23, v1

    const/4 v1, 0x0

    :try_start_3
    invoke-direct {v12, v13, v11, v1}, Ljava/net/URI;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v12}, Ljava/nio/file/Paths;->get(Ljava/net/URI;)Ljava/nio/file/Path;

    move-result-object v1
    :try_end_3
    .catch Ljava/net/URISyntaxException; {:try_start_3 .. :try_end_3} :catch_4

    .line 36
    :try_start_4
    invoke-static {v1}, Ljava/nio/file/Files;->size(Ljava/nio/file/Path;)J

    move-result-wide v11
    :try_end_4
    .catch Ljava/nio/file/NoSuchFileException; {:try_start_4 .. :try_end_4} :catch_2
    .catch Ljava/net/URISyntaxException; {:try_start_4 .. :try_end_4} :catch_4

    :goto_5
    const/4 v9, 0x0

    goto :goto_6

    .line 37
    :catch_2
    :try_start_5
    new-instance v1, Ljava/net/URI;

    const-string v12, "jrt"

    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v13, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    const/4 v11, 0x0

    invoke-direct {v1, v12, v9, v11}, Ljava/net/URI;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v1}, Ljava/nio/file/Paths;->get(Ljava/net/URI;)Ljava/nio/file/Path;

    move-result-object v1

    .line 38
    invoke-static {v1}, Ljava/nio/file/Files;->size(Ljava/nio/file/Path;)J

    move-result-wide v11

    goto :goto_5

    .line 39
    :goto_6
    new-array v13, v9, [Ljava/nio/file/LinkOption;

    invoke-static {v1, v13}, Ljava/nio/file/Files;->getLastModifiedTime(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Ljava/nio/file/attribute/FileTime;

    move-result-object v1

    invoke-virtual {v1}, Ljava/nio/file/attribute/FileTime;->toMillis()J

    move-result-wide v21
    :try_end_5
    .catch Ljava/net/URISyntaxException; {:try_start_5 .. :try_end_5} :catch_4

    move-wide/from16 v25, v21

    move-wide/from16 v21, v11

    move-wide/from16 v11, v25

    goto :goto_7

    :catch_3
    move-object/from16 v23, v1

    :catch_4
    move-wide/from16 v11, v21

    :goto_7
    if-nez v18, :cond_b

    .line 40
    new-instance v1, Ljava/io/File;

    invoke-virtual/range {p0 .. p0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    move-result-object v9

    invoke-virtual {v9}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v9

    invoke-direct {v1, v15, v9}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    move-object v9, v1

    goto :goto_a

    :cond_8
    move-object/from16 v23, v1

    .line 41
    invoke-virtual/range {p0 .. p0}, Ljava/io/File;->exists()Z

    move-result v1

    if-eqz v1, :cond_9

    .line 42
    invoke-virtual/range {p0 .. p0}, Ljava/io/File;->length()J

    move-result-wide v11

    .line 43
    invoke-virtual/range {p0 .. p0}, Ljava/io/File;->lastModified()J

    move-result-wide v21

    :goto_8
    move-wide/from16 v25, v21

    move-wide/from16 v21, v11

    move-wide/from16 v11, v25

    goto :goto_9

    :cond_9
    if-eqz v13, :cond_a

    .line 44
    invoke-virtual {v13}, Ljava/net/URLConnection;->getContentLengthLong()J

    move-result-wide v11

    .line 45
    invoke-virtual {v13}, Ljava/net/URLConnection;->getLastModified()J

    move-result-wide v21

    goto :goto_8

    :cond_a
    move-wide/from16 v11, v21

    :goto_9
    if-nez v18, :cond_b

    .line 46
    new-instance v9, Ljava/io/File;

    invoke-virtual/range {p0 .. p0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    move-result-object v1

    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v9, v15, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    goto :goto_a

    :cond_b
    move-object v9, v15

    .line 47
    :goto_a
    array-length v1, v10

    move/from16 v13, v17

    if-le v1, v13, :cond_c

    aget-object v1, v10, v13

    if-eqz v1, :cond_c

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_c

    .line 48
    aget-object v1, v10, v13

    .line 49
    invoke-virtual {v1, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    move-object v14, v1

    goto :goto_b

    :cond_c
    const/4 v10, 0x0

    .line 50
    :goto_b
    new-instance v1, Ljava/io/File;

    invoke-direct {v1, v9, v14}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 51
    new-instance v13, Ljava/io/File;

    const-string v14, ".lock"

    invoke-direct {v13, v15, v14}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 52
    sget-boolean v14, Lorg/bytedeco/javacpp/Loader;->canCreateSymbolicLink:Z

    if-eqz v14, :cond_1a

    if-eqz v0, :cond_1a

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v14

    if-lez v14, :cond_1a

    .line 53
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    move-result-object v14

    monitor-enter v14

    .line 54
    :try_start_6
    invoke-virtual {v1}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    move-result-object v2

    const/4 v9, 0x0

    new-array v3, v9, [Ljava/lang/String;

    invoke-static {v0, v3}, Ljava/nio/file/Paths;->get(Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;

    move-result-object v0

    invoke-interface {v0}, Ljava/nio/file/Path;->normalize()Ljava/nio/file/Path;

    move-result-object v0

    .line 55
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    move-result v3

    if-eqz v3, :cond_d

    invoke-static {v2}, Ljava/nio/file/Files;->isSymbolicLink(Ljava/nio/file/Path;)Z

    move-result v3

    if-eqz v3, :cond_d

    invoke-static {v2}, Ljava/nio/file/Files;->readSymbolicLink(Ljava/nio/file/Path;)Ljava/nio/file/Path;

    move-result-object v3

    invoke-interface {v3, v0}, Ljava/nio/file/Path;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_12

    goto :goto_f

    :catchall_0
    move-exception v0

    const/4 v4, 0x0

    :goto_c
    const/4 v11, 0x0

    goto/16 :goto_15

    :catch_5
    move-exception v0

    const/4 v4, 0x0

    :goto_d
    const/4 v5, 0x0

    :goto_e
    const/16 v16, 0x0

    goto/16 :goto_14

    .line 56
    :cond_d
    :goto_f
    invoke-interface {v0}, Ljava/nio/file/Path;->isAbsolute()Z

    move-result v3

    if-eqz v3, :cond_12

    invoke-interface {v0, v2}, Ljava/nio/file/Path;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_12

    const/4 v9, 0x0

    new-array v3, v9, [Ljava/nio/file/LinkOption;

    invoke-interface {v0, v3}, Ljava/nio/file/Path;->toRealPath([Ljava/nio/file/LinkOption;)Ljava/nio/file/Path;

    move-result-object v3

    invoke-interface {v3, v2}, Ljava/nio/file/Path;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_12

    .line 57
    sget-object v3, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    invoke-virtual {v3}, Lorg/bytedeco/javacpp/tools/Logger;->isDebugEnabled()Z

    move-result v4

    if-eqz v4, :cond_e

    .line 58
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v5, " to create symbolic link"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Lorg/bytedeco/javacpp/tools/Logger;->debug(Ljava/lang/String;)V

    .line 59
    :cond_e
    new-instance v4, Ljava/io/FileOutputStream;

    invoke-direct {v4, v13}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    invoke-virtual {v4}, Ljava/io/FileOutputStream;->getChannel()Ljava/nio/channels/FileChannel;

    move-result-object v4
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_5
    .catch Ljava/lang/RuntimeException; {:try_start_6 .. :try_end_6} :catch_5
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 60
    :try_start_7
    invoke-virtual {v4}, Ljava/nio/channels/FileChannel;->lock()Ljava/nio/channels/FileLock;

    move-result-object v5
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_8
    .catch Ljava/lang/RuntimeException; {:try_start_7 .. :try_end_7} :catch_8
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 61
    :try_start_8
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    move-result v8

    if-eqz v8, :cond_f

    invoke-static {v2}, Ljava/nio/file/Files;->isSymbolicLink(Ljava/nio/file/Path;)Z

    move-result v8

    if-eqz v8, :cond_f

    invoke-static {v2}, Ljava/nio/file/Files;->readSymbolicLink(Ljava/nio/file/Path;)Ljava/nio/file/Path;

    move-result-object v8

    invoke-interface {v8, v0}, Ljava/nio/file/Path;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_11

    goto :goto_10

    :catchall_1
    move-exception v0

    move-object v11, v5

    goto/16 :goto_15

    :catch_6
    move-exception v0

    goto :goto_e

    .line 62
    :cond_f
    :goto_10
    invoke-interface {v0}, Ljava/nio/file/Path;->isAbsolute()Z

    move-result v8

    if-eqz v8, :cond_11

    invoke-interface {v0, v2}, Ljava/nio/file/Path;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_11

    const/4 v9, 0x0

    new-array v8, v9, [Ljava/nio/file/LinkOption;

    invoke-interface {v0, v8}, Ljava/nio/file/Path;->toRealPath([Ljava/nio/file/LinkOption;)Ljava/nio/file/Path;

    move-result-object v8

    invoke-interface {v8, v2}, Ljava/nio/file/Path;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_11

    .line 63
    invoke-virtual {v3}, Lorg/bytedeco/javacpp/tools/Logger;->isDebugEnabled()Z

    move-result v8

    if-eqz v8, :cond_10

    .line 64
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v7, " to "

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v3, v7}, Lorg/bytedeco/javacpp/tools/Logger;->debug(Ljava/lang/String;)V
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_6
    .catch Ljava/lang/RuntimeException; {:try_start_8 .. :try_end_8} :catch_6
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 65
    :cond_10
    :try_start_9
    invoke-virtual {v1}, Ljava/io/File;->getParentFile()Ljava/io/File;

    move-result-object v3

    invoke-virtual {v3}, Ljava/io/File;->mkdirs()Z

    const/4 v9, 0x0

    .line 66
    new-array v3, v9, [Ljava/nio/file/attribute/FileAttribute;

    invoke-static {v2, v0, v3}, Ljava/nio/file/Files;->createSymbolicLink(Ljava/nio/file/Path;Ljava/nio/file/Path;[Ljava/nio/file/attribute/FileAttribute;)Ljava/nio/file/Path;
    :try_end_9
    .catch Ljava/nio/file/FileAlreadyExistsException; {:try_start_9 .. :try_end_9} :catch_7
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_6
    .catch Ljava/lang/RuntimeException; {:try_start_9 .. :try_end_9} :catch_6
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    goto :goto_11

    .line 67
    :catch_7
    :try_start_a
    invoke-virtual {v1}, Ljava/io/File;->delete()Z

    const/4 v9, 0x0

    .line 68
    new-array v3, v9, [Ljava/nio/file/attribute/FileAttribute;

    invoke-static {v2, v0, v3}, Ljava/nio/file/Files;->createSymbolicLink(Ljava/nio/file/Path;Ljava/nio/file/Path;[Ljava/nio/file/attribute/FileAttribute;)Ljava/nio/file/Path;
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_6
    .catch Ljava/lang/RuntimeException; {:try_start_a .. :try_end_a} :catch_6
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    :cond_11
    :goto_11
    move-object/from16 v19, v4

    move-object v11, v5

    goto :goto_12

    :catchall_2
    move-exception v0

    goto/16 :goto_c

    :catch_8
    move-exception v0

    goto/16 :goto_d

    :cond_12
    const/4 v11, 0x0

    const/16 v19, 0x0

    :goto_12
    if-eqz v11, :cond_13

    .line 69
    :try_start_b
    invoke-virtual {v11}, Ljava/nio/channels/FileLock;->release()V

    goto :goto_13

    :catchall_3
    move-exception v0

    goto :goto_16

    :cond_13
    :goto_13
    if-eqz v19, :cond_14

    .line 70
    invoke-virtual/range {v19 .. v19}, Ljava/nio/channels/spi/AbstractInterruptibleChannel;->close()V

    .line 71
    :cond_14
    monitor-exit v14
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_3

    goto/16 :goto_28

    .line 72
    :goto_14
    :try_start_c
    sput-boolean v16, Lorg/bytedeco/javacpp/Loader;->canCreateSymbolicLink:Z

    .line 73
    sget-object v2, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    invoke-virtual {v2}, Lorg/bytedeco/javacpp/tools/Logger;->isDebugEnabled()Z

    move-result v3

    if-eqz v3, :cond_15

    .line 74
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ": "

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Lorg/bytedeco/javacpp/tools/Logger;->debug(Ljava/lang/String;)V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_1

    :cond_15
    if-eqz v5, :cond_16

    .line 75
    :try_start_d
    invoke-virtual {v5}, Ljava/nio/channels/FileLock;->release()V

    :cond_16
    if-eqz v4, :cond_17

    .line 76
    invoke-virtual {v4}, Ljava/nio/channels/spi/AbstractInterruptibleChannel;->close()V

    :cond_17
    monitor-exit v14

    const/16 v19, 0x0

    return-object v19

    :goto_15
    if-eqz v11, :cond_18

    .line 77
    invoke-virtual {v11}, Ljava/nio/channels/FileLock;->release()V

    :cond_18
    if-eqz v4, :cond_19

    .line 78
    invoke-virtual {v4}, Ljava/nio/channels/spi/AbstractInterruptibleChannel;->close()V

    .line 79
    :cond_19
    throw v0

    .line 80
    :goto_16
    monitor-exit v14
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_3

    throw v0

    .line 81
    :cond_1a
    sget-boolean v0, Lorg/bytedeco/javacpp/Loader;->canCreateSymbolicLink:Z

    if-eqz v0, :cond_29

    invoke-virtual/range {p0 .. p0}, Ljava/io/File;->exists()Z

    move-result v0

    if-eqz v0, :cond_29

    if-eqz v10, :cond_29

    .line 82
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    move-result-object v6

    monitor-enter v6

    .line 83
    :try_start_e
    invoke-virtual {v1}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    move-result-object v0

    invoke-virtual/range {p0 .. p0}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    move-result-object v7

    invoke-interface {v7}, Ljava/nio/file/Path;->normalize()Ljava/nio/file/Path;

    move-result-object v7

    .line 84
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    move-result v8

    if-eqz v8, :cond_1b

    invoke-static {v0}, Ljava/nio/file/Files;->isSymbolicLink(Ljava/nio/file/Path;)Z

    move-result v8

    if-eqz v8, :cond_1b

    invoke-static {v0}, Ljava/nio/file/Files;->readSymbolicLink(Ljava/nio/file/Path;)Ljava/nio/file/Path;

    move-result-object v8

    invoke-interface {v8, v7}, Ljava/nio/file/Path;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_21

    goto :goto_19

    :catchall_4
    move-exception v0

    const/4 v11, 0x0

    const/16 v19, 0x0

    goto/16 :goto_22

    :catch_9
    move-exception v0

    const/4 v5, 0x0

    :goto_17
    const/4 v10, 0x0

    :goto_18
    const/16 v16, 0x0

    goto/16 :goto_21

    .line 85
    :cond_1b
    :goto_19
    invoke-interface {v7}, Ljava/nio/file/Path;->isAbsolute()Z

    move-result v8

    if-eqz v8, :cond_21

    invoke-interface {v7, v0}, Ljava/nio/file/Path;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_21

    const/4 v8, 0x0

    new-array v10, v8, [Ljava/nio/file/LinkOption;

    invoke-interface {v7, v10}, Ljava/nio/file/Path;->toRealPath([Ljava/nio/file/LinkOption;)Ljava/nio/file/Path;

    move-result-object v8

    invoke-interface {v8, v0}, Ljava/nio/file/Path;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_21

    .line 86
    sget-object v8, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    invoke-virtual {v8}, Lorg/bytedeco/javacpp/tools/Logger;->isDebugEnabled()Z

    move-result v10

    if-eqz v10, :cond_1c

    .line 87
    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v10, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v5, " to create symbolic link"

    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v8, v5}, Lorg/bytedeco/javacpp/tools/Logger;->debug(Ljava/lang/String;)V

    .line 88
    :cond_1c
    new-instance v5, Ljava/io/FileOutputStream;

    invoke-direct {v5, v13}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    invoke-virtual {v5}, Ljava/io/FileOutputStream;->getChannel()Ljava/nio/channels/FileChannel;

    move-result-object v5
    :try_end_e
    .catch Ljava/io/IOException; {:try_start_e .. :try_end_e} :catch_9
    .catch Ljava/lang/RuntimeException; {:try_start_e .. :try_end_e} :catch_9
    .catchall {:try_start_e .. :try_end_e} :catchall_4

    .line 89
    :try_start_f
    invoke-virtual {v5}, Ljava/nio/channels/FileChannel;->lock()Ljava/nio/channels/FileLock;

    move-result-object v10
    :try_end_f
    .catch Ljava/io/IOException; {:try_start_f .. :try_end_f} :catch_e
    .catch Ljava/lang/RuntimeException; {:try_start_f .. :try_end_f} :catch_e
    .catchall {:try_start_f .. :try_end_f} :catchall_8

    .line 90
    :try_start_10
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    move-result v14
    :try_end_10
    .catch Ljava/io/IOException; {:try_start_10 .. :try_end_10} :catch_d
    .catch Ljava/lang/RuntimeException; {:try_start_10 .. :try_end_10} :catch_d
    .catchall {:try_start_10 .. :try_end_10} :catchall_7

    if-eqz v14, :cond_1e

    :try_start_11
    invoke-static {v0}, Ljava/nio/file/Files;->isSymbolicLink(Ljava/nio/file/Path;)Z

    move-result v14

    if-eqz v14, :cond_1e

    invoke-static {v0}, Ljava/nio/file/Files;->readSymbolicLink(Ljava/nio/file/Path;)Ljava/nio/file/Path;

    move-result-object v14

    invoke-interface {v14, v7}, Ljava/nio/file/Path;->equals(Ljava/lang/Object;)Z

    move-result v14
    :try_end_11
    .catch Ljava/io/IOException; {:try_start_11 .. :try_end_11} :catch_a
    .catch Ljava/lang/RuntimeException; {:try_start_11 .. :try_end_11} :catch_a
    .catchall {:try_start_11 .. :try_end_11} :catchall_5

    if-nez v14, :cond_1d

    goto :goto_1b

    :cond_1d
    move-object/from16 p0, v5

    goto/16 :goto_1e

    :catchall_5
    move-exception v0

    move-object/from16 v19, v5

    :goto_1a
    move-object v11, v10

    goto/16 :goto_22

    :catch_a
    move-exception v0

    goto :goto_18

    .line 91
    :cond_1e
    :goto_1b
    :try_start_12
    invoke-interface {v7}, Ljava/nio/file/Path;->isAbsolute()Z

    move-result v14

    if-eqz v14, :cond_1d

    invoke-interface {v7, v0}, Ljava/nio/file/Path;->equals(Ljava/lang/Object;)Z

    move-result v14
    :try_end_12
    .catch Ljava/io/IOException; {:try_start_12 .. :try_end_12} :catch_d
    .catch Ljava/lang/RuntimeException; {:try_start_12 .. :try_end_12} :catch_d
    .catchall {:try_start_12 .. :try_end_12} :catchall_7

    if-nez v14, :cond_1d

    move-object/from16 p0, v5

    const/4 v14, 0x0

    :try_start_13
    new-array v5, v14, [Ljava/nio/file/LinkOption;

    invoke-interface {v7, v5}, Ljava/nio/file/Path;->toRealPath([Ljava/nio/file/LinkOption;)Ljava/nio/file/Path;

    move-result-object v5

    invoke-interface {v5, v0}, Ljava/nio/file/Path;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_20

    .line 92
    invoke-virtual {v8}, Lorg/bytedeco/javacpp/tools/Logger;->isDebugEnabled()Z

    move-result v5

    if-eqz v5, :cond_1f

    .line 93
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v4, " to "

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v8, v4}, Lorg/bytedeco/javacpp/tools/Logger;->debug(Ljava/lang/String;)V
    :try_end_13
    .catch Ljava/io/IOException; {:try_start_13 .. :try_end_13} :catch_b
    .catch Ljava/lang/RuntimeException; {:try_start_13 .. :try_end_13} :catch_b
    .catchall {:try_start_13 .. :try_end_13} :catchall_6

    goto :goto_1d

    :catchall_6
    move-exception v0

    :goto_1c
    move-object/from16 v19, p0

    goto :goto_1a

    :catch_b
    move-exception v0

    move-object/from16 v5, p0

    goto/16 :goto_18

    .line 94
    :cond_1f
    :goto_1d
    :try_start_14
    invoke-virtual {v1}, Ljava/io/File;->getParentFile()Ljava/io/File;

    move-result-object v4

    invoke-virtual {v4}, Ljava/io/File;->mkdirs()Z

    const/4 v14, 0x0

    .line 95
    new-array v4, v14, [Ljava/nio/file/attribute/FileAttribute;

    invoke-static {v0, v7, v4}, Ljava/nio/file/Files;->createSymbolicLink(Ljava/nio/file/Path;Ljava/nio/file/Path;[Ljava/nio/file/attribute/FileAttribute;)Ljava/nio/file/Path;
    :try_end_14
    .catch Ljava/nio/file/FileAlreadyExistsException; {:try_start_14 .. :try_end_14} :catch_c
    .catch Ljava/io/IOException; {:try_start_14 .. :try_end_14} :catch_b
    .catch Ljava/lang/RuntimeException; {:try_start_14 .. :try_end_14} :catch_b
    .catchall {:try_start_14 .. :try_end_14} :catchall_6

    goto :goto_1e

    .line 96
    :catch_c
    :try_start_15
    invoke-virtual {v1}, Ljava/io/File;->delete()Z

    const/4 v14, 0x0

    .line 97
    new-array v4, v14, [Ljava/nio/file/attribute/FileAttribute;

    invoke-static {v0, v7, v4}, Ljava/nio/file/Files;->createSymbolicLink(Ljava/nio/file/Path;Ljava/nio/file/Path;[Ljava/nio/file/attribute/FileAttribute;)Ljava/nio/file/Path;
    :try_end_15
    .catch Ljava/io/IOException; {:try_start_15 .. :try_end_15} :catch_b
    .catch Ljava/lang/RuntimeException; {:try_start_15 .. :try_end_15} :catch_b
    .catchall {:try_start_15 .. :try_end_15} :catchall_6

    goto :goto_1e

    :catchall_7
    move-exception v0

    move-object/from16 p0, v5

    goto :goto_1c

    :catch_d
    move-exception v0

    move-object/from16 p0, v5

    goto/16 :goto_18

    :cond_20
    :goto_1e
    move-object/from16 v19, p0

    move-object v11, v10

    goto :goto_1f

    :catchall_8
    move-exception v0

    move-object/from16 p0, v5

    move-object/from16 v19, p0

    const/4 v11, 0x0

    goto :goto_22

    :catch_e
    move-exception v0

    move-object/from16 p0, v5

    goto/16 :goto_17

    :cond_21
    const/4 v11, 0x0

    const/16 v19, 0x0

    :goto_1f
    if-eqz v11, :cond_22

    .line 98
    :try_start_16
    invoke-virtual {v11}, Ljava/nio/channels/FileLock;->release()V

    goto :goto_20

    :catchall_9
    move-exception v0

    goto :goto_23

    :cond_22
    :goto_20
    if-eqz v19, :cond_23

    .line 99
    invoke-virtual/range {v19 .. v19}, Ljava/nio/channels/spi/AbstractInterruptibleChannel;->close()V

    :cond_23
    monitor-exit v6
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_9

    goto/16 :goto_28

    .line 100
    :goto_21
    :try_start_17
    sput-boolean v16, Lorg/bytedeco/javacpp/Loader;->canCreateSymbolicLink:Z

    .line 101
    sget-object v4, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    invoke-virtual {v4}, Lorg/bytedeco/javacpp/tools/Logger;->isDebugEnabled()Z

    move-result v7

    if-eqz v7, :cond_24

    .line 102
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, ": "

    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v4, v0}, Lorg/bytedeco/javacpp/tools/Logger;->debug(Ljava/lang/String;)V
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_5

    :cond_24
    if-eqz v10, :cond_25

    .line 103
    :try_start_18
    invoke-virtual {v10}, Ljava/nio/channels/FileLock;->release()V

    :cond_25
    if-eqz v5, :cond_26

    .line 104
    invoke-virtual {v5}, Ljava/nio/channels/spi/AbstractInterruptibleChannel;->close()V

    .line 105
    :cond_26
    monitor-exit v6

    goto :goto_24

    :goto_22
    if-eqz v11, :cond_27

    .line 106
    invoke-virtual {v11}, Ljava/nio/channels/FileLock;->release()V

    :cond_27
    if-eqz v19, :cond_28

    .line 107
    invoke-virtual/range {v19 .. v19}, Ljava/nio/channels/spi/AbstractInterruptibleChannel;->close()V

    .line 108
    :cond_28
    throw v0

    .line 109
    :goto_23
    monitor-exit v6
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_9

    throw v0

    :cond_29
    const/4 v5, 0x0

    const/4 v10, 0x0

    .line 110
    :goto_24
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    move-result v0

    if-eqz v0, :cond_2a

    invoke-virtual {v1}, Ljava/io/File;->length()J

    move-result-wide v3

    cmp-long v0, v3, v21

    if-nez v0, :cond_2a

    invoke-virtual {v1}, Ljava/io/File;->lastModified()J

    move-result-wide v3

    cmp-long v0, v3, v11

    if-nez v0, :cond_2a

    sget-boolean v0, Lorg/bytedeco/javacpp/Loader;->canCreateSymbolicLink:Z

    if-eqz v0, :cond_30

    .line 111
    invoke-static {v1}, Lorg/bytedeco/javacpp/Loader;->getCanonicalFile(Ljava/io/File;)Ljava/io/File;

    move-result-object v0

    invoke-virtual {v0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    move-result-object v0

    invoke-virtual {v9, v0}, Ljava/io/File;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_30

    .line 112
    :cond_2a
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    move-result-object v3

    monitor-enter v3

    .line 113
    :try_start_19
    sget-object v0, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Logger;->isDebugEnabled()Z

    move-result v4

    if-eqz v4, :cond_2b

    .line 114
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " before extracting"

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lorg/bytedeco/javacpp/tools/Logger;->debug(Ljava/lang/String;)V

    goto :goto_25

    :catchall_a
    move-exception v0

    goto :goto_29

    .line 115
    :cond_2b
    :goto_25
    new-instance v2, Ljava/io/FileOutputStream;

    invoke-direct {v2, v13}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    invoke-virtual {v2}, Ljava/io/FileOutputStream;->getChannel()Ljava/nio/channels/FileChannel;

    move-result-object v5

    .line 116
    invoke-virtual {v5}, Ljava/nio/channels/FileChannel;->lock()Ljava/nio/channels/FileLock;

    move-result-object v10

    .line 117
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    move-result v2

    if-eqz v2, :cond_2c

    invoke-virtual {v1}, Ljava/io/File;->length()J

    move-result-wide v6

    cmp-long v2, v6, v21

    if-nez v2, :cond_2c

    invoke-virtual {v1}, Ljava/io/File;->lastModified()J

    move-result-wide v6

    cmp-long v2, v6, v11

    if-nez v2, :cond_2c

    sget-boolean v2, Lorg/bytedeco/javacpp/Loader;->canCreateSymbolicLink:Z

    if-eqz v2, :cond_2e

    .line 118
    invoke-static {v1}, Lorg/bytedeco/javacpp/Loader;->getCanonicalFile(Ljava/io/File;)Ljava/io/File;

    move-result-object v2

    invoke-virtual {v2}, Ljava/io/File;->getParentFile()Ljava/io/File;

    move-result-object v2

    invoke-virtual {v9, v2}, Ljava/io/File;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2e

    .line 119
    :cond_2c
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Logger;->isDebugEnabled()Z

    move-result v2

    if-eqz v2, :cond_2d

    .line 120
    new-instance v2, Ljava/lang/StringBuilder;

    move-object/from16 v4, v23

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    move-object/from16 v4, v20

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lorg/bytedeco/javacpp/tools/Logger;->debug(Ljava/lang/String;)V

    goto :goto_26

    :cond_2d
    move-object/from16 v4, v20

    .line 121
    :goto_26
    invoke-virtual {v1}, Ljava/io/File;->delete()Z

    const/4 v2, 0x0

    const/4 v13, 0x1

    .line 122
    invoke-static {v4, v1, v2, v2, v13}, Lorg/bytedeco/javacpp/Loader;->extractResource(Ljava/net/URL;Ljava/io/File;Ljava/lang/String;Ljava/lang/String;Z)Ljava/io/File;

    .line 123
    invoke-virtual {v1, v11, v12}, Ljava/io/File;->setLastModified(J)Z
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_a

    :cond_2e
    if-eqz v10, :cond_2f

    .line 124
    :try_start_1a
    invoke-virtual {v10}, Ljava/nio/channels/FileLock;->release()V

    goto :goto_27

    :catchall_b
    move-exception v0

    goto :goto_2a

    .line 125
    :cond_2f
    :goto_27
    invoke-virtual {v5}, Ljava/nio/channels/spi/AbstractInterruptibleChannel;->close()V

    .line 126
    monitor-exit v3

    :cond_30
    :goto_28
    return-object v1

    :goto_29
    if-eqz v10, :cond_31

    .line 127
    invoke-virtual {v10}, Ljava/nio/channels/FileLock;->release()V

    :cond_31
    if-eqz v5, :cond_32

    .line 128
    invoke-virtual {v5}, Ljava/nio/channels/spi/AbstractInterruptibleChannel;->close()V

    .line 129
    :cond_32
    throw v0

    .line 130
    :goto_2a
    monitor-exit v3
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_b

    throw v0
.end method

.method public static cacheResources(Ljava/lang/Class;Ljava/lang/String;)[Ljava/io/File;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    invoke-static {p0, p1}, Lorg/bytedeco/javacpp/Loader;->findResources(Ljava/lang/Class;Ljava/lang/String;)[Ljava/net/URL;

    move-result-object p0

    .line 4
    array-length p1, p0

    new-array p1, p1, [Ljava/io/File;

    const/4 v0, 0x0

    .line 5
    :goto_0
    array-length v1, p0

    if-ge v0, v1, :cond_0

    .line 6
    aget-object v1, p0, v0

    invoke-static {v1}, Lorg/bytedeco/javacpp/Loader;->cacheResource(Ljava/net/URL;)Ljava/io/File;

    move-result-object v1

    aput-object v1, p1, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p1
.end method

.method public static cacheResources(Ljava/lang/String;)[Ljava/io/File;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const/4 v0, 0x2

    .line 1
    invoke-static {v0}, Lorg/bytedeco/javacpp/Loader;->getCallerClass(I)Ljava/lang/Class;

    move-result-object v0

    .line 2
    invoke-static {v0, p0}, Lorg/bytedeco/javacpp/Loader;->cacheResources(Ljava/lang/Class;Ljava/lang/String;)[Ljava/io/File;

    move-result-object p0

    return-object p0
.end method

.method public static checkPlatform(Ljava/lang/Class;Ljava/util/Properties;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/util/Properties;",
            ")Z"
        }
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-static {p0, p1, v0}, Lorg/bytedeco/javacpp/Loader;->checkPlatform(Ljava/lang/Class;Ljava/util/Properties;Z)Z

    move-result p0

    return p0
.end method

.method public static checkPlatform(Ljava/lang/Class;Ljava/util/Properties;Z)Z
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/util/Properties;",
            "Z)Z"
        }
    .end annotation

    .line 2
    invoke-static {p0}, Lorg/bytedeco/javacpp/Loader;->getEnclosingClass(Ljava/lang/Class;)Ljava/lang/Class;

    move-result-object v0

    .line 3
    :goto_0
    const-class v1, Lorg/bytedeco/javacpp/annotation/Properties;

    invoke-virtual {p0, v1}, Ljava/lang/Class;->isAnnotationPresent(Ljava/lang/Class;)Z

    move-result v2

    const-class v3, Lorg/bytedeco/javacpp/annotation/Platform;

    if-nez v2, :cond_1

    .line 4
    invoke-virtual {p0, v3}, Ljava/lang/Class;->isAnnotationPresent(Ljava/lang/Class;)Z

    move-result v2

    if-nez v2, :cond_1

    invoke-virtual {p0}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    move-result-object v2

    if-eqz v2, :cond_1

    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {p0}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    move-result-object v1

    const-class v2, Ljava/lang/Object;

    if-ne v1, v2, :cond_0

    const/4 p0, 0x0

    move-object v11, v0

    move-object v0, p0

    move-object p0, v11

    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    move-result-object p0

    goto :goto_0

    .line 7
    :cond_1
    invoke-virtual {p0, v1}, Ljava/lang/Class;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    move-result-object v0

    check-cast v0, Lorg/bytedeco/javacpp/annotation/Properties;

    .line 8
    invoke-virtual {p0, v3}, Ljava/lang/Class;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    move-result-object v2

    check-cast v2, Lorg/bytedeco/javacpp/annotation/Platform;

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-nez v0, :cond_2

    if-nez v2, :cond_2

    move v6, v5

    goto :goto_1

    :cond_2
    move v6, v4

    :goto_1
    if-eqz v0, :cond_9

    .line 9
    invoke-interface {v0}, Lorg/bytedeco/javacpp/annotation/Properties;->inherit()[Ljava/lang/Class;

    move-result-object v7

    .line 10
    invoke-interface {v0}, Lorg/bytedeco/javacpp/annotation/Properties;->names()[Ljava/lang/String;

    move-result-object v8

    .line 11
    new-instance v9, Ljava/util/ArrayDeque;

    invoke-static {v7}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v10

    invoke-direct {v9, v10}, Ljava/util/ArrayDeque;-><init>(Ljava/util/Collection;)V

    .line 12
    :cond_3
    :goto_2
    invoke-virtual {v9}, Ljava/util/ArrayDeque;->size()I

    move-result v10

    if-lez v10, :cond_5

    if-eqz v8, :cond_4

    array-length v10, v8

    if-nez v10, :cond_5

    .line 13
    :cond_4
    invoke-virtual {v9}, Ljava/util/ArrayDeque;->removeFirst()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Class;

    .line 14
    invoke-virtual {v10, v1}, Ljava/lang/Class;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    move-result-object v10

    check-cast v10, Lorg/bytedeco/javacpp/annotation/Properties;

    if-eqz v10, :cond_3

    .line 15
    invoke-interface {v10}, Lorg/bytedeco/javacpp/annotation/Properties;->names()[Ljava/lang/String;

    move-result-object v8

    .line 16
    invoke-interface {v10}, Lorg/bytedeco/javacpp/annotation/Properties;->inherit()[Ljava/lang/Class;

    move-result-object v10

    invoke-static {v10}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/util/ArrayDeque;->addAll(Ljava/util/Collection;)Z

    goto :goto_2

    .line 17
    :cond_5
    invoke-interface {v0}, Lorg/bytedeco/javacpp/annotation/Properties;->value()[Lorg/bytedeco/javacpp/annotation/Platform;

    move-result-object v0

    if-eqz v0, :cond_7

    .line 18
    array-length v1, v0

    if-lez v1, :cond_7

    .line 19
    array-length v1, v0

    move v7, v4

    :goto_3
    if-ge v7, v1, :cond_9

    aget-object v9, v0, v7

    .line 20
    invoke-static {v9, p1, p2, v8}, Lorg/bytedeco/javacpp/Loader;->checkPlatform(Lorg/bytedeco/javacpp/annotation/Platform;Ljava/util/Properties;Z[Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_6

    goto :goto_5

    :cond_6
    add-int/lit8 v7, v7, 0x1

    goto :goto_3

    :cond_7
    if-eqz v7, :cond_9

    .line 21
    array-length v0, v7

    if-lez v0, :cond_9

    .line 22
    array-length v0, v7

    move v1, v4

    :goto_4
    if-ge v1, v0, :cond_9

    aget-object v8, v7, v1

    .line 23
    invoke-static {v8, p1, p2}, Lorg/bytedeco/javacpp/Loader;->checkPlatform(Ljava/lang/Class;Ljava/util/Properties;Z)Z

    move-result v8

    if-eqz v8, :cond_8

    goto :goto_5

    :cond_8
    add-int/lit8 v1, v1, 0x1

    goto :goto_4

    :cond_9
    move v5, v6

    :goto_5
    if-eqz v2, :cond_a

    .line 24
    invoke-virtual {p0, v3}, Ljava/lang/Class;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    move-result-object p0

    check-cast p0, Lorg/bytedeco/javacpp/annotation/Platform;

    new-array v0, v4, [Ljava/lang/String;

    invoke-static {p0, p1, p2, v0}, Lorg/bytedeco/javacpp/Loader;->checkPlatform(Lorg/bytedeco/javacpp/annotation/Platform;Ljava/util/Properties;Z[Ljava/lang/String;)Z

    move-result p0

    return p0

    :cond_a
    return v5
.end method

.method public static checkPlatform(Lorg/bytedeco/javacpp/annotation/Platform;Ljava/util/Properties;)Z
    .locals 2

    const/4 v0, 0x0

    .line 25
    new-array v1, v0, [Ljava/lang/String;

    invoke-static {p0, p1, v0, v1}, Lorg/bytedeco/javacpp/Loader;->checkPlatform(Lorg/bytedeco/javacpp/annotation/Platform;Ljava/util/Properties;Z[Ljava/lang/String;)Z

    move-result p0

    return p0
.end method

.method public static varargs checkPlatform(Lorg/bytedeco/javacpp/annotation/Platform;Ljava/util/Properties;Z[Ljava/lang/String;)Z
    .locals 12

    const/4 v0, 0x1

    if-nez p0, :cond_0

    return v0

    :cond_0
    const/4 v1, 0x0

    if-nez p3, :cond_1

    .line 26
    new-array p3, v1, [Ljava/lang/String;

    .line 27
    :cond_1
    const-string v2, "platform"

    invoke-virtual {p1, v2}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 28
    const-string v3, "platform.extension"

    invoke-virtual {p1, v3}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 29
    invoke-interface {p0}, Lorg/bytedeco/javacpp/annotation/Platform;->value()[Ljava/lang/String;

    move-result-object v3

    array-length v3, v3

    if-lez v3, :cond_2

    invoke-interface {p0}, Lorg/bytedeco/javacpp/annotation/Platform;->value()[Ljava/lang/String;

    move-result-object p3

    :cond_2
    invoke-interface {p0}, Lorg/bytedeco/javacpp/annotation/Platform;->not()[Ljava/lang/String;

    move-result-object v3

    invoke-interface {p0}, Lorg/bytedeco/javacpp/annotation/Platform;->pattern()[Ljava/lang/String;

    move-result-object v4

    filled-new-array {p3, v3, v4}, [[Ljava/lang/String;

    move-result-object p3

    const/4 v3, 0x3

    .line 30
    new-array v4, v3, [Z

    aput-boolean v1, v4, v1

    aput-boolean v1, v4, v0

    const/4 v5, 0x2

    aput-boolean v1, v4, v5

    move v6, v1

    :goto_0
    if-ge v6, v3, :cond_7

    .line 31
    aget-object v7, p3, v6

    array-length v8, v7

    move v9, v1

    :goto_1
    if-ge v9, v8, :cond_6

    aget-object v10, v7, v9

    if-ge v6, v5, :cond_3

    .line 32
    invoke-virtual {v2, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v11

    if-nez v11, :cond_4

    :cond_3
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    move-result v11

    if-lez v11, :cond_5

    invoke-virtual {v2, v10}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    move-result v10

    if-eqz v10, :cond_5

    .line 33
    :cond_4
    aput-boolean v0, v4, v6

    goto :goto_2

    :cond_5
    add-int/lit8 v9, v9, 0x1

    goto :goto_1

    :cond_6
    :goto_2
    add-int/lit8 v6, v6, 0x1

    goto :goto_0

    .line 34
    :cond_7
    aget-object v2, p3, v1

    array-length v2, v2

    if-eqz v2, :cond_8

    aget-boolean v2, v4, v1

    if-eqz v2, :cond_a

    :cond_8
    aget-object v2, p3, v0

    array-length v2, v2

    if-eqz v2, :cond_9

    aget-boolean v2, v4, v0

    if-nez v2, :cond_a

    :cond_9
    aget-object p3, p3, v5

    array-length p3, p3

    if-eqz p3, :cond_b

    aget-boolean p3, v4, v5

    if-eqz p3, :cond_a

    goto :goto_3

    :cond_a
    return v1

    .line 35
    :cond_b
    :goto_3
    invoke-interface {p0}, Lorg/bytedeco/javacpp/annotation/Platform;->extension()[Ljava/lang/String;

    move-result-object p3

    array-length p3, p3

    if-eqz p3, :cond_d

    if-eqz p2, :cond_c

    goto :goto_4

    :cond_c
    move p2, v1

    goto :goto_5

    :cond_d
    :goto_4
    move p2, v0

    .line 36
    :goto_5
    invoke-interface {p0}, Lorg/bytedeco/javacpp/annotation/Platform;->extension()[Ljava/lang/String;

    move-result-object p0

    array-length p3, p0

    :goto_6
    if-ge v1, p3, :cond_f

    aget-object v2, p0, v1

    if-eqz p1, :cond_e

    .line 37
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v3

    if-lez v3, :cond_e

    invoke-virtual {p1, v2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_e

    return v0

    :cond_e
    add-int/lit8 v1, v1, 0x1

    goto :goto_6

    :cond_f
    return p2
.end method

.method public static checkVersion(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 3

    const/4 v0, 0x2

    .line 1
    invoke-static {v0}, Lorg/bytedeco/javacpp/Loader;->getCallerClass(I)Ljava/lang/Class;

    move-result-object v0

    const-string v1, "-"

    const/4 v2, 0x1

    invoke-static {p0, p1, v1, v2, v0}, Lorg/bytedeco/javacpp/Loader;->checkVersion(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Class;)Z

    move-result p0

    return p0
.end method

.method public static checkVersion(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Class;)Z
    .locals 9

    .line 2
    const-string v0, "Versions of org.bytedeco:javacpp:"

    const-string v1, "Version of "

    const/4 v2, 0x0

    :try_start_0
    invoke-static {}, Lorg/bytedeco/javacpp/Loader;->getVersion()Ljava/lang/String;

    move-result-object v3

    .line 3
    invoke-static {p0, p1, p4}, Lorg/bytedeco/javacpp/Loader;->getVersion(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/String;

    move-result-object p4
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    const-string v4, ":"

    if-nez p4, :cond_1

    if-eqz p3, :cond_0

    .line 5
    :try_start_1
    invoke-static {}, Lorg/bytedeco/javacpp/Loader;->isLoadLibraries()Z

    move-result p2

    if-eqz p2, :cond_0

    .line 6
    sget-object p2, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    new-instance p4, Ljava/lang/StringBuilder;

    invoke-direct {p4, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, " could not be found."

    invoke-virtual {p4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p2, p0}, Lorg/bytedeco/javacpp/tools/Logger;->warn(Ljava/lang/String;)V

    goto :goto_0

    :catch_0
    move-exception p0

    goto :goto_1

    :cond_0
    :goto_0
    return v2

    .line 7
    :cond_1
    invoke-virtual {v3, p2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v1

    .line 8
    invoke-virtual {p4, p2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p2

    .line 9
    array-length v5, p2

    array-length v6, p2

    const/4 v7, 0x1

    sub-int/2addr v6, v7

    aget-object v6, p2, v6

    const-string v8, "SNAPSHOT"

    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_2

    const/4 v7, 0x2

    :cond_2
    sub-int/2addr v5, v7

    .line 10
    aget-object p2, p2, v5

    aget-object v1, v1, v2

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_3

    if-eqz p3, :cond_3

    .line 11
    invoke-static {}, Lorg/bytedeco/javacpp/Loader;->isLoadLibraries()Z

    move-result v1

    if-eqz v1, :cond_3

    .line 12
    sget-object v1, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " and "

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, " do not match."

    invoke-virtual {v5, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v1, p0}, Lorg/bytedeco/javacpp/tools/Logger;->warn(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    :cond_3
    return p2

    :goto_1
    if-eqz p3, :cond_4

    .line 13
    invoke-static {}, Lorg/bytedeco/javacpp/Loader;->isLoadLibraries()Z

    move-result p1

    if-eqz p1, :cond_4

    .line 14
    sget-object p1, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "Unable to load properties : "

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Lorg/bytedeco/javacpp/tools/Logger;->warn(Ljava/lang/String;)V

    :cond_4
    return v2
.end method

.method public static clearCacheDir()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    const-string v2, "Deleting "

    .line 6
    .line 7
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lorg/bytedeco/javacpp/Loader;->getCacheDir()Ljava/io/File;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Logger;->info(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-static {}, Lorg/bytedeco/javacpp/Loader;->getCacheDir()Ljava/io/File;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-static {v0}, Lorg/bytedeco/javacpp/Loader;->deleteDirectory(Ljava/io/File;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public static varargs createLibraryLink(Ljava/lang/String;Lorg/bytedeco/javacpp/ClassProperties;Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    const-string v4, ":"

    .line 10
    .line 11
    const/4 v5, 0x1

    .line 12
    const/4 v6, 0x0

    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    invoke-virtual {v2, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result v7

    .line 19
    if-eqz v7, :cond_0

    .line 20
    .line 21
    invoke-virtual {v2, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    if-eqz v2, :cond_1

    .line 27
    .line 28
    invoke-virtual {v2, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 29
    .line 30
    .line 31
    move-result v7

    .line 32
    if-eqz v7, :cond_1

    .line 33
    .line 34
    invoke-virtual {v2, v4}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    invoke-virtual {v2, v6, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    :cond_1
    :goto_0
    if-eqz v2, :cond_2

    .line 43
    .line 44
    const-string v4, "!"

    .line 45
    .line 46
    invoke-virtual {v2, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    if-eqz v4, :cond_2

    .line 51
    .line 52
    invoke-static {v5, v6, v2}, LJ3/F;->c(IILjava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    :cond_2
    new-instance v4, Ljava/io/File;

    .line 57
    .line 58
    invoke-direct {v4, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v4}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v7

    .line 65
    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    const-string v8, ""

    .line 70
    .line 71
    if-eqz v2, :cond_3

    .line 72
    .line 73
    const-string v9, "#"

    .line 74
    .line 75
    invoke-virtual {v2, v9}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    goto :goto_1

    .line 80
    :cond_3
    new-array v2, v5, [Ljava/lang/String;

    .line 81
    .line 82
    aput-object v8, v2, v6

    .line 83
    .line 84
    :goto_1
    array-length v9, v2

    .line 85
    if-le v9, v5, :cond_4

    .line 86
    .line 87
    aget-object v9, v2, v5

    .line 88
    .line 89
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 90
    .line 91
    .line 92
    move-result v9

    .line 93
    if-lez v9, :cond_4

    .line 94
    .line 95
    aget-object v2, v2, v5

    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_4
    aget-object v2, v2, v6

    .line 99
    .line 100
    :goto_2
    const-string v9, "@"

    .line 101
    .line 102
    invoke-virtual {v2, v9}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    aget-object v9, v2, v6

    .line 107
    .line 108
    array-length v10, v2

    .line 109
    if-le v10, v5, :cond_5

    .line 110
    .line 111
    array-length v8, v2

    .line 112
    sub-int/2addr v8, v5

    .line 113
    aget-object v8, v2, v8

    .line 114
    .line 115
    :cond_5
    invoke-virtual {v4, v9}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 116
    .line 117
    .line 118
    move-result v2

    .line 119
    if-nez v2, :cond_6

    .line 120
    .line 121
    goto/16 :goto_e

    .line 122
    .line 123
    :cond_6
    const-string v2, "platform.library.suffix"

    .line 124
    .line 125
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/ClassProperties;->get(Ljava/lang/String;)Ljava/util/List;

    .line 126
    .line 127
    .line 128
    move-result-object v5

    .line 129
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 130
    .line 131
    .line 132
    move-result-object v5

    .line 133
    :cond_7
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 134
    .line 135
    .line 136
    move-result v9

    .line 137
    if-eqz v9, :cond_b

    .line 138
    .line 139
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v9

    .line 143
    check-cast v9, Ljava/lang/String;

    .line 144
    .line 145
    invoke-virtual {v4, v9}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 146
    .line 147
    .line 148
    move-result v11

    .line 149
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 150
    .line 151
    .line 152
    move-result v12

    .line 153
    const-string v13, "."

    .line 154
    .line 155
    if-eqz v12, :cond_8

    .line 156
    .line 157
    invoke-virtual {v4, v8}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 158
    .line 159
    .line 160
    move-result v12

    .line 161
    goto :goto_3

    .line 162
    :cond_8
    invoke-virtual {v4, v13}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 163
    .line 164
    .line 165
    move-result v12

    .line 166
    :goto_3
    invoke-virtual {v4, v13}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 167
    .line 168
    .line 169
    move-result v13

    .line 170
    if-ge v12, v11, :cond_9

    .line 171
    .line 172
    if-ge v11, v13, :cond_9

    .line 173
    .line 174
    new-instance v5, Ljava/lang/StringBuilder;

    .line 175
    .line 176
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v4, v6, v11}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v8

    .line 183
    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v5

    .line 193
    goto :goto_5

    .line 194
    :cond_9
    if-lez v11, :cond_7

    .line 195
    .line 196
    if-lez v12, :cond_7

    .line 197
    .line 198
    new-instance v5, Ljava/lang/StringBuilder;

    .line 199
    .line 200
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 201
    .line 202
    .line 203
    if-ge v11, v12, :cond_a

    .line 204
    .line 205
    goto :goto_4

    .line 206
    :cond_a
    move v11, v12

    .line 207
    :goto_4
    invoke-virtual {v4, v6, v11}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v8

    .line 211
    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 212
    .line 213
    .line 214
    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v5

    .line 221
    goto :goto_5

    .line 222
    :cond_b
    const/4 v5, 0x0

    .line 223
    :goto_5
    if-nez v5, :cond_d

    .line 224
    .line 225
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/ClassProperties;->get(Ljava/lang/String;)Ljava/util/List;

    .line 226
    .line 227
    .line 228
    move-result-object v1

    .line 229
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 230
    .line 231
    .line 232
    move-result-object v1

    .line 233
    :cond_c
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 234
    .line 235
    .line 236
    move-result v2

    .line 237
    if-eqz v2, :cond_d

    .line 238
    .line 239
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object v2

    .line 243
    check-cast v2, Ljava/lang/String;

    .line 244
    .line 245
    invoke-virtual {v4, v2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 246
    .line 247
    .line 248
    move-result v2

    .line 249
    if-eqz v2, :cond_c

    .line 250
    .line 251
    move-object v5, v4

    .line 252
    :cond_d
    sget-boolean v1, Lorg/bytedeco/javacpp/Loader;->canCreateSymbolicLink:Z

    .line 253
    .line 254
    if-eqz v1, :cond_18

    .line 255
    .line 256
    if-eqz v5, :cond_18

    .line 257
    .line 258
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 259
    .line 260
    .line 261
    move-result v1

    .line 262
    if-lez v1, :cond_18

    .line 263
    .line 264
    new-instance v1, Ljava/io/File;

    .line 265
    .line 266
    invoke-direct {v1, v7, v5}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    :try_start_0
    invoke-virtual {v1}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    new-array v2, v6, [Ljava/lang/String;

    .line 274
    .line 275
    invoke-static {v4, v2}, Ljava/nio/file/Paths;->get(Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;

    .line 276
    .line 277
    .line 278
    move-result-object v2

    .line 279
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 280
    .line 281
    .line 282
    move-result v8
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_3

    .line 283
    const-string v9, "Creating symbolic link "

    .line 284
    .line 285
    if-eqz v8, :cond_e

    .line 286
    .line 287
    :try_start_1
    invoke-static {v0}, Ljava/nio/file/Files;->isSymbolicLink(Ljava/nio/file/Path;)Z

    .line 288
    .line 289
    .line 290
    move-result v8

    .line 291
    if-eqz v8, :cond_e

    .line 292
    .line 293
    invoke-static {v0}, Ljava/nio/file/Files;->readSymbolicLink(Ljava/nio/file/Path;)Ljava/nio/file/Path;

    .line 294
    .line 295
    .line 296
    move-result-object v8

    .line 297
    invoke-interface {v8, v2}, Ljava/nio/file/Path;->equals(Ljava/lang/Object;)Z

    .line 298
    .line 299
    .line 300
    move-result v8
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0

    .line 301
    if-nez v8, :cond_10

    .line 302
    .line 303
    goto :goto_6

    .line 304
    :catch_0
    move-exception v0

    .line 305
    move/from16 v16, v6

    .line 306
    .line 307
    const/16 p2, 0x0

    .line 308
    .line 309
    goto/16 :goto_d

    .line 310
    .line 311
    :cond_e
    :goto_6
    :try_start_2
    invoke-interface {v2}, Ljava/nio/file/Path;->isAbsolute()Z

    .line 312
    .line 313
    .line 314
    move-result v8
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_3

    .line 315
    if-nez v8, :cond_10

    .line 316
    .line 317
    :try_start_3
    invoke-interface {v0}, Ljava/nio/file/Path;->getFileName()Ljava/nio/file/Path;

    .line 318
    .line 319
    .line 320
    move-result-object v8

    .line 321
    invoke-interface {v2, v8}, Ljava/nio/file/Path;->equals(Ljava/lang/Object;)Z

    .line 322
    .line 323
    .line 324
    move-result v8

    .line 325
    if-nez v8, :cond_10

    .line 326
    .line 327
    sget-object v8, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 328
    .line 329
    invoke-virtual {v8}, Lorg/bytedeco/javacpp/tools/Logger;->isDebugEnabled()Z

    .line 330
    .line 331
    .line 332
    move-result v11

    .line 333
    if-eqz v11, :cond_f

    .line 334
    .line 335
    new-instance v11, Ljava/lang/StringBuilder;

    .line 336
    .line 337
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 338
    .line 339
    .line 340
    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 341
    .line 342
    .line 343
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 344
    .line 345
    .line 346
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 347
    .line 348
    .line 349
    move-result-object v11

    .line 350
    invoke-virtual {v8, v11}, Lorg/bytedeco/javacpp/tools/Logger;->debug(Ljava/lang/String;)V

    .line 351
    .line 352
    .line 353
    :cond_f
    invoke-virtual {v1}, Ljava/io/File;->delete()Z

    .line 354
    .line 355
    .line 356
    new-array v8, v6, [Ljava/nio/file/attribute/FileAttribute;

    .line 357
    .line 358
    invoke-static {v0, v2, v8}, Ljava/nio/file/Files;->createSymbolicLink(Ljava/nio/file/Path;Ljava/nio/file/Path;[Ljava/nio/file/attribute/FileAttribute;)Ljava/nio/file/Path;
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0
    .catch Ljava/lang/RuntimeException; {:try_start_3 .. :try_end_3} :catch_0

    .line 359
    .line 360
    .line 361
    :cond_10
    :try_start_4
    invoke-virtual {v1}, Ljava/io/File;->toString()Ljava/lang/String;

    .line 362
    .line 363
    .line 364
    move-result-object v0

    .line 365
    array-length v2, v3

    .line 366
    move v8, v6

    .line 367
    :goto_7
    if-ge v8, v2, :cond_16

    .line 368
    .line 369
    aget-object v11, v3, v8

    .line 370
    .line 371
    if-nez v11, :cond_12

    .line 372
    .line 373
    :cond_11
    move-object/from16 p0, v0

    .line 374
    .line 375
    const/16 p2, 0x0

    .line 376
    .line 377
    goto/16 :goto_c

    .line 378
    .line 379
    :cond_12
    filled-new-array {v5, v4}, [Ljava/lang/String;

    .line 380
    .line 381
    .line 382
    move-result-object v12

    .line 383
    move v13, v6

    .line 384
    :goto_8
    const/4 v14, 0x2

    .line 385
    if-ge v13, v14, :cond_11

    .line 386
    .line 387
    aget-object v14, v12, v13

    .line 388
    .line 389
    new-instance v15, Ljava/io/File;

    .line 390
    .line 391
    invoke-direct {v15, v11, v14}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 392
    .line 393
    .line 394
    invoke-virtual {v15}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 395
    .line 396
    .line 397
    move-result-object v14
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_3
    .catch Ljava/lang/RuntimeException; {:try_start_4 .. :try_end_4} :catch_3

    .line 398
    const/16 p2, 0x0

    .line 399
    .line 400
    :try_start_5
    new-array v10, v6, [Ljava/lang/String;

    .line 401
    .line 402
    invoke-static {v11, v10}, Ljava/nio/file/Paths;->get(Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;

    .line 403
    .line 404
    .line 405
    move-result-object v10

    .line 406
    move-object/from16 p0, v0

    .line 407
    .line 408
    new-array v0, v6, [Ljava/lang/String;

    .line 409
    .line 410
    invoke-static {v7, v0}, Ljava/nio/file/Paths;->get(Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;

    .line 411
    .line 412
    .line 413
    move-result-object v0

    .line 414
    invoke-interface {v10, v0}, Ljava/nio/file/Path;->relativize(Ljava/nio/file/Path;)Ljava/nio/file/Path;

    .line 415
    .line 416
    .line 417
    move-result-object v0

    .line 418
    invoke-interface {v0, v4}, Ljava/nio/file/Path;->resolve(Ljava/lang/String;)Ljava/nio/file/Path;

    .line 419
    .line 420
    .line 421
    move-result-object v0

    .line 422
    invoke-virtual {v15}, Ljava/io/File;->exists()Z

    .line 423
    .line 424
    .line 425
    move-result v10
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_2
    .catch Ljava/lang/RuntimeException; {:try_start_5 .. :try_end_5} :catch_2

    .line 426
    if-eqz v10, :cond_13

    .line 427
    .line 428
    :try_start_6
    invoke-static {v14}, Ljava/nio/file/Files;->isSymbolicLink(Ljava/nio/file/Path;)Z

    .line 429
    .line 430
    .line 431
    move-result v10

    .line 432
    if-eqz v10, :cond_13

    .line 433
    .line 434
    invoke-static {v14}, Ljava/nio/file/Files;->readSymbolicLink(Ljava/nio/file/Path;)Ljava/nio/file/Path;

    .line 435
    .line 436
    .line 437
    move-result-object v10

    .line 438
    invoke-interface {v10, v0}, Ljava/nio/file/Path;->equals(Ljava/lang/Object;)Z

    .line 439
    .line 440
    .line 441
    move-result v10
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_6 .. :try_end_6} :catch_1

    .line 442
    if-nez v10, :cond_15

    .line 443
    .line 444
    goto :goto_9

    .line 445
    :catch_1
    move-exception v0

    .line 446
    move/from16 v16, v6

    .line 447
    .line 448
    goto :goto_d

    .line 449
    :cond_13
    :goto_9
    :try_start_7
    invoke-interface {v0}, Ljava/nio/file/Path;->isAbsolute()Z

    .line 450
    .line 451
    .line 452
    move-result v10

    .line 453
    if-nez v10, :cond_15

    .line 454
    .line 455
    invoke-interface {v14}, Ljava/nio/file/Path;->getFileName()Ljava/nio/file/Path;

    .line 456
    .line 457
    .line 458
    move-result-object v10

    .line 459
    invoke-interface {v0, v10}, Ljava/nio/file/Path;->equals(Ljava/lang/Object;)Z

    .line 460
    .line 461
    .line 462
    move-result v10

    .line 463
    if-nez v10, :cond_15

    .line 464
    .line 465
    sget-object v10, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 466
    .line 467
    invoke-virtual {v10}, Lorg/bytedeco/javacpp/tools/Logger;->isDebugEnabled()Z

    .line 468
    .line 469
    .line 470
    move-result v16

    .line 471
    if-eqz v16, :cond_14

    .line 472
    .line 473
    new-instance v6, Ljava/lang/StringBuilder;

    .line 474
    .line 475
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 476
    .line 477
    .line 478
    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 479
    .line 480
    .line 481
    invoke-virtual {v6, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 482
    .line 483
    .line 484
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 485
    .line 486
    .line 487
    move-result-object v6

    .line 488
    invoke-virtual {v10, v6}, Lorg/bytedeco/javacpp/tools/Logger;->debug(Ljava/lang/String;)V

    .line 489
    .line 490
    .line 491
    goto :goto_b

    .line 492
    :catch_2
    move-exception v0

    .line 493
    :goto_a
    const/16 v16, 0x0

    .line 494
    .line 495
    goto :goto_d

    .line 496
    :cond_14
    :goto_b
    invoke-virtual {v15}, Ljava/io/File;->delete()Z

    .line 497
    .line 498
    .line 499
    const/4 v6, 0x0

    .line 500
    new-array v10, v6, [Ljava/nio/file/attribute/FileAttribute;

    .line 501
    .line 502
    invoke-static {v14, v0, v10}, Ljava/nio/file/Files;->createSymbolicLink(Ljava/nio/file/Path;Ljava/nio/file/Path;[Ljava/nio/file/attribute/FileAttribute;)Ljava/nio/file/Path;
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_2
    .catch Ljava/lang/RuntimeException; {:try_start_7 .. :try_end_7} :catch_2

    .line 503
    .line 504
    .line 505
    :cond_15
    add-int/lit8 v13, v13, 0x1

    .line 506
    .line 507
    const/4 v6, 0x0

    .line 508
    move-object/from16 v0, p0

    .line 509
    .line 510
    goto :goto_8

    .line 511
    :catch_3
    move-exception v0

    .line 512
    const/16 p2, 0x0

    .line 513
    .line 514
    goto :goto_a

    .line 515
    :goto_c
    add-int/lit8 v8, v8, 0x1

    .line 516
    .line 517
    const/4 v6, 0x0

    .line 518
    move-object/from16 v0, p0

    .line 519
    .line 520
    goto/16 :goto_7

    .line 521
    .line 522
    :cond_16
    move-object/from16 p0, v0

    .line 523
    .line 524
    return-object p0

    .line 525
    :goto_d
    sput-boolean v16, Lorg/bytedeco/javacpp/Loader;->canCreateSymbolicLink:Z

    .line 526
    .line 527
    sget-object v2, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 528
    .line 529
    invoke-virtual {v2}, Lorg/bytedeco/javacpp/tools/Logger;->isDebugEnabled()Z

    .line 530
    .line 531
    .line 532
    move-result v3

    .line 533
    if-eqz v3, :cond_17

    .line 534
    .line 535
    new-instance v3, Ljava/lang/StringBuilder;

    .line 536
    .line 537
    const-string v4, "Failed to create symbolic link "

    .line 538
    .line 539
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 540
    .line 541
    .line 542
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 543
    .line 544
    .line 545
    const-string v1, ": "

    .line 546
    .line 547
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 548
    .line 549
    .line 550
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 551
    .line 552
    .line 553
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 554
    .line 555
    .line 556
    move-result-object v0

    .line 557
    invoke-virtual {v2, v0}, Lorg/bytedeco/javacpp/tools/Logger;->debug(Ljava/lang/String;)V

    .line 558
    .line 559
    .line 560
    :cond_17
    return-object p2

    .line 561
    :cond_18
    :goto_e
    return-object v0
.end method

.method public static deleteDirectory(Ljava/io/File;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance v0, Lorg/bytedeco/javacpp/Loader$3;

    .line 6
    .line 7
    invoke-direct {v0}, Lorg/bytedeco/javacpp/Loader$3;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-static {p0, v0}, Ljava/nio/file/Files;->walkFileTree(Ljava/nio/file/Path;Ljava/nio/file/FileVisitor;)Ljava/nio/file/Path;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public static deleteGlobalRef(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lorg/bytedeco/javacpp/Loader$Helper;->deleteGlobalRef(Lorg/bytedeco/javacpp/Pointer;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static extractResource(Ljava/lang/Class;Ljava/lang/String;Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    invoke-static {p0, p1}, Lorg/bytedeco/javacpp/Loader;->findResource(Ljava/lang/Class;Ljava/lang/String;)Ljava/net/URL;

    move-result-object p0

    if-eqz p0, :cond_0

    .line 4
    invoke-static {p0, p2, p3, p4}, Lorg/bytedeco/javacpp/Loader;->extractResource(Ljava/net/URL;Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;

    move-result-object p0

    return-object p0

    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public static extractResource(Ljava/lang/String;Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const/4 v0, 0x2

    .line 1
    invoke-static {v0}, Lorg/bytedeco/javacpp/Loader;->getCallerClass(I)Ljava/lang/Class;

    move-result-object v0

    .line 2
    invoke-static {v0, p0, p1, p2, p3}, Lorg/bytedeco/javacpp/Loader;->extractResource(Ljava/lang/Class;Ljava/lang/String;Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;

    move-result-object p0

    return-object p0
.end method

.method public static extractResource(Ljava/net/URL;Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const/4 v0, 0x0

    .line 5
    invoke-static {p0, p1, p2, p3, v0}, Lorg/bytedeco/javacpp/Loader;->extractResource(Ljava/net/URL;Ljava/io/File;Ljava/lang/String;Ljava/lang/String;Z)Ljava/io/File;

    move-result-object p0

    return-object p0
.end method

.method public static extractResource(Ljava/net/URL;Ljava/io/File;Ljava/lang/String;Ljava/lang/String;Z)Ljava/io/File;
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    move-object/from16 v0, p1

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    const/4 v3, 0x0

    if-eqz p0, :cond_0

    .line 6
    invoke-virtual/range {p0 .. p0}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object v4

    goto :goto_0

    :cond_0
    move-object v4, v3

    .line 7
    :goto_0
    instance-of v5, v4, Ljava/net/JarURLConnection;

    const/4 v6, 0x0

    if-eqz v5, :cond_8

    .line 8
    move-object v5, v4

    check-cast v5, Ljava/net/JarURLConnection;

    invoke-virtual {v5}, Ljava/net/JarURLConnection;->getJarFile()Ljava/util/jar/JarFile;

    move-result-object v7

    .line 9
    invoke-virtual {v5}, Ljava/net/JarURLConnection;->getJarEntry()Ljava/util/jar/JarEntry;

    move-result-object v5

    .line 10
    invoke-virtual {v7}, Ljava/util/zip/ZipFile;->getName()Ljava/lang/String;

    .line 11
    invoke-virtual {v5}, Ljava/util/zip/ZipEntry;->getName()Ljava/lang/String;

    move-result-object v8

    .line 12
    const-string v9, "/"

    invoke-virtual {v8, v9}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v10

    if-nez v10, :cond_1

    .line 13
    invoke-virtual {v8, v9}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    .line 14
    :cond_1
    invoke-virtual {v5}, Ljava/util/zip/ZipEntry;->isDirectory()Z

    move-result v5

    if-nez v5, :cond_2

    invoke-virtual {v7, v8}, Ljava/util/jar/JarFile;->getJarEntry(Ljava/lang/String;)Ljava/util/jar/JarEntry;

    move-result-object v5

    if-eqz v5, :cond_8

    .line 15
    :cond_2
    invoke-virtual {v7}, Ljava/util/jar/JarFile;->entries()Ljava/util/Enumeration;

    move-result-object v3

    .line 16
    :cond_3
    :goto_1
    invoke-interface {v3}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v4

    if-eqz v4, :cond_7

    .line 17
    invoke-interface {v3}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/jar/JarEntry;

    .line 18
    invoke-virtual {v4}, Ljava/util/zip/ZipEntry;->getName()Ljava/lang/String;

    move-result-object v5

    .line 19
    invoke-virtual {v4}, Ljava/util/zip/ZipEntry;->getSize()J

    move-result-wide v9

    .line 20
    invoke-virtual {v4}, Ljava/util/zip/ZipEntry;->getTime()J

    move-result-wide v11

    .line 21
    invoke-virtual {v5, v8}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_3

    .line 22
    new-instance v7, Ljava/io/File;

    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v13

    invoke-virtual {v5, v13}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v13

    invoke-direct {v7, v0, v13}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 23
    invoke-virtual {v4}, Ljava/util/zip/ZipEntry;->isDirectory()Z

    move-result v4

    if-eqz v4, :cond_4

    .line 24
    invoke-virtual {v7}, Ljava/io/File;->mkdirs()Z

    goto :goto_2

    :cond_4
    if-eqz p4, :cond_5

    .line 25
    invoke-virtual {v7}, Ljava/io/File;->exists()Z

    move-result v4

    if-eqz v4, :cond_5

    invoke-virtual {v7}, Ljava/io/File;->length()J

    move-result-wide v13

    cmp-long v4, v13, v9

    if-nez v4, :cond_5

    .line 26
    invoke-virtual {v7}, Ljava/io/File;->lastModified()J

    move-result-wide v9

    cmp-long v4, v9, v11

    if-nez v4, :cond_5

    sget-boolean v4, Lorg/bytedeco/javacpp/Loader;->canCreateSymbolicLink:Z

    if-eqz v4, :cond_6

    .line 27
    invoke-static {v7}, Lorg/bytedeco/javacpp/Loader;->getCanonicalFile(Ljava/io/File;)Ljava/io/File;

    move-result-object v4

    invoke-virtual {v7, v4}, Ljava/io/File;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_6

    .line 28
    :cond_5
    invoke-virtual {v7}, Ljava/io/File;->delete()Z

    .line 29
    invoke-virtual/range {p0 .. p0}, Ljava/net/URL;->toString()Ljava/lang/String;

    move-result-object v4

    .line 30
    new-instance v9, Ljava/net/URL;

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    const-string v13, "!/"

    invoke-virtual {v4, v13}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result v13

    add-int/lit8 v13, v13, 0x2

    invoke-virtual {v4, v6, v13}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v10, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v9, v4}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 31
    invoke-static {v9, v7, v1, v2}, Lorg/bytedeco/javacpp/Loader;->extractResource(Ljava/net/URL;Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;

    move-result-object v7

    .line 32
    :cond_6
    :goto_2
    invoke-virtual {v7, v11, v12}, Ljava/io/File;->setLastModified(J)Z

    goto/16 :goto_1

    :cond_7
    return-object v0

    :cond_8
    if-eqz v4, :cond_9

    .line 33
    invoke-virtual {v4}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object v4

    goto :goto_3

    :cond_9
    move-object v4, v3

    :goto_3
    if-nez v4, :cond_a

    return-object v3

    :cond_a
    if-nez v1, :cond_e

    if-nez v2, :cond_e

    if-nez v0, :cond_b

    .line 34
    :try_start_0
    new-instance v0, Ljava/io/File;

    const-string v1, "java.io.tmpdir"

    invoke-static {v1}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    goto :goto_4

    :catchall_0
    move-exception v0

    goto/16 :goto_b

    :catch_0
    move-exception v0

    move-object v5, v3

    goto/16 :goto_a

    .line 35
    :cond_b
    :goto_4
    invoke-virtual {v0}, Ljava/io/File;->isDirectory()Z

    move-result v1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_c

    .line 36
    :try_start_1
    new-instance v1, Ljava/io/File;

    new-instance v2, Ljava/io/File;

    new-instance v5, Ljava/net/URI;

    invoke-virtual/range {p0 .. p0}, Ljava/net/URL;->toString()Ljava/lang/String;

    move-result-object v7

    const-string v8, "#"

    invoke-virtual {v7, v8}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v7

    aget-object v7, v7, v6

    invoke-direct {v5, v7}, Ljava/net/URI;-><init>(Ljava/lang/String;)V

    invoke-direct {v2, v5}, Ljava/io/File;-><init>(Ljava/net/URI;)V

    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/net/URISyntaxException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_5

    .line 37
    :catch_1
    :try_start_2
    new-instance v1, Ljava/io/File;

    new-instance v2, Ljava/io/File;

    invoke-virtual/range {p0 .. p0}, Ljava/net/URL;->getPath()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v2, v5}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    goto :goto_5

    .line 38
    :cond_c
    invoke-virtual {v0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    move-result-object v1
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    move-object v15, v1

    move-object v1, v0

    move-object v0, v15

    :goto_5
    if-eqz v0, :cond_d

    .line 39
    :try_start_3
    invoke-virtual {v0}, Ljava/io/File;->mkdirs()Z

    goto :goto_6

    :catch_2
    move-exception v0

    move-object v5, v3

    move-object v3, v1

    goto :goto_a

    .line 40
    :cond_d
    :goto_6
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    move-result v0
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    move-object v2, v1

    move v1, v0

    goto :goto_7

    .line 41
    :cond_e
    :try_start_4
    invoke-static {v1, v2, v0}, Ljava/io/File;->createTempFile(Ljava/lang/String;Ljava/lang/String;Ljava/io/File;)Ljava/io/File;

    move-result-object v1
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    move-object v2, v1

    move v1, v6

    .line 42
    :goto_7
    :try_start_5
    invoke-virtual {v2}, Ljava/io/File;->delete()Z

    .line 43
    new-instance v5, Ljava/io/FileOutputStream;

    invoke-direct {v5, v2}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_4
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    const/high16 v0, 0x10000

    .line 44
    :try_start_6
    new-array v0, v0, [B

    .line 45
    :goto_8
    invoke-virtual {v4, v0}, Ljava/io/InputStream;->read([B)I

    move-result v3

    const/4 v7, -0x1

    if-eq v3, v7, :cond_f

    .line 46
    invoke-virtual {v5, v0, v6, v3}, Ljava/io/OutputStream;->write([BII)V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_3
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    goto :goto_8

    :catchall_1
    move-exception v0

    move-object v3, v5

    goto :goto_b

    :catch_3
    move-exception v0

    move v6, v1

    :goto_9
    move-object v3, v2

    goto :goto_a

    .line 47
    :cond_f
    invoke-virtual {v4}, Ljava/io/InputStream;->close()V

    .line 48
    invoke-virtual {v5}, Ljava/io/OutputStream;->close()V

    return-object v2

    :catch_4
    move-exception v0

    move v6, v1

    move-object v5, v3

    goto :goto_9

    :goto_a
    if-eqz v3, :cond_10

    if-nez v6, :cond_10

    .line 49
    :try_start_7
    invoke-virtual {v3}, Ljava/io/File;->delete()Z

    .line 50
    :cond_10
    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 51
    :goto_b
    invoke-virtual {v4}, Ljava/io/InputStream;->close()V

    if-eqz v3, :cond_11

    .line 52
    invoke-virtual {v3}, Ljava/io/OutputStream;->close()V

    .line 53
    :cond_11
    throw v0
.end method

.method public static extractResources(Ljava/lang/Class;Ljava/lang/String;Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)[Ljava/io/File;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    invoke-static {p0, p1}, Lorg/bytedeco/javacpp/Loader;->findResources(Ljava/lang/Class;Ljava/lang/String;)[Ljava/net/URL;

    move-result-object p0

    .line 4
    array-length p1, p0

    new-array p1, p1, [Ljava/io/File;

    const/4 v0, 0x0

    .line 5
    :goto_0
    array-length v1, p0

    if-ge v0, v1, :cond_0

    .line 6
    aget-object v1, p0, v0

    invoke-static {v1, p2, p3, p4}, Lorg/bytedeco/javacpp/Loader;->extractResource(Ljava/net/URL;Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;

    move-result-object v1

    aput-object v1, p1, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object p1
.end method

.method public static extractResources(Ljava/lang/String;Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)[Ljava/io/File;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const/4 v0, 0x2

    .line 1
    invoke-static {v0}, Lorg/bytedeco/javacpp/Loader;->getCallerClass(I)Ljava/lang/Class;

    move-result-object v0

    .line 2
    invoke-static {v0, p0, p1, p2, p3}, Lorg/bytedeco/javacpp/Loader;->extractResources(Ljava/lang/Class;Ljava/lang/String;Ljava/io/File;Ljava/lang/String;Ljava/lang/String;)[Ljava/io/File;

    move-result-object p0

    return-object p0
.end method

.method public static findLibrary(Ljava/lang/Class;Lorg/bytedeco/javacpp/ClassProperties;Ljava/lang/String;)[Ljava/net/URL;
    .locals 1

    .line 1
    sget-boolean v0, Lorg/bytedeco/javacpp/Loader;->pathsFirst:Z

    invoke-static {p0, p1, p2, v0}, Lorg/bytedeco/javacpp/Loader;->findLibrary(Ljava/lang/Class;Lorg/bytedeco/javacpp/ClassProperties;Ljava/lang/String;Z)[Ljava/net/URL;

    move-result-object p0

    return-object p0
.end method

.method public static findLibrary(Ljava/lang/Class;Lorg/bytedeco/javacpp/ClassProperties;Ljava/lang/String;Z)[Ljava/net/URL;
    .locals 23

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    .line 2
    const-string v3, ":"

    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v4

    const/4 v5, 0x1

    const/4 v6, 0x0

    if-eqz v4, :cond_0

    .line 3
    invoke-virtual {v2, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v2

    :goto_0
    move v3, v5

    goto :goto_1

    .line 4
    :cond_0
    invoke-virtual {v2, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_1

    .line 5
    invoke-virtual {v2, v3}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result v3

    add-int/2addr v3, v5

    invoke-virtual {v2, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v2

    goto :goto_0

    :cond_1
    move v3, v6

    .line 6
    :goto_1
    const-string v4, "!"

    invoke-virtual {v2, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_2

    .line 7
    invoke-static {v5, v6, v2}, LJ3/F;->c(IILjava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 8
    :cond_2
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v4

    const-string v7, "#"

    invoke-virtual {v4, v7}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v4

    const-string v8, "##"

    invoke-virtual {v4, v8}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_3

    .line 9
    new-array v0, v6, [Ljava/net/URL;

    return-object v0

    .line 10
    :cond_3
    invoke-virtual {v2, v7}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v2

    .line 11
    array-length v4, v2

    if-le v4, v5, :cond_4

    aget-object v4, v2, v5

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v4

    if-lez v4, :cond_4

    move v4, v5

    goto :goto_2

    :cond_4
    move v4, v6

    .line 12
    :goto_2
    aget-object v8, v2, v6

    const-string v9, "@"

    invoke-virtual {v8, v9}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v8

    if-eqz v4, :cond_5

    .line 13
    aget-object v2, v2, v5

    goto :goto_3

    :cond_5
    aget-object v2, v2, v6

    :goto_3
    invoke-virtual {v2, v9}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v2

    .line 14
    aget-object v9, v8, v6

    .line 15
    aget-object v10, v2, v6

    .line 16
    array-length v11, v8

    const-string v12, ""

    if-le v11, v5, :cond_6

    array-length v11, v8

    sub-int/2addr v11, v5

    aget-object v8, v8, v11

    goto :goto_4

    :cond_6
    move-object v8, v12

    .line 17
    :goto_4
    array-length v11, v2

    if-le v11, v5, :cond_7

    array-length v11, v2

    sub-int/2addr v11, v5

    aget-object v2, v2, v11

    goto :goto_5

    :cond_7
    move-object v2, v12

    .line 18
    :goto_5
    const-string v11, "platform"

    invoke-virtual {v1, v11}, Lorg/bytedeco/javacpp/ClassProperties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    .line 19
    const-string v13, "platform.extension"

    invoke-virtual {v1, v13}, Lorg/bytedeco/javacpp/ClassProperties;->get(Ljava/lang/String;)Ljava/util/List;

    move-result-object v13

    new-array v14, v6, [Ljava/lang/String;

    invoke-interface {v13, v14}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v13

    check-cast v13, [Ljava/lang/String;

    .line 20
    const-string v14, "platform.library.prefix"

    invoke-virtual {v1, v14, v12}, Lorg/bytedeco/javacpp/ClassProperties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    .line 21
    const-string v15, "platform.library.suffix"

    move/from16 v16, v6

    invoke-virtual {v1, v15, v12}, Lorg/bytedeco/javacpp/ClassProperties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    .line 22
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v17

    if-nez v17, :cond_8

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v17

    if-nez v17, :cond_8

    move/from16 v17, v3

    const/4 v5, 0x1

    .line 23
    new-array v3, v5, [Ljava/lang/String;

    .line 24
    invoke-static {v14, v9, v6}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v18

    .line 25
    aput-object v18, v3, v16

    move-object/from16 v18, v3

    .line 26
    new-array v3, v5, [Ljava/lang/String;

    .line 27
    invoke-static {v14, v10, v6}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    .line 28
    aput-object v6, v3, v16

    move/from16 v19, v4

    move-object v4, v3

    move-object/from16 v3, v18

    move/from16 v18, v5

    goto :goto_6

    :cond_8
    move/from16 v17, v3

    const/4 v3, 0x3

    const/16 v18, 0x1

    .line 29
    new-array v5, v3, [Ljava/lang/String;

    .line 30
    invoke-static {v14, v9, v6, v8}, LI3/d;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v19

    .line 31
    aput-object v19, v5, v16

    .line 32
    invoke-static {v14, v9, v8, v6}, LI3/d;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v19

    .line 33
    aput-object v19, v5, v18

    .line 34
    invoke-static {v14, v9, v6}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v19

    const/16 v20, 0x2

    .line 35
    aput-object v19, v5, v20

    move/from16 v19, v4

    .line 36
    new-array v4, v3, [Ljava/lang/String;

    .line 37
    invoke-static {v14, v10, v6, v2}, LI3/d;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 38
    aput-object v3, v4, v16

    .line 39
    invoke-static {v14, v10, v2, v6}, LI3/d;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 40
    aput-object v3, v4, v18

    .line 41
    invoke-static {v14, v10, v6}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 42
    aput-object v3, v4, v20

    move-object v3, v5

    .line 43
    :goto_6
    invoke-virtual {v1, v15}, Lorg/bytedeco/javacpp/ClassProperties;->get(Ljava/lang/String;)Ljava/util/List;

    move-result-object v5

    move/from16 v6, v16

    new-array v15, v6, [Ljava/lang/String;

    invoke-interface {v5, v15}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v5

    check-cast v5, [Ljava/lang/String;

    .line 44
    array-length v6, v5

    move/from16 v15, v18

    if-le v6, v15, :cond_a

    .line 45
    array-length v3, v5

    const/4 v4, 0x3

    mul-int/2addr v3, v4

    new-array v3, v3, [Ljava/lang/String;

    .line 46
    array-length v6, v5

    mul-int/2addr v6, v4

    new-array v4, v6, [Ljava/lang/String;

    const/4 v6, 0x0

    .line 47
    :goto_7
    array-length v15, v5

    if-ge v6, v15, :cond_9

    mul-int/lit8 v15, v6, 0x3

    move-object/from16 v20, v3

    .line 48
    invoke-static {v14, v9}, LA/e;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    move-object/from16 p2, v4

    .line 49
    aget-object v4, v5, v6

    .line 50
    invoke-static {v3, v4, v8}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 51
    aput-object v3, v20, v15

    add-int/lit8 v3, v15, 0x1

    .line 52
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v21, v3

    aget-object v3, v5, v6

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    aput-object v3, v20, v21

    add-int/lit8 v3, v15, 0x2

    .line 53
    invoke-static {v14, v9}, LA/e;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    move/from16 v22, v3

    .line 54
    aget-object v3, v5, v6

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    aput-object v3, v20, v22

    .line 55
    invoke-static {v14, v10}, LA/e;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    .line 56
    aget-object v4, v5, v6

    .line 57
    invoke-static {v3, v4, v2}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 58
    aput-object v3, p2, v15

    .line 59
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    aget-object v4, v5, v6

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    aput-object v3, p2, v21

    .line 60
    invoke-static {v14, v10}, LA/e;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    .line 61
    aget-object v4, v5, v6

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    aput-object v3, p2, v22

    add-int/lit8 v6, v6, 0x1

    move-object/from16 v4, p2

    move-object/from16 v3, v20

    goto :goto_7

    :cond_9
    move-object/from16 v20, v3

    move-object/from16 p2, v4

    :cond_a
    if-eqz v17, :cond_b

    const/4 v15, 0x1

    .line 62
    new-array v3, v15, [Ljava/lang/String;

    const/16 v16, 0x0

    aput-object v9, v3, v16

    .line 63
    new-array v4, v15, [Ljava/lang/String;

    aput-object v10, v4, v16

    .line 64
    :cond_b
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 65
    const-string v5, "platform.linkpath"

    invoke-virtual {v1, v5}, Lorg/bytedeco/javacpp/ClassProperties;->get(Ljava/lang/String;)Ljava/util/List;

    move-result-object v5

    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 66
    const-string v5, "platform.preloadpath"

    invoke-virtual {v1, v5}, Lorg/bytedeco/javacpp/ClassProperties;->get(Ljava/lang/String;)Ljava/util/List;

    move-result-object v5

    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 67
    const-string v5, "platform.preloadresource"

    invoke-virtual {v1, v5}, Lorg/bytedeco/javacpp/ClassProperties;->get(Ljava/lang/String;)Ljava/util/List;

    move-result-object v5

    .line 68
    const-string v6, "platform.library.path"

    invoke-virtual {v1, v6, v12}, Lorg/bytedeco/javacpp/ClassProperties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 69
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v6

    if-lez v6, :cond_c

    if-eqz p3, :cond_c

    const/4 v6, 0x0

    .line 70
    invoke-interface {v5, v6, v1}, Ljava/util/List;->add(ILjava/lang/Object;)V

    goto :goto_8

    :cond_c
    const/4 v6, 0x0

    :goto_8
    const/4 v8, 0x0

    .line 71
    invoke-interface {v5, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 72
    const-string v8, "sun.boot.library.path"

    invoke-static {v8, v12}, Ljava/lang/System;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    .line 73
    const-string v9, "java.library.path"

    invoke-static {v9, v12}, Ljava/lang/System;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    .line 74
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v10

    if-lez v10, :cond_d

    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v10

    if-lez v10, :cond_d

    .line 75
    invoke-static {v8}, LG3/f;->c(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    .line 76
    sget-object v10, Ljava/io/File;->pathSeparator:Ljava/lang/String;

    .line 77
    invoke-static {v8, v10, v9}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    goto :goto_9

    .line 78
    :cond_d
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v10

    if-lez v10, :cond_e

    move-object v8, v9

    .line 79
    :cond_e
    :goto_9
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v9

    if-lez v9, :cond_10

    if-nez p3, :cond_f

    invoke-static {}, Lorg/bytedeco/javacpp/Loader;->isLoadLibraries()Z

    move-result v9

    if-eqz v9, :cond_f

    if-eqz v19, :cond_10

    .line 80
    :cond_f
    sget-object v9, Ljava/io/File;->pathSeparator:Ljava/lang/String;

    invoke-virtual {v8, v9}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v8

    invoke-static {v8}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v8

    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 81
    :cond_10
    new-instance v8, Ljava/util/ArrayList;

    array-length v9, v3

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v10

    const/16 v18, 0x1

    add-int/lit8 v10, v10, 0x1

    mul-int/2addr v10, v9

    invoke-direct {v8, v10}, Ljava/util/ArrayList;-><init>(I)V

    move v9, v6

    .line 82
    :goto_a
    const-string v10, "ref"

    const-class v14, Ljava/net/URL;

    if-eqz v0, :cond_1b

    array-length v15, v3

    if-ge v9, v15, :cond_1b

    .line 83
    array-length v15, v13

    add-int/lit8 v15, v15, -0x1

    :goto_b
    const/4 v6, -0x1

    if-lt v15, v6, :cond_1a

    if-ltz v15, :cond_11

    .line 84
    aget-object v6, v13, v15

    goto :goto_c

    :cond_11
    move-object v6, v12

    .line 85
    :goto_c
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v17

    :goto_d
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    move-result v20

    if-eqz v20, :cond_19

    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v20

    move-object/from16 p2, v2

    move-object/from16 v2, v20

    check-cast v2, Ljava/lang/String;

    move-object/from16 v20, v4

    .line 86
    const-string v4, "/"

    if-eqz v2, :cond_12

    invoke-virtual {v2, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v21

    if-nez v21, :cond_12

    .line 87
    invoke-virtual {v2, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 88
    :cond_12
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v21

    if-lez v21, :cond_13

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v21

    if-eqz v21, :cond_13

    invoke-virtual {v4, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    move-object/from16 p1, v1

    goto :goto_10

    :cond_13
    move-object/from16 p1, v1

    .line 89
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    if-nez v2, :cond_14

    move-object v2, v12

    goto :goto_e

    :cond_14
    invoke-virtual {v4, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    :goto_e
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-nez v6, :cond_15

    move-object v2, v12

    goto :goto_f

    :cond_15
    move-object v2, v6

    :goto_f
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 90
    :goto_10
    :try_start_0
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    aget-object v2, v3, v9

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lorg/bytedeco/javacpp/Loader;->findResource(Ljava/lang/Class;Ljava/lang/String;)Ljava/net/URL;

    move-result-object v1

    if-eqz v1, :cond_18

    if-eqz v19, :cond_17

    .line 91
    new-instance v2, Ljava/net/URL;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    aget-object v1, v20, v9

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v2, v1}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 92
    invoke-virtual {v2}, Ljava/net/URL;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_16

    .line 93
    invoke-virtual {v14, v10}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v1

    const/4 v4, 0x1

    .line 94
    invoke-virtual {v1, v4}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 95
    aget-object v4, v20, v9

    invoke-virtual {v1, v2, v4}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_16
    move-object v1, v2

    .line 96
    :cond_17
    invoke-virtual {v8, v1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_18

    .line 97
    invoke-virtual {v8, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/NoSuchFieldException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    :cond_18
    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v4, v20

    goto/16 :goto_d

    :catch_0
    move-exception v0

    .line 98
    new-instance v1, Ljava/lang/RuntimeException;

    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v1

    :cond_19
    move-object/from16 p1, v1

    move-object/from16 p2, v2

    move-object/from16 v20, v4

    add-int/lit8 v15, v15, -0x1

    goto/16 :goto_b

    :cond_1a
    move-object/from16 p1, v1

    move-object/from16 p2, v2

    move-object/from16 v20, v4

    add-int/lit8 v9, v9, 0x1

    const/4 v6, 0x0

    const/16 v18, 0x1

    goto/16 :goto_a

    :cond_1b
    move-object/from16 p2, v2

    move-object/from16 v20, v4

    if-eqz p3, :cond_1c

    const/4 v6, 0x0

    goto :goto_11

    .line 99
    :cond_1c
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    move-result v6

    :goto_11
    move v0, v6

    const/4 v6, 0x0

    .line 100
    :goto_12
    invoke-virtual/range {p2 .. p2}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-lez v1, :cond_22

    array-length v1, v3

    if-ge v6, v1, :cond_22

    .line 101
    invoke-virtual/range {p2 .. p2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1d
    :goto_13
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_21

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 102
    new-instance v4, Ljava/io/File;

    aget-object v5, v3, v6

    invoke-direct {v4, v2, v5}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 103
    invoke-virtual {v4}, Ljava/io/File;->exists()Z

    move-result v2

    if-eqz v2, :cond_20

    .line 104
    :try_start_1
    invoke-virtual {v4}, Ljava/io/File;->toURI()Ljava/net/URI;

    move-result-object v2

    invoke-virtual {v2}, Ljava/net/URI;->toURL()Ljava/net/URL;

    move-result-object v2

    if-eqz v19, :cond_1f

    .line 105
    new-instance v4, Ljava/net/URL;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    aget-object v2, v20, v6

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v4, v2}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 106
    invoke-virtual {v4}, Ljava/net/URL;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_1e

    .line 107
    invoke-virtual {v14, v10}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2

    const/4 v15, 0x1

    .line 108
    invoke-virtual {v2, v15}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 109
    aget-object v5, v20, v6

    invoke-virtual {v2, v4, v5}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_14

    :cond_1e
    const/4 v15, 0x1

    :goto_14
    move-object v2, v4

    goto :goto_15

    :cond_1f
    const/4 v15, 0x1

    .line 110
    :goto_15
    invoke-virtual {v8, v2}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_1d

    add-int/lit8 v4, v0, 0x1

    .line 111
    invoke-virtual {v8, v0, v2}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/NoSuchFieldException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_1 .. :try_end_1} :catch_1

    move v0, v4

    goto :goto_13

    :catch_1
    move-exception v0

    .line 112
    new-instance v1, Ljava/lang/RuntimeException;

    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v1

    :cond_20
    const/4 v15, 0x1

    goto :goto_13

    :cond_21
    const/4 v15, 0x1

    add-int/lit8 v6, v6, 0x1

    goto :goto_12

    .line 113
    :cond_22
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    move-result v0

    new-array v0, v0, [Ljava/net/URL;

    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/net/URL;

    return-object v0
.end method

.method public static findResource(Ljava/lang/Class;Ljava/lang/String;)Ljava/net/URL;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p0, p1, v0}, Lorg/bytedeco/javacpp/Loader;->findResources(Ljava/lang/Class;Ljava/lang/String;I)[Ljava/net/URL;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    array-length p1, p0

    .line 7
    if-lez p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    aget-object p0, p0, p1

    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return-object p0
.end method

.method public static findResources(Ljava/lang/Class;Ljava/lang/String;)[Ljava/net/URL;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const/4 v0, -0x1

    .line 1
    invoke-static {p0, p1, v0}, Lorg/bytedeco/javacpp/Loader;->findResources(Ljava/lang/Class;Ljava/lang/String;I)[Ljava/net/URL;

    move-result-object p0

    return-object p0
.end method

.method public static findResources(Ljava/lang/Class;Ljava/lang/String;I)[Ljava/net/URL;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const/4 v0, 0x0

    if-nez p2, :cond_0

    .line 2
    new-array p0, v0, [Ljava/net/URL;

    return-object p0

    .line 3
    :cond_0
    :goto_0
    const-string v1, "//"

    invoke-virtual {p1, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    const-string v3, "/"

    if-eqz v2, :cond_1

    .line 4
    invoke-virtual {p1, v1, v3}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    .line 5
    :cond_1
    invoke-virtual {p0, p1}, Ljava/lang/Class;->getResource(Ljava/lang/String;)Ljava/net/URL;

    move-result-object v1

    const/4 v2, 0x1

    if-eqz v1, :cond_2

    if-ne p2, v2, :cond_2

    .line 6
    filled-new-array {v1}, [Ljava/net/URL;

    move-result-object p0

    return-object p0

    .line 7
    :cond_2
    invoke-virtual {p1, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v3

    const-string v4, ""

    const/16 v5, 0x2f

    if-nez v3, :cond_3

    .line 8
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v3

    const/16 v6, 0x2e

    invoke-virtual {v3, v6, v5}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    move-result-object v3

    .line 9
    invoke-virtual {v3, v5}, Ljava/lang/String;->lastIndexOf(I)I

    move-result v6

    if-ltz v6, :cond_4

    add-int/2addr v6, v2

    .line 10
    invoke-virtual {v3, v0, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v2

    goto :goto_1

    .line 11
    :cond_3
    invoke-virtual {p1, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p1

    :cond_4
    move-object v2, v4

    .line 12
    :goto_1
    invoke-virtual {p0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object p0

    if-nez p0, :cond_5

    .line 13
    invoke-static {}, Ljava/lang/ClassLoader;->getSystemClassLoader()Ljava/lang/ClassLoader;

    move-result-object p0

    .line 14
    :cond_5
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Ljava/lang/ClassLoader;->getResources(Ljava/lang/String;)Ljava/util/Enumeration;

    move-result-object v3

    .line 15
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    if-eqz v1, :cond_6

    .line 16
    invoke-virtual {v6, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_6
    :goto_2
    if-nez v1, :cond_8

    .line 17
    invoke-interface {v3}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v7

    if-nez v7, :cond_8

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v7

    if-lez v7, :cond_8

    .line 18
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v3

    add-int/lit8 v3, v3, -0x2

    invoke-virtual {v2, v5, v3}, Ljava/lang/String;->lastIndexOf(II)I

    move-result v3

    if-ltz v3, :cond_7

    add-int/lit8 v3, v3, 0x1

    .line 19
    invoke-virtual {v2, v0, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v2

    goto :goto_3

    :cond_7
    move-object v2, v4

    .line 20
    :goto_3
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Ljava/lang/ClassLoader;->getResources(Ljava/lang/String;)Ljava/util/Enumeration;

    move-result-object v3

    goto :goto_2

    .line 21
    :cond_8
    :goto_4
    invoke-interface {v3}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result p0

    if-eqz p0, :cond_a

    if-ltz p2, :cond_9

    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result p0

    if-ge p0, p2, :cond_a

    .line 22
    :cond_9
    invoke-interface {v3}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/net/URL;

    .line 23
    invoke-virtual {v6, p0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_8

    .line 24
    invoke-virtual {v6, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    .line 25
    :cond_a
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result p0

    new-array p0, p0, [Ljava/net/URL;

    invoke-virtual {v6, p0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p0

    check-cast p0, [Ljava/net/URL;

    return-object p0
.end method

.method public static getCacheDir()Ljava/io/File;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/Loader;->cacheDir:Ljava/io/File;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    const-string v0, "org.bytedeco.javacpp.cachedir"

    .line 6
    .line 7
    invoke-static {v0}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "org.bytedeco.javacpp.cacheDir"

    .line 12
    .line 13
    invoke-static {v1}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    new-instance v2, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v3, "user.home"

    .line 23
    .line 24
    invoke-static {v3}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v3, "/.javacpp/cache/"

    .line 32
    .line 33
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    new-instance v3, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 43
    .line 44
    .line 45
    const-string v4, "java.io.tmpdir"

    .line 46
    .line 47
    invoke-static {v4}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v4, "/.javacpp-"

    .line 55
    .line 56
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    const-string v4, "user.name"

    .line 60
    .line 61
    invoke-static {v4}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    const-string v4, "/cache/"

    .line 69
    .line 70
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    filled-new-array {v0, v1, v2, v3}, [Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    const/4 v1, 0x0

    .line 82
    :goto_0
    const/4 v2, 0x4

    .line 83
    if-ge v1, v2, :cond_2

    .line 84
    .line 85
    aget-object v2, v0, v1

    .line 86
    .line 87
    if-eqz v2, :cond_1

    .line 88
    .line 89
    new-instance v3, Ljava/io/File;

    .line 90
    .line 91
    invoke-direct {v3, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    :try_start_0
    invoke-virtual {v3}, Ljava/io/File;->exists()Z

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    if-nez v2, :cond_0

    .line 99
    .line 100
    invoke-virtual {v3}, Ljava/io/File;->mkdirs()Z

    .line 101
    .line 102
    .line 103
    move-result v2

    .line 104
    if-eqz v2, :cond_1

    .line 105
    .line 106
    goto :goto_1

    .line 107
    :catch_0
    move-exception v2

    .line 108
    goto :goto_2

    .line 109
    :cond_0
    :goto_1
    invoke-virtual {v3}, Ljava/io/File;->canRead()Z

    .line 110
    .line 111
    .line 112
    move-result v2

    .line 113
    if-eqz v2, :cond_1

    .line 114
    .line 115
    invoke-virtual {v3}, Ljava/io/File;->canWrite()Z

    .line 116
    .line 117
    .line 118
    move-result v2

    .line 119
    if-eqz v2, :cond_1

    .line 120
    .line 121
    invoke-virtual {v3}, Ljava/io/File;->canExecute()Z

    .line 122
    .line 123
    .line 124
    move-result v2

    .line 125
    if-eqz v2, :cond_1

    .line 126
    .line 127
    invoke-static {v3}, Lorg/bytedeco/javacpp/Loader;->getCanonicalFile(Ljava/io/File;)Ljava/io/File;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    sput-object v2, Lorg/bytedeco/javacpp/Loader;->cacheDir:Ljava/io/File;
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 132
    .line 133
    goto :goto_3

    .line 134
    :goto_2
    sget-object v4, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 135
    .line 136
    new-instance v5, Ljava/lang/StringBuilder;

    .line 137
    .line 138
    const-string v6, "Could not access "

    .line 139
    .line 140
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    const-string v3, ": "

    .line 147
    .line 148
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    invoke-virtual {v4, v2}, Lorg/bytedeco/javacpp/tools/Logger;->warn(Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 166
    .line 167
    goto :goto_0

    .line 168
    :cond_2
    :goto_3
    sget-object v0, Lorg/bytedeco/javacpp/Loader;->cacheDir:Ljava/io/File;

    .line 169
    .line 170
    if-eqz v0, :cond_3

    .line 171
    .line 172
    return-object v0

    .line 173
    :cond_3
    new-instance v0, Ljava/io/IOException;

    .line 174
    .line 175
    const-string v1, "Could not create the cache: Set the \"org.bytedeco.javacpp.cachedir\" system property."

    .line 176
    .line 177
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    throw v0
.end method

.method public static getCallerClass(I)Ljava/lang/Class;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    new-instance v1, Lorg/bytedeco/javacpp/Loader$2;

    .line 3
    .line 4
    invoke-direct {v1}, Lorg/bytedeco/javacpp/Loader$2;-><init>()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/Loader$2;->getClassContext()[Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/NoSuchMethodError; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    goto :goto_0

    .line 12
    :catch_0
    move-exception v1

    .line 13
    sget-object v2, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 14
    .line 15
    new-instance v3, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    const-string v4, "Could not create an instance of SecurityManager: "

    .line 18
    .line 19
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v2, v1}, Lorg/bytedeco/javacpp/tools/Logger;->warn(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    move-object v1, v0

    .line 37
    :goto_0
    const-class v2, Lorg/bytedeco/javacpp/Loader;

    .line 38
    .line 39
    const/4 v3, 0x0

    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    :goto_1
    array-length v4, v1

    .line 43
    if-ge v3, v4, :cond_3

    .line 44
    .line 45
    aget-object v4, v1, v3

    .line 46
    .line 47
    if-ne v4, v2, :cond_0

    .line 48
    .line 49
    add-int/2addr p0, v3

    .line 50
    aget-object p0, v1, p0

    .line 51
    .line 52
    return-object p0

    .line 53
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_1
    :try_start_1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-virtual {v1}, Ljava/lang/Thread;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    :goto_2
    array-length v4, v1

    .line 65
    if-ge v3, v4, :cond_3

    .line 66
    .line 67
    aget-object v4, v1, v3

    .line 68
    .line 69
    invoke-virtual {v4}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    if-ne v4, v2, :cond_2

    .line 78
    .line 79
    add-int/2addr p0, v3

    .line 80
    aget-object p0, v1, p0

    .line 81
    .line 82
    invoke-virtual {p0}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    invoke-static {p0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 87
    .line 88
    .line 89
    move-result-object p0
    :try_end_1
    .catch Ljava/lang/ClassNotFoundException; {:try_start_1 .. :try_end_1} :catch_1

    .line 90
    return-object p0

    .line 91
    :catch_1
    move-exception p0

    .line 92
    goto :goto_3

    .line 93
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :goto_3
    sget-object v1, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 97
    .line 98
    new-instance v2, Ljava/lang/StringBuilder;

    .line 99
    .line 100
    const-string v3, "No definition for the class found : "

    .line 101
    .line 102
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    invoke-virtual {v1, p0}, Lorg/bytedeco/javacpp/tools/Logger;->error(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    :cond_3
    return-object v0
.end method

.method public static getCanonicalFile(Ljava/io/File;)Ljava/io/File;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-boolean v0, Lorg/bytedeco/javacpp/Loader;->WINDOWS:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const/4 v0, 0x0

    .line 16
    new-array v0, v0, [Ljava/nio/file/LinkOption;

    .line 17
    .line 18
    invoke-interface {p0, v0}, Ljava/nio/file/Path;->toRealPath([Ljava/nio/file/LinkOption;)Ljava/nio/file/Path;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-interface {p0}, Ljava/nio/file/Path;->toFile()Ljava/io/File;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0

    .line 27
    :cond_0
    invoke-virtual {p0}, Ljava/io/File;->getCanonicalFile()Ljava/io/File;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0
.end method

.method public static getCanonicalPath(Ljava/io/File;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-boolean v0, Lorg/bytedeco/javacpp/Loader;->WINDOWS:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const/4 v0, 0x0

    .line 16
    new-array v0, v0, [Ljava/nio/file/LinkOption;

    .line 17
    .line 18
    invoke-interface {p0, v0}, Ljava/nio/file/Path;->toRealPath([Ljava/nio/file/LinkOption;)Ljava/nio/file/Path;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-interface {p0}, Ljava/nio/file/Path;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0

    .line 27
    :cond_0
    invoke-virtual {p0}, Ljava/io/File;->getCanonicalPath()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0
.end method

.method public static getEnclosingClass(Ljava/lang/Class;)Ljava/lang/Class;
    .locals 2

    .line 1
    :goto_0
    invoke-virtual {p0}, Ljava/lang/Class;->getEnclosingClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    const-class v0, Lorg/bytedeco/javacpp/annotation/Properties;

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Ljava/lang/Class;->isAnnotationPresent(Ljava/lang/Class;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto/16 :goto_1

    .line 16
    .line 17
    :cond_0
    const-class v0, Lorg/bytedeco/javacpp/annotation/Platform;

    .line 18
    .line 19
    invoke-virtual {p0, v0}, Ljava/lang/Class;->isAnnotationPresent(Ljava/lang/Class;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0, v0}, Ljava/lang/Class;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Lorg/bytedeco/javacpp/annotation/Platform;

    .line 30
    .line 31
    invoke-interface {v0}, Lorg/bytedeco/javacpp/annotation/Platform;->pragma()[Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    array-length v1, v1

    .line 36
    if-gtz v1, :cond_2

    .line 37
    .line 38
    invoke-interface {v0}, Lorg/bytedeco/javacpp/annotation/Platform;->define()[Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    array-length v1, v1

    .line 43
    if-gtz v1, :cond_2

    .line 44
    .line 45
    invoke-interface {v0}, Lorg/bytedeco/javacpp/annotation/Platform;->exclude()[Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    array-length v1, v1

    .line 50
    if-gtz v1, :cond_2

    .line 51
    .line 52
    invoke-interface {v0}, Lorg/bytedeco/javacpp/annotation/Platform;->include()[Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    array-length v1, v1

    .line 57
    if-gtz v1, :cond_2

    .line 58
    .line 59
    invoke-interface {v0}, Lorg/bytedeco/javacpp/annotation/Platform;->cinclude()[Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    array-length v1, v1

    .line 64
    if-gtz v1, :cond_2

    .line 65
    .line 66
    invoke-interface {v0}, Lorg/bytedeco/javacpp/annotation/Platform;->includepath()[Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    array-length v1, v1

    .line 71
    if-gtz v1, :cond_2

    .line 72
    .line 73
    invoke-interface {v0}, Lorg/bytedeco/javacpp/annotation/Platform;->includeresource()[Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    array-length v1, v1

    .line 78
    if-gtz v1, :cond_2

    .line 79
    .line 80
    invoke-interface {v0}, Lorg/bytedeco/javacpp/annotation/Platform;->compiler()[Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    array-length v1, v1

    .line 85
    if-gtz v1, :cond_2

    .line 86
    .line 87
    invoke-interface {v0}, Lorg/bytedeco/javacpp/annotation/Platform;->linkpath()[Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    array-length v1, v1

    .line 92
    if-gtz v1, :cond_2

    .line 93
    .line 94
    invoke-interface {v0}, Lorg/bytedeco/javacpp/annotation/Platform;->linkresource()[Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    array-length v1, v1

    .line 99
    if-gtz v1, :cond_2

    .line 100
    .line 101
    invoke-interface {v0}, Lorg/bytedeco/javacpp/annotation/Platform;->link()[Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    array-length v1, v1

    .line 106
    if-gtz v1, :cond_2

    .line 107
    .line 108
    invoke-interface {v0}, Lorg/bytedeco/javacpp/annotation/Platform;->frameworkpath()[Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    array-length v1, v1

    .line 113
    if-gtz v1, :cond_2

    .line 114
    .line 115
    invoke-interface {v0}, Lorg/bytedeco/javacpp/annotation/Platform;->framework()[Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    array-length v1, v1

    .line 120
    if-gtz v1, :cond_2

    .line 121
    .line 122
    invoke-interface {v0}, Lorg/bytedeco/javacpp/annotation/Platform;->preloadresource()[Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    array-length v1, v1

    .line 127
    if-gtz v1, :cond_2

    .line 128
    .line 129
    invoke-interface {v0}, Lorg/bytedeco/javacpp/annotation/Platform;->preloadpath()[Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    array-length v1, v1

    .line 134
    if-gtz v1, :cond_2

    .line 135
    .line 136
    invoke-interface {v0}, Lorg/bytedeco/javacpp/annotation/Platform;->preload()[Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    array-length v1, v1

    .line 141
    if-gtz v1, :cond_2

    .line 142
    .line 143
    invoke-interface {v0}, Lorg/bytedeco/javacpp/annotation/Platform;->resourcepath()[Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    array-length v1, v1

    .line 148
    if-gtz v1, :cond_2

    .line 149
    .line 150
    invoke-interface {v0}, Lorg/bytedeco/javacpp/annotation/Platform;->resource()[Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    array-length v1, v1

    .line 155
    if-gtz v1, :cond_2

    .line 156
    .line 157
    invoke-interface {v0}, Lorg/bytedeco/javacpp/annotation/Platform;->library()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 162
    .line 163
    .line 164
    move-result v0

    .line 165
    if-lez v0, :cond_1

    .line 166
    .line 167
    goto :goto_1

    .line 168
    :cond_1
    invoke-virtual {p0}, Ljava/lang/Class;->getEnclosingClass()Ljava/lang/Class;

    .line 169
    .line 170
    .line 171
    move-result-object p0

    .line 172
    goto/16 :goto_0

    .line 173
    .line 174
    :cond_2
    :goto_1
    return-object p0
.end method

.method public static getJavaVM()Lorg/bytedeco/javacpp/Pointer;
    .locals 1

    .line 1
    invoke-static {}, Lorg/bytedeco/javacpp/Loader$Helper;->getJavaVM()Lorg/bytedeco/javacpp/Pointer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static declared-synchronized getLoadedLibraries()Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Lorg/bytedeco/javacpp/Loader;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    new-instance v1, Ljava/util/HashMap;

    .line 5
    .line 6
    sget-object v2, Lorg/bytedeco/javacpp/Loader;->loadedLibraries:Ljava/util/Map;

    .line 7
    .line 8
    invoke-direct {v1, v2}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    .line 11
    monitor-exit v0

    .line 12
    return-object v1

    .line 13
    :catchall_0
    move-exception v1

    .line 14
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 15
    throw v1
.end method

.method public static getPlatform()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/Loader;->PLATFORM:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static getTempDir()Ljava/io/File;
    .locals 6

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/Loader;->tempDir:Ljava/io/File;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    new-instance v0, Ljava/io/File;

    .line 6
    .line 7
    const-string v1, "java.io.tmpdir"

    .line 8
    .line 9
    invoke-static {v1}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    :goto_0
    const/16 v2, 0x3e8

    .line 18
    .line 19
    if-ge v1, v2, :cond_1

    .line 20
    .line 21
    new-instance v2, Ljava/io/File;

    .line 22
    .line 23
    new-instance v3, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    const-string v4, "javacpp"

    .line 26
    .line 27
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 31
    .line 32
    .line 33
    move-result-wide v4

    .line 34
    invoke-virtual {v3, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-direct {v2, v0, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2}, Ljava/io/File;->mkdir()Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    if-eqz v3, :cond_0

    .line 49
    .line 50
    sput-object v2, Lorg/bytedeco/javacpp/Loader;->tempDir:Ljava/io/File;

    .line 51
    .line 52
    invoke-virtual {v2}, Ljava/io/File;->deleteOnExit()V

    .line 53
    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    :goto_1
    sget-object v0, Lorg/bytedeco/javacpp/Loader;->tempDir:Ljava/io/File;

    .line 60
    .line 61
    return-object v0
.end method

.method public static getVersion()Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "org.bytedeco"

    const-string v1, "javacpp"

    invoke-static {v0, v1}, Lorg/bytedeco/javacpp/Loader;->getVersion(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public static getVersion(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const/4 v0, 0x2

    .line 2
    invoke-static {v0}, Lorg/bytedeco/javacpp/Loader;->getCallerClass(I)Ljava/lang/Class;

    move-result-object v0

    invoke-static {p0, p1, v0}, Lorg/bytedeco/javacpp/Loader;->getVersion(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static getVersion(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/String;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    const-string v0, "Unable to close resource : "

    new-instance v1, Ljava/util/Properties;

    invoke-direct {v1}, Ljava/util/Properties;-><init>()V

    .line 4
    invoke-virtual {p2}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object p2

    const-string v2, "META-INF/maven/"

    const-string v3, "/"

    const-string v4, "/pom.properties"

    .line 5
    invoke-static {v2, p0, v3, p1, v4}, LJ3/j;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    .line 6
    invoke-virtual {p2, p0}, Ljava/lang/ClassLoader;->getResourceAsStream(Ljava/lang/String;)Ljava/io/InputStream;

    move-result-object p0

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    .line 7
    :cond_0
    :try_start_0
    new-instance p1, Ljava/io/InputStreamReader;

    invoke-direct {p1, p0}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    invoke-virtual {v1, p1}, Ljava/util/Properties;->load(Ljava/io/Reader;)V
    :try_end_0
    .catch Ljava/lang/NoSuchMethodError; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    .line 8
    :catch_0
    :try_start_1
    invoke-virtual {v1, p0}, Ljava/util/Properties;->load(Ljava/io/InputStream;)V

    .line 9
    :goto_0
    const-string p1, "version"

    invoke-virtual {v1, p1}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 10
    :try_start_2
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_1

    :catch_1
    move-exception p0

    .line 11
    sget-object p2, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p2, p0}, Lorg/bytedeco/javacpp/tools/Logger;->error(Ljava/lang/String;)V

    :goto_1
    return-object p1

    .line 12
    :goto_2
    :try_start_3
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2

    goto :goto_3

    :catch_2
    move-exception p0

    .line 13
    sget-object p2, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p2, p0}, Lorg/bytedeco/javacpp/tools/Logger;->error(Ljava/lang/String;)V

    .line 14
    :goto_3
    throw p1
.end method

.method public static isLoadLibraries()Z
    .locals 3

    .line 1
    const-string v0, "org.bytedeco.javacpp.loadlibraries"

    .line 2
    .line 3
    const-string v1, "true"

    .line 4
    .line 5
    invoke-static {v0, v1}, Ljava/lang/System;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v2, "org.bytedeco.javacpp.loadLibraries"

    .line 14
    .line 15
    invoke-static {v2, v0}, Ljava/lang/System;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_1

    .line 28
    .line 29
    const-string v1, "t"

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-nez v1, :cond_1

    .line 36
    .line 37
    const-string v1, ""

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_0

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    const/4 v0, 0x0

    .line 47
    return v0

    .line 48
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 49
    return v0
.end method

.method public static load()Ljava/lang/String;
    .locals 3

    const/4 v0, 0x2

    .line 15
    invoke-static {v0}, Lorg/bytedeco/javacpp/Loader;->getCallerClass(I)Ljava/lang/Class;

    move-result-object v0

    invoke-static {}, Lorg/bytedeco/javacpp/Loader;->loadProperties()Ljava/util/Properties;

    move-result-object v1

    sget-boolean v2, Lorg/bytedeco/javacpp/Loader;->pathsFirst:Z

    invoke-static {v0, v1, v2}, Lorg/bytedeco/javacpp/Loader;->load(Ljava/lang/Class;Ljava/util/Properties;Z)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public static load(Ljava/lang/Class;)Ljava/lang/String;
    .locals 2

    .line 18
    invoke-static {}, Lorg/bytedeco/javacpp/Loader;->loadProperties()Ljava/util/Properties;

    move-result-object v0

    sget-boolean v1, Lorg/bytedeco/javacpp/Loader;->pathsFirst:Z

    invoke-static {p0, v0, v1}, Lorg/bytedeco/javacpp/Loader;->load(Ljava/lang/Class;Ljava/util/Properties;Z)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static load(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 19
    invoke-static {}, Lorg/bytedeco/javacpp/Loader;->loadProperties()Ljava/util/Properties;

    move-result-object v0

    sget-boolean v1, Lorg/bytedeco/javacpp/Loader;->pathsFirst:Z

    invoke-static {p0, v0, v1, p1}, Lorg/bytedeco/javacpp/Loader;->load(Ljava/lang/Class;Ljava/util/Properties;ZLjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static load(Ljava/lang/Class;Ljava/util/Properties;Z)Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    .line 20
    invoke-static {p0, p1, p2, v0}, Lorg/bytedeco/javacpp/Loader;->load(Ljava/lang/Class;Ljava/util/Properties;ZLjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static load(Ljava/lang/Class;Ljava/util/Properties;ZLjava/lang/String;)Ljava/lang/String;
    .locals 22

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move/from16 v2, p2

    move-object/from16 v3, p3

    .line 21
    invoke-static {}, Lorg/bytedeco/javacpp/Loader;->isLoadLibraries()Z

    move-result v4

    if-eqz v4, :cond_0

    if-nez v0, :cond_1

    :cond_0
    const/16 v17, 0x0

    goto/16 :goto_24

    .line 22
    :cond_1
    const-string v4, "platform.extension"

    invoke-virtual {v1, v4}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const/4 v7, 0x0

    const/4 v8, 0x1

    if-nez v6, :cond_2

    move v6, v8

    goto :goto_0

    :cond_2
    move v6, v7

    :goto_0
    invoke-static {v0, v1, v6}, Lorg/bytedeco/javacpp/Loader;->checkPlatform(Ljava/lang/Class;Ljava/util/Properties;Z)Z

    move-result v6

    const-string v9, "platform"

    if-eqz v6, :cond_2d

    .line 23
    invoke-static {v0}, Lorg/bytedeco/javacpp/Loader;->getEnclosingClass(Ljava/lang/Class;)Ljava/lang/Class;

    move-result-object v6

    .line 24
    invoke-static {v6, v1, v8}, Lorg/bytedeco/javacpp/Loader;->loadProperties(Ljava/lang/Class;Ljava/util/Properties;Z)Lorg/bytedeco/javacpp/ClassProperties;

    move-result-object v10

    .line 25
    const-string v11, "global"

    invoke-virtual {v10, v11}, Lorg/bytedeco/javacpp/ClassProperties;->get(Ljava/lang/String;)Ljava/util/List;

    move-result-object v11

    .line 26
    invoke-interface {v11}, Ljava/util/List;->isEmpty()Z

    move-result v12

    if-eqz v12, :cond_4

    .line 27
    invoke-virtual {v10}, Lorg/bytedeco/javacpp/ClassProperties;->getInheritedClasses()Ljava/util/List;

    move-result-object v12

    if-eqz v12, :cond_3

    .line 28
    invoke-virtual {v10}, Lorg/bytedeco/javacpp/ClassProperties;->getInheritedClasses()Ljava/util/List;

    move-result-object v12

    invoke-interface {v12}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v12

    :goto_1
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_3

    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/Class;

    .line 29
    invoke-virtual {v13}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v13

    invoke-interface {v11, v13}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 30
    :cond_3
    invoke-virtual {v6}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v12

    invoke-interface {v11, v12}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 31
    :cond_4
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v12

    invoke-interface {v11, v12}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_5

    .line 32
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v11, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 33
    :cond_5
    invoke-interface {v11}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    const-string v12, ": "

    if-eqz v11, :cond_8

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/String;

    .line 34
    :try_start_0
    sget-object v13, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    invoke-virtual {v13}, Lorg/bytedeco/javacpp/tools/Logger;->isDebugEnabled()Z

    move-result v14

    if-eqz v14, :cond_6

    .line 35
    new-instance v14, Ljava/lang/StringBuilder;

    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    const-string v15, "Loading class "

    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v13, v14}, Lorg/bytedeco/javacpp/tools/Logger;->debug(Ljava/lang/String;)V

    goto :goto_3

    :catch_0
    move-exception v0

    goto :goto_4

    .line 36
    :cond_6
    :goto_3
    invoke-virtual {v6}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v13

    invoke-static {v11, v8, v13}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    .line 37
    :goto_4
    sget-object v1, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Logger;->isDebugEnabled()Z

    move-result v2

    if-eqz v2, :cond_7

    .line 38
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Failed to load class "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Logger;->debug(Ljava/lang/String;)V

    .line 39
    :cond_7
    new-instance v1, Ljava/lang/NoClassDefFoundError;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/NoClassDefFoundError;-><init>(Ljava/lang/String;)V

    .line 40
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 41
    throw v1

    .line 42
    :cond_8
    :try_start_1
    sget-boolean v0, Lorg/bytedeco/javacpp/Loader;->cacheLibraries:Z

    if-eqz v0, :cond_9

    sget-boolean v0, Lorg/bytedeco/javacpp/Loader;->findLibraries:Z

    if-eqz v0, :cond_9

    invoke-static {}, Lorg/bytedeco/javacpp/Loader;->getCacheDir()Ljava/io/File;

    move-result-object v0

    invoke-virtual {v0}, Ljava/io/File;->toString()Ljava/lang/String;

    move-result-object v0
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_5

    :cond_9
    const/4 v0, 0x0

    :goto_5
    move-object v11, v0

    goto :goto_6

    :catch_1
    const/4 v11, 0x0

    .line 43
    :goto_6
    new-instance v13, Ljava/util/ArrayList;

    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 44
    new-instance v14, Ljava/util/ArrayList;

    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 45
    new-instance v15, Ljava/util/ArrayList;

    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 46
    const-string v0, "platform.preload"

    invoke-virtual {v10, v0}, Lorg/bytedeco/javacpp/ClassProperties;->get(Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v13, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 47
    const-string v0, "platform.link"

    invoke-virtual {v10, v0}, Lorg/bytedeco/javacpp/ClassProperties;->get(Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v13, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 48
    invoke-virtual {v13}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v16

    const/4 v5, 0x0

    const/16 v17, 0x0

    :goto_7
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_10

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    move/from16 v18, v8

    .line 49
    :try_start_2
    const-string v8, "!"

    invoke-virtual {v0, v8}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v8
    :try_end_2
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_2 .. :try_end_2} :catch_4

    if-eqz v8, :cond_a

    .line 50
    :try_start_3
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v8

    add-int/lit8 v8, v8, -0x1

    invoke-virtual {v0, v7, v8}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0
    :try_end_3
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_3 .. :try_end_3} :catch_2

    move/from16 v8, v18

    goto :goto_8

    :catch_2
    move-exception v0

    move-object v5, v0

    goto/16 :goto_d

    :cond_a
    move v8, v7

    .line 51
    :goto_8
    :try_start_4
    sget-object v7, Lorg/bytedeco/javacpp/Loader;->foundLibraries:Ljava/util/Map;

    invoke-interface {v7, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, [Ljava/net/URL;
    :try_end_4
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_4 .. :try_end_4} :catch_4

    if-nez v7, :cond_b

    .line 52
    :try_start_5
    sget-boolean v20, Lorg/bytedeco/javacpp/Loader;->findLibraries:Z

    if-eqz v20, :cond_b

    move-object/from16 p0, v7

    .line 53
    sget-object v7, Lorg/bytedeco/javacpp/Loader;->foundLibraries:Ljava/util/Map;

    move/from16 v20, v8

    invoke-static {v6, v10, v0, v2}, Lorg/bytedeco/javacpp/Loader;->findLibrary(Ljava/lang/Class;Lorg/bytedeco/javacpp/ClassProperties;Ljava/lang/String;Z)[Ljava/net/URL;

    move-result-object v8

    invoke-interface {v7, v0, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_9

    :cond_b
    move-object/from16 p0, v7

    move/from16 v20, v8

    move-object/from16 v8, p0

    :goto_9
    if-eqz p0, :cond_d

    .line 54
    array-length v7, v8
    :try_end_5
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_5 .. :try_end_5} :catch_2

    if-lez v7, :cond_c

    goto :goto_a

    :cond_c
    move-object/from16 v7, v17

    goto :goto_b

    .line 55
    :cond_d
    :goto_a
    :try_start_6
    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    move-result v7

    new-array v7, v7, [Ljava/lang/String;

    invoke-virtual {v14, v7}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v7

    check-cast v7, [Ljava/lang/String;

    invoke-static {v6, v8, v0, v7}, Lorg/bytedeco/javacpp/Loader;->loadLibrary(Ljava/lang/Class;[Ljava/net/URL;Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7
    :try_end_6
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_6 .. :try_end_6} :catch_4

    :goto_b
    if-eqz v7, :cond_e

    .line 56
    :try_start_7
    new-instance v8, Ljava/io/File;

    invoke-direct {v8, v7}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8}, Ljava/io/File;->exists()Z

    move-result v8

    if-eqz v8, :cond_e

    .line 57
    invoke-virtual {v14, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    if-eqz v20, :cond_e

    .line 58
    invoke-virtual {v15, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_7
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_7 .. :try_end_7} :catch_2

    :cond_e
    if-eqz v11, :cond_f

    if-eqz v7, :cond_f

    .line 59
    :try_start_8
    invoke-virtual {v7, v11}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v8
    :try_end_8
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_8 .. :try_end_8} :catch_4

    if-eqz v8, :cond_f

    move-object/from16 p0, v13

    const/4 v8, 0x0

    .line 60
    :try_start_9
    new-array v13, v8, [Ljava/lang/String;

    invoke-static {v7, v10, v0, v13}, Lorg/bytedeco/javacpp/Loader;->createLibraryLink(Ljava/lang/String;Lorg/bytedeco/javacpp/ClassProperties;Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;
    :try_end_9
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_9 .. :try_end_9} :catch_3

    goto :goto_e

    :catch_3
    move-exception v0

    :goto_c
    move-object v5, v0

    goto :goto_e

    :cond_f
    :goto_d
    move-object/from16 p0, v13

    goto :goto_e

    :catch_4
    move-exception v0

    move-object/from16 p0, v13

    goto :goto_c

    :goto_e
    move-object/from16 v13, p0

    move/from16 v8, v18

    const/4 v7, 0x0

    goto/16 :goto_7

    :cond_10
    move/from16 v18, v8

    move-object/from16 p0, v13

    .line 61
    const-string v0, "platform.executable"

    invoke-virtual {v10, v0}, Lorg/bytedeco/javacpp/ClassProperties;->get(Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    .line 62
    new-instance v7, Ljava/util/LinkedHashMap;

    invoke-direct {v7}, Ljava/util/LinkedHashMap;-><init>()V

    .line 63
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v8

    if-nez v8, :cond_12

    if-nez v3, :cond_11

    goto :goto_f

    .line 64
    :cond_11
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "executable specified for class which does not have any executables"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 65
    :cond_12
    :goto_f
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v8

    const-string v13, "#"

    if-lez v8, :cond_21

    .line 66
    invoke-virtual {v10, v9}, Lorg/bytedeco/javacpp/ClassProperties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 67
    invoke-virtual {v10, v4}, Lorg/bytedeco/javacpp/ClassProperties;->get(Ljava/lang/String;)Ljava/util/List;

    move-result-object v2

    const/4 v8, 0x0

    new-array v4, v8, [Ljava/lang/String;

    invoke-interface {v2, v4}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [Ljava/lang/String;

    .line 68
    const-string v4, "platform.executable.prefix"

    const-string v5, ""

    invoke-virtual {v10, v4, v5}, Lorg/bytedeco/javacpp/ClassProperties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    .line 69
    const-string v9, "platform.executable.suffix"

    invoke-virtual {v10, v9, v5}, Lorg/bytedeco/javacpp/ClassProperties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    .line 70
    invoke-static {v4}, LG3/f;->c(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    .line 71
    invoke-interface {v0, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/String;

    .line 72
    invoke-static {v11, v14, v9}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    .line 73
    const-string v11, "platform.library.path"

    invoke-virtual {v10, v11, v5}, Lorg/bytedeco/javacpp/ClassProperties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    .line 74
    :try_start_a
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    move-result v14

    if-lez v14, :cond_15

    .line 75
    invoke-virtual/range {p0 .. p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v14

    :goto_10
    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    move-result v15

    if-eqz v15, :cond_15

    invoke-interface {v14}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Ljava/lang/String;

    move-object/from16 p0, v5

    move/from16 v5, v18

    .line 76
    invoke-static {v6, v10, v15, v5}, Lorg/bytedeco/javacpp/Loader;->findLibrary(Ljava/lang/Class;Lorg/bytedeco/javacpp/ClassProperties;Ljava/lang/String;Z)[Ljava/net/URL;

    move-result-object v15

    .line 77
    array-length v5, v15

    move-object/from16 v20, v0

    const/4 v0, 0x0

    :goto_11
    if-ge v0, v5, :cond_14

    aget-object v21, v15, v0

    move/from16 p1, v0

    .line 78
    invoke-static/range {v21 .. v21}, Lorg/bytedeco/javacpp/Loader;->cacheResource(Ljava/net/URL;)Ljava/io/File;

    move-result-object v0

    if-eqz v0, :cond_13

    const/4 v5, 0x1

    .line 79
    invoke-virtual {v0, v5}, Ljava/io/File;->setExecutable(Z)Z

    goto :goto_12

    :catch_5
    move-exception v0

    goto/16 :goto_1a

    :cond_13
    move/from16 v21, v5

    add-int/lit8 v0, p1, 0x1

    goto :goto_11

    :cond_14
    :goto_12
    move-object/from16 v5, p0

    move-object/from16 v0, v20

    const/16 v18, 0x1

    goto :goto_10

    :cond_15
    move-object/from16 v20, v0

    move-object/from16 p0, v5

    .line 80
    invoke-interface/range {v20 .. v20}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_13
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_1e

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    .line 81
    invoke-virtual {v5, v13}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v10

    .line 82
    new-instance v14, Ljava/lang/StringBuilder;

    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v14, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v19, 0x0

    aget-object v15, v10, v19

    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    .line 83
    array-length v14, v10

    const/4 v15, 0x1

    if-le v14, v15, :cond_16

    new-instance v14, Ljava/lang/StringBuilder;

    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v14, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    aget-object v10, v10, v15

    invoke-virtual {v14, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    goto :goto_14

    :cond_16
    move-object/from16 v10, v17

    .line 84
    :goto_14
    array-length v14, v2

    const/16 v18, 0x1

    add-int/lit8 v14, v14, -0x1

    :goto_15
    const/4 v15, -0x1

    if-lt v14, v15, :cond_1d

    if-ltz v14, :cond_17

    .line 85
    aget-object v16, v2, v14

    goto :goto_16

    :cond_17
    move-object/from16 v16, p0

    .line 86
    :goto_16
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    move-result v20
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_5
    .catch Ljava/lang/NoSuchFieldException; {:try_start_a .. :try_end_a} :catch_5
    .catch Ljava/lang/IllegalAccessException; {:try_start_a .. :try_end_a} :catch_5

    const-string v15, "/"

    move-object/from16 p1, v0

    if-lez v20, :cond_18

    :try_start_b
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    move-object/from16 p2, v1

    goto :goto_18

    :cond_18
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 p2, v1

    if-nez v16, :cond_19

    move-object/from16 v1, p0

    goto :goto_17

    :cond_19
    move-object/from16 v1, v16

    :goto_17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 87
    :goto_18
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v6, v0}, Lorg/bytedeco/javacpp/Loader;->findResource(Ljava/lang/Class;Ljava/lang/String;)Ljava/net/URL;

    move-result-object v0

    if-eqz v0, :cond_1c

    if-eqz v10, :cond_1b

    .line 88
    new-instance v1, Ljava/net/URL;

    new-instance v15, Ljava/lang/StringBuilder;

    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v15, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 89
    invoke-virtual {v1}, Ljava/net/URL;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, v13}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_1a

    .line 90
    const-class v0, Ljava/net/URL;

    const-string v15, "ref"

    invoke-virtual {v0, v15}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    const/4 v15, 0x1

    .line 91
    invoke-virtual {v0, v15}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 92
    invoke-virtual {v0, v1, v10}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_1a
    move-object v0, v1

    .line 93
    :cond_1b
    invoke-static {v0}, Lorg/bytedeco/javacpp/Loader;->cacheResource(Ljava/net/URL;)Ljava/io/File;

    move-result-object v0

    if-eqz v0, :cond_1c

    const/4 v15, 0x1

    .line 94
    invoke-virtual {v0, v15}, Ljava/io/File;->setExecutable(Z)Z

    .line 95
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v7, v5, v0}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_b
    .catch Ljava/io/IOException; {:try_start_b .. :try_end_b} :catch_5
    .catch Ljava/lang/NoSuchFieldException; {:try_start_b .. :try_end_b} :catch_5
    .catch Ljava/lang/IllegalAccessException; {:try_start_b .. :try_end_b} :catch_5

    goto :goto_19

    :cond_1c
    const/4 v15, 0x1

    add-int/lit8 v14, v14, -0x1

    move-object/from16 v0, p1

    move-object/from16 v1, p2

    goto/16 :goto_15

    :cond_1d
    move-object/from16 p1, v0

    move-object/from16 p2, v1

    const/4 v15, 0x1

    :goto_19
    move-object/from16 v0, p1

    move-object/from16 v1, p2

    goto/16 :goto_13

    .line 96
    :goto_1a
    sget-object v1, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v4, "Could not extract executable "

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Lorg/bytedeco/javacpp/tools/Logger;->error(Ljava/lang/String;)V

    :cond_1e
    if-eqz v3, :cond_1f

    .line 97
    invoke-virtual {v7, v3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v5, v0

    check-cast v5, Ljava/lang/String;

    goto :goto_1b

    .line 98
    :cond_1f
    invoke-virtual {v7}, Ljava/util/AbstractMap;->size()I

    move-result v0

    if-lez v0, :cond_20

    invoke-virtual {v7}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v5, v0

    check-cast v5, Ljava/lang/String;

    goto :goto_1b

    :cond_20
    move-object/from16 v5, v17

    :goto_1b
    return-object v5

    :cond_21
    const/16 v16, -0x1

    move/from16 v3, v16

    .line 99
    :goto_1c
    :try_start_c
    const-string v0, "platform.library"

    invoke-virtual {v10, v0}, Lorg/bytedeco/javacpp/ClassProperties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-ltz v3, :cond_22

    .line 100
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_1d

    :catch_6
    move-exception v0

    goto :goto_22

    .line 101
    :cond_22
    :goto_1d
    sget-object v4, Lorg/bytedeco/javacpp/Loader;->foundLibraries:Ljava/util/Map;

    invoke-interface {v4, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, [Ljava/net/URL;

    if-nez v4, :cond_23

    .line 102
    sget-boolean v7, Lorg/bytedeco/javacpp/Loader;->findLibraries:Z

    if-eqz v7, :cond_23

    .line 103
    sget-object v7, Lorg/bytedeco/javacpp/Loader;->foundLibraries:Ljava/util/Map;

    invoke-static {v6, v10, v0, v2}, Lorg/bytedeco/javacpp/Loader;->findLibrary(Ljava/lang/Class;Lorg/bytedeco/javacpp/ClassProperties;Ljava/lang/String;Z)[Ljava/net/URL;

    move-result-object v8

    invoke-interface {v7, v0, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1e

    :cond_23
    move-object v8, v4

    :goto_1e
    if-eqz v4, :cond_25

    .line 104
    array-length v4, v8

    if-lez v4, :cond_24

    goto :goto_1f

    :cond_24
    move-object/from16 v4, v17

    goto :goto_20

    .line 105
    :cond_25
    :goto_1f
    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    move-result v4

    new-array v4, v4, [Ljava/lang/String;

    invoke-virtual {v14, v4}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v4

    check-cast v4, [Ljava/lang/String;

    invoke-static {v6, v8, v0, v4}, Lorg/bytedeco/javacpp/Loader;->loadLibrary(Ljava/lang/Class;[Ljava/net/URL;Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    :goto_20
    if-eqz v11, :cond_26

    if-eqz v4, :cond_26

    .line 106
    invoke-virtual {v4, v11}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_26

    const/4 v8, 0x0

    .line 107
    new-array v7, v8, [Ljava/lang/String;

    invoke-static {v4, v10, v0, v7}, Lorg/bytedeco/javacpp/Loader;->createLibraryLink(Ljava/lang/String;Lorg/bytedeco/javacpp/ClassProperties;Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;

    .line 108
    :cond_26
    invoke-virtual {v15}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_21
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_27

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    .line 109
    invoke-static {v7}, Lorg/bytedeco/javacpp/Loader;->loadGlobal(Ljava/lang/String;)V
    :try_end_c
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_c .. :try_end_c} :catch_6

    goto :goto_21

    :cond_27
    return-object v4

    :goto_22
    move-object v4, v0

    :goto_23
    if-eqz v4, :cond_2a

    .line 110
    instance-of v7, v4, Ljava/lang/UnsatisfiedLinkError;

    if-eqz v7, :cond_28

    .line 111
    invoke-virtual {v4}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v7

    const-string v8, "already loaded in another classloader"

    invoke-virtual {v7, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v7

    if-eqz v7, :cond_28

    add-int/lit8 v3, v3, 0x1

    goto/16 :goto_1c

    .line 112
    :cond_28
    invoke-virtual {v4}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v7

    if-eq v7, v4, :cond_29

    invoke-virtual {v4}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    goto :goto_23

    :cond_29
    move-object/from16 v4, v17

    goto :goto_23

    :cond_2a
    if-eqz v5, :cond_2b

    .line 113
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v2

    if-nez v2, :cond_2b

    .line 114
    invoke-virtual {v0, v5}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    :cond_2b
    const/4 v8, 0x0

    .line 115
    invoke-static {v6, v1, v8}, Lorg/bytedeco/javacpp/Loader;->checkPlatform(Ljava/lang/Class;Ljava/util/Properties;Z)Z

    move-result v1

    if-nez v1, :cond_2c

    return-object v17

    .line 116
    :cond_2c
    throw v0

    .line 117
    :cond_2d
    new-instance v2, Ljava/lang/UnsatisfiedLinkError;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Platform \""

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v9}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\" not supported by "

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Ljava/lang/UnsatisfiedLinkError;-><init>(Ljava/lang/String;)V

    throw v2

    :goto_24
    return-object v17
.end method

.method public static load(Z)Ljava/lang/String;
    .locals 2

    const/4 v0, 0x2

    .line 16
    invoke-static {v0}, Lorg/bytedeco/javacpp/Loader;->getCallerClass(I)Ljava/lang/Class;

    move-result-object v0

    .line 17
    invoke-static {}, Lorg/bytedeco/javacpp/Loader;->loadProperties()Ljava/util/Properties;

    move-result-object v1

    invoke-static {v0, v1, p0}, Lorg/bytedeco/javacpp/Loader;->load(Ljava/lang/Class;Ljava/util/Properties;Z)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static varargs load([Ljava/lang/Class;)[Ljava/lang/String;
    .locals 1

    const/4 v0, 0x1

    .line 1
    invoke-static {p0, v0}, Lorg/bytedeco/javacpp/Loader;->load([Ljava/lang/Class;Z)[Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static load([Ljava/lang/Class;Z)[Ljava/lang/String;
    .locals 9

    .line 2
    array-length v0, p0

    new-array v0, v0, [Ljava/lang/String;

    .line 3
    invoke-static {}, Lorg/bytedeco/javacpp/Loader;->loadProperties()Ljava/util/Properties;

    move-result-object v1

    const/4 v2, 0x0

    move v3, v2

    .line 4
    :goto_0
    array-length v4, p0

    if-ge v3, v4, :cond_5

    .line 5
    aget-object v4, p0, v3

    .line 6
    invoke-static {v4}, Lorg/bytedeco/javacpp/Loader;->getEnclosingClass(Ljava/lang/Class;)Ljava/lang/Class;

    move-result-object v5

    if-eq v5, v4, :cond_0

    goto :goto_3

    .line 7
    :cond_0
    invoke-static {v4, v1, v2}, Lorg/bytedeco/javacpp/Loader;->loadProperties(Ljava/lang/Class;Ljava/util/Properties;Z)Lorg/bytedeco/javacpp/ClassProperties;

    move-result-object v5

    .line 8
    invoke-virtual {v5}, Lorg/bytedeco/javacpp/ClassProperties;->isLoaded()Z

    move-result v5

    if-nez v5, :cond_1

    goto :goto_3

    :cond_1
    const/4 v5, 0x1

    .line 9
    invoke-static {v4, v1, v5}, Lorg/bytedeco/javacpp/Loader;->loadProperties(Ljava/lang/Class;Ljava/util/Properties;Z)Lorg/bytedeco/javacpp/ClassProperties;

    move-result-object v5

    .line 10
    invoke-virtual {v5}, Lorg/bytedeco/javacpp/ClassProperties;->isLoaded()Z

    move-result v5

    if-nez v5, :cond_2

    if-eqz p1, :cond_4

    .line 11
    sget-object v5, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v7, "Could not load platform properties for "

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v5, v4}, Lorg/bytedeco/javacpp/tools/Logger;->warn(Ljava/lang/String;)V

    goto :goto_3

    :cond_2
    if-eqz p1, :cond_3

    .line 12
    :try_start_0
    sget-object v5, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "Loading "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Lorg/bytedeco/javacpp/tools/Logger;->info(Ljava/lang/String;)V

    goto :goto_1

    :catch_0
    move-exception v5

    goto :goto_2

    .line 13
    :cond_3
    :goto_1
    invoke-static {v4}, Lorg/bytedeco/javacpp/Loader;->load(Ljava/lang/Class;)Ljava/lang/String;

    move-result-object v5

    aput-object v5, v0, v3
    :try_end_0
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/NoClassDefFoundError; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_3

    :goto_2
    if-eqz p1, :cond_4

    .line 14
    sget-object v6, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    new-instance v7, Ljava/lang/StringBuilder;

    const-string v8, "Could not load "

    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v4, ": "

    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v6, v4}, Lorg/bytedeco/javacpp/tools/Logger;->warn(Ljava/lang/String;)V

    :cond_4
    :goto_3
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_5
    return-object v0
.end method

.method public static loadGlobal(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lorg/bytedeco/javacpp/Loader$Helper;->loadGlobal(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static varargs loadLibrary(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/String;",
            ")",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 2
    :try_start_0
    invoke-static {p0, p1}, Lorg/bytedeco/javacpp/Loader;->findResources(Ljava/lang/Class;Ljava/lang/String;)[Ljava/net/URL;

    move-result-object p0

    invoke-static {p0, p1, p2}, Lorg/bytedeco/javacpp/Loader;->loadLibrary([Ljava/net/URL;Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p0

    .line 3
    new-instance p1, Ljava/lang/RuntimeException;

    invoke-direct {p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw p1
.end method

.method public static varargs declared-synchronized loadLibrary(Ljava/lang/Class;[Ljava/net/URL;Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;
    .locals 22
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;[",
            "Ljava/net/URL;",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/String;",
            ")",
            "Ljava/lang/String;"
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v0, p2

    move-object/from16 v2, p3

    const-class v3, Lorg/bytedeco/javacpp/Loader;

    monitor-enter v3

    .line 5
    :try_start_0
    invoke-static {}, Lorg/bytedeco/javacpp/Loader;->isLoadLibraries()Z

    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v5, 0x0

    if-nez v4, :cond_0

    .line 6
    monitor-exit v3

    return-object v5

    .line 7
    :cond_0
    :try_start_1
    const-string v4, ":"

    invoke-virtual {v0, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v4

    const/4 v6, 0x1

    const/4 v7, 0x0

    if-eqz v4, :cond_1

    .line 8
    invoke-virtual {v0, v6}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_1f

    .line 9
    :cond_1
    const-string v4, ":"

    invoke-virtual {v0, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_2

    .line 10
    const-string v4, ":"

    invoke-virtual {v0, v4}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result v4

    invoke-virtual {v0, v7, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    .line 11
    :cond_2
    :goto_0
    const-string v4, "!"

    invoke-virtual {v0, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_3

    .line 12
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v4

    sub-int/2addr v4, v6

    invoke-virtual {v0, v7, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    move v8, v6

    :goto_1
    move-object v4, v0

    goto :goto_2

    :cond_3
    move v8, v7

    goto :goto_1

    .line 13
    :goto_2
    const-string v0, "#"

    invoke-virtual {v4, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v0

    .line 14
    aget-object v9, v0, v7

    .line 15
    array-length v10, v0

    if-le v10, v6, :cond_4

    aget-object v10, v0, v6

    invoke-virtual {v10}, Ljava/lang/String;->length()I

    move-result v10

    if-lez v10, :cond_4

    .line 16
    aget-object v9, v0, v6

    .line 17
    :cond_4
    sget-object v0, Lorg/bytedeco/javacpp/Loader;->loadedLibraries:Ljava/util/Map;

    invoke-interface {v0, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v10, v0

    check-cast v10, Ljava/lang/String;

    .line 18
    sget-object v0, Lorg/bytedeco/javacpp/Loader;->classStack:Ljava/lang/ThreadLocal;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Deque;

    invoke-interface {v0, v1}, Ljava/util/Deque;->push(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz p1, :cond_5

    move-object/from16 v11, p1

    goto :goto_3

    .line 19
    :cond_5
    :try_start_2
    new-array v0, v7, [Ljava/net/URL;

    move-object v11, v0

    :goto_3
    array-length v12, v11
    :try_end_2
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_2 .. :try_end_2} :catch_16
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_15
    .catch Ljava/net/URISyntaxException; {:try_start_2 .. :try_end_2} :catch_15
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    move-object v14, v5

    move v13, v7

    :goto_4
    if-ge v13, v12, :cond_17

    :try_start_3
    aget-object v0, v11, v13

    .line 20
    invoke-virtual {v0}, Ljava/net/URL;->toURI()Ljava/net/URI;

    move-result-object v15
    :try_end_3
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_3 .. :try_end_3} :catch_0
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/net/URISyntaxException; {:try_start_3 .. :try_end_3} :catch_2
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    move-object/from16 v16, v5

    .line 21
    :try_start_4
    new-instance v5, Ljava/io/File;

    invoke-direct {v5, v15}, Ljava/io/File;-><init>(Ljava/net/URI;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    move/from16 v20, v8

    move-object/from16 v21, v10

    goto/16 :goto_13

    :catchall_1
    move-exception v0

    goto/16 :goto_1e

    :catch_0
    move-exception v0

    move-object v5, v14

    goto/16 :goto_1d

    .line 22
    :catch_1
    :try_start_5
    sget-boolean v5, Lorg/bytedeco/javacpp/Loader;->cacheLibraries:Z

    if-eqz v5, :cond_6

    invoke-static {v0, v10}, Lorg/bytedeco/javacpp/Loader;->cacheResource(Ljava/net/URL;Ljava/lang/String;)Ljava/io/File;

    move-result-object v0
    :try_end_5
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_5 .. :try_end_5} :catch_0
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_2
    .catch Ljava/net/URISyntaxException; {:try_start_5 .. :try_end_5} :catch_2
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    goto :goto_5

    :catch_2
    move-exception v0

    move-object v5, v14

    goto/16 :goto_1c

    :cond_6
    move-object/from16 v0, v16

    :goto_5
    if-eqz v0, :cond_7

    move/from16 v18, v7

    goto :goto_6

    .line 23
    :cond_7
    :try_start_6
    new-instance v0, Ljava/io/File;

    new-instance v5, Ljava/net/URI;

    invoke-virtual {v15}, Ljava/net/URI;->toString()Ljava/lang/String;

    move-result-object v6
    :try_end_6
    .catch Ljava/lang/IllegalArgumentException; {:try_start_6 .. :try_end_6} :catch_5
    .catch Ljava/net/URISyntaxException; {:try_start_6 .. :try_end_6} :catch_5
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_4
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    move/from16 v18, v7

    :try_start_7
    const-string v7, "#"

    invoke-virtual {v6, v7}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v6

    aget-object v6, v6, v18

    invoke-direct {v5, v6}, Ljava/net/URI;-><init>(Ljava/lang/String;)V

    invoke-direct {v0, v5}, Ljava/io/File;-><init>(Ljava/net/URI;)V
    :try_end_7
    .catch Ljava/lang/IllegalArgumentException; {:try_start_7 .. :try_end_7} :catch_6
    .catch Ljava/net/URISyntaxException; {:try_start_7 .. :try_end_7} :catch_6
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_3
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    goto :goto_6

    :catch_3
    move-exception v0

    goto :goto_7

    :catch_4
    move-exception v0

    move/from16 v18, v7

    goto :goto_7

    :catch_5
    move/from16 v18, v7

    .line 24
    :catch_6
    :try_start_8
    invoke-virtual {v15}, Ljava/net/URI;->getPath()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_8

    .line 25
    new-instance v0, Ljava/io/File;

    invoke-virtual {v15}, Ljava/net/URI;->getPath()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v0, v5}, Ljava/io/File;-><init>(Ljava/lang/String;)V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_3
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_8 .. :try_end_8} :catch_0
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    goto :goto_6

    :cond_8
    move-object/from16 v0, v16

    :goto_6
    move-object v5, v0

    goto :goto_8

    .line 26
    :goto_7
    :try_start_9
    sget-object v5, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    invoke-virtual {v5}, Lorg/bytedeco/javacpp/tools/Logger;->isDebugEnabled()Z

    move-result v6

    if-eqz v6, :cond_9

    .line 27
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "Failed to access "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v7, ": "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v5, v0}, Lorg/bytedeco/javacpp/tools/Logger;->debug(Ljava/lang/String;)V

    :cond_9
    move-object/from16 v5, v16

    :goto_8
    if-eqz v5, :cond_10

    if-eqz v2, :cond_10

    .line 28
    invoke-virtual {v5}, Ljava/io/File;->getParentFile()Ljava/io/File;

    move-result-object v6

    .line 29
    array-length v7, v2

    move/from16 v15, v18

    :goto_9
    if-ge v15, v7, :cond_10

    aget-object v0, v2, v15

    .line 30
    new-instance v2, Ljava/io/File;

    invoke-direct {v2, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 31
    invoke-virtual {v2}, Ljava/io/File;->getParentFile()Ljava/io/File;

    move-result-object v0

    .line 32
    sget-boolean v19, Lorg/bytedeco/javacpp/Loader;->canCreateSymbolicLink:Z

    if-eqz v19, :cond_c

    if-eqz v0, :cond_c

    invoke-virtual {v0, v6}, Ljava/io/File;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_c

    move-object/from16 p1, v5

    .line 33
    new-instance v5, Ljava/io/File;

    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v5, v6, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V
    :try_end_9
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_9 .. :try_end_9} :catch_0
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_2
    .catch Ljava/net/URISyntaxException; {:try_start_9 .. :try_end_9} :catch_2
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 34
    :try_start_a
    invoke-virtual {v5}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    move-result-object v0

    invoke-interface {v0}, Ljava/nio/file/Path;->normalize()Ljava/nio/file/Path;

    move-result-object v0

    .line 35
    invoke-virtual {v2}, Ljava/io/File;->toPath()Ljava/nio/file/Path;

    move-result-object v19
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_d
    .catch Ljava/lang/RuntimeException; {:try_start_a .. :try_end_a} :catch_d
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_a .. :try_end_a} :catch_0
    .catch Ljava/net/URISyntaxException; {:try_start_a .. :try_end_a} :catch_2
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    move-object/from16 p2, v6

    :try_start_b
    invoke-interface/range {v19 .. v19}, Ljava/nio/file/Path;->normalize()Ljava/nio/file/Path;

    move-result-object v6

    .line 36
    invoke-virtual {v5}, Ljava/io/File;->exists()Z

    move-result v19
    :try_end_b
    .catch Ljava/io/IOException; {:try_start_b .. :try_end_b} :catch_c
    .catch Ljava/lang/RuntimeException; {:try_start_b .. :try_end_b} :catch_c
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_b .. :try_end_b} :catch_0
    .catch Ljava/net/URISyntaxException; {:try_start_b .. :try_end_b} :catch_2
    .catchall {:try_start_b .. :try_end_b} :catchall_1

    if-eqz v19, :cond_a

    :try_start_c
    invoke-static {v0}, Ljava/nio/file/Files;->isSymbolicLink(Ljava/nio/file/Path;)Z

    move-result v19
    :try_end_c
    .catch Ljava/io/IOException; {:try_start_c .. :try_end_c} :catch_8
    .catch Ljava/lang/RuntimeException; {:try_start_c .. :try_end_c} :catch_8
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_c .. :try_end_c} :catch_0
    .catch Ljava/net/URISyntaxException; {:try_start_c .. :try_end_c} :catch_2
    .catchall {:try_start_c .. :try_end_c} :catchall_1

    if-eqz v19, :cond_a

    move/from16 v19, v7

    :try_start_d
    invoke-static {v0}, Ljava/nio/file/Files;->readSymbolicLink(Ljava/nio/file/Path;)Ljava/nio/file/Path;

    move-result-object v7

    invoke-interface {v7, v6}, Ljava/nio/file/Path;->equals(Ljava/lang/Object;)Z

    move-result v7
    :try_end_d
    .catch Ljava/io/IOException; {:try_start_d .. :try_end_d} :catch_7
    .catch Ljava/lang/RuntimeException; {:try_start_d .. :try_end_d} :catch_7
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_d .. :try_end_d} :catch_0
    .catch Ljava/net/URISyntaxException; {:try_start_d .. :try_end_d} :catch_2
    .catchall {:try_start_d .. :try_end_d} :catchall_1

    if-nez v7, :cond_d

    goto :goto_b

    :catch_7
    move-exception v0

    :goto_a
    move/from16 v20, v8

    move-object/from16 v21, v10

    goto/16 :goto_11

    :cond_a
    move/from16 v19, v7

    goto :goto_b

    :catch_8
    move-exception v0

    move/from16 v19, v7

    goto :goto_a

    .line 37
    :goto_b
    :try_start_e
    invoke-interface {v6}, Ljava/nio/file/Path;->isAbsolute()Z

    move-result v7

    if-eqz v7, :cond_d

    invoke-interface {v6, v0}, Ljava/nio/file/Path;->equals(Ljava/lang/Object;)Z

    move-result v7
    :try_end_e
    .catch Ljava/io/IOException; {:try_start_e .. :try_end_e} :catch_b
    .catch Ljava/lang/RuntimeException; {:try_start_e .. :try_end_e} :catch_b
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_e .. :try_end_e} :catch_0
    .catch Ljava/net/URISyntaxException; {:try_start_e .. :try_end_e} :catch_2
    .catchall {:try_start_e .. :try_end_e} :catchall_1

    if-nez v7, :cond_d

    move/from16 v20, v8

    move/from16 v7, v18

    :try_start_f
    new-array v8, v7, [Ljava/nio/file/LinkOption;

    invoke-interface {v6, v8}, Ljava/nio/file/Path;->toRealPath([Ljava/nio/file/LinkOption;)Ljava/nio/file/Path;

    move-result-object v7

    invoke-interface {v7, v0}, Ljava/nio/file/Path;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_e

    .line 38
    sget-object v7, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    invoke-virtual {v7}, Lorg/bytedeco/javacpp/tools/Logger;->isDebugEnabled()Z

    move-result v8

    if-eqz v8, :cond_b

    .line 39
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V
    :try_end_f
    .catch Ljava/io/IOException; {:try_start_f .. :try_end_f} :catch_a
    .catch Ljava/lang/RuntimeException; {:try_start_f .. :try_end_f} :catch_a
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_f .. :try_end_f} :catch_0
    .catch Ljava/net/URISyntaxException; {:try_start_f .. :try_end_f} :catch_2
    .catchall {:try_start_f .. :try_end_f} :catchall_1

    move-object/from16 v21, v10

    :try_start_10
    const-string v10, "Creating symbolic link "

    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v10, " to "

    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Lorg/bytedeco/javacpp/tools/Logger;->debug(Ljava/lang/String;)V

    goto :goto_e

    :catch_9
    move-exception v0

    :goto_c
    const/16 v18, 0x0

    goto :goto_11

    :catch_a
    move-exception v0

    :goto_d
    move-object/from16 v21, v10

    goto :goto_c

    :cond_b
    move-object/from16 v21, v10

    .line 40
    :goto_e
    invoke-virtual {v5}, Ljava/io/File;->delete()Z

    const/4 v7, 0x0

    .line 41
    new-array v8, v7, [Ljava/nio/file/attribute/FileAttribute;

    invoke-static {v0, v6, v8}, Ljava/nio/file/Files;->createSymbolicLink(Ljava/nio/file/Path;Ljava/nio/file/Path;[Ljava/nio/file/attribute/FileAttribute;)Ljava/nio/file/Path;
    :try_end_10
    .catch Ljava/io/IOException; {:try_start_10 .. :try_end_10} :catch_9
    .catch Ljava/lang/RuntimeException; {:try_start_10 .. :try_end_10} :catch_9
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_10 .. :try_end_10} :catch_0
    .catch Ljava/net/URISyntaxException; {:try_start_10 .. :try_end_10} :catch_2
    .catchall {:try_start_10 .. :try_end_10} :catchall_1

    goto :goto_12

    :catch_b
    move-exception v0

    :goto_f
    move/from16 v20, v8

    goto :goto_d

    :catch_c
    move-exception v0

    :goto_10
    move/from16 v19, v7

    goto :goto_f

    :catch_d
    move-exception v0

    move-object/from16 p2, v6

    goto :goto_10

    .line 42
    :goto_11
    :try_start_11
    sput-boolean v18, Lorg/bytedeco/javacpp/Loader;->canCreateSymbolicLink:Z

    .line 43
    sget-object v6, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    invoke-virtual {v6}, Lorg/bytedeco/javacpp/tools/Logger;->isDebugEnabled()Z

    move-result v7

    if-eqz v7, :cond_f

    .line 44
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "Failed to create symbolic link "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v5, " to "

    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ": "

    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v6, v0}, Lorg/bytedeco/javacpp/tools/Logger;->debug(Ljava/lang/String;)V
    :try_end_11
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_11 .. :try_end_11} :catch_0
    .catch Ljava/io/IOException; {:try_start_11 .. :try_end_11} :catch_2
    .catch Ljava/net/URISyntaxException; {:try_start_11 .. :try_end_11} :catch_2
    .catchall {:try_start_11 .. :try_end_11} :catchall_1

    goto :goto_12

    :cond_c
    move-object/from16 p1, v5

    move-object/from16 p2, v6

    move/from16 v19, v7

    :cond_d
    move/from16 v20, v8

    :cond_e
    move-object/from16 v21, v10

    :cond_f
    :goto_12
    add-int/lit8 v15, v15, 0x1

    move-object/from16 v5, p1

    move-object/from16 v6, p2

    move-object/from16 v2, p3

    move/from16 v7, v19

    move/from16 v8, v20

    move-object/from16 v10, v21

    const/16 v18, 0x0

    goto/16 :goto_9

    :cond_10
    move-object/from16 p1, v5

    move/from16 v20, v8

    move-object/from16 v21, v10

    move-object/from16 v5, p1

    :goto_13
    if-eqz v21, :cond_11

    .line 45
    :try_start_12
    sget-object v0, Lorg/bytedeco/javacpp/Loader;->classStack:Ljava/lang/ThreadLocal;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Deque;

    invoke-interface {v0}, Ljava/util/Deque;->pop()Ljava/lang/Object;
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_0

    .line 46
    monitor-exit v3

    return-object v21

    :cond_11
    if-eqz v5, :cond_16

    .line 47
    :try_start_13
    invoke-virtual {v5}, Ljava/io/File;->exists()Z

    move-result v0

    if-eqz v0, :cond_16

    .line 48
    invoke-virtual {v5}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v2
    :try_end_13
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_13 .. :try_end_13} :catch_0
    .catch Ljava/io/IOException; {:try_start_13 .. :try_end_13} :catch_2
    .catch Ljava/net/URISyntaxException; {:try_start_13 .. :try_end_13} :catch_2
    .catchall {:try_start_13 .. :try_end_13} :catchall_1

    .line 49
    :try_start_14
    sget-object v0, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Logger;->isDebugEnabled()Z

    move-result v5

    if-eqz v5, :cond_12

    .line 50
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "Loading "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v5}, Lorg/bytedeco/javacpp/tools/Logger;->debug(Ljava/lang/String;)V

    goto :goto_14

    :catch_e
    move-exception v0

    move-object v14, v0

    goto/16 :goto_17

    .line 51
    :cond_12
    :goto_14
    sget-object v0, Lorg/bytedeco/javacpp/Loader;->loadedLibraries:Ljava/util/Map;

    invoke-interface {v0, v9, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz v1, :cond_14

    .line 52
    const-class v0, Lorg/bytedeco/javacpp/Loader;

    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v5
    :try_end_14
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_14 .. :try_end_14} :catch_e
    .catch Ljava/io/IOException; {:try_start_14 .. :try_end_14} :catch_2
    .catch Ljava/net/URISyntaxException; {:try_start_14 .. :try_end_14} :catch_2
    .catchall {:try_start_14 .. :try_end_14} :catchall_1

    if-eq v0, v5, :cond_14

    .line 53
    :try_start_15
    const-class v0, Ljava/lang/Runtime;

    const-string v5, "load0"

    const-class v6, Ljava/lang/Class;

    const-class v7, Ljava/lang/String;

    filled-new-array {v6, v7}, [Ljava/lang/Class;

    move-result-object v6

    invoke-virtual {v0, v5, v6}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    const/4 v5, 0x1

    .line 54
    invoke-virtual {v0, v5}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 55
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    move-result-object v5

    filled-new-array {v1, v2}, [Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {v0, v5, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_15
    .catch Ljava/lang/IllegalAccessException; {:try_start_15 .. :try_end_15} :catch_10
    .catch Ljava/lang/IllegalArgumentException; {:try_start_15 .. :try_end_15} :catch_10
    .catch Ljava/lang/NoSuchMethodException; {:try_start_15 .. :try_end_15} :catch_10
    .catch Ljava/lang/SecurityException; {:try_start_15 .. :try_end_15} :catch_10
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_15 .. :try_end_15} :catch_f
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_15 .. :try_end_15} :catch_e
    .catch Ljava/io/IOException; {:try_start_15 .. :try_end_15} :catch_2
    .catch Ljava/net/URISyntaxException; {:try_start_15 .. :try_end_15} :catch_2
    .catchall {:try_start_15 .. :try_end_15} :catchall_1

    goto :goto_16

    :catch_f
    move-exception v0

    .line 56
    :try_start_16
    invoke-virtual {v0}, Ljava/lang/reflect/InvocationTargetException;->getTargetException()Ljava/lang/Throwable;

    move-result-object v0

    .line 57
    instance-of v5, v0, Ljava/lang/UnsatisfiedLinkError;

    if-nez v5, :cond_13

    .line 58
    sget-object v5, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "Unable to load the library "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, " within the ClassLoader scope of "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, " because: "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 61
    invoke-virtual {v5, v0}, Lorg/bytedeco/javacpp/tools/Logger;->warn(Ljava/lang/String;)V

    goto :goto_15

    .line 62
    :cond_13
    check-cast v0, Ljava/lang/UnsatisfiedLinkError;

    throw v0

    .line 63
    :catch_10
    sget-object v0, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "Unable to load the library "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, " within the ClassLoader scope of "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    .line 65
    invoke-virtual {v0, v5}, Lorg/bytedeco/javacpp/tools/Logger;->warn(Ljava/lang/String;)V

    .line 66
    :cond_14
    :goto_15
    invoke-static {v2}, Ljava/lang/System;->load(Ljava/lang/String;)V

    :goto_16
    if-eqz v20, :cond_15

    .line 67
    invoke-static {v2}, Lorg/bytedeco/javacpp/Loader;->loadGlobal(Ljava/lang/String;)V
    :try_end_16
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_16 .. :try_end_16} :catch_e
    .catch Ljava/io/IOException; {:try_start_16 .. :try_end_16} :catch_2
    .catch Ljava/net/URISyntaxException; {:try_start_16 .. :try_end_16} :catch_2
    .catchall {:try_start_16 .. :try_end_16} :catchall_1

    .line 68
    :cond_15
    :try_start_17
    sget-object v0, Lorg/bytedeco/javacpp/Loader;->classStack:Ljava/lang/ThreadLocal;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Deque;

    invoke-interface {v0}, Ljava/util/Deque;->pop()Ljava/lang/Object;
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_0

    .line 69
    monitor-exit v3

    return-object v2

    .line 70
    :goto_17
    :try_start_18
    sget-object v0, Lorg/bytedeco/javacpp/Loader;->loadedLibraries:Ljava/util/Map;

    invoke-interface {v0, v9}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    sget-object v0, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Logger;->isDebugEnabled()Z

    move-result v5

    if-eqz v5, :cond_16

    .line 72
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "Failed to load "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ": "

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lorg/bytedeco/javacpp/tools/Logger;->debug(Ljava/lang/String;)V
    :try_end_18
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_18 .. :try_end_18} :catch_0
    .catch Ljava/io/IOException; {:try_start_18 .. :try_end_18} :catch_2
    .catch Ljava/net/URISyntaxException; {:try_start_18 .. :try_end_18} :catch_2
    .catchall {:try_start_18 .. :try_end_18} :catchall_1

    :cond_16
    add-int/lit8 v13, v13, 0x1

    move-object/from16 v2, p3

    move-object/from16 v5, v16

    move/from16 v8, v20

    move-object/from16 v10, v21

    const/4 v6, 0x1

    const/4 v7, 0x0

    goto/16 :goto_4

    :cond_17
    move-object/from16 v16, v5

    move-object/from16 v21, v10

    if-eqz v21, :cond_18

    .line 73
    :try_start_19
    sget-object v0, Lorg/bytedeco/javacpp/Loader;->classStack:Ljava/lang/ThreadLocal;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Deque;

    invoke-interface {v0}, Ljava/util/Deque;->pop()Ljava/lang/Object;
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_0

    .line 74
    monitor-exit v3

    return-object v21

    .line 75
    :cond_18
    :try_start_1a
    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    const-string v2, "#"

    invoke-virtual {v0, v2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_1e

    if-nez v14, :cond_19

    .line 76
    new-instance v0, Ljava/lang/UnsatisfiedLinkError;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Could not find "

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, " in class, module, and library paths."

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/lang/UnsatisfiedLinkError;-><init>(Ljava/lang/String;)V
    :try_end_1a
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_1a .. :try_end_1a} :catch_0
    .catch Ljava/io/IOException; {:try_start_1a .. :try_end_1a} :catch_2
    .catch Ljava/net/URISyntaxException; {:try_start_1a .. :try_end_1a} :catch_2
    .catchall {:try_start_1a .. :try_end_1a} :catchall_1

    move-object v5, v0

    goto :goto_18

    :cond_19
    move-object v5, v14

    .line 77
    :goto_18
    :try_start_1b
    const-string v0, "#"

    invoke-virtual {v4, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v0

    const/4 v7, 0x0

    aget-object v0, v0, v7

    const-string v2, "@"

    invoke-virtual {v0, v2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v0

    aget-object v0, v0, v7

    .line 78
    const-string v2, "!"

    invoke-virtual {v0, v2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_1a

    .line 79
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    const/16 v17, 0x1

    add-int/lit8 v2, v2, -0x1

    invoke-virtual {v0, v7, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    :cond_1a
    move-object v2, v0

    goto :goto_19

    :catch_11
    move-exception v0

    goto/16 :goto_1c

    :catch_12
    move-exception v0

    goto/16 :goto_1d

    .line 80
    :goto_19
    sget-object v0, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Logger;->isDebugEnabled()Z

    move-result v6

    if-eqz v6, :cond_1b

    .line 81
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "Loading library "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0, v6}, Lorg/bytedeco/javacpp/tools/Logger;->debug(Ljava/lang/String;)V

    .line 82
    :cond_1b
    sget-object v0, Lorg/bytedeco/javacpp/Loader;->loadedLibraries:Ljava/util/Map;

    invoke-interface {v0, v9, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz v1, :cond_1d

    .line 83
    const-class v0, Lorg/bytedeco/javacpp/Loader;

    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v6
    :try_end_1b
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_1b .. :try_end_1b} :catch_12
    .catch Ljava/io/IOException; {:try_start_1b .. :try_end_1b} :catch_11
    .catch Ljava/net/URISyntaxException; {:try_start_1b .. :try_end_1b} :catch_11
    .catchall {:try_start_1b .. :try_end_1b} :catchall_1

    if-eq v0, v6, :cond_1d

    .line 84
    :try_start_1c
    const-class v0, Ljava/lang/Runtime;

    const-string v6, "loadLibrary0"

    const-class v7, Ljava/lang/Class;

    const-class v8, Ljava/lang/String;

    filled-new-array {v7, v8}, [Ljava/lang/Class;

    move-result-object v7

    invoke-virtual {v0, v6, v7}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    const/4 v6, 0x1

    .line 85
    invoke-virtual {v0, v6}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 86
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    move-result-object v6

    filled-new-array {v1, v2}, [Ljava/lang/Object;

    move-result-object v7

    invoke-virtual {v0, v6, v7}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1c
    .catch Ljava/lang/IllegalAccessException; {:try_start_1c .. :try_end_1c} :catch_14
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1c .. :try_end_1c} :catch_14
    .catch Ljava/lang/NoSuchMethodException; {:try_start_1c .. :try_end_1c} :catch_14
    .catch Ljava/lang/SecurityException; {:try_start_1c .. :try_end_1c} :catch_14
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_1c .. :try_end_1c} :catch_13
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_1c .. :try_end_1c} :catch_12
    .catch Ljava/io/IOException; {:try_start_1c .. :try_end_1c} :catch_11
    .catch Ljava/net/URISyntaxException; {:try_start_1c .. :try_end_1c} :catch_11
    .catchall {:try_start_1c .. :try_end_1c} :catchall_1

    goto :goto_1b

    :catch_13
    move-exception v0

    .line 87
    :try_start_1d
    invoke-virtual {v0}, Ljava/lang/reflect/InvocationTargetException;->getTargetException()Ljava/lang/Throwable;

    move-result-object v0

    .line 88
    instance-of v6, v0, Ljava/lang/UnsatisfiedLinkError;

    if-nez v6, :cond_1c

    .line 89
    sget-object v6, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "Unable to load the library "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v8, " within the ClassLoader scope of "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " because: "

    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 92
    invoke-virtual {v6, v0}, Lorg/bytedeco/javacpp/tools/Logger;->warn(Ljava/lang/String;)V

    goto :goto_1a

    .line 93
    :cond_1c
    check-cast v0, Ljava/lang/UnsatisfiedLinkError;

    throw v0

    .line 94
    :catch_14
    sget-object v0, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "Unable to load the library "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, " within the ClassLoader scope of "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 96
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Logger;->warn(Ljava/lang/String;)V

    .line 97
    :cond_1d
    :goto_1a
    invoke-static {v2}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V
    :try_end_1d
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_1d .. :try_end_1d} :catch_12
    .catch Ljava/io/IOException; {:try_start_1d .. :try_end_1d} :catch_11
    .catch Ljava/net/URISyntaxException; {:try_start_1d .. :try_end_1d} :catch_11
    .catchall {:try_start_1d .. :try_end_1d} :catchall_1

    .line 98
    :goto_1b
    :try_start_1e
    sget-object v0, Lorg/bytedeco/javacpp/Loader;->classStack:Ljava/lang/ThreadLocal;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Deque;

    invoke-interface {v0}, Ljava/util/Deque;->pop()Ljava/lang/Object;
    :try_end_1e
    .catchall {:try_start_1e .. :try_end_1e} :catchall_0

    .line 99
    monitor-exit v3

    return-object v2

    .line 100
    :cond_1e
    :try_start_1f
    sget-object v0, Lorg/bytedeco/javacpp/Loader;->classStack:Ljava/lang/ThreadLocal;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Deque;

    invoke-interface {v0}, Ljava/util/Deque;->pop()Ljava/lang/Object;
    :try_end_1f
    .catchall {:try_start_1f .. :try_end_1f} :catchall_0

    .line 101
    monitor-exit v3

    return-object v16

    :catch_15
    move-exception v0

    move-object/from16 v16, v5

    goto :goto_1c

    :catch_16
    move-exception v0

    move-object/from16 v16, v5

    goto :goto_1d

    .line 102
    :goto_1c
    :try_start_20
    sget-object v1, Lorg/bytedeco/javacpp/Loader;->loadedLibraries:Ljava/util/Map;

    invoke-interface {v1, v9}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz v5, :cond_1f

    .line 103
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v1

    if-nez v1, :cond_1f

    .line 104
    invoke-virtual {v0, v5}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 105
    :cond_1f
    new-instance v1, Ljava/lang/UnsatisfiedLinkError;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/UnsatisfiedLinkError;-><init>(Ljava/lang/String;)V

    .line 106
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 107
    sget-object v0, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Logger;->isDebugEnabled()Z

    move-result v2

    if-eqz v2, :cond_20

    .line 108
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Failed to extract for "

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, ": "

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lorg/bytedeco/javacpp/tools/Logger;->debug(Ljava/lang/String;)V

    .line 109
    :cond_20
    throw v1

    .line 110
    :goto_1d
    sget-object v1, Lorg/bytedeco/javacpp/Loader;->loadedLibraries:Ljava/util/Map;

    invoke-interface {v1, v9}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz v5, :cond_21

    .line 111
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v1

    if-nez v1, :cond_21

    .line 112
    invoke-virtual {v0, v5}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 113
    :cond_21
    sget-object v1, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Logger;->isDebugEnabled()Z

    move-result v2

    if-eqz v2, :cond_22

    .line 114
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Failed to load for "

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, ": "

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Logger;->debug(Ljava/lang/String;)V

    .line 115
    :cond_22
    throw v0
    :try_end_20
    .catchall {:try_start_20 .. :try_end_20} :catchall_1

    .line 116
    :goto_1e
    :try_start_21
    sget-object v1, Lorg/bytedeco/javacpp/Loader;->classStack:Ljava/lang/ThreadLocal;

    invoke-virtual {v1}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Deque;

    invoke-interface {v1}, Ljava/util/Deque;->pop()Ljava/lang/Object;

    .line 117
    throw v0

    :goto_1f
    monitor-exit v3
    :try_end_21
    .catchall {:try_start_21 .. :try_end_21} :catchall_0

    throw v0
.end method

.method public static varargs loadLibrary(Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    const/4 v0, 0x2

    .line 1
    invoke-static {v0}, Lorg/bytedeco/javacpp/Loader;->getCallerClass(I)Ljava/lang/Class;

    move-result-object v0

    invoke-static {v0, p0, p1}, Lorg/bytedeco/javacpp/Loader;->loadLibrary(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static varargs loadLibrary([Ljava/net/URL;Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    .line 4
    invoke-static {v0, p0, p1, p2}, Lorg/bytedeco/javacpp/Loader;->loadLibrary(Ljava/lang/Class;[Ljava/net/URL;Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static loadProperties()Ljava/util/Properties;
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-static {v0}, Lorg/bytedeco/javacpp/Loader;->loadProperties(Z)Ljava/util/Properties;

    move-result-object v0

    return-object v0
.end method

.method public static loadProperties(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Properties;
    .locals 6

    .line 6
    const-string v0, "Unable to close resource : "

    if-nez p1, :cond_0

    .line 7
    const-string p1, "generic"

    .line 8
    :cond_0
    new-instance v1, Ljava/util/Properties;

    invoke-direct {v1}, Ljava/util/Properties;-><init>()V

    .line 9
    const-string v2, "platform"

    invoke-virtual {v1, v2, p0}, Ljava/util/Properties;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    const-string v2, "platform.path.separator"

    sget-object v3, Ljava/io/File;->pathSeparator:Ljava/lang/String;

    invoke-virtual {v1, v2, v3}, Ljava/util/Properties;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    const-string v2, "/"

    invoke-static {v2}, Ljava/lang/System;->mapLibraryName(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/16 v3, 0x2f

    .line 12
    invoke-virtual {v2, v3}, Ljava/lang/String;->indexOf(I)I

    move-result v3

    const/4 v4, 0x0

    .line 13
    invoke-virtual {v2, v4, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v4

    const-string v5, "platform.library.prefix"

    invoke-virtual {v1, v5, v4}, Ljava/util/Properties;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v3, v3, 0x1

    .line 14
    invoke-virtual {v2, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v2

    const-string v3, "platform.library.suffix"

    invoke-virtual {v1, v3, v2}, Ljava/util/Properties;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "properties/"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, ".properties"

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 16
    const-class v4, Lorg/bytedeco/javacpp/Loader;

    invoke-virtual {v4, v2}, Ljava/lang/Class;->getResourceAsStream(Ljava/lang/String;)Ljava/io/InputStream;

    move-result-object v2

    .line 17
    :try_start_0
    new-instance v5, Ljava/io/InputStreamReader;

    invoke-direct {v5, v2}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    invoke-virtual {v1, v5}, Ljava/util/Properties;->load(Ljava/io/Reader;)V
    :try_end_0
    .catch Ljava/lang/NoSuchMethodError; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p0

    goto/16 :goto_9

    .line 18
    :catch_0
    :try_start_1
    invoke-virtual {v1, v2}, Ljava/util/Properties;->load(Ljava/io/InputStream;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_0
    if-eqz v2, :cond_3

    .line 19
    :try_start_2
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    goto/16 :goto_7

    :catch_1
    move-exception p0

    .line 20
    sget-object p1, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    :goto_1
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Lorg/bytedeco/javacpp/tools/Logger;->error(Ljava/lang/String;)V

    goto/16 :goto_7

    .line 21
    :catch_2
    :try_start_3
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    .line 22
    invoke-virtual {v4, p0}, Ljava/lang/Class;->getResourceAsStream(Ljava/lang/String;)Ljava/io/InputStream;

    move-result-object p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 23
    :try_start_4
    new-instance p1, Ljava/io/InputStreamReader;

    invoke-direct {p1, p0}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    invoke-virtual {v1, p1}, Ljava/util/Properties;->load(Ljava/io/Reader;)V
    :try_end_4
    .catch Ljava/lang/NoSuchMethodError; {:try_start_4 .. :try_end_4} :catch_3
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_6
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception p1

    goto :goto_4

    .line 24
    :catch_3
    :try_start_5
    invoke-virtual {v1, p0}, Ljava/util/Properties;->load(Ljava/io/InputStream;)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_6
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    :goto_2
    if-eqz p0, :cond_2

    .line 25
    :try_start_6
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_4
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    goto :goto_6

    :catch_4
    move-exception p0

    .line 26
    :try_start_7
    sget-object p1, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    :goto_3
    invoke-virtual {p1, p0}, Lorg/bytedeco/javacpp/tools/Logger;->error(Ljava/lang/String;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    goto :goto_6

    :goto_4
    if-eqz p0, :cond_1

    .line 27
    :try_start_8
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_5
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    goto :goto_5

    :catch_5
    move-exception p0

    .line 28
    :try_start_9
    sget-object v1, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v1, p0}, Lorg/bytedeco/javacpp/tools/Logger;->error(Ljava/lang/String;)V

    .line 29
    :cond_1
    :goto_5
    throw p1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    :catch_6
    if-eqz p0, :cond_2

    .line 30
    :try_start_a
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_7
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    goto :goto_6

    :catch_7
    move-exception p0

    .line 31
    :try_start_b
    sget-object p1, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    goto :goto_3

    :cond_2
    :goto_6
    if-eqz v2, :cond_3

    .line 32
    :try_start_c
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V
    :try_end_c
    .catch Ljava/io/IOException; {:try_start_c .. :try_end_c} :catch_8

    goto :goto_7

    :catch_8
    move-exception p0

    .line 33
    sget-object p1, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    goto/16 :goto_1

    .line 34
    :cond_3
    :goto_7
    invoke-static {}, Ljava/lang/System;->getProperties()Ljava/util/Properties;

    move-result-object p0

    invoke-virtual {p0}, Ljava/util/Properties;->entrySet()Ljava/util/Set;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_4
    :goto_8
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-eqz p1, :cond_5

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Map$Entry;

    .line 35
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    instance-of v0, v0, Ljava/lang/String;

    if-eqz v0, :cond_4

    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    instance-of v0, v0, Ljava/lang/String;

    if-eqz v0, :cond_4

    .line 36
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    .line 37
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    if-eqz v0, :cond_4

    if-eqz p1, :cond_4

    .line 38
    const-string v2, "org.bytedeco.javacpp.platform."

    invoke-virtual {v0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_4

    .line 39
    const-string v2, "platform."

    invoke-virtual {v0, v2}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result v2

    invoke-virtual {v0, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0, p1}, Ljava/util/Properties;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_8

    :cond_5
    return-object v1

    :goto_9
    if-eqz v2, :cond_6

    .line 40
    :try_start_d
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V
    :try_end_d
    .catch Ljava/io/IOException; {:try_start_d .. :try_end_d} :catch_9

    goto :goto_a

    :catch_9
    move-exception p1

    .line 41
    sget-object v1, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Lorg/bytedeco/javacpp/tools/Logger;->error(Ljava/lang/String;)V

    .line 42
    :cond_6
    :goto_a
    throw p0
.end method

.method public static loadProperties(Z)Ljava/util/Properties;
    .locals 2

    .line 2
    invoke-static {}, Lorg/bytedeco/javacpp/Loader;->getPlatform()Ljava/lang/String;

    move-result-object v0

    if-nez p0, :cond_0

    .line 3
    sget-object p0, Lorg/bytedeco/javacpp/Loader;->platformProperties:Ljava/util/Properties;

    if-eqz p0, :cond_0

    const-string v1, "platform"

    invoke-virtual {p0, v1}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_0

    .line 4
    sget-object p0, Lorg/bytedeco/javacpp/Loader;->platformProperties:Ljava/util/Properties;

    return-object p0

    :cond_0
    const/4 p0, 0x0

    .line 5
    invoke-static {v0, p0}, Lorg/bytedeco/javacpp/Loader;->loadProperties(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Properties;

    move-result-object p0

    sput-object p0, Lorg/bytedeco/javacpp/Loader;->platformProperties:Ljava/util/Properties;

    return-object p0
.end method

.method public static loadProperties(Ljava/lang/Class;Ljava/util/Properties;Z)Lorg/bytedeco/javacpp/ClassProperties;
    .locals 1

    .line 46
    new-instance v0, Lorg/bytedeco/javacpp/ClassProperties;

    invoke-direct {v0, p1}, Lorg/bytedeco/javacpp/ClassProperties;-><init>(Ljava/util/Properties;)V

    if-eqz p0, :cond_0

    .line 47
    invoke-virtual {v0, p0, p2}, Lorg/bytedeco/javacpp/ClassProperties;->load(Ljava/lang/Class;Z)V

    :cond_0
    return-object v0
.end method

.method public static loadProperties([Ljava/lang/Class;Ljava/util/Properties;Z)Lorg/bytedeco/javacpp/ClassProperties;
    .locals 3

    .line 43
    new-instance v0, Lorg/bytedeco/javacpp/ClassProperties;

    invoke-direct {v0, p1}, Lorg/bytedeco/javacpp/ClassProperties;-><init>(Ljava/util/Properties;)V

    if-eqz p0, :cond_0

    .line 44
    array-length p1, p0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, p1, :cond_0

    aget-object v2, p0, v1

    .line 45
    invoke-virtual {v0, v2, p2}, Lorg/bytedeco/javacpp/ClassProperties;->load(Ljava/lang/Class;Z)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method public static newGlobalRef(Ljava/lang/Object;)Lorg/bytedeco/javacpp/Pointer;
    .locals 0

    .line 1
    invoke-static {p0}, Lorg/bytedeco/javacpp/Loader$Helper;->newGlobalRef(Ljava/lang/Object;)Lorg/bytedeco/javacpp/Pointer;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static offsetof(Ljava/lang/Class;Ljava/lang/String;)I
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Lorg/bytedeco/javacpp/Pointer;",
            ">;",
            "Ljava/lang/String;",
            ")I"
        }
    .end annotation

    .line 1
    sget-object v0, Lorg/bytedeco/javacpp/Loader;->memberOffsets:Ljava/util/WeakHashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/HashMap;

    .line 8
    .line 9
    :goto_0
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const-class v0, Lorg/bytedeco/javacpp/Pointer;

    .line 22
    .line 23
    invoke-virtual {p0, v0}, Ljava/lang/Class;->asSubclass(Ljava/lang/Class;)Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    sget-object v0, Lorg/bytedeco/javacpp/Loader;->memberOffsets:Ljava/util/WeakHashMap;

    .line 28
    .line 29
    invoke-virtual {v0, p0}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Ljava/util/HashMap;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    check-cast p0, Ljava/lang/Integer;

    .line 41
    .line 42
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    return p0
.end method

.method public static putMemberOffset(Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/Class;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ClassNotFoundException;
        }
    .end annotation

    .line 1
    :try_start_0
    sget-object v0, Lorg/bytedeco/javacpp/Loader;->classStack:Ljava/lang/ThreadLocal;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Deque;

    invoke-interface {v0}, Ljava/util/Deque;->peek()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Class;

    const/16 v1, 0x2f

    const/16 v2, 0x2e

    .line 2
    invoke-virtual {p0, v1, v2}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    move-result-object p0

    if-eqz v0, :cond_0

    .line 3
    :goto_0
    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    goto :goto_1

    :cond_0
    const-class v0, Lorg/bytedeco/javacpp/Loader;

    goto :goto_0

    :goto_1
    const/4 v1, 0x0

    .line 4
    invoke-static {p0, v1, v0}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    move-result-object p0

    if-eqz p1, :cond_1

    .line 5
    const-class v0, Lorg/bytedeco/javacpp/Pointer;

    invoke-virtual {p0, v0}, Ljava/lang/Class;->asSubclass(Ljava/lang/Class;)Ljava/lang/Class;

    move-result-object v0

    invoke-static {v0, p1, p2}, Lorg/bytedeco/javacpp/Loader;->putMemberOffset(Ljava/lang/Class;Ljava/lang/String;I)V
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    :cond_1
    return-object p0

    :catch_0
    move-exception p0

    .line 6
    sget-object p1, Lorg/bytedeco/javacpp/Loader;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "Loader.putMemberOffset(): "

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Lorg/bytedeco/javacpp/tools/Logger;->warn(Ljava/lang/String;)V

    const/4 p0, 0x0

    return-object p0
.end method

.method public static declared-synchronized putMemberOffset(Ljava/lang/Class;Ljava/lang/String;I)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Lorg/bytedeco/javacpp/Pointer;",
            ">;",
            "Ljava/lang/String;",
            "I)V"
        }
    .end annotation

    const-class v0, Lorg/bytedeco/javacpp/Loader;

    monitor-enter v0

    .line 7
    :try_start_0
    sget-object v1, Lorg/bytedeco/javacpp/Loader;->memberOffsets:Ljava/util/WeakHashMap;

    invoke-virtual {v1, p0}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/HashMap;

    if-nez v1, :cond_0

    .line 8
    sget-object v1, Lorg/bytedeco/javacpp/Loader;->memberOffsets:Ljava/util/WeakHashMap;

    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    invoke-virtual {v1, p0, v2}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object v1, v2

    goto :goto_0

    :catchall_0
    move-exception p0

    goto :goto_1

    .line 9
    :cond_0
    :goto_0
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    invoke-virtual {v1, p1, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    monitor-exit v0

    return-void

    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p0
.end method

.method public static sizeof(Ljava/lang/Class;)I
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Lorg/bytedeco/javacpp/Pointer;",
            ">;)I"
        }
    .end annotation

    .line 1
    const-string v0, "sizeof"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lorg/bytedeco/javacpp/Loader;->offsetof(Ljava/lang/Class;Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public static totalChips()I
    .locals 1

    .line 1
    invoke-static {}, Lorg/bytedeco/javacpp/Loader$Helper;->totalChips()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public static totalCores()I
    .locals 1

    .line 1
    invoke-static {}, Lorg/bytedeco/javacpp/Loader$Helper;->totalCores()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public static totalProcessors()I
    .locals 1

    .line 1
    invoke-static {}, Lorg/bytedeco/javacpp/Loader$Helper;->totalProcessors()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method
