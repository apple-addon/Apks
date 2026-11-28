.class public Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;
.super Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;
    .locals 0

    .line 1
    const/4 p1, 0x0

    return-object p1
.end method

.method public getMeta(Ljava/lang/String;)Ljava/lang/Object;
    .locals 0

    .line 2
    const/4 p1, 0x0

    return-object p1
.end method

.method public meta(I)Ljava/lang/Object;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method
