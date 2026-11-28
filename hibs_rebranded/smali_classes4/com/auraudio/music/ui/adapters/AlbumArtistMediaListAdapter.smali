.class public Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;
.super Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/widget/SectionIndexer;
.implements Lcom/auraudio/music/tools/LimitListViewLoadImageTool$AbsListViewLimitLoaderImageListener;


# static fields
.field private static final TAG:Ljava/lang/String; = "AlbumArtistMediaListAda"


# instance fields
.field public DBNAME:Ljava/lang/String;

.field private curNum:I

.field private mContext:Landroid/content/Context;

.field private mInflater:Landroid/view/LayoutInflater;

.field private mIsLoadImage:Z

.field private mItems:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;",
            ">;"
        }
    .end annotation
.end field

.field private mOptionClickListener:Landroid/view/View$OnClickListener;

.field private numMap:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private requestBuilder:LI2/f;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/widget/ListView;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->mItems:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->numMap:Ljava/util/HashMap;

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->mIsLoadImage:Z

    .line 20
    .line 21
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->mContext:Landroid/content/Context;

    .line 22
    .line 23
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;->mListView:Landroid/widget/ListView;

    .line 24
    .line 25
    sget-object p2, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->ArtristName:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 26
    .line 27
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->DBNAME:Ljava/lang/String;

    .line 32
    .line 33
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->mInflater:Landroid/view/LayoutInflater;

    .line 38
    .line 39
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->mContext:Landroid/content/Context;

    .line 40
    .line 41
    invoke-static {p1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    const-class p2, Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 46
    .line 47
    invoke-virtual {p1, p2}, LI2/q;->h(Ljava/lang/Class;)LI2/g;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    sget-object p2, LO2/c;->c:LO2/c;

    .line 52
    .line 53
    invoke-virtual {p1, p2}, LI2/f;->l0(LO2/c;)LI2/f;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    new-instance p2, LI5/a;

    .line 58
    .line 59
    invoke-direct {p2}, LI5/a;-><init>()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1, p2}, LI2/f;->u0(Lh3/f;)LI2/f;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->requestBuilder:LI2/f;

    .line 67
    .line 68
    return-void
.end method

.method private changeCheckboxStateWhenSelectMode(ILandroid/widget/CheckBox;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 13
    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const v2, 0x7f0804c4

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, p2, v2}, Lcom/auraudio/music/skinloader/a;->Y(Landroid/view/View;I)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/16 v0, 0x8

    .line 27
    .line 28
    invoke-virtual {p2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 29
    .line 30
    .line 31
    :goto_0
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/BatchModeTool;->checkIsSelected(I)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-eqz p1, :cond_1

    .line 40
    .line 41
    const/4 p1, 0x1

    .line 42
    invoke-virtual {p2, p1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    invoke-virtual {p2, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 47
    .line 48
    .line 49
    :goto_1
    return-void
.end method

.method private checkIsCurrentPlayItem(Landroid/widget/TextView;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    if-eqz p2, :cond_1

    .line 16
    .line 17
    invoke-virtual {p2, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;->contains(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    if-eqz p2, :cond_1

    .line 22
    .line 23
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    invoke-interface {p2}, Lcom/auraudio/music/smartplayer/player/IPlayer;->isPlaying()Z

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    if-eqz p2, :cond_0

    .line 36
    .line 37
    sget-object p2, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PLAYING:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    sget-object p2, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->PAUSE:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    .line 41
    .line 42
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->mContext:Landroid/content/Context;

    .line 43
    .line 44
    const/4 v1, 0x1

    .line 45
    invoke-static {v0, p1, p2, v1}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;Lcom/hiby/music/sdk/MediaPlayer$PlayerState;Z)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_1
    invoke-static {p1}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayNoImg(Landroid/widget/TextView;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method private getArtistNameList(Lcom/auraudio/music/smartplayer/medialist/MediaList;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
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
    const/4 v1, 0x0

    .line 7
    :goto_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-ge v1, v2, :cond_1

    .line 12
    .line 13
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;

    .line 24
    .line 25
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;->name()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    const-string v2, ""

    .line 31
    .line 32
    :goto_1
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    add-int/lit8 v1, v1, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    return-object v0
.end method

.method private updateCover(Landroid/widget/ImageView;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;)V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const v3, 0x7f080491

    .line 12
    .line 13
    .line 14
    if-nez v2, :cond_3

    .line 15
    .line 16
    if-nez p2, :cond_0

    .line 17
    .line 18
    goto/16 :goto_1

    .line 19
    .line 20
    :cond_0
    new-instance v2, Lcom/activeandroid/query/Select;

    .line 21
    .line 22
    invoke-direct {v2}, Lcom/activeandroid/query/Select;-><init>()V

    .line 23
    .line 24
    .line 25
    const-class v4, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 26
    .line 27
    invoke-virtual {v2, v4}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;->name()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v5

    .line 35
    new-array v6, v1, [Ljava/lang/Object;

    .line 36
    .line 37
    aput-object v5, v6, v0

    .line 38
    .line 39
    const-string v5, "AlbumArtist=?"

    .line 40
    .line 41
    invoke-virtual {v2, v5, v6}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    const-string v5, "disk_no,track_no,Ascii_Name ASC"

    .line 46
    .line 47
    invoke-virtual {v2, v5}, Lcom/activeandroid/query/From;->orderBy(Ljava/lang/String;)Lcom/activeandroid/query/From;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v2, v1}, Lcom/activeandroid/query/From;->limit(I)Lcom/activeandroid/query/From;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-virtual {v2}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    const/4 v5, 0x0

    .line 60
    :try_start_0
    new-instance v6, Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;

    .line 61
    .line 62
    invoke-direct {v6}, Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;-><init>()V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;->name()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    iput-object p2, v6, Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;->name:Ljava/lang/String;

    .line 70
    .line 71
    invoke-static {}, La5/a;->c()La5/a;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    invoke-virtual {p2, v6}, La5/a;->f(Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;)Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    if-eqz p2, :cond_1

    .line 80
    .line 81
    new-instance v6, Lcom/activeandroid/query/Select;

    .line 82
    .line 83
    invoke-direct {v6}, Lcom/activeandroid/query/Select;-><init>()V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v6, v4}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    const-string v6, "Path=?"

    .line 91
    .line 92
    new-array v1, v1, [Ljava/lang/Object;

    .line 93
    .line 94
    iget-object p2, p2, Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;->coverAudioPath:Ljava/lang/String;

    .line 95
    .line 96
    aput-object p2, v1, v0

    .line 97
    .line 98
    invoke-virtual {v4, v6, v1}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    invoke-virtual {p2}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 103
    .line 104
    .line 105
    move-result-object p2

    .line 106
    if-eqz p2, :cond_1

    .line 107
    .line 108
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 109
    .line 110
    .line 111
    move-result v1

    .line 112
    if-nez v1, :cond_1

    .line 113
    .line 114
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 115
    .line 116
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    check-cast p2, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 121
    .line 122
    invoke-direct {v1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 123
    .line 124
    .line 125
    move-object v5, v1

    .line 126
    goto :goto_0

    .line 127
    :catchall_0
    move-exception p2

    .line 128
    invoke-static {p2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 129
    .line 130
    .line 131
    :cond_1
    :goto_0
    if-nez v5, :cond_2

    .line 132
    .line 133
    if-eqz v2, :cond_2

    .line 134
    .line 135
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 136
    .line 137
    .line 138
    move-result p2

    .line 139
    if-lez p2, :cond_2

    .line 140
    .line 141
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object p2

    .line 145
    check-cast p2, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 146
    .line 147
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 148
    .line 149
    invoke-direct {v0, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 150
    .line 151
    .line 152
    new-instance p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;

    .line 153
    .line 154
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 159
    .line 160
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    const-wide/16 v4, -0x1

    .line 165
    .line 166
    invoke-direct {p2, v1, v4, v5, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;JLcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfoContainer;->audio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 170
    .line 171
    .line 172
    move-result-object v5

    .line 173
    :cond_2
    new-instance p2, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 174
    .line 175
    invoke-direct {p2, v5}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 176
    .line 177
    .line 178
    invoke-static {p2}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 179
    .line 180
    .line 181
    move-result-object p2

    .line 182
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->requestBuilder:LI2/f;

    .line 183
    .line 184
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    invoke-virtual {v1, v3}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 189
    .line 190
    .line 191
    move-result-object v1

    .line 192
    invoke-virtual {v0, v1}, LI2/f;->y0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    invoke-virtual {v0, p2}, LI2/f;->v0(Ljava/lang/Object;)LI2/f;

    .line 197
    .line 198
    .line 199
    move-result-object p2

    .line 200
    invoke-virtual {p2, p1}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 201
    .line 202
    .line 203
    return-void

    .line 204
    :cond_3
    :goto_1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 205
    .line 206
    .line 207
    move-result-object p2

    .line 208
    invoke-virtual {p2, p1, v3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 209
    .line 210
    .line 211
    return-void
.end method


# virtual methods
.method public getArtrist()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->mItems:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCount()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->mItems:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eq v0, v1, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->mItems:Ljava/util/List;

    .line 18
    .line 19
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-direct {p0, v0}, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->getArtistNameList(Lcom/auraudio/music/smartplayer/medialist/MediaList;)Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->mItems:Ljava/util/List;

    .line 31
    .line 32
    invoke-interface {v1, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 33
    .line 34
    .line 35
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->mItems:Ljava/util/List;

    .line 36
    .line 37
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    return v0

    .line 42
    :cond_1
    const/4 v0, 0x0

    .line 43
    return v0
.end method

.method public getCurNum()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->curNum:I

    .line 2
    .line 3
    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->mItems:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-string p1, "Unknown"

    .line 11
    .line 12
    :goto_0
    return-object p1
.end method

.method public getItemId(I)J
    .locals 2

    int-to-long v0, p1

    return-wide v0
.end method

.method public getPositionForSection(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1, v0}, Lcom/auraudio/music/ui/fragment/L0;->getPositionForSection(ILcom/auraudio/music/smartplayer/medialist/MediaList;)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    return p1
.end method

.method public getSectionForPosition(I)I
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public getSections()[Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/ui/fragment/L0;->getSections()[Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 5

    .line 1
    const/4 p3, 0x0

    .line 2
    if-nez p2, :cond_1

    .line 3
    .line 4
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->mContext:Landroid/content/Context;

    .line 5
    .line 6
    invoke-static {p2}, Lcom/auraudio/music/tools/Util;->checkIsUserLandScreenSmallLayout(Landroid/content/Context;)Z

    .line 7
    .line 8
    .line 9
    move-result p2

    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->mInflater:Landroid/view/LayoutInflater;

    .line 13
    .line 14
    const v0, 0x7f0d01aa

    .line 15
    .line 16
    .line 17
    invoke-virtual {p2, v0, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->mInflater:Landroid/view/LayoutInflater;

    .line 23
    .line 24
    const v0, 0x7f0d01a9

    .line 25
    .line 26
    .line 27
    invoke-virtual {p2, v0, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->mItems:Ljava/util/List;

    .line 32
    .line 33
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_2

    .line 38
    .line 39
    return-object p2

    .line 40
    :cond_2
    const v0, 0x7f0a0222

    .line 41
    .line 42
    .line 43
    invoke-static {p2, v0}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 48
    .line 49
    invoke-static {v0}, Lcom/auraudio/music/tools/AnimationTool;->setViewGone(Landroid/view/View;)V

    .line 50
    .line 51
    .line 52
    const v0, 0x7f0a04b4

    .line 53
    .line 54
    .line 55
    invoke-static {p2, v0}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    check-cast v0, Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 60
    .line 61
    const v1, 0x7f0a04b5

    .line 62
    .line 63
    .line 64
    invoke-static {p2, v1}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    check-cast v1, Landroid/widget/TextView;

    .line 69
    .line 70
    const v2, 0x7f0a04b7

    .line 71
    .line 72
    .line 73
    invoke-static {p2, v2}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    check-cast v2, Landroid/widget/TextView;

    .line 78
    .line 79
    const v3, 0x7f0a06cc

    .line 80
    .line 81
    .line 82
    invoke-static {p2, v3}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    check-cast v3, Landroid/widget/ImageView;

    .line 87
    .line 88
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    invoke-virtual {v3, v4}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    iget-object v4, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->mOptionClickListener:Landroid/view/View$OnClickListener;

    .line 96
    .line 97
    if-eqz v4, :cond_3

    .line 98
    .line 99
    invoke-virtual {v3, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 100
    .line 101
    .line 102
    :cond_3
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 103
    .line 104
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 105
    .line 106
    .line 107
    move-result v3

    .line 108
    if-le v3, p1, :cond_4

    .line 109
    .line 110
    iget-object p3, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 111
    .line 112
    invoke-virtual {p3, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 113
    .line 114
    .line 115
    move-result-object p3

    .line 116
    check-cast p3, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;

    .line 117
    .line 118
    goto :goto_1

    .line 119
    :cond_4
    new-instance v3, Ljava/lang/StringBuilder;

    .line 120
    .line 121
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 122
    .line 123
    .line 124
    const-string v4, "MediaList size is "

    .line 125
    .line 126
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    iget-object v4, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 130
    .line 131
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 132
    .line 133
    .line 134
    move-result v4

    .line 135
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    const-string v4, " - get view position is "

    .line 139
    .line 140
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    const-string v4, " , ignore."

    .line 147
    .line 148
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v3

    .line 155
    const-string v4, "AlbumArtistMediaListAda"

    .line 156
    .line 157
    invoke-static {v4, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 158
    .line 159
    .line 160
    :goto_1
    new-instance v3, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 161
    .line 162
    invoke-direct {v3, p3}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;)V

    .line 163
    .line 164
    .line 165
    const v4, 0x7f0a04b3

    .line 166
    .line 167
    .line 168
    invoke-static {p2, v4}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 169
    .line 170
    .line 171
    move-result-object v4

    .line 172
    check-cast v4, Landroid/widget/CheckBox;

    .line 173
    .line 174
    invoke-direct {p0, p1, v4}, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->changeCheckboxStateWhenSelectMode(ILandroid/widget/CheckBox;)V

    .line 175
    .line 176
    .line 177
    invoke-direct {p0, v1, p3}, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->checkIsCurrentPlayItem(Landroid/widget/TextView;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;)V

    .line 178
    .line 179
    .line 180
    invoke-direct {p0, v0, p3}, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->updateCover(Landroid/widget/ImageView;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;)V

    .line 181
    .line 182
    .line 183
    iget-object p3, v3, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 184
    .line 185
    invoke-virtual {v1, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 186
    .line 187
    .line 188
    iget-object p3, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->numMap:Ljava/util/HashMap;

    .line 189
    .line 190
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    iget v0, v3, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSongCount:I

    .line 195
    .line 196
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    invoke-virtual {p3, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->mContext:Landroid/content/Context;

    .line 204
    .line 205
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    iget p3, v3, Lcom/auraudio/music/smartplayer/model/ItemModel;->mSongCount:I

    .line 210
    .line 211
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 212
    .line 213
    .line 214
    move-result-object p3

    .line 215
    const/4 v0, 0x1

    .line 216
    new-array v0, v0, [Ljava/lang/Object;

    .line 217
    .line 218
    const/4 v1, 0x0

    .line 219
    aput-object p3, v0, v1

    .line 220
    .line 221
    const p3, 0x7f1306e6

    .line 222
    .line 223
    .line 224
    invoke-virtual {p1, p3, v0}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object p1

    .line 228
    invoke-virtual {v2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 229
    .line 230
    .line 231
    return-object p2
.end method

.method public pauseRequests()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->mIsLoadImage:Z

    .line 3
    .line 4
    return-void
.end method

.method public resumeRequests()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->mIsLoadImage:Z

    .line 3
    .line 4
    return-void
.end method

.method public setCurNum(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->numMap:Ljava/util/HashMap;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->numMap:Ljava/util/HashMap;

    .line 16
    .line 17
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Ljava/lang/Integer;

    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    iput p1, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->curNum:I

    .line 32
    .line 33
    :cond_0
    return-void
.end method

.method public setDatas(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->mItems:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->getArtistNameList(Lcom/auraudio/music/smartplayer/medialist/MediaList;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->mItems:Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 19
    .line 20
    .line 21
    :cond_0
    invoke-virtual {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public setOptionClickListener(Landroid/view/View$OnClickListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->mOptionClickListener:Landroid/view/View$OnClickListener;

    .line 2
    .line 3
    return-void
.end method

.method public updateItemCover(ILandroid/view/View;)V
    .locals 1

    .line 1
    const v0, 0x7f0a04b4

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    check-cast p2, Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;

    .line 17
    .line 18
    invoke-direct {p0, p2, p1}, Lcom/auraudio/music/ui/adapters/AlbumArtistMediaListAdapter;->updateCover(Landroid/widget/ImageView;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
