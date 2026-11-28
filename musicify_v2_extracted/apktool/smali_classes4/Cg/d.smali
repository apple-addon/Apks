.class public final synthetic LCg/d;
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
    iput p2, p0, LCg/d;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LCg/d;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LCg/d;->c:Ljava/lang/Object;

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
    .locals 4

    .line 1
    iget-object v0, p0, LCg/d;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LCg/d;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LCg/d;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v1, Lvg/z;

    .line 11
    .line 12
    check-cast v0, LDg/h;

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Lvg/z;->a(LDg/h;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    check-cast v1, Lcom/google/firebase/messaging/FirebaseMessaging;

    .line 19
    .line 20
    check-cast v0, LVe/l;

    .line 21
    .line 22
    invoke-static {v1, v0}, Lcom/google/firebase/messaging/FirebaseMessaging;->n(Lcom/google/firebase/messaging/FirebaseMessaging;LVe/l;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :pswitch_1
    check-cast v1, Landroidx/media3/exoplayer/drm/j$a;

    .line 27
    .line 28
    iget p0, v1, Landroidx/media3/exoplayer/drm/j$a;->a:I

    .line 29
    .line 30
    iget-object v1, v1, Landroidx/media3/exoplayer/drm/j$a;->b:LR3/v$b;

    .line 31
    .line 32
    check-cast v0, Landroidx/media3/exoplayer/drm/j;

    .line 33
    .line 34
    invoke-interface {v0, p0, v1}, Landroidx/media3/exoplayer/drm/j;->onDrmKeysRestored(ILR3/v$b;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :pswitch_2
    check-cast v1, LX3/I;

    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    sget p0, LC3/d0;->a:I

    .line 44
    .line 45
    check-cast v0, LI3/b;

    .line 46
    .line 47
    iget-object p0, v1, LX3/I;->b:Landroidx/media3/exoplayer/c$b;

    .line 48
    .line 49
    iget-object p0, p0, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 50
    .line 51
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->G:Landroidx/media3/exoplayer/c$a;

    .line 52
    .line 53
    invoke-static {p0, v0}, Landroidx/media3/exoplayer/c$a;->a(Landroidx/media3/exoplayer/c$a;LI3/b;)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :pswitch_3
    check-cast v0, Landroid/media/metrics/PlaybackStateEvent;

    .line 58
    .line 59
    check-cast v1, LJ3/O0;

    .line 60
    .line 61
    iget-object p0, v1, LJ3/O0;->d:Landroid/media/metrics/PlaybackSession;

    .line 62
    .line 63
    invoke-static {p0, v0}, LJ3/x0;->b(Landroid/media/metrics/PlaybackSession;Landroid/media/metrics/PlaybackStateEvent;)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :pswitch_4
    check-cast v1, LCg/e;

    .line 68
    .line 69
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    :try_start_0
    iget-object p0, v1, LCg/e;->h:LEd/h;

    .line 73
    .line 74
    sget-object v1, LEd/e;->HIGHEST:LEd/e;

    .line 75
    .line 76
    instance-of v2, p0, LHd/x;

    .line 77
    .line 78
    if-eqz v2, :cond_0

    .line 79
    .line 80
    check-cast p0, LHd/x;

    .line 81
    .line 82
    iget-object p0, p0, LHd/x;->a:LHd/l;

    .line 83
    .line 84
    invoke-virtual {p0, v1}, LHd/u;->e(LEd/e;)LHd/l;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    invoke-static {}, LHd/y;->a()LHd/y;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    iget-object v1, v1, LHd/y;->d:LNd/l;

    .line 93
    .line 94
    const/4 v2, 0x1

    .line 95
    invoke-virtual {v1, p0, v2}, LNd/l;->a(LHd/l;I)V

    .line 96
    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_0
    const-string v1, "ForcedSender"

    .line 100
    .line 101
    const-string v2, "Expected instance of `TransportImpl`, got `%s`."

    .line 102
    .line 103
    const-string v3, "TRuntime."

    .line 104
    .line 105
    invoke-virtual {v3, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    const/4 v3, 0x5

    .line 110
    invoke-static {v1, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    if-eqz v1, :cond_1

    .line 115
    .line 116
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    invoke-static {v2, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 121
    .line 122
    .line 123
    :catch_0
    :cond_1
    :goto_0
    check-cast v0, Ljava/util/concurrent/CountDownLatch;

    .line 124
    .line 125
    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 126
    .line 127
    .line 128
    return-void

    .line 129
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
