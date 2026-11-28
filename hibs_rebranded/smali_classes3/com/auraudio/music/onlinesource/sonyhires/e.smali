.class public Lcom/auraudio/music/onlinesource/sonyhires/e;
.super Lcom/auraudio/music/ui/fragment/L0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/onlinesource/sonyhires/e$b;
    }
.end annotation


# static fields
.field public static final m:Ljava/lang/String; = "SonyRankingCategoryFrag"


# instance fields
.field public a:Landroid/view/View;

.field public b:Z

.field public c:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingInfoBean;

.field public d:Landroid/widget/ListView;

.field public e:Landroid/widget/RelativeLayout;

.field public f:Landroid/widget/TextView;

.field public g:Landroid/widget/ProgressBar;

.field public h:Landroid/widget/TextView;

.field public i:Landroid/widget/TextView;

.field public j:Landroid/widget/TextView;

.field public k:Landroid/widget/RelativeLayout;

.field public l:Lcom/auraudio/music/onlinesource/sonyhires/e$b;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/L0;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/e;->b:Z

    .line 6
    .line 7
    return-void
.end method

.method public static synthetic A1(Lcom/auraudio/music/onlinesource/sonyhires/e;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic B1(Lcom/auraudio/music/onlinesource/sonyhires/e;Ljava/lang/String;Landroid/widget/ImageView;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/e;->downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private C1()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/e;->d:Landroid/widget/ListView;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/e;->e:Landroid/widget/RelativeLayout;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/e;->g:Landroid/widget/ProgressBar;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/e;->h:Landroid/widget/TextView;

    .line 20
    .line 21
    const v1, 0x7f130452

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/e;->i:Landroid/widget/TextView;

    .line 32
    .line 33
    const v1, 0x7f130453

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/e;->j:Landroid/widget/TextView;

    .line 44
    .line 45
    const v1, 0x7f130165

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method private E1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/e;->d:Landroid/widget/ListView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/e;->e:Landroid/widget/RelativeLayout;

    .line 8
    .line 9
    const/16 v1, 0x8

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private c(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingCategoryBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/e;->l:Lcom/auraudio/music/onlinesource/sonyhires/e$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/e$b;->a(Lcom/auraudio/music/onlinesource/sonyhires/e$b;Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/e;->l:Lcom/auraudio/music/onlinesource/sonyhires/e$b;

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method private downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V
    .locals 1

    .line 1
    invoke-static {p0}, LI2/l;->L(Landroidx/fragment/app/Fragment;)LI2/q;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const v0, 0x7f08048f

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, v0}, LI2/f;->x0(I)LI2/f;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1, p2}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private initAdapter()V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/e$b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/e$b;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/e;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/e;->l:Lcom/auraudio/music/onlinesource/sonyhires/e$b;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/e;->c:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingInfoBean;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingInfoBean;->getCategoryList()Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-static {v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/e$b;->a(Lcom/auraudio/music/onlinesource/sonyhires/e$b;Ljava/util/List;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/e;->d:Landroid/widget/ListView;

    .line 20
    .line 21
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/e;->l:Lcom/auraudio/music/onlinesource/sonyhires/e$b;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/e;->d:Landroid/widget/ListView;

    .line 27
    .line 28
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/e$a;

    .line 29
    .line 30
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/e$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/e;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method private initView(Landroid/view/View;)V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ClickableViewAccessibility"
        }
    .end annotation

    .line 1
    const v0, 0x7f0a0606

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/ListView;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/e;->d:Landroid/widget/ListView;

    .line 11
    .line 12
    const v0, 0x7f0a0624

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/e;->e:Landroid/widget/RelativeLayout;

    .line 22
    .line 23
    const v0, 0x7f0a0627

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Landroid/widget/TextView;

    .line 31
    .line 32
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/e;->f:Landroid/widget/TextView;

    .line 33
    .line 34
    const v0, 0x7f0a05ed

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Landroid/widget/ProgressBar;

    .line 42
    .line 43
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/e;->g:Landroid/widget/ProgressBar;

    .line 44
    .line 45
    const v0, 0x7f0a0625

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Landroid/widget/TextView;

    .line 53
    .line 54
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/e;->h:Landroid/widget/TextView;

    .line 55
    .line 56
    const v0, 0x7f0a0601

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Landroid/widget/TextView;

    .line 64
    .line 65
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/e;->i:Landroid/widget/TextView;

    .line 66
    .line 67
    const v0, 0x7f0a0626

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    check-cast v0, Landroid/widget/TextView;

    .line 75
    .line 76
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/e;->j:Landroid/widget/TextView;

    .line 77
    .line 78
    const v0, 0x7f0a0628

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    check-cast p1, Landroid/widget/RelativeLayout;

    .line 86
    .line 87
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/e;->k:Landroid/widget/RelativeLayout;

    .line 88
    .line 89
    const/4 v0, 0x0

    .line 90
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 91
    .line 92
    .line 93
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/e;->e:Landroid/widget/RelativeLayout;

    .line 94
    .line 95
    const/16 v1, 0x8

    .line 96
    .line 97
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 98
    .line 99
    .line 100
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/e;->g:Landroid/widget/ProgressBar;

    .line 101
    .line 102
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 103
    .line 104
    .line 105
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/e;->d:Landroid/widget/ListView;

    .line 106
    .line 107
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 108
    .line 109
    .line 110
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/e;->initAdapter()V

    .line 111
    .line 112
    .line 113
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

.method public static synthetic y1(Lcom/auraudio/music/onlinesource/sonyhires/e;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/e;->G1(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z1(Lcom/auraudio/music/onlinesource/sonyhires/e;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingInfoBean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/e;->c:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingInfoBean;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public F1(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingInfoBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/e;->c:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingInfoBean;

    .line 2
    .line 3
    return-void
.end method

.method public final G1(I)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, LO5/g;->h(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const v0, 0x7f130158

    .line 16
    .line 17
    .line 18
    invoke-static {p1, v0}, LG4/c;->a(Landroid/content/Context;I)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    new-instance v0, Landroid/content/Intent;

    .line 23
    .line 24
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const-class v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingTrackListActivity;

    .line 29
    .line 30
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 31
    .line 32
    .line 33
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/e;->c:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingInfoBean;

    .line 34
    .line 35
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingInfoBean;->getId()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    const-string v2, "rankingTypeId"

    .line 40
    .line 41
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 42
    .line 43
    .line 44
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/e;->c:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingInfoBean;

    .line 45
    .line 46
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingInfoBean;->getCategoryList()Ljava/util/List;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    check-cast v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingCategoryBean;

    .line 55
    .line 56
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingCategoryBean;->getId()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    const-string v2, "categoryId"

    .line 61
    .line 62
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 63
    .line 64
    .line 65
    new-instance v1, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 68
    .line 69
    .line 70
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/e;->c:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingInfoBean;

    .line 71
    .line 72
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingInfoBean;->getCategoryList()Ljava/util/List;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    invoke-interface {v2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingCategoryBean;

    .line 81
    .line 82
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingCategoryBean;->getName()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    const-string p1, "\u5355\u66f2\u70ed\u64ad"

    .line 90
    .line 91
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/e;->c:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingInfoBean;

    .line 95
    .line 96
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingInfoBean;->getName()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    const-string v1, "name"

    .line 108
    .line 109
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 110
    .line 111
    .line 112
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 113
    .line 114
    .line 115
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1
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
    const p3, 0x7f0d02a9

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/e;->a:Landroid/view/View;

    .line 10
    .line 11
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/e;->initView(Landroid/view/View;)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/e;->a:Landroid/view/View;

    .line 15
    .line 16
    return-object p1
.end method

.method public onEvent(Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity$c;)V
    .locals 4
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity$c;->a()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-ge v0, v1, :cond_1

    .line 11
    .line 12
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingInfoBean;

    .line 17
    .line 18
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/e;->c:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingInfoBean;

    .line 19
    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingInfoBean;->getId()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/e;->c:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingInfoBean;

    .line 27
    .line 28
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingInfoBean;->getId()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_0

    .line 37
    .line 38
    iput-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/e;->c:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingInfoBean;

    .line 39
    .line 40
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingInfoBean;->getCategoryList()Ljava/util/List;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-direct {p0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/e;->c(Ljava/util/List;)V

    .line 45
    .line 46
    .line 47
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onResume()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/ui/fragment/L0;->onResume()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onStart()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onStart()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/e;->registerEventBus()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onStop()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onStop()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/e;->unregisterEventBus()V

    .line 5
    .line 6
    .line 7
    return-void
.end method
