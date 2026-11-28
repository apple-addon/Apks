.class public LM6/s1;
.super LM6/y;
.source "SourceFile"

# interfaces
.implements Lt5/B$a;


# static fields
.field public static final s:Lorg/apache/log4j/Logger;

.field public static t:I = 0x0

.field public static final u:Ljava/lang/String; = "OnlineSourceListFragmen"


# instance fields
.field public a:Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;

.field public b:Landroid/app/Activity;

.field public c:Landroid/view/View;

.field public d:Landroid/view/View;

.field public e:Landroid/widget/LinearLayout;

.field public f:Lcom/auraudio/music/ui/view/HeadViewLayout;

.field public g:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

.field public h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public i:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/fragment/app/Fragment;",
            ">;"
        }
    .end annotation
.end field

.field public j:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/ui/widgets/MenuItemView;",
            ">;"
        }
    .end annotation
.end field

.field public k:Lcom/auraudio/music/ui/widgets/ChildViewPager;

.field public l:Lcom/auraudio/music/ui/adapters3/v;

.field public m:Landroid/widget/ImageView;

.field public n:Landroid/widget/ImageView;

.field public o:Lcom/auraudio/music/widget/t;

.field public p:Z

.field public q:Lcom/auraudio/music/ui/view/HeadViewLayout$b;

.field public r:Lcom/auraudio/music/ui/widgets/MenuItemView;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, LM6/s1;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LM6/s1;->s:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, LM6/y;-><init>()V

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
    iput-object v0, p0, LM6/s1;->h:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LM6/s1;->i:Ljava/util/List;

    .line 17
    .line 18
    new-instance v0, Ljava/util/HashMap;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, LM6/s1;->j:Ljava/util/HashMap;

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    iput-boolean v0, p0, LM6/s1;->p:Z

    .line 27
    .line 28
    return-void
.end method

.method private A1()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/s1;->a:Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LM6/s1;->a:Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, LM6/s1;->a:Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;

    .line 13
    .line 14
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, p0, v1}, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->getView(Lt5/B$a;Landroid/app/Activity;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private synthetic B1(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LM6/s1;->z1(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic C1(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, LM6/s1;->o:Lcom/auraudio/music/widget/t;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/widget/t;->c:Landroid/widget/PopupWindow;

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/widget/PopupWindow;->dismiss()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private synthetic E1()V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LM6/s1;->p:Z

    .line 3
    .line 4
    invoke-virtual {p0}, LM6/s1;->onResume()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, LM6/s1;->d:Landroid/view/View;

    .line 8
    .line 9
    const/4 v1, 0x4

    .line 10
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, LM6/s1;->g:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private initUI(Landroid/view/View;)V
    .locals 2

    .line 1
    const v0, 0x7f0a09f5

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 9
    .line 10
    iput-object p1, p0, LM6/s1;->k:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 11
    .line 12
    new-instance p1, Lcom/auraudio/music/ui/adapters3/v;

    .line 13
    .line 14
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getChildFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, LM6/s1;->i:Ljava/util/List;

    .line 19
    .line 20
    invoke-direct {p1, v0, v1}, Lcom/auraudio/music/ui/adapters3/v;-><init>(Landroidx/fragment/app/FragmentManager;Ljava/util/List;)V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, LM6/s1;->l:Lcom/auraudio/music/ui/adapters3/v;

    .line 24
    .line 25
    iget-object v0, p0, LM6/s1;->k:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 26
    .line 27
    invoke-virtual {v0, p1}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Lg1/a;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public static synthetic t1(LM6/s1;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LM6/s1;->C1(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u1(LM6/s1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LM6/s1;->E1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic w1(LM6/s1;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LM6/s1;->B1(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic x1(LM6/s1;)Lcom/auraudio/music/ui/widgets/ChildViewPager;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/s1;->k:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 2
    .line 3
    return-object p0
.end method

.method private y1(Landroid/view/View;)V
    .locals 3

    .line 1
    const v0, 0x7f0a028f

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 9
    .line 10
    iput-object v0, p0, LM6/s1;->d:Landroid/view/View;

    .line 11
    .line 12
    const v0, 0x7f0a079f

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, LM6/s1;->c:Landroid/view/View;

    .line 20
    .line 21
    const v0, 0x7f0a03bd

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Landroid/widget/LinearLayout;

    .line 29
    .line 30
    iput-object v0, p0, LM6/s1;->e:Landroid/widget/LinearLayout;

    .line 31
    .line 32
    const v0, 0x7f0a076d

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

    .line 40
    .line 41
    iput-object v0, p0, LM6/s1;->g:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

    .line 42
    .line 43
    iget-object v0, p0, LM6/s1;->b:Landroid/app/Activity;

    .line 44
    .line 45
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/GetSize;->getscreenWidth(Landroid/content/Context;)I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    iget-object v1, p0, LM6/s1;->b:Landroid/app/Activity;

    .line 50
    .line 51
    const/high16 v2, 0x42040000    # 33.0f

    .line 52
    .line 53
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    sub-int/2addr v0, v1

    .line 58
    div-int/lit8 v0, v0, 0x4

    .line 59
    .line 60
    sput v0, LM6/s1;->t:I

    .line 61
    .line 62
    const v0, 0x7f0a0a39

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    check-cast v0, Landroid/widget/ImageView;

    .line 70
    .line 71
    iput-object v0, p0, LM6/s1;->m:Landroid/widget/ImageView;

    .line 72
    .line 73
    const v0, 0x7f0a08a7

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    check-cast v0, Landroid/widget/ImageView;

    .line 81
    .line 82
    iput-object v0, p0, LM6/s1;->n:Landroid/widget/ImageView;

    .line 83
    .line 84
    iget-object v0, p0, LM6/s1;->m:Landroid/widget/ImageView;

    .line 85
    .line 86
    new-instance v1, LM6/p1;

    .line 87
    .line 88
    invoke-direct {v1, p0}, LM6/p1;-><init>(LM6/s1;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 92
    .line 93
    .line 94
    iget-object v0, p0, LM6/s1;->n:Landroid/widget/ImageView;

    .line 95
    .line 96
    new-instance v1, LM6/q1;

    .line 97
    .line 98
    invoke-direct {v1, p0}, LM6/q1;-><init>(LM6/s1;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 102
    .line 103
    .line 104
    const v0, 0x7f0a0807

    .line 105
    .line 106
    .line 107
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    check-cast p1, Lcom/auraudio/music/ui/view/HeadViewLayout;

    .line 112
    .line 113
    iput-object p1, p0, LM6/s1;->f:Lcom/auraudio/music/ui/view/HeadViewLayout;

    .line 114
    .line 115
    iget-object p1, p0, LM6/s1;->n:Landroid/widget/ImageView;

    .line 116
    .line 117
    const/16 v0, 0x8

    .line 118
    .line 119
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 120
    .line 121
    .line 122
    iget-object p1, p0, LM6/s1;->m:Landroid/widget/ImageView;

    .line 123
    .line 124
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 125
    .line 126
    .line 127
    iget-object p1, p0, LM6/s1;->d:Landroid/view/View;

    .line 128
    .line 129
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 130
    .line 131
    .line 132
    iget-object p1, p0, LM6/s1;->g:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

    .line 133
    .line 134
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 135
    .line 136
    .line 137
    return-void
.end method

.method private z1(Landroid/view/View;)V
    .locals 2

    .line 1
    new-instance p1, Lcom/auraudio/music/widget/t;

    .line 2
    .line 3
    iget-object v0, p0, LM6/s1;->b:Landroid/app/Activity;

    .line 4
    .line 5
    const/4 v1, 0x3

    .line 6
    invoke-direct {p1, v0, v1}, Lcom/auraudio/music/widget/t;-><init>(Landroid/content/Context;I)V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LM6/s1;->o:Lcom/auraudio/music/widget/t;

    .line 10
    .line 11
    iget-object p1, p1, Lcom/auraudio/music/widget/t;->c:Landroid/widget/PopupWindow;

    .line 12
    .line 13
    new-instance v0, LM6/r1;

    .line 14
    .line 15
    invoke-direct {v0, p0}, LM6/r1;-><init>(LM6/s1;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v0}, Landroid/widget/PopupWindow;->setOnDismissListener(Landroid/widget/PopupWindow$OnDismissListener;)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, LM6/s1;->o:Lcom/auraudio/music/widget/t;

    .line 22
    .line 23
    iget-object p1, p1, Lcom/auraudio/music/widget/t;->c:Landroid/widget/PopupWindow;

    .line 24
    .line 25
    iget-object v0, p0, LM6/s1;->d:Landroid/view/View;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-virtual {p1, v0, v1, v1}, Landroid/widget/PopupWindow;->showAsDropDown(Landroid/view/View;II)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, LM6/s1;->d:Landroid/view/View;

    .line 32
    .line 33
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, LM6/s1;->g:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

    .line 37
    .line 38
    const/4 v0, 0x4

    .line 39
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 40
    .line 41
    .line 42
    return-void
.end method


# virtual methods
.method public J()V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/s1;->e:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViewsInLayout()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public L(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/s1;->k:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getViewPager()Landroidx/viewpager/widget/ViewPager;
    .locals 1

    .line 1
    iget-object v0, p0, LM6/s1;->k:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 2
    .line 3
    return-object v0
.end method

.method public lazyFetchData()V
    .locals 1

    .line 1
    invoke-super {p0}, LM6/y;->lazyFetchData()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LM6/s1;->a:Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->updateDatas()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onAttach(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onAttach(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LM6/s1;->b:Landroid/app/Activity;

    .line 5
    .line 6
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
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
    const p2, 0x7f0d0152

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
    iput-object p2, p0, LM6/s1;->b:Landroid/app/Activity;

    .line 14
    .line 15
    invoke-direct {p0, p1}, LM6/s1;->initUI(Landroid/view/View;)V

    .line 16
    .line 17
    .line 18
    invoke-direct {p0, p1}, LM6/s1;->y1(Landroid/view/View;)V

    .line 19
    .line 20
    .line 21
    iget-object p2, p0, LM6/s1;->a:Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;

    .line 22
    .line 23
    if-nez p2, :cond_0

    .line 24
    .line 25
    new-instance p2, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;

    .line 26
    .line 27
    invoke-direct {p2}, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object p2, p0, LM6/s1;->a:Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;

    .line 31
    .line 32
    :cond_0
    iget-object p2, p0, LM6/s1;->a:Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;

    .line 33
    .line 34
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 35
    .line 36
    .line 37
    move-result-object p3

    .line 38
    invoke-virtual {p2, p0, p3}, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->getView(Lt5/B$a;Landroid/app/Activity;)V

    .line 39
    .line 40
    .line 41
    return-object p1
.end method

.method public onDestroyView()V
    .locals 1

    .line 1
    invoke-super {p0}, LM6/y;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LM6/s1;->a:Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->onFragmentDestroyView()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_3

    .line 6
    .line 7
    iget-object v0, p0, LM6/s1;->k:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, LM6/s1;->a:Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;

    .line 13
    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    if-nez p1, :cond_1

    .line 17
    .line 18
    invoke-direct {p0}, LM6/s1;->A1()V

    .line 19
    .line 20
    .line 21
    :cond_1
    iget-object v0, p0, LM6/s1;->a:Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;

    .line 22
    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    invoke-virtual {v0, p1}, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->onHiddenChanged(Z)V

    .line 26
    .line 27
    .line 28
    :cond_2
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_3
    :goto_0
    new-instance p1, Ljava/lang/Exception;

    .line 33
    .line 34
    const-string v0, "getActivity() == null || mViewPager == null"

    .line 35
    .line 36
    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LM6/s1;->p:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LM6/s1;->a:Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->updateDatas()V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-boolean v0, p0, LM6/s1;->p:Z

    .line 12
    .line 13
    :cond_0
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 0
    .param p1    # Landroid/os/Bundle;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    return-void
.end method

.method public updateFragmentDatas(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/fragment/app/Fragment;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LM6/s1;->k:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LM6/s1;->k:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViewsInLayout()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, LM6/s1;->i:Ljava/util/List;

    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/tools/Util;->isShowScanEnsureDialog()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    iget-object v0, p0, LM6/s1;->l:Lcom/auraudio/music/ui/adapters3/v;

    .line 22
    .line 23
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters3/v;->e(Ljava/util/List;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public updateMenuView(Ljava/util/List;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LM6/s1;->h:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LM6/s1;->h:Ljava/util/List;

    .line 7
    .line 8
    iget-object v0, p0, LM6/s1;->b:Landroid/app/Activity;

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    const/high16 v1, 0x42180000    # 38.0f

    .line 14
    .line 15
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    const/4 v2, 0x0

    .line 24
    const/4 v3, 0x0

    .line 25
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    if-eqz v4, :cond_2

    .line 30
    .line 31
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    check-cast v4, Ljava/lang/Integer;

    .line 36
    .line 37
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    new-instance v5, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 42
    .line 43
    iget-object v6, p0, LM6/s1;->b:Landroid/app/Activity;

    .line 44
    .line 45
    invoke-direct {v5, v6}, Lcom/auraudio/music/ui/widgets/MenuItemView;-><init>(Landroid/content/Context;)V

    .line 46
    .line 47
    .line 48
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 49
    .line 50
    .line 51
    move-result v6

    .line 52
    add-int/lit8 v6, v6, -0x1

    .line 53
    .line 54
    if-ne v3, v6, :cond_1

    .line 55
    .line 56
    move v6, v0

    .line 57
    goto :goto_1

    .line 58
    :cond_1
    const/4 v6, 0x0

    .line 59
    :goto_1
    invoke-virtual {v5, v0, v6}, Lcom/auraudio/music/ui/widgets/MenuItemView;->b(II)V

    .line 60
    .line 61
    .line 62
    iget-object v6, p0, LM6/s1;->b:Landroid/app/Activity;

    .line 63
    .line 64
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    invoke-virtual {v6, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v6

    .line 72
    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v5, v4}, Lcom/auraudio/music/ui/widgets/MenuItemView;->setStringID(I)V

    .line 76
    .line 77
    .line 78
    iget-object v6, p0, LM6/s1;->e:Landroid/widget/LinearLayout;

    .line 79
    .line 80
    invoke-virtual {v6, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 81
    .line 82
    .line 83
    iget-object v6, p0, LM6/s1;->j:Ljava/util/HashMap;

    .line 84
    .line 85
    iget-object v7, p0, LM6/s1;->b:Landroid/app/Activity;

    .line 86
    .line 87
    invoke-virtual {v7}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 88
    .line 89
    .line 90
    move-result-object v7

    .line 91
    invoke-virtual {v7, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    invoke-virtual {v6, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    add-int/lit8 v3, v3, 0x1

    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_2
    iget-object v0, p0, LM6/s1;->k:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 102
    .line 103
    invoke-virtual {v0}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    iget-object v1, p0, LM6/s1;->k:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 108
    .line 109
    invoke-virtual {v1}, Landroidx/viewpager/widget/ViewPager;->getAdapter()Lg1/a;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    invoke-virtual {v1}, Lg1/a;->getCount()I

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    if-gt v0, v1, :cond_3

    .line 118
    .line 119
    iget-object v0, p0, LM6/s1;->k:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 120
    .line 121
    invoke-virtual {v0}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    goto :goto_2

    .line 126
    :cond_3
    iget-object v0, p0, LM6/s1;->k:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 127
    .line 128
    invoke-virtual {v0}, Landroidx/viewpager/widget/ViewPager;->getAdapter()Lg1/a;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    invoke-virtual {v0}, Lg1/a;->getCount()I

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    add-int/lit8 v0, v0, -0x1

    .line 137
    .line 138
    :goto_2
    invoke-virtual {p0, v0}, LM6/s1;->updateSelectPosition(I)V

    .line 139
    .line 140
    .line 141
    iget-object v0, p0, LM6/s1;->a:Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;

    .line 142
    .line 143
    iget-object v1, p0, LM6/s1;->j:Ljava/util/HashMap;

    .line 144
    .line 145
    invoke-virtual {v0, v1}, Lcom/auraudio/music/Presenter/OnlineSourceListFragmentPresenter;->initMenuListener(Ljava/util/HashMap;)V

    .line 146
    .line 147
    .line 148
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasSonyHires()Z

    .line 149
    .line 150
    .line 151
    move-result v0

    .line 152
    if-eqz v0, :cond_5

    .line 153
    .line 154
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isIsHadSonyMall()Z

    .line 155
    .line 156
    .line 157
    move-result v0

    .line 158
    if-eqz v0, :cond_5

    .line 159
    .line 160
    iget-object v0, p0, LM6/s1;->b:Landroid/app/Activity;

    .line 161
    .line 162
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->getOnlineMusicSource(Landroid/content/Context;)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/Util;->SONY_SOURCE:Ljava/lang/String;

    .line 167
    .line 168
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v0

    .line 172
    if-eqz v0, :cond_5

    .line 173
    .line 174
    iget-object v0, p0, LM6/s1;->f:Lcom/auraudio/music/ui/view/HeadViewLayout;

    .line 175
    .line 176
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 177
    .line 178
    .line 179
    iget-object v0, p0, LM6/s1;->f:Lcom/auraudio/music/ui/view/HeadViewLayout;

    .line 180
    .line 181
    iget-object v1, p0, LM6/s1;->k:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 182
    .line 183
    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/ui/view/HeadViewLayout;->a(Ljava/util/List;Landroidx/viewpager/widget/ViewPager;)V

    .line 184
    .line 185
    .line 186
    iget-object p1, p0, LM6/s1;->q:Lcom/auraudio/music/ui/view/HeadViewLayout$b;

    .line 187
    .line 188
    if-nez p1, :cond_4

    .line 189
    .line 190
    new-instance p1, LM6/s1$a;

    .line 191
    .line 192
    invoke-direct {p1, p0}, LM6/s1$a;-><init>(LM6/s1;)V

    .line 193
    .line 194
    .line 195
    iput-object p1, p0, LM6/s1;->q:Lcom/auraudio/music/ui/view/HeadViewLayout$b;

    .line 196
    .line 197
    :cond_4
    iget-object p1, p0, LM6/s1;->f:Lcom/auraudio/music/ui/view/HeadViewLayout;

    .line 198
    .line 199
    iget-object v0, p0, LM6/s1;->q:Lcom/auraudio/music/ui/view/HeadViewLayout$b;

    .line 200
    .line 201
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/view/HeadViewLayout;->setTitleOnclick(Lcom/auraudio/music/ui/view/HeadViewLayout$b;)V

    .line 202
    .line 203
    .line 204
    goto :goto_3

    .line 205
    :cond_5
    iget-object p1, p0, LM6/s1;->f:Lcom/auraudio/music/ui/view/HeadViewLayout;

    .line 206
    .line 207
    const/16 v0, 0x8

    .line 208
    .line 209
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 210
    .line 211
    .line 212
    :goto_3
    return-void
.end method

.method public updateSelectPosition(I)V
    .locals 3

    .line 1
    iget-object v0, p0, LM6/s1;->r:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/MenuItemView;->setSelect(Z)V

    .line 7
    .line 8
    .line 9
    :cond_0
    iget-object v0, p0, LM6/s1;->h:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    iget-object v0, p0, LM6/s1;->h:Ljava/util/List;

    .line 18
    .line 19
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-lt p1, v0, :cond_1

    .line 24
    .line 25
    iget-object v0, p0, LM6/s1;->h:Ljava/util/List;

    .line 26
    .line 27
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Ljava/lang/Integer;

    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    iget-object v0, p0, LM6/s1;->h:Ljava/util/List;

    .line 39
    .line 40
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Ljava/lang/Integer;

    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    :goto_0
    iget-object v1, p0, LM6/s1;->j:Ljava/util/HashMap;

    .line 51
    .line 52
    iget-object v2, p0, LM6/s1;->b:Landroid/app/Activity;

    .line 53
    .line 54
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-virtual {v2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    check-cast v0, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 67
    .line 68
    if-eqz v0, :cond_2

    .line 69
    .line 70
    const/4 v1, 0x1

    .line 71
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/MenuItemView;->setSelect(Z)V

    .line 72
    .line 73
    .line 74
    iput-object v0, p0, LM6/s1;->r:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 75
    .line 76
    iget-object v1, p0, LM6/s1;->g:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

    .line 77
    .line 78
    invoke-virtual {v1, v0}, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;->setCenter(Landroid/view/View;)V

    .line 79
    .line 80
    .line 81
    :cond_2
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasSonyHires()Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    if-eqz v0, :cond_3

    .line 86
    .line 87
    iget-object v0, p0, LM6/s1;->b:Landroid/app/Activity;

    .line 88
    .line 89
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->getOnlineMusicSource(Landroid/content/Context;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/Util;->SONY_SOURCE:Ljava/lang/String;

    .line 94
    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    if-eqz v0, :cond_3

    .line 100
    .line 101
    iget-object v0, p0, LM6/s1;->f:Lcom/auraudio/music/ui/view/HeadViewLayout;

    .line 102
    .line 103
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/view/HeadViewLayout;->setSelectTitle(I)V

    .line 104
    .line 105
    .line 106
    :cond_3
    return-void
.end method
