.class public Lcom/hiby/music/smartlink/service/MediaCtrlService;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final TAG:Ljava/lang/String; = "MediaCtrlService"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static addToPlaylist(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I
    .locals 8

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lcom/hiby/music/smartlink/service/BaseService;->checkHibyLinkPlaylistName(Ljava/lang/String;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const/4 v2, -0x1

    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->create(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    return v2

    .line 24
    :cond_0
    invoke-virtual {p0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    const-string v3, ".cue"

    .line 29
    .line 30
    invoke-virtual {p1, v3}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    const/4 v3, 0x0

    .line 35
    if-nez p1, :cond_5

    .line 36
    .line 37
    invoke-virtual {p0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    const-string v4, ".iso"

    .line 42
    .line 43
    invoke-virtual {p1, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-eqz p1, :cond_1

    .line 48
    .line 49
    goto :goto_3

    .line 50
    :cond_1
    const-string p1, "1#0@[05]"

    .line 51
    .line 52
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    if-nez p1, :cond_3

    .line 57
    .line 58
    const-string p1, "1#0@[03]"

    .line 59
    .line 60
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    if-nez p1, :cond_3

    .line 65
    .line 66
    const-string p1, "1#0@[04]"

    .line 67
    .line 68
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    if-eqz p1, :cond_2

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_2
    invoke-static {p0}, Lcom/hiby/music/smartlink/service/BaseService;->checkHibyLinkSonglist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    if-eqz p0, :cond_8

    .line 80
    .line 81
    invoke-static {p2, p0}, Lcom/hiby/music/smartlink/service/MediaCtrlService;->uuid2AudioInfo([Ljava/lang/String;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Ljava/util/List;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    goto :goto_6

    .line 86
    :cond_3
    :goto_0
    array-length p0, p2

    .line 87
    const/4 p1, 0x0

    .line 88
    :goto_1
    if-ge p1, p0, :cond_8

    .line 89
    .line 90
    aget-object v4, p2, p1

    .line 91
    .line 92
    invoke-static {v4}, Lcom/hiby/music/smartlink/service/BaseService;->checkHibyLinkSonglist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    const/4 v5, 0x0

    .line 97
    :goto_2
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 98
    .line 99
    .line 100
    move-result v6

    .line 101
    if-ge v5, v6, :cond_4

    .line 102
    .line 103
    invoke-virtual {v4, v5}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 104
    .line 105
    .line 106
    move-result-object v6

    .line 107
    check-cast v6, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 108
    .line 109
    invoke-interface {v0, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    add-int/lit8 v5, v5, 0x1

    .line 113
    .line 114
    goto :goto_2

    .line 115
    :cond_4
    add-int/lit8 p1, p1, 0x1

    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_5
    :goto_3
    const/16 p1, 0x9

    .line 119
    .line 120
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 121
    .line 122
    .line 123
    move-result v4

    .line 124
    invoke-virtual {p0, p1, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    const-string p1, "\\"

    .line 129
    .line 130
    const-string v4, "/"

    .line 131
    .line 132
    invoke-virtual {p0, p1, v4}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    invoke-static {p0}, Lcom/hiby/music/smartlink/service/MediaListService;->getMediaList(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    array-length p1, p2

    .line 141
    const/4 v4, 0x0

    .line 142
    :goto_4
    if-ge v4, p1, :cond_8

    .line 143
    .line 144
    aget-object v5, p2, v4

    .line 145
    .line 146
    const/4 v6, 0x0

    .line 147
    :goto_5
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 148
    .line 149
    .line 150
    move-result v7

    .line 151
    if-ge v6, v7, :cond_7

    .line 152
    .line 153
    invoke-virtual {p0, v6}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 154
    .line 155
    .line 156
    move-result-object v7

    .line 157
    check-cast v7, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 158
    .line 159
    if-eqz v7, :cond_6

    .line 160
    .line 161
    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v7

    .line 165
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v7

    .line 169
    if-eqz v7, :cond_6

    .line 170
    .line 171
    invoke-virtual {p0, v6}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 172
    .line 173
    .line 174
    move-result-object v7

    .line 175
    check-cast v7, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 176
    .line 177
    invoke-interface {v0, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    :cond_6
    add-int/lit8 v6, v6, 0x1

    .line 181
    .line 182
    goto :goto_5

    .line 183
    :cond_7
    add-int/lit8 v4, v4, 0x1

    .line 184
    .line 185
    goto :goto_4

    .line 186
    :cond_8
    :goto_6
    if-eqz v0, :cond_9

    .line 187
    .line 188
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 189
    .line 190
    .line 191
    move-result p0

    .line 192
    if-lez p0, :cond_9

    .line 193
    .line 194
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->addAudioInfoList(Ljava/util/List;)I

    .line 195
    .line 196
    .line 197
    move-result v2

    .line 198
    :cond_9
    return v2
.end method

.method public static createPlaylist(Ljava/lang/String;)I
    .locals 1

    .line 1
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x2

    .line 8
    return p0

    .line 9
    :cond_0
    const-string v0, "2#1@[02]"

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    const/16 v0, 0x8

    .line 18
    .line 19
    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    :cond_1
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    const/4 p0, 0x3

    .line 30
    return p0

    .line 31
    :cond_2
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->create(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    if-nez p0, :cond_3

    .line 36
    .line 37
    const/4 p0, 0x1

    .line 38
    return p0

    .line 39
    :cond_3
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->save()V

    .line 40
    .line 41
    .line 42
    const/4 p0, 0x0

    .line 43
    return p0
.end method

.method public static deletePlaylists([Ljava/lang/String;)I
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_3

    .line 3
    .line 4
    array-length v1, p0

    .line 5
    const/4 v2, 0x1

    .line 6
    if-ge v1, v2, :cond_0

    .line 7
    .line 8
    goto :goto_2

    .line 9
    :cond_0
    array-length v1, p0

    .line 10
    const/4 v2, 0x0

    .line 11
    :goto_0
    if-ge v0, v1, :cond_2

    .line 12
    .line 13
    aget-object v3, p0, v0

    .line 14
    .line 15
    invoke-static {v3}, Lcom/hiby/music/smartlink/service/BaseService;->checkHibyLinkPlaylistName(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    if-nez v3, :cond_1

    .line 24
    .line 25
    const/4 v2, -0x1

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->delete()V

    .line 28
    .line 29
    .line 30
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    return v2

    .line 34
    :cond_3
    :goto_2
    return v0
.end method

.method public static playNext()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->playNext()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, -0x1

    .line 14
    :goto_0
    return v0
.end method

.method public static playPrevious()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->playPrevious()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, -0x1

    .line 14
    :goto_0
    return v0
.end method

.method public static playTrackUuid(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    new-array v0, v0, [I

    .line 3
    .line 4
    invoke-static {p0}, Lcom/hiby/music/smartlink/service/BaseService;->checkHibyLinkFileList(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz p0, :cond_3

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    const/4 v4, -0x1

    .line 17
    if-ge v2, v3, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0, v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    check-cast v3, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 24
    .line 25
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->path()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-eqz v3, :cond_0

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    const/4 v2, -0x1

    .line 40
    :goto_1
    if-gez v2, :cond_2

    .line 41
    .line 42
    return v4

    .line 43
    :cond_2
    invoke-virtual {p0, v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    check-cast p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 48
    .line 49
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 54
    .line 55
    invoke-virtual {p1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    const-string v2, "media_explorer"

    .line 60
    .line 61
    invoke-virtual {p1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;->feature(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/Feature;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/Feature;->func()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 70
    .line 71
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->parent()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    invoke-virtual {p1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->audioList(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->startSync()V

    .line 80
    .line 81
    .line 82
    new-instance p1, Lcom/hiby/music/smartlink/service/MediaCtrlService$2;

    .line 83
    .line 84
    invoke-direct {p1, p2, v0}, Lcom/hiby/music/smartlink/service/MediaCtrlService$2;-><init>(Ljava/lang/String;[I)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 88
    .line 89
    .line 90
    :cond_3
    aget p0, v0, v1

    .line 91
    .line 92
    return p0
.end method

.method public static playUuid(Ljava/lang/String;Ljava/lang/String;)I
    .locals 6

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "playUuid playlist = "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const-string v1, "     playUuid uuid = "

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const-string v1, "MediaCtrlService"

    .line 27
    .line 28
    invoke-static {v1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 29
    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    filled-new-array {v0}, [I

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    const/4 v3, -0x1

    .line 41
    if-nez v2, :cond_b

    .line 42
    .line 43
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-eqz v2, :cond_0

    .line 48
    .line 49
    goto/16 :goto_5

    .line 50
    .line 51
    :cond_0
    const-string v2, "2#0@[06]"

    .line 52
    .line 53
    invoke-virtual {p0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-eqz v2, :cond_5

    .line 58
    .line 59
    const-string v2, "/"

    .line 60
    .line 61
    invoke-virtual {p0, v2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    if-eqz v2, :cond_1

    .line 66
    .line 67
    new-instance v2, Ljava/lang/StringBuilder;

    .line 68
    .line 69
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    add-int/lit8 v4, v4, -0x1

    .line 77
    .line 78
    invoke-virtual {p0, v0, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    const-string p0, "\\"

    .line 86
    .line 87
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    :cond_1
    invoke-static {p0}, Lcom/hiby/music/smartlink/service/BaseService;->checkHibyLinkFileList(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    if-eqz p0, :cond_a

    .line 99
    .line 100
    const/4 v2, 0x0

    .line 101
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 102
    .line 103
    .line 104
    move-result v4

    .line 105
    if-ge v2, v4, :cond_3

    .line 106
    .line 107
    invoke-virtual {p0, v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    check-cast v4, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 112
    .line 113
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->path()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v4

    .line 117
    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v4

    .line 121
    if-eqz v4, :cond_2

    .line 122
    .line 123
    goto :goto_1

    .line 124
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_3
    const/4 v2, -0x1

    .line 128
    :goto_1
    if-gez v2, :cond_4

    .line 129
    .line 130
    return v3

    .line 131
    :cond_4
    invoke-virtual {p0, v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    check-cast p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 136
    .line 137
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    sget-object v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 142
    .line 143
    invoke-virtual {p1, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    const-string v3, "media_explorer"

    .line 148
    .line 149
    invoke-virtual {p1, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;->feature(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/Feature;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/Feature;->func()Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 158
    .line 159
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->parent()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 160
    .line 161
    .line 162
    move-result-object p0

    .line 163
    invoke-virtual {p1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->audioList(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->startSync()V

    .line 168
    .line 169
    .line 170
    new-instance p1, Lcom/hiby/music/smartlink/service/MediaCtrlService$1;

    .line 171
    .line 172
    invoke-direct {p1, v2, v1}, Lcom/hiby/music/smartlink/service/MediaCtrlService$1;-><init>(I[I)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 176
    .line 177
    .line 178
    goto :goto_4

    .line 179
    :cond_5
    invoke-static {p0}, Lcom/hiby/music/smartlink/service/BaseService;->checkHibyLinkSonglist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 180
    .line 181
    .line 182
    move-result-object p0

    .line 183
    if-nez p0, :cond_6

    .line 184
    .line 185
    aget p0, v1, v0

    .line 186
    .line 187
    return p0

    .line 188
    :cond_6
    const/4 v2, 0x0

    .line 189
    const/4 v3, 0x0

    .line 190
    :goto_2
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 191
    .line 192
    .line 193
    move-result v4

    .line 194
    if-ge v3, v4, :cond_a

    .line 195
    .line 196
    invoke-virtual {p0, v3}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 197
    .line 198
    .line 199
    move-result-object v4

    .line 200
    instance-of v5, v4, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 201
    .line 202
    if-eqz v5, :cond_7

    .line 203
    .line 204
    move-object v2, v4

    .line 205
    check-cast v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 206
    .line 207
    goto :goto_3

    .line 208
    :cond_7
    instance-of v5, v4, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 209
    .line 210
    if-eqz v5, :cond_8

    .line 211
    .line 212
    move-object v2, v4

    .line 213
    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 214
    .line 215
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;->audioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 216
    .line 217
    .line 218
    move-result-object v2

    .line 219
    :cond_8
    :goto_3
    if-eqz v2, :cond_9

    .line 220
    .line 221
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v5

    .line 225
    invoke-virtual {p1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 226
    .line 227
    .line 228
    move-result v5

    .line 229
    if-eqz v5, :cond_9

    .line 230
    .line 231
    invoke-interface {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;->play()V

    .line 232
    .line 233
    .line 234
    aput v0, v1, v0

    .line 235
    .line 236
    goto :goto_4

    .line 237
    :cond_9
    add-int/lit8 v3, v3, 0x1

    .line 238
    .line 239
    goto :goto_2

    .line 240
    :cond_a
    :goto_4
    aget p0, v1, v0

    .line 241
    .line 242
    return p0

    .line 243
    :cond_b
    :goto_5
    return v3
.end method

.method private static playlistFilePath(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    const-string v0, "[pathbase]"

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_2

    .line 16
    .line 17
    const-string v0, "/"

    .line 18
    .line 19
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    move-object p0, v1

    .line 27
    :goto_0
    return-object p0

    .line 28
    :cond_2
    :try_start_0
    const-string v0, "fromWhere"

    .line 29
    .line 30
    invoke-static {p0, v0}, Lcom/auraudio/music/smartplayer/utils/Util;->getPropertyInUuid(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-eqz v0, :cond_5

    .line 35
    .line 36
    const-string v2, "CUE,"

    .line 37
    .line 38
    invoke-virtual {v0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-nez v2, :cond_3

    .line 43
    .line 44
    const-string v2, "ISO,"

    .line 45
    .line 46
    invoke-virtual {v0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_5

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :catch_0
    move-exception p0

    .line 54
    goto :goto_3

    .line 55
    :catch_1
    move-exception p0

    .line 56
    goto :goto_3

    .line 57
    :cond_3
    :goto_1
    const-string v0, "[fromWhere="

    .line 58
    .line 59
    invoke-virtual {p0, v0}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    add-int/lit8 v0, v0, 0xb

    .line 64
    .line 65
    const-string v2, "]"

    .line 66
    .line 67
    invoke-virtual {p0, v2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    if-nez v2, :cond_4

    .line 72
    .line 73
    return-object v1

    .line 74
    :cond_4
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    add-int/lit8 v2, v2, -0x1

    .line 79
    .line 80
    invoke-virtual {p0, v0, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    const/16 v0, 0x2c

    .line 85
    .line 86
    invoke-virtual {p0, v0}, Ljava/lang/String;->indexOf(I)I

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    add-int/lit8 v0, v0, 0x1

    .line 91
    .line 92
    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    return-object p0

    .line 97
    :cond_5
    const-string v0, "[pathbase][uri="

    .line 98
    .line 99
    const-string v2, "][index="

    .line 100
    .line 101
    invoke-virtual {p0, v2}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    if-eqz v0, :cond_7

    .line 110
    .line 111
    const/16 v0, 0xf

    .line 112
    .line 113
    if-ge v2, v0, :cond_6

    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_6
    invoke-virtual {p0, v0, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 120
    return-object p0

    .line 121
    :cond_7
    :goto_2
    return-object v1

    .line 122
    :goto_3
    const-string v0, "MediaCtrlService"

    .line 123
    .line 124
    const-string v2, "Invalid file UUID in playlist request"

    .line 125
    .line 126
    invoke-static {v0, v2, p0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 127
    .line 128
    .line 129
    return-object v1
.end method

.method public static removeFromPlaylist(Ljava/lang/String;[Ljava/lang/String;Z)I
    .locals 8

    .line 1
    invoke-static {p0}, Lcom/hiby/music/smartlink/service/BaseService;->checkHibyLinkPlaylistName(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    return v1

    .line 13
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-static {p0}, Lcom/hiby/music/smartlink/service/BaseService;->checkHibyLinkSonglist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    if-eqz p0, :cond_7

    .line 23
    .line 24
    array-length v2, p1

    .line 25
    const/4 v3, 0x0

    .line 26
    :goto_0
    if-ge v3, v2, :cond_5

    .line 27
    .line 28
    aget-object v4, p1, v3

    .line 29
    .line 30
    const/4 v5, 0x0

    .line 31
    :goto_1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 32
    .line 33
    .line 34
    move-result v6

    .line 35
    if-ge v5, v6, :cond_4

    .line 36
    .line 37
    invoke-virtual {p0, v5}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 38
    .line 39
    .line 40
    move-result-object v6

    .line 41
    if-eqz v6, :cond_1

    .line 42
    .line 43
    instance-of v7, v6, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 44
    .line 45
    if-eqz v7, :cond_1

    .line 46
    .line 47
    check-cast v6, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 48
    .line 49
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v6

    .line 53
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 54
    .line 55
    .line 56
    move-result v7

    .line 57
    if-nez v7, :cond_3

    .line 58
    .line 59
    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v6

    .line 63
    if-eqz v6, :cond_3

    .line 64
    .line 65
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_1
    if-eqz v6, :cond_2

    .line 74
    .line 75
    instance-of v7, v6, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 76
    .line 77
    if-eqz v7, :cond_2

    .line 78
    .line 79
    check-cast v6, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 80
    .line 81
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;->audioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 82
    .line 83
    .line 84
    move-result-object v6

    .line 85
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v6

    .line 89
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 90
    .line 91
    .line 92
    move-result v7

    .line 93
    if-nez v7, :cond_3

    .line 94
    .line 95
    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v6

    .line 99
    if-eqz v6, :cond_3

    .line 100
    .line 101
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 102
    .line 103
    .line 104
    move-result-object v4

    .line 105
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    goto :goto_2

    .line 109
    :cond_2
    if-eqz v6, :cond_3

    .line 110
    .line 111
    instance-of v7, v6, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 112
    .line 113
    if-eqz v7, :cond_3

    .line 114
    .line 115
    check-cast v6, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 116
    .line 117
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->isDirectory()Z

    .line 118
    .line 119
    .line 120
    move-result v7

    .line 121
    if-nez v7, :cond_3

    .line 122
    .line 123
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->path()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v6

    .line 127
    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v6

    .line 131
    if-eqz v6, :cond_3

    .line 132
    .line 133
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 134
    .line 135
    .line 136
    move-result-object v4

    .line 137
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    goto :goto_2

    .line 141
    :cond_3
    add-int/lit8 v5, v5, 0x1

    .line 142
    .line 143
    goto :goto_1

    .line 144
    :cond_4
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 145
    .line 146
    goto :goto_0

    .line 147
    :cond_5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 148
    .line 149
    .line 150
    move-result p1

    .line 151
    if-lez p1, :cond_7

    .line 152
    .line 153
    if-eqz p2, :cond_6

    .line 154
    .line 155
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->deleteAllByIndex(Ljava/util/List;)I

    .line 156
    .line 157
    .line 158
    goto :goto_3

    .line 159
    :cond_6
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeAllByIndex(Ljava/util/List;)I

    .line 160
    .line 161
    .line 162
    :goto_3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 163
    .line 164
    .line 165
    move-result v1

    .line 166
    :cond_7
    return v1
.end method

.method public static renamePlaylist(Ljava/lang/String;Ljava/lang/String;)I
    .locals 1

    .line 1
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_3

    .line 6
    .line 7
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-static {p0}, Lcom/hiby/music/smartlink/service/BaseService;->checkHibyLinkPlaylistName(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    if-nez p0, :cond_1

    .line 23
    .line 24
    const/4 p0, 0x4

    .line 25
    return p0

    .line 26
    :cond_1
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    if-eqz v0, :cond_2

    .line 31
    .line 32
    const/4 p0, 0x3

    .line 33
    return p0

    .line 34
    :cond_2
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->rename(Ljava/lang/String;)Z

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    xor-int/lit8 p0, p0, 0x1

    .line 39
    .line 40
    return p0

    .line 41
    :cond_3
    :goto_0
    const/4 p0, 0x2

    .line 42
    return p0
.end method

.method private static resolvePlaylistFile(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;Ljava/lang/String;J)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
    .locals 10

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p0, :cond_8

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->myResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    goto/16 :goto_3

    .line 15
    .line 16
    :cond_0
    new-instance v1, Ljava/util/concurrent/CountDownLatch;

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    invoke-direct {v1, v2}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 20
    .line 21
    .line 22
    new-instance v3, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 23
    .line 24
    invoke-direct {v3}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    .line 25
    .line 26
    .line 27
    new-instance v4, Lcom/hiby/music/smartlink/service/MediaCtrlService$3;

    .line 28
    .line 29
    invoke-direct {v4, p0, v1, v3}, Lcom/hiby/music/smartlink/service/MediaCtrlService$3;-><init>(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/concurrent/CountDownLatch;Ljava/util/concurrent/atomic/AtomicBoolean;)V

    .line 30
    .line 31
    .line 32
    :try_start_0
    invoke-virtual {p0, v4}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 33
    .line 34
    .line 35
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 36
    .line 37
    .line 38
    move-result-wide v5

    .line 39
    add-long/2addr v5, p2

    .line 40
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->myResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->ready()Z

    .line 45
    .line 46
    .line 47
    move-result p2

    .line 48
    if-nez p2, :cond_2

    .line 49
    .line 50
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    if-nez p2, :cond_2

    .line 55
    .line 56
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 57
    .line 58
    .line 59
    move-result-wide p2

    .line 60
    sub-long p2, v5, p2

    .line 61
    .line 62
    const-wide/16 v7, 0x0

    .line 63
    .line 64
    cmp-long v9, p2, v7

    .line 65
    .line 66
    if-gtz v9, :cond_1

    .line 67
    .line 68
    const-string p1, "MediaCtrlService"

    .line 69
    .line 70
    const-string p2, "Timed out resolving file for playlist"

    .line 71
    .line 72
    invoke-static {p1, p2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 73
    .line 74
    .line 75
    invoke-virtual {p0, v4}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 76
    .line 77
    .line 78
    return-object v0

    .line 79
    :catchall_0
    move-exception p1

    .line 80
    goto :goto_2

    .line 81
    :cond_1
    const-wide/16 v7, 0x64

    .line 82
    .line 83
    :try_start_1
    invoke-static {p2, p3, v7, v8}, Ljava/lang/Math;->min(JJ)J

    .line 84
    .line 85
    .line 86
    move-result-wide p2

    .line 87
    sget-object v7, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 88
    .line 89
    invoke-virtual {v1, p2, p3, v7}, Ljava/util/concurrent/CountDownLatch;->await(JLjava/util/concurrent/TimeUnit;)Z

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_2
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 94
    .line 95
    .line 96
    move-result p2
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 97
    if-eqz p2, :cond_3

    .line 98
    .line 99
    invoke-virtual {p0, v4}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 100
    .line 101
    .line 102
    return-object v0

    .line 103
    :cond_3
    :try_start_2
    const-string p2, "[pathbase]"

    .line 104
    .line 105
    invoke-virtual {p1, p2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 106
    .line 107
    .line 108
    move-result p2

    .line 109
    const/4 p3, 0x0

    .line 110
    if-eqz p2, :cond_6

    .line 111
    .line 112
    :goto_1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 113
    .line 114
    .line 115
    move-result p2

    .line 116
    if-ge p3, p2, :cond_5

    .line 117
    .line 118
    invoke-virtual {p0, p3}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 119
    .line 120
    .line 121
    move-result-object p2

    .line 122
    check-cast p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 123
    .line 124
    if-eqz p2, :cond_4

    .line 125
    .line 126
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v1
    :try_end_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 134
    if-eqz v1, :cond_4

    .line 135
    .line 136
    invoke-virtual {p0, v4}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 137
    .line 138
    .line 139
    return-object p2

    .line 140
    :cond_4
    add-int/lit8 p3, p3, 0x1

    .line 141
    .line 142
    goto :goto_1

    .line 143
    :cond_5
    invoke-virtual {p0, v4}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 144
    .line 145
    .line 146
    return-object v0

    .line 147
    :cond_6
    :try_start_3
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 148
    .line 149
    .line 150
    move-result p1

    .line 151
    if-ne p1, v2, :cond_7

    .line 152
    .line 153
    invoke-virtual {p0, p3}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
    :try_end_3
    .catch Ljava/lang/InterruptedException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 158
    .line 159
    move-object v0, p1

    .line 160
    :cond_7
    invoke-virtual {p0, v4}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 161
    .line 162
    .line 163
    return-object v0

    .line 164
    :catch_0
    :try_start_4
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    invoke-virtual {p1}, Ljava/lang/Thread;->interrupt()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 169
    .line 170
    .line 171
    invoke-virtual {p0, v4}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 172
    .line 173
    .line 174
    return-object v0

    .line 175
    :goto_2
    invoke-virtual {p0, v4}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 176
    .line 177
    .line 178
    throw p1

    .line 179
    :cond_8
    :goto_3
    return-object v0
.end method

.method public static setPlayMode(I)I
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p0, v0, :cond_3

    .line 3
    .line 4
    const/4 v1, 0x2

    .line 5
    if-eq p0, v1, :cond_2

    .line 6
    .line 7
    const/4 v1, 0x3

    .line 8
    if-eq p0, v1, :cond_1

    .line 9
    .line 10
    const/4 v1, 0x4

    .line 11
    if-eq p0, v1, :cond_0

    .line 12
    .line 13
    sget-object p0, Lcom/auraudio/music/smartplayer/meta/PlayMode;->ORDER:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/PlayMode;->RANDOM:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 17
    .line 18
    :goto_0
    move-object v2, v0

    .line 19
    move v0, p0

    .line 20
    move-object p0, v2

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/PlayMode;->SINGLE:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_2
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/PlayMode;->LIST_LOOP:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_3
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/PlayMode;->ORDER:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :goto_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1, p0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->setPlayMode(Lcom/auraudio/music/smartplayer/meta/PlayMode;)V

    .line 36
    .line 37
    .line 38
    return v0
.end method

.method public static setPlayState(I)I
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p0, v0, :cond_2

    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    if-eq p0, v0, :cond_1

    .line 6
    .line 7
    const/4 v0, 0x3

    .line 8
    if-eq p0, v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->stop()V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const/4 v1, 0x0

    .line 24
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->playOrPause(Z)Z

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->playOrPause(Z)Z

    .line 33
    .line 34
    .line 35
    :goto_0
    return p0
.end method

.method public static setProgress(J)I
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0, p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->seek(J)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p0, -0x1

    .line 14
    :goto_0
    return p0
.end method

.method public static setVolume(I)I
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p0}, Lcom/hiby/music/smartlink/tools/AudioTools;->setCurMusicVolume(Landroid/content/Context;I)I

    .line 6
    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method private static uuid2AudioInfo([Ljava/lang/String;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Ljava/util/List;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;",
            ")",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    array-length v1, p0

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    :goto_0
    if-ge v3, v1, :cond_8

    .line 10
    .line 11
    aget-object v4, p0, v3

    .line 12
    .line 13
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 14
    .line 15
    .line 16
    move-result v5

    .line 17
    if-eqz v5, :cond_0

    .line 18
    .line 19
    goto/16 :goto_4

    .line 20
    .line 21
    :cond_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 22
    .line 23
    .line 24
    move-result-object v5

    .line 25
    invoke-virtual {v5}, Ljava/lang/Thread;->isInterrupted()Z

    .line 26
    .line 27
    .line 28
    move-result v5

    .line 29
    if-eqz v5, :cond_1

    .line 30
    .line 31
    new-instance p0, Ljava/util/ArrayList;

    .line 32
    .line 33
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 34
    .line 35
    .line 36
    return-object p0

    .line 37
    :cond_1
    const/4 v5, 0x0

    .line 38
    :goto_1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 39
    .line 40
    .line 41
    move-result v6

    .line 42
    if-ge v5, v6, :cond_7

    .line 43
    .line 44
    invoke-virtual {p1, v5}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 45
    .line 46
    .line 47
    move-result-object v6

    .line 48
    instance-of v7, v6, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 49
    .line 50
    if-eqz v7, :cond_2

    .line 51
    .line 52
    check-cast v6, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 53
    .line 54
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v7

    .line 58
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 59
    .line 60
    .line 61
    move-result v8

    .line 62
    if-nez v8, :cond_6

    .line 63
    .line 64
    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v7

    .line 68
    if-eqz v7, :cond_6

    .line 69
    .line 70
    invoke-interface {v0, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    goto/16 :goto_4

    .line 74
    .line 75
    :cond_2
    instance-of v7, v6, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 76
    .line 77
    if-eqz v7, :cond_3

    .line 78
    .line 79
    move-object v7, v6

    .line 80
    check-cast v7, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 81
    .line 82
    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->name()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v7

    .line 86
    invoke-virtual {v4, v7}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 87
    .line 88
    .line 89
    move-result v7

    .line 90
    if-eqz v7, :cond_6

    .line 91
    .line 92
    check-cast v6, Lcom/auraudio/music/smartplayer/mediaprovider/IAudioCollection;

    .line 93
    .line 94
    invoke-interface {v6}, Lcom/auraudio/music/smartplayer/mediaprovider/IAudioCollection;->audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 95
    .line 96
    .line 97
    move-result-object v6

    .line 98
    :try_start_0
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->waitForLoaded()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 99
    .line 100
    .line 101
    goto :goto_2

    .line 102
    :catch_0
    move-exception v7

    .line 103
    invoke-static {v7}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 104
    .line 105
    .line 106
    :goto_2
    const/4 v7, 0x0

    .line 107
    :goto_3
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 108
    .line 109
    .line 110
    move-result v8

    .line 111
    if-ge v7, v8, :cond_6

    .line 112
    .line 113
    invoke-virtual {v6, v7}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 114
    .line 115
    .line 116
    move-result-object v8

    .line 117
    check-cast v8, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 118
    .line 119
    invoke-interface {v0, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    add-int/lit8 v7, v7, 0x1

    .line 123
    .line 124
    goto :goto_3

    .line 125
    :cond_3
    instance-of v7, v6, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 126
    .line 127
    if-eqz v7, :cond_4

    .line 128
    .line 129
    check-cast v6, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 130
    .line 131
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;->audioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 132
    .line 133
    .line 134
    move-result-object v7

    .line 135
    invoke-virtual {v7}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v7

    .line 139
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 140
    .line 141
    .line 142
    move-result v8

    .line 143
    if-nez v8, :cond_6

    .line 144
    .line 145
    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result v7

    .line 149
    if-eqz v7, :cond_6

    .line 150
    .line 151
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;->audioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 152
    .line 153
    .line 154
    move-result-object v4

    .line 155
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    goto :goto_4

    .line 159
    :cond_4
    instance-of v7, v6, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 160
    .line 161
    if-eqz v7, :cond_6

    .line 162
    .line 163
    check-cast v6, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 164
    .line 165
    invoke-static {v4}, Lcom/hiby/music/smartlink/service/MediaCtrlService;->playlistFilePath(Ljava/lang/String;)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v7

    .line 169
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->isDirectory()Z

    .line 170
    .line 171
    .line 172
    move-result v8

    .line 173
    if-nez v8, :cond_6

    .line 174
    .line 175
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 176
    .line 177
    .line 178
    move-result v8

    .line 179
    if-nez v8, :cond_6

    .line 180
    .line 181
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->path()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v8

    .line 185
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result v7

    .line 189
    if-eqz v7, :cond_6

    .line 190
    .line 191
    const-wide/16 v7, 0x1388

    .line 192
    .line 193
    invoke-static {v6, v4, v7, v8}, Lcom/hiby/music/smartlink/service/MediaCtrlService;->resolvePlaylistFile(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;Ljava/lang/String;J)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 194
    .line 195
    .line 196
    move-result-object v4

    .line 197
    if-eqz v4, :cond_5

    .line 198
    .line 199
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    :cond_5
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 203
    .line 204
    .line 205
    move-result-object v4

    .line 206
    invoke-virtual {v4}, Ljava/lang/Thread;->isInterrupted()Z

    .line 207
    .line 208
    .line 209
    move-result v4

    .line 210
    if-eqz v4, :cond_7

    .line 211
    .line 212
    new-instance p0, Ljava/util/ArrayList;

    .line 213
    .line 214
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 215
    .line 216
    .line 217
    return-object p0

    .line 218
    :cond_6
    add-int/lit8 v5, v5, 0x1

    .line 219
    .line 220
    goto/16 :goto_1

    .line 221
    .line 222
    :cond_7
    :goto_4
    add-int/lit8 v3, v3, 0x1

    .line 223
    .line 224
    goto/16 :goto_0

    .line 225
    .line 226
    :cond_8
    return-object v0
.end method
