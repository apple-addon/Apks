.class public final Lcom/apple/android/music/player/PlayerTransitionImageView$c;
.super Lcom/apple/android/music/common/CustomImageView$c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/player/PlayerTransitionImageView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public final synthetic x:Lcom/apple/android/music/player/PlayerTransitionImageView;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/PlayerTransitionImageView;Lcom/apple/android/music/player/PlayerTransitionImageView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/PlayerTransitionImageView$c;->x:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/common/CustomImageView$c;-><init>(Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/CustomImageView;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final i(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/CustomImageView$c;->i(Landroid/graphics/drawable/Drawable;)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/player/PlayerTransitionImageView$c;->x:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/player/PlayerTransitionImageView;->g0:Lcom/apple/android/music/player/PlayerTransitionImageView$a;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-interface {p0}, Lcom/apple/android/music/player/PlayerTransitionImageView$a;->run()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final bridge synthetic j(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/PlayerTransitionImageView$c;->l(Landroid/graphics/Bitmap;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final l(Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/CustomImageView$c;->l(Landroid/graphics/Bitmap;)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/player/PlayerTransitionImageView$c;->x:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/player/PlayerTransitionImageView;->f0:Lcom/apple/android/music/player/PlayerTransitionImageView$b;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-interface {p0, p1}, Lcom/apple/android/music/player/PlayerTransitionImageView$b;->f(Landroid/graphics/Bitmap;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method
