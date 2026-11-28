.class public Lcom/auraudio/music/media/api/protocol/core/BtServerManager;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/media/api/protocol/core/BtServerManager$InstanceHolder;,
        Lcom/auraudio/music/media/api/protocol/core/BtServerManager$OnClientAcceptListener;,
        Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;
    }
.end annotation


# instance fields
.field private cmdReqRouters:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/music/media/api/util/RequestMappingUtil$CmdReqRouter;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/media/api/protocol/core/BtServerManager$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/media/api/protocol/core/BtServerManager;-><init>()V

    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/media/api/protocol/core/BtServerManager;Lcom/auraudio/music/media/api/protocol/core/BtServerManager$OnClientAcceptListener;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/media/api/protocol/core/BtServerManager;->lambda$doAcceptClient$3(Lcom/auraudio/music/media/api/protocol/core/BtServerManager$OnClientAcceptListener;)V

    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/media/api/protocol/core/BtServerManager;Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/media/api/protocol/core/BtServerManager;->lambda$doAcceptClient$2(Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;)V

    return-void
.end method

.method public static synthetic c(I)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/media/api/protocol/core/BtServerManager;->lambda$start$0(I)V

    return-void
.end method

.method public static synthetic d()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/media/api/protocol/core/BtServerManager;->lambda$stop$1()V

    return-void
.end method

.method private doAcceptClient(Lcom/auraudio/music/media/api/protocol/core/BtServerManager$OnClientAcceptListener;)V
    .locals 2
    .annotation build Lf/b0;
        value = "android.permission.BLUETOOTH_CONNECT"
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/Thread;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/media/api/protocol/core/d;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/media/api/protocol/core/d;-><init>(Lcom/auraudio/music/media/api/protocol/core/BtServerManager;Lcom/auraudio/music/media/api/protocol/core/BtServerManager$OnClientAcceptListener;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static getInstance()Lcom/auraudio/music/media/api/protocol/core/BtServerManager;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$InstanceHolder;->access$100()Lcom/auraudio/music/media/api/protocol/core/BtServerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private synthetic lambda$doAcceptClient$2(Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;)V
    .locals 9

    .line 1
    const-class v0, Lcom/auraudio/music/media/api/annation/RequestParam;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/media/api/protocol/core/BtServerManager;->cmdReqRouters:Ljava/util/Map;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/media/api/protocol/core/BtServerManager;->scanControllers()V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/media/api/protocol/core/BtServerManager;->cmdReqRouters:Ljava/util/Map;

    .line 11
    .line 12
    invoke-interface {p2}, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;->getCmd()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Lcom/auraudio/music/media/api/util/RequestMappingUtil$CmdReqRouter;

    .line 25
    .line 26
    if-nez v1, :cond_1

    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    :try_start_0
    invoke-virtual {v1}, Lcom/auraudio/music/media/api/util/RequestMappingUtil$CmdReqRouter;->getControllerMethod()Ljava/lang/reflect/Method;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v2}, Ljava/lang/reflect/Method;->getParameterTypes()[Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    array-length v3, v3

    .line 38
    const/4 v4, 0x0

    .line 39
    if-nez v3, :cond_2

    .line 40
    .line 41
    invoke-virtual {v1}, Lcom/auraudio/music/media/api/util/RequestMappingUtil$CmdReqRouter;->getController()Lcom/auraudio/music/media/api/controller/BaseController;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    new-array p2, v4, [Ljava/lang/Object;

    .line 46
    .line 47
    invoke-virtual {v2, p1, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    goto/16 :goto_5

    .line 51
    .line 52
    :catchall_0
    move-exception p1

    .line 53
    goto/16 :goto_4

    .line 54
    .line 55
    :cond_2
    new-instance v3, Ljava/util/ArrayList;

    .line 56
    .line 57
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 58
    .line 59
    .line 60
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 61
    .line 62
    const/16 v6, 0x1a

    .line 63
    .line 64
    if-lt v5, v6, :cond_a

    .line 65
    .line 66
    :goto_0
    invoke-static {v2}, Lcom/auraudio/music/media/api/b;->a(Ljava/lang/reflect/Method;)[Ljava/lang/reflect/Parameter;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    array-length v5, v5

    .line 71
    if-ge v4, v5, :cond_a

    .line 72
    .line 73
    invoke-static {v2}, Lcom/auraudio/music/media/api/b;->a(Ljava/lang/reflect/Method;)[Ljava/lang/reflect/Parameter;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    aget-object v5, v5, v4

    .line 78
    .line 79
    sget-object v6, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 80
    .line 81
    new-instance v7, Ljava/lang/StringBuilder;

    .line 82
    .line 83
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 84
    .line 85
    .line 86
    const-string v8, "###parameter name: "

    .line 87
    .line 88
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-static {v5}, Lcom/auraudio/music/media/api/d;->a(Ljava/lang/reflect/Parameter;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v8

    .line 95
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    const-string v8, " type: "

    .line 99
    .line 100
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-static {v5}, Lcom/auraudio/music/media/api/c;->a(Ljava/lang/reflect/Parameter;)Ljava/lang/Class;

    .line 104
    .line 105
    .line 106
    move-result-object v8

    .line 107
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    const-string v8, " annotation requestParam: "

    .line 111
    .line 112
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-static {v5, v0}, Lcom/auraudio/music/media/api/e;->a(Ljava/lang/reflect/Parameter;Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 116
    .line 117
    .line 118
    move-result-object v8

    .line 119
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v7

    .line 126
    invoke-virtual {v6, v7}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    invoke-static {v5, v0}, Lcom/auraudio/music/media/api/e;->a(Ljava/lang/reflect/Parameter;Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 130
    .line 131
    .line 132
    move-result-object v6

    .line 133
    check-cast v6, Lcom/auraudio/music/media/api/annation/RequestParam;

    .line 134
    .line 135
    if-eqz v6, :cond_8

    .line 136
    .line 137
    instance-of v7, p2, Lcom/auraudio/music/media/api/protocol/core/ParameterGetter;

    .line 138
    .line 139
    if-eqz v7, :cond_9

    .line 140
    .line 141
    move-object v7, p2

    .line 142
    check-cast v7, Lcom/auraudio/music/media/api/protocol/core/ParameterGetter;

    .line 143
    .line 144
    invoke-interface {v6}, Lcom/auraudio/music/media/api/annation/RequestParam;->name()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v8

    .line 148
    invoke-interface {v7, v8}, Lcom/auraudio/music/media/api/protocol/core/ParameterGetter;->getValue(Ljava/lang/String;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v7

    .line 152
    if-eqz v7, :cond_3

    .line 153
    .line 154
    invoke-interface {v3, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    goto :goto_3

    .line 158
    :cond_3
    invoke-static {v5}, Lcom/auraudio/music/media/api/c;->a(Ljava/lang/reflect/Parameter;)Ljava/lang/Class;

    .line 159
    .line 160
    .line 161
    move-result-object v7

    .line 162
    sget-object v8, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 163
    .line 164
    if-eq v7, v8, :cond_7

    .line 165
    .line 166
    invoke-static {v5}, Lcom/auraudio/music/media/api/c;->a(Ljava/lang/reflect/Parameter;)Ljava/lang/Class;

    .line 167
    .line 168
    .line 169
    move-result-object v7

    .line 170
    const-class v8, Ljava/lang/Integer;

    .line 171
    .line 172
    if-ne v7, v8, :cond_4

    .line 173
    .line 174
    goto :goto_2

    .line 175
    :cond_4
    invoke-static {v5}, Lcom/auraudio/music/media/api/c;->a(Ljava/lang/reflect/Parameter;)Ljava/lang/Class;

    .line 176
    .line 177
    .line 178
    move-result-object v7

    .line 179
    sget-object v8, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    .line 180
    .line 181
    if-eq v7, v8, :cond_6

    .line 182
    .line 183
    invoke-static {v5}, Lcom/auraudio/music/media/api/c;->a(Ljava/lang/reflect/Parameter;)Ljava/lang/Class;

    .line 184
    .line 185
    .line 186
    move-result-object v5

    .line 187
    const-class v7, Ljava/lang/Long;

    .line 188
    .line 189
    if-ne v5, v7, :cond_5

    .line 190
    .line 191
    goto :goto_1

    .line 192
    :cond_5
    invoke-interface {v6}, Lcom/auraudio/music/media/api/annation/RequestParam;->defaultValue()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v5

    .line 196
    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    goto :goto_3

    .line 200
    :cond_6
    :goto_1
    invoke-interface {v6}, Lcom/auraudio/music/media/api/annation/RequestParam;->defaultValue()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v5

    .line 204
    invoke-static {v5}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 205
    .line 206
    .line 207
    move-result-wide v5

    .line 208
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 209
    .line 210
    .line 211
    move-result-object v5

    .line 212
    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    goto :goto_3

    .line 216
    :cond_7
    :goto_2
    invoke-interface {v6}, Lcom/auraudio/music/media/api/annation/RequestParam;->defaultValue()Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v5

    .line 220
    invoke-static {v5}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 221
    .line 222
    .line 223
    move-result v5

    .line 224
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 225
    .line 226
    .line 227
    move-result-object v5

    .line 228
    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 229
    .line 230
    .line 231
    goto :goto_3

    .line 232
    :cond_8
    invoke-static {v5}, Lcom/auraudio/music/media/api/c;->a(Ljava/lang/reflect/Parameter;)Ljava/lang/Class;

    .line 233
    .line 234
    .line 235
    move-result-object v5

    .line 236
    const-class v6, LA7/e;

    .line 237
    .line 238
    invoke-virtual {v5, v6}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 239
    .line 240
    .line 241
    move-result v5

    .line 242
    if-eqz v5, :cond_9

    .line 243
    .line 244
    new-instance v5, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;

    .line 245
    .line 246
    invoke-virtual {v1}, Lcom/auraudio/music/media/api/util/RequestMappingUtil$CmdReqRouter;->getCmd()I

    .line 247
    .line 248
    .line 249
    move-result v6

    .line 250
    invoke-direct {v5, p1, v6}, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;-><init>(Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;I)V

    .line 251
    .line 252
    .line 253
    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    :cond_9
    :goto_3
    add-int/lit8 v4, v4, 0x1

    .line 257
    .line 258
    goto/16 :goto_0

    .line 259
    .line 260
    :cond_a
    invoke-virtual {v1}, Lcom/auraudio/music/media/api/util/RequestMappingUtil$CmdReqRouter;->getController()Lcom/auraudio/music/media/api/controller/BaseController;

    .line 261
    .line 262
    .line 263
    move-result-object p1

    .line 264
    invoke-interface {v3}, Ljava/util/List;->toArray()[Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object p2

    .line 268
    invoke-virtual {v2, p1, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 269
    .line 270
    .line 271
    goto :goto_5

    .line 272
    :goto_4
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 273
    .line 274
    .line 275
    :goto_5
    return-void
.end method

.method private synthetic lambda$doAcceptClient$3(Lcom/auraudio/music/media/api/protocol/core/BtServerManager$OnClientAcceptListener;)V
    .locals 3

    .line 1
    :cond_0
    :goto_0
    invoke-static {}, Lcom/auraudio/music/media/api/protocol/core/BtServer;->getInstance()Lcom/auraudio/music/media/api/protocol/core/BtServer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/media/api/protocol/core/BtServer;->acceptClient()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, -0x1

    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;

    .line 13
    .line 14
    invoke-direct {v1, v0}, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;-><init>(I)V

    .line 15
    .line 16
    .line 17
    :try_start_0
    new-instance v2, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$1;

    .line 18
    .line 19
    invoke-direct {v2, p0, p1, v0}, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$1;-><init>(Lcom/auraudio/music/media/api/protocol/core/BtServerManager;Lcom/auraudio/music/media/api/protocol/core/BtServerManager$OnClientAcceptListener;I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1, v2}, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;->process(Lcom/auraudio/music/media/api/protocol/core/MainSerialManager$SerialOpenCallBack;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :catch_0
    move-exception v0

    .line 27
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 28
    .line 29
    .line 30
    :goto_1
    new-instance v0, Lcom/auraudio/music/media/api/protocol/core/c;

    .line 31
    .line 32
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/media/api/protocol/core/c;-><init>(Lcom/auraudio/music/media/api/protocol/core/BtServerManager;Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, v0}, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;->setReceiveCallback(Lcom/auraudio/music/media/api/protocol/core/MainSerialWorker$ReceiveCallback;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0
.end method

.method private static synthetic lambda$start$0(I)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "acceptClient: "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const-string v0, "BtServerManager"

    .line 19
    .line 20
    invoke-static {v0, p0}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method private static synthetic lambda$stop$1()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/media/api/protocol/core/BtServer;->getInstance()Lcom/auraudio/music/media/api/protocol/core/BtServer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/media/api/protocol/core/BtServer;->close()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public init()V
    .locals 1
    .annotation build Lf/b0;
        value = "android.permission.BLUETOOTH_CONNECT"
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/media/api/protocol/core/BtServer;->getInstance()Lcom/auraudio/music/media/api/protocol/core/BtServer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/media/api/protocol/core/BtServer;->initClassicBluetooth()I

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public scanControllers()V
    .locals 2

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
    invoke-static {v1, v0}, Lcom/auraudio/music/media/api/util/RequestMappingUtil;->scanCmd(Landroid/content/Context;Ljava/lang/String;)Ljava/util/Map;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iput-object v0, p0, Lcom/auraudio/music/media/api/protocol/core/BtServerManager;->cmdReqRouters:Ljava/util/Map;

    .line 35
    .line 36
    return-void
.end method

.method public start(Lcom/auraudio/music/media/api/protocol/core/base/Callback;)V
    .locals 1
    .annotation build Lf/b0;
        value = "android.permission.BLUETOOTH_CONNECT"
    .end annotation

    .line 1
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/media/api/protocol/core/BtServer;->getInstance()Lcom/auraudio/music/media/api/protocol/core/BtServer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/media/api/protocol/core/BtServer;->listen()V

    .line 6
    .line 7
    .line 8
    const-string v0, ""

    .line 9
    .line 10
    invoke-interface {p1, v0}, Lcom/auraudio/music/media/api/protocol/core/base/Callback;->onSuccess(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    new-instance v0, Lcom/auraudio/music/media/api/protocol/core/b;

    .line 14
    .line 15
    invoke-direct {v0}, Lcom/auraudio/music/media/api/protocol/core/b;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-direct {p0, v0}, Lcom/auraudio/music/media/api/protocol/core/BtServerManager;->doAcceptClient(Lcom/auraudio/music/media/api/protocol/core/BtServerManager$OnClientAcceptListener;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catch_0
    move-exception v0

    .line 23
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 24
    .line 25
    .line 26
    invoke-interface {p1, v0}, Lcom/auraudio/music/media/api/protocol/core/base/Callback;->onFailure(Ljava/lang/Throwable;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    return-void
.end method

.method public stop()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/Thread;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/media/api/protocol/core/a;

    .line 4
    .line 5
    invoke-direct {v1}, Lcom/auraudio/music/media/api/protocol/core/a;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 12
    .line 13
    .line 14
    return-void
.end method
