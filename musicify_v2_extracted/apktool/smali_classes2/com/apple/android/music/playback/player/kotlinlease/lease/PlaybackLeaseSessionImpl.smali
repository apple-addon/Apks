.class public final Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00bc\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010#\n\u0002\u0008\u0004\u0018\u0000 \u0082\u00012\u00020\u0001:\u0002\u0082\u0001B1\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0007\u0012\u0008\u0008\u0002\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u0019J \u0010\"\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0096@\u00a2\u0006\u0004\u0008 \u0010!J \u0010$\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0096@\u00a2\u0006\u0004\u0008#\u0010!J \u0010&\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0096@\u00a2\u0006\u0004\u0008%\u0010!J\u000f\u0010\'\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\'\u0010\u000fJ\u000f\u0010(\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008(\u0010\u000fJ\u000f\u0010*\u001a\u00020)H\u0016\u00a2\u0006\u0004\u0008*\u0010+J\u000f\u0010-\u001a\u00020,H\u0016\u00a2\u0006\u0004\u0008-\u0010.J\u000f\u0010/\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008/\u0010\u000fJ\u0010\u00100\u001a\u00020\rH\u0082@\u00a2\u0006\u0004\u00080\u00101J\u0018\u00104\u001a\u00020\r2\u0006\u00103\u001a\u000202H\u0082@\u00a2\u0006\u0004\u00084\u00105J!\u00109\u001a\u0004\u0018\u0001082\u0006\u00103\u001a\u0002022\u0006\u00107\u001a\u000206H\u0002\u00a2\u0006\u0004\u00089\u0010:J\u001f\u0010=\u001a\u00020\r2\u0006\u0010<\u001a\u00020;2\u0006\u00103\u001a\u000202H\u0002\u00a2\u0006\u0004\u0008=\u0010>J\u0019\u0010?\u001a\u00020\u00102\u0008\u00107\u001a\u0004\u0018\u000106H\u0002\u00a2\u0006\u0004\u0008?\u0010@J\u0018\u0010B\u001a\u00020\r2\u0006\u00103\u001a\u00020AH\u0082@\u00a2\u0006\u0004\u0008B\u0010CJ\u0010\u0010D\u001a\u00020\rH\u0082@\u00a2\u0006\u0004\u0008D\u00101J\u0017\u0010F\u001a\u00020\r2\u0006\u0010E\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008F\u0010\u0015J\u000f\u0010G\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008G\u0010\u000fJ\u000f\u0010H\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008H\u0010\u000fJ\u000f\u0010I\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008I\u0010\u000fJ\u000f\u0010J\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008J\u0010\u0012J\u000f\u0010K\u001a\u00020,H\u0002\u00a2\u0006\u0004\u0008K\u0010.J.\u0010P\u001a\u00020\u001f2\u0008\u0010L\u001a\u0004\u0018\u00010)2\u0006\u0010N\u001a\u00020M2\n\u0008\u0002\u0010O\u001a\u0004\u0018\u00010,H\u0082@\u00a2\u0006\u0004\u0008P\u0010QJ\u0017\u0010S\u001a\u00020\r2\u0006\u0010R\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008S\u0010TJ\u0017\u0010V\u001a\u00020\r2\u0006\u0010U\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008V\u0010TJ\u000f\u0010W\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008W\u0010\u000fJ\u0018\u0010Y\u001a\u00020\r2\u0006\u0010X\u001a\u00020\u001fH\u0082@\u00a2\u0006\u0004\u0008Y\u0010ZJ\u001f\u0010[\u001a\u0002082\u0006\u0010L\u001a\u00020)2\u0006\u00107\u001a\u000206H\u0002\u00a2\u0006\u0004\u0008[\u0010\\J\u001f\u0010_\u001a\u0002082\u0006\u0010L\u001a\u00020)2\u0006\u0010^\u001a\u00020]H\u0002\u00a2\u0006\u0004\u0008_\u0010`J\u0017\u0010a\u001a\u00020\r2\u0006\u00103\u001a\u00020\u0003H\u0002\u00a2\u0006\u0004\u0008a\u0010bJ#\u0010f\u001a\u00020\r2\u0006\u00103\u001a\u00020\u00032\n\u0010e\u001a\u00060cj\u0002`dH\u0002\u00a2\u0006\u0004\u0008f\u0010gR\u001a\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0004\u0010hR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010iR\u0014\u0010\u0008\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010jR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010kR\u0016\u0010l\u001a\u00020)8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008l\u0010mR\u0016\u0010n\u001a\u00020)8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008n\u0010mR\u0016\u0010o\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008o\u0010pR\u0018\u0010r\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008r\u0010sR\u0016\u0010t\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008t\u0010pR\u0018\u0010u\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008u\u0010vR\u0014\u0010x\u001a\u00020w8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008x\u0010yR\u0016\u0010z\u001a\u00020)8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008z\u0010mR\"\u0010{\u001a\u00020\u001d8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008{\u0010m\u001a\u0004\u0008|\u0010+\"\u0004\u0008}\u0010~R\u001d\u0010\u0080\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u00160\u007f8\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0080\u0001\u0010\u0081\u0001\u00a8\u0006\u0083\u0001"
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession;",
        "LPj/h;",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;",
        "operations",
        "LNj/G;",
        "scope",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;",
        "requestExecutor",
        "",
        "leaseExpirationBufferSeconds",
        "<init>",
        "(LPj/h;LNj/G;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;D)V",
        "",
        "start",
        "()V",
        "",
        "refreshesAutomatically",
        "()Z",
        "value",
        "setRefreshesAutomatically",
        "(Z)V",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession$Listener;",
        "listener",
        "addListener",
        "(Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession$Listener;)V",
        "removeListener",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseMessage;",
        "message",
        "LHj/a;",
        "timeout",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;",
        "getAsset-8Mi8wO0",
        "(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseMessage;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "getAsset",
        "beginLease-8Mi8wO0",
        "beginLease",
        "refreshLease-8Mi8wO0",
        "refreshLease",
        "endLease",
        "cancelAllAssetRequests",
        "",
        "getNextSequence",
        "()J",
        "",
        "getCurrentLeaseInformation",
        "()Ljava/lang/String;",
        "release",
        "processOperations",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;",
        "op",
        "handleRequestAsset",
        "(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;",
        "playbackItem",
        "Lcom/apple/android/music/playback/model/MediaAssetInfo;",
        "resolveMediaAsset",
        "(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;)Lcom/apple/android/music/playback/model/MediaAssetInfo;",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;",
        "error",
        "handleAssetError",
        "(Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;)V",
        "playbackItemHasHlsAsset",
        "(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;)Z",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;",
        "handleRequestLease",
        "(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "handleRefreshNow",
        "enabled",
        "handleSetAutoRefresh",
        "handleEndLease",
        "handleCancelPending",
        "handleRelease",
        "isLeaseExpired",
        "getLeaseInfo",
        "itemId",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;",
        "action",
        "playbackQueryParams",
        "executeLeaseRequest",
        "(Ljava/lang/Long;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "durationSeconds",
        "updateLeaseExpiration",
        "(D)V",
        "leaseDurationSeconds",
        "scheduleAutoRefreshIfNeeded",
        "scheduleAutoRefresh",
        "response",
        "handleOfflineSlotRequest",
        "(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "createHlsMediaAssetInfo",
        "(JLcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;)Lcom/apple/android/music/playback/model/MediaAssetInfo;",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;",
        "playbackAsset",
        "createMediaAssetInfo",
        "(JLcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;)Lcom/apple/android/music/playback/model/MediaAssetInfo;",
        "completeWithReleased",
        "(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;)V",
        "Ljava/lang/Exception;",
        "Lkotlin/Exception;",
        "e",
        "completeWithError",
        "(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;Ljava/lang/Exception;)V",
        "LPj/h;",
        "LNj/G;",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;",
        "D",
        "leaseExpirationTimePoint",
        "J",
        "nextRefreshTimePoint",
        "_refreshesAutomatically",
        "Z",
        "LNj/r0;",
        "autoRefreshJob",
        "LNj/r0;",
        "released",
        "latestLeaseResponse",
        "Ljava/lang/String;",
        "Ljava/util/concurrent/atomic/AtomicLong;",
        "operationSequence",
        "Ljava/util/concurrent/atomic/AtomicLong;",
        "cancelBeforeSequence",
        "automaticRefreshTimeout",
        "getAutomaticRefreshTimeout-UwyO8pc",
        "setAutomaticRefreshTimeout-LRDsOJo",
        "(J)V",
        "",
        "listeners",
        "Ljava/util/Set;",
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
.field public static final ASSET_ERROR_FLAVOR_LIST:I = -0x2

.field public static final ASSET_ERROR_SONG_LIST:I = -0x1

.field public static final ASSET_REQUEST_CANCELLED:I = 0x2

.field public static final Companion:Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$Companion;

.field private static final DBL_EPSILON:D

.field public static final DEFAULT_LEASE_EXPIRATION_BUFFER_SECONDS:D = 90.0

.field private static final INSTANT_MIN_EPOCH:J = -0x8000000000000000L

.field private static final TAG:Ljava/lang/String; = "PlaybackLeaseSession"


# instance fields
.field private _refreshesAutomatically:Z

.field private autoRefreshJob:LNj/r0;

.field private automaticRefreshTimeout:J

.field private volatile cancelBeforeSequence:J

.field private latestLeaseResponse:Ljava/lang/String;

.field private final leaseExpirationBufferSeconds:D

.field private leaseExpirationTimePoint:J

.field private final listeners:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession$Listener;",
            ">;"
        }
    .end annotation
.end field

.field private nextRefreshTimePoint:J

.field private final operationSequence:Ljava/util/concurrent/atomic/AtomicLong;

.field private final operations:LPj/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LPj/h<",
            "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;",
            ">;"
        }
    .end annotation
.end field

.field private released:Z

.field private final requestExecutor:Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;

.field private final scope:LNj/G;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->Companion:Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$Companion;

    .line 8
    .line 9
    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    .line 10
    .line 11
    invoke-static {v0, v1}, Ljava/lang/Math;->ulp(D)D

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    sput-wide v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->DBL_EPSILON:D

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>(LPj/h;LNj/G;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;D)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LPj/h<",
            "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;",
            ">;",
            "LNj/G;",
            "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;",
            "D)V"
        }
    .end annotation

    const-string v0, "operations"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "scope"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "requestExecutor"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->operations:LPj/h;

    .line 3
    iput-object p2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->scope:LNj/G;

    .line 4
    iput-object p3, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->requestExecutor:Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;

    .line 5
    iput-wide p4, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->leaseExpirationBufferSeconds:D

    const-wide/high16 p1, -0x8000000000000000L

    .line 6
    iput-wide p1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->leaseExpirationTimePoint:J

    .line 7
    iput-wide p1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->nextRefreshTimePoint:J

    .line 8
    new-instance p3, Ljava/util/concurrent/atomic/AtomicLong;

    const-wide/16 p4, 0x0

    invoke-direct {p3, p4, p5}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    iput-object p3, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->operationSequence:Ljava/util/concurrent/atomic/AtomicLong;

    .line 9
    iput-wide p1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->cancelBeforeSequence:J

    .line 10
    sget p1, LHj/a;->d:I

    const/16 p1, 0xa

    sget-object p2, LHj/c;->SECONDS:LHj/c;

    invoke-static {p1, p2}, LGj/a;->u(ILHj/c;)J

    move-result-wide p1

    iput-wide p1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->automaticRefreshTimeout:J

    .line 11
    new-instance p1, Ljava/util/LinkedHashSet;

    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->listeners:Ljava/util/Set;

    return-void
.end method

.method public synthetic constructor <init>(LPj/h;LNj/G;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;DILkotlin/jvm/internal/g;)V
    .locals 6

    and-int/lit8 p7, p6, 0x4

    if-eqz p7, :cond_0

    .line 12
    sget-object p3, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutorFactory;->INSTANCE:Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutorFactory;

    invoke-virtual {p3}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutorFactory;->create()Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;

    move-result-object p3

    :cond_0
    move-object v3, p3

    and-int/lit8 p3, p6, 0x8

    if-eqz p3, :cond_1

    const-wide p4, 0x4056800000000000L    # 90.0

    :cond_1
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-wide v4, p4

    .line 13
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;-><init>(LPj/h;LNj/G;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;D)V

    return-void
.end method

.method public static final synthetic access$executeLeaseRequest(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;Ljava/lang/Long;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->executeLeaseRequest(Ljava/lang/Long;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getOperations$p(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;)LPj/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->operations:LPj/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getReleased$p(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->released:Z

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic access$handleOfflineSlotRequest(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->handleOfflineSlotRequest(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$handleRefreshNow(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->handleRefreshNow(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$handleRequestAsset(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->handleRequestAsset(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$handleRequestLease(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->handleRequestLease(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$processOperations(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->processOperations(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final completeWithError(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    instance-of p0, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->getResult()LNj/r;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {p2}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    new-instance p2, Lai/q;

    .line 16
    .line 17
    invoke-direct {p2, p1}, Lai/q;-><init>(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-interface {p0, p2}, LNj/r;->u(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    instance-of p0, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;

    .line 25
    .line 26
    if-eqz p0, :cond_1

    .line 27
    .line 28
    check-cast p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;

    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;->getResult()LNj/r;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 35
    .line 36
    invoke-interface {p0, p1}, LNj/r;->u(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_1
    instance-of p0, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$GetLeaseInfo;

    .line 41
    .line 42
    if-eqz p0, :cond_2

    .line 43
    .line 44
    check-cast p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$GetLeaseInfo;

    .line 45
    .line 46
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$GetLeaseInfo;->getResult()LNj/r;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    const-string p1, ""

    .line 51
    .line 52
    invoke-interface {p0, p1}, LNj/r;->u(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_2
    instance-of p0, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$IsLeaseExpired;

    .line 57
    .line 58
    if-eqz p0, :cond_3

    .line 59
    .line 60
    check-cast p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$IsLeaseExpired;

    .line 61
    .line 62
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$IsLeaseExpired;->getResult()LNj/r;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 67
    .line 68
    invoke-interface {p0, p1}, LNj/r;->u(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    :cond_3
    return-void
.end method

.method private final completeWithReleased(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;)V
    .locals 1

    .line 1
    instance-of p0, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->getResult()LNj/r;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    new-instance p1, Landroid/os/OperationCanceledException;

    .line 12
    .line 13
    const-string v0, "Released"

    .line 14
    .line 15
    invoke-direct {p1, v0}, Landroid/os/OperationCanceledException;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-static {p1}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    new-instance v0, Lai/q;

    .line 23
    .line 24
    invoke-direct {v0, p1}, Lai/q;-><init>(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {p0, v0}, LNj/r;->u(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    instance-of p0, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;

    .line 32
    .line 33
    if-eqz p0, :cond_1

    .line 34
    .line 35
    check-cast p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;

    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;->getResult()LNj/r;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 42
    .line 43
    invoke-interface {p0, p1}, LNj/r;->u(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_1
    instance-of p0, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$GetLeaseInfo;

    .line 48
    .line 49
    if-eqz p0, :cond_2

    .line 50
    .line 51
    check-cast p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$GetLeaseInfo;

    .line 52
    .line 53
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$GetLeaseInfo;->getResult()LNj/r;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    const-string p1, ""

    .line 58
    .line 59
    invoke-interface {p0, p1}, LNj/r;->u(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_2
    instance-of p0, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$IsLeaseExpired;

    .line 64
    .line 65
    if-eqz p0, :cond_3

    .line 66
    .line 67
    check-cast p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$IsLeaseExpired;

    .line 68
    .line 69
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$IsLeaseExpired;->getResult()LNj/r;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 74
    .line 75
    invoke-interface {p0, p1}, LNj/r;->u(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    :cond_3
    return-void
.end method

.method private final createHlsMediaAssetInfo(JLcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;)Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .locals 9

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 2
    .line 3
    const/4 v7, 0x7

    .line 4
    sget-object v8, Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;->HLS_SUBPLAYBACK_DISPATCH:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 5
    .line 6
    const-string v5, "HLS"

    .line 7
    .line 8
    const/4 v6, 0x3

    .line 9
    move-wide v3, p1

    .line 10
    move-wide v1, p1

    .line 11
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/playback/model/MediaAssetInfo;-><init>(JJLjava/lang/String;IILcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p3}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->getHlsKeyCertUrl()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {v0, p0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setKeyCertUrl(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p3}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->getHlsKeyServerUrl()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {v0, p0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setKeyServerUrl(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p3}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->getHlsPlaylistUrl()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-virtual {v0, p0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setDownloadUrl(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p3}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->getKeyServerProtocolType()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {v0, p0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setKeyServerProtocolType(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    return-object v0
.end method

.method private final createMediaAssetInfo(JLcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;)Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .locals 17

    .line 1
    invoke-virtual/range {p3 .. p3}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;->getSinfs()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_6

    .line 6
    .line 7
    check-cast v0, Ljava/util/Collection;

    .line 8
    .line 9
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x1

    .line 14
    xor-int/2addr v0, v1

    .line 15
    if-ne v0, v1, :cond_6

    .line 16
    .line 17
    new-instance v2, Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 18
    .line 19
    invoke-virtual/range {p3 .. p3}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;->getFlavor()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v7

    .line 23
    const/4 v9, 0x3

    .line 24
    sget-object v10, Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;->PROGRESSIVE_DOWNLOAD:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 25
    .line 26
    const/4 v8, 0x3

    .line 27
    move-wide/from16 v5, p1

    .line 28
    .line 29
    move-wide/from16 v3, p1

    .line 30
    .line 31
    invoke-direct/range {v2 .. v10}, Lcom/apple/android/music/playback/model/MediaAssetInfo;-><init>(JJLjava/lang/String;IILcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual/range {p3 .. p3}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;->getURL()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v2, v0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setDownloadUrl(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual/range {p3 .. p3}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;->getDownloadKey()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v2, v0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setDownloadKey(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual/range {p3 .. p3}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;->getFileSize()Ljava/lang/Long;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    if-eqz v0, :cond_0

    .line 53
    .line 54
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 55
    .line 56
    .line 57
    move-result-wide v3

    .line 58
    invoke-virtual {v2, v3, v4}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setFileSize(J)V

    .line 59
    .line 60
    .line 61
    :cond_0
    invoke-virtual/range {p3 .. p3}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;->getSinfs()Ljava/util/List;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    check-cast v0, Ljava/lang/Iterable;

    .line 66
    .line 67
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    if-eqz v3, :cond_5

    .line 76
    .line 77
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    check-cast v3, Lcom/apple/android/music/playback/player/kotlinlease/lease/Sinf;

    .line 82
    .line 83
    invoke-virtual {v3}, Lcom/apple/android/music/playback/player/kotlinlease/lease/Sinf;->component1()Ljava/lang/Integer;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    invoke-virtual {v3}, Lcom/apple/android/music/playback/player/kotlinlease/lease/Sinf;->component2()[B

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    invoke-virtual {v3}, Lcom/apple/android/music/playback/player/kotlinlease/lease/Sinf;->component3()[B

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    array-length v6, v5

    .line 96
    const/4 v7, 0x0

    .line 97
    if-nez v6, :cond_2

    .line 98
    .line 99
    move v6, v1

    .line 100
    goto :goto_1

    .line 101
    :cond_2
    move v6, v7

    .line 102
    :goto_1
    if-nez v6, :cond_1

    .line 103
    .line 104
    array-length v6, v3

    .line 105
    if-nez v6, :cond_3

    .line 106
    .line 107
    move v6, v1

    .line 108
    goto :goto_2

    .line 109
    :cond_3
    move v6, v7

    .line 110
    :goto_2
    if-nez v6, :cond_1

    .line 111
    .line 112
    if-eqz v4, :cond_4

    .line 113
    .line 114
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 115
    .line 116
    .line 117
    move-result v7

    .line 118
    :cond_4
    invoke-virtual {v2, v7, v5, v3}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->addSinf(I[B[B)V

    .line 119
    .line 120
    .line 121
    goto :goto_0

    .line 122
    :cond_5
    return-object v2

    .line 123
    :cond_6
    new-instance v8, Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 124
    .line 125
    invoke-virtual/range {p3 .. p3}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;->getFlavor()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v13

    .line 129
    const/4 v15, 0x1

    .line 130
    sget-object v16, Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;->PROGRESSIVE_DOWNLOAD:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 131
    .line 132
    const/4 v14, 0x3

    .line 133
    move-wide/from16 v11, p1

    .line 134
    .line 135
    move-wide/from16 v9, p1

    .line 136
    .line 137
    invoke-direct/range {v8 .. v16}, Lcom/apple/android/music/playback/model/MediaAssetInfo;-><init>(JJLjava/lang/String;IILcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual/range {p3 .. p3}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;->getURL()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    invoke-virtual {v8, v0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setDownloadUrl(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    invoke-virtual/range {p3 .. p3}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;->getDownloadKey()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    invoke-virtual {v8, v0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setDownloadKey(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual/range {p3 .. p3}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;->getFileSize()Ljava/lang/Long;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    if-eqz v0, :cond_7

    .line 159
    .line 160
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 161
    .line 162
    .line 163
    move-result-wide v0

    .line 164
    goto :goto_3

    .line 165
    :cond_7
    const-wide/16 v0, 0x0

    .line 166
    .line 167
    :goto_3
    invoke-virtual {v8, v0, v1}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->setFileSize(J)V

    .line 168
    .line 169
    .line 170
    return-object v8
.end method

.method private final executeLeaseRequest(Ljava/lang/Long;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Long;",
            "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p4, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$executeLeaseRequest$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$executeLeaseRequest$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$executeLeaseRequest$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$executeLeaseRequest$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$executeLeaseRequest$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p4}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$executeLeaseRequest$1;-><init>(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p4, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$executeLeaseRequest$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$executeLeaseRequest$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$executeLeaseRequest$1;->L$0:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;

    .line 42
    .line 43
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    return-object p0

    .line 47
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 48
    .line 49
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 50
    .line 51
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p0

    .line 55
    :cond_2
    iget-object p0, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$executeLeaseRequest$1;->L$2:Ljava/lang/Object;

    .line 56
    .line 57
    move-object p2, p0

    .line 58
    check-cast p2, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;

    .line 59
    .line 60
    iget-object p0, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$executeLeaseRequest$1;->L$1:Ljava/lang/Object;

    .line 61
    .line 62
    move-object p1, p0

    .line 63
    check-cast p1, Ljava/lang/Long;

    .line 64
    .line 65
    iget-object p0, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$executeLeaseRequest$1;->L$0:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;

    .line 68
    .line 69
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_3
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    iget-object p4, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->requestExecutor:Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;

    .line 80
    .line 81
    iput-object p0, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$executeLeaseRequest$1;->L$0:Ljava/lang/Object;

    .line 82
    .line 83
    iput-object p1, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$executeLeaseRequest$1;->L$1:Ljava/lang/Object;

    .line 84
    .line 85
    iput-object p2, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$executeLeaseRequest$1;->L$2:Ljava/lang/Object;

    .line 86
    .line 87
    iput v4, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$executeLeaseRequest$1;->label:I

    .line 88
    .line 89
    invoke-interface {p4, p1, p2, p3, v0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;->execute(Ljava/lang/Long;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p4

    .line 93
    if-ne p4, v1, :cond_4

    .line 94
    .line 95
    goto/16 :goto_6

    .line 96
    .line 97
    :cond_4
    :goto_1
    check-cast p4, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;

    .line 98
    .line 99
    new-instance p3, Ljava/lang/StringBuilder;

    .line 100
    .line 101
    const-string v2, "action: "

    .line 102
    .line 103
    invoke-direct {p3, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    const-string p2, ", response: "

    .line 110
    .line 111
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    iput-object p2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->latestLeaseResponse:Ljava/lang/String;

    .line 122
    .line 123
    invoke-virtual {p4}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->getDidEndLease()Z

    .line 124
    .line 125
    .line 126
    invoke-virtual {p4}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->getFailureType()Ljava/lang/Integer;

    .line 127
    .line 128
    .line 129
    invoke-virtual {p4}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->getStatus()Ljava/lang/Double;

    .line 130
    .line 131
    .line 132
    invoke-virtual {p4}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->getHttpStatusCode()Ljava/lang/Integer;

    .line 133
    .line 134
    .line 135
    invoke-virtual {p4}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->getLeaseDurationInSeconds()D

    .line 136
    .line 137
    .line 138
    invoke-virtual {p4}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->getSubKeyBag()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object p2

    .line 142
    if-eqz p2, :cond_5

    .line 143
    .line 144
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 145
    .line 146
    .line 147
    move-result p2

    .line 148
    new-instance p3, Ljava/lang/Integer;

    .line 149
    .line 150
    invoke-direct {p3, p2}, Ljava/lang/Integer;-><init>(I)V

    .line 151
    .line 152
    .line 153
    :cond_5
    invoke-virtual {p4}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->getKeyBag()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object p2

    .line 157
    if-eqz p2, :cond_6

    .line 158
    .line 159
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 160
    .line 161
    .line 162
    move-result p2

    .line 163
    new-instance p3, Ljava/lang/Integer;

    .line 164
    .line 165
    invoke-direct {p3, p2}, Ljava/lang/Integer;-><init>(I)V

    .line 166
    .line 167
    .line 168
    :cond_6
    invoke-virtual {p4}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->getPlaybackItemList()Ljava/util/List;

    .line 169
    .line 170
    .line 171
    move-result-object p2

    .line 172
    if-eqz p2, :cond_7

    .line 173
    .line 174
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 175
    .line 176
    .line 177
    move-result p2

    .line 178
    new-instance p3, Ljava/lang/Integer;

    .line 179
    .line 180
    invoke-direct {p3, p2}, Ljava/lang/Integer;-><init>(I)V

    .line 181
    .line 182
    .line 183
    :cond_7
    invoke-virtual {p4}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->getDidEndLease()Z

    .line 184
    .line 185
    .line 186
    move-result p2

    .line 187
    if-eqz p2, :cond_9

    .line 188
    .line 189
    iget-object p2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->listeners:Ljava/util/Set;

    .line 190
    .line 191
    check-cast p2, Ljava/lang/Iterable;

    .line 192
    .line 193
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 194
    .line 195
    .line 196
    move-result-object p2

    .line 197
    :goto_2
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 198
    .line 199
    .line 200
    move-result p3

    .line 201
    if-eqz p3, :cond_9

    .line 202
    .line 203
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object p3

    .line 207
    check-cast p3, Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession$Listener;

    .line 208
    .line 209
    invoke-virtual {p4}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->getError()Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;

    .line 210
    .line 211
    .line 212
    move-result-object v2

    .line 213
    if-eqz v2, :cond_8

    .line 214
    .line 215
    invoke-virtual {v2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;->getErrorCode()I

    .line 216
    .line 217
    .line 218
    move-result v2

    .line 219
    goto :goto_3

    .line 220
    :cond_8
    const/4 v2, 0x0

    .line 221
    :goto_3
    invoke-interface {p3, v2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession$Listener;->onLeaseEnded(I)V

    .line 222
    .line 223
    .line 224
    goto :goto_2

    .line 225
    :cond_9
    invoke-virtual {p4}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->getError()Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;

    .line 226
    .line 227
    .line 228
    move-result-object p2

    .line 229
    const/4 p3, 0x0

    .line 230
    if-eqz p2, :cond_b

    .line 231
    .line 232
    iget-object v2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->listeners:Ljava/util/Set;

    .line 233
    .line 234
    check-cast v2, Ljava/lang/Iterable;

    .line 235
    .line 236
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 237
    .line 238
    .line 239
    move-result-object v2

    .line 240
    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 241
    .line 242
    .line 243
    move-result v4

    .line 244
    if-eqz v4, :cond_b

    .line 245
    .line 246
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    move-result-object v4

    .line 250
    check-cast v4, Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession$Listener;

    .line 251
    .line 252
    invoke-virtual {p2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;->getErrorCode()I

    .line 253
    .line 254
    .line 255
    move-result v5

    .line 256
    if-eqz p1, :cond_a

    .line 257
    .line 258
    invoke-virtual {p1}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v6

    .line 262
    goto :goto_5

    .line 263
    :cond_a
    move-object v6, p3

    .line 264
    :goto_5
    invoke-interface {v4, v5, v6}, Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession$Listener;->onError(ILjava/lang/String;)V

    .line 265
    .line 266
    .line 267
    goto :goto_4

    .line 268
    :cond_b
    iput-object p4, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$executeLeaseRequest$1;->L$0:Ljava/lang/Object;

    .line 269
    .line 270
    iput-object p3, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$executeLeaseRequest$1;->L$1:Ljava/lang/Object;

    .line 271
    .line 272
    iput-object p3, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$executeLeaseRequest$1;->L$2:Ljava/lang/Object;

    .line 273
    .line 274
    iput v3, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$executeLeaseRequest$1;->label:I

    .line 275
    .line 276
    invoke-direct {p0, p4, v0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->handleOfflineSlotRequest(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    move-result-object p0

    .line 280
    if-ne p0, v1, :cond_c

    .line 281
    .line 282
    :goto_6
    return-object v1

    .line 283
    :cond_c
    return-object p4
.end method

.method public static synthetic executeLeaseRequest$default(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;Ljava/lang/Long;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;Ljava/lang/String;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    and-int/lit8 p5, p5, 0x4

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->executeLeaseRequest(Ljava/lang/Long;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private final getLeaseInfo()Ljava/lang/String;
    .locals 6

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->Companion:Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$Companion;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$Companion;->getInstance()Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;->fairplaySubscriptionStatus()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    new-instance v1, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    iget-boolean v2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->_refreshesAutomatically:Z

    .line 17
    .line 18
    new-instance v3, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    const-string v4, "refreshesAutomatically="

    .line 21
    .line 22
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget-wide v2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->leaseExpirationTimePoint:J

    .line 36
    .line 37
    new-instance v4, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    const-string v5, ", leaseExpiration="

    .line 40
    .line 41
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v4, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    iget-wide v2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->nextRefreshTimePoint:J

    .line 55
    .line 56
    new-instance v4, Ljava/lang/StringBuilder;

    .line 57
    .line 58
    const-string v5, ", nextRefresh="

    .line 59
    .line 60
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v4, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    new-instance v2, Ljava/lang/StringBuilder;

    .line 74
    .line 75
    const-string v3, ", fairplaySubscriptionStatus="

    .line 76
    .line 77
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->latestLeaseResponse:Ljava/lang/String;

    .line 91
    .line 92
    new-instance v0, Ljava/lang/StringBuilder;

    .line 93
    .line 94
    const-string v2, ", latestLeaseResponse="

    .line 95
    .line 96
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    return-object p0
.end method

.method private final handleAssetError(Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;)V
    .locals 6

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;->getErrorCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;->getDescription()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const/4 v1, -0x2

    .line 10
    const/16 v2, 0xeba

    .line 11
    .line 12
    if-eq v0, v1, :cond_3

    .line 13
    .line 14
    const/4 v1, -0x1

    .line 15
    if-eq v0, v1, :cond_2

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    if-eq v0, v1, :cond_1

    .line 19
    .line 20
    if-eq v0, v2, :cond_0

    .line 21
    .line 22
    new-instance p0, Lcom/apple/android/music/playback/model/InvalidAssetException;

    .line 23
    .line 24
    invoke-virtual {p2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->getItemId()J

    .line 25
    .line 26
    .line 27
    move-result-wide v3

    .line 28
    new-instance v1, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    const-string v5, "Invalid asset response: "

    .line 31
    .line 32
    invoke-direct {v1, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v3, " errorCode: "

    .line 39
    .line 40
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v3, " errorMessage: "

    .line 47
    .line 48
    invoke-static {v1, v3, p1}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-direct {p0, v1}, Lcom/apple/android/music/playback/model/InvalidAssetException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-static {p0}, Ldc/c;->c(Ljava/lang/Throwable;)V

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->getItemId()J

    .line 60
    .line 61
    .line 62
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->listeners:Ljava/util/Set;

    .line 63
    .line 64
    check-cast p0, Ljava/lang/Iterable;

    .line 65
    .line 66
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-eqz v1, :cond_4

    .line 75
    .line 76
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    check-cast v1, Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession$Listener;

    .line 81
    .line 82
    invoke-virtual {p2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->getItemId()J

    .line 83
    .line 84
    .line 85
    move-result-wide v3

    .line 86
    invoke-static {v3, v4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    invoke-interface {v1, v0, v3}, Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession$Listener;->onError(ILjava/lang/String;)V

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_1
    invoke-virtual {p2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->getResult()LNj/r;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    new-instance p1, Landroid/os/OperationCanceledException;

    .line 99
    .line 100
    const-string p2, "Asset Request was cancelled."

    .line 101
    .line 102
    invoke-direct {p1, p2}, Landroid/os/OperationCanceledException;-><init>(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    invoke-static {p1}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    new-instance p2, Lai/q;

    .line 110
    .line 111
    invoke-direct {p2, p1}, Lai/q;-><init>(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    invoke-interface {p0, p2}, LNj/r;->u(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    return-void

    .line 118
    :cond_2
    new-instance p0, Lcom/apple/android/music/playback/model/InvalidAssetSongListException;

    .line 119
    .line 120
    invoke-virtual {p2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->getItemId()J

    .line 121
    .line 122
    .line 123
    move-result-wide v3

    .line 124
    const-string v1, "Invalid asset SONG LIST for response: "

    .line 125
    .line 126
    invoke-static {v3, v4, v1}, LC3/J;->b(JLjava/lang/String;)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    invoke-direct {p0, v1}, Lcom/apple/android/music/playback/model/InvalidAssetSongListException;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    invoke-static {p0}, Ldc/c;->c(Ljava/lang/Throwable;)V

    .line 134
    .line 135
    .line 136
    goto :goto_1

    .line 137
    :cond_3
    new-instance p0, Lcom/apple/android/music/playback/model/InvalidAssetFlavorListException;

    .line 138
    .line 139
    invoke-virtual {p2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->getItemId()J

    .line 140
    .line 141
    .line 142
    move-result-wide v3

    .line 143
    const-string v1, "Invalid asset FLAVOR LIST for response: "

    .line 144
    .line 145
    invoke-static {v3, v4, v1}, LC3/J;->b(JLjava/lang/String;)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-direct {p0, v1}, Lcom/apple/android/music/playback/model/InvalidAssetFlavorListException;-><init>(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    invoke-static {p0}, Ldc/c;->c(Ljava/lang/Throwable;)V

    .line 153
    .line 154
    .line 155
    :cond_4
    :goto_1
    invoke-virtual {p2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->getResult()LNj/r;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    if-ne v0, v2, :cond_5

    .line 160
    .line 161
    new-instance p1, Lcom/apple/android/music/playback/model/ErrorConditionException;

    .line 162
    .line 163
    const-string p2, "PLAYBACK_ERRORCODE_AGE_VERIFICATION_REQUIRED"

    .line 164
    .line 165
    invoke-direct {p1, p2, v0}, Lcom/apple/android/music/playback/model/ErrorConditionException;-><init>(Ljava/lang/String;I)V

    .line 166
    .line 167
    .line 168
    goto :goto_2

    .line 169
    :cond_5
    new-instance p2, Ljava/lang/Exception;

    .line 170
    .line 171
    new-instance v1, Ljava/lang/StringBuilder;

    .line 172
    .line 173
    const-string v2, "Lease error: "

    .line 174
    .line 175
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    const-string v0, " - "

    .line 182
    .line 183
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    invoke-direct {p2, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    move-object p1, p2

    .line 197
    :goto_2
    invoke-static {p1}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 198
    .line 199
    .line 200
    move-result-object p1

    .line 201
    new-instance p2, Lai/q;

    .line 202
    .line 203
    invoke-direct {p2, p1}, Lai/q;-><init>(Ljava/lang/Object;)V

    .line 204
    .line 205
    .line 206
    invoke-interface {p0, p2}, LNj/r;->u(Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    return-void
.end method

.method private final handleCancelPending()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->operationSequence:Ljava/util/concurrent/atomic/AtomicLong;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private final handleEndLease()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->autoRefreshJob:LNj/r0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 7
    .line 8
    .line 9
    :cond_0
    iput-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->autoRefreshJob:LNj/r0;

    .line 10
    .line 11
    const-wide/high16 v0, -0x8000000000000000L

    .line 12
    .line 13
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->leaseExpirationTimePoint:J

    .line 14
    .line 15
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->nextRefreshTimePoint:J

    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->requestExecutor:Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;

    .line 18
    .line 19
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;->stopSubscriptionLease()V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private final handleOfflineSlotRequest(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleOfflineSlotRequest$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleOfflineSlotRequest$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleOfflineSlotRequest$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleOfflineSlotRequest$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleOfflineSlotRequest$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleOfflineSlotRequest$1;-><init>(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleOfflineSlotRequest$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleOfflineSlotRequest$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->getOfflineSlotAvailable()Ljava/lang/Boolean;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 56
    .line 57
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    if-eqz p1, :cond_4

    .line 62
    .line 63
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->requestExecutor:Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;

    .line 64
    .line 65
    iput v3, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleOfflineSlotRequest$1;->label:I

    .line 66
    .line 67
    invoke-interface {p0, v0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;->getSubscriptionStatus(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    if-ne p2, v1, :cond_3

    .line 72
    .line 73
    return-object v1

    .line 74
    :cond_3
    :goto_1
    check-cast p2, Ljava/lang/Integer;

    .line 75
    .line 76
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 77
    .line 78
    return-object p0
.end method

.method private final handleRefreshNow(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleRefreshNow$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleRefreshNow$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleRefreshNow$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleRefreshNow$1;->label:I

    .line 18
    .line 19
    :goto_0
    move-object v5, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleRefreshNow$1;

    .line 22
    .line 23
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleRefreshNow$1;-><init>(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;Lkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object p1, v5, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleRefreshNow$1;->result:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v1, v5, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleRefreshNow$1;->label:I

    .line 32
    .line 33
    const/4 v2, 0x1

    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    if-ne v1, v2, :cond_1

    .line 37
    .line 38
    iget-object p0, v5, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleRefreshNow$1;->L$0:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;

    .line 41
    .line 42
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    :try_start_1
    sget-object v3, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;->Renew:Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;

    .line 58
    .line 59
    iput-object p0, v5, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleRefreshNow$1;->L$0:Ljava/lang/Object;

    .line 60
    .line 61
    iput v2, v5, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleRefreshNow$1;->label:I

    .line 62
    .line 63
    const/4 v2, 0x0

    .line 64
    const/4 v4, 0x0

    .line 65
    const/4 v6, 0x4

    .line 66
    const/4 v7, 0x0

    .line 67
    move-object v1, p0

    .line 68
    invoke-static/range {v1 .. v7}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->executeLeaseRequest$default(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;Ljava/lang/Long;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;Ljava/lang/String;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    if-ne p1, v0, :cond_3

    .line 73
    .line 74
    return-object v0

    .line 75
    :cond_3
    move-object p0, v1

    .line 76
    :goto_2
    check-cast p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;

    .line 77
    .line 78
    invoke-static {p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImplKt;->isSuccessful(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;)Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    if-eqz v0, :cond_4

    .line 83
    .line 84
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->getLeaseDurationInSeconds()D

    .line 85
    .line 86
    .line 87
    move-result-wide v0

    .line 88
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->updateLeaseExpiration(D)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->getLeaseDurationInSeconds()D

    .line 92
    .line 93
    .line 94
    move-result-wide v0

    .line 95
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->scheduleAutoRefreshIfNeeded(D)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->getLeaseDurationInSeconds()D
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 99
    .line 100
    .line 101
    goto :goto_3

    .line 102
    :catch_0
    move-exception v0

    .line 103
    move-object p0, v0

    .line 104
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    :cond_4
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 108
    .line 109
    return-object p0
.end method

.method private final handleRelease()V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->released:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->autoRefreshJob:LNj/r0;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iput-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->autoRefreshJob:LNj/r0;

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->listeners:Ljava/util/Set;

    .line 15
    .line 16
    invoke-interface {p0}, Ljava/util/Set;->clear()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private final handleRequestAsset(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleRequestAsset$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleRequestAsset$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleRequestAsset$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleRequestAsset$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleRequestAsset$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleRequestAsset$1;-><init>(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleRequestAsset$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleRequestAsset$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleRequestAsset$1;->L$1:Ljava/lang/Object;

    .line 37
    .line 38
    move-object p1, p0

    .line 39
    check-cast p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;

    .line 40
    .line 41
    iget-object p0, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleRequestAsset$1;->L$0:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;

    .line 44
    .line 45
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 46
    .line 47
    .line 48
    goto :goto_2

    .line 49
    :catch_0
    move-exception v0

    .line 50
    move-object p0, v0

    .line 51
    goto/16 :goto_3

    .line 52
    .line 53
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 54
    .line 55
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 56
    .line 57
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw p0

    .line 61
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->getItemId()J

    .line 65
    .line 66
    .line 67
    :try_start_1
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->getForceLeaseAcquisition()Z

    .line 68
    .line 69
    .line 70
    move-result p2

    .line 71
    if-eqz p2, :cond_3

    .line 72
    .line 73
    sget-object p2, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;->Begin:Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_3
    sget-object p2, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;->Renew:Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;

    .line 77
    .line 78
    :goto_1
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->getItemId()J

    .line 79
    .line 80
    .line 81
    move-result-wide v4

    .line 82
    new-instance v2, Ljava/lang/Long;

    .line 83
    .line 84
    invoke-direct {v2, v4, v5}, Ljava/lang/Long;-><init>(J)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->getPlaybackQueryParams()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    iput-object p0, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleRequestAsset$1;->L$0:Ljava/lang/Object;

    .line 92
    .line 93
    iput-object p1, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleRequestAsset$1;->L$1:Ljava/lang/Object;

    .line 94
    .line 95
    iput v3, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleRequestAsset$1;->label:I

    .line 96
    .line 97
    invoke-direct {p0, v2, p2, v4, v0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->executeLeaseRequest(Ljava/lang/Long;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    if-ne p2, v1, :cond_4

    .line 102
    .line 103
    return-object v1

    .line 104
    :cond_4
    :goto_2
    check-cast p2, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;

    .line 105
    .line 106
    invoke-virtual {p2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->getError()Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    if-eqz v0, :cond_5

    .line 111
    .line 112
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->handleAssetError(Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;)V

    .line 113
    .line 114
    .line 115
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 116
    .line 117
    return-object p0

    .line 118
    :cond_5
    invoke-virtual {p2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->getPlaybackItemList()Ljava/util/List;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    const/4 v1, 0x0

    .line 123
    if-eqz v0, :cond_8

    .line 124
    .line 125
    check-cast v0, Ljava/lang/Iterable;

    .line 126
    .line 127
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    :cond_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 132
    .line 133
    .line 134
    move-result v2

    .line 135
    if-eqz v2, :cond_7

    .line 136
    .line 137
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    move-object v3, v2

    .line 142
    check-cast v3, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;

    .line 143
    .line 144
    invoke-virtual {v3}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->getSongId()J

    .line 145
    .line 146
    .line 147
    move-result-wide v3

    .line 148
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->getItemId()J

    .line 149
    .line 150
    .line 151
    move-result-wide v5

    .line 152
    cmp-long v3, v3, v5

    .line 153
    .line 154
    if-nez v3, :cond_6

    .line 155
    .line 156
    move-object v1, v2

    .line 157
    :cond_7
    check-cast v1, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;

    .line 158
    .line 159
    :cond_8
    if-nez v1, :cond_9

    .line 160
    .line 161
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->getItemId()J

    .line 162
    .line 163
    .line 164
    new-instance v2, Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;

    .line 165
    .line 166
    const/4 v4, 0x0

    .line 167
    const/4 v5, 0x0

    .line 168
    const/4 v6, 0x6

    .line 169
    const/4 v7, 0x0

    .line 170
    const/4 v3, -0x1

    .line 171
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;-><init>(ILcom/apple/android/music/playback/player/kotlinlease/lease/ErrorCategory;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 172
    .line 173
    .line 174
    invoke-direct {p0, v2, p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->handleAssetError(Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;)V

    .line 175
    .line 176
    .line 177
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 178
    .line 179
    return-object p0

    .line 180
    :cond_9
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->getFlavors()Ljava/util/List;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    invoke-direct {p0, p1, v1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->resolveMediaAsset(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    if-nez v0, :cond_a

    .line 192
    .line 193
    new-instance v1, Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;

    .line 194
    .line 195
    const/4 v3, 0x0

    .line 196
    const/4 v4, 0x0

    .line 197
    const/4 v5, 0x6

    .line 198
    const/4 v6, 0x0

    .line 199
    const/4 v2, -0x2

    .line 200
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;-><init>(ILcom/apple/android/music/playback/player/kotlinlease/lease/ErrorCategory;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 201
    .line 202
    .line 203
    invoke-direct {p0, v1, p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->handleAssetError(Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;)V

    .line 204
    .line 205
    .line 206
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 207
    .line 208
    return-object p0

    .line 209
    :cond_a
    invoke-static {p2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImplKt;->isSuccessful(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;)Z

    .line 210
    .line 211
    .line 212
    move-result v1

    .line 213
    if-eqz v1, :cond_b

    .line 214
    .line 215
    invoke-virtual {p2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->getLeaseDurationInSeconds()D

    .line 216
    .line 217
    .line 218
    move-result-wide v1

    .line 219
    invoke-direct {p0, v1, v2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->updateLeaseExpiration(D)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {p2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->getLeaseDurationInSeconds()D

    .line 223
    .line 224
    .line 225
    move-result-wide v1

    .line 226
    invoke-direct {p0, v1, v2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->scheduleAutoRefreshIfNeeded(D)V

    .line 227
    .line 228
    .line 229
    :cond_b
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->getResult()LNj/r;

    .line 230
    .line 231
    .line 232
    move-result-object p0

    .line 233
    new-instance p2, Lai/q;

    .line 234
    .line 235
    invoke-direct {p2, v0}, Lai/q;-><init>(Ljava/lang/Object;)V

    .line 236
    .line 237
    .line 238
    invoke-interface {p0, p2}, LNj/r;->u(Ljava/lang/Object;)Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 239
    .line 240
    .line 241
    goto :goto_4

    .line 242
    :goto_3
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->getResult()LNj/r;

    .line 246
    .line 247
    .line 248
    move-result-object p1

    .line 249
    invoke-static {p0}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 250
    .line 251
    .line 252
    move-result-object p0

    .line 253
    new-instance p2, Lai/q;

    .line 254
    .line 255
    invoke-direct {p2, p0}, Lai/q;-><init>(Ljava/lang/Object;)V

    .line 256
    .line 257
    .line 258
    invoke-interface {p1, p2}, LNj/r;->u(Ljava/lang/Object;)Z

    .line 259
    .line 260
    .line 261
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 262
    .line 263
    return-object p0
.end method

.method private final handleRequestLease(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleRequestLease$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleRequestLease$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleRequestLease$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleRequestLease$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleRequestLease$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleRequestLease$1;-><init>(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleRequestLease$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleRequestLease$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleRequestLease$1;->L$1:Ljava/lang/Object;

    .line 37
    .line 38
    move-object p1, p0

    .line 39
    check-cast p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;

    .line 40
    .line 41
    iget-object p0, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleRequestLease$1;->L$0:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;

    .line 44
    .line 45
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 46
    .line 47
    .line 48
    goto :goto_2

    .line 49
    :catch_0
    move-exception p0

    .line 50
    goto :goto_3

    .line 51
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 52
    .line 53
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 54
    .line 55
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw p0

    .line 59
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;->getForceLeaseAcquisition()Z

    .line 63
    .line 64
    .line 65
    :try_start_1
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;->getForceLeaseAcquisition()Z

    .line 66
    .line 67
    .line 68
    move-result p2

    .line 69
    if-eqz p2, :cond_3

    .line 70
    .line 71
    sget-object p2, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;->Begin:Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_3
    sget-object p2, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;->Renew:Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;

    .line 75
    .line 76
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->getAutomaticRefreshTimeout-UwyO8pc()J

    .line 77
    .line 78
    .line 79
    move-result-wide v4

    .line 80
    new-instance v2, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleRequestLease$response$1;

    .line 81
    .line 82
    const/4 v6, 0x0

    .line 83
    invoke-direct {v2, p0, p2, v6}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleRequestLease$response$1;-><init>(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;Lkotlin/coroutines/Continuation;)V

    .line 84
    .line 85
    .line 86
    iput-object p0, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleRequestLease$1;->L$0:Ljava/lang/Object;

    .line 87
    .line 88
    iput-object p1, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleRequestLease$1;->L$1:Ljava/lang/Object;

    .line 89
    .line 90
    iput v3, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$handleRequestLease$1;->label:I

    .line 91
    .line 92
    invoke-static {v4, v5, v2, v0}, LNj/S0;->c(JLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    if-ne p2, v1, :cond_4

    .line 97
    .line 98
    return-object v1

    .line 99
    :cond_4
    :goto_2
    check-cast p2, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;

    .line 100
    .line 101
    invoke-static {p2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImplKt;->isSuccessful(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;)Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-eqz v0, :cond_5

    .line 106
    .line 107
    invoke-virtual {p2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->getLeaseDurationInSeconds()D

    .line 108
    .line 109
    .line 110
    move-result-wide v1

    .line 111
    invoke-direct {p0, v1, v2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->updateLeaseExpiration(D)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->getLeaseDurationInSeconds()D

    .line 115
    .line 116
    .line 117
    move-result-wide v1

    .line 118
    invoke-direct {p0, v1, v2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->scheduleAutoRefreshIfNeeded(D)V

    .line 119
    .line 120
    .line 121
    :cond_5
    invoke-virtual {p2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->getLeaseDurationInSeconds()D

    .line 122
    .line 123
    .line 124
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;->getResult()LNj/r;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 129
    .line 130
    .line 131
    move-result-object p2

    .line 132
    invoke-interface {p0, p2}, LNj/r;->u(Ljava/lang/Object;)Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 133
    .line 134
    .line 135
    goto :goto_4

    .line 136
    :goto_3
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;->getResult()LNj/r;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 144
    .line 145
    invoke-interface {p0, p1}, LNj/r;->u(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 149
    .line 150
    return-object p0
.end method

.method private final handleSetAutoRefresh(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->_refreshesAutomatically:Z

    .line 2
    .line 3
    if-nez p1, :cond_1

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->autoRefreshJob:LNj/r0;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-interface {p1, v0}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    iput-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->autoRefreshJob:LNj/r0;

    .line 14
    .line 15
    return-void

    .line 16
    :cond_1
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->nextRefreshTimePoint:J

    .line 17
    .line 18
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 19
    .line 20
    .line 21
    move-result-wide v2

    .line 22
    cmp-long p1, v0, v2

    .line 23
    .line 24
    if-lez p1, :cond_2

    .line 25
    .line 26
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->scheduleAutoRefresh()V

    .line 27
    .line 28
    .line 29
    :cond_2
    return-void
.end method

.method private final isLeaseExpired()Z
    .locals 6

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->leaseExpirationTimePoint:J

    .line 2
    .line 3
    const-wide/high16 v2, -0x8000000000000000L

    .line 4
    .line 5
    cmp-long v0, v0, v2

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return v1

    .line 11
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 12
    .line 13
    .line 14
    move-result-wide v2

    .line 15
    iget-wide v4, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->leaseExpirationTimePoint:J

    .line 16
    .line 17
    cmp-long p0, v2, v4

    .line 18
    .line 19
    if-ltz p0, :cond_1

    .line 20
    .line 21
    return v1

    .line 22
    :cond_1
    const/4 p0, 0x0

    .line 23
    return p0
.end method

.method private final playbackItemHasHlsAsset(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;)Z
    .locals 0

    .line 1
    if-eqz p1, :cond_4

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->getHlsPlaylistUrl()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_4

    .line 8
    .line 9
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->getHlsKeyServerUrl()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    if-eqz p0, :cond_4

    .line 21
    .line 22
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    if-nez p0, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->getHlsKeyCertUrl()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    if-eqz p0, :cond_4

    .line 34
    .line 35
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    if-nez p0, :cond_2

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->getKeyServerProtocolType()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    if-eqz p0, :cond_4

    .line 47
    .line 48
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    if-nez p0, :cond_3

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_3
    const/4 p0, 0x1

    .line 56
    return p0

    .line 57
    :cond_4
    :goto_0
    const/4 p0, 0x0

    .line 58
    return p0
.end method

.method private final processOperations(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$processOperations$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$processOperations$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$processOperations$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$processOperations$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$processOperations$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$processOperations$1;-><init>(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$processOperations$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$processOperations$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x4

    .line 32
    const/4 v4, 0x3

    .line 33
    const/4 v5, 0x2

    .line 34
    const/4 v6, 0x1

    .line 35
    if-eqz v2, :cond_5

    .line 36
    .line 37
    if-eq v2, v6, :cond_4

    .line 38
    .line 39
    if-eq v2, v5, :cond_3

    .line 40
    .line 41
    if-eq v2, v4, :cond_2

    .line 42
    .line 43
    if-ne v2, v3, :cond_1

    .line 44
    .line 45
    iget-object p0, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$processOperations$1;->L$2:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;

    .line 48
    .line 49
    iget-object v2, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$processOperations$1;->L$1:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v2, LPj/j;

    .line 52
    .line 53
    iget-object v7, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$processOperations$1;->L$0:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v7, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :catch_0
    move-exception p1

    .line 59
    move-object v11, v2

    .line 60
    move-object v2, v0

    .line 61
    move-object v0, v11

    .line 62
    goto/16 :goto_7

    .line 63
    .line 64
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 65
    .line 66
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 67
    .line 68
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    throw p0

    .line 72
    :cond_2
    iget-object p0, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$processOperations$1;->L$2:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;

    .line 75
    .line 76
    iget-object v2, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$processOperations$1;->L$1:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast v2, LPj/j;

    .line 79
    .line 80
    iget-object v7, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$processOperations$1;->L$0:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v7, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_3
    iget-object p0, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$processOperations$1;->L$2:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;

    .line 88
    .line 89
    iget-object v2, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$processOperations$1;->L$1:Ljava/lang/Object;

    .line 90
    .line 91
    check-cast v2, LPj/j;

    .line 92
    .line 93
    iget-object v7, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$processOperations$1;->L$0:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast v7, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;

    .line 96
    .line 97
    :goto_1
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 98
    .line 99
    .line 100
    move-object p1, v2

    .line 101
    goto/16 :goto_8

    .line 102
    .line 103
    :cond_4
    iget-object p0, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$processOperations$1;->L$1:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast p0, LPj/j;

    .line 106
    .line 107
    iget-object v2, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$processOperations$1;->L$0:Ljava/lang/Object;

    .line 108
    .line 109
    check-cast v2, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;

    .line 110
    .line 111
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    move-object v11, v0

    .line 115
    move-object v0, p0

    .line 116
    move-object p0, v2

    .line 117
    :goto_2
    move-object v2, v11

    .line 118
    goto :goto_4

    .line 119
    :cond_5
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    iget-object p1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->operations:LPj/h;

    .line 123
    .line 124
    invoke-interface {p1}, LPj/v;->iterator()LPj/j;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    :goto_3
    iput-object p0, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$processOperations$1;->L$0:Ljava/lang/Object;

    .line 129
    .line 130
    iput-object p1, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$processOperations$1;->L$1:Ljava/lang/Object;

    .line 131
    .line 132
    const/4 v2, 0x0

    .line 133
    iput-object v2, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$processOperations$1;->L$2:Ljava/lang/Object;

    .line 134
    .line 135
    iput v6, v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$processOperations$1;->label:I

    .line 136
    .line 137
    invoke-interface {p1, v0}, LPj/j;->a(Lgi/c;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    if-ne v2, v1, :cond_6

    .line 142
    .line 143
    goto/16 :goto_5

    .line 144
    .line 145
    :cond_6
    move-object v11, v0

    .line 146
    move-object v0, p1

    .line 147
    move-object p1, v2

    .line 148
    goto :goto_2

    .line 149
    :goto_4
    check-cast p1, Ljava/lang/Boolean;

    .line 150
    .line 151
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 152
    .line 153
    .line 154
    move-result p1

    .line 155
    if-eqz p1, :cond_13

    .line 156
    .line 157
    invoke-interface {v0}, LPj/j;->next()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    check-cast p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;

    .line 162
    .line 163
    iget-boolean v7, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->released:Z

    .line 164
    .line 165
    if-eqz v7, :cond_7

    .line 166
    .line 167
    instance-of v7, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$Release;

    .line 168
    .line 169
    if-nez v7, :cond_7

    .line 170
    .line 171
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 172
    .line 173
    .line 174
    move-result-object v7

    .line 175
    sget-object v8, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 176
    .line 177
    invoke-virtual {v8, v7}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 178
    .line 179
    .line 180
    move-result-object v7

    .line 181
    invoke-interface {v7}, Lvi/d;->i()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->completeWithReleased(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;)V

    .line 185
    .line 186
    .line 187
    goto/16 :goto_6

    .line 188
    .line 189
    :cond_7
    :try_start_1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 190
    .line 191
    .line 192
    move-result-object v7

    .line 193
    sget-object v8, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 194
    .line 195
    invoke-virtual {v8, v7}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 196
    .line 197
    .line 198
    move-result-object v7

    .line 199
    invoke-interface {v7}, Lvi/d;->i()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    instance-of v7, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;

    .line 203
    .line 204
    if-eqz v7, :cond_9

    .line 205
    .line 206
    move-object v7, p1

    .line 207
    check-cast v7, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;

    .line 208
    .line 209
    invoke-virtual {v7}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->getSequence()J

    .line 210
    .line 211
    .line 212
    move-result-wide v7

    .line 213
    const-wide/16 v9, 0x0

    .line 214
    .line 215
    cmp-long v7, v7, v9

    .line 216
    .line 217
    if-lez v7, :cond_8

    .line 218
    .line 219
    move-object v7, p1

    .line 220
    check-cast v7, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;

    .line 221
    .line 222
    invoke-virtual {v7}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->getSequence()J

    .line 223
    .line 224
    .line 225
    move-result-wide v7

    .line 226
    iget-wide v9, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->cancelBeforeSequence:J

    .line 227
    .line 228
    cmp-long v7, v7, v9

    .line 229
    .line 230
    if-gtz v7, :cond_8

    .line 231
    .line 232
    move-object v7, p1

    .line 233
    check-cast v7, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;

    .line 234
    .line 235
    invoke-virtual {v7}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->getSequence()J

    .line 236
    .line 237
    .line 238
    move-object v7, p1

    .line 239
    check-cast v7, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;

    .line 240
    .line 241
    invoke-virtual {v7}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->getItemId()J

    .line 242
    .line 243
    .line 244
    move-object v7, p1

    .line 245
    check-cast v7, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;

    .line 246
    .line 247
    invoke-virtual {v7}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->getResult()LNj/r;

    .line 248
    .line 249
    .line 250
    move-result-object v7

    .line 251
    new-instance v8, Landroid/os/OperationCanceledException;

    .line 252
    .line 253
    const-string v9, "Cancelled by cancelAllAssetRequests"

    .line 254
    .line 255
    invoke-direct {v8, v9}, Landroid/os/OperationCanceledException;-><init>(Ljava/lang/String;)V

    .line 256
    .line 257
    .line 258
    invoke-static {v8}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 259
    .line 260
    .line 261
    move-result-object v8

    .line 262
    new-instance v9, Lai/q;

    .line 263
    .line 264
    invoke-direct {v9, v8}, Lai/q;-><init>(Ljava/lang/Object;)V

    .line 265
    .line 266
    .line 267
    invoke-interface {v7, v9}, LNj/r;->u(Ljava/lang/Object;)Z

    .line 268
    .line 269
    .line 270
    goto/16 :goto_6

    .line 271
    .line 272
    :catch_1
    move-exception v7

    .line 273
    move-object v11, v7

    .line 274
    move-object v7, p0

    .line 275
    move-object p0, p1

    .line 276
    move-object p1, v11

    .line 277
    goto/16 :goto_7

    .line 278
    .line 279
    :cond_8
    move-object v7, p1

    .line 280
    check-cast v7, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;

    .line 281
    .line 282
    iput-object p0, v2, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$processOperations$1;->L$0:Ljava/lang/Object;

    .line 283
    .line 284
    iput-object v0, v2, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$processOperations$1;->L$1:Ljava/lang/Object;

    .line 285
    .line 286
    iput-object p1, v2, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$processOperations$1;->L$2:Ljava/lang/Object;

    .line 287
    .line 288
    iput v5, v2, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$processOperations$1;->label:I

    .line 289
    .line 290
    invoke-direct {p0, v7, v2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->handleRequestAsset(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object p1

    .line 294
    if-ne p1, v1, :cond_11

    .line 295
    .line 296
    goto :goto_5

    .line 297
    :cond_9
    instance-of v7, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;

    .line 298
    .line 299
    if-eqz v7, :cond_a

    .line 300
    .line 301
    move-object v7, p1

    .line 302
    check-cast v7, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;

    .line 303
    .line 304
    iput-object p0, v2, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$processOperations$1;->L$0:Ljava/lang/Object;

    .line 305
    .line 306
    iput-object v0, v2, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$processOperations$1;->L$1:Ljava/lang/Object;

    .line 307
    .line 308
    iput-object p1, v2, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$processOperations$1;->L$2:Ljava/lang/Object;

    .line 309
    .line 310
    iput v4, v2, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$processOperations$1;->label:I

    .line 311
    .line 312
    invoke-direct {p0, v7, v2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->handleRequestLease(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 313
    .line 314
    .line 315
    move-result-object p1

    .line 316
    if-ne p1, v1, :cond_11

    .line 317
    .line 318
    goto :goto_5

    .line 319
    :cond_a
    instance-of v7, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RefreshNow;

    .line 320
    .line 321
    if-eqz v7, :cond_b

    .line 322
    .line 323
    iput-object p0, v2, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$processOperations$1;->L$0:Ljava/lang/Object;

    .line 324
    .line 325
    iput-object v0, v2, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$processOperations$1;->L$1:Ljava/lang/Object;

    .line 326
    .line 327
    iput-object p1, v2, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$processOperations$1;->L$2:Ljava/lang/Object;

    .line 328
    .line 329
    iput v3, v2, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$processOperations$1;->label:I

    .line 330
    .line 331
    invoke-direct {p0, v2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->handleRefreshNow(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 332
    .line 333
    .line 334
    move-result-object p1

    .line 335
    if-ne p1, v1, :cond_11

    .line 336
    .line 337
    :goto_5
    return-object v1

    .line 338
    :cond_b
    instance-of v7, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$SetAutoRefresh;

    .line 339
    .line 340
    if-eqz v7, :cond_c

    .line 341
    .line 342
    move-object v7, p1

    .line 343
    check-cast v7, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$SetAutoRefresh;

    .line 344
    .line 345
    invoke-virtual {v7}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$SetAutoRefresh;->getEnabled()Z

    .line 346
    .line 347
    .line 348
    move-result v7

    .line 349
    invoke-direct {p0, v7}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->handleSetAutoRefresh(Z)V

    .line 350
    .line 351
    .line 352
    goto :goto_6

    .line 353
    :cond_c
    instance-of v7, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$EndLease;

    .line 354
    .line 355
    if-eqz v7, :cond_d

    .line 356
    .line 357
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->handleEndLease()V

    .line 358
    .line 359
    .line 360
    goto :goto_6

    .line 361
    :cond_d
    instance-of v7, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$CancelPending;

    .line 362
    .line 363
    if-eqz v7, :cond_e

    .line 364
    .line 365
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->handleCancelPending()V

    .line 366
    .line 367
    .line 368
    goto :goto_6

    .line 369
    :cond_e
    instance-of v7, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$GetLeaseInfo;

    .line 370
    .line 371
    if-eqz v7, :cond_f

    .line 372
    .line 373
    move-object v7, p1

    .line 374
    check-cast v7, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$GetLeaseInfo;

    .line 375
    .line 376
    invoke-virtual {v7}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$GetLeaseInfo;->getResult()LNj/r;

    .line 377
    .line 378
    .line 379
    move-result-object v7

    .line 380
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->getLeaseInfo()Ljava/lang/String;

    .line 381
    .line 382
    .line 383
    move-result-object v8

    .line 384
    invoke-interface {v7, v8}, LNj/r;->u(Ljava/lang/Object;)Z

    .line 385
    .line 386
    .line 387
    goto :goto_6

    .line 388
    :cond_f
    instance-of v7, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$IsLeaseExpired;

    .line 389
    .line 390
    if-eqz v7, :cond_10

    .line 391
    .line 392
    move-object v7, p1

    .line 393
    check-cast v7, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$IsLeaseExpired;

    .line 394
    .line 395
    invoke-virtual {v7}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$IsLeaseExpired;->getResult()LNj/r;

    .line 396
    .line 397
    .line 398
    move-result-object v7

    .line 399
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->isLeaseExpired()Z

    .line 400
    .line 401
    .line 402
    move-result v8

    .line 403
    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 404
    .line 405
    .line 406
    move-result-object v8

    .line 407
    invoke-interface {v7, v8}, LNj/r;->u(Ljava/lang/Object;)Z

    .line 408
    .line 409
    .line 410
    goto :goto_6

    .line 411
    :cond_10
    instance-of v7, p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$Release;

    .line 412
    .line 413
    if-eqz v7, :cond_12

    .line 414
    .line 415
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->handleRelease()V

    .line 416
    .line 417
    .line 418
    :cond_11
    :goto_6
    move-object p1, v0

    .line 419
    move-object v0, v2

    .line 420
    goto/16 :goto_3

    .line 421
    .line 422
    :cond_12
    new-instance v7, Lai/n;

    .line 423
    .line 424
    invoke-direct {v7}, Ljava/lang/RuntimeException;-><init>()V

    .line 425
    .line 426
    .line 427
    throw v7
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 428
    :goto_7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 429
    .line 430
    .line 431
    move-result-object v8

    .line 432
    sget-object v9, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 433
    .line 434
    invoke-virtual {v9, v8}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 435
    .line 436
    .line 437
    move-result-object v8

    .line 438
    invoke-interface {v8}, Lvi/d;->i()Ljava/lang/String;

    .line 439
    .line 440
    .line 441
    invoke-direct {v7, p0, p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->completeWithError(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;Ljava/lang/Exception;)V

    .line 442
    .line 443
    .line 444
    move-object p1, v0

    .line 445
    move-object v0, v2

    .line 446
    :goto_8
    move-object p0, v7

    .line 447
    goto/16 :goto_3

    .line 448
    .line 449
    :cond_13
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 450
    .line 451
    return-object p0
.end method

.method private final resolveMediaAsset(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;)Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .locals 4

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->getFlavors()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_2

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Ljava/lang/String;

    .line 20
    .line 21
    const-string v2, "hls"

    .line 22
    .line 23
    const/4 v3, 0x1

    .line 24
    invoke-static {v1, v2, v3}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_1

    .line 29
    .line 30
    invoke-direct {p0, p2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->playbackItemHasHlsAsset(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_1

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->getItemId()J

    .line 37
    .line 38
    .line 39
    move-result-wide v0

    .line 40
    invoke-direct {p0, v0, v1, p2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->createHlsMediaAssetInfo(JLcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0

    .line 45
    :cond_1
    invoke-virtual {p2, v1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->assetForFlavor(Ljava/lang/String;)Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    if-eqz v1, :cond_0

    .line 50
    .line 51
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->getItemId()J

    .line 52
    .line 53
    .line 54
    move-result-wide p1

    .line 55
    invoke-direct {p0, p1, p2, v1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->createMediaAssetInfo(JLcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    return-object p0

    .line 60
    :cond_2
    invoke-virtual {p2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackItem;->getAssets()Ljava/util/List;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    if-eqz p2, :cond_3

    .line 65
    .line 66
    const/4 v0, 0x0

    .line 67
    invoke-static {v0, p2}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    check-cast p2, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;

    .line 72
    .line 73
    if-eqz p2, :cond_3

    .line 74
    .line 75
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->getItemId()J

    .line 76
    .line 77
    .line 78
    move-result-wide v0

    .line 79
    invoke-direct {p0, v0, v1, p2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->createMediaAssetInfo(JLcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackAsset;)Lcom/apple/android/music/playback/model/MediaAssetInfo;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    return-object p0

    .line 84
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;->getItemId()J

    .line 85
    .line 86
    .line 87
    const/4 p0, 0x0

    .line 88
    return-object p0
.end method

.method private final scheduleAutoRefresh()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->autoRefreshJob:LNj/r0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 7
    .line 8
    .line 9
    :cond_0
    iget-wide v2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->nextRefreshTimePoint:J

    .line 10
    .line 11
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 12
    .line 13
    .line 14
    move-result-wide v4

    .line 15
    sub-long/2addr v2, v4

    .line 16
    const-wide/16 v4, 0x0

    .line 17
    .line 18
    cmp-long v0, v2, v4

    .line 19
    .line 20
    if-gtz v0, :cond_1

    .line 21
    .line 22
    return-void

    .line 23
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->scope:LNj/G;

    .line 24
    .line 25
    new-instance v4, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$scheduleAutoRefresh$1;

    .line 26
    .line 27
    invoke-direct {v4, v2, v3, p0, v1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$scheduleAutoRefresh$1;-><init>(JLcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;Lkotlin/coroutines/Continuation;)V

    .line 28
    .line 29
    .line 30
    const/4 v2, 0x3

    .line 31
    invoke-static {v0, v1, v1, v4, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iput-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->autoRefreshJob:LNj/r0;

    .line 36
    .line 37
    return-void
.end method

.method private final scheduleAutoRefreshIfNeeded(D)V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->_refreshesAutomatically:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    sget-wide v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->DBL_EPSILON:D

    .line 7
    .line 8
    cmpg-double v0, p1, v0

    .line 9
    .line 10
    const-wide/high16 v1, -0x8000000000000000L

    .line 11
    .line 12
    if-gtz v0, :cond_1

    .line 13
    .line 14
    iput-wide v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->nextRefreshTimePoint:J

    .line 15
    .line 16
    return-void

    .line 17
    :cond_1
    iget-wide v3, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->leaseExpirationBufferSeconds:D

    .line 18
    .line 19
    cmpg-double v0, p1, v3

    .line 20
    .line 21
    if-gtz v0, :cond_2

    .line 22
    .line 23
    iget-object p1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->operations:LPj/h;

    .line 24
    .line 25
    sget-object p2, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RefreshNow;->INSTANCE:Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RefreshNow;

    .line 26
    .line 27
    invoke-interface {p1, p2}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    iput-wide v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->nextRefreshTimePoint:J

    .line 31
    .line 32
    return-void

    .line 33
    :cond_2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 34
    .line 35
    .line 36
    move-result-wide v0

    .line 37
    iget-wide v2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->leaseExpirationBufferSeconds:D

    .line 38
    .line 39
    sub-double/2addr p1, v2

    .line 40
    const/16 v2, 0x3e8

    .line 41
    .line 42
    int-to-double v2, v2

    .line 43
    mul-double/2addr p1, v2

    .line 44
    double-to-long p1, p1

    .line 45
    add-long/2addr v0, p1

    .line 46
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->nextRefreshTimePoint:J

    .line 47
    .line 48
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->scheduleAutoRefresh()V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method private final updateLeaseExpiration(D)V
    .locals 4

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmpg-double v0, p1, v0

    .line 4
    .line 5
    if-gtz v0, :cond_0

    .line 6
    .line 7
    const-wide/high16 p1, -0x8000000000000000L

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    double-to-long p1, p1

    .line 15
    const/16 v2, 0x3e8

    .line 16
    .line 17
    int-to-long v2, v2

    .line 18
    mul-long/2addr p1, v2

    .line 19
    add-long/2addr p1, v0

    .line 20
    :goto_0
    iput-wide p1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->leaseExpirationTimePoint:J

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public addListener(Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession$Listener;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->listeners:Ljava/util/Set;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public beginLease-8Mi8wO0(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseMessage;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseMessage;",
            "J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$beginLease$2;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$beginLease$2;-><init>(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    invoke-static {p2, p3, p1, p4}, LNj/S0;->c(JLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public cancelAllAssetRequests()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->operationSequence:Ljava/util/concurrent/atomic/AtomicLong;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    iput-wide v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->cancelBeforeSequence:J

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->operations:LPj/h;

    .line 10
    .line 11
    sget-object v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$CancelPending;->INSTANCE:Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$CancelPending;

    .line 12
    .line 13
    invoke-interface {p0, v0}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public endLease()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->operations:LPj/h;

    .line 2
    .line 3
    sget-object v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$EndLease;->INSTANCE:Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$EndLease;

    .line 4
    .line 5
    invoke-interface {p0, v0}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public getAsset-8Mi8wO0(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseMessage;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseMessage;",
            "J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$getAsset$2;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p1, v1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$getAsset$2;-><init>(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseMessage;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    invoke-static {p2, p3, v0, p4}, LNj/S0;->c(JLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public getAutomaticRefreshTimeout-UwyO8pc()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->automaticRefreshTimeout:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getCurrentLeaseInformation()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->getLeaseInfo()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getNextSequence()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->operationSequence:Ljava/util/concurrent/atomic/AtomicLong;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicLong;->incrementAndGet()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public refreshLease-8Mi8wO0(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseMessage;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseMessage;",
            "J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$refreshLease$2;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$refreshLease$2;-><init>(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    invoke-static {p2, p3, p1, p4}, LNj/S0;->c(JLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public refreshesAutomatically()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->_refreshesAutomatically:Z

    .line 2
    .line 3
    return p0
.end method

.method public release()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->operations:LPj/h;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$Release;->INSTANCE:Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$Release;

    .line 4
    .line 5
    invoke-interface {v0, v1}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->operations:LPj/h;

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-interface {p0, v0}, LPj/w;->H(Ljava/lang/Throwable;)Z

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public removeListener(Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession$Listener;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->listeners:Ljava/util/Set;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public setAutomaticRefreshTimeout-LRDsOJo(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->automaticRefreshTimeout:J

    .line 2
    .line 3
    return-void
.end method

.method public setRefreshesAutomatically(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->operations:LPj/h;

    .line 2
    .line 3
    new-instance v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$SetAutoRefresh;

    .line 4
    .line 5
    invoke-direct {v0, p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$SetAutoRefresh;-><init>(Z)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p0, v0}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public start()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;->scope:LNj/G;

    .line 2
    .line 3
    new-instance v1, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$start$1;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl$start$1;-><init>(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;Lkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    const/4 p0, 0x3

    .line 10
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 11
    .line 12
    .line 13
    return-void
.end method
