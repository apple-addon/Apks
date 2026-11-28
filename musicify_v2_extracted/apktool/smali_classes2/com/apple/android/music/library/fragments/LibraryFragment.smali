.class public Lcom/apple/android/music/library/fragments/LibraryFragment;
.super Lcom/apple/android/music/library/fragments/LibraryBaseFragment;
.source "MusicApp"

# interfaces
.implements Ld9/h;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/library/fragments/LibraryFragment$c;,
        Lcom/apple/android/music/library/fragments/LibraryFragment$b;,
        Lcom/apple/android/music/library/fragments/LibraryFragment$ReinitializeLibraryUpdateEvent;
    }
.end annotation

.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field public static m0:Ljava/util/ArrayList;


# instance fields
.field public T:Ld9/d;

.field public U:Landroidx/recyclerview/widget/RecyclerView;

.field public V:Lcom/apple/android/music/common/x;

.field public W:Lcom/apple/android/music/common/layoutmanager/SpaceItemDecorationGridLayoutManager;

.field public X:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

.field public Y:Landroidx/viewpager/widget/ViewPager;

.field public Z:Lcom/google/android/material/tabs/TabLayout;

.field public a0:Ld9/f;

.field public b0:Landroidx/recyclerview/widget/p;

.field public c0:Lh9/d;

.field public d0:Lcom/apple/android/music/library/fragments/LibraryFragment$b;

.field public e0:Lcom/apple/android/music/common/views/Loader;

.field public f0:I

.field public g0:Lcom/apple/android/music/common/F0;

.field public h0:Lf8/e;

.field public i0:Landroid/os/Parcelable;

.field public j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

.field public k0:Lcom/apple/android/music/library/fragments/LibraryFragment$a;

.field public l0:Landroid/view/ViewGroup;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static B1(Lcom/apple/android/music/library/fragments/LibraryFragment;Lf9/g;Z)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->T:Ld9/d;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$f;->g()V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->a0:Ld9/f;

    .line 15
    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryFragment;->K1()V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->a0:Ld9/f;

    .line 22
    .line 23
    iget-object p1, p0, Ld9/f;->n:Landroid/util/SparseArray;

    .line 24
    .line 25
    const/4 p2, 0x0

    .line 26
    invoke-virtual {p1, p2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    check-cast p1, Landroidx/fragment/app/o;

    .line 31
    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    iget-object p0, p0, Ld9/f;->n:Landroid/util/SparseArray;

    .line 35
    .line 36
    invoke-virtual {p0, p2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    check-cast p0, Landroidx/fragment/app/o;

    .line 41
    .line 42
    check-cast p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;

    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->loadData()V

    .line 45
    .line 46
    .line 47
    :cond_1
    return-void

    .line 48
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->V:Lcom/apple/android/music/common/x;

    .line 49
    .line 50
    invoke-virtual {v0, p1}, Lcom/apple/android/music/common/x;->c(Lcom/apple/android/music/common/w0;)V

    .line 51
    .line 52
    .line 53
    if-eqz p1, :cond_3

    .line 54
    .line 55
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->W:Lcom/apple/android/music/common/layoutmanager/SpaceItemDecorationGridLayoutManager;

    .line 56
    .line 57
    if-eqz v0, :cond_3

    .line 58
    .line 59
    new-instance v1, Lcom/apple/android/music/library/fragments/LibraryFragment$c;

    .line 60
    .line 61
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryFragment;->E1()I

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    invoke-direct {v1, p1, v2}, Lcom/apple/android/music/library/fragments/LibraryFragment$c;-><init>(Lf9/g;I)V

    .line 66
    .line 67
    .line 68
    iput-object v1, v0, Landroidx/recyclerview/widget/GridLayoutManager;->n0:Landroidx/recyclerview/widget/GridLayoutManager$c;

    .line 69
    .line 70
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->c0:Lh9/d;

    .line 71
    .line 72
    if-eqz v0, :cond_4

    .line 73
    .line 74
    iput-object p1, v0, Lcom/apple/android/music/common/r;->a:LZ6/f;

    .line 75
    .line 76
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 77
    .line 78
    invoke-virtual {v1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    iput-object v1, v0, Lh9/d;->U:Lcom/apple/android/music/library/model/LibraryState;

    .line 83
    .line 84
    :cond_4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 85
    .line 86
    const-string v1, "UpdateData:"

    .line 87
    .line 88
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 92
    .line 93
    invoke-virtual {v1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    const/4 v1, 0x1

    .line 109
    const-string v2, "LF_1"

    .line 110
    .line 111
    invoke-static {v2, v0, v1}, Ldc/c;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 112
    .line 113
    .line 114
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->h0:Lf8/e;

    .line 115
    .line 116
    invoke-virtual {p0, p1, p2}, Lf8/e;->g(LZ6/f;Z)V

    .line 117
    .line 118
    .line 119
    return-void
.end method

.method public static C1(Lcom/apple/android/music/library/fragments/LibraryFragment;Lcom/apple/android/music/common/g;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->V:Lcom/apple/android/music/common/x;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/apple/android/music/common/x;->c(Lcom/apple/android/music/common/w0;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->T:Ld9/d;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ld9/d;->A(LZ6/f;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->T:Ld9/d;

    .line 12
    .line 13
    new-instance v1, Lcom/apple/android/music/library/fragments/I;

    .line 14
    .line 15
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-direct {v1, p0, v2, p1, p1}, Lcom/apple/android/music/library/fragments/I;-><init>(Lcom/apple/android/music/library/fragments/LibraryFragment;Landroid/content/Context;Lcom/apple/android/music/common/g;Lcom/apple/android/music/common/g;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, LZ6/d;->z(Lcom/apple/android/music/common/R0;)V

    .line 23
    .line 24
    .line 25
    new-instance v0, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    const-string v1, "Upsell UpdateData:"

    .line 28
    .line 29
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 33
    .line 34
    invoke-virtual {v1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    const/4 v1, 0x1

    .line 50
    const-string v2, "LF_2"

    .line 51
    .line 52
    invoke-static {v2, v0, v1}, Ldc/c;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 53
    .line 54
    .line 55
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->h0:Lf8/e;

    .line 56
    .line 57
    const/4 v0, 0x0

    .line 58
    invoke-virtual {p0, p1, v0}, Lf8/e;->g(LZ6/f;Z)V

    .line 59
    .line 60
    .line 61
    return-void
.end method


# virtual methods
.method public final D1()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->initializePage()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final E1()I
    .locals 1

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
    move-result-object p0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 13
    .line 14
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    :goto_0
    invoke-static {p0}, Lcom/apple/android/music/utils/f1;->e(Landroid/content/Context;)I

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    return p0
.end method

.method public final F1(Landroid/view/ViewGroup;)V
    .locals 3

    .line 1
    const v0, 0x7f0a06d3

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->U:Landroidx/recyclerview/widget/RecyclerView;

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    const v0, 0x7f0a06d5

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroidx/viewpager/widget/ViewPager;

    .line 26
    .line 27
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->Y:Landroidx/viewpager/widget/ViewPager;

    .line 28
    .line 29
    const v0, 0x7f0a09fb

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    check-cast p1, Lcom/google/android/material/tabs/TabLayout;

    .line 37
    .line 38
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->Z:Lcom/google/android/material/tabs/TabLayout;

    .line 39
    .line 40
    return-void

    .line 41
    :cond_0
    new-instance v0, Lcom/apple/android/music/common/F0;

    .line 42
    .line 43
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryFragment;->E1()I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/common/F0;-><init>(Landroid/content/Context;I)V

    .line 52
    .line 53
    .line 54
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->g0:Lcom/apple/android/music/common/F0;

    .line 55
    .line 56
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->U:Landroidx/recyclerview/widget/RecyclerView;

    .line 57
    .line 58
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getItemDecorationCount()I

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-nez v0, :cond_1

    .line 63
    .line 64
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->U:Landroidx/recyclerview/widget/RecyclerView;

    .line 65
    .line 66
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->g0:Lcom/apple/android/music/common/F0;

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->g(Landroidx/recyclerview/widget/RecyclerView$m;)V

    .line 69
    .line 70
    .line 71
    :cond_1
    const v0, 0x7f0a06da

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    check-cast p1, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 79
    .line 80
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->X:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 81
    .line 82
    if-eqz p1, :cond_2

    .line 83
    .line 84
    new-instance v0, Lcom/apple/android/music/library/fragments/H;

    .line 85
    .line 86
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/fragments/H;-><init>(Lcom/apple/android/music/library/fragments/LibraryFragment;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p1, v0}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setOnRefreshListener(Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$f;)V

    .line 90
    .line 91
    .line 92
    :cond_2
    return-void
.end method

.method public final G1()V
    .locals 8

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_6

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getRecyclerViewVisibleLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->Y:Landroidx/viewpager/widget/ViewPager;

    .line 19
    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->l0:Landroid/view/ViewGroup;

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/fragments/LibraryFragment;->F1(Landroid/view/ViewGroup;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->l0:Landroid/view/ViewGroup;

    .line 31
    .line 32
    if-nez v0, :cond_1

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryFragment;->reload()V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->Y:Landroidx/viewpager/widget/ViewPager;

    .line 39
    .line 40
    if-nez v0, :cond_2

    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryFragment;->reload()V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_2
    new-instance v0, Ld9/f;

    .line 47
    .line 48
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-direct {v0, v1}, Landroidx/fragment/app/P;-><init>(Landroidx/fragment/app/G;)V

    .line 56
    .line 57
    .line 58
    new-instance v1, Landroid/util/SparseArray;

    .line 59
    .line 60
    invoke-direct {v1}, Landroid/util/SparseArray;-><init>()V

    .line 61
    .line 62
    .line 63
    iput-object v1, v0, Ld9/f;->n:Landroid/util/SparseArray;

    .line 64
    .line 65
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->a0:Ld9/f;

    .line 66
    .line 67
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->Y:Landroidx/viewpager/widget/ViewPager;

    .line 68
    .line 69
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->k0:Lcom/apple/android/music/library/fragments/LibraryFragment$a;

    .line 70
    .line 71
    iget-object v0, v0, Landroidx/viewpager/widget/ViewPager;->w0:Ljava/util/ArrayList;

    .line 72
    .line 73
    if-eqz v0, :cond_3

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->Y:Landroidx/viewpager/widget/ViewPager;

    .line 79
    .line 80
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->k0:Lcom/apple/android/music/library/fragments/LibraryFragment$a;

    .line 81
    .line 82
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->b(Landroidx/viewpager/widget/ViewPager$j;)V

    .line 83
    .line 84
    .line 85
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->a0:Ld9/f;

    .line 86
    .line 87
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 88
    .line 89
    invoke-virtual {v1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    invoke-virtual {v0, v1}, Ld9/f;->l(Lcom/apple/android/music/library/model/LibraryState;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->getPlaylistSession()LJ9/a;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    if-eqz v0, :cond_4

    .line 101
    .line 102
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->a0:Ld9/f;

    .line 103
    .line 104
    iget-object v2, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 105
    .line 106
    invoke-virtual {v2}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getPlaylistTrackCount()I

    .line 107
    .line 108
    .line 109
    move-result v2

    .line 110
    iput-object v0, v1, Ld9/f;->l:LJ9/a;

    .line 111
    .line 112
    iput v2, v1, Ld9/f;->m:I

    .line 113
    .line 114
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->Y:Landroidx/viewpager/widget/ViewPager;

    .line 115
    .line 116
    invoke-virtual {v0}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/fragments/LibraryFragment;->I1(I)V

    .line 121
    .line 122
    .line 123
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->Z:Lcom/google/android/material/tabs/TabLayout;

    .line 124
    .line 125
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->Y:Landroidx/viewpager/widget/ViewPager;

    .line 126
    .line 127
    invoke-virtual {v0, v1}, Lcom/google/android/material/tabs/TabLayout;->setupWithViewPager(Landroidx/viewpager/widget/ViewPager;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryFragment;->K1()V

    .line 131
    .line 132
    .line 133
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->Y:Landroidx/viewpager/widget/ViewPager;

    .line 134
    .line 135
    invoke-virtual {v0}, Landroidx/viewpager/widget/ViewPager;->getAdapter()Ly5/a;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->a0:Ld9/f;

    .line 140
    .line 141
    if-eq v0, v1, :cond_5

    .line 142
    .line 143
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->Y:Landroidx/viewpager/widget/ViewPager;

    .line 144
    .line 145
    invoke-virtual {p0, v1}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Ly5/a;)V

    .line 146
    .line 147
    .line 148
    :cond_5
    return-void

    .line 149
    :cond_6
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 150
    .line 151
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getRecyclerViewVisibleLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 156
    .line 157
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    new-instance v0, Li9/c;

    .line 161
    .line 162
    invoke-direct {v0}, Li9/c;-><init>()V

    .line 163
    .line 164
    .line 165
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->V:Lcom/apple/android/music/common/x;

    .line 166
    .line 167
    new-instance v0, Ld9/d;

    .line 168
    .line 169
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 170
    .line 171
    .line 172
    move-result-object v1

    .line 173
    iget-object v2, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->V:Lcom/apple/android/music/common/x;

    .line 174
    .line 175
    const/4 v3, 0x0

    .line 176
    invoke-direct {v0, v1, v3, v2}, Ld9/d;-><init>(Landroid/content/Context;Lcom/apple/android/music/common/g;Lcom/apple/android/music/common/x;)V

    .line 177
    .line 178
    .line 179
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->T:Ld9/d;

    .line 180
    .line 181
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryFragment$b;

    .line 182
    .line 183
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 184
    .line 185
    invoke-virtual {v1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getHeaderLinkTextLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    invoke-virtual {v1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    check-cast v1, Ljava/lang/String;

    .line 194
    .line 195
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/library/fragments/LibraryFragment$b;-><init>(Lcom/apple/android/music/library/fragments/LibraryFragment;Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->d0:Lcom/apple/android/music/library/fragments/LibraryFragment$b;

    .line 199
    .line 200
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->T:Ld9/d;

    .line 201
    .line 202
    iput-object v0, v1, LZ6/d;->l:Lq8/w0;

    .line 203
    .line 204
    new-instance v0, Lh9/d;

    .line 205
    .line 206
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 207
    .line 208
    .line 209
    move-result-object v1

    .line 210
    iget-object v2, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 211
    .line 212
    invoke-virtual {v2}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 213
    .line 214
    .line 215
    move-result-object v2

    .line 216
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 217
    .line 218
    .line 219
    move-result-object v4

    .line 220
    const-string v5, "owner"

    .line 221
    .line 222
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {v4}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 226
    .line 227
    .line 228
    move-result-object v5

    .line 229
    invoke-virtual {v4}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 230
    .line 231
    .line 232
    move-result-object v6

    .line 233
    invoke-virtual {v4}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 234
    .line 235
    .line 236
    move-result-object v4

    .line 237
    const-string v7, "factory"

    .line 238
    .line 239
    invoke-static {v6, v7, v5, v6, v4}, LC3/k;->c(Landroidx/lifecycle/e0$c;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 240
    .line 241
    .line 242
    move-result-object v4

    .line 243
    const-class v5, Lcom/apple/android/music/library2/LibraryViewModel;

    .line 244
    .line 245
    invoke-static {v5}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 246
    .line 247
    .line 248
    move-result-object v5

    .line 249
    invoke-interface {v5}, Lvi/d;->h()Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v6

    .line 253
    if-eqz v6, :cond_a

    .line 254
    .line 255
    const-string v7, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 256
    .line 257
    invoke-virtual {v7, v6}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v6

    .line 261
    invoke-virtual {v4, v6, v5}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 262
    .line 263
    .line 264
    move-result-object v4

    .line 265
    check-cast v4, Lcom/apple/android/music/library2/LibraryViewModel;

    .line 266
    .line 267
    invoke-direct {v0, v1, v3, v2, v4}, Lh9/d;-><init>(Landroid/content/Context;Lcom/apple/android/music/common/g;Lcom/apple/android/music/library/model/LibraryState;Lcom/apple/android/music/library2/LibraryViewModel;)V

    .line 268
    .line 269
    .line 270
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->c0:Lh9/d;

    .line 271
    .line 272
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isAddMusicToPlaylistMode()Z

    .line 273
    .line 274
    .line 275
    move-result v0

    .line 276
    if-eqz v0, :cond_8

    .line 277
    .line 278
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->c0:Lh9/d;

    .line 279
    .line 280
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 281
    .line 282
    invoke-virtual {v1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getPlaylistTrackCount()I

    .line 283
    .line 284
    .line 285
    move-result v1

    .line 286
    iput v1, v0, Lcom/apple/android/music/common/r;->c:I

    .line 287
    .line 288
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->c0:Lh9/d;

    .line 289
    .line 290
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->getPlaylistSession()LJ9/a;

    .line 291
    .line 292
    .line 293
    move-result-object v1

    .line 294
    if-eqz v1, :cond_7

    .line 295
    .line 296
    iput-object v1, v0, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 297
    .line 298
    goto :goto_1

    .line 299
    :cond_7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 300
    .line 301
    .line 302
    :cond_8
    :goto_1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->T:Ld9/d;

    .line 303
    .line 304
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->c0:Lh9/d;

    .line 305
    .line 306
    invoke-virtual {v0, v1}, LZ6/d;->z(Lcom/apple/android/music/common/R0;)V

    .line 307
    .line 308
    .line 309
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->T:Ld9/d;

    .line 310
    .line 311
    iput-object p0, v0, Ld9/d;->t:Ld9/h;

    .line 312
    .line 313
    new-instance v0, Lcom/apple/android/music/common/layoutmanager/SpaceItemDecorationGridLayoutManager;

    .line 314
    .line 315
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 316
    .line 317
    .line 318
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryFragment;->E1()I

    .line 319
    .line 320
    .line 321
    move-result v1

    .line 322
    invoke-direct {v0, v1}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(I)V

    .line 323
    .line 324
    .line 325
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->W:Lcom/apple/android/music/common/layoutmanager/SpaceItemDecorationGridLayoutManager;

    .line 326
    .line 327
    new-instance v1, Lf8/e;

    .line 328
    .line 329
    iget-object v2, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->T:Ld9/d;

    .line 330
    .line 331
    iget-object v3, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->c0:Lh9/d;

    .line 332
    .line 333
    invoke-direct {v1, v2, v0, v3}, Lf8/e;-><init>(LZ6/d;Lcom/apple/android/music/common/layoutmanager/SpaceItemDecorationGridLayoutManager;Lcom/apple/android/music/common/R0;)V

    .line 334
    .line 335
    .line 336
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->h0:Lf8/e;

    .line 337
    .line 338
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->U:Landroidx/recyclerview/widget/RecyclerView;

    .line 339
    .line 340
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->W:Lcom/apple/android/music/common/layoutmanager/SpaceItemDecorationGridLayoutManager;

    .line 341
    .line 342
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 343
    .line 344
    .line 345
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->T:Ld9/d;

    .line 346
    .line 347
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->h0:Lf8/e;

    .line 348
    .line 349
    iput-object v1, v0, LZ6/d;->f:Lf8/g;

    .line 350
    .line 351
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->U:Landroidx/recyclerview/widget/RecyclerView;

    .line 352
    .line 353
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 354
    .line 355
    .line 356
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->i0:Landroid/os/Parcelable;

    .line 357
    .line 358
    if-eqz v0, :cond_9

    .line 359
    .line 360
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->U:Landroidx/recyclerview/widget/RecyclerView;

    .line 361
    .line 362
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 363
    .line 364
    .line 365
    move-result-object v0

    .line 366
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->i0:Landroid/os/Parcelable;

    .line 367
    .line 368
    invoke-virtual {v0, p0}, Landroidx/recyclerview/widget/RecyclerView$n;->v0(Landroid/os/Parcelable;)V

    .line 369
    .line 370
    .line 371
    return-void

    .line 372
    :cond_9
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->U:Landroidx/recyclerview/widget/RecyclerView;

    .line 373
    .line 374
    iget p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->f0:I

    .line 375
    .line 376
    invoke-virtual {v0, p0}, Landroidx/recyclerview/widget/RecyclerView;->q0(I)V

    .line 377
    .line 378
    .line 379
    return-void

    .line 380
    :cond_a
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 381
    .line 382
    const-string v0, "Local and anonymous classes can not be ViewModels"

    .line 383
    .line 384
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 385
    .line 386
    .line 387
    throw p0
.end method

.method public final H1()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getRecyclerViewVisibleLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    new-instance v0, LQ7/h;

    .line 13
    .line 14
    new-instance v1, Li9/c;

    .line 15
    .line 16
    invoke-direct {v1}, Li9/c;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-direct {v0}, Lcom/apple/android/music/common/x;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object v1, v0, LQ7/h;->c:Li9/c;

    .line 23
    .line 24
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->V:Lcom/apple/android/music/common/x;

    .line 25
    .line 26
    new-instance v0, Ld9/d;

    .line 27
    .line 28
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    iget-object v2, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->V:Lcom/apple/android/music/common/x;

    .line 33
    .line 34
    const/4 v3, 0x0

    .line 35
    invoke-direct {v0, v1, v3, v2}, Ld9/d;-><init>(Landroid/content/Context;Lcom/apple/android/music/common/g;Lcom/apple/android/music/common/x;)V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->T:Ld9/d;

    .line 39
    .line 40
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 41
    .line 42
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getMainDataSourceMutableLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    if-eqz v0, :cond_0

    .line 51
    .line 52
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 53
    .line 54
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getMainDataSourceMutableLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Lcom/apple/android/music/library/LibraryPrimaryViewModel$f;

    .line 63
    .line 64
    iget-object v0, v0, Lcom/apple/android/music/library/LibraryPrimaryViewModel$f;->b:Lcom/apple/android/music/common/w0;

    .line 65
    .line 66
    check-cast v0, Lf9/g;

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_0
    move-object v0, v3

    .line 70
    :goto_0
    if-eqz v0, :cond_1

    .line 71
    .line 72
    iget-object v1, v0, Lf9/g;->f:Lcom/apple/android/music/common/w0;

    .line 73
    .line 74
    invoke-virtual {v1}, Lcom/apple/android/music/common/w0;->isEnabled()Z

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    if-nez v1, :cond_1

    .line 79
    .line 80
    new-instance v1, Lcom/apple/android/music/common/layoutmanager/SpaceItemDecorationGridLayoutManager;

    .line 81
    .line 82
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 83
    .line 84
    .line 85
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryFragment;->E1()I

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    invoke-direct {v1, v2}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(I)V

    .line 90
    .line 91
    .line 92
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->W:Lcom/apple/android/music/common/layoutmanager/SpaceItemDecorationGridLayoutManager;

    .line 93
    .line 94
    new-instance v2, Lcom/apple/android/music/library/fragments/LibraryFragment$c;

    .line 95
    .line 96
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryFragment;->E1()I

    .line 97
    .line 98
    .line 99
    move-result v4

    .line 100
    invoke-direct {v2, v0, v4}, Lcom/apple/android/music/library/fragments/LibraryFragment$c;-><init>(Lf9/g;I)V

    .line 101
    .line 102
    .line 103
    iput-object v2, v1, Landroidx/recyclerview/widget/GridLayoutManager;->n0:Landroidx/recyclerview/widget/GridLayoutManager$c;

    .line 104
    .line 105
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->U:Landroidx/recyclerview/widget/RecyclerView;

    .line 106
    .line 107
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->W:Lcom/apple/android/music/common/layoutmanager/SpaceItemDecorationGridLayoutManager;

    .line 108
    .line 109
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 110
    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->U:Landroidx/recyclerview/widget/RecyclerView;

    .line 114
    .line 115
    new-instance v1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 116
    .line 117
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 118
    .line 119
    .line 120
    const/4 v2, 0x1

    .line 121
    invoke-direct {v1, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 125
    .line 126
    .line 127
    :goto_1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->U:Landroidx/recyclerview/widget/RecyclerView;

    .line 128
    .line 129
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->T:Ld9/d;

    .line 130
    .line 131
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 132
    .line 133
    .line 134
    new-instance v0, Lf8/e;

    .line 135
    .line 136
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->T:Ld9/d;

    .line 137
    .line 138
    iget-object v2, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->W:Lcom/apple/android/music/common/layoutmanager/SpaceItemDecorationGridLayoutManager;

    .line 139
    .line 140
    invoke-direct {v0, v1, v2, v3}, Lf8/e;-><init>(LZ6/d;Lcom/apple/android/music/common/layoutmanager/SpaceItemDecorationGridLayoutManager;Lcom/apple/android/music/common/R0;)V

    .line 141
    .line 142
    .line 143
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->h0:Lf8/e;

    .line 144
    .line 145
    return-void
.end method

.method public final I1(I)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    iget-object v2, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->a0:Ld9/f;

    .line 4
    .line 5
    invoke-virtual {v2}, Ld9/f;->c()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-ge v1, v2, :cond_2

    .line 10
    .line 11
    iget-object v2, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->a0:Ld9/f;

    .line 12
    .line 13
    iget-object v2, v2, Ld9/f;->n:Landroid/util/SparseArray;

    .line 14
    .line 15
    invoke-virtual {v2, v1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Landroidx/fragment/app/o;

    .line 20
    .line 21
    if-eqz v2, :cond_1

    .line 22
    .line 23
    if-ne v1, p1, :cond_0

    .line 24
    .line 25
    const/4 v3, 0x1

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    move v3, v0

    .line 28
    :goto_1
    invoke-virtual {v2, v3}, Landroidx/fragment/app/o;->setHasOptionsMenu(Z)V

    .line 29
    .line 30
    .line 31
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    return-void
.end method

.method public final J1()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->U:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    instance-of v1, v0, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 12
    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    check-cast v0, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 16
    .line 17
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$n;->J()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    const/4 v2, 0x1

    .line 22
    const/4 v3, 0x0

    .line 23
    invoke-virtual {v0, v3, v1, v2, v3}, Landroidx/recyclerview/widget/LinearLayoutManager;->h1(IIZZ)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    const/4 v0, -0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-static {v0}, Landroidx/recyclerview/widget/RecyclerView$n;->V(Landroid/view/View;)I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    :goto_0
    iput v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->f0:I

    .line 36
    .line 37
    :cond_1
    return-void
.end method

.method public final K1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->a0:Ld9/f;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getHeaderSourceMutableLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->a0:Ld9/f;

    .line 18
    .line 19
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 20
    .line 21
    invoke-virtual {v1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getHeaderSourceMutableLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Lcom/apple/android/music/library/LibraryPrimaryViewModel$f;

    .line 30
    .line 31
    iget-object v1, v1, Lcom/apple/android/music/library/LibraryPrimaryViewModel$f;->b:Lcom/apple/android/music/common/w0;

    .line 32
    .line 33
    iput-object v1, v0, Ld9/f;->i:Lcom/apple/android/music/common/w0;

    .line 34
    .line 35
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->a0:Ld9/f;

    .line 36
    .line 37
    monitor-enter p0

    .line 38
    :try_start_0
    iget-object v0, p0, Ly5/a;->b:Landroid/database/DataSetObserver;

    .line 39
    .line 40
    if-eqz v0, :cond_0

    .line 41
    .line 42
    invoke-virtual {v0}, Landroid/database/DataSetObserver;->onChanged()V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :catchall_0
    move-exception v0

    .line 47
    goto :goto_1

    .line 48
    :cond_0
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    iget-object p0, p0, Ly5/a;->a:Landroid/database/DataSetObservable;

    .line 50
    .line 51
    invoke-virtual {p0}, Landroid/database/DataSetObservable;->notifyChanged()V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 56
    throw v0

    .line 57
    :cond_1
    return-void
.end method

.method public final L0(Landroidx/recyclerview/widget/RecyclerView$D;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->b0:Landroidx/recyclerview/widget/p;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/p;->t(Landroidx/recyclerview/widget/RecyclerView$D;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final L1()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->U:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->y0()V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    const-string v1, "Editmode:"

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 14
    .line 15
    invoke-virtual {v1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const-string v1, "LF_EditMode"

    .line 27
    .line 28
    const/4 v2, 0x1

    .line 29
    invoke-static {v1, v0, v2}, Ldc/c;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->c0:Lh9/d;

    .line 33
    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 37
    .line 38
    invoke-virtual {v1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    iput-object v1, v0, Lh9/d;->U:Lcom/apple/android/music/library/model/LibraryState;

    .line 43
    .line 44
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->T:Ld9/d;

    .line 45
    .line 46
    if-eqz v0, :cond_2

    .line 47
    .line 48
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 49
    .line 50
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    sget-object v1, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 55
    .line 56
    if-ne p0, v1, :cond_1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    const/4 v2, 0x0

    .line 60
    :goto_0
    invoke-virtual {v0, v2}, Ld9/d;->B(Z)V

    .line 61
    .line 62
    .line 63
    :cond_2
    return-void
.end method

.method public final getCallback()Lcom/apple/android/music/common/I0$b;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return-object p0
.end method

.method public final getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getEditPlaylistSessionTrackCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getPlaylistTrackCount()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getMetricPage()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object p0, Lcom/apple/android/music/figarometrics/events/Event$PageType;->Library:Lcom/apple/android/music/figarometrics/events/Event$PageType;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    sget-object v0, Lcom/apple/android/music/figarometrics/events/Event$PageContext;->LibraryMenuSelection:Lcom/apple/android/music/figarometrics/events/Event$PageContext;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return-object p0

    .line 20
    :cond_1
    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string p0, "_"

    .line 33
    .line 34
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    sget-object p0, Lcom/apple/android/music/figarometrics/events/Event$PageContext;->LibraryMenuSelection:Lcom/apple/android/music/figarometrics/events/Event$PageContext;

    .line 38
    .line 39
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0
.end method

.method public final getMetricPageContext()Ljava/lang/String;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/figarometrics/events/Event$PageContext;->Library:Lcom/apple/android/music/figarometrics/events/Event$PageContext;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getMetricPageDetails()Ljava/util/HashMap;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move-object p0, v1

    .line 24
    :goto_0
    if-eqz p0, :cond_1

    .line 25
    .line 26
    sget-object p0, LQb/a;->a:LQb/a;

    .line 27
    .line 28
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    invoke-static {}, LQb/a;->j()Z

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const/4 p0, 0x0

    .line 37
    :goto_1
    if-eqz p0, :cond_2

    .line 38
    .line 39
    return-object v1

    .line 40
    :cond_2
    new-instance p0, Ljava/util/HashMap;

    .line 41
    .line 42
    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    .line 43
    .line 44
    .line 45
    sget-object v0, Lcom/apple/android/music/figarometrics/events/Event$PageDetails;->upsell:Lcom/apple/android/music/figarometrics/events/Event$PageDetails;

    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    const-string v1, "name"

    .line 52
    .line 53
    invoke-virtual {p0, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    return-object p0
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/figarometrics/events/Event$PageContext;->LibraryMenuSelection:Lcom/apple/android/music/figarometrics/events/Event$PageContext;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getMetricPageType()Ljava/lang/String;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/figarometrics/events/Event$PageType;->Library:Lcom/apple/android/music/figarometrics/events/Event$PageType;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->U:Landroidx/recyclerview/widget/RecyclerView;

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
    sget-object p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->m0:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object p0
.end method

.method public final initUI()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->initUI()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onActivityCreated(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onActivityCreated(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    const-string v0, "recycler_state"

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->i0:Landroid/os/Parcelable;

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->U:Landroidx/recyclerview/widget/RecyclerView;

    .line 16
    .line 17
    iget p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->f0:I

    .line 18
    .line 19
    invoke-virtual {p1, p0}, Landroidx/recyclerview/widget/RecyclerView;->q0(I)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final onAddToLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->refreshRecentlyAddedOnly()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onBackPressed()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 7

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    sget-object p1, Lcom/apple/android/music/library/fragments/LibraryFragment;->m0:Ljava/util/ArrayList;

    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    new-instance p1, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object p1, Lcom/apple/android/music/library/fragments/LibraryFragment;->m0:Ljava/util/ArrayList;

    .line 14
    .line 15
    new-instance v0, Lh8/a;

    .line 16
    .line 17
    const v1, 0x7f0a00d2

    .line 18
    .line 19
    .line 20
    const v2, 0x7f0a063b

    .line 21
    .line 22
    .line 23
    const v3, 0x7f0a063c

    .line 24
    .line 25
    .line 26
    invoke-direct {v0, v2, v3, v1}, Lh8/a;-><init>(III)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    :cond_0
    invoke-interface {p0}, Landroidx/lifecycle/g0;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-interface {p0}, Landroidx/lifecycle/q;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-interface {p0}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    const-string v2, "store"

    .line 45
    .line 46
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    const-string v2, "factory"

    .line 50
    .line 51
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    const-string v3, "defaultCreationExtras"

    .line 55
    .line 56
    invoke-static {v1, v3, p1, v0, v1}, LB3/b;->b(Ls3/a;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    const-class v0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 61
    .line 62
    invoke-static {v0}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-interface {v0}, Lvi/d;->h()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    const-string v3, "Local and anonymous classes can not be ViewModels"

    .line 71
    .line 72
    if-eqz v1, :cond_3

    .line 73
    .line 74
    const-string v4, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 75
    .line 76
    invoke-virtual {v4, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-virtual {p1, v1, v0}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    check-cast p1, Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 85
    .line 86
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 87
    .line 88
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    const-string v1, "owner"

    .line 93
    .line 94
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v0}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 98
    .line 99
    .line 100
    move-result-object v5

    .line 101
    invoke-virtual {v0}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 102
    .line 103
    .line 104
    move-result-object v6

    .line 105
    invoke-virtual {v0}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-static {v6, v2, v5, v6, v0}, LC3/k;->c(Landroidx/lifecycle/e0$c;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    const-class v5, Lcom/apple/android/music/library/model/LibraryViewModel;

    .line 114
    .line 115
    invoke-static {v5}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 116
    .line 117
    .line 118
    move-result-object v5

    .line 119
    invoke-interface {v5}, Lvi/d;->h()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v6

    .line 123
    if-eqz v6, :cond_2

    .line 124
    .line 125
    invoke-virtual {v4, v6}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v6

    .line 129
    invoke-virtual {v0, v6, v5}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    check-cast v0, Lcom/apple/android/music/library/model/LibraryViewModel;

    .line 134
    .line 135
    invoke-virtual {p1, v0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->setLibraryViewModel(Lcom/apple/android/music/library/model/LibraryViewModel;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {p1}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    invoke-virtual {p1}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    invoke-virtual {p1}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    invoke-static {v1, v2, v0, v1, p1}, LC3/k;->c(Landroidx/lifecycle/e0$c;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    const-class v0, Lcom/apple/android/music/common/ActivityViewModel;

    .line 162
    .line 163
    invoke-static {v0}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    invoke-interface {v0}, Lvi/d;->h()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    if-eqz v1, :cond_1

    .line 172
    .line 173
    invoke-virtual {v4, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    invoke-virtual {p1, v1, v0}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    check-cast p1, Lcom/apple/android/music/common/ActivityViewModel;

    .line 182
    .line 183
    iput-object p1, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->a:Lcom/apple/android/music/common/ActivityViewModel;

    .line 184
    .line 185
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 186
    .line 187
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 188
    .line 189
    .line 190
    move-result-object p0

    .line 191
    invoke-virtual {p1, p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->parseArguments(Landroid/os/Bundle;)V

    .line 192
    .line 193
    .line 194
    return-void

    .line 195
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 196
    .line 197
    invoke-direct {p0, v3}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 198
    .line 199
    .line 200
    throw p0

    .line 201
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 202
    .line 203
    invoke-direct {p0, v3}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    throw p0

    .line 207
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 208
    .line 209
    invoke-direct {p0, v3}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    throw p0
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    move-object p2, p1

    .line 6
    check-cast p2, Landroid/view/ViewGroup;

    .line 7
    .line 8
    iput-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->l0:Landroid/view/ViewGroup;

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    if-eqz p2, :cond_0

    .line 15
    .line 16
    const-string p2, "downloaded_music"

    .line 17
    .line 18
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->pushPlayActivityFeatureName(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const-string p2, "library"

    .line 23
    .line 24
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->setPlayActivityFeatureName(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->l0:Landroid/view/ViewGroup;

    .line 28
    .line 29
    invoke-virtual {p0, p2}, Lcom/apple/android/music/library/fragments/LibraryFragment;->F1(Landroid/view/ViewGroup;)V

    .line 30
    .line 31
    .line 32
    const p2, 0x7f0a06d1

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    check-cast p2, Lcom/apple/android/music/common/views/Loader;

    .line 40
    .line 41
    iput-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->e0:Lcom/apple/android/music/common/views/Loader;

    .line 42
    .line 43
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 44
    .line 45
    .line 46
    move-result-object p3

    .line 47
    const v0, 0x7f060031

    .line 48
    .line 49
    .line 50
    invoke-virtual {p3, v0}, Landroid/content/res/Resources;->getColor(I)I

    .line 51
    .line 52
    .line 53
    move-result p3

    .line 54
    invoke-virtual {p2, p3}, Lcom/apple/android/music/common/views/Loader;->setPrimaryColor(I)V

    .line 55
    .line 56
    .line 57
    new-instance p2, Lcom/apple/android/music/library/fragments/LibraryFragment$a;

    .line 58
    .line 59
    move-object p3, p1

    .line 60
    check-cast p3, Landroid/view/ViewGroup;

    .line 61
    .line 62
    invoke-direct {p2, p0, p3}, Lcom/apple/android/music/library/fragments/LibraryFragment$a;-><init>(Lcom/apple/android/music/library/fragments/LibraryFragment;Landroid/view/ViewGroup;)V

    .line 63
    .line 64
    .line 65
    iput-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->k0:Lcom/apple/android/music/library/fragments/LibraryFragment$a;

    .line 66
    .line 67
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 68
    .line 69
    invoke-virtual {p2}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCanViewLibraryLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 74
    .line 75
    .line 76
    move-result-object p3

    .line 77
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryFragment$2;

    .line 78
    .line 79
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/fragments/LibraryFragment$2;-><init>(Lcom/apple/android/music/library/fragments/LibraryFragment;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p2, p3, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 83
    .line 84
    .line 85
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 86
    .line 87
    invoke-virtual {p2}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getMainDataSourceMutableLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 92
    .line 93
    .line 94
    move-result-object p3

    .line 95
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryFragment$3;

    .line 96
    .line 97
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/fragments/LibraryFragment$3;-><init>(Lcom/apple/android/music/library/fragments/LibraryFragment;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p2, p3, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 101
    .line 102
    .line 103
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 104
    .line 105
    invoke-virtual {p2}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getShouldFinishAppLiveData()Lcom/apple/android/music/viewmodel/DisposableEventObservable;

    .line 106
    .line 107
    .line 108
    move-result-object p2

    .line 109
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 110
    .line 111
    .line 112
    move-result-object p3

    .line 113
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryFragment$4;

    .line 114
    .line 115
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/fragments/LibraryFragment$4;-><init>(Lcom/apple/android/music/library/fragments/LibraryFragment;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p2, p3, v0}, Lcom/apple/android/music/viewmodel/DisposableEventObservable;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 119
    .line 120
    .line 121
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 122
    .line 123
    invoke-virtual {p2}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getHeaderSourceMutableLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 124
    .line 125
    .line 126
    move-result-object p2

    .line 127
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 128
    .line 129
    .line 130
    move-result-object p3

    .line 131
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryFragment$5;

    .line 132
    .line 133
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/fragments/LibraryFragment$5;-><init>(Lcom/apple/android/music/library/fragments/LibraryFragment;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {p2, p3, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 137
    .line 138
    .line 139
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 140
    .line 141
    invoke-virtual {p2}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getRefreshLayoutEnabledLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 142
    .line 143
    .line 144
    move-result-object p2

    .line 145
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 146
    .line 147
    .line 148
    move-result-object p3

    .line 149
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryFragment$6;

    .line 150
    .line 151
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/fragments/LibraryFragment$6;-><init>(Lcom/apple/android/music/library/fragments/LibraryFragment;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {p2, p3, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 155
    .line 156
    .line 157
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 158
    .line 159
    invoke-virtual {p2}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getViewPagerTabsColorLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 160
    .line 161
    .line 162
    move-result-object p2

    .line 163
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 164
    .line 165
    .line 166
    move-result-object p3

    .line 167
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryFragment$7;

    .line 168
    .line 169
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/fragments/LibraryFragment$7;-><init>(Lcom/apple/android/music/library/fragments/LibraryFragment;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {p2, p3, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 173
    .line 174
    .line 175
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 176
    .line 177
    invoke-virtual {p2}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getIndexForLeftRightSpacingLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 178
    .line 179
    .line 180
    move-result-object p2

    .line 181
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 182
    .line 183
    .line 184
    move-result-object p3

    .line 185
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryFragment$8;

    .line 186
    .line 187
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/fragments/LibraryFragment$8;-><init>(Lcom/apple/android/music/library/fragments/LibraryFragment;)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {p2, p3, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 191
    .line 192
    .line 193
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 194
    .line 195
    invoke-virtual {p2}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getRefreshLayoutIsRefreshingMutableLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 196
    .line 197
    .line 198
    move-result-object p2

    .line 199
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 200
    .line 201
    .line 202
    move-result-object p3

    .line 203
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryFragment$9;

    .line 204
    .line 205
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/fragments/LibraryFragment$9;-><init>(Lcom/apple/android/music/library/fragments/LibraryFragment;)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {p2, p3, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 209
    .line 210
    .line 211
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 212
    .line 213
    invoke-virtual {p2}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getProgressLoaderLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 214
    .line 215
    .line 216
    move-result-object p2

    .line 217
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 218
    .line 219
    .line 220
    move-result-object p3

    .line 221
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryFragment$10;

    .line 222
    .line 223
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/fragments/LibraryFragment$10;-><init>(Lcom/apple/android/music/library/fragments/LibraryFragment;)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {p2, p3, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 227
    .line 228
    .line 229
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 230
    .line 231
    invoke-virtual {p2}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getRecyclerViewVisibleLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 232
    .line 233
    .line 234
    move-result-object p2

    .line 235
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 236
    .line 237
    .line 238
    move-result-object p3

    .line 239
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryFragment$11;

    .line 240
    .line 241
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/fragments/LibraryFragment$11;-><init>(Lcom/apple/android/music/library/fragments/LibraryFragment;)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {p2, p3, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 245
    .line 246
    .line 247
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 248
    .line 249
    invoke-virtual {p2}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getRefreshLayoutEnabledLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 250
    .line 251
    .line 252
    move-result-object p2

    .line 253
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 254
    .line 255
    .line 256
    move-result-object p3

    .line 257
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryFragment$12;

    .line 258
    .line 259
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/fragments/LibraryFragment$12;-><init>(Lcom/apple/android/music/library/fragments/LibraryFragment;)V

    .line 260
    .line 261
    .line 262
    invoke-virtual {p2, p3, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 263
    .line 264
    .line 265
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 266
    .line 267
    invoke-virtual {p2}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getHeaderLinkTextLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 268
    .line 269
    .line 270
    move-result-object p2

    .line 271
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 272
    .line 273
    .line 274
    move-result-object p3

    .line 275
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryFragment$13;

    .line 276
    .line 277
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/fragments/LibraryFragment$13;-><init>(Lcom/apple/android/music/library/fragments/LibraryFragment;)V

    .line 278
    .line 279
    .line 280
    invoke-virtual {p2, p3, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 281
    .line 282
    .line 283
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 284
    .line 285
    invoke-virtual {p2}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getOfflineBannerVisible()Landroidx/lifecycle/MutableLiveData;

    .line 286
    .line 287
    .line 288
    move-result-object p2

    .line 289
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 290
    .line 291
    .line 292
    move-result-object p3

    .line 293
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryFragment$14;

    .line 294
    .line 295
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/fragments/LibraryFragment$14;-><init>(Lcom/apple/android/music/library/fragments/LibraryFragment;)V

    .line 296
    .line 297
    .line 298
    invoke-virtual {p2, p3, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 299
    .line 300
    .line 301
    iget-object p2, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

    .line 302
    .line 303
    new-instance p3, Lcom/apple/android/music/library/fragments/LibraryFragment$15;

    .line 304
    .line 305
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 306
    .line 307
    .line 308
    move-result-object v0

    .line 309
    invoke-direct {p3, p0, v0}, Lcom/apple/android/music/library/fragments/LibraryFragment$15;-><init>(Lcom/apple/android/music/library/fragments/LibraryFragment;Landroidx/lifecycle/C;)V

    .line 310
    .line 311
    .line 312
    const/16 v0, 0x3c

    .line 313
    .line 314
    invoke-interface {p2, v0, p3}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 315
    .line 316
    .line 317
    const/4 p2, 0x0

    .line 318
    invoke-virtual {p0, p2}, Landroidx/fragment/app/o;->setRetainInstance(Z)V

    .line 319
    .line 320
    .line 321
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 322
    .line 323
    .line 324
    move-result-object p2

    .line 325
    invoke-virtual {p2}, Lcom/apple/android/music/library2/LibraryViewModel;->getLibraryStateLiveResult()Landroidx/lifecycle/H;

    .line 326
    .line 327
    .line 328
    move-result-object p2

    .line 329
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 330
    .line 331
    .line 332
    move-result-object p3

    .line 333
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryFragment$16;

    .line 334
    .line 335
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/fragments/LibraryFragment$16;-><init>(Lcom/apple/android/music/library/fragments/LibraryFragment;)V

    .line 336
    .line 337
    .line 338
    invoke-virtual {p2, p3, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 339
    .line 340
    .line 341
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->b0:Landroidx/recyclerview/widget/p;

    .line 342
    .line 343
    if-eqz p2, :cond_1

    .line 344
    .line 345
    const/4 p3, 0x0

    .line 346
    invoke-virtual {p2, p3}, Landroidx/recyclerview/widget/p;->i(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 347
    .line 348
    .line 349
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryFragment;->L1()V

    .line 350
    .line 351
    .line 352
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 353
    .line 354
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->hideEditModeState()V

    .line 355
    .line 356
    .line 357
    return-object p1
.end method

.method public final onDestroyView()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryFragment;->J1()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onRemoveFromLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V
    .locals 2

    .line 1
    iget v0, p1, LE9/b;->c:I

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    if-eq v0, v1, :cond_1

    .line 5
    .line 6
    const/4 v1, 0x4

    .line 7
    if-eq v0, v1, :cond_1

    .line 8
    .line 9
    const/16 v1, 0x1e

    .line 10
    .line 11
    if-eq v0, v1, :cond_1

    .line 12
    .line 13
    const/4 v1, 0x5

    .line 14
    if-ne v0, v1, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    return-void

    .line 18
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryFragment;->J1()V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->onRemoveFromLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final onRemoveOfflineAvailableSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryFragment;->J1()V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    const-string v0, "LF_RemoveOffline"

    .line 6
    .line 7
    const-string v1, "RemoveOfflineAvailableSuccessMLEvent:"

    .line 8
    .line 9
    invoke-static {v0, v1, p1}, Ldc/c;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    invoke-virtual {p1, v0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->setForceRequeryRecentlyDownloads(Z)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    new-instance v0, LF6/f;

    .line 29
    .line 30
    const/4 v1, 0x2

    .line 31
    invoke-direct {v0, p0, v1}, LF6/f;-><init>(Ljava/lang/Object;I)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method

.method public final onResume()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->areMusicVideosAllowed()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    iget-boolean v1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->areMusicVideosAllowed:Z

    .line 13
    .line 14
    if-eq v0, v1, :cond_0

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->areMusicVideosAllowed()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    iput-boolean v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->areMusicVideosAllowed:Z

    .line 25
    .line 26
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->refresh()V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->U:Landroidx/recyclerview/widget/RecyclerView;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->U:Landroidx/recyclerview/widget/RecyclerView;

    .line 21
    .line 22
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->w0()Landroid/os/Parcelable;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    const-string v0, "recycler_state"

    .line 31
    .line 32
    invoke-virtual {p1, v0, p0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    return-void
.end method

.method public final onSetOfflineAvailableSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/SetOfflineAvailableSuccessMLEvent;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryFragment;->J1()V

    .line 2
    .line 3
    .line 4
    const-string v0, "SetOfflineAvailableSuccessMLEvent:"

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const-string v2, "LF_AddOffline"

    .line 8
    .line 9
    invoke-static {v2, v0, v1}, Ldc/c;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->onSetOfflineAvailableSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/SetOfflineAvailableSuccessMLEvent;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final onSignInSuccessful()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onSignInSuccessful()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryFragment;->initUI()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onStart()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->l0:Landroid/view/ViewGroup;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/fragments/LibraryFragment;->F1(Landroid/view/ViewGroup;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final onStop()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->onStop()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryFragment;->J1()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final reload()V
    .locals 4

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/a;->reload()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 7
    .line 8
    .line 9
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
    iget-object v1, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    const v3, 0x7f0d03f9

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v3, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryFragment;->D1()V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final scrollToTop()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->a0:Ld9/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, v0, Ld9/f;->j:Lcom/apple/android/music/common/fragment/a;

    .line 6
    .line 7
    if-eqz p0, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->scrollToTop()V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->U:Landroidx/recyclerview/widget/RecyclerView;

    .line 14
    .line 15
    if-eqz p0, :cond_1

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView;->u0(I)V

    .line 19
    .line 20
    .line 21
    :cond_1
    return-void
.end method

.method public final shouldListenToDownloadState()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final t1()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->a0:Ld9/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->j0:Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {v0, p0}, Ld9/f;->l(Lcom/apple/android/music/library/model/LibraryState;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final w1()Ljava/lang/Class;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "Lcom/apple/android/music/library/LibraryPrimaryViewModel;",
            ">;"
        }
    .end annotation

    .line 1
    const-class p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 2
    .line 3
    return-object p0
.end method

.method public final y1()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->y1()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment;->X:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p0, v0}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method
