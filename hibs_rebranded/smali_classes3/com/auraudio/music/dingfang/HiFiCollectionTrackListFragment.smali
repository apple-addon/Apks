.class public Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;
.super LM6/y;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;,
        Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$PlayerEventListener;,
        Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MOnItemClickListener;
    }
.end annotation


# static fields
.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field private final ANIMATION_CANCEL:I

.field private final ANIMATION_LOAD:I

.field private final ANIMATION_PLAY_OR_PAUSE:I

.field private arrayMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lorg/json/JSONArray;",
            ">;"
        }
    .end annotation
.end field

.field private count:I

.field private isLoading:Z

.field private lastResultCount:I

.field private mContext:Landroid/content/Context;

.field private mCurPlayPosition:I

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

.field private mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field private mOnItemClickListener:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MOnItemClickListener;

.field private mPlayerEventListener:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$PlayerEventListener;

.field private myListViewAdapter:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;

.field private singerclassify_lv:Landroid/widget/ListView;

.field private singerclassify_mBar:Landroid/widget/ProgressBar;

.field private startPos:I

.field private textView:Landroid/widget/TextView;

.field private trackList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, LM6/y;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->startPos:I

    .line 6
    .line 7
    const/16 v1, 0x1e

    .line 8
    .line 9
    iput v1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->count:I

    .line 10
    .line 11
    const/4 v1, -0x1

    .line 12
    iput v1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->lastResultCount:I

    .line 13
    .line 14
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->isLoading:Z

    .line 15
    .line 16
    new-instance v0, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->trackList:Ljava/util/List;

    .line 22
    .line 23
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->arrayMap:Ljava/util/Map;

    .line 29
    .line 30
    iput v1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->mCurPlayPosition:I

    .line 31
    .line 32
    iput v1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->mLoadPlayPosition:I

    .line 33
    .line 34
    const/4 v0, 0x1

    .line 35
    iput v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->ANIMATION_PLAY_OR_PAUSE:I

    .line 36
    .line 37
    const/4 v0, 0x2

    .line 38
    iput v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->ANIMATION_LOAD:I

    .line 39
    .line 40
    const/4 v0, 0x3

    .line 41
    iput v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->ANIMATION_CANCEL:I

    .line 42
    .line 43
    new-instance v0, Ljava/util/ArrayList;

    .line 44
    .line 45
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 46
    .line 47
    .line 48
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->mList_load:Ljava/util/List;

    .line 49
    .line 50
    new-instance v0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$PlayerEventListener;

    .line 51
    .line 52
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$PlayerEventListener;-><init>(Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;)V

    .line 53
    .line 54
    .line 55
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->mPlayerEventListener:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$PlayerEventListener;

    .line 56
    .line 57
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->isLoading:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->lastResultCount:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$102(Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->lastResultCount:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$1100()Lorg/apache/log4j/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$1200(Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;Ljava/lang/String;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1300(Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->setLoadPosition(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1400(Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->playsong(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1500(Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;)Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->myListViewAdapter:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1600(Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->setPlayOrPausePlayAnimation(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1700(Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->cancelLoadPosition()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1800(Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->checkPlayPosition()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->count:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->requestData(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$400(Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;)Landroid/widget/ProgressBar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->singerclassify_mBar:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->startPos:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$600(Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->arrayMap:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$700(Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->trackList:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$800(Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->onRequestSuccess(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$900(Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->onRequestFailed()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private cancelLoadPosition()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->mList_load:Ljava/util/List;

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
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->mList_load:Ljava/util/List;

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
    invoke-direct {p0, v2, v1}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->setListViewAnimation(II)V

    .line 24
    .line 25
    .line 26
    add-int/lit8 v0, v0, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->mList_load:Ljava/util/List;

    .line 30
    .line 31
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 32
    .line 33
    .line 34
    return-void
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
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-nez v1, :cond_1

    .line 21
    .line 22
    return-void

    .line 23
    :cond_1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->indexOf(Ljava/lang/Object;)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->myListViewAdapter:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;

    .line 32
    .line 33
    invoke-virtual {v1, v0}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;->setLoadPlayPosition(I)V

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->myListViewAdapter:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;

    .line 37
    .line 38
    invoke-virtual {v1, v0}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;->setCurrentPlayPosition(I)V

    .line 39
    .line 40
    .line 41
    const/4 v1, 0x1

    .line 42
    invoke-direct {p0, v1}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->setPlayOrPausePlayAnimation(Z)V

    .line 43
    .line 44
    .line 45
    iget v1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->mCurPlayPosition:I

    .line 46
    .line 47
    const/4 v2, -0x1

    .line 48
    if-eq v1, v2, :cond_2

    .line 49
    .line 50
    if-eq v1, v0, :cond_2

    .line 51
    .line 52
    const/4 v2, 0x3

    .line 53
    invoke-direct {p0, v2, v1}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->setListViewAnimation(II)V

    .line 54
    .line 55
    .line 56
    :cond_2
    iput v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->mCurPlayPosition:I

    .line 57
    .line 58
    return-void
.end method

.method private downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const v0, 0x7f08048f

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v0}, LI2/f;->x0(I)LI2/f;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1, p2}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method private getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->trackList:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lez v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->trackList:Ljava/util/List;

    .line 20
    .line 21
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eq v0, v1, :cond_1

    .line 26
    .line 27
    :cond_0
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getInstance()Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const-string v1, "MyFav"

    .line 32
    .line 33
    iget-object v2, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->trackList:Ljava/util/List;

    .line 34
    .line 35
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getMediaListForCustomAudio(Ljava/lang/String;Ljava/util/List;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 40
    .line 41
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 42
    .line 43
    return-object v0
.end method

.method private onRequestFailed()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->singerclassify_lv:Landroid/widget/ListView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->singerclassify_mBar:Landroid/widget/ProgressBar;

    .line 8
    .line 9
    const/16 v2, 0x8

    .line 10
    .line 11
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->trackList:Ljava/util/List;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->textView:Landroid/widget/TextView;

    .line 26
    .line 27
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 28
    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->textView:Landroid/widget/TextView;

    .line 32
    .line 33
    const-string v2, "\u5f53\u524d\u65e0\u6536\u85cf\u6b4c\u66f2"

    .line 34
    .line 35
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->textView:Landroid/widget/TextView;

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 41
    .line 42
    .line 43
    :goto_1
    iput-boolean v1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->isLoading:Z

    .line 44
    .line 45
    return-void
.end method

.method private onRequestSuccess(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->myListViewAdapter:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;->access$1000(Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->singerclassify_lv:Landroid/widget/ListView;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->singerclassify_mBar:Landroid/widget/ProgressBar;

    .line 13
    .line 14
    const/16 v2, 0x8

    .line 15
    .line 16
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 17
    .line 18
    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-nez p1, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->textView:Landroid/widget/TextView;

    .line 29
    .line 30
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->textView:Landroid/widget/TextView;

    .line 35
    .line 36
    const-string v0, "\u5f53\u524d\u65e0\u6536\u85cf\u6b4c\u66f2"

    .line 37
    .line 38
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->textView:Landroid/widget/TextView;

    .line 42
    .line 43
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 44
    .line 45
    .line 46
    :goto_1
    const/4 p1, 0x0

    .line 47
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 48
    .line 49
    iput-boolean v1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->isLoading:Z

    .line 50
    .line 51
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->checkPlayPosition()V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method private playsong(I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-le v0, p1, :cond_0

    .line 16
    .line 17
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;->play()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->startAudioPlayActivityIfAllowed(Landroid/content/Context;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    return-void
.end method

.method private registerEventBus()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->register(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method private requestData(Z)V
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iput p1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->startPos:I

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->arrayMap:Ljava/util/Map;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->singerclassify_mBar:Landroid/widget/ProgressBar;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->trackList:Ljava/util/List;

    .line 18
    .line 19
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    iput p1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->startPos:I

    .line 24
    .line 25
    :goto_0
    const/4 p1, 0x1

    .line 26
    iput-boolean p1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->isLoading:Z

    .line 27
    .line 28
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->getInstance()Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iget v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->startPos:I

    .line 33
    .line 34
    iget v1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->count:I

    .line 35
    .line 36
    new-instance v2, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$2;

    .line 37
    .line 38
    invoke-direct {v2, p0}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$2;-><init>(Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1, v0, v1, v2}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->getTrackCollection(IILcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestJSONArrayDataListener;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method private setListViewAnimation(II)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->singerclassify_lv:Landroid/widget/ListView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->singerclassify_lv:Landroid/widget/ListView;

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
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->singerclassify_lv:Landroid/widget/ListView;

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
    invoke-virtual {v0}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter$ViewHolder;

    .line 31
    .line 32
    iget-object v0, v0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter$ViewHolder;->singerclassify_name_tv:Landroid/widget/TextView;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move-object v0, v2

    .line 36
    :goto_0
    if-nez v0, :cond_1

    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    const/4 v1, 0x1

    .line 40
    if-eq p1, v1, :cond_4

    .line 41
    .line 42
    const/4 v1, 0x2

    .line 43
    if-eq p1, v1, :cond_3

    .line 44
    .line 45
    const/4 p2, 0x3

    .line 46
    if-eq p1, p2, :cond_2

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    invoke-virtual {v0, v2, v2, v2, v2}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->myListViewAdapter:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;

    .line 54
    .line 55
    invoke-virtual {p1, p2}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;->setLoadPlayPosition(I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/AnimationTool;->setLoadPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 63
    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->myListViewAdapter:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;

    .line 67
    .line 68
    iget p1, p1, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;->mCurrentPlayPosition:I

    .line 69
    .line 70
    const/4 p2, -0x1

    .line 71
    if-ne p1, p2, :cond_5

    .line 72
    .line 73
    return-void

    .line 74
    :cond_5
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 79
    .line 80
    .line 81
    :goto_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->myListViewAdapter:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;

    .line 82
    .line 83
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 84
    .line 85
    .line 86
    return-void
.end method

.method private setLoadPosition(I)V
    .locals 2

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->mLoadPlayPosition:I

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->cancelLoadPosition()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->mList_load:Ljava/util/List;

    .line 7
    .line 8
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->myListViewAdapter:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;->setLoadPlayPosition(I)V

    .line 18
    .line 19
    .line 20
    const/4 v0, 0x2

    .line 21
    invoke-direct {p0, v0, p1}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->setListViewAnimation(II)V

    .line 22
    .line 23
    .line 24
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
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 12
    .line 13
    .line 14
    move-result-object p1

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
    iget p1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->mCurPlayPosition:I

    .line 21
    .line 22
    :goto_0
    const/4 v0, 0x1

    .line 23
    invoke-direct {p0, v0, p1}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->setListViewAnimation(II)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method private unregisterEventBus()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->unregister(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method


# virtual methods
.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 0

    .line 1
    const p2, 0x7f0d0293

    .line 2
    .line 3
    .line 4
    const/4 p3, 0x0

    .line 5
    invoke-virtual {p1, p2, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    iput-object p2, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->mContext:Landroid/content/Context;

    .line 14
    .line 15
    const p2, 0x7f0a07bf

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    check-cast p2, Landroid/widget/ListView;

    .line 23
    .line 24
    iput-object p2, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->singerclassify_lv:Landroid/widget/ListView;

    .line 25
    .line 26
    const p2, 0x7f0a0897

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    check-cast p2, Landroid/widget/TextView;

    .line 34
    .line 35
    iput-object p2, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->textView:Landroid/widget/TextView;

    .line 36
    .line 37
    const p2, 0x7f0a07c0

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    check-cast p2, Landroid/widget/ProgressBar;

    .line 45
    .line 46
    iput-object p2, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->singerclassify_mBar:Landroid/widget/ProgressBar;

    .line 47
    .line 48
    iget-object p2, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->textView:Landroid/widget/TextView;

    .line 49
    .line 50
    const/16 p3, 0x8

    .line 51
    .line 52
    invoke-virtual {p2, p3}, Landroid/view/View;->setVisibility(I)V

    .line 53
    .line 54
    .line 55
    new-instance p2, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;

    .line 56
    .line 57
    invoke-direct {p2, p0}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;-><init>(Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;)V

    .line 58
    .line 59
    .line 60
    iput-object p2, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->myListViewAdapter:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;

    .line 61
    .line 62
    iget-object p3, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->singerclassify_lv:Landroid/widget/ListView;

    .line 63
    .line 64
    invoke-virtual {p3, p2}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 65
    .line 66
    .line 67
    new-instance p2, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MOnItemClickListener;

    .line 68
    .line 69
    invoke-direct {p2, p0}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MOnItemClickListener;-><init>(Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;)V

    .line 70
    .line 71
    .line 72
    iput-object p2, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->mOnItemClickListener:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MOnItemClickListener;

    .line 73
    .line 74
    iget-object p3, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->singerclassify_lv:Landroid/widget/ListView;

    .line 75
    .line 76
    invoke-virtual {p3, p2}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 77
    .line 78
    .line 79
    iget-object p2, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->singerclassify_lv:Landroid/widget/ListView;

    .line 80
    .line 81
    new-instance p3, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$1;

    .line 82
    .line 83
    invoke-direct {p3, p0}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$1;-><init>(Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p2, p3}, Landroid/widget/AbsListView;->setOnScrollListener(Landroid/widget/AbsListView$OnScrollListener;)V

    .line 87
    .line 88
    .line 89
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->registerEventBus()V

    .line 90
    .line 91
    .line 92
    const/4 p2, 0x1

    .line 93
    invoke-direct {p0, p2}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->requestData(Z)V

    .line 94
    .line 95
    .line 96
    return-object p1
.end method

.method public onDestroyView()V
    .locals 0

    .line 1
    invoke-super {p0}, LM6/y;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->unregisterEventBus()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onEvent(Lcom/auraudio/music/smartplayer/online/DingFan/HiFiCollectionMessage;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiCollectionMessage;->getType()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    sget v0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->COLLECTION_TRACK:I

    .line 6
    .line 7
    if-ne p1, v0, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->requestData(Z)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 2
    .line 3
    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->myListViewAdapter:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onStart()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->myListViewAdapter:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->checkPlayPosition()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->myListViewAdapter:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$MyListViewAdapter;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->mPlayerEventListener:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$PlayerEventListener;

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->addOnPlayerStateListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public onStop()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onStop()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->mPlayerEventListener:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$PlayerEventListener;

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
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment;->mPlayerEventListener:Lcom/auraudio/music/dingfang/HiFiCollectionTrackListFragment$PlayerEventListener;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->removeOnPlayerStateListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method
