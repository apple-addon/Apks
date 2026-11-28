.class public Ld6/f;
.super Lcom/auraudio/music/ui/fragment/L0;
.source "SourceFile"


# static fields
.field public static final m:Ljava/lang/String; = "OnlineSourceSearch"


# instance fields
.field public a:Landroid/content/Context;

.field public b:Landroid/widget/TextView;

.field public c:Landroidx/recyclerview/widget/RecyclerView;

.field public d:Lo6/c;

.field public e:Ljava/lang/String;

.field public f:I

.field public g:Z

.field public h:Z

.field public i:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/model/ItemModel;",
            ">;"
        }
    .end annotation
.end field

.field public j:I

.field public k:Landroid/widget/ProgressBar;

.field public l:Z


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
    iput-object v0, p0, Ld6/f;->e:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v0, 0x7

    .line 9
    iput v0, p0, Ld6/f;->f:I

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Ld6/f;->g:Z

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput-boolean v0, p0, Ld6/f;->h:Z

    .line 16
    .line 17
    new-instance v1, Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object v1, p0, Ld6/f;->i:Ljava/util/List;

    .line 23
    .line 24
    iput v0, p0, Ld6/f;->j:I

    .line 25
    .line 26
    iput-boolean v0, p0, Ld6/f;->l:Z

    .line 27
    .line 28
    return-void
.end method

.method public static synthetic A1(Ld6/f;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ld6/f;->U1(Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic B1(Ld6/f;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Ld6/f;->l:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic C1(Ld6/f;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Ld6/f;->l:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic E1(Ld6/f;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Ld6/f;->c2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic F1(Ld6/f;ILjava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ld6/f;->b2(ILjava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic G1(Ld6/f;)I
    .locals 0

    .line 1
    iget p0, p0, Ld6/f;->j:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic H1(Ld6/f;)Landroid/widget/ProgressBar;
    .locals 0

    .line 1
    iget-object p0, p0, Ld6/f;->k:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic M1(Ld6/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ld6/f;->W1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private S1()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Ld6/f;->l:Z

    .line 3
    .line 4
    iget-object v0, p0, Ld6/f;->k:Landroid/widget/ProgressBar;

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

.method private synthetic T1(Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p2}, Ld6/f;->onItemClick(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic U1(Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p2}, Ld6/f;->Z1(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private W1()V
    .locals 2

    .line 1
    iget v0, p0, Ld6/f;->j:I

    .line 2
    .line 3
    iget-object v1, p0, Ld6/f;->i:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-ge v0, v1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {p0}, Ld6/f;->X1()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private b2(ILjava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/model/ItemModel;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput p1, p0, Ld6/f;->j:I

    .line 2
    .line 3
    iget-object v0, p0, Ld6/f;->i:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0, p2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 6
    .line 7
    .line 8
    iget-object p2, p0, Ld6/f;->d:Lo6/c;

    .line 9
    .line 10
    invoke-virtual {p2, p1}, Lo6/c;->setOnlineResultTotalCount(I)V

    .line 11
    .line 12
    .line 13
    iget-object p2, p0, Ld6/f;->d:Lo6/c;

    .line 14
    .line 15
    iget-object v0, p0, Ld6/f;->i:Ljava/util/List;

    .line 16
    .line 17
    invoke-virtual {p2, p1, v0}, Lo6/c;->f(ILjava/util/List;)V

    .line 18
    .line 19
    .line 20
    invoke-direct {p0}, Ld6/f;->S1()V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method private h2()V
    .locals 2

    .line 1
    iget-object v0, p0, Ld6/f;->k:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private initRecyclerView()V
    .locals 4

    .line 1
    new-instance v0, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x3

    .line 8
    invoke-direct {v0, v1, v2}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;I)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Ld6/f$b;

    .line 12
    .line 13
    invoke-direct {v1, p0}, Ld6/f$b;-><init>(Ld6/f;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/GridLayoutManager;->c0(Landroidx/recyclerview/widget/GridLayoutManager$c;)V

    .line 17
    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->setSmoothScrollbarEnabled(Z)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView$o;->setAutoMeasureEnabled(Z)V

    .line 24
    .line 25
    .line 26
    iget-object v2, p0, Ld6/f;->d:Lo6/c;

    .line 27
    .line 28
    new-instance v3, Ld6/c;

    .line 29
    .line 30
    invoke-direct {v3, p0}, Ld6/c;-><init>(Ld6/f;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v2, v3}, Lo6/c;->setOnItemClickListener(Lo6/c$d;)V

    .line 34
    .line 35
    .line 36
    iget-object v2, p0, Ld6/f;->d:Lo6/c;

    .line 37
    .line 38
    new-instance v3, Ld6/d;

    .line 39
    .line 40
    invoke-direct {v3, p0}, Ld6/d;-><init>(Ld6/f;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v2, v3}, Lo6/c;->setOnItemLongClickListener(Lo6/c$e;)V

    .line 44
    .line 45
    .line 46
    iget-object v2, p0, Ld6/f;->c:Landroidx/recyclerview/widget/RecyclerView;

    .line 47
    .line 48
    invoke-virtual {v2, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Ld6/f;->c:Landroidx/recyclerview/widget/RecyclerView;

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setHasFixedSize(Z)V

    .line 54
    .line 55
    .line 56
    iget-object v0, p0, Ld6/f;->c:Landroidx/recyclerview/widget/RecyclerView;

    .line 57
    .line 58
    const/4 v1, 0x0

    .line 59
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setNestedScrollingEnabled(Z)V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, Ld6/f;->c:Landroidx/recyclerview/widget/RecyclerView;

    .line 63
    .line 64
    iget-object v1, p0, Ld6/f;->d:Lo6/c;

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, Ld6/f;->d:Lo6/c;

    .line 70
    .line 71
    iget v1, p0, Ld6/f;->j:I

    .line 72
    .line 73
    iget-object v2, p0, Ld6/f;->i:Ljava/util/List;

    .line 74
    .line 75
    invoke-virtual {v0, v1, v2}, Lo6/c;->f(ILjava/util/List;)V

    .line 76
    .line 77
    .line 78
    iget-object v0, p0, Ld6/f;->c:Landroidx/recyclerview/widget/RecyclerView;

    .line 79
    .line 80
    new-instance v1, Ld6/f$c;

    .line 81
    .line 82
    invoke-direct {v1, p0}, Ld6/f$c;-><init>(Ld6/f;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$t;)V

    .line 86
    .line 87
    .line 88
    return-void
.end method

.method private initUI(Landroid/view/View;)V
    .locals 2

    .line 1
    const v0, 0x7f0a06b6

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/ui/fragment/L0;->$(Landroid/view/View;I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/ProgressBar;

    .line 9
    .line 10
    iput-object v0, p0, Ld6/f;->k:Landroid/widget/ProgressBar;

    .line 11
    .line 12
    const v0, 0x7f0a0962

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/ui/fragment/L0;->$(Landroid/view/View;I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/widget/TextView;

    .line 20
    .line 21
    iput-object v0, p0, Ld6/f;->b:Landroid/widget/TextView;

    .line 22
    .line 23
    const v0, 0x7f0a06ee

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/ui/fragment/L0;->$(Landroid/view/View;I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    .line 31
    .line 32
    iput-object p1, p0, Ld6/f;->c:Landroidx/recyclerview/widget/RecyclerView;

    .line 33
    .line 34
    new-instance p1, Lo6/c;

    .line 35
    .line 36
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iget v1, p0, Ld6/f;->f:I

    .line 41
    .line 42
    invoke-direct {p1, v0, v1}, Lo6/c;-><init>(Landroid/content/Context;I)V

    .line 43
    .line 44
    .line 45
    iput-object p1, p0, Ld6/f;->d:Lo6/c;

    .line 46
    .line 47
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    iget-object v0, p0, Ld6/f;->k:Landroid/widget/ProgressBar;

    .line 52
    .line 53
    invoke-virtual {p1, v0}, Lcom/auraudio/music/skinloader/a;->j0(Landroid/widget/ProgressBar;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method private l2()V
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
    new-instance v1, Ld6/e;

    .line 9
    .line 10
    invoke-direct {v1, p0}, Ld6/e;-><init>(Ld6/f;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/os/MessageQueue;->addIdleHandler(Landroid/os/MessageQueue$IdleHandler;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method private onItemClick(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Ld6/f;->d:Lo6/c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lo6/c;->getItemViewType(I)I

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
    invoke-direct {p0}, Ld6/f;->W1()V

    .line 11
    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    iget-object v0, p0, Ld6/f;->d:Lo6/c;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Lo6/c;->getItemViewType(I)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v1, 0x4

    .line 21
    if-ne v0, v1, :cond_1

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_1
    iget-object v0, p0, Ld6/f;->i:Ljava/util/List;

    .line 25
    .line 26
    add-int/lit8 p1, p1, -0x1

    .line 27
    .line 28
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 33
    .line 34
    iget v0, p0, Ld6/f;->f:I

    .line 35
    .line 36
    const/4 v1, 0x7

    .line 37
    if-eq v0, v1, :cond_4

    .line 38
    .line 39
    const/16 v1, 0x9

    .line 40
    .line 41
    if-ne v0, v1, :cond_2

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    const/16 v1, 0x8

    .line 45
    .line 46
    if-ne v0, v1, :cond_3

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_3
    const/16 v1, 0xa

    .line 50
    .line 51
    if-ne v0, v1, :cond_5

    .line 52
    .line 53
    invoke-virtual {p0, p1}, Ld6/f;->i2(Lcom/auraudio/music/smartplayer/model/ItemModel;)V

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_4
    :goto_0
    invoke-virtual {p0, p1}, Ld6/f;->j2(Lcom/auraudio/music/smartplayer/model/ItemModel;)V

    .line 58
    .line 59
    .line 60
    :cond_5
    :goto_1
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

.method private updateDatas()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Ld6/f;->h:Z

    .line 3
    .line 4
    iget-object v0, p0, Ld6/f;->e:Ljava/lang/String;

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
    invoke-virtual {p0}, Ld6/f;->k2()V

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->getInstance()Lcom/auraudio/music/helpers/InterfacePositionHelper;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const-string v1, "Search_Ablum"

    .line 21
    .line 22
    iget-object v2, p0, Ld6/f;->e:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setSearchPosition(Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public static synthetic y1(Ld6/f;Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ld6/f;->T1(Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z1(Ld6/f;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Ld6/f;->V1()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method


# virtual methods
.method public N1()Lc6/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc6/a<",
            "Lc6/b;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ld6/f$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ld6/f$a;-><init>(Ld6/f;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public O1(ILjava/lang/String;)Lcom/auraudio/music/online/onlinesource/b;
    .locals 0

    .line 1
    packed-switch p1, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    goto :goto_0

    .line 6
    :pswitch_0
    const-class p1, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalArtistListBean;

    .line 7
    .line 8
    invoke-static {p2, p1}, Lcom/alibaba/fastjson/JSON;->parseObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Lcom/auraudio/music/online/onlinesource/b;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :pswitch_1
    const-class p1, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalPlaylistListBean;

    .line 16
    .line 17
    invoke-static {p2, p1}, Lcom/alibaba/fastjson/JSON;->parseObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Lcom/auraudio/music/online/onlinesource/b;

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :pswitch_2
    const-class p1, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalTrackListBean;

    .line 25
    .line 26
    invoke-static {p2, p1}, Lcom/alibaba/fastjson/JSON;->parseObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    check-cast p1, Lcom/auraudio/music/online/onlinesource/b;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :pswitch_3
    const-class p1, Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalAlbumListBean;

    .line 34
    .line 35
    invoke-static {p2, p1}, Lcom/alibaba/fastjson/JSON;->parseObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Lcom/auraudio/music/online/onlinesource/b;

    .line 40
    .line 41
    :goto_0
    return-object p1

    .line 42
    nop

    .line 43
    :pswitch_data_0
    .packed-switch 0x7
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public P1(I)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "TRACKS"

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    goto :goto_0

    .line 7
    :pswitch_0
    const-string v0, "ARTISTS"

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :pswitch_1
    const-string v0, "PLAYLISTS"

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :pswitch_2
    const-string v0, "ALBUMS"

    .line 14
    .line 15
    :goto_0
    :pswitch_3
    return-object v0

    .line 16
    nop

    .line 17
    :pswitch_data_0
    .packed-switch 0x7
        :pswitch_2
        :pswitch_3
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public Q1(ILc6/b;)Ljava/lang/String;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    packed-switch p1, :pswitch_data_0

    .line 3
    .line 4
    .line 5
    move-object p1, v0

    .line 6
    goto :goto_0

    .line 7
    :pswitch_0
    const-string p1, "artists"

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :pswitch_1
    const-string p1, "playlists"

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :pswitch_2
    const-string p1, "tracks"

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :pswitch_3
    const-string p1, "albums"

    .line 17
    .line 18
    :goto_0
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    return-object v0

    .line 25
    :cond_0
    :try_start_0
    new-instance v1, Lorg/json/JSONObject;

    .line 26
    .line 27
    invoke-virtual {p2}, Lc6/b;->a()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    invoke-direct {v1, p2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1, p1}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 42
    goto :goto_1

    .line 43
    :catch_0
    move-exception p1

    .line 44
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 45
    .line 46
    .line 47
    :goto_1
    return-object v0

    .line 48
    nop

    .line 49
    :pswitch_data_0
    .packed-switch 0x7
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final synthetic V1()Z
    .locals 1

    .line 1
    invoke-direct {p0}, Ld6/f;->updateDatas()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    return v0
.end method

.method public X1()V
    .locals 2

    .line 1
    const/16 v0, 0x1b

    .line 2
    .line 3
    iget-object v1, p0, Ld6/f;->e:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {p0, v0, v1}, Ld6/f;->e2(ILjava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final Z1(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final a2()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ld6/f;->h2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final c2()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ld6/f;->S1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final e2(ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Ld6/f;->a2()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1, p2}, Ld6/f;->f2(ILjava/lang/String;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public f2(ILjava/lang/String;)V
    .locals 7

    .line 1
    invoke-static {}, Lcom/auraudio/music/online/h;->a()Lcom/auraudio/music/online/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "www.tidal.com"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/online/h;->b(Ljava/lang/String;)Lcom/auraudio/music/online/k;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    move-object v1, v0

    .line 12
    check-cast v1, Lc6/d;

    .line 13
    .line 14
    new-instance v0, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    iget-object v2, p0, Ld6/f;->i:Ljava/util/List;

    .line 20
    .line 21
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string v2, ""

    .line 29
    .line 30
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    iget v0, p0, Ld6/f;->f:I

    .line 38
    .line 39
    invoke-virtual {p0, v0}, Ld6/f;->P1(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    const/4 v0, 0x1

    .line 44
    iput-boolean v0, p0, Ld6/f;->l:Z

    .line 45
    .line 46
    new-instance v0, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-virtual {p0}, Ld6/f;->N1()Lc6/a;

    .line 62
    .line 63
    .line 64
    move-result-object v6

    .line 65
    move-object v4, p2

    .line 66
    invoke-virtual/range {v1 .. v6}, Lc6/d;->search(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public g2(I)V
    .locals 0

    .line 1
    iput p1, p0, Ld6/f;->f:I

    .line 2
    .line 3
    return-void
.end method

.method public i2(Lcom/auraudio/music/smartplayer/model/ItemModel;)V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object v1, p0, Ld6/f;->a:Landroid/content/Context;

    .line 4
    .line 5
    const-class v2, Lcom/auraudio/music/onlinesource/tidal/TidalArtistInfoActivity;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 11
    .line 12
    const-string v2, "ClassifyName"

    .line 13
    .line 14
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 15
    .line 16
    .line 17
    const-string v1, "Name"

    .line 18
    .line 19
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 22
    .line 23
    .line 24
    const-string v1, "CoverUrl"

    .line 25
    .line 26
    iget-object v2, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mImageUrl:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 29
    .line 30
    .line 31
    new-instance v1, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 34
    .line 35
    .line 36
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mContentId:Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string p1, ""

    .line 42
    .line 43
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    const-string v1, "ArtistId"

    .line 51
    .line 52
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 53
    .line 54
    .line 55
    iget-object p1, p0, Ld6/f;->a:Landroid/content/Context;

    .line 56
    .line 57
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 58
    .line 59
    .line 60
    return-void
.end method

.method public j2(Lcom/auraudio/music/smartplayer/model/ItemModel;)V
    .locals 12

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object v1, p0, Ld6/f;->a:Landroid/content/Context;

    .line 4
    .line 5
    const-class v2, Lcom/auraudio/music/onlinesource/tidal/TidalPlaylistInfoActivity;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, LH4/h;

    .line 18
    .line 19
    new-instance v11, Lp6/d;

    .line 20
    .line 21
    iget-wide v2, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mId:J

    .line 22
    .line 23
    long-to-int v4, v2

    .line 24
    iget-object v5, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mUuid:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v6, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mName:Ljava/lang/String;

    .line 27
    .line 28
    iget-object v7, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mImageUrl:Ljava/lang/String;

    .line 29
    .line 30
    iget-object v8, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mDescription:Ljava/lang/String;

    .line 31
    .line 32
    iget-object v9, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtist:Ljava/lang/String;

    .line 33
    .line 34
    iget-wide v2, p1, Lcom/auraudio/music/smartplayer/model/ItemModel;->mArtistId:J

    .line 35
    .line 36
    long-to-int v10, v2

    .line 37
    const-string v3, ""

    .line 38
    .line 39
    move-object v2, v11

    .line 40
    invoke-direct/range {v2 .. v10}, Lp6/d;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 41
    .line 42
    .line 43
    const/16 p1, 0x28

    .line 44
    .line 45
    const/16 v2, 0x27

    .line 46
    .line 47
    invoke-direct {v1, p1, v2, v11}, LH4/h;-><init>(IILjava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public k2()V
    .locals 2

    .line 1
    const/16 v0, 0x1b

    .line 2
    .line 3
    iget-object v1, p0, Ld6/f;->e:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {p0, v0, v1}, Ld6/f;->e2(ILjava/lang/String;)V

    .line 6
    .line 7
    .line 8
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
    iput-object p2, p0, Ld6/f;->a:Landroid/content/Context;

    .line 14
    .line 15
    invoke-direct {p0, p1}, Ld6/f;->initUI(Landroid/view/View;)V

    .line 16
    .line 17
    .line 18
    invoke-direct {p0}, Ld6/f;->initRecyclerView()V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0}, Ld6/f;->registerEventBus()V

    .line 22
    .line 23
    .line 24
    return-object p1
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ld6/f;->unregisterEventBus()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Ld6/f;->d:Lo6/c;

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

    iput-object p1, p0, Ld6/f;->e:Ljava/lang/String;

    .line 3
    iget-boolean p1, p0, Ld6/f;->g:Z

    if-nez p1, :cond_1

    .line 4
    invoke-direct {p0}, Ld6/f;->l2()V

    goto :goto_0

    :cond_1
    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Ld6/f;->h:Z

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
    iput-boolean p1, p0, Ld6/f;->h:Z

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
    iput-boolean p1, p0, Ld6/f;->g:Z

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-boolean p1, p0, Ld6/f;->h:Z

    .line 10
    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    invoke-direct {p0}, Ld6/f;->l2()V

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
    iget-object v0, p0, Ld6/f;->d:Lo6/c;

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
