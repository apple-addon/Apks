.class public final Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;
.super Lcom/apple/android/music/common/BaseActivityFragment;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/groupings/EditorialGroupingViewFragment$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;",
        "Lcom/apple/android/music/common/BaseActivityFragment;",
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
.field public static final synthetic j:I


# instance fields
.field public final a:Lai/t;

.field public b:Lq8/z4;

.field public c:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

.field public final d:Landroidx/lifecycle/d0;

.field public final e:Landroidx/lifecycle/d0;

.field public f:LX8/u;

.field public g:LX8/v;

.field public h:LNj/J0;


# direct methods
.method public constructor <init>()V
    .locals 7

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/BaseActivityFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LRb/l;

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    invoke-direct {v0, v1}, LRb/l;-><init>(I)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->a:Lai/t;

    .line 15
    .line 16
    new-instance v0, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment$c;

    .line 17
    .line 18
    invoke-direct {v0, p0}, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment$c;-><init>(Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;)V

    .line 19
    .line 20
    .line 21
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 22
    .line 23
    new-instance v2, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment$d;

    .line 24
    .line 25
    invoke-direct {v2, v0}, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment$d;-><init>(Lcom/apple/android/music/groupings/EditorialGroupingViewFragment$c;)V

    .line 26
    .line 27
    .line 28
    invoke-static {v1, v2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 33
    .line 34
    const-class v3, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;

    .line 35
    .line 36
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    new-instance v4, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment$e;

    .line 41
    .line 42
    invoke-direct {v4, v0}, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment$e;-><init>(Lai/k;)V

    .line 43
    .line 44
    .line 45
    new-instance v5, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment$f;

    .line 46
    .line 47
    invoke-direct {v5, v0}, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment$f;-><init>(Lai/k;)V

    .line 48
    .line 49
    .line 50
    new-instance v6, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment$g;

    .line 51
    .line 52
    invoke-direct {v6, p0, v0}, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment$g;-><init>(Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;Lai/k;)V

    .line 53
    .line 54
    .line 55
    invoke-static {p0, v3, v4, v5, v6}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iput-object v0, p0, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->d:Landroidx/lifecycle/d0;

    .line 60
    .line 61
    new-instance v0, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment$h;

    .line 62
    .line 63
    invoke-direct {v0, p0}, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment$h;-><init>(Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;)V

    .line 64
    .line 65
    .line 66
    new-instance v3, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment$i;

    .line 67
    .line 68
    invoke-direct {v3, v0}, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment$i;-><init>(Lcom/apple/android/music/groupings/EditorialGroupingViewFragment$h;)V

    .line 69
    .line 70
    .line 71
    invoke-static {v1, v3}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    const-class v1, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;

    .line 76
    .line 77
    invoke-virtual {v2, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    new-instance v2, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment$j;

    .line 82
    .line 83
    invoke-direct {v2, v0}, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment$j;-><init>(Lai/k;)V

    .line 84
    .line 85
    .line 86
    new-instance v3, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment$k;

    .line 87
    .line 88
    invoke-direct {v3, v0}, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment$k;-><init>(Lai/k;)V

    .line 89
    .line 90
    .line 91
    new-instance v4, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment$b;

    .line 92
    .line 93
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment$b;-><init>(Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;Lai/k;)V

    .line 94
    .line 95
    .line 96
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    iput-object v0, p0, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->e:Landroidx/lifecycle/d0;

    .line 101
    .line 102
    return-void
.end method


# virtual methods
.method public final adapterAllowsExternalRefresh()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final getCallback()Lcom/apple/android/music/common/I0$b;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->b:Lq8/z4;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lq8/z4;->a0:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    const-string p0, "binding"

    .line 9
    .line 10
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const/4 p0, 0x0

    .line 14
    throw p0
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
    iget-object p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->a:Lai/t;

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

.method public final onActivityCreated(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onActivityCreated(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_1

    .line 5
    .line 6
    const-string v0, "saved_state_view_holders"

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->c:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

    .line 15
    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/r;->onRestoreInstanceState(Landroid/os/Bundle;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void

    .line 22
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->r1()Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iget-object p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->c:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

    .line 27
    .line 28
    invoke-virtual {p1, p0}, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->onRestoreInstanceState(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, LX8/u;

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-direct {p1, p0, v0}, LX8/u;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->f:LX8/u;

    .line 11
    .line 12
    new-instance p1, LX8/v;

    .line 13
    .line 14
    invoke-direct {p1, p0, v0}, LX8/v;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->g:LX8/v;

    .line 18
    .line 19
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 3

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
    const-string p3, "new"

    .line 10
    .line 11
    invoke-virtual {p0, p3}, Lcom/apple/android/music/common/BaseActivityFragment;->setPlayActivityFeatureName(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 15
    .line 16
    const v0, 0x7f0d0242

    .line 17
    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-static {p1, v0, p2, v1, p3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Lq8/z4;

    .line 25
    .line 26
    iput-object p1, p0, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->b:Lq8/z4;

    .line 27
    .line 28
    new-instance p1, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

    .line 29
    .line 30
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    const-string p3, "requireActivity(...)"

    .line 35
    .line 36
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    new-instance p3, LXa/b;

    .line 40
    .line 41
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const-string v1, "getViewLifecycleOwner(...)"

    .line 46
    .line 47
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    iget-object v2, p0, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->e:Landroidx/lifecycle/d0;

    .line 51
    .line 52
    invoke-virtual {v2}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    check-cast v2, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;

    .line 57
    .line 58
    invoke-direct {p3, v0, v2}, LXa/b;-><init>(Landroidx/lifecycle/C;Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-direct {p1, p2, p3, v0}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;-><init>(Landroid/content/Context;LXa/b;Landroidx/lifecycle/C;)V

    .line 69
    .line 70
    .line 71
    iget-object p2, p0, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->b:Lq8/z4;

    .line 72
    .line 73
    const/4 p3, 0x0

    .line 74
    const-string v0, "binding"

    .line 75
    .line 76
    if-eqz p2, :cond_1

    .line 77
    .line 78
    iget-object p2, p2, Lq8/z4;->a0:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 79
    .line 80
    invoke-virtual {p2, p1}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setController(Lcom/airbnb/epoxy/r;)V

    .line 81
    .line 82
    .line 83
    iput-object p1, p0, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->c:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

    .line 84
    .line 85
    iget-object p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->b:Lq8/z4;

    .line 86
    .line 87
    if-eqz p0, :cond_0

    .line 88
    .line 89
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 90
    .line 91
    return-object p0

    .line 92
    :cond_0
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    throw p3

    .line 96
    :cond_1
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    throw p3
.end method

.method public final onDestroyView()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->b:Lq8/z4;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, v0, Lq8/z4;->a0:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->z0()V

    .line 12
    .line 13
    .line 14
    iput-object v1, p0, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->c:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    const-string p0, "binding"

    .line 18
    .line 19
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw v1
.end method

.method public final onPause()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/o;->onPause()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->r1()Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->c:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

    .line 9
    .line 10
    invoke-virtual {v0, p0}, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->onSaveInstanceState(Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 1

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
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isCurrentNavigationDestination()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->c:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

    .line 16
    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/r;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public final onStart()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/a;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->c:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMetricImpressionLogger()LN8/d;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;->setImpressionLogger(LN8/d;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->reload()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 3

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
    iget-object p1, p0, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->b:Lq8/z4;

    .line 10
    .line 11
    const/4 p2, 0x0

    .line 12
    if-eqz p1, :cond_2

    .line 13
    .line 14
    iget-object p1, p1, Lq8/z4;->a0:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 15
    .line 16
    const-string v0, "groupingRecycler"

    .line 17
    .line 18
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-string v1, "getViewLifecycleOwner(...)"

    .line 26
    .line 27
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v1}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->getContainerBottomGradientOverlayColor()Landroidx/lifecycle/H;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    const/4 v2, 0x1

    .line 39
    invoke-static {p1, v0, v1, v2}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a;->d(Landroidx/recyclerview/widget/RecyclerView;Landroidx/lifecycle/C;Landroidx/lifecycle/H;Z)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    if-eqz p1, :cond_0

    .line 47
    .line 48
    const p2, 0x7f0a0156

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    move-object p2, p1

    .line 56
    check-cast p2, Leightbitlab/com/blurview/BlurTarget;

    .line 57
    .line 58
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    if-eqz p1, :cond_1

    .line 63
    .line 64
    const v0, 0x7f0a03f4

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    check-cast p1, Landroidx/compose/ui/platform/ComposeView;

    .line 72
    .line 73
    if-eqz p1, :cond_1

    .line 74
    .line 75
    sget-object v0, Lp1/i1$c;->a:Lp1/i1$c;

    .line 76
    .line 77
    invoke-virtual {p1, v0}, Lp1/a;->setViewCompositionStrategy(Lp1/i1;)V

    .line 78
    .line 79
    .line 80
    new-instance v0, LX8/c;

    .line 81
    .line 82
    invoke-direct {v0, p2}, LX8/c;-><init>(Leightbitlab/com/blurview/BlurTarget;)V

    .line 83
    .line 84
    .line 85
    new-instance p2, LH0/h;

    .line 86
    .line 87
    const v1, -0x85e615

    .line 88
    .line 89
    .line 90
    invoke-direct {p2, v1, v0, v2}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p1, p2}, Landroidx/compose/ui/platform/ComposeView;->setContent(Loi/p;)V

    .line 94
    .line 95
    .line 96
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->r1()Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 101
    .line 102
    .line 103
    move-result-object p2

    .line 104
    invoke-virtual {p1, p2}, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->withArguments(Landroid/os/Bundle;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0}, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->t1()V

    .line 108
    .line 109
    .line 110
    return-void

    .line 111
    :cond_2
    const-string p0, "binding"

    .line 112
    .line 113
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    throw p2
.end method

.method public final r1()Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->d:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final reload()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->removeErrorPage()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->t1()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final reloadFromFavoriteUpdateEvent(Lcom/apple/android/music/common/v0;)V
    .locals 1

    .line 1
    const-string v0, "newFavoriteStateItem"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->r1()Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->loadGroupingsPageResponse()Landroidx/lifecycle/H;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final s1()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object p0, v0

    .line 14
    :goto_0
    instance-of v1, p0, Lcom/airbnb/epoxy/s;

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    move-object v0, p0

    .line 19
    check-cast v0, Lcom/airbnb/epoxy/s;

    .line 20
    .line 21
    :cond_1
    const/4 p0, 0x0

    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    iget v0, v0, Lcom/airbnb/epoxy/s;->l:I

    .line 25
    .line 26
    if-lez v0, :cond_2

    .line 27
    .line 28
    const/4 p0, 0x1

    .line 29
    :cond_2
    return p0
.end method

.method public final showLoader(Z)V
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->c:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget v0, v0, Lcom/airbnb/epoxy/s;->l:I

    .line 14
    .line 15
    if-lez v0, :cond_1

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->h:LNj/J0;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    new-instance v1, Ljava/util/concurrent/CancellationException;

    .line 23
    .line 24
    const-string v2, "Loader is explicitly dismissed; cancel the Browse page request wait task."

    .line 25
    .line 26
    invoke-direct {v1, v2}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, LNj/x0;->Q(Ljava/util/concurrent/CancellationException;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/fragment/a;->showLoader(Z)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final t1()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->initLoadContent()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->h:LNj/J0;

    .line 8
    .line 9
    if-nez v0, :cond_2

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    invoke-virtual {p0, v0}, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->showLoader(Z)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->h:LNj/J0;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    new-instance v1, Ljava/util/concurrent/CancellationException;

    .line 20
    .line 21
    const-string v2, "Reloading Browse page content; cancel the previous wait task"

    .line 22
    .line 23
    invoke-direct {v1, v2}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v1}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const-string v1, "getViewLifecycleOwner(...)"

    .line 34
    .line 35
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    new-instance v1, LX8/w;

    .line 43
    .line 44
    const/4 v2, 0x2

    .line 45
    const/4 v3, 0x0

    .line 46
    invoke-direct {v1, v2, v3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 47
    .line 48
    .line 49
    const/4 v2, 0x3

    .line 50
    invoke-static {v0, v3, v3, v1, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    new-instance v1, LCk/l0;

    .line 55
    .line 56
    const/4 v2, 0x1

    .line 57
    invoke-direct {v1, p0, v2}, LCk/l0;-><init>(Ljava/lang/Object;I)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v1}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 61
    .line 62
    .line 63
    iput-object v0, p0, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->h:LNj/J0;

    .line 64
    .line 65
    iget-object v0, p0, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->f:LX8/u;

    .line 66
    .line 67
    if-eqz v0, :cond_1

    .line 68
    .line 69
    invoke-virtual {p0}, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->r1()Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-virtual {v1}, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->loadGroupingsPageResponse()Landroidx/lifecycle/H;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    invoke-virtual {v1, v2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_1
    const/4 v0, 0x0

    .line 86
    invoke-virtual {p0, v0}, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->showLoader(Z)V

    .line 87
    .line 88
    .line 89
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->g:LX8/v;

    .line 90
    .line 91
    if-eqz v0, :cond_2

    .line 92
    .line 93
    iget-object v1, p0, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->e:Landroidx/lifecycle/d0;

    .line 94
    .line 95
    invoke-virtual {v1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    check-cast v1, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;

    .line 100
    .line 101
    invoke-virtual {v1}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->getSocialBadgingLiveResult()Landroidx/lifecycle/H;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    invoke-virtual {v1, p0, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 110
    .line 111
    .line 112
    :cond_2
    return-void
.end method
