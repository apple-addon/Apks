.class Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$15;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->loadAlbumArtist()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/o<",
        "Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;",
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
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$15;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic apply(Ljava/lang/Object;)Ljava/lang/Object;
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
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$15;->apply(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public apply(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)Ljava/util/List;
    .locals 2
    .param p1    # Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;",
            ")",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AlbumArtist;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$15;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

    iget-object v1, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mSelf:Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$IQueryClient;

    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;

    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->findAlbumArtist(Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$IQueryClient;Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method
