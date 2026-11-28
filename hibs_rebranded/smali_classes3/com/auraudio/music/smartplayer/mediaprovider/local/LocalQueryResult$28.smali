.class Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$28;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->loadAlbumArtist(II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "Ljava/util/List<",
        "Lcom/auraudio/music/smartplayer/meta/AlbumArtist;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$28;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/util/List;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$28;->accept(Ljava/util/List;)V

    return-void
.end method

.method public accept(Ljava/util/List;)V
    .locals 1
    .param p1    # Ljava/util/List;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AlbumArtist;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$28;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->access$2000(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V

    .line 3
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$28;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

    iget-boolean p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mPendingLoadRequest:Z

    if-eqz p1, :cond_0

    .line 4
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->access$400()Lorg/apache/log4j/Logger;

    move-result-object p1

    const-string v0, "reload because of mPendingLoadRequest is true"

    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 5
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$28;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->loadAsync()V

    :cond_0
    return-void
.end method
