.class public Lcom/auraudio/music/Cayin/ListCayinFragment;
.super LM6/y;
.source "SourceFile"

# interfaces
.implements Lt5/B$a;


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
    iput-object v0, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->g:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->h:Ljava/util/List;

    .line 17
    .line 18
    new-instance v0, Ljava/util/HashMap;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->i:Ljava/util/HashMap;

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    iput-boolean v0, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->o:Z

    .line 27
    .line 28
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
    iput-object p1, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->j:Lcom/auraudio/music/ui/widgets/ChildViewPager;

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
    iget-object v1, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->h:Ljava/util/List;

    .line 19
    .line 20
    invoke-direct {p1, v0, v1}, Lcom/auraudio/music/ui/adapters3/v;-><init>(Landroidx/fragment/app/FragmentManager;Ljava/util/List;)V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->k:Lcom/auraudio/music/ui/adapters3/v;

    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->j:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 26
    .line 27
    invoke-virtual {v0, p1}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Lg1/a;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public static synthetic t1(Lcom/auraudio/music/Cayin/ListCayinFragment;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/ListCayinFragment;->B1()V

    return-void
.end method

.method public static synthetic u1(Lcom/auraudio/music/Cayin/ListCayinFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Cayin/ListCayinFragment;->z1(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic w1(Lcom/auraudio/music/Cayin/ListCayinFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Cayin/ListCayinFragment;->A1(Landroid/view/View;)V

    return-void
.end method

.method private y1(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->n:Lcom/auraudio/music/widget/t;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    new-instance p1, Lcom/auraudio/music/widget/t;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->b:Landroid/app/Activity;

    .line 8
    .line 9
    const/4 v1, 0x2

    .line 10
    invoke-direct {p1, v0, v1}, Lcom/auraudio/music/widget/t;-><init>(Landroid/content/Context;I)V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->n:Lcom/auraudio/music/widget/t;

    .line 14
    .line 15
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->d:Landroid/view/View;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->n:Lcom/auraudio/music/widget/t;

    .line 22
    .line 23
    iget-object p1, p1, Lcom/auraudio/music/widget/t;->c:Landroid/widget/PopupWindow;

    .line 24
    .line 25
    new-instance v1, LC4/m;

    .line 26
    .line 27
    invoke-direct {v1, p0}, LC4/m;-><init>(Lcom/auraudio/music/Cayin/ListCayinFragment;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1, v1}, Landroid/widget/PopupWindow;->setOnDismissListener(Landroid/widget/PopupWindow$OnDismissListener;)V

    .line 31
    .line 32
    .line 33
    const-string p1, "OnePlus"

    .line 34
    .line 35
    sget-object v1, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_1

    .line 42
    .line 43
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 44
    .line 45
    const/16 v1, 0x1b

    .line 46
    .line 47
    if-le p1, v1, :cond_1

    .line 48
    .line 49
    iget-object p1, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->b:Landroid/app/Activity;

    .line 50
    .line 51
    invoke-static {p1}, Lcom/auraudio/music/tools/NotchScreenUtils;->getStatusBarHeight(Landroid/content/Context;)I

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    goto :goto_0

    .line 56
    :cond_1
    const/4 p1, 0x0

    .line 57
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->d:Landroid/view/View;

    .line 58
    .line 59
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 60
    .line 61
    .line 62
    iget-object v1, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->n:Lcom/auraudio/music/widget/t;

    .line 63
    .line 64
    iget-object v1, v1, Lcom/auraudio/music/widget/t;->c:Landroid/widget/PopupWindow;

    .line 65
    .line 66
    iget-object v2, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->d:Landroid/view/View;

    .line 67
    .line 68
    invoke-virtual {v1, v2, v0, p1}, Landroid/widget/PopupWindow;->showAsDropDown(Landroid/view/View;II)V

    .line 69
    .line 70
    .line 71
    iget-object p1, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->f:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

    .line 72
    .line 73
    const/4 v0, 0x4

    .line 74
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 75
    .line 76
    .line 77
    return-void
.end method


# virtual methods
.method public final synthetic A1(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->n:Lcom/auraudio/music/widget/t;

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

.method public final synthetic B1()V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->o:Z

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
    invoke-virtual {p0}, Lcom/auraudio/music/Cayin/ListCayinFragment;->onResume()V

    .line 15
    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->d:Landroid/view/View;

    .line 18
    .line 19
    const/4 v1, 0x4

    .line 20
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->f:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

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

.method public J()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->e:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViewsInLayout()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public L(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->j:Lcom/auraudio/music/ui/widgets/ChildViewPager;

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
    iget-object v0, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->j:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 2
    .line 3
    return-object v0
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
    const p2, 0x7f0d0151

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
    iput-object p2, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->b:Landroid/app/Activity;

    .line 14
    .line 15
    invoke-direct {p0, p1}, Lcom/auraudio/music/Cayin/ListCayinFragment;->initUI(Landroid/view/View;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Cayin/ListCayinFragment;->x1(Landroid/view/View;)V

    .line 19
    .line 20
    .line 21
    iget-object p2, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->a:Lcom/auraudio/music/Presenter/ListFragmentPresenter;

    .line 22
    .line 23
    if-nez p2, :cond_0

    .line 24
    .line 25
    new-instance p2, Lcom/auraudio/music/Presenter/ListFragmentPresenter;

    .line 26
    .line 27
    invoke-direct {p2}, Lcom/auraudio/music/Presenter/ListFragmentPresenter;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object p2, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->a:Lcom/auraudio/music/Presenter/ListFragmentPresenter;

    .line 31
    .line 32
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->a:Lcom/auraudio/music/Presenter/ListFragmentPresenter;

    .line 33
    .line 34
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 35
    .line 36
    .line 37
    move-result-object p3

    .line 38
    invoke-virtual {p2, p0, p3}, Lcom/auraudio/music/Presenter/ListFragmentPresenter;->getView(Lt5/B$a;Landroid/app/Activity;)V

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
    iget-object v0, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->a:Lcom/auraudio/music/Presenter/ListFragmentPresenter;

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
    iget-object v0, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->a:Lcom/auraudio/music/Presenter/ListFragmentPresenter;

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
    iget-boolean v0, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->o:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->a:Lcom/auraudio/music/Presenter/ListFragmentPresenter;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/ListFragmentPresenter;->updateDatas()V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-boolean v0, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->o:Z

    .line 12
    .line 13
    :cond_0
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 14
    .line 15
    .line 16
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
    iget-object v0, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->j:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->j:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViewsInLayout()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->h:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->k:Lcom/auraudio/music/ui/adapters3/v;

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
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->g:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->g:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const/high16 v0, 0x42180000    # 38.0f

    .line 16
    .line 17
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->g:Ljava/util/List;

    .line 22
    .line 23
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const/4 v1, 0x0

    .line 28
    const/4 v2, 0x0

    .line 29
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-eqz v3, :cond_1

    .line 34
    .line 35
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    check-cast v3, Ljava/lang/Integer;

    .line 40
    .line 41
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    new-instance v4, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 46
    .line 47
    iget-object v5, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->b:Landroid/app/Activity;

    .line 48
    .line 49
    invoke-direct {v4, v5}, Lcom/auraudio/music/ui/widgets/MenuItemView;-><init>(Landroid/content/Context;)V

    .line 50
    .line 51
    .line 52
    iget-object v5, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->g:Ljava/util/List;

    .line 53
    .line 54
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    add-int/lit8 v5, v5, -0x1

    .line 59
    .line 60
    if-ne v2, v5, :cond_0

    .line 61
    .line 62
    move v5, p1

    .line 63
    goto :goto_1

    .line 64
    :cond_0
    const/4 v5, 0x0

    .line 65
    :goto_1
    invoke-virtual {v4, p1, v5}, Lcom/auraudio/music/ui/widgets/MenuItemView;->b(II)V

    .line 66
    .line 67
    .line 68
    iget-object v5, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->b:Landroid/app/Activity;

    .line 69
    .line 70
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    invoke-virtual {v5, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v4, v3}, Lcom/auraudio/music/ui/widgets/MenuItemView;->setStringID(I)V

    .line 82
    .line 83
    .line 84
    const/high16 v5, 0x41a00000    # 20.0f

    .line 85
    .line 86
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setTextSize(F)V

    .line 87
    .line 88
    .line 89
    iget-object v5, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->e:Landroid/widget/LinearLayout;

    .line 90
    .line 91
    invoke-virtual {v5, v4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 92
    .line 93
    .line 94
    iget-object v5, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->i:Ljava/util/HashMap;

    .line 95
    .line 96
    iget-object v6, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->b:Landroid/app/Activity;

    .line 97
    .line 98
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 99
    .line 100
    .line 101
    move-result-object v6

    .line 102
    invoke-virtual {v6, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    invoke-virtual {v5, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    add-int/lit8 v2, v2, 0x1

    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->j:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 113
    .line 114
    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 115
    .line 116
    .line 117
    move-result p1

    .line 118
    iget-object v0, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->j:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 119
    .line 120
    invoke-virtual {v0}, Landroidx/viewpager/widget/ViewPager;->getAdapter()Lg1/a;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-virtual {v0}, Lg1/a;->getCount()I

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    if-gt p1, v0, :cond_2

    .line 129
    .line 130
    iget-object p1, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->j:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 131
    .line 132
    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 133
    .line 134
    .line 135
    move-result p1

    .line 136
    goto :goto_2

    .line 137
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->j:Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 138
    .line 139
    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->getAdapter()Lg1/a;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    invoke-virtual {p1}, Lg1/a;->getCount()I

    .line 144
    .line 145
    .line 146
    move-result p1

    .line 147
    add-int/lit8 p1, p1, -0x1

    .line 148
    .line 149
    :goto_2
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Cayin/ListCayinFragment;->updateSelectPosition(I)V

    .line 150
    .line 151
    .line 152
    iget-object p1, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->a:Lcom/auraudio/music/Presenter/ListFragmentPresenter;

    .line 153
    .line 154
    iget-object v0, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->i:Ljava/util/HashMap;

    .line 155
    .line 156
    invoke-virtual {p1, v0}, Lcom/auraudio/music/Presenter/ListFragmentPresenter;->initMenuListener(Ljava/util/HashMap;)V

    .line 157
    .line 158
    .line 159
    return-void
.end method

.method public updateSelectPosition(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->p:Lcom/auraudio/music/ui/widgets/MenuItemView;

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
    iget-object v0, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->g:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->i:Ljava/util/HashMap;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->b:Landroid/app/Activity;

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
    invoke-virtual {p1, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 46
    .line 47
    .line 48
    const/high16 v0, 0x41a00000    # 20.0f

    .line 49
    .line 50
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextSize(F)V

    .line 51
    .line 52
    .line 53
    iput-object p1, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->p:Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 54
    .line 55
    iget-object v0, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->f:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

    .line 56
    .line 57
    invoke-virtual {v0, p1}, Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;->setCenter(Landroid/view/View;)V

    .line 58
    .line 59
    .line 60
    :cond_1
    return-void
.end method

.method public final x1(Landroid/view/View;)V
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
    iput-object v0, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->d:Landroid/view/View;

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
    iput-object v0, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->c:Landroid/view/View;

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
    iput-object v0, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->e:Landroid/widget/LinearLayout;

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
    iput-object v0, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->f:Lcom/auraudio/music/horizontalscrollview/CenterLockHorizontalScrollview;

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
    iput-object v0, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->l:Landroid/widget/ImageView;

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
    iput-object p1, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->m:Landroid/widget/ImageView;

    .line 64
    .line 65
    iget-object p1, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->l:Landroid/widget/ImageView;

    .line 66
    .line 67
    new-instance v0, LC4/k;

    .line 68
    .line 69
    invoke-direct {v0, p0}, LC4/k;-><init>(Lcom/auraudio/music/Cayin/ListCayinFragment;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 73
    .line 74
    .line 75
    iget-object p1, p0, Lcom/auraudio/music/Cayin/ListCayinFragment;->m:Landroid/widget/ImageView;

    .line 76
    .line 77
    new-instance v0, LC4/l;

    .line 78
    .line 79
    invoke-direct {v0, p0}, LC4/l;-><init>(Lcom/auraudio/music/Cayin/ListCayinFragment;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 83
    .line 84
    .line 85
    return-void
.end method

.method public final synthetic z1(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Cayin/ListCayinFragment;->y1(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
