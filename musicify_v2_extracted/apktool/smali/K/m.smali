.class public final LK/m;
.super LK/A;
.source "MusicApp"

# interfaces
.implements Landroid/view/TextureView$SurfaceTextureListener;


# instance fields
.field public e:Landroid/view/Surface;


# virtual methods
.method public final onSurfaceTextureAvailable(Landroid/graphics/SurfaceTexture;II)V
    .locals 6

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    invoke-static {v0, v1, v0, v1}, LO1/l;->b(JJ)Z

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    long-to-int p2, v0

    .line 10
    long-to-int p3, v0

    .line 11
    invoke-virtual {p1, p2, p3}, Landroid/graphics/SurfaceTexture;->setDefaultBufferSize(II)V

    .line 12
    .line 13
    .line 14
    :cond_0
    move v3, p2

    .line 15
    move v4, p3

    .line 16
    new-instance v2, Landroid/view/Surface;

    .line 17
    .line 18
    invoke-direct {v2, p1}, Landroid/view/Surface;-><init>(Landroid/graphics/SurfaceTexture;)V

    .line 19
    .line 20
    .line 21
    iput-object v2, p0, LK/m;->e:Landroid/view/Surface;

    .line 22
    .line 23
    iget-object p1, p0, LK/A;->b:LSb/V1$b;

    .line 24
    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    sget-object p1, LNj/I;->UNDISPATCHED:LNj/I;

    .line 28
    .line 29
    new-instance v0, LK/z;

    .line 30
    .line 31
    const/4 v5, 0x0

    .line 32
    move-object v1, p0

    .line 33
    invoke-direct/range {v0 .. v5}, LK/z;-><init>(LK/m;Landroid/view/Surface;IILkotlin/coroutines/Continuation;)V

    .line 34
    .line 35
    .line 36
    const/4 p0, 0x0

    .line 37
    const/4 p2, 0x1

    .line 38
    iget-object p3, v1, LK/A;->a:LNj/G;

    .line 39
    .line 40
    invoke-static {p3, p0, p1, v0, p2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    iput-object p0, v1, LK/A;->d:LNj/J0;

    .line 45
    .line 46
    :cond_1
    return-void
.end method

.method public final onSurfaceTextureDestroyed(Landroid/graphics/SurfaceTexture;)Z
    .locals 1

    .line 1
    iget-object p1, p0, LK/m;->e:Landroid/view/Surface;

    .line 2
    .line 3
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LK/A;->c:LCk/d;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p1}, LCk/d;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object p1, p0, LK/A;->d:LNj/J0;

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p1, v0}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 19
    .line 20
    .line 21
    :cond_1
    iput-object v0, p0, LK/m;->e:Landroid/view/Surface;

    .line 22
    .line 23
    const/4 p0, 0x1

    .line 24
    return p0
.end method

.method public final onSurfaceTextureSizeChanged(Landroid/graphics/SurfaceTexture;II)V
    .locals 1

    .line 1
    const-wide/16 p2, 0x0

    .line 2
    .line 3
    invoke-static {p2, p3, p2, p3}, LO1/l;->b(JJ)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    long-to-int v0, p2

    .line 10
    long-to-int p2, p2

    .line 11
    invoke-virtual {p1, v0, p2}, Landroid/graphics/SurfaceTexture;->setDefaultBufferSize(II)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object p0, p0, LK/m;->e:Landroid/view/Surface;

    .line 15
    .line 16
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final onSurfaceTextureUpdated(Landroid/graphics/SurfaceTexture;)V
    .locals 0

    .line 1
    return-void
.end method
