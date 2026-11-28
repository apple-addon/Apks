.class public final LY7/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/TextureView$SurfaceTextureListener;
.implements LY7/f;


# annotations
.annotation runtime Lai/d;
.end annotation


# static fields
.field public static final synthetic x:I


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:LY7/a;

.field public final c:Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

.field public final d:Ljava/lang/String;

.field public e:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public f:LRb/g;

.field public g:Z

.field public h:Z

.field public final j:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

.field public final k:Ljava/util/ArrayList;

.field public final l:LY7/c;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;LY7/a;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;Ljava/lang/String;I)V
    .locals 7

    and-int/lit8 p5, p5, 0x4

    if-eqz p5, :cond_0

    const/4 p3, 0x0

    :cond_0
    move-object v3, p3

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v4, p4

    .line 1
    invoke-direct/range {v0 .. v6}, LY7/d;-><init>(Ljava/lang/String;LY7/a;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;Ljava/lang/String;Loi/a;LRb/g;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;LY7/a;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;Ljava/lang/String;Loi/a;LRb/g;)V
    .locals 1

    const-string v0, "registry"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LY7/d;->a:Ljava/lang/String;

    .line 3
    iput-object p2, p0, LY7/d;->b:LY7/a;

    .line 4
    iput-object p3, p0, LY7/d;->c:Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

    .line 5
    iput-object p4, p0, LY7/d;->d:Ljava/lang/String;

    .line 6
    iput-object p5, p0, LY7/d;->e:Loi/a;

    .line 7
    iput-object p6, p0, LY7/d;->f:LRb/g;

    .line 8
    sget-object p1, LY7/e;->a:LY7/e;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    sget-object p1, LY7/e;->b:Lw2/c;

    invoke-virtual {p1}, Lw2/c;->a()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    if-nez p1, :cond_0

    new-instance p1, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    invoke-direct {p1}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;-><init>()V

    .line 10
    :cond_0
    iput-object p1, p0, LY7/d;->j:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 11
    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    iput-object p3, p0, LY7/d;->k:Ljava/util/ArrayList;

    .line 12
    invoke-interface {p2, p0}, LY7/a;->b(LY7/f;)V

    const/4 p2, 0x0

    .line 13
    invoke-virtual {p1, p2}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->enableAudioTrack(Z)V

    const/4 p2, 0x1

    .line 14
    invoke-virtual {p1, p2}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->enableVideoTrack(Z)V

    const/4 p2, 0x2

    .line 15
    invoke-virtual {p1, p2}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->setRepeatMode(I)V

    .line 16
    new-instance p2, LY7/c;

    invoke-direct {p2, p0}, LY7/c;-><init>(LY7/d;)V

    iput-object p2, p0, LY7/d;->l:LY7/c;

    .line 17
    invoke-virtual {p1, p2}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->addListener(Lz3/F$c;)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, LY7/d;->j:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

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
    iput-boolean v0, p0, LY7/d;->h:Z

    .line 14
    .line 15
    return-void
.end method

.method public final b()V
    .locals 2

    .line 1
    iget-boolean v0, p0, LY7/d;->g:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LY7/d;->j:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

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
    iput-boolean v0, p0, LY7/d;->h:Z

    .line 13
    .line 14
    :goto_0
    iget-object p0, p0, LY7/d;->c:Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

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
    iget-object v0, p0, LY7/d;->j:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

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
    iget-boolean p0, p0, LY7/d;->h:Z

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

.method public final d(Landroid/graphics/SurfaceTexture;)V
    .locals 3

    .line 1
    iget-object v0, p0, LY7/d;->j:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 2
    .line 3
    :try_start_0
    iget-object v1, p0, LY7/d;->a:Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    new-instance v2, Landroid/view/Surface;

    .line 8
    .line 9
    invoke-direct {v2, p1}, Landroid/view/Surface;-><init>(Landroid/graphics/SurfaceTexture;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v2}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->setVideoOutputSurface(Landroid/view/Surface;)V

    .line 13
    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    invoke-virtual {v0, v1, p1}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->prepare(Ljava/lang/String;Z)V

    .line 17
    .line 18
    .line 19
    iget-object p0, p0, LY7/d;->c:Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

    .line 20
    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 24
    .line 25
    .line 26
    move-result-wide v0

    .line 27
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->setComponentRequestTime(J)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :catch_0
    move-exception p0

    .line 32
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    :cond_0
    return-void
.end method

.method public final e()V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LY7/d;->e:Loi/a;

    .line 3
    .line 4
    iput-object v0, p0, LY7/d;->f:LRb/g;

    .line 5
    .line 6
    iget-object v0, p0, LY7/d;->k:Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-static {v0}, Lbi/o;->s(Ljava/util/List;)I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    :goto_0
    const/4 v2, -0x1

    .line 13
    if-ge v2, v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Landroid/graphics/SurfaceTexture;

    .line 20
    .line 21
    invoke-virtual {v2}, Landroid/graphics/SurfaceTexture;->release()V

    .line 22
    .line 23
    .line 24
    add-int/lit8 v1, v1, -0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object v0, p0, LY7/d;->j:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 28
    .line 29
    iget-object v1, p0, LY7/d;->l:LY7/c;

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->removeListener(Lz3/F$c;)V

    .line 32
    .line 33
    .line 34
    sget-object v1, LY7/e;->a:LY7/e;

    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    sget-boolean v1, LY7/e;->c:Z

    .line 40
    .line 41
    const/4 v2, 0x0

    .line 42
    if-eqz v1, :cond_1

    .line 43
    .line 44
    sget-object v1, LY7/e;->b:Lw2/c;

    .line 45
    .line 46
    invoke-virtual {v1, v0}, Lw2/c;->b(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    goto :goto_1

    .line 51
    :cond_1
    move v1, v2

    .line 52
    :goto_1
    if-eqz v1, :cond_4

    .line 53
    .line 54
    iget-boolean v1, p0, LY7/d;->g:Z

    .line 55
    .line 56
    if-eqz v1, :cond_2

    .line 57
    .line 58
    invoke-virtual {v0}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->stop()V

    .line 59
    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_2
    iget-object v1, p0, LY7/d;->c:Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

    .line 63
    .line 64
    if-eqz v1, :cond_3

    .line 65
    .line 66
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 67
    .line 68
    .line 69
    move-result-wide v3

    .line 70
    invoke-virtual {v1, v3, v4}, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->setComponentInterruptTime(J)V

    .line 71
    .line 72
    .line 73
    :cond_3
    :goto_2
    invoke-virtual {v0}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->reset()V

    .line 74
    .line 75
    .line 76
    iput-boolean v2, p0, LY7/d;->g:Z

    .line 77
    .line 78
    goto :goto_3

    .line 79
    :cond_4
    invoke-virtual {v0}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->release()V

    .line 80
    .line 81
    .line 82
    :goto_3
    iget-object v0, p0, LY7/d;->b:LY7/a;

    .line 83
    .line 84
    invoke-interface {v0, p0}, LY7/a;->a(LY7/f;)V

    .line 85
    .line 86
    .line 87
    return-void
.end method

.method public final f(II)V
    .locals 0

    .line 1
    if-lez p1, :cond_0

    .line 2
    .line 3
    if-lez p2, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, LY7/d;->j:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->setMaxVideoSize(II)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final onSurfaceTextureAvailable(Landroid/graphics/SurfaceTexture;II)V
    .locals 0

    .line 1
    const-string p2, "surface"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, LY7/d;->d(Landroid/graphics/SurfaceTexture;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onSurfaceTextureDestroyed(Landroid/graphics/SurfaceTexture;)Z
    .locals 3

    .line 1
    const-string v0, "surface"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean p1, p0, LY7/d;->g:Z

    .line 7
    .line 8
    iget-object v0, p0, LY7/d;->j:Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->stop()V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object p1, p0, LY7/d;->c:Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

    .line 17
    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 21
    .line 22
    .line 23
    move-result-wide v1

    .line 24
    invoke-virtual {p1, v1, v2}, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->setComponentInterruptTime(J)V

    .line 25
    .line 26
    .line 27
    :cond_1
    :goto_0
    invoke-virtual {v0}, Lcom/apple/android/music/playback/controller/SimpleMediaPlayerController;->reset()V

    .line 28
    .line 29
    .line 30
    const/4 p1, 0x0

    .line 31
    iput-boolean p1, p0, LY7/d;->g:Z

    .line 32
    .line 33
    const/4 p0, 0x1

    .line 34
    return p0
.end method

.method public final onSurfaceTextureSizeChanged(Landroid/graphics/SurfaceTexture;II)V
    .locals 0

    .line 1
    const-string p0, "surface"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onSurfaceTextureUpdated(Landroid/graphics/SurfaceTexture;)V
    .locals 0

    .line 1
    const-string p0, "surface"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
