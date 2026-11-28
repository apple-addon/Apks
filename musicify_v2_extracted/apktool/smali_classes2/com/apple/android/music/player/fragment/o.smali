.class public final Lcom/apple/android/music/player/fragment/o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/TextureView$SurfaceTextureListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/m;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/m;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/o;->a:Lcom/apple/android/music/player/fragment/m;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onSurfaceTextureAvailable(Landroid/graphics/SurfaceTexture;II)V
    .locals 1

    .line 1
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/o;->a:Lcom/apple/android/music/player/fragment/m;

    .line 2
    .line 3
    iget-boolean p3, p2, Lcom/apple/android/music/player/fragment/m;->f:Z

    .line 4
    .line 5
    if-nez p3, :cond_2

    .line 6
    .line 7
    const/4 p3, 0x1

    .line 8
    iput-boolean p3, p2, Lcom/apple/android/music/player/fragment/m;->f:Z

    .line 9
    .line 10
    const/4 v0, 0x3

    .line 11
    invoke-virtual {p2, v0}, Lcom/apple/android/music/player/fragment/m;->h1(I)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p2, p3}, Lcom/apple/android/music/player/fragment/m;->h1(I)Z

    .line 18
    .line 19
    .line 20
    move-result p3

    .line 21
    if-eqz p3, :cond_2

    .line 22
    .line 23
    :cond_0
    sget-object p3, Lcom/apple/android/music/player/fragment/m;->Y:Ljava/util/LinkedList;

    .line 24
    .line 25
    iget-object p3, p2, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 26
    .line 27
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    new-instance v0, Landroid/view/Surface;

    .line 33
    .line 34
    invoke-direct {v0, p1}, Landroid/view/Surface;-><init>(Landroid/graphics/SurfaceTexture;)V

    .line 35
    .line 36
    .line 37
    invoke-interface {p3}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    if-eqz p1, :cond_1

    .line 42
    .line 43
    invoke-static {}, Lcom/apple/android/music/player/X;->a()Lcom/apple/android/music/player/X;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    iget-object p1, p1, Lcom/apple/android/music/player/X;->b:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 48
    .line 49
    if-eqz p1, :cond_1

    .line 50
    .line 51
    invoke-interface {p1, v0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->setVideoOutputSurface(Landroid/view/Surface;)V

    .line 52
    .line 53
    .line 54
    :cond_1
    iget-boolean p1, p2, Lcom/apple/android/music/player/fragment/m;->L:Z

    .line 55
    .line 56
    if-nez p1, :cond_2

    .line 57
    .line 58
    iget-object p1, p2, Lcom/apple/android/music/player/fragment/m;->V:Landroid/os/Handler;

    .line 59
    .line 60
    new-instance p3, Lcom/apple/android/music/player/fragment/o$a;

    .line 61
    .line 62
    invoke-direct {p3, p0}, Lcom/apple/android/music/player/fragment/o$a;-><init>(Lcom/apple/android/music/player/fragment/o;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1, p3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 66
    .line 67
    .line 68
    :cond_2
    invoke-virtual {p2}, Lcom/apple/android/music/player/fragment/m;->g1()V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method public final onSurfaceTextureDestroyed(Landroid/graphics/SurfaceTexture;)Z
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/o;->a:Lcom/apple/android/music/player/fragment/m;

    .line 2
    .line 3
    iget-boolean v0, p0, Lcom/apple/android/music/player/fragment/m;->f:Z

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    iput-boolean v1, p0, Lcom/apple/android/music/player/fragment/m;->f:Z

    .line 9
    .line 10
    const/4 v0, 0x3

    .line 11
    invoke-virtual {p0, v0}, Lcom/apple/android/music/player/fragment/m;->h1(I)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    invoke-virtual {p0, v0}, Lcom/apple/android/music/player/fragment/m;->h1(I)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    :cond_0
    sget-object v0, Lcom/apple/android/music/player/fragment/m;->Y:Ljava/util/LinkedList;

    .line 25
    .line 26
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 27
    .line 28
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    if-eqz p0, :cond_1

    .line 33
    .line 34
    invoke-static {}, Lcom/apple/android/music/player/X;->a()Lcom/apple/android/music/player/X;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    iget-object p0, p0, Lcom/apple/android/music/player/X;->b:Lcom/apple/android/music/playback/controller/MediaPlayerController;

    .line 39
    .line 40
    if-eqz p0, :cond_1

    .line 41
    .line 42
    const/4 v0, 0x0

    .line 43
    invoke-interface {p0, v0}, Lcom/apple/android/music/playback/controller/MediaPlayerController;->setVideoOutputSurface(Landroid/view/Surface;)V

    .line 44
    .line 45
    .line 46
    :cond_1
    sget-object p0, Lcom/apple/android/music/player/fragment/m;->Y:Ljava/util/LinkedList;

    .line 47
    .line 48
    invoke-virtual {p0, p1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    return v1
.end method

.method public final onSurfaceTextureSizeChanged(Landroid/graphics/SurfaceTexture;II)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onSurfaceTextureUpdated(Landroid/graphics/SurfaceTexture;)V
    .locals 0

    .line 1
    return-void
.end method
