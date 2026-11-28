.class public final Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\r\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\n\u0010\u000bJ3\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0007\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\u000cH\u0000\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0010H\u0000\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u001d\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u001dH\u0007\u00a2\u0006\u0004\u0008 \u0010\u001fJ\u0015\u0010#\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020!\u00a2\u0006\u0004\u0008#\u0010$J\u000f\u0010%\u001a\u00020\u0012H\u0007\u00a2\u0006\u0004\u0008%\u0010\u0003J\u0010\u0010&\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0004\u0008&\u0010\'R\"\u0010)\u001a\u00020(8\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\u0008)\u0010*\u001a\u0004\u0008+\u0010,\"\u0004\u0008-\u0010.R\u0017\u00100\u001a\u00020/8\u0006\u00a2\u0006\u000c\n\u0004\u00080\u00101\u001a\u0004\u00082\u00103R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000f\u00104R\u0018\u0010\r\u001a\u0004\u0018\u00010\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\r\u00105R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0011\u00106\u00a8\u00067"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;",
        "",
        "<init>",
        "()V",
        "Ls9/a;",
        "errorReporter",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;",
        "buildMediaApiRepositoryImpl",
        "(Ls9/a;)Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;",
        "",
        "isInitialized",
        "()Z",
        "Ls9/c;",
        "mediaApiSharedPreferences",
        "Ls9/b;",
        "resourceProvider",
        "LB9/a;",
        "mediaApiTokenProvider",
        "",
        "init",
        "(Ls9/c;Ls9/a;Ls9/b;LB9/a;)V",
        "getMediaApiSharedPreferences$SV_MediaApi_release",
        "()Ls9/c;",
        "getMediaApiSharedPreferences",
        "getMediaApiTokenProvider$SV_MediaApi_release",
        "()LB9/a;",
        "getMediaApiTokenProvider",
        "getMediaApiResourceProvider",
        "()Ls9/b;",
        "Lw9/a;",
        "getMediaApi",
        "()Lw9/a;",
        "getMediaApiWithHTTPCache",
        "LNj/G;",
        "scope",
        "clearAsync",
        "(LNj/G;)V",
        "clearBlocking",
        "clear",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;",
        "instance",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;",
        "getInstance",
        "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;",
        "setInstance",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;)V",
        "LNj/i0;",
        "singleThreadDispatcher",
        "LNj/i0;",
        "getSingleThreadDispatcher",
        "()LNj/i0;",
        "Ls9/b;",
        "Ls9/c;",
        "LB9/a;",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;-><init>()V

    return-void
.end method

.method private final buildMediaApiRepositoryImpl(Ls9/a;)Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;
    .locals 7

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getMediaApi()Lw9/a;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    const-class p0, Lcom/apple/android/music/mediaapi/cache/MediaApiCache;

    .line 6
    .line 7
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 8
    .line 9
    invoke-virtual {v0, p0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    monitor-enter p0

    .line 14
    :try_start_0
    sget-object v0, Lp9/i;->a:Lcom/apple/android/music/mediaapi/cache/MediaApiCache;

    .line 15
    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Llb/a;->a()LCk/b0;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iget-object v0, v0, LCk/b0;->a:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v0, Landroid/content/Context;

    .line 29
    .line 30
    const-class v2, Lcom/apple/android/music/mediaapi/cache/MediaApiCache;

    .line 31
    .line 32
    const-string v3, "MediaApiCache"

    .line 33
    .line 34
    invoke-static {v0, v2, v3}, Landroidx/room/t;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;)Landroidx/room/w$a;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const/4 v2, 0x0

    .line 39
    iput-boolean v2, v0, Landroidx/room/w$a;->p:Z

    .line 40
    .line 41
    const/4 v2, 0x1

    .line 42
    iput-boolean v2, v0, Landroidx/room/w$a;->q:Z

    .line 43
    .line 44
    invoke-virtual {v0}, Landroidx/room/w$a;->b()Landroidx/room/w;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Lcom/apple/android/music/mediaapi/cache/MediaApiCache;

    .line 49
    .line 50
    sput-object v0, Lp9/i;->a:Lcom/apple/android/music/mediaapi/cache/MediaApiCache;

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :catchall_0
    move-exception v0

    .line 54
    move-object p1, v0

    .line 55
    goto :goto_1

    .line 56
    :cond_0
    :goto_0
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    .line 58
    monitor-exit p0

    .line 59
    sget-object v2, Lp9/i;->a:Lcom/apple/android/music/mediaapi/cache/MediaApiCache;

    .line 60
    .line 61
    if-eqz v2, :cond_1

    .line 62
    .line 63
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 64
    .line 65
    const/4 v6, 0x0

    .line 66
    const/4 v3, 0x0

    .line 67
    const/4 v5, 0x4

    .line 68
    move-object v4, p1

    .line 69
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;-><init>(Lw9/a;Lcom/apple/android/music/mediaapi/cache/MediaApiCache;ILs9/a;ILkotlin/jvm/internal/g;)V

    .line 70
    .line 71
    .line 72
    return-object v0

    .line 73
    :cond_1
    const-string p0, "INSTANCE"

    .line 74
    .line 75
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    const/4 p0, 0x0

    .line 79
    throw p0

    .line 80
    :goto_1
    monitor-exit p0

    .line 81
    throw p1
.end method


# virtual methods
.method public final clear(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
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
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getSingleThreadDispatcher()LNj/i0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion$clear$2;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion$clear$2;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0, v0, p1}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 16
    .line 17
    if-ne p0, p1, :cond_0

    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    .line 22
    return-object p0
.end method

.method public final clearAsync(LNj/G;)V
    .locals 2

    .line 1
    const-string p0, "scope"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion$clearAsync$1;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-direct {p0, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion$clearAsync$1;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x3

    .line 13
    invoke-static {p1, v0, v0, p0, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final clearBlocking()V
    .locals 1

    .line 1
    new-instance p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion$clearBlocking$1;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p0, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion$clearBlocking$1;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    invoke-static {p0}, LNj/g;->e(Loi/p;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final getInstance()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->instance:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "instance"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method

.method public final getMediaApi()Lw9/a;
    .locals 0

    .line 1
    invoke-static {}, LE/a;->h()Lw9/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final getMediaApiResourceProvider()Ls9/b;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->access$getResourceProvider$cp()Ls9/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final getMediaApiSharedPreferences$SV_MediaApi_release()Ls9/c;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->access$getMediaApiSharedPreferences$cp()Ls9/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 9
    .line 10
    const-string v0, "MediaApiRepositoryHolder has not been initialized with a valid MediaApiSharedPreferences"

    .line 11
    .line 12
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p0
.end method

.method public final getMediaApiTokenProvider$SV_MediaApi_release()LB9/a;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->access$getMediaApiTokenProvider$cp()LB9/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final getMediaApiWithHTTPCache()Lw9/a;
    .locals 0

    .line 1
    invoke-static {}, LE/a;->i()Lw9/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final getSingleThreadDispatcher()LNj/i0;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->access$getSingleThreadDispatcher$cp()LNj/i0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final init(Ls9/c;Ls9/a;Ls9/b;LB9/a;)V
    .locals 1

    .line 1
    const-string v0, "mediaApiSharedPreferences"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "errorReporter"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p3}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->access$setResourceProvider$cp(Ls9/b;)V

    .line 12
    .line 13
    .line 14
    invoke-static {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->access$setMediaApiSharedPreferences$cp(Ls9/c;)V

    .line 15
    .line 16
    .line 17
    invoke-static {p4}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->access$setMediaApiTokenProvider$cp(LB9/a;)V

    .line 18
    .line 19
    .line 20
    invoke-direct {p0, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->buildMediaApiRepositoryImpl(Ls9/a;)Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->setInstance(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final isInitialized()Z
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->access$getMediaApiSharedPreferences$cp()Ls9/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public final setInstance(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;)V
    .locals 0

    .line 1
    const-string p0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sput-object p1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->instance:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 7
    .line 8
    return-void
.end method
