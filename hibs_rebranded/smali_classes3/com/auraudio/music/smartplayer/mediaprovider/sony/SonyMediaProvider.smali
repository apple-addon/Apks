.class public Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyMediaProvider;
.super Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyMediaProvider$MyId;
    }
.end annotation


# static fields
.field public static final MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

.field private static final MY_NAME:Ljava/lang/String; = "SonyProvider"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyMediaProvider$MyId;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyMediaProvider$MyId;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyMediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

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
    const-string v0, "SonyProvider"

    .line 2
    .line 3
    return-object v0
.end method

.method public myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyMediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 2
    .line 3
    return-object v0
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
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;

    invoke-direct {v0, p1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;-><init>(Ljava/lang/Class;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    return-object v0

    .line 3
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string v0, "Unsupport"

    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public query(Ljava/lang/Class;Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;)Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">;",
            "Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;",
            ")",
            "Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;"
        }
    .end annotation

    .line 4
    const-class v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    if-eq p1, v0, :cond_1

    const-class v0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    if-ne p1, v0, :cond_0

    goto :goto_0

    .line 5
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Unsupport"

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 6
    :cond_1
    :goto_0
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;

    invoke-direct {v0, p1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;-><init>(Ljava/lang/Class;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    invoke-virtual {v0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;->setSimpleOnlinePlaylist(Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylist;)Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;

    move-result-object p1

    return-object p1
.end method

.method public query(Ljava/lang/Class;Ljava/util/List;)Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/SimpleOnlinePlaylistItem;",
            ">;)",
            "Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;"
        }
    .end annotation

    .line 7
    const-class v0, Lcom/auraudio/music/smartplayer/online/sony/SonyAudioInfo;

    if-eq p1, v0, :cond_1

    const-class v0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    if-ne p1, v0, :cond_0

    goto :goto_0

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Unsupport"

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 9
    :cond_1
    :goto_0
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;

    invoke-direct {v0, p1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;-><init>(Ljava/lang/Class;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    invoke-virtual {v0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;->setSimpleOnlinePlaylistItem(Ljava/util/List;)Lcom/auraudio/music/smartplayer/mediaprovider/sony/SonyQuery;

    move-result-object p1

    return-object p1
.end method
