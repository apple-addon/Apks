.class Lcom/auraudio/music/ui/adapters/CoverListAdapter$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh3/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/CoverListAdapter;->onBindViewHolder(Lcom/auraudio/music/ui/adapters/CoverListAdapter$CoverListHolder;I)V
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
.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

.field final synthetic val$pos:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/CoverListAdapter;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter$2;->this$0:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter$2;->val$pos:I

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
    .locals 0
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
    :try_start_0
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter$2;->this$0:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->access$100(Lcom/auraudio/music/ui/adapters/CoverListAdapter;)Ljava/util/List;

    move-result-object p1

    iget p2, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter$2;->val$pos:I

    invoke-interface {p1, p2}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 3
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter$2;->this$0:Lcom/auraudio/music/ui/adapters/CoverListAdapter;

    iget p2, p0, Lcom/auraudio/music/ui/adapters/CoverListAdapter$2;->val$pos:I

    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyItemRemoved(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    .line 4
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    :goto_0
    const/4 p1, 0x0

    return p1
.end method

.method public bridge synthetic onException(Ljava/lang/Exception;Ljava/lang/Object;Lcom/bumptech/glide/request/target/m;Z)Z
    .locals 0

    .line 1
    check-cast p2, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/auraudio/music/ui/adapters/CoverListAdapter$2;->onException(Ljava/lang/Exception;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Lcom/bumptech/glide/request/target/m;Z)Z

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

    invoke-virtual/range {p0 .. p5}, Lcom/auraudio/music/ui/adapters/CoverListAdapter$2;->onResourceReady(LZ2/b;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Lcom/bumptech/glide/request/target/m;ZZ)Z

    move-result p1

    return p1
.end method
