.class public Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$PlayerEventListener;,
        Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ListViewItemClickListener;,
        Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ControlButtonListener;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "OnlineAlbumInfoActivity"

.field public static isCheckPrice:Z = true

.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field private final ANIMATION_CANCEL:I

.field private final ANIMATION_LOAD:I

.field private final ANIMATION_PLAY_OR_PAUSE:I

.field private bottomPlayBar:Lcom/auraudio/music/widget/m;

.field private disks:Lorg/json/JSONArray;

.field private isFav:I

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

.field private mAdapter:Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;

.field private mAlbumId:J

.field private mAlbumName:Ljava/lang/String;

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

.field private mPlayerEventListener:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$PlayerEventListener;

.field private mPrice:D

.field private mProgressBar:Landroid/widget/ProgressBar;

.field private mResultData:Ljava/lang/Object;

.field private mToolbar:Landroidx/appcompat/widget/Toolbar;

.field private mTv_ToolbarTitle:Landroid/widget/TextView;

.field private mUpdateHandler:Landroid/os/Handler;

.field private online_albuminfo_album_pic:Landroid/widget/ImageView;

.field private online_albuminfo_back:Landroid/widget/ImageButton;

.field private online_albuminfo_bg_big:Landroid/widget/ImageView;

.field private online_albuminfo_count:Landroid/widget/TextView;

.field private online_albuminfo_introduction:Lcom/auraudio/music/dingfang/MoreTextView;

.field private online_albuminfo_listview:Landroid/widget/ListView;

.field private online_albuminfo_name:Landroid/widget/TextView;

.field private online_albuminfo_play:Landroid/widget/ImageButton;

.field private online_albuminfo_search:Landroid/widget/ImageButton;

.field public options:LS7/c;

.field play_bar_layout:Landroid/widget/RelativeLayout;

.field private productId:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->logger:Lorg/apache/log4j/Logger;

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
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mAdapter:Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;

    .line 6
    .line 7
    new-instance v0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$PlayerEventListener;

    .line 8
    .line 9
    invoke-direct {v0, p0, p0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$PlayerEventListener;-><init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;Landroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mPlayerEventListener:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$PlayerEventListener;

    .line 13
    .line 14
    const/4 v0, -0x1

    .line 15
    iput v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mCurPlayPosition:I

    .line 16
    .line 17
    iput v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mLoadPlayPosition:I

    .line 18
    .line 19
    new-instance v0, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mList_load:Ljava/util/List;

    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    iput v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->isFav:I

    .line 28
    .line 29
    const/4 v0, 0x1

    .line 30
    iput v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->ANIMATION_PLAY_OR_PAUSE:I

    .line 31
    .line 32
    const/4 v0, 0x2

    .line 33
    iput v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->ANIMATION_LOAD:I

    .line 34
    .line 35
    const/4 v0, 0x3

    .line 36
    iput v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->ANIMATION_CANCEL:I

    .line 37
    .line 38
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mTv_ToolbarTitle:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)Landroidx/appcompat/widget/Toolbar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mToolbar:Landroidx/appcompat/widget/Toolbar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1100(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mResultData:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1200(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mAdapter:Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1300(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->setLoadPosition(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1400(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->playSong(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1500(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->stopAllLoadPosition()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1600(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mList_load:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1700(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->setListViewAnimation(II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1800(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->cancelLoadPosition()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1900(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->checkPlayPosition()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)Landroid/widget/ImageButton;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->online_albuminfo_back:Landroid/widget/ImageButton;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$2000(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->setPlayOrPausePlayAnimation(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$2100(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mLoadPlayPosition:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->handleAlbumInfo(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$400(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)Landroid/widget/ProgressBar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mProgressBar:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->online_albuminfo_bg_big:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$600(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mImgPath:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$700(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->addOrRemoveCollection()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$800(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->isFav:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$802(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->isFav:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$900(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)Landroid/widget/ImageButton;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->online_albuminfo_play:Landroid/widget/ImageButton;

    .line 2
    .line 3
    return-object p0
.end method

.method private addOrRemoveCollection()V
    .locals 7

    .line 1
    iget v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->isFav:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "\u6dfb\u52a0\u6536\u85cf"

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const-string v0, "\u53d6\u6d88\u6536\u85cf"

    .line 9
    .line 10
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->getInstance()Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iget-wide v2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mAlbumId:J

    .line 15
    .line 16
    iget v4, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->isFav:I

    .line 17
    .line 18
    if-nez v4, :cond_1

    .line 19
    .line 20
    const/4 v4, 0x1

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    const/4 v4, 0x0

    .line 23
    :goto_1
    sget v5, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->COLLECTION_ALBUM:I

    .line 24
    .line 25
    new-instance v6, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$4;

    .line 26
    .line 27
    invoke-direct {v6, p0, v0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$4;-><init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual/range {v1 .. v6}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->addOrDeleteMusicCollection(JZILcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestBooleanDataListener;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method private cancelLoadPosition()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mList_load:Ljava/util/List;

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
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mList_load:Ljava/util/List;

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
    invoke-direct {p0, v2, v1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->setListViewAnimation(II)V

    .line 24
    .line 25
    .line 26
    add-int/lit8 v0, v0, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mList_load:Ljava/util/List;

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
    .locals 6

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
    if-eqz v1, :cond_2

    .line 19
    .line 20
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;

    .line 21
    .line 22
    iget-wide v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->albumid:J

    .line 23
    .line 24
    iget-wide v3, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mAlbumId:J

    .line 25
    .line 26
    cmp-long v5, v3, v1

    .line 27
    .line 28
    if-nez v5, :cond_2

    .line 29
    .line 30
    const/4 v1, -0x1

    .line 31
    :try_start_0
    iget-wide v2, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->id:J

    .line 32
    .line 33
    invoke-direct {p0, v2, v3}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->getMusicIndexInAlbum(J)I

    .line 34
    .line 35
    .line 36
    move-result v0
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    goto :goto_0

    .line 38
    :catch_0
    nop

    .line 39
    const/4 v0, -0x1

    .line 40
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mAdapter:Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;

    .line 41
    .line 42
    invoke-virtual {v2, v0}, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->setLoadPlayPosition(I)V

    .line 43
    .line 44
    .line 45
    iget-object v2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mAdapter:Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;

    .line 46
    .line 47
    invoke-virtual {v2, v0}, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->setCurrentPlayPosition(I)V

    .line 48
    .line 49
    .line 50
    const/4 v2, 0x1

    .line 51
    invoke-direct {p0, v2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->setPlayOrPausePlayAnimation(Z)V

    .line 52
    .line 53
    .line 54
    iget v2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mCurPlayPosition:I

    .line 55
    .line 56
    if-eq v2, v1, :cond_1

    .line 57
    .line 58
    if-eq v2, v0, :cond_1

    .line 59
    .line 60
    const/4 v1, 0x3

    .line 61
    invoke-direct {p0, v1, v2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->setListViewAnimation(II)V

    .line 62
    .line 63
    .line 64
    :cond_1
    iput v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mCurPlayPosition:I

    .line 65
    .line 66
    :cond_2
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
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->disks:Lorg/json/JSONArray;

    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    const/4 v1, 0x0

    .line 18
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->disks:Lorg/json/JSONArray;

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
    iget-object v2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->disks:Lorg/json/JSONArray;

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

.method private getMusicIndexInAlbum(J)I
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    const/4 v0, -0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    :goto_0
    iget-object v3, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->list_list_music:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    if-ge v2, v3, :cond_2

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    :goto_1
    iget-object v4, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->list_list_music:Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {v4, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    check-cast v4, Ljava/util/List;

    .line 20
    .line 21
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    if-ge v3, v4, :cond_1

    .line 26
    .line 27
    iget-object v4, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->list_list_music:Ljava/util/List;

    .line 28
    .line 29
    invoke-interface {v4, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    check-cast v4, Ljava/util/List;

    .line 34
    .line 35
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    check-cast v4, Lorg/json/JSONObject;

    .line 40
    .line 41
    const-string v5, "id"

    .line 42
    .line 43
    invoke-virtual {v4, v5}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 44
    .line 45
    .line 46
    move-result-wide v4

    .line 47
    cmp-long v6, v4, p1

    .line 48
    .line 49
    if-nez v6, :cond_0

    .line 50
    .line 51
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mResultData:Ljava/lang/Object;

    .line 52
    .line 53
    invoke-static {v0, v2, v3}, Lcom/auraudio/music/dingfang/OnlineAlbumDataTool;->getPositionInLists(Ljava/lang/Object;II)I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    goto :goto_2

    .line 58
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_1
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_2
    return v0
.end method

.method private handleAlbumInfo(Ljava/lang/Object;)V
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mResultData:Ljava/lang/Object;

    .line 5
    .line 6
    move-object v0, p1

    .line 7
    check-cast v0, Lorg/json/JSONObject;

    .line 8
    .line 9
    :try_start_0
    const-string v1, "name"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iput-object v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mAlbumName:Ljava/lang/String;

    .line 16
    .line 17
    const-string v1, "smallimg"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iput-object v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mImgPath:Ljava/lang/String;

    .line 24
    .line 25
    const-string v1, "introduction"

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iput-object v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mIntroduction:Ljava/lang/String;

    .line 32
    .line 33
    const-string v1, "artists"

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    iput-object v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mArtists:Ljava/lang/String;

    .line 40
    .line 41
    const-string v1, "musiccount"

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    iput v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mMusicCount:I

    .line 48
    .line 49
    const-string v1, "cn_name"

    .line 50
    .line 51
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    iput-object v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mIntroductionTitle:Ljava/lang/String;

    .line 56
    .line 57
    const-string v1, "technology"

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    iput-object v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mIntroductionPicPath:Ljava/lang/String;

    .line 64
    .line 65
    const-string v1, "price"

    .line 66
    .line 67
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getDouble(Ljava/lang/String;)D

    .line 68
    .line 69
    .line 70
    move-result-wide v1

    .line 71
    iput-wide v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mPrice:D

    .line 72
    .line 73
    const-string v1, "productid"

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 76
    .line 77
    .line 78
    move-result-wide v1

    .line 79
    iput-wide v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->productId:J

    .line 80
    .line 81
    const-string v1, "isCollect"

    .line 82
    .line 83
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    iput v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->isFav:I

    .line 88
    .line 89
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->getDataList(Ljava/lang/Object;)Ljava/util/List;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->list_list_music:Ljava/util/List;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :catch_0
    move-exception p1

    .line 97
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 98
    .line 99
    .line 100
    :goto_0
    return-void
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
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->play_bar_layout:Landroid/widget/RelativeLayout;

    .line 11
    .line 12
    new-instance v0, Lcom/auraudio/music/widget/m;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/auraudio/music/widget/m;-><init>(Landroid/app/Activity;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->bottomPlayBar:Lcom/auraudio/music/widget/m;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->play_bar_layout:Landroid/widget/RelativeLayout;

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
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->bottomPlayBar:Lcom/auraudio/music/widget/m;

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
    invoke-direct {p0, v1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->updatePlayBar(Z)V

    .line 45
    .line 46
    .line 47
    :cond_0
    return-void
.end method

.method private initHandler()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mUpdateHandler:Landroid/os/Handler;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$7;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$7;-><init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mUpdateHandler:Landroid/os/Handler;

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
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mHandler:Landroid/os/Handler;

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
    const v2, 0x7f0800a4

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
    new-instance v2, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$5;

    .line 51
    .line 52
    invoke-direct {v2, p0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$5;-><init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)V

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
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mDisplayOptions:LS7/c;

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
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->options:LS7/c;

    .line 147
    .line 148
    return-void
.end method

.method private initUI()V
    .locals 4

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
    new-instance v1, Lcom/auraudio/music/dingfang/U;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/U;-><init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)V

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
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mTv_ToolbarTitle:Landroid/widget/TextView;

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
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mAppBar:Lcom/google/android/material/appbar/AppBarLayout;

    .line 39
    .line 40
    const v0, 0x7f0a06ba

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Landroid/widget/ProgressBar;

    .line 48
    .line 49
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mProgressBar:Landroid/widget/ProgressBar;

    .line 50
    .line 51
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mProgressBar:Landroid/widget/ProgressBar;

    .line 56
    .line 57
    invoke-virtual {v0, v1}, Lcom/auraudio/music/skinloader/a;->j0(Landroid/widget/ProgressBar;)V

    .line 58
    .line 59
    .line 60
    const v0, 0x7f0a0488

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    check-cast v1, Landroidx/appcompat/widget/Toolbar;

    .line 68
    .line 69
    iput-object v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mToolbar:Landroidx/appcompat/widget/Toolbar;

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
    iput-object v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->online_albuminfo_bg_big:Landroid/widget/ImageView;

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
    iput-object v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->online_albuminfo_album_pic:Landroid/widget/ImageView;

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
    iput-object v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->online_albuminfo_name:Landroid/widget/TextView;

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
    iput-object v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->online_albuminfo_count:Landroid/widget/TextView;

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
    iput-object v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->online_albuminfo_back:Landroid/widget/ImageButton;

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
    iput-object v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->online_albuminfo_search:Landroid/widget/ImageButton;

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
    iput-object v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->online_albuminfo_play:Landroid/widget/ImageButton;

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
    iput-object v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->logo_iv:Landroid/widget/ImageView;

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
    iput-object v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->online_albuminfo_listview:Landroid/widget/ListView;

    .line 169
    .line 170
    new-instance v2, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ListViewItemClickListener;

    .line 171
    .line 172
    invoke-direct {v2, p0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ListViewItemClickListener;-><init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v1, v2}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 176
    .line 177
    .line 178
    const v1, 0x7f0a05f7

    .line 179
    .line 180
    .line 181
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    check-cast v1, Lcom/auraudio/music/dingfang/MoreTextView;

    .line 186
    .line 187
    iput-object v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->online_albuminfo_introduction:Lcom/auraudio/music/dingfang/MoreTextView;

    .line 188
    .line 189
    new-instance v1, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ControlButtonListener;

    .line 190
    .line 191
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ControlButtonListener;-><init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)V

    .line 192
    .line 193
    .line 194
    iget-object v2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->online_albuminfo_back:Landroid/widget/ImageButton;

    .line 195
    .line 196
    invoke-virtual {v2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 197
    .line 198
    .line 199
    iget-object v2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->online_albuminfo_search:Landroid/widget/ImageButton;

    .line 200
    .line 201
    invoke-virtual {v2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 202
    .line 203
    .line 204
    iget-object v2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->online_albuminfo_play:Landroid/widget/ImageButton;

    .line 205
    .line 206
    invoke-virtual {v2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 207
    .line 208
    .line 209
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 210
    .line 211
    .line 212
    move-result-object v1

    .line 213
    iget-object v2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->online_albuminfo_play:Landroid/widget/ImageButton;

    .line 214
    .line 215
    const v3, 0x7f0803d1

    .line 216
    .line 217
    .line 218
    invoke-virtual {v1, v2, v3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 219
    .line 220
    .line 221
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->online_albuminfo_play:Landroid/widget/ImageButton;

    .line 222
    .line 223
    const v2, 0x7f13010b

    .line 224
    .line 225
    .line 226
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v2

    .line 230
    invoke-virtual {v1, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 231
    .line 232
    .line 233
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mAppBar:Lcom/google/android/material/appbar/AppBarLayout;

    .line 234
    .line 235
    new-instance v2, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$1;

    .line 236
    .line 237
    invoke-direct {v2, p0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$1;-><init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {v1, v2}, Lcom/google/android/material/appbar/AppBarLayout;->addOnOffsetChangedListener(Lcom/google/android/material/appbar/AppBarLayout$OnOffsetChangedListener;)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 248
    .line 249
    .line 250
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
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mResultData:Ljava/lang/Object;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-static {v0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumDataTool;->getDiskNum(Ljava/lang/Object;I)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getInstance()Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iget-object v2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mResultData:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v2, Lorg/json/JSONObject;

    .line 17
    .line 18
    invoke-virtual {v1, v2, v0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getMediaListForAlbum(Lorg/json/JSONObject;I)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mResultData:Ljava/lang/Object;

    .line 25
    .line 26
    invoke-static {v1, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumDataTool;->getRealPosition(Ljava/lang/Object;I)I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;->play()V

    .line 35
    .line 36
    .line 37
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->setLoadPosition(I)V

    .line 38
    .line 39
    .line 40
    :cond_1
    invoke-static {p0}, Lcom/auraudio/music/tools/Util;->startAudioPlayActivityIfAllowed(Landroid/content/Context;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method private search()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mProgressBar:Landroid/widget/ProgressBar;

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
    iput-wide v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mAlbumId:J

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    iput-wide v2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mAlbumId:J

    .line 43
    .line 44
    :goto_0
    iget-wide v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mAlbumId:J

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
    iget-wide v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mAlbumId:J

    .line 55
    .line 56
    new-instance v3, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$2;

    .line 57
    .line 58
    invoke-direct {v3, p0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$2;-><init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->searchAlubm(JLcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;)V

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mProgressBar:Landroid/widget/ProgressBar;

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
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->online_albuminfo_listview:Landroid/widget/ListView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->online_albuminfo_listview:Landroid/widget/ListView;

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
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->online_albuminfo_listview:Landroid/widget/ListView;

    .line 19
    .line 20
    add-int/lit8 v3, p2, 0x1

    .line 21
    .line 22
    sub-int/2addr v3, v0

    .line 23
    invoke-virtual {v1, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const v1, 0x7f0a04b5

    .line 28
    .line 29
    .line 30
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Landroid/widget/TextView;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    move-exception v0

    .line 38
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 39
    .line 40
    .line 41
    :cond_0
    move-object v0, v2

    .line 42
    :goto_0
    if-nez v0, :cond_1

    .line 43
    .line 44
    return-void

    .line 45
    :cond_1
    const/4 v1, 0x1

    .line 46
    if-eq p1, v1, :cond_4

    .line 47
    .line 48
    const/4 v1, 0x2

    .line 49
    if-eq p1, v1, :cond_3

    .line 50
    .line 51
    const/4 p2, 0x3

    .line 52
    if-eq p1, p2, :cond_2

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_2
    invoke-virtual {v0, v2, v2, v2, v2}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mAdapter:Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;

    .line 60
    .line 61
    invoke-virtual {p1, p2}, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->setLoadPlayPosition(I)V

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mAdapter:Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;

    .line 66
    .line 67
    iget p1, p1, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->mCurrentPlayPosition:I

    .line 68
    .line 69
    const/4 p2, -0x1

    .line 70
    if-ne p1, p2, :cond_5

    .line 71
    .line 72
    return-void

    .line 73
    :cond_5
    invoke-static {p0, v0}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 74
    .line 75
    .line 76
    :goto_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mAdapter:Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;

    .line 77
    .line 78
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 79
    .line 80
    .line 81
    return-void
.end method

.method private setLoadPosition(I)V
    .locals 3

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mLoadPlayPosition:I

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->initHandler()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mUpdateHandler:Landroid/os/Handler;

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
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mUpdateHandler:Landroid/os/Handler;

    .line 15
    .line 16
    invoke-virtual {v1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 17
    .line 18
    .line 19
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->cancelLoadPosition()V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mList_load:Ljava/util/List;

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
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPosition()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->songPosition2DataListPosition(I)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mCurPlayPosition:I

    .line 21
    .line 22
    :goto_0
    const/4 v0, 0x1

    .line 23
    invoke-direct {p0, v0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->setListViewAnimation(II)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method private songPosition2DataListPosition(I)I
    .locals 6

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const/4 v0, -0x1

    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    return v0

    .line 17
    :cond_0
    instance-of v1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;

    .line 18
    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;

    .line 22
    .line 23
    iget-wide v1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->albumid:J

    .line 24
    .line 25
    iget-wide v3, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mAlbumId:J

    .line 26
    .line 27
    cmp-long v5, v3, v1

    .line 28
    .line 29
    if-nez v5, :cond_1

    .line 30
    .line 31
    :try_start_0
    iget-wide v1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;->id:J

    .line 32
    .line 33
    invoke-direct {p0, v1, v2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->getMusicIndexInAlbum(J)I

    .line 34
    .line 35
    .line 36
    move-result v0
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    :catch_0
    :cond_1
    return v0
.end method

.method private stopAllLoadPosition()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getHandler()Landroid/os/Handler;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$6;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$6;-><init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)V

    .line 8
    .line 9
    .line 10
    const-wide/16 v2, 0x1f4

    .line 11
    .line 12
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->lambda$initUI$0(Z)V

    return-void
.end method

.method private updatePlayBar(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->play_bar_layout:Landroid/widget/RelativeLayout;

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
    invoke-direct {p0, v0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->updatePlayBar(Z)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/Activity/BaseActivity;->darkStatus:Z

    .line 3
    .line 4
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 5
    .line 6
    .line 7
    const p1, 0x7f0d018f

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->initUI()V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->initBottomBar()V

    .line 17
    .line 18
    .line 19
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->initImageLoader()V

    .line 20
    .line 21
    .line 22
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->search()V

    .line 23
    .line 24
    .line 25
    invoke-static {p0}, Lcom/auraudio/music/tools/NetStatus;->networkStatusOK(Landroid/content/Context;)Z

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->bottomPlayBar:Lcom/auraudio/music/widget/m;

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
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mList_load:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mAdapter:Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->checkPlayPosition()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mAdapter:Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;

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
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mPlayerEventListener:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$PlayerEventListener;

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
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mPlayerEventListener:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$PlayerEventListener;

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
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mPlayerEventListener:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$PlayerEventListener;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->removeOnPlayerStateListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public updateInfo()V
    .locals 12

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->online_albuminfo_name:Landroid/widget/TextView;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mAlbumName:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mTv_ToolbarTitle:Landroid/widget/TextView;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mAlbumName:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->online_albuminfo_count:Landroid/widget/TextView;

    .line 16
    .line 17
    new-instance v1, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    iget v2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mMusicCount:I

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v2, " "

    .line 28
    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    const v3, 0x7f1306ee

    .line 37
    .line 38
    .line 39
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 51
    .line 52
    .line 53
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->logo_iv:Landroid/widget/ImageView;

    .line 54
    .line 55
    const/4 v1, 0x0

    .line 56
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 57
    .line 58
    .line 59
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->online_albuminfo_bg_big:Landroid/widget/ImageView;

    .line 60
    .line 61
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    new-instance v2, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$3;

    .line 66
    .line 67
    invoke-direct {v2, p0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$3;-><init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0, v2}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 71
    .line 72
    .line 73
    invoke-static {}, LS7/e;->y()LS7/e;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    iget-object v2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mImgPath:Ljava/lang/String;

    .line 78
    .line 79
    iget-object v3, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->online_albuminfo_album_pic:Landroid/widget/ImageView;

    .line 80
    .line 81
    iget-object v4, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->options:LS7/c;

    .line 82
    .line 83
    invoke-virtual {v0, v2, v3, v4}, LS7/e;->s(Ljava/lang/String;Landroid/widget/ImageView;LS7/c;)V

    .line 84
    .line 85
    .line 86
    new-instance v0, Lcom/auraudio/music/dingfang/MoreTextView;

    .line 87
    .line 88
    const/4 v2, 0x0

    .line 89
    invoke-direct {v0, p0, v2}, Lcom/auraudio/music/dingfang/MoreTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 90
    .line 91
    .line 92
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->online_albuminfo_introduction:Lcom/auraudio/music/dingfang/MoreTextView;

    .line 93
    .line 94
    iget-object v2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mIntroduction:Ljava/lang/String;

    .line 95
    .line 96
    invoke-virtual {v0, v2}, Lcom/auraudio/music/dingfang/MoreTextView;->setText(Ljava/lang/CharSequence;)V

    .line 97
    .line 98
    .line 99
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    iget-object v2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->online_albuminfo_introduction:Lcom/auraudio/music/dingfang/MoreTextView;

    .line 104
    .line 105
    const v3, 0x7f0603e2

    .line 106
    .line 107
    .line 108
    invoke-virtual {v0, v2, v3}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 109
    .line 110
    .line 111
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->online_albuminfo_listview:Landroid/widget/ListView;

    .line 112
    .line 113
    iget-object v2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->online_albuminfo_introduction:Lcom/auraudio/music/dingfang/MoreTextView;

    .line 114
    .line 115
    invoke-virtual {v0, v2}, Landroid/widget/ListView;->addHeaderView(Landroid/view/View;)V

    .line 116
    .line 117
    .line 118
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mAdapter:Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;

    .line 119
    .line 120
    if-nez v0, :cond_0

    .line 121
    .line 122
    new-instance v0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;

    .line 123
    .line 124
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;-><init>(Landroid/content/Context;)V

    .line 125
    .line 126
    .line 127
    iput-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mAdapter:Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;

    .line 128
    .line 129
    iget-object v2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->online_albuminfo_listview:Landroid/widget/ListView;

    .line 130
    .line 131
    invoke-virtual {v2, v0}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 132
    .line 133
    .line 134
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->online_albuminfo_play:Landroid/widget/ImageButton;

    .line 135
    .line 136
    iget v2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->isFav:I

    .line 137
    .line 138
    const/4 v3, 0x1

    .line 139
    if-ne v2, v3, :cond_1

    .line 140
    .line 141
    const v2, 0x7f0801ce

    .line 142
    .line 143
    .line 144
    goto :goto_0

    .line 145
    :cond_1
    const v2, 0x7f0801ca

    .line 146
    .line 147
    .line 148
    :goto_0
    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 149
    .line 150
    .line 151
    iget-wide v8, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mPrice:D

    .line 152
    .line 153
    const-wide/16 v4, 0x0

    .line 154
    .line 155
    cmpl-double v0, v8, v4

    .line 156
    .line 157
    if-lez v0, :cond_2

    .line 158
    .line 159
    const/4 v7, 0x1

    .line 160
    goto :goto_1

    .line 161
    :cond_2
    const/4 v7, 0x0

    .line 162
    :goto_1
    iget-object v4, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mAdapter:Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;

    .line 163
    .line 164
    iget-object v5, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->list_list_music:Ljava/util/List;

    .line 165
    .line 166
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mResultData:Ljava/lang/Object;

    .line 167
    .line 168
    move-object v6, v0

    .line 169
    check-cast v6, Lorg/json/JSONObject;

    .line 170
    .line 171
    iget-wide v10, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->productId:J

    .line 172
    .line 173
    invoke-virtual/range {v4 .. v11}, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->setData(Ljava/util/List;Lorg/json/JSONObject;ZDJ)V

    .line 174
    .line 175
    .line 176
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->checkPlayPosition()V

    .line 177
    .line 178
    .line 179
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->mAdapter:Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;

    .line 180
    .line 181
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 182
    .line 183
    .line 184
    return-void
.end method
