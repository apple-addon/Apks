.class public final Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;
.super Lcom/apple/android/music/common/BaseActivityFragment;
.source "MusicApp"

# interfaces
.implements LN8/r;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;",
        "Lcom/apple/android/music/common/BaseActivityFragment;",
        "LN8/r;",
        "<init>",
        "()V",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final l:Lcom/apple/android/music/search/d;


# instance fields
.field public a:Z

.field public final b:Landroidx/lifecycle/d0;

.field public c:Lcom/apple/android/music/metrics/d;

.field public d:Lq8/qc;

.field public e:Lq8/B4;

.field public final f:Lai/t;

.field public final g:Lai/t;

.field public final h:Landroidx/lifecycle/d0;

.field public final j:Lai/t;

.field public k:Ljava/lang/CharSequence;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/search/d;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;->hint:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->l:Lcom/apple/android/music/search/d;

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/BaseActivityFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LF5/j;

    .line 5
    .line 6
    const/4 v1, 0x5

    .line 7
    invoke-direct {v0, p0, v1}, LF5/j;-><init>(Ljava/lang/Object;I)V

    .line 8
    .line 9
    .line 10
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 11
    .line 12
    const-class v2, Lcom/apple/android/music/search/SearchViewModel;

    .line 13
    .line 14
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    new-instance v3, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment$c;

    .line 19
    .line 20
    invoke-direct {v3, p0}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment$c;-><init>(Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;)V

    .line 21
    .line 22
    .line 23
    new-instance v4, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment$d;

    .line 24
    .line 25
    invoke-direct {v4, p0}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment$d;-><init>(Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;)V

    .line 26
    .line 27
    .line 28
    invoke-static {p0, v2, v3, v4, v0}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->b:Landroidx/lifecycle/d0;

    .line 33
    .line 34
    new-instance v0, LSb/w1;

    .line 35
    .line 36
    const/4 v2, 0x5

    .line 37
    invoke-direct {v0, p0, v2}, LSb/w1;-><init>(Ljava/lang/Object;I)V

    .line 38
    .line 39
    .line 40
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->f:Lai/t;

    .line 45
    .line 46
    new-instance v0, LI/s0;

    .line 47
    .line 48
    invoke-direct {v0, p0, v2}, LI/s0;-><init>(Ljava/lang/Object;I)V

    .line 49
    .line 50
    .line 51
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->g:Lai/t;

    .line 56
    .line 57
    new-instance v0, LCk/h0;

    .line 58
    .line 59
    const/4 v2, 0x7

    .line 60
    invoke-direct {v0, p0, v2}, LCk/h0;-><init>(Ljava/lang/Object;I)V

    .line 61
    .line 62
    .line 63
    new-instance v2, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment$e;

    .line 64
    .line 65
    invoke-direct {v2, p0}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment$e;-><init>(Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;)V

    .line 66
    .line 67
    .line 68
    sget-object v3, Lai/m;->NONE:Lai/m;

    .line 69
    .line 70
    new-instance v4, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment$f;

    .line 71
    .line 72
    invoke-direct {v4, v2}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment$f;-><init>(Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment$e;)V

    .line 73
    .line 74
    .line 75
    invoke-static {v3, v4}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    const-class v3, Lcom/apple/android/music/search2/SearchLandingViewModel;

    .line 80
    .line 81
    invoke-virtual {v1, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    new-instance v3, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment$g;

    .line 86
    .line 87
    invoke-direct {v3, v2}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment$g;-><init>(Lai/k;)V

    .line 88
    .line 89
    .line 90
    new-instance v4, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment$h;

    .line 91
    .line 92
    invoke-direct {v4, v2}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment$h;-><init>(Lai/k;)V

    .line 93
    .line 94
    .line 95
    invoke-static {p0, v1, v3, v4, v0}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->h:Landroidx/lifecycle/d0;

    .line 100
    .line 101
    new-instance v0, LRb/h;

    .line 102
    .line 103
    const/4 v1, 0x2

    .line 104
    invoke-direct {v0, v1}, LRb/h;-><init>(I)V

    .line 105
    .line 106
    .line 107
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->j:Lai/t;

    .line 112
    .line 113
    return-void
.end method

.method public static r1(Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;)Lic/b;
    .locals 1

    .line 1
    new-instance v0, Lic/b;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Lic/b;-><init>(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method


# virtual methods
.method public final F0()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->t1()Lcom/apple/android/music/search2/SearchLandingViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/search2/SearchLandingViewModel;->getDataSetId()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final adapterAllowsExternalRefresh()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final dismissKeyboard()V
    .locals 0

    .line 1
    return-void
.end method

.method public final getCallback()Lcom/apple/android/music/common/I0$b;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final getMetricImpressionLogger()LN8/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->c:Lcom/apple/android/music/metrics/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPage()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Search_SearchLanding"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageContext()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Search"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "SearchLanding"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageType()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Search"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageUrl()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->t1()Lcom/apple/android/music/search2/SearchLandingViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/common/StoreResponseViewModel;->getMainDataMetricsPageUrl()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final getOptionsMenuLayout()I
    .locals 0

    .line 1
    const p0, 0x7f0f000b

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public final getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->e:Lq8/B4;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lq8/B4;->b0:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return-object p0
.end method

.method public final getTitleScrollListenerViewBundles()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lh8/a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->j:Lai/t;

    .line 2
    .line 3
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/util/List;

    .line 8
    .line 9
    return-object p0
.end method

.method public final isMetricImpressionEnabled()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final logPageEvent(Ljava/lang/String;)Z
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->setPageReadyForMetric(Z)V

    .line 3
    .line 4
    .line 5
    return p1
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    const-string v0, "orientation_change"

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 10
    .line 11
    .line 12
    const-string v0, "previous_search_query"

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    if-eqz p1, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isAddMusicMode()Z

    .line 25
    .line 26
    .line 27
    :cond_1
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 4

    .line 1
    const-string v0, "inflater"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 10
    .line 11
    const v0, 0x7f0d0243

    .line 12
    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-static {p1, v0, p2, v1, p3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lq8/B4;

    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {p1, p2}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMainViewModel()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    invoke-virtual {p2}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveStatusBarHeight()Landroidx/lifecycle/MutableLiveData;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    invoke-virtual {p1, p2}, Lq8/B4;->p0(Landroidx/lifecycle/H;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    if-eqz p2, :cond_1

    .line 44
    .line 45
    iget-object p2, p1, Lq8/B4;->f0:Lq8/S8;

    .line 46
    .line 47
    iget-object p2, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 48
    .line 49
    const-string p3, "getRoot(...)"

    .line 50
    .line 51
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 55
    .line 56
    .line 57
    move-result-object p3

    .line 58
    if-eqz p3, :cond_0

    .line 59
    .line 60
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-static {v0}, Lcom/apple/android/music/utils/f1;->d(Landroid/content/Context;)I

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    iput v0, p3, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 69
    .line 70
    invoke-virtual {p2, p3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 75
    .line 76
    const-string p1, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"

    .line 77
    .line 78
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    throw p0

    .line 82
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    invoke-virtual {p2}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->getFloatingElementColorScheme()Landroidx/lifecycle/H;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 91
    .line 92
    .line 93
    move-result-object p3

    .line 94
    new-instance v0, LK/P;

    .line 95
    .line 96
    iget-object v2, p1, Lq8/B4;->Z:Lq8/lc;

    .line 97
    .line 98
    const/4 v3, 0x7

    .line 99
    invoke-direct {v0, v2, v3}, LK/P;-><init>(Ljava/lang/Object;I)V

    .line 100
    .line 101
    .line 102
    new-instance v3, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment$sam$androidx_lifecycle_Observer$0;

    .line 103
    .line 104
    invoke-direct {v3, v0}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p2, p3, v3}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 108
    .line 109
    .line 110
    iget-object p2, v2, Lq8/lc;->c0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 111
    .line 112
    invoke-virtual {p2, v1}, Landroidx/appcompat/widget/SearchView;->setIconifiedByDefault(Z)V

    .line 113
    .line 114
    .line 115
    invoke-static {}, Lja/M0;->b()I

    .line 116
    .line 117
    .line 118
    move-result p2

    .line 119
    const/4 p3, 0x1

    .line 120
    if-nez p2, :cond_2

    .line 121
    .line 122
    move p2, p3

    .line 123
    goto :goto_1

    .line 124
    :cond_2
    move p2, v1

    .line 125
    :goto_1
    if-eqz p2, :cond_3

    .line 126
    .line 127
    const v0, 0x7f1408e0

    .line 128
    .line 129
    .line 130
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    goto :goto_2

    .line 135
    :cond_3
    const v0, 0x7f1408f8

    .line 136
    .line 137
    .line 138
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    :goto_2
    iget-object v3, v2, Lq8/lc;->c0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 143
    .line 144
    invoke-virtual {v3, v0}, Landroidx/appcompat/widget/SearchView;->setQueryHint(Ljava/lang/CharSequence;)V

    .line 145
    .line 146
    .line 147
    if-eqz p2, :cond_4

    .line 148
    .line 149
    const p2, 0x7f14024a

    .line 150
    .line 151
    .line 152
    invoke-virtual {p0, p2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object p2

    .line 156
    goto :goto_3

    .line 157
    :cond_4
    const p2, 0x7f14024b

    .line 158
    .line 159
    .line 160
    invoke-virtual {p0, p2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object p2

    .line 164
    :goto_3
    iget-object v0, v2, Lq8/lc;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 165
    .line 166
    invoke-virtual {v0, p2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 170
    .line 171
    .line 172
    sget-object p2, Lp1/i1$c;->a:Lp1/i1$c;

    .line 173
    .line 174
    iget-object v0, p1, Lq8/B4;->Y:Landroidx/compose/ui/platform/ComposeView;

    .line 175
    .line 176
    invoke-virtual {v0, p2}, Lp1/a;->setViewCompositionStrategy(Lp1/i1;)V

    .line 177
    .line 178
    .line 179
    new-instance p2, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment$b;

    .line 180
    .line 181
    invoke-direct {p2, p1}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment$b;-><init>(Lq8/B4;)V

    .line 182
    .line 183
    .line 184
    new-instance v2, LH0/h;

    .line 185
    .line 186
    const v3, 0x1e1c30a7

    .line 187
    .line 188
    .line 189
    invoke-direct {v2, v3, p2, p3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v0, v2}, Landroidx/compose/ui/platform/ComposeView;->setContent(Loi/p;)V

    .line 193
    .line 194
    .line 195
    iget-object p2, p1, Lq8/B4;->b0:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 196
    .line 197
    const-string p3, "landingSearchRecycler"

    .line 198
    .line 199
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 203
    .line 204
    .line 205
    move-result-object p3

    .line 206
    const-string v0, "getViewLifecycleOwner(...)"

    .line 207
    .line 208
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    invoke-virtual {v0}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->getContainerBottomGradientOverlayColor()Landroidx/lifecycle/H;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    invoke-static {p2, p3, v0, v1}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a;->d(Landroidx/recyclerview/widget/RecyclerView;Landroidx/lifecycle/C;Landroidx/lifecycle/H;Z)V

    .line 220
    .line 221
    .line 222
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->e:Lq8/B4;

    .line 223
    .line 224
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 225
    .line 226
    .line 227
    move-result-object p2

    .line 228
    if-eqz p2, :cond_5

    .line 229
    .line 230
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isAddMusicMode()Z

    .line 231
    .line 232
    .line 233
    :cond_5
    const-string p2, "search"

    .line 234
    .line 235
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->setPlayActivityFeatureName(Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    iget-object p2, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->e:Lq8/B4;

    .line 239
    .line 240
    if-eqz p2, :cond_6

    .line 241
    .line 242
    iget-object p2, p2, Lq8/B4;->b0:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 243
    .line 244
    if-eqz p2, :cond_6

    .line 245
    .line 246
    const/4 p3, 0x2

    .line 247
    invoke-virtual {p2, p3}, Landroid/view/View;->setOverScrollMode(I)V

    .line 248
    .line 249
    .line 250
    :cond_6
    iget-object p2, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->e:Lq8/B4;

    .line 251
    .line 252
    if-eqz p2, :cond_7

    .line 253
    .line 254
    iget-object p2, p2, Lq8/B4;->Z:Lq8/lc;

    .line 255
    .line 256
    if-eqz p2, :cond_7

    .line 257
    .line 258
    new-instance p3, Lcom/apple/android/music/collection/mediaapi/viewmodel/k;

    .line 259
    .line 260
    const/4 v0, 0x1

    .line 261
    invoke-direct {p3, p0, v0, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/k;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 262
    .line 263
    .line 264
    iget-object p2, p2, Lq8/lc;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 265
    .line 266
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 267
    .line 268
    .line 269
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 270
    .line 271
    .line 272
    move-result p2

    .line 273
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 274
    .line 275
    if-nez p2, :cond_8

    .line 276
    .line 277
    iget-object p2, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->e:Lq8/B4;

    .line 278
    .line 279
    if-eqz p2, :cond_8

    .line 280
    .line 281
    iget-object p3, p2, Lq8/B4;->Z:Lq8/lc;

    .line 282
    .line 283
    if-eqz p3, :cond_8

    .line 284
    .line 285
    iget-object p3, p3, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 286
    .line 287
    if-eqz p3, :cond_8

    .line 288
    .line 289
    iget-object p2, p2, Lq8/B4;->b0:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 290
    .line 291
    if-eqz p2, :cond_8

    .line 292
    .line 293
    new-instance v0, Lcom/apple/android/music/search/fragments/activityfragment/e;

    .line 294
    .line 295
    invoke-direct {v0, p3, p0}, Lcom/apple/android/music/search/fragments/activityfragment/e;-><init>(Landroid/view/View;Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;)V

    .line 296
    .line 297
    .line 298
    invoke-virtual {p2, v0}, Landroidx/recyclerview/widget/RecyclerView;->j(Landroidx/recyclerview/widget/RecyclerView$s;)V

    .line 299
    .line 300
    .line 301
    :cond_8
    return-object p1
.end method

.method public final onDestroyView()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->d:Lq8/qc;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    iget-object v0, v0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v2, 0x1

    .line 15
    if-ne v0, v2, :cond_1

    .line 16
    .line 17
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->d:Lq8/qc;

    .line 20
    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    iget-object v2, v2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move-object v2, v1

    .line 27
    :goto_0
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    iput-object v1, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->k:Ljava/lang/CharSequence;

    .line 31
    .line 32
    iput-object v1, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->d:Lq8/qc;

    .line 33
    .line 34
    iput-object v1, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->e:Lq8/B4;

    .line 35
    .line 36
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onDestroyView()V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final onFragmentChange(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onFragmentChange(Z)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->w1()V

    .line 7
    .line 8
    .line 9
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->x1()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final onPause()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/o;->onPause()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->v1()Lcom/apple/android/music/search2/SearchLandingEpoxyController;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->logDisplayDurationTimes()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onSVPlaylistSessionEvent(Lcom/apple/android/medialibrary/playlist/events/f;)V
    .locals 2

    .line 1
    const-string v0, "svPlaylistSessionEvent"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    sget-object v0, Lcom/apple/android/medialibrary/playlist/events/f$a;->DUPLICATES_DIALOG:Lcom/apple/android/medialibrary/playlist/events/f$a;

    .line 13
    .line 14
    iget-object v1, p1, Lcom/apple/android/medialibrary/playlist/events/f;->a:Lcom/apple/android/medialibrary/playlist/events/f$a;

    .line 15
    .line 16
    if-ne v1, v0, :cond_0

    .line 17
    .line 18
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onSVPlaylistSessionEvent(Lcom/apple/android/medialibrary/playlist/events/f;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    const-string v0, "outState"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/4 v1, 0x0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/app/Activity;->isChangingConfigurations()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move-object v0, v1

    .line 26
    :goto_0
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    const-string v2, "orientation_change"

    .line 34
    .line 35
    invoke-virtual {p1, v2, v0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->k:Ljava/lang/CharSequence;

    .line 39
    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    const-string v2, "previous_search_query"

    .line 43
    .line 44
    invoke-virtual {p1, v2, v0}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 45
    .line 46
    .line 47
    :cond_1
    iput-object v1, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->k:Ljava/lang/CharSequence;

    .line 48
    .line 49
    return-void
.end method

.method public final onSignInSuccessful()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->s1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final onStart()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/a;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->c:Lcom/apple/android/music/metrics/d;

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    new-instance v0, Lcom/apple/android/music/metrics/d;

    .line 9
    .line 10
    invoke-direct {v0}, LN8/d;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->c:Lcom/apple/android/music/metrics/d;

    .line 14
    .line 15
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->v1()Lcom/apple/android/music/search2/SearchLandingEpoxyController;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->c:Lcom/apple/android/music/metrics/d;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->setImpressionLogger(LN8/d;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->x1()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->s1()V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final onSubscriptionStatusUpdateEvent(LI7/b;)V
    .locals 1

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onSubscriptionStatusUpdateEvent(LI7/b;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->s1()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 5

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->e:Lq8/B4;

    .line 10
    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    iget-object p1, p1, Lq8/B4;->b0:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 14
    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    if-eqz p2, :cond_0

    .line 22
    .line 23
    new-instance v0, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;

    .line 24
    .line 25
    invoke-direct {v0, p2}, Lcom/airbnb/epoxy/stickyheader/StickyHeaderLinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMainViewModel()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v1}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveStatusBarHeight()Landroidx/lifecycle/MutableLiveData;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    new-instance v3, Lb0/g1;

    .line 41
    .line 42
    const/4 v4, 0x1

    .line 43
    invoke-direct {v3, p0, p2, v0, v4}, Lb0/g1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 44
    .line 45
    .line 46
    new-instance p2, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment$sam$androidx_lifecycle_Observer$0;

    .line 47
    .line 48
    invoke-direct {p2, v3}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1, v2, p2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    const/4 v0, 0x0

    .line 56
    :goto_0
    invoke-virtual {p1, v0}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 57
    .line 58
    .line 59
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->e:Lq8/B4;

    .line 60
    .line 61
    if-eqz p1, :cond_2

    .line 62
    .line 63
    iget-object p1, p1, Lq8/B4;->b0:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 64
    .line 65
    if-eqz p1, :cond_2

    .line 66
    .line 67
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->v1()Lcom/apple/android/music/search2/SearchLandingEpoxyController;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    invoke-virtual {p1, p2}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setController(Lcom/airbnb/epoxy/r;)V

    .line 72
    .line 73
    .line 74
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->t1()Lcom/apple/android/music/search2/SearchLandingViewModel;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-virtual {p1}, Lcom/apple/android/music/common/StoreResponseViewModel;->getPageResponse()Landroidx/lifecycle/MutableLiveData;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    if-eqz p1, :cond_3

    .line 83
    .line 84
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/d;

    .line 89
    .line 90
    const/4 v1, 0x3

    .line 91
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/d;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p1, p2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 95
    .line 96
    .line 97
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->w1()V

    .line 98
    .line 99
    .line 100
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->e:Lq8/B4;

    .line 101
    .line 102
    if-eqz p1, :cond_6

    .line 103
    .line 104
    iget-object p2, p1, Lq8/B4;->Z:Lq8/lc;

    .line 105
    .line 106
    iget-object p2, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 107
    .line 108
    const-string v0, "getRoot(...)"

    .line 109
    .line 110
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p2}, Landroid/view/View;->isLaidOut()Z

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    iget-object v1, p1, Lq8/B4;->a0:Leightbitlab/com/blurview/BlurView;

    .line 118
    .line 119
    if-eqz v0, :cond_5

    .line 120
    .line 121
    invoke-virtual {p2}, Landroid/view/View;->isLayoutRequested()Z

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    if-nez v0, :cond_5

    .line 126
    .line 127
    const-string v0, "floatingSearchBarBlur"

    .line 128
    .line 129
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    if-eqz v0, :cond_4

    .line 137
    .line 138
    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 139
    .line 140
    invoke-virtual {p2}, Landroid/view/View;->getPaddingStart()I

    .line 141
    .line 142
    .line 143
    move-result v2

    .line 144
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginStart(I)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {p2}, Landroid/view/View;->getPaddingEnd()I

    .line 148
    .line 149
    .line 150
    move-result p2

    .line 151
    invoke-virtual {v0, p2}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginEnd(I)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 155
    .line 156
    .line 157
    goto :goto_1

    .line 158
    :cond_4
    new-instance p0, Ljava/lang/NullPointerException;

    .line 159
    .line 160
    const-string p1, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"

    .line 161
    .line 162
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    throw p0

    .line 166
    :cond_5
    new-instance v0, Lcom/apple/android/music/search/fragments/activityfragment/c;

    .line 167
    .line 168
    invoke-direct {v0, p1}, Lcom/apple/android/music/search/fragments/activityfragment/c;-><init>(Lq8/B4;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {p2, v0}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 172
    .line 173
    .line 174
    :goto_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 175
    .line 176
    .line 177
    move-result-object p0

    .line 178
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 179
    .line 180
    .line 181
    move-result-object p0

    .line 182
    invoke-virtual {p0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 183
    .line 184
    .line 185
    move-result-object p0

    .line 186
    const-string p2, "getDecorView(...)"

    .line 187
    .line 188
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    iget-object p1, p1, Lq8/B4;->X:Leightbitlab/com/blurview/BlurTarget;

    .line 192
    .line 193
    invoke-virtual {v1, p1}, Leightbitlab/com/blurview/BlurView;->b(Leightbitlab/com/blurview/BlurTarget;)Lnh/a;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    invoke-interface {p1}, Lnh/a;->c()Lnh/a;

    .line 198
    .line 199
    .line 200
    move-result-object p1

    .line 201
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 202
    .line 203
    .line 204
    move-result-object p0

    .line 205
    invoke-interface {p1, p0}, Lnh/a;->d(Landroid/graphics/drawable/Drawable;)Lnh/a;

    .line 206
    .line 207
    .line 208
    :cond_6
    return-void
.end method

.method public final refreshAdapter(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final reload()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->showLoader(Z)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->removeErrorPage()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->w1()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final removeErrorPage()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/a;->removeErrorPage()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 5
    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->d:Lq8/qc;

    .line 9
    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget-object v1, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move-object v1, v2

    .line 19
    :goto_0
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->e:Lq8/B4;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-virtual {v0, v1}, Lq8/B4;->o0(Z)V

    .line 28
    .line 29
    .line 30
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 31
    .line 32
    invoke-virtual {v0}, Landroid/view/View;->requestLayout()V

    .line 33
    .line 34
    .line 35
    iput-object v2, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->d:Lq8/qc;

    .line 36
    .line 37
    :cond_2
    return-void
.end method

.method public final s1()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->v1()Lcom/apple/android/music/search2/SearchLandingEpoxyController;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->getMSearchUpsell()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, LA/b;->g()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->v1()Lcom/apple/android/music/search2/SearchLandingEpoxyController;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-virtual {v0, v1}, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->setMSearchUpsell(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 23
    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/common/fragment/a;->showLoader(ZZ)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->w1()V

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void
.end method

.method public final scrollToTop()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->e:Lq8/B4;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lq8/B4;->b0:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->u0(I)V

    .line 11
    .line 12
    .line 13
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    new-instance v1, Landroidx/room/C;

    .line 20
    .line 21
    const/4 v2, 0x2

    .line 22
    invoke-direct {v1, p0, v2}, Landroidx/room/C;-><init>(Ljava/lang/Object;I)V

    .line 23
    .line 24
    .line 25
    const-wide/16 v2, 0x32

    .line 26
    .line 27
    invoke-virtual {v0, v1, v2, v3}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 28
    .line 29
    .line 30
    :cond_1
    return-void
.end method

.method public final showLoader(Z)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->v1()Lcom/apple/android/music/search2/SearchLandingEpoxyController;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->getItemCount()I

    .line 6
    .line 7
    .line 8
    iget-boolean v0, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->a:Z

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->v1()Lcom/apple/android/music/search2/SearchLandingEpoxyController;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->getItemCount()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-lez v0, :cond_0

    .line 23
    .line 24
    goto/16 :goto_4

    .line 25
    .line 26
    :cond_0
    const/4 v0, 0x0

    .line 27
    iput-boolean v0, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->a:Z

    .line 28
    .line 29
    invoke-super {p0, p1}, Lcom/apple/android/music/common/fragment/a;->showLoader(Z)V

    .line 30
    .line 31
    .line 32
    if-eqz p1, :cond_5

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->v1()Lcom/apple/android/music/search2/SearchLandingEpoxyController;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->getItemCount()I

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-nez p1, :cond_5

    .line 43
    .line 44
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->e:Lq8/B4;

    .line 45
    .line 46
    if-nez p1, :cond_1

    .line 47
    .line 48
    goto/16 :goto_4

    .line 49
    .line 50
    :cond_1
    iget-object p1, p1, Lq8/B4;->d0:Lq8/qc;

    .line 51
    .line 52
    iget-object v1, p1, Lq8/qc;->Y:Lq8/lc;

    .line 53
    .line 54
    iget-object v1, v1, Lq8/lc;->c0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 55
    .line 56
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 57
    .line 58
    .line 59
    iget-object p1, p1, Lq8/qc;->Y:Lq8/lc;

    .line 60
    .line 61
    iget-object v1, p1, Lq8/lc;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 62
    .line 63
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 64
    .line 65
    .line 66
    invoke-static {}, Lja/M0;->b()I

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-nez v1, :cond_2

    .line 71
    .line 72
    const/4 v1, 0x1

    .line 73
    goto :goto_0

    .line 74
    :cond_2
    move v1, v0

    .line 75
    :goto_0
    if-eqz v1, :cond_3

    .line 76
    .line 77
    const v2, 0x7f1408e0

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0, v2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    goto :goto_1

    .line 85
    :cond_3
    const v2, 0x7f1408f8

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0, v2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    :goto_1
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    if-eqz v1, :cond_4

    .line 96
    .line 97
    const v1, 0x7f14024a

    .line 98
    .line 99
    .line 100
    invoke-virtual {p0, v1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    goto :goto_2

    .line 105
    :cond_4
    const v1, 0x7f14024b

    .line 106
    .line 107
    .line 108
    invoke-virtual {p0, v1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    :goto_2
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    iget-object v3, p1, Lq8/lc;->c0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 116
    .line 117
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    iget-object v3, p1, Lq8/lc;->c0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 121
    .line 122
    invoke-virtual {v3, v2}, Landroidx/appcompat/widget/SearchView;->setQueryHint(Ljava/lang/CharSequence;)V

    .line 123
    .line 124
    .line 125
    iget-object v2, p1, Lq8/lc;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 126
    .line 127
    invoke-virtual {v2, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 128
    .line 129
    .line 130
    iget-object v1, p1, Lq8/lc;->c0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 131
    .line 132
    invoke-virtual {v1, v0}, Landroidx/appcompat/widget/SearchView;->setIconifiedByDefault(Z)V

    .line 133
    .line 134
    .line 135
    iget-object p1, p1, Lq8/lc;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 136
    .line 137
    new-instance v0, Lcom/apple/android/music/search/fragments/activityfragment/b;

    .line 138
    .line 139
    invoke-direct {v0, p0}, Lcom/apple/android/music/search/fragments/activityfragment/b;-><init>(Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 143
    .line 144
    .line 145
    return-void

    .line 146
    :cond_5
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->e:Lq8/B4;

    .line 147
    .line 148
    if-eqz p1, :cond_6

    .line 149
    .line 150
    iget-object p1, p1, Lq8/B4;->d0:Lq8/qc;

    .line 151
    .line 152
    if-eqz p1, :cond_6

    .line 153
    .line 154
    iget-object p1, p1, Lq8/qc;->Y:Lq8/lc;

    .line 155
    .line 156
    if-eqz p1, :cond_6

    .line 157
    .line 158
    iget-object p1, p1, Lq8/lc;->c0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 159
    .line 160
    goto :goto_3

    .line 161
    :cond_6
    const/4 p1, 0x0

    .line 162
    :goto_3
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->e:Lq8/B4;

    .line 166
    .line 167
    const/16 v0, 0x8

    .line 168
    .line 169
    if-eqz p1, :cond_7

    .line 170
    .line 171
    iget-object p1, p1, Lq8/B4;->d0:Lq8/qc;

    .line 172
    .line 173
    if-eqz p1, :cond_7

    .line 174
    .line 175
    iget-object p1, p1, Lq8/qc;->Y:Lq8/lc;

    .line 176
    .line 177
    if-eqz p1, :cond_7

    .line 178
    .line 179
    iget-object p1, p1, Lq8/lc;->c0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 180
    .line 181
    if-eqz p1, :cond_7

    .line 182
    .line 183
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 184
    .line 185
    .line 186
    :cond_7
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->e:Lq8/B4;

    .line 187
    .line 188
    if-eqz p1, :cond_8

    .line 189
    .line 190
    iget-object p1, p1, Lq8/B4;->d0:Lq8/qc;

    .line 191
    .line 192
    if-eqz p1, :cond_8

    .line 193
    .line 194
    iget-object p1, p1, Lq8/qc;->Y:Lq8/lc;

    .line 195
    .line 196
    if-eqz p1, :cond_8

    .line 197
    .line 198
    iget-object p1, p1, Lq8/lc;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 199
    .line 200
    if-eqz p1, :cond_8

    .line 201
    .line 202
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 203
    .line 204
    .line 205
    :cond_8
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->e:Lq8/B4;

    .line 206
    .line 207
    if-eqz p0, :cond_9

    .line 208
    .line 209
    iget-object p0, p0, Lq8/B4;->d0:Lq8/qc;

    .line 210
    .line 211
    if-eqz p0, :cond_9

    .line 212
    .line 213
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 214
    .line 215
    if-eqz p0, :cond_9

    .line 216
    .line 217
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    .line 218
    .line 219
    .line 220
    :cond_9
    :goto_4
    return-void
.end method

.method public final showNetworkErrorPage()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/a;->showNetworkErrorPage()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->u1()Lq8/qc;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->d:Lq8/qc;

    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final showResponseErrorPage()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/a;->showResponseErrorPage()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->u1()Lq8/qc;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->d:Lq8/qc;

    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final t1()Lcom/apple/android/music/search2/SearchLandingViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->h:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/search2/SearchLandingViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final u1()Lq8/qc;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->e:Lq8/B4;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0, v1}, Lq8/B4;->o0(Z)V

    .line 7
    .line 8
    .line 9
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v2, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 18
    .line 19
    sget-object v3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 20
    .line 21
    const v4, 0x7f0d071b

    .line 22
    .line 23
    .line 24
    invoke-static {v0, v4, v2, v1, v3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    move-object v1, v0

    .line 29
    check-cast v1, Lq8/qc;

    .line 30
    .line 31
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v1, v2}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMainViewModel()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v2}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveStatusBarHeight()Landroidx/lifecycle/MutableLiveData;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-virtual {v1, v2}, Lq8/qc;->q0(Landroidx/lifecycle/H;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    invoke-virtual {v1, v2}, Lq8/qc;->p0(Z)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    if-eqz v2, :cond_1

    .line 61
    .line 62
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-static {v2}, Lcom/apple/android/music/utils/f1;->d(Landroid/content/Context;)I

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    int-to-float v2, v2

    .line 71
    goto :goto_0

    .line 72
    :cond_1
    const/4 v2, 0x0

    .line 73
    :goto_0
    invoke-virtual {v1, v2}, Lq8/qc;->o0(F)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    if-eqz v2, :cond_2

    .line 81
    .line 82
    const v3, 0x7f1408f8

    .line 83
    .line 84
    .line 85
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    goto :goto_1

    .line 90
    :cond_2
    const/4 v2, 0x0

    .line 91
    :goto_1
    iget-object v1, v1, Lq8/qc;->Y:Lq8/lc;

    .line 92
    .line 93
    iget-object v3, v1, Lq8/lc;->c0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 94
    .line 95
    invoke-virtual {v3, v2}, Landroidx/appcompat/widget/SearchView;->setQueryHint(Ljava/lang/CharSequence;)V

    .line 96
    .line 97
    .line 98
    iget-object v2, v1, Lq8/lc;->c0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 99
    .line 100
    const/4 v3, 0x0

    .line 101
    invoke-virtual {v2, v3}, Landroidx/appcompat/widget/SearchView;->setIconifiedByDefault(Z)V

    .line 102
    .line 103
    .line 104
    iget-object v1, v1, Lq8/lc;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 105
    .line 106
    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 107
    .line 108
    .line 109
    const v2, 0x7f14024b

    .line 110
    .line 111
    .line 112
    invoke-virtual {p0, v2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    invoke-virtual {v1, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 117
    .line 118
    .line 119
    new-instance v2, La7/f;

    .line 120
    .line 121
    const/4 v3, 0x2

    .line 122
    invoke-direct {v2, p0, v3}, La7/f;-><init>(Landroidx/fragment/app/o;I)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 126
    .line 127
    .line 128
    const-string p0, "apply(...)"

    .line 129
    .line 130
    invoke-static {v0, p0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    check-cast v0, Lq8/qc;

    .line 134
    .line 135
    return-object v0
.end method

.method public final useWidescreenLayout()Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/utils/f1;->g()Landroid/util/DisplayMetrics;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget p0, p0, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 6
    .line 7
    int-to-float p0, p0

    .line 8
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 9
    .line 10
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {p0, v0}, Lcom/apple/android/music/utils/f1;->c(FLandroid/content/Context;)F

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    const/high16 v0, 0x442f0000    # 700.0f

    .line 19
    .line 20
    cmpl-float p0, p0, v0

    .line 21
    .line 22
    if-lez p0, :cond_0

    .line 23
    .line 24
    const/4 p0, 0x1

    .line 25
    return p0

    .line 26
    :cond_0
    const/4 p0, 0x0

    .line 27
    return p0
.end method

.method public final v1()Lcom/apple/android/music/search2/SearchLandingEpoxyController;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->g:Lai/t;

    .line 2
    .line 3
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/search2/SearchLandingEpoxyController;

    .line 8
    .line 9
    return-object p0
.end method

.method public final w1()V
    .locals 9

    .line 1
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->canLoadContent()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-virtual {p0, v0}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->showLoader(Z)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->showNetworkErrorPage()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    const/4 v1, 0x1

    .line 22
    invoke-virtual {p0, v1}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->showLoader(Z)V

    .line 23
    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->t1()Lcom/apple/android/music/search2/SearchLandingViewModel;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/search2/SearchLandingViewModel;->getLandingSearchItems()V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const-string v2, "getViewLifecycleOwner(...)"

    .line 48
    .line 49
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    new-instance v3, LU5/e;

    .line 57
    .line 58
    const/4 v0, 0x6

    .line 59
    invoke-direct {v3, p0, v0}, LU5/e;-><init>(Ljava/lang/Object;I)V

    .line 60
    .line 61
    .line 62
    new-instance v4, LQ9/p;

    .line 63
    .line 64
    const/4 v0, 0x2

    .line 65
    invoke-direct {v4, p0, v0}, LQ9/p;-><init>(Ljava/lang/Object;I)V

    .line 66
    .line 67
    .line 68
    const/4 v8, 0x0

    .line 69
    const-wide/16 v5, 0x0

    .line 70
    .line 71
    const/16 v7, 0x8

    .line 72
    .line 73
    invoke-static/range {v1 .. v8}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->awaitBagConfigWithTimeout$default(Lcom/apple/android/music/storeapi/stores/ConfigurationStore;LNj/G;Loi/l;Loi/p;JILjava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public final x1()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->v1()Lcom/apple/android/music/search2/SearchLandingEpoxyController;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->getMSearchUpsell()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v0, 0x0

    .line 29
    :goto_0
    const-string v1, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager"

    .line 30
    .line 31
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    check-cast v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 35
    .line 36
    invoke-virtual {v0}, Landroidx/recyclerview/widget/LinearLayoutManager;->e1()I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    const/4 v1, 0x2

    .line 41
    if-gt v0, v1, :cond_1

    .line 42
    .line 43
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->v1()Lcom/apple/android/music/search2/SearchLandingEpoxyController;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->v1()Lcom/apple/android/music/search2/SearchLandingEpoxyController;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-virtual {p0}, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->getMSearchUpsell()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-virtual {v0, p0}, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->logSearchUpsellImpressions(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 56
    .line 57
    .line 58
    :cond_1
    return-void
.end method
