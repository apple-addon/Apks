.class public Lcom/auraudio/music/media/api/MediaServer;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/media/api/MediaServer$InstanceHolder;
    }
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z = false

.field public static HTTP_SERVER_PORT:I = 0x4e14

.field private static _httpServer:LA7/b; = null

.field public static final staticFileRouterPrefix:Ljava/lang/String; = "/static"


# instance fields
.field private isStarted:Z

.field private staticRootFilesDir:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method private constructor <init>()V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    const-string v0, "."

    iput-object v0, p0, Lcom/auraudio/music/media/api/MediaServer;->staticRootFilesDir:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/media/api/MediaServer$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/media/api/MediaServer;-><init>()V

    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/media/api/MediaServer;Ljava/io/File;ZLA7/c;LA7/e;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/auraudio/music/media/api/MediaServer;->lambda$directory$1(Ljava/io/File;ZLA7/c;LA7/e;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static allowCrossOrigin(LA7/e;)V
    .locals 3

    .line 1
    invoke-interface {p0}, LA7/e;->getHeaders()Lv7/B;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "Access-Control-Allow-Origin"

    .line 6
    .line 7
    const-string v2, "*"

    .line 8
    .line 9
    invoke-virtual {v0, v1, v2}, Lv7/B;->a(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 10
    .line 11
    .line 12
    invoke-interface {p0}, LA7/e;->getHeaders()Lv7/B;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string v1, "Access-Control-Allow-Methods"

    .line 17
    .line 18
    const-string v2, "OPTIONS,POST,GET,PUT,DELETE"

    .line 19
    .line 20
    invoke-virtual {v0, v1, v2}, Lv7/B;->a(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 21
    .line 22
    .line 23
    invoke-interface {p0}, LA7/e;->getHeaders()Lv7/B;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const-string v1, "Access-Control-Allow-Credentials"

    .line 28
    .line 29
    const-string v2, "true"

    .line 30
    .line 31
    invoke-virtual {v0, v1, v2}, Lv7/B;->a(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 32
    .line 33
    .line 34
    invoke-interface {p0}, LA7/e;->getHeaders()Lv7/B;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    const-string v0, "Access-Control-Allow-Headers"

    .line 39
    .line 40
    const-string v1, "Origin,Content-Type,Accept,token,X-Requested-With"

    .line 41
    .line 42
    invoke-virtual {p0, v0, v1}, Lv7/B;->a(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public static synthetic b(Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/media/api/MediaServer;->lambda$createHttpServer$0(Ljava/lang/Exception;)V

    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;LA7/c;LA7/e;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/media/api/MediaServer;->lambda$scanController$4(Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;LA7/c;LA7/e;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private createHttpServer(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/media/api/MediaServer;->isStarted:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string p1, "MediaServer is started!"

    .line 6
    .line 7
    invoke-static {p1}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iput-object p1, p0, Lcom/auraudio/music/media/api/MediaServer;->staticRootFilesDir:Ljava/lang/String;

    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/media/api/MediaServer;->getHttpServer()LA7/b;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Lcom/auraudio/music/media/api/MediaServer;->scanController(LA7/b;)V

    .line 18
    .line 19
    .line 20
    new-instance v0, Ljava/io/File;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string p1, "/static.*"

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    invoke-direct {p0, p1, v0, v1}, Lcom/auraudio/music/media/api/MediaServer;->directory(Ljava/lang/String;Ljava/io/File;Z)V

    .line 29
    .line 30
    .line 31
    invoke-direct {p0}, Lcom/auraudio/music/media/api/MediaServer;->getHttpServer()LA7/b;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    new-instance v0, Lcom/auraudio/music/media/api/f;

    .line 36
    .line 37
    invoke-direct {v0}, Lcom/auraudio/music/media/api/f;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, v0}, LA7/b;->P(Ls7/a;)V

    .line 41
    .line 42
    .line 43
    :try_start_0
    invoke-direct {p0}, Lcom/auraudio/music/media/api/MediaServer;->getHttpServer()LA7/b;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-static {}, Lr7/y;->E()Lr7/y;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sget v2, Lcom/auraudio/music/media/api/MediaServer;->HTTP_SERVER_PORT:I

    .line 52
    .line 53
    invoke-virtual {p1, v0, v2}, LA7/b;->I(Lr7/y;I)Lr7/z;

    .line 54
    .line 55
    .line 56
    iput-boolean v1, p0, Lcom/auraudio/music/media/api/MediaServer;->isStarted:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :catchall_0
    move-exception p1

    .line 60
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 61
    .line 62
    .line 63
    :goto_0
    return-void
.end method

.method public static synthetic d(Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;LA7/c;LA7/e;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/media/api/MediaServer;->lambda$scanController$3(Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;LA7/c;LA7/e;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private directory(Ljava/lang/String;Ljava/io/File;Z)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/media/api/MediaServer;->getHttpServer()LA7/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/media/api/k;

    .line 6
    .line 7
    invoke-direct {v1, p0, p2, p3}, Lcom/auraudio/music/media/api/k;-><init>(Lcom/auraudio/music/media/api/MediaServer;Ljava/io/File;Z)V

    .line 8
    .line 9
    .line 10
    const-string p2, "GET"

    .line 11
    .line 12
    invoke-virtual {v0, p2, p1, v1}, LA7/s;->f(Ljava/lang/String;Ljava/lang/String;LA7/v;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static synthetic e(LA7/c;LA7/e;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/media/api/MediaServer;->lambda$scanController$2(LA7/c;LA7/e;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static getContentTypeByResourceName(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0}, LA7/s;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private getHttpServer()LA7/b;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/media/api/MediaServer;->_httpServer:LA7/b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LA7/b;

    .line 6
    .line 7
    invoke-direct {v0}, LA7/b;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/media/api/MediaServer;->_httpServer:LA7/b;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/auraudio/music/media/api/MediaServer;->_httpServer:LA7/b;

    .line 13
    .line 14
    return-object v0
.end method

.method public static getInstance()Lcom/auraudio/music/media/api/MediaServer;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/media/api/MediaServer$InstanceHolder;->access$000()Lcom/auraudio/music/media/api/MediaServer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static synthetic lambda$createHttpServer$0(Ljava/lang/Exception;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "An error occurred"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-static {p0}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private synthetic lambda$directory$1(Ljava/io/File;ZLA7/c;LA7/e;)V
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p4

    .line 4
    .line 5
    invoke-interface/range {p3 .. p3}, LA7/c;->getPath()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v3, 0x7

    .line 10
    invoke-virtual {v0, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    :try_start_0
    const-string v0, "UTF-8"

    .line 15
    .line 16
    invoke-static {v3, v0}, Ljava/net/URLDecoder;->decode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v3
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    goto :goto_0

    .line 21
    :catch_0
    move-exception v0

    .line 22
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 23
    .line 24
    .line 25
    :goto_0
    new-instance v0, Ljava/io/File;

    .line 26
    .line 27
    move-object/from16 v4, p1

    .line 28
    .line 29
    invoke-direct {v0, v4, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/io/File;->canRead()Z

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    const-string v5, "{{MAIN_CONTENT}}"

    .line 37
    .line 38
    const-string v6, "\'>Upload</a></span><br/>"

    .line 39
    .line 40
    const-string v7, "<span style=\'float:right;\'><a href=\'/file/upload?path="

    .line 41
    .line 42
    const-string v8, "</div><br/>"

    .line 43
    .line 44
    const-string v9, "</a></span>&nbsp;"

    .line 45
    .line 46
    const-string v10, "\'>/"

    .line 47
    .line 48
    const-string v11, "<span style=\'background-color: rgba(200,200,0,100);border-radius: 5px;padding: 2px;\'><a href=\'"

    .line 49
    .line 50
    const-string v12, "//"

    .line 51
    .line 52
    const-string v13, "<div style=\'overflow-x: scroll;\'>"

    .line 53
    .line 54
    const-string v14, "api_file_explorer.html"

    .line 55
    .line 56
    const-string v15, "text/html"

    .line 57
    .line 58
    move-object/from16 p1, v5

    .line 59
    .line 60
    const-string v5, "/static"

    .line 61
    .line 62
    const-string v16, ""

    .line 63
    .line 64
    move-object/from16 p3, v6

    .line 65
    .line 66
    const-string v6, "/"

    .line 67
    .line 68
    if-nez v4, :cond_3

    .line 69
    .line 70
    invoke-interface {v2, v15}, LA7/e;->setContentType(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    :try_start_1
    new-instance v0, Ljava/lang/String;

    .line 74
    .line 75
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    invoke-virtual {v4}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    invoke-virtual {v4, v14}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    invoke-static {v4}, Lcom/auraudio/music/media/api/util/FileUtils;->readFileContent(Ljava/io/InputStream;)[B

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    invoke-static {}, Ljava/nio/charset/Charset;->defaultCharset()Ljava/nio/charset/Charset;

    .line 92
    .line 93
    .line 94
    move-result-object v14

    .line 95
    invoke-direct {v0, v4, v14}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 96
    .line 97
    .line 98
    goto :goto_1

    .line 99
    :catch_1
    move-exception v0

    .line 100
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 101
    .line 102
    .line 103
    move-object/from16 v0, v16

    .line 104
    .line 105
    :goto_1
    new-instance v4, Ljava/lang/StringBuilder;

    .line 106
    .line 107
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v3, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 111
    .line 112
    .line 113
    move-result v14

    .line 114
    if-eqz v14, :cond_2

    .line 115
    .line 116
    invoke-virtual {v4, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v3, v6}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v13

    .line 123
    const/4 v14, 0x0

    .line 124
    :goto_2
    array-length v15, v13

    .line 125
    if-ge v14, v15, :cond_1

    .line 126
    .line 127
    new-instance v15, Ljava/lang/StringBuilder;

    .line 128
    .line 129
    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    .line 130
    .line 131
    .line 132
    const/4 v2, 0x0

    .line 133
    :goto_3
    if-gt v2, v14, :cond_0

    .line 134
    .line 135
    invoke-virtual {v15, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    move-object/from16 v16, v0

    .line 139
    .line 140
    aget-object v0, v13, v2

    .line 141
    .line 142
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    add-int/lit8 v2, v2, 0x1

    .line 146
    .line 147
    move-object/from16 v0, v16

    .line 148
    .line 149
    goto :goto_3

    .line 150
    :cond_0
    move-object/from16 v16, v0

    .line 151
    .line 152
    new-instance v0, Ljava/lang/StringBuilder;

    .line 153
    .line 154
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v2

    .line 158
    invoke-virtual {v2, v12, v6}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v4, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 175
    .line 176
    .line 177
    aget-object v0, v13, v14

    .line 178
    .line 179
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 180
    .line 181
    .line 182
    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    add-int/lit8 v14, v14, 0x1

    .line 186
    .line 187
    move-object/from16 v2, p4

    .line 188
    .line 189
    move-object/from16 v0, v16

    .line 190
    .line 191
    goto :goto_2

    .line 192
    :cond_1
    move-object/from16 v16, v0

    .line 193
    .line 194
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 195
    .line 196
    .line 197
    goto :goto_4

    .line 198
    :cond_2
    move-object/from16 v16, v0

    .line 199
    .line 200
    :goto_4
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    iget-object v0, v1, Lcom/auraudio/music/media/api/MediaServer;->staticRootFilesDir:Ljava/lang/String;

    .line 204
    .line 205
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 206
    .line 207
    .line 208
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 209
    .line 210
    .line 211
    move-object/from16 v2, p3

    .line 212
    .line 213
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 214
    .line 215
    .line 216
    new-instance v0, Ljava/lang/StringBuilder;

    .line 217
    .line 218
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 219
    .line 220
    .line 221
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    invoke-static {}, Lcom/auraudio/music/tools/ResourcesUtil;->getInstance()Lcom/auraudio/music/tools/ResourcesUtil;

    .line 225
    .line 226
    .line 227
    move-result-object v2

    .line 228
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 229
    .line 230
    .line 231
    move-result-object v3

    .line 232
    invoke-virtual {v2, v3}, Lcom/auraudio/music/tools/ResourcesUtil;->getResources(Landroid/content/Context;)Landroid/content/res/Resources;

    .line 233
    .line 234
    .line 235
    move-result-object v2

    .line 236
    const v3, 0x7f1301ae

    .line 237
    .line 238
    .line 239
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v2

    .line 243
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 244
    .line 245
    .line 246
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    move-object/from16 v4, p1

    .line 251
    .line 252
    move-object/from16 v2, v16

    .line 253
    .line 254
    invoke-virtual {v2, v4, v0}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    move-object/from16 v2, p4

    .line 259
    .line 260
    invoke-interface {v2, v0}, LA7/e;->send(Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    return-void

    .line 264
    :cond_3
    move-object/from16 v4, p1

    .line 265
    .line 266
    move-object/from16 v2, p3

    .line 267
    .line 268
    invoke-virtual {v0}, Ljava/io/File;->isDirectory()Z

    .line 269
    .line 270
    .line 271
    move-result v17

    .line 272
    if-eqz v17, :cond_d

    .line 273
    .line 274
    if-eqz p2, :cond_d

    .line 275
    .line 276
    move-object/from16 p1, v15

    .line 277
    .line 278
    new-instance v15, Ljava/util/ArrayList;

    .line 279
    .line 280
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 281
    .line 282
    .line 283
    move-object/from16 v17, v4

    .line 284
    .line 285
    new-instance v4, Ljava/util/ArrayList;

    .line 286
    .line 287
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 288
    .line 289
    .line 290
    invoke-virtual {v0}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 291
    .line 292
    .line 293
    move-result-object v0

    .line 294
    move-object/from16 p3, v14

    .line 295
    .line 296
    array-length v14, v0

    .line 297
    move-object/from16 v18, v2

    .line 298
    .line 299
    const/4 v2, 0x0

    .line 300
    :goto_5
    if-ge v2, v14, :cond_5

    .line 301
    .line 302
    move/from16 p2, v14

    .line 303
    .line 304
    aget-object v14, v0, v2

    .line 305
    .line 306
    invoke-virtual {v14}, Ljava/io/File;->isDirectory()Z

    .line 307
    .line 308
    .line 309
    move-result v19

    .line 310
    if-eqz v19, :cond_4

    .line 311
    .line 312
    invoke-virtual {v15, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 313
    .line 314
    .line 315
    goto :goto_6

    .line 316
    :cond_4
    invoke-virtual {v4, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 317
    .line 318
    .line 319
    :goto_6
    add-int/lit8 v2, v2, 0x1

    .line 320
    .line 321
    move/from16 v14, p2

    .line 322
    .line 323
    goto :goto_5

    .line 324
    :cond_5
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 325
    .line 326
    const/16 v2, 0x18

    .line 327
    .line 328
    if-lt v0, v2, :cond_6

    .line 329
    .line 330
    new-instance v14, Lcom/auraudio/music/media/api/g;

    .line 331
    .line 332
    invoke-direct {v14}, Lcom/auraudio/music/media/api/g;-><init>()V

    .line 333
    .line 334
    .line 335
    invoke-static {v14}, Lcom/auraudio/music/media/api/a;->a(Ljava/util/function/Function;)Ljava/util/Comparator;

    .line 336
    .line 337
    .line 338
    move-result-object v14

    .line 339
    invoke-static {v15, v14}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 340
    .line 341
    .line 342
    :cond_6
    if-lt v0, v2, :cond_7

    .line 343
    .line 344
    new-instance v0, Lcom/auraudio/music/media/api/g;

    .line 345
    .line 346
    invoke-direct {v0}, Lcom/auraudio/music/media/api/g;-><init>()V

    .line 347
    .line 348
    .line 349
    invoke-static {v0}, Lcom/auraudio/music/media/api/a;->a(Ljava/util/function/Function;)Ljava/util/Comparator;

    .line 350
    .line 351
    .line 352
    move-result-object v0

    .line 353
    invoke-static {v4, v0}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 354
    .line 355
    .line 356
    :cond_7
    const/4 v2, 0x0

    .line 357
    invoke-virtual {v4, v2, v15}, Ljava/util/ArrayList;->addAll(ILjava/util/Collection;)Z

    .line 358
    .line 359
    .line 360
    invoke-virtual {v6, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 361
    .line 362
    .line 363
    move-result v0

    .line 364
    if-eqz v0, :cond_8

    .line 365
    .line 366
    move-object/from16 v3, v16

    .line 367
    .line 368
    :cond_8
    new-instance v14, Ljava/lang/StringBuilder;

    .line 369
    .line 370
    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    .line 371
    .line 372
    .line 373
    invoke-virtual {v3, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 374
    .line 375
    .line 376
    move-result v0

    .line 377
    if-eqz v0, :cond_b

    .line 378
    .line 379
    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 380
    .line 381
    .line 382
    invoke-virtual {v3, v6}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 383
    .line 384
    .line 385
    move-result-object v0

    .line 386
    const/4 v13, 0x0

    .line 387
    :goto_7
    array-length v15, v0

    .line 388
    if-ge v13, v15, :cond_a

    .line 389
    .line 390
    new-instance v15, Ljava/lang/StringBuilder;

    .line 391
    .line 392
    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    .line 393
    .line 394
    .line 395
    :goto_8
    if-gt v2, v13, :cond_9

    .line 396
    .line 397
    invoke-virtual {v15, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 398
    .line 399
    .line 400
    move-object/from16 p2, v4

    .line 401
    .line 402
    aget-object v4, v0, v2

    .line 403
    .line 404
    invoke-virtual {v15, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 405
    .line 406
    .line 407
    add-int/lit8 v2, v2, 0x1

    .line 408
    .line 409
    move-object/from16 v4, p2

    .line 410
    .line 411
    goto :goto_8

    .line 412
    :cond_9
    move-object/from16 p2, v4

    .line 413
    .line 414
    new-instance v2, Ljava/lang/StringBuilder;

    .line 415
    .line 416
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 417
    .line 418
    .line 419
    move-result-object v4

    .line 420
    invoke-virtual {v4, v12, v6}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 421
    .line 422
    .line 423
    move-result-object v4

    .line 424
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 425
    .line 426
    .line 427
    invoke-virtual {v14, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 428
    .line 429
    .line 430
    invoke-virtual {v14, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 431
    .line 432
    .line 433
    invoke-virtual {v14, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 434
    .line 435
    .line 436
    invoke-virtual {v14, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 437
    .line 438
    .line 439
    aget-object v2, v0, v13

    .line 440
    .line 441
    invoke-virtual {v14, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 442
    .line 443
    .line 444
    invoke-virtual {v14, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 445
    .line 446
    .line 447
    add-int/lit8 v13, v13, 0x1

    .line 448
    .line 449
    move-object/from16 v4, p2

    .line 450
    .line 451
    const/4 v2, 0x0

    .line 452
    goto :goto_7

    .line 453
    :cond_a
    move-object/from16 p2, v4

    .line 454
    .line 455
    invoke-virtual {v14, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 456
    .line 457
    .line 458
    goto :goto_9

    .line 459
    :cond_b
    move-object/from16 p2, v4

    .line 460
    .line 461
    :goto_9
    invoke-virtual {v14, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 462
    .line 463
    .line 464
    iget-object v0, v1, Lcom/auraudio/music/media/api/MediaServer;->staticRootFilesDir:Ljava/lang/String;

    .line 465
    .line 466
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 467
    .line 468
    .line 469
    invoke-virtual {v14, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 470
    .line 471
    .line 472
    move-object/from16 v2, v18

    .line 473
    .line 474
    invoke-virtual {v14, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 475
    .line 476
    .line 477
    invoke-virtual/range {p2 .. p2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 478
    .line 479
    .line 480
    move-result-object v0

    .line 481
    :goto_a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 482
    .line 483
    .line 484
    move-result v2

    .line 485
    if-eqz v2, :cond_c

    .line 486
    .line 487
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 488
    .line 489
    .line 490
    move-result-object v2

    .line 491
    check-cast v2, Ljava/io/File;

    .line 492
    .line 493
    new-instance v4, Ljava/text/SimpleDateFormat;

    .line 494
    .line 495
    const-string v7, "HH:mm:ss"

    .line 496
    .line 497
    sget-object v8, Ljava/util/Locale;->CHINA:Ljava/util/Locale;

    .line 498
    .line 499
    invoke-direct {v4, v7, v8}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 500
    .line 501
    .line 502
    const-string v7, "GMT+8"

    .line 503
    .line 504
    invoke-static {v7}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    .line 505
    .line 506
    .line 507
    move-result-object v7

    .line 508
    invoke-virtual {v4, v7}, Ljava/text/DateFormat;->setTimeZone(Ljava/util/TimeZone;)V

    .line 509
    .line 510
    .line 511
    invoke-virtual {v2}, Ljava/io/File;->lastModified()J

    .line 512
    .line 513
    .line 514
    move-result-wide v7

    .line 515
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 516
    .line 517
    .line 518
    move-result-object v7

    .line 519
    invoke-virtual {v4, v7}, Ljava/text/Format;->format(Ljava/lang/Object;)Ljava/lang/String;

    .line 520
    .line 521
    .line 522
    move-result-object v4

    .line 523
    const-string v7, "<span><a href=\'"

    .line 524
    .line 525
    invoke-virtual {v14, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 526
    .line 527
    .line 528
    invoke-virtual {v14, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 529
    .line 530
    .line 531
    invoke-virtual {v14, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 532
    .line 533
    .line 534
    invoke-virtual {v14, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 535
    .line 536
    .line 537
    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 538
    .line 539
    .line 540
    move-result-object v7

    .line 541
    invoke-virtual {v14, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 542
    .line 543
    .line 544
    const-string v7, "\'>"

    .line 545
    .line 546
    invoke-virtual {v14, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 547
    .line 548
    .line 549
    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 550
    .line 551
    .line 552
    move-result-object v7

    .line 553
    invoke-virtual {v14, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 554
    .line 555
    .line 556
    const-string v7, "</a></span><span style=\'float:right;\'>"

    .line 557
    .line 558
    invoke-virtual {v14, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 559
    .line 560
    .line 561
    invoke-virtual {v2}, Ljava/io/File;->length()J

    .line 562
    .line 563
    .line 564
    move-result-wide v7

    .line 565
    invoke-static {v7, v8}, Lcom/auraudio/music/media/api/util/Utils;->humanFileSize(J)Ljava/lang/String;

    .line 566
    .line 567
    .line 568
    move-result-object v2

    .line 569
    invoke-virtual {v14, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 570
    .line 571
    .line 572
    const-string v2, " -- "

    .line 573
    .line 574
    invoke-virtual {v14, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 575
    .line 576
    .line 577
    invoke-virtual {v14, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 578
    .line 579
    .line 580
    const-string v2, "</span><br/>"

    .line 581
    .line 582
    invoke-virtual {v14, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 583
    .line 584
    .line 585
    goto :goto_a

    .line 586
    :cond_c
    :try_start_2
    new-instance v0, Ljava/lang/String;

    .line 587
    .line 588
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 589
    .line 590
    .line 591
    move-result-object v2

    .line 592
    invoke-virtual {v2}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 593
    .line 594
    .line 595
    move-result-object v2

    .line 596
    move-object/from16 v3, p3

    .line 597
    .line 598
    invoke-virtual {v2, v3}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    .line 599
    .line 600
    .line 601
    move-result-object v2

    .line 602
    invoke-static {v2}, Lcom/auraudio/music/media/api/util/FileUtils;->readFileContent(Ljava/io/InputStream;)[B

    .line 603
    .line 604
    .line 605
    move-result-object v2

    .line 606
    invoke-static {}, Ljava/nio/charset/Charset;->defaultCharset()Ljava/nio/charset/Charset;

    .line 607
    .line 608
    .line 609
    move-result-object v3

    .line 610
    invoke-direct {v0, v2, v3}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2

    .line 611
    .line 612
    .line 613
    goto :goto_b

    .line 614
    :catch_2
    move-exception v0

    .line 615
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 616
    .line 617
    .line 618
    move-object/from16 v0, v16

    .line 619
    .line 620
    :goto_b
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 621
    .line 622
    .line 623
    move-result-object v2

    .line 624
    move-object/from16 v3, v17

    .line 625
    .line 626
    invoke-virtual {v0, v3, v2}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 627
    .line 628
    .line 629
    move-result-object v0

    .line 630
    move-object/from16 v3, p1

    .line 631
    .line 632
    move-object/from16 v2, p4

    .line 633
    .line 634
    invoke-interface {v2, v3}, LA7/e;->setContentType(Ljava/lang/String;)V

    .line 635
    .line 636
    .line 637
    invoke-interface {v2, v0}, LA7/e;->send(Ljava/lang/String;)V

    .line 638
    .line 639
    .line 640
    return-void

    .line 641
    :cond_d
    move-object/from16 v2, p4

    .line 642
    .line 643
    invoke-virtual {v0}, Ljava/io/File;->isFile()Z

    .line 644
    .line 645
    .line 646
    move-result v4

    .line 647
    const/16 v5, 0x194

    .line 648
    .line 649
    if-nez v4, :cond_e

    .line 650
    .line 651
    invoke-interface {v2, v5}, LA7/e;->code(I)LA7/e;

    .line 652
    .line 653
    .line 654
    invoke-interface/range {p4 .. p4}, LA7/e;->end()V

    .line 655
    .line 656
    .line 657
    return-void

    .line 658
    :cond_e
    :try_start_3
    new-instance v4, Ljava/lang/StringBuilder;

    .line 659
    .line 660
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 661
    .line 662
    .line 663
    const-string v6, "###\u8bf7\u6c42\u6587\u4ef6,path:"

    .line 664
    .line 665
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 666
    .line 667
    .line 668
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 669
    .line 670
    .line 671
    const-string v3, ",file:"

    .line 672
    .line 673
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 674
    .line 675
    .line 676
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 677
    .line 678
    .line 679
    move-result-object v3

    .line 680
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 681
    .line 682
    .line 683
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 684
    .line 685
    .line 686
    move-result-object v3

    .line 687
    invoke-static {v3}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;)V

    .line 688
    .line 689
    .line 690
    new-instance v3, Ljava/io/FileInputStream;

    .line 691
    .line 692
    invoke-direct {v3, v0}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 693
    .line 694
    .line 695
    const/16 v4, 0xc8

    .line 696
    .line 697
    invoke-interface {v2, v4}, LA7/e;->code(I)LA7/e;

    .line 698
    .line 699
    .line 700
    invoke-interface/range {p4 .. p4}, LA7/e;->getHeaders()Lv7/B;

    .line 701
    .line 702
    .line 703
    move-result-object v4

    .line 704
    const-string v6, "Cache-Control"

    .line 705
    .line 706
    const-string v7, "max-age=31536000"

    .line 707
    .line 708
    invoke-virtual {v4, v6, v7}, Lv7/B;->a(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 709
    .line 710
    .line 711
    invoke-interface/range {p4 .. p4}, LA7/e;->getHeaders()Lv7/B;

    .line 712
    .line 713
    .line 714
    move-result-object v4

    .line 715
    const-string v6, "Expires"

    .line 716
    .line 717
    const-string v7, "Thu, 31 Dec 2037 23:59:59 GMT"

    .line 718
    .line 719
    invoke-virtual {v4, v6, v7}, Lv7/B;->a(Ljava/lang/String;Ljava/lang/String;)Lv7/B;

    .line 720
    .line 721
    .line 722
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 723
    .line 724
    .line 725
    move-result-object v4

    .line 726
    invoke-static {v4}, Lcom/auraudio/music/media/api/MediaServer;->getContentTypeByResourceName(Ljava/lang/String;)Ljava/lang/String;

    .line 727
    .line 728
    .line 729
    move-result-object v4

    .line 730
    invoke-interface {v2, v4}, LA7/e;->setContentType(Ljava/lang/String;)V

    .line 731
    .line 732
    .line 733
    invoke-virtual {v0}, Ljava/io/File;->length()J

    .line 734
    .line 735
    .line 736
    move-result-wide v6

    .line 737
    invoke-interface {v2, v3, v6, v7}, LA7/e;->sendStream(Ljava/io/InputStream;J)V
    :try_end_3
    .catch Ljava/io/FileNotFoundException; {:try_start_3 .. :try_end_3} :catch_4
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    .line 738
    .line 739
    .line 740
    goto :goto_c

    .line 741
    :catch_3
    const/16 v0, 0x1f4

    .line 742
    .line 743
    invoke-interface {v2, v0}, LA7/e;->code(I)LA7/e;

    .line 744
    .line 745
    .line 746
    invoke-interface/range {p4 .. p4}, LA7/e;->end()V

    .line 747
    .line 748
    .line 749
    goto :goto_c

    .line 750
    :catch_4
    invoke-interface {v2, v5}, LA7/e;->code(I)LA7/e;

    .line 751
    .line 752
    .line 753
    invoke-interface/range {p4 .. p4}, LA7/e;->end()V

    .line 754
    .line 755
    .line 756
    :goto_c
    return-void
.end method

.method private static synthetic lambda$scanController$2(LA7/c;LA7/e;)V
    .locals 0

    .line 1
    const/16 p0, 0xc8

    .line 2
    .line 3
    invoke-interface {p1, p0}, LA7/e;->code(I)LA7/e;

    .line 4
    .line 5
    .line 6
    const-string p0, "{}"

    .line 7
    .line 8
    invoke-interface {p1, p0}, LA7/e;->send(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1}, LA7/e;->end()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private static synthetic lambda$scanController$3(Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;LA7/c;LA7/e;)V
    .locals 13

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const-class v2, Lcom/auraudio/music/media/api/annation/RequestParam;

    .line 4
    .line 5
    :try_start_0
    invoke-static {p2}, Lcom/auraudio/music/media/api/MediaServer;->allowCrossOrigin(LA7/e;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 9
    .line 10
    .line 11
    move-result-wide v3

    .line 12
    invoke-virtual {p0}, Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;->getControllerMethod()Ljava/lang/reflect/Method;

    .line 13
    .line 14
    .line 15
    move-result-object v5

    .line 16
    invoke-virtual {v5}, Ljava/lang/reflect/Method;->getParameterTypes()[Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    move-result-object v6

    .line 20
    array-length v6, v6

    .line 21
    if-nez v6, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;->getController()Lcom/auraudio/music/media/api/controller/BaseController;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    new-array v6, v1, [Ljava/lang/Object;

    .line 28
    .line 29
    invoke-virtual {v5, v2, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    goto/16 :goto_4

    .line 33
    .line 34
    :catchall_0
    move-exception p0

    .line 35
    goto/16 :goto_5

    .line 36
    .line 37
    :cond_0
    new-instance v6, Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 40
    .line 41
    .line 42
    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 43
    .line 44
    const/16 v8, 0x1a

    .line 45
    .line 46
    if-lt v7, v8, :cond_b

    .line 47
    .line 48
    const/4 v7, 0x0

    .line 49
    :goto_0
    invoke-static {v5}, Lcom/auraudio/music/media/api/b;->a(Ljava/lang/reflect/Method;)[Ljava/lang/reflect/Parameter;

    .line 50
    .line 51
    .line 52
    move-result-object v8

    .line 53
    array-length v8, v8

    .line 54
    if-ge v7, v8, :cond_b

    .line 55
    .line 56
    invoke-static {v5}, Lcom/auraudio/music/media/api/b;->a(Ljava/lang/reflect/Method;)[Ljava/lang/reflect/Parameter;

    .line 57
    .line 58
    .line 59
    move-result-object v8

    .line 60
    aget-object v8, v8, v7

    .line 61
    .line 62
    sget-object v9, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 63
    .line 64
    new-instance v10, Ljava/lang/StringBuilder;

    .line 65
    .line 66
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 67
    .line 68
    .line 69
    const-string v11, "###parameter name: "

    .line 70
    .line 71
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-static {v8}, Lcom/auraudio/music/media/api/d;->a(Ljava/lang/reflect/Parameter;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v11

    .line 78
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    const-string v11, " type: "

    .line 82
    .line 83
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-static {v8}, Lcom/auraudio/music/media/api/c;->a(Ljava/lang/reflect/Parameter;)Ljava/lang/Class;

    .line 87
    .line 88
    .line 89
    move-result-object v11

    .line 90
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    const-string v11, " annotation requestParam: "

    .line 94
    .line 95
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-static {v8, v2}, Lcom/auraudio/music/media/api/e;->a(Ljava/lang/reflect/Parameter;Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 99
    .line 100
    .line 101
    move-result-object v11

    .line 102
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v10

    .line 109
    invoke-virtual {v9, v10}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    invoke-static {v8, v2}, Lcom/auraudio/music/media/api/e;->a(Ljava/lang/reflect/Parameter;Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 113
    .line 114
    .line 115
    move-result-object v9

    .line 116
    check-cast v9, Lcom/auraudio/music/media/api/annation/RequestParam;

    .line 117
    .line 118
    if-eqz v9, :cond_8

    .line 119
    .line 120
    invoke-interface {p1}, LA7/c;->d()Lv7/G;

    .line 121
    .line 122
    .line 123
    move-result-object v10

    .line 124
    invoke-interface {v9}, Lcom/auraudio/music/media/api/annation/RequestParam;->name()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v11

    .line 128
    invoke-virtual {v10, v11}, Lv7/G;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v10

    .line 132
    invoke-static {v8}, Lcom/auraudio/music/media/api/c;->a(Ljava/lang/reflect/Parameter;)Ljava/lang/Class;

    .line 133
    .line 134
    .line 135
    move-result-object v11

    .line 136
    const-class v12, Ljava/lang/String;

    .line 137
    .line 138
    if-ne v11, v12, :cond_2

    .line 139
    .line 140
    if-eqz v10, :cond_1

    .line 141
    .line 142
    goto :goto_1

    .line 143
    :cond_1
    invoke-interface {v9}, Lcom/auraudio/music/media/api/annation/RequestParam;->defaultValue()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v10

    .line 147
    :goto_1
    invoke-interface {v6, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    goto :goto_3

    .line 151
    :cond_2
    invoke-static {v8}, Lcom/auraudio/music/media/api/c;->a(Ljava/lang/reflect/Parameter;)Ljava/lang/Class;

    .line 152
    .line 153
    .line 154
    move-result-object v11

    .line 155
    sget-object v12, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 156
    .line 157
    if-eq v11, v12, :cond_6

    .line 158
    .line 159
    invoke-static {v8}, Lcom/auraudio/music/media/api/c;->a(Ljava/lang/reflect/Parameter;)Ljava/lang/Class;

    .line 160
    .line 161
    .line 162
    move-result-object v11

    .line 163
    const-class v12, Ljava/lang/Integer;

    .line 164
    .line 165
    if-ne v11, v12, :cond_3

    .line 166
    .line 167
    goto :goto_2

    .line 168
    :cond_3
    invoke-static {v8}, Lcom/auraudio/music/media/api/c;->a(Ljava/lang/reflect/Parameter;)Ljava/lang/Class;

    .line 169
    .line 170
    .line 171
    move-result-object v11

    .line 172
    sget-object v12, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    .line 173
    .line 174
    if-eq v11, v12, :cond_4

    .line 175
    .line 176
    invoke-static {v8}, Lcom/auraudio/music/media/api/c;->a(Ljava/lang/reflect/Parameter;)Ljava/lang/Class;

    .line 177
    .line 178
    .line 179
    move-result-object v8

    .line 180
    const-class v11, Ljava/lang/Long;

    .line 181
    .line 182
    if-ne v8, v11, :cond_a

    .line 183
    .line 184
    :cond_4
    if-nez v10, :cond_5

    .line 185
    .line 186
    invoke-interface {v9}, Lcom/auraudio/music/media/api/annation/RequestParam;->defaultValue()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v10

    .line 190
    :cond_5
    invoke-static {v10}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 191
    .line 192
    .line 193
    move-result-wide v8

    .line 194
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 195
    .line 196
    .line 197
    move-result-object v8

    .line 198
    invoke-interface {v6, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    goto :goto_3

    .line 202
    :cond_6
    :goto_2
    if-nez v10, :cond_7

    .line 203
    .line 204
    invoke-interface {v9}, Lcom/auraudio/music/media/api/annation/RequestParam;->defaultValue()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v10

    .line 208
    :cond_7
    invoke-static {v10}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 209
    .line 210
    .line 211
    move-result v8

    .line 212
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 213
    .line 214
    .line 215
    move-result-object v8

    .line 216
    invoke-interface {v6, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    goto :goto_3

    .line 220
    :cond_8
    invoke-static {v8}, Lcom/auraudio/music/media/api/c;->a(Ljava/lang/reflect/Parameter;)Ljava/lang/Class;

    .line 221
    .line 222
    .line 223
    move-result-object v9

    .line 224
    const-class v10, LA7/c;

    .line 225
    .line 226
    invoke-virtual {v9, v10}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 227
    .line 228
    .line 229
    move-result v9

    .line 230
    if-eqz v9, :cond_9

    .line 231
    .line 232
    invoke-interface {v6, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 233
    .line 234
    .line 235
    goto :goto_3

    .line 236
    :cond_9
    invoke-static {v8}, Lcom/auraudio/music/media/api/c;->a(Ljava/lang/reflect/Parameter;)Ljava/lang/Class;

    .line 237
    .line 238
    .line 239
    move-result-object v8

    .line 240
    const-class v9, LA7/e;

    .line 241
    .line 242
    invoke-virtual {v8, v9}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 243
    .line 244
    .line 245
    move-result v8

    .line 246
    if-eqz v8, :cond_a

    .line 247
    .line 248
    invoke-interface {v6, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    :cond_a
    :goto_3
    add-int/2addr v7, v0

    .line 252
    goto/16 :goto_0

    .line 253
    .line 254
    :cond_b
    invoke-virtual {p0}, Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;->getControllerMethod()Ljava/lang/reflect/Method;

    .line 255
    .line 256
    .line 257
    move-result-object v2

    .line 258
    invoke-virtual {p0}, Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;->getController()Lcom/auraudio/music/media/api/controller/BaseController;

    .line 259
    .line 260
    .line 261
    move-result-object v5

    .line 262
    invoke-interface {v6}, Ljava/util/List;->toArray()[Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v6

    .line 266
    invoke-virtual {v2, v5, v6}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    :goto_4
    new-instance v2, Ljava/lang/StringBuilder;

    .line 270
    .line 271
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 272
    .line 273
    .line 274
    const-string v5, "###request:method:get,path:"

    .line 275
    .line 276
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 277
    .line 278
    .line 279
    invoke-interface {p1}, LA7/c;->getPath()Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object v5

    .line 283
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 284
    .line 285
    .line 286
    const-string v5, " ,javaMethod:"

    .line 287
    .line 288
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 289
    .line 290
    .line 291
    invoke-virtual {p0}, Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;->getControllerMethod()Ljava/lang/reflect/Method;

    .line 292
    .line 293
    .line 294
    move-result-object p0

    .line 295
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 296
    .line 297
    .line 298
    const-string p0, ",take:"

    .line 299
    .line 300
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 301
    .line 302
    .line 303
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 304
    .line 305
    .line 306
    move-result-wide v5

    .line 307
    sub-long/2addr v5, v3

    .line 308
    invoke-virtual {v2, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 309
    .line 310
    .line 311
    const-string p0, "ms,Origin:"

    .line 312
    .line 313
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 314
    .line 315
    .line 316
    invoke-interface {p1}, LA7/c;->getHeaders()Lv7/B;

    .line 317
    .line 318
    .line 319
    move-result-object p0

    .line 320
    const-string p1, "Origin"

    .line 321
    .line 322
    invoke-virtual {p0, p1}, Lv7/B;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object p0

    .line 326
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 327
    .line 328
    .line 329
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 330
    .line 331
    .line 332
    move-result-object p0

    .line 333
    invoke-static {p0}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 334
    .line 335
    .line 336
    goto :goto_6

    .line 337
    :goto_5
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 338
    .line 339
    .line 340
    new-instance p1, Lcom/auraudio/music/media/api/controller/BaseController$ApiResponse;

    .line 341
    .line 342
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 343
    .line 344
    .line 345
    move-result-object v2

    .line 346
    if-eqz v2, :cond_c

    .line 347
    .line 348
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 349
    .line 350
    .line 351
    move-result-object p0

    .line 352
    :cond_c
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    move-result-object p0

    .line 356
    const/4 v2, 0x0

    .line 357
    const/16 v3, 0x3e8

    .line 358
    .line 359
    invoke-direct {p1, v3, p0, v2}, Lcom/auraudio/music/media/api/controller/BaseController$ApiResponse;-><init>(ILjava/lang/String;Ljava/lang/Object;)V

    .line 360
    .line 361
    .line 362
    new-array p0, v0, [Lcom/alibaba/fastjson/serializer/SerializerFeature;

    .line 363
    .line 364
    sget-object v0, Lcom/alibaba/fastjson/serializer/SerializerFeature;->DisableCircularReferenceDetect:Lcom/alibaba/fastjson/serializer/SerializerFeature;

    .line 365
    .line 366
    aput-object v0, p0, v1

    .line 367
    .line 368
    invoke-static {p1, p0}, Lcom/alibaba/fastjson/JSON;->toJSONString(Ljava/lang/Object;[Lcom/alibaba/fastjson/serializer/SerializerFeature;)Ljava/lang/String;

    .line 369
    .line 370
    .line 371
    move-result-object p0

    .line 372
    const-string p1, "application/json"

    .line 373
    .line 374
    invoke-interface {p2, p1, p0}, LA7/e;->send(Ljava/lang/String;Ljava/lang/String;)V

    .line 375
    .line 376
    .line 377
    :goto_6
    return-void
.end method

.method private static synthetic lambda$scanController$4(Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;LA7/c;LA7/e;)V
    .locals 13

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const-class v2, Lcom/auraudio/music/media/api/annation/RequestParam;

    .line 4
    .line 5
    :try_start_0
    invoke-static {p2}, Lcom/auraudio/music/media/api/MediaServer;->allowCrossOrigin(LA7/e;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 9
    .line 10
    .line 11
    move-result-wide v3

    .line 12
    invoke-virtual {p0}, Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;->getController()Lcom/auraudio/music/media/api/controller/BaseController;

    .line 13
    .line 14
    .line 15
    move-result-object v5

    .line 16
    invoke-virtual {p0}, Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;->getControllerMethod()Ljava/lang/reflect/Method;

    .line 17
    .line 18
    .line 19
    move-result-object v6

    .line 20
    invoke-virtual {v6}, Ljava/lang/reflect/Method;->getParameterTypes()[Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    move-result-object v7

    .line 24
    array-length v7, v7

    .line 25
    if-nez v7, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;->getControllerMethod()Ljava/lang/reflect/Method;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    new-array v2, v1, [Ljava/lang/Object;

    .line 32
    .line 33
    invoke-virtual {p0, v5, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    goto/16 :goto_4

    .line 37
    .line 38
    :catchall_0
    move-exception p0

    .line 39
    goto/16 :goto_5

    .line 40
    .line 41
    :cond_0
    new-instance v5, Ljava/util/ArrayList;

    .line 42
    .line 43
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 44
    .line 45
    .line 46
    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 47
    .line 48
    const/16 v8, 0x1a

    .line 49
    .line 50
    if-lt v7, v8, :cond_b

    .line 51
    .line 52
    const/4 v7, 0x0

    .line 53
    :goto_0
    invoke-static {v6}, Lcom/auraudio/music/media/api/b;->a(Ljava/lang/reflect/Method;)[Ljava/lang/reflect/Parameter;

    .line 54
    .line 55
    .line 56
    move-result-object v8

    .line 57
    array-length v8, v8

    .line 58
    if-ge v7, v8, :cond_b

    .line 59
    .line 60
    invoke-static {v6}, Lcom/auraudio/music/media/api/b;->a(Ljava/lang/reflect/Method;)[Ljava/lang/reflect/Parameter;

    .line 61
    .line 62
    .line 63
    move-result-object v8

    .line 64
    aget-object v8, v8, v7

    .line 65
    .line 66
    sget-object v9, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 67
    .line 68
    new-instance v10, Ljava/lang/StringBuilder;

    .line 69
    .line 70
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 71
    .line 72
    .line 73
    const-string v11, "###parameter name: "

    .line 74
    .line 75
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-static {v8}, Lcom/auraudio/music/media/api/d;->a(Ljava/lang/reflect/Parameter;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v11

    .line 82
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    const-string v11, " type: "

    .line 86
    .line 87
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-static {v8}, Lcom/auraudio/music/media/api/c;->a(Ljava/lang/reflect/Parameter;)Ljava/lang/Class;

    .line 91
    .line 92
    .line 93
    move-result-object v11

    .line 94
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    const-string v11, " annotation requestParam: "

    .line 98
    .line 99
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-static {v8, v2}, Lcom/auraudio/music/media/api/e;->a(Ljava/lang/reflect/Parameter;Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 103
    .line 104
    .line 105
    move-result-object v11

    .line 106
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v10

    .line 113
    invoke-virtual {v9, v10}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    invoke-static {v8, v2}, Lcom/auraudio/music/media/api/e;->a(Ljava/lang/reflect/Parameter;Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 117
    .line 118
    .line 119
    move-result-object v9

    .line 120
    check-cast v9, Lcom/auraudio/music/media/api/annation/RequestParam;

    .line 121
    .line 122
    if-eqz v9, :cond_8

    .line 123
    .line 124
    invoke-interface {p1}, LA7/c;->d()Lv7/G;

    .line 125
    .line 126
    .line 127
    move-result-object v10

    .line 128
    invoke-interface {v9}, Lcom/auraudio/music/media/api/annation/RequestParam;->name()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v11

    .line 132
    invoke-virtual {v10, v11}, Lv7/G;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v10

    .line 136
    invoke-static {v8}, Lcom/auraudio/music/media/api/c;->a(Ljava/lang/reflect/Parameter;)Ljava/lang/Class;

    .line 137
    .line 138
    .line 139
    move-result-object v11

    .line 140
    const-class v12, Ljava/lang/String;

    .line 141
    .line 142
    if-ne v11, v12, :cond_2

    .line 143
    .line 144
    if-eqz v10, :cond_1

    .line 145
    .line 146
    goto :goto_1

    .line 147
    :cond_1
    invoke-interface {v9}, Lcom/auraudio/music/media/api/annation/RequestParam;->defaultValue()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v10

    .line 151
    :goto_1
    invoke-interface {v5, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    goto :goto_3

    .line 155
    :cond_2
    invoke-static {v8}, Lcom/auraudio/music/media/api/c;->a(Ljava/lang/reflect/Parameter;)Ljava/lang/Class;

    .line 156
    .line 157
    .line 158
    move-result-object v11

    .line 159
    sget-object v12, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 160
    .line 161
    if-eq v11, v12, :cond_6

    .line 162
    .line 163
    invoke-static {v8}, Lcom/auraudio/music/media/api/c;->a(Ljava/lang/reflect/Parameter;)Ljava/lang/Class;

    .line 164
    .line 165
    .line 166
    move-result-object v11

    .line 167
    const-class v12, Ljava/lang/Integer;

    .line 168
    .line 169
    if-ne v11, v12, :cond_3

    .line 170
    .line 171
    goto :goto_2

    .line 172
    :cond_3
    invoke-static {v8}, Lcom/auraudio/music/media/api/c;->a(Ljava/lang/reflect/Parameter;)Ljava/lang/Class;

    .line 173
    .line 174
    .line 175
    move-result-object v11

    .line 176
    sget-object v12, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    .line 177
    .line 178
    if-eq v11, v12, :cond_4

    .line 179
    .line 180
    invoke-static {v8}, Lcom/auraudio/music/media/api/c;->a(Ljava/lang/reflect/Parameter;)Ljava/lang/Class;

    .line 181
    .line 182
    .line 183
    move-result-object v8

    .line 184
    const-class v11, Ljava/lang/Long;

    .line 185
    .line 186
    if-ne v8, v11, :cond_a

    .line 187
    .line 188
    :cond_4
    if-nez v10, :cond_5

    .line 189
    .line 190
    invoke-interface {v9}, Lcom/auraudio/music/media/api/annation/RequestParam;->defaultValue()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v10

    .line 194
    :cond_5
    invoke-static {v10}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 195
    .line 196
    .line 197
    move-result-wide v8

    .line 198
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 199
    .line 200
    .line 201
    move-result-object v8

    .line 202
    invoke-interface {v5, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    goto :goto_3

    .line 206
    :cond_6
    :goto_2
    if-nez v10, :cond_7

    .line 207
    .line 208
    invoke-interface {v9}, Lcom/auraudio/music/media/api/annation/RequestParam;->defaultValue()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v10

    .line 212
    :cond_7
    invoke-static {v10}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 213
    .line 214
    .line 215
    move-result v8

    .line 216
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 217
    .line 218
    .line 219
    move-result-object v8

    .line 220
    invoke-interface {v5, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    goto :goto_3

    .line 224
    :cond_8
    invoke-static {v8}, Lcom/auraudio/music/media/api/c;->a(Ljava/lang/reflect/Parameter;)Ljava/lang/Class;

    .line 225
    .line 226
    .line 227
    move-result-object v9

    .line 228
    const-class v10, LA7/c;

    .line 229
    .line 230
    invoke-virtual {v9, v10}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 231
    .line 232
    .line 233
    move-result v9

    .line 234
    if-eqz v9, :cond_9

    .line 235
    .line 236
    invoke-interface {v5, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    goto :goto_3

    .line 240
    :cond_9
    invoke-static {v8}, Lcom/auraudio/music/media/api/c;->a(Ljava/lang/reflect/Parameter;)Ljava/lang/Class;

    .line 241
    .line 242
    .line 243
    move-result-object v8

    .line 244
    const-class v9, LA7/e;

    .line 245
    .line 246
    invoke-virtual {v8, v9}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 247
    .line 248
    .line 249
    move-result v8

    .line 250
    if-eqz v8, :cond_a

    .line 251
    .line 252
    invoke-interface {v5, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 253
    .line 254
    .line 255
    :cond_a
    :goto_3
    add-int/2addr v7, v0

    .line 256
    goto/16 :goto_0

    .line 257
    .line 258
    :cond_b
    invoke-virtual {p0}, Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;->getControllerMethod()Ljava/lang/reflect/Method;

    .line 259
    .line 260
    .line 261
    move-result-object v2

    .line 262
    invoke-virtual {p0}, Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;->getController()Lcom/auraudio/music/media/api/controller/BaseController;

    .line 263
    .line 264
    .line 265
    move-result-object p0

    .line 266
    invoke-interface {v5}, Ljava/util/List;->toArray()[Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v5

    .line 270
    invoke-virtual {v2, p0, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    :goto_4
    new-instance p0, Ljava/lang/StringBuilder;

    .line 274
    .line 275
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 276
    .line 277
    .line 278
    const-string v2, "###\u8bf7\u6c42:method:post,path:"

    .line 279
    .line 280
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 281
    .line 282
    .line 283
    invoke-interface {p1}, LA7/c;->getPath()Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object v2

    .line 287
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 288
    .line 289
    .line 290
    const-string v2, ",take:"

    .line 291
    .line 292
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 293
    .line 294
    .line 295
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 296
    .line 297
    .line 298
    move-result-wide v5

    .line 299
    sub-long/2addr v5, v3

    .line 300
    invoke-virtual {p0, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 301
    .line 302
    .line 303
    const-string v2, "ms,Origin:"

    .line 304
    .line 305
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 306
    .line 307
    .line 308
    invoke-interface {p1}, LA7/c;->getHeaders()Lv7/B;

    .line 309
    .line 310
    .line 311
    move-result-object p1

    .line 312
    const-string v2, "Origin"

    .line 313
    .line 314
    invoke-virtual {p1, v2}, Lv7/B;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 315
    .line 316
    .line 317
    move-result-object p1

    .line 318
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 319
    .line 320
    .line 321
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object p0

    .line 325
    invoke-static {p0}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 326
    .line 327
    .line 328
    goto :goto_6

    .line 329
    :goto_5
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 330
    .line 331
    .line 332
    new-instance p1, Lcom/auraudio/music/media/api/controller/BaseController$ApiResponse;

    .line 333
    .line 334
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 335
    .line 336
    .line 337
    move-result-object v2

    .line 338
    if-eqz v2, :cond_c

    .line 339
    .line 340
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 341
    .line 342
    .line 343
    move-result-object p0

    .line 344
    :cond_c
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    move-result-object p0

    .line 348
    const/4 v2, 0x0

    .line 349
    const/16 v3, 0x3e8

    .line 350
    .line 351
    invoke-direct {p1, v3, p0, v2}, Lcom/auraudio/music/media/api/controller/BaseController$ApiResponse;-><init>(ILjava/lang/String;Ljava/lang/Object;)V

    .line 352
    .line 353
    .line 354
    new-array p0, v0, [Lcom/alibaba/fastjson/serializer/SerializerFeature;

    .line 355
    .line 356
    sget-object v0, Lcom/alibaba/fastjson/serializer/SerializerFeature;->DisableCircularReferenceDetect:Lcom/alibaba/fastjson/serializer/SerializerFeature;

    .line 357
    .line 358
    aput-object v0, p0, v1

    .line 359
    .line 360
    invoke-static {p1, p0}, Lcom/alibaba/fastjson/JSON;->toJSONString(Ljava/lang/Object;[Lcom/alibaba/fastjson/serializer/SerializerFeature;)Ljava/lang/String;

    .line 361
    .line 362
    .line 363
    move-result-object p0

    .line 364
    const-string p1, "application/json"

    .line 365
    .line 366
    invoke-interface {p2, p1, p0}, LA7/e;->send(Ljava/lang/String;Ljava/lang/String;)V

    .line 367
    .line 368
    .line 369
    :goto_6
    return-void
.end method

.method private static scanController(LA7/b;)V
    .locals 8

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v1, ".media.api.controller"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-static {v1, v0}, Lcom/auraudio/music/media/api/util/RequestMappingUtil;->scan(Landroid/content/Context;Ljava/lang/String;)Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    new-instance v1, Lcom/auraudio/music/media/api/h;

    .line 35
    .line 36
    invoke-direct {v1}, Lcom/auraudio/music/media/api/h;-><init>()V

    .line 37
    .line 38
    .line 39
    const-string v2, "OPTIONS"

    .line 40
    .line 41
    const-string v3, "/user/login"

    .line 42
    .line 43
    invoke-virtual {p0, v2, v3, v1}, LA7/s;->f(Ljava/lang/String;Ljava/lang/String;LA7/v;)V

    .line 44
    .line 45
    .line 46
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-eqz v1, :cond_3

    .line 55
    .line 56
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    check-cast v1, Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;

    .line 61
    .line 62
    new-instance v2, Ljava/lang/StringBuilder;

    .line 63
    .line 64
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 65
    .line 66
    .line 67
    const-string v3, "###reqRouter name:"

    .line 68
    .line 69
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v1}, Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;->getRouterRegex()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    invoke-static {v2}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v1}, Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;->getActionMethod()[Lcom/auraudio/music/media/api/annation/RequestMethod;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    array-length v3, v2

    .line 91
    const/4 v4, 0x0

    .line 92
    :goto_0
    if-ge v4, v3, :cond_0

    .line 93
    .line 94
    aget-object v5, v2, v4

    .line 95
    .line 96
    iget-object v6, v5, Lcom/auraudio/music/media/api/annation/RequestMethod;->value:Ljava/lang/String;

    .line 97
    .line 98
    const-string v7, "get"

    .line 99
    .line 100
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v6

    .line 104
    if-eqz v6, :cond_1

    .line 105
    .line 106
    invoke-virtual {v1}, Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;->getRouterRegex()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v6

    .line 110
    new-instance v7, Lcom/auraudio/music/media/api/i;

    .line 111
    .line 112
    invoke-direct {v7, v1}, Lcom/auraudio/music/media/api/i;-><init>(Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p0, v6, v7}, LA7/s;->m(Ljava/lang/String;LA7/v;)V

    .line 116
    .line 117
    .line 118
    :cond_1
    const-string v6, "post"

    .line 119
    .line 120
    iget-object v5, v5, Lcom/auraudio/music/media/api/annation/RequestMethod;->value:Ljava/lang/String;

    .line 121
    .line 122
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v5

    .line 126
    if-eqz v5, :cond_2

    .line 127
    .line 128
    invoke-virtual {v1}, Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;->getRouterRegex()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v5

    .line 132
    new-instance v6, Lcom/auraudio/music/media/api/j;

    .line 133
    .line 134
    invoke-direct {v6, v1}, Lcom/auraudio/music/media/api/j;-><init>(Lcom/auraudio/music/media/api/util/RequestMappingUtil$ReqRouter;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p0, v5, v6}, LA7/s;->w(Ljava/lang/String;LA7/v;)V

    .line 138
    .line 139
    .line 140
    :cond_2
    add-int/lit8 v4, v4, 0x1

    .line 141
    .line 142
    goto :goto_0

    .line 143
    :cond_3
    return-void
.end method


# virtual methods
.method public start(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/media/api/MediaServer;->createHttpServer(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public stop()V
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/media/api/MediaServer;->_httpServer:LA7/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LA7/b;->Q()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lcom/auraudio/music/media/api/MediaServer;->isStarted:Z

    .line 10
    .line 11
    return-void
.end method
