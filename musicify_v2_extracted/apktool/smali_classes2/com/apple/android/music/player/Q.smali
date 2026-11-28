.class public final Lcom/apple/android/music/player/Q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz3/F;
.implements Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;
.implements Lcom/apple/android/music/player/m0$c;
.implements Lcom/apple/android/music/playback/player/TimedTextOutput;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/player/Q$a;
    }
.end annotation


# static fields
.field public static final synthetic k:I


# instance fields
.field public final a:Lcom/apple/android/music/player/m0;

.field public final b:Landroid/os/Handler;

.field public final c:Ljava/util/ArrayList;

.field public d:Lcom/apple/android/music/player/Z0;

.field public e:Lz3/W;

.field public f:LB3/c;

.field public final g:LUj/d;

.field public final h:LUj/d;

.field public final i:LUj/d;

.field public j:Lz3/w;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/player/m0;Landroid/os/Handler;)V
    .locals 2

    .line 1
    const-string v0, "sessionManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "serviceHandler"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/android/music/player/Q;->b:Landroid/os/Handler;

    .line 17
    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/apple/android/music/player/Q;->c:Ljava/util/ArrayList;

    .line 24
    .line 25
    new-instance v0, Lcom/apple/android/music/player/Z0;

    .line 26
    .line 27
    invoke-direct {v0}, Lcom/apple/android/music/player/Z0;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lcom/apple/android/music/player/Q;->d:Lcom/apple/android/music/player/Z0;

    .line 31
    .line 32
    sget-object v0, Lz3/W;->d:Lz3/W;

    .line 33
    .line 34
    iput-object v0, p0, Lcom/apple/android/music/player/Q;->e:Lz3/W;

    .line 35
    .line 36
    sget-object v0, LB3/c;->d:LB3/c;

    .line 37
    .line 38
    const-string v1, "EMPTY_TIME_ZERO"

    .line 39
    .line 40
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    iput-object v0, p0, Lcom/apple/android/music/player/Q;->f:LB3/c;

    .line 44
    .line 45
    iget-object v0, p1, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 46
    .line 47
    invoke-interface {v0, p0, p2}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->setTimedTextOutputHandler(Lcom/apple/android/music/playback/player/TimedTextOutput;Landroid/os/Handler;)V

    .line 48
    .line 49
    .line 50
    iget-object p1, p1, Lcom/apple/android/music/player/m0;->z:LUj/d;

    .line 51
    .line 52
    iput-object p1, p0, Lcom/apple/android/music/player/Q;->g:LUj/d;

    .line 53
    .line 54
    invoke-static {}, LNj/H;->b()LUj/d;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    iput-object p1, p0, Lcom/apple/android/music/player/Q;->h:LUj/d;

    .line 59
    .line 60
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    const-string v0, "newSingleThreadExecutor(...)"

    .line 69
    .line 70
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    new-instance v0, LNj/j0;

    .line 74
    .line 75
    invoke-direct {v0, p2}, LNj/j0;-><init>(Ljava/util/concurrent/Executor;)V

    .line 76
    .line 77
    .line 78
    invoke-static {p1, v0}, Lei/e$a$a;->c(Lei/e$a;Lei/e;)Lei/e;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    sget-object p2, LNj/D$a;->a:LNj/D$a;

    .line 83
    .line 84
    new-instance v0, Lcom/apple/android/music/player/Q$E;

    .line 85
    .line 86
    invoke-direct {v0, p2}, Lei/a;-><init>(Lei/e$b;)V

    .line 87
    .line 88
    .line 89
    invoke-interface {p1, v0}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-static {p1}, LNj/H;->a(Lei/e;)LUj/d;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    iput-object p1, p0, Lcom/apple/android/music/player/Q;->i:LUj/d;

    .line 98
    .line 99
    return-void
.end method


# virtual methods
.method public final A()Lz3/Q;
    .locals 1

    .line 1
    sget-object p0, Lz3/Q;->b:Lz3/Q;

    .line 2
    .line 3
    const-string v0, "EMPTY"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public final B()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 4
    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->canSkipToNextItem()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final C()LB3/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->f:LB3/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public final D(Z)V
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    return-void
.end method

.method public final E(Lz3/y;)V
    .locals 0

    .line 1
    const-string p0, "mediaMetadata"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final F()V
    .locals 0

    .line 1
    return-void
.end method

.method public final G()V
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    return-void
.end method

.method public final H()Lz3/P;
    .locals 1

    .line 1
    sget-object p0, Lz3/P;->J:Lz3/P;

    .line 2
    .line 3
    const-string v0, "DEFAULT"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public final I()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/player/Q;->m0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final J()I
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 4
    .line 5
    instance-of v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    :goto_0
    if-eqz p0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->getVolume()I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0

    .line 20
    :cond_1
    const/4 p0, 0x0

    .line 21
    return p0
.end method

.method public final K()J
    .locals 2

    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    return-wide v0
.end method

.method public final L()Lz3/F$a;
    .locals 7

    .line 1
    new-instance p0, Landroid/util/SparseBooleanArray;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/util/SparseBooleanArray;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lz3/F$a$a;->b:[I

    .line 7
    .line 8
    array-length v1, v0

    .line 9
    const/4 v2, 0x0

    .line 10
    move v3, v2

    .line 11
    :goto_0
    const/4 v4, 0x1

    .line 12
    if-ge v3, v1, :cond_0

    .line 13
    .line 14
    aget v5, v0, v3

    .line 15
    .line 16
    const/4 v6, 0x0

    .line 17
    xor-int/2addr v6, v4

    .line 18
    invoke-static {v6}, LF3/m;->y(Z)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v5, v4}, Landroid/util/SparseBooleanArray;->append(IZ)V

    .line 22
    .line 23
    .line 24
    add-int/lit8 v3, v3, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance v0, Lz3/F$a;

    .line 28
    .line 29
    xor-int/lit8 v1, v2, 0x1

    .line 30
    .line 31
    invoke-static {v1}, LF3/m;->y(Z)V

    .line 32
    .line 33
    .line 34
    new-instance v1, Lz3/q;

    .line 35
    .line 36
    invoke-direct {v1, p0}, Lz3/q;-><init>(Landroid/util/SparseBooleanArray;)V

    .line 37
    .line 38
    .line 39
    invoke-direct {v0, v1}, Lz3/F$a;-><init>(Lz3/q;)V

    .line 40
    .line 41
    .line 42
    return-object v0
.end method

.method public final M(Lz3/P;)V
    .locals 0

    .line 1
    const-string p0, "parameters"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final N()J
    .locals 2

    .line 1
    const-wide/16 v0, 0xa

    .line 2
    .line 3
    return-wide v0
.end method

.method public final O()Lz3/W;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->e:Lz3/W;

    .line 2
    .line 3
    return-object p0
.end method

.method public final P(Lz3/w;I)V
    .locals 9

    .line 1
    const-string v0, "mediaItem"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p2, :cond_4

    .line 7
    .line 8
    iget-object p2, p0, Lcom/apple/android/music/player/Q;->j:Lz3/w;

    .line 9
    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    invoke-virtual {p2}, Lz3/w;->hashCode()I

    .line 13
    .line 14
    .line 15
    :cond_0
    invoke-virtual {p1}, Lz3/w;->hashCode()I

    .line 16
    .line 17
    .line 18
    iget-object p2, p1, Lz3/w;->d:Lz3/y;

    .line 19
    .line 20
    iget-object v0, p2, Lz3/y;->J:Landroid/os/Bundle;

    .line 21
    .line 22
    const/16 v1, -0x3e7

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    const-string v2, "com.apple.android.music.playback.metadata.LIKE_STATE"

    .line 27
    .line 28
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 29
    .line 30
    .line 31
    :cond_1
    iget-object p2, p2, Lz3/y;->J:Landroid/os/Bundle;

    .line 32
    .line 33
    if-eqz p2, :cond_2

    .line 34
    .line 35
    const-string v0, "com.apple.android.music.playback.metadata.IN_LIBRARY"

    .line 36
    .line 37
    invoke-virtual {p2, v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 38
    .line 39
    .line 40
    :cond_2
    iput-object p1, p0, Lcom/apple/android/music/player/Q;->j:Lz3/w;

    .line 41
    .line 42
    iget-object p2, p0, Lcom/apple/android/music/player/Q;->d:Lcom/apple/android/music/player/Z0;

    .line 43
    .line 44
    iget-object p2, p2, Lcom/apple/android/music/player/Z0;->e:Ljava/util/List;

    .line 45
    .line 46
    check-cast p2, Ljava/util/Collection;

    .line 47
    .line 48
    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    .line 49
    .line 50
    .line 51
    move-result p2

    .line 52
    if-nez p2, :cond_3

    .line 53
    .line 54
    new-instance p2, Lcom/apple/android/music/player/Z0;

    .line 55
    .line 56
    invoke-direct {p2}, Lcom/apple/android/music/player/Z0;-><init>()V

    .line 57
    .line 58
    .line 59
    invoke-static {p1}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Ljava/util/Collection;

    .line 64
    .line 65
    iget-object v1, p0, Lcom/apple/android/music/player/Q;->d:Lcom/apple/android/music/player/Z0;

    .line 66
    .line 67
    iget-object v1, v1, Lcom/apple/android/music/player/Z0;->e:Ljava/util/List;

    .line 68
    .line 69
    check-cast v1, Ljava/lang/Iterable;

    .line 70
    .line 71
    const/4 v2, 0x1

    .line 72
    invoke-static {v1, v2}, Lbi/v;->V(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    check-cast v1, Ljava/lang/Iterable;

    .line 77
    .line 78
    invoke-static {v1, v0}, Lbi/v;->u0(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    iput-object v0, p2, Lcom/apple/android/music/player/Z0;->e:Ljava/util/List;

    .line 83
    .line 84
    iput-object p2, p0, Lcom/apple/android/music/player/Q;->d:Lcom/apple/android/music/player/Z0;

    .line 85
    .line 86
    :goto_0
    move v5, v2

    .line 87
    goto :goto_1

    .line 88
    :cond_3
    const/4 v2, 0x0

    .line 89
    goto :goto_0

    .line 90
    :goto_1
    iget-object v6, p0, Lcom/apple/android/music/player/Q;->d:Lcom/apple/android/music/player/Z0;

    .line 91
    .line 92
    new-instance v3, Lcom/apple/android/music/player/Q$v;

    .line 93
    .line 94
    const/4 v8, 0x0

    .line 95
    move-object v4, p0

    .line 96
    move-object v7, p1

    .line 97
    invoke-direct/range {v3 .. v8}, Lcom/apple/android/music/player/Q$v;-><init>(Lcom/apple/android/music/player/Q;ZLcom/apple/android/music/player/Z0;Lz3/w;Lkotlin/coroutines/Continuation;)V

    .line 98
    .line 99
    .line 100
    const/4 p0, 0x3

    .line 101
    iget-object p1, v4, Lcom/apple/android/music/player/Q;->g:LUj/d;

    .line 102
    .line 103
    const/4 p2, 0x0

    .line 104
    invoke-static {p1, p2, p2, v3, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 105
    .line 106
    .line 107
    :cond_4
    return-void
.end method

.method public final Q()Lz3/o;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 4
    .line 5
    instance-of p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    new-instance p0, Lz3/o$a;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-direct {p0, v1}, Lz3/o$a;-><init>(I)V

    .line 14
    .line 15
    .line 16
    iput v0, p0, Lz3/o$a;->b:I

    .line 17
    .line 18
    const/16 v0, 0x14

    .line 19
    .line 20
    iput v0, p0, Lz3/o$a;->c:I

    .line 21
    .line 22
    invoke-virtual {p0}, Lz3/o$a;->a()Lz3/o;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0

    .line 27
    :cond_0
    new-instance p0, Lz3/o$a;

    .line 28
    .line 29
    invoke-direct {p0, v0}, Lz3/o$a;-><init>(I)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Lz3/o$a;->a()Lz3/o;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method

.method public final R(II)V
    .locals 2

    .line 1
    iget-object p2, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 2
    .line 3
    iget-object p2, p2, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 4
    .line 5
    instance-of v0, p2, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    check-cast p2, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object p2, v1

    .line 14
    :goto_0
    if-eqz p2, :cond_1

    .line 15
    .line 16
    new-instance v0, Lcom/apple/android/music/player/Q$z;

    .line 17
    .line 18
    invoke-direct {v0, p1, p2, p0, v1}, Lcom/apple/android/music/player/Q$z;-><init>(ILcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;Lcom/apple/android/music/player/Q;Lkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    const/4 p1, 0x3

    .line 22
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->h:LUj/d;

    .line 23
    .line 24
    invoke-static {p0, v1, v1, v0, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 25
    .line 26
    .line 27
    :cond_1
    return-void
.end method

.method public final S(Lz3/w;)V
    .locals 0

    .line 1
    const-string p0, "mediaItem"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final T(Ljava/util/List;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lz3/w;",
            ">;IJ)V"
        }
    .end annotation

    .line 1
    const-string p0, "mediaItems"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final U()J
    .locals 2

    .line 1
    const-wide/16 v0, 0xa

    .line 2
    .line 3
    return-wide v0
.end method

.method public final V(ILjava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Lz3/w;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string p0, "mediaItems"

    .line 2
    .line 3
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final W(Lz3/w;J)V
    .locals 0

    .line 1
    const-string p0, "mediaItem"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final X()Lz3/y;
    .locals 1

    .line 1
    sget-object p0, Lz3/y;->L:Lz3/y;

    .line 2
    .line 3
    const-string v0, "EMPTY"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public final Y(Lz3/F$c;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Lvi/d;->i()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->c:Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final Z()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final a()Lz3/D;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final a0(II)V
    .locals 0

    .line 1
    return-void
.end method

.method public final b(Lz3/E;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final b0(III)V
    .locals 0

    .line 1
    return-void
.end method

.method public final c()Lz3/w;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/Q;->j:Lz3/w;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v1, v0, Lz3/w;->d:Lz3/y;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iget-object v1, v1, Lz3/y;->a:Ljava/lang/CharSequence;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v1, 0x0

    .line 13
    :goto_0
    invoke-virtual {v0}, Lz3/w;->hashCode()I

    .line 14
    .line 15
    .line 16
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->j:Lz3/w;

    .line 20
    .line 21
    return-object p0

    .line 22
    :cond_1
    sget-object v0, Lcom/apple/android/music/player/P;->a:Lcom/apple/android/music/player/P;

    .line 23
    .line 24
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 25
    .line 26
    iget-object v1, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 27
    .line 28
    invoke-interface {v1}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getCurrentItem()Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    iget-object p0, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    invoke-static {p0, v1}, Lcom/apple/android/music/player/P;->e(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;)Lz3/w;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method

.method public final c0(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lz3/w;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string p0, "mediaItems"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final d(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/controller/MediaPlayerController;)V
    .locals 1

    .line 1
    const-string v0, "oldPlayerController"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "newPlayerController"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1, p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->removeListener(Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {p2, p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->removeListener(Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {p2, p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->addListener(Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/apple/android/music/player/Q;->b:Landroid/os/Handler;

    .line 21
    .line 22
    invoke-interface {p2, p0, v0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->setTimedTextOutputHandler(Lcom/apple/android/music/playback/player/TimedTextOutput;Landroid/os/Handler;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    if-eq p1, p2, :cond_0

    .line 34
    .line 35
    new-instance p1, Lcom/apple/android/music/player/Q$f;

    .line 36
    .line 37
    const/4 p2, 0x0

    .line 38
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/player/Q$f;-><init>(Lcom/apple/android/music/player/Q;Lkotlin/coroutines/Continuation;)V

    .line 39
    .line 40
    .line 41
    const/4 v0, 0x3

    .line 42
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->g:LUj/d;

    .line 43
    .line 44
    invoke-static {p0, p2, p2, p1, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 45
    .line 46
    .line 47
    :cond_0
    return-void
.end method

.method public final d0()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 4
    .line 5
    instance-of v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    :goto_0
    if-eqz p0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->isMute()Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0

    .line 20
    :cond_1
    const/4 p0, 0x0

    .line 21
    return p0
.end method

.method public final e()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final e0(I)V
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    return-void
.end method

.method public final f()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 4
    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getPlaybackQueueItemCount()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final f0(LJ4/i4$g;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p1, LJ4/i4$g;->a:Landroid/view/Surface;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->setVideoOutputSurface(Landroid/view/Surface;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final g(LY9/f;)V
    .locals 0

    .line 1
    invoke-virtual {p1, p0}, LY9/f;->addListener(Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final g0()V
    .locals 0

    .line 1
    return-void
.end method

.method public final getApplicationLooper()Landroid/os/Looper;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->b:Landroid/os/Handler;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getLooper(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getAudioAttributes()Lz3/f;
    .locals 0

    .line 1
    sget-object p0, Lz3/f;->i:Lz3/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getBufferedPercentage()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final getBufferedPosition()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getContentBufferedPosition()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getContentDuration()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 4
    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getDuration()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public final getContentPosition()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 4
    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getCurrentPosition()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public final getCurrentAdGroupIndex()I
    .locals 0

    .line 1
    const/4 p0, -0x1

    .line 2
    return p0
.end method

.method public final getCurrentAdIndexInAdGroup()I
    .locals 0

    .line 1
    const/4 p0, -0x1

    .line 2
    return p0
.end method

.method public final getCurrentPeriodIndex()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final getCurrentPosition()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 4
    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getCurrentPosition()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public final getCurrentTimeline()Lz3/M;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->d:Lcom/apple/android/music/player/Z0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getDuration()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 4
    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getDuration()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public final getPlayWhenReady()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 4
    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getPlaybackState()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    const/4 v0, 0x1

    .line 10
    if-ne p0, v0, :cond_0

    .line 11
    .line 12
    return v0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0
.end method

.method public final getPlaybackParameters()Lz3/E;
    .locals 1

    .line 1
    sget-object p0, Lz3/E;->d:Lz3/E;

    .line 2
    .line 3
    const-string v0, "DEFAULT"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public final getPlaybackState()I
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getPlaybackState()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object p0, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 10
    .line 11
    invoke-interface {p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->isBuffering()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    invoke-static {v0, p0}, Lcom/apple/android/music/player/Q$a;->a(IZ)I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0
.end method

.method public final getPlaybackSuppressionReason()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final getRepeatMode()I
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 4
    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getRepeatMode()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-eqz p0, :cond_1

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    if-eq p0, v0, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x2

    .line 15
    if-eq p0, v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    return v0

    .line 19
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 20
    return p0
.end method

.method public final getShuffleModeEnabled()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 4
    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getShuffleMode()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    const/4 v0, 0x1

    .line 10
    if-ne p0, v0, :cond_0

    .line 11
    .line 12
    return v0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0
.end method

.method public final getTotalBufferedDuration()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getVolume()F
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final h(I)Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final h0()V
    .locals 0

    .line 1
    return-void
.end method

.method public final i()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final i0()Lz3/y;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/Q;->j:Lz3/w;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lz3/w;->d:Lz3/y;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, v0, Lz3/y;->a:Ljava/lang/CharSequence;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->j:Lz3/w;

    .line 17
    .line 18
    if-eqz p0, :cond_2

    .line 19
    .line 20
    iget-object p0, p0, Lz3/w;->d:Lz3/y;

    .line 21
    .line 22
    if-nez p0, :cond_1

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    return-object p0

    .line 26
    :cond_2
    :goto_1
    sget-object p0, Lz3/y;->L:Lz3/y;

    .line 27
    .line 28
    const-string v0, "EMPTY"

    .line 29
    .line 30
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    return-object p0
.end method

.method public final isLoading()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 4
    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->isBuffering()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final isPlaying()Z
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getPlaybackState()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 13
    .line 14
    invoke-interface {p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->isBuffering()Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-nez p0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v1, 0x0

    .line 22
    :goto_0
    return v1
.end method

.method public final isPlayingAd()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final j(F)V
    .locals 0

    .line 1
    return-void
.end method

.method public final j0(Ljava/util/List;)V
    .locals 0

    .line 1
    const-string p0, "mediaItems"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final k()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 4
    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->canSeek()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final k0()J
    .locals 2

    .line 1
    const-wide/16 v0, 0xa

    .line 2
    .line 3
    return-wide v0
.end method

.method public final l()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/player/Q;->j:Lz3/w;

    .line 3
    .line 4
    new-instance v1, Lcom/apple/android/music/player/Z0;

    .line 5
    .line 6
    invoke-direct {v1}, Lcom/apple/android/music/player/Z0;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v1, p0, Lcom/apple/android/music/player/Q;->d:Lcom/apple/android/music/player/Z0;

    .line 10
    .line 11
    new-instance v1, Lcom/apple/android/music/player/Q$b;

    .line 12
    .line 13
    invoke-direct {v1, p0, v0}, Lcom/apple/android/music/player/Q$b;-><init>(Lcom/apple/android/music/player/Q;Lkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    const/4 v2, 0x3

    .line 17
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->g:LUj/d;

    .line 18
    .line 19
    invoke-static {p0, v0, v0, v1, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final l0()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 4
    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->isLiveStream()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final m(Lz3/F$c;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->c:Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final m0()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/Q;->d:Lcom/apple/android/music/player/Z0;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/apple/android/music/player/Z0;->e:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-le v0, v1, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/player/Q;->d:Lcom/apple/android/music/player/Z0;

    .line 13
    .line 14
    iget-object v0, v0, Lcom/apple/android/music/player/Z0;->e:Ljava/util/List;

    .line 15
    .line 16
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lz3/w;

    .line 21
    .line 22
    iput-object v0, p0, Lcom/apple/android/music/player/Q;->j:Lz3/w;

    .line 23
    .line 24
    new-instance v2, Lcom/apple/android/music/player/Z0;

    .line 25
    .line 26
    invoke-direct {v2}, Lcom/apple/android/music/player/Z0;-><init>()V

    .line 27
    .line 28
    .line 29
    iget-object v3, p0, Lcom/apple/android/music/player/Q;->d:Lcom/apple/android/music/player/Z0;

    .line 30
    .line 31
    iget-object v3, v3, Lcom/apple/android/music/player/Z0;->e:Ljava/util/List;

    .line 32
    .line 33
    check-cast v3, Ljava/lang/Iterable;

    .line 34
    .line 35
    invoke-static {v3, v1}, Lbi/v;->V(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    iput-object v1, v2, Lcom/apple/android/music/player/Z0;->e:Ljava/util/List;

    .line 40
    .line 41
    iput-object v2, p0, Lcom/apple/android/music/player/Q;->d:Lcom/apple/android/music/player/Z0;

    .line 42
    .line 43
    invoke-virtual {p0}, Lcom/apple/android/music/player/Q;->getPlaybackState()I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    new-instance v2, Lcom/apple/android/music/player/Q$D;

    .line 48
    .line 49
    const/4 v3, 0x0

    .line 50
    invoke-direct {v2, p0, v0, v1, v3}, Lcom/apple/android/music/player/Q$D;-><init>(Lcom/apple/android/music/player/Q;Lz3/w;ILkotlin/coroutines/Continuation;)V

    .line 51
    .line 52
    .line 53
    const/4 v0, 0x3

    .line 54
    iget-object v1, p0, Lcom/apple/android/music/player/Q;->g:LUj/d;

    .line 55
    .line 56
    invoke-static {v1, v3, v3, v2, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 57
    .line 58
    .line 59
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 60
    .line 61
    iget-object p0, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 62
    .line 63
    invoke-interface {p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->skipToNextItem()V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public final n()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 4
    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->skipToPreviousItem()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final o(IZ)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 4
    .line 5
    instance-of v0, p1, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    check-cast p1, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object p1, v1

    .line 14
    :goto_0
    if-eqz p1, :cond_1

    .line 15
    .line 16
    new-instance v0, Lcom/apple/android/music/player/Q$y;

    .line 17
    .line 18
    invoke-direct {v0, p1, p2, p0, v1}, Lcom/apple/android/music/player/Q$y;-><init>(Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;ZLcom/apple/android/music/player/Q;Lkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    const/4 p1, 0x3

    .line 22
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->h:LUj/d;

    .line 23
    .line 24
    invoke-static {p0, v1, v1, v0, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 25
    .line 26
    .line 27
    :cond_1
    return-void
.end method

.method public final onAvailableTracksChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;Ljava/util/Set;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/controller/MediaPlayerController;",
            "Ljava/util/Set<",
            "Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "playerController"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "tracks"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance p1, Lcom/apple/android/music/player/Q$c;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-direct {p1, p0, p2, v0}, Lcom/apple/android/music/player/Q$c;-><init>(Lcom/apple/android/music/player/Q;Ljava/util/Set;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    const/4 p2, 0x3

    .line 18
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->g:LUj/d;

    .line 19
    .line 20
    invoke-static {p0, v0, v0, p1, p2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final onBufferingStateChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;Z)V
    .locals 2

    .line 1
    const-string v0, "playerController"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/android/music/player/Q$d;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p1, p2, p0, v1}, Lcom/apple/android/music/player/Q$d;-><init>(Lcom/apple/android/music/playback/controller/MediaPlayerController;ZLcom/apple/android/music/player/Q;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x3

    .line 13
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->g:LUj/d;

    .line 14
    .line 15
    invoke-static {p0, v1, v1, v0, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final onCurrentItemChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;Lcom/apple/android/music/playback/model/PlayerQueueItem;)V
    .locals 7

    .line 1
    const-string v0, "playerController"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/apple/android/music/player/Q$e;

    .line 7
    .line 8
    const/4 v6, 0x0

    .line 9
    move-object v4, p0

    .line 10
    move-object v5, p1

    .line 11
    move-object v2, p2

    .line 12
    move-object v3, p3

    .line 13
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/player/Q$e;-><init>(Lcom/apple/android/music/playback/model/PlayerQueueItem;Lcom/apple/android/music/playback/model/PlayerQueueItem;Lcom/apple/android/music/player/Q;Lcom/apple/android/music/playback/controller/MediaPlayerController;Lkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    iget-object p0, v4, Lcom/apple/android/music/player/Q;->g:LUj/d;

    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    const/4 p2, 0x3

    .line 20
    invoke-static {p0, p1, p1, v1, p2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final onItemEnded(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;J)V
    .locals 0

    .line 1
    const-string p0, "playerController"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "queueItem"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p2}, Lcom/apple/android/music/playback/model/PlayerQueueItem;->getPlaybackQueueId()J

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final onMetadataUpdated(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;)V
    .locals 2

    .line 1
    const-string v0, "playerController"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "currentItem"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/player/Q$g;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-direct {v0, p2, p0, p1, v1}, Lcom/apple/android/music/player/Q$g;-><init>(Lcom/apple/android/music/playback/model/PlayerQueueItem;Lcom/apple/android/music/player/Q;Lcom/apple/android/music/playback/controller/MediaPlayerController;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    const/4 p1, 0x3

    .line 18
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->g:LUj/d;

    .line 19
    .line 20
    invoke-static {p0, v1, v1, v0, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final onPerformanceDownloadCompleteEvent(Ljava/lang/Object;)V
    .locals 0

    .line 1
    const-string p0, "eventData"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 10
    .line 11
    new-instance p0, Lcom/apple/android/music/figarometrics/events/DownloadCompleteEvent;

    .line 12
    .line 13
    invoke-direct {p0, p1}, Lcom/apple/android/music/figarometrics/events/DownloadCompleteEvent;-><init>(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/metrics/f;->f()Lcom/apple/android/music/metrics/f;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1, p0}, LN8/j;->d(Lcom/apple/android/music/figarometrics/events/Event;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final onPerformancePlayBackStartEvent(Ljava/lang/Object;)V
    .locals 0

    .line 1
    const-string p0, "eventData"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 10
    .line 11
    new-instance p0, Lcom/apple/android/music/figarometrics/events/PlaybackStartEvent;

    .line 12
    .line 13
    invoke-direct {p0, p1}, Lcom/apple/android/music/figarometrics/events/PlaybackStartEvent;-><init>(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/metrics/f;->f()Lcom/apple/android/music/metrics/f;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1, p0}, LN8/j;->d(Lcom/apple/android/music/figarometrics/events/Event;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final onPerformancePlaybackErrorEvent(Ljava/lang/Object;)V
    .locals 0

    .line 1
    const-string p0, "eventData"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 10
    .line 11
    new-instance p0, Lcom/apple/android/music/figarometrics/events/PlaybackErrorEvent;

    .line 12
    .line 13
    invoke-direct {p0, p1}, Lcom/apple/android/music/figarometrics/events/PlaybackErrorEvent;-><init>(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/metrics/f;->f()Lcom/apple/android/music/metrics/f;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1, p0}, LN8/j;->d(Lcom/apple/android/music/figarometrics/events/Event;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final onPerformancePlaybackSessionEvent(Ljava/lang/Object;)V
    .locals 0

    .line 1
    const-string p0, "eventData"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 10
    .line 11
    new-instance p0, Lcom/apple/android/music/figarometrics/events/PlaybackSessionEvent;

    .line 12
    .line 13
    invoke-direct {p0, p1}, Lcom/apple/android/music/figarometrics/events/PlaybackSessionEvent;-><init>(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/metrics/f;->f()Lcom/apple/android/music/metrics/f;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1, p0}, LN8/j;->d(Lcom/apple/android/music/figarometrics/events/Event;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final onPlaybackAudioVariantChanged(Lcom/apple/android/music/playback/player/MediaPlayer;IJLcom/apple/android/music/playback/player/PlaybackFormat;Lcom/apple/android/music/playback/player/PlaybackFormat;)V
    .locals 0

    .line 1
    const-string p3, "player"

    .line 2
    .line 3
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Lcom/apple/android/music/player/Q$h;

    .line 7
    .line 8
    const/4 p3, 0x0

    .line 9
    invoke-direct {p1, p0, p2, p6, p3}, Lcom/apple/android/music/player/Q$h;-><init>(Lcom/apple/android/music/player/Q;ILcom/apple/android/music/playback/player/PlaybackFormat;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    const/4 p2, 0x3

    .line 13
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->g:LUj/d;

    .line 14
    .line 15
    invoke-static {p0, p3, p3, p1, p2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final onPlaybackError(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/MediaPlayerException;)V
    .locals 6

    .line 1
    const-string v0, "playerController"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "error"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p2}, Lcom/apple/android/music/playback/model/MediaPlayerException;->getType()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/4 v1, 0x7

    .line 19
    const/4 v2, 0x0

    .line 20
    const/4 v3, 0x3

    .line 21
    const/4 v4, 0x0

    .line 22
    if-eq v0, v1, :cond_4

    .line 23
    .line 24
    const/16 v1, 0x9

    .line 25
    .line 26
    iget-object v5, p0, Lcom/apple/android/music/player/Q;->g:LUj/d;

    .line 27
    .line 28
    if-eq v0, v1, :cond_2

    .line 29
    .line 30
    const/16 p1, 0xc

    .line 31
    .line 32
    if-eq v0, p1, :cond_0

    .line 33
    .line 34
    new-instance p1, Lcom/apple/android/music/player/Q$j;

    .line 35
    .line 36
    invoke-direct {p1, p2, p0, v4}, Lcom/apple/android/music/player/Q$j;-><init>(Lcom/apple/android/music/playback/model/MediaPlayerException;Lcom/apple/android/music/player/Q;Lkotlin/coroutines/Continuation;)V

    .line 37
    .line 38
    .line 39
    invoke-static {v5, v4, v4, p1, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_0
    invoke-virtual {p2}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    instance-of v0, p1, LY9/f$c;

    .line 48
    .line 49
    if-eqz v0, :cond_1

    .line 50
    .line 51
    check-cast p1, LY9/f$c;

    .line 52
    .line 53
    iget-object p1, p1, LY9/f$c;->a:LY9/f$c$a;

    .line 54
    .line 55
    sget-object p2, LY9/f$c$a;->RemoteEndDisconnected:LY9/f$c$a;

    .line 56
    .line 57
    if-ne p1, p2, :cond_3

    .line 58
    .line 59
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 60
    .line 61
    invoke-static {p0, v2}, Lcom/apple/android/music/player/m0;->i(Lcom/apple/android/music/player/m0;Z)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_1
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_2
    instance-of p1, p1, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 70
    .line 71
    if-eqz p1, :cond_3

    .line 72
    .line 73
    new-instance p1, Lcom/apple/android/music/player/Q$i;

    .line 74
    .line 75
    invoke-direct {p1, p0, v4}, Lcom/apple/android/music/player/Q$i;-><init>(Lcom/apple/android/music/player/Q;Lkotlin/coroutines/Continuation;)V

    .line 76
    .line 77
    .line 78
    invoke-static {v5, v4, v4, p1, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 79
    .line 80
    .line 81
    :cond_3
    return-void

    .line 82
    :cond_4
    iget-object p1, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 83
    .line 84
    invoke-static {p1, v2}, Lcom/apple/android/music/player/m0;->i(Lcom/apple/android/music/player/m0;Z)V

    .line 85
    .line 86
    .line 87
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 88
    .line 89
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 90
    .line 91
    .line 92
    new-instance p1, Lcom/apple/android/music/player/n0;

    .line 93
    .line 94
    invoke-direct {p1, p0, v2, v4}, Lcom/apple/android/music/player/n0;-><init>(Lcom/apple/android/music/player/m0;ZLkotlin/coroutines/Continuation;)V

    .line 95
    .line 96
    .line 97
    iget-object p0, p0, Lcom/apple/android/music/player/m0;->x:LUj/d;

    .line 98
    .line 99
    invoke-static {p0, v4, v4, p1, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 100
    .line 101
    .line 102
    return-void
.end method

.method public final onPlaybackModeChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/queue/PlaybackModeContainer;)V
    .locals 1

    .line 1
    const-string v0, "playerController"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;->getContinuousPlaybackMode()I

    .line 9
    .line 10
    .line 11
    :cond_0
    if-eqz p2, :cond_1

    .line 12
    .line 13
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;->getShuffleMode()I

    .line 14
    .line 15
    .line 16
    :cond_1
    if-eqz p2, :cond_2

    .line 17
    .line 18
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackModeContainer;->getRepeatMode()I

    .line 19
    .line 20
    .line 21
    :cond_2
    new-instance p1, Lcom/apple/android/music/player/Q$k;

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    invoke-direct {p1, p0, p2, v0}, Lcom/apple/android/music/player/Q$k;-><init>(Lcom/apple/android/music/player/Q;Lcom/apple/android/music/playback/queue/PlaybackModeContainer;Lkotlin/coroutines/Continuation;)V

    .line 25
    .line 26
    .line 27
    const/4 p2, 0x3

    .line 28
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->g:LUj/d;

    .line 29
    .line 30
    invoke-static {p0, v0, v0, p1, p2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final onPlaybackQueueChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;Ljava/util/List;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/controller/MediaPlayerController;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/PlayerQueueItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "playerController"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "playbackQueueItems"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    invoke-interface {p1}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getCurrentItem()Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    if-eqz v3, :cond_0

    .line 19
    .line 20
    new-instance v1, Lcom/apple/android/music/player/Q$l;

    .line 21
    .line 22
    const/4 v6, 0x0

    .line 23
    move-object v2, p0

    .line 24
    move-object v5, p1

    .line 25
    move-object v4, p2

    .line 26
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/player/Q$l;-><init>(Lcom/apple/android/music/player/Q;Lcom/apple/android/music/playback/model/PlayerQueueItem;Ljava/util/List;Lcom/apple/android/music/playback/controller/MediaPlayerController;Lkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    const/4 p0, 0x3

    .line 30
    iget-object p1, v2, Lcom/apple/android/music/player/Q;->g:LUj/d;

    .line 31
    .line 32
    const/4 p2, 0x0

    .line 33
    invoke-static {p1, p2, p2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 34
    .line 35
    .line 36
    :cond_0
    return-void
.end method

.method public final onPlaybackQueueItemsAdded(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;)V
    .locals 3

    .line 1
    const-string v0, "playerController"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "playbackQueueItemsAdded"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;->getNumOfItems()I

    .line 12
    .line 13
    .line 14
    new-instance v0, Landroid/os/Bundle;

    .line 15
    .line 16
    const/4 v1, 0x5

    .line 17
    invoke-direct {v0, v1}, Landroid/os/Bundle;-><init>(I)V

    .line 18
    .line 19
    .line 20
    const-string v1, "com.apple.android.music.playback.event.EXTRA_QUEUE_INSERTION_TYPE"

    .line 21
    .line 22
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;->getInsertionType()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    const-string v1, "com.apple.android.music.playback.event.EXTRA_QUEUE_INSERTION_CONTAINER_TYPE"

    .line 30
    .line 31
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;->getContainerType()I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 36
    .line 37
    .line 38
    const-string v1, "com.apple.android.music.playback.event.EXTRA_QUEUE_INSERTION_ITEM_TYPE"

    .line 39
    .line 40
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;->getItemType()I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 45
    .line 46
    .line 47
    const-string v1, "com.apple.android.music.playback.event.EXTRA_QUEUE_INSERTION_NOTIFICATION_MODE"

    .line 48
    .line 49
    invoke-virtual {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemsAdded;->getInsertionNotificationMode()I

    .line 50
    .line 51
    .line 52
    move-result p2

    .line 53
    invoke-virtual {v0, v1, p2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 54
    .line 55
    .line 56
    const-string p2, "com.apple.android.music.playback.event.EVENT_EXTRA_QUEUE_ENABLE_CONTINUOUS_PLAYBACK"

    .line 57
    .line 58
    invoke-interface {p1}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getContinuousPlaybackState()I

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    invoke-virtual {v0, p2, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 63
    .line 64
    .line 65
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 66
    .line 67
    iget-object p0, p0, Lcom/apple/android/music/player/m0;->b:LJ4/A1$b;

    .line 68
    .line 69
    if-eqz p0, :cond_0

    .line 70
    .line 71
    new-instance p1, LJ4/r4;

    .line 72
    .line 73
    const-string p2, "com.apple.android.music.playback.event.QUEUE_ITEMS_ADDED"

    .line 74
    .line 75
    sget-object v1, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 76
    .line 77
    invoke-direct {p1, p2, v1}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0, p1, v0}, LJ4/q2;->a(LJ4/r4;Landroid/os/Bundle;)V

    .line 81
    .line 82
    .line 83
    :cond_0
    return-void
.end method

.method public final onPlaybackRepeatModeChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;I)V
    .locals 0

    .line 1
    const-string p0, "playerController"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onPlaybackShuffleModeChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;I)V
    .locals 0

    .line 1
    const-string p0, "playerController"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onPlaybackStateChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;II)V
    .locals 2

    .line 1
    const-string p2, "playerController"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p2, 0x1

    .line 7
    const/4 v0, 0x0

    .line 8
    if-ne p3, p2, :cond_0

    .line 9
    .line 10
    sget-object p2, Lja/c;->a:Lja/c;

    .line 11
    .line 12
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    sget-object v1, Lja/c;->E:LO2/e$a;

    .line 20
    .line 21
    invoke-virtual {p2, v1, v0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    new-instance p2, Lcom/apple/android/music/player/Q$m;

    .line 25
    .line 26
    invoke-direct {p2, p0, p3, p1, v0}, Lcom/apple/android/music/player/Q$m;-><init>(Lcom/apple/android/music/player/Q;ILcom/apple/android/music/playback/controller/MediaPlayerController;Lkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    const/4 p1, 0x3

    .line 30
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->g:LUj/d;

    .line 31
    .line 32
    invoke-static {p0, v0, v0, p2, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final onPlaybackStateUpdated(Lcom/apple/android/music/playback/controller/MediaPlayerController;)V
    .locals 2

    .line 1
    const-string v0, "playerController"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getPlaybackState()I

    .line 7
    .line 8
    .line 9
    invoke-interface {p1}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getContinuousPlaybackState()I

    .line 10
    .line 11
    .line 12
    new-instance v0, Lcom/apple/android/music/player/Q$n;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-direct {v0, p1, p0, v1}, Lcom/apple/android/music/player/Q$n;-><init>(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/player/Q;Lkotlin/coroutines/Continuation;)V

    .line 16
    .line 17
    .line 18
    const/4 p1, 0x3

    .line 19
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->g:LUj/d;

    .line 20
    .line 21
    invoke-static {p0, v1, v1, v0, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final onPlayerStateRestored(Lcom/apple/android/music/playback/controller/MediaPlayerController;)V
    .locals 2

    .line 1
    const-string v0, "playerController"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Lcom/apple/android/music/player/Q$o;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/player/Q$o;-><init>(Lcom/apple/android/music/player/Q;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x3

    .line 13
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->g:LUj/d;

    .line 14
    .line 15
    invoke-static {p0, v0, v0, p1, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final onReadyToAddContinuousProvider(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;)V
    .locals 8

    .line 1
    const-string v0, "playerController"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getCurrentContainerType()I

    .line 7
    .line 8
    .line 9
    sget-object v0, Lcom/apple/android/music/player/P;->a:Lcom/apple/android/music/player/P;

    .line 10
    .line 11
    invoke-interface {p1}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getCurrentItem()Lcom/apple/android/music/playback/model/PlayerQueueItem;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    invoke-static {p1, v1}, Lcom/apple/android/music/player/P;->e(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/playback/model/PlayerQueueItem;)Lz3/w;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    iget-object v1, p0, Lcom/apple/android/music/player/Q;->j:Lz3/w;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move-object v1, v0

    .line 28
    :goto_0
    iput-object v1, p0, Lcom/apple/android/music/player/Q;->j:Lz3/w;

    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    iget-object v2, v0, Lz3/w;->d:Lz3/y;

    .line 34
    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    iget-object v2, v2, Lz3/y;->a:Ljava/lang/CharSequence;

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    move-object v2, v1

    .line 41
    :goto_1
    if-eqz v0, :cond_2

    .line 42
    .line 43
    invoke-virtual {v0}, Lz3/w;->hashCode()I

    .line 44
    .line 45
    .line 46
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/player/Q;->j:Lz3/w;

    .line 47
    .line 48
    if-eqz v0, :cond_3

    .line 49
    .line 50
    iget-object v3, v0, Lz3/w;->d:Lz3/y;

    .line 51
    .line 52
    if-eqz v3, :cond_3

    .line 53
    .line 54
    iget-object v3, v3, Lz3/y;->a:Ljava/lang/CharSequence;

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_3
    move-object v3, v1

    .line 58
    :goto_2
    if-eqz v0, :cond_4

    .line 59
    .line 60
    invoke-virtual {v0}, Lz3/w;->hashCode()I

    .line 61
    .line 62
    .line 63
    :cond_4
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, Lcom/apple/android/music/player/Q;->j:Lz3/w;

    .line 70
    .line 71
    if-eqz v0, :cond_5

    .line 72
    .line 73
    iget-object v0, v0, Lz3/w;->d:Lz3/y;

    .line 74
    .line 75
    move-object v3, v0

    .line 76
    goto :goto_3

    .line 77
    :cond_5
    move-object v3, v1

    .line 78
    :goto_3
    if-nez v3, :cond_6

    .line 79
    .line 80
    if-eqz p2, :cond_8

    .line 81
    .line 82
    invoke-interface {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;->cancel()V

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :cond_6
    instance-of v0, p1, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 87
    .line 88
    if-eqz v0, :cond_7

    .line 89
    .line 90
    move-object v0, p1

    .line 91
    check-cast v0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 92
    .line 93
    goto :goto_4

    .line 94
    :cond_7
    move-object v0, v1

    .line 95
    :goto_4
    if-eqz v0, :cond_9

    .line 96
    .line 97
    invoke-virtual {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->isAssistantQueue()Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    const/4 v2, 0x1

    .line 102
    if-ne v0, v2, :cond_9

    .line 103
    .line 104
    if-eqz p2, :cond_8

    .line 105
    .line 106
    invoke-interface {p2}, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;->cancel()V

    .line 107
    .line 108
    .line 109
    :cond_8
    return-void

    .line 110
    :cond_9
    new-instance v2, Lcom/apple/android/music/player/Q$p;

    .line 111
    .line 112
    const/4 v7, 0x0

    .line 113
    move-object v5, p0

    .line 114
    move-object v6, p1

    .line 115
    move-object v4, p2

    .line 116
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/player/Q$p;-><init>(Lz3/y;Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider$CancellationContext;Lcom/apple/android/music/player/Q;Lcom/apple/android/music/playback/controller/MediaPlayerController;Lkotlin/coroutines/Continuation;)V

    .line 117
    .line 118
    .line 119
    const/4 p0, 0x3

    .line 120
    iget-object p1, v5, Lcom/apple/android/music/player/Q;->h:LUj/d;

    .line 121
    .line 122
    invoke-static {p1, v1, v1, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 123
    .line 124
    .line 125
    return-void
.end method

.method public final onRemoteSessionFullyLoaded(Lcom/apple/android/music/playback/controller/MediaPlayerController;)V
    .locals 2

    .line 1
    const-string v0, "controller"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/android/music/player/Q$q;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p1, p0, v1}, Lcom/apple/android/music/player/Q$q;-><init>(Lcom/apple/android/music/playback/controller/MediaPlayerController;Lcom/apple/android/music/player/Q;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x3

    .line 13
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->g:LUj/d;

    .line 14
    .line 15
    invoke-static {p0, v1, v1, v0, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final onRemoteSessionJoined(Lcom/apple/android/music/playback/controller/MediaPlayerController;)V
    .locals 2

    .line 1
    const-string v0, "controller"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, LY9/f;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    check-cast p1, LY9/f;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move-object p1, v1

    .line 15
    :goto_0
    if-eqz p1, :cond_1

    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 18
    .line 19
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    new-instance v0, Lcom/apple/android/music/player/u0;

    .line 23
    .line 24
    invoke-direct {v0, p0, p1, v1}, Lcom/apple/android/music/player/u0;-><init>(Lcom/apple/android/music/player/m0;LY9/f;Lkotlin/coroutines/Continuation;)V

    .line 25
    .line 26
    .line 27
    const/4 p1, 0x3

    .line 28
    iget-object p0, p0, Lcom/apple/android/music/player/m0;->z:LUj/d;

    .line 29
    .line 30
    invoke-static {p0, v1, v1, v0, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 31
    .line 32
    .line 33
    :cond_1
    return-void
.end method

.method public final onTimedText(Ljava/util/List;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/playback/model/PlayerTimedTextItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "textItems"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LB3/c;

    .line 7
    .line 8
    check-cast p1, Ljava/lang/Iterable;

    .line 9
    .line 10
    new-instance v1, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    const/4 v3, 0x0

    .line 24
    if-eqz v2, :cond_f

    .line 25
    .line 26
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;

    .line 31
    .line 32
    new-instance v4, LB3/a$a;

    .line 33
    .line 34
    invoke-direct {v4}, LB3/a$a;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;->getText()Ljava/lang/CharSequence;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    if-eqz v5, :cond_1

    .line 42
    .line 43
    iput-object v5, v4, LB3/a$a;->a:Ljava/lang/CharSequence;

    .line 44
    .line 45
    iput-object v3, v4, LB3/a$a;->b:Landroid/graphics/Bitmap;

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;->getImage()Landroid/graphics/Bitmap;

    .line 49
    .line 50
    .line 51
    move-result-object v5

    .line 52
    if-eqz v5, :cond_e

    .line 53
    .line 54
    iput-object v5, v4, LB3/a$a;->b:Landroid/graphics/Bitmap;

    .line 55
    .line 56
    iput-object v3, v4, LB3/a$a;->a:Ljava/lang/CharSequence;

    .line 57
    .line 58
    :goto_1
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;->hasBackgroundColor()Z

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    const/4 v5, 0x1

    .line 63
    if-eqz v3, :cond_2

    .line 64
    .line 65
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;->getBackgroundColor()I

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    iput v3, v4, LB3/a$a;->o:I

    .line 70
    .line 71
    iput-boolean v5, v4, LB3/a$a;->n:Z

    .line 72
    .line 73
    :cond_2
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;->getTextAlignment()Landroid/text/Layout$Alignment;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    if-nez v3, :cond_3

    .line 78
    .line 79
    sget-object v3, Landroid/text/Layout$Alignment;->ALIGN_CENTER:Landroid/text/Layout$Alignment;

    .line 80
    .line 81
    :cond_3
    iput-object v3, v4, LB3/a$a;->c:Landroid/text/Layout$Alignment;

    .line 82
    .line 83
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;->getImageHeight()F

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    iput v3, v4, LB3/a$a;->m:F

    .line 88
    .line 89
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;->getSize()F

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    iput v3, v4, LB3/a$a;->l:F

    .line 94
    .line 95
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;->getPosition()F

    .line 96
    .line 97
    .line 98
    move-result v3

    .line 99
    iput v3, v4, LB3/a$a;->h:F

    .line 100
    .line 101
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;->getAnchorType()I

    .line 102
    .line 103
    .line 104
    move-result v3

    .line 105
    const-string v6, "Unrecognized PlayerTimedTextItem.AnchorType: "

    .line 106
    .line 107
    const/4 v7, 0x0

    .line 108
    const/4 v8, 0x2

    .line 109
    const/high16 v9, -0x80000000

    .line 110
    .line 111
    if-eq v3, v9, :cond_7

    .line 112
    .line 113
    if-eqz v3, :cond_6

    .line 114
    .line 115
    if-eq v3, v5, :cond_5

    .line 116
    .line 117
    if-ne v3, v8, :cond_4

    .line 118
    .line 119
    move v3, v8

    .line 120
    goto :goto_2

    .line 121
    :cond_4
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 122
    .line 123
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;->getAnchorType()I

    .line 124
    .line 125
    .line 126
    move-result p1

    .line 127
    invoke-static {p1, v6}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    throw p0

    .line 135
    :cond_5
    move v3, v5

    .line 136
    goto :goto_2

    .line 137
    :cond_6
    move v3, v7

    .line 138
    goto :goto_2

    .line 139
    :cond_7
    move v3, v9

    .line 140
    :goto_2
    iput v3, v4, LB3/a$a;->g:I

    .line 141
    .line 142
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;->getLinePosition()F

    .line 143
    .line 144
    .line 145
    move-result v3

    .line 146
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;->getLineType()I

    .line 147
    .line 148
    .line 149
    move-result v10

    .line 150
    if-eq v10, v9, :cond_a

    .line 151
    .line 152
    if-eqz v10, :cond_9

    .line 153
    .line 154
    if-ne v10, v5, :cond_8

    .line 155
    .line 156
    move v10, v5

    .line 157
    goto :goto_3

    .line 158
    :cond_8
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 159
    .line 160
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;->getLineType()I

    .line 161
    .line 162
    .line 163
    move-result p1

    .line 164
    const-string v0, "Unrecognized PlayerTimedTextItem.LineType: "

    .line 165
    .line 166
    invoke-static {p1, v0}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    throw p0

    .line 174
    :cond_9
    move v10, v7

    .line 175
    goto :goto_3

    .line 176
    :cond_a
    move v10, v9

    .line 177
    :goto_3
    iput v3, v4, LB3/a$a;->e:F

    .line 178
    .line 179
    iput v10, v4, LB3/a$a;->f:I

    .line 180
    .line 181
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;->getLineAnchorType()I

    .line 182
    .line 183
    .line 184
    move-result v3

    .line 185
    if-eq v3, v9, :cond_d

    .line 186
    .line 187
    if-eqz v3, :cond_c

    .line 188
    .line 189
    if-eq v3, v5, :cond_d

    .line 190
    .line 191
    if-ne v3, v8, :cond_b

    .line 192
    .line 193
    move v5, v8

    .line 194
    goto :goto_4

    .line 195
    :cond_b
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 196
    .line 197
    invoke-interface {v2}, Lcom/apple/android/music/playback/model/PlayerTimedTextItem;->getLineAnchorType()I

    .line 198
    .line 199
    .line 200
    move-result p1

    .line 201
    invoke-static {p1, v6}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object p1

    .line 205
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    throw p0

    .line 209
    :cond_c
    move v5, v7

    .line 210
    :cond_d
    :goto_4
    iput v5, v4, LB3/a$a;->i:I

    .line 211
    .line 212
    invoke-virtual {v4}, LB3/a$a;->a()LB3/a;

    .line 213
    .line 214
    .line 215
    move-result-object v3

    .line 216
    :cond_e
    if-eqz v3, :cond_0

    .line 217
    .line 218
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    goto/16 :goto_0

    .line 222
    .line 223
    :cond_f
    const-wide/16 v4, 0x0

    .line 224
    .line 225
    invoke-direct {v0, v4, v5, v1}, LB3/c;-><init>(JLjava/util/List;)V

    .line 226
    .line 227
    .line 228
    iput-object v0, p0, Lcom/apple/android/music/player/Q;->f:LB3/c;

    .line 229
    .line 230
    new-instance p1, Lcom/apple/android/music/player/Q$r;

    .line 231
    .line 232
    invoke-direct {p1, p0, v0, v3}, Lcom/apple/android/music/player/Q$r;-><init>(Lcom/apple/android/music/player/Q;LB3/c;Lkotlin/coroutines/Continuation;)V

    .line 233
    .line 234
    .line 235
    const/4 v0, 0x3

    .line 236
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->g:LUj/d;

    .line 237
    .line 238
    invoke-static {p0, v3, v3, p1, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 239
    .line 240
    .line 241
    return-void
.end method

.method public final onVideoSizeChanged(Lcom/apple/android/music/playback/controller/MediaPlayerController;IIF)V
    .locals 7

    .line 1
    const-string v0, "playerController"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/apple/android/music/player/Q$s;

    .line 7
    .line 8
    const/4 v6, 0x0

    .line 9
    move-object v3, p0

    .line 10
    move v4, p2

    .line 11
    move v5, p3

    .line 12
    move v2, p4

    .line 13
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/player/Q$s;-><init>(FLcom/apple/android/music/player/Q;IILkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    iget-object p0, v3, Lcom/apple/android/music/player/Q;->g:LUj/d;

    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    const/4 p2, 0x3

    .line 20
    invoke-static {p0, p1, p1, v1, p2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final p()V
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    return-void
.end method

.method public final pause()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->pause()V

    .line 6
    .line 7
    .line 8
    new-instance v0, Lcom/apple/android/music/player/Q$t;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/player/Q$t;-><init>(Lcom/apple/android/music/player/Q;Lkotlin/coroutines/Continuation;)V

    .line 12
    .line 13
    .line 14
    const/4 v2, 0x3

    .line 15
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->g:LUj/d;

    .line 16
    .line 17
    invoke-static {p0, v1, v1, v0, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final play()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->play()V

    .line 6
    .line 7
    .line 8
    new-instance v0, Lcom/apple/android/music/player/Q$u;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/player/Q$u;-><init>(Lcom/apple/android/music/player/Q;Lkotlin/coroutines/Continuation;)V

    .line 12
    .line 13
    .line 14
    const/4 v2, 0x3

    .line 15
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->g:LUj/d;

    .line 16
    .line 17
    invoke-static {p0, v1, v1, v0, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final prepare()V
    .locals 0

    .line 1
    return-void
.end method

.method public final q(I)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 4
    .line 5
    instance-of v1, v0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->getVolume()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x1

    .line 20
    add-int/2addr v0, v1

    .line 21
    new-instance v2, Lui/f;

    .line 22
    .line 23
    const/4 v3, 0x0

    .line 24
    const/16 v4, 0x14

    .line 25
    .line 26
    invoke-direct {v2, v3, v4, v1}, Lui/d;-><init>(III)V

    .line 27
    .line 28
    .line 29
    invoke-static {v0, v2}, Lui/j;->i(ILui/f;)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/player/Q;->R(II)V

    .line 34
    .line 35
    .line 36
    :cond_1
    return-void
.end method

.method public final r(Lz3/w;)V
    .locals 0

    .line 1
    const-string p0, "mediaItem"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final s(IILjava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Ljava/util/List<",
            "Lz3/w;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string p0, "mediaItems"

    .line 2
    .line 3
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final seekTo(IJ)V
    .locals 0

    .line 1
    return-void
.end method

.method public final seekTo(J)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    iget-object v0, v0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 3
    invoke-interface {v0, p1, p2}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->seekToPosition(J)V

    .line 4
    new-instance p1, Lcom/apple/android/music/player/Q$w;

    const/4 p2, 0x0

    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/player/Q$w;-><init>(Lcom/apple/android/music/player/Q;Lkotlin/coroutines/Continuation;)V

    const/4 v0, 0x3

    iget-object p0, p0, Lcom/apple/android/music/player/Q;->g:LUj/d;

    invoke-static {p0, p2, p2, p1, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    return-void
.end method

.method public final seekToDefaultPosition()V
    .locals 0

    .line 1
    return-void
.end method

.method public final seekToDefaultPosition(I)V
    .locals 3

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    if-nez p1, :cond_0

    .line 3
    iget-object p0, v0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    const-wide/16 v1, 0x0

    .line 4
    invoke-interface {p0, v1, v2}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->seekToPosition(J)V

    goto :goto_1

    .line 5
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->d:Lcom/apple/android/music/player/Z0;

    .line 6
    iget-object p0, p0, Lcom/apple/android/music/player/Z0;->e:Ljava/util/List;

    .line 7
    invoke-static {p1, p0}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lz3/w;

    const-wide/16 v1, -0x1

    if-eqz p0, :cond_1

    .line 8
    iget-object p0, p0, Lz3/w;->d:Lz3/y;

    if-eqz p0, :cond_1

    iget-object p0, p0, Lz3/y;->J:Landroid/os/Bundle;

    if-eqz p0, :cond_1

    const-string p1, "com.apple.android.music.playback.metadata.ITEM_QUEUE_ID"

    invoke-virtual {p0, p1, v1, v2}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    move-result-wide p0

    goto :goto_0

    :cond_1
    move-wide p0, v1

    :goto_0
    cmp-long v1, p0, v1

    if-nez v1, :cond_2

    return-void

    .line 9
    :cond_2
    iget-object v1, v0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 10
    invoke-interface {v1, p0, p1}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->skipToQueueItemWithId(J)V

    .line 11
    :goto_1
    iget-object p0, v0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 12
    invoke-interface {p0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->play()V

    return-void
.end method

.method public final setPlayWhenReady(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 6
    .line 7
    invoke-interface {v0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->play()V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object v0, v0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 12
    .line 13
    invoke-interface {v0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->pause()V

    .line 14
    .line 15
    .line 16
    :goto_0
    new-instance v0, Lcom/apple/android/music/player/Q$A;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-direct {v0, p0, p1, v1}, Lcom/apple/android/music/player/Q$A;-><init>(Lcom/apple/android/music/player/Q;ZLkotlin/coroutines/Continuation;)V

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x3

    .line 23
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->g:LUj/d;

    .line 24
    .line 25
    invoke-static {p0, v1, v1, v0, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final setRepeatMode(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    if-eq p1, v1, :cond_1

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    if-eq p1, v1, :cond_1

    .line 12
    .line 13
    :cond_0
    const/4 v1, 0x0

    .line 14
    :cond_1
    invoke-interface {v0, v1}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->setRepeatMode(I)V

    .line 15
    .line 16
    .line 17
    new-instance v0, Lcom/apple/android/music/player/Q$B;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-direct {v0, p0, p1, v1}, Lcom/apple/android/music/player/Q$B;-><init>(Lcom/apple/android/music/player/Q;ILkotlin/coroutines/Continuation;)V

    .line 21
    .line 22
    .line 23
    const/4 p1, 0x3

    .line 24
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->g:LUj/d;

    .line 25
    .line 26
    invoke-static {p0, v1, v1, v0, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final setShuffleModeEnabled(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-interface {v0, v1}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->setShuffleMode(I)V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, v0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-interface {v0, v1}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->setShuffleMode(I)V

    .line 16
    .line 17
    .line 18
    :goto_0
    new-instance v0, Lcom/apple/android/music/player/Q$C;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-direct {v0, p0, p1, v1}, Lcom/apple/android/music/player/Q$C;-><init>(Lcom/apple/android/music/player/Q;ZLkotlin/coroutines/Continuation;)V

    .line 22
    .line 23
    .line 24
    const/4 p1, 0x3

    .line 25
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->g:LUj/d;

    .line 26
    .line 27
    invoke-static {p0, v1, v1, v0, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final setVideoSurface(Landroid/view/Surface;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 4
    .line 5
    invoke-interface {p0, p1}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->setVideoOutputSurface(Landroid/view/Surface;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setVolume(F)V
    .locals 0

    .line 1
    return-void
.end method

.method public final stop()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->stop()V

    .line 6
    .line 7
    .line 8
    new-instance v0, Lcom/apple/android/music/player/Q$F;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/player/Q$F;-><init>(Lcom/apple/android/music/player/Q;Lkotlin/coroutines/Continuation;)V

    .line 12
    .line 13
    .line 14
    const/4 v2, 0x3

    .line 15
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->g:LUj/d;

    .line 16
    .line 17
    invoke-static {p0, v1, v1, v0, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final t(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final u(Lz3/f;Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public final v(II)V
    .locals 0

    .line 1
    return-void
.end method

.method public final w()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 4
    .line 5
    invoke-interface {v1}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->getCurrentPosition()J

    .line 6
    .line 7
    .line 8
    move-result-wide v1

    .line 9
    const-wide/16 v3, 0xfa0

    .line 10
    .line 11
    cmp-long v1, v1, v3

    .line 12
    .line 13
    if-gez v1, :cond_1

    .line 14
    .line 15
    iget-object v1, v0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 16
    .line 17
    invoke-interface {v1}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->canSkipToPreviousItem()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object v0, v0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 25
    .line 26
    invoke-interface {v0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->skipToPreviousItem()V

    .line 27
    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    :goto_0
    iget-object v0, v0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 31
    .line 32
    const-wide/16 v1, 0x0

    .line 33
    .line 34
    invoke-interface {v0, v1, v2}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->seekToPosition(J)V

    .line 35
    .line 36
    .line 37
    :goto_1
    new-instance v0, Lcom/apple/android/music/player/Q$x;

    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/player/Q$x;-><init>(Lcom/apple/android/music/player/Q;Lkotlin/coroutines/Continuation;)V

    .line 41
    .line 42
    .line 43
    const/4 v2, 0x3

    .line 44
    iget-object p0, p0, Lcom/apple/android/music/player/Q;->g:LUj/d;

    .line 45
    .line 46
    invoke-static {p0, v1, v1, v0, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public final x()V
    .locals 0

    .line 1
    return-void
.end method

.method public final y()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/player/Q;->m0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final z(I)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/Q;->a:Lcom/apple/android/music/player/m0;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/apple/android/music/player/m0;->h:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 4
    .line 5
    instance-of v1, v0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastMediaPlayerController;->getVolume()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x1

    .line 20
    sub-int/2addr v0, v1

    .line 21
    new-instance v2, Lui/f;

    .line 22
    .line 23
    const/4 v3, 0x0

    .line 24
    const/16 v4, 0x14

    .line 25
    .line 26
    invoke-direct {v2, v3, v4, v1}, Lui/d;-><init>(III)V

    .line 27
    .line 28
    .line 29
    invoke-static {v0, v2}, Lui/j;->i(ILui/f;)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/player/Q;->R(II)V

    .line 34
    .line 35
    .line 36
    :cond_1
    return-void
.end method
