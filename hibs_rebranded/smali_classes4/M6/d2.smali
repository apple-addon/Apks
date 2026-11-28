.class public LM6/d2;
.super Lcom/auraudio/music/ui/fragment/L0;
.source "SourceFile"


# instance fields
.field public a:Landroid/widget/TextView;

.field public b:Landroidx/recyclerview/widget/RecyclerView;

.field public c:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

.field public d:Ljava/lang/String;

.field public e:Z

.field public f:Z

.field public g:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field public h:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

.field public i:I

.field public j:Landroid/view/View;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/L0;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, LM6/d2;->d:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    iput-boolean v0, p0, LM6/d2;->e:Z

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, LM6/d2;->f:Z

    .line 13
    .line 14
    iput v0, p0, LM6/d2;->i:I

    .line 15
    .line 16
    return-void
.end method

.method public static synthetic A1(LM6/d2;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LM6/d2;->H1(Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic B1(LM6/d2;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LM6/d2;->F1(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic C1(LM6/d2;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LM6/d2;->P1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private E1()Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;
    .locals 1

    .line 1
    iget-object v0, p0, LM6/d2;->h:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, LM6/d2$a;

    .line 7
    .line 8
    invoke-direct {v0, p0}, LM6/d2$a;-><init>(LM6/d2;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, LM6/d2;->h:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 12
    .line 13
    return-object v0
.end method

.method private synthetic F1(Landroid/view/View;)V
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
    invoke-direct {p0, p1}, LM6/d2;->onClickOptionButton(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private synthetic G1(Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p2}, LM6/d2;->Q1(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic H1(Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p2}, LM6/d2;->N1(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic M1()Z
    .locals 1

    .line 1
    invoke-direct {p0}, LM6/d2;->S1()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    return v0
.end method

.method private N1(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    iget-object v1, p0, LM6/d2;->g:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    const/16 v2, 0x12

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-static {v0, v1, p1, v2, v3}, Lcom/auraudio/music/tools/OptionMenuUtils;->showOptionMenuForType(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;IIZ)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private O1(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/d2;->g:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, LM6/d2;->h:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->searchStyle(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, LM6/d2;->g:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 19
    .line 20
    invoke-direct {p0}, LM6/d2;->E1()Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method private P1()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, LM6/d2;->i:I

    .line 3
    .line 4
    invoke-direct {p0}, LM6/d2;->updateUI()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private S1()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LM6/d2;->f:Z

    .line 3
    .line 4
    iget-object v0, p0, LM6/d2;->d:Ljava/lang/String;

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
    iput v0, p0, LM6/d2;->i:I

    .line 15
    .line 16
    invoke-direct {p0}, LM6/d2;->U1()V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, LM6/d2;->d:Ljava/lang/String;

    .line 20
    .line 21
    invoke-direct {p0, v0}, LM6/d2;->O1(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-static {}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->getInstance()Lcom/auraudio/music/helpers/InterfacePositionHelper;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const-string v1, "Search_Style"

    .line 29
    .line 30
    iget-object v2, p0, LM6/d2;->d:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setSearchPosition(Ljava/lang/String;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method private T1()V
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
    new-instance v1, LM6/Z1;

    .line 9
    .line 10
    invoke-direct {v1, p0}, LM6/Z1;-><init>(LM6/d2;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/os/MessageQueue;->addIdleHandler(Landroid/os/MessageQueue$IdleHandler;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method private U1()V
    .locals 5

    .line 1
    iget-object v0, p0, LM6/d2;->g:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iget-object v2, p0, LM6/d2;->a:Landroid/widget/TextView;

    .line 16
    .line 17
    iget v3, p0, LM6/d2;->i:I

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
    iget-object v0, p0, LM6/d2;->b:Landroidx/recyclerview/widget/RecyclerView;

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
    iget-object v2, p0, LM6/d2;->c:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

    .line 23
    .line 24
    new-instance v3, LM6/a2;

    .line 25
    .line 26
    invoke-direct {v3, p0}, LM6/a2;-><init>(LM6/d2;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2, v3}, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->setOnOptionClickListener(Landroid/view/View$OnClickListener;)V

    .line 30
    .line 31
    .line 32
    iget-object v2, p0, LM6/d2;->c:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

    .line 33
    .line 34
    new-instance v3, LM6/b2;

    .line 35
    .line 36
    invoke-direct {v3, p0}, LM6/b2;-><init>(LM6/d2;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v2, v3}, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->setOnItemClickListener(Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$OnItemClickListener;)V

    .line 40
    .line 41
    .line 42
    iget-object v2, p0, LM6/d2;->c:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

    .line 43
    .line 44
    new-instance v3, LM6/c2;

    .line 45
    .line 46
    invoke-direct {v3, p0}, LM6/c2;-><init>(LM6/d2;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2, v3}, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->setOnItemLongClickListener(Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter$OnItemLongClickListener;)V

    .line 50
    .line 51
    .line 52
    iget-object v2, p0, LM6/d2;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 53
    .line 54
    invoke-virtual {v2, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, LM6/d2;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setHasFixedSize(Z)V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, LM6/d2;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 63
    .line 64
    const/4 v1, 0x0

    .line 65
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setNestedScrollingEnabled(Z)V

    .line 66
    .line 67
    .line 68
    iget-object v0, p0, LM6/d2;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 69
    .line 70
    iget-object v1, p0, LM6/d2;->c:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

    .line 71
    .line 72
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 73
    .line 74
    .line 75
    iget-object v0, p0, LM6/d2;->c:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

    .line 76
    .line 77
    iget-object v1, p0, LM6/d2;->g:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 78
    .line 79
    const-string v2, ""

    .line 80
    .line 81
    const/4 v3, 0x3

    .line 82
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->setDatas(ILcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    return-void
.end method

.method private initUI(Landroid/view/View;)V
    .locals 3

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
    iput-object v0, p0, LM6/d2;->a:Landroid/widget/TextView;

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
    move-result-object v0

    .line 19
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 20
    .line 21
    iput-object v0, p0, LM6/d2;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 22
    .line 23
    new-instance v0, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

    .line 24
    .line 25
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    const/4 v2, 0x0

    .line 30
    invoke-direct {v0, v1, v2, v2}, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;LS7/c;)V

    .line 31
    .line 32
    .line 33
    iput-object v0, p0, LM6/d2;->c:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

    .line 34
    .line 35
    const v0, 0x7f0a05d2

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/ui/fragment/L0;->$(Landroid/view/View;I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    iput-object p1, p0, LM6/d2;->j:Landroid/view/View;

    .line 43
    .line 44
    return-void
.end method

.method private onClickOptionButton(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    iget-object v1, p0, LM6/d2;->g:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    const/16 v2, 0x12

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-static {v0, v1, p1, v2, v3}, Lcom/auraudio/music/tools/OptionMenuUtils;->showOptionMenuForType(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;IIZ)V

    .line 9
    .line 10
    .line 11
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
    .locals 6

    .line 1
    iget-object v0, p0, LM6/d2;->g:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/16 v2, 0x8

    .line 5
    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_2

    .line 13
    .line 14
    iget-object v0, p0, LM6/d2;->c:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

    .line 15
    .line 16
    iget-object v3, p0, LM6/d2;->g:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 17
    .line 18
    const-string v4, ""

    .line 19
    .line 20
    const/4 v5, 0x3

    .line 21
    invoke-virtual {v0, v5, v3, v4}, Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;->setDatas(ILcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-direct {p0}, LM6/d2;->U1()V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, LM6/d2;->j:Landroid/view/View;

    .line 28
    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 32
    .line 33
    .line 34
    :cond_0
    iget-object v0, p0, LM6/d2;->a:Landroid/widget/TextView;

    .line 35
    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 39
    .line 40
    .line 41
    :cond_1
    iget-object v0, p0, LM6/d2;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    iget-object v0, p0, LM6/d2;->j:Landroid/view/View;

    .line 48
    .line 49
    if-eqz v0, :cond_3

    .line 50
    .line 51
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 52
    .line 53
    .line 54
    :cond_3
    iget-object v0, p0, LM6/d2;->a:Landroid/widget/TextView;

    .line 55
    .line 56
    if-eqz v0, :cond_4

    .line 57
    .line 58
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 59
    .line 60
    .line 61
    :cond_4
    iget-object v0, p0, LM6/d2;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 62
    .line 63
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 64
    .line 65
    .line 66
    :goto_0
    return-void
.end method

.method public static synthetic y1(LM6/d2;)Z
    .locals 0

    .line 1
    invoke-direct {p0}, LM6/d2;->M1()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic z1(LM6/d2;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LM6/d2;->G1(Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final Q1(I)V
    .locals 4

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    const-class v2, Lcom/auraudio/music/Activity/StyleInfoActivity;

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
    iget-object v0, p0, LM6/d2;->g:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 22
    .line 23
    new-instance v0, LH4/z;

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->name()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-direct {v0, v1, p1}, LH4/z;-><init>(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;)V

    .line 30
    .line 31
    .line 32
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    new-instance v1, LH4/h;

    .line 37
    .line 38
    const/4 v2, 0x2

    .line 39
    const/16 v3, 0x19

    .line 40
    .line 41
    invoke-direct {v1, v2, v3, v0}, LH4/h;-><init>(IILjava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1, v1}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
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
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    const/4 p3, 0x0

    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    const p2, 0x7f0d016d

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, p2, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const p2, 0x7f0d016f

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, p2, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    :goto_0
    invoke-direct {p0, p1}, LM6/d2;->initUI(Landroid/view/View;)V

    .line 28
    .line 29
    .line 30
    invoke-direct {p0}, LM6/d2;->initRecyclerView()V

    .line 31
    .line 32
    .line 33
    invoke-direct {p0}, LM6/d2;->registerEventBus()V

    .line 34
    .line 35
    .line 36
    invoke-direct {p0}, LM6/d2;->updateUI()V

    .line 37
    .line 38
    .line 39
    return-object p1
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    invoke-direct {p0}, LM6/d2;->unregisterEventBus()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LM6/d2;->c:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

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
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroy()V

    .line 12
    .line 13
    .line 14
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

    iput-object p1, p0, LM6/d2;->d:Ljava/lang/String;

    .line 3
    iget-boolean p1, p0, LM6/d2;->e:Z

    if-nez p1, :cond_1

    .line 4
    invoke-direct {p0}, LM6/d2;->T1()V

    goto :goto_0

    :cond_1
    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, LM6/d2;->f:Z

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
    iput-boolean p1, p0, LM6/d2;->f:Z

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
    iput-boolean p1, p0, LM6/d2;->e:Z

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-boolean p1, p0, LM6/d2;->f:Z

    .line 10
    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    invoke-direct {p0}, LM6/d2;->T1()V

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
    iget-object v0, p0, LM6/d2;->c:Lcom/auraudio/music/ui/adapters/StyleInfoMediaListRecyclerAdapter;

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
