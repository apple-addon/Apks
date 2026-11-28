.class Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->addPlaylistItemsToPlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;Ljava/lang/String;Lc6/a;)V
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
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;

.field final synthetic val$callback:Lc6/a;

.field final synthetic val$eTag:Ljava/lang/String;

.field final synthetic val$itemId:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;

.field final synthetic val$playlistId:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;Lc6/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13;->this$0:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13;->val$playlistId:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13;->val$eTag:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13;->val$itemId:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13;->val$callback:Lc6/a;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "onSuccess: \u83b7\u53d6\u6b4c\u66f2\u51fa\u9519 "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-string v1, "TidalManager"

    .line 23
    .line 24
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13;->val$callback:Lc6/a;

    .line 28
    .line 29
    invoke-interface {v0, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public onSuccess(Lc6/b;)V
    .locals 5

    .line 2
    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    move-result-object p1

    const-class v0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean;

    invoke-static {p1, v0}, Lcom/alibaba/fastjson/JSON;->parseObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean;

    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const/4 v1, 0x0

    .line 4
    :goto_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean;->getSize()I

    move-result v2

    if-ge v1, v2, :cond_2

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean;->getItems()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean;

    .line 6
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean;->isStreamReady()Z

    move-result v3

    if-nez v3, :cond_0

    goto :goto_1

    .line 7
    :cond_0
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean$ItemsBean;->getItemId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 8
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean;->getSize()I

    move-result v2

    add-int/lit8 v2, v2, -0x1

    if-eq v1, v2, :cond_1

    .line 9
    const-string v2, ","

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_1
    :goto_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    .line 10
    :cond_2
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13;->this$0:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->access$000(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;)Lc6/d;

    move-result-object v1

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13;->val$playlistId:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v3, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13;->val$eTag:Ljava/lang/String;

    new-instance v4, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13$1;

    invoke-direct {v4, p0, p1}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13$1;-><init>(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13;Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean;)V

    invoke-virtual {v1, v2, v0, v3, v4}, Lc6/d;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lc6/b;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13;->onSuccess(Lc6/b;)V

    return-void
.end method
