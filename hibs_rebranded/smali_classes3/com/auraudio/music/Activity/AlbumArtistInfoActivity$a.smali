.class public Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$a;
.super Lcom/bumptech/glide/request/target/j;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->y(Lcom/auraudio/music/smartplayer/model/ItemModel;)V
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
.field public final synthetic a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$a;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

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
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/bumptech/glide/request/target/b;->onLoadStarted(Landroid/graphics/drawable/Drawable;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$a;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 5
    .line 6
    invoke-static {p1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->G3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Landroid/widget/ImageView;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const v0, 0x7f080490

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$a;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 17
    .line 18
    invoke-static {p1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->H3(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;)Landroid/widget/ImageView;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public onResourceReady(Landroid/graphics/Bitmap;Li3/c;)V
    .locals 1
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
    iget-object p2, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$a;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    invoke-virtual {p2, p1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->updateCover(Landroid/graphics/Bitmap;)V

    .line 3
    iget-object p2, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$a;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    invoke-static {p2, p1}, Lcom/auraudio/music/tools/BitmapTool;->doBlurForRenderScript(Landroid/content/Context;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    move-result-object p1

    .line 4
    iget-object p2, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$a;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    const/4 v0, 0x0

    invoke-virtual {p2, p1, v0}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->z0(Landroid/graphics/Bitmap;Z)V

    return-void
.end method

.method public bridge synthetic onResourceReady(Ljava/lang/Object;Li3/c;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$a;->onResourceReady(Landroid/graphics/Bitmap;Li3/c;)V

    return-void
.end method
