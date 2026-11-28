.class public Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQuery;
.super Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;
.source "SourceFile"


# direct methods
.method public constructor <init>(Ljava/lang/Class;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;-><init>(Ljava/lang/Class;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangWhere;

    .line 5
    .line 6
    invoke-direct {p1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangWhere;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->addWhere(Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public clone()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->clone()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQuery;

    .line 6
    .line 7
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangWhere;

    .line 8
    .line 9
    invoke-direct {v1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangWhere;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->addAndSetCurrentWhere(Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">()",
            "Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult<",
            "TE;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->mInfoClz:Ljava/lang/Class;

    .line 2
    .line 3
    const-class v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;->loadAlbumInfo()V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    return-object v0
.end method

.method public getDingFangAlbumId()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "album_id"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->getElement(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    const-wide/16 v0, -0x1

    .line 16
    .line 17
    return-wide v0

    .line 18
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Ljava/lang/Long;

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 25
    .line 26
    .line 27
    move-result-wide v0

    .line 28
    return-wide v0
.end method
