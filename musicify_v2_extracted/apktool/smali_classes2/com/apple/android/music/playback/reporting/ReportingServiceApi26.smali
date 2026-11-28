.class public final Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\t\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\t\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u001c\u0010\u000f\u001a\n \u000e*\u0004\u0018\u00010\r0\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u0013\u0012\u0004\u0008\u0014\u0010\u0003R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001aR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u001cR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001f\u00a8\u0006 "
    }
    d2 = {
        "Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;",
        "",
        "<init>",
        "()V",
        "Lcom/apple/android/music/playback/reporting/PlayActivityEvent;",
        "event",
        "",
        "enqueueWork",
        "(Lcom/apple/android/music/playback/reporting/PlayActivityEvent;)V",
        "sendNow",
        "Lcom/apple/android/music/playback/reporting/PlayActivityHelper;",
        "ensureHelper",
        "()Lcom/apple/android/music/playback/reporting/PlayActivityHelper;",
        "",
        "kotlin.jvm.PlatformType",
        "TAG",
        "Ljava/lang/String;",
        "LNj/C;",
        "dispatcher",
        "LNj/C;",
        "getDispatcher$annotations",
        "LNj/G;",
        "scope",
        "LNj/G;",
        "Lcom/apple/android/music/playback/player/MediaPlayerContext;",
        "playerContext",
        "Lcom/apple/android/music/playback/player/MediaPlayerContext;",
        "helper",
        "Lcom/apple/android/music/playback/reporting/PlayActivityHelper;",
        "LNj/r0;",
        "pendingSendJob",
        "LNj/r0;",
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
.field public static final INSTANCE:Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;

.field private static final TAG:Ljava/lang/String;

.field private static final dispatcher:LNj/C;

.field private static helper:Lcom/apple/android/music/playback/reporting/PlayActivityHelper;

.field private static pendingSendJob:LNj/r0;

.field private static playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

.field private static final scope:LNj/G;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;->INSTANCE:Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;

    .line 7
    .line 8
    const-string v0, "ReportingServiceApi26"

    .line 9
    .line 10
    sput-object v0, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;->TAG:Ljava/lang/String;

    .line 11
    .line 12
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 13
    .line 14
    sget-object v0, LXj/b;->b:LXj/b;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    const/4 v2, 0x1

    .line 18
    invoke-virtual {v0, v2, v1}, LXj/b;->v0(ILjava/lang/String;)LNj/C;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sput-object v0, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;->dispatcher:LNj/C;

    .line 23
    .line 24
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-static {v1, v0}, Lei/e$a$a;->c(Lei/e$a;Lei/e;)Lei/e;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sget-object v1, LNj/D$a;->a:LNj/D$a;

    .line 33
    .line 34
    new-instance v2, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26$special$$inlined$CoroutineExceptionHandler$1;

    .line 35
    .line 36
    invoke-direct {v2, v1}, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26$special$$inlined$CoroutineExceptionHandler$1;-><init>(LNj/D$a;)V

    .line 37
    .line 38
    .line 39
    invoke-interface {v0, v2}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    sput-object v0, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;->scope:LNj/G;

    .line 48
    .line 49
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$ensureHelper(Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;)Lcom/apple/android/music/playback/reporting/PlayActivityHelper;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;->ensureHelper()Lcom/apple/android/music/playback/reporting/PlayActivityHelper;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getPendingSendJob$p()LNj/r0;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;->pendingSendJob:LNj/r0;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getScope$p()LNj/G;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;->scope:LNj/G;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getTAG$p()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$sendNow(Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;->sendNow()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$setPendingSendJob$p(LNj/r0;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;->pendingSendJob:LNj/r0;

    .line 2
    .line 3
    return-void
.end method

.method public static final enqueueWork(Lcom/apple/android/music/playback/reporting/PlayActivityEvent;)V
    .locals 3

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;->scope:LNj/G;

    .line 7
    .line 8
    new-instance v1, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26$enqueueWork$1;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26$enqueueWork$1;-><init>(Lcom/apple/android/music/playback/reporting/PlayActivityEvent;Lkotlin/coroutines/Continuation;)V

    .line 12
    .line 13
    .line 14
    const/4 p0, 0x3

    .line 15
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method private final ensureHelper()Lcom/apple/android/music/playback/reporting/PlayActivityHelper;
    .locals 1

    .line 1
    sget-object p0, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;->helper:Lcom/apple/android/music/playback/reporting/PlayActivityHelper;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    invoke-static {}, Lcom/apple/android/music/playback/player/MediaPlayerContextFactory;->createPlayerContext()Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    new-instance v0, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;

    .line 11
    .line 12
    invoke-direct {v0, p0}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;-><init>(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V

    .line 13
    .line 14
    .line 15
    sput-object p0, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 16
    .line 17
    sput-object v0, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;->helper:Lcom/apple/android/music/playback/reporting/PlayActivityHelper;

    .line 18
    .line 19
    return-object v0
.end method

.method private static synthetic getDispatcher$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method private final sendNow()V
    .locals 1

    .line 1
    sget-object p0, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;->playerContext:Lcom/apple/android/music/playback/player/MediaPlayerContext;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    sget-object v0, Lcom/apple/android/music/playback/reporting/ReportingServiceApi26;->helper:Lcom/apple/android/music/playback/reporting/PlayActivityHelper;

    .line 7
    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_1
    invoke-interface {p0}, Lcom/apple/android/music/playback/player/MediaPlayerContext;->canMakeNetworkRequestWithCurrentConditions()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_2

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/apple/android/music/playback/reporting/PlayActivityHelper;->sendEvents()V

    .line 18
    .line 19
    .line 20
    :cond_2
    :goto_0
    return-void
.end method
