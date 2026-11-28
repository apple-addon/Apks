.class public Lcom/apple/android/music/download/fragment/DownloadingFragment;
.super Lcom/apple/android/music/common/BaseActivityFragment;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/download/fragment/DownloadingFragment$d;,
        Lcom/apple/android/music/download/fragment/DownloadingFragment$c;
    }
.end annotation


# instance fields
.field private adapter:LZ6/d;

.field private binding:Landroidx/databinding/ViewDataBinding;

.field private dialogFlowViewModel:Lcom/apple/android/music/collection/DialogFlowViewModel;

.field private downloadingViewModel:Lcom/apple/android/music/download/DownloadingViewModel;

.field private handler:Landroid/os/Handler;

.field private layoutManager:Landroidx/recyclerview/widget/LinearLayoutManager;

.field private loader:Lcom/apple/android/music/common/views/Loader;

.field private recyclerView:Landroidx/recyclerview/widget/RecyclerView;

.field private structureController:Lf8/a;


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

.method private backToApp()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment;->handler:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    invoke-static {}, Lcom/apple/android/music/download/controller/a;->f()Lt8/d;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    const-string v1, "DF:Finish:"

    .line 16
    .line 17
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-static {}, Lcom/apple/android/music/download/controller/a;->f()Lt8/d;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    const/4 v1, 0x1

    .line 36
    const-string v2, "DF"

    .line 37
    .line 38
    invoke-static {v2, v0, v1}, Ldc/c;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 39
    .line 40
    .line 41
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->finish()V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method private loadDownloadingData()V
    .locals 5

    .line 1
    new-instance v0, Lcom/apple/android/music/download/f;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/common/x;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iput-object v1, v0, Lcom/apple/android/music/download/f;->c:Lcom/apple/android/music/common/w0;

    .line 8
    .line 9
    new-instance v2, Lcom/apple/android/music/download/fragment/DownloadingFragment$b;

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    invoke-direct {v2, v3, v1, v0, v1}, LZ6/d;-><init>(Landroid/content/Context;LZ6/f;Lcom/apple/android/music/common/x;Lcom/apple/android/music/common/views/l0;)V

    .line 16
    .line 17
    .line 18
    iput-object v2, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment;->adapter:LZ6/d;

    .line 19
    .line 20
    const/4 v3, 0x1

    .line 21
    invoke-virtual {v2, v3}, Landroidx/recyclerview/widget/RecyclerView$f;->u(Z)V

    .line 22
    .line 23
    .line 24
    iget-object v2, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment;->recyclerView:Landroidx/recyclerview/widget/RecyclerView;

    .line 25
    .line 26
    iget-object v3, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment;->adapter:LZ6/d;

    .line 27
    .line 28
    invoke-virtual {v2, v3}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 29
    .line 30
    .line 31
    new-instance v2, Lf8/a;

    .line 32
    .line 33
    iget-object v3, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment;->adapter:LZ6/d;

    .line 34
    .line 35
    iget-object v4, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment;->recyclerView:Landroidx/recyclerview/widget/RecyclerView;

    .line 36
    .line 37
    invoke-virtual {v4}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    invoke-direct {v2, v3, v4, v1}, Lf8/a;-><init>(LZ6/d;Landroidx/recyclerview/widget/RecyclerView$n;Lcom/apple/android/music/common/R0;)V

    .line 42
    .line 43
    .line 44
    iput-object v2, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment;->structureController:Lf8/a;

    .line 45
    .line 46
    iget-object v1, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment;->downloadingViewModel:Lcom/apple/android/music/download/DownloadingViewModel;

    .line 47
    .line 48
    iget-object v1, v1, Lcom/apple/android/music/download/DownloadingViewModel;->showLoader:Landroidx/lifecycle/MutableLiveData;

    .line 49
    .line 50
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    new-instance v3, Lcom/apple/android/music/download/fragment/DownloadingFragment$3;

    .line 55
    .line 56
    invoke-direct {v3, p0}, Lcom/apple/android/music/download/fragment/DownloadingFragment$3;-><init>(Lcom/apple/android/music/download/fragment/DownloadingFragment;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v1, v2, v3}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 60
    .line 61
    .line 62
    iget-object v1, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment;->downloadingViewModel:Lcom/apple/android/music/download/DownloadingViewModel;

    .line 63
    .line 64
    iget-object v1, v1, Lcom/apple/android/music/download/DownloadingViewModel;->goBack:Lcom/apple/android/music/viewmodel/DisposableEventObservable;

    .line 65
    .line 66
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    new-instance v3, Lcom/apple/android/music/download/fragment/DownloadingFragment$4;

    .line 71
    .line 72
    invoke-direct {v3, p0}, Lcom/apple/android/music/download/fragment/DownloadingFragment$4;-><init>(Lcom/apple/android/music/download/fragment/DownloadingFragment;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/music/viewmodel/DisposableEventObservable;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 76
    .line 77
    .line 78
    iget-object v1, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment;->downloadingViewModel:Lcom/apple/android/music/download/DownloadingViewModel;

    .line 79
    .line 80
    iget-object v1, v1, Lcom/apple/android/music/download/DownloadingViewModel;->dataSourceMutableLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 81
    .line 82
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    new-instance v3, Lcom/apple/android/music/download/fragment/DownloadingFragment$5;

    .line 87
    .line 88
    invoke-direct {v3, p0, v0}, Lcom/apple/android/music/download/fragment/DownloadingFragment$5;-><init>(Lcom/apple/android/music/download/fragment/DownloadingFragment;Lcom/apple/android/music/download/f;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v1, v2, v3}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 92
    .line 93
    .line 94
    iget-object p0, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment;->downloadingViewModel:Lcom/apple/android/music/download/DownloadingViewModel;

    .line 95
    .line 96
    invoke-virtual {p0}, Lcom/apple/android/music/download/DownloadingViewModel;->loadDownloadingData()V

    .line 97
    .line 98
    .line 99
    return-void
.end method

.method public static bridge synthetic r1(Lcom/apple/android/music/download/fragment/DownloadingFragment;)LZ6/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment;->adapter:LZ6/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic s1(Lcom/apple/android/music/download/fragment/DownloadingFragment;)Lcom/apple/android/music/download/DownloadingViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment;->downloadingViewModel:Lcom/apple/android/music/download/DownloadingViewModel;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic t1(Lcom/apple/android/music/download/fragment/DownloadingFragment;)Lcom/apple/android/music/common/views/Loader;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment;->loader:Lcom/apple/android/music/common/views/Loader;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic u1(Lcom/apple/android/music/download/fragment/DownloadingFragment;)Lf8/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment;->structureController:Lf8/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic v1(Lcom/apple/android/music/download/fragment/DownloadingFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/download/fragment/DownloadingFragment;->backToApp()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getOptionsMenuLayout()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public onBackPressed()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment;->handler:Landroid/os/Handler;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onBackPressed()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public bridge synthetic onCollectionsDownloadedRefresh()V
    .locals 0

    .line 1
    return-void
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment;->binding:Landroidx/databinding/ViewDataBinding;

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment;->recyclerView:Landroidx/recyclerview/widget/RecyclerView;

    .line 12
    .line 13
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-object v0, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment;->recyclerView:Landroidx/recyclerview/widget/RecyclerView;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment;->recyclerView:Landroidx/recyclerview/widget/RecyclerView;

    .line 24
    .line 25
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getRecycledViewPool()Landroidx/recyclerview/widget/RecyclerView$t;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$t;->a()V

    .line 30
    .line 31
    .line 32
    iget-object p0, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment;->recyclerView:Landroidx/recyclerview/widget/RecyclerView;

    .line 33
    .line 34
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 5

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Landroid/os/Handler;

    .line 5
    .line 6
    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment;->handler:Landroid/os/Handler;

    .line 10
    .line 11
    invoke-interface {p0}, Landroidx/lifecycle/g0;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-interface {p0}, Landroidx/lifecycle/q;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-interface {p0}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    const-string v2, "store"

    .line 24
    .line 25
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const-string v2, "factory"

    .line 29
    .line 30
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const-string v3, "defaultCreationExtras"

    .line 34
    .line 35
    invoke-static {v1, v3, p1, v0, v1}, LB3/b;->b(Ls3/a;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    const-class v0, Lcom/apple/android/music/download/DownloadingViewModel;

    .line 40
    .line 41
    invoke-static {v0}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-interface {v0}, Lvi/d;->h()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    const-string v3, "Local and anonymous classes can not be ViewModels"

    .line 50
    .line 51
    if-eqz v1, :cond_1

    .line 52
    .line 53
    const-string v4, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 54
    .line 55
    invoke-virtual {v4, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {p1, v1, v0}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    check-cast p1, Lcom/apple/android/music/download/DownloadingViewModel;

    .line 64
    .line 65
    iput-object p1, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment;->downloadingViewModel:Lcom/apple/android/music/download/DownloadingViewModel;

    .line 66
    .line 67
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    const-string v0, "owner"

    .line 72
    .line 73
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {p1}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-virtual {p1}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-static {v1, v2, v0, v1, p1}, LC3/k;->c(Landroidx/lifecycle/e0$c;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    const-class v0, Lcom/apple/android/music/collection/DialogFlowViewModel;

    .line 93
    .line 94
    invoke-static {v0}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-interface {v0}, Lvi/d;->h()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    if-eqz v1, :cond_0

    .line 103
    .line 104
    invoke-virtual {v4, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    invoke-virtual {p1, v1, v0}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    check-cast p1, Lcom/apple/android/music/collection/DialogFlowViewModel;

    .line 113
    .line 114
    iput-object p1, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment;->dialogFlowViewModel:Lcom/apple/android/music/collection/DialogFlowViewModel;

    .line 115
    .line 116
    return-void

    .line 117
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 118
    .line 119
    invoke-direct {p0, v3}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    throw p0

    .line 123
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 124
    .line 125
    invoke-direct {p0, v3}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    throw p0
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 3

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 5
    .line 6
    const v0, 0x7f0d023d

    .line 7
    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-static {p1, v0, p2, v1, p3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment;->binding:Landroidx/databinding/ViewDataBinding;

    .line 15
    .line 16
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 17
    .line 18
    const p2, 0x7f0a031a

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    check-cast p2, Landroidx/recyclerview/widget/RecyclerView;

    .line 26
    .line 27
    iput-object p2, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment;->recyclerView:Landroidx/recyclerview/widget/RecyclerView;

    .line 28
    .line 29
    new-instance p2, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 30
    .line 31
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 32
    .line 33
    .line 34
    const/4 p3, 0x1

    .line 35
    invoke-direct {p2, p3}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 36
    .line 37
    .line 38
    iput-object p2, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment;->layoutManager:Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 39
    .line 40
    iget-object p3, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment;->recyclerView:Landroidx/recyclerview/widget/RecyclerView;

    .line 41
    .line 42
    invoke-virtual {p3, p2}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 43
    .line 44
    .line 45
    new-instance p2, Landroid/graphics/drawable/ColorDrawable;

    .line 46
    .line 47
    invoke-direct {p2}, Landroid/graphics/drawable/ColorDrawable;-><init>()V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 51
    .line 52
    .line 53
    move-result-object p3

    .line 54
    const v0, 0x7f08031b

    .line 55
    .line 56
    .line 57
    invoke-virtual {p3, v0}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 58
    .line 59
    .line 60
    move-result-object p3

    .line 61
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    const v1, 0x7f0700e6

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimension(I)F

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    float-to-int v0, v0

    .line 73
    new-instance v1, Landroidx/recyclerview/widget/p;

    .line 74
    .line 75
    new-instance v2, Lcom/apple/android/music/download/fragment/DownloadingFragment$a;

    .line 76
    .line 77
    invoke-direct {v2, p0, p2, p3, v0}, Lcom/apple/android/music/download/fragment/DownloadingFragment$a;-><init>(Lcom/apple/android/music/download/fragment/DownloadingFragment;Landroid/graphics/drawable/ColorDrawable;Landroid/graphics/drawable/Drawable;I)V

    .line 78
    .line 79
    .line 80
    invoke-direct {v1, v2}, Landroidx/recyclerview/widget/p;-><init>(Landroidx/recyclerview/widget/p$d;)V

    .line 81
    .line 82
    .line 83
    iget-object p2, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment;->recyclerView:Landroidx/recyclerview/widget/RecyclerView;

    .line 84
    .line 85
    invoke-virtual {v1, p2}, Landroidx/recyclerview/widget/p;->i(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 86
    .line 87
    .line 88
    const p2, 0x7f0a040b

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 92
    .line 93
    .line 94
    move-result-object p2

    .line 95
    check-cast p2, Lcom/apple/android/music/common/views/Loader;

    .line 96
    .line 97
    iput-object p2, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment;->loader:Lcom/apple/android/music/common/views/Loader;

    .line 98
    .line 99
    invoke-direct {p0}, Lcom/apple/android/music/download/fragment/DownloadingFragment;->loadDownloadingData()V

    .line 100
    .line 101
    .line 102
    return-object p1
.end method

.method public onDestroyView()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment;->handler:Landroid/os/Handler;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-static {v0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    iget-object p0, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment;->dialogFlowViewModel:Lcom/apple/android/music/collection/DialogFlowViewModel;

    .line 23
    .line 24
    invoke-virtual {p0, v1}, Lcom/apple/android/music/collection/DialogFlowViewModel;->notifyPromptMessage(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public bridge synthetic onDownloadEventData(Lt8/b;Ljava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .locals 5

    .line 1
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0a0772

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    if-ne p1, v0, :cond_2

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    sget-object p1, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    .line 16
    .line 17
    if-nez p0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p1, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    new-instance v2, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 32
    .line 33
    const v3, 0x7f140296

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    new-instance v4, Lcom/apple/android/music/commerce/fragments/X;

    .line 41
    .line 42
    invoke-direct {v4, v1}, Lcom/apple/android/music/commerce/fragments/X;-><init>(I)V

    .line 43
    .line 44
    .line 45
    invoke-direct {v2, v3, v4}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    new-instance v2, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 52
    .line 53
    const v3, 0x7f140298

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    const/4 v4, 0x0

    .line 61
    invoke-direct {v2, v3, v4}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    instance-of v2, p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 68
    .line 69
    if-eqz v2, :cond_1

    .line 70
    .line 71
    move-object v4, p0

    .line 72
    check-cast v4, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 73
    .line 74
    :cond_1
    if-eqz v4, :cond_2

    .line 75
    .line 76
    const p0, 0x7f14046f

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0, p0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    const v2, 0x7f14046e

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-virtual {v4, p0, p1, v0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->n0(Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    :cond_2
    :goto_0
    return v1
.end method

.method public onStart()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/a;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment;->downloadingViewModel:Lcom/apple/android/music/download/DownloadingViewModel;

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/download/DownloadingViewModel;->tryRegisterDownloadListener()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    iget-object p1, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment;->dialogFlowViewModel:Lcom/apple/android/music/collection/DialogFlowViewModel;

    .line 17
    .line 18
    const p2, 0x7f140489

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, p2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {p1, p2}, Lcom/apple/android/music/collection/DialogFlowViewModel;->notifyPromptMessage(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    instance-of p2, p1, Lcom/apple/android/music/collection/fragment/DialogHostFragment;

    .line 33
    .line 34
    if-eqz p2, :cond_0

    .line 35
    .line 36
    check-cast p1, Lcom/apple/android/music/collection/fragment/DialogHostFragment;

    .line 37
    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->d1()Lcom/apple/android/music/collection/DialogHostViewModel;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    const v1, 0x7f0804db

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v1}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {p2, v0}, Lcom/apple/android/music/collection/DialogHostViewModel;->notifyNegativeOptionDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1}, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->d1()Lcom/apple/android/music/collection/DialogHostViewModel;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    const p2, 0x7f0804f7

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0, p2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    invoke-virtual {p1, p0}, Lcom/apple/android/music/collection/DialogHostViewModel;->notifyPositiveOptionDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 72
    .line 73
    .line 74
    :cond_0
    return-void
.end method
