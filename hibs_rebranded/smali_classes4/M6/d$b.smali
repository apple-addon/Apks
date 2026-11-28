.class public LM6/d$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh3/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/d;->W1()V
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
.field public final synthetic a:LM6/d;


# direct methods
.method public constructor <init>(LM6/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/d$b;->a:LM6/d;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Exception;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Lcom/bumptech/glide/request/target/m;Z)Z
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

    .line 1
    const/4 p3, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return p3

    .line 5
    :cond_0
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    if-nez p2, :cond_1

    .line 9
    .line 10
    return p3

    .line 11
    :cond_1
    invoke-static {}, LH5/e;->e()LH5/e;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1, p2}, LH5/e;->h(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, LM6/d$b;->a:LM6/d;

    .line 19
    .line 20
    invoke-static {p1, p2}, LM6/d;->x1(LM6/d;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 21
    .line 22
    .line 23
    return p3
.end method

.method public b(Landroid/graphics/Bitmap;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Lcom/bumptech/glide/request/target/m;ZZ)Z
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

    .line 2
    return p1
.end method

.method public bridge synthetic onException(Ljava/lang/Exception;Ljava/lang/Object;Lcom/bumptech/glide/request/target/m;Z)Z
    .locals 0

    .line 1
    check-cast p2, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, LM6/d$b;->a(Ljava/lang/Exception;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Lcom/bumptech/glide/request/target/m;Z)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public bridge synthetic onResourceReady(Ljava/lang/Object;Ljava/lang/Object;Lcom/bumptech/glide/request/target/m;ZZ)Z
    .locals 0

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    .line 2
    .line 3
    check-cast p2, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 4
    .line 5
    invoke-virtual/range {p0 .. p5}, LM6/d$b;->b(Landroid/graphics/Bitmap;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Lcom/bumptech/glide/request/target/m;ZZ)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method
