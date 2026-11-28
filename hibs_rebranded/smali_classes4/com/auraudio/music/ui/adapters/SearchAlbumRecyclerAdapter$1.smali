.class Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh3/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->loadImageResources(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lh3/f<",
        "Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;",
        "Landroid/graphics/Bitmap;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;

.field final synthetic val$holder2:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$1;->val$holder2:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onException(Ljava/lang/Exception;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Lcom/bumptech/glide/request/target/m;Z)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Exception;",
            "Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;",
            "Lcom/bumptech/glide/request/target/m<",
            "Landroid/graphics/Bitmap;",
            ">;Z)Z"
        }
    .end annotation

    .line 2
    iget-object p3, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$1;->val$holder2:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;

    iget-object p3, p3, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;->coverView:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    const p4, 0x7f08048f

    invoke-virtual {p3, p4}, Lcom/auraudio/music/ui/widgets/BlockingImageView;->setImageResource(I)V

    .line 3
    iget-object p3, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$1;->val$holder2:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;

    iget-object p3, p3, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;->titleBackground:Landroid/widget/RelativeLayout;

    const/4 p4, 0x0

    invoke-static {p4, p4, p4, p4}, Landroid/graphics/Color;->argb(IIII)I

    move-result v0

    invoke-virtual {p3, v0}, Landroid/view/View;->setBackgroundColor(I)V

    if-nez p1, :cond_0

    return p4

    .line 4
    :cond_0
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 5
    invoke-static {}, LH5/e;->e()LH5/e;

    move-result-object p1

    invoke-virtual {p1, p2}, LH5/e;->h(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    return p4
.end method

.method public bridge synthetic onException(Ljava/lang/Exception;Ljava/lang/Object;Lcom/bumptech/glide/request/target/m;Z)Z
    .locals 0

    .line 1
    check-cast p2, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$1;->onException(Ljava/lang/Exception;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Lcom/bumptech/glide/request/target/m;Z)Z

    move-result p1

    return p1
.end method

.method public onResourceReady(Landroid/graphics/Bitmap;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Lcom/bumptech/glide/request/target/m;ZZ)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Bitmap;",
            "Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;",
            "Lcom/bumptech/glide/request/target/m<",
            "Landroid/graphics/Bitmap;",
            ">;ZZ)Z"
        }
    .end annotation

    .line 2
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkEnableSetAlbumTitleBackgroungThemeColor()Z

    move-result p2

    if-eqz p2, :cond_0

    .line 3
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$1;->val$holder2:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;

    iget-object p2, p2, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;->titleBackground:Landroid/widget/RelativeLayout;

    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ThemeColorProducteFactory;->setTheThemeColor(Landroid/graphics/Bitmap;Landroid/widget/RelativeLayout;)V

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public bridge synthetic onResourceReady(Ljava/lang/Object;Ljava/lang/Object;Lcom/bumptech/glide/request/target/m;ZZ)Z
    .locals 0

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    check-cast p2, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    invoke-virtual/range {p0 .. p5}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$1;->onResourceReady(Landroid/graphics/Bitmap;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Lcom/bumptech/glide/request/target/m;ZZ)Z

    move-result p1

    return p1
.end method
