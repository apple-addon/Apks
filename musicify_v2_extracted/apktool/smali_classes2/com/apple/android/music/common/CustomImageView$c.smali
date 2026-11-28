.class public Lcom/apple/android/music/common/CustomImageView$c;
.super Lbd/b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/common/CustomImageView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public k:Z

.field public final synthetic l:Lcom/apple/android/music/common/CustomImageView;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/CustomImageView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/CustomImageView$c;->l:Lcom/apple/android/music/common/CustomImageView;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lbd/k;-><init>(Landroid/widget/ImageView;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final d(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/CustomImageView$c;->j(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Landroid/graphics/drawable/Animatable;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    move-object v0, p1

    .line 11
    check-cast v0, Landroid/graphics/drawable/Animatable;

    .line 12
    .line 13
    iput-object v0, p0, Lbd/f;->j:Landroid/graphics/drawable/Animatable;

    .line 14
    .line 15
    invoke-interface {v0}, Landroid/graphics/drawable/Animatable;->start()V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    iput-object v0, p0, Lbd/f;->j:Landroid/graphics/drawable/Animatable;

    .line 21
    .line 22
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/common/CustomImageView$c;->l:Lcom/apple/android/music/common/CustomImageView;

    .line 23
    .line 24
    iget-object p0, p0, Lcom/apple/android/music/common/CustomImageView;->c0:Lcom/apple/android/music/common/views/f0$a;

    .line 25
    .line 26
    if-eqz p0, :cond_1

    .line 27
    .line 28
    invoke-interface {p0, p1}, Lcom/apple/android/music/common/views/f0$a;->d(Landroid/graphics/Bitmap;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    return-void
.end method

.method public final g(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lbd/f;->g(Landroid/graphics/drawable/Drawable;)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/common/CustomImageView$c;->l:Lcom/apple/android/music/common/CustomImageView;

    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/common/CustomImageView;->H:Lcom/apple/android/music/common/views/c0;

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/common/views/c0;->e()V

    .line 11
    .line 12
    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    invoke-static {p0, p1}, Lcom/apple/android/music/common/CustomImageView;->i(Lcom/apple/android/music/common/CustomImageView;Landroid/graphics/Bitmap;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/common/CustomImageView;->l()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public i(Landroid/graphics/drawable/Drawable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/CustomImageView$c;->l:Lcom/apple/android/music/common/CustomImageView;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    sget-object v1, Landroid/widget/ImageView$ScaleType;->FIT_XY:Landroid/widget/ImageView$ScaleType;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-boolean v1, p0, Lcom/apple/android/music/common/CustomImageView$c;->k:Z

    .line 12
    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    const/16 v1, 0x8

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 18
    .line 19
    .line 20
    :cond_1
    :goto_0
    invoke-virtual {v0}, Lcom/apple/android/music/common/CustomImageView;->e()V

    .line 21
    .line 22
    .line 23
    invoke-super {p0, p1}, Lbd/f;->i(Landroid/graphics/drawable/Drawable;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public bridge synthetic j(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/CustomImageView$c;->l(Landroid/graphics/Bitmap;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public l(Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/CustomImageView$c;->l:Lcom/apple/android/music/common/CustomImageView;

    .line 2
    .line 3
    invoke-static {p0, p1}, Lcom/apple/android/music/common/CustomImageView;->i(Lcom/apple/android/music/common/CustomImageView;Landroid/graphics/Bitmap;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
