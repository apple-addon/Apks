.class public Lcom/auraudio/music/Activity/AlbumInfoActivity$d;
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
    iput-object p1, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity$d;->a:Lcom/auraudio/music/Activity/AlbumInfoActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/bumptech/glide/request/target/j;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onLoadStarted(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/bumptech/glide/request/target/b;->onLoadStarted(Landroid/graphics/drawable/Drawable;)V

    .line 2
    .line 3
    .line 4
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
    iget-object p2, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity$d;->a:Lcom/auraudio/music/Activity/AlbumInfoActivity;

    invoke-virtual {p2, p1}, Lcom/auraudio/music/Activity/AlbumInfoActivity;->updateCover(Landroid/graphics/Bitmap;)V

    .line 3
    :try_start_0
    iget-object p2, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity$d;->a:Lcom/auraudio/music/Activity/AlbumInfoActivity;

    invoke-static {p2, p1}, Lcom/auraudio/music/tools/BitmapTool;->doBlurForRenderScript(Landroid/content/Context;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    move-result-object p1

    .line 4
    iget-object p2, p0, Lcom/auraudio/music/Activity/AlbumInfoActivity$d;->a:Lcom/auraudio/music/Activity/AlbumInfoActivity;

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

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/AlbumInfoActivity$d;->onResourceReady(Landroid/graphics/Bitmap;Li3/c;)V

    return-void
.end method
