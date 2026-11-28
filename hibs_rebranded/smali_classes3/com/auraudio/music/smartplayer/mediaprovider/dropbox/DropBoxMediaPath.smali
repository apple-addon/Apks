.class public Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaPath;
.super Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;
.source "SourceFile"


# direct methods
.method public constructor <init>(Lcom/dropbox/core/v2/files/Metadata;)V
    .locals 4

    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v0

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;Ljava/util/Map;)V

    .line 9
    invoke-virtual {p1}, Lcom/dropbox/core/v2/files/Metadata;->getPathLower()Ljava/lang/String;

    move-result-object v0

    .line 10
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->mMetas:Ljava/util/Map;

    const-string v2, "meta_path"

    invoke-interface {v1, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    invoke-virtual {p1}, Lcom/dropbox/core/v2/files/Metadata;->getName()Ljava/lang/String;

    move-result-object v1

    .line 12
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->mMetas:Ljava/util/Map;

    const-string v3, "meta_name"

    invoke-interface {v2, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->getParentPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 14
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->mMetas:Ljava/util/Map;

    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaPath;

    invoke-direct {v2, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaPath;-><init>(Ljava/lang/String;)V

    const-string v0, "meta_parent"

    invoke-interface {v1, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    instance-of v0, p1, Lcom/dropbox/core/v2/files/FolderMetadata;

    const-string v1, "meta_is_directory"

    if-eqz v0, :cond_0

    .line 16
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->mMetas:Ljava/util/Map;

    const/4 v0, 0x2

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 17
    :cond_0
    instance-of p1, p1, Lcom/dropbox/core/v2/files/FileMetadata;

    if-eqz p1, :cond_1

    .line 18
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->mMetas:Ljava/util/Map;

    const/4 v0, 0x1

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 19
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->mMetas:Ljava/util/Map;

    const/4 v0, -0x1

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_0
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v0

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;Ljava/util/Map;)V

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->mMetas:Ljava/util/Map;

    const-string v1, "meta_path"

    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    const-string v0, ""

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 4
    const-string p1, "/"

    goto :goto_0

    .line 5
    :cond_0
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/Util;->getFileName(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 6
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->mMetas:Ljava/util/Map;

    const-string v1, "meta_name"

    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->mMetas:Ljava/util/Map;

    const/4 v0, 0x2

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const-string v1, "meta_is_directory"

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 6
    .line 7
    new-instance v1, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 8
    .line 9
    const-class v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;

    .line 10
    .line 11
    invoke-interface {v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v2, "path"

    .line 20
    .line 21
    invoke-virtual {v0, v2, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-direct {v1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 30
    .line 31
    .line 32
    return-object v1
.end method

.method public downloadUrl()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public equals(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 6
    .line 7
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Ljava/lang/String;

    .line 12
    .line 13
    if-nez v1, :cond_1

    .line 14
    .line 15
    return v0

    .line 16
    :cond_1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    if-nez v2, :cond_2

    .line 21
    .line 22
    return v0

    .line 23
    :cond_2
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    const/4 v4, -0x1

    .line 28
    if-eqz v3, :cond_3

    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->CUE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 35
    .line 36
    if-ne p1, v3, :cond_3

    .line 37
    .line 38
    const-string p1, "."

    .line 39
    .line 40
    invoke-virtual {v1, p1}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    if-eq p1, v4, :cond_3

    .line 45
    .line 46
    new-instance v3, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1, v0, p1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    const-string p1, ".cue"

    .line 59
    .line 60
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    :cond_3
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    const/4 v5, 0x1

    .line 76
    add-int/2addr v3, v5

    .line 77
    if-lt p1, v3, :cond_4

    .line 78
    .line 79
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    add-int/2addr v3, v5

    .line 88
    invoke-virtual {v1, p1, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    goto :goto_0

    .line 93
    :cond_4
    const-string p1, "a"

    .line 94
    .line 95
    :goto_0
    const-string v3, "?locale="

    .line 96
    .line 97
    invoke-virtual {v1, v3}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    if-eq v3, v4, :cond_5

    .line 102
    .line 103
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 104
    .line 105
    .line 106
    move-result v4

    .line 107
    if-le v4, v3, :cond_5

    .line 108
    .line 109
    invoke-virtual {v1, v0, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    goto :goto_1

    .line 114
    :cond_5
    const-string v3, ""

    .line 115
    .line 116
    :goto_1
    const-string v4, "/"

    .line 117
    .line 118
    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result p1

    .line 122
    if-eqz p1, :cond_6

    .line 123
    .line 124
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 125
    .line 126
    .line 127
    move-result p1

    .line 128
    if-nez p1, :cond_7

    .line 129
    .line 130
    :cond_6
    invoke-virtual {v3, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 131
    .line 132
    .line 133
    move-result p1

    .line 134
    if-eqz p1, :cond_8

    .line 135
    .line 136
    :cond_7
    return v5

    .line 137
    :cond_8
    return v0
.end method

.method public parent()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "/"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, -0x1

    .line 12
    if-eq v1, v2, :cond_0

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-virtual {v0, v2, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    :cond_0
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaPath;

    .line 20
    .line 21
    invoke-direct {v1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaPath;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    return-object v1
.end method
