.class public final LSb/W1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/TextureView$SurfaceTextureListener;


# instance fields
.field public a:Landroid/view/Surface;

.field public final synthetic b:LRb/q;

.field public final synthetic c:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "LRb/q;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

.field public final synthetic e:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "LSb/P1;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LRb/q;Loi/l;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LRb/q;",
            "Loi/l<",
            "-",
            "LRb/q;",
            "Lkotlin/Unit;",
            ">;",
            "Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;",
            "Loi/l<",
            "-",
            "LSb/P1;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/W1;->b:LRb/q;

    .line 5
    .line 6
    iput-object p2, p0, LSb/W1;->c:Loi/l;

    .line 7
    .line 8
    iput-object p3, p0, LSb/W1;->d:Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

    .line 9
    .line 10
    iput-object p4, p0, LSb/W1;->e:Loi/l;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onSurfaceTextureAvailable(Landroid/graphics/SurfaceTexture;II)V
    .locals 1

    .line 1
    const-string v0, "surfaceTexture"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Landroid/view/Surface;

    .line 7
    .line 8
    invoke-direct {v0, p1}, Landroid/view/Surface;-><init>(Landroid/graphics/SurfaceTexture;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, LSb/W1;->a:Landroid/view/Surface;

    .line 12
    .line 13
    iget-object p1, p0, LSb/W1;->b:LRb/q;

    .line 14
    .line 15
    invoke-virtual {p1, v0, p2, p3}, LRb/q;->d(Landroid/view/Surface;II)V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, LSb/W1;->c:Loi/l;

    .line 19
    .line 20
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final onSurfaceTextureDestroyed(Landroid/graphics/SurfaceTexture;)Z
    .locals 2

    .line 1
    const-string v0, "surfaceTexture"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LSb/W1;->c:Loi/l;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-interface {p1, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, LSb/W1;->a:Landroid/view/Surface;

    .line 13
    .line 14
    iget-object v1, p0, LSb/W1;->b:LRb/q;

    .line 15
    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {v1, p1}, LRb/q;->e(Landroid/view/Surface;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    invoke-virtual {v1}, LRb/q;->f()V

    .line 22
    .line 23
    .line 24
    sget-object p1, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 25
    .line 26
    iget-object p1, p0, LSb/W1;->d:Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;->collectData()V

    .line 29
    .line 30
    .line 31
    invoke-static {}, Lcom/apple/android/music/metrics/f;->f()Lcom/apple/android/music/metrics/f;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1, p1}, LN8/j;->d(Lcom/apple/android/music/figarometrics/events/Event;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, LSb/W1;->e:Loi/l;

    .line 39
    .line 40
    if-eqz p1, :cond_1

    .line 41
    .line 42
    sget-object v1, LSb/P1;->Pause:LSb/P1;

    .line 43
    .line 44
    invoke-interface {p1, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    :cond_1
    iget-object p1, p0, LSb/W1;->a:Landroid/view/Surface;

    .line 48
    .line 49
    if-eqz p1, :cond_2

    .line 50
    .line 51
    invoke-virtual {p1}, Landroid/view/Surface;->release()V

    .line 52
    .line 53
    .line 54
    :cond_2
    iput-object v0, p0, LSb/W1;->a:Landroid/view/Surface;

    .line 55
    .line 56
    const/4 p0, 0x1

    .line 57
    return p0
.end method

.method public final onSurfaceTextureSizeChanged(Landroid/graphics/SurfaceTexture;II)V
    .locals 0

    .line 1
    const-string p0, "surfaceTexture"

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
    const-string p0, "surfaceTexture"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
