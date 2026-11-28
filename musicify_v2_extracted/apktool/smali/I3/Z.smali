.class public final synthetic LI3/Z;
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
    iput p2, p0, LI3/Z;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LI3/Z;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LI3/Z;->c:Ljava/lang/Object;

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
    iget v0, p0, LI3/Z;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LI3/Z;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/google/android/exoplayer2/offline/DownloadHelper;

    .line 9
    .line 10
    iget-object p0, p0, LI3/Z;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, Ljava/io/IOException;

    .line 13
    .line 14
    invoke-static {v0, p0}, Lcom/google/android/exoplayer2/offline/DownloadHelper;->a(Lcom/google/android/exoplayer2/offline/DownloadHelper;Ljava/io/IOException;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    iget-object v0, p0, LI3/Z;->b:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, LO5/d;

    .line 21
    .line 22
    iget-object v0, v0, LO5/d;->b:LN5/X;

    .line 23
    .line 24
    const/4 v1, 0x3

    .line 25
    iget-object p0, p0, LI3/Z;->c:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p0, LN5/v;

    .line 28
    .line 29
    invoke-virtual {v0, p0, v1}, LN5/X;->b(LN5/v;I)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :pswitch_1
    iget-object v0, p0, LI3/Z;->b:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v0, LJ4/i4;

    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    iget-object p0, p0, LI3/Z;->c:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p0, LJ4/q;

    .line 43
    .line 44
    invoke-interface {p0}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    iget-object v0, v0, LJ4/i4;->h:LJ4/k;

    .line 49
    .line 50
    invoke-virtual {v0, p0}, LJ4/k;->g(Ljava/lang/Object;)LJ4/q2$e;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    if-eqz p0, :cond_0

    .line 55
    .line 56
    invoke-virtual {v0, p0}, LJ4/k;->o(LJ4/q2$e;)V

    .line 57
    .line 58
    .line 59
    :cond_0
    return-void

    .line 60
    :pswitch_2
    iget-object v0, p0, LI3/Z;->c:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v0, Landroidx/media3/exoplayer/i;

    .line 63
    .line 64
    iget-object p0, p0, LI3/Z;->b:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast p0, Landroidx/media3/exoplayer/d;

    .line 67
    .line 68
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 69
    .line 70
    .line 71
    :try_start_0
    monitor-enter v0

    .line 72
    monitor-exit v0
    :try_end_0
    .catch LI3/k; {:try_start_0 .. :try_end_0} :catch_0

    .line 73
    const/4 p0, 0x1

    .line 74
    :try_start_1
    iget-object v1, v0, Landroidx/media3/exoplayer/i;->a:Landroidx/media3/exoplayer/i$b;

    .line 75
    .line 76
    iget v2, v0, Landroidx/media3/exoplayer/i;->c:I

    .line 77
    .line 78
    iget-object v3, v0, Landroidx/media3/exoplayer/i;->d:Ljava/lang/Object;

    .line 79
    .line 80
    invoke-interface {v1, v2, v3}, Landroidx/media3/exoplayer/i$b;->handleMessage(ILjava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 81
    .line 82
    .line 83
    :try_start_2
    invoke-virtual {v0, p0}, Landroidx/media3/exoplayer/i;->a(Z)V

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :catchall_0
    move-exception v1

    .line 88
    invoke-virtual {v0, p0}, Landroidx/media3/exoplayer/i;->a(Z)V

    .line 89
    .line 90
    .line 91
    throw v1
    :try_end_2
    .catch LI3/k; {:try_start_2 .. :try_end_2} :catch_0

    .line 92
    :catch_0
    move-exception p0

    .line 93
    const-string v0, "Unexpected error delivering message on external thread."

    .line 94
    .line 95
    invoke-static {v0, p0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 96
    .line 97
    .line 98
    new-instance v0, Ljava/lang/RuntimeException;

    .line 99
    .line 100
    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 101
    .line 102
    .line 103
    throw v0

    .line 104
    nop

    .line 105
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
