.class public LM6/G1;
.super Lcom/auraudio/music/ui/fragment/L0;
.source "SourceFile"


# instance fields
.field public a:Landroid/content/Context;

.field public b:Landroid/widget/TextView;

.field public c:Landroidx/recyclerview/widget/RecyclerView;

.field public d:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;

.field public e:Ljava/lang/String;

.field public f:Z

.field public g:Z

.field public h:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field public i:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

.field public j:I

.field public k:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/music/smartplayer/model/ItemModel;",
            ">;"
        }
    .end annotation
.end field

.field public l:I

.field public m:I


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
    iput-object v0, p0, LM6/G1;->e:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    iput-boolean v0, p0, LM6/G1;->f:Z

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, LM6/G1;->g:Z

    .line 13
    .line 14
    iput v0, p0, LM6/G1;->j:I

    .line 15
    .line 16
    new-instance v1, Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v1, p0, LM6/G1;->k:Ljava/util/Map;

    .line 22
    .line 23
    iput v0, p0, LM6/G1;->l:I

    .line 24
    .line 25
    return-void
.end method

.method public static synthetic A1(LM6/G1;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LM6/G1;->H1(Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic B1(LM6/G1;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/G1;->F1(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic C1(LM6/G1;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LM6/G1;->U1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private P1(I)V
    .locals 4

    .line 1
    iget-object v0, p0, LM6/G1;->d:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->getItemViewType(I)I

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
    iget-object v0, p0, LM6/G1;->d:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->getItemViewType(I)I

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
    iget-object v0, p0, LM6/G1;->d:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->getSearchAdapterHepler()Lcom/auraudio/music/helpers/SearchAdapterHelper;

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
    iget-object v1, p0, LM6/G1;->d:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;

    .line 32
    .line 33
    invoke-virtual {v1}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->getSearchAdapterHepler()Lcom/auraudio/music/helpers/SearchAdapterHelper;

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
    iget-object v1, p0, LM6/G1;->h:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 46
    .line 47
    const/16 v2, 0x10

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

.method private Q1(I)V
    .locals 7

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object v1, p0, LM6/G1;->a:Landroid/content/Context;

    .line 4
    .line 5
    const-class v2, Lcom/auraudio/music/Activity/AlbumInfoActivity;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, LM6/G1;->a:Landroid/content/Context;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, LM6/G1;->h:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    move-object v6, p1

    .line 22
    check-cast v6, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 23
    .line 24
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->name()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    iget-object p1, p0, LM6/G1;->a:Landroid/content/Context;

    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    const v0, 0x7f130737

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->artist()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    if-nez p1, :cond_0

    .line 46
    .line 47
    iget-object p1, p0, LM6/G1;->a:Landroid/content/Context;

    .line 48
    .line 49
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    :cond_0
    move-object v2, p1

    .line 58
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->coverUri()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    new-instance p1, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;

    .line 63
    .line 64
    const/4 v4, 0x0

    .line 65
    move-object v0, p1

    .line 66
    invoke-direct/range {v0 .. v6}, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V

    .line 67
    .line 68
    .line 69
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    new-instance v1, LH4/h;

    .line 74
    .line 75
    const/4 v2, 0x1

    .line 76
    const/16 v3, 0x17

    .line 77
    .line 78
    invoke-direct {v1, v2, v3, p1}, LH4/h;-><init>(IILjava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    return-void
.end method

.method private initRecyclerView()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0, v0}, LM6/G1;->G1(Z)V

    .line 8
    .line 9
    .line 10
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
    iput-object v0, p0, LM6/G1;->b:Landroid/widget/TextView;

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
    iput-object p1, p0, LM6/G1;->c:Landroidx/recyclerview/widget/RecyclerView;

    .line 22
    .line 23
    new-instance p1, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;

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
    invoke-direct {p1, v0, v1}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, LM6/G1;->d:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;

    .line 34
    .line 35
    return-void
.end method

.method private onItemClick(I)V
    .locals 3

    .line 1
    iget-object v0, p0, LM6/G1;->d:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->getItemViewType(I)I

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
    iget-object v0, p0, LM6/G1;->d:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->getSearchAdapterHepler()Lcom/auraudio/music/helpers/SearchAdapterHelper;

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
    iget-object p1, p0, LM6/G1;->d:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;

    .line 23
    .line 24
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->loadMoreLocal()V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, LM6/G1;->d:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;

    .line 28
    .line 29
    iget-object v0, p0, LM6/G1;->h:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 30
    .line 31
    iget-object v1, p0, LM6/G1;->k:Ljava/util/Map;

    .line 32
    .line 33
    const/4 v2, 0x2

    .line 34
    invoke-virtual {p1, v2, v0, v1}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->setDatas(ILcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/Map;)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-virtual {p0}, LM6/G1;->O1()V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    iget-object v0, p0, LM6/G1;->d:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;

    .line 43
    .line 44
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->getItemViewType(I)I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    const/4 v1, 0x4

    .line 49
    if-ne v0, v1, :cond_2

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    iget-object v0, p0, LM6/G1;->d:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;

    .line 53
    .line 54
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->getSearchAdapterHepler()Lcom/auraudio/music/helpers/SearchAdapterHelper;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {v0, p1}, Lcom/auraudio/music/helpers/SearchAdapterHelper;->checkItemPositionIsLocal(I)Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-eqz v0, :cond_3

    .line 63
    .line 64
    iget-object v0, p0, LM6/G1;->d:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;

    .line 65
    .line 66
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->getSearchAdapterHepler()Lcom/auraudio/music/helpers/SearchAdapterHelper;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {v0, p1}, Lcom/auraudio/music/helpers/SearchAdapterHelper;->positionToItemPosition(I)I

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    invoke-direct {p0, p1}, LM6/G1;->Q1(I)V

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_3
    iget-object v0, p0, LM6/G1;->k:Ljava/util/Map;

    .line 79
    .line 80
    iget-object v1, p0, LM6/G1;->d:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;

    .line 81
    .line 82
    invoke-virtual {v1}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->getSearchAdapterHepler()Lcom/auraudio/music/helpers/SearchAdapterHelper;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-virtual {v1, p1}, Lcom/auraudio/music/helpers/SearchAdapterHelper;->positionToItemPosition(I)I

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    check-cast p1, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 99
    .line 100
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mContentId:Ljava/lang/String;

    .line 101
    .line 102
    invoke-virtual {p0, p1}, LM6/G1;->S1(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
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
    .locals 4

    .line 1
    iget-object v0, p0, LM6/G1;->d:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;

    .line 2
    .line 3
    iget-object v1, p0, LM6/G1;->h:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    iget-object v2, p0, LM6/G1;->k:Ljava/util/Map;

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->setDatas(ILcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/Map;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, LM6/G1;->a2()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static synthetic y1(LM6/G1;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, LM6/G1;->N1()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic z1(LM6/G1;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LM6/G1;->M1(Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final E1()Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;
    .locals 1

    .line 1
    iget-object v0, p0, LM6/G1;->i:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, LM6/G1$d;

    .line 7
    .line 8
    invoke-direct {v0, p0}, LM6/G1$d;-><init>(LM6/G1;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, LM6/G1;->i:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 12
    .line 13
    return-object v0
.end method

.method public final F1(Ljava/lang/Object;)V
    .locals 3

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
    iput p1, p0, LM6/G1;->l:I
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
    iget-object v0, v0, Lcom/auraudio/music/helpers/SearchOnlineHelper;->mList_Album:Ljava/util/List;

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getItemModelListForSearchAlbum(Ljava/util/List;)Ljava/util/Map;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iget-object v0, p0, LM6/G1;->k:Ljava/util/Map;

    .line 28
    .line 29
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, LM6/G1;->k:Ljava/util/Map;

    .line 33
    .line 34
    invoke-interface {v0, p1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, LM6/G1;->d:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;

    .line 38
    .line 39
    iget v0, p0, LM6/G1;->l:I

    .line 40
    .line 41
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->setOnlineResultTotalCount(I)V

    .line 42
    .line 43
    .line 44
    iget-object p1, p0, LM6/G1;->d:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;

    .line 45
    .line 46
    iget-object v0, p0, LM6/G1;->h:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 47
    .line 48
    iget-object v1, p0, LM6/G1;->k:Ljava/util/Map;

    .line 49
    .line 50
    const/4 v2, 0x2

    .line 51
    invoke-virtual {p1, v2, v0, v1}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->setDatas(ILcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/Map;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public final G1(Z)V
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x5

    .line 10
    invoke-direct {v0, v1, v2}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;I)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance v0, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 15
    .line 16
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const/4 v2, 0x3

    .line 21
    invoke-direct {v0, v1, v2}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;I)V

    .line 22
    .line 23
    .line 24
    :goto_0
    new-instance v1, LM6/G1$a;

    .line 25
    .line 26
    invoke-direct {v1, p0, p1}, LM6/G1$a;-><init>(LM6/G1;Z)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/GridLayoutManager;->c0(Landroidx/recyclerview/widget/GridLayoutManager$c;)V

    .line 30
    .line 31
    .line 32
    const/4 p1, 0x1

    .line 33
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/LinearLayoutManager;->setSmoothScrollbarEnabled(Z)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView$o;->setAutoMeasureEnabled(Z)V

    .line 37
    .line 38
    .line 39
    iget-object v1, p0, LM6/G1;->d:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;

    .line 40
    .line 41
    new-instance v2, LM6/D1;

    .line 42
    .line 43
    invoke-direct {v2, p0}, LM6/D1;-><init>(LM6/G1;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, v2}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->setOnItemClickListener(Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$OnItemClickListener;)V

    .line 47
    .line 48
    .line 49
    iget-object v1, p0, LM6/G1;->d:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;

    .line 50
    .line 51
    new-instance v2, LM6/E1;

    .line 52
    .line 53
    invoke-direct {v2, p0}, LM6/E1;-><init>(LM6/G1;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1, v2}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->setOnItemLongClickListener(Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$OnItemLongClickListener;)V

    .line 57
    .line 58
    .line 59
    iget-object v1, p0, LM6/G1;->c:Landroidx/recyclerview/widget/RecyclerView;

    .line 60
    .line 61
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 62
    .line 63
    .line 64
    iget-object v0, p0, LM6/G1;->c:Landroidx/recyclerview/widget/RecyclerView;

    .line 65
    .line 66
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView;->setHasFixedSize(Z)V

    .line 67
    .line 68
    .line 69
    iget-object p1, p0, LM6/G1;->c:Landroidx/recyclerview/widget/RecyclerView;

    .line 70
    .line 71
    const/4 v0, 0x0

    .line 72
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setNestedScrollingEnabled(Z)V

    .line 73
    .line 74
    .line 75
    iget-object p1, p0, LM6/G1;->c:Landroidx/recyclerview/widget/RecyclerView;

    .line 76
    .line 77
    iget-object v1, p0, LM6/G1;->d:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;

    .line 78
    .line 79
    invoke-virtual {p1, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 80
    .line 81
    .line 82
    iget-object p1, p0, LM6/G1;->d:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;

    .line 83
    .line 84
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->setLoadOnlineContent(Z)V

    .line 85
    .line 86
    .line 87
    iget-object p1, p0, LM6/G1;->d:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;

    .line 88
    .line 89
    iget-object v0, p0, LM6/G1;->h:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 90
    .line 91
    iget-object v1, p0, LM6/G1;->k:Ljava/util/Map;

    .line 92
    .line 93
    const/4 v2, 0x2

    .line 94
    invoke-virtual {p1, v2, v0, v1}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->setDatas(ILcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/Map;)V

    .line 95
    .line 96
    .line 97
    return-void
.end method

.method public final synthetic H1(Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p2}, LM6/G1;->onItemClick(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic M1(Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p2}, LM6/G1;->P1(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic N1()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, LM6/G1;->W1()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    return v0
.end method

.method public final O1()V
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
    new-instance v1, LM6/G1$c;

    .line 21
    .line 22
    invoke-direct {v1, p0}, LM6/G1$c;-><init>(LM6/G1;)V

    .line 23
    .line 24
    .line 25
    const/4 v2, 0x1

    .line 26
    invoke-virtual {v0, v2, v1}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->loadMore(ILcom/auraudio/music/helpers/SearchOnlineHelper$OnLoadMoreListener;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final S1(Ljava/lang/String;)V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    const-class v2, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    const-string v1, "contentid"

    .line 11
    .line 12
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final T1(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LM6/G1;->Z1()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->searchAlbumForContains(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, LM6/G1;->h:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 13
    .line 14
    invoke-virtual {p0}, LM6/G1;->E1()Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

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

.method public final U1()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, LM6/G1;->j:I

    .line 3
    .line 4
    invoke-direct {p0}, LM6/G1;->updateUI()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final V1(Ljava/lang/String;)V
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
    new-instance v1, LM6/G1$b;

    .line 8
    .line 9
    invoke-direct {v1, p0}, LM6/G1$b;-><init>(LM6/G1;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/helpers/SearchOnlineHelper;->searchAlbum(Ljava/lang/String;Lcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final W1()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LM6/G1;->g:Z

    .line 3
    .line 4
    iget-object v0, p0, LM6/G1;->e:Ljava/lang/String;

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
    iput v0, p0, LM6/G1;->j:I

    .line 15
    .line 16
    iget-object v0, p0, LM6/G1;->d:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;->resetLocalResultItemCount()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, LM6/G1;->a2()V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, LM6/G1;->e:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {p0, v0}, LM6/G1;->T1(Ljava/lang/String;)V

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
    iget-object v0, p0, LM6/G1;->e:Ljava/lang/String;

    .line 42
    .line 43
    invoke-virtual {p0, v0}, LM6/G1;->V1(Ljava/lang/String;)V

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
    const-string v1, "Search_Ablum"

    .line 51
    .line 52
    iget-object v2, p0, LM6/G1;->e:Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setSearchPosition(Ljava/lang/String;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public final X1()V
    .locals 2

    .line 1
    :try_start_0
    invoke-static {}, Landroid/os/Looper;->prepare()V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    goto :goto_0

    .line 5
    :catch_0
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 6
    .line 7
    const-string v1, "tag-n debug 5-24  ########### Looper is running ###########"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :goto_0
    invoke-static {}, Landroid/os/Looper;->myQueue()Landroid/os/MessageQueue;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    new-instance v1, LM6/F1;

    .line 17
    .line 18
    invoke-direct {v1, p0}, LM6/F1;-><init>(LM6/G1;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/os/MessageQueue;->addIdleHandler(Landroid/os/MessageQueue$IdleHandler;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final Z1()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/G1;->i:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, LM6/G1;->h:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iput-object v0, p0, LM6/G1;->i:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final a2()V
    .locals 5

    .line 1
    iget-object v0, p0, LM6/G1;->h:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iget-object v2, p0, LM6/G1;->b:Landroid/widget/TextView;

    .line 16
    .line 17
    iget v3, p0, LM6/G1;->j:I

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

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 2

    .line 1
    iget v0, p0, LM6/G1;->m:I

    .line 2
    .line 3
    iget v1, p1, Landroid/content/res/Configuration;->orientation:I

    .line 4
    .line 5
    if-eq v0, v1, :cond_1

    .line 6
    .line 7
    const/4 v0, 0x2

    .line 8
    if-ne v1, v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    invoke-virtual {p0, v0}, LM6/G1;->G1(Z)V

    .line 14
    .line 15
    .line 16
    iget v0, p1, Landroid/content/res/Configuration;->orientation:I

    .line 17
    .line 18
    iput v0, p0, LM6/G1;->m:I

    .line 19
    .line 20
    :cond_1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 21
    .line 22
    .line 23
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
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    iput-object p2, p0, LM6/G1;->a:Landroid/content/Context;

    .line 14
    .line 15
    invoke-direct {p0, p1}, LM6/G1;->initUI(Landroid/view/View;)V

    .line 16
    .line 17
    .line 18
    invoke-direct {p0}, LM6/G1;->initRecyclerView()V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0}, LM6/G1;->registerEventBus()V

    .line 22
    .line 23
    .line 24
    invoke-direct {p0}, LM6/G1;->updateUI()V

    .line 25
    .line 26
    .line 27
    iget-object p2, p0, LM6/G1;->a:Landroid/content/Context;

    .line 28
    .line 29
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-virtual {p2}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    iget p2, p2, Landroid/content/res/Configuration;->orientation:I

    .line 38
    .line 39
    iput p2, p0, LM6/G1;->m:I

    .line 40
    .line 41
    return-object p1
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    invoke-direct {p0}, LM6/G1;->unregisterEventBus()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LM6/G1;->d:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;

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
    invoke-virtual {p0}, LM6/G1;->Z1()V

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

    iput-object p1, p0, LM6/G1;->e:Ljava/lang/String;

    .line 3
    iget-boolean p1, p0, LM6/G1;->f:Z

    if-nez p1, :cond_1

    .line 4
    invoke-virtual {p0}, LM6/G1;->X1()V

    goto :goto_0

    :cond_1
    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, LM6/G1;->g:Z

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
    iput-boolean p1, p0, LM6/G1;->g:Z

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
    iput-boolean p1, p0, LM6/G1;->f:Z

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-boolean p1, p0, LM6/G1;->g:Z

    .line 10
    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, LM6/G1;->X1()V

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
    iget-object v0, p0, LM6/G1;->d:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;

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
