.class public Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;
.super Lcom/auraudio/music/ui/fragment/L0;
.source "SourceFile"


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "ValidFragment"
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "HiFiSearchInfoFragment"


# instance fields
.field private final ANIMATION_CANCEL:I

.field private final ANIMATION_LOAD:I

.field private final ANIMATION_PLAY_OR_PAUSE:I

.field private isLoading:Z

.field private jsonObjectAll:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;"
        }
    .end annotation
.end field

.field private jsonObjectMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;>;"
        }
    .end annotation
.end field

.field private limit:I

.field private linearLayoutManager:Landroidx/recyclerview/widget/LinearLayoutManager;

.field private mActivity:Landroid/app/Activity;

.field private mAdapter:Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;

.field private mCurPlayPosition:I

.field mIsFragmentHidden:Z

.field mIsNeedToUpdate:Z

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
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation
.end field

.field private mOnlineResultTotalCount:I

.field private mPlayerEventListener:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener;

.field private mRecyclerView:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

.field private mSearchName:Ljava/lang/String;

.field private mType:Ljava/lang/String;

.field private mUpdateHandler:Landroid/os/Handler;

.field private progressBar:Landroid/widget/ProgressBar;

.field private search_count:Landroid/widget/TextView;

.field private startPos:I


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/L0;-><init>()V

    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mIsFragmentHidden:Z

    const/4 v1, 0x0

    .line 3
    iput-boolean v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mIsNeedToUpdate:Z

    const/16 v2, 0x1e

    .line 4
    iput v2, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->limit:I

    .line 5
    iput-boolean v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->isLoading:Z

    .line 6
    const-string v2, ""

    iput-object v2, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mType:Ljava/lang/String;

    .line 7
    iput-object v2, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mSearchName:Ljava/lang/String;

    .line 8
    iput v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mOnlineResultTotalCount:I

    .line 9
    iput v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->startPos:I

    .line 10
    new-instance v1, Ljava/util/LinkedHashMap;

    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->jsonObjectMap:Ljava/util/Map;

    .line 11
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->jsonObjectAll:Ljava/util/List;

    .line 12
    new-instance v1, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener;

    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener;-><init>(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;)V

    iput-object v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mPlayerEventListener:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener;

    const/4 v1, -0x1

    .line 13
    iput v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mCurPlayPosition:I

    .line 14
    iput v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mLoadPlayPosition:I

    .line 15
    iput v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->ANIMATION_PLAY_OR_PAUSE:I

    const/4 v0, 0x2

    .line 16
    iput v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->ANIMATION_LOAD:I

    const/4 v0, 0x3

    .line 17
    iput v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->ANIMATION_CANCEL:I

    .line 18
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mList_load:Ljava/util/List;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ValidFragment"
        }
    .end annotation

    .line 19
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/L0;-><init>()V

    const/4 v0, 0x1

    .line 20
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mIsFragmentHidden:Z

    const/4 v1, 0x0

    .line 21
    iput-boolean v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mIsNeedToUpdate:Z

    const/16 v2, 0x1e

    .line 22
    iput v2, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->limit:I

    .line 23
    iput-boolean v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->isLoading:Z

    .line 24
    const-string v2, ""

    iput-object v2, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mType:Ljava/lang/String;

    .line 25
    iput-object v2, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mSearchName:Ljava/lang/String;

    .line 26
    iput v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mOnlineResultTotalCount:I

    .line 27
    iput v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->startPos:I

    .line 28
    new-instance v1, Ljava/util/LinkedHashMap;

    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->jsonObjectMap:Ljava/util/Map;

    .line 29
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->jsonObjectAll:Ljava/util/List;

    .line 30
    new-instance v1, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener;

    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener;-><init>(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;)V

    iput-object v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mPlayerEventListener:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener;

    const/4 v1, -0x1

    .line 31
    iput v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mCurPlayPosition:I

    .line 32
    iput v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mLoadPlayPosition:I

    .line 33
    iput v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->ANIMATION_PLAY_OR_PAUSE:I

    const/4 v0, 0x2

    .line 34
    iput v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->ANIMATION_LOAD:I

    const/4 v0, 0x3

    .line 35
    iput v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->ANIMATION_CANCEL:I

    .line 36
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mList_load:Ljava/util/List;

    .line 37
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mType:Ljava/lang/String;

    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->startPos:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->jsonObjectMap:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->requestSearchData(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1100(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;)Landroid/widget/ProgressBar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->progressBar:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1200(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->setListViewAnimation(II)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1300(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->setPlayOrPausePlayAnimation(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1400(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->cancelLoadPosition()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1500(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->checkPlayPosition()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1600(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mLoadPlayPosition:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->jsonObjectAll:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mOnlineResultTotalCount:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$302(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mOnlineResultTotalCount:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$400(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->searchSuccess(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$500(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->searchFail()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$600(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->onClickItem(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$700(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->onClickOptionButton(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$800(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->isLoading:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$900(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;)Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mAdapter:Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;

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
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mList_load:Ljava/util/List;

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
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mList_load:Ljava/util/List;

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
    invoke-direct {p0, v2, v1}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->setListViewAnimation(II)V

    .line 24
    .line 25
    .line 26
    add-int/lit8 v0, v0, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mList_load:Ljava/util/List;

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
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mAdapter:Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;

    .line 32
    .line 33
    invoke-virtual {v1, v0}, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->setLoadPlayPosition(I)V

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mAdapter:Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;

    .line 37
    .line 38
    invoke-virtual {v1, v0}, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->setCurrentPlayPosition(I)V

    .line 39
    .line 40
    .line 41
    const/4 v1, 0x1

    .line 42
    invoke-direct {p0, v1}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->setPlayOrPausePlayAnimation(Z)V

    .line 43
    .line 44
    .line 45
    iget v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mCurPlayPosition:I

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
    invoke-direct {p0, v2, v1}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->setListViewAnimation(II)V

    .line 54
    .line 55
    .line 56
    :cond_2
    iput v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mCurPlayPosition:I

    .line 57
    .line 58
    return-void
.end method

.method private getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->jsonObjectAll:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->jsonObjectAll:Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eq v0, v1, :cond_1

    .line 20
    .line 21
    :cond_0
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getInstance()Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mSearchName:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v2, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->jsonObjectAll:Ljava/util/List;

    .line 28
    .line 29
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getMediaListForSearchAudio(Ljava/lang/String;Ljava/util/List;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 34
    .line 35
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 36
    .line 37
    return-object v0
.end method

.method private initHandler()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mUpdateHandler:Landroid/os/Handler;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$5;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$5;-><init>(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mUpdateHandler:Landroid/os/Handler;

    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method private initRecyclerView()V
    .locals 2

    .line 1
    new-instance v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->linearLayoutManager:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mAdapter:Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;

    .line 13
    .line 14
    new-instance v1, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$2;

    .line 15
    .line 16
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$2;-><init>(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->setOnItemClickListener(Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$OnItemClickListener;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mRecyclerView:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 23
    .line 24
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->linearLayoutManager:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mRecyclerView:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 30
    .line 31
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mAdapter:Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mAdapter:Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;

    .line 37
    .line 38
    new-instance v1, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$3;

    .line 39
    .line 40
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$3;-><init>(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->setOnOptionClickListener(Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$OnOptionClickListener;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mRecyclerView:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 47
    .line 48
    new-instance v1, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$4;

    .line 49
    .line 50
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$4;-><init>(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$t;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method private initUI(Landroid/view/View;)V
    .locals 3

    .line 1
    const v0, 0x7f0a06ee

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mRecyclerView:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 11
    .line 12
    const v0, 0x7f0a06b6

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/widget/ProgressBar;

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->progressBar:Landroid/widget/ProgressBar;

    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mRecyclerView:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 24
    .line 25
    const/4 v1, 0x1

    .line 26
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setFastScrollEnabled(Z)V

    .line 27
    .line 28
    .line 29
    new-instance v0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;

    .line 30
    .line 31
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    iget-object v2, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mType:Ljava/lang/String;

    .line 36
    .line 37
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    iput-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mAdapter:Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;

    .line 41
    .line 42
    const v0, 0x7f0a077b

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    check-cast p1, Landroid/widget/TextView;

    .line 50
    .line 51
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->search_count:Landroid/widget/TextView;

    .line 52
    .line 53
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mRecyclerView:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 54
    .line 55
    const/4 v0, 0x0

    .line 56
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setFastScrollEnabled(Z)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method private onClickItem(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mType:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "TRACKS"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    invoke-static {}, Lcom/auraudio/music/tools/SettingItemTool;->get()Lcom/auraudio/music/tools/SettingItemTool;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const/4 v1, 0x0

    .line 30
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/tools/SettingItemTool;->goToLogin(Landroid/app/Activity;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isPlaying()Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mAdapter:Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;

    .line 45
    .line 46
    iget v0, v0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->mCurrentPlayPosition:I

    .line 47
    .line 48
    if-ne v0, p1, :cond_1

    .line 49
    .line 50
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    check-cast p1, Lcom/auraudio/music/dingfang/HiFiSearchActivity;

    .line 55
    .line 56
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/BaseActivity;->startAudioPlayActivity()V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->playSong(I)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mType:Ljava/lang/String;

    .line 65
    .line 66
    const-string v1, "ALBUMS"

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-eqz v0, :cond_3

    .line 73
    .line 74
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->jsonObjectAll:Ljava/util/List;

    .line 75
    .line 76
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    check-cast p1, Lorg/json/JSONObject;

    .line 81
    .line 82
    invoke-virtual {p0, p1}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->startAlbumInfoActivity(Lorg/json/JSONObject;)V

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mType:Ljava/lang/String;

    .line 87
    .line 88
    const-string v1, "ARTISTS"

    .line 89
    .line 90
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    if-eqz v0, :cond_4

    .line 95
    .line 96
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->jsonObjectAll:Ljava/util/List;

    .line 97
    .line 98
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    check-cast p1, Lorg/json/JSONObject;

    .line 103
    .line 104
    invoke-virtual {p0, p1}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->startArtistInfoActivity(Lorg/json/JSONObject;)V

    .line 105
    .line 106
    .line 107
    :cond_4
    :goto_0
    return-void
.end method

.method private onClickOptionButton(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mType:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "TRACKS"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->jsonObjectAll:Ljava/util/List;

    .line 26
    .line 27
    invoke-static {v0, v1, p1}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->showOptionMenuForSearchAudio(Landroid/content/Context;Ljava/util/List;I)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/SettingItemTool;->get()Lcom/auraudio/music/tools/SettingItemTool;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const/4 v1, 0x0

    .line 40
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/tools/SettingItemTool;->goToLogin(Landroid/app/Activity;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    :cond_1
    :goto_0
    return-void
.end method

.method private playSong(I)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->setLoadPosition(I)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->init()V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    if-ltz p1, :cond_0

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    add-int/lit8 v1, v1, -0x1

    .line 32
    .line 33
    if-gt p1, v1, :cond_0

    .line 34
    .line 35
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 40
    .line 41
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->insertAndPlay(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    new-instance p1, Ljava/lang/Exception;

    .line 46
    .line 47
    const-string v0, "mediaList is null or position out of bounds"

    .line 48
    .line 49
    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 53
    .line 54
    .line 55
    :cond_1
    :goto_0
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

.method private requestSearchData(Z)V
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->isLoading:Z

    .line 3
    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->progressBar:Landroid/widget/ProgressBar;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->jsonObjectMap:Ljava/util/Map;

    .line 13
    .line 14
    invoke-interface {p1}, Ljava/util/Map;->clear()V

    .line 15
    .line 16
    .line 17
    iput v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->startPos:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->jsonObjectAll:Ljava/util/List;

    .line 21
    .line 22
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    iput p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->startPos:I

    .line 27
    .line 28
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-static {p1}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/helpers/SearchOnlineHelper;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mSearchName:Ljava/lang/String;

    .line 37
    .line 38
    iget-object v2, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mType:Ljava/lang/String;

    .line 39
    .line 40
    iget v3, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->startPos:I

    .line 41
    .line 42
    iget v4, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->limit:I

    .line 43
    .line 44
    new-instance v5, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$1;

    .line 45
    .line 46
    invoke-direct {v5, p0}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$1;-><init>(Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual/range {v0 .. v5}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->search(Ljava/lang/String;Ljava/lang/String;IILcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method private searchFail()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->isLoading:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->progressBar:Landroid/widget/ProgressBar;

    .line 5
    .line 6
    const/16 v1, 0x8

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private searchSuccess(Ljava/util/List;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lorg/json/JSONObject;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x2

    .line 3
    iget-object v2, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mAdapter:Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;

    .line 4
    .line 5
    invoke-virtual {v2, p1}, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->setData(Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->progressBar:Landroid/widget/ProgressBar;

    .line 9
    .line 10
    const/16 v2, 0x8

    .line 11
    .line 12
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 13
    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    iput-boolean p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->isLoading:Z

    .line 17
    .line 18
    iget-object v2, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mActivity:Landroid/app/Activity;

    .line 19
    .line 20
    if-eqz v2, :cond_3

    .line 21
    .line 22
    invoke-virtual {v2}, Landroid/app/Activity;->isFinishing()Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mType:Ljava/lang/String;

    .line 30
    .line 31
    const-string v3, "TRACKS"

    .line 32
    .line 33
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    const v3, 0x7f130317

    .line 38
    .line 39
    .line 40
    if-eqz v2, :cond_1

    .line 41
    .line 42
    iget-object v2, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->search_count:Landroid/widget/TextView;

    .line 43
    .line 44
    iget-object v4, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mActivity:Landroid/app/Activity;

    .line 45
    .line 46
    iget v5, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mOnlineResultTotalCount:I

    .line 47
    .line 48
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 49
    .line 50
    .line 51
    move-result-object v5

    .line 52
    new-array v1, v1, [Ljava/lang/Object;

    .line 53
    .line 54
    const-string v6, "\u6b4c\u66f2"

    .line 55
    .line 56
    aput-object v6, v1, p1

    .line 57
    .line 58
    aput-object v5, v1, v0

    .line 59
    .line 60
    invoke-virtual {v4, v3, v1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {v2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    iget-object v2, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mType:Ljava/lang/String;

    .line 69
    .line 70
    const-string v4, "ALBUMS"

    .line 71
    .line 72
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    if-eqz v2, :cond_2

    .line 77
    .line 78
    iget-object v2, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->search_count:Landroid/widget/TextView;

    .line 79
    .line 80
    iget-object v4, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mActivity:Landroid/app/Activity;

    .line 81
    .line 82
    iget v5, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mOnlineResultTotalCount:I

    .line 83
    .line 84
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 85
    .line 86
    .line 87
    move-result-object v5

    .line 88
    new-array v1, v1, [Ljava/lang/Object;

    .line 89
    .line 90
    const-string v6, "\u4e13\u8f91"

    .line 91
    .line 92
    aput-object v6, v1, p1

    .line 93
    .line 94
    aput-object v5, v1, v0

    .line 95
    .line 96
    invoke-virtual {v4, v3, v1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-virtual {v2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 101
    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_2
    iget-object v2, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mType:Ljava/lang/String;

    .line 105
    .line 106
    const-string v4, "ARTISTS"

    .line 107
    .line 108
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v2

    .line 112
    if-eqz v2, :cond_3

    .line 113
    .line 114
    iget-object v2, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->search_count:Landroid/widget/TextView;

    .line 115
    .line 116
    iget-object v4, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mActivity:Landroid/app/Activity;

    .line 117
    .line 118
    iget v5, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mOnlineResultTotalCount:I

    .line 119
    .line 120
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 121
    .line 122
    .line 123
    move-result-object v5

    .line 124
    new-array v1, v1, [Ljava/lang/Object;

    .line 125
    .line 126
    const-string v6, "\u6b4c\u624b"

    .line 127
    .line 128
    aput-object v6, v1, p1

    .line 129
    .line 130
    aput-object v5, v1, v0

    .line 131
    .line 132
    invoke-virtual {v4, v3, v1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    invoke-virtual {v2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 137
    .line 138
    .line 139
    :cond_3
    :goto_0
    return-void
.end method

.method private setListViewAnimation(II)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->linearLayoutManager:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {v0}, Landroidx/recyclerview/widget/LinearLayoutManager;->findFirstVisibleItemPosition()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    sub-int v0, p2, v0

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    if-ltz v0, :cond_3

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mRecyclerView:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 16
    .line 17
    invoke-virtual {v0, p2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    iget-object v2, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mRecyclerView:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 24
    .line 25
    if-nez v2, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-virtual {v2, v0}, Landroidx/recyclerview/widget/RecyclerView;->getChildViewHolder(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$E;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    if-eqz v2, :cond_3

    .line 33
    .line 34
    iget-object v2, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mRecyclerView:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 35
    .line 36
    invoke-virtual {v2, v0}, Landroidx/recyclerview/widget/RecyclerView;->getChildViewHolder(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$E;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$HiFiSearchInfoViewHolder;

    .line 41
    .line 42
    iget-object v0, v0, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter$HiFiSearchInfoViewHolder;->primaryText:Landroid/widget/TextView;

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_2
    :goto_0
    return-void

    .line 46
    :cond_3
    move-object v0, v1

    .line 47
    :goto_1
    if-nez v0, :cond_4

    .line 48
    .line 49
    return-void

    .line 50
    :cond_4
    const/4 v2, 0x1

    .line 51
    if-eq p1, v2, :cond_7

    .line 52
    .line 53
    const/4 v2, 0x2

    .line 54
    if-eq p1, v2, :cond_6

    .line 55
    .line 56
    const/4 p2, 0x3

    .line 57
    if-eq p1, p2, :cond_5

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_5
    invoke-virtual {v0, v1, v1, v1, v1}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 61
    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_6
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mAdapter:Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;

    .line 65
    .line 66
    invoke-virtual {p1, p2}, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->setLoadPlayPosition(I)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/AnimationTool;->setLoadPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 74
    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_7
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mAdapter:Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;

    .line 78
    .line 79
    iget p1, p1, Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;->mCurrentPlayPosition:I

    .line 80
    .line 81
    const/4 p2, -0x1

    .line 82
    if-ne p1, p2, :cond_8

    .line 83
    .line 84
    return-void

    .line 85
    :cond_8
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 90
    .line 91
    .line 92
    :goto_2
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mAdapter:Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;

    .line 93
    .line 94
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 95
    .line 96
    .line 97
    return-void
.end method

.method private setLoadPosition(I)V
    .locals 3

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mLoadPlayPosition:I

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->initHandler()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mUpdateHandler:Landroid/os/Handler;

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
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mUpdateHandler:Landroid/os/Handler;

    .line 15
    .line 16
    invoke-virtual {v1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 17
    .line 18
    .line 19
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->cancelLoadPosition()V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mList_load:Ljava/util/List;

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
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iget p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mCurPlayPosition:I

    .line 21
    .line 22
    :goto_0
    const/4 v0, 0x1

    .line 23
    invoke-direct {p0, v0, p1}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->setListViewAnimation(II)V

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
.method public getType()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mType:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public onAttach(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/ui/fragment/L0;->onAttach(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mActivity:Landroid/app/Activity;

    .line 5
    .line 6
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 0
    .param p2    # Landroid/view/ViewGroup;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p3    # Landroid/os/Bundle;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    const p2, 0x7f0d017c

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
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->initUI(Landroid/view/View;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->initRecyclerView()V

    .line 13
    .line 14
    .line 15
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->registerEventBus()V

    .line 16
    .line 17
    .line 18
    return-object p1
.end method

.method public onDestroyView()V
    .locals 0

    .line 1
    invoke-super {p0}, LM6/y;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->unregisterEventBus()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onEvent(LH4/h;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    invoke-virtual {p1}, LH4/h;->d()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0xd

    .line 6
    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {p1}, LH4/h;->c()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Ljava/lang/String;

    .line 15
    .line 16
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mSearchName:Ljava/lang/String;

    .line 17
    .line 18
    iget-boolean p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mIsFragmentHidden:Z

    .line 19
    .line 20
    if-nez p1, :cond_1

    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->requestSearchData(Z)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 p1, 0x1

    .line 28
    iput-boolean p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mIsNeedToUpdate:Z

    .line 29
    .line 30
    :goto_0
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mIsFragmentHidden:Z

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-boolean p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mIsNeedToUpdate:Z

    .line 10
    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->requestSearchData(Z)V

    .line 15
    .line 16
    .line 17
    iput-boolean p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mIsNeedToUpdate:Z

    .line 18
    .line 19
    :cond_1
    :goto_0
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_2

    .line 28
    .line 29
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 34
    .line 35
    .line 36
    :cond_2
    return-void
.end method

.method public onStart()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mType:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "TRACKS"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mAdapter:Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->checkPlayPosition()V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mAdapter:Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;

    .line 19
    .line 20
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mPlayerEventListener:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener;

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->addOnPlayerStateListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onStart()V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public onStop()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onStop()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mPlayerEventListener:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener;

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
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mPlayerEventListener:Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment$PlayerEventListener;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->removeOnPlayerStateListener(Lcom/auraudio/music/smartplayer/SmartPlayer$OnPlayerStateListener;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public startAlbumInfoActivity(Lorg/json/JSONObject;)V
    .locals 3

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/model/ItemModel;->createForSearchAlbum(Lorg/json/JSONObject;)Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Landroid/content/Intent;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mActivity:Landroid/app/Activity;

    .line 8
    .line 9
    const-class v2, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 10
    .line 11
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 12
    .line 13
    .line 14
    const-string v1, "contentid"

    .line 15
    .line 16
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mContentId:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public startArtistInfoActivity(Lorg/json/JSONObject;)V
    .locals 4

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/model/ItemModel;->createForSearchArtist(Lorg/json/JSONObject;)Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Landroid/content/Intent;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-class v2, Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 12
    .line 13
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 14
    .line 15
    .line 16
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mContentId:Ljava/lang/String;

    .line 17
    .line 18
    invoke-static {v1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 19
    .line 20
    .line 21
    move-result-wide v1

    .line 22
    const-string v3, "ArtistId"

    .line 23
    .line 24
    invoke-virtual {v0, v3, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 25
    .line 26
    .line 27
    const-string v1, "name"

    .line 28
    .line 29
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 32
    .line 33
    .line 34
    const-string v1, "URL"

    .line 35
    .line 36
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mImageUrl:Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 39
    .line 40
    .line 41
    const-string v1, "mClassifyName"

    .line 42
    .line 43
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public updateUIForCall()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiSearchInfoFragment;->mAdapter:Lcom/auraudio/music/dingfang/HiFiSearchInfoListAdapter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
