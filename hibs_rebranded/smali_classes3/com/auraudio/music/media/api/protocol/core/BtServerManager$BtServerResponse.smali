.class public Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LA7/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/media/api/protocol/core/BtServerManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "BtServerResponse"
.end annotation


# instance fields
.field private final cmd:I

.field private final sm:Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;->sm:Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;

    .line 5
    .line 6
    iput p2, p0, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;->cmd:I

    .line 7
    .line 8
    return-void
.end method

.method public static synthetic access$200([BII)[B
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;->getFrameData([BII)[B

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;)Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;->sm:Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;->cmd:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;III[BLcom/auraudio/music/media/api/protocol/core/command/send/SendData$IsMyResponse;Ljava/lang/Class;Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd$CmdCallback;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;->sendData(Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;III[BLcom/auraudio/music/media/api/protocol/core/command/send/SendData$IsMyResponse;Ljava/lang/Class;Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd$CmdCallback;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;->lambda$send$0(Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;)Z

    move-result p0

    return p0
.end method

.method private static getFrameData([BII)[B
    .locals 2

    .line 1
    add-int/lit8 p1, p1, -0x1

    .line 2
    .line 3
    mul-int p1, p1, p2

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    if-gez p1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    :cond_0
    array-length v1, p0

    .line 10
    sub-int/2addr v1, p1

    .line 11
    invoke-static {p2, v1}, Ljava/lang/Math;->min(II)I

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    new-array v1, p2, [B

    .line 16
    .line 17
    invoke-static {p0, p1, v1, v0, p2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 18
    .line 19
    .line 20
    return-object v1
.end method

.method private synthetic lambda$send$0(Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvCommand;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAck;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAck;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAck;->getSourceCmd()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    iget v0, p0, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;->cmd:I

    .line 12
    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    :goto_0
    return p1
.end method

.method private static sendData(Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;III[BLcom/auraudio/music/media/api/protocol/core/command/send/SendData$IsMyResponse;Ljava/lang/Class;Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd$CmdCallback;)V
    .locals 0

    .line 1
    if-le p2, p3, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-virtual/range {p0 .. p7}, Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;->sendData(III[BLcom/auraudio/music/media/api/protocol/core/command/send/SendData$IsMyResponse;Ljava/lang/Class;Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd$CmdCallback;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public code()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    return v0
.end method

.method public code(I)LA7/e;
    .locals 0

    .line 2
    return-object p0
.end method

.method public end()V
    .locals 0

    return-void
.end method

.method public getClosedCallback()Ls7/a;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public getHeaders()Lv7/B;
    .locals 1

    .line 1
    new-instance v0, Lv7/B;

    .line 2
    .line 3
    invoke-direct {v0}, Lv7/B;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public getHttpVersion()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    return-object v0
.end method

.method public getRequest()LA7/c;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public getServer()Lr7/y;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public getSocket()Lr7/A;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public getWriteableCallback()Ls7/j;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public isOpen()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public onCompleted(Ljava/lang/Exception;)V
    .locals 0

    return-void
.end method

.method public proxy(Lv7/n;)V
    .locals 0

    .line 1
    return-void
.end method

.method public redirect(Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public send(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public send(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 11
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-virtual {p2, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object p2

    .line 12
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "send: data.length:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    array-length v1, p2

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/hiby/music/sdk/util/LogPlus;->d(Ljava/lang/String;)V

    .line 13
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;->send(Ljava/lang/String;[B)V

    return-void
.end method

.method public send(Ljava/lang/String;Ljava/nio/ByteBuffer;)V
    .locals 0

    .line 2
    return-void
.end method

.method public send(Ljava/lang/String;Lr7/G;)V
    .locals 0

    .line 3
    return-void
.end method

.method public send(Ljava/lang/String;[B)V
    .locals 10

    .line 6
    array-length p1, p2

    int-to-double v0, p1

    const/16 p1, 0x200

    int-to-double v2, p1

    div-double/2addr v0, v2

    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v0

    double-to-int v0, v0

    .line 7
    new-instance v1, Lcom/auraudio/music/media/api/protocol/core/e;

    invoke-direct {v1, p0}, Lcom/auraudio/music/media/api/protocol/core/e;-><init>(Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;)V

    .line 8
    new-instance v9, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse$1;

    move-object v2, v9

    move-object v3, p0

    move v4, v0

    move-object v5, p2

    move v6, p1

    move-object v7, v1

    invoke-direct/range {v2 .. v7}, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse$1;-><init>(Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;I[BILcom/auraudio/music/media/api/protocol/core/command/send/SendData$IsMyResponse;)V

    const/4 v4, 0x1

    .line 9
    invoke-static {p2, v4, p1}, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;->getFrameData([BII)[B

    move-result-object v6

    .line 10
    iget-object v2, p0, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;->sm:Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;

    iget v3, p0, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;->cmd:I

    const-class v8, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAck;

    move v5, v0

    invoke-static/range {v2 .. v9}, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;->sendData(Lcom/auraudio/music/media/api/protocol/core/MainSerialManager;III[BLcom/auraudio/music/media/api/protocol/core/command/send/SendData$IsMyResponse;Ljava/lang/Class;Lcom/auraudio/music/media/api/protocol/core/command/send/SendCmd$CmdCallback;)V

    return-void
.end method

.method public send(Lorg/json/JSONArray;)V
    .locals 0

    .line 4
    return-void
.end method

.method public send(Lorg/json/JSONObject;)V
    .locals 0

    .line 5
    return-void
.end method

.method public sendBody(LB7/a;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LB7/a<",
            "TT;>;TT;)V"
        }
    .end annotation

    .line 1
    return-void
.end method

.method public sendFile(Ljava/io/File;)V
    .locals 0

    return-void
.end method

.method public sendStream(Ljava/io/InputStream;J)V
    .locals 0

    .line 1
    const/4 p2, 0x0

    .line 2
    new-array p2, p2, [B

    .line 3
    .line 4
    :try_start_0
    invoke-static {p1}, Lorg/apache/commons/io/IOUtils;->toByteArray(Ljava/io/InputStream;)[B

    .line 5
    .line 6
    .line 7
    move-result-object p2
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    goto :goto_0

    .line 9
    :catch_0
    move-exception p1

    .line 10
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 11
    .line 12
    .line 13
    :goto_0
    const-string p1, "application/octet-stream"

    .line 14
    .line 15
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/media/api/protocol/core/BtServerManager$BtServerResponse;->send(Ljava/lang/String;[B)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public setClosedCallback(Ls7/a;)V
    .locals 0

    .line 1
    return-void
.end method

.method public setContentType(Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public setHttpVersion(Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public setSocket(Lr7/A;)V
    .locals 0

    .line 1
    return-void
.end method

.method public setWriteableCallback(Ls7/j;)V
    .locals 0

    .line 1
    return-void
.end method

.method public write(Lr7/G;)V
    .locals 0

    .line 1
    return-void
.end method

.method public writeHead()V
    .locals 0

    return-void
.end method
