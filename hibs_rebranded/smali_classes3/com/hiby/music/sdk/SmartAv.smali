.class public Lcom/hiby/music/sdk/SmartAv;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hiby/music/sdk/SmartAv$LazyHolder;,
        Lcom/hiby/music/sdk/SmartAv$SmartAvEventListener;,
        Lcom/hiby/music/sdk/SmartAv$SmartAvPositionChangedListener;,
        Lcom/hiby/music/sdk/SmartAv$SmartAvMmqEventListener;,
        Lcom/hiby/music/sdk/SmartAv$SimpleSmartAvEventListener;
    }
.end annotation


# static fields
.field public static final MESSAGE_UPDATA_PLAYSTATE:I = 0x7

.field protected static final MMQ_DISABLE:I = 0x0

.field protected static final MMQ_ENABLE:I = 0x1

.field protected static final MMQ_PATH_ONLY:I = 0x2

.field protected static final SAE_AUTOSTOPPED:I = -0x11

.field protected static final SAE_EOR:I = -0xf

.field protected static final SAE_EOS:I = -0xe

.field protected static final SAE_FORMAT:I = -0x9

.field protected static final SAE_GENERIC:I = -0x1

.field protected static final SAE_IO:I = -0xd

.field protected static final SAE_MEMORY:I = -0x3

.field protected static final SAE_NEED_MORE:I = -0x13

.field protected static final SAE_NONE:I = 0x0

.field protected static final SAE_NOTFOUND:I = -0x2

.field protected static final SAE_NOTSUPPORT:I = -0xc

.field protected static final SAE_OBJNOTFOUND:I = -0x15

.field protected static final SAE_PARAM:I = -0x6

.field protected static final SAE_PATH_CHANGED:I = -0x12

.field protected static final SAE_PIN_NC:I = -0x8

.field protected static final SAE_RANGE:I = -0xb

.field protected static final SAE_STOPPED:I = -0x10

.field protected static final SAE_TIMEOUT:I = -0xa

.field protected static final SAE_UNIQUE:I = -0x4

.field protected static final SAE_UNPAIRED:I = -0x7

.field protected static final SAE_USED:I = -0x5

.field protected static final SAE_USER_BREAK:I = -0x14

.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field private final MESSAGE_MMQ_ACTIVED_CHANGED:I

.field private final MESSAGE_MMQ_FS_CHANGED:I

.field private final MESSAGE_MMQ_LIGHT_CHANGED:I

.field private final MESSAGE_MMQ_ORFS_CHANGED:I

.field private final MESSAGE_MMQ_ORFS_STRING_CHANGED:I

.field private final MESSAGE_POSITION_CHANGED:I

.field private mAndroidFloatPCMSupport:Z

.field private mHandler:Landroid/os/Handler;

.field private mMediaEventListenerList:Ljava/util/concurrent/CopyOnWriteArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "Lcom/hiby/music/sdk/SmartAv$SmartAvEventListener;",
            ">;"
        }
    .end annotation
.end field

.field private mPositionChangedListenerList:Ljava/util/concurrent/CopyOnWriteArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "Lcom/hiby/music/sdk/SmartAv$SmartAvPositionChangedListener;",
            ">;"
        }
    .end annotation
.end field

.field private mSmartAvMmqEventListener:Ljava/util/concurrent/CopyOnWriteArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "Lcom/hiby/music/sdk/SmartAv$SmartAvMmqEventListener;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/hiby/music/sdk/SmartAv;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    :try_start_0
    const-string v0, "hibyaudioutils"

    .line 10
    .line 11
    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v0, "smartusb_jni"

    .line 15
    .line 16
    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v0, "usb"

    .line 20
    .line 21
    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const-string v0, "hibyservice"

    .line 25
    .line 26
    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :catch_0
    move-exception v0

    .line 31
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 32
    .line 33
    .line 34
    :goto_0
    return-void
.end method

.method private constructor <init>()V
    .locals 8

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 3
    iput v0, p0, Lcom/hiby/music/sdk/SmartAv;->MESSAGE_POSITION_CHANGED:I

    const/4 v0, 0x2

    .line 4
    iput v0, p0, Lcom/hiby/music/sdk/SmartAv;->MESSAGE_MMQ_ACTIVED_CHANGED:I

    const/4 v0, 0x3

    .line 5
    iput v0, p0, Lcom/hiby/music/sdk/SmartAv;->MESSAGE_MMQ_LIGHT_CHANGED:I

    const/4 v0, 0x4

    .line 6
    iput v0, p0, Lcom/hiby/music/sdk/SmartAv;->MESSAGE_MMQ_FS_CHANGED:I

    const/4 v0, 0x5

    .line 7
    iput v0, p0, Lcom/hiby/music/sdk/SmartAv;->MESSAGE_MMQ_ORFS_CHANGED:I

    const/4 v0, 0x6

    .line 8
    iput v0, p0, Lcom/hiby/music/sdk/SmartAv;->MESSAGE_MMQ_ORFS_STRING_CHANGED:I

    .line 9
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v0, p0, Lcom/hiby/music/sdk/SmartAv;->mMediaEventListenerList:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 10
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v0, p0, Lcom/hiby/music/sdk/SmartAv;->mPositionChangedListenerList:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 11
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v0, p0, Lcom/hiby/music/sdk/SmartAv;->mSmartAvMmqEventListener:Ljava/util/concurrent/CopyOnWriteArrayList;

    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lcom/hiby/music/sdk/SmartAv;->mAndroidFloatPCMSupport:Z

    .line 13
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->config()Lcom/hiby/music/sdk/HibySdkConfiguration;

    move-result-object v0

    .line 14
    iget v2, v0, Lcom/hiby/music/sdk/HibySdkConfiguration;->deviceType:I

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v3, Lcom/hiby/music/sdk/HibyMusicSdk;->sContext:Landroid/content/Context;

    .line 15
    invoke-virtual {v3}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, "/ext_dev/"

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 16
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->getDefaultOutput()I

    move-result v4

    iget-boolean v5, v0, Lcom/hiby/music/sdk/HibySdkConfiguration;->supportDstDecode:Z

    .line 17
    invoke-virtual {p0}, Lcom/hiby/music/sdk/SmartAv;->MmqFunctionIsOpen()I

    move-result v6

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v1, Lcom/hiby/music/sdk/HibyMusicSdk;->sContext:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    move-result-object v1

    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "/Plugins/"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    move-object v1, p0

    .line 18
    invoke-virtual/range {v1 .. v7}, Lcom/hiby/music/sdk/SmartAv;->native_init(ILjava/lang/String;IZILjava/lang/String;)I

    .line 19
    invoke-direct {p0}, Lcom/hiby/music/sdk/SmartAv;->initHandler()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/hiby/music/sdk/SmartAv$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/hiby/music/sdk/SmartAv;-><init>()V

    return-void
.end method

.method public static synthetic access$200(Lcom/hiby/music/sdk/SmartAv;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/music/sdk/SmartAv;->notifyPositionChanged(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$300(Lcom/hiby/music/sdk/SmartAv;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/music/sdk/SmartAv;->notifyMqMesActivedChanged(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$400(Lcom/hiby/music/sdk/SmartAv;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/music/sdk/SmartAv;->notifyMmqLightChanged(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$500(Lcom/hiby/music/sdk/SmartAv;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/music/sdk/SmartAv;->notifyMmqFsChanged(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$600(Lcom/hiby/music/sdk/SmartAv;ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/hiby/music/sdk/SmartAv;->notifyMmqOrfsChanged(ILjava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$700(Lcom/hiby/music/sdk/SmartAv;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/music/sdk/SmartAv;->notifyMmqOrfsStringChanged(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$800(Lcom/hiby/music/sdk/SmartAv;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/hiby/music/sdk/SmartAv;->notifyStreamStart(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final getInstance()Lcom/hiby/music/sdk/SmartAv;
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv$LazyHolder;->access$100()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private initHandler()V
    .locals 1

    .line 1
    new-instance v0, Lcom/hiby/music/sdk/SmartAv$1;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/hiby/music/sdk/SmartAv$1;-><init>(Lcom/hiby/music/sdk/SmartAv;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/hiby/music/sdk/SmartAv;->mHandler:Landroid/os/Handler;

    .line 7
    .line 8
    return-void
.end method

.method private static isTracks(Ljava/lang/String;)Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-static {p0}, Ljava/net/URLDecoder;->decode(Ljava/lang/String;)Ljava/lang/String;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    const-string v1, "/"

    .line 7
    .line 8
    invoke-virtual {p0, v1}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x1

    .line 13
    add-int/2addr v1, v2

    .line 14
    const-string v3, "[Domain"

    .line 15
    .line 16
    invoke-virtual {p0, v3}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    invoke-virtual {p0, v1, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    const-string v1, "."

    .line 25
    .line 26
    invoke-virtual {p0, v1}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    add-int/2addr v1, v2

    .line 31
    invoke-virtual {p0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {p0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    const-string v1, "iso"

    .line 40
    .line 41
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-nez v1, :cond_0

    .line 46
    .line 47
    const-string v1, "cue"

    .line 48
    .line 49
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-nez v1, :cond_0

    .line 54
    .line 55
    const-string v1, "m3u"

    .line 56
    .line 57
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-nez v1, :cond_0

    .line 62
    .line 63
    const-string v1, "m3u8"

    .line 64
    .line 65
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 69
    if-eqz p0, :cond_1

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :catch_0
    move-exception p0

    .line 73
    goto :goto_1

    .line 74
    :cond_0
    :goto_0
    const/4 v0, 0x1

    .line 75
    :cond_1
    return v0

    .line 76
    :goto_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 79
    .line 80
    .line 81
    const-string v2, "err:"

    .line 82
    .line 83
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-static {p0}, Lcom/hiby/music/sdk/util/LogPlus;->getStackTraceInfo(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    invoke-static {p0}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    return v0
.end method

.method public static nativeErr2JavaErr(I)I
    .locals 3

    .line 1
    const/16 v0, -0x14

    .line 2
    .line 3
    if-eq p0, v0, :cond_3

    .line 4
    .line 5
    if-eqz p0, :cond_2

    .line 6
    .line 7
    const/4 v0, -0x3

    .line 8
    if-eq p0, v0, :cond_1

    .line 9
    .line 10
    const/4 v0, -0x2

    .line 11
    if-eq p0, v0, :cond_0

    .line 12
    .line 13
    packed-switch p0, :pswitch_data_0

    .line 14
    .line 15
    .line 16
    sget-object v0, Lcom/hiby/music/sdk/SmartAv;->logger:Lorg/apache/log4j/Logger;

    .line 17
    .line 18
    new-instance v1, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 21
    .line 22
    .line 23
    const-string v2, "unknow native err :"

    .line 24
    .line 25
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {v0, p0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :pswitch_0
    const/16 p0, 0x100

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_0
    const/16 p0, 0x101

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    :pswitch_1
    const/16 p0, 0x103

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_2
    const/4 p0, 0x0

    .line 49
    goto :goto_1

    .line 50
    :cond_3
    :goto_0
    const/16 p0, 0x104

    .line 51
    .line 52
    :goto_1
    return p0

    .line 53
    :pswitch_data_0
    .packed-switch -0xd
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static native nativeSetSmartAudioBackend(I)V
.end method

.method private notifyError(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/SmartAv;->mMediaEventListenerList:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/hiby/music/sdk/SmartAv$SmartAvEventListener;

    .line 18
    .line 19
    invoke-interface {v1, p1}, Lcom/hiby/music/sdk/SmartAv$SmartAvEventListener;->onError(I)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method private notifyMmqFsChanged(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/SmartAv;->mSmartAvMmqEventListener:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/hiby/music/sdk/SmartAv$SmartAvMmqEventListener;

    .line 18
    .line 19
    invoke-interface {v1, p1}, Lcom/hiby/music/sdk/SmartAv$SmartAvMmqEventListener;->onFsChanged(I)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method private notifyMmqLightChanged(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/SmartAv;->mSmartAvMmqEventListener:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/hiby/music/sdk/SmartAv$SmartAvMmqEventListener;

    .line 18
    .line 19
    invoke-interface {v1, p1}, Lcom/hiby/music/sdk/SmartAv$SmartAvMmqEventListener;->onLightChanged(I)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method private notifyMmqOrfsChanged(ILjava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/SmartAv;->mSmartAvMmqEventListener:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/hiby/music/sdk/SmartAv$SmartAvMmqEventListener;

    .line 18
    .line 19
    invoke-interface {v1, p1, p2}, Lcom/hiby/music/sdk/SmartAv$SmartAvMmqEventListener;->onOrfsChanged(ILjava/lang/String;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method private notifyMmqOrfsStringChanged(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/SmartAv;->mSmartAvMmqEventListener:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/hiby/music/sdk/SmartAv$SmartAvMmqEventListener;

    .line 18
    .line 19
    invoke-interface {v1, p1}, Lcom/hiby/music/sdk/SmartAv$SmartAvMmqEventListener;->onOrfsStringChanged(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method private notifyMqMesActivedChanged(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/SmartAv;->mSmartAvMmqEventListener:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/hiby/music/sdk/SmartAv$SmartAvMmqEventListener;

    .line 18
    .line 19
    invoke-interface {v1, p1}, Lcom/hiby/music/sdk/SmartAv$SmartAvMmqEventListener;->onActivedChanged(I)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method private notifyOnData([BIIII)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/SmartAv;->mMediaEventListenerList:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    move-object v2, v1

    .line 18
    check-cast v2, Lcom/hiby/music/sdk/SmartAv$SmartAvEventListener;

    .line 19
    .line 20
    move-object v3, p1

    .line 21
    move v4, p2

    .line 22
    move v5, p3

    .line 23
    move v6, p4

    .line 24
    move v7, p5

    .line 25
    invoke-interface/range {v2 .. v7}, Lcom/hiby/music/sdk/SmartAv$SmartAvEventListener;->onData([BIIII)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    return-void
.end method

.method private notifyOutputChanged(II)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/SmartAv;->mMediaEventListenerList:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/hiby/music/sdk/SmartAv$SmartAvEventListener;

    .line 18
    .line 19
    invoke-interface {v1, p1, p2}, Lcom/hiby/music/sdk/SmartAv$SmartAvEventListener;->onOutputChanged(II)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method private notifyPositionChanged(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/SmartAv;->mPositionChangedListenerList:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/hiby/music/sdk/SmartAv$SmartAvPositionChangedListener;

    .line 18
    .line 19
    invoke-interface {v1, p1}, Lcom/hiby/music/sdk/SmartAv$SmartAvPositionChangedListener;->onPositionChanged(I)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method private notifyStreamEnd()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/SmartAv;->mMediaEventListenerList:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/hiby/music/sdk/SmartAv$SmartAvEventListener;

    .line 18
    .line 19
    invoke-interface {v1}, Lcom/hiby/music/sdk/SmartAv$SmartAvEventListener;->onStreamEnd()V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method private notifyStreamStart(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/SmartAv;->mMediaEventListenerList:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/hiby/music/sdk/SmartAv$SmartAvEventListener;

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-interface {v1, p1}, Lcom/hiby/music/sdk/SmartAv$SmartAvEventListener;->onStreamStart(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return-void
.end method

.method private static onData([BIIII)V
    .locals 6

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    move-object v1, p0

    .line 6
    move v2, p1

    .line 7
    move v3, p2

    .line 8
    move v4, p3

    .line 9
    move v5, p4

    .line 10
    invoke-direct/range {v0 .. v5}, Lcom/hiby/music/sdk/SmartAv;->notifyOnData([BIIII)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private static onMmqFsChanged(I)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {v0, p0}, Lcom/hiby/music/sdk/SmartAv;->sendMmqFsChangedMessage(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private static onMmqLightdChanged(I)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {v0, p0}, Lcom/hiby/music/sdk/SmartAv;->sendMmqLightChangedMessage(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private static onMmqOrfsChanged(ILjava/lang/String;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {v0, p0, p1}, Lcom/hiby/music/sdk/SmartAv;->sendMmqOrfsChangedMessage(ILjava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private static onMmqOrfsStringChanged(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {v0, p0}, Lcom/hiby/music/sdk/SmartAv;->sendMmqOrfsStringChangedMessage(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private static onMqMesActivedChanged(I)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {v0, p0}, Lcom/hiby/music/sdk/SmartAv;->sendMqMesActivedChangedMessage(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private static onNativeSignal(I)I
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Signal:"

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
    const-string v0, "SD Change"

    .line 19
    .line 20
    invoke-static {v0, p0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    const/4 p0, 0x0

    .line 24
    return p0
.end method

.method private static onOutputChanged(II)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {v0, p0, p1}, Lcom/hiby/music/sdk/SmartAv;->notifyOutputChanged(II)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private static onPositionChanged(I)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {v0, p0}, Lcom/hiby/music/sdk/SmartAv;->sendPositionChangedMessage(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private static onReportError(I)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {v0, p0}, Lcom/hiby/music/sdk/SmartAv;->notifyError(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private static onStreamEnd()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {v0}, Lcom/hiby/music/sdk/SmartAv;->notifyStreamEnd()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private static onStreamStart(Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-static {}, Landroid/os/Message;->obtain()Landroid/os/Message;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Landroid/os/Bundle;

    .line 6
    .line 7
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v2, "url_stream"

    .line 11
    .line 12
    invoke-virtual {v1, v2, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/os/Message;->setData(Landroid/os/Bundle;)V

    .line 16
    .line 17
    .line 18
    const/4 p0, 0x7

    .line 19
    iput p0, v0, Landroid/os/Message;->what:I

    .line 20
    .line 21
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    iget-object p0, p0, Lcom/hiby/music/sdk/SmartAv;->mHandler:Landroid/os/Handler;

    .line 26
    .line 27
    invoke-virtual {p0, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method private sendMmqFsChangedMessage(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/SmartAv;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v1, 0x4

    .line 8
    invoke-virtual {v0, v1, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private sendMmqLightChangedMessage(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/SmartAv;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v1, 0x3

    .line 8
    invoke-virtual {v0, v1, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private sendMmqOrfsChangedMessage(ILjava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/SmartAv;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/os/Handler;->obtainMessage()Landroid/os/Message;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x5

    .line 8
    iput v1, v0, Landroid/os/Message;->what:I

    .line 9
    .line 10
    new-instance v1, Landroid/os/Bundle;

    .line 11
    .line 12
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 13
    .line 14
    .line 15
    const-string v2, "orfsString"

    .line 16
    .line 17
    invoke-virtual {v1, v2, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const-string p2, "orfs"

    .line 21
    .line 22
    invoke-virtual {v1, p2, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1}, Landroid/os/Message;->setData(Landroid/os/Bundle;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private sendMmqOrfsStringChangedMessage(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/SmartAv;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v1, 0x6

    .line 4
    invoke-virtual {v0, v1, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private sendMqMesActivedChangedMessage(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/SmartAv;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v1, 0x2

    .line 8
    invoke-virtual {v0, v1, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private sendPositionChangedMessage(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/SmartAv;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-virtual {v0, v1, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private static setParameter(IIIJ)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "setParameter ,sample_rate:"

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
    const-string p0, " ,sample_bits:"

    .line 15
    .line 16
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string p0, " ,channels:"

    .line 23
    .line 24
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string p0, ", pts:"

    .line 31
    .line 32
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, p3, p4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    const-string p1, "###"

    .line 43
    .line 44
    invoke-static {p1, p0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public static setSmartAudioBackendApp(Z)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/hiby/music/sdk/SmartAv;->nativeSetSmartAudioBackend(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public MmqFunctionIsOpen()I
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public addMediaEventListener(Lcom/hiby/music/sdk/SmartAv$SmartAvEventListener;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/hiby/music/sdk/SmartAv;->mMediaEventListenerList:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public addMmqEventListener(Lcom/hiby/music/sdk/SmartAv$SmartAvMmqEventListener;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/hiby/music/sdk/SmartAv;->mSmartAvMmqEventListener:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public addPositionChangedListener(Lcom/hiby/music/sdk/SmartAv$SmartAvPositionChangedListener;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/hiby/music/sdk/SmartAv;->mPositionChangedListenerList:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public dsdMode()I
    .locals 1

    .line 1
    const-string v0, "dsd_mode"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/hiby/music/sdk/SmartAv;->native_getIntAttr(Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public native dumpAudioUnit()[B
.end method

.method public enableFadeInFadeOut(Z)V
    .locals 1

    .line 1
    const-string v0, "enable_fade_in"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/hiby/music/sdk/SmartAv;->native_setIntAttr(Ljava/lang/String;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public enableForceRate(Z)V
    .locals 1

    .line 1
    const-string v0, "enable_force_rate"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/hiby/music/sdk/SmartAv;->native_setIntAttr(Ljava/lang/String;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public enableSeamless(Z)V
    .locals 1

    .line 1
    const-string v0, "enable_seamless"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/hiby/music/sdk/SmartAv;->native_setIntAttr(Ljava/lang/String;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public forceSampleRate(I)V
    .locals 1

    .line 1
    const-string v0, "force_rate"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/hiby/music/sdk/SmartAv;->native_setIntAttr(Ljava/lang/String;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getAndroidFloatPCMEnable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/hiby/music/sdk/SmartAv;->mAndroidFloatPCMSupport:Z

    .line 2
    .line 3
    return v0
.end method

.method public getCurrentDeviceSupportRateList()[I
    .locals 2

    .line 1
    const-string v0, "support_rate_list"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/hiby/music/sdk/SmartAv;->native_getObjectAttr(Ljava/lang/String;I)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, [I

    .line 9
    .line 10
    return-object v0
.end method

.method public getDeviceSupportRateList(I)[I
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "device_support_rate_list"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const/4 v0, 0x0

    .line 19
    invoke-virtual {p0, p1, v0}, Lcom/hiby/music/sdk/SmartAv;->native_getObjectAttr(Ljava/lang/String;I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, [I

    .line 24
    .line 25
    return-object p1
.end method

.method public getEqGains(Ljava/lang/String;)[F
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "get_gains"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p0}, Lcom/hiby/music/sdk/SmartAv;->MmqFunctionIsOpen()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-virtual {p0, p1, v0}, Lcom/hiby/music/sdk/SmartAv;->native_getObjectAttr(Ljava/lang/String;I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, [F

    .line 27
    .line 28
    return-object p1
.end method

.method public getObjectAttr(Ljava/lang/String;)Ljava/lang/Object;
    .locals 2

    .line 1
    const-string v0, "smb://"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    const-string v0, "imge"

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-static {p1}, Lcom/hiby/music/sdk/net/smb/SmbUtils;->getHttpProxyUrl(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    return-object v1

    .line 27
    :cond_0
    const-string v0, "meta"

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    invoke-static {p1}, Lcom/hiby/music/sdk/SmartAv;->isTracks(Ljava/lang/String;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-nez v0, :cond_1

    .line 40
    .line 41
    return-object v1

    .line 42
    :cond_1
    invoke-virtual {p0}, Lcom/hiby/music/sdk/SmartAv;->MmqFunctionIsOpen()I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    invoke-virtual {p0, p1, v0}, Lcom/hiby/music/sdk/SmartAv;->native_getObjectAttr(Ljava/lang/String;I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    return-object p1
.end method

.method public getOutputBits()I
    .locals 1

    .line 1
    const-string v0, "output_bits"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/hiby/music/sdk/SmartAv;->native_getIntAttr(Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getOutputFormat()I
    .locals 1

    .line 1
    const-string v0, "output_format"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/hiby/music/sdk/SmartAv;->native_getIntAttr(Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getOutputSampleRate()I
    .locals 1

    .line 1
    const-string v0, "output_rate"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/hiby/music/sdk/SmartAv;->native_getIntAttr(Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getSonyObjectAttr(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;
    .locals 6

    .line 1
    const-string v3, ""

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/hiby/music/sdk/SmartAv;->MmqFunctionIsOpen()I

    .line 4
    .line 5
    .line 6
    move-result v5

    .line 7
    const-string v2, "sony_select"

    .line 8
    .line 9
    move-object v0, p0

    .line 10
    move-object v1, p1

    .line 11
    move-object v4, p2

    .line 12
    invoke-virtual/range {v0 .. v5}, Lcom/hiby/music/sdk/SmartAv;->native_getObjectSonyAttr(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public native native_SonyPlay(Ljava/lang/String;IIIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)I
.end method

.method public native native_deinit()I
.end method

.method public native native_flush()V
.end method

.method public native native_getDuration()I
.end method

.method public native native_getEmbeddedCue(Ljava/lang/String;)Ljava/lang/String;
.end method

.method public native native_getEmbeddedLyric(Ljava/lang/String;)Ljava/lang/String;
.end method

.method public native native_getIntAttr(Ljava/lang/String;)I
.end method

.method public native native_getLocalMmqSampleBit()I
.end method

.method public native native_getLyric(Ljava/lang/String;)Ljava/lang/String;
.end method

.method public native native_getMmqMessage()V
.end method

.method public native native_getObjectAttr(Ljava/lang/String;I)Ljava/lang/Object;
.end method

.method public native native_getObjectSonyAttr(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/Object;
.end method

.method public native native_getRoonSampleBit()I
.end method

.method public native native_getRoonSampleRate()I
.end method

.method public native native_getSupportBitsMask()I
.end method

.method public native native_get_current_device_name()[B
.end method

.method public native native_get_usbdevice_type(II)I
.end method

.method public native native_init(ILjava/lang/String;IZILjava/lang/String;)I
.end method

.method public native native_pause()V
.end method

.method public native native_play(Ljava/lang/String;)I
.end method

.method public native native_play(Ljava/lang/String;IIILjava/lang/String;II)I
.end method

.method public native native_position()I
.end method

.method public native native_replayGain(Ljava/lang/String;Ljava/lang/String;I)V
.end method

.method public native native_resetMmqMessageCatch()V
.end method

.method public native native_resume()V
.end method

.method public native native_seek(I)V
.end method

.method public native native_setDsd2pcmSampleRate(II)V
.end method

.method public native native_setDsdSampleRateSupport(I)V
.end method

.method public native native_setIntAttr(Ljava/lang/String;I)V
.end method

.method public native native_setLiveMode(I)V
.end method

.method public native native_setMaxSampleRate(I)V
.end method

.method public native native_setMmqDither(I)V
.end method

.method public native native_setMmqMaxRate(I)V
.end method

.method public native native_setObjectAttr(Ljava/lang/String;Ljava/lang/Object;)V
.end method

.method public native native_setOutputDevice(I)I
.end method

.method public native native_setPeqValue(Ljava/lang/String;F)V
.end method

.method public native native_setPeqValue(Ljava/lang/String;I)V
.end method

.method public native native_setResetAlt(I)I
.end method

.method public native native_setSampleBits(I)I
.end method

.method public native native_setUacBusSpeed(I)I
.end method

.method public native native_setUacDsdCompensate(I)I
.end method

.method public native native_setUacMaxDsdSampleRate(I)I
.end method

.method public native native_setUacPackageAdjust(I)I
.end method

.method public native native_setUacWorkMode(I)I
.end method

.method public native native_stop()V
.end method

.method public removeMediaEventListener(Lcom/hiby/music/sdk/SmartAv$SmartAvEventListener;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/hiby/music/sdk/SmartAv;->mMediaEventListenerList:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public removeMmqEventListener(Lcom/hiby/music/sdk/SmartAv$SmartAvMmqEventListener;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/hiby/music/sdk/SmartAv;->mSmartAvMmqEventListener:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public removePositionChangedListener(Lcom/hiby/music/sdk/SmartAv$SmartAvPositionChangedListener;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/hiby/music/sdk/SmartAv;->mPositionChangedListenerList:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public replayGain(Ljava/lang/String;Ljava/lang/String;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/hiby/music/sdk/SmartAv;->native_replayGain(Ljava/lang/String;Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setAndroidFloatPCMEnable(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/hiby/music/sdk/SmartAv;->mAndroidFloatPCMSupport:Z

    .line 2
    .line 3
    return-void
.end method

.method public setDeviceId(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "set_device_id"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/hiby/music/sdk/SmartAv;->native_setObjectAttr(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setDsdMode(I)V
    .locals 1

    .line 1
    const-string v0, "dsd_mode"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/hiby/music/sdk/SmartAv;->native_setIntAttr(Ljava/lang/String;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setEqEnable(Z)V
    .locals 1

    .line 1
    const-string v0, "eq_enable"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/hiby/music/sdk/SmartAv;->native_setIntAttr(Ljava/lang/String;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setEqGains(Ljava/lang/String;[F)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "set_gains"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p0, p1, p2}, Lcom/hiby/music/sdk/SmartAv;->native_setObjectAttr(Ljava/lang/String;Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public setEqMode(I)V
    .locals 1

    .line 1
    const-string v0, "eq_mode"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/hiby/music/sdk/SmartAv;->native_setIntAttr(Ljava/lang/String;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setLiveMode(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/hiby/music/sdk/SmartAv;->native_setLiveMode(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setMMqSupportDevice(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "peq_param_set_qvalue"

    .line 6
    .line 7
    invoke-virtual {v0, v1, p1}, Lcom/hiby/music/sdk/SmartAv;->native_setObjectAttr(Ljava/lang/String;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public setSpdifDevice(I)V
    .locals 1

    .line 1
    const-string v0, "hb_output_device"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/hiby/music/sdk/SmartAv;->native_setIntAttr(Ljava/lang/String;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setSpdifOutputMode(I)V
    .locals 1

    .line 1
    const-string v0, "spdif_output_mode"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/hiby/music/sdk/SmartAv;->native_setIntAttr(Ljava/lang/String;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public spdifOutputMode()I
    .locals 1

    .line 1
    const-string v0, "spdif_output_mode"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/hiby/music/sdk/SmartAv;->native_getIntAttr(Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method
