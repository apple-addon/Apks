.class public Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;
.super Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment$b;
    }
.end annotation


# static fields
.field public static final synthetic b0:I


# instance fields
.field public H:Li9/c;

.field public L:LZ6/d;

.field public M:Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;

.field public Q:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

.field public T:Lcom/apple/android/music/common/views/CustomTextView;

.field public U:Lcom/apple/android/music/common/views/CustomTextView;

.field public V:Lf8/a;

.field public W:Lh9/d;

.field public X:Landroid/os/Parcelable;

.field public Y:Landroid/os/Parcelable;

.field public Z:Lcom/apple/android/music/library/fragments/W;

.field public a0:Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment$a;

.field public x:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

.field public y:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->y:Z

    .line 6
    .line 7
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment$a;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment$a;-><init>(Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->a0:Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment$a;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final getOptionsMenuLayout()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {p0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    return p0

    .line 19
    :cond_0
    const p0, 0x7f0f000b

    .line 20
    .line 21
    .line 22
    return p0
.end method

.method public final isAddMusicMode()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-static {v0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    move v0, v2

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move v0, v1

    .line 18
    :goto_0
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isAddMusicMode()Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    if-eqz p0, :cond_1

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    return v2

    .line 27
    :cond_1
    return v1
.end method

.method public final loadData()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->M:Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->loadData()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final observeChangesForNavigationFragment()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->observeChangesForNavigationFragment()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    new-instance v1, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment$8;

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment$8;-><init>(Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;Landroidx/lifecycle/C;)V

    .line 16
    .line 17
    .line 18
    const/16 p0, 0x3c

    .line 19
    .line 20
    invoke-interface {v0, p0, v1}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final onAddToLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->loadData()V

    .line 2
    .line 3
    .line 4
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
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->x:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->w1()I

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
    .locals 8

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    const-string v0, "owner"

    .line 9
    .line 10
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {p1}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {p1}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    const-string v3, "factory"

    .line 26
    .line 27
    invoke-static {v2, v3, v1, v2, p1}, LC3/k;->c(Landroidx/lifecycle/e0$c;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    const-class v1, Lcom/apple/android/music/common/ActivityViewModel;

    .line 32
    .line 33
    invoke-static {v1}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-interface {v1}, Lvi/d;->h()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    const-string v4, "Local and anonymous classes can not be ViewModels"

    .line 42
    .line 43
    if-eqz v2, :cond_3

    .line 44
    .line 45
    const-string v5, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 46
    .line 47
    invoke-virtual {v5, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {p1, v2, v1}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    check-cast p1, Lcom/apple/android/music/common/ActivityViewModel;

    .line 56
    .line 57
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v1}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {v1}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-virtual {v1}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-static {v2, v3, v0, v2, v1}, LC3/k;->c(Landroidx/lifecycle/e0$c;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    const-class v1, Lcom/apple/android/music/library2/LibraryViewModel;

    .line 81
    .line 82
    invoke-static {v1}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-interface {v1}, Lvi/d;->h()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    if-eqz v2, :cond_2

    .line 91
    .line 92
    invoke-virtual {v5, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    invoke-virtual {v0, v2, v1}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    check-cast v0, Lcom/apple/android/music/library2/LibraryViewModel;

    .line 101
    .line 102
    invoke-interface {p0}, Landroidx/lifecycle/g0;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-interface {p0}, Landroidx/lifecycle/q;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    invoke-interface {p0}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 111
    .line 112
    .line 113
    move-result-object v6

    .line 114
    const-string v7, "store"

    .line 115
    .line 116
    invoke-static {v1, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    const-string v3, "defaultCreationExtras"

    .line 123
    .line 124
    invoke-static {v6, v3, v1, v2, v6}, LB3/b;->b(Ls3/a;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    const-class v2, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;

    .line 129
    .line 130
    invoke-static {v2}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    invoke-interface {v2}, Lvi/d;->h()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v3

    .line 138
    if-eqz v3, :cond_1

    .line 139
    .line 140
    invoke-virtual {v5, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v3

    .line 144
    invoke-virtual {v1, v3, v2}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    check-cast v1, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;

    .line 149
    .line 150
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->M:Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;

    .line 151
    .line 152
    invoke-virtual {v1, p1, v0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->init(Lcom/apple/android/music/viewmodel/b;Lcom/apple/android/music/library2/LibraryViewModel;)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    if-eqz p1, :cond_0

    .line 160
    .line 161
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->M:Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;

    .line 162
    .line 163
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->parseArguments(Landroid/os/Bundle;)V

    .line 164
    .line 165
    .line 166
    :cond_0
    return-void

    .line 167
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 168
    .line 169
    invoke-direct {p0, v4}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    throw p0

    .line 173
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 174
    .line 175
    invoke-direct {p0, v4}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    throw p0

    .line 179
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 180
    .line 181
    invoke-direct {p0, v4}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    throw p0
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 6

    .line 1
    invoke-super {p0, p1, p2, p3}, LYb/f;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    if-eqz p3, :cond_0

    .line 5
    .line 6
    const-string v0, "recycler_state"

    .line 7
    .line 8
    invoke-virtual {p3, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 9
    .line 10
    .line 11
    move-result-object p3

    .line 12
    iput-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->X:Landroid/os/Parcelable;

    .line 13
    .line 14
    :cond_0
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 15
    .line 16
    const v0, 0x7f0d03f5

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
    check-cast p1, Lq8/s8;

    .line 25
    .line 26
    iget-object p2, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 27
    .line 28
    check-cast p2, Landroid/view/ViewGroup;

    .line 29
    .line 30
    iput-object p2, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 31
    .line 32
    iget-object p2, p1, Lq8/s8;->d0:Lq8/A2;

    .line 33
    .line 34
    iget-object p3, p2, Lq8/A2;->b0:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 35
    .line 36
    iput-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->x:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 37
    .line 38
    iget-object p2, p2, Lq8/A2;->c0:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 39
    .line 40
    iput-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->Q:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 41
    .line 42
    iget-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->a0:Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment$a;

    .line 43
    .line 44
    invoke-virtual {p2, p3}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setOnRefreshListener(Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$f;)V

    .line 45
    .line 46
    .line 47
    iget-object p2, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 48
    .line 49
    const p3, 0x7f0a036e

    .line 50
    .line 51
    .line 52
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    iput-object p2, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->h:Landroid/view/View;

    .line 57
    .line 58
    const p3, 0x7f0a0373

    .line 59
    .line 60
    .line 61
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    check-cast p2, Lcom/apple/android/music/common/views/CustomTextView;

    .line 66
    .line 67
    iput-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->T:Lcom/apple/android/music/common/views/CustomTextView;

    .line 68
    .line 69
    iget-object p2, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->h:Landroid/view/View;

    .line 70
    .line 71
    const p3, 0x7f0a0371

    .line 72
    .line 73
    .line 74
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    check-cast p2, Lcom/apple/android/music/common/views/CustomTextView;

    .line 79
    .line 80
    iput-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->U:Lcom/apple/android/music/common/views/CustomTextView;

    .line 81
    .line 82
    iget-object p1, p1, Lq8/s8;->X:Lcom/google/android/material/appbar/AppBarLayout;

    .line 83
    .line 84
    const/16 p2, 0x8

    .line 85
    .line 86
    invoke-virtual {p1, p2}, Lcom/google/android/material/appbar/AppBarLayout;->setVisibility(I)V

    .line 87
    .line 88
    .line 89
    new-instance p1, Li9/c;

    .line 90
    .line 91
    invoke-direct {p1}, Li9/c;-><init>()V

    .line 92
    .line 93
    .line 94
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->H:Li9/c;

    .line 95
    .line 96
    new-instance p1, LZ6/d;

    .line 97
    .line 98
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    iget-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->H:Li9/c;

    .line 103
    .line 104
    const/4 v0, 0x0

    .line 105
    invoke-direct {p1, p2, v0, p3, v0}, LZ6/d;-><init>(Landroid/content/Context;LZ6/f;Lcom/apple/android/music/common/x;Lcom/apple/android/music/common/views/l0;)V

    .line 106
    .line 107
    .line 108
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->L:LZ6/d;

    .line 109
    .line 110
    new-instance p1, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment$b;

    .line 111
    .line 112
    invoke-direct {p1}, Lq8/W2;-><init>()V

    .line 113
    .line 114
    .line 115
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->L:LZ6/d;

    .line 116
    .line 117
    iput-object p1, p2, LZ6/d;->l:Lq8/w0;

    .line 118
    .line 119
    iget-object p1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->impressionLogger:LN8/d;

    .line 120
    .line 121
    iput-object p1, p2, LZ6/d;->m:LN8/d;

    .line 122
    .line 123
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->w1()I

    .line 124
    .line 125
    .line 126
    move-result p1

    .line 127
    new-instance p2, Lcom/apple/android/music/common/layoutmanager/SpaceItemDecorationGridLayoutManager;

    .line 128
    .line 129
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 130
    .line 131
    .line 132
    invoke-direct {p2, p1}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(I)V

    .line 133
    .line 134
    .line 135
    iget-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->x:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 136
    .line 137
    new-instance v2, Lcom/apple/android/music/library/fragments/V;

    .line 138
    .line 139
    invoke-direct {v2, p0}, Lcom/apple/android/music/library/fragments/V;-><init>(Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p3, v2}, Landroidx/recyclerview/widget/RecyclerView;->g(Landroidx/recyclerview/widget/RecyclerView$m;)V

    .line 143
    .line 144
    .line 145
    iget-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->x:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 146
    .line 147
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    if-eqz v2, :cond_1

    .line 152
    .line 153
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    invoke-static {v2}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 158
    .line 159
    .line 160
    move-result v2

    .line 161
    if-eqz v2, :cond_1

    .line 162
    .line 163
    new-instance v2, Lcom/apple/android/music/common/F0;

    .line 164
    .line 165
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 166
    .line 167
    .line 168
    move-result-object v3

    .line 169
    const v4, 0x7f0700e6

    .line 170
    .line 171
    .line 172
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 173
    .line 174
    .line 175
    move-result v3

    .line 176
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 177
    .line 178
    .line 179
    move-result-object v4

    .line 180
    const v5, 0x7f070527

    .line 181
    .line 182
    .line 183
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 184
    .line 185
    .line 186
    move-result v4

    .line 187
    invoke-direct {v2, p1, v3, v4}, Lcom/apple/android/music/common/F0;-><init>(III)V

    .line 188
    .line 189
    .line 190
    goto :goto_0

    .line 191
    :cond_1
    new-instance v2, Lcom/apple/android/music/common/F0;

    .line 192
    .line 193
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 194
    .line 195
    .line 196
    move-result-object v3

    .line 197
    invoke-direct {v2, v3, p1}, Lcom/apple/android/music/common/F0;-><init>(Landroid/content/Context;I)V

    .line 198
    .line 199
    .line 200
    :goto_0
    iput-boolean v1, v2, Lcom/apple/android/music/common/F0;->j:Z

    .line 201
    .line 202
    invoke-virtual {p3, v2}, Landroidx/recyclerview/widget/RecyclerView;->g(Landroidx/recyclerview/widget/RecyclerView$m;)V

    .line 203
    .line 204
    .line 205
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->x:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 206
    .line 207
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 208
    .line 209
    .line 210
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->X:Landroid/os/Parcelable;

    .line 211
    .line 212
    if-eqz p1, :cond_2

    .line 213
    .line 214
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->x:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 215
    .line 216
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 217
    .line 218
    .line 219
    move-result-object p1

    .line 220
    iget-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->X:Landroid/os/Parcelable;

    .line 221
    .line 222
    invoke-virtual {p1, p3}, Landroidx/recyclerview/widget/RecyclerView$n;->v0(Landroid/os/Parcelable;)V

    .line 223
    .line 224
    .line 225
    :cond_2
    new-instance p1, Lh9/d;

    .line 226
    .line 227
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 228
    .line 229
    .line 230
    move-result-object p3

    .line 231
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 232
    .line 233
    .line 234
    move-result-object v2

    .line 235
    invoke-direct {p1, p3, v0, v2, v0}, Lh9/d;-><init>(Landroid/content/Context;Lcom/apple/android/music/common/g;Lcom/apple/android/music/library/model/LibraryState;Lcom/apple/android/music/library2/LibraryViewModel;)V

    .line 236
    .line 237
    .line 238
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->W:Lh9/d;

    .line 239
    .line 240
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isAddMusicToPlaylistMode()Z

    .line 241
    .line 242
    .line 243
    move-result p1

    .line 244
    if-eqz p1, :cond_4

    .line 245
    .line 246
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->W:Lh9/d;

    .line 247
    .line 248
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->getPlaylistSession()LJ9/a;

    .line 249
    .line 250
    .line 251
    move-result-object p3

    .line 252
    if-eqz p3, :cond_3

    .line 253
    .line 254
    iput-object p3, p1, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 255
    .line 256
    goto :goto_1

    .line 257
    :cond_3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 258
    .line 259
    .line 260
    :goto_1
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->W:Lh9/d;

    .line 261
    .line 262
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->getEditPlaylistSessionTrackCount()I

    .line 263
    .line 264
    .line 265
    move-result p3

    .line 266
    iput p3, p1, Lcom/apple/android/music/common/r;->c:I

    .line 267
    .line 268
    :cond_4
    new-instance p1, Lf8/a;

    .line 269
    .line 270
    iget-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->L:LZ6/d;

    .line 271
    .line 272
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->x:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 273
    .line 274
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 275
    .line 276
    .line 277
    move-result-object v0

    .line 278
    iget-object v2, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->W:Lh9/d;

    .line 279
    .line 280
    invoke-direct {p1, p3, v0, v2}, Lf8/a;-><init>(LZ6/d;Landroidx/recyclerview/widget/RecyclerView$n;Lcom/apple/android/music/common/R0;)V

    .line 281
    .line 282
    .line 283
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->V:Lf8/a;

    .line 284
    .line 285
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->x:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 286
    .line 287
    iget-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->L:LZ6/d;

    .line 288
    .line 289
    invoke-virtual {p1, p3}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 290
    .line 291
    .line 292
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->x:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 293
    .line 294
    const/4 p3, 0x1

    .line 295
    invoke-virtual {p1, p3}, Landroidx/recyclerview/widget/RecyclerView;->setPreserveFocusAfterLayout(Z)V

    .line 296
    .line 297
    .line 298
    invoke-virtual {p2, v1}, Landroidx/recyclerview/widget/GridLayoutManager;->w1(Z)V

    .line 299
    .line 300
    .line 301
    new-instance p1, Lcom/apple/android/music/library/fragments/W;

    .line 302
    .line 303
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/library/fragments/W;-><init>(Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;Lcom/apple/android/music/common/layoutmanager/SpaceItemDecorationGridLayoutManager;)V

    .line 304
    .line 305
    .line 306
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->Z:Lcom/apple/android/music/library/fragments/W;

    .line 307
    .line 308
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->L:LZ6/d;

    .line 309
    .line 310
    invoke-virtual {p2, p1}, Landroidx/recyclerview/widget/RecyclerView$f;->t(Landroidx/recyclerview/widget/RecyclerView$h;)V

    .line 311
    .line 312
    .line 313
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->L:LZ6/d;

    .line 314
    .line 315
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->W:Lh9/d;

    .line 316
    .line 317
    invoke-virtual {p1, p2}, LZ6/d;->z(Lcom/apple/android/music/common/R0;)V

    .line 318
    .line 319
    .line 320
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->M:Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;

    .line 321
    .line 322
    invoke-virtual {p1}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->getErrorLayoutVisibleLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 323
    .line 324
    .line 325
    move-result-object p1

    .line 326
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 327
    .line 328
    .line 329
    move-result-object p2

    .line 330
    new-instance p3, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment$2;

    .line 331
    .line 332
    invoke-direct {p3, p0}, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment$2;-><init>(Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;)V

    .line 333
    .line 334
    .line 335
    invoke-virtual {p1, p2, p3}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 336
    .line 337
    .line 338
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->M:Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;

    .line 339
    .line 340
    invoke-virtual {p1}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->getErrorTitleLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 341
    .line 342
    .line 343
    move-result-object p1

    .line 344
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 345
    .line 346
    .line 347
    move-result-object p2

    .line 348
    new-instance p3, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment$3;

    .line 349
    .line 350
    invoke-direct {p3, p0}, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment$3;-><init>(Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;)V

    .line 351
    .line 352
    .line 353
    invoke-virtual {p1, p2, p3}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 354
    .line 355
    .line 356
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->M:Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;

    .line 357
    .line 358
    invoke-virtual {p1}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->getErrorDescriptionLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 359
    .line 360
    .line 361
    move-result-object p1

    .line 362
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 363
    .line 364
    .line 365
    move-result-object p2

    .line 366
    new-instance p3, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment$4;

    .line 367
    .line 368
    invoke-direct {p3, p0}, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment$4;-><init>(Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;)V

    .line 369
    .line 370
    .line 371
    invoke-virtual {p1, p2, p3}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 372
    .line 373
    .line 374
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->M:Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;

    .line 375
    .line 376
    invoke-virtual {p1}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->getRefreshLayoutRefreshingLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 377
    .line 378
    .line 379
    move-result-object p1

    .line 380
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 381
    .line 382
    .line 383
    move-result-object p2

    .line 384
    new-instance p3, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment$5;

    .line 385
    .line 386
    invoke-direct {p3, p0}, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment$5;-><init>(Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;)V

    .line 387
    .line 388
    .line 389
    invoke-virtual {p1, p2, p3}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 390
    .line 391
    .line 392
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->M:Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;

    .line 393
    .line 394
    invoke-virtual {p1}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->getPayloadLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 395
    .line 396
    .line 397
    move-result-object p1

    .line 398
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 399
    .line 400
    .line 401
    move-result-object p2

    .line 402
    new-instance p3, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment$6;

    .line 403
    .line 404
    invoke-direct {p3, p0}, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment$6;-><init>(Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;)V

    .line 405
    .line 406
    .line 407
    invoke-virtual {p1, p2, p3}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 408
    .line 409
    .line 410
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->M:Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;

    .line 411
    .line 412
    invoke-virtual {p1}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->createView()V

    .line 413
    .line 414
    .line 415
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 416
    .line 417
    .line 418
    move-result-object p1

    .line 419
    invoke-virtual {p1}, Lcom/apple/android/music/library2/LibraryViewModel;->getLibraryStateLiveResult()Landroidx/lifecycle/H;

    .line 420
    .line 421
    .line 422
    move-result-object p1

    .line 423
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 424
    .line 425
    .line 426
    move-result-object p2

    .line 427
    new-instance p3, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment$7;

    .line 428
    .line 429
    invoke-direct {p3, p0}, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment$7;-><init>(Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;)V

    .line 430
    .line 431
    .line 432
    invoke-virtual {p1, p2, p3}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 433
    .line 434
    .line 435
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 436
    .line 437
    return-object p0
.end method

.method public final onDestroy()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->M:Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;

    .line 3
    .line 4
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->a0:Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment$a;

    .line 5
    .line 6
    invoke-super {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->onDestroy()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onDestroyView()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->x:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->x:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$n;->w0()Landroid/os/Parcelable;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->Y:Landroid/os/Parcelable;

    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    iput-boolean v0, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->y:Z

    .line 25
    .line 26
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->Q:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setOnRefreshListener(Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$f;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->L:LZ6/d;

    .line 35
    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    iget-object v2, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->Z:Lcom/apple/android/music/library/fragments/W;

    .line 39
    .line 40
    if-eqz v2, :cond_2

    .line 41
    .line 42
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/RecyclerView$f;->v(Landroidx/recyclerview/widget/RecyclerView$h;)V

    .line 43
    .line 44
    .line 45
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->L:LZ6/d;

    .line 46
    .line 47
    if-eqz v0, :cond_3

    .line 48
    .line 49
    iput-object v1, v0, LZ6/d;->n:Ll7/b;

    .line 50
    .line 51
    iput-object v1, v0, LZ6/d;->d:LZ6/f;

    .line 52
    .line 53
    iput-object v1, v0, LZ6/d;->k:Lcom/apple/android/music/common/R0;

    .line 54
    .line 55
    iput-object v1, v0, LZ6/d;->e:Lcom/apple/android/music/common/x;

    .line 56
    .line 57
    iput-object v1, v0, LZ6/d;->f:Lf8/g;

    .line 58
    .line 59
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->V:Lf8/a;

    .line 60
    .line 61
    if-eqz v0, :cond_4

    .line 62
    .line 63
    iput-object v1, v0, Lf8/a;->a:Landroidx/recyclerview/widget/RecyclerView$n;

    .line 64
    .line 65
    iput-object v1, v0, Lf8/a;->b:LZ6/f;

    .line 66
    .line 67
    iput-object v1, v0, Lf8/a;->c:LZ6/d;

    .line 68
    .line 69
    :cond_4
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->x:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 70
    .line 71
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->H:Li9/c;

    .line 72
    .line 73
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->L:LZ6/d;

    .line 74
    .line 75
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->Q:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 76
    .line 77
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->T:Lcom/apple/android/music/common/views/CustomTextView;

    .line 78
    .line 79
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->U:Lcom/apple/android/music/common/views/CustomTextView;

    .line 80
    .line 81
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->V:Lf8/a;

    .line 82
    .line 83
    iput-object v1, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->h:Landroid/view/View;

    .line 84
    .line 85
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->W:Lh9/d;

    .line 86
    .line 87
    iput-object v1, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 88
    .line 89
    invoke-super {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->onDestroyView()V

    .line 90
    .line 91
    .line 92
    return-void
.end method

.method public final onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .locals 5

    .line 1
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x7f0a06cc

    .line 6
    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, v2}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->setIsShowLibrarySectionEditMode(Z)V

    .line 12
    .line 13
    .line 14
    return v2

    .line 15
    :cond_0
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const v1, 0x7f0a083b

    .line 20
    .line 21
    .line 22
    if-ne v0, v1, :cond_4

    .line 23
    .line 24
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-eqz v0, :cond_3

    .line 29
    .line 30
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    const-wide/16 v3, -0x1

    .line 58
    .line 59
    invoke-virtual {p1, v0, v3, v4}, Lcom/apple/android/music/library2/LibraryViewModel;->createNewPlaylist(Landroid/content/Context;J)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    sget-object p1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 67
    .line 68
    sget-object v0, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->SELECT:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 69
    .line 70
    const-string v1, "NewPlaylist"

    .line 71
    .line 72
    const/4 v3, 0x0

    .line 73
    invoke-static {p0, p1, v0, v1, v3}, Lcom/apple/android/music/metrics/b;->v(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 74
    .line 75
    .line 76
    return v2

    .line 77
    :cond_2
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 78
    .line 79
    .line 80
    move-result p0

    .line 81
    return p0

    .line 82
    :cond_3
    :goto_0
    return v2

    .line 83
    :cond_4
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 84
    .line 85
    .line 86
    move-result p0

    .line 87
    return p0
.end method

.method public final onPause()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/o;->onPause()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->setHasOptionsMenu(Z)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final onPrepareOptionsMenu(Landroid/view/Menu;)V
    .locals 5

    .line 1
    const v0, 0x7f0a06cc

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-static {}, LA/b;->g()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const v2, 0x7f0a083b

    .line 13
    .line 14
    .line 15
    invoke-interface {p1, v2}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const/4 v2, 0x0

    .line 20
    const/4 v3, 0x1

    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    sget-object v4, LQb/a;->a:LQb/a;

    .line 24
    .line 25
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    invoke-static {}, LQb/a;->h()Z

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-eqz v4, :cond_0

    .line 33
    .line 34
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    if-eqz v4, :cond_0

    .line 39
    .line 40
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    check-cast v4, Lcom/apple/android/medialibrary/library/a;

    .line 45
    .line 46
    invoke-virtual {v4}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    if-eqz v4, :cond_0

    .line 51
    .line 52
    move v4, v3

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    move v4, v2

    .line 55
    :goto_0
    invoke-interface {p1, v4}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    .line 56
    .line 57
    .line 58
    :cond_1
    if-eqz v1, :cond_2

    .line 59
    .line 60
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    if-nez p1, :cond_2

    .line 65
    .line 66
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    invoke-static {p0}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 71
    .line 72
    .line 73
    move-result p0

    .line 74
    if-eqz p0, :cond_2

    .line 75
    .line 76
    if-eqz v0, :cond_3

    .line 77
    .line 78
    invoke-interface {v0, v3}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    .line 79
    .line 80
    .line 81
    return-void

    .line 82
    :cond_2
    if-eqz v0, :cond_3

    .line 83
    .line 84
    invoke-interface {v0, v2}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    .line 85
    .line 86
    .line 87
    :cond_3
    return-void
.end method

.method public final onRemoveFromLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->onRemoveFromLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->loadData()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onRemoveOfflineAvailableSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->loadData()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->getOptionsMenuLayout()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->setHasOptionsMenu(Z)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "intent_key_library_downloaded_music"

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 11
    .line 12
    .line 13
    iget-boolean v0, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->y:Z

    .line 14
    .line 15
    const-string v1, "recycler_state"

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->Y:Landroid/os/Parcelable;

    .line 20
    .line 21
    invoke-virtual {p1, v1, p0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->x:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->x:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 36
    .line 37
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->w0()Landroid/os/Parcelable;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-virtual {p1, v1, p0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 46
    .line 47
    .line 48
    :cond_1
    return-void
.end method

.method public final onSetOfflineAvailableSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/SetOfflineAvailableSuccessMLEvent;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->loadData()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final onStart()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/a;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->M:Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->onStart()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->isAddMusicMode()Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->x:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 11
    .line 12
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->getContainerBottomGradientOverlayColor()Landroidx/lifecycle/H;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-static {p1, p2, p0}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a;->a(Landroidx/recyclerview/widget/RecyclerView;Landroidx/lifecycle/C;Landroidx/lifecycle/H;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public final scrollToTop()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->x:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView;->u0(I)V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public final t1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->W:Lh9/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iput-object v1, v0, Lh9/d;->U:Lcom/apple/android/music/library/model/LibraryState;

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->M:Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->onDownloadedLibraryStateChanged()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->loadData()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final w1()I
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 13
    .line 14
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-static {v1}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    const v0, 0x7f0b0078

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getInteger(I)I

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    return p0

    .line 46
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-static {p0}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    const/4 v1, 0x3

    .line 55
    invoke-static {v1, v0, p0}, LW/K;->e(ILandroid/content/Context;Z)I

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    return p0
.end method
