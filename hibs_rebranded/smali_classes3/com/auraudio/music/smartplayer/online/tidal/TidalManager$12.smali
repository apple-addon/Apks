.class Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$12;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->addItemsToPlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;Ljava/lang/String;Lc6/a;)V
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

.field final synthetic val$playlistId:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$12;->this$0:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$12;->val$playlistId:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$12;->val$eTag:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$12;->val$callback:Lc6/a;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$12;->val$callback:Lc6/a;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onSuccess(Lc6/b;)V
    .locals 4

    .line 2
    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    move-result-object p1

    const-class v0, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean;

    invoke-static {p1, v0}, Lcom/alibaba/fastjson/JSON;->parseObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean;

    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const/4 v1, 0x0

    .line 4
    :goto_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean;->getSize()I

    move-result v2

    if-ge v1, v2, :cond_1

    .line 5
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean;->getItem(I)Lcom/auraudio/music/online/onlinesource/a;

    move-result-object v2

    invoke-interface {v2}, Lcom/auraudio/music/online/onlinesource/a;->getContentId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 6
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean;->getSize()I

    move-result v2

    add-int/lit8 v2, v2, -0x1

    if-eq v1, v2, :cond_0

    .line 7
    const-string v2, ","

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    .line 8
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$12;->this$0:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->access$000(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;)Lc6/d;

    move-result-object p1

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$12;->val$playlistId:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$12;->val$eTag:Ljava/lang/String;

    iget-object v3, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$12;->val$callback:Lc6/a;

    invoke-virtual {p1, v1, v0, v2, v3}, Lc6/d;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lc6/b;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$12;->onSuccess(Lc6/b;)V

    return-void
.end method
