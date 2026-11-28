.class public final LRb/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LY7/f;


# static fields
.field public static final synthetic x:I


# instance fields
.field public final a:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

.field public final b:Ljava/lang/String;

.field public final c:LY7/a;

.field public final d:Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

.field public final e:Ljava/lang/String;

.field public f:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public g:Z

.field public h:Z

.field public final j:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final k:Ljava/util/ArrayList;

.field public final l:LRb/p;


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;Ljava/lang/String;LY7/a;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;Ljava/lang/String;Loi/a;)V
    .locals 1

    .line 1
    const-string v0, "mediaPlayer"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "registry"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LRb/q;->a:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 4
    iput-object p2, p0, LRb/q;->b:Ljava/lang/String;

    .line 5
    iput-object p3, p0, LRb/q;->c:LY7/a;

    .line 6
    iput-object p4, p0, LRb/q;->d:Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

    .line 7
    iput-object p5, p0, LRb/q;->e:Ljava/lang/String;

    .line 8
    iput-object p6, p0, LRb/q;->f:Loi/a;

    .line 9
    new-instance p2, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 p4, 0x0

    invoke-direct {p2, p4}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p2, p0, LRb/q;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 10
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    iput-object p2, p0, LRb/q;->k:Ljava/util/ArrayList;

    .line 11
    invoke-interface {p3, p0}, LY7/a;->b(LY7/f;)V

    .line 12
    invoke-virtual {p1, p4}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->enableAudioTrack(Z)V

    const/4 p2, 0x1

    .line 13
    invoke-virtual {p1, p2}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->enableVideoTrack(Z)V

    const/4 p2, 0x2

    .line 14
    invoke-virtual {p1, p2}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->setRepeatMode(I)V

    .line 15
    new-instance p2, LRb/p;

    invoke-direct {p2, p0}, LRb/p;-><init>(LRb/q;)V

    iput-object p2, p0, LRb/q;->l:LRb/p;

    .line 16
    invoke-virtual {p1, p2}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->addListener(Lz3/F$c;)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, LRb/q;->a:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->isPlaying()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->pause()V

    .line 10
    .line 11
    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    iput-boolean v0, p0, LRb/q;->h:Z

    .line 14
    .line 15
    return-void
.end method

.method public final b()V
    .locals 2

    .line 1
    iget-boolean v0, p0, LRb/q;->g:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LRb/q;->a:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->play()V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, LRb/q;->h:Z

    .line 13
    .line 14
    :goto_0
    iget-object p0, p0, LRb/q;->d:Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

    .line 15
    .line 16
    if-eqz p0, :cond_1

    .line 17
    .line 18
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->setComponentMotionActivationTime(J)V

    .line 23
    .line 24
    .line 25
    :cond_1
    return-void
.end method

.method public final c()Z
    .locals 1

    .line 1
    iget-object v0, p0, LRb/q;->a:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->isPlaying()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-boolean p0, p0, LRb/q;->h:Z

    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0

    .line 16
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 17
    return p0
.end method

.method public final d(Landroid/view/Surface;II)V
    .locals 1

    .line 1
    const-string v0, "surface"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LRb/q;->a:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 7
    .line 8
    if-lez p2, :cond_0

    .line 9
    .line 10
    if-lez p3, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0, p2, p3}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->setMaxVideoSize(II)V

    .line 13
    .line 14
    .line 15
    :cond_0
    :try_start_0
    iget-object p2, p0, LRb/q;->b:Ljava/lang/String;

    .line 16
    .line 17
    if-eqz p2, :cond_1

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->setVideoOutputSurface(Landroid/view/Surface;)V

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    invoke-virtual {v0, p2, p1}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->prepare(Ljava/lang/String;Z)V

    .line 24
    .line 25
    .line 26
    iget-object p0, p0, LRb/q;->d:Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

    .line 27
    .line 28
    if-eqz p0, :cond_1

    .line 29
    .line 30
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 31
    .line 32
    .line 33
    move-result-wide p1

    .line 34
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->setComponentRequestTime(J)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :catch_0
    move-exception p0

    .line 39
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    :cond_1
    return-void
.end method

.method public final e(Landroid/view/Surface;)V
    .locals 4

    .line 1
    const-string v0, "surface"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, LRb/q;->g:Z

    .line 7
    .line 8
    iget-object v1, p0, LRb/q;->a:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v1}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->stop()V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v0, p0, LRb/q;->d:Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 21
    .line 22
    .line 23
    move-result-wide v2

    .line 24
    invoke-virtual {v0, v2, v3}, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->setComponentInterruptTime(J)V

    .line 25
    .line 26
    .line 27
    :cond_1
    :goto_0
    invoke-virtual {v1}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->reset()V

    .line 28
    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    iput-boolean v0, p0, LRb/q;->g:Z

    .line 32
    .line 33
    iget-object p0, p0, LRb/q;->k:Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public final f()V
    .locals 5

    .line 1
    iget-object v0, p0, LRb/q;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, LRb/q;->f:Loi/a;

    .line 14
    .line 15
    iget-object v0, p0, LRb/q;->k:Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-static {v0}, Lbi/o;->s(Ljava/util/List;)I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    :goto_0
    const/4 v3, -0x1

    .line 22
    if-ge v3, v2, :cond_1

    .line 23
    .line 24
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    check-cast v3, Landroid/view/Surface;

    .line 29
    .line 30
    invoke-virtual {v3}, Landroid/view/Surface;->release()V

    .line 31
    .line 32
    .line 33
    add-int/lit8 v2, v2, -0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    iget-object v0, p0, LRb/q;->a:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 37
    .line 38
    iget-object v2, p0, LRb/q;->l:LRb/p;

    .line 39
    .line 40
    invoke-virtual {v0, v2}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->removeListener(Lz3/F$c;)V

    .line 41
    .line 42
    .line 43
    sget-object v2, LY7/e;->a:LY7/e;

    .line 44
    .line 45
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    sget-boolean v2, LY7/e;->c:Z

    .line 49
    .line 50
    if-eqz v2, :cond_2

    .line 51
    .line 52
    sget-object v2, LY7/e;->b:Lw2/c;

    .line 53
    .line 54
    invoke-virtual {v2, v0}, Lw2/c;->b(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    goto :goto_1

    .line 59
    :cond_2
    move v2, v1

    .line 60
    :goto_1
    if-eqz v2, :cond_5

    .line 61
    .line 62
    iget-boolean v2, p0, LRb/q;->g:Z

    .line 63
    .line 64
    if-eqz v2, :cond_3

    .line 65
    .line 66
    invoke-virtual {v0}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->stop()V

    .line 67
    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_3
    iget-object v2, p0, LRb/q;->d:Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

    .line 71
    .line 72
    if-eqz v2, :cond_4

    .line 73
    .line 74
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 75
    .line 76
    .line 77
    move-result-wide v3

    .line 78
    invoke-virtual {v2, v3, v4}, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->setComponentInterruptTime(J)V

    .line 79
    .line 80
    .line 81
    :cond_4
    :goto_2
    invoke-virtual {v0}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->reset()V

    .line 82
    .line 83
    .line 84
    iput-boolean v1, p0, LRb/q;->g:Z

    .line 85
    .line 86
    goto :goto_3

    .line 87
    :cond_5
    invoke-virtual {v0}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->release()V

    .line 88
    .line 89
    .line 90
    :goto_3
    iget-object v0, p0, LRb/q;->c:LY7/a;

    .line 91
    .line 92
    invoke-interface {v0, p0}, LY7/a;->a(LY7/f;)V

    .line 93
    .line 94
    .line 95
    return-void
.end method
