.class public final synthetic LC3/f0;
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
    iput p2, p0, LC3/f0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LC3/f0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LC3/f0;->c:Ljava/lang/Object;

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
    iget-object v0, p0, LC3/f0;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LC3/f0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LC3/f0;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v1, Lcom/apple/android/music/mli/MLIViewModel;

    .line 11
    .line 12
    invoke-virtual {v1}, Lcom/apple/android/music/mli/MLIViewModel;->getCallLog()I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    add-int/lit8 p0, p0, 0x1

    .line 17
    .line 18
    invoke-virtual {v1, p0}, Lcom/apple/android/music/mli/MLIViewModel;->setCallLog(I)V

    .line 19
    .line 20
    .line 21
    invoke-static {}, Lcom/apple/android/music/mli/MLIViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Lcom/apple/android/music/mli/MLIViewModel;->getCallLog()I

    .line 25
    .line 26
    .line 27
    invoke-static {}, Lcom/apple/android/music/mli/MLIViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    check-cast v0, Lcom/apple/android/music/mli/MLIViewModel$a;

    .line 31
    .line 32
    invoke-static {v1, v0}, Lcom/apple/android/music/mli/MLIViewModel;->access$startMli(Lcom/apple/android/music/mli/MLIViewModel;Lcom/apple/android/music/mli/MLIViewModel$a;)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :pswitch_0
    check-cast v1, LK3/q;

    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    sget p0, LC3/d0;->a:I

    .line 42
    .line 43
    iget-object p0, v1, LK3/q;->b:Landroidx/media3/exoplayer/c$b;

    .line 44
    .line 45
    iget-object p0, p0, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 46
    .line 47
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->s:LJ3/a;

    .line 48
    .line 49
    check-cast v0, Ljava/lang/String;

    .line 50
    .line 51
    invoke-interface {p0, v0}, LJ3/a;->f(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :pswitch_1
    check-cast v1, LC3/i0;

    .line 56
    .line 57
    iget-object p0, v1, LC3/i0;->a:LC3/i0$a;

    .line 58
    .line 59
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    check-cast v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 63
    .line 64
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    if-eqz v1, :cond_0

    .line 69
    .line 70
    new-instance v1, Ljava/lang/Thread;

    .line 71
    .line 72
    new-instance v2, LC3/h0;

    .line 73
    .line 74
    const/4 v3, 0x0

    .line 75
    invoke-direct {v2, p0, v3, v0}, LC3/h0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    const-string p0, "ExoPlayer:WakeLockManager"

    .line 79
    .line 80
    invoke-direct {v1, v2, p0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    .line 84
    .line 85
    .line 86
    :cond_0
    return-void

    .line 87
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
