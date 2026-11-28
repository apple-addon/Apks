.class public Lcom/hiby/music/smartlink/service/MediaListService;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final TAG:Ljava/lang/String; = "MediaListService"

.field private static temTrackAudio:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/hiby/music/smartlink/service/MediaListService;->temTrackAudio:Ljava/util/Map;

    .line 7
    .line 8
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

.method private static checkFileLists(Ljava/util/List;II)[Lcom/hiby/music/smartlink/source/BriefListInfo;
    .locals 13

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Lcom/hiby/music/smartlink/source/BriefListInfo;

    .line 3
    .line 4
    if-eqz p0, :cond_4

    .line 5
    .line 6
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-lt p2, v0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    add-int/lit8 p2, p2, -0x1

    .line 17
    .line 18
    :cond_0
    sub-int v0, p2, p1

    .line 19
    .line 20
    add-int/lit8 v0, v0, 0x1

    .line 21
    .line 22
    new-array v0, v0, [Lcom/hiby/music/smartlink/source/BriefListInfo;

    .line 23
    .line 24
    move v1, p1

    .line 25
    :goto_0
    if-gt v1, p2, :cond_4

    .line 26
    .line 27
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 32
    .line 33
    const-wide/16 v3, 0x0

    .line 34
    .line 35
    if-eqz v2, :cond_3

    .line 36
    .line 37
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->isDirectory()Z

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    if-eqz v5, :cond_1

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    const-wide/16 v3, 0x1

    .line 45
    .line 46
    :goto_1
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->path()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    new-instance v6, Ljava/io/File;

    .line 51
    .line 52
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->path()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-direct {v6, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v6}, Ljava/io/File;->getTotalSpace()J

    .line 60
    .line 61
    .line 62
    move-result-wide v7

    .line 63
    long-to-double v7, v7

    .line 64
    const-wide/high16 v9, 0x41d0000000000000L    # 1.073741824E9

    .line 65
    .line 66
    div-double/2addr v7, v9

    .line 67
    invoke-virtual {v6}, Ljava/io/File;->getFreeSpace()J

    .line 68
    .line 69
    .line 70
    move-result-wide v11

    .line 71
    long-to-double v11, v11

    .line 72
    div-double/2addr v11, v9

    .line 73
    new-instance v2, Ljava/text/DecimalFormat;

    .line 74
    .line 75
    const-string v6, "#.0000"

    .line 76
    .line 77
    invoke-direct {v2, v6}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v2, v11, v12}, Ljava/text/NumberFormat;->format(D)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v6

    .line 84
    const-string v9, "."

    .line 85
    .line 86
    invoke-virtual {v6, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 87
    .line 88
    .line 89
    move-result v9

    .line 90
    if-eqz v9, :cond_2

    .line 91
    .line 92
    new-instance v9, Ljava/lang/StringBuilder;

    .line 93
    .line 94
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 95
    .line 96
    .line 97
    const-string v10, "0"

    .line 98
    .line 99
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v6

    .line 109
    :cond_2
    invoke-virtual {v2, v7, v8}, Ljava/text/NumberFormat;->format(D)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    new-instance v7, Ljava/lang/StringBuilder;

    .line 114
    .line 115
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    const-string v2, "-"

    .line 122
    .line 123
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    new-instance v7, Ljava/lang/StringBuilder;

    .line 131
    .line 132
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    new-instance v6, Ljava/lang/StringBuilder;

    .line 146
    .line 147
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 148
    .line 149
    .line 150
    const-string v7, "File uuid = "

    .line 151
    .line 152
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v6

    .line 162
    const-string v7, "MMMM"

    .line 163
    .line 164
    invoke-static {v7, v6}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 165
    .line 166
    .line 167
    goto :goto_2

    .line 168
    :cond_3
    const-string v5, ""

    .line 169
    .line 170
    move-object v2, v5

    .line 171
    :goto_2
    new-instance v6, Lcom/hiby/music/smartlink/source/BriefListInfo;

    .line 172
    .line 173
    invoke-direct {v6}, Lcom/hiby/music/smartlink/source/BriefListInfo;-><init>()V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v6, v1}, Lcom/hiby/music/smartlink/source/BriefListInfo;->setIndex(I)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v6, v5}, Lcom/hiby/music/smartlink/source/BriefListInfo;->setName(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v6, v3, v4}, Lcom/hiby/music/smartlink/source/BriefListInfo;->setData(J)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v6, v2}, Lcom/hiby/music/smartlink/source/BriefListInfo;->setUuid(Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    sub-int v2, v1, p1

    .line 189
    .line 190
    aput-object v6, v0, v2

    .line 191
    .line 192
    add-int/lit8 v1, v1, 0x1

    .line 193
    .line 194
    goto/16 :goto_0

    .line 195
    .line 196
    :cond_4
    return-object v0
.end method

.method public static checkPlaylistItems(Lcom/auraudio/music/smartplayer/medialist/MediaList;II)[Lcom/hiby/music/smartlink/source/BriefSongInfo;
    .locals 13

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Lcom/hiby/music/smartlink/source/BriefSongInfo;

    .line 3
    .line 4
    if-eqz p0, :cond_6

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x1

    .line 11
    if-lt p2, v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    sub-int/2addr p2, v2

    .line 18
    :cond_0
    sub-int v1, p2, p1

    .line 19
    .line 20
    add-int/2addr v1, v2

    .line 21
    if-gez v1, :cond_1

    .line 22
    .line 23
    return-object v0

    .line 24
    :cond_1
    new-array v0, v1, [Lcom/hiby/music/smartlink/source/BriefSongInfo;

    .line 25
    .line 26
    move v1, p1

    .line 27
    :goto_0
    if-gt v1, p2, :cond_6

    .line 28
    .line 29
    new-instance v12, Lcom/hiby/music/smartlink/source/BriefSongInfo;

    .line 30
    .line 31
    const-wide/16 v9, 0x0

    .line 32
    .line 33
    const/4 v11, 0x0

    .line 34
    const-string v4, "unknown"

    .line 35
    .line 36
    const-string v6, "unknown"

    .line 37
    .line 38
    const-string v7, "unknown"

    .line 39
    .line 40
    const/4 v8, 0x0

    .line 41
    move-object v3, v12

    .line 42
    move v5, v1

    .line 43
    invoke-direct/range {v3 .. v11}, Lcom/hiby/music/smartlink/source/BriefSongInfo;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IJI)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    if-eqz v3, :cond_5

    .line 51
    .line 52
    instance-of v4, v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 53
    .line 54
    if-eqz v4, :cond_2

    .line 55
    .line 56
    check-cast v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_2
    instance-of v4, v3, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 60
    .line 61
    if-eqz v4, :cond_3

    .line 62
    .line 63
    check-cast v3, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 64
    .line 65
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;->audioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    goto :goto_1

    .line 70
    :cond_3
    const/4 v3, 0x0

    .line 71
    :goto_1
    if-eqz v3, :cond_5

    .line 72
    .line 73
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->quality()I

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->isMmqEncoding()I

    .line 78
    .line 79
    .line 80
    move-result v5

    .line 81
    const/16 v6, 0x50

    .line 82
    .line 83
    if-ne v5, v2, :cond_4

    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_4
    add-int/2addr v6, v4

    .line 87
    :goto_2
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    invoke-virtual {v12, v4}, Lcom/hiby/music/smartlink/source/BriefSongInfo;->setUuid(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    invoke-virtual {v12, v4}, Lcom/hiby/music/smartlink/source/BriefSongInfo;->setSongName(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->artist()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v4

    .line 105
    invoke-virtual {v12, v4}, Lcom/hiby/music/smartlink/source/BriefSongInfo;->setArtist(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v12, v6}, Lcom/hiby/music/smartlink/source/BriefSongInfo;->setQuality(I)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->sampleRate()J

    .line 112
    .line 113
    .line 114
    move-result-wide v4

    .line 115
    invoke-virtual {v12, v4, v5}, Lcom/hiby/music/smartlink/source/BriefSongInfo;->setSampleRate(J)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->sampleSize()I

    .line 119
    .line 120
    .line 121
    move-result v3

    .line 122
    invoke-virtual {v12, v3}, Lcom/hiby/music/smartlink/source/BriefSongInfo;->setSampleBits(I)V

    .line 123
    .line 124
    .line 125
    :cond_5
    sub-int v3, v1, p1

    .line 126
    .line 127
    aput-object v12, v0, v3

    .line 128
    .line 129
    add-int/lit8 v1, v1, 0x1

    .line 130
    .line 131
    goto :goto_0

    .line 132
    :cond_6
    return-object v0
.end method

.method private static checkPlaylistLists(Lcom/auraudio/music/smartplayer/medialist/MediaList;II)[Lcom/hiby/music/smartlink/source/BriefListInfo;
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v1, v0, [Lcom/hiby/music/smartlink/source/BriefListInfo;

    .line 3
    .line 4
    if-eqz p0, :cond_8

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-lt p2, v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    add-int/lit8 p2, p2, -0x1

    .line 17
    .line 18
    :cond_0
    sub-int v1, p2, p1

    .line 19
    .line 20
    add-int/lit8 v1, v1, 0x1

    .line 21
    .line 22
    new-array v1, v1, [Lcom/hiby/music/smartlink/source/BriefListInfo;

    .line 23
    .line 24
    move v2, p1

    .line 25
    :goto_0
    if-gt v2, p2, :cond_8

    .line 26
    .line 27
    invoke-virtual {p0, v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    if-eqz v3, :cond_7

    .line 32
    .line 33
    instance-of v4, v3, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 34
    .line 35
    if-eqz v4, :cond_1

    .line 36
    .line 37
    check-cast v3, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 38
    .line 39
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    :goto_1
    move v5, v4

    .line 48
    move-object v4, v3

    .line 49
    goto :goto_3

    .line 50
    :cond_1
    instance-of v4, v3, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 51
    .line 52
    if-eqz v4, :cond_2

    .line 53
    .line 54
    check-cast v3, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 55
    .line 56
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->audioCount()I

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->name()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    goto :goto_1

    .line 65
    :cond_2
    instance-of v4, v3, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;

    .line 66
    .line 67
    if-eqz v4, :cond_3

    .line 68
    .line 69
    check-cast v3, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;

    .line 70
    .line 71
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;->audioCount()I

    .line 72
    .line 73
    .line 74
    move-result v4

    .line 75
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;->name()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    goto :goto_1

    .line 80
    :cond_3
    instance-of v4, v3, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 81
    .line 82
    if-eqz v4, :cond_4

    .line 83
    .line 84
    check-cast v3, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 85
    .line 86
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->audioCount()I

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->name()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    goto :goto_1

    .line 95
    :cond_4
    instance-of v4, v3, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 96
    .line 97
    if-eqz v4, :cond_7

    .line 98
    .line 99
    check-cast v3, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 100
    .line 101
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->isDirectory()Z

    .line 102
    .line 103
    .line 104
    move-result v4

    .line 105
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->path()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v5

    .line 109
    if-eqz v4, :cond_5

    .line 110
    .line 111
    const/4 v4, 0x0

    .line 112
    goto :goto_2

    .line 113
    :cond_5
    invoke-static {}, Lcom/auraudio/music/tools/MmqStateTools;->getInstance()Lcom/auraudio/music/tools/MmqStateTools;

    .line 114
    .line 115
    .line 116
    move-result-object v4

    .line 117
    invoke-virtual {v4, v5}, Lcom/auraudio/music/tools/MmqStateTools;->isMmqForNativeMeta(Ljava/lang/String;)Z

    .line 118
    .line 119
    .line 120
    move-result v4

    .line 121
    if-eqz v4, :cond_6

    .line 122
    .line 123
    const/16 v4, 0x50

    .line 124
    .line 125
    goto :goto_2

    .line 126
    :cond_6
    const/16 v4, 0x51

    .line 127
    .line 128
    :goto_2
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->name()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v5

    .line 132
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->path()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v3

    .line 136
    move v9, v4

    .line 137
    move-object v4, v3

    .line 138
    move-object v3, v5

    .line 139
    move v5, v9

    .line 140
    goto :goto_3

    .line 141
    :cond_7
    const-string v3, ""

    .line 142
    .line 143
    move-object v4, v3

    .line 144
    const/4 v5, 0x0

    .line 145
    :goto_3
    new-instance v6, Lcom/hiby/music/smartlink/source/BriefListInfo;

    .line 146
    .line 147
    invoke-direct {v6}, Lcom/hiby/music/smartlink/source/BriefListInfo;-><init>()V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v6, v2}, Lcom/hiby/music/smartlink/source/BriefListInfo;->setIndex(I)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v6, v3}, Lcom/hiby/music/smartlink/source/BriefListInfo;->setName(Ljava/lang/String;)V

    .line 154
    .line 155
    .line 156
    int-to-long v7, v5

    .line 157
    invoke-virtual {v6, v7, v8}, Lcom/hiby/music/smartlink/source/BriefListInfo;->setData(J)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v6, v4}, Lcom/hiby/music/smartlink/source/BriefListInfo;->setUuid(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    sub-int v3, v2, p1

    .line 164
    .line 165
    aput-object v6, v1, v3

    .line 166
    .line 167
    add-int/lit8 v2, v2, 0x1

    .line 168
    .line 169
    goto/16 :goto_0

    .line 170
    .line 171
    :cond_8
    return-object v1
.end method

.method private static getAudioList(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x1

    .line 6
    new-array v0, v0, [Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    aput-object p0, v0, v1

    .line 10
    .line 11
    aget-object p0, v0, v1

    .line 12
    .line 13
    new-instance v2, Lcom/hiby/music/smartlink/service/MediaListService$2;

    .line 14
    .line 15
    invoke-direct {v2, v0}, Lcom/hiby/music/smartlink/service/MediaListService$2;-><init>([Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 19
    .line 20
    .line 21
    aget-object p0, v0, v1

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-nez p0, :cond_0

    .line 28
    .line 29
    aget-object p0, v0, v1

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->myResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    const/16 v2, 0xa

    .line 36
    .line 37
    invoke-static {p0, v2}, Lcom/hiby/music/smartlink/service/BaseService;->waitFullData(Ljava/util/List;I)V

    .line 38
    .line 39
    .line 40
    :cond_0
    aget-object p0, v0, v1

    .line 41
    .line 42
    return-object p0
.end method

.method private static getFileDetailMetaInfo(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)Lcom/hiby/music/smartlink/source/BriefMetaInfo;
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    if-nez p0, :cond_0

    .line 5
    .line 6
    return-object v2

    .line 7
    :cond_0
    const/4 v3, 0x0

    .line 8
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 9
    .line 10
    .line 11
    move-result v4

    .line 12
    if-ge v3, v4, :cond_2

    .line 13
    .line 14
    invoke-virtual {p0, v3}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    check-cast v4, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 19
    .line 20
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->isDirectory()Z

    .line 21
    .line 22
    .line 23
    move-result v5

    .line 24
    if-nez v5, :cond_1

    .line 25
    .line 26
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->path()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    if-eqz v4, :cond_1

    .line 35
    .line 36
    invoke-virtual {p0, v3}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    check-cast p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    add-int/2addr v3, v0

    .line 44
    goto :goto_0

    .line 45
    :cond_2
    move-object p0, v2

    .line 46
    :goto_1
    if-nez p0, :cond_3

    .line 47
    .line 48
    return-object v2

    .line 49
    :cond_3
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    new-array p1, v0, [Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 54
    .line 55
    aput-object p0, p1, v1

    .line 56
    .line 57
    aget-object p0, p1, v1

    .line 58
    .line 59
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->startSync()V

    .line 60
    .line 61
    .line 62
    aget-object p0, p1, v1

    .line 63
    .line 64
    new-instance v0, Lcom/hiby/music/smartlink/service/MediaListService$1;

    .line 65
    .line 66
    invoke-direct {v0, p1}, Lcom/hiby/music/smartlink/service/MediaListService$1;-><init>([Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 70
    .line 71
    .line 72
    aget-object p0, p1, v1

    .line 73
    .line 74
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 75
    .line 76
    .line 77
    move-result p0

    .line 78
    if-nez p0, :cond_4

    .line 79
    .line 80
    aget-object p0, p1, v1

    .line 81
    .line 82
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->myResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    const/16 v0, 0xa

    .line 87
    .line 88
    invoke-static {p0, v0}, Lcom/hiby/music/smartlink/service/BaseService;->waitFullData(Ljava/util/List;I)V

    .line 89
    .line 90
    .line 91
    :cond_4
    aget-object p0, p1, v1

    .line 92
    .line 93
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 94
    .line 95
    .line 96
    move-result p0

    .line 97
    if-lez p0, :cond_5

    .line 98
    .line 99
    aget-object p0, p1, v1

    .line 100
    .line 101
    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    check-cast p0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 106
    .line 107
    invoke-static {p0}, Lcom/hiby/music/smartlink/service/MediaInfoService;->getAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Lcom/hiby/music/smartlink/source/BriefMetaInfo;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    return-object p0

    .line 112
    :cond_5
    return-object v2
.end method

.method private static getFileTrackInfo(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)[Lcom/hiby/music/smartlink/source/BriefTrackInfo;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    if-ge v2, v3, :cond_2

    .line 12
    .line 13
    invoke-virtual {p0, v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    check-cast v3, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 18
    .line 19
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->isDirectory()Z

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    if-nez v4, :cond_1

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
    if-eqz v3, :cond_1

    .line 34
    .line 35
    invoke-virtual {p0, v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    check-cast p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    move-object p0, v0

    .line 46
    :goto_1
    if-nez p0, :cond_3

    .line 47
    .line 48
    return-object v0

    .line 49
    :cond_3
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-nez v2, :cond_4

    .line 58
    .line 59
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->myResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    const/4 v3, 0x5

    .line 64
    invoke-static {v2, v3}, Lcom/hiby/music/smartlink/service/BaseService;->waitFullData(Ljava/util/List;I)V

    .line 65
    .line 66
    .line 67
    :cond_4
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    if-nez v2, :cond_5

    .line 72
    .line 73
    invoke-static {p0}, Lcom/hiby/music/smartlink/service/MediaListService;->getAudioList(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    :cond_5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 78
    .line 79
    .line 80
    move-result p0

    .line 81
    new-array p0, p0, [Lcom/hiby/music/smartlink/source/BriefTrackInfo;

    .line 82
    .line 83
    :goto_2
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    if-ge v1, v2, :cond_7

    .line 88
    .line 89
    new-instance v2, Lcom/hiby/music/smartlink/source/BriefTrackInfo;

    .line 90
    .line 91
    const-string v3, ""

    .line 92
    .line 93
    invoke-direct {v2, v3, v1, v3}, Lcom/hiby/music/smartlink/source/BriefTrackInfo;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    check-cast v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 101
    .line 102
    if-eqz v3, :cond_6

    .line 103
    .line 104
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    invoke-virtual {v2, v4}, Lcom/hiby/music/smartlink/source/BriefTrackInfo;->setUuid(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    invoke-virtual {v2, v3}, Lcom/hiby/music/smartlink/source/BriefTrackInfo;->setTrackName(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    :cond_6
    aput-object v2, p0, v1

    .line 119
    .line 120
    add-int/lit8 v1, v1, 0x1

    .line 121
    .line 122
    goto :goto_2

    .line 123
    :cond_7
    sget-object v1, Lcom/hiby/music/smartlink/service/MediaListService;->temTrackAudio:Ljava/util/Map;

    .line 124
    .line 125
    invoke-interface {v1, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    return-object p0
.end method

.method public static getMediaList(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 1

    .line 1
    sget-object v0, Lcom/hiby/music/smartlink/service/MediaListService;->temTrackAudio:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 8
    .line 9
    return-object p0
.end method

.method public static getMetaInfo(Ljava/lang/String;Ljava/lang/String;)Lcom/hiby/music/smartlink/source/BriefMetaInfo;
    .locals 3

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, ".cue"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_2

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, ".iso"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-static {p0}, Lcom/hiby/music/smartlink/service/BaseService;->checkHibyLinkSonglist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const-string v1, "2#0@[06]"

    .line 31
    .line 32
    invoke-virtual {p0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    if-eqz p0, :cond_1

    .line 37
    .line 38
    invoke-static {v0, p1}, Lcom/hiby/music/smartlink/service/MediaListService;->getFileDetailMetaInfo(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)Lcom/hiby/music/smartlink/source/BriefMetaInfo;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0

    .line 43
    :cond_1
    invoke-static {v0, p1}, Lcom/hiby/music/smartlink/service/MediaListService;->getPlaylistDetailMetaInfo(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)Lcom/hiby/music/smartlink/source/BriefMetaInfo;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    return-object p0

    .line 48
    :cond_2
    :goto_0
    const/16 v0, 0x9

    .line 49
    .line 50
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    const-string v0, "\\"

    .line 59
    .line 60
    const-string v1, "/"

    .line 61
    .line 62
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    sget-object v0, Lcom/hiby/music/smartlink/service/MediaListService;->temTrackAudio:Ljava/util/Map;

    .line 67
    .line 68
    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    check-cast p0, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 73
    .line 74
    const/4 v0, 0x0

    .line 75
    :goto_1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    if-ge v0, v1, :cond_4

    .line 80
    .line 81
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 86
    .line 87
    if-eqz v1, :cond_3

    .line 88
    .line 89
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v2

    .line 97
    if-eqz v2, :cond_3

    .line 98
    .line 99
    invoke-static {v1}, Lcom/hiby/music/smartlink/service/MediaInfoService;->getAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Lcom/hiby/music/smartlink/source/BriefMetaInfo;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    return-object p0

    .line 104
    :cond_3
    add-int/lit8 v0, v0, 0x1

    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_4
    const/4 p0, 0x0

    .line 108
    return-object p0
.end method

.method public static getPlayLists(Ljava/lang/String;II)[Lcom/hiby/music/smartlink/source/BriefListInfo;
    .locals 3

    .line 1
    const-string v0, "2#0@[06]"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const/4 v1, 0x0

    .line 16
    new-array v1, v1, [Lcom/hiby/music/smartlink/source/BriefListInfo;

    .line 17
    .line 18
    const-string v2, "\\"

    .line 19
    .line 20
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-static {}, Lcom/hiby/music/smartlink/service/BaseService;->getRootFileList()Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-static {p0, p1, p2}, Lcom/hiby/music/smartlink/service/MediaListService;->checkFileLists(Ljava/util/List;II)[Lcom/hiby/music/smartlink/source/BriefListInfo;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-static {p0}, Lcom/hiby/music/smartlink/service/BaseService;->getCache(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    invoke-static {p0}, Lcom/hiby/music/smartlink/service/BaseService;->getCache(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-static {p0, p1, p2}, Lcom/hiby/music/smartlink/service/MediaListService;->checkPlaylistLists(Lcom/auraudio/music/smartplayer/medialist/MediaList;II)[Lcom/hiby/music/smartlink/source/BriefListInfo;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    return-object p0

    .line 50
    :cond_1
    :goto_0
    return-object v1

    .line 51
    :cond_2
    invoke-static {p0}, Lcom/hiby/music/smartlink/service/BaseService;->checkHibyLinkPlaylist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-static {p0, p1, p2}, Lcom/hiby/music/smartlink/service/MediaListService;->checkPlaylistLists(Lcom/auraudio/music/smartplayer/medialist/MediaList;II)[Lcom/hiby/music/smartlink/source/BriefListInfo;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    return-object p0
.end method

.method private static getPlaylistDetailMetaInfo(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)Lcom/hiby/music/smartlink/source/BriefMetaInfo;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    if-ge v1, v2, :cond_3

    .line 11
    .line 12
    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    instance-of v3, v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 19
    .line 20
    if-eqz v3, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 27
    .line 28
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    if-nez v4, :cond_2

    .line 37
    .line 38
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-eqz v3, :cond_2

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    if-eqz v2, :cond_2

    .line 46
    .line 47
    instance-of v2, v2, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 48
    .line 49
    if-eqz v2, :cond_2

    .line 50
    .line 51
    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 56
    .line 57
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;->audioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 66
    .line 67
    .line 68
    move-result v4

    .line 69
    if-nez v4, :cond_2

    .line 70
    .line 71
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    if-eqz v3, :cond_2

    .line 76
    .line 77
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;->audioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    goto :goto_1

    .line 82
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_3
    move-object v2, v0

    .line 86
    :goto_1
    if-nez v2, :cond_4

    .line 87
    .line 88
    return-object v0

    .line 89
    :cond_4
    invoke-static {v2}, Lcom/hiby/music/smartlink/service/MediaInfoService;->getAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Lcom/hiby/music/smartlink/source/BriefMetaInfo;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    return-object p0
.end method

.method public static getPlaylistItems(Ljava/lang/String;II)[Lcom/hiby/music/smartlink/source/BriefSongInfo;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/hiby/music/smartlink/service/BaseService;->checkHibyLinkSonglist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0, p1, p2}, Lcom/hiby/music/smartlink/service/MediaListService;->checkPlaylistItems(Lcom/auraudio/music/smartplayer/medialist/MediaList;II)[Lcom/hiby/music/smartlink/source/BriefSongInfo;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static getPlaylistSize(Ljava/lang/String;)I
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
    return v1

    .line 9
    :cond_0
    const-string v0, "2#0@[06]"

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    const/16 v0, 0x8

    .line 18
    .line 19
    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-string v1, "\\"

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-static {}, Lcom/hiby/music/smartlink/service/BaseService;->getRootFileList()Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    :goto_0
    move v1, p0

    .line 40
    goto :goto_2

    .line 41
    :cond_1
    invoke-static {p0}, Lcom/hiby/music/smartlink/service/BaseService;->dealFileList(Ljava/lang/String;)I

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    goto :goto_0

    .line 46
    :cond_2
    const/4 v0, 0x2

    .line 47
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    const/16 v2, 0x30

    .line 52
    .line 53
    if-ne v0, v2, :cond_3

    .line 54
    .line 55
    invoke-static {p0}, Lcom/hiby/music/smartlink/service/BaseService;->checkHibyLinkPlaylist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    goto :goto_1

    .line 60
    :cond_3
    invoke-static {p0}, Lcom/hiby/music/smartlink/service/BaseService;->checkHibyLinkSonglist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    :goto_1
    if-eqz p0, :cond_4

    .line 65
    .line 66
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    :cond_4
    :goto_2
    return v1
.end method

.method public static getTrackInfoList(Ljava/lang/String;Ljava/lang/String;)[Lcom/hiby/music/smartlink/source/BriefTrackInfo;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/hiby/music/smartlink/service/BaseService;->checkHibyLinkFileList(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0, p1}, Lcom/hiby/music/smartlink/service/MediaListService;->getFileTrackInfo(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)[Lcom/hiby/music/smartlink/source/BriefTrackInfo;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
