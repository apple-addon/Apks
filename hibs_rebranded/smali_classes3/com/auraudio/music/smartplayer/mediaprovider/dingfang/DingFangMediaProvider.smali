.class public Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangMediaProvider;
.super Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangMediaProvider$MyId;
    }
.end annotation


# static fields
.field public static final MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

.field private static final MY_NAME:Ljava/lang/String; = "BaiduProvider"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangMediaProvider$MyId;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangMediaProvider$MyId;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangMediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public displayName()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "BaiduProvider"

    .line 2
    .line 3
    return-object v0
.end method

.method public myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangMediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 2
    .line 3
    return-object v0
.end method

.method public query(Ljava/lang/Class;JILorg/json/JSONArray;)Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">;JI",
            "Lorg/json/JSONArray;",
            ")",
            "Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;"
        }
    .end annotation

    .line 4
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    if-ne p1, v0, :cond_0

    .line 5
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQuery;

    invoke-direct {v0, p1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQuery;-><init>(Ljava/lang/Class;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    move-result-object p1

    const-string v0, "album_id"

    invoke-virtual {p1, v0, p2, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;J)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    move-result-object p1

    .line 6
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    move-result-object p1

    const-string p2, "album_disk"

    invoke-virtual {p1, p2, p4}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;I)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    move-result-object p1

    .line 7
    new-instance p2, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;

    invoke-direct {p2, p1, p5}, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;Lorg/json/JSONArray;)V

    return-object p2

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Unsupport"

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public query(Ljava/lang/Class;Ljava/lang/String;Ljava/util/List;)Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;",
            ">;)",
            "Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;"
        }
    .end annotation

    .line 17
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    if-ne p1, v0, :cond_0

    .line 18
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQuery;

    invoke-direct {v0, p1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQuery;-><init>(Ljava/lang/Class;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    move-result-object p1

    const-string v0, "playlist_name"

    invoke-virtual {p1, v0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    move-result-object p1

    .line 19
    new-instance p2, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;

    invoke-direct {p2, p1, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;Ljava/util/List;)V

    return-object p2

    .line 20
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Unsupport"

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public query(Ljava/lang/Class;Ljava/lang/String;Lorg/json/JSONArray;)Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">;",
            "Ljava/lang/String;",
            "Lorg/json/JSONArray;",
            ")",
            "Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;"
        }
    .end annotation

    .line 9
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    if-ne p1, v0, :cond_0

    .line 10
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQuery;

    invoke-direct {v0, p1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQuery;-><init>(Ljava/lang/Class;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    move-result-object p1

    const-string v0, "search_name"

    invoke-virtual {p1, v0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    move-result-object p1

    .line 11
    new-instance p2, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;

    invoke-direct {p2, p1, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;Lorg/json/JSONArray;)V

    return-object p2

    .line 12
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Unsupport"

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public query(Ljava/lang/Class;Lorg/json/JSONArray;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">;",
            "Lorg/json/JSONArray;",
            "Ljava/lang/String;",
            ")",
            "Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;"
        }
    .end annotation

    .line 13
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    if-ne p1, v0, :cond_0

    .line 14
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQuery;

    invoke-direct {v0, p1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQuery;-><init>(Ljava/lang/Class;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    move-result-object p1

    const-string v0, "custom_name"

    invoke-virtual {p1, v0, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    move-result-object p1

    .line 15
    new-instance p3, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;

    invoke-direct {p3, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQueryResult;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;Lorg/json/JSONArray;)V

    return-object p3

    .line 16
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Unsupport"

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">;)",
            "Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;"
        }
    .end annotation

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    if-ne p1, v0, :cond_0

    .line 2
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQuery;

    invoke-direct {v0, p1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/dingfang/DingFangQuery;-><init>(Ljava/lang/Class;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    return-object v0

    .line 3
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "Unsupport"

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
