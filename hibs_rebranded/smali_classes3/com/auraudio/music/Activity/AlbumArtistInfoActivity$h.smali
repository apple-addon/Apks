.class public Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$h;
.super Lcom/bumptech/glide/request/target/j;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;->o4(Ljava/lang/String;Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$i;)V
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
.field public final synthetic a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$i;

.field public final synthetic b:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$i;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$h;->b:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$h;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$i;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/bumptech/glide/request/target/j;-><init>()V

    .line 6
    .line 7
    .line 8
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
    iget-object p2, p0, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$h;->a:Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$i;

    if-eqz p2, :cond_0

    .line 3
    invoke-interface {p2, p1}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$i;->a(Landroid/graphics/Bitmap;)V

    :cond_0
    return-void
.end method

.method public bridge synthetic onResourceReady(Ljava/lang/Object;Li3/c;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity$h;->onResourceReady(Landroid/graphics/Bitmap;Li3/c;)V

    return-void
.end method
