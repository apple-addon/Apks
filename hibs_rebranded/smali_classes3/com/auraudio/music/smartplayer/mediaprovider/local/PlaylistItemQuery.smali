.class public Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQuery;
.super Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;
.source "SourceFile"


# static fields
.field private static final logger:Lorg/apache/log4j/Logger;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQuery;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQuery;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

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
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemWhere;

    invoke-direct {p1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemWhere;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)V

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->addWhere(Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public done()Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;
    .locals 1

    .line 2
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;

    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)V

    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;->loadAsync()V

    return-object v0
.end method

.method public bridge synthetic done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQuery;->done()Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQueryResult;

    move-result-object v0

    return-object v0
.end method

.method public playlistNameThatYourWantToQueryFor()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const-string v1, "Songlist"

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->getElement(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$QueryElement;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where$OneValueSqlStatement;->value()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Ljava/lang/String;

    .line 21
    .line 22
    return-object v0
.end method
