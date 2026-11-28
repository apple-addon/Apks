.class public Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$PlayerEventListener;,
        Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$ListViewItemClickListener;,
        Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$ControlButtonListener;
    }
.end annotation


# static fields
.field public static isCheckPrice:Z = true

.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field private final ANIMATION_CANCEL:I

.field private final ANIMATION_LOAD:I

.field private final ANIMATION_PLAY_OR_PAUSE:I

.field private bottomPlayBar:Lcom/auraudio/music/widget/m;

.field private disks:Lorg/json/JSONArray;

.field private list_list_music:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;>;"
        }
    .end annotation
.end field

.field private logo_iv:Landroid/widget/ImageView;

.field private mAdapter:Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;

.field private mAppBar:Lcom/google/android/material/appbar/AppBarLayout;

.field private mArtists:Ljava/lang/String;

.field private mCurPlayPosition:I

.field public mDisplayOptions:LS7/c;

.field private mHandler:Landroid/os/Handler;

.field private mImgPath:Ljava/lang/String;

.field private mIntroduction:Ljava/lang/String;

.field private mIntroductionPicPath:Ljava/lang/String;

.field private mIntroductionTitle:Ljava/lang/String;

.field private mList_load:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private mLoadPlayPosition:I

.field private mMusicCount:I

.field private mPlayerEventListener:Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$PlayerEventListener;

.field private mPlaylistId:J

.field private mPlaylistName:Ljava/lang/String;

.field private mProgressBar:Landroid/widget/ProgressBar;

.field private mResultData:Ljava/lang/Object;

.field private mToolbar:Landroidx/appcompat/widget/Toolbar;

.field private mTv_ToolbarTitle:Landroid/widget/TextView;

.field private mUpdateHandler:Landroid/os/Handler;

.field mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field private musicListItems:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;",
            ">;"
        }
    .end annotation
.end field

.field private online_albuminfo_album_pic:Landroid/widget/ImageView;

.field private online_albuminfo_back:Landroid/widget/ImageButton;

.field private online_albuminfo_bg_big:Landroid/widget/ImageView;

.field private online_albuminfo_count:Landroid/widget/TextView;

.field private online_albuminfo_listview:Landroid/widget/ListView;

.field private online_albuminfo_name:Landroid/widget/TextView;

.field private online_albuminfo_play:Landroid/widget/ImageButton;

.field private online_albuminfo_search:Landroid/widget/ImageButton;

.field public options:LS7/c;

.field play_bar_layout:Landroid/widget/RelativeLayout;

.field private playlistInfo:Lcom/auraudio/music/online/df/PlaylistInfo;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mAdapter:Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;

    .line 6
    .line 7
    new-instance v0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$PlayerEventListener;

    .line 8
    .line 9
    invoke-direct {v0, p0, p0}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$PlayerEventListener;-><init>(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;Landroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mPlayerEventListener:Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$PlayerEventListener;

    .line 13
    .line 14
    const/4 v0, -0x1

    .line 15
    iput v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mCurPlayPosition:I

    .line 16
    .line 17
    iput v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mLoadPlayPosition:I

    .line 18
    .line 19
    new-instance v0, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->musicListItems:Ljava/util/List;

    .line 25
    .line 26
    new-instance v0, Ljava/util/ArrayList;

    .line 27
    .line 28
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mList_load:Ljava/util/List;

    .line 32
    .line 33
    const/4 v0, 0x1

    .line 34
    iput v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->ANIMATION_PLAY_OR_PAUSE:I

    .line 35
    .line 36
    const/4 v0, 0x2

    .line 37
    iput v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->ANIMATION_LOAD:I

    .line 38
    .line 39
    const/4 v0, 0x3

    .line 40
    iput v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->ANIMATION_CANCEL:I

    .line 41
    .line 42
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mTv_ToolbarTitle:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;)Landroidx/appcompat/widget/Toolbar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mToolbar:Landroidx/appcompat/widget/Toolbar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->setListViewAnimation(II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1100(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->cancelLoadPosition()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1200(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->checkPlayPosition()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1300(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->setPlayOrPausePlayAnimation(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1400(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mLoadPlayPosition:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;)Landroid/widget/ImageButton;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->online_albuminfo_back:Landroid/widget/ImageButton;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;)Lcom/auraudio/music/online/df/PlaylistInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->playlistInfo:Lcom/auraudio/music/online/df/PlaylistInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$302(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;Lcom/auraudio/music/online/df/PlaylistInfo;)Lcom/auraudio/music/online/df/PlaylistInfo;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->playlistInfo:Lcom/auraudio/music/online/df/PlaylistInfo;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$400(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;)Landroid/widget/ProgressBar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mProgressBar:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->online_albuminfo_bg_big:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$600(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->musicListItems:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$700(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->playSong(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$800(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$900(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;)Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mAdapter:Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;

    .line 2
    .line 3
    return-object p0
.end method

.method private cancelLoadPosition()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mList_load:Ljava/util/List;

    .line 3
    .line 4
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mList_load:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Ljava/lang/Integer;

    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    const/4 v2, 0x3

    .line 23
    invoke-direct {p0, v2, v1}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->setListViewAnimation(II)V

    .line 24
    .line 25
    .line 26
    add-int/lit8 v0, v0, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mList_load:Ljava/util/List;

    .line 30
    .line 31
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method private checkIsCurrentPlaylist(Ljava/lang/Object;I)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-eqz v1, :cond_2

    .line 14
    .line 15
    invoke-static {p1, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumDataTool;->getDiskNum(Ljava/lang/Object;I)I

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-static {p1, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumDataTool;->getAlbumPlaylistName(Ljava/lang/Object;I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-nez p1, :cond_1

    .line 32
    .line 33
    return v0

    .line 34
    :cond_1
    const/4 p1, 0x1

    .line 35
    return p1

    .line 36
    :cond_2
    return v0
.end method

.method private checkPlayPosition()V
    .locals 3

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
    if-nez v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;

    .line 17
    .line 18
    if-eqz v1, :cond_3

    .line 19
    .line 20
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->indexOf(Ljava/lang/Object;)I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    iget-object v2, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mAdapter:Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;

    .line 36
    .line 37
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;

    .line 38
    .line 39
    invoke-virtual {v2, v0}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->updateCurPlayAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mAdapter:Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->setLoadPlayPosition(I)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mAdapter:Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->setCurrentPlayPosition(I)V

    .line 50
    .line 51
    .line 52
    const/4 v0, 0x1

    .line 53
    invoke-direct {p0, v0}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->setPlayOrPausePlayAnimation(Z)V

    .line 54
    .line 55
    .line 56
    iget v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mCurPlayPosition:I

    .line 57
    .line 58
    const/4 v2, -0x1

    .line 59
    if-eq v0, v2, :cond_2

    .line 60
    .line 61
    if-eq v0, v1, :cond_2

    .line 62
    .line 63
    const/4 v2, 0x3

    .line 64
    invoke-direct {p0, v2, v0}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->setListViewAnimation(II)V

    .line 65
    .line 66
    .line 67
    :cond_2
    iput v1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mCurPlayPosition:I

    .line 68
    .line 69
    :cond_3
    return-void
.end method

.method private getDataList(Ljava/lang/Object;)Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Ljava/util/List<",
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;>;"
        }
    .end annotation

    .line 1
    check-cast p1, Lorg/json/JSONObject;

    .line 2
    .line 3
    new-instance v0, Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    .line 7
    .line 8
    :try_start_0
    const-string v1, "disks"

    .line 9
    .line 10
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->disks:Lorg/json/JSONArray;

    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    const/4 v1, 0x0

    .line 18
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->disks:Lorg/json/JSONArray;

    .line 19
    .line 20
    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-ge v1, v2, :cond_1

    .line 25
    .line 26
    iget-object v2, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->disks:Lorg/json/JSONArray;

    .line 27
    .line 28
    invoke-virtual {v2, v1}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    const-string v3, "musics"

    .line 33
    .line 34
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    new-instance v3, Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 41
    .line 42
    .line 43
    const/4 v4, 0x0

    .line 44
    :goto_1
    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    if-ge v4, v5, :cond_0

    .line 49
    .line 50
    invoke-virtual {v2, v4}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    add-int/lit8 v4, v4, 0x1

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :catch_0
    move-exception p1

    .line 61
    goto :goto_2

    .line 62
    :cond_0
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 63
    .line 64
    .line 65
    add-int/lit8 v1, v1, 0x1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :goto_2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 69
    .line 70
    .line 71
    :cond_1
    return-object v0
.end method

.method private getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->musicListItems:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eq v0, v1, :cond_1

    .line 16
    .line 17
    :cond_0
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getInstance()Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->musicListItems:Ljava/util/List;

    .line 22
    .line 23
    new-instance v2, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    iget-object v3, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->playlistInfo:Lcom/auraudio/music/online/df/PlaylistInfo;

    .line 29
    .line 30
    invoke-virtual {v3}, Lcom/auraudio/music/online/df/PlaylistInfo;->id()J

    .line 31
    .line 32
    .line 33
    move-result-wide v3

    .line 34
    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string v3, ""

    .line 38
    .line 39
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getMediaListForPlaylist(Ljava/util/List;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 51
    .line 52
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 53
    .line 54
    return-object v0
.end method

.method private initBottomBar()V
    .locals 2

    .line 1
    const v0, 0x7f0a0679

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->play_bar_layout:Landroid/widget/RelativeLayout;

    .line 11
    .line 12
    new-instance v0, Lcom/auraudio/music/widget/m;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/m;-><init>(Landroid/app/Activity;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->bottomPlayBar:Lcom/auraudio/music/widget/m;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->play_bar_layout:Landroid/widget/RelativeLayout;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->Q()Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 26
    .line 27
    .line 28
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->bottomPlayBar:Lcom/auraudio/music/widget/m;

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->Q()Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const/4 v1, 0x0

    .line 41
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 42
    .line 43
    .line 44
    invoke-direct {p0, v1}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->updatePlayBar(Z)V

    .line 45
    .line 46
    .line 47
    :cond_0
    return-void
.end method

.method private initHandler()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mUpdateHandler:Landroid/os/Handler;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$5;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$5;-><init>(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mUpdateHandler:Landroid/os/Handler;

    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method private initImageLoader()V
    .locals 6

    .line 1
    new-instance v0, Landroid/os/Handler;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mHandler:Landroid/os/Handler;

    .line 7
    .line 8
    new-instance v0, LS7/c$b;

    .line 9
    .line 10
    invoke-direct {v0}, LS7/c$b;-><init>()V

    .line 11
    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-virtual {v0, v1}, LS7/c$b;->y(Z)LS7/c$b;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0, v1}, LS7/c$b;->B(Z)LS7/c$b;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const v2, 0x7f0800ae

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v2}, LS7/c$b;->S(I)LS7/c$b;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    sget-object v3, LT7/d;->e:LT7/d;

    .line 30
    .line 31
    invoke-virtual {v0, v3}, LS7/c$b;->J(LT7/d;)LS7/c$b;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sget-object v4, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 36
    .line 37
    invoke-virtual {v0, v4}, LS7/c$b;->v(Landroid/graphics/Bitmap$Config;)LS7/c$b;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    new-instance v5, Lcom/auraudio/music/smartplayer/utils/ExtraForHibyDownloader;

    .line 42
    .line 43
    invoke-direct {v5, v2}, Lcom/auraudio/music/smartplayer/utils/ExtraForHibyDownloader;-><init>(I)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, v5}, LS7/c$b;->H(Ljava/lang/Object;)LS7/c$b;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    new-instance v2, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$4;

    .line 51
    .line 52
    invoke-direct {v2, p0}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$4;-><init>(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v2}, LS7/c$b;->G(LW7/a;)LS7/c$b;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    new-instance v2, Landroid/os/Handler;

    .line 60
    .line 61
    invoke-direct {v2}, Landroid/os/Handler;-><init>()V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, v2}, LS7/c$b;->I(Landroid/os/Handler;)LS7/c$b;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {v0}, LS7/c$b;->w()LS7/c;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mDisplayOptions:LS7/c;

    .line 73
    .line 74
    new-instance v0, LS7/c$b;

    .line 75
    .line 76
    invoke-direct {v0}, LS7/c$b;-><init>()V

    .line 77
    .line 78
    .line 79
    const v2, 0x7f08048f

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0, v2}, LS7/c$b;->U(I)LS7/c$b;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {v0, v2}, LS7/c$b;->S(I)LS7/c$b;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-virtual {v0, v1}, LS7/c$b;->y(Z)LS7/c$b;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {v0, v1}, LS7/c$b;->K(Z)LS7/c$b;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-virtual {v0, v1}, LS7/c$b;->B(Z)LS7/c$b;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    const/4 v1, 0x2

    .line 103
    invoke-virtual {v0, v1}, LS7/c$b;->L(I)LS7/c$b;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-virtual {v0, v3}, LS7/c$b;->J(LT7/d;)LS7/c$b;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {v0, v4}, LS7/c$b;->v(Landroid/graphics/Bitmap$Config;)LS7/c$b;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    new-instance v1, Lcom/auraudio/music/smartplayer/utils/ExtraForHibyDownloader;

    .line 116
    .line 117
    invoke-direct {v1, v2}, Lcom/auraudio/music/smartplayer/utils/ExtraForHibyDownloader;-><init>(I)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v0, v1}, LS7/c$b;->H(Ljava/lang/Object;)LS7/c$b;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    new-instance v1, LW7/e;

    .line 125
    .line 126
    invoke-direct {v1}, LW7/e;-><init>()V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v0, v1}, LS7/c$b;->G(LW7/a;)LS7/c$b;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    new-instance v1, Landroid/os/Handler;

    .line 134
    .line 135
    invoke-direct {v1}, Landroid/os/Handler;-><init>()V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v0, v1}, LS7/c$b;->I(Landroid/os/Handler;)LS7/c$b;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    invoke-virtual {v0}, LS7/c$b;->w()LS7/c;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->options:LS7/c;

    .line 147
    .line 148
    return-void
.end method

.method private initUI()V
    .locals 3

    .line 1
    const v0, 0x7f0a07d2

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 9
    .line 10
    new-instance v1, Lcom/auraudio/music/dingfang/k0;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/k0;-><init>(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout$a;)V

    .line 16
    .line 17
    .line 18
    const v0, 0x7f0a0489

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/widget/TextView;

    .line 26
    .line 27
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mTv_ToolbarTitle:Landroid/widget/TextView;

    .line 28
    .line 29
    const v0, 0x7f0a047e

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Lcom/google/android/material/appbar/AppBarLayout;

    .line 37
    .line 38
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mAppBar:Lcom/google/android/material/appbar/AppBarLayout;

    .line 39
    .line 40
    const v0, 0x7f0a0488

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    check-cast v1, Landroidx/appcompat/widget/Toolbar;

    .line 48
    .line 49
    iput-object v1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mToolbar:Landroidx/appcompat/widget/Toolbar;

    .line 50
    .line 51
    const v1, 0x7f0a06ba

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    check-cast v1, Landroid/widget/ProgressBar;

    .line 59
    .line 60
    iput-object v1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mProgressBar:Landroid/widget/ProgressBar;

    .line 61
    .line 62
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    iget-object v2, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mProgressBar:Landroid/widget/ProgressBar;

    .line 67
    .line 68
    invoke-virtual {v1, v2}, Lcom/auraudio/music/skinloader/a;->j0(Landroid/widget/ProgressBar;)V

    .line 69
    .line 70
    .line 71
    const v1, 0x7f0a05f2

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    check-cast v1, Landroid/widget/ImageView;

    .line 79
    .line 80
    iput-object v1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->online_albuminfo_bg_big:Landroid/widget/ImageView;

    .line 81
    .line 82
    const v1, 0x7f0a05ef

    .line 83
    .line 84
    .line 85
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    check-cast v1, Landroid/widget/ImageView;

    .line 90
    .line 91
    iput-object v1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->online_albuminfo_album_pic:Landroid/widget/ImageView;

    .line 92
    .line 93
    const v1, 0x7f0a05f9

    .line 94
    .line 95
    .line 96
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    check-cast v1, Landroid/widget/TextView;

    .line 101
    .line 102
    iput-object v1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->online_albuminfo_name:Landroid/widget/TextView;

    .line 103
    .line 104
    const v1, 0x7f0a05f3

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    check-cast v1, Landroid/widget/TextView;

    .line 112
    .line 113
    iput-object v1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->online_albuminfo_count:Landroid/widget/TextView;

    .line 114
    .line 115
    const v1, 0x7f0a0122

    .line 116
    .line 117
    .line 118
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    check-cast v1, Landroid/widget/ImageButton;

    .line 123
    .line 124
    iput-object v1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->online_albuminfo_back:Landroid/widget/ImageButton;

    .line 125
    .line 126
    const v1, 0x7f0a05ff

    .line 127
    .line 128
    .line 129
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    check-cast v1, Landroid/widget/ImageButton;

    .line 134
    .line 135
    iput-object v1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->online_albuminfo_search:Landroid/widget/ImageButton;

    .line 136
    .line 137
    const v1, 0x7f0a05fa

    .line 138
    .line 139
    .line 140
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    check-cast v1, Landroid/widget/ImageButton;

    .line 145
    .line 146
    iput-object v1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->online_albuminfo_play:Landroid/widget/ImageButton;

    .line 147
    .line 148
    const v1, 0x7f0a05f6

    .line 149
    .line 150
    .line 151
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    check-cast v1, Landroid/widget/ImageView;

    .line 156
    .line 157
    iput-object v1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->logo_iv:Landroid/widget/ImageView;

    .line 158
    .line 159
    const v1, 0x7f0a05f8

    .line 160
    .line 161
    .line 162
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    check-cast v1, Landroid/widget/ListView;

    .line 167
    .line 168
    iput-object v1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->online_albuminfo_listview:Landroid/widget/ListView;

    .line 169
    .line 170
    new-instance v2, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$ListViewItemClickListener;

    .line 171
    .line 172
    invoke-direct {v2, p0}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$ListViewItemClickListener;-><init>(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v1, v2}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 176
    .line 177
    .line 178
    new-instance v1, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$ControlButtonListener;

    .line 179
    .line 180
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$ControlButtonListener;-><init>(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;)V

    .line 181
    .line 182
    .line 183
    iget-object v2, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->online_albuminfo_back:Landroid/widget/ImageButton;

    .line 184
    .line 185
    invoke-virtual {v2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 186
    .line 187
    .line 188
    iget-object v2, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->online_albuminfo_search:Landroid/widget/ImageButton;

    .line 189
    .line 190
    invoke-virtual {v2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 191
    .line 192
    .line 193
    iget-object v2, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->online_albuminfo_play:Landroid/widget/ImageButton;

    .line 194
    .line 195
    invoke-virtual {v2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 196
    .line 197
    .line 198
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mAppBar:Lcom/google/android/material/appbar/AppBarLayout;

    .line 199
    .line 200
    new-instance v2, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$1;

    .line 201
    .line 202
    invoke-direct {v2, p0}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$1;-><init>(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v1, v2}, Lcom/google/android/material/appbar/AppBarLayout;->addOnOffsetChangedListener(Lcom/google/android/material/appbar/AppBarLayout$OnOffsetChangedListener;)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 213
    .line 214
    .line 215
    return-void
.end method

.method private synthetic lambda$initUI$0(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private playSong(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->musicListItems:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;->play()V

    .line 21
    .line 22
    .line 23
    :cond_1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->setLoadPosition(I)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method private search()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mProgressBar:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "contentid"

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    const-wide/16 v2, -0x1

    .line 26
    .line 27
    if-nez v1, :cond_0

    .line 28
    .line 29
    invoke-static {v0}, Landroid/text/TextUtils;->isDigitsOnly(Ljava/lang/CharSequence;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 36
    .line 37
    .line 38
    move-result-wide v0

    .line 39
    iput-wide v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mPlaylistId:J

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    iput-wide v2, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mPlaylistId:J

    .line 43
    .line 44
    :goto_0
    iget-wide v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mPlaylistId:J

    .line 45
    .line 46
    cmp-long v4, v0, v2

    .line 47
    .line 48
    if-eqz v4, :cond_1

    .line 49
    .line 50
    invoke-static {p0}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/helpers/SearchOnlineHelper;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    iget-wide v1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mPlaylistId:J

    .line 55
    .line 56
    new-instance v3, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$2;

    .line 57
    .line 58
    invoke-direct {v3, p0}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$2;-><init>(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->searchPlaylist(JLcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;)V

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mProgressBar:Landroid/widget/ProgressBar;

    .line 66
    .line 67
    const/16 v1, 0x8

    .line 68
    .line 69
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 70
    .line 71
    .line 72
    const v0, 0x7f13028e

    .line 73
    .line 74
    .line 75
    invoke-static {p0, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 76
    .line 77
    .line 78
    :goto_1
    return-void
.end method

.method private setListViewAnimation(II)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->online_albuminfo_listview:Landroid/widget/ListView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->online_albuminfo_listview:Landroid/widget/ListView;

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/widget/AdapterView;->getLastVisiblePosition()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x0

    .line 14
    if-lt p2, v0, :cond_0

    .line 15
    .line 16
    if-gt p2, v1, :cond_0

    .line 17
    .line 18
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->online_albuminfo_listview:Landroid/widget/ListView;

    .line 19
    .line 20
    sub-int v0, p2, v0

    .line 21
    .line 22
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const v1, 0x7f0a04b5

    .line 27
    .line 28
    .line 29
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Landroid/widget/TextView;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    move-object v0, v2

    .line 37
    :goto_0
    if-nez v0, :cond_1

    .line 38
    .line 39
    return-void

    .line 40
    :cond_1
    const/4 v1, 0x1

    .line 41
    if-eq p1, v1, :cond_4

    .line 42
    .line 43
    const/4 v1, 0x2

    .line 44
    if-eq p1, v1, :cond_3

    .line 45
    .line 46
    const/4 p2, 0x3

    .line 47
    if-eq p1, p2, :cond_2

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_2
    invoke-virtual {v0, v2, v2, v2, v2}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 51
    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mAdapter:Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;

    .line 55
    .line 56
    invoke-virtual {p1, p2}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->setLoadPlayPosition(I)V

    .line 57
    .line 58
    .line 59
    invoke-static {p0, v0}, Lcom/auraudio/music/tools/AnimationTool;->setLoadPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mAdapter:Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;

    .line 64
    .line 65
    iget p1, p1, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->mCurrentPlayPosition:I

    .line 66
    .line 67
    const/4 p2, -0x1

    .line 68
    if-ne p1, p2, :cond_5

    .line 69
    .line 70
    return-void

    .line 71
    :cond_5
    invoke-static {p0, v0}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 72
    .line 73
    .line 74
    :goto_1
    return-void
.end method

.method private setLoadPosition(I)V
    .locals 3

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mLoadPlayPosition:I

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->initHandler()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mUpdateHandler:Landroid/os/Handler;

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v0, v1, p1, v2}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mUpdateHandler:Landroid/os/Handler;

    .line 15
    .line 16
    invoke-virtual {v1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 17
    .line 18
    .line 19
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->cancelLoadPosition()V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mList_load:Ljava/util/List;

    .line 23
    .line 24
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private setPlayOrPausePlayAnimation(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->indexOf(Ljava/lang/Object;)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget p1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mCurPlayPosition:I

    .line 21
    .line 22
    :goto_0
    const/4 v0, 0x1

    .line 23
    invoke-direct {p0, v0, p1}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->setListViewAnimation(II)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->lambda$initUI$0(Z)V

    return-void
.end method

.method private updatePlayBar(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->play_bar_layout:Landroid/widget/RelativeLayout;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/16 p1, 0x8

    .line 10
    .line 11
    :goto_0
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    :cond_1
    return-void
.end method


# virtual methods
.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    iget p1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    if-ne p1, v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    invoke-direct {p0, v0}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->updatePlayBar(Z)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d018f

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->initUI()V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->initBottomBar()V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->initImageLoader()V

    .line 17
    .line 18
    .line 19
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->search()V

    .line 20
    .line 21
    .line 22
    invoke-static {p0}, Lcom/auraudio/music/tools/NetStatus;->networkStatusOK(Landroid/content/Context;)Z

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->bottomPlayBar:Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->N()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mList_load:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onStart()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mAdapter:Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->checkPlayPosition()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mAdapter:Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 11
    .line 12
    .line 13
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mPlayerEventListener:Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$PlayerEventListener;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->addOnPlayerStateListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;)V

    .line 20
    .line 21
    .line 22
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStart()V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public onStop()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStop()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mPlayerEventListener:Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$PlayerEventListener;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mPlayerEventListener:Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$PlayerEventListener;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->removeOnPlayerStateListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public updateInfo(Lcom/auraudio/music/online/df/PlaylistInfo;)V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->online_albuminfo_name:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/PlaylistInfo;->name()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mTv_ToolbarTitle:Landroid/widget/TextView;

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/PlaylistInfo;->name()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->musicListItems:Ljava/util/List;

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/PlaylistInfo;->musicListItems()Ljava/util/Set;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_0

    .line 37
    .line 38
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Lcom/auraudio/music/online/df/PlaylistInfo$MusicListItem;

    .line 43
    .line 44
    iget-object v2, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->musicListItems:Ljava/util/List;

    .line 45
    .line 46
    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->online_albuminfo_count:Landroid/widget/TextView;

    .line 51
    .line 52
    new-instance v1, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 55
    .line 56
    .line 57
    iget-object v2, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->musicListItems:Ljava/util/List;

    .line 58
    .line 59
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const-string v2, " "

    .line 67
    .line 68
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    const v3, 0x7f1306ee

    .line 76
    .line 77
    .line 78
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 90
    .line 91
    .line 92
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->logo_iv:Landroid/widget/ImageView;

    .line 93
    .line 94
    const/4 v1, 0x0

    .line 95
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 96
    .line 97
    .line 98
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->online_albuminfo_bg_big:Landroid/widget/ImageView;

    .line 99
    .line 100
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    new-instance v2, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$3;

    .line 105
    .line 106
    invoke-direct {v2, p0, p1}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity$3;-><init>(Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;Lcom/auraudio/music/online/df/PlaylistInfo;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v0, v2}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 110
    .line 111
    .line 112
    invoke-static {}, LS7/e;->y()LS7/e;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/PlaylistInfo;->bigimg()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    iget-object v3, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->online_albuminfo_album_pic:Landroid/widget/ImageView;

    .line 121
    .line 122
    iget-object v4, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->options:LS7/c;

    .line 123
    .line 124
    invoke-virtual {v0, v2, v3, v4}, LS7/e;->s(Ljava/lang/String;Landroid/widget/ImageView;LS7/c;)V

    .line 125
    .line 126
    .line 127
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mAdapter:Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;

    .line 128
    .line 129
    if-nez v0, :cond_1

    .line 130
    .line 131
    new-instance v0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;

    .line 132
    .line 133
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;-><init>(Landroid/content/Context;)V

    .line 134
    .line 135
    .line 136
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mAdapter:Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;

    .line 137
    .line 138
    iget-object v2, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->online_albuminfo_listview:Landroid/widget/ListView;

    .line 139
    .line 140
    invoke-virtual {v2, v0}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 141
    .line 142
    .line 143
    :cond_1
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/PlaylistInfo;->price()I

    .line 144
    .line 145
    .line 146
    move-result v0

    .line 147
    if-lez v0, :cond_2

    .line 148
    .line 149
    const/4 v1, 0x1

    .line 150
    const/4 v4, 0x1

    .line 151
    goto :goto_1

    .line 152
    :cond_2
    const/4 v4, 0x0

    .line 153
    :goto_1
    iget-object v2, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mAdapter:Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;

    .line 154
    .line 155
    iget-object v3, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->musicListItems:Ljava/util/List;

    .line 156
    .line 157
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/PlaylistInfo;->price()I

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    int-to-double v5, v0

    .line 162
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/PlaylistInfo;->productid()J

    .line 163
    .line 164
    .line 165
    move-result-wide v7

    .line 166
    invoke-virtual/range {v2 .. v8}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;->setData(Ljava/util/List;ZDJ)V

    .line 167
    .line 168
    .line 169
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->checkPlayPosition()V

    .line 170
    .line 171
    .line 172
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlinePlaylistInfoActivity;->mAdapter:Lcom/auraudio/music/dingfang/OnlinePlaylistInfoAdapter;

    .line 173
    .line 174
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 175
    .line 176
    .line 177
    return-void
.end method
