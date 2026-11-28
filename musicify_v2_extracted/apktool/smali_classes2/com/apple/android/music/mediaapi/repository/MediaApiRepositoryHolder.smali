.class public final Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0005"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;",
        "",
        "<init>",
        "()V",
        "Companion",
        "SV_MediaApi_release"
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
.field public static final Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

.field public static volatile instance:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

.field private static volatile mediaApiSharedPreferences:Ls9/c;

.field private static mediaApiTokenProvider:LB9/a;

.field private static resourceProvider:Ls9/b;

.field private static final singleThreadDispatcher:LNj/i0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 8
    .line 9
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "newSingleThreadExecutor(...)"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    new-instance v1, LNj/j0;

    .line 19
    .line 20
    invoke-direct {v1, v0}, LNj/j0;-><init>(Ljava/util/concurrent/Executor;)V

    .line 21
    .line 22
    .line 23
    sput-object v1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->singleThreadDispatcher:LNj/i0;

    .line 24
    .line 25
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$getMediaApiSharedPreferences$cp()Ls9/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->mediaApiSharedPreferences:Ls9/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getMediaApiTokenProvider$cp()LB9/a;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->mediaApiTokenProvider:LB9/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getResourceProvider$cp()Ls9/b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->resourceProvider:Ls9/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getSingleThreadDispatcher$cp()LNj/i0;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->singleThreadDispatcher:LNj/i0;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$setMediaApiSharedPreferences$cp(Ls9/c;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->mediaApiSharedPreferences:Ls9/c;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setMediaApiTokenProvider$cp(LB9/a;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->mediaApiTokenProvider:LB9/a;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setResourceProvider$cp(Ls9/b;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->resourceProvider:Ls9/b;

    .line 2
    .line 3
    return-void
.end method

.method public static final clearBlocking()V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->clearBlocking()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static final getMediaApiWithHTTPCache()Lw9/a;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getMediaApiWithHTTPCache()Lw9/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static final init(Ls9/c;Ls9/a;Ls9/b;LB9/a;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1, p2, p3}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->init(Ls9/c;Ls9/a;Ls9/b;LB9/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
