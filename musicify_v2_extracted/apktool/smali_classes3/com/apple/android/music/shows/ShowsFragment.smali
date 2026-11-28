.class public Lcom/apple/android/music/shows/ShowsFragment;
.super Lcom/apple/android/music/common/BaseActivityFragment;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/shows/ShowsFragment$b;
    }
.end annotation


# static fields
.field public static f:Ljava/util/ArrayList;


# instance fields
.field public a:Lcom/apple/android/music/common/views/Loader;

.field public b:Landroidx/recyclerview/widget/RecyclerView;

.field public c:Lcom/apple/android/music/shows/d;

.field public d:Lcom/apple/android/music/shows/ShowsViewModel;

.field public e:Lcom/apple/android/music/common/F0;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/BaseActivityFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static r1(Lcom/apple/android/music/shows/ShowsFragment;Lcom/apple/android/music/shows/c;)V
    .locals 4

    .line 1
    new-instance v0, LZ6/d;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    new-instance v2, Lcom/apple/android/music/shows/e;

    .line 8
    .line 9
    iget-object v3, p0, Lcom/apple/android/music/shows/ShowsFragment;->d:Lcom/apple/android/music/shows/ShowsViewModel;

    .line 10
    .line 11
    invoke-virtual {v3}, Lcom/apple/android/music/shows/ShowsViewModel;->isEpisode()Z

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    invoke-direct {v2, v3}, Lcom/apple/android/music/shows/e;-><init>(Z)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getScrollStateHolder()Lcom/apple/android/music/common/views/l0;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-direct {v0, v1, p1, v2, v3}, LZ6/d;-><init>(Landroid/content/Context;LZ6/f;Lcom/apple/android/music/common/x;Lcom/apple/android/music/common/views/l0;)V

    .line 23
    .line 24
    .line 25
    new-instance p1, Lcom/apple/android/music/shows/a;

    .line 26
    .line 27
    invoke-direct {p1, p0}, Lcom/apple/android/music/shows/a;-><init>(Lcom/apple/android/music/shows/ShowsFragment;)V

    .line 28
    .line 29
    .line 30
    iput-object p1, v0, LZ6/d;->l:Lq8/w0;

    .line 31
    .line 32
    iget-object p1, p0, Lcom/apple/android/music/shows/ShowsFragment;->c:Lcom/apple/android/music/shows/d;

    .line 33
    .line 34
    invoke-virtual {v0, p1}, LZ6/d;->z(Lcom/apple/android/music/common/R0;)V

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lcom/apple/android/music/shows/ShowsFragment;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/apple/android/music/shows/ShowsFragment;->t1()Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {p1, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 44
    .line 45
    .line 46
    iget-object p1, p0, Lcom/apple/android/music/shows/ShowsFragment;->e:Lcom/apple/android/music/common/F0;

    .line 47
    .line 48
    if-nez p1, :cond_0

    .line 49
    .line 50
    new-instance p1, Lcom/apple/android/music/common/F0;

    .line 51
    .line 52
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {p0}, Lcom/apple/android/music/shows/ShowsFragment;->s1()I

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    invoke-direct {p1, v1, v2}, Lcom/apple/android/music/common/F0;-><init>(Landroid/content/Context;I)V

    .line 61
    .line 62
    .line 63
    iput-object p1, p0, Lcom/apple/android/music/shows/ShowsFragment;->e:Lcom/apple/android/music/common/F0;

    .line 64
    .line 65
    iget-object v1, p0, Lcom/apple/android/music/shows/ShowsFragment;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 66
    .line 67
    invoke-virtual {v1, p1}, Landroidx/recyclerview/widget/RecyclerView;->g(Landroidx/recyclerview/widget/RecyclerView$m;)V

    .line 68
    .line 69
    .line 70
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/shows/ShowsFragment;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 71
    .line 72
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 73
    .line 74
    .line 75
    iget-object p0, p0, Lcom/apple/android/music/shows/ShowsFragment;->a:Lcom/apple/android/music/common/views/Loader;

    .line 76
    .line 77
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/Loader;->b()V

    .line 78
    .line 79
    .line 80
    return-void
.end method


# virtual methods
.method public final getCallback()Lcom/apple/android/music/common/I0$b;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/shows/ShowsFragment;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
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
    sget-object p0, Lcom/apple/android/music/shows/ShowsFragment;->f:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object p0
.end method

.method public final onBookKeeperUpdateEvent(Lcom/apple/android/music/player/bookkeeper/BookKeeperUpdateEvent;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    new-instance p1, Lcom/apple/android/music/shows/ShowsFragment$a;

    .line 13
    .line 14
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, p1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iget-object v0, p0, Lcom/apple/android/music/shows/ShowsFragment;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/shows/ShowsFragment;->s1()I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    invoke-static {p1, v0, p0}, Lcom/apple/android/music/utils/f1;->l(Landroid/content/Context;Landroidx/recyclerview/widget/RecyclerView;I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 5

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lic/d;

    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 7
    .line 8
    invoke-direct {p1, v0}, Lic/d;-><init>(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p0}, Landroidx/lifecycle/g0;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {p0}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    const-string v2, "store"

    .line 20
    .line 21
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const-string v2, "defaultCreationExtras"

    .line 25
    .line 26
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    new-instance v2, Lu3/d;

    .line 30
    .line 31
    invoke-direct {v2, v0, p1, v1}, Lu3/d;-><init>(Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)V

    .line 32
    .line 33
    .line 34
    const-class p1, Lcom/apple/android/music/shows/ShowsViewModel;

    .line 35
    .line 36
    invoke-static {p1}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-interface {p1}, Lvi/d;->h()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    const-string v1, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 47
    .line 48
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {v2, v0, p1}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    check-cast p1, Lcom/apple/android/music/shows/ShowsViewModel;

    .line 57
    .line 58
    iput-object p1, p0, Lcom/apple/android/music/shows/ShowsFragment;->d:Lcom/apple/android/music/shows/ShowsViewModel;

    .line 59
    .line 60
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    if-eqz p1, :cond_0

    .line 65
    .line 66
    const-string v0, "intent_key_recommendation_id"

    .line 67
    .line 68
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-nez v0, :cond_0

    .line 77
    .line 78
    iget-object v0, p0, Lcom/apple/android/music/shows/ShowsFragment;->d:Lcom/apple/android/music/shows/ShowsViewModel;

    .line 79
    .line 80
    invoke-virtual {v0, p1}, Lcom/apple/android/music/shows/ShowsViewModel;->setRecommendationId(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    :cond_0
    new-instance p1, Lcom/apple/android/music/shows/d;

    .line 84
    .line 85
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    const/4 v1, 0x0

    .line 90
    invoke-direct {p1, v0, v1}, Lcom/apple/android/music/common/r;-><init>(Landroid/content/Context;LZ6/f;)V

    .line 91
    .line 92
    .line 93
    iput-object p1, p0, Lcom/apple/android/music/shows/ShowsFragment;->c:Lcom/apple/android/music/shows/d;

    .line 94
    .line 95
    sget-object p0, Lcom/apple/android/music/shows/ShowsFragment;->f:Ljava/util/ArrayList;

    .line 96
    .line 97
    if-nez p0, :cond_1

    .line 98
    .line 99
    new-instance p0, Ljava/util/ArrayList;

    .line 100
    .line 101
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 102
    .line 103
    .line 104
    sput-object p0, Lcom/apple/android/music/shows/ShowsFragment;->f:Ljava/util/ArrayList;

    .line 105
    .line 106
    new-instance p1, Lh8/a;

    .line 107
    .line 108
    const v0, 0x7f0a0630

    .line 109
    .line 110
    .line 111
    const v1, 0x7f0a0648

    .line 112
    .line 113
    .line 114
    const/4 v2, 0x0

    .line 115
    invoke-direct {p1, v0, v1, v2}, Lh8/a;-><init>(III)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    sget-object p0, Lcom/apple/android/music/shows/ShowsFragment;->f:Ljava/util/ArrayList;

    .line 122
    .line 123
    new-instance p1, Lh8/a;

    .line 124
    .line 125
    const v3, 0x7f0a0642

    .line 126
    .line 127
    .line 128
    const v4, 0x7f0a00d2

    .line 129
    .line 130
    .line 131
    invoke-direct {p1, v0, v3, v4}, Lh8/a;-><init>(III)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    sget-object p0, Lcom/apple/android/music/shows/ShowsFragment;->f:Ljava/util/ArrayList;

    .line 138
    .line 139
    new-instance p1, Lh8/a;

    .line 140
    .line 141
    const v0, 0x7f0a0643

    .line 142
    .line 143
    .line 144
    invoke-direct {p1, v0, v1, v2}, Lh8/a;-><init>(III)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    sget-object p0, Lcom/apple/android/music/shows/ShowsFragment;->f:Ljava/util/ArrayList;

    .line 151
    .line 152
    new-instance p1, Lh8/a;

    .line 153
    .line 154
    const v1, 0x7f0a0639

    .line 155
    .line 156
    .line 157
    invoke-direct {p1, v0, v1, v4}, Lh8/a;-><init>(III)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    :cond_1
    return-void

    .line 164
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 165
    .line 166
    const-string p1, "Local and anonymous classes can not be ViewModels"

    .line 167
    .line 168
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    throw p0
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 2

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    const-string p3, "movies"

    .line 5
    .line 6
    invoke-virtual {p0, p3}, Lcom/apple/android/music/common/BaseActivityFragment;->pushPlayActivityFeatureName(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 10
    .line 11
    const v0, 0x7f0d0731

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
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 20
    .line 21
    const p2, 0x7f0a040b

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    check-cast p2, Lcom/apple/android/music/common/views/Loader;

    .line 29
    .line 30
    iput-object p2, p0, Lcom/apple/android/music/shows/ShowsFragment;->a:Lcom/apple/android/music/common/views/Loader;

    .line 31
    .line 32
    const/4 p3, 0x1

    .line 33
    invoke-virtual {p2, p3}, Lcom/apple/android/music/common/views/Loader;->e(Z)V

    .line 34
    .line 35
    .line 36
    const p2, 0x7f0a070d

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    check-cast p2, Landroidx/recyclerview/widget/RecyclerView;

    .line 44
    .line 45
    iput-object p2, p0, Lcom/apple/android/music/shows/ShowsFragment;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 46
    .line 47
    invoke-virtual {p2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 48
    .line 49
    .line 50
    iget-object p2, p0, Lcom/apple/android/music/shows/ShowsFragment;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 51
    .line 52
    invoke-virtual {p0}, Lcom/apple/android/music/shows/ShowsFragment;->t1()Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 53
    .line 54
    .line 55
    move-result-object p3

    .line 56
    invoke-virtual {p2, p3}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, Lcom/apple/android/music/shows/ShowsFragment;->u1()V

    .line 60
    .line 61
    .line 62
    iget-object p2, p0, Lcom/apple/android/music/shows/ShowsFragment;->d:Lcom/apple/android/music/shows/ShowsViewModel;

    .line 63
    .line 64
    invoke-virtual {p2}, Lcom/apple/android/music/common/StoreResponseViewModel;->getPageResponse()Landroidx/lifecycle/MutableLiveData;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 69
    .line 70
    .line 71
    move-result-object p3

    .line 72
    new-instance v0, Lcom/apple/android/music/shows/ShowsFragment$1;

    .line 73
    .line 74
    invoke-direct {v0, p0}, Lcom/apple/android/music/shows/ShowsFragment$1;-><init>(Lcom/apple/android/music/shows/ShowsFragment;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p2, p3, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 78
    .line 79
    .line 80
    new-instance p0, LC3/k;

    .line 81
    .line 82
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 83
    .line 84
    .line 85
    sget-object p2, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 86
    .line 87
    invoke-static {p1, p0}, Lx2/E$d;->m(Landroid/view/View;Lx2/q;)V

    .line 88
    .line 89
    .line 90
    return-object p1
.end method

.method public final onDestroy()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onDestroy()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/shows/ShowsFragment;->e:Lcom/apple/android/music/common/F0;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/shows/ShowsFragment;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->i0(Landroidx/recyclerview/widget/RecyclerView$m;)V

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iput-object v0, p0, Lcom/apple/android/music/shows/ShowsFragment;->e:Lcom/apple/android/music/common/F0;

    .line 15
    .line 16
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/shows/ShowsFragment;->b:Landroidx/recyclerview/widget/RecyclerView;

    .line 17
    .line 18
    if-eqz p0, :cond_1

    .line 19
    .line 20
    iget-object p0, p0, Landroidx/recyclerview/widget/RecyclerView;->M0:Ljava/util/ArrayList;

    .line 21
    .line 22
    if-eqz p0, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0}, Ljava/util/ArrayList;->clear()V

    .line 25
    .line 26
    .line 27
    :cond_1
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    iget-object p2, p0, Lcom/apple/android/music/shows/ShowsFragment;->d:Lcom/apple/android/music/shows/ShowsViewModel;

    .line 5
    .line 6
    invoke-virtual {p2}, Lcom/apple/android/music/shows/ShowsViewModel;->getUrl()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/shows/ShowsFragment;->d:Lcom/apple/android/music/shows/ShowsViewModel;

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/shows/ShowsViewModel;->loadDataFromServer()V

    .line 15
    .line 16
    .line 17
    :cond_0
    sget-object p0, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 18
    .line 19
    invoke-static {p1}, Lx2/E$c;->b(Landroid/view/View;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final reload()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/shows/ShowsFragment;->u1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final s1()I
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x2

    .line 12
    return p0

    .line 13
    :cond_0
    const/4 p0, 0x1

    .line 14
    return p0
.end method

.method public final t1()Landroidx/recyclerview/widget/LinearLayoutManager;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/shows/ShowsFragment;->s1()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-direct {v0, v1}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(I)V

    .line 21
    .line 22
    .line 23
    new-instance v1, Lcom/apple/android/music/shows/b;

    .line 24
    .line 25
    invoke-direct {v1, p0}, Lcom/apple/android/music/shows/b;-><init>(Lcom/apple/android/music/shows/ShowsFragment;)V

    .line 26
    .line 27
    .line 28
    iput-object v1, v0, Landroidx/recyclerview/widget/GridLayoutManager;->n0:Landroidx/recyclerview/widget/GridLayoutManager$c;

    .line 29
    .line 30
    return-object v0

    .line 31
    :cond_0
    new-instance v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 32
    .line 33
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    const/4 p0, 0x1

    .line 37
    invoke-direct {v0, p0}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 38
    .line 39
    .line 40
    return-object v0
.end method

.method public final u1()V
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/apple/android/music/shows/ShowsFragment;->d:Lcom/apple/android/music/shows/ShowsViewModel;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    const v3, 0x7f0603f0

    .line 12
    .line 13
    .line 14
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    invoke-virtual {v1, v2}, Lcom/apple/android/music/shows/ShowsViewModel;->setExtrasBackgroundColor(I)V

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lcom/apple/android/music/shows/ShowsFragment;->d:Lcom/apple/android/music/shows/ShowsViewModel;

    .line 22
    .line 23
    new-instance v2, Landroid/text/style/TextAppearanceSpan;

    .line 24
    .line 25
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    const v4, 0x7f1502d9

    .line 30
    .line 31
    .line 32
    invoke-direct {v2, v3, v4}, Landroid/text/style/TextAppearanceSpan;-><init>(Landroid/content/Context;I)V

    .line 33
    .line 34
    .line 35
    new-instance v3, Landroid/text/style/TextAppearanceSpan;

    .line 36
    .line 37
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    const v5, 0x7f1502df

    .line 42
    .line 43
    .line 44
    invoke-direct {v3, v4, v5}, Landroid/text/style/TextAppearanceSpan;-><init>(Landroid/content/Context;I)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/shows/ShowsViewModel;->setCastCrewTextAppearanceSpans(Landroid/text/style/TextAppearanceSpan;Landroid/text/style/TextAppearanceSpan;)V

    .line 48
    .line 49
    .line 50
    iget-object p0, p0, Lcom/apple/android/music/shows/ShowsFragment;->d:Lcom/apple/android/music/shows/ShowsViewModel;

    .line 51
    .line 52
    invoke-virtual {p0, v0}, Lcom/apple/android/music/shows/ShowsViewModel;->init(Landroid/os/Bundle;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method
