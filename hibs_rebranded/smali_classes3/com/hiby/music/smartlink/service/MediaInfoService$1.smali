.class Lcom/hiby/music/smartlink/service/MediaInfoService$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh3/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hiby/music/smartlink/service/MediaInfoService;->getCover(Lcom/hiby/music/smartlink/service/MediaInfoService$ICoverPrepareLisenter;Landroid/os/Handler;)V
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


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public onException(Ljava/lang/Exception;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Lcom/bumptech/glide/request/target/m;Z)Z
    .locals 0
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

    const/4 p3, 0x0

    if-nez p1, :cond_0

    return p3

    .line 2
    :cond_0
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 3
    invoke-static {}, LH5/e;->e()LH5/e;

    move-result-object p1

    invoke-virtual {p1, p2}, LH5/e;->h(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    return p3
.end method

.method public bridge synthetic onException(Ljava/lang/Exception;Ljava/lang/Object;Lcom/bumptech/glide/request/target/m;Z)Z
    .locals 0

    .line 1
    check-cast p2, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/hiby/music/smartlink/service/MediaInfoService$1;->onException(Ljava/lang/Exception;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Lcom/bumptech/glide/request/target/m;Z)Z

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

    .line 1
    const/4 p1, 0x0

    return p1
.end method

.method public bridge synthetic onResourceReady(Ljava/lang/Object;Ljava/lang/Object;Lcom/bumptech/glide/request/target/m;ZZ)Z
    .locals 0

    .line 2
    check-cast p1, Landroid/graphics/Bitmap;

    check-cast p2, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    invoke-virtual/range {p0 .. p5}, Lcom/hiby/music/smartlink/service/MediaInfoService$1;->onResourceReady(Landroid/graphics/Bitmap;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Lcom/bumptech/glide/request/target/m;ZZ)Z

    move-result p1

    return p1
.end method
