.class public abstract Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;
.super Lcom/apple/android/music/common/BaseActivityFragment;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\'\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;",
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
.field public static final synthetic e:I


# instance fields
.field public final a:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public b:LNj/J0;

.field public c:Z

.field public final d:Ljava/util/LinkedHashSet;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/BaseActivityFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 5
    .line 6
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 7
    .line 8
    invoke-direct {v0, v1}, Landroidx/lifecycle/MutableLiveData;-><init>(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->a:Landroidx/lifecycle/MutableLiveData;

    .line 12
    .line 13
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->d:Ljava/util/LinkedHashSet;

    .line 19
    .line 20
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

.method public final getOptionsMenuLayout()I
    .locals 0

    .line 1
    const p0, 0x7f0f000b

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public final isMetricImpressionEnabled()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public onBottomSheetExpanded()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onBottomSheetExpanded()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isMetricEnabled()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-boolean v0, p0, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->c:Z

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->impressionLogger:LN8/d;

    .line 19
    .line 20
    invoke-static {v0, p0}, Lcom/apple/android/music/metrics/b;->B(Landroid/content/Context;LN8/d;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public onDestroyView()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->b:LNj/J0;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, v1}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iput-object v1, p0, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->b:LNj/J0;

    .line 13
    .line 14
    return-void
.end method

.method public onFragmentHidden(Z)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onFragmentHidden(Z)V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->c:Z

    .line 5
    .line 6
    if-eqz p1, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isMetricEnabled()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMetricImpressionLogger()LN8/d;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    sget-object v0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 19
    .line 20
    if-nez p1, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {p1}, LN8/d;->f()Ljava/util/ArrayList;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_1

    .line 32
    .line 33
    new-instance v0, Lcom/apple/android/music/figarometrics/events/ImpressionEvent;

    .line 34
    .line 35
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/figarometrics/events/ImpressionEvent;-><init>(LN8/q;Ljava/util/List;)V

    .line 36
    .line 37
    .line 38
    invoke-static {}, LN8/j;->c()LN8/j;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-virtual {p0, v0}, LN8/j;->d(Lcom/apple/android/music/figarometrics/events/Event;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    :goto_0
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 2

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
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    new-instance p2, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment$b;

    .line 16
    .line 17
    invoke-direct {p2, p0}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment$b;-><init>(Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->j(Landroidx/recyclerview/widget/RecyclerView$s;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const-string p2, "getViewLifecycleOwner(...)"

    .line 28
    .line 29
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-static {p1}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    new-instance p2, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment$c;

    .line 37
    .line 38
    const/4 v0, 0x0

    .line 39
    invoke-direct {p2, p0, v0}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment$c;-><init>(Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;Lkotlin/coroutines/Continuation;)V

    .line 40
    .line 41
    .line 42
    const/4 v1, 0x3

    .line 43
    invoke-static {p1, v0, v0, p2, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->b:LNj/J0;

    .line 48
    .line 49
    return-void
.end method

.method public final r1()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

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
    if-eqz v0, :cond_2

    .line 22
    .line 23
    iget p0, v0, Lcom/airbnb/epoxy/s;->l:I

    .line 24
    .line 25
    if-lez p0, :cond_2

    .line 26
    .line 27
    const/4 p0, 0x1

    .line 28
    return p0

    .line 29
    :cond_2
    const/4 p0, 0x0

    .line 30
    return p0
.end method

.method public final s1(Lcom/apple/android/music/storeapi/model/BagConfig;Loi/a;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/storeapi/model/BagConfig;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->d:Ljava/util/LinkedHashSet;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, LNj/r0;

    .line 18
    .line 19
    const-string v3, "Reloading content; cancel the previous wait task"

    .line 20
    .line 21
    invoke-static {v2, v3}, LJ3/I;->a(LNj/r0;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    const-string v2, "getViewLifecycleOwner(...)"

    .line 30
    .line 31
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-static {v1}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    new-instance v3, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment$a;

    .line 39
    .line 40
    const/4 v4, 0x2

    .line 41
    const/4 v5, 0x0

    .line 42
    invoke-direct {v3, v4, v5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 43
    .line 44
    .line 45
    const/4 v4, 0x3

    .line 46
    invoke-static {v1, v5, v5, v3, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    new-instance v0, LQ5/c;

    .line 54
    .line 55
    invoke-direct {v0, p0, v1}, LQ5/c;-><init>(Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;LNj/J0;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1, v0}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 59
    .line 60
    .line 61
    if-nez p1, :cond_1

    .line 62
    .line 63
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    :cond_1
    if-eqz p1, :cond_2

    .line 68
    .line 69
    invoke-interface {p2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :cond_2
    new-instance v5, LY9/b;

    .line 74
    .line 75
    const/4 p1, 0x1

    .line 76
    invoke-direct {v5, p0, p1, p2}, LY9/b;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    if-eqz p1, :cond_3

    .line 84
    .line 85
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    sget-object p2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 90
    .line 91
    invoke-virtual {p2, p1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    invoke-interface {p1}, Lvi/d;->i()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 106
    .line 107
    .line 108
    move-result-object p2

    .line 109
    invoke-virtual {p2}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    invoke-static {p1}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 114
    .line 115
    .line 116
    move-result-object v4

    .line 117
    new-instance v6, LAa/o;

    .line 118
    .line 119
    const/4 p1, 0x2

    .line 120
    invoke-direct {v6, p0, p1}, LAa/o;-><init>(Ljava/lang/Object;I)V

    .line 121
    .line 122
    .line 123
    const-wide/16 v7, 0x0

    .line 124
    .line 125
    const/16 v9, 0x8

    .line 126
    .line 127
    const/4 v10, 0x0

    .line 128
    invoke-static/range {v3 .. v10}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->awaitBagConfigWithTimeout$default(Lcom/apple/android/music/storeapi/stores/ConfigurationStore;LNj/G;Loi/l;Loi/p;JILjava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    return-void

    .line 132
    :cond_3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    sget-object p2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 137
    .line 138
    invoke-virtual {p2, p1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    invoke-interface {p1}, Lvi/d;->i()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwnerLiveData()Landroidx/lifecycle/H;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    new-instance p2, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment$onStoreConfigurationAvailable$1;

    .line 150
    .line 151
    invoke-direct {p2, p0, v5}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment$onStoreConfigurationAvailable$1;-><init>(Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;Loi/l;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {p1, p0, p2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 155
    .line 156
    .line 157
    return-void
.end method

.method public final scrollToTop()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView;->u0(I)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public showLoader(Z)V
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->d:Ljava/util/LinkedHashSet;

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, LNj/r0;

    .line 20
    .line 21
    const-string v2, "Loader is explicitly dismissed; cancel the page content wait task."

    .line 22
    .line 23
    invoke-static {v1, v2}, LJ3/I;->a(LNj/r0;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-super {p0, p1}, Lcom/apple/android/music/common/fragment/a;->showLoader(Z)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final t1(Loi/a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->a:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    new-instance v2, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment$onScrollIdle$1;

    .line 20
    .line 21
    invoke-direct {v2, p0, p1}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment$onScrollIdle$1;-><init>(Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;Loi/a;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1, v2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public abstract u1()V
.end method
