.class public Lcom/auraudio/music/Activity/ArtistInfoActivity$e;
.super Lcom/bumptech/glide/request/target/j;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/ArtistInfoActivity;->q4(Ljava/lang/String;Lcom/auraudio/music/Activity/ArtistInfoActivity$j;)V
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
.field public final synthetic a:Lcom/auraudio/music/Activity/ArtistInfoActivity$j;

.field public final synthetic b:Lcom/auraudio/music/Activity/ArtistInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/ArtistInfoActivity;Lcom/auraudio/music/Activity/ArtistInfoActivity$j;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity$e;->b:Lcom/auraudio/music/Activity/ArtistInfoActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity$e;->a:Lcom/auraudio/music/Activity/ArtistInfoActivity$j;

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
    iget-object p2, p0, Lcom/auraudio/music/Activity/ArtistInfoActivity$e;->a:Lcom/auraudio/music/Activity/ArtistInfoActivity$j;

    if-eqz p2, :cond_0

    .line 3
    invoke-interface {p2, p1}, Lcom/auraudio/music/Activity/ArtistInfoActivity$j;->a(Landroid/graphics/Bitmap;)V

    :cond_0
    return-void
.end method

.method public bridge synthetic onResourceReady(Ljava/lang/Object;Li3/c;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/ArtistInfoActivity$e;->onResourceReady(Landroid/graphics/Bitmap;Li3/c;)V

    return-void
.end method
