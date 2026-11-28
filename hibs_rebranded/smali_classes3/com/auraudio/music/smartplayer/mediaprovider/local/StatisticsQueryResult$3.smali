.class Lcom/auraudio/music/smartplayer/mediaprovider/local/StatisticsQueryResult$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/StatisticsQueryResult;->loadPlaylist()V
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
        "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/StatisticsQueryResult;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/StatisticsQueryResult;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/StatisticsQueryResult$3;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/StatisticsQueryResult;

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

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/StatisticsQueryResult$3;->apply(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public apply(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)Ljava/util/List;
    .locals 3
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
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/StatisticsQueryResult;->access$100()Lorg/apache/log4j/Logger;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "loading artist in thread1..."

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/StatisticsQueryResult$3;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/StatisticsQueryResult;

    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistQuery;

    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/StatisticsQueryResult;->access$300(Lcom/auraudio/music/smartplayer/mediaprovider/local/StatisticsQueryResult;Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistQuery;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method
