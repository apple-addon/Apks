.class public LM6/a1;
.super LM6/y;
.source "SourceFile"

# interfaces
.implements Lt5/B$a;


# static fields
.field public static final q:Lorg/apache/log4j/Logger;


# instance fields
.field public a:Lcom/auraudio/music/Presenter/ListFragmentPresenter;

.field public b:Landroid/app/Activity;

.field public c:Landroid/view/View;

.field public d:Landroid/view/View;

.field public e:Landroid/widget/LinearLayout;

.field public f:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

.field public g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/fragment/app/Fragment;",
            ">;"
        }
    .end annotation
.end field

.field public i:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/ui/widgets/MenuItemView;",
            ">;"
        }
    .end annotation
.end field

.field public j:Lcom/auraudio/music/ui/widgets/ChildViewPager;

.field public k:Lcom/auraudio/music/ui/adapters3/v;

.field public l:Landroid/widget/ImageView;

.field public m:Landroid/widget/ImageView;

.field public n:Lcom/auraudio/music/widget/t;

.field public o:Z

.field public p:Lcom/auraudio/music/ui/widgets/MenuItemView;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, LM6/a1;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LM6/a1;->q:Lorg/apache/log4j/Logger;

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
    iput-object v0, p0, LM6/a1;->g:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LM6/a1;->h:Ljava/util/List;

    .line 17
    .line 18
    new-instance v0, Ljava/util/HashMap;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, LM6/a1;->i:Ljava/util/HashMap;

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    iput-boolean v0, p0, LM6/a1;->o:Z

    .line 27
    .line 28
    return-void
.end method

.method private A1(Landroid/view/View;)V
    .locals 1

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
    iput-object v0, p0, LM6/a1;->d:Landroid/view/View;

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
    iput-object v0, p0, LM6/a1;->c:Landroid/view/View;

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
    iput-object v0, p0, LM6/a1;->e:Landroid/widget/LinearLayout;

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
    iput-object v0, p0, LM6/a1;->f:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

    .line 42
    .line 43
    const v0, 0x7f0a0a39

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    check-cast v0, Landroid/widget/ImageView;

    .line 51
    .line 52
    iput-object v0, p0, LM6/a1;->l:Landroid/widget/ImageView;

    .line 53
    .line 54
    const v0, 0x7f0a08a7

    .line 55
    .line 56
    .line 57
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    check-cast p1, Landroid/widget/ImageView;

    .line 62
    .line 63
    iput-object p1, p0, LM6/a1;->m:Landroid/widget/ImageView;

    .line 64
    .line 65
    iget-object p1, p0, LM6/a1;->l:Landroid/widget/ImageView;

    .line 66
    .line 67
    new-instance v0, LM6/Y0;

    .line 68
    .line 69
    invoke-direct {v0, p0}, LM6/Y0;-><init>(LM6/a1;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 73
    .line 74
    .line 75
    iget-object p1, p0, LM6/a1;->m:Landroid/widget/ImageView;

    .line 76
    .line 77
    new-instance v0, LM6/Z0;

    .line 78
    .line 79
    invoke-direct {v0, p0}, LM6/Z0;-><init>(LM6/a1;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 83
    .line 84
    .line 85
    return-void
.end method

.method private B1(Landroid/view/View;)V
    .locals 4

    .line 1
    iget-object p1, p0, LM6/a1;->n:Lcom/auraudio/music/widget/t;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    new-instance p1, Lcom/auraudio/music/widget/t;

    .line 6
    .line 7
    iget-object v0, p0, LM6/a1;->b:Landroid/app/Activity;

    .line 8
    .line 9
    const/4 v1, 0x2

    .line 10
    invoke-direct {p1, v0, v1}, Lcom/auraudio/music/widget/t;-><init>(Landroid/content/Context;I)V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, LM6/a1;->n:Lcom/auraudio/music/widget/t;

    .line 14
    .line 15
    :cond_0
    iget-object p1, p0, LM6/a1;->b:Landroid/app/Activity;

    .line 16
    .line 17
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    const/4 v0, 0x4

    .line 22
    const/4 v1, 0x0

    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    iget-object p1, p0, LM6/a1;->d:Landroid/view/View;

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    iget-object p1, p0, LM6/a1;->d:Landroid/view/View;

    .line 32
    .line 33
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 34
    .line 35
    .line 36
    :goto_0
    iget-object p1, p0, LM6/a1;->n:Lcom/auraudio/music/widget/t;

    .line 37
    .line 38
    iget-object p1, p1, Lcom/auraudio/music/widget/t;->c:Landroid/widget/PopupWindow;

    .line 39
    .line 40
    new-instance v2, LM6/X0;

    .line 41
    .line 42
    invoke-direct {v2, p0}, LM6/X0;-><init>(LM6/a1;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, v2}, Landroid/widget/PopupWindow;->setOnDismissListener(Landroid/widget/PopupWindow$OnDismissListener;)V

    .line 46
    .line 47
    .line 48
    const-string p1, "OnePlus"

    .line 49
    .line 50
    sget-object v2, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 51
    .line 52
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    if-eqz p1, :cond_2

    .line 57
    .line 58
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 59
    .line 60
    const/16 v2, 0x1b

    .line 61
    .line 62
    if-le p1, v2, :cond_2

    .line 63
    .line 64
    iget-object p1, p0, LM6/a1;->b:Landroid/app/Activity;

    .line 65
    .line 66
    invoke-static {p1}, Lcom/auraudio/music/tools/NotchScreenUtils;->getStatusBarHeight(Landroid/content/Context;)I

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    goto :goto_1

    .line 71
    :cond_2
    const/4 p1, 0x0

    .line 72
    :goto_1
    iget-object v2, p0, LM6/a1;->b:Landroid/app/Activity;

    .line 73
    .line 74
    invoke-static {v2}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    if-eqz v2, :cond_3

    .line 79
    .line 80
    iget-object v2, p0, LM6/a1;->b:Landroid/app/Activity;

    .line 81
    .line 82
    const/high16 v3, 0x42200000    # 40.0f

    .line 83
    .line 84
    invoke-static {v2, v3}, Lcom/auraudio/music/tools/Util;->dip2px(Landroid/content/Context;F)I

    .line 85
    .line 86
    .line 87
    move-result v2

    .line 88
    sub-int/2addr p1, v2

    .line 89
    goto :goto_2

    .line 90
    :cond_3
    iget-object v2, p0, LM6/a1;->d:Landroid/view/View;

    .line 91
    .line 92
    invoke-virtual {v2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 93
    .line 94
    .line 95
    :goto_2
    iget-object v2, p0, LM6/a1;->n:Lcom/auraudio/music/widget/t;

    .line 96
    .line 97
    iget-object v2, v2, Lcom/auraudio/music/widget/t;->c:Landroid/widget/PopupWindow;

    .line 98
    .line 99
    iget-object v3, p0, LM6/a1;->d:Landroid/view/View;

    .line 100
    .line 101
    invoke-virtual {v2, v3, v1, p1}, Landroid/widget/PopupWindow;->showAsDropDown(Landroid/view/View;II)V

    .line 102
    .line 103
    .line 104
    iget-object p1, p0, LM6/a1;->f:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

    .line 105
    .line 106
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 107
    .line 108
    .line 109
    return-void
.end method

.method private synthetic C1(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LM6/a1;->B1(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic E1(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, LM6/a1;->n:Lcom/auraudio/music/widget/t;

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

.method private synthetic F1()V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LM6/a1;->o:Z

    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/tools/MenuListTool;->getInstance()Lcom/auraudio/music/tools/MenuListTool;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/tools/MenuListTool;->isListNeedRefresh()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, LM6/a1;->onResume()V

    .line 15
    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, LM6/a1;->d:Landroid/view/View;

    .line 18
    .line 19
    const/4 v1, 0x4

    .line 20
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, LM6/a1;->f:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 27
    .line 28
    .line 29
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
    iput-object p1, p0, LM6/a1;->j:Lcom/auraudio/music/ui/widgets/ChildViewPager;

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
    iget-object v1, p0, LM6/a1;->h:Ljava/util/List;

    .line 19
    .line 20
    invoke-direct {p1, v0, v1}, Lcom/auraudio/music/ui/adapters3/v;-><init>(Landroidx/fragment/app/FragmentManager;Ljava/util/List;)V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, LM6/a1;->k:Lcom/auraudio/music/ui/adapters3/v;

    .line 24
    .line 25
    iget-object p1, p0, LM6/a1;->j:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 26
    .line 27
    const/4 v0, 0x3

    .line 28
    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->setOffscreenPageLimit(I)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, LM6/a1;->j:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 32
    .line 33
    iget-object v0, p0, LM6/a1;->k:Lcom/auraudio/music/ui/adapters3/v;

    .line 34
    .line 35
    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Lg1/a;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public static synthetic t1(LM6/a1;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LM6/a1;->C1(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u1(LM6/a1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LM6/a1;->F1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic w1(LM6/a1;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LM6/a1;->E1(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private x1(Landroid/view/View;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, LM6/a1$b;

    .line 4
    .line 5
    invoke-direct {v0, p0}, LM6/a1$b;-><init>(LM6/a1;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public static synthetic y1(LM6/a1;)Ljava/util/HashMap;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/a1;->i:Ljava/util/HashMap;

    .line 2
    .line 3
    return-object p0
.end method

.method private z1()V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/a1;->j:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, LM6/y;->setFoucsMove(Landroid/view/View;I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, LM6/a1;->d:Landroid/view/View;

    .line 8
    .line 9
    invoke-virtual {p0, v0, v1}, LM6/y;->setFoucsMove(Landroid/view/View;I)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, LM6/a1;->c:Landroid/view/View;

    .line 13
    .line 14
    invoke-virtual {p0, v0, v1}, LM6/y;->setFoucsMove(Landroid/view/View;I)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, LM6/a1;->e:Landroid/widget/LinearLayout;

    .line 18
    .line 19
    invoke-virtual {p0, v0, v1}, LM6/y;->setFoucsMove(Landroid/view/View;I)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, LM6/a1;->f:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

    .line 23
    .line 24
    invoke-virtual {p0, v0, v1}, LM6/y;->setFoucsMove(Landroid/view/View;I)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, LM6/a1;->k:Lcom/auraudio/music/ui/adapters3/v;

    .line 28
    .line 29
    new-instance v1, LM6/a1$a;

    .line 30
    .line 31
    invoke-direct {v1, p0}, LM6/a1$a;-><init>(LM6/a1;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters3/v;->d(Lcom/auraudio/music/ui/adapters3/v$a;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method


# virtual methods
.method public J()V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/a1;->e:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViewsInLayout()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public L(I)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "onPageSelected setViewPagerCurrentItem pos:"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v1, "lwp"

    .line 19
    .line 20
    invoke-static {v1, v0}, Lcom/activeandroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, LM6/a1;->j:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 24
    .line 25
    invoke-virtual {v0, p1}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public getViewPager()Landroidx/viewpager/widget/ViewPager;
    .locals 1

    .line 1
    iget-object v0, p0, LM6/a1;->j:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 2
    .line 3
    return-object v0
.end method

.method public lazyFetchData()V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/a1;->a:Lcom/auraudio/music/Presenter/ListFragmentPresenter;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/ListFragmentPresenter;->updateDatas()V

    .line 4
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
    .annotation build Lf/Q;
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-static {p2}, Lcom/auraudio/music/tools/Util;->checkIsUserLandScreenSmallLayout(Landroid/content/Context;)Z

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
    const p2, 0x7f0d0153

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
    const p2, 0x7f0d0152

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
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    iput-object p2, p0, LM6/a1;->b:Landroid/app/Activity;

    .line 32
    .line 33
    invoke-direct {p0, p1}, LM6/a1;->initUI(Landroid/view/View;)V

    .line 34
    .line 35
    .line 36
    invoke-direct {p0, p1}, LM6/a1;->A1(Landroid/view/View;)V

    .line 37
    .line 38
    .line 39
    iget-object p2, p0, LM6/a1;->a:Lcom/auraudio/music/Presenter/ListFragmentPresenter;

    .line 40
    .line 41
    if-nez p2, :cond_1

    .line 42
    .line 43
    new-instance p2, Lcom/auraudio/music/Presenter/ListFragmentPresenter;

    .line 44
    .line 45
    invoke-direct {p2}, Lcom/auraudio/music/Presenter/ListFragmentPresenter;-><init>()V

    .line 46
    .line 47
    .line 48
    iput-object p2, p0, LM6/a1;->a:Lcom/auraudio/music/Presenter/ListFragmentPresenter;

    .line 49
    .line 50
    :cond_1
    iget-object p2, p0, LM6/a1;->a:Lcom/auraudio/music/Presenter/ListFragmentPresenter;

    .line 51
    .line 52
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 53
    .line 54
    .line 55
    move-result-object p3

    .line 56
    invoke-virtual {p2, p0, p3}, Lcom/auraudio/music/Presenter/ListFragmentPresenter;->getView(Lt5/B$a;Landroid/app/Activity;)V

    .line 57
    .line 58
    .line 59
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 60
    .line 61
    .line 62
    move-result p2

    .line 63
    if-eqz p2, :cond_2

    .line 64
    .line 65
    invoke-direct {p0}, LM6/a1;->z1()V

    .line 66
    .line 67
    .line 68
    :cond_2
    return-object p1
.end method

.method public onDestroyView()V
    .locals 1

    .line 1
    invoke-super {p0}, LM6/y;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LM6/a1;->a:Lcom/auraudio/music/Presenter/ListFragmentPresenter;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/ListFragmentPresenter;->onFragmentDestroyView()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/a1;->a:Lcom/auraudio/music/Presenter/ListFragmentPresenter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/Presenter/ListFragmentPresenter;->onHiddenChanged(Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LM6/a1;->o:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LM6/a1;->a:Lcom/auraudio/music/Presenter/ListFragmentPresenter;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/ListFragmentPresenter;->updateDatas()V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-boolean v0, p0, LM6/a1;->o:Z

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
    iget-object v0, p0, LM6/a1;->j:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LM6/a1;->j:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViewsInLayout()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LM6/a1;->h:Ljava/util/List;

    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/tools/Util;->isShowScanEnsureDialog()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, LM6/a1;->k:Lcom/auraudio/music/ui/adapters3/v;

    .line 20
    .line 21
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters3/v;->e(Ljava/util/List;)V

    .line 22
    .line 23
    .line 24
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
    iget-object v0, p0, LM6/a1;->g:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LM6/a1;->g:Ljava/util/List;

    .line 7
    .line 8
    iget-object v0, p0, LM6/a1;->b:Landroid/app/Activity;

    .line 9
    .line 10
    const/high16 v1, 0x42180000    # 38.0f

    .line 11
    .line 12
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const/4 v2, 0x0

    .line 21
    const/4 v3, 0x0

    .line 22
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    if-eqz v4, :cond_1

    .line 27
    .line 28
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    check-cast v4, Ljava/lang/Integer;

    .line 33
    .line 34
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    new-instance v5, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 39
    .line 40
    iget-object v6, p0, LM6/a1;->b:Landroid/app/Activity;

    .line 41
    .line 42
    invoke-direct {v5, v6}, Lcom/auraudio/music/ui/widgets/MenuItemView;-><init>(Landroid/content/Context;)V

    .line 43
    .line 44
    .line 45
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 46
    .line 47
    .line 48
    move-result v6

    .line 49
    add-int/lit8 v6, v6, -0x1

    .line 50
    .line 51
    if-ne v3, v6, :cond_0

    .line 52
    .line 53
    move v6, v0

    .line 54
    goto :goto_1

    .line 55
    :cond_0
    const/4 v6, 0x0

    .line 56
    :goto_1
    invoke-virtual {v5, v0, v6}, Lcom/auraudio/music/ui/widgets/MenuItemView;->b(II)V

    .line 57
    .line 58
    .line 59
    iget-object v6, p0, LM6/a1;->b:Landroid/app/Activity;

    .line 60
    .line 61
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 62
    .line 63
    .line 64
    move-result-object v6

    .line 65
    invoke-virtual {v6, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v6

    .line 69
    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v5, v4}, Lcom/auraudio/music/ui/widgets/MenuItemView;->setStringID(I)V

    .line 73
    .line 74
    .line 75
    iget-object v6, p0, LM6/a1;->e:Landroid/widget/LinearLayout;

    .line 76
    .line 77
    invoke-virtual {v6, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 78
    .line 79
    .line 80
    iget-object v6, p0, LM6/a1;->i:Ljava/util/HashMap;

    .line 81
    .line 82
    iget-object v7, p0, LM6/a1;->b:Landroid/app/Activity;

    .line 83
    .line 84
    invoke-virtual {v7}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 85
    .line 86
    .line 87
    move-result-object v7

    .line 88
    invoke-virtual {v7, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    invoke-virtual {v6, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    add-int/lit8 v3, v3, 0x1

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_1
    iget-object p1, p0, LM6/a1;->j:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 99
    .line 100
    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    iget-object v0, p0, LM6/a1;->j:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 105
    .line 106
    invoke-virtual {v0}, Landroidx/viewpager/widget/ViewPager;->getAdapter()Lg1/a;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-virtual {v0}, Lg1/a;->getCount()I

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    if-gt p1, v0, :cond_2

    .line 115
    .line 116
    iget-object p1, p0, LM6/a1;->j:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 117
    .line 118
    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 119
    .line 120
    .line 121
    move-result p1

    .line 122
    goto :goto_2

    .line 123
    :cond_2
    iget-object p1, p0, LM6/a1;->j:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 124
    .line 125
    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->getAdapter()Lg1/a;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    invoke-virtual {p1}, Lg1/a;->getCount()I

    .line 130
    .line 131
    .line 132
    move-result p1

    .line 133
    add-int/lit8 p1, p1, -0x1

    .line 134
    .line 135
    :goto_2
    invoke-virtual {p0, p1}, LM6/a1;->updateSelectPosition(I)V

    .line 136
    .line 137
    .line 138
    iget-object p1, p0, LM6/a1;->a:Lcom/auraudio/music/Presenter/ListFragmentPresenter;

    .line 139
    .line 140
    iget-object v0, p0, LM6/a1;->i:Ljava/util/HashMap;

    .line 141
    .line 142
    invoke-virtual {p1, v0}, Lcom/auraudio/music/Presenter/ListFragmentPresenter;->initMenuListener(Ljava/util/HashMap;)V

    .line 143
    .line 144
    .line 145
    return-void
.end method

.method public updateSelectPosition(I)V
    .locals 2

    .line 1
    iget-object v0, p0, LM6/a1;->p:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/MenuItemView;->setSelect(Z)V

    .line 7
    .line 8
    .line 9
    :cond_0
    iget-object v0, p0, LM6/a1;->g:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Ljava/lang/Integer;

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    iget-object v0, p0, LM6/a1;->i:Ljava/util/HashMap;

    .line 22
    .line 23
    iget-object v1, p0, LM6/a1;->b:Landroid/app/Activity;

    .line 24
    .line 25
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    check-cast p1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 38
    .line 39
    if-eqz p1, :cond_1

    .line 40
    .line 41
    const/4 v0, 0x1

    .line 42
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/MenuItemView;->setSelect(Z)V

    .line 43
    .line 44
    .line 45
    iput-object p1, p0, LM6/a1;->p:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 46
    .line 47
    iget-object v0, p0, LM6/a1;->f:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

    .line 48
    .line 49
    invoke-virtual {v0, p1}, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;->setCenter(Landroid/view/View;)V

    .line 50
    .line 51
    .line 52
    :cond_1
    return-void
.end method
