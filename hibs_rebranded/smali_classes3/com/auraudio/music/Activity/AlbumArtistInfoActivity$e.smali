.class public Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$OnAvatar;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->V3(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;->e(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;->g(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;)V

    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;Ljava/lang/String;Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;->h(Ljava/lang/String;Landroid/graphics/Bitmap;)V

    return-void
.end method

.method public static synthetic d(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;->f()V

    return-void
.end method


# virtual methods
.method public final synthetic e(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->T3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Lt5/j;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->S3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p1, v0, p0}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->loadAvatar(Ljava/lang/String;Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$OnAvatar;)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 19
    .line 20
    invoke-static {p1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->R3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Landroid/widget/ImageView;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    const/4 v0, 0x0

    .line 25
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final synthetic f()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->R3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Landroid/widget/ImageView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/auraudio/music/Activity/o;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/o;-><init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final synthetic g(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->I3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Landroid/widget/TextView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    const/16 p1, 0x8

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    :goto_0
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 21
    .line 22
    invoke-static {p1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->R3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Landroid/widget/ImageView;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1, p3}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final synthetic h(Ljava/lang/String;Landroid/graphics/Bitmap;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->U3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->T3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Lt5/j;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 15
    .line 16
    invoke-static {v1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->S3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0, v1}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->getCoverConfig(Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iget-object v1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 25
    .line 26
    new-instance v2, Lcom/auraudio/music/Activity/p;

    .line 27
    .line 28
    invoke-direct {v2, p0, p1, v0, p2}, Lcom/auraudio/music/Activity/p;-><init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Bitmap;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public onFailed(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/app/Activity;->isFinishing()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_1

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/app/Activity;->isDestroyed()Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-nez p1, :cond_1

    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 18
    .line 19
    invoke-static {p1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->P3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)LP6/A;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 31
    .line 32
    new-instance v0, Lcom/auraudio/music/Activity/n;

    .line 33
    .line 34
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/n;-><init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    :goto_0
    return-void
.end method

.method public onSuccess(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 18
    .line 19
    invoke-static {v0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->P3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)LP6/A;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 31
    .line 32
    new-instance v1, Lcom/auraudio/music/Activity/m;

    .line 33
    .line 34
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Activity/m;-><init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-static {v0, p1, v1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->Q3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;Ljava/lang/String;Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$i;)V

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$e;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 41
    .line 42
    invoke-static {p1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->R3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Landroid/widget/ImageView;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    const/4 v0, 0x0

    .line 47
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    :goto_0
    return-void
.end method
