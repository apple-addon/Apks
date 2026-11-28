.class public Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkProvider;
.super Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkProvider$HibyLinkExplorerFeature;,
        Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkProvider$MyId;
    }
.end annotation


# static fields
.field public static final MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

.field private static final MY_NAME:Ljava/lang/String; = "HibyLinkProvider"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkProvider$MyId;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkProvider$MyId;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkProvider$HibyLinkExplorerFeature;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkProvider$HibyLinkExplorerFeature;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkProvider;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;->addFeature(Lcom/auraudio/music/smartplayer/mediaprovider/Feature;)V

    .line 10
    .line 11
    .line 12
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider$State;->Connected:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider$State;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;->mState:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider$State;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public displayName()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "HibyLinkProvider"

    .line 2
    .line 3
    return-object v0
.end method

.method public myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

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

    .line 2
    .line 3
    if-eq p1, v0, :cond_3

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 6
    .line 7
    if-eq p1, v0, :cond_3

    .line 8
    .line 9
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 10
    .line 11
    if-eq p1, v0, :cond_3

    .line 12
    .line 13
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 14
    .line 15
    if-eq p1, v0, :cond_3

    .line 16
    .line 17
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;

    .line 18
    .line 19
    if-eq p1, v0, :cond_3

    .line 20
    .line 21
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 22
    .line 23
    if-ne p1, v0, :cond_0

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_0
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 27
    .line 28
    if-eq p1, v0, :cond_2

    .line 29
    .line 30
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyLinkAudioInfo;

    .line 31
    .line 32
    if-ne p1, v0, :cond_1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 36
    .line 37
    const-string v0, "wtf?!"

    .line 38
    .line 39
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw p1

    .line 43
    :cond_2
    :goto_0
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQuery;

    .line 44
    .line 45
    invoke-direct {v0, p1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkDirectoryQuery;-><init>(Ljava/lang/Class;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    .line 46
    .line 47
    .line 48
    return-object v0

    .line 49
    :cond_3
    :goto_1
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQuery;

    .line 50
    .line 51
    invoke-direct {v0, p1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQuery;-><init>(Ljava/lang/Class;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    .line 52
    .line 53
    .line 54
    return-object v0
.end method
