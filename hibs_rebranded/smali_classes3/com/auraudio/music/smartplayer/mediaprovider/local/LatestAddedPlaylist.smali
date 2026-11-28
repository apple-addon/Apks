.class public Lcom/auraudio/music/smartplayer/mediaprovider/local/LatestAddedPlaylist;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/local/LatestAddedPlaylist$SortWrapper;
    }
.end annotation


# static fields
.field private static final MAX_RECENT_COUNT:I = 0x7d0

.field public static final MY_NAME:Ljava/lang/String; = "RecentAddFile"

.field private static final TAG:Ljava/lang/String; = "LatestAddedPlaylist"

.field private static currentItemList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation
.end field

.field private static final logger:Lorg/apache/log4j/Logger;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LatestAddedPlaylist;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LatestAddedPlaylist;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    new-instance v0, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LatestAddedPlaylist;->currentItemList:Ljava/util/List;

    .line 15
    .line 16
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

.method public static synthetic a(Lcom/auraudio/music/smartplayer/mediaprovider/local/LatestAddedPlaylist$SortWrapper;Lcom/auraudio/music/smartplayer/mediaprovider/local/LatestAddedPlaylist$SortWrapper;)I
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LatestAddedPlaylist;->lambda$addNewRecentAddFile$2(Lcom/auraudio/music/smartplayer/mediaprovider/local/LatestAddedPlaylist$SortWrapper;Lcom/auraudio/music/smartplayer/mediaprovider/local/LatestAddedPlaylist$SortWrapper;)I

    move-result p0

    return p0
.end method

.method public static addNewRecentAddFile(Ljava/util/List;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_8

    .line 6
    .line 7
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    const/16 v2, 0x7d0

    .line 13
    .line 14
    if-le v0, v2, :cond_0

    .line 15
    .line 16
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/g;

    .line 17
    .line 18
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/g;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-static {p0, v0}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {p0, v1, v2}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    :cond_0
    const-string v0, "RecentAddFile"

    .line 29
    .line 30
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    new-instance v3, Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 37
    .line 38
    .line 39
    const/4 v4, 0x0

    .line 40
    :goto_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->size()I

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    if-ge v4, v5, :cond_4

    .line 45
    .line 46
    invoke-virtual {v0, v4}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getAudioInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    if-eqz v5, :cond_3

    .line 51
    .line 52
    instance-of v6, v5, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 53
    .line 54
    const-wide/16 v7, 0x0

    .line 55
    .line 56
    if-eqz v6, :cond_1

    .line 57
    .line 58
    move-object v6, v5

    .line 59
    check-cast v6, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 60
    .line 61
    iget-object v6, v6, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;->audioItem:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 62
    .line 63
    if-eqz v6, :cond_1

    .line 64
    .line 65
    iget-wide v9, v6, Lcom/auraudio/music/smartplayer/meta/AudioItem;->lastmodified:J

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_1
    move-wide v9, v7

    .line 69
    :goto_1
    cmp-long v6, v9, v7

    .line 70
    .line 71
    if-nez v6, :cond_2

    .line 72
    .line 73
    sget-object v6, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 74
    .line 75
    invoke-virtual {v5, v6}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoBase;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v6

    .line 79
    if-eqz v6, :cond_2

    .line 80
    .line 81
    new-instance v7, Ljava/io/File;

    .line 82
    .line 83
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v6

    .line 87
    invoke-direct {v7, v6}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v7}, Ljava/io/File;->lastModified()J

    .line 91
    .line 92
    .line 93
    move-result-wide v9

    .line 94
    :cond_2
    new-instance v6, Lcom/auraudio/music/smartplayer/mediaprovider/local/LatestAddedPlaylist$SortWrapper;

    .line 95
    .line 96
    invoke-direct {v6, v5, v9, v10}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LatestAddedPlaylist$SortWrapper;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;J)V

    .line 97
    .line 98
    .line 99
    invoke-interface {v3, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    :cond_3
    add-int/lit8 v4, v4, 0x1

    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_4
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 110
    .line 111
    .line 112
    move-result v4

    .line 113
    if-eqz v4, :cond_5

    .line 114
    .line 115
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v4

    .line 119
    check-cast v4, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 120
    .line 121
    new-instance v5, Lcom/auraudio/music/smartplayer/mediaprovider/local/LatestAddedPlaylist$SortWrapper;

    .line 122
    .line 123
    new-instance v6, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 124
    .line 125
    invoke-direct {v6, v4}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 126
    .line 127
    .line 128
    iget-wide v7, v4, Lcom/auraudio/music/smartplayer/meta/AudioItem;->lastmodified:J

    .line 129
    .line 130
    invoke-direct {v5, v6, v7, v8}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LatestAddedPlaylist$SortWrapper;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;J)V

    .line 131
    .line 132
    .line 133
    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    goto :goto_2

    .line 137
    :cond_5
    new-instance p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/h;

    .line 138
    .line 139
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/h;-><init>()V

    .line 140
    .line 141
    .line 142
    invoke-static {v3, p0}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 143
    .line 144
    .line 145
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 146
    .line 147
    .line 148
    move-result p0

    .line 149
    if-le p0, v2, :cond_6

    .line 150
    .line 151
    invoke-interface {v3, v1, v2}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 152
    .line 153
    .line 154
    move-result-object v3

    .line 155
    :cond_6
    new-instance p0, Ljava/util/ArrayList;

    .line 156
    .line 157
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 158
    .line 159
    .line 160
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 165
    .line 166
    .line 167
    move-result v2

    .line 168
    if-eqz v2, :cond_7

    .line 169
    .line 170
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LatestAddedPlaylist$SortWrapper;

    .line 175
    .line 176
    iget-object v2, v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/LatestAddedPlaylist$SortWrapper;->info:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 177
    .line 178
    invoke-interface {p0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    goto :goto_3

    .line 182
    :cond_7
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->clear()V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->addAudioInfoList(Ljava/util/List;)I

    .line 186
    .line 187
    .line 188
    :cond_8
    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/meta/AudioItem;)I
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LatestAddedPlaylist;->lambda$updateRecentAddFile$0(Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/meta/AudioItem;)I

    move-result p0

    return p0
.end method

.method public static synthetic c(Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/meta/AudioItem;)I
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LatestAddedPlaylist;->lambda$addNewRecentAddFile$1(Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/meta/AudioItem;)I

    move-result p0

    return p0
.end method

.method public static handleAudioInfo(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 2

    .line 3
    const-string v0, "RecentAddFile"

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object v0

    .line 4
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    const/4 p0, 0x0

    invoke-virtual {v0, v1, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->insert(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z

    return-void
.end method

.method public static handleAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 2

    .line 1
    const-string v0, "RecentAddFile"

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object v0

    const/4 v1, 0x0

    .line 2
    invoke-virtual {v0, p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->insertOrMove(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z

    return-void
.end method

.method public static handlePlaylistItem(Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;->audioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LatestAddedPlaylist;->handleAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private static synthetic lambda$addNewRecentAddFile$1(Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/meta/AudioItem;)I
    .locals 2

    .line 1
    iget-wide v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->lastmodified:J

    .line 2
    .line 3
    iget-wide p0, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->lastmodified:J

    .line 4
    .line 5
    invoke-static {v0, v1, p0, p1}, Ljava/lang/Long;->compare(JJ)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method private static synthetic lambda$addNewRecentAddFile$2(Lcom/auraudio/music/smartplayer/mediaprovider/local/LatestAddedPlaylist$SortWrapper;Lcom/auraudio/music/smartplayer/mediaprovider/local/LatestAddedPlaylist$SortWrapper;)I
    .locals 2

    .line 1
    iget-wide v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LatestAddedPlaylist$SortWrapper;->timestamp:J

    .line 2
    .line 3
    iget-wide p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LatestAddedPlaylist$SortWrapper;->timestamp:J

    .line 4
    .line 5
    invoke-static {v0, v1, p0, p1}, Ljava/lang/Long;->compare(JJ)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method private static synthetic lambda$updateRecentAddFile$0(Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/meta/AudioItem;)I
    .locals 2

    .line 1
    iget-wide v0, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->lastmodified:J

    .line 2
    .line 3
    iget-wide p0, p0, Lcom/auraudio/music/smartplayer/meta/AudioItem;->lastmodified:J

    .line 4
    .line 5
    invoke-static {v0, v1, p0, p1}, Ljava/lang/Long;->compare(JJ)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static updateRecentAddFile(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/i;

    .line 8
    .line 9
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/i;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-static {p0, v0}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/16 v1, 0x7d0

    .line 20
    .line 21
    if-le v0, v1, :cond_0

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    invoke-interface {p0, v0, v1}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    :cond_0
    const-string v0, "RecentAddFile"

    .line 29
    .line 30
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->clear()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->add(Ljava/util/List;)Z

    .line 38
    .line 39
    .line 40
    :cond_1
    return-void
.end method


# virtual methods
.method public audioList(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;",
            ")",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "RecentAddFile"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->audioList(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public audioOrderList(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;",
            ")",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "RecentAddFile"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->audioOrderList(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
