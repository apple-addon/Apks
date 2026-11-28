.class public Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;
.super Lcom/auraudio/music/Presenter/AudioFragmentPresenter;
.source "SourceFile"

# interfaces
.implements Lt5/l;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$MediaProviderCallback;,
        Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$MyPositionChanagedListener;,
        Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;,
        Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;,
        Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RxPlayModeUtils;,
        Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$FavCallback;,
        Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayModeChangedinterfance;
    }
.end annotation


# static fields
.field private static final USB_HID_VERIFY_MAX_RETRY_COUNT:I = 0x5

.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field private final MESSAGE_UPDATE_PROGRESS:I

.field private TAG:Ljava/lang/String;

.field private final getUsbHidVersionRunnable:Ljava/lang/Runnable;

.field private isFavoriteDispose:Loa/c;

.field private mBitRate:J

.field mBlurCover:Landroid/graphics/Bitmap;

.field private mBottomSheetDialog:Lcom/auraudio/music/widget/b;

.field private mDialog:LP6/A;

.field private mDisposable:Loa/c;

.field private mDuration:I

.field private mDurationB:Ljava/math/BigInteger;

.field private mHandler:Landroid/os/Handler;

.field private mIsCanUpdataProgress:Z

.field mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;",
            ">;"
        }
    .end annotation
.end field

.field private mMediaListOnChangedListener:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

.field mMediaProviderCallback:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$MediaProviderCallback;

.field mPeriod:J

.field mPlayerEventListener:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;

.field mPositionChangedListener:Lcom/hiby/music/sdk/SmartAv$SmartAvPositionChangedListener;

.field private mRequestBuilder:LI2/b;

.field private mRoonLisener:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;

.field private mSampleRate:J

.field private mSampleSize:I

.field private mSimpleTarget:Lcom/bumptech/glide/request/target/j;

.field private mStartPosition:I

.field private final mUpdateUsbHidUiRunnable:Ljava/lang/Runnable;

.field private final mUsbHidCallbackLock:Ljava/lang/Object;

.field private mUsbHidDeviceManager:LZ6/n;

.field private volatile mUsbHidUiActive:Z

.field private mUsbHidUiDestroyed:Z

.field private final mUsbHidUiHandler:Landroid/os/Handler;

.field private mUsbHidVerifyRetryCount:I

.field private final mUsbPreparedListener:Lcom/hiby/music/sdk/MediaPlayer$OnUsbPreparedListener;

.field mView:Lt5/l$a;

.field mWaitPlaySongListDialog:LP6/j2;

.field private mediaBrowser:Landroid/media/browse/MediaBrowser;

.field musicChangeLisener:Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;

.field private musicInfo:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

.field private final reinitUsbHidDevicesRunnable:Ljava/lang/Runnable;

.field private tag:Ljava/lang/String;

.field private final usbHiDDevicesConnectedLisenter:Lcom/hiby/music/sdk/UsbHiDDevicesConnectedLisenter;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "forward_backward"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->tag:Ljava/lang/String;

    .line 7
    .line 8
    const-string v0, "AudioPlayActivityPresenter->"

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->TAG:Ljava/lang/String;

    .line 11
    .line 12
    new-instance v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$MediaProviderCallback;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$MediaProviderCallback;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$1;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mMediaProviderCallback:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$MediaProviderCallback;

    .line 19
    .line 20
    new-instance v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$MyPositionChanagedListener;

    .line 21
    .line 22
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$MyPositionChanagedListener;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mPositionChangedListener:Lcom/hiby/music/sdk/SmartAv$SmartAvPositionChangedListener;

    .line 26
    .line 27
    new-instance v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;

    .line 28
    .line 29
    new-instance v2, Ljava/lang/ref/WeakReference;

    .line 30
    .line 31
    invoke-direct {v2, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    invoke-direct {v0, v2}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;-><init>(Ljava/lang/ref/WeakReference;)V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mRoonLisener:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;

    .line 38
    .line 39
    const/16 v0, 0x66

    .line 40
    .line 41
    iput v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->MESSAGE_UPDATE_PROGRESS:I

    .line 42
    .line 43
    const/4 v0, 0x0

    .line 44
    iput v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mSampleSize:I

    .line 45
    .line 46
    const-wide/16 v2, 0x0

    .line 47
    .line 48
    iput-wide v2, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mSampleRate:J

    .line 49
    .line 50
    iput-wide v2, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mBitRate:J

    .line 51
    .line 52
    iput v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mDuration:I

    .line 53
    .line 54
    new-instance v2, Ljava/math/BigInteger;

    .line 55
    .line 56
    const-string v3, "1"

    .line 57
    .line 58
    invoke-direct {v2, v3}, Ljava/math/BigInteger;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    iput-object v2, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mDurationB:Ljava/math/BigInteger;

    .line 62
    .line 63
    iput v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mStartPosition:I

    .line 64
    .line 65
    iput-object v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->isFavoriteDispose:Loa/c;

    .line 66
    .line 67
    new-instance v0, Landroid/os/Handler;

    .line 68
    .line 69
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 74
    .line 75
    .line 76
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mUsbHidUiHandler:Landroid/os/Handler;

    .line 77
    .line 78
    new-instance v0, Ljava/lang/Object;

    .line 79
    .line 80
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 81
    .line 82
    .line 83
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mUsbHidCallbackLock:Ljava/lang/Object;

    .line 84
    .line 85
    new-instance v0, Lcom/auraudio/music/Presenter/k0;

    .line 86
    .line 87
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/k0;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    .line 88
    .line 89
    .line 90
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mUsbPreparedListener:Lcom/hiby/music/sdk/MediaPlayer$OnUsbPreparedListener;

    .line 91
    .line 92
    new-instance v0, Lcom/auraudio/music/Presenter/l0;

    .line 93
    .line 94
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/l0;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    .line 95
    .line 96
    .line 97
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mUpdateUsbHidUiRunnable:Ljava/lang/Runnable;

    .line 98
    .line 99
    new-instance v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$6;

    .line 100
    .line 101
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$6;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    .line 102
    .line 103
    .line 104
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->usbHiDDevicesConnectedLisenter:Lcom/hiby/music/sdk/UsbHiDDevicesConnectedLisenter;

    .line 105
    .line 106
    new-instance v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$7;

    .line 107
    .line 108
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$7;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    .line 109
    .line 110
    .line 111
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->getUsbHidVersionRunnable:Ljava/lang/Runnable;

    .line 112
    .line 113
    new-instance v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$8;

    .line 114
    .line 115
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$8;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    .line 116
    .line 117
    .line 118
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->reinitUsbHidDevicesRunnable:Ljava/lang/Runnable;

    .line 119
    .line 120
    const-wide/16 v0, 0x1f4

    .line 121
    .line 122
    iput-wide v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mPeriod:J

    .line 123
    .line 124
    const/4 v0, 0x1

    .line 125
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mIsCanUpdataProgress:Z

    .line 126
    .line 127
    new-instance v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$11;

    .line 128
    .line 129
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$11;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;Landroid/os/Looper;)V

    .line 134
    .line 135
    .line 136
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mHandler:Landroid/os/Handler;

    .line 137
    .line 138
    return-void
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->updateProgress()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$102(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;Loa/c;)Loa/c;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mDisposable:Loa/c;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$1102(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;J)J
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mSampleRate:J

    .line 2
    .line 3
    return-wide p1
.end method

.method public static synthetic access$1202(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mSampleSize:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$1302(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;J)J
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mBitRate:J

    .line 2
    .line 3
    return-wide p1
.end method

.method public static synthetic access$1402(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mStartPosition:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$1500(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mDuration:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$1502(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mDuration:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$1602(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;Ljava/math/BigInteger;)Ljava/math/BigInteger;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mDurationB:Ljava/math/BigInteger;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$1702(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->musicInfo:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$1800(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->updateProgress(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1900(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->updateRoonProgress(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)Lcom/auraudio/music/widget/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mBottomSheetDialog:Lcom/auraudio/music/widget/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$2000(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->updateNo()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$2100(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->tag:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$2200(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->updateFavImage()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$300(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mUsbHidUiActive:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)LZ6/n;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mUsbHidDeviceManager:LZ6/n;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mUsbHidVerifyRetryCount:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$502(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mUsbHidVerifyRetryCount:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$508(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mUsbHidVerifyRetryCount:I

    .line 2
    .line 3
    add-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    iput v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mUsbHidVerifyRetryCount:I

    .line 6
    .line 7
    return v0
.end method

.method public static synthetic access$600(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$700(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$800(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->onUsbHidInitFinish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$900(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mUsbHidUiHandler:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method private addPlayEventListener()V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mPlayerEventListener:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;

    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mPlayerEventListener:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->registerStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mPlayerEventListener:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;

    .line 18
    .line 19
    invoke-static {v0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RxPlayModeUtils;->addPlayModeControl(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;)Lja/B;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    new-instance v1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$4;

    .line 40
    .line 41
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$4;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lja/I;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;Lcom/auraudio/music/tools/IsFavoriteEvent;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->lambda$updateFavImage$14(Lcom/auraudio/music/tools/IsFavoriteEvent;)V

    return-void
.end method

.method private checkLocalFavClick(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 2

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->isFavorite(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getFavPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->remove(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-interface {p1, v0}, Lt5/l$a;->N0(Z)V

    .line 22
    .line 23
    .line 24
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->resetFavData()V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 32
    .line 33
    const v0, 0x7f130588

    .line 34
    .line 35
    .line 36
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->getInstance()Lcom/auraudio/music/tools/AudioOptionTool;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 45
    .line 46
    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/tools/AudioOptionTool;->addSongToFav(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 50
    .line 51
    const/4 v0, 0x1

    .line 52
    invoke-interface {p1, v0}, Lt5/l$a;->N0(Z)V

    .line 53
    .line 54
    .line 55
    :goto_0
    return-void
.end method

.method private closePlayModelDialog()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mDialog:LP6/A;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mDialog:LP6/A;

    .line 12
    .line 13
    invoke-virtual {v0}, LP6/A;->dismiss()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public static synthetic d(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;Landroid/widget/LinearLayout;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->lambda$showOutputInfoDialogImpl$8(Landroid/widget/LinearLayout;)V

    return-void
.end method

.method public static synthetic e(Lja/D;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->lambda$updateFavImage$13(Lja/D;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->lambda$initWaitPlayDialogWhenIdle$0()V

    return-void
.end method

.method public static synthetic g(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->lambda$showOutputInfoDialogImpl$10()V

    return-void
.end method

.method private generateDetailView(Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;Landroid/widget/TextView;Landroid/widget/LinearLayout;)V
    .locals 6

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p1, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->detail:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const/4 v1, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-eqz v3, :cond_4

    .line 19
    .line 20
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    check-cast v3, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem$AudioUnitDetailItem;

    .line 25
    .line 26
    iget-object v4, v3, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem$AudioUnitDetailItem;->value:Ljava/lang/Object;

    .line 27
    .line 28
    instance-of v5, v4, Ljava/lang/String;

    .line 29
    .line 30
    if-eqz v5, :cond_3

    .line 31
    .line 32
    if-lez v2, :cond_1

    .line 33
    .line 34
    const-string v4, "<br>"

    .line 35
    .line 36
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    :cond_1
    iget-boolean v4, v3, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem$AudioUnitDetailItem;->nameVisible:Z

    .line 40
    .line 41
    if-eqz v4, :cond_2

    .line 42
    .line 43
    iget-object v4, v3, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem$AudioUnitDetailItem;->name:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string v4, ": "

    .line 49
    .line 50
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    :cond_2
    const-string v4, "<span style=\'color:grey\'>"

    .line 54
    .line 55
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget-object v3, v3, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem$AudioUnitDetailItem;->value:Ljava/lang/Object;

    .line 59
    .line 60
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v3, "</span>"

    .line 64
    .line 65
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    add-int/lit8 v2, v2, 0x1

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_3
    instance-of v3, v4, Lcom/auraudio/music/Presenter/AudioUnitProcessor$CustomValue;

    .line 72
    .line 73
    if-eqz v3, :cond_0

    .line 74
    .line 75
    check-cast v4, Lcom/auraudio/music/Presenter/AudioUnitProcessor$CustomValue;

    .line 76
    .line 77
    invoke-interface {v4}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$CustomValue;->valueView()Landroid/view/View;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    invoke-virtual {p3, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_4
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    if-nez p1, :cond_5

    .line 90
    .line 91
    const/16 v1, 0x8

    .line 92
    .line 93
    :cond_5
    invoke-virtual {p2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-static {p1}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 105
    .line 106
    .line 107
    return-void
.end method

.method private generateUI(Ljava/util/List;Landroid/view/ViewGroup;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;",
            ">;",
            "Landroid/view/ViewGroup;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    instance-of v0, v0, Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/tools/MmqStateTools;->getInstance()Lcom/auraudio/music/tools/MmqStateTools;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/tools/MmqStateTools;->currentMusicIsMMq()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-static {}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->getInstance()Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 22
    .line 23
    check-cast v1, Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/auraudio/music/Activity/AudioPlayActivity;->t4()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v0, v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->putMQAUnitItem(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 33
    .line 34
    .line 35
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const/4 v1, 0x0

    .line 40
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    if-eqz v2, :cond_5

    .line 45
    .line 46
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    check-cast v2, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 51
    .line 52
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    invoke-static {v3}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    const v4, 0x7f0d01d5

    .line 61
    .line 62
    .line 63
    const/4 v5, 0x0

    .line 64
    invoke-virtual {v3, v4, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    const v4, 0x7f0a08fb

    .line 69
    .line 70
    .line 71
    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    check-cast v4, Landroid/widget/TextView;

    .line 76
    .line 77
    iget-object v5, v2, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->title:Ljava/lang/String;

    .line 78
    .line 79
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 80
    .line 81
    .line 82
    const v4, 0x7f0a0441

    .line 83
    .line 84
    .line 85
    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    check-cast v4, Landroid/widget/ImageView;

    .line 90
    .line 91
    iget v5, v2, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->iconRes:I

    .line 92
    .line 93
    if-eqz v5, :cond_1

    .line 94
    .line 95
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 96
    .line 97
    .line 98
    move-result-object v5

    .line 99
    iget v6, v2, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->iconRes:I

    .line 100
    .line 101
    invoke-static {v5, v6}, LJ/d;->getDrawable(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 102
    .line 103
    .line 104
    move-result-object v5

    .line 105
    invoke-virtual {v4, v5}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 106
    .line 107
    .line 108
    iget-object v5, v2, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->title:Ljava/lang/String;

    .line 109
    .line 110
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 111
    .line 112
    .line 113
    move-result v5

    .line 114
    if-nez v5, :cond_1

    .line 115
    .line 116
    iget-object v5, v2, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->title:Ljava/lang/String;

    .line 117
    .line 118
    invoke-virtual {v4, v5}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 119
    .line 120
    .line 121
    :cond_1
    iget-object v5, v2, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->iconProcessor:Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem$IconProcessor;

    .line 122
    .line 123
    if-eqz v5, :cond_2

    .line 124
    .line 125
    invoke-interface {v5, v2, v4}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem$IconProcessor;->process(Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;Landroid/widget/ImageView;)V

    .line 126
    .line 127
    .line 128
    :cond_2
    new-instance v5, Lcom/auraudio/music/Presenter/p0;

    .line 129
    .line 130
    invoke-direct {v5, v2}, Lcom/auraudio/music/Presenter/p0;-><init>(Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v4, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 134
    .line 135
    .line 136
    const v4, 0x7f0a08d9

    .line 137
    .line 138
    .line 139
    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 140
    .line 141
    .line 142
    move-result-object v4

    .line 143
    check-cast v4, Landroid/widget/TextView;

    .line 144
    .line 145
    const v5, 0x7f0a04ca

    .line 146
    .line 147
    .line 148
    invoke-virtual {v3, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 149
    .line 150
    .line 151
    move-result-object v5

    .line 152
    check-cast v5, Landroid/widget/LinearLayout;

    .line 153
    .line 154
    const/4 v6, 0x4

    .line 155
    if-nez v1, :cond_3

    .line 156
    .line 157
    const v7, 0x7f0a09dc

    .line 158
    .line 159
    .line 160
    invoke-virtual {v3, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 161
    .line 162
    .line 163
    move-result-object v7

    .line 164
    invoke-virtual {v7, v6}, Landroid/view/View;->setVisibility(I)V

    .line 165
    .line 166
    .line 167
    goto :goto_1

    .line 168
    :cond_3
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 169
    .line 170
    .line 171
    move-result v7

    .line 172
    add-int/lit8 v7, v7, -0x1

    .line 173
    .line 174
    if-ne v1, v7, :cond_4

    .line 175
    .line 176
    const v7, 0x7f0a09d3

    .line 177
    .line 178
    .line 179
    invoke-virtual {v3, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 180
    .line 181
    .line 182
    move-result-object v7

    .line 183
    invoke-virtual {v7, v6}, Landroid/view/View;->setVisibility(I)V

    .line 184
    .line 185
    .line 186
    :cond_4
    :goto_1
    invoke-direct {p0, v2, v4, v5}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->generateDetailView(Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;Landroid/widget/TextView;Landroid/widget/LinearLayout;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {p2, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 190
    .line 191
    .line 192
    add-int/lit8 v1, v1, 0x1

    .line 193
    .line 194
    goto/16 :goto_0

    .line 195
    .line 196
    :cond_5
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 197
    .line 198
    instance-of p2, p1, Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 199
    .line 200
    if-eqz p2, :cond_6

    .line 201
    .line 202
    check-cast p1, Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 203
    .line 204
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/AudioPlayActivity;->d5()V

    .line 205
    .line 206
    .line 207
    :cond_6
    return-void
.end method

.method private getFragmentByPluginType(Ljava/lang/String;)Landroidx/fragment/app/Fragment;
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, -0x1

    .line 9
    sparse-switch v0, :sswitch_data_0

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :sswitch_0
    const-string v0, "plugin_lyric"

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v1, 0x3

    .line 23
    goto :goto_0

    .line 24
    :sswitch_1
    const-string v0, "plugin_audio_cover"

    .line 25
    .line 26
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-nez p1, :cond_1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 v1, 0x2

    .line 34
    goto :goto_0

    .line 35
    :sswitch_2
    const-string v0, "plugin_audio_info"

    .line 36
    .line 37
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-nez p1, :cond_2

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    const/4 v1, 0x1

    .line 45
    goto :goto_0

    .line 46
    :sswitch_3
    const-string v0, "plugin_manager"

    .line 47
    .line 48
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-nez p1, :cond_3

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_3
    const/4 v1, 0x0

    .line 56
    :goto_0
    packed-switch v1, :pswitch_data_0

    .line 57
    .line 58
    .line 59
    const/4 p1, 0x0

    .line 60
    goto :goto_1

    .line 61
    :pswitch_0
    new-instance p1, LM6/o;

    .line 62
    .line 63
    invoke-direct {p1}, LM6/o;-><init>()V

    .line 64
    .line 65
    .line 66
    goto :goto_1

    .line 67
    :pswitch_1
    new-instance p1, LM6/j;

    .line 68
    .line 69
    invoke-direct {p1}, LM6/j;-><init>()V

    .line 70
    .line 71
    .line 72
    goto :goto_1

    .line 73
    :pswitch_2
    new-instance p1, LM6/x;

    .line 74
    .line 75
    invoke-direct {p1}, LM6/x;-><init>()V

    .line 76
    .line 77
    .line 78
    goto :goto_1

    .line 79
    :pswitch_3
    new-instance p1, LM6/v;

    .line 80
    .line 81
    invoke-direct {p1}, LM6/v;-><init>()V

    .line 82
    .line 83
    .line 84
    :goto_1
    return-object p1

    .line 85
    :sswitch_data_0
    .sparse-switch
        -0x7d9cbd5f -> :sswitch_3
        0x24a3f003 -> :sswitch_2
        0x6f863302 -> :sswitch_1
        0x79dd0453 -> :sswitch_0
    .end sparse-switch

    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private getOnChangedListener()Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mMediaListOnChangedListener:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$17;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$17;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mMediaListOnChangedListener:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mMediaListOnChangedListener:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 13
    .line 14
    return-object v0
.end method

.method private getRequestBuilder()LI2/b;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mRequestBuilder:LI2/b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 6
    .line 7
    invoke-static {v0}, LI2/l;->I(Landroid/app/Activity;)LI2/q;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-class v1, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, LI2/q;->h(Ljava/lang/Class;)LI2/g;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, LI2/g;->K0()LI2/c;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, LI2/b;->g0()LI2/b;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sget-object v1, LO2/c;->e:LO2/c;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const/16 v1, 0x190

    .line 32
    .line 33
    invoke-virtual {v0, v1, v1}, LI2/b;->x0(II)LI2/b;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    new-instance v1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$13;

    .line 38
    .line 39
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$13;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v1}, LI2/b;->v0(Lh3/f;)LI2/b;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mRequestBuilder:LI2/b;

    .line 47
    .line 48
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mRequestBuilder:LI2/b;

    .line 49
    .line 50
    return-object v0
.end method

.method private getSimpleTarget()Lcom/bumptech/glide/request/target/j;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mSimpleTarget:Lcom/bumptech/glide/request/target/j;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$14;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$14;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mSimpleTarget:Lcom/bumptech/glide/request/target/j;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mSimpleTarget:Lcom/bumptech/glide/request/target/j;

    .line 13
    .line 14
    return-object v0
.end method

.method private getUsbHidVersion()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->getUsbHidVersionRunnable:Ljava/lang/Runnable;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mUsbHidVerifyRetryCount:I

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->getUsbHidVersionRunnable:Ljava/lang/Runnable;

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public static synthetic h(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->lambda$initWaitPlayDialogWhenIdle$1()Z

    move-result p0

    return p0
.end method

.method public static synthetic i(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->lambda$updateHibyLinkIcon$4()V

    return-void
.end method

.method private init()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->initWhenPlaying()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->updateDatas()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private initAudioUnitProcessor()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->getInstance()Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$19;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$19;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->setStringImpl(Lcom/auraudio/music/Presenter/AudioUnitProcessor$IString;)V

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->getInstance()Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$20;

    .line 18
    .line 19
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$20;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->setItemClickImpl(Lcom/auraudio/music/Presenter/AudioUnitProcessor$ItemClickFunc;)V

    .line 23
    .line 24
    .line 25
    invoke-static {}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->getInstance()Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    new-instance v1, Lcom/auraudio/music/Presenter/i0;

    .line 30
    .line 31
    invoke-direct {v1}, Lcom/auraudio/music/Presenter/i0;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->setCurrentPlayingAudioServiceNameImpl(Lcom/auraudio/music/Presenter/AudioUnitProcessor$ICurrentPlayingAudioServiceName;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method private initButtonSeekListener()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$16;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$16;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/broadcast/LineCtrl;->i(Lcom/auraudio/music/broadcast/LineCtrl$b;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private initFavListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getFavPlaylist()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 14
    .line 15
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->getOnChangedListener()Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->musicChangeLisener:Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;

    .line 23
    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    new-instance v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$18;

    .line 27
    .line 28
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$18;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->musicChangeLisener:Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;

    .line 32
    .line 33
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->musicChangeLisener:Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->setPlayMusicChangeLisener(Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;)V

    .line 40
    .line 41
    .line 42
    :cond_1
    return-void
.end method

.method private initMetaListener()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->getInstance()Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$2;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$2;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    .line 8
    .line 9
    .line 10
    const-string v2, "AudioPlayActivity"

    .line 11
    .line 12
    invoke-virtual {v0, v2, v1}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->setOnlineAudioMetaListener(Ljava/lang/String;Lcom/auraudio/music/helpers/OnlineAudioMetaHelper$OnlineAudioMetaListener;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private initWaitPlayDialogWhenIdle()V
    .locals 2

    .line 1
    :try_start_0
    invoke-static {}, Landroid/os/Looper;->prepare()V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    :catch_0
    invoke-static {}, Landroid/os/Looper;->myQueue()Landroid/os/MessageQueue;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    new-instance v1, Lcom/auraudio/music/Presenter/u0;

    .line 9
    .line 10
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/u0;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/os/MessageQueue;->addIdleHandler(Landroid/os/MessageQueue$IdleHandler;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method private initWhenPlaying()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->updateMusicInfoWhenMetaAuailable()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic j(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->lambda$showPlayModelDialog$12()V

    return-void
.end method

.method public static synthetic k(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;Landroid/widget/LinearLayout;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->lambda$showOutputInfoDialogImpl$6(Landroid/widget/LinearLayout;)V

    return-void
.end method

.method public static synthetic l(Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->lambda$generateUI$16(Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;Landroid/view/View;)V

    return-void
.end method

.method private static synthetic lambda$generateUI$16(Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->onClick()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$initAudioUnitProcessor$17()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_9

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getCookedAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    instance-of v1, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseCookedAudioInfo;

    .line 16
    .line 17
    const v2, 0x7f130553

    .line 18
    .line 19
    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    :try_start_0
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->uri()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const-string v1, "[common]http://"

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    invoke-static {}, Lcom/auraudio/music/tools/ResourcesUtil;->getInstance()Lcom/auraudio/music/tools/ResourcesUtil;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/ResourcesUtil;->getResources(Landroid/content/Context;)Landroid/content/res/Resources;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    return-object v0

    .line 53
    :catchall_0
    move-exception v0

    .line 54
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 55
    .line 56
    .line 57
    :cond_0
    const-string v0, "File"

    .line 58
    .line 59
    return-object v0

    .line 60
    :cond_1
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getCookedAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    instance-of v1, v1, Lcom/auraudio/music/smartplayer/online/sony/SonyCookedAudioInfo;

    .line 65
    .line 66
    if-eqz v1, :cond_2

    .line 67
    .line 68
    invoke-static {}, Lcom/auraudio/music/tools/ResourcesUtil;->getInstance()Lcom/auraudio/music/tools/ResourcesUtil;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/ResourcesUtil;->getResources(Landroid/content/Context;)Landroid/content/res/Resources;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    const v1, 0x7f130637

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    return-object v0

    .line 88
    :cond_2
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getCookedAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    instance-of v1, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingCookedAudioInfo;

    .line 93
    .line 94
    if-eqz v1, :cond_3

    .line 95
    .line 96
    invoke-static {}, Lcom/auraudio/music/tools/ResourcesUtil;->getInstance()Lcom/auraudio/music/tools/ResourcesUtil;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/ResourcesUtil;->getResources(Landroid/content/Context;)Landroid/content/res/Resources;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    const v1, 0x7f130315

    .line 109
    .line 110
    .line 111
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    return-object v0

    .line 116
    :cond_3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getCookedAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    instance-of v1, v1, Lcom/auraudio/music/smartplayer/online/tidal/TidalCookedAudioInfo;

    .line 121
    .line 122
    if-eqz v1, :cond_4

    .line 123
    .line 124
    invoke-static {}, Lcom/auraudio/music/tools/ResourcesUtil;->getInstance()Lcom/auraudio/music/tools/ResourcesUtil;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/ResourcesUtil;->getResources(Landroid/content/Context;)Landroid/content/res/Resources;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    const v1, 0x7f1306ce

    .line 137
    .line 138
    .line 139
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    return-object v0

    .line 144
    :cond_4
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getCookedAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    instance-of v1, v1, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzCookedAudioInfo;

    .line 149
    .line 150
    if-eqz v1, :cond_5

    .line 151
    .line 152
    invoke-static {}, Lcom/auraudio/music/tools/ResourcesUtil;->getInstance()Lcom/auraudio/music/tools/ResourcesUtil;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/ResourcesUtil;->getResources(Landroid/content/Context;)Landroid/content/res/Resources;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    const v1, 0x7f130559

    .line 165
    .line 166
    .line 167
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    return-object v0

    .line 172
    :cond_5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getCookedAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    instance-of v1, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkCookedAudioInfo;

    .line 177
    .line 178
    if-eqz v1, :cond_6

    .line 179
    .line 180
    invoke-static {}, Lcom/auraudio/music/tools/ResourcesUtil;->getInstance()Lcom/auraudio/music/tools/ResourcesUtil;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/ResourcesUtil;->getResources(Landroid/content/Context;)Landroid/content/res/Resources;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    const v1, 0x7f13010d

    .line 193
    .line 194
    .line 195
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    return-object v0

    .line 200
    :cond_6
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getCookedAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 201
    .line 202
    .line 203
    move-result-object v1

    .line 204
    instance-of v1, v1, Lcom/auraudio/music/smartplayer/online/stream/StreamCookedAudioInfo;

    .line 205
    .line 206
    if-eqz v1, :cond_7

    .line 207
    .line 208
    invoke-static {}, Lcom/auraudio/music/tools/ResourcesUtil;->getInstance()Lcom/auraudio/music/tools/ResourcesUtil;

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 213
    .line 214
    .line 215
    move-result-object v1

    .line 216
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/ResourcesUtil;->getResources(Landroid/content/Context;)Landroid/content/res/Resources;

    .line 217
    .line 218
    .line 219
    move-result-object v0

    .line 220
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    return-object v0

    .line 225
    :cond_7
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getCookedAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 226
    .line 227
    .line 228
    move-result-object v1

    .line 229
    instance-of v1, v1, Lcom/auraudio/music/smartplayer/online/onedrive/OneDriveCookedAudioInfo;

    .line 230
    .line 231
    if-eqz v1, :cond_8

    .line 232
    .line 233
    const-string v0, "OneDrive"

    .line 234
    .line 235
    return-object v0

    .line 236
    :cond_8
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getCookedAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 237
    .line 238
    .line 239
    move-result-object v0

    .line 240
    instance-of v0, v0, Lcom/auraudio/music/smartplayer/online/onlinesource/OnlineSourceCookedAudioInfo;

    .line 241
    .line 242
    if-eqz v0, :cond_9

    .line 243
    .line 244
    const-string v0, "Online"

    .line 245
    .line 246
    return-object v0

    .line 247
    :cond_9
    const-string v0, "Unknown"

    .line 248
    .line 249
    return-object v0
.end method

.method private synthetic lambda$initWaitPlayDialogWhenIdle$0()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->updateNo()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$initWaitPlayDialogWhenIdle$1()Z
    .locals 2

    .line 1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    const-string v1, "tag-n debug 5-19  ########### start init WaitPlayDialog ###########"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, LP6/j2;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 11
    .line 12
    invoke-direct {v0, v1, p0}, LP6/j2;-><init>(Landroid/content/Context;Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mWaitPlaySongListDialog:LP6/j2;

    .line 16
    .line 17
    new-instance v1, Lcom/auraudio/music/Presenter/x0;

    .line 18
    .line 19
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/x0;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, LP6/j2;->l(LP6/j2$f;)V

    .line 23
    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    return v0
.end method

.method private static synthetic lambda$onChangeSeekBarProgress$3(Ljava/lang/Object;)Ljava/lang/Integer;
    .locals 0

    .line 1
    check-cast p0, Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method private synthetic lambda$onClickSonglistButton$2()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->updateNo()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$onMmqStatusChanged$11(Landroid/widget/LinearLayout;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->getInstance()Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->getAudioUnitItems()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-direct {p0, v0, p1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->generateUI(Ljava/util/List;Landroid/view/ViewGroup;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private synthetic lambda$showOutputInfoDialogImpl$10()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/SmartAv;->dumpAudioUnit()[B

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 10
    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    invoke-virtual {v1}, Landroid/app/Activity;->isDestroyed()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 20
    .line 21
    invoke-virtual {v1}, Landroid/app/Activity;->isFinishing()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    :cond_0
    return-void

    .line 28
    :cond_1
    if-eqz v0, :cond_3

    .line 29
    .line 30
    new-instance v1, Ljava/lang/String;

    .line 31
    .line 32
    sget-object v2, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 33
    .line 34
    invoke-direct {v1, v0, v2}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 35
    .line 36
    .line 37
    invoke-static {v1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->parseAudioPath(Ljava/lang/String;)Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    if-nez v0, :cond_2

    .line 42
    .line 43
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 48
    .line 49
    const v2, 0x7f130539

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_2
    new-instance v1, Lcom/auraudio/music/Presenter/t0;

    .line 61
    .line 62
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/Presenter/t0;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;Ljava/util/List;)V

    .line 63
    .line 64
    .line 65
    invoke-static {v1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 66
    .line 67
    .line 68
    :cond_3
    return-void
.end method

.method private synthetic lambda$showOutputInfoDialogImpl$5(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mBottomSheetDialog:Lcom/auraudio/music/widget/b;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    :try_start_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 14
    .line 15
    new-instance v0, Lcom/auraudio/music/Presenter/j0;

    .line 16
    .line 17
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/j0;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 26
    .line 27
    .line 28
    :cond_0
    :goto_0
    return-void
.end method

.method private synthetic lambda$showOutputInfoDialogImpl$6(Landroid/widget/LinearLayout;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->getInstance()Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->getAudioUnitItems()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-direct {p0, v0, p1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->generateUI(Ljava/util/List;Landroid/view/ViewGroup;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private synthetic lambda$showOutputInfoDialogImpl$7(Landroid/widget/LinearLayout;Ljava/util/List;)V
    .locals 1

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    new-instance v0, Lcom/auraudio/music/Presenter/h0;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/Presenter/h0;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;Landroid/widget/LinearLayout;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p2, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private synthetic lambda$showOutputInfoDialogImpl$8(Landroid/widget/LinearLayout;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->getInstance()Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->getAudioUnitItems()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-direct {p0, v0, p1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->generateUI(Ljava/util/List;Landroid/view/ViewGroup;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private synthetic lambda$showOutputInfoDialogImpl$9(Ljava/util/List;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mBottomSheetDialog:Lcom/auraudio/music/widget/b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/widget/b;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 8
    .line 9
    invoke-direct {v0, v1}, Lcom/auraudio/music/widget/b;-><init>(Landroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mBottomSheetDialog:Lcom/auraudio/music/widget/b;

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const v1, 0x7f0d00b8

    .line 21
    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    invoke-virtual {v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mBottomSheetDialog:Lcom/auraudio/music/widget/b;

    .line 29
    .line 30
    invoke-virtual {v1, v0}, Lcom/google/android/material/bottomsheet/BottomSheetDialog;->setContentView(Landroid/view/View;)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mBottomSheetDialog:Lcom/auraudio/music/widget/b;

    .line 34
    .line 35
    new-instance v1, Lcom/auraudio/music/Presenter/q0;

    .line 36
    .line 37
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/q0;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v1}, Lcom/auraudio/music/widget/b;->setOnWindowFocusChangedListener(Lcom/auraudio/music/widget/b$a;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mBottomSheetDialog:Lcom/auraudio/music/widget/b;

    .line 44
    .line 45
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mBottomSheetDialog:Lcom/auraudio/music/widget/b;

    .line 49
    .line 50
    const v1, 0x7f0a04c3

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/x;->findViewById(I)Landroid/view/View;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    check-cast v0, Landroid/widget/LinearLayout;

    .line 58
    .line 59
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mBottomSheetDialog:Lcom/auraudio/music/widget/b;

    .line 60
    .line 61
    const v2, 0x7f0a08d3

    .line 62
    .line 63
    .line 64
    invoke-virtual {v1, v2}, Landroidx/appcompat/app/x;->findViewById(I)Landroid/view/View;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    check-cast v1, Landroid/widget/TextView;

    .line 69
    .line 70
    if-eqz v1, :cond_1

    .line 71
    .line 72
    const/16 v2, 0x8

    .line 73
    .line 74
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 75
    .line 76
    .line 77
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mBottomSheetDialog:Lcom/auraudio/music/widget/b;

    .line 78
    .line 79
    const v2, 0x7f0a0242

    .line 80
    .line 81
    .line 82
    invoke-virtual {v1, v2}, Landroidx/appcompat/app/x;->findViewById(I)Landroid/view/View;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    if-eqz v1, :cond_2

    .line 87
    .line 88
    const/4 v2, 0x0

    .line 89
    invoke-virtual {v1, v2}, Landroid/view/View;->setBackgroundColor(I)V

    .line 90
    .line 91
    .line 92
    :cond_2
    invoke-static {}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->getInstance()Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    new-instance v2, Lcom/auraudio/music/Presenter/r0;

    .line 97
    .line 98
    invoke-direct {v2, p0, v0}, Lcom/auraudio/music/Presenter/r0;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;Landroid/widget/LinearLayout;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v1, v2}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->setOnDataChangedListener(Lcom/auraudio/music/Presenter/AudioUnitProcessor$OnDataChangedListener;)V

    .line 102
    .line 103
    .line 104
    invoke-static {}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->getInstance()Lcom/auraudio/music/Presenter/AudioUnitProcessor;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    invoke-virtual {v1, v2, p1}, Lcom/auraudio/music/Presenter/AudioUnitProcessor;->process(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Ljava/util/List;)Z

    .line 117
    .line 118
    .line 119
    move-result p1

    .line 120
    if-eqz p1, :cond_3

    .line 121
    .line 122
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 123
    .line 124
    new-instance v1, Lcom/auraudio/music/Presenter/s0;

    .line 125
    .line 126
    invoke-direct {v1, p0, v0}, Lcom/auraudio/music/Presenter/s0;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;Landroid/widget/LinearLayout;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p1, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 130
    .line 131
    .line 132
    :cond_3
    return-void
.end method

.method private synthetic lambda$showPlayModelDialog$12()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mDialog:LP6/A;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mDialog:LP6/A;

    .line 20
    .line 21
    invoke-virtual {v0}, LP6/A;->dismiss()V

    .line 22
    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mDialog:LP6/A;

    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method private static synthetic lambda$updateFavImage$13(Lja/D;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->isFavorite()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    new-instance v1, Lcom/auraudio/music/tools/IsFavoriteEvent;

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-direct {v1, v0, v2}, Lcom/auraudio/music/tools/IsFavoriteEvent;-><init>(ZLcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {p0, v1}, Lja/k;->onNext(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    invoke-interface {p0}, Lja/k;->onComplete()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method private synthetic lambda$updateFavImage$14(Lcom/auraudio/music/tools/IsFavoriteEvent;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p1, Lcom/auraudio/music/tools/IsFavoriteEvent;->audioInfo:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    iget-boolean p1, p1, Lcom/auraudio/music/tools/IsFavoriteEvent;->isFavorite:Z

    .line 24
    .line 25
    invoke-interface {v0, p1}, Lt5/l$a;->N0(Z)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method private synthetic lambda$updateFavImage$15()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->isFavoriteDispose:Loa/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Loa/c;->isDisposed()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->isFavoriteDispose:Loa/c;

    .line 12
    .line 13
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->isFavoriteDispose:Loa/c;

    .line 18
    .line 19
    :cond_0
    new-instance v0, Lcom/auraudio/music/Presenter/v0;

    .line 20
    .line 21
    invoke-direct {v0}, Lcom/auraudio/music/Presenter/v0;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-static {v0}, Lja/B;->create(Lja/E;)Lja/B;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v0, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    new-instance v1, Lcom/auraudio/music/Presenter/w0;

    .line 45
    .line 46
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/w0;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->isFavoriteDispose:Loa/c;

    .line 54
    .line 55
    return-void
.end method

.method private synthetic lambda$updateHibyLinkIcon$4()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-interface {v0, v1}, Lt5/l$a;->K(Z)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static synthetic m(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->lambda$showOutputInfoDialogImpl$9(Ljava/util/List;)V

    return-void
.end method

.method public static synthetic n(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->lambda$updateFavImage$15()V

    return-void
.end method

.method public static synthetic o()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->lambda$initAudioUnitProcessor$17()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method private onActivityStartImpl()V
    .locals 8

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->init()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->startTimingUpdate()V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->updateHibyLinkIcon()V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->updateProgress()V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->updateNo()V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->addPlayEventListener()V

    .line 17
    .line 18
    .line 19
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->initButtonSeekListener()V

    .line 20
    .line 21
    .line 22
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    invoke-static {}, Lcom/hiby/music/roon/RoonServer;->getInstance()Lcom/hiby/music/roon/RoonServer;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Lcom/hiby/music/roon/RoonServer;->updataRoonMessage()V

    .line 37
    .line 38
    .line 39
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->initFavListener()V

    .line 40
    .line 41
    .line 42
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->registerEventBus()V

    .line 43
    .line 44
    .line 45
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mMediaProviderCallback:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$MediaProviderCallback;

    .line 50
    .line 51
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->registerMediaProviderEventListener(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;)V

    .line 52
    .line 53
    .line 54
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    if-nez v0, :cond_1

    .line 63
    .line 64
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->initMetaListener()V

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 69
    .line 70
    if-eqz v1, :cond_2

    .line 71
    .line 72
    check-cast v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    .line 73
    .line 74
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 75
    .line 76
    const/4 v2, 0x0

    .line 77
    invoke-interface {v1, v2}, Lt5/l$a;->M(Z)V

    .line 78
    .line 79
    .line 80
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 81
    .line 82
    iget-wide v2, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->sampleRate:J

    .line 83
    .line 84
    long-to-int v3, v2

    .line 85
    iget v2, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->sampleSize:I

    .line 86
    .line 87
    iget-object v4, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->size:Ljava/lang/Long;

    .line 88
    .line 89
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 90
    .line 91
    .line 92
    move-result-wide v4

    .line 93
    const-wide/16 v6, 0x8

    .line 94
    .line 95
    mul-long v4, v4, v6

    .line 96
    .line 97
    iget v0, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;->duration:I

    .line 98
    .line 99
    div-int/lit16 v0, v0, 0x3e8

    .line 100
    .line 101
    int-to-long v6, v0

    .line 102
    div-long/2addr v4, v6

    .line 103
    invoke-interface {v1, v3, v2, v4, v5}, Lt5/l$a;->L1(IIJ)V

    .line 104
    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_2
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    .line 108
    .line 109
    if-eqz v1, :cond_3

    .line 110
    .line 111
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->initMetaListener()V

    .line 112
    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    const-string v2, "[sony]"

    .line 120
    .line 121
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    if-eqz v1, :cond_4

    .line 126
    .line 127
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    sget-object v2, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_ID:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 132
    .line 133
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    check-cast v0, Ljava/lang/String;

    .line 138
    .line 139
    new-instance v2, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$1;

    .line 140
    .line 141
    invoke-direct {v2, p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$1;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v1, v0, v2}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->requestTrackInfo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V

    .line 145
    .line 146
    .line 147
    goto :goto_0

    .line 148
    :cond_4
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->initMetaListener()V

    .line 149
    .line 150
    .line 151
    :goto_0
    return-void
.end method

.method private onUsbHidInitFinish()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "*** onUsbHidInitFinish gqz"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/tencent/mm/opensdk/utils/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->getUsbHidVersion()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static synthetic p(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->lambda$showOutputInfoDialogImpl$5(Z)V

    return-void
.end method

.method public static synthetic q(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;Landroid/widget/LinearLayout;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->lambda$showOutputInfoDialogImpl$7(Landroid/widget/LinearLayout;Ljava/util/List;)V

    return-void
.end method

.method public static synthetic r(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->lambda$onClickSonglistButton$2()V

    return-void
.end method

.method private registerAll()V
    .locals 2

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
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mPositionChangedListener:Lcom/hiby/music/sdk/SmartAv$SmartAvPositionChangedListener;

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->registerPositionChangedListener(Lcom/hiby/music/sdk/SmartAv$SmartAvPositionChangedListener;)V

    .line 25
    .line 26
    .line 27
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsSupportRoonDevice()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    invoke-static {}, Lcom/hiby/music/roon/RoonServer;->getInstance()Lcom/hiby/music/roon/RoonServer;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mRoonLisener:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Lcom/hiby/music/roon/RoonServer;->registerRoonCallback(Lcom/hiby/music/roon/util/RoonOutPutCallBack;)V

    .line 40
    .line 41
    .line 42
    :cond_1
    return-void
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

.method private removePlayEventListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mPlayerEventListener:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mPlayerEventListener:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->unregisterStateListener(Lcom/auraudio/music/smartplayer/player/IPlayer$PlayerStateListener;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->cancel()V

    .line 16
    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mPlayerEventListener:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$PlayEventListener;

    .line 20
    .line 21
    return-void
.end method

.method private removeSeekEventListener()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->tag:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/broadcast/LineCtrl;->h(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic s(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->updateUsbHidMessageOnMain()V

    return-void
.end method

.method private showOutputInfoDialogImpl()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getInstance()Lcom/auraudio/music/dingfang/libdownload/core/Core;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/dingfang/libdownload/core/Core;->getExecutorSupplier()Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/dingfang/libdownload/core/ExecutorSupplier;->forBackgroundTasks()Ljava/util/concurrent/Executor;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Lcom/auraudio/music/Presenter/o0;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/o0;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private showPlayModelDialog(Ljava/lang/String;)V
    .locals 7

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->closePlayModelDialog()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mDialog:LP6/A;

    .line 5
    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    new-instance v0, LP6/A;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 11
    .line 12
    const v2, 0x7f140004

    .line 13
    .line 14
    .line 15
    const/16 v3, 0x63

    .line 16
    .line 17
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mDialog:LP6/A;

    .line 21
    .line 22
    :try_start_0
    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    const/16 v1, 0x8

    .line 29
    .line 30
    invoke-virtual {v0, v1, v1}, Landroid/view/Window;->setFlags(II)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catch_0
    move-exception v0

    .line 35
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mDialog:LP6/A;

    .line 39
    .line 40
    const v1, 0x7f0d00ef

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mDialog:LP6/A;

    .line 47
    .line 48
    const/4 v1, 0x1

    .line 49
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mDialog:LP6/A;

    .line 53
    .line 54
    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 59
    .line 60
    invoke-virtual {v1}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-interface {v1}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {v0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-virtual {v1}, Landroid/view/Display;->getHeight()I

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    int-to-double v3, v3

    .line 77
    const-wide v5, 0x3fb999999999999aL    # 0.1

    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    mul-double v3, v3, v5

    .line 83
    .line 84
    double-to-int v3, v3

    .line 85
    iput v3, v2, Landroid/view/WindowManager$LayoutParams;->height:I

    .line 86
    .line 87
    invoke-virtual {v1}, Landroid/view/Display;->getWidth()I

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    iput v1, v2, Landroid/view/WindowManager$LayoutParams;->width:I

    .line 92
    .line 93
    invoke-virtual {v0, v2}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    .line 94
    .line 95
    .line 96
    const/16 v1, 0x30

    .line 97
    .line 98
    invoke-virtual {v0, v1}, Landroid/view/Window;->setGravity(I)V

    .line 99
    .line 100
    .line 101
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mDialog:LP6/A;

    .line 102
    .line 103
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    const v1, 0x7f0a0956

    .line 108
    .line 109
    .line 110
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    check-cast v0, Landroid/widget/TextView;

    .line 115
    .line 116
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 117
    .line 118
    .line 119
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mDialog:LP6/A;

    .line 120
    .line 121
    invoke-virtual {p1}, LP6/A;->show()V

    .line 122
    .line 123
    .line 124
    invoke-static {}, Lcom/hiby/music/smartlink/util/NotifyProgressHandler;->getInstance()Lcom/hiby/music/smartlink/util/NotifyProgressHandler;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    new-instance v0, Lcom/auraudio/music/Presenter/A0;

    .line 129
    .line 130
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/A0;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    .line 131
    .line 132
    .line 133
    const-wide/16 v1, 0x3e8

    .line 134
    .line 135
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 136
    .line 137
    .line 138
    return-void
.end method

.method private stopUsbHidUiCallbacks(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mUsbHidCallbackLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    const/4 v1, 0x0

    .line 5
    :try_start_0
    iput-boolean v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mUsbHidUiActive:Z

    .line 6
    .line 7
    iget-boolean v2, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mUsbHidUiDestroyed:Z

    .line 8
    .line 9
    or-int/2addr p1, v2

    .line 10
    iput-boolean p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mUsbHidUiDestroyed:Z

    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mUsbHidUiHandler:Landroid/os/Handler;

    .line 13
    .line 14
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mUpdateUsbHidUiRunnable:Ljava/lang/Runnable;

    .line 15
    .line 16
    invoke-virtual {p1, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mUsbHidUiHandler:Landroid/os/Handler;

    .line 20
    .line 21
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->reinitUsbHidDevicesRunnable:Ljava/lang/Runnable;

    .line 22
    .line 23
    invoke-virtual {p1, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mHandler:Landroid/os/Handler;

    .line 27
    .line 28
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->getUsbHidVersionRunnable:Ljava/lang/Runnable;

    .line 29
    .line 30
    invoke-virtual {p1, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 31
    .line 32
    .line 33
    iput v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mUsbHidVerifyRetryCount:I

    .line 34
    .line 35
    monitor-exit v0

    .line 36
    return-void

    .line 37
    :catchall_0
    move-exception p1

    .line 38
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    throw p1
.end method

.method public static synthetic t(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;Landroid/widget/LinearLayout;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->lambda$onMmqStatusChanged$11(Landroid/widget/LinearLayout;)V

    return-void
.end method

.method public static synthetic u(Ljava/lang/Object;)Ljava/lang/Integer;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->lambda$onChangeSeekBarProgress$3(Ljava/lang/Object;)Ljava/lang/Integer;

    move-result-object p0

    return-object p0
.end method

.method private unInitFavListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->getOnChangedListener()Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->getOnChangedListener()Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->musicChangeLisener:Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->musicChangeLisener:Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->removeMusicChangeLisenner(Lcom/hiby/music/sdk/MediaPlayer$PlayMusicChangeLisener;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    const/4 v0, 0x0

    .line 34
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 35
    .line 36
    return-void
.end method

.method private unregisterAll()V
    .locals 2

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
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mPositionChangedListener:Lcom/hiby/music/sdk/SmartAv$SmartAvPositionChangedListener;

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->unregisterPositionChangedListener(Lcom/hiby/music/sdk/SmartAv$SmartAvPositionChangedListener;)V

    .line 25
    .line 26
    .line 27
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsSupportRoonDevice()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    invoke-static {}, Lcom/hiby/music/roon/RoonServer;->getInstance()Lcom/hiby/music/roon/RoonServer;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mRoonLisener:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$RoonPositionAndCoverLiseter;

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Lcom/hiby/music/roon/RoonServer;->unregisterRoonCallback(Lcom/hiby/music/roon/util/RoonOutPutCallBack;)V

    .line 40
    .line 41
    .line 42
    :cond_1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->usbHiDDevicesConnectedLisenter:Lcom/hiby/music/sdk/UsbHiDDevicesConnectedLisenter;

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->unregesisterUsbHiDDevicesConnectedLisenter(Lcom/hiby/music/sdk/UsbHiDDevicesConnectedLisenter;)V

    .line 49
    .line 50
    .line 51
    invoke-static {}, Lcom/auraudio/music/Presenter/UsbHidHelper;->getInstance()Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mUsbPreparedListener:Lcom/hiby/music/sdk/MediaPlayer$OnUsbPreparedListener;

    .line 56
    .line 57
    invoke-virtual {v0, v1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->removeOnUsbPreparedListener(Lcom/hiby/music/sdk/MediaPlayer$OnUsbPreparedListener;)V

    .line 58
    .line 59
    .line 60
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

.method private updateCoverForHiByLinkServe()V
    .locals 3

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
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    new-instance v1, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 16
    .line 17
    invoke-direct {v1, v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 18
    .line 19
    .line 20
    invoke-static {v1}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 25
    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    invoke-virtual {v1}, Landroid/app/Activity;->isFinishing()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_1

    .line 33
    .line 34
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 35
    .line 36
    invoke-virtual {v1}, Landroid/app/Activity;->isDestroyed()Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_0

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 44
    .line 45
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-static {v1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    const-class v2, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 54
    .line 55
    invoke-virtual {v1, v2}, LI2/q;->h(Ljava/lang/Class;)LI2/g;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {v1}, LI2/g;->K0()LI2/c;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    sget-object v2, LO2/c;->e:LO2/c;

    .line 64
    .line 65
    invoke-virtual {v1, v2}, LI2/b;->j0(LO2/c;)LI2/b;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    const v2, 0x7f080492

    .line 70
    .line 71
    .line 72
    invoke-virtual {v1, v2}, LI2/b;->y0(I)LI2/b;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-virtual {v1, v0}, LI2/b;->w0(Ljava/lang/Object;)LI2/b;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    new-instance v1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$15;

    .line 81
    .line 82
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$15;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0, v1}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 86
    .line 87
    .line 88
    nop

    .line 89
    :cond_1
    :goto_0
    return-void
.end method

.method private updateDatas()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/auraudio/music/helpers/PluginHelper;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/helpers/PluginHelper;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$9;

    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$9;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    invoke-virtual {v0, v1}, Lcom/auraudio/music/helpers/PluginHelper;->getPluginMenuList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V

    return-void
.end method

.method private updateDatas(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 3
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    .line 4
    invoke-direct {p0, v1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->getFragmentByPluginType(Ljava/lang/String;)Landroidx/fragment/app/Fragment;

    move-result-object v2

    .line 5
    const-string v3, "plugin_lyric"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    invoke-static {v1}, Lcom/auraudio/music/ui/lyric/b;->F(Landroid/content/Context;)Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    if-nez v2, :cond_1

    goto :goto_0

    .line 6
    :cond_1
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 7
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    invoke-interface {p1, v0}, Lt5/l$a;->I1(Ljava/util/List;)V

    return-void
.end method

.method private updateFavImage()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/Presenter/n0;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/n0;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private updateHibyLinkIcon()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/Presenter/y0;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/y0;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private updateNo()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/l$a;->U()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mWaitPlaySongListDialog:LP6/j2;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, LP6/j2;->E()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method private updateProgress()V
    .locals 6

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    move-result-object v0

    .line 2
    new-instance v1, Ljava/math/BigInteger;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPosition()I

    move-result v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, ""

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/math/BigInteger;-><init>(Ljava/lang/String;)V

    .line 3
    new-instance v2, Ljava/math/BigInteger;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentAudioDuration()I

    move-result v0

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Ljava/math/BigInteger;-><init>(Ljava/lang/String;)V

    .line 4
    invoke-virtual {v2}, Ljava/math/BigInteger;->intValue()I

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 5
    :cond_0
    invoke-virtual {v2}, Ljava/math/BigInteger;->intValue()I

    move-result v0

    const/4 v3, 0x0

    if-lez v0, :cond_1

    .line 6
    new-instance v0, Ljava/math/BigInteger;

    const-string v4, "1000"

    invoke-direct {v0, v4}, Ljava/math/BigInteger;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Ljava/math/BigInteger;->multiply(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/math/BigInteger;->divide(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    move-result-object v0

    .line 7
    new-instance v4, Ljava/math/BigInteger;

    const-string v5, "0"

    invoke-direct {v4, v5}, Ljava/math/BigInteger;-><init>(Ljava/lang/String;)V

    .line 8
    invoke-virtual {v2}, Ljava/math/BigInteger;->intValue()I

    move-result v2

    invoke-virtual {v4}, Ljava/math/BigInteger;->intValue()I

    move-result v4

    if-eq v2, v4, :cond_1

    invoke-virtual {v0}, Ljava/math/BigInteger;->intValue()I

    move-result v3

    .line 9
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    new-instance v2, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$10;

    invoke-direct {v2, p0, v3, v1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$10;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;ILjava/math/BigInteger;)V

    invoke-virtual {v0, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    return-void
.end method

.method private updateProgress(I)V
    .locals 4

    .line 10
    iget v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mStartPosition:I

    if-le p1, v0, :cond_0

    sub-int/2addr p1, v0

    .line 11
    :cond_0
    new-instance v0, Ljava/math/BigInteger;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, ""

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/math/BigInteger;-><init>(Ljava/lang/String;)V

    .line 12
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mDurationB:Ljava/math/BigInteger;

    invoke-virtual {p1}, Ljava/math/BigInteger;->intValue()I

    move-result p1

    if-nez p1, :cond_1

    return-void

    .line 13
    :cond_1
    invoke-virtual {v0}, Ljava/math/BigInteger;->intValue()I

    move-result p1

    const/4 v1, 0x0

    if-lez p1, :cond_2

    .line 14
    new-instance p1, Ljava/math/BigInteger;

    const-string v2, "1000"

    invoke-direct {p1, v2}, Ljava/math/BigInteger;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v0}, Ljava/math/BigInteger;->multiply(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    move-result-object p1

    iget-object v2, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mDurationB:Ljava/math/BigInteger;

    invoke-virtual {p1, v2}, Ljava/math/BigInteger;->divide(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    move-result-object p1

    .line 15
    new-instance v2, Ljava/math/BigInteger;

    const-string v3, "0"

    invoke-direct {v2, v3}, Ljava/math/BigInteger;-><init>(Ljava/lang/String;)V

    .line 16
    invoke-virtual {v0}, Ljava/math/BigInteger;->intValue()I

    move-result v3

    invoke-virtual {v2}, Ljava/math/BigInteger;->intValue()I

    move-result v2

    if-eq v3, v2, :cond_2

    invoke-virtual {p1}, Ljava/math/BigInteger;->intValue()I

    move-result v1

    .line 17
    :cond_2
    iget-boolean p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mIsCanUpdataProgress:Z

    if-eqz p1, :cond_3

    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    if-eqz p1, :cond_3

    .line 18
    invoke-interface {p1, v1}, Lt5/l$a;->P(I)V

    .line 19
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    invoke-virtual {v0}, Ljava/math/BigInteger;->intValue()I

    move-result v0

    int-to-long v0, v0

    invoke-static {v0, v1}, Lcom/auraudio/music/helpers/lastfm/MusicUtils;->makeTimeString(J)Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, v0}, Lt5/l$a;->R(Ljava/lang/String;)V

    :cond_3
    return-void
.end method

.method private updateRoonProgress(I)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mIsCanUpdataProgress:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-interface {v0, p1}, Lt5/l$a;->P(I)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 13
    .line 14
    invoke-static {p1}, Lcom/auraudio/music/helpers/lastfm/MusicUtils;->makeRoonTime(I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-interface {v0, p1}, Lt5/l$a;->R(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method private updateUsbHidMessageOnMain()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mUsbHidUiActive:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->TAG:Ljava/lang/String;

    .line 7
    .line 8
    const-string v1, "*** updateUsbHidMessage gqz"

    .line 9
    .line 10
    invoke-static {v0, v1}, Lcom/tencent/mm/opensdk/utils/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mUsbHidUiHandler:Landroid/os/Handler;

    .line 14
    .line 15
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->reinitUsbHidDevicesRunnable:Ljava/lang/Runnable;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 18
    .line 19
    .line 20
    invoke-static {}, LZ6/n;->x0()LZ6/n;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mUsbHidDeviceManager:LZ6/n;

    .line 25
    .line 26
    invoke-virtual {v0}, LZ6/n;->Q0()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->onUsbHidInitFinish()V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mUsbHidUiHandler:Landroid/os/Handler;

    .line 37
    .line 38
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->reinitUsbHidDevicesRunnable:Ljava/lang/Runnable;

    .line 39
    .line 40
    const-wide/16 v2, 0x7d0

    .line 41
    .line 42
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 43
    .line 44
    .line 45
    return-void
.end method


# virtual methods
.method public cancel()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mDisposable:Loa/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Loa/c;->isDisposed()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mDisposable:Loa/c;

    .line 12
    .line 13
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public changePlayBarStyle()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->updateMusicInfoWhenMetaAuailable()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public closeTimingUpdate()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    const/16 v1, 0x66

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Handler;->hasMessages(I)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mHandler:Landroid/os/Handler;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 14
    .line 15
    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mIsCanUpdataProgress:Z

    .line 18
    .line 19
    return-void
.end method

.method public dismissPlaySongListDialog()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mWaitPlaySongListDialog:LP6/j2;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LP6/j2;->n()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public getView(Lt5/l$a;Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->setView(Lt5/k$a;Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 5
    .line 6
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->initWaitPlayDialogWhenIdle()V

    .line 7
    .line 8
    .line 9
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->registerAll()V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->updateFavImage()V

    .line 13
    .line 14
    .line 15
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->initAudioUnitProcessor()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public onActivityStart()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mUsbHidCallbackLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mUsbHidUiDestroyed:Z

    .line 5
    .line 6
    xor-int/lit8 v1, v1, 0x1

    .line 7
    .line 8
    iput-boolean v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mUsbHidUiActive:Z

    .line 9
    .line 10
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    :try_start_1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->onActivityStartImpl()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catch_0
    move-exception v0

    .line 16
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 17
    .line 18
    .line 19
    :goto_0
    return-void

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 22
    throw v1
.end method

.method public onActivityStop()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->stopUsbHidUiCallbacks(Z)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->closeTimingUpdate()V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->removePlayEventListener()V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->removeSeekEventListener()V

    .line 12
    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mMediaProviderCallback:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$MediaProviderCallback;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->removeMediaProviderEventListener(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;)V

    .line 21
    .line 22
    .line 23
    invoke-static {}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->getInstance()Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const-string v1, "AudioPlayActivity"

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->removeOnlineAudioMetaListener(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-static {}, Lcom/auraudio/music/helpers/AdvanceLoadTool;->getInstance()Lcom/auraudio/music/helpers/AdvanceLoadTool;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Lcom/auraudio/music/helpers/AdvanceLoadTool;->release()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->dismissPlaySongListDialog()V

    .line 40
    .line 41
    .line 42
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->unInitFavListener()V

    .line 43
    .line 44
    .line 45
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->unregisterEventBus()V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public onChangeSeekBarProgress(I)V
    .locals 4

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
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Lcom/auraudio/music/tools/OptionMenuUtils;->isCloudAudio(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 20
    .line 21
    invoke-static {v1}, Lcom/auraudio/music/tools/NetStatus;->isNetwork_Normal(Landroid/content/Context;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-nez v1, :cond_0

    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    if-eqz v0, :cond_3

    .line 29
    .line 30
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 31
    .line 32
    const/16 v2, 0x18

    .line 33
    .line 34
    const/4 v3, 0x0

    .line 35
    if-lt v1, v2, :cond_1

    .line 36
    .line 37
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->START_LOCATION:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-static {v0}, Lcom/auraudio/music/Presenter/e0;->a(Ljava/lang/Object;)Ljava/util/Optional;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    new-instance v1, Lcom/auraudio/music/Presenter/z0;

    .line 48
    .line 49
    invoke-direct {v1}, Lcom/auraudio/music/Presenter/z0;-><init>()V

    .line 50
    .line 51
    .line 52
    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/f0;->a(Ljava/util/Optional;Ljava/util/function/Function;)Ljava/util/Optional;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/g0;->a(Ljava/util/Optional;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Ljava/lang/Integer;

    .line 65
    .line 66
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    iput v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mStartPosition:I

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_1
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->START_LOCATION:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    if-eqz v0, :cond_2

    .line 80
    .line 81
    instance-of v1, v0, Ljava/lang/Integer;

    .line 82
    .line 83
    if-eqz v1, :cond_2

    .line 84
    .line 85
    check-cast v0, Ljava/lang/Integer;

    .line 86
    .line 87
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    iput v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mStartPosition:I

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_2
    iput v3, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mStartPosition:I

    .line 95
    .line 96
    :cond_3
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    iget v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mStartPosition:I

    .line 105
    .line 106
    add-int/2addr p1, v1

    .line 107
    int-to-long v1, p1

    .line 108
    invoke-interface {v0, v1, v2}, Lcom/auraudio/music/smartplayer/player/IPlayer;->seek(J)Z

    .line 109
    .line 110
    .line 111
    return-void
.end method

.method public onClickBackButton()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onClickFavButton()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsPrivateCloud(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 19
    .line 20
    const v1, 0x7f130048

    .line 21
    .line 22
    .line 23
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->checkLocalFavClick(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public onClickMoreButton()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getCurrentPlaylist()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->getInstance()Lcom/auraudio/music/helpers/InterfacePositionHelper;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlaylistName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v1, v2}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setWaitPlaySongListPosition(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    new-instance v1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$3;

    .line 25
    .line 26
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$3;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public onClickSonglistButton()V
    .locals 3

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
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    sget-object v2, Lcom/auraudio/music/smartplayer/player/LocalPlayer;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->get()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    sget-object v2, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 37
    .line 38
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_3

    .line 43
    .line 44
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlaylistName()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    if-eqz v1, :cond_3

    .line 49
    .line 50
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlaylistName()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    const-string v1, ""

    .line 55
    .line 56
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-eqz v0, :cond_1

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mWaitPlaySongListDialog:LP6/j2;

    .line 64
    .line 65
    if-nez v0, :cond_2

    .line 66
    .line 67
    new-instance v0, LP6/j2;

    .line 68
    .line 69
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 70
    .line 71
    invoke-direct {v0, v1}, LP6/j2;-><init>(Landroid/content/Context;)V

    .line 72
    .line 73
    .line 74
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mWaitPlaySongListDialog:LP6/j2;

    .line 75
    .line 76
    new-instance v1, Lcom/auraudio/music/Presenter/B0;

    .line 77
    .line 78
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/B0;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0, v1}, LP6/j2;->l(LP6/j2$f;)V

    .line 82
    .line 83
    .line 84
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mWaitPlaySongListDialog:LP6/j2;

    .line 85
    .line 86
    invoke-virtual {v0}, LP6/j2;->D()V

    .line 87
    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_3
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 91
    .line 92
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    const v2, 0x7f1301cb

    .line 97
    .line 98
    .line 99
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    :goto_1
    return-void
.end method

.method public onEvent(LH4/D;)V
    .locals 3
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    iget v0, p1, LH4/D;->b:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    const/16 v2, 0x1e

    if-eq v0, v2, :cond_0

    return-void

    :cond_0
    if-ne v0, v1, :cond_1

    .line 2
    iget-object v0, p1, LH4/D;->a:Ljava/lang/String;

    sget-object v1, LH4/D;->w:Ljava/lang/String;

    if-ne v0, v1, :cond_1

    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->updateCoverForHiByLinkServe()V

    .line 4
    :cond_1
    iget-object p1, p1, LH4/D;->a:Ljava/lang/String;

    sget-object v0, LH4/D;->p:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    .line 5
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    invoke-interface {p1}, Lt5/l$a;->v0()V

    :cond_2
    return-void
.end method

.method public onEvent(Lcom/auraudio/music/smartplayer/online/DingFan/HiFiCollectionMessage;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 8
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiCollectionMessage;->getType()I

    move-result p1

    sget v0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->COLLECTION_TRACK:I

    if-ne p1, v0, :cond_0

    .line 9
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->updateFavImage()V

    :cond_0
    return-void
.end method

.method public onEvent(Ln5/a;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    iget p1, p1, Ln5/a;->a:I

    invoke-interface {v0, p1}, Lt5/l$a;->t0(I)V

    return-void
.end method

.method public onEvent(Lw6/a;)V
    .locals 0
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 6
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    invoke-interface {p1}, Lt5/l$a;->k0()V

    return-void
.end method

.method public onFragmentDestroy()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->stopUsbHidUiCallbacks(Z)V

    .line 3
    .line 4
    .line 5
    invoke-super {p0}, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->onFragmentDestroy()V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->closePlayModelDialog()V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->unregisterAll()V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->getSimpleTarget()Lcom/bumptech/glide/request/target/j;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->getSimpleTarget()Lcom/bumptech/glide/request/target/j;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Lcom/bumptech/glide/request/target/b;->getRequest()Lh3/c;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->getSimpleTarget()Lcom/bumptech/glide/request/target/j;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0}, Lcom/bumptech/glide/request/target/b;->getRequest()Lh3/c;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-interface {v0}, Lh3/c;->isRunning()Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_0

    .line 43
    .line 44
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->getSimpleTarget()Lcom/bumptech/glide/request/target/j;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0}, Lcom/bumptech/glide/request/target/b;->getRequest()Lh3/c;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-interface {v0}, Lh3/c;->clear()V

    .line 53
    .line 54
    .line 55
    :cond_0
    return-void
.end method

.method public onMetaGetCallback(Ln5/f;)V
    .locals 6
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    const-string v0, "&path="

    .line 2
    .line 3
    const-string v1, "?path="

    .line 4
    .line 5
    iget-object p1, p1, Ln5/f;->a:Lcom/hiby/music/sdk/MediaInfo;

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-interface {v2}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    if-nez v2, :cond_0

    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    :try_start_0
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getCookedAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->origin()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    sget-object v4, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 31
    .line 32
    invoke-virtual {v3, v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    check-cast v3, Ljava/lang/String;

    .line 37
    .line 38
    if-nez p1, :cond_1

    .line 39
    .line 40
    return-void

    .line 41
    :cond_1
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    sget-object v5, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->CUE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 46
    .line 47
    if-eq v4, v5, :cond_7

    .line 48
    .line 49
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    sget-object v5, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->ISO:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 54
    .line 55
    if-eq v4, v5, :cond_7

    .line 56
    .line 57
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    sget-object v4, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->M3U:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 62
    .line 63
    if-ne v2, v4, :cond_2

    .line 64
    .line 65
    goto/16 :goto_1

    .line 66
    .line 67
    :cond_2
    iget-object v2, p1, Lcom/hiby/music/sdk/MediaInfo;->uri:Ljava/lang/String;

    .line 68
    .line 69
    const-string v4, "[common]"

    .line 70
    .line 71
    invoke-virtual {v2, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 72
    .line 73
    .line 74
    move-result v4

    .line 75
    if-eqz v4, :cond_3

    .line 76
    .line 77
    const/16 v3, 0x8

    .line 78
    .line 79
    invoke-virtual {v2, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    goto :goto_0

    .line 84
    :catch_0
    move-exception p1

    .line 85
    goto/16 :goto_2

    .line 86
    .line 87
    :cond_3
    :goto_0
    invoke-static {v3}, Lcom/hiby/music/sdk/net/smb/SmbUtils;->isSmbProxyUrl(Ljava/lang/String;)Z

    .line 88
    .line 89
    .line 90
    move-result v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 91
    const-string v4, "UTF-8"

    .line 92
    .line 93
    if-eqz v2, :cond_4

    .line 94
    .line 95
    :try_start_1
    invoke-virtual {v3, v1}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 96
    .line 97
    .line 98
    move-result v2

    .line 99
    add-int/lit8 v2, v2, 0x6

    .line 100
    .line 101
    invoke-virtual {v3, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    invoke-static {v2, v4}, Ljava/net/URLDecoder;->decode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    iget-object v5, p1, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 110
    .line 111
    invoke-virtual {v5, v1}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    add-int/lit8 v1, v1, 0x6

    .line 116
    .line 117
    invoke-virtual {v5, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    invoke-static {v1, v4}, Ljava/net/URLDecoder;->decode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v1

    .line 129
    if-nez v1, :cond_4

    .line 130
    .line 131
    return-void

    .line 132
    :cond_4
    invoke-static {v3}, Lcom/hiby/music/sdk/meta/MetaGetter;->isBaiduUrl(Ljava/lang/String;)Z

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    if-eqz v1, :cond_5

    .line 137
    .line 138
    invoke-virtual {v3, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    add-int/lit8 v1, v1, 0x6

    .line 143
    .line 144
    invoke-virtual {v3, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    invoke-static {v1, v4}, Ljava/net/URLDecoder;->decode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    iget-object v2, p1, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 153
    .line 154
    invoke-virtual {v2, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 155
    .line 156
    .line 157
    move-result v0

    .line 158
    add-int/lit8 v0, v0, 0x6

    .line 159
    .line 160
    invoke-virtual {v2, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    invoke-static {v0, v4}, Ljava/net/URLDecoder;->decode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v0

    .line 172
    if-nez v0, :cond_5

    .line 173
    .line 174
    return-void

    .line 175
    :cond_5
    iget-object v0, p1, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 176
    .line 177
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result v0

    .line 181
    if-nez v0, :cond_6

    .line 182
    .line 183
    return-void

    .line 184
    :cond_6
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->updateMusicInfoWhenMetaAuailable()V

    .line 185
    .line 186
    .line 187
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 188
    .line 189
    iget-object p1, p1, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 190
    .line 191
    invoke-interface {v0, p1}, Lt5/l$a;->K1(Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    goto :goto_3

    .line 195
    :cond_7
    :goto_1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->updateMusicInfoWhenMetaAuailable()V

    .line 196
    .line 197
    .line 198
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 199
    .line 200
    iget-object p1, p1, Lcom/hiby/music/sdk/MediaInfo;->path:Ljava/lang/String;

    .line 201
    .line 202
    invoke-interface {v0, p1}, Lt5/l$a;->K1(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 203
    .line 204
    .line 205
    return-void

    .line 206
    :goto_2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 207
    .line 208
    .line 209
    :goto_3
    return-void
.end method

.method public onMmqStatusChanged(Z)V
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    :try_start_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mBottomSheetDialog:Lcom/auraudio/music/widget/b;

    .line 5
    .line 6
    if-eqz p1, :cond_1

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mBottomSheetDialog:Lcom/auraudio/music/widget/b;

    .line 15
    .line 16
    const v0, 0x7f0a04c3

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, v0}, Landroidx/appcompat/app/x;->findViewById(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Landroid/widget/LinearLayout;

    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 26
    .line 27
    new-instance v1, Lcom/auraudio/music/Presenter/m0;

    .line 28
    .line 29
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/m0;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;Landroid/widget/LinearLayout;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :catchall_0
    move-exception p1

    .line 37
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    :goto_0
    return-void
.end method

.method public onPlayerErrorEvent(Lcom/auraudio/music/smartplayer/event/HibyPlayerErrorEvent;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/event/HibyPlayerErrorEvent;->getErrorCode()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/16 v0, 0x201

    .line 6
    .line 7
    if-eq p1, v0, :cond_2

    .line 8
    .line 9
    const/16 v0, 0x204

    .line 10
    .line 11
    if-eq p1, v0, :cond_1

    .line 12
    .line 13
    const/16 v0, 0x205

    .line 14
    .line 15
    if-eq p1, v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mResources:Landroid/content/res/Resources;

    .line 21
    .line 22
    const v1, 0x7f13051c

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mResources:Landroid/content/res/Resources;

    .line 36
    .line 37
    const v1, 0x7f13051b

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 49
    .line 50
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mResources:Landroid/content/res/Resources;

    .line 51
    .line 52
    const v1, 0x7f1301cb

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    :goto_0
    return-void
.end method

.method public onResume()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "onResume()"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/tencent/mm/opensdk/utils/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->updateUsbHidMessage()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mBottomSheetDialog:Lcom/auraudio/music/widget/b;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 22
    .line 23
    new-instance v1, Lcom/auraudio/music/Presenter/j0;

    .line 24
    .line 25
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/j0;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
.end method

.method public registerUsbHid()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->usbHiDDevicesConnectedLisenter:Lcom/hiby/music/sdk/UsbHiDDevicesConnectedLisenter;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/MediaPlayer;->regeristerUsbHiDDevicesConnectedLisenter(Lcom/hiby/music/sdk/UsbHiDDevicesConnectedLisenter;)V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lcom/auraudio/music/Presenter/UsbHidHelper;->getInstance()Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mUsbPreparedListener:Lcom/hiby/music/sdk/MediaPlayer$OnUsbPreparedListener;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lcom/auraudio/music/Presenter/UsbHidHelper;->addOnUsbPreparedListener(Lcom/hiby/music/sdk/MediaPlayer$OnUsbPreparedListener;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public showOutputInfoDialog()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->showOutputInfoDialogImpl()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public startTimingUpdate()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mIsCanUpdataProgress:Z

    .line 3
    .line 4
    return-void
.end method

.method public updataDefCover()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->dismissPlaySongListDialog()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 5
    .line 6
    invoke-interface {v0}, Lt5/l$a;->b0()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public updataRoonSampleInfpmation()V
    .locals 5

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/SmartAv;->native_getRoonSampleBit()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Lcom/hiby/music/sdk/SmartAv;->native_getRoonSampleRate()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 18
    .line 19
    const/4 v3, 0x1

    .line 20
    if-ne v0, v3, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v3, 0x0

    .line 24
    :goto_0
    invoke-interface {v2, v3}, Lt5/l$a;->M(Z)V

    .line 25
    .line 26
    .line 27
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 28
    .line 29
    const-wide/16 v3, 0x0

    .line 30
    .line 31
    invoke-interface {v2, v1, v0, v3, v4}, Lt5/l$a;->L1(IIJ)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public updateCover(Landroid/graphics/Bitmap;)V
    .locals 5

    if-nez p1, :cond_1

    .line 1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/skinloader/a;->E()I

    move-result p1

    const/4 v0, 0x4

    if-ne p1, v0, :cond_0

    .line 2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mResources:Landroid/content/res/Resources;

    const v0, 0x7f080348

    invoke-static {p1, v0}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    move-result-object p1

    goto :goto_1

    .line 3
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mResources:Landroid/content/res/Resources;

    const v0, 0x7f08048d

    invoke-static {p1, v0}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    move-result-object p1

    goto :goto_1

    .line 4
    :cond_1
    :try_start_0
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v0

    .line 5
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v1

    const/16 v2, 0x320

    if-gt v0, v2, :cond_2

    if-le v1, v2, :cond_4

    :cond_2
    const/high16 v3, 0x3f800000    # 1.0f

    if-le v0, v2, :cond_3

    int-to-float v4, v2

    mul-float v4, v4, v3

    int-to-float v0, v0

    div-float/2addr v4, v0

    int-to-float v0, v1

    mul-float v4, v4, v0

    float-to-int v0, v4

    goto :goto_0

    :cond_3
    int-to-float v4, v2

    mul-float v4, v4, v3

    int-to-float v1, v1

    div-float/2addr v4, v1

    int-to-float v0, v0

    mul-float v4, v4, v0

    float-to-int v0, v4

    move v2, v0

    const/16 v0, 0x320

    .line 6
    :goto_0
    invoke-static {p1, v2, v0}, Lcom/auraudio/music/tools/BitmapTool;->scaleBitmap(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    .line 7
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 8
    :cond_4
    :goto_1
    :try_start_1
    const-class v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    monitor-enter v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 9
    :try_start_2
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    invoke-static {v1, p1}, Lcom/auraudio/music/tools/BitmapTool;->doBlurForRenderScript(Landroid/content/Context;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    move-result-object v1

    iput-object v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mBlurCover:Landroid/graphics/Bitmap;

    .line 10
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 11
    :try_start_3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    if-nez v0, :cond_5

    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    move-result v0

    if-nez v0, :cond_5

    .line 12
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    new-instance v1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$5;

    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$5;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;Landroid/graphics/Bitmap;)V

    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    goto :goto_3

    :catch_0
    move-exception p1

    goto :goto_2

    :catchall_1
    move-exception p1

    .line 13
    :try_start_4
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :try_start_5
    throw p1
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0

    .line 14
    :goto_2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :cond_5
    :goto_3
    return-void
.end method

.method public updateCover(Lcom/auraudio/music/smartplayer/model/ItemModel;)V
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "NewApi"
        }
    .end annotation

    .line 15
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/Util;->isLoadOnlineImage(Lcom/auraudio/music/smartplayer/model/ItemModel;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 16
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    if-nez v0, :cond_0

    .line 17
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    invoke-static {v0}, LI2/l;->I(Landroid/app/Activity;)LI2/q;

    move-result-object v0

    iget-object p1, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mImageUrl:Ljava/lang/String;

    invoke-virtual {v0, p1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    move-result-object p1

    invoke-virtual {p1}, LI2/g;->K0()LI2/c;

    move-result-object p1

    const v0, 0x7f080492

    invoke-virtual {p1, v0}, LI2/b;->y0(I)LI2/b;

    move-result-object p1

    .line 18
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->getSimpleTarget()Lcom/bumptech/glide/request/target/j;

    move-result-object v0

    invoke-virtual {p1, v0}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    :cond_0
    return-void

    .line 19
    :cond_1
    invoke-static {p1}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->musicInfo:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 20
    const-class p1, Lcom/auraudio/music/Activity/AudioPlayActivity;

    monitor-enter p1

    .line 21
    :try_start_0
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->getSimpleTarget()Lcom/bumptech/glide/request/target/j;

    move-result-object v0

    if-eqz v0, :cond_2

    .line 22
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->getSimpleTarget()Lcom/bumptech/glide/request/target/j;

    move-result-object v0

    invoke-virtual {v0}, Lcom/bumptech/glide/request/target/b;->getRequest()Lh3/c;

    move-result-object v0

    .line 23
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "tag-n 8-22 debug request "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    if-eqz v0, :cond_2

    .line 24
    invoke-interface {v0}, Lh3/c;->isRunning()Z

    move-result v1

    if-eqz v1, :cond_2

    .line 25
    invoke-interface {v0}, Lh3/c;->clear()V

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    .line 26
    :cond_2
    :goto_0
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    invoke-virtual {p1}, Landroid/app/Activity;->isDestroyed()Z

    move-result p1

    if-nez p1, :cond_3

    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    invoke-virtual {p1}, Landroid/app/Activity;->isFinishing()Z

    move-result p1

    if-nez p1, :cond_3

    .line 28
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->getRequestBuilder()LI2/b;

    move-result-object p1

    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->musicInfo:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    invoke-virtual {p1, v0}, LI2/b;->w0(Ljava/lang/Object;)LI2/b;

    move-result-object p1

    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->getSimpleTarget()Lcom/bumptech/glide/request/target/j;

    move-result-object v0

    invoke-virtual {p1, v0}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    :cond_3
    return-void

    .line 29
    :goto_1
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public updateMusicInfoWhenMetaAuailable()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v1, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$12;

    .line 7
    .line 8
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$12;-><init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->getInstance()Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/helpers/OnlineAudioMetaHelper;->updateOnlineAudioInfo()V

    .line 19
    .line 20
    .line 21
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->isRoonFocusAudio()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-static {}, Lcom/hiby/music/roon/RoonServer;->getInstance()Lcom/hiby/music/roon/RoonServer;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Lcom/hiby/music/roon/RoonServer;->updataRoonMessage()V

    .line 36
    .line 37
    .line 38
    :cond_1
    return-void
.end method

.method public updateUsbHidMessage()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mUsbHidCallbackLock:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mUsbHidUiActive:Z

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    monitor-exit v0

    .line 9
    return-void

    .line 10
    :catchall_0
    move-exception v1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    if-eq v1, v2, :cond_1

    .line 21
    .line 22
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mUsbHidUiHandler:Landroid/os/Handler;

    .line 23
    .line 24
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mUpdateUsbHidUiRunnable:Ljava/lang/Runnable;

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 27
    .line 28
    .line 29
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mUsbHidUiHandler:Landroid/os/Handler;

    .line 30
    .line 31
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mUpdateUsbHidUiRunnable:Ljava/lang/Runnable;

    .line 32
    .line 33
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 34
    .line 35
    .line 36
    monitor-exit v0

    .line 37
    return-void

    .line 38
    :cond_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->updateUsbHidMessageOnMain()V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :goto_0
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 44
    throw v1
.end method

.method public verifyPlayModel(Lcom/auraudio/music/smartplayer/meta/PlayMode;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$21;->$SwitchMap$com$hiby$music$smartplayer$meta$PlayMode:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_3

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p1, v0, :cond_2

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    if-eq p1, v0, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    if-eq p1, v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 23
    .line 24
    const v0, 0x7f130445

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->showPlayModelDialog(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 36
    .line 37
    const v0, 0x7f130444

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->showPlayModelDialog(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 49
    .line 50
    const v0, 0x7f130443

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->showPlayModelDialog(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 62
    .line 63
    const v0, 0x7f130440

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->showPlayModelDialog(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    :goto_0
    return-void
.end method
