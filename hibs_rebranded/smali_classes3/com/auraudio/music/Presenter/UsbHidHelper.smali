.class public Lcom/auraudio/music/Presenter/UsbHidHelper;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;
.implements Lcom/hiby/music/sdk/UsbHiDDevicesConnectedLisenter;
.implements LN6/S$d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;,
        Lcom/auraudio/music/Presenter/UsbHidHelper$LazyHolder;,
        Lcom/auraudio/music/Presenter/UsbHidHelper$UsbHidStateListener;
    }
.end annotation


# static fields
.field public static final ACTION_EXTERNAL_LYRIC:Ljava/lang/String; = "action_external_lyric"

.field public static final ACTION_UPDATE_COVER:Ljava/lang/String; = "action_update_cover"

.field private static final FC6II_START_TRANSFER_DELAY:J = 0x96L

.field private static final SJPG_PACKET_SIZE:I = 0x34

.field public static final SP_EXTERNAL_LYRIC:Ljava/lang/String; = "sp_external_lyric"

.field private static final USBHID_PUBKEY_ID_W4:Ljava/lang/String; = "0"

.field private static final USBHID_PUBKEY_W4:Ljava/lang/String; = "0204AA6E2A815D863BC205F9A21F293E2415176F9FE0825B15"

.field private static final log:Lorg/slf4j/Logger;


# instance fields
.field private final MESSAGE_UPDATE_PROGRESS:I

.field private final MSG_UPDATE_LYRIC:I

.field private final MSG_USBHID_GET_PROTOCOL:I

.field private final MSG_USBHID_GET_PUBKEY:I

.field private final MSG_USBHID_GET_SUPPORTS:I

.field private final MSG_USBHID_GET_VER:I

.field private final MSG_USBHID_GET_VER_1:I

.field private final MSG_USBHID_GET_VER_2:I

.field private final MSG_USBHID_REQUEST_COVER:I

.field private final MSG_USBHID_SET_COVER:I

.field private final MSG_USBHID_SET_PROGRESS:I

.field private final MSG_USBHID_SET_SONGINFO:I

.field private final MSG_USBHID_VERIFY:I

.field private TAG:Ljava/lang/String;

.field private coverCancelComplete:Z

.field private coverPlaybackAudio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

.field private coverPlaybackEpoch:I

.field private coverPlaybackStartedMs:J

.field private coverReadyStartedMs:J

.field private coverTransferBytes:J

.field private coverTransferPackets:I

.field private coverTransferStartedMs:J

.field private coverTransferTimingEpoch:I

.field private curLyric:Ljava/lang/String;

.field private firstUpdateHid:Z

.field private isInitialized:Z

.field private isStartLyricLoopFromExtOn:Z

.field private isUsbHidSupportPosition:Z

.field private lastAudioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

.field private lrc_map:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "LN6/L;",
            ">;"
        }
    .end annotation
.end field

.field private mCover:Landroid/graphics/Bitmap;

.field private mHandler:Landroid/os/Handler;

.field private mLyricTimeSpeed:I

.field private mPubKeys:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private mSongInfoSupoorts:Lo5/a;

.field private mUsbDevice:Landroid/hardware/usb/UsbDevice;

.field private mUsbHidDeviceManager:LZ6/n;

.field private final mUsbHidStateListeners:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lcom/auraudio/music/Presenter/UsbHidHelper$UsbHidStateListener;",
            "Lcom/auraudio/music/Presenter/UsbHidHelper$UsbHidStateListener;",
            ">;"
        }
    .end annotation
.end field

.field private final onUsbPreparedListener:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/hiby/music/sdk/MediaPlayer$OnUsbPreparedListener;",
            ">;"
        }
    .end annotation
.end field

.field private pendingCoverStart:Ljava/lang/Runnable;

.field private preparingCoverAudio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

.field private receiver:Landroid/content/BroadcastReceiver;

.field private final reinitUsbHidDevicesRunnable:Ljava/lang/Runnable;

.field s:J

.field private scheduledNotificationCoverRevision:J

.field private sjpg:Lcom/auraudio/music/tools/Sjpg;

.field private volatile sjpgChainGen:I

.field private sjpgIdx:I

.field songLrcs:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/ui/lyric/SongLrc;",
            ">;"
        }
    .end annotation
.end field

.field private final usbDeviceReceiver:Landroid/content/BroadcastReceiver;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/Presenter/UsbHidHelper;->log:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>()V
    .locals 4

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    const-string v0, "UsbHidHelper-> "

    iput-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    const/16 v0, 0x65

    .line 4
    iput v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->MESSAGE_UPDATE_PROGRESS:I

    const/16 v0, 0x66

    .line 5
    iput v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->MSG_USBHID_GET_VER:I

    const/16 v0, 0x67

    .line 6
    iput v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->MSG_USBHID_GET_PUBKEY:I

    const/16 v0, 0x68

    .line 7
    iput v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->MSG_USBHID_VERIFY:I

    const/16 v0, 0x69

    .line 8
    iput v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->MSG_USBHID_GET_SUPPORTS:I

    const/16 v0, 0x6a

    .line 9
    iput v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->MSG_USBHID_SET_SONGINFO:I

    const/16 v0, 0x6b

    .line 10
    iput v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->MSG_USBHID_SET_PROGRESS:I

    const/16 v0, 0x6c

    .line 11
    iput v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->MSG_USBHID_SET_COVER:I

    const/16 v0, 0x6d

    .line 12
    iput v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->MSG_UPDATE_LYRIC:I

    const/16 v0, 0x6e

    .line 13
    iput v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->MSG_USBHID_GET_VER_1:I

    const/16 v0, 0x70

    .line 14
    iput v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->MSG_USBHID_REQUEST_COVER:I

    const/16 v0, 0x71

    .line 15
    iput v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->MSG_USBHID_GET_PROTOCOL:I

    const/16 v0, 0x72

    .line 16
    iput v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->MSG_USBHID_GET_VER_2:I

    const/4 v0, 0x0

    .line 17
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->isUsbHidSupportPosition:Z

    .line 18
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->isInitialized:Z

    .line 19
    const-string v1, ""

    iput-object v1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->curLyric:Ljava/lang/String;

    .line 20
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    iput-object v1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mPubKeys:Ljava/util/Map;

    .line 21
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->isStartLyricLoopFromExtOn:Z

    const-wide/16 v1, -0x1

    .line 22
    iput-wide v1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->scheduledNotificationCoverRevision:J

    const/4 v1, 0x1

    .line 23
    iput-boolean v1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverCancelComplete:Z

    const/4 v2, -0x1

    .line 24
    iput v2, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverTransferTimingEpoch:I

    .line 25
    new-instance v2, Lcom/auraudio/music/Presenter/UsbHidHelper$1;

    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    move-result-object v3

    invoke-virtual {v3}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    move-result-object v3

    invoke-virtual {v3}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    move-result-object v3

    invoke-direct {v2, p0, v3}, Lcom/auraudio/music/Presenter/UsbHidHelper$1;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper;Landroid/os/Looper;)V

    iput-object v2, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mHandler:Landroid/os/Handler;

    .line 26
    new-instance v2, Lcom/auraudio/music/Presenter/UsbHidHelper$3;

    invoke-direct {v2, p0}, Lcom/auraudio/music/Presenter/UsbHidHelper$3;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper;)V

    iput-object v2, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->usbDeviceReceiver:Landroid/content/BroadcastReceiver;

    .line 27
    new-instance v2, Lcom/auraudio/music/Presenter/UsbHidHelper$4;

    invoke-direct {v2, p0}, Lcom/auraudio/music/Presenter/UsbHidHelper$4;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper;)V

    iput-object v2, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->reinitUsbHidDevicesRunnable:Ljava/lang/Runnable;

    const/4 v2, 0x0

    .line 28
    iput-object v2, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->receiver:Landroid/content/BroadcastReceiver;

    .line 29
    iput-boolean v1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->firstUpdateHid:Z

    .line 30
    iput v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->sjpgIdx:I

    .line 31
    iput v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->sjpgChainGen:I

    const-wide/16 v0, 0x0

    .line 32
    iput-wide v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->s:J

    .line 33
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mUsbHidStateListeners:Ljava/util/Map;

    .line 34
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->onUsbPreparedListener:Ljava/util/List;

    .line 35
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->registerUsbDeviceReceiver()V

    .line 36
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->init()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/UsbHidHelper$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;-><init>()V

    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/UsbHidHelper;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->updateUsbHidMessage()V

    return-void
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/Presenter/UsbHidHelper;Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->setCover(Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1100(Lcom/auraudio/music/Presenter/UsbHidHelper;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->getSongInfoSupport()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1200(Lcom/auraudio/music/Presenter/UsbHidHelper;)Lo5/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mSongInfoSupoorts:Lo5/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1300(Lcom/auraudio/music/Presenter/UsbHidHelper;Lo5/a;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/UsbHidHelper;->setSongInfoBySupports(Lo5/a;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1400(Lcom/auraudio/music/Presenter/UsbHidHelper;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->doUpdateLyricsLoop()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1500(Lcom/auraudio/music/Presenter/UsbHidHelper;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->handleRequestCover()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1700(Lcom/auraudio/music/Presenter/UsbHidHelper;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->finishCoverCancellation(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1800(Lcom/auraudio/music/Presenter/UsbHidHelper;)Landroid/hardware/usb/UsbDevice;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mUsbDevice:Landroid/hardware/usb/UsbDevice;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1802(Lcom/auraudio/music/Presenter/UsbHidHelper;Landroid/hardware/usb/UsbDevice;)Landroid/hardware/usb/UsbDevice;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mUsbDevice:Landroid/hardware/usb/UsbDevice;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$1900(Lcom/auraudio/music/Presenter/UsbHidHelper;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->unInit()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/Presenter/UsbHidHelper;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$2000(Lcom/auraudio/music/Presenter/UsbHidHelper;)LZ6/n;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mUsbHidDeviceManager:LZ6/n;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$2100(Lcom/auraudio/music/Presenter/UsbHidHelper;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->onUsbHidInitFinish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$2202(Lcom/auraudio/music/Presenter/UsbHidHelper;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->firstUpdateHid:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$2302(Lcom/auraudio/music/Presenter/UsbHidHelper;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->isStartLyricLoopFromExtOn:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$2400(Lcom/auraudio/music/Presenter/UsbHidHelper;)Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->isEnableExternalLyric()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$2500(Lcom/auraudio/music/Presenter/UsbHidHelper;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->curLyric:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$2600(Lcom/auraudio/music/Presenter/UsbHidHelper;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->setSongInfoWithoutCover()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$2700(Lcom/auraudio/music/Presenter/UsbHidHelper;Landroid/content/Context;Landroid/hardware/usb/UsbDevice;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/UsbHidHelper;->initIfEligibleUsbHidDevice(Landroid/content/Context;Landroid/hardware/usb/UsbDevice;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$2800(Lcom/auraudio/music/Presenter/UsbHidHelper;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->sendNotificationCover(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$2900(Lcom/auraudio/music/Presenter/UsbHidHelper;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->startCoverRequestListener()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$300(Lcom/auraudio/music/Presenter/UsbHidHelper;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->updateProgress()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$3200(Lcom/auraudio/music/Presenter/UsbHidHelper;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverPlaybackEpoch:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$3302(Lcom/auraudio/music/Presenter/UsbHidHelper;J)J
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->scheduledNotificationCoverRevision:J

    .line 2
    .line 3
    return-wide p1
.end method

.method public static synthetic access$3600(Lcom/auraudio/music/Presenter/UsbHidHelper;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->sjpgChainGen:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$3704(Lcom/auraudio/music/Presenter/UsbHidHelper;)I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->sjpgIdx:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->sjpgIdx:I

    .line 6
    .line 7
    return v0
.end method

.method public static synthetic access$3800(Lcom/auraudio/music/Presenter/UsbHidHelper;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/UsbHidHelper;->logCoverTransferComplete(II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$3902(Lcom/auraudio/music/Presenter/UsbHidHelper;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mCover:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$400(Lcom/auraudio/music/Presenter/UsbHidHelper;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->getProtocolVer()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$4000(Lcom/auraudio/music/Presenter/UsbHidHelper;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->resetSjpgTransfer()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$4100(Lcom/auraudio/music/Presenter/UsbHidHelper;Lo5/a;Landroid/graphics/Bitmap;LZ6/q;IILjava/lang/String;)Z
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, Lcom/auraudio/music/Presenter/UsbHidHelper;->retryCoverWithConservativeTiming(Lo5/a;Landroid/graphics/Bitmap;LZ6/q;IILjava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$4200(Lcom/auraudio/music/Presenter/UsbHidHelper;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->resetSjpgTransferIfCurrent(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$4300(Lcom/auraudio/music/Presenter/UsbHidHelper;Lo5/a;Landroid/graphics/Bitmap;LZ6/q;ZI)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lcom/auraudio/music/Presenter/UsbHidHelper;->startTransferImage(Lo5/a;Landroid/graphics/Bitmap;LZ6/q;ZI)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$500(Lcom/auraudio/music/Presenter/UsbHidHelper;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->getPubKey()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$600(Lcom/auraudio/music/Presenter/UsbHidHelper;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->verify()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$700(Lcom/auraudio/music/Presenter/UsbHidHelper;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->getUsbHidVersion()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$800(Lcom/auraudio/music/Presenter/UsbHidHelper;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->getUsbHidVersion2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$900(Lcom/auraudio/music/Presenter/UsbHidHelper;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Lcom/auraudio/music/Presenter/UsbHidHelper;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->lambda$startCoverRequestListener$4()V

    return-void
.end method

.method private beginCoverPlayback(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverPlaybackEpoch:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverPlaybackEpoch:I

    .line 6
    .line 7
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 8
    .line 9
    .line 10
    move-result-wide v1

    .line 11
    iput-wide v1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverPlaybackStartedMs:J

    .line 12
    .line 13
    iput-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverPlaybackAudio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 14
    .line 15
    const-wide/16 v1, -0x1

    .line 16
    .line 17
    iput-wide v1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->scheduledNotificationCoverRevision:J

    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    iput-boolean p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverCancelComplete:Z

    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    iput-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mCover:Landroid/graphics/Bitmap;

    .line 24
    .line 25
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->resetSjpgTransfer()V

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mHandler:Landroid/os/Handler;

    .line 29
    .line 30
    const/16 v2, 0x6c

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->pendingCoverStart:Ljava/lang/Runnable;

    .line 36
    .line 37
    if-eqz v1, :cond_0

    .line 38
    .line 39
    iget-object v2, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mHandler:Landroid/os/Handler;

    .line 40
    .line 41
    invoke-virtual {v2, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 42
    .line 43
    .line 44
    :cond_0
    iput-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->pendingCoverStart:Ljava/lang/Runnable;

    .line 45
    .line 46
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    .line 47
    .line 48
    new-instance v1, Ljava/lang/StringBuilder;

    .line 49
    .line 50
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 51
    .line 52
    .line 53
    const-string v2, "cover playback epoch="

    .line 54
    .line 55
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    const-string v2, ", cancel previous transfer"

    .line 62
    .line 63
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-static {p1, v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    new-instance v1, Lcom/auraudio/music/Presenter/UsbHidHelper$2;

    .line 78
    .line 79
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/Presenter/UsbHidHelper$2;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper;I)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1, v1}, LZ6/n;->Z(LZ6/q;)V

    .line 83
    .line 84
    .line 85
    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/Presenter/UsbHidHelper;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->updateUsbHidMessage()V

    return-void
.end method

.method private canMatch(I)Z
    .locals 3

    .line 1
    invoke-static {}, LF5/b;->j()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, LO5/g;->h(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    return v1

    .line 13
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isDisableMobileData()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v2, 0x1

    .line 18
    if-eqz v0, :cond_2

    .line 19
    .line 20
    if-nez p1, :cond_1

    .line 21
    .line 22
    invoke-static {}, LF5/b;->j()Landroid/content/Context;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-static {p1}, LO5/g;->o(Landroid/content/Context;)Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    const/4 v1, 0x1

    .line 33
    :cond_1
    return v1

    .line 34
    :cond_2
    if-eqz p1, :cond_3

    .line 35
    .line 36
    if-ne p1, v2, :cond_4

    .line 37
    .line 38
    invoke-static {}, LF5/b;->j()Landroid/content/Context;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-static {p1}, LO5/g;->o(Landroid/content/Context;)Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-eqz p1, :cond_4

    .line 47
    .line 48
    :cond_3
    const/4 v1, 0x1

    .line 49
    :cond_4
    return v1
.end method

.method public static synthetic d(Lcom/auraudio/music/Presenter/UsbHidHelper;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->updateMusicInfo()V

    return-void
.end method

.method private doUpdateLyrics()V
    .locals 8

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPosition()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iget v1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mLyricTimeSpeed:I

    .line 14
    .line 15
    add-int/2addr v0, v1

    .line 16
    iget-object v1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->songLrcs:Ljava/util/List;

    .line 17
    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    new-instance v1, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 27
    .line 28
    iget-object v2, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->songLrcs:Ljava/util/List;

    .line 29
    .line 30
    invoke-direct {v1, v2}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>(Ljava/util/Collection;)V

    .line 31
    .line 32
    .line 33
    const/4 v2, 0x0

    .line 34
    iput v2, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mLyricTimeSpeed:I

    .line 35
    .line 36
    const/4 v3, 0x0

    .line 37
    :goto_0
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    if-ge v3, v4, :cond_1

    .line 42
    .line 43
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    check-cast v4, Lcom/auraudio/music/ui/lyric/SongLrc;

    .line 48
    .line 49
    :try_start_0
    invoke-virtual {v4}, Lcom/auraudio/music/ui/lyric/SongLrc;->a()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    invoke-static {v5}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    iput v5, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mLyricTimeSpeed:I

    .line 58
    .line 59
    iget-object v5, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    .line 60
    .line 61
    new-instance v6, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 64
    .line 65
    .line 66
    const-string v7, "### doUpdateLyrics, mLyricTimeSpeed:"

    .line 67
    .line 68
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    iget v7, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mLyricTimeSpeed:I

    .line 72
    .line 73
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v6

    .line 80
    invoke-static {v5, v6}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 81
    .line 82
    .line 83
    goto :goto_1

    .line 84
    :catch_0
    move-exception v5

    .line 85
    invoke-static {v5}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 86
    .line 87
    .line 88
    :goto_1
    invoke-virtual {v4}, Lcom/auraudio/music/ui/lyric/SongLrc;->b()I

    .line 89
    .line 90
    .line 91
    move-result v4

    .line 92
    if-gt v0, v4, :cond_0

    .line 93
    .line 94
    add-int/lit8 v3, v3, -0x1

    .line 95
    .line 96
    invoke-static {v3, v2}, Ljava/lang/Math;->max(II)I

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    check-cast v0, Lcom/auraudio/music/ui/lyric/SongLrc;

    .line 105
    .line 106
    invoke-virtual {v0}, Lcom/auraudio/music/ui/lyric/SongLrc;->a()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    iget-object v1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->curLyric:Ljava/lang/String;

    .line 111
    .line 112
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    if-nez v1, :cond_1

    .line 117
    .line 118
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->setSongInfoWithoutCover()V

    .line 119
    .line 120
    .line 121
    iput-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->curLyric:Ljava/lang/String;

    .line 122
    .line 123
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->isEnableExternalLyric()Z

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    if-eqz v0, :cond_1

    .line 128
    .line 129
    invoke-static {}, LR4/i;->e()LR4/i;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    invoke-virtual {v0}, LR4/i;->k()Landroid/media/MediaMetadata;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    invoke-static {}, LR4/i;->e()LR4/i;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->updateMetadata(Landroid/media/MediaMetadata;)Landroid/media/MediaMetadata;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    invoke-virtual {v1, v0}, LR4/i;->z(Landroid/media/MediaMetadata;)V

    .line 146
    .line 147
    .line 148
    goto :goto_2

    .line 149
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 150
    .line 151
    goto :goto_0

    .line 152
    :cond_1
    :goto_2
    return-void
.end method

.method private doUpdateLyricsLoop()V
    .locals 2

    .line 1
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LZ6/n;->R0()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const v1, 0x7f130386

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->curLyric:Ljava/lang/String;

    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->lastAudioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 37
    .line 38
    if-eq v1, v0, :cond_2

    .line 39
    .line 40
    iput-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->lastAudioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 41
    .line 42
    invoke-static {}, LN6/S;->p()LN6/S;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iget-object v1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->lastAudioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 47
    .line 48
    invoke-virtual {v0, v1}, LN6/S;->z(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 49
    .line 50
    .line 51
    :cond_2
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->doUpdateLyrics()V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public static synthetic e(Lcom/auraudio/music/Presenter/UsbHidHelper;ILZ6/q;Lo5/a;Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/auraudio/music/Presenter/UsbHidHelper;->lambda$scheduleCurrentCover$1(ILZ6/q;Lo5/a;Landroid/graphics/Bitmap;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private endCoverTransfer()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "endCoverTransfer"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Lcom/auraudio/music/Presenter/UsbHidHelper$20;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/UsbHidHelper$20;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, LZ6/n;->i0(LZ6/q;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public static synthetic f(Lcom/auraudio/music/Presenter/UsbHidHelper;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->invalidateCoverPlayback()V

    return-void
.end method

.method private finishCoverCancellation(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/Presenter/t5;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/t5;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper;I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static synthetic g(Lcom/auraudio/music/Presenter/UsbHidHelper;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->lambda$onAudioStarted$6(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    return-void
.end method

.method private getDeviceProtocol()V
    .locals 2

    .line 1
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/Presenter/UsbHidHelper$7;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/UsbHidHelper$7;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, LZ6/n;->p0(LZ6/d;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public static final getInstance()Lcom/auraudio/music/Presenter/UsbHidHelper;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/Presenter/UsbHidHelper$LazyHolder;->access$100()Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private getProtocolVer()V
    .locals 3

    .line 1
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/Presenter/UsbHidHelper$6;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/UsbHidHelper$6;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper;)V

    .line 8
    .line 9
    .line 10
    const/4 v2, 0x3

    .line 11
    invoke-virtual {v0, v2, v1}, LZ6/n;->D0(ILZ6/d;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private getPubKey()V
    .locals 2

    .line 2
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/Presenter/UsbHidHelper$10;

    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/UsbHidHelper$10;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper;)V

    invoke-virtual {v0, v1}, LZ6/n;->r0(LZ6/d;)V

    return-void
.end method

.method private getSongInfoSupport()V
    .locals 2

    .line 1
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LZ6/n;->R0()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    new-instance v1, Lcom/auraudio/music/Presenter/UsbHidHelper$12;

    .line 17
    .line 18
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/UsbHidHelper$12;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, LZ6/n;->E0(LZ6/d;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method private getStartTransferDelay()J
    .locals 2

    .line 1
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LZ6/n;->C0()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "fc6ii"

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    const-wide/16 v0, 0x96

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const-wide/16 v0, 0x0

    .line 27
    .line 28
    :goto_0
    return-wide v0
.end method

.method private getUsbHidVersion()V
    .locals 3

    .line 1
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/Presenter/UsbHidHelper$8;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/UsbHidHelper$8;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper;)V

    .line 8
    .line 9
    .line 10
    const/4 v2, 0x3

    .line 11
    invoke-virtual {v0, v2, v1}, LZ6/n;->G0(ILZ6/d;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private getUsbHidVersion2()V
    .locals 2

    .line 1
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LZ6/n;->P0()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Lcom/auraudio/music/Presenter/UsbHidHelper$9;

    .line 16
    .line 17
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/UsbHidHelper$9;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, LZ6/n;->s0(LZ6/d;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public static synthetic h(Lcom/auraudio/music/Presenter/UsbHidHelper;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->lambda$sendCurrentCover$2()V

    return-void
.end method

.method private handleRequestCover()V
    .locals 2

    .line 1
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LZ6/n;->R0()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    .line 12
    .line 13
    const-string v1, "handleRequestCover: not verified, skip"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, LZ6/n;->M0()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    .line 30
    .line 31
    const-string v1, "handleRequestCover: cover disabled, skip"

    .line 32
    .line 33
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mSongInfoSupoorts:Lo5/a;

    .line 38
    .line 39
    if-eqz v0, :cond_3

    .line 40
    .line 41
    invoke-virtual {v0}, Lo5/a;->o()Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-nez v0, :cond_2

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->sendCurrentCover()V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_3
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    .line 53
    .line 54
    const-string v1, "handleRequestCover: no cover support info or cover not supported, skip"

    .line 55
    .line 56
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public static synthetic i(Lcom/auraudio/music/Presenter/UsbHidHelper;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->lambda$onPreparing$5(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    return-void
.end method

.method private declared-synchronized init()V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->isInitialized:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :cond_0
    const/4 v0, 0x1

    .line 9
    :try_start_1
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->isInitialized:Z

    .line 10
    .line 11
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->firstUpdateHid:Z

    .line 12
    .line 13
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, Lcom/auraudio/music/Presenter/A5;

    .line 18
    .line 19
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/A5;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->setOnUsbPreparedListener(Lcom/hiby/music/sdk/MediaPlayer$OnUsbPreparedListener;)V

    .line 23
    .line 24
    .line 25
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0, p0}, Lcom/hiby/music/sdk/MediaPlayer;->regeristerUsbHiDDevicesConnectedLisenter(Lcom/hiby/music/sdk/UsbHiDDevicesConnectedLisenter;)V

    .line 30
    .line 31
    .line 32
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->registerStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 37
    .line 38
    .line 39
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->initPubKeys()V

    .line 40
    .line 41
    .line 42
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->initCoverEnable()V

    .line 43
    .line 44
    .line 45
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->initLyric()V

    .line 46
    .line 47
    .line 48
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->registerExternalLyricEnable()V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mHandler:Landroid/os/Handler;

    .line 52
    .line 53
    new-instance v1, Lcom/auraudio/music/Presenter/B5;

    .line 54
    .line 55
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/B5;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper;)V

    .line 56
    .line 57
    .line 58
    const-wide/16 v2, 0x3e8

    .line 59
    .line 60
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 61
    .line 62
    .line 63
    monitor-exit p0

    .line 64
    return-void

    .line 65
    :catchall_0
    move-exception v0

    .line 66
    monitor-exit p0

    .line 67
    throw v0
.end method

.method private initCoverEnable()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x1

    .line 10
    const-string v3, "usbhid_cover_enable"

    .line 11
    .line 12
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1, v0}, LZ6/n;->s1(Z)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method private initIfEligibleUsbHidDevice(Landroid/content/Context;Landroid/hardware/usb/UsbDevice;)V
    .locals 1

    .line 1
    if-eqz p2, :cond_3

    .line 2
    .line 3
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->isUACRenderEnable()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const-string v0, "usb"

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Landroid/hardware/usb/UsbManager;

    .line 21
    .line 22
    if-eqz p1, :cond_3

    .line 23
    .line 24
    invoke-virtual {p1, p2}, Landroid/hardware/usb/UsbManager;->hasPermission(Landroid/hardware/usb/UsbDevice;)Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-nez p1, :cond_1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    invoke-direct {p0, p2}, Lcom/auraudio/music/Presenter/UsbHidHelper;->isHibyHidDevice(Landroid/hardware/usb/UsbDevice;)Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-nez p1, :cond_2

    .line 36
    .line 37
    return-void

    .line 38
    :cond_2
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->init()V

    .line 39
    .line 40
    .line 41
    :cond_3
    :goto_0
    return-void
.end method

.method private initLyric()V
    .locals 1

    .line 1
    invoke-static {}, LN6/S;->p()LN6/S;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, LN6/S;->addOnLyricDataListener(LN6/S$d;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private initPubKeys()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mPubKeys:Ljava/util/Map;

    .line 2
    .line 3
    const-string v1, "0"

    .line 4
    .line 5
    const-string v2, "0204AA6E2A815D863BC205F9A21F293E2415176F9FE0825B15"

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private invalidateCoverPlayback()V
    .locals 4

    .line 1
    iget v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverPlaybackEpoch:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    add-int/2addr v0, v1

    .line 5
    iput v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverPlaybackEpoch:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverPlaybackAudio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->preparingCoverAudio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 11
    .line 12
    const-wide/16 v2, -0x1

    .line 13
    .line 14
    iput-wide v2, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->scheduledNotificationCoverRevision:J

    .line 15
    .line 16
    iput-boolean v1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverCancelComplete:Z

    .line 17
    .line 18
    iput-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mCover:Landroid/graphics/Bitmap;

    .line 19
    .line 20
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->resetSjpgTransfer()V

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mHandler:Landroid/os/Handler;

    .line 24
    .line 25
    const/16 v2, 0x6c

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 28
    .line 29
    .line 30
    iget-object v1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->pendingCoverStart:Ljava/lang/Runnable;

    .line 31
    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    iget-object v2, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mHandler:Landroid/os/Handler;

    .line 35
    .line 36
    invoke-virtual {v2, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 37
    .line 38
    .line 39
    :cond_0
    iput-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->pendingCoverStart:Ljava/lang/Runnable;

    .line 40
    .line 41
    return-void
.end method

.method private isEnableExternalLyric()Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x0

    .line 10
    const-string v3, "sp_external_lyric"

    .line 11
    .line 12
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    return v0
.end method

.method private isHibyHidDevice(Landroid/hardware/usb/UsbDevice;)Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/MediaPlayer;->isSupportHiByMmqDevice(Landroid/hardware/usb/UsbDevice;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    return v1

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    invoke-virtual {p1}, Landroid/hardware/usb/UsbDevice;->getInterfaceCount()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-ge v0, v2, :cond_2

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Landroid/hardware/usb/UsbDevice;->getInterface(I)Landroid/hardware/usb/UsbInterface;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v2}, Landroid/hardware/usb/UsbInterface;->getInterfaceClass()I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    const/4 v3, 0x3

    .line 29
    if-ne v2, v3, :cond_1

    .line 30
    .line 31
    const/4 p1, 0x1

    .line 32
    return p1

    .line 33
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    return v1
.end method

.method public static synthetic j([B)J
    .locals 2

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->lambda$startTransferImage$7([B)J

    move-result-wide v0

    return-wide v0
.end method

.method public static synthetic k(Lcom/auraudio/music/Presenter/UsbHidHelper;LZ6/q;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->lambda$sendDefaultCover$3(LZ6/q;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic l(Lcom/auraudio/music/Presenter/UsbHidHelper;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->lambda$finishCoverCancellation$0(I)V

    return-void
.end method

.method private synthetic lambda$finishCoverCancellation$0(I)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverPlaybackEpoch:I

    .line 2
    .line 3
    if-eq p1, v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverCancelComplete:Z

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->pendingCoverStart:Ljava/lang/Runnable;

    .line 10
    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iput-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->pendingCoverStart:Ljava/lang/Runnable;

    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mHandler:Landroid/os/Handler;

    .line 17
    .line 18
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->getStartTransferDelay()J

    .line 19
    .line 20
    .line 21
    move-result-wide v1

    .line 22
    invoke-virtual {v0, p1, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 23
    .line 24
    .line 25
    :cond_1
    return-void
.end method

.method private synthetic lambda$onAudioStarted$6(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-ne v0, p1, :cond_1

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->preparingCoverAudio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 14
    .line 15
    if-eq v0, p1, :cond_0

    .line 16
    .line 17
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->beginCoverPlayback(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    iput-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->preparingCoverAudio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 22
    .line 23
    :cond_1
    return-void
.end method

.method private synthetic lambda$onPreparing$5(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-ne v0, p1, :cond_0

    .line 12
    .line 13
    iput-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->preparingCoverAudio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 14
    .line 15
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->beginCoverPlayback(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method private synthetic lambda$retryCoverWithConservativeTiming$8(IILandroid/graphics/Bitmap;LZ6/q;Ljava/lang/String;Lo5/a;)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverPlaybackEpoch:I

    .line 2
    .line 3
    if-ne p1, v0, :cond_4

    .line 4
    .line 5
    iget p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->sjpgChainGen:I

    .line 6
    .line 7
    if-eq p2, p1, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    if-eqz p3, :cond_1

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_1
    iget-object p3, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mCover:Landroid/graphics/Bitmap;

    .line 14
    .line 15
    :goto_0
    if-nez p3, :cond_3

    .line 16
    .line 17
    if-eqz p4, :cond_2

    .line 18
    .line 19
    invoke-interface {p4, p5}, LZ6/q;->onFaild(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    :cond_2
    return-void

    .line 23
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    .line 24
    .line 25
    new-instance p2, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v0, "retry current cover with conservative timing: "

    .line 31
    .line 32
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p2, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    const/4 p1, 0x0

    .line 46
    invoke-direct {p0, p6, p3, p4, p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->startTransferImage(Lo5/a;Landroid/graphics/Bitmap;LZ6/q;Z)V

    .line 47
    .line 48
    .line 49
    :cond_4
    :goto_1
    return-void
.end method

.method private synthetic lambda$scheduleCurrentCover$1(ILZ6/q;Lo5/a;Landroid/graphics/Bitmap;)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverPlaybackEpoch:I

    .line 2
    .line 3
    if-ne p1, v0, :cond_1

    .line 4
    .line 5
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverPlaybackAudio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-ne p1, v0, :cond_1

    .line 16
    .line 17
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1}, LZ6/n;->Q0()Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-nez p1, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-direct {p0, p3, p4, p2}, Lcom/auraudio/music/Presenter/UsbHidHelper;->startTransferImage(Lo5/a;Landroid/graphics/Bitmap;LZ6/q;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    :goto_0
    if-eqz p2, :cond_2

    .line 33
    .line 34
    const-string p1, "cancelled by newer generation"

    .line 35
    .line 36
    invoke-interface {p2, p1}, LZ6/q;->onFaild(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    :cond_2
    return-void
.end method

.method private synthetic lambda$sendCurrentCover$2()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->sendNotificationCover(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method private synthetic lambda$sendDefaultCover$3(LZ6/q;)V
    .locals 2

    .line 1
    invoke-static {}, LJ4/p;->s()LJ4/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LJ4/p;->p()Landroid/graphics/Bitmap;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    const-string v0, "failed to decode default cover"

    .line 14
    .line 15
    invoke-interface {p1, v0}, LZ6/q;->onFaild(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void

    .line 19
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-direct {p0, v1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->beginCoverPlayback(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mCover:Landroid/graphics/Bitmap;

    .line 31
    .line 32
    const-string v1, "from sendDefaultCover"

    .line 33
    .line 34
    invoke-direct {p0, v0, v1, p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->sendCoverMsgWithBmp(Landroid/graphics/Bitmap;Ljava/lang/String;LZ6/q;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method private synthetic lambda$startCoverRequestListener$4()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "Device requested cover (CMD 0x20000000)"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mHandler:Landroid/os/Handler;

    .line 9
    .line 10
    const/16 v1, 0x70

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private static synthetic lambda$startTransferImage$7([B)J
    .locals 2

    .line 1
    array-length p0, p0

    .line 2
    int-to-long v0, p0

    .line 3
    return-wide v0
.end method

.method private logCoverTransferComplete(II)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "cover transfer complete, elapsedMs="

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 14
    .line 15
    .line 16
    move-result-wide v2

    .line 17
    iget-wide v4, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverTransferStartedMs:J

    .line 18
    .line 19
    sub-long/2addr v2, v4

    .line 20
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v2, ", bytes="

    .line 24
    .line 25
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-wide v2, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverTransferBytes:J

    .line 29
    .line 30
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v2, ", packets="

    .line 34
    .line 35
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget v2, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverTransferPackets:I

    .line 39
    .line 40
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v2, ", format="

    .line 44
    .line 45
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string p2, ", epoch="

    .line 52
    .line 53
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    const-string p1, ", readyToCompleteMs="

    .line 60
    .line 61
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 65
    .line 66
    .line 67
    move-result-wide p1

    .line 68
    iget-wide v2, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverReadyStartedMs:J

    .line 69
    .line 70
    sub-long/2addr p1, v2

    .line 71
    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    const-string p1, ", playbackToCompleteMs="

    .line 75
    .line 76
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 80
    .line 81
    .line 82
    move-result-wide p1

    .line 83
    iget-wide v2, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverPlaybackStartedMs:J

    .line 84
    .line 85
    sub-long/2addr p1, v2

    .line 86
    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    return-void
.end method

.method public static synthetic m(Lcom/auraudio/music/Presenter/UsbHidHelper;IILandroid/graphics/Bitmap;LZ6/q;Ljava/lang/String;Lo5/a;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, Lcom/auraudio/music/Presenter/UsbHidHelper;->lambda$retryCoverWithConservativeTiming$8(IILandroid/graphics/Bitmap;LZ6/q;Ljava/lang/String;Lo5/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private notifyOnUsbPrepared()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->onUsbPreparedListener:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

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
    check-cast v1, Lcom/hiby/music/sdk/MediaPlayer$OnUsbPreparedListener;

    .line 18
    .line 19
    invoke-interface {v1}, Lcom/hiby/music/sdk/MediaPlayer$OnUsbPreparedListener;->onUsbPrepared()V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method

.method private onUsbHidInitFinish()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "*** onUsbHidInitFinish gqz"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, LZ6/n;->R0()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mHandler:Landroid/os/Handler;

    .line 19
    .line 20
    const/16 v1, 0x69

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->getProtocolVer()V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method private registerExternalLyricEnable()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->receiver:Landroid/content/BroadcastReceiver;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Lcom/auraudio/music/Presenter/UsbHidHelper$5;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/UsbHidHelper$5;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->receiver:Landroid/content/BroadcastReceiver;

    .line 12
    .line 13
    new-instance v0, Landroid/content/IntentFilter;

    .line 14
    .line 15
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 16
    .line 17
    .line 18
    const-string v1, "action_external_lyric"

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const-string v1, "action_update_cover"

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-static {v1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    iget-object v2, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->receiver:Landroid/content/BroadcastReceiver;

    .line 37
    .line 38
    invoke-virtual {v1, v2, v0}, LK0/a;->c(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method private registerUsbDeviceReceiver()V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/IntentFilter;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "android.hardware.usb.action.USB_DEVICE_ATTACHED"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v1, "android.hardware.usb.action.USB_DEVICE_DETACHED"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    iget-object v2, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->usbDeviceReceiver:Landroid/content/BroadcastReceiver;

    .line 21
    .line 22
    invoke-static {v1, v2, v0}, Lcom/hiby/music/sdk/Util;->registerReceiver(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method private declared-synchronized resetSjpgTransfer()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x0

    .line 3
    :try_start_0
    iput-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->sjpg:Lcom/auraudio/music/tools/Sjpg;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->sjpgIdx:I

    .line 7
    .line 8
    iget v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->sjpgChainGen:I

    .line 9
    .line 10
    add-int/lit8 v0, v0, 0x1

    .line 11
    .line 12
    iput v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->sjpgChainGen:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    .line 14
    monitor-exit p0

    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    monitor-exit p0

    .line 18
    throw v0
.end method

.method private declared-synchronized resetSjpgTransferIfCurrent(I)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->sjpgChainGen:I

    .line 3
    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->resetSjpgTransfer()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :catchall_0
    move-exception p1

    .line 11
    goto :goto_1

    .line 12
    :cond_0
    :goto_0
    monitor-exit p0

    .line 13
    return-void

    .line 14
    :goto_1
    monitor-exit p0

    .line 15
    throw p1
.end method

.method private retryCoverWithConservativeTiming(Lo5/a;Landroid/graphics/Bitmap;LZ6/q;IILjava/lang/String;)Z
    .locals 11

    .line 1
    move-object v8, p0

    .line 2
    move-object/from16 v6, p6

    .line 3
    .line 4
    iget v0, v8, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverPlaybackEpoch:I

    .line 5
    .line 6
    move v2, p4

    .line 7
    if-ne v2, v0, :cond_1

    .line 8
    .line 9
    iget v0, v8, Lcom/auraudio/music/Presenter/UsbHidHelper;->sjpgChainGen:I

    .line 10
    .line 11
    move/from16 v3, p5

    .line 12
    .line 13
    if-ne v3, v0, :cond_1

    .line 14
    .line 15
    const-string v0, "cancelled by newer generation"

    .line 16
    .line 17
    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    const-string v0, "queue cleared"

    .line 24
    .line 25
    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_1

    .line 30
    .line 31
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, LZ6/n;->N1()Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-nez v0, :cond_0

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    iget-object v9, v8, Lcom/auraudio/music/Presenter/UsbHidHelper;->mHandler:Landroid/os/Handler;

    .line 43
    .line 44
    new-instance v10, Lcom/auraudio/music/Presenter/p5;

    .line 45
    .line 46
    move-object v0, v10

    .line 47
    move-object v1, p0

    .line 48
    move v2, p4

    .line 49
    move/from16 v3, p5

    .line 50
    .line 51
    move-object v4, p2

    .line 52
    move-object v5, p3

    .line 53
    move-object/from16 v6, p6

    .line 54
    .line 55
    move-object v7, p1

    .line 56
    invoke-direct/range {v0 .. v7}, Lcom/auraudio/music/Presenter/p5;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper;IILandroid/graphics/Bitmap;LZ6/q;Ljava/lang/String;Lo5/a;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v9, v10}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 60
    .line 61
    .line 62
    const/4 v0, 0x1

    .line 63
    return v0

    .line 64
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 65
    return v0
.end method

.method private scheduleCurrentCover(Lo5/a;Landroid/graphics/Bitmap;LZ6/q;I)V
    .locals 8

    .line 1
    iget v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverPlaybackEpoch:I

    .line 2
    .line 3
    if-ne p4, v0, :cond_2

    .line 4
    .line 5
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, LZ6/n;->Q0()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    iput-wide v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverReadyStartedMs:J

    .line 21
    .line 22
    new-instance v0, Lcom/auraudio/music/Presenter/u5;

    .line 23
    .line 24
    move-object v2, v0

    .line 25
    move-object v3, p0

    .line 26
    move v4, p4

    .line 27
    move-object v5, p3

    .line 28
    move-object v6, p1

    .line 29
    move-object v7, p2

    .line 30
    invoke-direct/range {v2 .. v7}, Lcom/auraudio/music/Presenter/u5;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper;ILZ6/q;Lo5/a;Landroid/graphics/Bitmap;)V

    .line 31
    .line 32
    .line 33
    iput-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->pendingCoverStart:Ljava/lang/Runnable;

    .line 34
    .line 35
    iget-boolean p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverCancelComplete:Z

    .line 36
    .line 37
    if-eqz p1, :cond_1

    .line 38
    .line 39
    const/4 p1, 0x0

    .line 40
    iput-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->pendingCoverStart:Ljava/lang/Runnable;

    .line 41
    .line 42
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mHandler:Landroid/os/Handler;

    .line 43
    .line 44
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->getStartTransferDelay()J

    .line 45
    .line 46
    .line 47
    move-result-wide p2

    .line 48
    invoke-virtual {p1, v0, p2, p3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 49
    .line 50
    .line 51
    :cond_1
    return-void

    .line 52
    :cond_2
    :goto_0
    if-eqz p3, :cond_3

    .line 53
    .line 54
    const-string p1, "cancelled by newer generation"

    .line 55
    .line 56
    invoke-interface {p3, p1}, LZ6/q;->onFaild(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    :cond_3
    return-void
.end method

.method private sendCoverMsgWithBmp(Landroid/graphics/Bitmap;Ljava/lang/String;LZ6/q;)V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v1, 0x6c

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Landroid/os/Bundle;

    .line 10
    .line 11
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v2, "tag"

    .line 15
    .line 16
    invoke-virtual {v1, v2, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/os/Message;->setData(Landroid/os/Bundle;)V

    .line 20
    .line 21
    .line 22
    new-instance p2, Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;

    .line 23
    .line 24
    iget v6, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverPlaybackEpoch:I

    .line 25
    .line 26
    iget-object v7, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverPlaybackAudio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 27
    .line 28
    const/4 v8, 0x0

    .line 29
    move-object v3, p2

    .line 30
    move-object v4, p1

    .line 31
    move-object v5, p3

    .line 32
    invoke-direct/range {v3 .. v8}, Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;-><init>(Landroid/graphics/Bitmap;LZ6/q;ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/Presenter/UsbHidHelper$1;)V

    .line 33
    .line 34
    .line 35
    iput-object p2, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 36
    .line 37
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mHandler:Landroid/os/Handler;

    .line 38
    .line 39
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method private sendEmptyMsgWithTag(ILjava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    new-instance v0, Landroid/os/Bundle;

    .line 8
    .line 9
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v1, "tag"

    .line 13
    .line 14
    invoke-virtual {v0, v1, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/os/Message;->setData(Landroid/os/Bundle;)V

    .line 18
    .line 19
    .line 20
    iget-object p2, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mHandler:Landroid/os/Handler;

    .line 21
    .line 22
    invoke-virtual {p2, p1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method private sendNotificationCover(Z)V
    .locals 8

    .line 1
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LZ6/n;->R0()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_9

    .line 10
    .line 11
    invoke-virtual {v0}, LZ6/n;->M0()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_9

    .line 16
    .line 17
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const/4 v2, 0x1

    .line 26
    const-string v3, "usbhid_cover_enable"

    .line 27
    .line 28
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_9

    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mSongInfoSupoorts:Lo5/a;

    .line 35
    .line 36
    if-eqz v0, :cond_9

    .line 37
    .line 38
    invoke-virtual {v0}, Lo5/a;->o()Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-nez v0, :cond_0

    .line 43
    .line 44
    goto/16 :goto_3

    .line 45
    .line 46
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-static {}, LJ4/p;->s()LJ4/p;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {v1, v0}, LJ4/p;->C(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)LJ4/q$c;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    if-eqz v0, :cond_3

    .line 63
    .line 64
    if-nez v2, :cond_3

    .line 65
    .line 66
    iget-object v2, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverPlaybackAudio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 67
    .line 68
    if-eq v2, v0, :cond_1

    .line 69
    .line 70
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->beginCoverPlayback(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 71
    .line 72
    .line 73
    :cond_1
    iget-object v2, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    .line 74
    .line 75
    new-instance v3, Ljava/lang/StringBuilder;

    .line 76
    .line 77
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 78
    .line 79
    .line 80
    const-string v4, "wait notification cover, song="

    .line 81
    .line 82
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    if-eqz p1, :cond_2

    .line 100
    .line 101
    invoke-virtual {v1, v0}, LJ4/p;->c0(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 102
    .line 103
    .line 104
    :cond_2
    return-void

    .line 105
    :cond_3
    if-nez v2, :cond_4

    .line 106
    .line 107
    const-wide/16 v3, 0x0

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_4
    invoke-virtual {v2}, LJ4/q$c;->e()J

    .line 111
    .line 112
    .line 113
    move-result-wide v3

    .line 114
    :goto_0
    if-nez p1, :cond_5

    .line 115
    .line 116
    iget-object v5, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverPlaybackAudio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 117
    .line 118
    if-ne v5, v0, :cond_5

    .line 119
    .line 120
    iget-wide v5, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->scheduledNotificationCoverRevision:J

    .line 121
    .line 122
    cmp-long v7, v5, v3

    .line 123
    .line 124
    if-nez v7, :cond_5

    .line 125
    .line 126
    return-void

    .line 127
    :cond_5
    if-nez v2, :cond_6

    .line 128
    .line 129
    invoke-virtual {v1}, LJ4/p;->p()Landroid/graphics/Bitmap;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    goto :goto_1

    .line 134
    :cond_6
    invoke-virtual {v2}, LJ4/q$c;->d()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    check-cast v1, Landroid/graphics/Bitmap;

    .line 139
    .line 140
    :goto_1
    if-eqz v1, :cond_9

    .line 141
    .line 142
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 143
    .line 144
    .line 145
    move-result v2

    .line 146
    if-eqz v2, :cond_7

    .line 147
    .line 148
    goto :goto_3

    .line 149
    :cond_7
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->beginCoverPlayback(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 150
    .line 151
    .line 152
    iput-wide v3, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->scheduledNotificationCoverRevision:J

    .line 153
    .line 154
    iput-object v1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mCover:Landroid/graphics/Bitmap;

    .line 155
    .line 156
    iget-object v2, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    .line 157
    .line 158
    new-instance v5, Ljava/lang/StringBuilder;

    .line 159
    .line 160
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 161
    .line 162
    .line 163
    const-string v6, "send notification cover, song="

    .line 164
    .line 165
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    if-nez v0, :cond_8

    .line 169
    .line 170
    const-string v0, "none"

    .line 171
    .line 172
    goto :goto_2

    .line 173
    :cond_8
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    :goto_2
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 178
    .line 179
    .line 180
    const-string v0, ", revision="

    .line 181
    .line 182
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    invoke-virtual {v5, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    const-string v0, ", force="

    .line 189
    .line 190
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 191
    .line 192
    .line 193
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 194
    .line 195
    .line 196
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    invoke-static {v2, p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    const-string p1, "from notification final cover"

    .line 204
    .line 205
    const/4 v0, 0x0

    .line 206
    invoke-direct {p0, v1, p1, v0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->sendCoverMsgWithBmp(Landroid/graphics/Bitmap;Ljava/lang/String;LZ6/q;)V

    .line 207
    .line 208
    .line 209
    :cond_9
    :goto_3
    return-void
.end method

.method private setCover(Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;)V
    .locals 4

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;->access$3000(Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    new-instance v1, Lcom/auraudio/music/Presenter/UsbHidHelper$17;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1, v0}, Lcom/auraudio/music/Presenter/UsbHidHelper$17;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper;Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;I)V

    .line 8
    .line 9
    .line 10
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v2}, LZ6/n;->R0()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-nez v2, :cond_0

    .line 19
    .line 20
    const-string p1, "device not verified"

    .line 21
    .line 22
    invoke-interface {v1, p1}, LZ6/q;->onFaild(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    iget v2, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverPlaybackEpoch:I

    .line 27
    .line 28
    if-ne v0, v2, :cond_6

    .line 29
    .line 30
    invoke-static {p1}, Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;->access$3400(Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    if-eq v2, v3, :cond_1

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_1
    iget-object v2, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mSongInfoSupoorts:Lo5/a;

    .line 46
    .line 47
    if-eqz v2, :cond_5

    .line 48
    .line 49
    invoke-virtual {v2}, Lo5/a;->o()Z

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    if-nez v3, :cond_2

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_2
    invoke-static {p1}, Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;->access$3500(Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;)Landroid/graphics/Bitmap;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    if-eqz v3, :cond_4

    .line 61
    .line 62
    invoke-static {p1}, Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;->access$3500(Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;)Landroid/graphics/Bitmap;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    if-eqz v3, :cond_3

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_3
    invoke-static {p1}, Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;->access$3500(Lcom/auraudio/music/Presenter/UsbHidHelper$CoverTransferRequest;)Landroid/graphics/Bitmap;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-direct {p0, v2, p1, v1, v0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->scheduleCurrentCover(Lo5/a;Landroid/graphics/Bitmap;LZ6/q;I)V

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :cond_4
    :goto_0
    const-string p1, "cover unavailable"

    .line 82
    .line 83
    invoke-interface {v1, p1}, LZ6/q;->onFaild(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :cond_5
    :goto_1
    const-string p1, "cover support unavailable"

    .line 88
    .line 89
    invoke-interface {v1, p1}, LZ6/q;->onFaild(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    return-void

    .line 93
    :cond_6
    :goto_2
    const-string p1, "cancelled by newer generation"

    .line 94
    .line 95
    invoke-interface {v1, p1}, LZ6/q;->onFaild(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    return-void
.end method

.method private setSongInfoBySupports(Lo5/a;Z)V
    .locals 8

    .line 1
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LZ6/n;->R0()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    if-nez p1, :cond_1

    .line 13
    .line 14
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    .line 15
    .line 16
    const-string p2, "SongInfoSupports is null"

    .line 17
    .line 18
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mSongInfoSupoorts:Lo5/a;

    .line 23
    .line 24
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    if-nez v0, :cond_2

    .line 33
    .line 34
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    .line 35
    .line 36
    const-string p2, "player is null"

    .line 37
    .line 38
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_2
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    if-nez v0, :cond_3

    .line 47
    .line 48
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    .line 49
    .line 50
    const-string p2, "audio is null"

    .line 51
    .line 52
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_3
    new-instance v1, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 57
    .line 58
    const/4 v2, 0x1

    .line 59
    invoke-direct {v1, v0, v2}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Z)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1}, Lo5/a;->p()Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->isUsbHidSupportPosition:Z

    .line 67
    .line 68
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mHandler:Landroid/os/Handler;

    .line 69
    .line 70
    const/16 v3, 0x65

    .line 71
    .line 72
    invoke-virtual {v0, v3}, Landroid/os/Handler;->removeMessages(I)V

    .line 73
    .line 74
    .line 75
    iget-boolean v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->isUsbHidSupportPosition:Z

    .line 76
    .line 77
    if-eqz v0, :cond_4

    .line 78
    .line 79
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mHandler:Landroid/os/Handler;

    .line 80
    .line 81
    invoke-virtual {v0, v3}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 82
    .line 83
    .line 84
    :cond_4
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 85
    .line 86
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    const/4 v3, 0x0

    .line 91
    const/4 v4, 0x2

    .line 92
    if-nez v0, :cond_7

    .line 93
    .line 94
    invoke-virtual {p1}, Lo5/a;->e()I

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-ne v0, v2, :cond_6

    .line 99
    .line 100
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 101
    .line 102
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->isEnableExternalLyric()Z

    .line 103
    .line 104
    .line 105
    move-result v5

    .line 106
    if-eqz v5, :cond_5

    .line 107
    .line 108
    new-instance v5, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 111
    .line 112
    .line 113
    iget-object v6, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 114
    .line 115
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    const-string v6, " - "

    .line 119
    .line 120
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    :cond_5
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 131
    .line 132
    .line 133
    move-result-object v5

    .line 134
    new-instance v6, Lcom/auraudio/music/Presenter/UsbHidHelper$13;

    .line 135
    .line 136
    invoke-direct {v6, p0, v1}, Lcom/auraudio/music/Presenter/UsbHidHelper$13;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper;Lcom/auraudio/music/smartplayer/model/ItemModel;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v5, v0, v6}, LZ6/n;->B1(Ljava/lang/String;LZ6/q;)V

    .line 140
    .line 141
    .line 142
    goto :goto_0

    .line 143
    :cond_6
    invoke-virtual {p1}, Lo5/a;->e()I

    .line 144
    .line 145
    .line 146
    move-result v0

    .line 147
    if-ne v0, v4, :cond_7

    .line 148
    .line 149
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 150
    .line 151
    invoke-direct {p0, v3, v0, p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->setSongInfoImage(ILjava/lang/String;Lo5/a;)V

    .line 152
    .line 153
    .line 154
    :cond_7
    :goto_0
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 155
    .line 156
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 157
    .line 158
    .line 159
    move-result v0

    .line 160
    if-nez v0, :cond_a

    .line 161
    .line 162
    invoke-virtual {p1}, Lo5/a;->m()I

    .line 163
    .line 164
    .line 165
    move-result v0

    .line 166
    if-ne v0, v2, :cond_9

    .line 167
    .line 168
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 169
    .line 170
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 171
    .line 172
    .line 173
    move-result v0

    .line 174
    if-nez v0, :cond_9

    .line 175
    .line 176
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 177
    .line 178
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->isEnableExternalLyric()Z

    .line 179
    .line 180
    .line 181
    move-result v5

    .line 182
    if-eqz v5, :cond_8

    .line 183
    .line 184
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->curLyric:Ljava/lang/String;

    .line 185
    .line 186
    :cond_8
    iget-object v5, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    .line 187
    .line 188
    new-instance v6, Ljava/lang/StringBuilder;

    .line 189
    .line 190
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 191
    .line 192
    .line 193
    const-string v7, "setSongTitle: "

    .line 194
    .line 195
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 199
    .line 200
    .line 201
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v6

    .line 205
    invoke-static {v5, v6}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 209
    .line 210
    .line 211
    move-result-object v5

    .line 212
    new-instance v6, Lcom/auraudio/music/Presenter/UsbHidHelper$14;

    .line 213
    .line 214
    invoke-direct {v6, p0, v1}, Lcom/auraudio/music/Presenter/UsbHidHelper$14;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper;Lcom/auraudio/music/smartplayer/model/ItemModel;)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {v5, v0, v6}, LZ6/n;->D1(Ljava/lang/String;LZ6/q;)V

    .line 218
    .line 219
    .line 220
    goto :goto_1

    .line 221
    :cond_9
    invoke-virtual {p1}, Lo5/a;->m()I

    .line 222
    .line 223
    .line 224
    move-result v0

    .line 225
    if-ne v0, v4, :cond_a

    .line 226
    .line 227
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 228
    .line 229
    invoke-direct {p0, v2, v0, p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->setSongInfoImage(ILjava/lang/String;Lo5/a;)V

    .line 230
    .line 231
    .line 232
    :cond_a
    :goto_1
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mAlbum:Ljava/lang/String;

    .line 233
    .line 234
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 235
    .line 236
    .line 237
    move-result v0

    .line 238
    if-nez v0, :cond_c

    .line 239
    .line 240
    invoke-virtual {p1}, Lo5/a;->b()I

    .line 241
    .line 242
    .line 243
    move-result v0

    .line 244
    if-ne v0, v2, :cond_b

    .line 245
    .line 246
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mAlbum:Ljava/lang/String;

    .line 247
    .line 248
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 249
    .line 250
    .line 251
    move-result v0

    .line 252
    if-nez v0, :cond_b

    .line 253
    .line 254
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    iget-object v2, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mAlbum:Ljava/lang/String;

    .line 259
    .line 260
    new-instance v4, Lcom/auraudio/music/Presenter/UsbHidHelper$15;

    .line 261
    .line 262
    invoke-direct {v4, p0, v1}, Lcom/auraudio/music/Presenter/UsbHidHelper$15;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper;Lcom/auraudio/music/smartplayer/model/ItemModel;)V

    .line 263
    .line 264
    .line 265
    invoke-virtual {v0, v2, v4}, LZ6/n;->A1(Ljava/lang/String;LZ6/q;)V

    .line 266
    .line 267
    .line 268
    goto :goto_2

    .line 269
    :cond_b
    invoke-virtual {p1}, Lo5/a;->b()I

    .line 270
    .line 271
    .line 272
    move-result v0

    .line 273
    if-ne v0, v4, :cond_c

    .line 274
    .line 275
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mAlbum:Ljava/lang/String;

    .line 276
    .line 277
    invoke-direct {p0, v4, v0, p1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->setSongInfoImage(ILjava/lang/String;Lo5/a;)V

    .line 278
    .line 279
    .line 280
    :cond_c
    :goto_2
    invoke-virtual {p1}, Lo5/a;->o()Z

    .line 281
    .line 282
    .line 283
    move-result p1

    .line 284
    if-eqz p1, :cond_d

    .line 285
    .line 286
    if-eqz p2, :cond_d

    .line 287
    .line 288
    invoke-direct {p0, v3}, Lcom/auraudio/music/Presenter/UsbHidHelper;->sendNotificationCover(Z)V

    .line 289
    .line 290
    .line 291
    :cond_d
    return-void
.end method

.method private setSongInfoImage(ILjava/lang/String;Lo5/a;)V
    .locals 3

    .line 1
    if-nez p3, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    .line 4
    .line 5
    const-string v1, "setSongInfoImage supports == null"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    if-nez p3, :cond_1

    .line 11
    .line 12
    iget-object p3, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mSongInfoSupoorts:Lo5/a;

    .line 13
    .line 14
    :cond_1
    if-nez p3, :cond_2

    .line 15
    .line 16
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    .line 17
    .line 18
    const-string p2, "setSongInfoImage info == null"

    .line 19
    .line 20
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_2
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->endCoverTransfer()V

    .line 25
    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    if-eqz p1, :cond_5

    .line 29
    .line 30
    const/4 v1, 0x1

    .line 31
    if-eq p1, v1, :cond_4

    .line 32
    .line 33
    const/4 v1, 0x2

    .line 34
    if-eq p1, v1, :cond_3

    .line 35
    .line 36
    const/4 p3, 0x0

    .line 37
    const/4 v1, 0x0

    .line 38
    goto :goto_0

    .line 39
    :cond_3
    invoke-virtual {p3}, Lo5/a;->c()I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    invoke-virtual {p3}, Lo5/a;->a()I

    .line 44
    .line 45
    .line 46
    move-result p3

    .line 47
    goto :goto_0

    .line 48
    :cond_4
    invoke-virtual {p3}, Lo5/a;->n()I

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    invoke-virtual {p3}, Lo5/a;->l()I

    .line 53
    .line 54
    .line 55
    move-result p3

    .line 56
    goto :goto_0

    .line 57
    :cond_5
    invoke-virtual {p3}, Lo5/a;->f()I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    invoke-virtual {p3}, Lo5/a;->d()I

    .line 62
    .line 63
    .line 64
    move-result p3

    .line 65
    :goto_0
    if-lez v1, :cond_6

    .line 66
    .line 67
    if-lez p3, :cond_6

    .line 68
    .line 69
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-static {v2, p2, v1, p3}, Lcom/auraudio/music/tools/BitmapUtils;->createTextBitmap(Landroid/content/Context;Ljava/lang/String;II)Landroid/graphics/Bitmap;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    goto :goto_1

    .line 78
    :cond_6
    const/4 p2, 0x0

    .line 79
    :goto_1
    sget-object p3, Landroid/graphics/Bitmap$CompressFormat;->JPEG:Landroid/graphics/Bitmap$CompressFormat;

    .line 80
    .line 81
    invoke-static {p2, p3}, Lcom/auraudio/music/tools/BitmapUtils;->getBytesFromBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap$CompressFormat;)[B

    .line 82
    .line 83
    .line 84
    move-result-object p2

    .line 85
    array-length p3, p2

    .line 86
    if-nez p3, :cond_7

    .line 87
    .line 88
    return-void

    .line 89
    :cond_7
    iget-object p3, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    .line 90
    .line 91
    new-instance v1, Ljava/lang/StringBuilder;

    .line 92
    .line 93
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 94
    .line 95
    .line 96
    const-string v2, "setSongInfoImage coverData="

    .line 97
    .line 98
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    const/4 v2, 0x6

    .line 102
    invoke-static {p2, v0, v2}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    invoke-static {v2}, Lcom/hiby/music/sdk/util/ByteUtil;->bytes2HexStr([B)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    const-string v2, ", coverSize="

    .line 114
    .line 115
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    array-length v2, p2

    .line 119
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    invoke-static {p3, v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 130
    .line 131
    .line 132
    move-result-object p3

    .line 133
    new-instance v1, Lcom/auraudio/music/Presenter/UsbHidHelper$19;

    .line 134
    .line 135
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/UsbHidHelper$19;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {p3, p1, v0, p2, v1}, LZ6/n;->J1(II[BLZ6/d;)V

    .line 139
    .line 140
    .line 141
    return-void
.end method

.method private setSongInfoWithoutCover()V
    .locals 3

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "needCover"

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mHandler:Landroid/os/Handler;

    .line 13
    .line 14
    invoke-virtual {v1}, Landroid/os/Handler;->obtainMessage()Landroid/os/Message;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const/16 v2, 0x6a

    .line 19
    .line 20
    iput v2, v1, Landroid/os/Message;->what:I

    .line 21
    .line 22
    invoke-virtual {v1, v0}, Landroid/os/Message;->setData(Landroid/os/Bundle;)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mHandler:Landroid/os/Handler;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method private startCoverRequestListener()V
    .locals 2

    .line 1
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/Presenter/s5;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/s5;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, LZ6/n;->setOnCoverRequestListener(LZ6/n$V;)V

    .line 11
    .line 12
    .line 13
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, LZ6/n;->G1()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method private startTransferImage(Lo5/a;Landroid/graphics/Bitmap;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0, v1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->startTransferImage(Lo5/a;Landroid/graphics/Bitmap;LZ6/q;Z)V

    return-void
.end method

.method private startTransferImage(Lo5/a;Landroid/graphics/Bitmap;LZ6/q;)V
    .locals 1

    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p0, p1, p2, p3, v0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->startTransferImage(Lo5/a;Landroid/graphics/Bitmap;LZ6/q;Z)V

    return-void
.end method

.method private startTransferImage(Lo5/a;Landroid/graphics/Bitmap;LZ6/q;Z)V
    .locals 6

    .line 57
    iget v5, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->sjpgChainGen:I

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move v4, p4

    invoke-direct/range {v0 .. v5}, Lcom/auraudio/music/Presenter/UsbHidHelper;->startTransferImage(Lo5/a;Landroid/graphics/Bitmap;LZ6/q;ZI)V

    return-void
.end method

.method private startTransferImage(Lo5/a;Landroid/graphics/Bitmap;LZ6/q;ZI)V
    .locals 23

    .line 5
    move-object/from16 v12, p0

    move-object/from16 v7, p3

    move/from16 v0, p5

    if-eqz p4, :cond_0

    .line 6
    iget v1, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->sjpgChainGen:I

    if-eq v0, v1, :cond_0

    .line 7
    iget-object v1, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "startTransferImage continuation superseded, chainGen:"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ", current:"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v0, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->sjpgChainGen:I

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_0
    if-eqz p4, :cond_3

    .line 8
    iget-object v0, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->sjpg:Lcom/auraudio/music/tools/Sjpg;

    if-nez v0, :cond_3

    .line 9
    iget-object v3, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->mCover:Landroid/graphics/Bitmap;

    if-nez v3, :cond_2

    .line 10
    iget-object v0, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    const-string v1, "startTransferImage continuation lost sjpg and no cached cover"

    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    if-eqz v7, :cond_1

    .line 11
    const-string v0, "cover chain lost, no cached cover"

    invoke-interface {v7, v0}, LZ6/q;->onFaild(Ljava/lang/String;)V

    :cond_1
    return-void

    .line 12
    :cond_2
    iget-object v0, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    const-string v1, "startTransferImage continuation lost sjpg, restart chain from cached cover"

    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v5, 0x0

    .line 13
    iget v6, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->sjpgChainGen:I

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v4, p3

    invoke-direct/range {v1 .. v6}, Lcom/auraudio/music/Presenter/UsbHidHelper;->startTransferImage(Lo5/a;Landroid/graphics/Bitmap;LZ6/q;ZI)V

    return-void

    :cond_3
    const/4 v0, 0x0

    if-nez p4, :cond_5

    .line 14
    invoke-direct/range {p0 .. p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->resetSjpgTransfer()V

    .line 15
    iget v1, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverTransferTimingEpoch:I

    iget v2, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverPlaybackEpoch:I

    if-eq v1, v2, :cond_4

    .line 16
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v1

    iput-wide v1, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverTransferStartedMs:J

    .line 17
    iget v1, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverPlaybackEpoch:I

    iput v1, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverTransferTimingEpoch:I

    :cond_4
    const-wide/16 v1, 0x0

    .line 18
    iput-wide v1, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverTransferBytes:J

    .line 19
    iput v0, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverTransferPackets:I

    .line 20
    :cond_5
    iget v3, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->sjpgChainGen:I

    .line 21
    invoke-virtual/range {p1 .. p1}, Lo5/a;->i()I

    move-result v1

    .line 22
    invoke-virtual/range {p1 .. p1}, Lo5/a;->g()I

    move-result v2

    if-lez v1, :cond_19

    if-gtz v2, :cond_6

    goto/16 :goto_b

    :cond_6
    const/4 v4, 0x6

    if-eqz p4, :cond_7

    .line 23
    iget-object v5, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->sjpg:Lcom/auraudio/music/tools/Sjpg;

    if-eqz v5, :cond_7

    invoke-virtual/range {p1 .. p1}, Lo5/a;->h()I

    move-result v5

    if-ne v5, v4, :cond_7

    move-object/from16 v11, p2

    goto :goto_0

    :cond_7
    move-object/from16 v5, p2

    .line 24
    invoke-static {v5, v1, v2}, Lcom/auraudio/music/tools/BitmapUtils;->scaleBitmap(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;

    move-result-object v1

    move-object v11, v1

    .line 25
    :goto_0
    invoke-virtual/range {p1 .. p1}, Lo5/a;->h()I

    move-result v1

    const/4 v2, 0x2

    const/4 v5, 0x1

    if-eq v1, v2, :cond_f

    const/4 v6, 0x3

    if-eq v1, v6, :cond_e

    const/4 v6, 0x4

    if-eq v1, v6, :cond_c

    const/4 v6, 0x5

    if-eq v1, v6, :cond_c

    if-eq v1, v4, :cond_9

    .line 26
    iget-object v0, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "startTransferImage unsupported cover type: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {p1 .. p1}, Lo5/a;->h()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    if-eqz v7, :cond_8

    .line 27
    const-string v0, "unsupported cover format"

    invoke-interface {v7, v0}, LZ6/q;->onFaild(Ljava/lang/String;)V

    :cond_8
    return-void

    .line 28
    :cond_9
    iget-object v1, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->sjpg:Lcom/auraudio/music/tools/Sjpg;

    if-nez v1, :cond_b

    .line 29
    :try_start_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v8

    iput-wide v8, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->s:J

    const/16 v1, 0x8

    const/16 v6, 0x5a

    .line 30
    invoke-static {v11, v1, v6}, Lcom/auraudio/music/tools/Sjpg;->fromBitmap(Landroid/graphics/Bitmap;II)Lcom/auraudio/music/tools/Sjpg;

    move-result-object v1

    iput-object v1, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->sjpg:Lcom/auraudio/music/tools/Sjpg;

    .line 31
    iput v0, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->sjpgIdx:I

    .line 32
    iget-object v1, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "cover totalSize:"

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v8, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->sjpg:Lcom/auraudio/music/tools/Sjpg;

    invoke-virtual {v8}, Lcom/auraudio/music/tools/Sjpg;->getFrames()Ljava/util/List;

    move-result-object v8

    invoke-static {v8}, Lcom/android/hidden/pass/i;->a(Ljava/util/List;)Ljava/util/stream/Stream;

    move-result-object v8

    new-instance v9, Lcom/auraudio/music/Presenter/z5;

    invoke-direct {v9}, Lcom/auraudio/music/Presenter/z5;-><init>()V

    invoke-static {v8, v9}, Lcom/auraudio/music/Presenter/n5;->a(Ljava/util/stream/Stream;Ljava/util/function/ToLongFunction;)Ljava/util/stream/LongStream;

    move-result-object v8

    invoke-static {v8}, Lcom/auraudio/music/Presenter/o5;->a(Ljava/util/stream/LongStream;)J

    move-result-wide v8

    invoke-virtual {v6, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v8, ", sjpg.frames:"

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v8, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->sjpg:Lcom/auraudio/music/tools/Sjpg;

    invoke-virtual {v8}, Lcom/auraudio/music/tools/Sjpg;->getFrameCount()I

    move-result v8

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v1, v6}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v0

    .line 33
    invoke-direct/range {p0 .. p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->resetSjpgTransfer()V

    .line 34
    iget-object v1, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "startTransferImage create sjpg failed: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    if-eqz v7, :cond_a

    .line 35
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v7, v0}, LZ6/q;->onFaild(Ljava/lang/String;)V

    :cond_a
    return-void

    .line 36
    :cond_b
    :goto_1
    iget-object v1, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->sjpg:Lcom/auraudio/music/tools/Sjpg;

    iget v6, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->sjpgIdx:I

    invoke-virtual {v1, v6}, Lcom/auraudio/music/tools/Sjpg;->getFrame(I)[B

    move-result-object v1

    move-object v15, v1

    const/16 v16, 0x2

    goto :goto_2

    .line 37
    :cond_c
    iget-object v0, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "startTransferImage unsupported BMP cover type: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {p1 .. p1}, Lo5/a;->h()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    if-eqz v7, :cond_d

    .line 38
    const-string v0, "unsupported BMP cover format"

    invoke-interface {v7, v0}, LZ6/q;->onFaild(Ljava/lang/String;)V

    :cond_d
    return-void

    .line 39
    :cond_e
    sget-object v1, Landroid/graphics/Bitmap$CompressFormat;->PNG:Landroid/graphics/Bitmap$CompressFormat;

    invoke-static {v11, v1}, Lcom/auraudio/music/tools/BitmapUtils;->getBytesFromBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap$CompressFormat;)[B

    move-result-object v1

    move-object v15, v1

    const/16 v16, 0x1

    goto :goto_2

    .line 40
    :cond_f
    invoke-static {v11}, Lcom/auraudio/music/tools/UsbCoverEncoder;->encodeJpeg(Landroid/graphics/Bitmap;)[B

    move-result-object v1

    move-object v15, v1

    const/16 v16, 0x0

    .line 41
    :goto_2
    array-length v1, v15

    if-nez v1, :cond_11

    if-eqz v7, :cond_10

    .line 42
    const-string v0, "cover data is empty"

    invoke-interface {v7, v0}, LZ6/q;->onFaild(Ljava/lang/String;)V

    :cond_10
    return-void

    .line 43
    :cond_11
    iget-object v1, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "setCover coverData="

    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v15, v0, v4}, Ljava/util/Arrays;->copyOfRange([BII)[B

    move-result-object v6

    invoke-static {v6}, Lcom/hiby/music/sdk/util/ByteUtil;->bytes2HexStr([B)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, ", coverSize="

    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    array-length v6, v15

    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 44
    invoke-virtual/range {p1 .. p1}, Lo5/a;->h()I

    move-result v1

    if-ne v1, v4, :cond_12

    iget-object v1, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->sjpg:Lcom/auraudio/music/tools/Sjpg;

    if-eqz v1, :cond_12

    const/4 v4, 0x1

    goto :goto_3

    :cond_12
    const/4 v4, 0x0

    :goto_3
    if-eqz v4, :cond_13

    .line 45
    iget v1, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->sjpgIdx:I

    add-int/2addr v1, v5

    move/from16 v20, v1

    goto :goto_4

    :cond_13
    const/16 v20, 0x0

    :goto_4
    if-eqz v4, :cond_14

    .line 46
    iget-object v1, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->sjpg:Lcom/auraudio/music/tools/Sjpg;

    invoke-virtual {v1}, Lcom/auraudio/music/tools/Sjpg;->getFrameCount()I

    move-result v1

    move/from16 v21, v1

    goto :goto_5

    :cond_14
    const/16 v21, 0x0

    :goto_5
    if-eqz v4, :cond_15

    .line 47
    iget v1, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->sjpgIdx:I

    iget-object v2, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->sjpg:Lcom/auraudio/music/tools/Sjpg;

    invoke-virtual {v2}, Lcom/auraudio/music/tools/Sjpg;->getFrameHeight()I

    move-result v2

    mul-int v1, v1, v2

    move/from16 v17, v1

    goto :goto_6

    :cond_15
    const/16 v17, 0x0

    :goto_6
    if-eqz v4, :cond_16

    .line 48
    iget-object v1, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->sjpg:Lcom/auraudio/music/tools/Sjpg;

    invoke-virtual {v1}, Lcom/auraudio/music/tools/Sjpg;->getWidth()I

    move-result v1

    move/from16 v18, v1

    goto :goto_7

    :cond_16
    const/16 v18, 0x0

    :goto_7
    if-eqz v4, :cond_17

    .line 49
    iget-object v0, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->sjpg:Lcom/auraudio/music/tools/Sjpg;

    invoke-virtual {v0}, Lcom/auraudio/music/tools/Sjpg;->getHeight()I

    move-result v0

    move/from16 v19, v0

    goto :goto_8

    :cond_17
    const/16 v19, 0x0

    :goto_8
    if-eqz v4, :cond_18

    .line 50
    iget-object v0, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->sjpg:Lcom/auraudio/music/tools/Sjpg;

    :goto_9
    move-object v10, v0

    goto :goto_a

    :cond_18
    const/4 v0, 0x0

    goto :goto_9

    .line 51
    :goto_a
    iget v8, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverPlaybackEpoch:I

    .line 52
    iget-wide v0, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverTransferBytes:J

    array-length v2, v15

    int-to-long v5, v2

    add-long/2addr v0, v5

    iput-wide v0, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverTransferBytes:J

    .line 53
    iget v0, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverTransferPackets:I

    array-length v1, v15

    add-int/lit8 v1, v1, 0x33

    div-int/lit8 v1, v1, 0x34

    add-int/2addr v0, v1

    iput v0, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->coverTransferPackets:I

    .line 54
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    move-result-object v13

    new-instance v22, Lcom/auraudio/music/Presenter/UsbHidHelper$18;

    move-object/from16 v1, v22

    move-object/from16 v2, p0

    move/from16 v5, v21

    move-object/from16 v6, p1

    move-object/from16 v7, p3

    move/from16 v9, v16

    invoke-direct/range {v1 .. v11}, Lcom/auraudio/music/Presenter/UsbHidHelper$18;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper;IZILo5/a;LZ6/q;IILcom/auraudio/music/tools/Sjpg;Landroid/graphics/Bitmap;)V

    const/4 v14, 0x3

    move-object v1, v15

    move/from16 v15, v16

    move-object/from16 v16, v1

    invoke-virtual/range {v13 .. v22}, LZ6/n;->H1(II[BIIIIILZ6/d;)V

    return-void

    .line 55
    :cond_19
    :goto_b
    iget-object v0, v12, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "startTransferImage invalid cover size: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, "x"

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    if-eqz v7, :cond_1a

    .line 56
    const-string v0, "invalid cover size"

    invoke-interface {v7, v0}, LZ6/q;->onFaild(Ljava/lang/String;)V

    :cond_1a
    return-void
.end method

.method private declared-synchronized unInit()V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    iget-object v1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mHandler:Landroid/os/Handler;

    .line 7
    .line 8
    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    if-ne v0, v1, :cond_0

    .line 13
    .line 14
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->invalidateCoverPlayback()V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception v0

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mHandler:Landroid/os/Handler;

    .line 21
    .line 22
    new-instance v1, Lcom/auraudio/music/Presenter/x5;

    .line 23
    .line 24
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/x5;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 28
    .line 29
    .line 30
    :goto_0
    iget-boolean v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->isInitialized:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    .line 32
    if-nez v0, :cond_1

    .line 33
    .line 34
    monitor-exit p0

    .line 35
    return-void

    .line 36
    :cond_1
    const/4 v0, 0x0

    .line 37
    :try_start_1
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->isInitialized:Z

    .line 38
    .line 39
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    const/4 v2, 0x0

    .line 44
    invoke-virtual {v1, v2}, Lcom/hiby/music/sdk/MediaPlayer;->setOnUsbPreparedListener(Lcom/hiby/music/sdk/MediaPlayer$OnUsbPreparedListener;)V

    .line 45
    .line 46
    .line 47
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v1, p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->unregisterStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 52
    .line 53
    .line 54
    invoke-static {}, LN6/S;->p()LN6/S;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {v1, p0}, LN6/S;->removeOnLyricDataListener(LN6/S$d;)V

    .line 59
    .line 60
    .line 61
    iget-object v1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->receiver:Landroid/content/BroadcastReceiver;

    .line 62
    .line 63
    if-nez v1, :cond_2

    .line 64
    .line 65
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-static {v1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    iget-object v3, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->receiver:Landroid/content/BroadcastReceiver;

    .line 74
    .line 75
    invoke-virtual {v1, v3}, LK0/a;->f(Landroid/content/BroadcastReceiver;)V

    .line 76
    .line 77
    .line 78
    :cond_2
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-virtual {v1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    iget-object v3, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->reinitUsbHidDevicesRunnable:Ljava/lang/Runnable;

    .line 87
    .line 88
    invoke-virtual {v1, v3}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 89
    .line 90
    .line 91
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-virtual {v1}, LZ6/n;->K1()V

    .line 96
    .line 97
    .line 98
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    invoke-virtual {v1}, LZ6/n;->onUsbdDeviceDetached()V

    .line 103
    .line 104
    .line 105
    iput-object v2, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mUsbHidDeviceManager:LZ6/n;

    .line 106
    .line 107
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->isUsbHidSupportPosition:Z

    .line 108
    .line 109
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mPubKeys:Ljava/util/Map;

    .line 110
    .line 111
    invoke-interface {v0}, Ljava/util/Map;->clear()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 112
    .line 113
    .line 114
    monitor-exit p0

    .line 115
    return-void

    .line 116
    :goto_1
    monitor-exit p0

    .line 117
    throw v0
.end method

.method private updateMetadata(Landroid/media/MediaMetadata;)Landroid/media/MediaMetadata;
    .locals 3

    .line 1
    new-instance v0, Landroid/media/MediaMetadata$Builder;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Landroid/media/MediaMetadata$Builder;-><init>(Landroid/media/MediaMetadata;)V

    .line 4
    .line 5
    .line 6
    const-string v1, "android.media.metadata.TITLE"

    .line 7
    .line 8
    iget-object v2, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->curLyric:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Landroid/media/MediaMetadata$Builder;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/media/MediaMetadata$Builder;

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    .line 24
    .line 25
    const-string v1, "player is null"

    .line 26
    .line 27
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    return-object p1

    .line 31
    :cond_0
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    if-nez v1, :cond_1

    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    .line 38
    .line 39
    const-string v1, "audio is null"

    .line 40
    .line 41
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    return-object p1

    .line 45
    :cond_1
    new-instance p1, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 46
    .line 47
    const/4 v2, 0x1

    .line 48
    invoke-direct {p1, v1, v2}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Z)V

    .line 49
    .line 50
    .line 51
    new-instance v1, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 54
    .line 55
    .line 56
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 57
    .line 58
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    const-string v2, " - "

    .line 62
    .line 63
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 67
    .line 68
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    const-string v1, "android.media.metadata.ARTIST"

    .line 76
    .line 77
    invoke-virtual {v0, v1, p1}, Landroid/media/MediaMetadata$Builder;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/media/MediaMetadata$Builder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0}, Landroid/media/MediaMetadata$Builder;->build()Landroid/media/MediaMetadata;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    return-object p1
.end method

.method private updateMusicInfo()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "updateMusicInfo"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, LZ6/n;->R0()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mSongInfoSupoorts:Lo5/a;

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->setSongInfoBySupports(Lo5/a;Z)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method private updateProgress()V
    .locals 4

    .line 1
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LZ6/n;->R0()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-boolean v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->isUsbHidSupportPosition:Z

    .line 13
    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mHandler:Landroid/os/Handler;

    .line 17
    .line 18
    const/16 v1, 0x65

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 21
    .line 22
    .line 23
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->isPlaying()Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-nez v2, :cond_1

    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mHandler:Landroid/os/Handler;

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_1
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPosition()I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentAudioDuration()I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    new-instance v3, Lcom/auraudio/music/Presenter/UsbHidHelper$16;

    .line 56
    .line 57
    invoke-direct {v3, p0}, Lcom/auraudio/music/Presenter/UsbHidHelper$16;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1, v2, v0, v3}, LZ6/n;->y1(IILZ6/q;)V

    .line 61
    .line 62
    .line 63
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->doUpdateLyricsLoop()V

    .line 64
    .line 65
    .line 66
    :cond_2
    return-void
.end method

.method private updateUsbHidMessage()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/Presenter/B5;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/B5;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    iget-boolean v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->firstUpdateHid:Z

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->firstUpdateHid:Z

    .line 18
    .line 19
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->notifyOnUsbPrepared()V

    .line 20
    .line 21
    .line 22
    invoke-static {}, LZ6/n;->x0()LZ6/n;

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
    invoke-virtual {v0, v1}, LZ6/n;->K0(Landroid/content/Context;)LZ6/n;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iput-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mUsbHidDeviceManager:LZ6/n;

    .line 35
    .line 36
    invoke-virtual {v0}, LZ6/n;->Q0()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->onUsbHidInitFinish()V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_1
    const/4 v0, 0x1

    .line 47
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->firstUpdateHid:Z

    .line 48
    .line 49
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iget-object v1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->reinitUsbHidDevicesRunnable:Ljava/lang/Runnable;

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 60
    .line 61
    .line 62
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    iget-object v1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->reinitUsbHidDevicesRunnable:Ljava/lang/Runnable;

    .line 71
    .line 72
    const-wide/16 v2, 0x7d0

    .line 73
    .line 74
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 75
    .line 76
    .line 77
    return-void
.end method

.method private verify()V
    .locals 3

    .line 1
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, LZ6/n;->q0()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {p0, v1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->getPubKey(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    new-instance v2, Lcom/auraudio/music/Presenter/UsbHidHelper$11;

    .line 18
    .line 19
    invoke-direct {v2, p0}, Lcom/auraudio/music/Presenter/UsbHidHelper$11;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1, v2}, LZ6/n;->Y(Ljava/lang/String;LZ6/d;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public addOnUsbPreparedListener(Lcom/hiby/music/sdk/MediaPlayer$OnUsbPreparedListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->onUsbPreparedListener:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->onUsbPreparedListener:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public addUsbHidStateListener(Lcom/auraudio/music/Presenter/UsbHidHelper$UsbHidStateListener;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mUsbHidStateListeners:Ljava/util/Map;

    .line 5
    .line 6
    invoke-interface {v0, p1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public changeToNone()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "### changeToNone gqz"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const v1, 0x7f130386

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->curLyric:Ljava/lang/String;

    .line 20
    .line 21
    new-instance v0, Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->songLrcs:Ljava/util/List;

    .line 27
    .line 28
    return-void
.end method

.method public close()V
    .locals 1

    .line 1
    const-string v0, "close()"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->unInit()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public getPubKey(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mPubKeys:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    return-object p1
.end method

.method public onAudioComplete(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    return-void
.end method

.method public onAudioStarted(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v1, "onAudioStarted: "

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mHandler:Landroid/os/Handler;

    .line 24
    .line 25
    new-instance v0, Lcom/auraudio/music/Presenter/v5;

    .line 26
    .line 27
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/Presenter/v5;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mHandler:Landroid/os/Handler;

    .line 34
    .line 35
    new-instance p2, Lcom/auraudio/music/Presenter/w5;

    .line 36
    .line 37
    invoke-direct {p2, p0}, Lcom/auraudio/music/Presenter/w5;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper;)V

    .line 38
    .line 39
    .line 40
    const-wide/16 v0, 0x32

    .line 41
    .line 42
    invoke-virtual {p1, p2, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->startLyricLoop()V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public onChanged(Ljava/lang/String;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "### onChanged gqz lrc:"

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const/16 v3, 0x32

    .line 18
    .line 19
    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    const/4 v3, 0x0

    .line 24
    invoke-virtual {p1, v3, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string p1, " ..."

    .line 32
    .line 33
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-static {}, LN6/S;->p()LN6/S;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {p1}, LN6/S;->q()Ljava/util/List;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    iput-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->songLrcs:Ljava/util/List;

    .line 52
    .line 53
    iget-boolean p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->isStartLyricLoopFromExtOn:Z

    .line 54
    .line 55
    if-eqz p1, :cond_0

    .line 56
    .line 57
    iput-boolean v3, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->isStartLyricLoopFromExtOn:Z

    .line 58
    .line 59
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->doUpdateLyrics()V

    .line 60
    .line 61
    .line 62
    :cond_0
    return-void
.end method

.method public onCoverAvailable(Lcom/auraudio/music/smartplayer/player/IPlayer;Landroid/graphics/Bitmap;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v1, "onCoverAvailable: "

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public onError(Lcom/auraudio/music/smartplayer/player/IPlayer;I)V
    .locals 0

    return-void
.end method

.method public onLoadFinish(Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "### onLoadFinish gqz isCompleted:"

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->AUTO_MATCH:Ljava/lang/String;

    .line 28
    .line 29
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    const/4 v3, 0x2

    .line 34
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-nez p1, :cond_2

    .line 39
    .line 40
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->canMatch(I)Z

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    if-eqz p1, :cond_2

    .line 45
    .line 46
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    if-nez p1, :cond_0

    .line 59
    .line 60
    return-void

    .line 61
    :cond_0
    new-instance v0, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 62
    .line 63
    const/4 v1, 0x1

    .line 64
    invoke-direct {v0, p1, v1}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Z)V

    .line 65
    .line 66
    .line 67
    invoke-static {v0}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 72
    .line 73
    invoke-static {v0}, LO5/f;->b(Ljava/lang/String;)Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-nez v0, :cond_2

    .line 78
    .line 79
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    if-eqz v0, :cond_1

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_1
    invoke-static {}, LN6/S;->p()LN6/S;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {v0, p1}, LN6/S;->B(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    .line 95
    .line 96
    .line 97
    nop

    .line 98
    :cond_2
    :goto_0
    return-void
.end method

.method public onLyricAvailable(Lcom/auraudio/music/smartplayer/player/IPlayer;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public onMetaAvailable(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v1, "onMetaAvailable: "

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public onPause(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->isPlaying()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    check-cast p1, Lcom/auraudio/music/smartplayer/player/LocalPlayer;

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->isDmcPlaying()Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-nez p1, :cond_0

    .line 26
    .line 27
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mHandler:Landroid/os/Handler;

    .line 28
    .line 29
    const/16 v0, 0x65

    .line 30
    .line 31
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->stopLyricLoop()V

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method

.method public onPlayModeChanged(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/PlayMode;)V
    .locals 0

    return-void
.end method

.method public onPreparing(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v0, Lcom/auraudio/music/Presenter/y5;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/Presenter/y5;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onRenderChange(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)V
    .locals 0

    return-void
.end method

.method public onResume(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v0, 0x65

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->startLyricLoop()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onStop(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->stopLyricLoop()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onUsbHidDeviceAttached(Landroid/hardware/usb/UsbDevice;)V
    .locals 0

    .line 1
    const-string p1, "onUsbHidDeviceAttached()"

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->init()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onUsbdDeviceDetached()V
    .locals 1

    .line 1
    const-string v0, "onUsbdDeviceDetached()"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->unInit()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public removeOnUsbPreparedListener(Lcom/hiby/music/sdk/MediaPlayer$OnUsbPreparedListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->onUsbPreparedListener:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public removeUsbHidStateListener(Lcom/auraudio/music/Presenter/UsbHidHelper$UsbHidStateListener;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mUsbHidStateListeners:Ljava/util/Map;

    .line 5
    .line 6
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public sendCurrentCover()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/Presenter/r5;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/r5;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public sendDefaultCover()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Presenter/UsbHidHelper;->sendDefaultCover(LZ6/q;)V

    return-void
.end method

.method public sendDefaultCover(LZ6/q;)V
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mHandler:Landroid/os/Handler;

    new-instance v1, Lcom/auraudio/music/Presenter/q5;

    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/q5;-><init>(Lcom/auraudio/music/Presenter/UsbHidHelper;LZ6/q;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public startLyricLoop()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "startLyricLoop: "

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mHandler:Landroid/os/Handler;

    .line 9
    .line 10
    const/16 v1, 0x6d

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public stopLyricLoop()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "stopLyricLoop: "

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/Presenter/UsbHidHelper;->mHandler:Landroid/os/Handler;

    .line 9
    .line 10
    const/16 v1, 0x6d

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
