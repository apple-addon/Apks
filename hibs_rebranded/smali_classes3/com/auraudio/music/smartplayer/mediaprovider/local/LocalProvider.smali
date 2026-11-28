.class public Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;
.super Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider$LocalExplorerFeature;,
        Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider$MyId;
    }
.end annotation


# static fields
.field public static final MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

.field private static final MY_NAME:Ljava/lang/String; = "LocalProvider"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider$MyId;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider$MyId;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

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
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider$LocalExplorerFeature;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider$LocalExplorerFeature;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;)V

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
.method public delete(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">;)",
            "Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;"
        }
    .end annotation

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 2
    .line 3
    if-eq p1, v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 6
    .line 7
    if-eq p1, v0, :cond_1

    .line 8
    .line 9
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;

    .line 10
    .line 11
    if-eq p1, v0, :cond_1

    .line 12
    .line 13
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 14
    .line 15
    if-eq p1, v0, :cond_1

    .line 16
    .line 17
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;

    .line 18
    .line 19
    if-ne p1, v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v0, Ljava/security/InvalidParameterException;

    .line 23
    .line 24
    new-instance v1, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 27
    .line 28
    .line 29
    const-string v2, "wtf?! delete, clz : "

    .line 30
    .line 31
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string p1, " not supported."

    .line 38
    .line 39
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-direct {v0, p1}, Ljava/security/InvalidParameterException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw v0

    .line 50
    :cond_1
    :goto_0
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDelete;

    .line 51
    .line 52
    invoke-direct {v0, p1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDelete;-><init>(Ljava/lang/Class;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    .line 53
    .line 54
    .line 55
    return-object v0
.end method

.method public displayName()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "LocalProvider"

    .line 2
    .line 3
    return-object v0
.end method

.method public myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 2
    .line 3
    return-object v0
.end method

.method public query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;
    .locals 3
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
    if-eq p1, v0, :cond_5

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 6
    .line 7
    if-eq p1, v0, :cond_5

    .line 8
    .line 9
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;

    .line 10
    .line 11
    if-eq p1, v0, :cond_5

    .line 12
    .line 13
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 14
    .line 15
    if-eq p1, v0, :cond_5

    .line 16
    .line 17
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;

    .line 18
    .line 19
    if-ne p1, v0, :cond_0

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 23
    .line 24
    if-eq p1, v0, :cond_4

    .line 25
    .line 26
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 27
    .line 28
    if-ne p1, v0, :cond_1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 32
    .line 33
    if-ne p1, v0, :cond_2

    .line 34
    .line 35
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistQuery;

    .line 36
    .line 37
    invoke-direct {v0, p1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistQuery;-><init>(Ljava/lang/Class;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    .line 38
    .line 39
    .line 40
    return-object v0

    .line 41
    :cond_2
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 42
    .line 43
    if-ne p1, v0, :cond_3

    .line 44
    .line 45
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQuery;

    .line 46
    .line 47
    invoke-direct {v0, p1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/PlaylistItemQuery;-><init>(Ljava/lang/Class;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    .line 48
    .line 49
    .line 50
    return-object v0

    .line 51
    :cond_3
    new-instance v0, Ljava/security/InvalidParameterException;

    .line 52
    .line 53
    new-instance v1, Ljava/lang/StringBuilder;

    .line 54
    .line 55
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 56
    .line 57
    .line 58
    const-string v2, "wtf?! query, clz : "

    .line 59
    .line 60
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const-string p1, " not supported."

    .line 67
    .line 68
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-direct {v0, p1}, Ljava/security/InvalidParameterException;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    throw v0

    .line 79
    :cond_4
    :goto_0
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;

    .line 80
    .line 81
    invoke-direct {v0, p1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQuery;-><init>(Ljava/lang/Class;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    .line 82
    .line 83
    .line 84
    return-object v0

    .line 85
    :cond_5
    :goto_1
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;

    .line 86
    .line 87
    invoke-direct {v0, p1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;-><init>(Ljava/lang/Class;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    .line 88
    .line 89
    .line 90
    return-object v0
.end method
