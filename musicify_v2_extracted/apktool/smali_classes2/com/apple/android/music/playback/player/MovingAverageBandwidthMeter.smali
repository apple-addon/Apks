.class public final Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/exoplayer2/upstream/BandwidthMeter;
.implements Lcom/google/android/exoplayer2/upstream/TransferListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Builder;,
        Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Companion;,
        Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0008\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u000e\n\u0002\u0008\t\u0018\u0000 =2\u00020\u00012\u00020\u0002:\u0003;<=B5\u0008\u0002\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u000e\u0010 \u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u0005J\u0008\u0010\"\u001a\u00020\u0006H\u0016J\n\u0010#\u001a\u0004\u0018\u00010\u0002H\u0016J\u0018\u0010$\u001a\u00020!2\u0006\u0010%\u001a\u00020&2\u0006\u0010\'\u001a\u00020\u0010H\u0016J\u0010\u0010(\u001a\u00020!2\u0006\u0010\'\u001a\u00020\u0010H\u0016J \u0010)\u001a\u00020!2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u000bH\u0016J \u0010/\u001a\u00020!2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u000bH\u0016J(\u00100\u001a\u00020!2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u0005H\u0016J \u00102\u001a\u00020!2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u000bH\u0016J\u0010\u00103\u001a\u00020!2\u0006\u00104\u001a\u000205H\u0002J\u0008\u00106\u001a\u00020!H\u0002J \u00107\u001a\u00020!2\u0006\u00108\u001a\u00020\u00052\u0006\u00109\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0006H\u0002J\u0010\u0010:\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0005H\u0002R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0008\n\u0000\u0012\u0004\u0008\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0008\n\u0000\u0012\u0004\u0008\u001f\u0010\u0018\u00a8\u0006>"
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;",
        "Lcom/google/android/exoplayer2/upstream/BandwidthMeter;",
        "Lcom/google/android/exoplayer2/upstream/TransferListener;",
        "initialBitrateEstimates",
        "",
        "",
        "",
        "maxWeight",
        "clock",
        "Lcom/google/android/exoplayer2/util/Clock;",
        "resetOnNetworkTypeChange",
        "",
        "<init>",
        "(Ljava/util/Map;ILcom/google/android/exoplayer2/util/Clock;Z)V",
        "eventDispatcher",
        "Lcom/google/android/exoplayer2/util/EventDispatcher;",
        "Lcom/google/android/exoplayer2/upstream/BandwidthMeter$EventListener;",
        "slidingPercentile",
        "Lcom/google/android/exoplayer2/util/SlidingPercentile;",
        "streamCount",
        "sampleStartTimeMs",
        "sampleBytesTransferred",
        "networkType",
        "getNetworkType$annotations",
        "()V",
        "totalElapsedTimeMs",
        "totalBytesTransferred",
        "bitrateEstimate",
        "lastReportedBitrateEstimate",
        "networkTypeOverrideSet",
        "networkTypeOverride",
        "getNetworkTypeOverride$annotations",
        "setNetworkTypeOverride",
        "",
        "getBitrateEstimate",
        "getTransferListener",
        "addEventListener",
        "eventHandler",
        "Landroid/os/Handler;",
        "eventListener",
        "removeEventListener",
        "onTransferInitializing",
        "source",
        "Lcom/google/android/exoplayer2/upstream/DataSource;",
        "dataSpec",
        "Lcom/google/android/exoplayer2/upstream/DataSpec;",
        "isNetwork",
        "onTransferStart",
        "onBytesTransferred",
        "bytes",
        "onTransferEnd",
        "updateBitrateEstimate",
        "tag",
        "",
        "onConnectivityAction",
        "maybeNotifyBandwidthSample",
        "elapsedMs",
        "bytesTransferred",
        "getInitialBitrateEstimateForNetworkType",
        "Builder",
        "ConnectivityActionReceiver",
        "Companion",
        "SV_MediaPlayback_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final BYTES_TRANSFERRED_FOR_ESTIMATE:I = 0x80000

.field private static final COUNTRY_GROUP_INDEX_2G:I = 0x1

.field private static final COUNTRY_GROUP_INDEX_3G:I = 0x2

.field private static final COUNTRY_GROUP_INDEX_4G:I = 0x3

.field private static final COUNTRY_GROUP_INDEX_WIFI:I = 0x0

.field public static final Companion:Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Companion;

.field public static final DEFAULT_INITIAL_BITRATE_ESTIMATE:J = 0xf4240L

.field private static final DEFAULT_INITIAL_BITRATE_ESTIMATES_2G:[J

.field private static final DEFAULT_INITIAL_BITRATE_ESTIMATES_3G:[J

.field private static final DEFAULT_INITIAL_BITRATE_ESTIMATES_4G:[J

.field private static final DEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI:[J

.field public static final DEFAULT_SLIDING_WINDOW_MAX_WEIGHT:I = 0x1388

.field private static final ELAPSED_MILLIS_FOR_ESTIMATE:I = 0x7d0

.field private static final TAG:Ljava/lang/String;

.field private static singletonInstance:Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;


# instance fields
.field private bitrateEstimate:J

.field private final clock:Lcom/google/android/exoplayer2/util/Clock;

.field private final eventDispatcher:Lcom/google/android/exoplayer2/util/EventDispatcher;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/exoplayer2/util/EventDispatcher<",
            "Lcom/google/android/exoplayer2/upstream/BandwidthMeter$EventListener;",
            ">;"
        }
    .end annotation
.end field

.field private final initialBitrateEstimates:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field private lastReportedBitrateEstimate:J

.field private networkType:I

.field private networkTypeOverride:I

.field private networkTypeOverrideSet:Z

.field private sampleBytesTransferred:J

.field private sampleStartTimeMs:J

.field private final slidingPercentile:Lcom/google/android/exoplayer2/util/SlidingPercentile;

.field private streamCount:I

.field private totalBytesTransferred:J

.field private totalElapsedTimeMs:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->Companion:Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$Companion;

    .line 8
    .line 9
    const-string v0, "MovingAverageBandwidthMeter"

    .line 10
    .line 11
    sput-object v0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->TAG:Ljava/lang/String;

    .line 12
    .line 13
    const/4 v0, 0x5

    .line 14
    new-array v1, v0, [J

    .line 15
    .line 16
    fill-array-data v1, :array_0

    .line 17
    .line 18
    .line 19
    sput-object v1, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->DEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI:[J

    .line 20
    .line 21
    new-array v1, v0, [J

    .line 22
    .line 23
    fill-array-data v1, :array_1

    .line 24
    .line 25
    .line 26
    sput-object v1, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->DEFAULT_INITIAL_BITRATE_ESTIMATES_2G:[J

    .line 27
    .line 28
    new-array v1, v0, [J

    .line 29
    .line 30
    fill-array-data v1, :array_2

    .line 31
    .line 32
    .line 33
    sput-object v1, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->DEFAULT_INITIAL_BITRATE_ESTIMATES_3G:[J

    .line 34
    .line 35
    new-array v0, v0, [J

    .line 36
    .line 37
    fill-array-data v0, :array_3

    .line 38
    .line 39
    .line 40
    sput-object v0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->DEFAULT_INITIAL_BITRATE_ESTIMATES_4G:[J

    .line 41
    .line 42
    return-void

    .line 43
    :array_0
    .array-data 8
        0x419ce0
        0x30d400
        0x249f00
        0x19f0a0
        0xd1f60
    .end array-data

    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    :array_1
    .array-data 8
        0x16e360
        0xef420
        0xb71b0
        0x7ef40
        0x46cd0
    .end array-data

    :array_2
    .array-data 8
        0x1e8480
        0x13d620
        0xf4240
        0xd1f60
        0x94ed0
    .end array-data

    :array_3
    .array-data 8
        0x2625a0
        0x19f0a0
        0x124f80
        0xecd10
        0xa6040
    .end array-data
.end method

.method private constructor <init>(Ljava/util/Map;ILcom/google/android/exoplayer2/util/Clock;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Long;",
            ">;I",
            "Lcom/google/android/exoplayer2/util/Clock;",
            "Z)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-static {p1}, Lbi/H;->z(Ljava/util/Map;)Ljava/util/Map;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->initialBitrateEstimates:Ljava/util/Map;

    .line 4
    new-instance p1, Lcom/google/android/exoplayer2/util/EventDispatcher;

    invoke-direct {p1}, Lcom/google/android/exoplayer2/util/EventDispatcher;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->eventDispatcher:Lcom/google/android/exoplayer2/util/EventDispatcher;

    .line 5
    new-instance p1, Lcom/google/android/exoplayer2/util/SlidingPercentile;

    invoke-direct {p1, p2}, Lcom/google/android/exoplayer2/util/SlidingPercentile;-><init>(I)V

    iput-object p1, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->slidingPercentile:Lcom/google/android/exoplayer2/util/SlidingPercentile;

    .line 6
    iput-object p3, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->clock:Lcom/google/android/exoplayer2/util/Clock;

    .line 7
    invoke-static {}, LOc/c;->h()Llb/a;

    move-result-object p1

    invoke-virtual {p1}, Llb/a;->a()LCk/b0;

    move-result-object p1

    .line 8
    iget-object p1, p1, LCk/b0;->a:Ljava/lang/Object;

    check-cast p1, Landroid/content/Context;

    .line 9
    invoke-static {p1}, Lcom/google/android/exoplayer2/util/Util;->getNetworkType(Landroid/content/Context;)I

    move-result p2

    iput p2, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->networkType:I

    .line 10
    invoke-direct {p0, p2}, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->getInitialBitrateEstimateForNetworkType(I)J

    move-result-wide p2

    iput-wide p2, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->bitrateEstimate:J

    if-eqz p4, :cond_0

    .line 11
    sget-object p2, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;->Companion:Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver$Companion;

    invoke-virtual {p2, p1}, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver$Companion;->getInstance(Landroid/content/Context;)Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;

    move-result-object p1

    .line 12
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    invoke-virtual {p1, p0}, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter$ConnectivityActionReceiver;->register(Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;)V

    :cond_0
    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/Map;ILcom/google/android/exoplayer2/util/Clock;ZLkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;-><init>(Ljava/util/Map;ILcom/google/android/exoplayer2/util/Clock;Z)V

    return-void
.end method

.method public static synthetic a(IJJLcom/google/android/exoplayer2/upstream/BandwidthMeter$EventListener;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->maybeNotifyBandwidthSample$lambda$1(IJJLcom/google/android/exoplayer2/upstream/BandwidthMeter$EventListener;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$getDEFAULT_INITIAL_BITRATE_ESTIMATES_2G$cp()[J
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->DEFAULT_INITIAL_BITRATE_ESTIMATES_2G:[J

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getDEFAULT_INITIAL_BITRATE_ESTIMATES_3G$cp()[J
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->DEFAULT_INITIAL_BITRATE_ESTIMATES_3G:[J

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getDEFAULT_INITIAL_BITRATE_ESTIMATES_4G$cp()[J
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->DEFAULT_INITIAL_BITRATE_ESTIMATES_4G:[J

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getDEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI$cp()[J
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->DEFAULT_INITIAL_BITRATE_ESTIMATES_WIFI:[J

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getSingletonInstance$cp()Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->singletonInstance:Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$onConnectivityAction(Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->onConnectivityAction()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$setSingletonInstance$cp(Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->singletonInstance:Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;

    .line 2
    .line 3
    return-void
.end method

.method private final getInitialBitrateEstimateForNetworkType(I)J
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->initialBitrateEstimates:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Ljava/lang/Long;

    .line 12
    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->initialBitrateEstimates:Ljava/util/Map;

    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    move-object p1, p0

    .line 27
    check-cast p1, Ljava/lang/Long;

    .line 28
    .line 29
    :cond_0
    if-nez p1, :cond_1

    .line 30
    .line 31
    const-wide/32 p0, 0xf4240

    .line 32
    .line 33
    .line 34
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 39
    .line 40
    .line 41
    move-result-wide p0

    .line 42
    return-wide p0
.end method

.method private static synthetic getNetworkType$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method private static synthetic getNetworkTypeOverride$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method private final maybeNotifyBandwidthSample(IJJ)V
    .locals 6

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const-wide/16 v0, 0x0

    .line 4
    .line 5
    cmp-long v0, p2, v0

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->lastReportedBitrateEstimate:J

    .line 10
    .line 11
    cmp-long v0, p4, v0

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iput-wide p4, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->lastReportedBitrateEstimate:J

    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->eventDispatcher:Lcom/google/android/exoplayer2/util/EventDispatcher;

    .line 19
    .line 20
    new-instance v0, Lcom/apple/android/music/playback/player/b;

    .line 21
    .line 22
    move v1, p1

    .line 23
    move-wide v2, p2

    .line 24
    move-wide v4, p4

    .line 25
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/playback/player/b;-><init>(IJJ)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, v0}, Lcom/google/android/exoplayer2/util/EventDispatcher;->dispatch(Lcom/google/android/exoplayer2/util/EventDispatcher$Event;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private static final maybeNotifyBandwidthSample$lambda$1(IJJLcom/google/android/exoplayer2/upstream/BandwidthMeter$EventListener;)V
    .locals 3

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    move-wide v1, p1

    .line 7
    move p1, p0

    .line 8
    move-object p0, p5

    .line 9
    move-wide p4, p3

    .line 10
    move-wide p2, v1

    .line 11
    invoke-interface/range {p0 .. p5}, Lcom/google/android/exoplayer2/upstream/BandwidthMeter$EventListener;->onBandwidthSample(IJJ)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private final declared-synchronized onConnectivityAction()V
    .locals 9

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-virtual {v0}, Llb/a;->a()LCk/b0;

    .line 7
    .line 8
    .line 9
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    :try_start_1
    iget-object v0, v0, LCk/b0;->a:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Landroid/content/Context;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 13
    .line 14
    :try_start_2
    iget-boolean v1, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->networkTypeOverrideSet:Z

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    iget v0, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->networkTypeOverride:I

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    move-object v3, p0

    .line 23
    goto :goto_3

    .line 24
    :cond_0
    invoke-static {v0}, Lcom/google/android/exoplayer2/util/Util;->getNetworkType(Landroid/content/Context;)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    :goto_0
    iget v1, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->networkType:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 29
    .line 30
    if-ne v1, v0, :cond_1

    .line 31
    .line 32
    monitor-exit p0

    .line 33
    return-void

    .line 34
    :cond_1
    :try_start_3
    iput v0, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->networkType:I

    .line 35
    .line 36
    if-eqz v0, :cond_3

    .line 37
    .line 38
    const/4 v1, 0x1

    .line 39
    if-eq v0, v1, :cond_3

    .line 40
    .line 41
    const/16 v1, 0x8

    .line 42
    .line 43
    if-eq v0, v1, :cond_3

    .line 44
    .line 45
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->getInitialBitrateEstimateForNetworkType(I)J

    .line 46
    .line 47
    .line 48
    move-result-wide v0

    .line 49
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->bitrateEstimate:J

    .line 50
    .line 51
    iget-object v0, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->clock:Lcom/google/android/exoplayer2/util/Clock;

    .line 52
    .line 53
    invoke-interface {v0}, Lcom/google/android/exoplayer2/util/Clock;->elapsedRealtime()J

    .line 54
    .line 55
    .line 56
    move-result-wide v0

    .line 57
    iget v2, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->streamCount:I

    .line 58
    .line 59
    if-lez v2, :cond_2

    .line 60
    .line 61
    iget-wide v2, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->sampleStartTimeMs:J

    .line 62
    .line 63
    sub-long v2, v0, v2

    .line 64
    .line 65
    long-to-int v2, v2

    .line 66
    :goto_1
    move v4, v2

    .line 67
    goto :goto_2

    .line 68
    :cond_2
    const/4 v2, 0x0

    .line 69
    goto :goto_1

    .line 70
    :goto_2
    iget-wide v5, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->sampleBytesTransferred:J

    .line 71
    .line 72
    iget-wide v7, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->bitrateEstimate:J
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 73
    .line 74
    move-object v3, p0

    .line 75
    :try_start_4
    invoke-direct/range {v3 .. v8}, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->maybeNotifyBandwidthSample(IJJ)V

    .line 76
    .line 77
    .line 78
    iput-wide v0, v3, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->sampleStartTimeMs:J

    .line 79
    .line 80
    const-wide/16 v0, 0x0

    .line 81
    .line 82
    iput-wide v0, v3, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->sampleBytesTransferred:J

    .line 83
    .line 84
    iput-wide v0, v3, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->totalBytesTransferred:J

    .line 85
    .line 86
    iput-wide v0, v3, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->totalElapsedTimeMs:J

    .line 87
    .line 88
    iget-object p0, v3, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->slidingPercentile:Lcom/google/android/exoplayer2/util/SlidingPercentile;

    .line 89
    .line 90
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/util/SlidingPercentile;->reset()V

    .line 91
    .line 92
    .line 93
    sget-object p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->TAG:Ljava/lang/String;

    .line 94
    .line 95
    const-string v0, "RESET Timestamp"

    .line 96
    .line 97
    invoke-static {p0, v0}, Lcom/google/android/exoplayer2/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 98
    .line 99
    .line 100
    monitor-exit v3

    .line 101
    return-void

    .line 102
    :catchall_1
    move-exception v0

    .line 103
    goto :goto_3

    .line 104
    :cond_3
    move-object v3, p0

    .line 105
    monitor-exit v3

    .line 106
    return-void

    .line 107
    :catchall_2
    move-exception v0

    .line 108
    move-object v3, p0

    .line 109
    move-object p0, v0

    .line 110
    :goto_3
    :try_start_5
    monitor-exit v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 111
    throw v0
.end method

.method private final updateBitrateEstimate(Ljava/lang/String;)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->clock:Lcom/google/android/exoplayer2/util/Clock;

    .line 4
    .line 5
    invoke-interface {v1}, Lcom/google/android/exoplayer2/util/Clock;->elapsedRealtime()J

    .line 6
    .line 7
    .line 8
    move-result-wide v6

    .line 9
    iget-wide v1, v0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->sampleStartTimeMs:J

    .line 10
    .line 11
    sub-long v1, v6, v1

    .line 12
    .line 13
    const-wide/16 v8, 0x0

    .line 14
    .line 15
    cmp-long v3, v1, v8

    .line 16
    .line 17
    if-gtz v3, :cond_0

    .line 18
    .line 19
    iget-object v1, v0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->clock:Lcom/google/android/exoplayer2/util/Clock;

    .line 20
    .line 21
    invoke-interface {v1}, Lcom/google/android/exoplayer2/util/Clock;->elapsedRealtime()J

    .line 22
    .line 23
    .line 24
    move-result-wide v1

    .line 25
    :cond_0
    iput-wide v1, v0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->totalElapsedTimeMs:J

    .line 26
    .line 27
    iget-wide v3, v0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->sampleBytesTransferred:J

    .line 28
    .line 29
    iput-wide v3, v0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->totalBytesTransferred:J

    .line 30
    .line 31
    cmp-long v5, v1, v8

    .line 32
    .line 33
    if-lez v5, :cond_2

    .line 34
    .line 35
    const-wide/16 v10, 0x7d0

    .line 36
    .line 37
    cmp-long v5, v1, v10

    .line 38
    .line 39
    if-gez v5, :cond_1

    .line 40
    .line 41
    const-wide/32 v10, 0x80000

    .line 42
    .line 43
    .line 44
    cmp-long v5, v3, v10

    .line 45
    .line 46
    if-ltz v5, :cond_2

    .line 47
    .line 48
    :cond_1
    long-to-float v5, v3

    .line 49
    const/high16 v10, 0x45fa0000    # 8000.0f

    .line 50
    .line 51
    mul-float/2addr v5, v10

    .line 52
    long-to-float v10, v1

    .line 53
    div-float/2addr v5, v10

    .line 54
    iget-object v10, v0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->slidingPercentile:Lcom/google/android/exoplayer2/util/SlidingPercentile;

    .line 55
    .line 56
    long-to-double v3, v3

    .line 57
    invoke-static {v3, v4}, Ljava/lang/Math;->sqrt(D)D

    .line 58
    .line 59
    .line 60
    move-result-wide v3

    .line 61
    double-to-int v3, v3

    .line 62
    invoke-virtual {v10, v3, v5}, Lcom/google/android/exoplayer2/util/SlidingPercentile;->addSample(IF)V

    .line 63
    .line 64
    .line 65
    iget-object v3, v0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->slidingPercentile:Lcom/google/android/exoplayer2/util/SlidingPercentile;

    .line 66
    .line 67
    const/high16 v4, 0x3f000000    # 0.5f

    .line 68
    .line 69
    invoke-virtual {v3, v4}, Lcom/google/android/exoplayer2/util/SlidingPercentile;->getPercentile(F)F

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    float-to-long v3, v3

    .line 74
    iput-wide v3, v0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->bitrateEstimate:J

    .line 75
    .line 76
    sget-object v3, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->TAG:Ljava/lang/String;

    .line 77
    .line 78
    invoke-static {}, Ljava/text/NumberFormat;->getIntegerInstance()Ljava/text/NumberFormat;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    iget-wide v10, v0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->totalBytesTransferred:J

    .line 83
    .line 84
    invoke-virtual {v4, v10, v11}, Ljava/text/NumberFormat;->format(J)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    const-string v10, "format(...)"

    .line 89
    .line 90
    invoke-static {v4, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    const/16 v11, 0x9

    .line 94
    .line 95
    const/16 v12, 0x20

    .line 96
    .line 97
    invoke-static {v4, v11, v12}, LGj/A;->T(Ljava/lang/String;IC)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    invoke-static {}, Ljava/text/NumberFormat;->getIntegerInstance()Ljava/text/NumberFormat;

    .line 102
    .line 103
    .line 104
    move-result-object v11

    .line 105
    iget-wide v13, v0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->totalElapsedTimeMs:J

    .line 106
    .line 107
    invoke-virtual {v11, v13, v14}, Ljava/text/NumberFormat;->format(J)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v11

    .line 111
    invoke-static {v11, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    const/4 v13, 0x6

    .line 115
    invoke-static {v11, v13, v12}, LGj/A;->T(Ljava/lang/String;IC)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v11

    .line 119
    invoke-static {}, Ljava/text/NumberFormat;->getIntegerInstance()Ljava/text/NumberFormat;

    .line 120
    .line 121
    .line 122
    move-result-object v13

    .line 123
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 124
    .line 125
    .line 126
    move-result-object v14

    .line 127
    invoke-virtual {v13, v14}, Ljava/text/Format;->format(Ljava/lang/Object;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v13

    .line 131
    invoke-static {v13, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    const/16 v14, 0xa

    .line 135
    .line 136
    invoke-static {v13, v14, v12}, LGj/A;->T(Ljava/lang/String;IC)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v13

    .line 140
    invoke-static {}, Ljava/text/NumberFormat;->getIntegerInstance()Ljava/text/NumberFormat;

    .line 141
    .line 142
    .line 143
    move-result-object v15

    .line 144
    const/16 v8, 0x8

    .line 145
    .line 146
    int-to-float v9, v8

    .line 147
    div-float v9, v5, v9

    .line 148
    .line 149
    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 150
    .line 151
    .line 152
    move-result-object v9

    .line 153
    invoke-virtual {v15, v9}, Ljava/text/Format;->format(Ljava/lang/Object;)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v9

    .line 157
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    invoke-static {v9, v14, v12}, LGj/A;->T(Ljava/lang/String;IC)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v9

    .line 164
    move-object/from16 v16, v9

    .line 165
    .line 166
    iget-wide v8, v0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->sampleBytesTransferred:J

    .line 167
    .line 168
    long-to-double v8, v8

    .line 169
    invoke-static {v8, v9}, Ljava/lang/Math;->sqrt(D)D

    .line 170
    .line 171
    .line 172
    move-result-wide v8

    .line 173
    double-to-int v8, v8

    .line 174
    invoke-static {v8}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v8

    .line 178
    const/4 v9, 0x4

    .line 179
    invoke-static {v8, v9, v12}, LGj/A;->T(Ljava/lang/String;IC)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v8

    .line 183
    invoke-static {}, Ljava/text/NumberFormat;->getIntegerInstance()Ljava/text/NumberFormat;

    .line 184
    .line 185
    .line 186
    move-result-object v9

    .line 187
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 188
    .line 189
    .line 190
    move-result-object v5

    .line 191
    invoke-virtual {v9, v5}, Ljava/text/Format;->format(Ljava/lang/Object;)Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v5

    .line 195
    invoke-static {v5, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    invoke-static {v5, v14, v12}, LGj/A;->T(Ljava/lang/String;IC)Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v5

    .line 202
    invoke-static {}, Ljava/text/NumberFormat;->getIntegerInstance()Ljava/text/NumberFormat;

    .line 203
    .line 204
    .line 205
    move-result-object v9

    .line 206
    move-object/from16 v17, v13

    .line 207
    .line 208
    iget-wide v12, v0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->bitrateEstimate:J

    .line 209
    .line 210
    invoke-virtual {v9, v12, v13}, Ljava/text/NumberFormat;->format(J)Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v9

    .line 214
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    const/16 v12, 0x20

    .line 218
    .line 219
    invoke-static {v9, v14, v12}, LGj/A;->T(Ljava/lang/String;IC)Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v9

    .line 223
    invoke-static {}, Ljava/text/NumberFormat;->getIntegerInstance()Ljava/text/NumberFormat;

    .line 224
    .line 225
    .line 226
    move-result-object v13

    .line 227
    iget-wide v14, v0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->bitrateEstimate:J

    .line 228
    .line 229
    move-wide/from16 v18, v14

    .line 230
    .line 231
    const/16 v12, 0x8

    .line 232
    .line 233
    int-to-long v14, v12

    .line 234
    div-long v14, v18, v14

    .line 235
    .line 236
    invoke-virtual {v13, v14, v15}, Ljava/text/NumberFormat;->format(J)Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v12

    .line 240
    invoke-static {v12, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 241
    .line 242
    .line 243
    const/16 v10, 0x20

    .line 244
    .line 245
    const/16 v13, 0xa

    .line 246
    .line 247
    invoke-static {v12, v13, v10}, LGj/A;->T(Ljava/lang/String;IC)Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v10

    .line 251
    const-string v12, "("

    .line 252
    .line 253
    const-string v13, " "

    .line 254
    .line 255
    const-string v14, " * 8000 / "

    .line 256
    .line 257
    move-object/from16 v15, p1

    .line 258
    .line 259
    invoke-static {v12, v15, v13, v4, v14}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 260
    .line 261
    .line 262
    move-result-object v4

    .line 263
    const-string v12, ") = "

    .line 264
    .line 265
    const-string v13, " bPS or ["

    .line 266
    .line 267
    move-object/from16 v14, v17

    .line 268
    .line 269
    invoke-static {v4, v11, v12, v14, v13}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 270
    .line 271
    .line 272
    const-string v11, " BPS] - addSample(weight="

    .line 273
    .line 274
    const-string v12, ", bitsPerSecond="

    .line 275
    .line 276
    move-object/from16 v13, v16

    .line 277
    .line 278
    invoke-static {v4, v13, v11, v8, v12}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 279
    .line 280
    .line 281
    const-string v8, ") - bitrateEstimate="

    .line 282
    .line 283
    const-string v11, " bPS ["

    .line 284
    .line 285
    invoke-static {v4, v5, v8, v9, v11}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 289
    .line 290
    .line 291
    const-string v5, " BPS]"

    .line 292
    .line 293
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 294
    .line 295
    .line 296
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object v4

    .line 300
    invoke-static {v3, v4}, Lcom/google/android/exoplayer2/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 301
    .line 302
    .line 303
    long-to-int v1, v1

    .line 304
    iget-wide v2, v0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->sampleBytesTransferred:J

    .line 305
    .line 306
    iget-wide v4, v0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->bitrateEstimate:J

    .line 307
    .line 308
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->maybeNotifyBandwidthSample(IJJ)V

    .line 309
    .line 310
    .line 311
    iput-wide v6, v0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->sampleStartTimeMs:J

    .line 312
    .line 313
    const-wide/16 v1, 0x0

    .line 314
    .line 315
    iput-wide v1, v0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->sampleBytesTransferred:J

    .line 316
    .line 317
    iput-wide v1, v0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->totalElapsedTimeMs:J

    .line 318
    .line 319
    iput-wide v1, v0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->totalBytesTransferred:J

    .line 320
    .line 321
    :cond_2
    return-void
.end method


# virtual methods
.method public addEventListener(Landroid/os/Handler;Lcom/google/android/exoplayer2/upstream/BandwidthMeter$EventListener;)V
    .locals 1

    .line 1
    const-string v0, "eventHandler"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "eventListener"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->eventDispatcher:Lcom/google/android/exoplayer2/util/EventDispatcher;

    .line 12
    .line 13
    invoke-virtual {p0, p1, p2}, Lcom/google/android/exoplayer2/util/EventDispatcher;->addListener(Landroid/os/Handler;Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public declared-synchronized getBitrateEstimate()J
    .locals 7

    .line 1
    const-string v0, "getBitrateEstimate() Overriding bitrateEstimate to "

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-virtual {v1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getForcedBitrateEstimate()J

    .line 9
    .line 10
    .line 11
    move-result-wide v2

    .line 12
    invoke-virtual {v1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isForceTrackSelectionEnabled()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    const-wide/16 v4, 0x0

    .line 19
    .line 20
    cmp-long v1, v2, v4

    .line 21
    .line 22
    if-lez v1, :cond_0

    .line 23
    .line 24
    sget-object v1, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->TAG:Ljava/lang/String;

    .line 25
    .line 26
    iget-wide v4, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->bitrateEstimate:J

    .line 27
    .line 28
    new-instance v6, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v6, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v6, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string v0, " bps from "

    .line 37
    .line 38
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v6, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string v0, " bps"

    .line 45
    .line 46
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-static {v1, v0}, Lcom/google/android/exoplayer2/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    .line 55
    .line 56
    monitor-exit p0

    .line 57
    return-wide v2

    .line 58
    :catchall_0
    move-exception v0

    .line 59
    goto :goto_0

    .line 60
    :cond_0
    :try_start_1
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->bitrateEstimate:J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 61
    .line 62
    monitor-exit p0

    .line 63
    return-wide v0

    .line 64
    :goto_0
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 65
    throw v0
.end method

.method public getTransferListener()Lcom/google/android/exoplayer2/upstream/TransferListener;
    .locals 0

    .line 1
    return-object p0
.end method

.method public declared-synchronized onBytesTransferred(Lcom/google/android/exoplayer2/upstream/DataSource;Lcom/google/android/exoplayer2/upstream/DataSpec;ZI)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "source"

    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string p1, "dataSpec"

    .line 8
    .line 9
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    if-nez p3, :cond_0

    .line 13
    .line 14
    monitor-exit p0

    .line 15
    return-void

    .line 16
    :cond_0
    :try_start_1
    iget-wide p1, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->sampleBytesTransferred:J

    .line 17
    .line 18
    int-to-long p3, p4

    .line 19
    add-long/2addr p1, p3

    .line 20
    iput-wide p1, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->sampleBytesTransferred:J

    .line 21
    .line 22
    const-string p1, "ADD"

    .line 23
    .line 24
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->updateBitrateEstimate(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    .line 26
    .line 27
    monitor-exit p0

    .line 28
    return-void

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 31
    throw p1
.end method

.method public declared-synchronized onTransferEnd(Lcom/google/android/exoplayer2/upstream/DataSource;Lcom/google/android/exoplayer2/upstream/DataSpec;Z)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "source"

    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string p1, "dataSpec"

    .line 8
    .line 9
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    if-nez p3, :cond_0

    .line 13
    .line 14
    monitor-exit p0

    .line 15
    return-void

    .line 16
    :cond_0
    :try_start_1
    const-string p1, "END"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->updateBitrateEstimate(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget p1, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->streamCount:I

    .line 22
    .line 23
    add-int/lit8 p1, p1, -0x1

    .line 24
    .line 25
    iput p1, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->streamCount:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 26
    .line 27
    monitor-exit p0

    .line 28
    return-void

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 31
    throw p1
.end method

.method public onTransferInitializing(Lcom/google/android/exoplayer2/upstream/DataSource;Lcom/google/android/exoplayer2/upstream/DataSpec;Z)V
    .locals 0

    .line 1
    const-string p0, "source"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "dataSpec"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public declared-synchronized onTransferStart(Lcom/google/android/exoplayer2/upstream/DataSource;Lcom/google/android/exoplayer2/upstream/DataSpec;Z)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "source"

    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string p1, "dataSpec"

    .line 8
    .line 9
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    if-nez p3, :cond_0

    .line 13
    .line 14
    monitor-exit p0

    .line 15
    return-void

    .line 16
    :cond_0
    :try_start_1
    iget p1, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->streamCount:I

    .line 17
    .line 18
    if-nez p1, :cond_1

    .line 19
    .line 20
    iget-wide p1, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->sampleStartTimeMs:J

    .line 21
    .line 22
    const-wide/16 v0, 0x0

    .line 23
    .line 24
    cmp-long p1, p1, v0

    .line 25
    .line 26
    if-nez p1, :cond_1

    .line 27
    .line 28
    iget-object p1, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->clock:Lcom/google/android/exoplayer2/util/Clock;

    .line 29
    .line 30
    invoke-interface {p1}, Lcom/google/android/exoplayer2/util/Clock;->elapsedRealtime()J

    .line 31
    .line 32
    .line 33
    move-result-wide p1

    .line 34
    iput-wide p1, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->sampleStartTimeMs:J

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    move-exception p1

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    :goto_0
    iget p1, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->streamCount:I

    .line 40
    .line 41
    add-int/lit8 p1, p1, 0x1

    .line 42
    .line 43
    iput p1, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->streamCount:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 44
    .line 45
    monitor-exit p0

    .line 46
    return-void

    .line 47
    :goto_1
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 48
    throw p1
.end method

.method public removeEventListener(Lcom/google/android/exoplayer2/upstream/BandwidthMeter$EventListener;)V
    .locals 1

    .line 1
    const-string v0, "eventListener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->eventDispatcher:Lcom/google/android/exoplayer2/util/EventDispatcher;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/google/android/exoplayer2/util/EventDispatcher;->removeListener(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final declared-synchronized setNetworkTypeOverride(I)V
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput p1, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->networkTypeOverride:I

    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->networkTypeOverrideSet:Z

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/MovingAverageBandwidthMeter;->onConnectivityAction()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    .line 10
    monitor-exit p0

    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 14
    throw p1
.end method
