.class public final Lcom/apple/android/music/player/X;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/player/X$a;
    }
.end annotation


# static fields
.field public static c:Lcom/apple/android/music/player/X;


# instance fields
.field public a:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/apple/android/music/player/X$a;",
            ">;"
        }
    .end annotation
.end field

.field public b:Lcom/apple/android/music/playback/controller/MediaPlayerController;


# direct methods
.method public static declared-synchronized a()Lcom/apple/android/music/player/X;
    .locals 3

    .line 1
    const-class v0, Lcom/apple/android/music/player/X;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/apple/android/music/player/X;->c:Lcom/apple/android/music/player/X;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    new-instance v1, Lcom/apple/android/music/player/X;

    .line 9
    .line 10
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    new-instance v2, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v2, v1, Lcom/apple/android/music/player/X;->a:Ljava/util/ArrayList;

    .line 19
    .line 20
    sput-object v1, Lcom/apple/android/music/player/X;->c:Lcom/apple/android/music/player/X;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception v1

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    :goto_0
    sget-object v1, Lcom/apple/android/music/player/X;->c:Lcom/apple/android/music/player/X;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    .line 27
    monitor-exit v0

    .line 28
    return-object v1

    .line 29
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 30
    throw v1
.end method


# virtual methods
.method public final b()LZ9/a;
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/X;->b:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 2
    .line 3
    instance-of v0, p0, LY9/f;

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    check-cast p0, LY9/f;

    .line 8
    .line 9
    iget-object v0, p0, LY9/f;->h:LZ9/a;

    .line 10
    .line 11
    instance-of v1, v0, Laa/b;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget-object v1, p0, LY9/f;->f:Lpa/e;

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    const-string v2, "null cannot be cast to non-null type com.apple.android.music.player.mediaremote.externalimpl.RemotePartyNoOpImpl"

    .line 20
    .line 21
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    check-cast v0, Laa/b;

    .line 25
    .line 26
    iget-object v0, v0, Laa/b;->a:Ljava/util/ArrayList;

    .line 27
    .line 28
    new-instance v2, Laa/a;

    .line 29
    .line 30
    invoke-direct {v2, p0, v1, v0}, Laa/a;-><init>(LY9/f;Lpa/e;Ljava/util/ArrayList;)V

    .line 31
    .line 32
    .line 33
    iput-object v2, p0, LY9/f;->h:LZ9/a;

    .line 34
    .line 35
    :cond_0
    iget-object p0, p0, LY9/f;->h:LZ9/a;

    .line 36
    .line 37
    return-object p0

    .line 38
    :cond_1
    new-instance p0, Laa/b;

    .line 39
    .line 40
    invoke-direct {p0}, Laa/b;-><init>()V

    .line 41
    .line 42
    .line 43
    return-object p0
.end method

.method public final c(Lcom/apple/android/music/playback/controller/MediaPlayerController;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/X;->b:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 2
    .line 3
    new-instance v0, Ljava/util/ArrayList;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/player/X;->a:Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lcom/apple/android/music/player/X$a;

    .line 25
    .line 26
    invoke-interface {v0, v0, p1}, Lcom/apple/android/music/player/X$a;->a(Lcom/apple/android/music/player/X$a;Lcom/apple/android/music/playback/controller/MediaPlayerController;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    return-void
.end method
