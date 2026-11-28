.class public final Lcom/apple/android/music/player/mediarouter/cast/CastManager;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/player/mediarouter/cast/CastManager$CastListener;,
        Lcom/apple/android/music/player/mediarouter/cast/CastManager$Companion;,
        Lcom/apple/android/music/player/mediarouter/cast/CastManager$MediaRouterCallback;,
        Lcom/apple/android/music/player/mediarouter/cast/CastManager$RemoteMediaClientCallback;,
        Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;,
        Lcom/apple/android/music/player/mediarouter/cast/CastManager$TransferCallback;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00b8\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0006\n\u0002\u0010\t\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0014\u0008\u0007\u0018\u0000 \\2\u00020\u0001:\u0006]^_`a\\B\u001b\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0012\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0086@\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0019\u0010\u000e\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\r0\u000c0\u000b\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0007\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00122\u0008\u0008\u0002\u0010\u0016\u001a\u00020\u0015H\u0007\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0012\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ&\u0010\u001e\u001a\u0004\u0018\u00010\u00082\u0008\u0008\u0002\u0010\u001b\u001a\u00020\u00152\u0008\u0008\u0002\u0010\u001d\u001a\u00020\u001cH\u0082@\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0008H\u0082@\u00a2\u0006\u0004\u0008 \u0010\nJ\u0015\u0010\"\u001a\u00020!*\u0004\u0018\u00010\rH\u0002\u00a2\u0006\u0004\u0008\"\u0010#J\u0017\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008&\u0010\'J\u0017\u0010*\u001a\u00020\u00122\u0006\u0010)\u001a\u00020(H\u0002\u00a2\u0006\u0004\u0008*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010-R\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008/\u00100R\u0014\u00102\u001a\u0002018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00082\u00103R\u0014\u00105\u001a\u0002048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00085\u00106R\u0014\u00108\u001a\u0002078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00088\u00109R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008)\u0010:R\u0018\u0010;\u001a\u0004\u0018\u00010\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008;\u0010<R\u0014\u0010>\u001a\u00020=8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008>\u0010?R\u001a\u0010B\u001a\u0008\u0012\u0004\u0012\u00020A0@8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008B\u0010CR\u001a\u0010D\u001a\u0008\u0012\u0004\u0012\u00020!0@8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008D\u0010CR\u0018\u0010F\u001a\u00060ER\u00020\u00008\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008F\u0010GR\u0014\u0010I\u001a\u00020H8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008I\u0010JR\u0014\u0010L\u001a\u00020K8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008L\u0010MR\u0013\u0010Q\u001a\u0004\u0018\u00010N8F\u00a2\u0006\u0006\u001a\u0004\u0008O\u0010PR\u0011\u0010T\u001a\u00020A8F\u00a2\u0006\u0006\u001a\u0004\u0008R\u0010SR\u0017\u0010V\u001a\u0008\u0012\u0004\u0012\u00020A0\u000b8F\u00a2\u0006\u0006\u001a\u0004\u0008U\u0010\u000fR\u0011\u0010Y\u001a\u00020!8F\u00a2\u0006\u0006\u001a\u0004\u0008W\u0010XR\u0017\u0010[\u001a\u0008\u0012\u0004\u0012\u00020!0\u000b8F\u00a2\u0006\u0006\u001a\u0004\u0008Z\u0010\u000f\u00a8\u0006b"
    }
    d2 = {
        "Lcom/apple/android/music/player/mediarouter/cast/CastManager;",
        "",
        "Landroid/content/Context;",
        "context",
        "LNj/C;",
        "mainDispatcher",
        "<init>",
        "(Landroid/content/Context;LNj/C;)V",
        "Lce/b;",
        "getCastContext",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "LQj/g;",
        "",
        "LN4/m$g;",
        "getActiveRoutesFlow",
        "()LQj/g;",
        "",
        "id",
        "",
        "selectRoute",
        "(Ljava/lang/String;)V",
        "",
        "reason",
        "unselectRoute",
        "(I)V",
        "release",
        "()V",
        "retryCount",
        "",
        "delayMillis",
        "createCastContextWithRetry",
        "(IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "createCastContext",
        "Lca/b;",
        "toMediaRouteState",
        "(LN4/m$g;)Lca/b;",
        "deviceType",
        "",
        "isSupported",
        "(I)Z",
        "LN4/m;",
        "mediaRouter",
        "observeConnectedRoute",
        "(LN4/m;)V",
        "Landroid/content/Context;",
        "LNj/C;",
        "LNj/G;",
        "coroutineScope",
        "LNj/G;",
        "Lcom/apple/android/music/player/mediarouter/cast/CastManager$MediaRouterCallback;",
        "mediaRouterCallback",
        "Lcom/apple/android/music/player/mediarouter/cast/CastManager$MediaRouterCallback;",
        "Lcom/apple/android/music/player/mediarouter/cast/CastManager$RemoteMediaClientCallback;",
        "remoteMediaClientCallback",
        "Lcom/apple/android/music/player/mediarouter/cast/CastManager$RemoteMediaClientCallback;",
        "LN4/l;",
        "mediaRouteSelector",
        "LN4/l;",
        "LN4/m;",
        "castContext",
        "Lce/b;",
        "LZj/a;",
        "castContextMutex",
        "LZj/a;",
        "LQj/j0;",
        "Lcom/apple/android/music/player/mediarouter/cast/CastSessionState;",
        "connectionState",
        "LQj/j0;",
        "selectedRouteState",
        "Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;",
        "sessionManagerListener",
        "Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;",
        "Lcom/apple/android/music/player/mediarouter/cast/CastManager$TransferCallback;",
        "transferCallback",
        "Lcom/apple/android/music/player/mediarouter/cast/CastManager$TransferCallback;",
        "Lbe/e$c;",
        "castListener",
        "Lbe/e$c;",
        "Lce/e;",
        "getCurrentCastSession",
        "()Lce/e;",
        "currentCastSession",
        "getSessionState",
        "()Lcom/apple/android/music/player/mediarouter/cast/CastSessionState;",
        "sessionState",
        "getSessionStateFlow",
        "sessionStateFlow",
        "getRouteState",
        "()Lca/b;",
        "routeState",
        "getRouteStateFlow",
        "routeStateFlow",
        "Companion",
        "SessionListener",
        "TransferCallback",
        "CastListener",
        "MediaRouterCallback",
        "RemoteMediaClientCallback",
        "app_fuseRelease"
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
.field public static final $stable:I

.field public static final Companion:Lcom/apple/android/music/player/mediarouter/cast/CastManager$Companion;

.field private static final TAG:Ljava/lang/String;

.field private static instance:Lcom/apple/android/music/player/mediarouter/cast/CastManager;
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "StaticFieldLeak"
        }
    .end annotation
.end field


# instance fields
.field private volatile castContext:Lce/b;

.field private final castContextMutex:LZj/a;

.field private final castListener:Lbe/e$c;

.field private final connectionState:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Lcom/apple/android/music/player/mediarouter/cast/CastSessionState;",
            ">;"
        }
    .end annotation
.end field

.field private final context:Landroid/content/Context;

.field private final coroutineScope:LNj/G;

.field private final mainDispatcher:LNj/C;

.field private final mediaRouteSelector:LN4/l;

.field private final mediaRouter:LN4/m;

.field private final mediaRouterCallback:Lcom/apple/android/music/player/mediarouter/cast/CastManager$MediaRouterCallback;

.field private final remoteMediaClientCallback:Lcom/apple/android/music/player/mediarouter/cast/CastManager$RemoteMediaClientCallback;

.field private final selectedRouteState:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Lca/b;",
            ">;"
        }
    .end annotation
.end field

.field private final sessionManagerListener:Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;

.field private final transferCallback:Lcom/apple/android/music/player/mediarouter/cast/CastManager$TransferCallback;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->Companion:Lcom/apple/android/music/player/mediarouter/cast/CastManager$Companion;

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    sput v0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->$stable:I

    .line 12
    .line 13
    const-string v0, "CastManager"

    .line 14
    .line 15
    sput-object v0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->TAG:Ljava/lang/String;

    .line 16
    .line 17
    return-void
.end method

.method private constructor <init>(Landroid/content/Context;LNj/C;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->context:Landroid/content/Context;

    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->mainDispatcher:LNj/C;

    .line 4
    invoke-static {}, LGj/p;->c()LNj/L0;

    move-result-object v0

    .line 5
    invoke-static {v0, p2}, Lei/e$a$a;->c(Lei/e$a;Lei/e;)Lei/e;

    move-result-object p2

    .line 6
    invoke-static {p2}, LNj/H;->a(Lei/e;)LUj/d;

    move-result-object p2

    iput-object p2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->coroutineScope:LNj/G;

    .line 7
    new-instance p2, Lcom/apple/android/music/player/mediarouter/cast/CastManager$MediaRouterCallback;

    invoke-direct {p2}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$MediaRouterCallback;-><init>()V

    iput-object p2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->mediaRouterCallback:Lcom/apple/android/music/player/mediarouter/cast/CastManager$MediaRouterCallback;

    .line 8
    new-instance v0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$RemoteMediaClientCallback;

    invoke-direct {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$RemoteMediaClientCallback;-><init>()V

    iput-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->remoteMediaClientCallback:Lcom/apple/android/music/player/mediarouter/cast/CastManager$RemoteMediaClientCallback;

    .line 9
    const-string v0, "android.media.intent.category.REMOTE_PLAYBACK"

    invoke-static {v0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/util/Collection;

    .line 10
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_3

    .line 11
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    if-eqz v1, :cond_2

    if-nez v2, :cond_1

    .line 12
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 13
    :cond_1
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_0

    .line 14
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 15
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "category must not be null"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_3
    if-nez v2, :cond_4

    .line 16
    sget-object v0, LN4/l;->c:LN4/l;

    goto :goto_1

    .line 17
    :cond_4
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 18
    const-string v1, "controlCategories"

    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putStringArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 19
    new-instance v1, LN4/l;

    invoke-direct {v1, v0, v2}, LN4/l;-><init>(Landroid/os/Bundle;Ljava/util/ArrayList;)V

    move-object v0, v1

    .line 20
    :goto_1
    const-string v1, "build(...)"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->mediaRouteSelector:LN4/l;

    .line 21
    invoke-static {p1}, LN4/m;->d(Landroid/content/Context;)LN4/m;

    move-result-object p1

    const/4 v1, 0x4

    .line 22
    invoke-virtual {p1, v0, p2, v1}, LN4/m;->a(LN4/l;LN4/m$a;I)V

    .line 23
    invoke-direct {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->observeConnectedRoute(LN4/m;)V

    .line 24
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->mediaRouter:LN4/m;

    .line 25
    invoke-static {}, LZj/d;->a()LZj/c;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->castContextMutex:LZj/a;

    .line 26
    sget-object p1, Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Disconnected;->INSTANCE:Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Disconnected;

    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->connectionState:LQj/j0;

    .line 27
    invoke-static {}, LN4/m;->g()LN4/m$g;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->toMediaRouteState(LN4/m$g;)Lca/b;

    move-result-object p1

    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->selectedRouteState:LQj/j0;

    .line 28
    new-instance p1, Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;

    invoke-direct {p1, p0}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;-><init>(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)V

    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->sessionManagerListener:Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;

    .line 29
    new-instance p1, Lcom/apple/android/music/player/mediarouter/cast/CastManager$TransferCallback;

    invoke-direct {p1}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$TransferCallback;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->transferCallback:Lcom/apple/android/music/player/mediarouter/cast/CastManager$TransferCallback;

    .line 30
    new-instance p1, Lcom/apple/android/music/player/mediarouter/cast/CastManager$CastListener;

    invoke-direct {p1, p0}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$CastListener;-><init>(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)V

    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->castListener:Lbe/e$c;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LNj/C;ILkotlin/jvm/internal/g;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    .line 31
    sget-object p2, LNj/Y;->a:LXj/c;

    .line 32
    sget-object p2, LUj/q;->a:LOj/e;

    .line 33
    invoke-virtual {p2}, LOj/e;->z0()LOj/e;

    move-result-object p2

    .line 34
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;-><init>(Landroid/content/Context;LNj/C;)V

    return-void
.end method

.method public static final synthetic access$createCastContext(Lcom/apple/android/music/player/mediarouter/cast/CastManager;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->createCastContext(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$createCastContextWithRetry(Lcom/apple/android/music/player/mediarouter/cast/CastManager;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->createCastContextWithRetry(IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getCastContext$p(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)Lce/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->castContext:Lce/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getCastListener$p(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)Lbe/e$c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->castListener:Lbe/e$c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getConnectionState$p(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->connectionState:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getContext$p(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->context:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getInstance$cp()Lcom/apple/android/music/player/mediarouter/cast/CastManager;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->instance:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getMediaRouteSelector$p(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)LN4/l;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->mediaRouteSelector:LN4/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getMediaRouter$p(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)LN4/m;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->mediaRouter:LN4/m;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getRemoteMediaClientCallback$p(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)Lcom/apple/android/music/player/mediarouter/cast/CastManager$RemoteMediaClientCallback;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->remoteMediaClientCallback:Lcom/apple/android/music/player/mediarouter/cast/CastManager$RemoteMediaClientCallback;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getSelectedRouteState$p(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->selectedRouteState:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getSessionManagerListener$p(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->sessionManagerListener:Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getTransferCallback$p(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)Lcom/apple/android/music/player/mediarouter/cast/CastManager$TransferCallback;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->transferCallback:Lcom/apple/android/music/player/mediarouter/cast/CastManager$TransferCallback;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$isSupported(Lcom/apple/android/music/player/mediarouter/cast/CastManager;I)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->isSupported(I)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic access$setInstance$cp(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->instance:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$toMediaRouteState(Lcom/apple/android/music/player/mediarouter/cast/CastManager;LN4/m$g;)Lca/b;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->toMediaRouteState(LN4/m$g;)Lca/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final createCastContext(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lce/b;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, LNj/l;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {v0, v1, p1}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, LNj/l;->s()V

    .line 12
    .line 13
    .line 14
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadScheduledExecutor()Ljava/util/concurrent/ScheduledExecutorService;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    :try_start_0
    invoke-static {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getContext$p(Lcom/apple/android/music/player/mediarouter/cast/CastManager;)Landroid/content/Context;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-static {v1, p1}, Lce/b;->d(Landroid/content/Context;Ljava/util/concurrent/ExecutorService;)LVe/F;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    new-instance v2, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContext$2$1;

    .line 27
    .line 28
    invoke-direct {v2, p0, v0}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContext$2$1;-><init>(Lcom/apple/android/music/player/mediarouter/cast/CastManager;LNj/j;)V

    .line 29
    .line 30
    .line 31
    new-instance p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$sam$com_google_android_gms_tasks_OnSuccessListener$0;

    .line 32
    .line 33
    invoke-direct {p0, v2}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$sam$com_google_android_gms_tasks_OnSuccessListener$0;-><init>(Loi/l;)V

    .line 34
    .line 35
    .line 36
    sget-object v2, LVe/m;->a:LVe/E;

    .line 37
    .line 38
    invoke-virtual {v1, v2, p0}, LVe/F;->g(Ljava/util/concurrent/Executor;LVe/g;)LVe/F;

    .line 39
    .line 40
    .line 41
    new-instance p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContext$2$2;

    .line 42
    .line 43
    invoke-direct {p0, v0}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContext$2$2;-><init>(LNj/j;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, v2, p0}, LVe/F;->a(Ljava/util/concurrent/Executor;LVe/d;)V

    .line 47
    .line 48
    .line 49
    new-instance p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContext$2$3;

    .line 50
    .line 51
    invoke-direct {p0, v0}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContext$2$3;-><init>(LNj/j;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1, p0}, LVe/F;->d(LVe/f;)LVe/F;

    .line 55
    .line 56
    .line 57
    new-instance p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContext$2$4;

    .line 58
    .line 59
    invoke-direct {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContext$2$4;-><init>(Ljava/util/concurrent/ScheduledExecutorService;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, p0}, LNj/l;->u(Loi/l;)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :catch_0
    move-exception p0

    .line 67
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getTAG$cp()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    invoke-interface {p1}, Ljava/util/concurrent/ExecutorService;->shutdown()V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0}, LNj/l;->isActive()Z

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    if-eqz p1, :cond_0

    .line 78
    .line 79
    invoke-static {p0}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    invoke-virtual {v0, p0}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    :cond_0
    :goto_0
    invoke-virtual {v0}, LNj/l;->r()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 91
    .line 92
    return-object p0
.end method

.method private final createCastContextWithRetry(IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IJ",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lce/b;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContextWithRetry$2;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContextWithRetry$2;-><init>(Lcom/apple/android/music/player/mediarouter/cast/CastManager;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    new-instance p0, LQj/m0;

    .line 8
    .line 9
    invoke-direct {p0, v0}, LQj/m0;-><init>(Loi/p;)V

    .line 10
    .line 11
    .line 12
    new-instance v0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContextWithRetry$3;

    .line 13
    .line 14
    invoke-direct {v0, p2, p3, p1, v1}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContextWithRetry$3;-><init>(JILkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    new-instance p1, LQj/C;

    .line 18
    .line 19
    invoke-direct {p1, p0, v0}, LQj/C;-><init>(LQj/g;Loi/r;)V

    .line 20
    .line 21
    .line 22
    new-instance p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContextWithRetry$4;

    .line 23
    .line 24
    invoke-direct {p0, v1}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$createCastContextWithRetry$4;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 25
    .line 26
    .line 27
    new-instance p2, LQj/z;

    .line 28
    .line 29
    invoke-direct {p2, p1, p0}, LQj/z;-><init>(LQj/g;Loi/q;)V

    .line 30
    .line 31
    .line 32
    invoke-static {p2, p4}, Lcom/apple/android/music/library3/Q0;->x(LQj/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method

.method public static synthetic createCastContextWithRetry$default(Lcom/apple/android/music/player/mediarouter/cast/CastManager;IJLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    and-int/lit8 p6, p5, 0x1

    .line 2
    .line 3
    if-eqz p6, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x3

    .line 6
    :cond_0
    and-int/lit8 p5, p5, 0x2

    .line 7
    .line 8
    if-eqz p5, :cond_1

    .line 9
    .line 10
    const-wide/16 p2, 0x3e8

    .line 11
    .line 12
    :cond_1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->createCastContextWithRetry(IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method private final isSupported(I)Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method private final observeConnectedRoute(LN4/m;)V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$routeChangedFlow$1;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p1, p0, v1}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$routeChangedFlow$1;-><init>(LN4/m;Lcom/apple/android/music/player/mediarouter/cast/CastManager;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->h(Loi/p;)LQj/b;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v2, LQj/r;

    .line 12
    .line 13
    invoke-direct {v2, v0, v1}, LQj/r;-><init>(LQj/b;Lkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    new-instance v0, LE7/l;

    .line 17
    .line 18
    invoke-direct {v0, v2}, LE7/l;-><init>(Loi/q;)V

    .line 19
    .line 20
    .line 21
    new-instance v2, Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$$inlined$map$1;

    .line 22
    .line 23
    invoke-direct {v2, v0, p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$$inlined$map$1;-><init>(LQj/g;Lcom/apple/android/music/player/mediarouter/cast/CastManager;LN4/m;)V

    .line 24
    .line 25
    .line 26
    new-instance p1, Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$2;

    .line 27
    .line 28
    invoke-direct {p1, p0, v1}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$observeConnectedRoute$2;-><init>(Lcom/apple/android/music/player/mediarouter/cast/CastManager;Lkotlin/coroutines/Continuation;)V

    .line 29
    .line 30
    .line 31
    new-instance v0, LQj/b0;

    .line 32
    .line 33
    invoke-direct {v0, v2, p1}, LQj/b0;-><init>(LQj/g;Loi/p;)V

    .line 34
    .line 35
    .line 36
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->coroutineScope:LNj/G;

    .line 37
    .line 38
    invoke-static {v0, p0}, Lcom/apple/android/music/library3/Q0;->B(LQj/g;LNj/G;)LNj/J0;

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method private final toMediaRouteState(LN4/m$g;)Lca/b;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p0, Lca/b$c;->a:Lca/b$c;

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    invoke-static {}, LN4/m;->b()V

    .line 7
    .line 8
    .line 9
    invoke-static {}, LN4/m;->c()LN4/a;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    iget-object p0, p0, LN4/a;->w:LN4/m$g;

    .line 14
    .line 15
    if-eqz p0, :cond_5

    .line 16
    .line 17
    if-ne p0, p1, :cond_1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    invoke-static {}, LN4/m;->b()V

    .line 21
    .line 22
    .line 23
    invoke-static {}, LN4/m;->c()LN4/a;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    iget-object p0, p0, LN4/a;->x:LN4/m$g;

    .line 28
    .line 29
    if-ne p0, p1, :cond_2

    .line 30
    .line 31
    :goto_0
    sget-object p0, Lca/b$c;->a:Lca/b$c;

    .line 32
    .line 33
    return-object p0

    .line 34
    :cond_2
    iget p0, p1, LN4/m$g;->i:I

    .line 35
    .line 36
    const/4 v0, 0x1

    .line 37
    if-eq p0, v0, :cond_4

    .line 38
    .line 39
    const/4 v0, 0x2

    .line 40
    if-eq p0, v0, :cond_3

    .line 41
    .line 42
    sget-object p0, Lca/b$c;->a:Lca/b$c;

    .line 43
    .line 44
    return-object p0

    .line 45
    :cond_3
    new-instance p0, Lca/b$a;

    .line 46
    .line 47
    invoke-direct {p0, p1}, Lca/b$a;-><init>(LN4/m$g;)V

    .line 48
    .line 49
    .line 50
    return-object p0

    .line 51
    :cond_4
    new-instance p0, Lca/b$b;

    .line 52
    .line 53
    invoke-direct {p0, p1}, Lca/b$b;-><init>(LN4/m$g;)V

    .line 54
    .line 55
    .line 56
    return-object p0

    .line 57
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 58
    .line 59
    const-string p1, "There is no default route.  The media router has not yet been fully initialized."

    .line 60
    .line 61
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw p0
.end method

.method public static synthetic unselectRoute$default(Lcom/apple/android/music/player/mediarouter/cast/CastManager;IILjava/lang/Object;)V
    .locals 0

    .line 1
    const/4 p3, 0x1

    .line 2
    and-int/2addr p2, p3

    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    move p1, p3

    .line 6
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->unselectRoute(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final getActiveRoutesFlow()LQj/g;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/g<",
            "Ljava/util/List<",
            "LN4/m$g;",
            ">;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getActiveRoutesFlow$1;-><init>(Lcom/apple/android/music/player/mediarouter/cast/CastManager;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->h(Loi/p;)LQj/b;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->mainDispatcher:LNj/C;

    .line 12
    .line 13
    invoke-static {v0, p0}, Lcom/apple/android/music/library3/Q0;->z(LQj/g;Lei/e;)LQj/g;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final getCastContext(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lce/b;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getCastContext$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getCastContext$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getCastContext$1;->label:I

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
    iput v1, v0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getCastContext$1;->label:I

    .line 18
    .line 19
    :goto_0
    move-object v5, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getCastContext$1;

    .line 22
    .line 23
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getCastContext$1;-><init>(Lcom/apple/android/music/player/mediarouter/cast/CastManager;Lkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object p1, v5, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getCastContext$1;->result:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v1, v5, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getCastContext$1;->label:I

    .line 32
    .line 33
    const/4 v2, 0x2

    .line 34
    const/4 v3, 0x1

    .line 35
    const/4 v8, 0x0

    .line 36
    if-eqz v1, :cond_3

    .line 37
    .line 38
    if-eq v1, v3, :cond_2

    .line 39
    .line 40
    if-ne v1, v2, :cond_1

    .line 41
    .line 42
    iget-object p0, v5, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getCastContext$1;->L$2:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    .line 45
    .line 46
    iget-object v0, v5, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getCastContext$1;->L$1:Ljava/lang/Object;

    .line 47
    .line 48
    move-object v1, v0

    .line 49
    check-cast v1, LZj/a;

    .line 50
    .line 51
    iget-object v0, v5, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getCastContext$1;->L$0:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    .line 54
    .line 55
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    .line 57
    .line 58
    goto :goto_4

    .line 59
    :catchall_0
    move-exception v0

    .line 60
    move-object p0, v0

    .line 61
    goto/16 :goto_7

    .line 62
    .line 63
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 64
    .line 65
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 66
    .line 67
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    throw p0

    .line 71
    :cond_2
    iget-object p0, v5, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getCastContext$1;->L$1:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast p0, LZj/a;

    .line 74
    .line 75
    iget-object v1, v5, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getCastContext$1;->L$0:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast v1, Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    .line 78
    .line 79
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->castContext:Lce/b;

    .line 87
    .line 88
    if-nez p1, :cond_9

    .line 89
    .line 90
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->castContextMutex:LZj/a;

    .line 91
    .line 92
    iput-object p0, v5, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getCastContext$1;->L$0:Ljava/lang/Object;

    .line 93
    .line 94
    iput-object p1, v5, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getCastContext$1;->L$1:Ljava/lang/Object;

    .line 95
    .line 96
    iput v3, v5, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getCastContext$1;->label:I

    .line 97
    .line 98
    invoke-interface {p1, v5}, LZj/a;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    if-ne v1, v0, :cond_4

    .line 103
    .line 104
    goto :goto_3

    .line 105
    :cond_4
    move-object v1, p0

    .line 106
    move-object p0, p1

    .line 107
    :goto_2
    :try_start_1
    iget-object p1, v1, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->castContext:Lce/b;

    .line 108
    .line 109
    if-nez p1, :cond_8

    .line 110
    .line 111
    iput-object v1, v5, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getCastContext$1;->L$0:Ljava/lang/Object;

    .line 112
    .line 113
    iput-object p0, v5, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getCastContext$1;->L$1:Ljava/lang/Object;

    .line 114
    .line 115
    iput-object v1, v5, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getCastContext$1;->L$2:Ljava/lang/Object;

    .line 116
    .line 117
    iput v2, v5, Lcom/apple/android/music/player/mediarouter/cast/CastManager$getCastContext$1;->label:I

    .line 118
    .line 119
    const/4 v6, 0x3

    .line 120
    const/4 v7, 0x0

    .line 121
    const/4 v2, 0x0

    .line 122
    const-wide/16 v3, 0x0

    .line 123
    .line 124
    invoke-static/range {v1 .. v7}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->createCastContextWithRetry$default(Lcom/apple/android/music/player/mediarouter/cast/CastManager;IJLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 128
    if-ne p1, v0, :cond_5

    .line 129
    .line 130
    :goto_3
    return-object v0

    .line 131
    :cond_5
    move-object v0, v1

    .line 132
    move-object v1, p0

    .line 133
    move-object p0, v0

    .line 134
    :goto_4
    :try_start_2
    check-cast p1, Lce/b;

    .line 135
    .line 136
    if-eqz p1, :cond_6

    .line 137
    .line 138
    invoke-virtual {p1}, Lce/b;->c()Lce/j;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    invoke-virtual {v2}, Lce/j;->c()Lce/e;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    if-eqz v2, :cond_7

    .line 147
    .line 148
    iget-object v3, v0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->sessionManagerListener:Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;

    .line 149
    .line 150
    const/4 v4, 0x0

    .line 151
    invoke-virtual {v3, v2, v4}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;->onSessionResumed(Lce/e;Z)V

    .line 152
    .line 153
    .line 154
    goto :goto_5

    .line 155
    :cond_6
    move-object p1, v8

    .line 156
    :cond_7
    :goto_5
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->castContext:Lce/b;

    .line 157
    .line 158
    move-object p0, v0

    .line 159
    goto :goto_6

    .line 160
    :catchall_1
    move-exception v0

    .line 161
    move-object p1, v0

    .line 162
    move-object v1, p0

    .line 163
    move-object p0, p1

    .line 164
    goto :goto_7

    .line 165
    :cond_8
    move-object v9, v1

    .line 166
    move-object v1, p0

    .line 167
    move-object p0, v9

    .line 168
    :goto_6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 169
    .line 170
    invoke-interface {v1, v8}, LZj/a;->b(Ljava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    goto :goto_8

    .line 174
    :goto_7
    invoke-interface {v1, v8}, LZj/a;->b(Ljava/lang/Object;)V

    .line 175
    .line 176
    .line 177
    throw p0

    .line 178
    :cond_9
    :goto_8
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->castContext:Lce/b;

    .line 179
    .line 180
    return-object p0
.end method

.method public final getCurrentCastSession()Lce/e;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->castContext:Lce/b;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lce/b;->c()Lce/j;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lce/j;->c()Lce/e;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return-object p0
.end method

.method public final getRouteState()Lca/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->selectedRouteState:LQj/j0;

    .line 2
    .line 3
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lca/b;

    .line 8
    .line 9
    return-object p0
.end method

.method public final getRouteStateFlow()LQj/g;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/g<",
            "Lca/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->selectedRouteState:LQj/j0;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getSessionState()Lcom/apple/android/music/player/mediarouter/cast/CastSessionState;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->connectionState:LQj/j0;

    .line 2
    .line 3
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/player/mediarouter/cast/CastSessionState;

    .line 8
    .line 9
    return-object p0
.end method

.method public final getSessionStateFlow()LQj/g;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/g<",
            "Lcom/apple/android/music/player/mediarouter/cast/CastSessionState;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->connectionState:LQj/j0;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final release()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->castContext:Lce/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lce/b;->c()Lce/j;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->sessionManagerListener:Lcom/apple/android/music/player/mediarouter/cast/CastManager$SessionListener;

    .line 12
    .line 13
    const-class v2, Lce/e;

    .line 14
    .line 15
    invoke-virtual {v0, v1, v2}, Lce/j;->e(Lce/k;Ljava/lang/Class;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->castContext:Lce/b;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    iget-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->transferCallback:Lcom/apple/android/music/player/mediarouter/cast/CastManager$TransferCallback;

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lce/b;->f(Lce/m;)V

    .line 25
    .line 26
    .line 27
    :cond_1
    const/4 v0, 0x0

    .line 28
    const/4 v1, 0x1

    .line 29
    const/4 v2, 0x0

    .line 30
    invoke-static {p0, v0, v1, v2}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->unselectRoute$default(Lcom/apple/android/music/player/mediarouter/cast/CastManager;IILjava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->mediaRouter:LN4/m;

    .line 34
    .line 35
    iget-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->mediaRouterCallback:Lcom/apple/android/music/player/mediarouter/cast/CastManager$MediaRouterCallback;

    .line 36
    .line 37
    invoke-virtual {v0, v1}, LN4/m;->j(LN4/m$a;)V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->connectionState:LQj/j0;

    .line 41
    .line 42
    sget-object v1, Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Disconnected;->INSTANCE:Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Disconnected;

    .line 43
    .line 44
    invoke-interface {v0, v1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->coroutineScope:LNj/G;

    .line 48
    .line 49
    invoke-static {p0, v2}, LNj/H;->d(LNj/G;Ljava/util/concurrent/CancellationException;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public final selectRoute(Ljava/lang/String;)V
    .locals 3

    .line 1
    const-string v0, "id"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->mediaRouter:LN4/m;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    invoke-static {}, LN4/m;->f()Ljava/util/ArrayList;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "getRoutes(...)"

    .line 16
    .line 17
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    move-object v2, v1

    .line 35
    check-cast v2, LN4/m$g;

    .line 36
    .line 37
    iget-object v2, v2, LN4/m$g;->c:Ljava/lang/String;

    .line 38
    .line 39
    invoke-static {v2, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_0

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    const/4 v1, 0x0

    .line 47
    :goto_0
    check-cast v1, LN4/m$g;

    .line 48
    .line 49
    if-eqz v1, :cond_2

    .line 50
    .line 51
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->mediaRouter:LN4/m;

    .line 52
    .line 53
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    .line 55
    .line 56
    const/4 p0, 0x1

    .line 57
    invoke-virtual {v1, p0}, LN4/m$g;->l(Z)V

    .line 58
    .line 59
    .line 60
    :cond_2
    return-void
.end method

.method public final unselectRoute()V
    .locals 3

    .line 1
    const/4 v0, 0x1

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-static {p0, v2, v0, v1}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->unselectRoute$default(Lcom/apple/android/music/player/mediarouter/cast/CastManager;IILjava/lang/Object;)V

    return-void
.end method

.method public final unselectRoute(I)V
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->mediaRouter:LN4/m;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, LN4/m;->m(I)V

    return-void
.end method
