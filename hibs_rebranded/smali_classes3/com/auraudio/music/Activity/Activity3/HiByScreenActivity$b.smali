.class public Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$b;
.super Lcom/bumptech/glide/request/target/j;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;->J3()Lcom/bumptech/glide/request/target/j;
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
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;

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
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;->v3(Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;Landroid/graphics/Bitmap;)V

    .line 5
    .line 6
    .line 7
    invoke-super {p0, p1, p2}, Lcom/bumptech/glide/request/target/b;->onLoadFailed(Ljava/lang/Exception;Landroid/graphics/drawable/Drawable;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onLoadStarted(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    return-void
.end method

.method public onResourceReady(Landroid/graphics/Bitmap;Li3/c;)V
    .locals 7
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
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->isRecycled()Z

    move-result p2

    if-eqz p2, :cond_0

    .line 3
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;

    const/4 p2, 0x0

    invoke-static {p1, p2}, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;->v3(Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;Landroid/graphics/Bitmap;)V

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    move-result-object p2

    if-nez p2, :cond_1

    .line 5
    iget-object p2, p0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v3

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v4

    const/4 v5, 0x0

    const/4 v6, 0x1

    const/4 v1, 0x0

    const/4 v2, 0x0

    move-object v0, p1

    invoke-static/range {v0 .. v6}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;

    move-result-object p1

    invoke-static {p2, p1}, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;->v3(Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;Landroid/graphics/Bitmap;)V

    goto :goto_0

    .line 6
    :cond_1
    iget-object p2, p0, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;

    invoke-static {p2, p1}, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;->v3(Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity;Landroid/graphics/Bitmap;)V

    :goto_0
    return-void
.end method

.method public bridge synthetic onResourceReady(Ljava/lang/Object;Li3/c;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/Activity3/HiByScreenActivity$b;->onResourceReady(Landroid/graphics/Bitmap;Li3/c;)V

    return-void
.end method
