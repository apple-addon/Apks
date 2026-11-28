.class public Lcom/auraudio/music/smartplayer/mediaprovider/test/UnitTest;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final logger:Lorg/apache/log4j/Logger;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/test/UnitTest;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/test/UnitTest;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static test()V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 7
    .line 8
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string v1, "Artist"

    .line 17
    .line 18
    const-string v2, "\u5468\u6770\u4f26"

    .line 19
    .line 20
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->contains(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const-string v1, "album"

    .line 33
    .line 34
    const-string v2, "\u53f6\u60e0\u7f8e"

    .line 35
    .line 36
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 41
    .line 42
    .line 43
    return-void
.end method
