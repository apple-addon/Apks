.class public Lcom/hiby/music/smartlink/hl/SmartHL;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hiby/music/smartlink/hl/SmartHL$LazyHolder;,
        Lcom/hiby/music/smartlink/hl/SmartHL$SmartHLEventListener;
    }
.end annotation


# static fields
.field private static final path:Ljava/lang/String;


# instance fields
.field private mConnection2Name:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private mHandle2Name:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private mName2SmartHLEvent:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/hiby/music/smartlink/hl/SmartHL$SmartHLEventListener;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const-string v0, "hibylink"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v2}, Ljava/io/File;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    sget-object v2, Ljava/io/File;->separator:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v3, "HiByMusic"

    .line 28
    .line 29
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sput-object v0, Lcom/hiby/music/smartlink/hl/SmartHL;->path:Ljava/lang/String;

    .line 46
    .line 47
    return-void
.end method

.method private constructor <init>()V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/hiby/music/smartlink/hl/SmartHL;->mName2SmartHLEvent:Ljava/util/HashMap;

    .line 4
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/hiby/music/smartlink/hl/SmartHL;->mHandle2Name:Ljava/util/HashMap;

    .line 5
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/hiby/music/smartlink/hl/SmartHL;->mConnection2Name:Ljava/util/HashMap;

    .line 6
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/hl/SmartHL;->native_init()I

    return-void
.end method

.method public synthetic constructor <init>(Lcom/hiby/music/smartlink/hl/SmartHL$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/hiby/music/smartlink/hl/SmartHL;-><init>()V

    return-void
.end method

.method public static callAction(II[Lcom/hiby/music/smartlink/hl/HLBasicValue;ILcom/hiby/music/smartlink/hl/ExtraArgs;)I
    .locals 6

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/hl/SmartHL;->getInstance()Lcom/hiby/music/smartlink/hl/SmartHL;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    move v1, p0

    .line 6
    move v2, p1

    .line 7
    move-object v3, p2

    .line 8
    move v4, p3

    .line 9
    move-object v5, p4

    .line 10
    invoke-virtual/range {v0 .. v5}, Lcom/hiby/music/smartlink/hl/SmartHL;->native_hlc_service_action_call(II[Lcom/hiby/music/smartlink/hl/HLBasicValue;ILcom/hiby/music/smartlink/hl/ExtraArgs;)I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    return p0
.end method

.method public static checkAddress([B)Lcom/hiby/music/smartlink/source/Address;
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/hl/SmartHL;->getInstance()Lcom/hiby/music/smartlink/hl/SmartHL;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lcom/hiby/music/smartlink/hl/SmartHL;->native_hlc_broadcast_check([B)Lcom/hiby/music/smartlink/source/Address;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static closeConnection(I)I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/hl/SmartHL;->getInstance()Lcom/hiby/music/smartlink/hl/SmartHL;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lcom/hiby/music/smartlink/hl/SmartHL;->native_hlc_close_connection(I)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static getDevThroughput(I)I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/hl/SmartHL;->getInstance()Lcom/hiby/music/smartlink/hl/SmartHL;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lcom/hiby/music/smartlink/hl/SmartHL;->native_hl_get_com_dev_throughput(I)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method private static getFileSize(Ljava/io/File;)J
    .locals 2

    .line 1
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/io/File;->isFile()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    :try_start_0
    new-instance v0, Ljava/io/FileInputStream;

    .line 14
    .line 15
    invoke-direct {v0, p0}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/io/FileInputStream;->available()I

    .line 19
    .line 20
    .line 21
    move-result p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    int-to-long v0, p0

    .line 23
    return-wide v0

    .line 24
    :catch_0
    move-exception p0

    .line 25
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 26
    .line 27
    .line 28
    :cond_0
    const-wide/16 v0, 0x0

    .line 29
    .line 30
    return-wide v0
.end method

.method public static final getInstance()Lcom/hiby/music/smartlink/hl/SmartHL;
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/hl/SmartHL$LazyHolder;->access$100()Lcom/hiby/music/smartlink/hl/SmartHL;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private notifyActionCallBack(I[Lcom/hiby/music/smartlink/hl/HLBasicValue;[Lcom/hiby/music/smartlink/hl/HLBasicValue;Lcom/hiby/music/smartlink/hl/ExtraArgs;)I
    .locals 2

    .line 1
    invoke-virtual {p4}, Lcom/hiby/music/smartlink/hl/ExtraArgs;->getHandle()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/hiby/music/smartlink/hl/SmartHL;->mConnection2Name:Ljava/util/HashMap;

    .line 6
    .line 7
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/lang/String;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object v1, p0, Lcom/hiby/music/smartlink/hl/SmartHL;->mName2SmartHLEvent:Ljava/util/HashMap;

    .line 20
    .line 21
    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Lcom/hiby/music/smartlink/hl/SmartHL$SmartHLEventListener;

    .line 26
    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    invoke-interface {v0, p1, p2, p3, p4}, Lcom/hiby/music/smartlink/hl/SmartHL$SmartHLEventListener;->onActionCallBack(I[Lcom/hiby/music/smartlink/hl/HLBasicValue;[Lcom/hiby/music/smartlink/hl/HLBasicValue;Lcom/hiby/music/smartlink/hl/ExtraArgs;)I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    return p1

    .line 34
    :cond_0
    const/4 p1, -0x1

    .line 35
    return p1
.end method

.method private notifyCloseCallBack(I)I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/hl/SmartHL;->mHandle2Name:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/lang/String;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v1, p0, Lcom/hiby/music/smartlink/hl/SmartHL;->mName2SmartHLEvent:Ljava/util/HashMap;

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Lcom/hiby/music/smartlink/hl/SmartHL$SmartHLEventListener;

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    invoke-interface {v0, p1}, Lcom/hiby/music/smartlink/hl/SmartHL$SmartHLEventListener;->onClose(I)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    iget-object v1, p0, Lcom/hiby/music/smartlink/hl/SmartHL;->mHandle2Name:Ljava/util/HashMap;

    .line 30
    .line 31
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    return v0

    .line 39
    :cond_0
    const/4 p1, -0x1

    .line 40
    return p1
.end method

.method private notifyConnectionCallBack(ILcom/hiby/music/smartlink/hl/ExtraArgs;)I
    .locals 3

    .line 1
    invoke-virtual {p2}, Lcom/hiby/music/smartlink/hl/ExtraArgs;->getHandle()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/hiby/music/smartlink/hl/SmartHL;->mConnection2Name:Ljava/util/HashMap;

    .line 6
    .line 7
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Ljava/lang/String;

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    iget-object v2, p0, Lcom/hiby/music/smartlink/hl/SmartHL;->mName2SmartHLEvent:Ljava/util/HashMap;

    .line 20
    .line 21
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Lcom/hiby/music/smartlink/hl/SmartHL$SmartHLEventListener;

    .line 26
    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    invoke-interface {v1, v0, p1, p2}, Lcom/hiby/music/smartlink/hl/SmartHL$SmartHLEventListener;->onConnectionCallBack(IILcom/hiby/music/smartlink/hl/ExtraArgs;)I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    return p1

    .line 34
    :cond_0
    const/4 p1, -0x1

    .line 35
    return p1
.end method

.method private notifyNotifyCallback(I[Lcom/hiby/music/smartlink/hl/HLBasicValue;[Lcom/hiby/music/smartlink/hl/HLBasicValue;Lcom/hiby/music/smartlink/hl/ExtraArgs;)I
    .locals 2

    .line 1
    invoke-virtual {p4}, Lcom/hiby/music/smartlink/hl/ExtraArgs;->getHandle()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/hiby/music/smartlink/hl/SmartHL;->mConnection2Name:Ljava/util/HashMap;

    .line 6
    .line 7
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/lang/String;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object v1, p0, Lcom/hiby/music/smartlink/hl/SmartHL;->mName2SmartHLEvent:Ljava/util/HashMap;

    .line 20
    .line 21
    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Lcom/hiby/music/smartlink/hl/SmartHL$SmartHLEventListener;

    .line 26
    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    invoke-interface {v0, p1, p2, p3, p4}, Lcom/hiby/music/smartlink/hl/SmartHL$SmartHLEventListener;->onNotifyCallback(I[Lcom/hiby/music/smartlink/hl/HLBasicValue;[Lcom/hiby/music/smartlink/hl/HLBasicValue;Lcom/hiby/music/smartlink/hl/ExtraArgs;)I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    return p1

    .line 34
    :cond_0
    const/4 p1, -0x1

    .line 35
    return p1
.end method

.method private notifyOpenCallBack(Ljava/lang/String;I)I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/hl/SmartHL;->mName2SmartHLEvent:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/hiby/music/smartlink/hl/SmartHL$SmartHLEventListener;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {v0, p1, p2}, Lcom/hiby/music/smartlink/hl/SmartHL$SmartHLEventListener;->onOpen(Ljava/lang/String;I)I

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    iget-object v0, p0, Lcom/hiby/music/smartlink/hl/SmartHL;->mHandle2Name:Ljava/util/HashMap;

    .line 16
    .line 17
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    return p2

    .line 25
    :cond_0
    const/4 p1, 0x0

    .line 26
    return p1
.end method

.method private notifyReadCallBack(I[BI)I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/hl/SmartHL;->mHandle2Name:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/lang/String;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v1, p0, Lcom/hiby/music/smartlink/hl/SmartHL;->mName2SmartHLEvent:Ljava/util/HashMap;

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Lcom/hiby/music/smartlink/hl/SmartHL$SmartHLEventListener;

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    invoke-interface {v0, p1, p2, p3}, Lcom/hiby/music/smartlink/hl/SmartHL$SmartHLEventListener;->onRead(I[BI)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    return p1

    .line 30
    :cond_0
    const/4 p1, -0x1

    .line 31
    return p1
.end method

.method private notifyWriteCallBack(I[BI)I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/hl/SmartHL;->mHandle2Name:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/lang/String;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v1, p0, Lcom/hiby/music/smartlink/hl/SmartHL;->mName2SmartHLEvent:Ljava/util/HashMap;

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Lcom/hiby/music/smartlink/hl/SmartHL$SmartHLEventListener;

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    invoke-interface {v0, p1, p2, p3}, Lcom/hiby/music/smartlink/hl/SmartHL$SmartHLEventListener;->onWrite(I[BI)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    return p1

    .line 30
    :cond_0
    const/4 p1, -0x1

    .line 31
    return p1
.end method

.method private static onActionCallBack(I[Lcom/hiby/music/smartlink/hl/HLBasicValue;[Lcom/hiby/music/smartlink/hl/HLBasicValue;Lcom/hiby/music/smartlink/hl/ExtraArgs;)I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/hl/SmartHL;->getInstance()Lcom/hiby/music/smartlink/hl/SmartHL;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {v0, p0, p1, p2, p3}, Lcom/hiby/music/smartlink/hl/SmartHL;->notifyActionCallBack(I[Lcom/hiby/music/smartlink/hl/HLBasicValue;[Lcom/hiby/music/smartlink/hl/HLBasicValue;Lcom/hiby/music/smartlink/hl/ExtraArgs;)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method private static onCloseCallBack(I)I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/hl/SmartHL;->getInstance()Lcom/hiby/music/smartlink/hl/SmartHL;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {v0, p0}, Lcom/hiby/music/smartlink/hl/SmartHL;->notifyCloseCallBack(I)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method private static onConnectionCallBack(ILcom/hiby/music/smartlink/hl/ExtraArgs;)I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/hl/SmartHL;->getInstance()Lcom/hiby/music/smartlink/hl/SmartHL;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {v0, p0, p1}, Lcom/hiby/music/smartlink/hl/SmartHL;->notifyConnectionCallBack(ILcom/hiby/music/smartlink/hl/ExtraArgs;)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method private static onNotifyCallback(I[Lcom/hiby/music/smartlink/hl/HLBasicValue;[Lcom/hiby/music/smartlink/hl/HLBasicValue;Lcom/hiby/music/smartlink/hl/ExtraArgs;)I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/hl/SmartHL;->getInstance()Lcom/hiby/music/smartlink/hl/SmartHL;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {v0, p0, p1, p2, p3}, Lcom/hiby/music/smartlink/hl/SmartHL;->notifyNotifyCallback(I[Lcom/hiby/music/smartlink/hl/HLBasicValue;[Lcom/hiby/music/smartlink/hl/HLBasicValue;Lcom/hiby/music/smartlink/hl/ExtraArgs;)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method private static onOpenCallBack(Ljava/lang/String;I)I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/hl/SmartHL;->getInstance()Lcom/hiby/music/smartlink/hl/SmartHL;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {v0, p0, p1}, Lcom/hiby/music/smartlink/hl/SmartHL;->notifyOpenCallBack(Ljava/lang/String;I)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method private static onReadCallBack(I[BI)I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/hl/SmartHL;->getInstance()Lcom/hiby/music/smartlink/hl/SmartHL;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {v0, p0, p1, p2}, Lcom/hiby/music/smartlink/hl/SmartHL;->notifyReadCallBack(I[BI)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method private static onWriteCallBack(I[BI)I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/hl/SmartHL;->getInstance()Lcom/hiby/music/smartlink/hl/SmartHL;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {v0, p0, p1, p2}, Lcom/hiby/music/smartlink/hl/SmartHL;->notifyWriteCallBack(I[BI)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static openConnection(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/hl/SmartHL;->getInstance()Lcom/hiby/music/smartlink/hl/SmartHL;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0, p1, p2, p3}, Lcom/hiby/music/smartlink/hl/SmartHL;->native_hlc_open_connection(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static registerConnectionCallback(ILcom/hiby/music/smartlink/hl/ExtraArgs;)I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/hl/SmartHL;->getInstance()Lcom/hiby/music/smartlink/hl/SmartHL;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0, p1}, Lcom/hiby/music/smartlink/hl/SmartHL;->native_hlc_register_connection_callback(ILcom/hiby/music/smartlink/hl/ExtraArgs;)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static registerDevice(Ljava/lang/String;Lcom/hiby/music/smartlink/hl/SmartHL$SmartHLEventListener;IIII)I
    .locals 6

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/hl/SmartHL;->getInstance()Lcom/hiby/music/smartlink/hl/SmartHL;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    move-object v1, p0

    .line 6
    move v2, p2

    .line 7
    move v3, p3

    .line 8
    move v4, p4

    .line 9
    move v5, p5

    .line 10
    invoke-virtual/range {v0 .. v5}, Lcom/hiby/music/smartlink/hl/SmartHL;->native_hl_register_com_dev(Ljava/lang/String;IIII)I

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    if-ltz p2, :cond_0

    .line 15
    .line 16
    invoke-static {}, Lcom/hiby/music/smartlink/hl/SmartHL;->getInstance()Lcom/hiby/music/smartlink/hl/SmartHL;

    .line 17
    .line 18
    .line 19
    move-result-object p3

    .line 20
    invoke-virtual {p3, p0, p1}, Lcom/hiby/music/smartlink/hl/SmartHL;->addSmartHLEventListener(Ljava/lang/String;Lcom/hiby/music/smartlink/hl/SmartHL$SmartHLEventListener;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return p2
.end method

.method public static registerNotify(IILcom/hiby/music/smartlink/hl/ExtraArgs;)I
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/hl/SmartHL;->getInstance()Lcom/hiby/music/smartlink/hl/SmartHL;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0, p1, p2}, Lcom/hiby/music/smartlink/hl/SmartHL;->native_hlc_register_notify_callback(IILcom/hiby/music/smartlink/hl/ExtraArgs;)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static salvetheDataTOFile([BI)V
    .locals 7

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    sget-object v1, Lcom/hiby/music/smartlink/hl/SmartHL;->path:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/io/File;->mkdirs()Z

    .line 15
    .line 16
    .line 17
    :cond_0
    new-instance v1, Ljava/io/File;

    .line 18
    .line 19
    new-instance v2, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/io/File;->getAbsoluteFile()Ljava/io/File;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    sget-object v0, Ljava/io/File;->separator:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v0, "hibylinkBT"

    .line 37
    .line 38
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    :try_start_0
    invoke-static {v1}, Lcom/hiby/music/smartlink/hl/SmartHL;->getFileSize(Ljava/io/File;)J

    .line 49
    .line 50
    .line 51
    move-result-wide v2

    .line 52
    const-wide/32 v4, 0xa00000

    .line 53
    .line 54
    .line 55
    const/4 v0, 0x0

    .line 56
    cmp-long v6, v2, v4

    .line 57
    .line 58
    if-gez v6, :cond_1

    .line 59
    .line 60
    new-instance v2, Ljava/io/FileOutputStream;

    .line 61
    .line 62
    const/4 v3, 0x1

    .line 63
    invoke-direct {v2, v1, v3}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;Z)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :catch_0
    move-exception p0

    .line 68
    goto :goto_1

    .line 69
    :cond_1
    new-instance v2, Ljava/io/FileOutputStream;

    .line 70
    .line 71
    invoke-direct {v2, v1, v0}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;Z)V

    .line 72
    .line 73
    .line 74
    :goto_0
    invoke-virtual {v2, p0, v0, p1}, Ljava/io/FileOutputStream;->write([BII)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v2}, Ljava/io/OutputStream;->flush()V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v2}, Ljava/io/FileOutputStream;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 81
    .line 82
    .line 83
    goto :goto_2

    .line 84
    :goto_1
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 85
    .line 86
    .line 87
    :goto_2
    return-void
.end method

.method public static unregisterDevice(Ljava/lang/String;)I
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/hl/SmartHL;->getInstance()Lcom/hiby/music/smartlink/hl/SmartHL;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lcom/hiby/music/smartlink/hl/SmartHL;->native_hl_deregister_com_dev(Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-static {}, Lcom/hiby/music/smartlink/hl/SmartHL;->getInstance()Lcom/hiby/music/smartlink/hl/SmartHL;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1, p0}, Lcom/hiby/music/smartlink/hl/SmartHL;->removeSmartHLEventListener(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return v0
.end method


# virtual methods
.method public addSmartHLEventListener(Ljava/lang/String;Lcom/hiby/music/smartlink/hl/SmartHL$SmartHLEventListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/hl/SmartHL;->mName2SmartHLEvent:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public native native_hl_deregister_com_dev(Ljava/lang/String;)I
.end method

.method public native native_hl_get_com_dev_throughput(I)I
.end method

.method public native native_hl_register_com_dev(Ljava/lang/String;IIII)I
.end method

.method public native native_hlc_broadcast_check([B)Lcom/hiby/music/smartlink/source/Address;
.end method

.method public native native_hlc_close_connection(I)I
.end method

.method public native native_hlc_open_connection(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)I
.end method

.method public native native_hlc_register_connection_callback(ILcom/hiby/music/smartlink/hl/ExtraArgs;)I
.end method

.method public native native_hlc_register_notify_callback(IILcom/hiby/music/smartlink/hl/ExtraArgs;)I
.end method

.method public native native_hlc_service_action_call(II[Lcom/hiby/music/smartlink/hl/HLBasicValue;ILcom/hiby/music/smartlink/hl/ExtraArgs;)I
.end method

.method public native native_init()I
.end method

.method public removeSmartHLEventListener(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/hl/SmartHL;->mName2SmartHLEvent:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setConnectionHandle(ILjava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/hl/SmartHL;->mConnection2Name:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-void
.end method
