.class public Lcom/auraudio/music/Activity/AlbumInfoActivity$e;
.super Lcom/bumptech/glide/request/target/j;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/AlbumInfoActivity;->u(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/bumptech/glide/request/target/j<",
        "Landroid/graphics/Bitmap;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/AlbumInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/AlbumInfoActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity$e;->a:Lcom/auraudio/music/Activity/AlbumInfoActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/bumptech/glide/request/target/j;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onLoadFailed(Ljava/lang/Exception;Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/bumptech/glide/request/target/b;->onLoadFailed(Ljava/lang/Exception;Landroid/graphics/drawable/Drawable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onLoadStarted(Landroid/graphics/drawable/Drawable;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/bumptech/glide/request/target/b;->onLoadStarted(Landroid/graphics/drawable/Drawable;)V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iget-object v0, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity$e;->a:Lcom/auraudio/music/Activity/AlbumInfoActivity;

    .line 9
    .line 10
    invoke-static {v0}, Lcom/auraudio/music/Activity/AlbumInfoActivity;->C3(Lcom/auraudio/music/Activity/AlbumInfoActivity;)Landroid/widget/ImageView;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const v1, 0x7f08048f

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 18
    .line 19
    .line 20
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductCAYIN()Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity$e;->a:Lcom/auraudio/music/Activity/AlbumInfoActivity;

    .line 27
    .line 28
    invoke-static {p1}, Lcom/auraudio/music/Activity/AlbumInfoActivity;->D3(Lcom/auraudio/music/Activity/AlbumInfoActivity;)Landroid/widget/ImageView;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    const v0, 0x7f08048e

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity$e;->a:Lcom/auraudio/music/Activity/AlbumInfoActivity;

    .line 40
    .line 41
    invoke-static {p1}, Lcom/auraudio/music/Activity/AlbumInfoActivity;->D3(Lcom/auraudio/music/Activity/AlbumInfoActivity;)Landroid/widget/ImageView;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    const/4 v0, 0x0

    .line 46
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 47
    .line 48
    .line 49
    :goto_0
    return-void
.end method

.method public onResourceReady(Landroid/graphics/Bitmap;Li3/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Bitmap;",
            "Li3/c<",
            "-",
            "Landroid/graphics/Bitmap;",
            ">;)V"
        }
    .end annotation

    .line 2
    iget-object p2, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity$e;->a:Lcom/auraudio/music/Activity/AlbumInfoActivity;

    invoke-virtual {p2, p1}, Lcom/auraudio/music/Activity/AlbumInfoActivity;->updateCover(Landroid/graphics/Bitmap;)V

    .line 3
    :try_start_0
    iget-object p2, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity$e;->a:Lcom/auraudio/music/Activity/AlbumInfoActivity;

    invoke-static {p2, p1}, Lcom/auraudio/music/tools/BitmapTool;->doBlurForRenderScript(Landroid/content/Context;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    move-result-object p1

    .line 4
    iget-object p2, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity$e;->a:Lcom/auraudio/music/Activity/AlbumInfoActivity;

    invoke-virtual {p2, p1}, Lcom/auraudio/music/Activity/AlbumInfoActivity;->w(Landroid/graphics/Bitmap;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    .line 5
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    :goto_0
    return-void
.end method

.method public bridge synthetic onResourceReady(Ljava/lang/Object;Li3/c;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/AlbumInfoActivity$e;->onResourceReady(Landroid/graphics/Bitmap;Li3/c;)V

    return-void
.end method
