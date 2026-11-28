.class Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13;->onSuccess(Lc6/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc6/a<",
        "Lc6/b;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13;

.field final synthetic val$mIOnlinePlaylist:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13;Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13$1;->this$1:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13$1;->val$mIOnlinePlaylist:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13$1;->this$1:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13;->val$callback:Lc6/a;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onSuccess(Lc6/b;)V
    .locals 3

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13$1;->this$1:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13;

    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13;->this$0:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13$1;->val$mIOnlinePlaylist:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean;

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean;->getSize()I

    move-result v1

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13$1;->val$mIOnlinePlaylist:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean;

    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean;->getOffset()I

    move-result v2

    add-int/2addr v1, v2

    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->access$202(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;I)I

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13$1;->this$1:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13;

    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13;->this$0:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->access$200(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;)I

    move-result v0

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13$1;->val$mIOnlinePlaylist:Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean;

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean;->getTotalNumberOfItems()I

    move-result v1

    if-ge v0, v1, :cond_0

    .line 4
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13$1;->this$1:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13;

    iget-object v0, p1, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13;->this$0:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;

    iget-object p1, p1, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13;->val$playlistId:Ljava/lang/String;

    new-instance v1, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13$1$1;

    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13$1$1;-><init>(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13$1;)V

    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getPlaylistETag(Ljava/lang/String;Lc6/a;)V

    goto :goto_0

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13$1;->this$1:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13;

    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13;->val$callback:Lc6/a;

    invoke-interface {v0, p1}, Lc6/a;->onSuccess(Ljava/lang/Object;)V

    :goto_0
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lc6/b;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13$1;->onSuccess(Lc6/b;)V

    return-void
.end method
