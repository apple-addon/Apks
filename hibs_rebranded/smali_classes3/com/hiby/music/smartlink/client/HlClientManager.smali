.class public abstract Lcom/hiby/music/smartlink/client/HlClientManager;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;,
        Lcom/hiby/music/smartlink/client/HlClientManager$HibyLinkEventListener;
    }
.end annotation


# static fields
.field private static GlobalHandle:I = 0x0

.field public static final TAG:Ljava/lang/String; = "HlClientManager"

.field public static final innerAlbumUri:Ljava/lang/String; = "@[05]"

.field public static final innerArtistUri:Ljava/lang/String; = "@[03]"

.field public static final innerStyleUri:Ljava/lang/String; = "@[04]"

.field private static final mtu_large:I = 0x0

.field private static final mtu_small:I = 0x14

.field public static final pwd:Ljava/lang/String; = ""

.field private static final throughput_ble:I = 0x19000

.field private static final throughput_bt:I = 0x100000

.field private static final throughput_wifi:I = 0xa00000

.field public static final usr:Ljava/lang/String; = "Guest"


# instance fields
.field private final SMARTLINK_END:Ljava/lang/String;

.field protected isFirstTime:Z

.field public mAddress:Lcom/hiby/music/smartlink/source/Address;

.field protected mConnectState:Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;

.field protected mContext:Landroid/content/Context;

.field protected mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

.field public mDeviceInfo:Lcom/hiby/music/smartlink/source/DeviceInfo;

.field protected mEventListener:Lcom/hiby/music/smartlink/hl/SmartHL$SmartHLEventListener;

.field protected mHandle:I

.field public mMediaInfo:Lcom/hiby/music/smartlink/source/MediaInfo;

.field public mMediaListInfo:Lcom/hiby/music/smartlink/source/MediaListInfo;

.field public mScanInfo:Lcom/hiby/music/smartlink/source/ScanInfo;

.field protected mServices:[Lcom/hiby/music/smartlink/hl/HlService;

.field protected r_mtu:I

.field protected throughput:I

.field protected w_mtu:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/hiby/music/smartlink/source/Address;I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mHandle:I

    .line 6
    .line 7
    sget-object v0, Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;->Disconnected:Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;

    .line 8
    .line 9
    iput-object v0, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mConnectState:Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->isFirstTime:Z

    .line 13
    .line 14
    new-instance v0, Lcom/hiby/music/smartlink/source/DeviceInfo;

    .line 15
    .line 16
    invoke-direct {v0}, Lcom/hiby/music/smartlink/source/DeviceInfo;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mDeviceInfo:Lcom/hiby/music/smartlink/source/DeviceInfo;

    .line 20
    .line 21
    new-instance v0, Lcom/hiby/music/smartlink/source/MediaInfo;

    .line 22
    .line 23
    invoke-direct {v0}, Lcom/hiby/music/smartlink/source/MediaInfo;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaInfo:Lcom/hiby/music/smartlink/source/MediaInfo;

    .line 27
    .line 28
    new-instance v0, Lcom/hiby/music/smartlink/source/MediaListInfo;

    .line 29
    .line 30
    invoke-direct {v0}, Lcom/hiby/music/smartlink/source/MediaListInfo;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object v0, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaListInfo:Lcom/hiby/music/smartlink/source/MediaListInfo;

    .line 34
    .line 35
    new-instance v0, Lcom/hiby/music/smartlink/source/ScanInfo;

    .line 36
    .line 37
    invoke-direct {v0}, Lcom/hiby/music/smartlink/source/ScanInfo;-><init>()V

    .line 38
    .line 39
    .line 40
    iput-object v0, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mScanInfo:Lcom/hiby/music/smartlink/source/ScanInfo;

    .line 41
    .line 42
    const-string v0, "SMARTLINK_END"

    .line 43
    .line 44
    iput-object v0, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->SMARTLINK_END:Ljava/lang/String;

    .line 45
    .line 46
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mContext:Landroid/content/Context;

    .line 47
    .line 48
    iput-object p2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mAddress:Lcom/hiby/music/smartlink/source/Address;

    .line 49
    .line 50
    new-instance p1, Lcom/hiby/music/smartlink/client/HlClientManager$HibyLinkEventListener;

    .line 51
    .line 52
    invoke-direct {p1, p0}, Lcom/hiby/music/smartlink/client/HlClientManager$HibyLinkEventListener;-><init>(Lcom/hiby/music/smartlink/client/HlClientManager;)V

    .line 53
    .line 54
    .line 55
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mEventListener:Lcom/hiby/music/smartlink/hl/SmartHL$SmartHLEventListener;

    .line 56
    .line 57
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 62
    .line 63
    invoke-direct {p0}, Lcom/hiby/music/smartlink/client/HlClientManager;->initMtu()V

    .line 64
    .line 65
    .line 66
    invoke-direct {p0, p3}, Lcom/hiby/music/smartlink/client/HlClientManager;->registerDevice(I)I

    .line 67
    .line 68
    .line 69
    invoke-direct {p0}, Lcom/hiby/music/smartlink/client/HlClientManager;->initHeartbeat()V

    .line 70
    .line 71
    .line 72
    return-void
.end method

.method public static synthetic access$000(Lcom/hiby/music/smartlink/client/HlClientManager;I[Lcom/hiby/music/smartlink/hl/HLBasicValue;[Lcom/hiby/music/smartlink/hl/HLBasicValue;Lcom/hiby/music/smartlink/hl/ExtraArgs;)I
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/hiby/music/smartlink/client/HlClientManager;->actionCallback(I[Lcom/hiby/music/smartlink/hl/HLBasicValue;[Lcom/hiby/music/smartlink/hl/HLBasicValue;Lcom/hiby/music/smartlink/hl/ExtraArgs;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$100()I
    .locals 1

    .line 1
    sget v0, Lcom/hiby/music/smartlink/client/HlClientManager;->GlobalHandle:I

    .line 2
    .line 3
    return v0
.end method

.method public static synthetic access$200(Lcom/hiby/music/smartlink/client/HlClientManager;ILcom/hiby/music/smartlink/hl/ExtraArgs;)I
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/hiby/music/smartlink/client/HlClientManager;->connectionCallBack(ILcom/hiby/music/smartlink/hl/ExtraArgs;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$300(Lcom/hiby/music/smartlink/client/HlClientManager;I[Lcom/hiby/music/smartlink/hl/HLBasicValue;[Lcom/hiby/music/smartlink/hl/HLBasicValue;Lcom/hiby/music/smartlink/hl/ExtraArgs;)I
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/hiby/music/smartlink/client/HlClientManager;->notifyCallback(I[Lcom/hiby/music/smartlink/hl/HLBasicValue;[Lcom/hiby/music/smartlink/hl/HLBasicValue;Lcom/hiby/music/smartlink/hl/ExtraArgs;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private actionCallback(I[Lcom/hiby/music/smartlink/hl/HLBasicValue;[Lcom/hiby/music/smartlink/hl/HLBasicValue;Lcom/hiby/music/smartlink/hl/ExtraArgs;)I
    .locals 2

    .line 1
    invoke-virtual {p4}, Lcom/hiby/music/smartlink/hl/ExtraArgs;->getServiceActionId()I

    .line 2
    .line 3
    .line 4
    move-result p4

    .line 5
    shr-int/lit8 v0, p4, 0x10

    .line 6
    .line 7
    const v1, 0xffff

    .line 8
    .line 9
    .line 10
    and-int/2addr v0, v1

    .line 11
    and-int/2addr p4, v1

    .line 12
    packed-switch v0, :pswitch_data_0

    .line 13
    .line 14
    .line 15
    const/4 p1, -0x1

    .line 16
    goto :goto_0

    .line 17
    :pswitch_0
    invoke-direct {p0, p1, p4, p2, p3}, Lcom/hiby/music/smartlink/client/HlClientManager;->dealServiceScanControl(II[Lcom/hiby/music/smartlink/hl/HLBasicValue;[Lcom/hiby/music/smartlink/hl/HLBasicValue;)I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    goto :goto_0

    .line 22
    :pswitch_1
    invoke-direct {p0, p1, p4, p2, p3}, Lcom/hiby/music/smartlink/client/HlClientManager;->dealServiceDeviceConfig(II[Lcom/hiby/music/smartlink/hl/HLBasicValue;[Lcom/hiby/music/smartlink/hl/HLBasicValue;)I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    goto :goto_0

    .line 27
    :pswitch_2
    invoke-direct {p0, p1, p4, p2, p3}, Lcom/hiby/music/smartlink/client/HlClientManager;->dealServiceMediaListInfo(II[Lcom/hiby/music/smartlink/hl/HLBasicValue;[Lcom/hiby/music/smartlink/hl/HLBasicValue;)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    goto :goto_0

    .line 32
    :pswitch_3
    invoke-direct {p0, p1, p4, p2, p3}, Lcom/hiby/music/smartlink/client/HlClientManager;->dealServiceMediaControl(II[Lcom/hiby/music/smartlink/hl/HLBasicValue;[Lcom/hiby/music/smartlink/hl/HLBasicValue;)I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    goto :goto_0

    .line 37
    :pswitch_4
    invoke-direct {p0, p1, p4, p2, p3}, Lcom/hiby/music/smartlink/client/HlClientManager;->dealServiceMediaInfo(II[Lcom/hiby/music/smartlink/hl/HLBasicValue;[Lcom/hiby/music/smartlink/hl/HLBasicValue;)I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    goto :goto_0

    .line 42
    :pswitch_5
    invoke-direct {p0, p1, p4, p2, p3}, Lcom/hiby/music/smartlink/client/HlClientManager;->dealServiceDeviceInfo(II[Lcom/hiby/music/smartlink/hl/HLBasicValue;[Lcom/hiby/music/smartlink/hl/HLBasicValue;)I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    goto :goto_0

    .line 47
    :pswitch_6
    invoke-direct {p0, p1, p4, p2, p3}, Lcom/hiby/music/smartlink/client/HlClientManager;->dealServiceSdp(II[Lcom/hiby/music/smartlink/hl/HLBasicValue;[Lcom/hiby/music/smartlink/hl/HLBasicValue;)I

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    :goto_0
    return p1

    .line 52
    nop

    .line 53
    :pswitch_data_0
    .packed-switch 0xc500
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private checkGetServiceEnd()Z
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mServices:[Lcom/hiby/music/smartlink/hl/HlService;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    array-length v1, v0

    .line 6
    const/4 v2, 0x0

    .line 7
    const/4 v3, 0x0

    .line 8
    :goto_0
    if-ge v3, v1, :cond_1

    .line 9
    .line 10
    aget-object v4, v0, v3

    .line 11
    .line 12
    iget-object v4, v4, Lcom/hiby/music/smartlink/hl/HlService;->mActions:[Lcom/hiby/music/smartlink/hl/HlAction;

    .line 13
    .line 14
    if-nez v4, :cond_0

    .line 15
    .line 16
    return v2

    .line 17
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/4 v0, 0x1

    .line 21
    return v0
.end method

.method private connectionCallBack(ILcom/hiby/music/smartlink/hl/ExtraArgs;)I
    .locals 2

    .line 1
    sget-object p2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v1, "tag-n debug 2-12 connectionCallBack errorCode: "

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p2, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const/4 p2, -0x8

    .line 24
    const/4 v0, 0x0

    .line 25
    if-eq p1, p2, :cond_4

    .line 26
    .line 27
    const/4 p2, -0x7

    .line 28
    if-eq p1, p2, :cond_3

    .line 29
    .line 30
    const/4 p2, -0x6

    .line 31
    if-eq p1, p2, :cond_2

    .line 32
    .line 33
    const/4 p2, -0x4

    .line 34
    if-eq p1, p2, :cond_1

    .line 35
    .line 36
    if-eqz p1, :cond_0

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    sget-object p1, Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;->Connected:Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;

    .line 40
    .line 41
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mConnectState:Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mConnectState:Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;

    .line 45
    .line 46
    sget-object p2, Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;->Disconnecting:Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;

    .line 47
    .line 48
    if-eq p1, p2, :cond_5

    .line 49
    .line 50
    sget-object p2, Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;->Disconnected:Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;

    .line 51
    .line 52
    if-eq p1, p2, :cond_5

    .line 53
    .line 54
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 55
    .line 56
    const/4 p2, 0x1

    .line 57
    invoke-virtual {p1, p2}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->notifyReconnected(Z)V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_2
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 62
    .line 63
    invoke-virtual {p1, v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->notifyReconnected(Z)V

    .line 64
    .line 65
    .line 66
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 67
    .line 68
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaListInfo:Lcom/hiby/music/smartlink/source/MediaListInfo;

    .line 69
    .line 70
    sget-object v1, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_reset:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 71
    .line 72
    invoke-virtual {p1, p2, v1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->notifyMediaListInfoChanged(Lcom/hiby/music/smartlink/source/MediaListInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/client/HlClientManager;->initAllBaseData()V

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_3
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 80
    .line 81
    invoke-virtual {p1, v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->notifyReconnected(Z)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/client/HlClientManager;->initAllBaseData()V

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_4
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mConnectState:Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;

    .line 89
    .line 90
    sget-object p2, Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;->Disconnected:Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;

    .line 91
    .line 92
    if-eq p1, p2, :cond_5

    .line 93
    .line 94
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 95
    .line 96
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->closeWhileServerDisconnect()V

    .line 97
    .line 98
    .line 99
    :cond_5
    :goto_0
    return v0
.end method

.method private dealServiceDeviceConfig(II[Lcom/hiby/music/smartlink/hl/HLBasicValue;[Lcom/hiby/music/smartlink/hl/HLBasicValue;)I
    .locals 4

    .line 1
    const/16 v0, 0x1401

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    const-string v3, ""

    .line 6
    .line 7
    if-eq p2, v0, :cond_3

    .line 8
    .line 9
    const/16 v0, 0x1402

    .line 10
    .line 11
    if-eq p2, v0, :cond_1

    .line 12
    .line 13
    :cond_0
    move-object p1, v3

    .line 14
    :goto_0
    const/4 v1, 0x0

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    if-ltz p1, :cond_2

    .line 17
    .line 18
    if-eqz p4, :cond_2

    .line 19
    .line 20
    array-length p1, p4

    .line 21
    if-lt p1, v1, :cond_2

    .line 22
    .line 23
    if-eqz p3, :cond_2

    .line 24
    .line 25
    array-length p1, p3

    .line 26
    if-lt p1, v1, :cond_2

    .line 27
    .line 28
    aget-object p1, p4, v2

    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    aget-object p1, p4, v1

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    move-object p1, v3

    .line 42
    goto :goto_1

    .line 43
    :cond_3
    if-ltz p1, :cond_0

    .line 44
    .line 45
    if-eqz p4, :cond_0

    .line 46
    .line 47
    array-length p1, p4

    .line 48
    if-lt p1, v1, :cond_0

    .line 49
    .line 50
    if-eqz p3, :cond_0

    .line 51
    .line 52
    array-length p1, p3

    .line 53
    const/4 p2, 0x2

    .line 54
    if-lt p1, p2, :cond_0

    .line 55
    .line 56
    aget-object p1, p4, v2

    .line 57
    .line 58
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    aget-object p1, p3, v1

    .line 63
    .line 64
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    goto :goto_0

    .line 69
    :goto_1
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 70
    .line 71
    invoke-virtual {p2, v3, p1, v1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->notifyDeviceConfigsChanged(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 72
    .line 73
    .line 74
    const/4 p1, -0x1

    .line 75
    return p1
.end method

.method private dealServiceDeviceInfo(II[Lcom/hiby/music/smartlink/hl/HLBasicValue;[Lcom/hiby/music/smartlink/hl/HLBasicValue;)I
    .locals 2

    .line 1
    sget-object p1, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_none:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 2
    .line 3
    const/4 p4, 0x1

    .line 4
    const-string v0, ""

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    packed-switch p2, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    goto/16 :goto_0

    .line 11
    .line 12
    :pswitch_0
    if-eqz p3, :cond_0

    .line 13
    .line 14
    array-length p1, p3

    .line 15
    const/4 p2, 0x4

    .line 16
    if-lt p1, p2, :cond_0

    .line 17
    .line 18
    aget-object p1, p3, v1

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getInt()I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    aget-object p2, p3, p4

    .line 25
    .line 26
    invoke-virtual {p2}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getInt()I

    .line 27
    .line 28
    .line 29
    move-result p2

    .line 30
    const/4 p4, 0x2

    .line 31
    aget-object p4, p3, p4

    .line 32
    .line 33
    invoke-virtual {p4}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getInt()I

    .line 34
    .line 35
    .line 36
    move-result p4

    .line 37
    const/4 v0, 0x3

    .line 38
    aget-object p3, p3, v0

    .line 39
    .line 40
    invoke-virtual {p3}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getInt()I

    .line 41
    .line 42
    .line 43
    move-result p3

    .line 44
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mDeviceInfo:Lcom/hiby/music/smartlink/source/DeviceInfo;

    .line 45
    .line 46
    invoke-virtual {v0, p1, p2, p4, p3}, Lcom/hiby/music/smartlink/source/DeviceInfo;->setPowerState(IIII)V

    .line 47
    .line 48
    .line 49
    :cond_0
    sget-object p1, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_PowerState:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 50
    .line 51
    goto/16 :goto_0

    .line 52
    .line 53
    :pswitch_1
    if-eqz p3, :cond_1

    .line 54
    .line 55
    array-length p1, p3

    .line 56
    if-lt p1, p4, :cond_1

    .line 57
    .line 58
    aget-object p1, p3, v1

    .line 59
    .line 60
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getInt()I

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    :cond_1
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mDeviceInfo:Lcom/hiby/music/smartlink/source/DeviceInfo;

    .line 65
    .line 66
    invoke-virtual {p1, v1}, Lcom/hiby/music/smartlink/source/DeviceInfo;->setMaxVolume(I)V

    .line 67
    .line 68
    .line 69
    sget-object p1, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_MaxVolume:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 70
    .line 71
    goto/16 :goto_0

    .line 72
    .line 73
    :pswitch_2
    if-eqz p3, :cond_2

    .line 74
    .line 75
    array-length p1, p3

    .line 76
    if-lt p1, p4, :cond_2

    .line 77
    .line 78
    aget-object p1, p3, v1

    .line 79
    .line 80
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    :cond_2
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mDeviceInfo:Lcom/hiby/music/smartlink/source/DeviceInfo;

    .line 85
    .line 86
    invoke-virtual {p1, v0}, Lcom/hiby/music/smartlink/source/DeviceInfo;->setSystemId(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    sget-object p1, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_SystemId:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 90
    .line 91
    goto/16 :goto_0

    .line 92
    .line 93
    :pswitch_3
    if-eqz p3, :cond_3

    .line 94
    .line 95
    array-length p1, p3

    .line 96
    if-lt p1, p4, :cond_3

    .line 97
    .line 98
    aget-object p1, p3, v1

    .line 99
    .line 100
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    :cond_3
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mDeviceInfo:Lcom/hiby/music/smartlink/source/DeviceInfo;

    .line 105
    .line 106
    invoke-virtual {p1, v0}, Lcom/hiby/music/smartlink/source/DeviceInfo;->setSoftwareRevision(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    sget-object p1, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_SoftwareRevision:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 110
    .line 111
    goto :goto_0

    .line 112
    :pswitch_4
    if-eqz p3, :cond_4

    .line 113
    .line 114
    array-length p1, p3

    .line 115
    if-lt p1, p4, :cond_4

    .line 116
    .line 117
    aget-object p1, p3, v1

    .line 118
    .line 119
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getString()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    :cond_4
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mDeviceInfo:Lcom/hiby/music/smartlink/source/DeviceInfo;

    .line 124
    .line 125
    invoke-virtual {p1, v0}, Lcom/hiby/music/smartlink/source/DeviceInfo;->setHardwareRevision(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    sget-object p1, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_HardwareRevision:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 129
    .line 130
    goto :goto_0

    .line 131
    :pswitch_5
    if-eqz p3, :cond_5

    .line 132
    .line 133
    array-length p1, p3

    .line 134
    if-lt p1, p4, :cond_5

    .line 135
    .line 136
    aget-object p1, p3, v1

    .line 137
    .line 138
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getString()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    :cond_5
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mDeviceInfo:Lcom/hiby/music/smartlink/source/DeviceInfo;

    .line 143
    .line 144
    invoke-virtual {p1, v0}, Lcom/hiby/music/smartlink/source/DeviceInfo;->setFirmwareRevision(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    sget-object p1, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_FirmwareRevision:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 148
    .line 149
    goto :goto_0

    .line 150
    :pswitch_6
    if-eqz p3, :cond_6

    .line 151
    .line 152
    array-length p1, p3

    .line 153
    if-lt p1, p4, :cond_6

    .line 154
    .line 155
    aget-object p1, p3, v1

    .line 156
    .line 157
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getString()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    :cond_6
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mDeviceInfo:Lcom/hiby/music/smartlink/source/DeviceInfo;

    .line 162
    .line 163
    invoke-virtual {p1, v0}, Lcom/hiby/music/smartlink/source/DeviceInfo;->setSerialNumber(Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    sget-object p1, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_SerialNumber:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 167
    .line 168
    goto :goto_0

    .line 169
    :pswitch_7
    if-eqz p3, :cond_7

    .line 170
    .line 171
    array-length p1, p3

    .line 172
    if-lt p1, p4, :cond_7

    .line 173
    .line 174
    aget-object p1, p3, v1

    .line 175
    .line 176
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getString()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    :cond_7
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mDeviceInfo:Lcom/hiby/music/smartlink/source/DeviceInfo;

    .line 181
    .line 182
    invoke-virtual {p1, v0}, Lcom/hiby/music/smartlink/source/DeviceInfo;->setModelNumber(Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    sget-object p1, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_ModelNumber:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 186
    .line 187
    goto :goto_0

    .line 188
    :pswitch_8
    if-eqz p3, :cond_8

    .line 189
    .line 190
    array-length p1, p3

    .line 191
    if-lt p1, p4, :cond_8

    .line 192
    .line 193
    aget-object p1, p3, v1

    .line 194
    .line 195
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getString()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    :cond_8
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mDeviceInfo:Lcom/hiby/music/smartlink/source/DeviceInfo;

    .line 200
    .line 201
    invoke-virtual {p1, v0}, Lcom/hiby/music/smartlink/source/DeviceInfo;->setManufacturerName(Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    sget-object p1, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_manufacturerName:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 205
    .line 206
    :goto_0
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 207
    .line 208
    iget-object p3, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mDeviceInfo:Lcom/hiby/music/smartlink/source/DeviceInfo;

    .line 209
    .line 210
    invoke-virtual {p2, p3, p1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->notifyDeviceInfoDataChanged(Lcom/hiby/music/smartlink/source/DeviceInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V

    .line 211
    .line 212
    .line 213
    const/4 p1, -0x1

    .line 214
    return p1

    .line 215
    :pswitch_data_0
    .packed-switch 0x1001
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private dealServiceMediaControl(II[Lcom/hiby/music/smartlink/hl/HLBasicValue;[Lcom/hiby/music/smartlink/hl/HLBasicValue;)I
    .locals 7

    .line 1
    sget-object v0, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_none:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    const/4 v2, 0x2

    .line 5
    const/4 v3, 0x1

    .line 6
    const/4 v4, -0x1

    .line 7
    const/4 v5, 0x0

    .line 8
    const-string v6, ""

    .line 9
    .line 10
    packed-switch p2, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :pswitch_0
    if-ltz p1, :cond_0

    .line 15
    .line 16
    if-eqz p4, :cond_0

    .line 17
    .line 18
    array-length p2, p4

    .line 19
    if-lt p2, v2, :cond_0

    .line 20
    .line 21
    aget-object p2, p4, v5

    .line 22
    .line 23
    invoke-virtual {p2}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getInt()I

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    aget-object p3, p4, v3

    .line 28
    .line 29
    invoke-virtual {p3}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getInt()I

    .line 30
    .line 31
    .line 32
    move-result p3

    .line 33
    int-to-long p3, p3

    .line 34
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaInfo:Lcom/hiby/music/smartlink/source/MediaInfo;

    .line 35
    .line 36
    long-to-int p4, p3

    .line 37
    invoke-virtual {v1, p2, p4}, Lcom/hiby/music/smartlink/source/MediaInfo;->setCoverSize(II)V

    .line 38
    .line 39
    .line 40
    :cond_0
    :goto_0
    const/4 v3, 0x0

    .line 41
    goto/16 :goto_8

    .line 42
    .line 43
    :pswitch_1
    if-ltz p1, :cond_1

    .line 44
    .line 45
    if-eqz p4, :cond_1

    .line 46
    .line 47
    array-length p2, p4

    .line 48
    if-lt p2, v2, :cond_1

    .line 49
    .line 50
    if-eqz p3, :cond_1

    .line 51
    .line 52
    array-length p2, p3

    .line 53
    if-lt p2, v3, :cond_1

    .line 54
    .line 55
    aget-object p2, p4, v5

    .line 56
    .line 57
    invoke-virtual {p2}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v6

    .line 61
    aget-object p2, p4, v3

    .line 62
    .line 63
    invoke-virtual {p2}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    aget-object p3, p3, v5

    .line 68
    .line 69
    invoke-virtual {p3}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getInt()I

    .line 70
    .line 71
    .line 72
    move-result p3

    .line 73
    goto :goto_1

    .line 74
    :cond_1
    move-object p2, v6

    .line 75
    const/4 p3, 0x1

    .line 76
    :goto_1
    if-nez p3, :cond_2

    .line 77
    .line 78
    iget-object p3, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaListInfo:Lcom/hiby/music/smartlink/source/MediaListInfo;

    .line 79
    .line 80
    sget-object p4, Lcom/hiby/music/smartlink/source/ActionMsg;->Success:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 81
    .line 82
    iput-object p4, p3, Lcom/hiby/music/smartlink/source/MediaListInfo;->msg:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_2
    if-ne p3, v3, :cond_3

    .line 86
    .line 87
    iget-object p3, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaListInfo:Lcom/hiby/music/smartlink/source/MediaListInfo;

    .line 88
    .line 89
    sget-object p4, Lcom/hiby/music/smartlink/source/ActionMsg;->UnknowError:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 90
    .line 91
    iput-object p4, p3, Lcom/hiby/music/smartlink/source/MediaListInfo;->msg:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_3
    if-ne p3, v2, :cond_4

    .line 95
    .line 96
    iget-object p3, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaListInfo:Lcom/hiby/music/smartlink/source/MediaListInfo;

    .line 97
    .line 98
    sget-object p4, Lcom/hiby/music/smartlink/source/ActionMsg;->IllegalWord:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 99
    .line 100
    iput-object p4, p3, Lcom/hiby/music/smartlink/source/MediaListInfo;->msg:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_4
    if-ne p3, v1, :cond_5

    .line 104
    .line 105
    iget-object p3, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaListInfo:Lcom/hiby/music/smartlink/source/MediaListInfo;

    .line 106
    .line 107
    sget-object p4, Lcom/hiby/music/smartlink/source/ActionMsg;->PlaylistExist:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 108
    .line 109
    iput-object p4, p3, Lcom/hiby/music/smartlink/source/MediaListInfo;->msg:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 110
    .line 111
    goto :goto_2

    .line 112
    :cond_5
    const/4 p4, 0x4

    .line 113
    if-ne p3, p4, :cond_6

    .line 114
    .line 115
    iget-object p3, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaListInfo:Lcom/hiby/music/smartlink/source/MediaListInfo;

    .line 116
    .line 117
    sget-object p4, Lcom/hiby/music/smartlink/source/ActionMsg;->PlaylistUnExist:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 118
    .line 119
    iput-object p4, p3, Lcom/hiby/music/smartlink/source/MediaListInfo;->msg:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 120
    .line 121
    :cond_6
    :goto_2
    iget-object p3, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaListInfo:Lcom/hiby/music/smartlink/source/MediaListInfo;

    .line 122
    .line 123
    iput-object v6, p3, Lcom/hiby/music/smartlink/source/MediaListInfo;->fromName:Ljava/lang/String;

    .line 124
    .line 125
    iput-object p2, p3, Lcom/hiby/music/smartlink/source/MediaListInfo;->toName:Ljava/lang/String;

    .line 126
    .line 127
    sget-object v0, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_renameplaylist:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 128
    .line 129
    :goto_3
    const/4 v3, 0x0

    .line 130
    const/4 v5, 0x1

    .line 131
    goto/16 :goto_8

    .line 132
    .line 133
    :pswitch_2
    new-instance p2, Ljava/util/ArrayList;

    .line 134
    .line 135
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 136
    .line 137
    .line 138
    if-ltz p1, :cond_8

    .line 139
    .line 140
    if-eqz p4, :cond_8

    .line 141
    .line 142
    array-length v0, p4

    .line 143
    if-lt v0, v2, :cond_8

    .line 144
    .line 145
    if-eqz p3, :cond_8

    .line 146
    .line 147
    array-length v0, p3

    .line 148
    if-lt v0, v3, :cond_8

    .line 149
    .line 150
    aget-object p4, p4, v5

    .line 151
    .line 152
    invoke-virtual {p4}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getStringArray()[Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object p4

    .line 156
    if-eqz p4, :cond_7

    .line 157
    .line 158
    array-length v0, p4

    .line 159
    if-lez v0, :cond_7

    .line 160
    .line 161
    invoke-static {p4}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 162
    .line 163
    .line 164
    move-result-object p4

    .line 165
    invoke-interface {p2, p4}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 166
    .line 167
    .line 168
    :cond_7
    aget-object p3, p3, v5

    .line 169
    .line 170
    invoke-virtual {p3}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getInt()I

    .line 171
    .line 172
    .line 173
    move-result p3

    .line 174
    if-gez p3, :cond_8

    .line 175
    .line 176
    iget-object p3, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaListInfo:Lcom/hiby/music/smartlink/source/MediaListInfo;

    .line 177
    .line 178
    sget-object p4, Lcom/hiby/music/smartlink/source/ActionMsg;->UnknowError:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 179
    .line 180
    iput-object p4, p3, Lcom/hiby/music/smartlink/source/MediaListInfo;->msg:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 181
    .line 182
    goto :goto_4

    .line 183
    :cond_8
    iget-object p3, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaListInfo:Lcom/hiby/music/smartlink/source/MediaListInfo;

    .line 184
    .line 185
    sget-object p4, Lcom/hiby/music/smartlink/source/ActionMsg;->Success:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 186
    .line 187
    iput-object p4, p3, Lcom/hiby/music/smartlink/source/MediaListInfo;->msg:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 188
    .line 189
    :goto_4
    iget-object p3, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaListInfo:Lcom/hiby/music/smartlink/source/MediaListInfo;

    .line 190
    .line 191
    iput-object p2, p3, Lcom/hiby/music/smartlink/source/MediaListInfo;->actionIds:Ljava/util/List;

    .line 192
    .line 193
    sget-object v0, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_deleteplaylist:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 194
    .line 195
    goto :goto_3

    .line 196
    :pswitch_3
    if-ltz p1, :cond_9

    .line 197
    .line 198
    if-eqz p4, :cond_9

    .line 199
    .line 200
    array-length p2, p4

    .line 201
    if-lt p2, v3, :cond_9

    .line 202
    .line 203
    if-eqz p3, :cond_9

    .line 204
    .line 205
    array-length p2, p3

    .line 206
    if-lt p2, v3, :cond_9

    .line 207
    .line 208
    aget-object p2, p4, v5

    .line 209
    .line 210
    invoke-virtual {p2}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getString()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v6

    .line 214
    aget-object p2, p3, v5

    .line 215
    .line 216
    invoke-virtual {p2}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getInt()I

    .line 217
    .line 218
    .line 219
    move-result p2

    .line 220
    goto :goto_5

    .line 221
    :cond_9
    const/4 p2, 0x1

    .line 222
    :goto_5
    if-nez p2, :cond_a

    .line 223
    .line 224
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaListInfo:Lcom/hiby/music/smartlink/source/MediaListInfo;

    .line 225
    .line 226
    sget-object p3, Lcom/hiby/music/smartlink/source/ActionMsg;->Success:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 227
    .line 228
    iput-object p3, p2, Lcom/hiby/music/smartlink/source/MediaListInfo;->msg:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 229
    .line 230
    goto :goto_6

    .line 231
    :cond_a
    if-ne p2, v3, :cond_b

    .line 232
    .line 233
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaListInfo:Lcom/hiby/music/smartlink/source/MediaListInfo;

    .line 234
    .line 235
    sget-object p3, Lcom/hiby/music/smartlink/source/ActionMsg;->UnknowError:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 236
    .line 237
    iput-object p3, p2, Lcom/hiby/music/smartlink/source/MediaListInfo;->msg:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 238
    .line 239
    goto :goto_6

    .line 240
    :cond_b
    if-ne p2, v2, :cond_c

    .line 241
    .line 242
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaListInfo:Lcom/hiby/music/smartlink/source/MediaListInfo;

    .line 243
    .line 244
    sget-object p3, Lcom/hiby/music/smartlink/source/ActionMsg;->IllegalWord:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 245
    .line 246
    iput-object p3, p2, Lcom/hiby/music/smartlink/source/MediaListInfo;->msg:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 247
    .line 248
    goto :goto_6

    .line 249
    :cond_c
    if-ne p2, v1, :cond_d

    .line 250
    .line 251
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaListInfo:Lcom/hiby/music/smartlink/source/MediaListInfo;

    .line 252
    .line 253
    sget-object p3, Lcom/hiby/music/smartlink/source/ActionMsg;->PlaylistExist:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 254
    .line 255
    iput-object p3, p2, Lcom/hiby/music/smartlink/source/MediaListInfo;->msg:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 256
    .line 257
    :cond_d
    :goto_6
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaListInfo:Lcom/hiby/music/smartlink/source/MediaListInfo;

    .line 258
    .line 259
    iput-object v6, p2, Lcom/hiby/music/smartlink/source/MediaListInfo;->fromName:Ljava/lang/String;

    .line 260
    .line 261
    sget-object v0, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_createplaylist:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 262
    .line 263
    goto/16 :goto_3

    .line 264
    .line 265
    :pswitch_4
    new-instance p2, Ljava/util/ArrayList;

    .line 266
    .line 267
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 268
    .line 269
    .line 270
    new-instance v0, Ljava/util/ArrayList;

    .line 271
    .line 272
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 273
    .line 274
    .line 275
    if-ltz p1, :cond_f

    .line 276
    .line 277
    if-eqz p4, :cond_f

    .line 278
    .line 279
    array-length v1, p4

    .line 280
    if-lt v1, v2, :cond_f

    .line 281
    .line 282
    if-eqz p3, :cond_f

    .line 283
    .line 284
    array-length v1, p3

    .line 285
    if-lt v1, v2, :cond_f

    .line 286
    .line 287
    aget-object v1, p4, v5

    .line 288
    .line 289
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getString()Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v6

    .line 293
    aget-object p4, p4, v3

    .line 294
    .line 295
    invoke-virtual {p4}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getStringArray()[Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object p4

    .line 299
    aget-object p3, p3, v3

    .line 300
    .line 301
    invoke-virtual {p3}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getStringArray()[Ljava/lang/String;

    .line 302
    .line 303
    .line 304
    move-result-object p3

    .line 305
    if-eqz p4, :cond_e

    .line 306
    .line 307
    array-length v1, p4

    .line 308
    if-lez v1, :cond_e

    .line 309
    .line 310
    invoke-static {p4}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 311
    .line 312
    .line 313
    move-result-object p4

    .line 314
    invoke-interface {p2, p4}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 315
    .line 316
    .line 317
    :cond_e
    if-eqz p3, :cond_f

    .line 318
    .line 319
    array-length p4, p3

    .line 320
    if-lez p4, :cond_f

    .line 321
    .line 322
    invoke-static {p3}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 323
    .line 324
    .line 325
    move-result-object p3

    .line 326
    invoke-interface {v0, p3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 327
    .line 328
    .line 329
    :cond_f
    iget-object p3, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaListInfo:Lcom/hiby/music/smartlink/source/MediaListInfo;

    .line 330
    .line 331
    iput-object v6, p3, Lcom/hiby/music/smartlink/source/MediaListInfo;->fromName:Ljava/lang/String;

    .line 332
    .line 333
    iput-object p2, p3, Lcom/hiby/music/smartlink/source/MediaListInfo;->actionIds:Ljava/util/List;

    .line 334
    .line 335
    iput-object v0, p3, Lcom/hiby/music/smartlink/source/MediaListInfo;->resultIds:Ljava/util/List;

    .line 336
    .line 337
    sget-object v0, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_deletefromplaylist:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 338
    .line 339
    goto/16 :goto_3

    .line 340
    .line 341
    :pswitch_5
    new-instance p2, Ljava/util/ArrayList;

    .line 342
    .line 343
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 344
    .line 345
    .line 346
    new-instance v0, Ljava/util/ArrayList;

    .line 347
    .line 348
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 349
    .line 350
    .line 351
    if-ltz p1, :cond_11

    .line 352
    .line 353
    if-eqz p4, :cond_11

    .line 354
    .line 355
    array-length v1, p4

    .line 356
    if-lt v1, v2, :cond_11

    .line 357
    .line 358
    if-eqz p3, :cond_11

    .line 359
    .line 360
    array-length v1, p3

    .line 361
    if-lt v1, v2, :cond_11

    .line 362
    .line 363
    aget-object v1, p4, v5

    .line 364
    .line 365
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getString()Ljava/lang/String;

    .line 366
    .line 367
    .line 368
    move-result-object v6

    .line 369
    aget-object p4, p4, v3

    .line 370
    .line 371
    invoke-virtual {p4}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getStringArray()[Ljava/lang/String;

    .line 372
    .line 373
    .line 374
    move-result-object p4

    .line 375
    aget-object p3, p3, v3

    .line 376
    .line 377
    invoke-virtual {p3}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getStringArray()[Ljava/lang/String;

    .line 378
    .line 379
    .line 380
    move-result-object p3

    .line 381
    if-eqz p4, :cond_10

    .line 382
    .line 383
    array-length v1, p4

    .line 384
    if-lez v1, :cond_10

    .line 385
    .line 386
    invoke-static {p4}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 387
    .line 388
    .line 389
    move-result-object p4

    .line 390
    invoke-interface {p2, p4}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 391
    .line 392
    .line 393
    :cond_10
    if-eqz p3, :cond_11

    .line 394
    .line 395
    array-length p4, p3

    .line 396
    if-lez p4, :cond_11

    .line 397
    .line 398
    invoke-static {p3}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 399
    .line 400
    .line 401
    move-result-object p3

    .line 402
    invoke-interface {v0, p3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 403
    .line 404
    .line 405
    :cond_11
    iget-object p3, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaListInfo:Lcom/hiby/music/smartlink/source/MediaListInfo;

    .line 406
    .line 407
    iput-object v6, p3, Lcom/hiby/music/smartlink/source/MediaListInfo;->fromName:Ljava/lang/String;

    .line 408
    .line 409
    iput-object p2, p3, Lcom/hiby/music/smartlink/source/MediaListInfo;->actionIds:Ljava/util/List;

    .line 410
    .line 411
    iput-object v0, p3, Lcom/hiby/music/smartlink/source/MediaListInfo;->resultIds:Ljava/util/List;

    .line 412
    .line 413
    sget-object v0, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_removefromplaylist:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 414
    .line 415
    goto/16 :goto_3

    .line 416
    .line 417
    :pswitch_6
    new-instance p2, Ljava/util/ArrayList;

    .line 418
    .line 419
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 420
    .line 421
    .line 422
    if-ltz p1, :cond_13

    .line 423
    .line 424
    if-eqz p4, :cond_13

    .line 425
    .line 426
    array-length v0, p4

    .line 427
    if-lt v0, v1, :cond_13

    .line 428
    .line 429
    if-eqz p3, :cond_13

    .line 430
    .line 431
    array-length v0, p3

    .line 432
    if-lt v0, v3, :cond_13

    .line 433
    .line 434
    aget-object v0, p4, v5

    .line 435
    .line 436
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getString()Ljava/lang/String;

    .line 437
    .line 438
    .line 439
    move-result-object v6

    .line 440
    aget-object v0, p4, v3

    .line 441
    .line 442
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getString()Ljava/lang/String;

    .line 443
    .line 444
    .line 445
    move-result-object v0

    .line 446
    aget-object p4, p4, v2

    .line 447
    .line 448
    invoke-virtual {p4}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getStringArray()[Ljava/lang/String;

    .line 449
    .line 450
    .line 451
    move-result-object p4

    .line 452
    if-eqz p4, :cond_12

    .line 453
    .line 454
    array-length v1, p4

    .line 455
    if-lez v1, :cond_12

    .line 456
    .line 457
    invoke-static {p4}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 458
    .line 459
    .line 460
    move-result-object p4

    .line 461
    invoke-interface {p2, p4}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 462
    .line 463
    .line 464
    :cond_12
    aget-object p3, p3, v5

    .line 465
    .line 466
    invoke-virtual {p3}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getInt()I

    .line 467
    .line 468
    .line 469
    move-result p3

    .line 470
    goto :goto_7

    .line 471
    :cond_13
    move-object v0, v6

    .line 472
    const/4 p3, -0x1

    .line 473
    :goto_7
    iget-object p4, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaListInfo:Lcom/hiby/music/smartlink/source/MediaListInfo;

    .line 474
    .line 475
    iput-object v6, p4, Lcom/hiby/music/smartlink/source/MediaListInfo;->fromName:Ljava/lang/String;

    .line 476
    .line 477
    iput-object v0, p4, Lcom/hiby/music/smartlink/source/MediaListInfo;->toName:Ljava/lang/String;

    .line 478
    .line 479
    iput-object p2, p4, Lcom/hiby/music/smartlink/source/MediaListInfo;->actionIds:Ljava/util/List;

    .line 480
    .line 481
    iput p3, p4, Lcom/hiby/music/smartlink/source/MediaListInfo;->resultSize:I

    .line 482
    .line 483
    sget-object v0, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_addtoplaylist:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 484
    .line 485
    goto/16 :goto_3

    .line 486
    .line 487
    :pswitch_7
    if-ltz p1, :cond_14

    .line 488
    .line 489
    if-eqz p4, :cond_14

    .line 490
    .line 491
    array-length p2, p4

    .line 492
    if-lt p2, v1, :cond_14

    .line 493
    .line 494
    sget-object v0, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_all:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 495
    .line 496
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaInfo:Lcom/hiby/music/smartlink/source/MediaInfo;

    .line 497
    .line 498
    invoke-virtual {p2, v5}, Lcom/hiby/music/smartlink/source/MediaInfo;->reset(Z)V

    .line 499
    .line 500
    .line 501
    goto/16 :goto_0

    .line 502
    .line 503
    :cond_14
    sget-object v0, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_indexChangeErr:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 504
    .line 505
    goto/16 :goto_0

    .line 506
    .line 507
    :pswitch_8
    sget-object v0, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_sendFileDatas:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 508
    .line 509
    goto/16 :goto_0

    .line 510
    .line 511
    :pswitch_9
    if-ltz p1, :cond_15

    .line 512
    .line 513
    sget-object p2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 514
    .line 515
    const-string p3, "tag-n debug 10-8 setFileinit() success!!!"

    .line 516
    .line 517
    invoke-virtual {p2, p3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 518
    .line 519
    .line 520
    :cond_15
    sget-object v0, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_sendFileInit:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 521
    .line 522
    goto/16 :goto_0

    .line 523
    .line 524
    :pswitch_a
    if-ltz p1, :cond_0

    .line 525
    .line 526
    if-eqz p4, :cond_0

    .line 527
    .line 528
    array-length p2, p4

    .line 529
    if-lt p2, v3, :cond_0

    .line 530
    .line 531
    aget-object p2, p4, v5

    .line 532
    .line 533
    invoke-virtual {p2}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getLong()J

    .line 534
    .line 535
    .line 536
    move-result-wide p2

    .line 537
    iget-object p4, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaInfo:Lcom/hiby/music/smartlink/source/MediaInfo;

    .line 538
    .line 539
    invoke-virtual {p4, p2, p3}, Lcom/hiby/music/smartlink/source/MediaInfo;->setProgress(J)V

    .line 540
    .line 541
    .line 542
    sget-object v0, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_seekbar:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 543
    .line 544
    goto/16 :goto_0

    .line 545
    .line 546
    :pswitch_b
    if-ltz p1, :cond_16

    .line 547
    .line 548
    sget-object v0, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_all:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 549
    .line 550
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaInfo:Lcom/hiby/music/smartlink/source/MediaInfo;

    .line 551
    .line 552
    invoke-virtual {p2, v5}, Lcom/hiby/music/smartlink/source/MediaInfo;->reset(Z)V

    .line 553
    .line 554
    .line 555
    goto/16 :goto_0

    .line 556
    .line 557
    :cond_16
    sget-object v0, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_indexChangeErr:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 558
    .line 559
    goto/16 :goto_0

    .line 560
    .line 561
    :pswitch_c
    if-ltz p1, :cond_17

    .line 562
    .line 563
    sget-object v0, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_all:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 564
    .line 565
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaInfo:Lcom/hiby/music/smartlink/source/MediaInfo;

    .line 566
    .line 567
    invoke-virtual {p2, v5}, Lcom/hiby/music/smartlink/source/MediaInfo;->reset(Z)V

    .line 568
    .line 569
    .line 570
    goto/16 :goto_0

    .line 571
    .line 572
    :cond_17
    sget-object v0, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_indexChangeErr:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 573
    .line 574
    goto/16 :goto_0

    .line 575
    .line 576
    :pswitch_d
    if-ltz p1, :cond_18

    .line 577
    .line 578
    if-eqz p4, :cond_18

    .line 579
    .line 580
    array-length p2, p4

    .line 581
    if-lt p2, v2, :cond_18

    .line 582
    .line 583
    sget-object v0, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_all:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 584
    .line 585
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaInfo:Lcom/hiby/music/smartlink/source/MediaInfo;

    .line 586
    .line 587
    invoke-virtual {p2, v5}, Lcom/hiby/music/smartlink/source/MediaInfo;->reset(Z)V

    .line 588
    .line 589
    .line 590
    goto/16 :goto_0

    .line 591
    .line 592
    :cond_18
    sget-object v0, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_indexChangeErr:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 593
    .line 594
    goto/16 :goto_0

    .line 595
    .line 596
    :pswitch_e
    if-ltz p1, :cond_19

    .line 597
    .line 598
    if-eqz p4, :cond_19

    .line 599
    .line 600
    array-length p2, p4

    .line 601
    if-lt p2, v3, :cond_19

    .line 602
    .line 603
    if-eqz p3, :cond_19

    .line 604
    .line 605
    array-length p2, p3

    .line 606
    if-lt p2, v3, :cond_19

    .line 607
    .line 608
    aget-object p2, p4, v5

    .line 609
    .line 610
    invoke-virtual {p2}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getInt()I

    .line 611
    .line 612
    .line 613
    move-result p2

    .line 614
    iget-object p3, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mDeviceInfo:Lcom/hiby/music/smartlink/source/DeviceInfo;

    .line 615
    .line 616
    invoke-virtual {p3, p2}, Lcom/hiby/music/smartlink/source/DeviceInfo;->setCurVolume(I)V

    .line 617
    .line 618
    .line 619
    :cond_19
    sget-object v0, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_curVolume:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 620
    .line 621
    goto :goto_8

    .line 622
    :pswitch_f
    if-ltz p1, :cond_1a

    .line 623
    .line 624
    if-eqz p4, :cond_1a

    .line 625
    .line 626
    array-length p2, p4

    .line 627
    if-lt p2, v3, :cond_1a

    .line 628
    .line 629
    if-eqz p3, :cond_1a

    .line 630
    .line 631
    array-length p2, p3

    .line 632
    if-lt p2, v3, :cond_1a

    .line 633
    .line 634
    aget-object p2, p4, v5

    .line 635
    .line 636
    invoke-virtual {p2}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getInt()I

    .line 637
    .line 638
    .line 639
    move-result p2

    .line 640
    iget-object p3, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaInfo:Lcom/hiby/music/smartlink/source/MediaInfo;

    .line 641
    .line 642
    invoke-virtual {p3, p2}, Lcom/hiby/music/smartlink/source/MediaInfo;->setPlayMode(I)V

    .line 643
    .line 644
    .line 645
    :cond_1a
    sget-object v0, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_mode:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 646
    .line 647
    goto/16 :goto_0

    .line 648
    .line 649
    :pswitch_10
    if-ltz p1, :cond_1b

    .line 650
    .line 651
    if-eqz p4, :cond_1b

    .line 652
    .line 653
    array-length p2, p4

    .line 654
    if-lt p2, v3, :cond_1b

    .line 655
    .line 656
    if-eqz p3, :cond_1b

    .line 657
    .line 658
    array-length p2, p3

    .line 659
    if-lt p2, v3, :cond_1b

    .line 660
    .line 661
    aget-object p2, p4, v5

    .line 662
    .line 663
    invoke-virtual {p2}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getInt()I

    .line 664
    .line 665
    .line 666
    move-result p2

    .line 667
    new-instance p3, Ljava/lang/StringBuilder;

    .line 668
    .line 669
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 670
    .line 671
    .line 672
    const-string p4, "HL_ACTION_SET_PLAY_STATE setPlayState = "

    .line 673
    .line 674
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 675
    .line 676
    .line 677
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 678
    .line 679
    .line 680
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 681
    .line 682
    .line 683
    move-result-object p3

    .line 684
    const-string p4, "MMMM"

    .line 685
    .line 686
    invoke-static {p4, p3}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 687
    .line 688
    .line 689
    iget-object p3, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaInfo:Lcom/hiby/music/smartlink/source/MediaInfo;

    .line 690
    .line 691
    invoke-virtual {p3, p2}, Lcom/hiby/music/smartlink/source/MediaInfo;->setPlayState(I)V

    .line 692
    .line 693
    .line 694
    :cond_1b
    sget-object v0, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_play:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 695
    .line 696
    goto/16 :goto_0

    .line 697
    .line 698
    :goto_8
    sget-object p2, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_sendFileInit:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 699
    .line 700
    if-ne v0, p2, :cond_1c

    .line 701
    .line 702
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 703
    .line 704
    invoke-virtual {p2, p1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->notifySendFileInit(I)V

    .line 705
    .line 706
    .line 707
    return v4

    .line 708
    :cond_1c
    sget-object p2, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_sendFileDatas:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 709
    .line 710
    if-ne v0, p2, :cond_1d

    .line 711
    .line 712
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 713
    .line 714
    invoke-virtual {p2, p1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->notifySendFileDatas(I)V

    .line 715
    .line 716
    .line 717
    return v4

    .line 718
    :cond_1d
    if-eqz v3, :cond_1e

    .line 719
    .line 720
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 721
    .line 722
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mDeviceInfo:Lcom/hiby/music/smartlink/source/DeviceInfo;

    .line 723
    .line 724
    invoke-virtual {p1, p2, v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->notifyDeviceInfoDataChanged(Lcom/hiby/music/smartlink/source/DeviceInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V

    .line 725
    .line 726
    .line 727
    goto :goto_9

    .line 728
    :cond_1e
    if-eqz v5, :cond_1f

    .line 729
    .line 730
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 731
    .line 732
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaListInfo:Lcom/hiby/music/smartlink/source/MediaListInfo;

    .line 733
    .line 734
    invoke-virtual {p1, p2, v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->notifyMediaListInfoChanged(Lcom/hiby/music/smartlink/source/MediaListInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V

    .line 735
    .line 736
    .line 737
    goto :goto_9

    .line 738
    :cond_1f
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 739
    .line 740
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaInfo:Lcom/hiby/music/smartlink/source/MediaInfo;

    .line 741
    .line 742
    invoke-virtual {p1, p2, v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->notifyMediaInfoDataChanged(Lcom/hiby/music/smartlink/source/MediaInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V

    .line 743
    .line 744
    .line 745
    :goto_9
    return v4

    .line 746
    nop

    .line 747
    :pswitch_data_0
    .packed-switch 0x1201
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private dealServiceMediaControlNotifyCallback(II[Lcom/hiby/music/smartlink/hl/HLBasicValue;[Lcom/hiby/music/smartlink/hl/HLBasicValue;)I
    .locals 3

    .line 1
    sget-object p1, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_none:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 2
    .line 3
    const/4 p3, 0x0

    .line 4
    const/4 v0, 0x1

    .line 5
    new-array v1, v0, [B

    .line 6
    .line 7
    aput-byte p3, v1, p3

    .line 8
    .line 9
    const/4 v2, 0x2

    .line 10
    packed-switch p2, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    :pswitch_0
    goto/16 :goto_2

    .line 14
    .line 15
    :pswitch_1
    sget-object p1, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_renameplaylist:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 16
    .line 17
    goto/16 :goto_2

    .line 18
    .line 19
    :pswitch_2
    sget-object p1, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_deleteplaylist:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 20
    .line 21
    goto/16 :goto_2

    .line 22
    .line 23
    :pswitch_3
    sget-object p1, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_createplaylist:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 24
    .line 25
    goto/16 :goto_2

    .line 26
    .line 27
    :pswitch_4
    sget-object p1, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_deletefromplaylist:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 28
    .line 29
    goto/16 :goto_2

    .line 30
    .line 31
    :pswitch_5
    sget-object p1, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_removefromplaylist:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 32
    .line 33
    goto/16 :goto_2

    .line 34
    .line 35
    :pswitch_6
    sget-object p1, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_addtoplaylist:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 36
    .line 37
    goto/16 :goto_2

    .line 38
    .line 39
    :pswitch_7
    sget-object p1, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_indexChangeErr:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 40
    .line 41
    goto/16 :goto_2

    .line 42
    .line 43
    :pswitch_8
    if-eqz p4, :cond_0

    .line 44
    .line 45
    array-length p1, p4

    .line 46
    if-lt p1, v2, :cond_0

    .line 47
    .line 48
    aget-object p1, p4, p3

    .line 49
    .line 50
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getByteArray()[B

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    aget-object p1, p4, v0

    .line 55
    .line 56
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getLong()J

    .line 57
    .line 58
    .line 59
    :cond_0
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaInfo:Lcom/hiby/music/smartlink/source/MediaInfo;

    .line 60
    .line 61
    invoke-virtual {p1, v1}, Lcom/hiby/music/smartlink/source/MediaInfo;->setLyric([B)V

    .line 62
    .line 63
    .line 64
    sget-object p1, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_sendFileDatas:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :pswitch_9
    if-eqz p4, :cond_1

    .line 68
    .line 69
    array-length p1, p4

    .line 70
    if-lt p1, v2, :cond_1

    .line 71
    .line 72
    aget-object p1, p4, p3

    .line 73
    .line 74
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    aget-object p2, p4, v0

    .line 79
    .line 80
    invoke-virtual {p2}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getLong()J

    .line 81
    .line 82
    .line 83
    move-result-wide p2

    .line 84
    goto :goto_0

    .line 85
    :cond_1
    const-string p1, ""

    .line 86
    .line 87
    const-wide/16 p2, 0x0

    .line 88
    .line 89
    :goto_0
    if-eqz p1, :cond_3

    .line 90
    .line 91
    const-string p4, "<protocol>"

    .line 92
    .line 93
    invoke-virtual {p1, p4}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 94
    .line 95
    .line 96
    move-result p4

    .line 97
    const-string v0, "<type>"

    .line 98
    .line 99
    invoke-virtual {p1, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    if-gez v0, :cond_2

    .line 104
    .line 105
    const-string v0, "<name>"

    .line 106
    .line 107
    invoke-virtual {p1, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    :cond_2
    if-ltz p4, :cond_3

    .line 112
    .line 113
    if-lez v0, :cond_3

    .line 114
    .line 115
    :try_start_0
    invoke-virtual {p1, p4, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object p4

    .line 119
    const/16 v0, 0xa

    .line 120
    .line 121
    invoke-virtual {p4, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p4

    .line 125
    const-string v0, "lrc"

    .line 126
    .line 127
    invoke-virtual {p4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result p4

    .line 131
    if-eqz p4, :cond_3

    .line 132
    .line 133
    iget-object p4, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaInfo:Lcom/hiby/music/smartlink/source/MediaInfo;

    .line 134
    .line 135
    invoke-virtual {p4, p1}, Lcom/hiby/music/smartlink/source/MediaInfo;->setLyricPath(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaInfo:Lcom/hiby/music/smartlink/source/MediaInfo;

    .line 139
    .line 140
    invoke-virtual {p1, p2, p3}, Lcom/hiby/music/smartlink/source/MediaInfo;->setLyricFileLength(J)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 141
    .line 142
    .line 143
    goto :goto_1

    .line 144
    :catch_0
    move-exception p1

    .line 145
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 146
    .line 147
    .line 148
    :cond_3
    :goto_1
    sget-object p1, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_sendFileInit:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 149
    .line 150
    goto :goto_2

    .line 151
    :pswitch_a
    sget-object p1, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_curVolume:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 152
    .line 153
    goto :goto_2

    .line 154
    :pswitch_b
    sget-object p1, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_mode:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 155
    .line 156
    goto :goto_2

    .line 157
    :pswitch_c
    sget-object p1, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_play:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 158
    .line 159
    :goto_2
    :pswitch_d
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 160
    .line 161
    iget-object p3, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaInfo:Lcom/hiby/music/smartlink/source/MediaInfo;

    .line 162
    .line 163
    invoke-virtual {p2, p3, p1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->notifyMediaInfoDataChanged(Lcom/hiby/music/smartlink/source/MediaInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V

    .line 164
    .line 165
    .line 166
    const/4 p1, -0x1

    .line 167
    return p1

    .line 168
    nop

    .line 169
    :pswitch_data_0
    .packed-switch 0x1201
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_d
    .end packed-switch
.end method

.method private dealServiceMediaInfo(II[Lcom/hiby/music/smartlink/hl/HLBasicValue;[Lcom/hiby/music/smartlink/hl/HLBasicValue;)I
    .locals 6

    .line 1
    sget-object p4, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_none:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x1

    .line 5
    new-array v2, v1, [B

    .line 6
    .line 7
    aput-byte v0, v2, v0

    .line 8
    .line 9
    const/4 v3, 0x2

    .line 10
    const/4 v4, -0x1

    .line 11
    const-string v5, ""

    .line 12
    .line 13
    packed-switch p2, :pswitch_data_0

    .line 14
    .line 15
    .line 16
    :goto_0
    const/4 v1, 0x0

    .line 17
    goto/16 :goto_6

    .line 18
    .line 19
    :pswitch_0
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaInfo:Lcom/hiby/music/smartlink/source/MediaInfo;

    .line 20
    .line 21
    invoke-virtual {p2, p1}, Lcom/hiby/music/smartlink/source/MediaInfo;->setPlayErrorCode(I)V

    .line 22
    .line 23
    .line 24
    sget-object p4, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_playerrorcode:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :pswitch_1
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaListInfo:Lcom/hiby/music/smartlink/source/MediaListInfo;

    .line 28
    .line 29
    invoke-virtual {p2, p1}, Lcom/hiby/music/smartlink/source/MediaListInfo;->setResult(I)V

    .line 30
    .line 31
    .line 32
    if-ltz p1, :cond_0

    .line 33
    .line 34
    if-eqz p3, :cond_0

    .line 35
    .line 36
    array-length p1, p3

    .line 37
    if-lt p1, v3, :cond_0

    .line 38
    .line 39
    aget-object p1, p3, v1

    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaListInfo:Lcom/hiby/music/smartlink/source/MediaListInfo;

    .line 46
    .line 47
    invoke-virtual {p2, p1}, Lcom/hiby/music/smartlink/source/MediaListInfo;->setPlaylistName(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_0
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaListInfo:Lcom/hiby/music/smartlink/source/MediaListInfo;

    .line 52
    .line 53
    invoke-virtual {p1, v5}, Lcom/hiby/music/smartlink/source/MediaListInfo;->setPlaylistName(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    :goto_1
    sget-object p4, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_reset:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 57
    .line 58
    goto/16 :goto_6

    .line 59
    .line 60
    :pswitch_2
    if-eqz p3, :cond_1

    .line 61
    .line 62
    array-length p1, p3

    .line 63
    if-lt p1, v1, :cond_1

    .line 64
    .line 65
    aget-object p1, p3, v0

    .line 66
    .line 67
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getMetaInfo()[Lcom/hiby/music/smartlink/source/BriefMetaInfo;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    if-eqz p1, :cond_1

    .line 72
    .line 73
    array-length p2, p1

    .line 74
    if-lez p2, :cond_1

    .line 75
    .line 76
    aget-object p1, p1, v0

    .line 77
    .line 78
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaInfo:Lcom/hiby/music/smartlink/source/MediaInfo;

    .line 79
    .line 80
    invoke-virtual {p2, p1}, Lcom/hiby/music/smartlink/source/MediaInfo;->setMetaInfo(Lcom/hiby/music/smartlink/source/BriefMetaInfo;)V

    .line 81
    .line 82
    .line 83
    :cond_1
    sget-object p4, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_curMetaInfo:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :pswitch_3
    if-ltz p1, :cond_2

    .line 87
    .line 88
    if-eqz p3, :cond_2

    .line 89
    .line 90
    array-length p1, p3

    .line 91
    if-lt p1, v3, :cond_2

    .line 92
    .line 93
    aget-object p1, p3, v1

    .line 94
    .line 95
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getString()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v5

    .line 99
    :cond_2
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaInfo:Lcom/hiby/music/smartlink/source/MediaInfo;

    .line 100
    .line 101
    invoke-virtual {p1, v5}, Lcom/hiby/music/smartlink/source/MediaInfo;->setCurPlayUuid(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    sget-object p4, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_getPlayUuid:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 105
    .line 106
    goto :goto_0

    .line 107
    :pswitch_4
    if-eqz p3, :cond_3

    .line 108
    .line 109
    array-length p1, p3

    .line 110
    if-lt p1, v1, :cond_3

    .line 111
    .line 112
    aget-object p1, p3, v0

    .line 113
    .line 114
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v5

    .line 118
    :cond_3
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaInfo:Lcom/hiby/music/smartlink/source/MediaInfo;

    .line 119
    .line 120
    invoke-virtual {p1, v5}, Lcom/hiby/music/smartlink/source/MediaInfo;->setCurPlaylistName(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    sget-object p4, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_playlistname:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 124
    .line 125
    goto :goto_0

    .line 126
    :pswitch_5
    if-eqz p3, :cond_4

    .line 127
    .line 128
    array-length p1, p3

    .line 129
    if-lt p1, v1, :cond_4

    .line 130
    .line 131
    aget-object p1, p3, v0

    .line 132
    .line 133
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getInt()I

    .line 134
    .line 135
    .line 136
    move-result p1

    .line 137
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mDeviceInfo:Lcom/hiby/music/smartlink/source/DeviceInfo;

    .line 138
    .line 139
    invoke-virtual {p2, p1}, Lcom/hiby/music/smartlink/source/DeviceInfo;->setCurVolume(I)V

    .line 140
    .line 141
    .line 142
    :cond_4
    iget-boolean p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->isFirstTime:Z

    .line 143
    .line 144
    if-eqz p1, :cond_5

    .line 145
    .line 146
    iput-boolean v0, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->isFirstTime:Z

    .line 147
    .line 148
    :goto_2
    const/4 v0, 0x1

    .line 149
    goto/16 :goto_0

    .line 150
    .line 151
    :cond_5
    sget-object p4, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_curVolume:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 152
    .line 153
    goto :goto_2

    .line 154
    :pswitch_6
    if-eqz p3, :cond_6

    .line 155
    .line 156
    array-length p1, p3

    .line 157
    if-lt p1, v3, :cond_6

    .line 158
    .line 159
    aget-object p1, p3, v1

    .line 160
    .line 161
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getByteArray()[B

    .line 162
    .line 163
    .line 164
    move-result-object v2

    .line 165
    :cond_6
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaInfo:Lcom/hiby/music/smartlink/source/MediaInfo;

    .line 166
    .line 167
    invoke-virtual {p1, v2}, Lcom/hiby/music/smartlink/source/MediaInfo;->setCover([B)V

    .line 168
    .line 169
    .line 170
    sget-object p4, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_cover:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 171
    .line 172
    goto/16 :goto_0

    .line 173
    .line 174
    :pswitch_7
    if-eqz p3, :cond_7

    .line 175
    .line 176
    array-length p1, p3

    .line 177
    if-lt p1, v1, :cond_7

    .line 178
    .line 179
    aget-object p1, p3, v0

    .line 180
    .line 181
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getInt()I

    .line 182
    .line 183
    .line 184
    move-result p1

    .line 185
    int-to-long p1, p1

    .line 186
    goto :goto_3

    .line 187
    :cond_7
    const-wide/16 p1, -0x1

    .line 188
    .line 189
    :goto_3
    iget-object p3, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaInfo:Lcom/hiby/music/smartlink/source/MediaInfo;

    .line 190
    .line 191
    invoke-virtual {p3, p1, p2}, Lcom/hiby/music/smartlink/source/MediaInfo;->setProgress(J)V

    .line 192
    .line 193
    .line 194
    sget-object p4, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_seekbar:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 195
    .line 196
    goto/16 :goto_0

    .line 197
    .line 198
    :pswitch_8
    if-eqz p3, :cond_8

    .line 199
    .line 200
    array-length p1, p3

    .line 201
    if-lt p1, v1, :cond_8

    .line 202
    .line 203
    aget-object p1, p3, v0

    .line 204
    .line 205
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getInt()I

    .line 206
    .line 207
    .line 208
    move-result p1

    .line 209
    goto :goto_4

    .line 210
    :cond_8
    const/4 p1, -0x1

    .line 211
    :goto_4
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaInfo:Lcom/hiby/music/smartlink/source/MediaInfo;

    .line 212
    .line 213
    invoke-virtual {p2, p1}, Lcom/hiby/music/smartlink/source/MediaInfo;->setPlayMode(I)V

    .line 214
    .line 215
    .line 216
    sget-object p4, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_mode:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 217
    .line 218
    goto/16 :goto_0

    .line 219
    .line 220
    :pswitch_9
    if-eqz p3, :cond_9

    .line 221
    .line 222
    array-length p1, p3

    .line 223
    if-lt p1, v1, :cond_9

    .line 224
    .line 225
    aget-object p1, p3, v0

    .line 226
    .line 227
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getInt()I

    .line 228
    .line 229
    .line 230
    move-result p1

    .line 231
    goto :goto_5

    .line 232
    :cond_9
    const/4 p1, -0x1

    .line 233
    :goto_5
    new-instance p2, Ljava/lang/StringBuilder;

    .line 234
    .line 235
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 236
    .line 237
    .line 238
    const-string p3, "HL_ACTION_GET_PLAY_STATE setPlayState = "

    .line 239
    .line 240
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 241
    .line 242
    .line 243
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 244
    .line 245
    .line 246
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object p2

    .line 250
    const-string p3, "MMMM"

    .line 251
    .line 252
    invoke-static {p3, p2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 253
    .line 254
    .line 255
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaInfo:Lcom/hiby/music/smartlink/source/MediaInfo;

    .line 256
    .line 257
    invoke-virtual {p2, p1}, Lcom/hiby/music/smartlink/source/MediaInfo;->setPlayState(I)V

    .line 258
    .line 259
    .line 260
    sget-object p4, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_play:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 261
    .line 262
    goto/16 :goto_0

    .line 263
    .line 264
    :goto_6
    if-eqz v0, :cond_a

    .line 265
    .line 266
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 267
    .line 268
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mDeviceInfo:Lcom/hiby/music/smartlink/source/DeviceInfo;

    .line 269
    .line 270
    invoke-virtual {p1, p2, p4}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->notifyDeviceInfoDataChanged(Lcom/hiby/music/smartlink/source/DeviceInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V

    .line 271
    .line 272
    .line 273
    goto :goto_7

    .line 274
    :cond_a
    if-eqz v1, :cond_b

    .line 275
    .line 276
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 277
    .line 278
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaListInfo:Lcom/hiby/music/smartlink/source/MediaListInfo;

    .line 279
    .line 280
    invoke-virtual {p1, p2, p4}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->notifyMediaListInfoChanged(Lcom/hiby/music/smartlink/source/MediaListInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V

    .line 281
    .line 282
    .line 283
    goto :goto_7

    .line 284
    :cond_b
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 285
    .line 286
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaInfo:Lcom/hiby/music/smartlink/source/MediaInfo;

    .line 287
    .line 288
    invoke-virtual {p1, p2, p4}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->notifyMediaInfoDataChanged(Lcom/hiby/music/smartlink/source/MediaInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V

    .line 289
    .line 290
    .line 291
    :goto_7
    return v4

    .line 292
    nop

    .line 293
    :pswitch_data_0
    .packed-switch 0x1101
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private dealServiceMediaListInfo(II[Lcom/hiby/music/smartlink/hl/HLBasicValue;[Lcom/hiby/music/smartlink/hl/HLBasicValue;)I
    .locals 10

    .line 1
    sget-object v0, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_none:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 2
    .line 3
    const-string v1, "@[05]sDefaultsAlbumsName"

    .line 4
    .line 5
    const-string v2, "@[05]"

    .line 6
    .line 7
    const-string v3, "4#1@[04]"

    .line 8
    .line 9
    const-string v4, "4#1@[03]"

    .line 10
    .line 11
    const/4 v5, 0x3

    .line 12
    const/4 v6, 0x2

    .line 13
    const/4 v7, 0x1

    .line 14
    const-string v8, ""

    .line 15
    .line 16
    const/4 v9, 0x0

    .line 17
    packed-switch p2, :pswitch_data_0

    .line 18
    .line 19
    .line 20
    goto/16 :goto_2

    .line 21
    .line 22
    :pswitch_0
    new-instance p2, Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 25
    .line 26
    .line 27
    if-ltz p1, :cond_0

    .line 28
    .line 29
    if-eqz p4, :cond_0

    .line 30
    .line 31
    array-length p1, p4

    .line 32
    if-lt p1, v6, :cond_0

    .line 33
    .line 34
    if-eqz p3, :cond_0

    .line 35
    .line 36
    array-length p1, p3

    .line 37
    if-lt p1, v6, :cond_0

    .line 38
    .line 39
    aget-object p1, p4, v9

    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v8

    .line 45
    aget-object p1, p4, v7

    .line 46
    .line 47
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    aget-object p3, p3, v7

    .line 52
    .line 53
    invoke-virtual {p3}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getTrackInfo()[Lcom/hiby/music/smartlink/source/BriefTrackInfo;

    .line 54
    .line 55
    .line 56
    move-result-object p3

    .line 57
    if-eqz p3, :cond_1

    .line 58
    .line 59
    array-length p4, p3

    .line 60
    if-lez p4, :cond_1

    .line 61
    .line 62
    invoke-static {p3}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 63
    .line 64
    .line 65
    move-result-object p3

    .line 66
    invoke-interface {p2, p3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_0
    move-object p1, v8

    .line 71
    :cond_1
    :goto_0
    iget-object p3, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaListInfo:Lcom/hiby/music/smartlink/source/MediaListInfo;

    .line 72
    .line 73
    invoke-virtual {p3, v8}, Lcom/hiby/music/smartlink/source/MediaListInfo;->setPlaylistName(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    iget-object p3, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaListInfo:Lcom/hiby/music/smartlink/source/MediaListInfo;

    .line 77
    .line 78
    invoke-virtual {p3, p1}, Lcom/hiby/music/smartlink/source/MediaListInfo;->setSelectUuid(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaListInfo:Lcom/hiby/music/smartlink/source/MediaListInfo;

    .line 82
    .line 83
    invoke-virtual {p1, p2}, Lcom/hiby/music/smartlink/source/MediaListInfo;->setTrackList(Ljava/util/List;)V

    .line 84
    .line 85
    .line 86
    sget-object v0, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_audiotrackInfo:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 87
    .line 88
    goto/16 :goto_2

    .line 89
    .line 90
    :pswitch_1
    new-instance p2, Ljava/util/ArrayList;

    .line 91
    .line 92
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 93
    .line 94
    .line 95
    if-ltz p1, :cond_2

    .line 96
    .line 97
    if-eqz p4, :cond_2

    .line 98
    .line 99
    array-length p1, p4

    .line 100
    if-lt p1, v6, :cond_2

    .line 101
    .line 102
    if-eqz p3, :cond_2

    .line 103
    .line 104
    array-length p1, p3

    .line 105
    if-lt p1, v6, :cond_2

    .line 106
    .line 107
    aget-object p1, p4, v9

    .line 108
    .line 109
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v8

    .line 113
    aget-object p1, p4, v7

    .line 114
    .line 115
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getString()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    aget-object p3, p3, v7

    .line 120
    .line 121
    invoke-virtual {p3}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getMetaInfo()[Lcom/hiby/music/smartlink/source/BriefMetaInfo;

    .line 122
    .line 123
    .line 124
    move-result-object p3

    .line 125
    if-eqz p3, :cond_3

    .line 126
    .line 127
    array-length p4, p3

    .line 128
    if-lez p4, :cond_3

    .line 129
    .line 130
    invoke-static {p3}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 131
    .line 132
    .line 133
    move-result-object p3

    .line 134
    invoke-interface {p2, p3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 135
    .line 136
    .line 137
    goto :goto_1

    .line 138
    :cond_2
    move-object p1, v8

    .line 139
    :cond_3
    :goto_1
    iget-object p3, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaListInfo:Lcom/hiby/music/smartlink/source/MediaListInfo;

    .line 140
    .line 141
    invoke-virtual {p3, v8}, Lcom/hiby/music/smartlink/source/MediaListInfo;->setPlaylistName(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    iget-object p3, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaListInfo:Lcom/hiby/music/smartlink/source/MediaListInfo;

    .line 145
    .line 146
    invoke-virtual {p3, p1}, Lcom/hiby/music/smartlink/source/MediaListInfo;->setSelectUuid(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaListInfo:Lcom/hiby/music/smartlink/source/MediaListInfo;

    .line 150
    .line 151
    invoke-virtual {p1, p2}, Lcom/hiby/music/smartlink/source/MediaListInfo;->setMetaList(Ljava/util/List;)V

    .line 152
    .line 153
    .line 154
    sget-object v0, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_audiometaInfo:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 155
    .line 156
    goto/16 :goto_2

    .line 157
    .line 158
    :pswitch_2
    new-instance p2, Ljava/util/ArrayList;

    .line 159
    .line 160
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 161
    .line 162
    .line 163
    if-ltz p1, :cond_4

    .line 164
    .line 165
    if-eqz p4, :cond_4

    .line 166
    .line 167
    array-length p1, p4

    .line 168
    if-lt p1, v5, :cond_4

    .line 169
    .line 170
    if-eqz p3, :cond_4

    .line 171
    .line 172
    array-length p1, p3

    .line 173
    if-lt p1, v6, :cond_4

    .line 174
    .line 175
    aget-object p1, p4, v9

    .line 176
    .line 177
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getString()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v8

    .line 181
    aget-object p1, p3, v7

    .line 182
    .line 183
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getListInfo()[Lcom/hiby/music/smartlink/source/BriefListInfo;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    if-eqz p1, :cond_4

    .line 188
    .line 189
    array-length p3, p1

    .line 190
    if-lez p3, :cond_4

    .line 191
    .line 192
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    invoke-interface {p2, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 197
    .line 198
    .line 199
    :cond_4
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaListInfo:Lcom/hiby/music/smartlink/source/MediaListInfo;

    .line 200
    .line 201
    invoke-virtual {p1, v8}, Lcom/hiby/music/smartlink/source/MediaListInfo;->setPlaylistName(Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaListInfo:Lcom/hiby/music/smartlink/source/MediaListInfo;

    .line 205
    .line 206
    invoke-virtual {p1, p2}, Lcom/hiby/music/smartlink/source/MediaListInfo;->setPlayList(Ljava/util/List;)V

    .line 207
    .line 208
    .line 209
    sget-object v0, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_playlistlists:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 210
    .line 211
    goto/16 :goto_2

    .line 212
    .line 213
    :pswitch_3
    new-instance p2, Ljava/util/ArrayList;

    .line 214
    .line 215
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 216
    .line 217
    .line 218
    if-ltz p1, :cond_5

    .line 219
    .line 220
    if-eqz p4, :cond_5

    .line 221
    .line 222
    array-length p1, p4

    .line 223
    if-lt p1, v5, :cond_5

    .line 224
    .line 225
    if-eqz p3, :cond_5

    .line 226
    .line 227
    array-length p1, p3

    .line 228
    if-lt p1, v6, :cond_5

    .line 229
    .line 230
    aget-object p1, p4, v9

    .line 231
    .line 232
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getString()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v8

    .line 236
    aget-object p1, p3, v7

    .line 237
    .line 238
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getSongInfo()[Lcom/hiby/music/smartlink/source/BriefSongInfo;

    .line 239
    .line 240
    .line 241
    move-result-object p1

    .line 242
    if-eqz p1, :cond_5

    .line 243
    .line 244
    array-length p3, p1

    .line 245
    if-lez p3, :cond_5

    .line 246
    .line 247
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 248
    .line 249
    .line 250
    move-result-object p1

    .line 251
    invoke-interface {p2, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 252
    .line 253
    .line 254
    :cond_5
    new-instance p1, Ljava/lang/StringBuilder;

    .line 255
    .line 256
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 257
    .line 258
    .line 259
    const-string p3, "2#1@[05]"

    .line 260
    .line 261
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 262
    .line 263
    .line 264
    invoke-direct {p0}, Lcom/hiby/music/smartlink/client/HlClientManager;->getUnkownStr()Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object p3

    .line 268
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 269
    .line 270
    .line 271
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object p1

    .line 275
    invoke-virtual {p1, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 276
    .line 277
    .line 278
    move-result p1

    .line 279
    if-eqz p1, :cond_6

    .line 280
    .line 281
    const-string v8, "2#1@[05]sDefaultsAlbumsName"

    .line 282
    .line 283
    :cond_6
    invoke-virtual {v8, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 284
    .line 285
    .line 286
    move-result p1

    .line 287
    if-nez p1, :cond_7

    .line 288
    .line 289
    invoke-virtual {v8, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 290
    .line 291
    .line 292
    move-result p1

    .line 293
    if-eqz p1, :cond_8

    .line 294
    .line 295
    :cond_7
    invoke-direct {p0}, Lcom/hiby/music/smartlink/client/HlClientManager;->getUnkownStr()Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object p1

    .line 299
    invoke-virtual {v8, p1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 300
    .line 301
    .line 302
    move-result p1

    .line 303
    if-eqz p1, :cond_8

    .line 304
    .line 305
    new-instance p1, Ljava/lang/StringBuilder;

    .line 306
    .line 307
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 308
    .line 309
    .line 310
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 311
    .line 312
    .line 313
    invoke-direct {p0}, Lcom/hiby/music/smartlink/client/HlClientManager;->getUnkownStr()Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object p3

    .line 317
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 318
    .line 319
    .line 320
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    move-result-object p1

    .line 324
    invoke-virtual {v8, p1, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object v8

    .line 328
    :cond_8
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaListInfo:Lcom/hiby/music/smartlink/source/MediaListInfo;

    .line 329
    .line 330
    invoke-virtual {p1, v8}, Lcom/hiby/music/smartlink/source/MediaListInfo;->setPlaylistName(Ljava/lang/String;)V

    .line 331
    .line 332
    .line 333
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaListInfo:Lcom/hiby/music/smartlink/source/MediaListInfo;

    .line 334
    .line 335
    invoke-virtual {p1, p2}, Lcom/hiby/music/smartlink/source/MediaListInfo;->setSongList(Ljava/util/List;)V

    .line 336
    .line 337
    .line 338
    sget-object v0, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_playlistitems:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 339
    .line 340
    goto :goto_2

    .line 341
    :pswitch_4
    if-ltz p1, :cond_9

    .line 342
    .line 343
    if-eqz p4, :cond_9

    .line 344
    .line 345
    array-length p1, p4

    .line 346
    if-lt p1, v7, :cond_9

    .line 347
    .line 348
    if-eqz p3, :cond_9

    .line 349
    .line 350
    array-length p1, p3

    .line 351
    if-lt p1, v7, :cond_9

    .line 352
    .line 353
    aget-object p1, p4, v9

    .line 354
    .line 355
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getString()Ljava/lang/String;

    .line 356
    .line 357
    .line 358
    move-result-object v8

    .line 359
    aget-object p1, p3, v9

    .line 360
    .line 361
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getInt()I

    .line 362
    .line 363
    .line 364
    move-result v9

    .line 365
    :cond_9
    invoke-virtual {v8, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 366
    .line 367
    .line 368
    move-result p1

    .line 369
    if-nez p1, :cond_a

    .line 370
    .line 371
    invoke-virtual {v8, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 372
    .line 373
    .line 374
    move-result p1

    .line 375
    if-eqz p1, :cond_b

    .line 376
    .line 377
    :cond_a
    invoke-direct {p0}, Lcom/hiby/music/smartlink/client/HlClientManager;->getUnkownStr()Ljava/lang/String;

    .line 378
    .line 379
    .line 380
    move-result-object p1

    .line 381
    invoke-virtual {v8, p1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 382
    .line 383
    .line 384
    move-result p1

    .line 385
    if-eqz p1, :cond_b

    .line 386
    .line 387
    new-instance p1, Ljava/lang/StringBuilder;

    .line 388
    .line 389
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 390
    .line 391
    .line 392
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 393
    .line 394
    .line 395
    invoke-direct {p0}, Lcom/hiby/music/smartlink/client/HlClientManager;->getUnkownStr()Ljava/lang/String;

    .line 396
    .line 397
    .line 398
    move-result-object p2

    .line 399
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 400
    .line 401
    .line 402
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 403
    .line 404
    .line 405
    move-result-object p1

    .line 406
    invoke-virtual {v8, p1, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 407
    .line 408
    .line 409
    move-result-object v8

    .line 410
    :cond_b
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaListInfo:Lcom/hiby/music/smartlink/source/MediaListInfo;

    .line 411
    .line 412
    invoke-virtual {p1, v8}, Lcom/hiby/music/smartlink/source/MediaListInfo;->setPlaylistName(Ljava/lang/String;)V

    .line 413
    .line 414
    .line 415
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaListInfo:Lcom/hiby/music/smartlink/source/MediaListInfo;

    .line 416
    .line 417
    invoke-virtual {p1, v9}, Lcom/hiby/music/smartlink/source/MediaListInfo;->setPlaylistSize(I)V

    .line 418
    .line 419
    .line 420
    sget-object v0, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_playlistsize:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 421
    .line 422
    :goto_2
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 423
    .line 424
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mMediaListInfo:Lcom/hiby/music/smartlink/source/MediaListInfo;

    .line 425
    .line 426
    invoke-virtual {p1, p2, v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->notifyMediaListInfoChanged(Lcom/hiby/music/smartlink/source/MediaListInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V

    .line 427
    .line 428
    .line 429
    const/4 p1, -0x1

    .line 430
    return p1

    .line 431
    :pswitch_data_0
    .packed-switch 0x1301
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private dealServiceScanControl(II[Lcom/hiby/music/smartlink/hl/HLBasicValue;[Lcom/hiby/music/smartlink/hl/HLBasicValue;)I
    .locals 6

    .line 1
    sget-object v0, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_none:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x1

    .line 5
    const-string v3, ""

    .line 6
    .line 7
    const/4 v4, 0x0

    .line 8
    packed-switch p2, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    goto/16 :goto_2

    .line 12
    .line 13
    :pswitch_0
    sget-object v0, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_scanState:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 14
    .line 15
    if-ltz p1, :cond_0

    .line 16
    .line 17
    if-eqz p3, :cond_0

    .line 18
    .line 19
    array-length p1, p3

    .line 20
    const/4 p2, 0x3

    .line 21
    if-lt p1, p2, :cond_0

    .line 22
    .line 23
    aget-object p1, p3, v4

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getInt()I

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    aget-object p1, p3, v2

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getLong()J

    .line 32
    .line 33
    .line 34
    move-result-wide p1

    .line 35
    long-to-int p2, p1

    .line 36
    aget-object p1, p3, v1

    .line 37
    .line 38
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    const/4 p2, 0x0

    .line 44
    :goto_0
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mScanInfo:Lcom/hiby/music/smartlink/source/ScanInfo;

    .line 45
    .line 46
    invoke-virtual {p1, v4, p2, v3}, Lcom/hiby/music/smartlink/source/ScanInfo;->setScanState(IILjava/lang/String;)V

    .line 47
    .line 48
    .line 49
    goto/16 :goto_2

    .line 50
    .line 51
    :pswitch_1
    sget-object v0, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_stopScan:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 52
    .line 53
    if-ltz p1, :cond_1

    .line 54
    .line 55
    if-eqz p4, :cond_1

    .line 56
    .line 57
    array-length p1, p4

    .line 58
    if-lt p1, v2, :cond_1

    .line 59
    .line 60
    if-eqz p3, :cond_1

    .line 61
    .line 62
    array-length p1, p3

    .line 63
    if-lt p1, v2, :cond_1

    .line 64
    .line 65
    aget-object p1, p3, v4

    .line 66
    .line 67
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getInt()I

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    :cond_1
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mScanInfo:Lcom/hiby/music/smartlink/source/ScanInfo;

    .line 72
    .line 73
    invoke-virtual {p1, v4}, Lcom/hiby/music/smartlink/source/ScanInfo;->setStopResult(I)V

    .line 74
    .line 75
    .line 76
    goto :goto_2

    .line 77
    :pswitch_2
    sget-object v0, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_startScan:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 78
    .line 79
    if-ltz p1, :cond_2

    .line 80
    .line 81
    if-eqz p4, :cond_2

    .line 82
    .line 83
    array-length p1, p4

    .line 84
    if-lt p1, v2, :cond_2

    .line 85
    .line 86
    if-eqz p3, :cond_2

    .line 87
    .line 88
    array-length p1, p3

    .line 89
    if-lt p1, v2, :cond_2

    .line 90
    .line 91
    aget-object p1, p4, v4

    .line 92
    .line 93
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    aget-object p1, p3, v4

    .line 97
    .line 98
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getInt()I

    .line 99
    .line 100
    .line 101
    move-result v4

    .line 102
    :cond_2
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mScanInfo:Lcom/hiby/music/smartlink/source/ScanInfo;

    .line 103
    .line 104
    invoke-virtual {p1, v4}, Lcom/hiby/music/smartlink/source/ScanInfo;->setStartResult(I)V

    .line 105
    .line 106
    .line 107
    goto :goto_2

    .line 108
    :pswitch_3
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mScanInfo:Lcom/hiby/music/smartlink/source/ScanInfo;

    .line 109
    .line 110
    invoke-virtual {p2}, Lcom/hiby/music/smartlink/source/ScanInfo;->reset()V

    .line 111
    .line 112
    .line 113
    sget-object v0, Lcom/hiby/music/smartlink/client/SmartLinkUI;->ui_checkScan:Lcom/hiby/music/smartlink/client/SmartLinkUI;

    .line 114
    .line 115
    if-ltz p1, :cond_3

    .line 116
    .line 117
    if-eqz p4, :cond_3

    .line 118
    .line 119
    array-length p1, p4

    .line 120
    if-lt p1, v2, :cond_3

    .line 121
    .line 122
    if-eqz p3, :cond_3

    .line 123
    .line 124
    array-length p1, p3

    .line 125
    if-lt p1, v1, :cond_3

    .line 126
    .line 127
    aget-object p1, p4, v4

    .line 128
    .line 129
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getInt()I

    .line 130
    .line 131
    .line 132
    move-result p1

    .line 133
    aget-object p2, p3, v4

    .line 134
    .line 135
    invoke-virtual {p2}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getInt()I

    .line 136
    .line 137
    .line 138
    move-result v4

    .line 139
    aget-object p2, p3, v2

    .line 140
    .line 141
    invoke-virtual {p2}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getString()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    move v5, v4

    .line 146
    move v4, p1

    .line 147
    move p1, v5

    .line 148
    goto :goto_1

    .line 149
    :cond_3
    const/4 p1, 0x0

    .line 150
    :goto_1
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mScanInfo:Lcom/hiby/music/smartlink/source/ScanInfo;

    .line 151
    .line 152
    invoke-virtual {p2, v4}, Lcom/hiby/music/smartlink/source/ScanInfo;->setIsScanAll(I)V

    .line 153
    .line 154
    .line 155
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mScanInfo:Lcom/hiby/music/smartlink/source/ScanInfo;

    .line 156
    .line 157
    invoke-virtual {p2, p1}, Lcom/hiby/music/smartlink/source/ScanInfo;->setIsReady(I)V

    .line 158
    .line 159
    .line 160
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mScanInfo:Lcom/hiby/music/smartlink/source/ScanInfo;

    .line 161
    .line 162
    invoke-virtual {p1, v3}, Lcom/hiby/music/smartlink/source/ScanInfo;->setDirectory(Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    :goto_2
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 166
    .line 167
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mScanInfo:Lcom/hiby/music/smartlink/source/ScanInfo;

    .line 168
    .line 169
    invoke-virtual {p1, p2, v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->notifyScanInfoChanged(Lcom/hiby/music/smartlink/source/ScanInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V

    .line 170
    .line 171
    .line 172
    const/4 p1, -0x1

    .line 173
    return p1

    .line 174
    nop

    .line 175
    :pswitch_data_0
    .packed-switch 0x1501
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private dealServiceSdp(II[Lcom/hiby/music/smartlink/hl/HLBasicValue;[Lcom/hiby/music/smartlink/hl/HLBasicValue;)I
    .locals 5

    .line 1
    const/4 p1, 0x4

    .line 2
    const/4 p4, -0x1

    .line 3
    if-eq p2, p1, :cond_8

    .line 4
    .line 5
    const/4 p1, 0x5

    .line 6
    const/4 v0, 0x0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-eq p2, p1, :cond_4

    .line 9
    .line 10
    const/4 p1, 0x6

    .line 11
    if-eq p2, p1, :cond_0

    .line 12
    .line 13
    goto/16 :goto_5

    .line 14
    .line 15
    :cond_0
    if-eqz p3, :cond_3

    .line 16
    .line 17
    array-length p1, p3

    .line 18
    const/4 p2, 0x2

    .line 19
    if-lt p1, p2, :cond_3

    .line 20
    .line 21
    aget-object p1, p3, v1

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getActionInfo()[Lcom/hiby/music/smartlink/hl/HlAction;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    aget-object p2, p3, p2

    .line 28
    .line 29
    invoke-virtual {p2}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getInt()I

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    array-length p3, p1

    .line 36
    const/4 v2, 0x0

    .line 37
    :goto_0
    if-ge v2, p3, :cond_1

    .line 38
    .line 39
    aget-object v3, p1, v2

    .line 40
    .line 41
    iput p2, v3, Lcom/hiby/music/smartlink/hl/HlAction;->mParentId:I

    .line 42
    .line 43
    add-int/lit8 v2, v2, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    iget-object p3, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mServices:[Lcom/hiby/music/smartlink/hl/HlService;

    .line 47
    .line 48
    if-eqz p3, :cond_3

    .line 49
    .line 50
    array-length v2, p3

    .line 51
    :goto_1
    if-ge v0, v2, :cond_3

    .line 52
    .line 53
    aget-object v3, p3, v0

    .line 54
    .line 55
    iget v4, v3, Lcom/hiby/music/smartlink/hl/HlService;->mId:I

    .line 56
    .line 57
    if-ne v4, p2, :cond_2

    .line 58
    .line 59
    iput-object p1, v3, Lcom/hiby/music/smartlink/hl/HlService;->mActions:[Lcom/hiby/music/smartlink/hl/HlAction;

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_3
    :goto_2
    invoke-direct {p0}, Lcom/hiby/music/smartlink/client/HlClientManager;->checkGetServiceEnd()Z

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    if-eqz p1, :cond_9

    .line 70
    .line 71
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 72
    .line 73
    invoke-virtual {p1, v1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->notifyGetDescription(Z)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/client/HlClientManager;->initAllBaseData()V

    .line 77
    .line 78
    .line 79
    goto :goto_5

    .line 80
    :cond_4
    if-eqz p3, :cond_6

    .line 81
    .line 82
    array-length p1, p3

    .line 83
    if-lt p1, v1, :cond_6

    .line 84
    .line 85
    aget-object p1, p3, v1

    .line 86
    .line 87
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->getServiceInfo()[Lcom/hiby/music/smartlink/hl/HlService;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mServices:[Lcom/hiby/music/smartlink/hl/HlService;

    .line 92
    .line 93
    if-eqz p1, :cond_6

    .line 94
    .line 95
    array-length p2, p1

    .line 96
    const/4 p3, 0x0

    .line 97
    :goto_3
    if-ge p3, p2, :cond_5

    .line 98
    .line 99
    aget-object v1, p1, p3

    .line 100
    .line 101
    iget v1, v1, Lcom/hiby/music/smartlink/hl/HlService;->mId:I

    .line 102
    .line 103
    invoke-direct {p0, v1}, Lcom/hiby/music/smartlink/client/HlClientManager;->initActions(I)V

    .line 104
    .line 105
    .line 106
    add-int/lit8 p3, p3, 0x1

    .line 107
    .line 108
    goto :goto_3

    .line 109
    :cond_5
    const/4 p1, 0x0

    .line 110
    goto :goto_4

    .line 111
    :cond_6
    const/4 p1, -0x1

    .line 112
    :goto_4
    if-ne p1, p4, :cond_7

    .line 113
    .line 114
    iget-object p2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 115
    .line 116
    invoke-virtual {p2, v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->notifyGetDescription(Z)V

    .line 117
    .line 118
    .line 119
    :cond_7
    move p4, p1

    .line 120
    goto :goto_5

    .line 121
    :cond_8
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 122
    .line 123
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->closeWhileServerDisconnect()V

    .line 124
    .line 125
    .line 126
    :cond_9
    :goto_5
    return p4
.end method

.method private getUnkownStr()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "\u672a\u77e5"

    .line 2
    .line 3
    return-object v0
.end method

.method private initActions(I)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/hiby/music/smartlink/hl/HlAction;->createActionDiscoveryActions(I)Lcom/hiby/music/smartlink/hl/HlAction;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lcom/hiby/music/smartlink/client/HlClientManager;->doAction(Lcom/hiby/music/smartlink/hl/HlAction;)I

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private initHeartbeat()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;->getInstance()Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;->init(Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;->getInstance()Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v1, Lcom/hiby/music/smartlink/client/HlClientManager$2;

    .line 15
    .line 16
    invoke-direct {v1, p0}, Lcom/hiby/music/smartlink/client/HlClientManager$2;-><init>(Lcom/hiby/music/smartlink/client/HlClientManager;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatService;->setHeartbeatListener(Lcom/hiby/music/smartlink/client/wifi/HeartbeatService$HeartbeatListener;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private initMtu()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mAddress:Lcom/hiby/music/smartlink/source/Address;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/source/Address;->getType()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    const/4 v2, 0x0

    .line 9
    if-eq v0, v1, :cond_2

    .line 10
    .line 11
    const/4 v1, 0x2

    .line 12
    if-eq v0, v1, :cond_1

    .line 13
    .line 14
    const/16 v1, 0x8

    .line 15
    .line 16
    const v3, 0x19000

    .line 17
    .line 18
    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    iput v3, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->throughput:I

    .line 22
    .line 23
    iput v2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->r_mtu:I

    .line 24
    .line 25
    iput v2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->w_mtu:I

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/16 v0, 0x14

    .line 29
    .line 30
    iput v0, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->r_mtu:I

    .line 31
    .line 32
    iput v0, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->w_mtu:I

    .line 33
    .line 34
    iput v3, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->throughput:I

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/high16 v0, 0xa00000

    .line 38
    .line 39
    iput v0, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->throughput:I

    .line 40
    .line 41
    iput v2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->r_mtu:I

    .line 42
    .line 43
    iput v2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->w_mtu:I

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    const/high16 v0, 0x100000

    .line 47
    .line 48
    iput v0, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->throughput:I

    .line 49
    .line 50
    iput v2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->r_mtu:I

    .line 51
    .line 52
    iput v2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->w_mtu:I

    .line 53
    .line 54
    :goto_0
    return-void
.end method

.method private initServices()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/hl/HlAction;->createActionDiscoveryServices()Lcom/hiby/music/smartlink/hl/HlAction;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, Lcom/hiby/music/smartlink/client/HlClientManager;->doAction(Lcom/hiby/music/smartlink/hl/HlAction;)I

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private notifyCallback(I[Lcom/hiby/music/smartlink/hl/HLBasicValue;[Lcom/hiby/music/smartlink/hl/HLBasicValue;Lcom/hiby/music/smartlink/hl/ExtraArgs;)I
    .locals 2

    .line 1
    invoke-virtual {p4}, Lcom/hiby/music/smartlink/hl/ExtraArgs;->getServiceActionId()I

    .line 2
    .line 3
    .line 4
    move-result p4

    .line 5
    shr-int/lit8 v0, p4, 0x10

    .line 6
    .line 7
    const v1, 0xffff

    .line 8
    .line 9
    .line 10
    and-int/2addr v0, v1

    .line 11
    and-int/2addr p4, v1

    .line 12
    const v1, 0xc503

    .line 13
    .line 14
    .line 15
    if-eq v0, v1, :cond_0

    .line 16
    .line 17
    const/4 p1, -0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-direct {p0, p1, p4, p2, p3}, Lcom/hiby/music/smartlink/client/HlClientManager;->dealServiceMediaControlNotifyCallback(II[Lcom/hiby/music/smartlink/hl/HLBasicValue;[Lcom/hiby/music/smartlink/hl/HLBasicValue;)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    :goto_0
    return p1
.end method

.method private registerConnectCallBack()I
    .locals 3

    .line 1
    iget v0, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mHandle:I

    .line 2
    .line 3
    new-instance v1, Lcom/hiby/music/smartlink/hl/ExtraArgs;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, v0, v2}, Lcom/hiby/music/smartlink/hl/ExtraArgs;-><init>(II)V

    .line 7
    .line 8
    .line 9
    invoke-static {v0, v1}, Lcom/hiby/music/smartlink/hl/SmartHL;->registerConnectionCallback(ILcom/hiby/music/smartlink/hl/ExtraArgs;)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method private registerDevice(I)I
    .locals 7

    .line 1
    invoke-direct {p0}, Lcom/hiby/music/smartlink/client/HlClientManager;->registerEventBus()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mAddress:Lcom/hiby/music/smartlink/source/Address;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/source/Address;->uuid()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    iget-object v2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mEventListener:Lcom/hiby/music/smartlink/hl/SmartHL$SmartHLEventListener;

    .line 11
    .line 12
    iget v3, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->r_mtu:I

    .line 13
    .line 14
    iget v4, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->w_mtu:I

    .line 15
    .line 16
    iget v5, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->throughput:I

    .line 17
    .line 18
    move v6, p1

    .line 19
    invoke-static/range {v1 .. v6}, Lcom/hiby/music/smartlink/hl/SmartHL;->registerDevice(Ljava/lang/String;Lcom/hiby/music/smartlink/hl/SmartHL$SmartHLEventListener;IIII)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    return p1
.end method

.method private registerEventBus()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->register(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method private registerNotify(Lcom/hiby/music/smartlink/hl/HlAction;)I
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget v0, p1, Lcom/hiby/music/smartlink/hl/HlAction;->mParentId:I

    .line 4
    .line 5
    shl-int/lit8 v0, v0, 0x10

    .line 6
    .line 7
    const/high16 v1, -0x10000

    .line 8
    .line 9
    and-int/2addr v0, v1

    .line 10
    iget p1, p1, Lcom/hiby/music/smartlink/hl/HlAction;->mId:I

    .line 11
    .line 12
    or-int/2addr p1, v0

    .line 13
    iget v0, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mHandle:I

    .line 14
    .line 15
    new-instance v1, Lcom/hiby/music/smartlink/hl/ExtraArgs;

    .line 16
    .line 17
    invoke-direct {v1, v0, p1}, Lcom/hiby/music/smartlink/hl/ExtraArgs;-><init>(II)V

    .line 18
    .line 19
    .line 20
    invoke-static {v0, p1, v1}, Lcom/hiby/music/smartlink/hl/SmartHL;->registerNotify(IILcom/hiby/music/smartlink/hl/ExtraArgs;)I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    return p1

    .line 25
    :cond_0
    const/4 p1, 0x0

    .line 26
    return p1
.end method

.method private setConnectionHandle(I)V
    .locals 2

    .line 1
    iput p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mHandle:I

    .line 2
    .line 3
    invoke-static {}, Lcom/hiby/music/smartlink/hl/SmartHL;->getInstance()Lcom/hiby/music/smartlink/hl/SmartHL;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget v0, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mHandle:I

    .line 8
    .line 9
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mAddress:Lcom/hiby/music/smartlink/source/Address;

    .line 10
    .line 11
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/source/Address;->uuid()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {p1, v0, v1}, Lcom/hiby/music/smartlink/hl/SmartHL;->setConnectionHandle(ILjava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method private unregisterEventBus()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->unregister(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method


# virtual methods
.method public close(I)I
    .locals 0

    const/4 p1, -0x1

    return p1
.end method

.method public closeConnection()I
    .locals 4

    .line 1
    sget-object v0, Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;->Disconnecting:Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mConnectState:Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;

    .line 4
    .line 5
    new-instance v0, Ljava/util/Timer;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/Timer;-><init>()V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lcom/hiby/music/smartlink/client/HlClientManager$1;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/hiby/music/smartlink/client/HlClientManager$1;-><init>(Lcom/hiby/music/smartlink/client/HlClientManager;)V

    .line 13
    .line 14
    .line 15
    const-wide/16 v2, 0x7d0

    .line 16
    .line 17
    invoke-virtual {v0, v1, v2, v3}, Ljava/util/Timer;->schedule(Ljava/util/TimerTask;J)V

    .line 18
    .line 19
    .line 20
    iget v0, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mHandle:I

    .line 21
    .line 22
    invoke-static {v0}, Lcom/hiby/music/smartlink/hl/SmartHL;->closeConnection(I)I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    sget-object v1, Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;->Disconnected:Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;

    .line 27
    .line 28
    iput-object v1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mConnectState:Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;

    .line 29
    .line 30
    invoke-static {}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;->getInstance()Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/client/wifi/HeartbeatClient;->closeHeartbeatConnection()V

    .line 35
    .line 36
    .line 37
    return v0
.end method

.method public doAction(Lcom/hiby/music/smartlink/hl/HlAction;)I
    .locals 5

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget v0, p1, Lcom/hiby/music/smartlink/hl/HlAction;->mParentId:I

    .line 4
    .line 5
    shl-int/lit8 v0, v0, 0x10

    .line 6
    .line 7
    const/high16 v1, -0x10000

    .line 8
    .line 9
    and-int/2addr v0, v1

    .line 10
    iget v1, p1, Lcom/hiby/music/smartlink/hl/HlAction;->mId:I

    .line 11
    .line 12
    or-int/2addr v0, v1

    .line 13
    iget v1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mHandle:I

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    iget p1, p1, Lcom/hiby/music/smartlink/hl/HlAction;->mPriority:I

    .line 20
    .line 21
    new-instance v3, Lcom/hiby/music/smartlink/hl/ExtraArgs;

    .line 22
    .line 23
    iget v4, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mHandle:I

    .line 24
    .line 25
    invoke-direct {v3, v4, v0}, Lcom/hiby/music/smartlink/hl/ExtraArgs;-><init>(II)V

    .line 26
    .line 27
    .line 28
    invoke-static {v1, v0, v2, p1, v3}, Lcom/hiby/music/smartlink/hl/SmartHL;->callAction(II[Lcom/hiby/music/smartlink/hl/HLBasicValue;ILcom/hiby/music/smartlink/hl/ExtraArgs;)I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    return p1

    .line 33
    :cond_0
    const/4 p1, 0x0

    .line 34
    return p1
.end method

.method public getAction(II)Lcom/hiby/music/smartlink/hl/HlAction;
    .locals 4

    .line 1
    invoke-virtual {p0, p1}, Lcom/hiby/music/smartlink/client/HlClientManager;->getService(I)Lcom/hiby/music/smartlink/hl/HlService;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_1

    .line 6
    .line 7
    iget-object p1, p1, Lcom/hiby/music/smartlink/hl/HlService;->mActions:[Lcom/hiby/music/smartlink/hl/HlAction;

    .line 8
    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    array-length v0, p1

    .line 12
    const/4 v1, 0x0

    .line 13
    :goto_0
    if-ge v1, v0, :cond_1

    .line 14
    .line 15
    aget-object v2, p1, v1

    .line 16
    .line 17
    iget v3, v2, Lcom/hiby/music/smartlink/hl/HlAction;->mId:I

    .line 18
    .line 19
    if-ne v3, p2, :cond_0

    .line 20
    .line 21
    return-object v2

    .line 22
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const/4 p1, 0x0

    .line 26
    return-object p1
.end method

.method public getService(I)Lcom/hiby/music/smartlink/hl/HlService;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mServices:[Lcom/hiby/music/smartlink/hl/HlService;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    array-length v1, v0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    if-ge v2, v1, :cond_1

    .line 8
    .line 9
    aget-object v3, v0, v2

    .line 10
    .line 11
    iget v4, v3, Lcom/hiby/music/smartlink/hl/HlService;->mId:I

    .line 12
    .line 13
    if-ne v4, p1, :cond_0

    .line 14
    .line 15
    return-object v3

    .line 16
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const/4 p1, 0x0

    .line 20
    return-object p1
.end method

.method public initAllBaseData()V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->isFirstTime:Z

    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    const v1, 0xc506

    .line 10
    .line 11
    .line 12
    const/16 v2, 0x1504

    .line 13
    .line 14
    invoke-virtual {p0, v1, v2}, Lcom/hiby/music/smartlink/client/HlClientManager;->getAction(II)Lcom/hiby/music/smartlink/hl/HlAction;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {p0, v1}, Lcom/hiby/music/smartlink/client/HlClientManager;->doAction(Lcom/hiby/music/smartlink/hl/HlAction;)I

    .line 19
    .line 20
    .line 21
    const/16 v2, 0x1001

    .line 22
    .line 23
    const v3, 0xc501

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, v3, v2}, Lcom/hiby/music/smartlink/client/HlClientManager;->getAction(II)Lcom/hiby/music/smartlink/hl/HlAction;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {p0, v2}, Lcom/hiby/music/smartlink/client/HlClientManager;->doAction(Lcom/hiby/music/smartlink/hl/HlAction;)I

    .line 31
    .line 32
    .line 33
    const/16 v2, 0x1008

    .line 34
    .line 35
    invoke-virtual {p0, v3, v2}, Lcom/hiby/music/smartlink/client/HlClientManager;->getAction(II)Lcom/hiby/music/smartlink/hl/HlAction;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {p0, v2}, Lcom/hiby/music/smartlink/client/HlClientManager;->doAction(Lcom/hiby/music/smartlink/hl/HlAction;)I

    .line 40
    .line 41
    .line 42
    const/16 v4, 0x1009

    .line 43
    .line 44
    invoke-virtual {p0, v3, v4}, Lcom/hiby/music/smartlink/client/HlClientManager;->getAction(II)Lcom/hiby/music/smartlink/hl/HlAction;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-virtual {p0, v3}, Lcom/hiby/music/smartlink/client/HlClientManager;->doAction(Lcom/hiby/music/smartlink/hl/HlAction;)I

    .line 49
    .line 50
    .line 51
    const/16 v4, 0x1106

    .line 52
    .line 53
    const v5, 0xc502

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0, v5, v4}, Lcom/hiby/music/smartlink/client/HlClientManager;->getAction(II)Lcom/hiby/music/smartlink/hl/HlAction;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    const/16 v4, 0x1107

    .line 64
    .line 65
    invoke-virtual {p0, v5, v4}, Lcom/hiby/music/smartlink/client/HlClientManager;->getAction(II)Lcom/hiby/music/smartlink/hl/HlAction;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    const/16 v4, 0x1108

    .line 73
    .line 74
    invoke-virtual {p0, v5, v4}, Lcom/hiby/music/smartlink/client/HlClientManager;->getAction(II)Lcom/hiby/music/smartlink/hl/HlAction;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    const/16 v4, 0x1103

    .line 82
    .line 83
    invoke-virtual {p0, v5, v4}, Lcom/hiby/music/smartlink/client/HlClientManager;->getAction(II)Lcom/hiby/music/smartlink/hl/HlAction;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    const/16 v4, 0x1101

    .line 91
    .line 92
    invoke-virtual {p0, v5, v4}, Lcom/hiby/music/smartlink/client/HlClientManager;->getAction(II)Lcom/hiby/music/smartlink/hl/HlAction;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    const/16 v4, 0x1102

    .line 100
    .line 101
    invoke-virtual {p0, v5, v4}, Lcom/hiby/music/smartlink/client/HlClientManager;->getAction(II)Lcom/hiby/music/smartlink/hl/HlAction;

    .line 102
    .line 103
    .line 104
    move-result-object v4

    .line 105
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    const/16 v4, 0x1105

    .line 109
    .line 110
    invoke-virtual {p0, v5, v4}, Lcom/hiby/music/smartlink/client/HlClientManager;->getAction(II)Lcom/hiby/music/smartlink/hl/HlAction;

    .line 111
    .line 112
    .line 113
    move-result-object v4

    .line 114
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    iget v4, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->throughput:I

    .line 118
    .line 119
    const v6, 0x19000

    .line 120
    .line 121
    .line 122
    if-le v4, v6, :cond_0

    .line 123
    .line 124
    const/16 v4, 0x1104

    .line 125
    .line 126
    invoke-virtual {p0, v5, v4}, Lcom/hiby/music/smartlink/client/HlClientManager;->getAction(II)Lcom/hiby/music/smartlink/hl/HlAction;

    .line 127
    .line 128
    .line 129
    move-result-object v4

    .line 130
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    :cond_0
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 134
    .line 135
    .line 136
    move-result-object v4

    .line 137
    :cond_1
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 138
    .line 139
    .line 140
    move-result v6

    .line 141
    if-eqz v6, :cond_2

    .line 142
    .line 143
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v6

    .line 147
    check-cast v6, Lcom/hiby/music/smartlink/hl/HlAction;

    .line 148
    .line 149
    if-eqz v6, :cond_1

    .line 150
    .line 151
    invoke-virtual {p0, v6}, Lcom/hiby/music/smartlink/client/HlClientManager;->doAction(Lcom/hiby/music/smartlink/hl/HlAction;)I

    .line 152
    .line 153
    .line 154
    goto :goto_0

    .line 155
    :cond_2
    const/16 v4, 0x1109

    .line 156
    .line 157
    invoke-virtual {p0, v5, v4}, Lcom/hiby/music/smartlink/client/HlClientManager;->getAction(II)Lcom/hiby/music/smartlink/hl/HlAction;

    .line 158
    .line 159
    .line 160
    move-result-object v4

    .line 161
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    const/16 v4, 0x110a

    .line 165
    .line 166
    invoke-virtual {p0, v5, v4}, Lcom/hiby/music/smartlink/client/HlClientManager;->getAction(II)Lcom/hiby/music/smartlink/hl/HlAction;

    .line 167
    .line 168
    .line 169
    move-result-object v4

    .line 170
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    const/16 v4, 0x1208

    .line 174
    .line 175
    const v5, 0xc503

    .line 176
    .line 177
    .line 178
    invoke-virtual {p0, v5, v4}, Lcom/hiby/music/smartlink/client/HlClientManager;->getAction(II)Lcom/hiby/music/smartlink/hl/HlAction;

    .line 179
    .line 180
    .line 181
    move-result-object v4

    .line 182
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    const/16 v4, 0x1209

    .line 186
    .line 187
    invoke-virtual {p0, v5, v4}, Lcom/hiby/music/smartlink/client/HlClientManager;->getAction(II)Lcom/hiby/music/smartlink/hl/HlAction;

    .line 188
    .line 189
    .line 190
    move-result-object v4

    .line 191
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    invoke-static {}, Lcom/hiby/music/smartlink/hl/HlAction;->createActionDisconnect()Lcom/hiby/music/smartlink/hl/HlAction;

    .line 204
    .line 205
    .line 206
    move-result-object v1

    .line 207
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    :cond_3
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 215
    .line 216
    .line 217
    move-result v1

    .line 218
    if-eqz v1, :cond_4

    .line 219
    .line 220
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object v1

    .line 224
    check-cast v1, Lcom/hiby/music/smartlink/hl/HlAction;

    .line 225
    .line 226
    if-eqz v1, :cond_3

    .line 227
    .line 228
    invoke-direct {p0, v1}, Lcom/hiby/music/smartlink/client/HlClientManager;->registerNotify(Lcom/hiby/music/smartlink/hl/HlAction;)I

    .line 229
    .line 230
    .line 231
    goto :goto_1

    .line 232
    :cond_4
    const/16 v0, 0x2d0

    .line 233
    .line 234
    invoke-static {v0, v0}, Lcom/hiby/music/smartlink/controller/MediaControlService;->setCoverSize(II)Z

    .line 235
    .line 236
    .line 237
    return-void
.end method

.method public isActive()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mConnectState:Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;

    .line 2
    .line 3
    sget-object v1, Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;->Connected:Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public isConnecting()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mConnectState:Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;

    .line 2
    .line 3
    sget-object v1, Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;->Connecting:Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public isFree()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mConnectState:Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;

    .line 2
    .line 3
    sget-object v1, Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;->Disconnected:Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public name()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mAddress:Lcom/hiby/music/smartlink/source/Address;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/source/Address;->uuid()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public onEvent(Lcom/hiby/music/smartlink/model/DeviceModel;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->ASYNC:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    iget-object v0, p1, Lcom/hiby/music/smartlink/model/DeviceModel;->uuid:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mAddress:Lcom/hiby/music/smartlink/source/Address;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/source/Address;->uuid()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_3

    .line 14
    .line 15
    iget p1, p1, Lcom/hiby/music/smartlink/model/DeviceModel;->action:I

    .line 16
    .line 17
    if-eqz p1, :cond_2

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    if-eq p1, v0, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mConnectState:Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;

    .line 24
    .line 25
    sget-object v1, Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;->Connected:Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;

    .line 26
    .line 27
    if-ne p1, v1, :cond_1

    .line 28
    .line 29
    iget-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mCtrl:Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 30
    .line 31
    invoke-virtual {p1, v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->notifyReconnected(Z)V

    .line 32
    .line 33
    .line 34
    :cond_1
    sget-object p1, Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;->Disconnected:Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;

    .line 35
    .line 36
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mConnectState:Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    sget-object p1, Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;->Connected:Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;

    .line 40
    .line 41
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mConnectState:Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;

    .line 42
    .line 43
    :cond_3
    :goto_0
    return-void
.end method

.method public open(Ljava/lang/String;I)I
    .locals 0

    .line 1
    sget p1, Lcom/hiby/music/smartlink/client/HlClientManager;->GlobalHandle:I

    .line 2
    .line 3
    add-int/lit8 p1, p1, 0x1

    .line 4
    .line 5
    sput p1, Lcom/hiby/music/smartlink/client/HlClientManager;->GlobalHandle:I

    .line 6
    .line 7
    return p1
.end method

.method public openConnection()I
    .locals 5

    .line 1
    const-string v0, "openConnection"

    .line 2
    .line 3
    const-string v1, "HlClientManager"

    .line 4
    .line 5
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    sget-object v0, Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;->Connecting:Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mConnectState:Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;

    .line 11
    .line 12
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mAddress:Lcom/hiby/music/smartlink/source/Address;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/source/Address;->uuid()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v2, ""

    .line 19
    .line 20
    const/4 v3, 0x3

    .line 21
    const-string v4, "Guest"

    .line 22
    .line 23
    invoke-static {v0, v4, v2, v3}, Lcom/hiby/music/smartlink/hl/SmartHL;->openConnection(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-lez v0, :cond_0

    .line 28
    .line 29
    invoke-direct {p0, v0}, Lcom/hiby/music/smartlink/client/HlClientManager;->setConnectionHandle(I)V

    .line 30
    .line 31
    .line 32
    sget-object v2, Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;->Connected:Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;

    .line 33
    .line 34
    iput-object v2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mConnectState:Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;

    .line 35
    .line 36
    invoke-direct {p0}, Lcom/hiby/music/smartlink/client/HlClientManager;->registerConnectCallBack()I

    .line 37
    .line 38
    .line 39
    invoke-direct {p0}, Lcom/hiby/music/smartlink/client/HlClientManager;->initServices()V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    sget-object v2, Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;->Disconnected:Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;

    .line 44
    .line 45
    iput-object v2, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mConnectState:Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;

    .line 46
    .line 47
    :goto_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 50
    .line 51
    .line 52
    const-string v3, "openConnection result:"

    .line 53
    .line 54
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    invoke-static {v1, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 65
    .line 66
    .line 67
    return v0
.end method

.method public read(I[BI)I
    .locals 0

    const/4 p1, -0x1

    return p1
.end method

.method public setActive(Z)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    sget-object p1, Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;->Connected:Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;

    .line 4
    .line 5
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mConnectState:Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget-object p1, Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;->Background:Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;

    .line 9
    .line 10
    iput-object p1, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mConnectState:Lcom/hiby/music/smartlink/client/HlClientManager$ConnectState;

    .line 11
    .line 12
    :goto_0
    return-void
.end method

.method public unregisterDevice()I
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/hiby/music/smartlink/client/HlClientManager;->unregisterEventBus()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mHandle:I

    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/hiby/music/smartlink/client/HlClientManager;->close(I)I

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/hiby/music/smartlink/client/HlClientManager;->mAddress:Lcom/hiby/music/smartlink/source/Address;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/source/Address;->uuid()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Lcom/hiby/music/smartlink/hl/SmartHL;->unregisterDevice(Ljava/lang/String;)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    return v0
.end method

.method public write(I[BI)I
    .locals 0

    const/4 p1, -0x1

    return p1
.end method
