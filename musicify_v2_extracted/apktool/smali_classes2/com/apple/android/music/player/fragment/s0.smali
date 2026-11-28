.class public final Lcom/apple/android/music/player/fragment/s0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/TextureView$SurfaceTextureListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/PlayerMainFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/s0;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onSurfaceTextureAvailable(Landroid/graphics/SurfaceTexture;II)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/s0;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 2
    .line 3
    iget-boolean p2, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->l:Z

    .line 4
    .line 5
    if-nez p2, :cond_2

    .line 6
    .line 7
    const/4 p2, 0x1

    .line 8
    iput-boolean p2, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->l:Z

    .line 9
    .line 10
    iget-object p3, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->c:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 11
    .line 12
    if-eqz p3, :cond_0

    .line 13
    .line 14
    iget p3, p3, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->n0:I

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p3, -0x1

    .line 18
    :goto_0
    const/4 v0, 0x4

    .line 19
    if-ne p3, v0, :cond_1

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_1
    const/4 p2, 0x0

    .line 23
    :goto_1
    if-eqz p2, :cond_2

    .line 24
    .line 25
    if-eqz p1, :cond_2

    .line 26
    .line 27
    new-instance p2, Landroid/view/Surface;

    .line 28
    .line 29
    invoke-direct {p2, p1}, Landroid/view/Surface;-><init>(Landroid/graphics/SurfaceTexture;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, p2}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->u1(Landroid/view/Surface;)V

    .line 33
    .line 34
    .line 35
    :cond_2
    return-void
.end method

.method public final onSurfaceTextureDestroyed(Landroid/graphics/SurfaceTexture;)Z
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/s0;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 2
    .line 3
    iget-boolean v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->l:Z

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    iput-boolean v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->l:Z

    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->c:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget v0, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->n0:I

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, -0x1

    .line 18
    :goto_0
    const/4 v2, 0x4

    .line 19
    if-ne v0, v2, :cond_1

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move v0, v1

    .line 24
    :goto_1
    if-eqz v0, :cond_2

    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    invoke-virtual {p0, v0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->u1(Landroid/view/Surface;)V

    .line 28
    .line 29
    .line 30
    :cond_2
    sget-object p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->k0:Ljava/util/LinkedList;

    .line 31
    .line 32
    invoke-virtual {p0, p1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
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
