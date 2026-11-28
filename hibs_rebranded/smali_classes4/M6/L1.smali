.class public LM6/L1;
.super Lcom/auraudio/music/ui/fragment/L0;
.source "SourceFile"


# instance fields
.field public a:Landroid/widget/TextView;

.field public b:Landroidx/recyclerview/widget/RecyclerView;

.field public c:Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;

.field public d:Ljava/lang/String;

.field public e:Z

.field public f:Z

.field public g:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field public h:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

.field public i:I

.field public j:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/music/smartplayer/model/ItemModel;",
            ">;"
        }
    .end annotation
.end field

.field public k:I


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/L0;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, LM6/L1;->d:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    iput-boolean v0, p0, LM6/L1;->e:Z

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, LM6/L1;->f:Z

    .line 13
    .line 14
    iput v0, p0, LM6/L1;->i:I

    .line 15
    .line 16
    new-instance v1, Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v1, p0, LM6/L1;->j:Ljava/util/Map;

    .line 22
    .line 23
    iput v0, p0, LM6/L1;->k:I

    .line 24
    .line 25
    return-void
.end method

.method public static synthetic A1(LM6/L1;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LM6/L1;->N1(Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic B1(LM6/L1;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, LM6/L1;->O1()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic C1(LM6/L1;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LM6/L1;->G1(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic E1(LM6/L1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LM6/L1;->U1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private F1()Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;
    .locals 1

    .line 1
    iget-object v0, p0, LM6/L1;->h:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, LM6/L1$c;

    .line 7
    .line 8
    invoke-direct {v0, p0}, LM6/L1$c;-><init>(LM6/L1;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, LM6/L1;->h:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 12
    .line 13
    return-object v0
.end method

.method private G1(Ljava/lang/Object;)V
    .locals 2

    .line 1
    :try_start_0
    check-cast p1, Lorg/json/JSONObject;

    .line 2
    .line 3
    const-string v0, "total"

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    iput p1, p0, LM6/L1;->k:I
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    .line 11
    :catch_0
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getInstance()Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 16
    .line 17
    invoke-static {v0}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/helpers/SearchOnlineHelper;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iget-object v0, v0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mList_Artist:Ljava/util/List;

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getItemModelListForSearchArtist(Ljava/util/List;)Ljava/util/Map;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iget-object v0, p0, LM6/L1;->j:Ljava/util/Map;

    .line 28
    .line 29
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, LM6/L1;->j:Ljava/util/Map;

    .line 33
    .line 34
    invoke-interface {v0, p1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, LM6/L1;->c:Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;

    .line 38
    .line 39
    iget v0, p0, LM6/L1;->k:I

    .line 40
    .line 41
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;->setOnlineResultTotalCount(I)V

    .line 42
    .line 43
    .line 44
    iget-object p1, p0, LM6/L1;->c:Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;

    .line 45
    .line 46
    iget-object v0, p0, LM6/L1;->g:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 47
    .line 48
    iget-object v1, p0, LM6/L1;->j:Ljava/util/Map;

    .line 49
    .line 50
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;->setDatas(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/Map;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method private synthetic M1(Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p2}, LM6/L1;->onItemClick(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic N1(Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p2}, LM6/L1;->Q1(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private P1()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/helpers/SearchOnlineHelper;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->checkCanSearchOnline()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 15
    .line 16
    invoke-static {v0}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/helpers/SearchOnlineHelper;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v1, LM6/L1$b;

    .line 21
    .line 22
    invoke-direct {v1, p0}, LM6/L1$b;-><init>(LM6/L1;)V

    .line 23
    .line 24
    .line 25
    const/16 v2, 0xa

    .line 26
    .line 27
    invoke-virtual {v0, v2, v1}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->loadMore(ILcom/auraudio/music/helpers/SearchOnlineHelper$OnLoadMoreListener;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method private Q1(I)V
    .locals 4

    .line 1
    iget-object v0, p0, LM6/L1;->c:Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;->getItemViewType(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x5

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object v0, p0, LM6/L1;->c:Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;->getItemViewType(I)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v1, 0x4

    .line 18
    if-ne v0, v1, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    iget-object v0, p0, LM6/L1;->c:Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;->getSearchAdapterHepler()Lcom/auraudio/music/helpers/SearchAdapterHelper;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0, p1}, Lcom/auraudio/music/helpers/SearchAdapterHelper;->positionToItemPosition(I)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iget-object v1, p0, LM6/L1;->c:Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;

    .line 32
    .line 33
    invoke-virtual {v1}, Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;->getSearchAdapterHepler()Lcom/auraudio/music/helpers/SearchAdapterHelper;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v1, p1}, Lcom/auraudio/music/helpers/SearchAdapterHelper;->checkItemPositionIsLocal(I)Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_2

    .line 42
    .line 43
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 44
    .line 45
    iget-object v1, p0, LM6/L1;->g:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 46
    .line 47
    const/16 v2, 0x11

    .line 48
    .line 49
    const/4 v3, 0x0

    .line 50
    invoke-static {p1, v1, v0, v2, v3}, Lcom/auraudio/music/tools/OptionMenuUtils;->showOptionMenuForType(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;IIZ)V

    .line 51
    .line 52
    .line 53
    :cond_2
    :goto_0
    return-void
.end method

.method private S1(I)V
    .locals 4

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    const-class v2, Lcom/auraudio/music/Activity/ArtistInfoActivity;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, LM6/L1;->g:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;

    .line 22
    .line 23
    new-instance v0, LH4/c;

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;->name()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    const-string v2, "d"

    .line 30
    .line 31
    invoke-direct {v0, v1, v2, p1}, LH4/c;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;)V

    .line 32
    .line 33
    .line 34
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    new-instance v1, LH4/h;

    .line 39
    .line 40
    const/4 v2, 0x0

    .line 41
    const/16 v3, 0x18

    .line 42
    .line 43
    invoke-direct {v1, v2, v3, v0}, LH4/h;-><init>(IILjava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1, v1}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method private T1(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, LM6/L1;->Z1()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->searchArtist(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, LM6/L1;->g:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 13
    .line 14
    invoke-direct {p0}, LM6/L1;->F1()Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private U1()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, LM6/L1;->i:I

    .line 3
    .line 4
    invoke-direct {p0}, LM6/L1;->updateUI()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private V1(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/helpers/SearchOnlineHelper;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, LM6/L1$a;

    .line 8
    .line 9
    invoke-direct {v1, p0}, LM6/L1$a;-><init>(LM6/L1;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->searchArtist(Ljava/lang/String;Lcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private W1()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LM6/L1;->f:Z

    .line 3
    .line 4
    iget-object v0, p0, LM6/L1;->d:Ljava/lang/String;

    .line 5
    .line 6
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    const/4 v0, 0x1

    .line 14
    iput v0, p0, LM6/L1;->i:I

    .line 15
    .line 16
    invoke-direct {p0}, LM6/L1;->a2()V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, LM6/L1;->c:Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;->resetLocalResultItemCount()V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, LM6/L1;->d:Ljava/lang/String;

    .line 25
    .line 26
    invoke-direct {p0, v0}, LM6/L1;->T1(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 30
    .line 31
    invoke-static {v0}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/helpers/SearchOnlineHelper;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->checkCanSearchOnline()Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    iget-object v0, p0, LM6/L1;->d:Ljava/lang/String;

    .line 42
    .line 43
    invoke-direct {p0, v0}, LM6/L1;->V1(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    :cond_1
    invoke-static {}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->getInstance()Lcom/auraudio/music/helpers/InterfacePositionHelper;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    const-string v1, "Search_Artist"

    .line 51
    .line 52
    iget-object v2, p0, LM6/L1;->d:Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setSearchPosition(Ljava/lang/String;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method private X1()V
    .locals 2

    .line 1
    :try_start_0
    invoke-static {}, Landroid/os/Looper;->prepare()V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    :catch_0
    invoke-static {}, Landroid/os/Looper;->myQueue()Landroid/os/MessageQueue;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    new-instance v1, LM6/K1;

    .line 9
    .line 10
    invoke-direct {v1, p0}, LM6/K1;-><init>(LM6/L1;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/os/MessageQueue;->addIdleHandler(Landroid/os/MessageQueue$IdleHandler;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method private Z1()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/L1;->h:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, LM6/L1;->g:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, LM6/L1;->h:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method private a2()V
    .locals 5

    .line 1
    iget-object v0, p0, LM6/L1;->g:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->realSize()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iget-object v2, p0, LM6/L1;->a:Landroid/widget/TextView;

    .line 16
    .line 17
    iget v3, p0, LM6/L1;->i:I

    .line 18
    .line 19
    const/4 v4, 0x2

    .line 20
    invoke-static {v1, v2, v3, v0, v4}, Lcom/auraudio/music/Activity/Activity3/SearchSongActivity;->updateSearchText(Landroid/content/Context;Landroid/widget/TextView;III)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method private initRecyclerView()V
    .locals 4

    .line 1
    iget-object v0, p0, LM6/L1;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setHasFixedSize(Z)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Lcom/auraudio/music/widget/CommonLinearLayoutManager;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-direct {v0, v2}, Lcom/auraudio/music/widget/CommonLinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->setSmoothScrollbarEnabled(Z)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView$o;->setAutoMeasureEnabled(Z)V

    .line 20
    .line 21
    .line 22
    iget-object v2, p0, LM6/L1;->c:Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;

    .line 23
    .line 24
    new-instance v3, LM6/H1;

    .line 25
    .line 26
    invoke-direct {v3, p0}, LM6/H1;-><init>(LM6/L1;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2, v3}, Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;->setOnOptionClickListener(Landroid/view/View$OnClickListener;)V

    .line 30
    .line 31
    .line 32
    iget-object v2, p0, LM6/L1;->c:Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;

    .line 33
    .line 34
    new-instance v3, LM6/I1;

    .line 35
    .line 36
    invoke-direct {v3, p0}, LM6/I1;-><init>(LM6/L1;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v2, v3}, Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;->setOnItemClickListener(Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter$OnRecyclerItemClickListener;)V

    .line 40
    .line 41
    .line 42
    iget-object v2, p0, LM6/L1;->c:Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;

    .line 43
    .line 44
    new-instance v3, LM6/J1;

    .line 45
    .line 46
    invoke-direct {v3, p0}, LM6/J1;-><init>(LM6/L1;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2, v3}, Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;->setOnItemLongClickListener(Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter$OnRecyclerItemLongClickListener;)V

    .line 50
    .line 51
    .line 52
    iget-object v2, p0, LM6/L1;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 53
    .line 54
    invoke-virtual {v2, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, LM6/L1;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setHasFixedSize(Z)V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, LM6/L1;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 63
    .line 64
    const/4 v1, 0x0

    .line 65
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setNestedScrollingEnabled(Z)V

    .line 66
    .line 67
    .line 68
    iget-object v0, p0, LM6/L1;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 69
    .line 70
    iget-object v2, p0, LM6/L1;->c:Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;

    .line 71
    .line 72
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 73
    .line 74
    .line 75
    iget-object v0, p0, LM6/L1;->c:Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;

    .line 76
    .line 77
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;->setLoadOnlineContent(Z)V

    .line 78
    .line 79
    .line 80
    iget-object v0, p0, LM6/L1;->c:Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;

    .line 81
    .line 82
    iget-object v1, p0, LM6/L1;->g:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 83
    .line 84
    iget-object v2, p0, LM6/L1;->j:Ljava/util/Map;

    .line 85
    .line 86
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;->setDatas(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/Map;)V

    .line 87
    .line 88
    .line 89
    return-void
.end method

.method private initUI(Landroid/view/View;)V
    .locals 2

    .line 1
    const v0, 0x7f0a0962

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/ui/fragment/L0;->$(Landroid/view/View;I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/TextView;

    .line 9
    .line 10
    iput-object v0, p0, LM6/L1;->a:Landroid/widget/TextView;

    .line 11
    .line 12
    const v0, 0x7f0a06ee

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/ui/fragment/L0;->$(Landroid/view/View;I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    .line 20
    .line 21
    iput-object p1, p0, LM6/L1;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 22
    .line 23
    new-instance p1, Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;

    .line 24
    .line 25
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const/4 v1, 0x0

    .line 30
    invoke-direct {p1, v0, v1, v1}, Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;LS7/c;)V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, LM6/L1;->c:Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;

    .line 34
    .line 35
    return-void
.end method

.method private onClickOptionButton(I)V
    .locals 4

    .line 1
    iget-object v0, p0, LM6/L1;->c:Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;->getItemViewType(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x5

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object v0, p0, LM6/L1;->c:Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;->getItemViewType(I)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v1, 0x4

    .line 18
    if-ne v0, v1, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    iget-object v0, p0, LM6/L1;->c:Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;->getSearchAdapterHepler()Lcom/auraudio/music/helpers/SearchAdapterHelper;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0, p1}, Lcom/auraudio/music/helpers/SearchAdapterHelper;->positionToItemPosition(I)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iget-object v1, p0, LM6/L1;->c:Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;

    .line 32
    .line 33
    invoke-virtual {v1}, Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;->getSearchAdapterHepler()Lcom/auraudio/music/helpers/SearchAdapterHelper;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v1, p1}, Lcom/auraudio/music/helpers/SearchAdapterHelper;->checkItemPositionIsLocal(I)Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_2

    .line 42
    .line 43
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 44
    .line 45
    iget-object v1, p0, LM6/L1;->g:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 46
    .line 47
    const/16 v2, 0x11

    .line 48
    .line 49
    const/4 v3, 0x0

    .line 50
    invoke-static {p1, v1, v0, v2, v3}, Lcom/auraudio/music/tools/OptionMenuUtils;->showOptionMenuForType(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;IIZ)V

    .line 51
    .line 52
    .line 53
    :cond_2
    :goto_0
    return-void
.end method

.method private onItemClick(I)V
    .locals 3

    .line 1
    iget-object v0, p0, LM6/L1;->c:Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;->getItemViewType(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x5

    .line 8
    if-ne v0, v1, :cond_1

    .line 9
    .line 10
    iget-object v0, p0, LM6/L1;->c:Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;->getSearchAdapterHepler()Lcom/auraudio/music/helpers/SearchAdapterHelper;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0, p1}, Lcom/auraudio/music/helpers/SearchAdapterHelper;->checkItemPositionIsLocal(I)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    iget-object p1, p0, LM6/L1;->c:Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;

    .line 23
    .line 24
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;->loadMoreLocal()Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-eqz p1, :cond_4

    .line 29
    .line 30
    iget-object p1, p0, LM6/L1;->c:Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;

    .line 31
    .line 32
    iget-object v0, p0, LM6/L1;->g:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 33
    .line 34
    iget-object v1, p0, LM6/L1;->j:Ljava/util/Map;

    .line 35
    .line 36
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;->setDatas(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/Map;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    invoke-direct {p0}, LM6/L1;->P1()V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    iget-object v0, p0, LM6/L1;->c:Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;

    .line 45
    .line 46
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;->getItemViewType(I)I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    const/4 v1, 0x4

    .line 51
    if-ne v0, v1, :cond_2

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_2
    iget-object v0, p0, LM6/L1;->c:Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;

    .line 55
    .line 56
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;->getSearchAdapterHepler()Lcom/auraudio/music/helpers/SearchAdapterHelper;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {v0, p1}, Lcom/auraudio/music/helpers/SearchAdapterHelper;->checkItemPositionIsLocal(I)Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-eqz v0, :cond_3

    .line 65
    .line 66
    iget-object v0, p0, LM6/L1;->c:Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;

    .line 67
    .line 68
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;->getSearchAdapterHepler()Lcom/auraudio/music/helpers/SearchAdapterHelper;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {v0, p1}, Lcom/auraudio/music/helpers/SearchAdapterHelper;->positionToItemPosition(I)I

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    invoke-direct {p0, p1}, LM6/L1;->S1(I)V

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_3
    iget-object v0, p0, LM6/L1;->j:Ljava/util/Map;

    .line 81
    .line 82
    iget-object v1, p0, LM6/L1;->c:Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;

    .line 83
    .line 84
    invoke-virtual {v1}, Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;->getSearchAdapterHepler()Lcom/auraudio/music/helpers/SearchAdapterHelper;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    invoke-virtual {v1, p1}, Lcom/auraudio/music/helpers/SearchAdapterHelper;->positionToItemPosition(I)I

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    check-cast p1, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 101
    .line 102
    new-instance v0, Landroid/content/Intent;

    .line 103
    .line 104
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 105
    .line 106
    const-class v2, Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 107
    .line 108
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 109
    .line 110
    .line 111
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mContentId:Ljava/lang/String;

    .line 112
    .line 113
    const-string v2, "ArtistId"

    .line 114
    .line 115
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 116
    .line 117
    .line 118
    const-string v1, "name"

    .line 119
    .line 120
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 121
    .line 122
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 123
    .line 124
    .line 125
    const-string v1, "URL"

    .line 126
    .line 127
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mImageUrl:Ljava/lang/String;

    .line 128
    .line 129
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 130
    .line 131
    .line 132
    const-string v1, "mClassifyName"

    .line 133
    .line 134
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 135
    .line 136
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 137
    .line 138
    .line 139
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 140
    .line 141
    .line 142
    :cond_4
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

.method private updateUI()V
    .locals 3

    .line 1
    iget-object v0, p0, LM6/L1;->c:Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;

    .line 2
    .line 3
    iget-object v1, p0, LM6/L1;->g:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    iget-object v2, p0, LM6/L1;->j:Ljava/util/Map;

    .line 6
    .line 7
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;->setDatas(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/Map;)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, LM6/L1;->a2()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public static synthetic y1(LM6/L1;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/L1;->H1(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z1(LM6/L1;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LM6/L1;->M1(Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final synthetic H1(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-direct {p0, p1}, LM6/L1;->onClickOptionButton(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic O1()Z
    .locals 1

    .line 1
    invoke-direct {p0}, LM6/L1;->W1()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    return v0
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
    .annotation build Lf/Q;
    .end annotation

    .line 1
    const p2, 0x7f0d016e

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
    invoke-direct {p0, p1}, LM6/L1;->initUI(Landroid/view/View;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0}, LM6/L1;->initRecyclerView()V

    .line 13
    .line 14
    .line 15
    invoke-direct {p0}, LM6/L1;->registerEventBus()V

    .line 16
    .line 17
    .line 18
    invoke-direct {p0}, LM6/L1;->updateUI()V

    .line 19
    .line 20
    .line 21
    return-object p1
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    invoke-direct {p0}, LM6/L1;->unregisterEventBus()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LM6/L1;->c:Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->removePlayStateListener()V

    .line 9
    .line 10
    .line 11
    :cond_0
    invoke-direct {p0}, LM6/L1;->Z1()V

    .line 12
    .line 13
    .line 14
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroy()V

    .line 15
    .line 16
    .line 17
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

    move-result v0

    const/16 v1, 0xd

    if-eq v0, v1, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-virtual {p1}, LH4/h;->c()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    iput-object p1, p0, LM6/L1;->d:Ljava/lang/String;

    .line 3
    iget-boolean p1, p0, LM6/L1;->e:Z

    if-nez p1, :cond_1

    .line 4
    invoke-direct {p0}, LM6/L1;->X1()V

    goto :goto_0

    :cond_1
    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, LM6/L1;->f:Z

    :goto_0
    return-void
.end method

.method public onEvent(Lcom/auraudio/music/smartplayer/event/DeleteEvent;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->BACKGROUND:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 6
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->mComeFrom:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    sget-object v0, Lcom/auraudio/music/smartplayer/event/ComeFrom;->LocalAudio:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    if-ne p1, v0, :cond_0

    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, LM6/L1;->f:Z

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
    iput-boolean p1, p0, LM6/L1;->e:Z

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-boolean p1, p0, LM6/L1;->f:Z

    .line 10
    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    invoke-direct {p0}, LM6/L1;->X1()V

    .line 14
    .line 15
    .line 16
    :cond_1
    :goto_0
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_2

    .line 25
    .line 26
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 31
    .line 32
    .line 33
    :cond_2
    return-void
.end method

.method public updateUIForCall()V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/L1;->c:Lcom/auraudio/music/ui/adapters/SearchArtistRecyclerAdapter;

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
