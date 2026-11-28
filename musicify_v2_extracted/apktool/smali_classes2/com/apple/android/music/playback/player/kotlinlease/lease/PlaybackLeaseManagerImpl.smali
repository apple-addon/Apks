.class public final Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;
.implements Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession$Listener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00c0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0010\u0008\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010#\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u0000 h2\u00020\u00012\u00020\u0002:\u0001hB)\u0008\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u000fJ3\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0015H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J!\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001d2\u0008\u0010\"\u001a\u0004\u0018\u00010!H\u0016\u00a2\u0006\u0004\u0008\u001f\u0010#J\u0019\u0010%\u001a\u00020\u001a2\u0008\u0010$\u001a\u0004\u0018\u00010\u0013H\u0016\u00a2\u0006\u0004\u0008%\u0010&J#\u0010)\u001a\u00020\r2\u0008\u0010$\u001a\u0004\u0018\u00010\u00132\u0008\u0010(\u001a\u0004\u0018\u00010\'H\u0016\u00a2\u0006\u0004\u0008)\u0010*J\u000f\u0010+\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008+\u0010,J\u0017\u0010.\u001a\u00020\r2\u0006\u0010-\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008.\u0010/J\u000f\u00100\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u00080\u0010,J\u000f\u00101\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u00081\u0010,J\u000f\u00102\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u00082\u0010\u001cJ\u000f\u00103\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u00083\u00104J\u000f\u00105\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u00085\u0010,J\u000f\u00106\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u00086\u0010\u001cJ\u0017\u00108\u001a\u00020\r2\u0006\u00107\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u00088\u0010/J\u0017\u0010;\u001a\u00020\r2\u0006\u0010:\u001a\u000209H\u0016\u00a2\u0006\u0004\u0008;\u0010<J!\u0010=\u001a\u00020\r2\u0006\u0010:\u001a\u0002092\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016\u00a2\u0006\u0004\u0008=\u0010>J!\u0010@\u001a\u00020\r2\u0006\u0010?\u001a\u0002092\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016\u00a2\u0006\u0004\u0008@\u0010>J!\u0010A\u001a\u00020\r2\u0006\u0010:\u001a\u0002092\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016\u00a2\u0006\u0004\u0008A\u0010>J\u0017\u0010D\u001a\u00020\u001a2\u0006\u0010C\u001a\u00020BH\u0002\u00a2\u0006\u0004\u0008D\u0010EJ\u0019\u0010F\u001a\u00020\u001a2\u0008\u0010$\u001a\u0004\u0018\u00010\u0013H\u0002\u00a2\u0006\u0004\u0008F\u0010&J\u0017\u0010H\u001a\u00020\r2\u0006\u0010G\u001a\u00020\u001aH\u0002\u00a2\u0006\u0004\u0008H\u0010/R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0004\u0010IR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010JR\u0016\u0010\u0008\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010KR\u0014\u0010M\u001a\u00020L8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008M\u0010NR\u001a\u0010P\u001a\u0008\u0012\u0004\u0012\u00020B0O8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008P\u0010QR\u001c\u0010T\u001a\n S*\u0004\u0018\u00010R0R8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008T\u0010UR\u001c\u0010V\u001a\n S*\u0004\u0018\u00010R0R8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008V\u0010UR\u0014\u0010X\u001a\u00020W8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008X\u0010YR\u0014\u0010[\u001a\u00020Z8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008[\u0010\\R\u0014\u0010^\u001a\u00020]8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008^\u0010_R\u0014\u0010a\u001a\u00020`8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008a\u0010bR\u001a\u0010d\u001a\u0008\u0012\u0004\u0012\u00020\u000b0c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008d\u0010eR\u001a\u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00020\u001d0f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010g\u00a8\u0006i"
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;",
        "Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager;",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession$Listener;",
        "Lcom/apple/android/music/playback/player/MediaPlayerContext;",
        "playerContext",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;",
        "requestExecutor",
        "",
        "leaseExpirationBufferSeconds",
        "<init>",
        "(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;Ljava/lang/Double;)V",
        "Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager$Listener;",
        "listener",
        "",
        "addListener",
        "(Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager$Listener;)V",
        "removeListener",
        "",
        "itemId",
        "",
        "playbackQueryParams",
        "",
        "desiredFlavorTypes",
        "Lcom/apple/android/music/playback/model/MediaAssetInfo;",
        "requestAsset",
        "(JLjava/lang/String;[Ljava/lang/String;)Lcom/apple/android/music/playback/model/MediaAssetInfo;",
        "",
        "shouldForceLeaseAcquisition",
        "()Z",
        "Lcom/apple/android/music/playback/model/PlaybackInitiationMode;",
        "playbackInitiationMode",
        "setPlaybackInitiationMode",
        "(Lcom/apple/android/music/playback/model/PlaybackInitiationMode;)V",
        "Lcom/apple/android/music/playback/model/PlayerMediaItem;",
        "mediaItem",
        "(Lcom/apple/android/music/playback/model/PlaybackInitiationMode;Lcom/apple/android/music/playback/model/PlayerMediaItem;)V",
        "storeId",
        "requestLeaseAwait",
        "(Ljava/lang/String;)Z",
        "Ljava/lang/Runnable;",
        "runnable",
        "requestLeaseAsync",
        "(Ljava/lang/String;Ljava/lang/Runnable;)V",
        "resetPlaybackInitiationMode",
        "()V",
        "refreshAutomatically",
        "refreshLeaseAutomatically",
        "(Z)V",
        "cancelPendingAssetRequests",
        "endLease",
        "isCurrentLeaseExpired",
        "getCurrentLeaseInformation",
        "()Ljava/lang/String;",
        "release",
        "isLeaseInProgress",
        "inProgress",
        "setLeaseInProgress",
        "",
        "errorCode",
        "onLeaseEnded",
        "(I)V",
        "onError",
        "(ILjava/lang/String;)V",
        "failureType",
        "notifyLeaseErrorCondition",
        "notifyLeaseEnded",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;",
        "operation",
        "tryQueue",
        "(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;)Z",
        "requestLease",
        "acquisition",
        "notifyLeaseAcquisitionState",
        "Lcom/apple/android/music/playback/player/MediaPlayerContext;",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;",
        "Ljava/lang/Double;",
        "Ljava/util/concurrent/atomic/AtomicBoolean;",
        "released",
        "Ljava/util/concurrent/atomic/AtomicBoolean;",
        "LPj/h;",
        "operations",
        "LPj/h;",
        "Ljava/util/concurrent/ExecutorService;",
        "kotlin.jvm.PlatformType",
        "forwardingLeaseExecutor",
        "Ljava/util/concurrent/ExecutorService;",
        "leaseExecutor",
        "LNj/i0;",
        "leaseDispatcher",
        "LNj/i0;",
        "LNj/D;",
        "leaseExceptionHandler",
        "LNj/D;",
        "LNj/G;",
        "scope",
        "LNj/G;",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession;",
        "session",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession;",
        "",
        "listeners",
        "Ljava/util/Set;",
        "Ljava/util/concurrent/atomic/AtomicReference;",
        "Ljava/util/concurrent/atomic/AtomicReference;",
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
.field public static final Companion:Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl$Companion;

.field private static final TAG:Ljava/lang/String; = "SVPlaybackLeaseManager"


# instance fields
.field private final forwardingLeaseExecutor:Ljava/util/concurrent/ExecutorService;

.field private final leaseDispatcher:LNj/i0;

.field private final leaseExceptionHandler:LNj/D;

.field private final leaseExecutor:Ljava/util/concurrent/ExecutorService;

.field private final leaseExpirationBufferSeconds:Ljava/lang/Double;

.field private final listeners:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager$Listener;",
            ">;"
        }
    .end annotation
.end field

.field private final operations:LPj/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LPj/h<",
            "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;",
            ">;"
        }
    .end annotation
.end field

.field private final playbackInitiationMode:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Lcom/apple/android/music/playback/model/PlaybackInitiationMode;",
            ">;"
        }
    .end annotation
.end field

.field private final playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

.field private final released:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private final requestExecutor:Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;

.field private final scope:LNj/G;

.field private final session:Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->Companion:Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V
    .locals 7

    .line 1
    const-string v0, "playerContext"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v5, 0x6

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v1, p0

    move-object v2, p1

    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;Ljava/lang/Double;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;)V
    .locals 7

    .line 2
    const-string v0, "playerContext"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v5, 0x4

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;Ljava/lang/Double;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;Ljava/lang/Double;)V
    .locals 8

    const-string v0, "playerContext"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 5
    iput-object p2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->requestExecutor:Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;

    .line 6
    iput-object p3, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->leaseExpirationBufferSeconds:Ljava/lang/Double;

    .line 7
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v0, 0x0

    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->released:Ljava/util/concurrent/atomic/AtomicBoolean;

    const p1, 0x7fffffff

    const/4 v0, 0x0

    const/4 v1, 0x6

    .line 8
    invoke-static {p1, v1, v0}, LPj/k;->a(IILPj/a;)LPj/c;

    move-result-object v3

    iput-object v3, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->operations:LPj/h;

    .line 9
    new-instance p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/a;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor(Ljava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->forwardingLeaseExecutor:Ljava/util/concurrent/ExecutorService;

    .line 10
    new-instance p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/b;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor(Ljava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->leaseExecutor:Ljava/util/concurrent/ExecutorService;

    .line 11
    const-string v0, "leaseExecutor"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    new-instance v0, LNj/j0;

    invoke-direct {v0, p1}, LNj/j0;-><init>(Ljava/util/concurrent/Executor;)V

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->leaseDispatcher:LNj/i0;

    .line 14
    sget-object p1, LNj/D$a;->a:LNj/D$a;

    new-instance v1, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl$special$$inlined$CoroutineExceptionHandler$1;

    invoke-direct {v1, p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl$special$$inlined$CoroutineExceptionHandler$1;-><init>(LNj/D$a;)V

    .line 15
    iput-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->leaseExceptionHandler:LNj/D;

    .line 16
    invoke-static {}, LGj/p;->c()LNj/L0;

    move-result-object p1

    invoke-virtual {v0, p1}, Lei/a;->plus(Lei/e;)Lei/e;

    move-result-object p1

    invoke-interface {p1, v1}, Lei/e;->plus(Lei/e;)Lei/e;

    move-result-object p1

    invoke-static {p1}, LNj/H;->a(Lei/e;)LUj/d;

    move-result-object v4

    iput-object v4, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->scope:LNj/G;

    .line 17
    new-instance v2, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;

    if-nez p2, :cond_0

    .line 18
    sget-object p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutorFactory;->INSTANCE:Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutorFactory;

    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutorFactory;->create()Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;

    move-result-object p2

    :cond_0
    move-object v5, p2

    if-eqz p3, :cond_1

    .line 19
    invoke-virtual {p3}, Ljava/lang/Double;->doubleValue()D

    move-result-wide p1

    :goto_0
    move-wide v6, p1

    goto :goto_1

    :cond_1
    const-wide p1, 0x4056800000000000L    # 90.0

    goto :goto_0

    .line 20
    :goto_1
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseSessionImpl;-><init>(LPj/h;LNj/G;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;D)V

    iput-object v2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->session:Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession;

    .line 21
    new-instance p1, Ljava/util/LinkedHashSet;

    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->listeners:Ljava/util/Set;

    .line 22
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    sget-object p2, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;->PLAYER:Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->playbackInitiationMode:Ljava/util/concurrent/atomic/AtomicReference;

    .line 23
    invoke-interface {v2, p0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession;->addListener(Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession$Listener;)V

    .line 24
    invoke-interface {v2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession;->start()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;Ljava/lang/Double;ILkotlin/jvm/internal/g;)V
    .locals 1

    and-int/lit8 p5, p4, 0x2

    const/4 v0, 0x0

    if-eqz p5, :cond_0

    move-object p2, v0

    :cond_0
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_1

    move-object p3, v0

    .line 25
    :cond_1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseRequestExecutor;Ljava/lang/Double;)V

    return-void
.end method

.method public static synthetic a(Ljava/lang/Runnable;)Ljava/lang/Thread;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->forwardingLeaseExecutor$lambda$1(Ljava/lang/Runnable;)Ljava/lang/Thread;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$notifyLeaseAcquisitionState(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->notifyLeaseAcquisitionState(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Ljava/lang/String;Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->requestLeaseAsync$lambda$5(Ljava/lang/String;Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;Ljava/lang/Runnable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Ljava/lang/Runnable;)Ljava/lang/Thread;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->leaseExecutor$lambda$3(Ljava/lang/Runnable;)Ljava/lang/Thread;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final forwardingLeaseExecutor$lambda$1(Ljava/lang/Runnable;)Ljava/lang/Thread;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/Thread;

    .line 2
    .line 3
    const-string v1, "Forwarding-LeaseManager-Worker"

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    invoke-virtual {v0, p0}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method private static final leaseExecutor$lambda$3(Ljava/lang/Runnable;)Ljava/lang/Thread;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/Thread;

    .line 2
    .line 3
    const-string v1, "LeaseManager-Worker"

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    invoke-virtual {v0, p0}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method private final notifyLeaseAcquisitionState(Z)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->listeners:Ljava/util/Set;

    .line 4
    .line 5
    check-cast p0, Ljava/lang/Iterable;

    .line 6
    .line 7
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager$Listener;

    .line 22
    .line 23
    invoke-interface {p1}, Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager$Listener;->onLeaseAcquired()V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method

.method private final requestLease(Ljava/lang/String;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->playbackInitiationMode:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->playbackInitiationMode:Ljava/util/concurrent/atomic/AtomicReference;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sget-object v1, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;->PLAYER_RESTORATION:Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

    .line 17
    .line 18
    if-ne v0, v1, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 22
    .line 23
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->canMakeNetworkRequestWithCurrentConditions()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->shouldForceLeaseAcquisition()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->resetPlaybackInitiationMode()V

    .line 34
    .line 35
    .line 36
    new-instance v1, LNj/s;

    .line 37
    .line 38
    invoke-direct {v1}, LNj/s;-><init>()V

    .line 39
    .line 40
    .line 41
    new-instance v2, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;

    .line 42
    .line 43
    invoke-direct {v2, v0, v1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;-><init>(ZLNj/r;)V

    .line 44
    .line 45
    .line 46
    invoke-direct {p0, v2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->tryQueue(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-nez v0, :cond_1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    :try_start_0
    new-instance v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl$requestLease$1;

    .line 54
    .line 55
    const/4 v2, 0x0

    .line 56
    invoke-direct {v0, p1, v1, p0, v2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl$requestLease$1;-><init>(Ljava/lang/String;LNj/r;Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;Lkotlin/coroutines/Continuation;)V

    .line 57
    .line 58
    .line 59
    sget-object p0, Lei/f;->a:Lei/f;

    .line 60
    .line 61
    invoke-static {p0, v0}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    check-cast p0, Ljava/lang/Boolean;

    .line 66
    .line 67
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 68
    .line 69
    .line 70
    move-result p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 71
    return p0

    .line 72
    :catch_0
    :goto_0
    const/4 p0, 0x0

    .line 73
    return p0

    .line 74
    :cond_2
    new-instance p0, Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;

    .line 75
    .line 76
    invoke-direct {p0}, Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;-><init>()V

    .line 77
    .line 78
    .line 79
    throw p0
.end method

.method private static final requestLeaseAsync$lambda$5(Ljava/lang/String;Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    :try_start_0
    invoke-direct {p1, p0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->requestLease(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    if-eqz p2, :cond_0

    .line 5
    .line 6
    invoke-interface {p2}, Ljava/lang/Runnable;->run()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :catch_0
    move-exception p0

    .line 11
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    :cond_0
    :goto_0
    return-void
.end method

.method private final tryQueue(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->operations:LPj/h;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    instance-of p0, p0, LPj/l$b;

    .line 8
    .line 9
    xor-int/lit8 p0, p0, 0x1

    .line 10
    .line 11
    return p0
.end method


# virtual methods
.method public addListener(Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager$Listener;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->listeners:Ljava/util/Set;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public cancelPendingAssetRequests()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->session:Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession;

    .line 2
    .line 3
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession;->cancelAllAssetRequests()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public endLease()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->operations:LPj/h;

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

.method public getCurrentLeaseInformation()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, LNj/s;

    .line 2
    .line 3
    invoke-direct {v0}, LNj/s;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$GetLeaseInfo;

    .line 7
    .line 8
    invoke-direct {v1, v0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$GetLeaseInfo;-><init>(LNj/r;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, v1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->tryQueue(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-nez p0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    :try_start_0
    new-instance p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl$getCurrentLeaseInformation$1;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl$getCurrentLeaseInformation$1;-><init>(LNj/r;Lkotlin/coroutines/Continuation;)V

    .line 22
    .line 23
    .line 24
    sget-object v0, Lei/f;->a:Lei/f;

    .line 25
    .line 26
    invoke-static {v0, p0}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    check-cast p0, Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    .line 32
    return-object p0

    .line 33
    :catch_0
    :goto_0
    const-string p0, ""

    .line 34
    .line 35
    return-object p0
.end method

.method public isCurrentLeaseExpired()Z
    .locals 2

    .line 1
    new-instance v0, LNj/s;

    .line 2
    .line 3
    invoke-direct {v0}, LNj/s;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$IsLeaseExpired;

    .line 7
    .line 8
    invoke-direct {v1, v0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$IsLeaseExpired;-><init>(LNj/r;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, v1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->tryQueue(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-nez p0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    :try_start_0
    new-instance p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl$isCurrentLeaseExpired$1;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-direct {p0, v0, v1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl$isCurrentLeaseExpired$1;-><init>(LNj/r;Lkotlin/coroutines/Continuation;)V

    .line 22
    .line 23
    .line 24
    sget-object v0, Lei/f;->a:Lei/f;

    .line 25
    .line 26
    invoke-static {v0, p0}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    check-cast p0, Ljava/lang/Boolean;

    .line 31
    .line 32
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 33
    .line 34
    .line 35
    move-result p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    return p0

    .line 37
    :catch_0
    :goto_0
    const/4 p0, 0x1

    .line 38
    return p0
.end method

.method public isLeaseInProgress()Z
    .locals 1

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    const-string v0, "An operation is not implemented: Not Implemented"

    .line 4
    .line 5
    invoke-direct {p0, v0}, Lai/o;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public notifyLeaseEnded(ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->onLeaseEnded(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public notifyLeaseErrorCondition(ILjava/lang/String;)V
    .locals 3

    .line 1
    const/4 v0, -0x3

    .line 2
    if-eq p1, v0, :cond_5

    .line 3
    .line 4
    const/4 v0, -0x2

    .line 5
    if-eq p1, v0, :cond_4

    .line 6
    .line 7
    const/4 v0, -0x1

    .line 8
    if-eq p1, v0, :cond_3

    .line 9
    .line 10
    const/16 v0, 0x7d2

    .line 11
    .line 12
    if-eq p1, v0, :cond_2

    .line 13
    .line 14
    const/16 v0, 0x7f2

    .line 15
    .line 16
    if-eq p1, v0, :cond_2

    .line 17
    .line 18
    const/16 v0, 0xbf7

    .line 19
    .line 20
    if-eq p1, v0, :cond_1

    .line 21
    .line 22
    const/16 v0, 0xeba

    .line 23
    .line 24
    if-eq p1, v0, :cond_0

    .line 25
    .line 26
    const/4 p1, 0x1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 p1, 0x7

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/4 p1, 0x5

    .line 31
    goto :goto_0

    .line 32
    :cond_2
    const/16 p1, 0x8

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_3
    const/4 p1, 0x2

    .line 36
    goto :goto_0

    .line 37
    :cond_4
    const/4 p1, 0x3

    .line 38
    goto :goto_0

    .line 39
    :cond_5
    const/4 p1, 0x6

    .line 40
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->listeners:Ljava/util/Set;

    .line 41
    .line 42
    check-cast p0, Ljava/lang/Iterable;

    .line 43
    .line 44
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_6

    .line 53
    .line 54
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    check-cast v0, Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager$Listener;

    .line 59
    .line 60
    new-instance v1, Ljava/lang/StringBuilder;

    .line 61
    .line 62
    const-string v2, "reportingErrorCode: "

    .line 63
    .line 64
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    const-string v2, ", itemId: "

    .line 71
    .line 72
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-interface {v0, p1, v1}, Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager$Listener;->onLeaseErrorCondition(ILjava/lang/String;)V

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_6
    return-void
.end method

.method public onError(ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->notifyLeaseErrorCondition(ILjava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onLeaseEnded(I)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->listeners:Ljava/util/Set;

    .line 2
    .line 3
    check-cast p0, Ljava/lang/Iterable;

    .line 4
    .line 5
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager$Listener;

    .line 20
    .line 21
    const/4 v0, 0x4

    .line 22
    const-string v1, ""

    .line 23
    .line 24
    invoke-interface {p1, v0, v1}, Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager$Listener;->onLeaseErrorCondition(ILjava/lang/String;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return-void
.end method

.method public refreshLeaseAutomatically(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->operations:LPj/h;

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

.method public release()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->released:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->operations:LPj/h;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-interface {v0, v1}, LPj/w;->H(Ljava/lang/Throwable;)Z

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->listeners:Ljava/util/Set;

    .line 18
    .line 19
    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->session:Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession;

    .line 23
    .line 24
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession;->release()V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->scope:LNj/G;

    .line 28
    .line 29
    invoke-static {v0, v1}, LNj/H;->d(LNj/G;Ljava/util/concurrent/CancellationException;)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->leaseExecutor:Ljava/util/concurrent/ExecutorService;

    .line 33
    .line 34
    invoke-interface {v0}, Ljava/util/concurrent/ExecutorService;->shutdown()V

    .line 35
    .line 36
    .line 37
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->forwardingLeaseExecutor:Ljava/util/concurrent/ExecutorService;

    .line 38
    .line 39
    invoke-interface {p0}, Ljava/util/concurrent/ExecutorService;->shutdown()V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public removeListener(Lcom/apple/android/music/playback/player/mediasource/PlaybackLeaseManager$Listener;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->listeners:Ljava/util/Set;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public requestAsset(JLjava/lang/String;[Ljava/lang/String;)Lcom/apple/android/music/playback/model/MediaAssetInfo;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/apple/android/music/playback/model/ErrorConditionException;,
            Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->canMakeNetworkRequestWithCurrentConditions()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->shouldForceLeaseAcquisition()Z

    .line 10
    .line 11
    .line 12
    move-result v5

    .line 13
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->session:Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession;

    .line 25
    .line 26
    invoke-interface {v0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/IPlaybackLeaseSession;->getNextSequence()J

    .line 27
    .line 28
    .line 29
    move-result-wide v7

    .line 30
    new-instance v6, LNj/s;

    .line 31
    .line 32
    invoke-direct {v6}, LNj/s;-><init>()V

    .line 33
    .line 34
    .line 35
    new-instance v1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;

    .line 36
    .line 37
    if-eqz p4, :cond_0

    .line 38
    .line 39
    invoke-static {p4}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object p4

    .line 43
    :goto_0
    move-wide v2, p1

    .line 44
    move-object v9, p3

    .line 45
    move-object v4, p4

    .line 46
    goto :goto_1

    .line 47
    :cond_0
    sget-object p4, Lbi/x;->a:Lbi/x;

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :goto_1
    invoke-direct/range {v1 .. v9}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;-><init>(JLjava/util/List;ZLNj/r;JLjava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-direct {p0, v1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->tryQueue(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;)Z

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    const/4 p1, 0x0

    .line 58
    if-nez p0, :cond_1

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_1
    :try_start_0
    new-instance p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl$requestAsset$1;

    .line 62
    .line 63
    invoke-direct {p0, v6, p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl$requestAsset$1;-><init>(LNj/r;Lkotlin/coroutines/Continuation;)V

    .line 64
    .line 65
    .line 66
    sget-object p2, Lei/f;->a:Lei/f;

    .line 67
    .line 68
    invoke-static {p2, p0}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    check-cast p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 73
    .line 74
    return-object p0

    .line 75
    :catch_0
    :goto_2
    return-object p1

    .line 76
    :catch_1
    new-instance p0, Landroid/os/OperationCanceledException;

    .line 77
    .line 78
    const-string p1, "Asset request interrupted for item: "

    .line 79
    .line 80
    invoke-static {v2, v3, p1}, LC3/J;->b(JLjava/lang/String;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-direct {p0, p1}, Landroid/os/OperationCanceledException;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    throw p0

    .line 88
    :cond_2
    new-instance p0, Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;

    .line 89
    .line 90
    invoke-direct {p0}, Lcom/apple/android/music/playback/model/NetworkConnectionDeniedException;-><init>()V

    .line 91
    .line 92
    .line 93
    throw p0
.end method

.method public requestLeaseAsync(Ljava/lang/String;Ljava/lang/Runnable;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->forwardingLeaseExecutor:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->forwardingLeaseExecutor:Ljava/util/concurrent/ExecutorService;

    .line 7
    .line 8
    new-instance v1, LJ6/i;

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    invoke-direct {v1, p1, p0, p2, v2}, LJ6/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public requestLeaseAwait(Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->requestLease(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public resetPlaybackInitiationMode()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->playbackInitiationMode:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    sget-object v0, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;->PLAYER:Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setLeaseInProgress(Z)V
    .locals 0

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    const-string p1, "An operation is not implemented: Not Implemented"

    .line 4
    .line 5
    invoke-direct {p0, p1}, Lai/o;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public setPlaybackInitiationMode(Lcom/apple/android/music/playback/model/PlaybackInitiationMode;)V
    .locals 1

    const-string v0, "playbackInitiationMode"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;->PLAYER:Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

    if-eq p1, v0, :cond_1

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->playbackInitiationMode:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 3
    sget-object v0, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;->USER_TAP_PLAY:Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

    if-ne p1, v0, :cond_0

    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p1, p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->requestLeaseAsync(Ljava/lang/String;Ljava/lang/Runnable;)V

    return-void

    .line 5
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    return-void

    .line 6
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Not allowed to set this value. You should only set user initiated values"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public setPlaybackInitiationMode(Lcom/apple/android/music/playback/model/PlaybackInitiationMode;Lcom/apple/android/music/playback/model/PlayerMediaItem;)V
    .locals 2

    const-string v0, "playbackInitiationMode"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p2, :cond_0

    .line 7
    invoke-interface {p2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->isLiveRadio()Z

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    invoke-interface {v0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->shouldUseLeaseForSubscriptionPlayback()Z

    move-result v0

    if-nez v0, :cond_2

    :goto_0
    if-eqz p2, :cond_1

    .line 8
    invoke-interface {p2}, Lcom/apple/android/music/playback/model/PlayerMediaItem;->isLiveRadio()Z

    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->shouldUseLeaseForSubscriptionPlayback()Z

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    return-void

    .line 9
    :cond_2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->setPlaybackInitiationMode(Lcom/apple/android/music/playback/model/PlaybackInitiationMode;)V

    return-void
.end method

.method public shouldForceLeaseAcquisition()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->playbackInitiationMode:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/playback/model/PlaybackInitiationMode;->isUserInitiated()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method
