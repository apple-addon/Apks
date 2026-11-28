.class public final synthetic LJ4/P1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LJ4/P1;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ4/P1;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LJ4/P1;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, LJ4/P1;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LJ4/P1;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LJ4/P1;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 11
    .line 12
    check-cast v1, Lvg/u;

    .line 13
    .line 14
    check-cast v0, Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {v1, v0, p0}, Lvg/u;->c(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :pswitch_0
    check-cast v1, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 21
    .line 22
    check-cast v0, Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;

    .line 23
    .line 24
    invoke-static {v1, v0}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->h(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;Lcom/apple/android/music/playback/queue/MediaQueueItemsFactory$MediaQueueItems;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :pswitch_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    .line 30
    check-cast v1, LYj/f;

    .line 31
    .line 32
    check-cast v0, LYj/b;

    .line 33
    .line 34
    invoke-interface {v1, v0, p0}, LYj/f;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :pswitch_2
    check-cast v1, LX3/e$a;

    .line 39
    .line 40
    iget-object p0, v1, LX3/e$a;->b:LX3/e;

    .line 41
    .line 42
    iget-object p0, p0, LX3/e;->h:LX3/J$a;

    .line 43
    .line 44
    check-cast v0, Lz3/W;

    .line 45
    .line 46
    invoke-interface {p0, v0}, LX3/J$a;->onVideoSizeChanged(Lz3/W;)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :pswitch_3
    check-cast v1, LK3/q;

    .line 51
    .line 52
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    sget p0, LC3/d0;->a:I

    .line 56
    .line 57
    iget-object p0, v1, LK3/q;->b:Landroidx/media3/exoplayer/c$b;

    .line 58
    .line 59
    check-cast v0, LI3/b;

    .line 60
    .line 61
    iget-object p0, p0, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 62
    .line 63
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->F:Landroidx/media3/exoplayer/c$a;

    .line 64
    .line 65
    invoke-static {p0, v0}, Landroidx/media3/exoplayer/c$a;->a(Landroidx/media3/exoplayer/c$a;LI3/b;)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :pswitch_4
    check-cast v1, LZf/v;

    .line 70
    .line 71
    check-cast v0, LK4/g$g;

    .line 72
    .line 73
    const/4 p0, 0x0

    .line 74
    :try_start_0
    invoke-virtual {v1}, LZf/b;->get()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    check-cast v1, Ljava/util/List;

    .line 79
    .line 80
    if-nez v1, :cond_0

    .line 81
    .line 82
    move-object v1, p0

    .line 83
    goto :goto_0

    .line 84
    :cond_0
    invoke-static {v1}, LJ4/k4;->g(Ljava/util/List;)Ljava/util/ArrayList;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    :goto_0
    invoke-virtual {v0, v1}, LK4/g$g;->f(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 89
    .line 90
    .line 91
    goto :goto_1

    .line 92
    :catch_0
    move-exception v1

    .line 93
    const-string v2, "Library operation failed"

    .line 94
    .line 95
    invoke-static {v2, v1}, LC3/x;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0, p0}, LK4/g$g;->f(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    :goto_1
    return-void

    .line 102
    nop

    .line 103
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
