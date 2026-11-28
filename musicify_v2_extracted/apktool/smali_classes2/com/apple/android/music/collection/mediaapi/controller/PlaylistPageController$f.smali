.class public final Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$f;
.super Lcom/apple/android/music/K;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->addHeaderModel(Lcom/apple/android/music/mediaapi/models/Playlist;)Lcom/airbnb/epoxy/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic e0:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

.field public final synthetic f0:Lcom/apple/android/music/mediaapi/models/Playlist;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$f;->e0:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$f;->f0:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/K;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final bridge synthetic E(Lcom/airbnb/epoxy/u;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$f;->N(Lcom/airbnb/epoxy/l$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final bridge synthetic F(Lcom/airbnb/epoxy/u;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$f;->O(Lcom/airbnb/epoxy/l$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final N(Lcom/airbnb/epoxy/l$a;)V
    .locals 2

    .line 1
    const-string v0, "vh"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p1, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 7
    .line 8
    instance-of v0, p1, Lq8/J3;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    check-cast p1, Lq8/J3;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    if-eqz p1, :cond_1

    .line 17
    .line 18
    iget-object v0, p1, Lq8/J3;->s0:Ljava/lang/String;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    const-string v1, "videoTexture"

    .line 23
    .line 24
    iget-object p1, p1, Lq8/J3;->p0:Landroid/view/TextureView;

    .line 25
    .line 26
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$f;->f0:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 30
    .line 31
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$f;->e0:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 36
    .line 37
    invoke-static {p0, p1, v0, v1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->access$createAndAssignMotionManager(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    return-void
.end method

.method public final O(Lcom/airbnb/epoxy/l$a;)V
    .locals 2

    .line 1
    const-string p0, "vh"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p1, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 7
    .line 8
    instance-of p1, p0, Lq8/J3;

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    check-cast p0, Lq8/J3;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move-object p0, v0

    .line 17
    :goto_0
    if-eqz p0, :cond_2

    .line 18
    .line 19
    iget-object p0, p0, Lq8/J3;->p0:Landroid/view/TextureView;

    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/view/TextureView;->getSurfaceTextureListener()Landroid/view/TextureView$SurfaceTextureListener;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    instance-of v1, p1, LY7/d;

    .line 26
    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    check-cast p1, LY7/d;

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move-object p1, v0

    .line 33
    :goto_1
    if-eqz p1, :cond_2

    .line 34
    .line 35
    invoke-virtual {p1}, LY7/d;->e()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v0}, Landroid/view/TextureView;->setSurfaceTextureListener(Landroid/view/TextureView$SurfaceTextureListener;)V

    .line 39
    .line 40
    .line 41
    :cond_2
    return-void
.end method

.method public final bridge synthetic u(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$f;->N(Lcom/airbnb/epoxy/l$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final bridge synthetic v(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/l$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$f;->O(Lcom/airbnb/epoxy/l$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
