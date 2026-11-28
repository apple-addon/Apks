.class Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh3/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->loadImagViewResources(Landroid/widget/ImageView;Landroid/widget/RelativeLayout;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;I)V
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
        "LZ2/b;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

.field final synthetic val$imageview:Landroid/widget/ImageView;

.field final synthetic val$layout:Landroid/widget/RelativeLayout;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;Landroid/widget/ImageView;Landroid/widget/RelativeLayout;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$9;->this$0:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$9;->val$imageview:Landroid/widget/ImageView;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$9;->val$layout:Landroid/widget/RelativeLayout;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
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
            "LZ2/b;",
            ">;Z)Z"
        }
    .end annotation

    .line 2
    iget-object p3, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$9;->this$0:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

    iget-object p4, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$9;->val$imageview:Landroid/widget/ImageView;

    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$9;->val$layout:Landroid/widget/RelativeLayout;

    invoke-static {p3, p4, v0}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->access$200(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;Landroid/widget/ImageView;Landroid/widget/RelativeLayout;)V

    const/4 p3, 0x0

    if-nez p1, :cond_0

    return p3

    .line 3
    :cond_0
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 4
    invoke-static {}, LH5/e;->e()LH5/e;

    move-result-object p1

    invoke-virtual {p1, p2}, LH5/e;->h(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V

    return p3
.end method

.method public bridge synthetic onException(Ljava/lang/Exception;Ljava/lang/Object;Lcom/bumptech/glide/request/target/m;Z)Z
    .locals 0

    .line 1
    check-cast p2, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$9;->onException(Ljava/lang/Exception;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Lcom/bumptech/glide/request/target/m;Z)Z

    move-result p1

    return p1
.end method

.method public onResourceReady(LZ2/b;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Lcom/bumptech/glide/request/target/m;ZZ)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LZ2/b;",
            "Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;",
            "Lcom/bumptech/glide/request/target/m<",
            "LZ2/b;",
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
    check-cast p1, LZ2/b;

    check-cast p2, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    invoke-virtual/range {p0 .. p5}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter$9;->onResourceReady(LZ2/b;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Lcom/bumptech/glide/request/target/m;ZZ)Z

    move-result p1

    return p1
.end method
