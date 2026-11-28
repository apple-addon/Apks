.class public Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;
.super Lcom/apple/android/music/library/fragments/g0;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/material/appbar/AppBarLayout$g;
.implements Lia/a$c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$m;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/library/fragments/g0<",
        "Lcom/apple/android/music/library/LibraryDetailsViewModel;",
        ">;",
        "Lcom/google/android/material/appbar/AppBarLayout$g;",
        "Lia/a$c;"
    }
.end annotation


# static fields
.field public static final synthetic w0:I


# instance fields
.field public L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

.field public M:Lcom/apple/android/music/library/FastScroller;

.field public Q:LIa/f;

.field public T:Z

.field public U:LZ6/d;

.field public V:Lh9/c;

.field public W:Lcom/apple/android/music/common/x;

.field public X:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

.field public Y:Lf8/a;

.field public Z:Le9/a;

.field public a0:Landroid/os/Parcelable;

.field public b0:Landroid/os/Parcelable;

.field public c0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$m;

.field public d0:Lcom/apple/android/music/common/views/Loader;

.field public e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

.field public f0:Lcom/apple/android/music/common/banner/ActionBannerViewModel;

.field public g0:LN8/d;

.field public h0:Lcom/google/android/material/appbar/AppBarLayout;

.field public i0:Lcom/apple/android/music/common/views/CustomSearchView;

.field public j0:Landroid/view/View;

.field public k0:Landroidx/constraintlayout/widget/ConstraintLayout;

.field public l0:Landroid/widget/LinearLayout;

.field public m0:LHh/i;

.field public n0:Ljava/lang/String;

.field public o0:Lq8/s8;

.field public final p0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$a;

.field public q0:Z

.field public r0:Z

.field public final s0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$f;

.field public final t0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$j;

.field public final u0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$k;

.field public final v0:Landroidx/lifecycle/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/K<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/library/fragments/g0;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->T:Z

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->m0:LHh/i;

    .line 9
    .line 10
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->n0:Ljava/lang/String;

    .line 11
    .line 12
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 13
    .line 14
    new-instance v1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$a;

    .line 15
    .line 16
    invoke-direct {v1, p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$a;-><init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V

    .line 17
    .line 18
    .line 19
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->p0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$a;

    .line 20
    .line 21
    iput-boolean v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->q0:Z

    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    iput-boolean v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->r0:Z

    .line 25
    .line 26
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$f;

    .line 27
    .line 28
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$f;-><init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->s0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$f;

    .line 32
    .line 33
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$j;

    .line 34
    .line 35
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$j;-><init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->t0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$j;

    .line 39
    .line 40
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$k;

    .line 41
    .line 42
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$k;-><init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V

    .line 43
    .line 44
    .line 45
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->u0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$k;

    .line 46
    .line 47
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$5;

    .line 48
    .line 49
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$5;-><init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V

    .line 50
    .line 51
    .line 52
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->v0:Landroidx/lifecycle/K;

    .line 53
    .line 54
    return-void
.end method


# virtual methods
.method public final B1(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 23
    .line 24
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    :goto_0
    new-instance v1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$c;

    .line 29
    .line 30
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    invoke-virtual {p0, p1, v0, v2}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->G1(ILandroid/content/Context;Z)I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$c;-><init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;I)V

    .line 42
    .line 43
    .line 44
    iget-object v2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 45
    .line 46
    new-instance v3, Lcom/apple/android/music/library/fragments/x;

    .line 47
    .line 48
    invoke-direct {v3, p0}, Lcom/apple/android/music/library/fragments/x;-><init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v2, v3}, Landroidx/recyclerview/widget/RecyclerView;->g(Landroidx/recyclerview/widget/RecyclerView$m;)V

    .line 52
    .line 53
    .line 54
    iget-object v2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 55
    .line 56
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    invoke-virtual {p0, p1, v0, v3}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->G1(ILandroid/content/Context;Z)I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->H1(I)Lcom/apple/android/music/common/F0;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {v2, v0}, Landroidx/recyclerview/widget/RecyclerView;->g(Landroidx/recyclerview/widget/RecyclerView$m;)V

    .line 69
    .line 70
    .line 71
    move-object v0, v1

    .line 72
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->a0:Landroid/os/Parcelable;

    .line 73
    .line 74
    if-eqz v1, :cond_2

    .line 75
    .line 76
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->v0(Landroid/os/Parcelable;)V

    .line 77
    .line 78
    .line 79
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 80
    .line 81
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 82
    .line 83
    .line 84
    new-instance v1, Li9/a;

    .line 85
    .line 86
    invoke-direct {v1}, Lcom/apple/android/music/common/x;-><init>()V

    .line 87
    .line 88
    .line 89
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->W:Lcom/apple/android/music/common/x;

    .line 90
    .line 91
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->D1(Landroidx/recyclerview/widget/GridLayoutManager;I)V

    .line 92
    .line 93
    .line 94
    new-instance p1, Le9/b;

    .line 95
    .line 96
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 97
    .line 98
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isDisableNonOfflineContent()Z

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    invoke-direct {p1, v0}, Le9/b;-><init>(Z)V

    .line 103
    .line 104
    .line 105
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->Z:Le9/a;

    .line 106
    .line 107
    return-void
.end method

.method public final C1(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 10
    .line 11
    new-instance v1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$b;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    invoke-direct {v1, p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$b;-><init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->a0:Landroid/os/Parcelable;

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 27
    .line 28
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->a0:Landroid/os/Parcelable;

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView$n;->v0(Landroid/os/Parcelable;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    new-instance v0, Li9/b;

    .line 38
    .line 39
    invoke-direct {v0}, Li9/b;-><init>()V

    .line 40
    .line 41
    .line 42
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 43
    .line 44
    invoke-virtual {v1}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getDetailTypeSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    sget-object v2, Lcom/apple/android/music/library/model/LibrarySections;->MADEFORYOU:Lcom/apple/android/music/library/model/LibrarySections;

    .line 49
    .line 50
    if-ne v1, v2, :cond_1

    .line 51
    .line 52
    const/4 v1, 0x1

    .line 53
    goto :goto_0

    .line 54
    :cond_1
    const/4 v1, 0x0

    .line 55
    :goto_0
    iput-boolean v1, v0, Li9/b;->e:Z

    .line 56
    .line 57
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->W:Lcom/apple/android/music/common/x;

    .line 58
    .line 59
    new-instance v1, Le9/b;

    .line 60
    .line 61
    iget-object v2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 62
    .line 63
    invoke-virtual {v2}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isDisableNonOfflineContent()Z

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    invoke-direct {v1, v2}, Le9/b;-><init>(Z)V

    .line 68
    .line 69
    .line 70
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->Z:Le9/a;

    .line 71
    .line 72
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 73
    .line 74
    .line 75
    move-result p0

    .line 76
    const v1, 0x7f0d03bf

    .line 77
    .line 78
    .line 79
    if-eqz p0, :cond_2

    .line 80
    .line 81
    move p0, v1

    .line 82
    goto :goto_1

    .line 83
    :cond_2
    const p0, 0x7f0d03be

    .line 84
    .line 85
    .line 86
    :goto_1
    const/4 v2, 0x3

    .line 87
    if-eq p1, v2, :cond_4

    .line 88
    .line 89
    const/4 v2, 0x5

    .line 90
    if-eq p1, v2, :cond_4

    .line 91
    .line 92
    const/4 v1, 0x7

    .line 93
    if-eq p1, v1, :cond_3

    .line 94
    .line 95
    move v1, p0

    .line 96
    goto :goto_2

    .line 97
    :cond_3
    const v1, 0x7f0d03c0

    .line 98
    .line 99
    .line 100
    :cond_4
    :goto_2
    iput v1, v0, Li9/b;->c:I

    .line 101
    .line 102
    return-void
.end method

.method public final D1(Landroidx/recyclerview/widget/GridLayoutManager;I)V
    .locals 1

    .line 1
    const/4 v0, 0x5

    .line 2
    if-eq p2, v0, :cond_1

    .line 3
    .line 4
    const/4 v0, 0x3

    .line 5
    if-eq p2, v0, :cond_1

    .line 6
    .line 7
    const/4 v0, 0x2

    .line 8
    if-eq p2, v0, :cond_1

    .line 9
    .line 10
    const/4 v0, 0x4

    .line 11
    if-eq p2, v0, :cond_1

    .line 12
    .line 13
    const/4 v0, 0x6

    .line 14
    if-ne p2, v0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    return-void

    .line 18
    :cond_1
    :goto_0
    new-instance v0, Lcom/apple/android/music/library/fragments/w;

    .line 19
    .line 20
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/library/fragments/w;-><init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;I)V

    .line 21
    .line 22
    .line 23
    const/4 p0, 0x1

    .line 24
    iput-boolean p0, v0, Landroidx/recyclerview/widget/GridLayoutManager$c;->c:Z

    .line 25
    .line 26
    iput-boolean p0, v0, Landroidx/recyclerview/widget/GridLayoutManager$c;->d:Z

    .line 27
    .line 28
    iput-object v0, p1, Landroidx/recyclerview/widget/GridLayoutManager;->n0:Landroidx/recyclerview/widget/GridLayoutManager$c;

    .line 29
    .line 30
    return-void
.end method

.method public final E1(ILf9/b;)Lh9/c;
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->getPlaylistSession()LJ9/a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 10
    .line 11
    if-nez v1, :cond_2

    .line 12
    .line 13
    const/4 v1, 0x6

    .line 14
    if-eq p1, v1, :cond_1

    .line 15
    .line 16
    const/4 v1, 0x7

    .line 17
    if-ne p1, v1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v1, Lh9/c;

    .line 21
    .line 22
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-direct {v1, v2, p2, v0, p0}, Lh9/c;-><init>(Landroid/content/Context;Lf9/b;LJ9/a;Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V

    .line 27
    .line 28
    .line 29
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 30
    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->Z:Le9/a;

    .line 34
    .line 35
    check-cast v1, Le9/b;

    .line 36
    .line 37
    invoke-interface {v0}, LJ9/a;->C()Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    iput-boolean v2, v1, Le9/b;->e:Z

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    :goto_0
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->F1(ILf9/b;)Lcom/apple/android/music/library/fragments/z;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 49
    .line 50
    :cond_2
    :goto_1
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 51
    .line 52
    invoke-virtual {v1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isAddItemToPlaylistMode()Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    const/4 v2, 0x0

    .line 57
    const-string v3, "intent_key_is_editing_collaboration_playlist"

    .line 58
    .line 59
    const-string v4, "intent_key_fragments_to_pop"

    .line 60
    .line 61
    const-string v5, "intent_key_add_item_to_playlist_in_mode"

    .line 62
    .line 63
    if-eqz v1, :cond_4

    .line 64
    .line 65
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 66
    .line 67
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 68
    .line 69
    .line 70
    move-result-object v6

    .line 71
    const-string v7, "intent_key_add_item_to_playlist"

    .line 72
    .line 73
    invoke-virtual {v6, v7}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 74
    .line 75
    .line 76
    move-result-object v6

    .line 77
    check-cast v6, Lcom/apple/android/music/model/CollectionItemView;

    .line 78
    .line 79
    iput-object v6, v1, Lcom/apple/android/music/common/r;->d:Lcom/apple/android/music/model/CollectionItemView;

    .line 80
    .line 81
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 82
    .line 83
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 84
    .line 85
    .line 86
    move-result-object v6

    .line 87
    invoke-virtual {v6, v5}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 88
    .line 89
    .line 90
    move-result v6

    .line 91
    iput-boolean v6, v1, Lcom/apple/android/music/common/r;->h:Z

    .line 92
    .line 93
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 94
    .line 95
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 96
    .line 97
    .line 98
    move-result-object v6

    .line 99
    invoke-virtual {v6, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 100
    .line 101
    .line 102
    move-result v6

    .line 103
    iput v6, v1, Lcom/apple/android/music/common/r;->y:I

    .line 104
    .line 105
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 106
    .line 107
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 108
    .line 109
    .line 110
    move-result-object v6

    .line 111
    invoke-virtual {v6, v3, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 112
    .line 113
    .line 114
    move-result v6

    .line 115
    iput-boolean v6, v1, Lcom/apple/android/music/common/r;->L:Z

    .line 116
    .line 117
    if-eqz p2, :cond_4

    .line 118
    .line 119
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 120
    .line 121
    iget-object p2, p2, Lf9/b;->k:Lcom/apple/android/music/model/CollectionItemView;

    .line 122
    .line 123
    if-eqz p2, :cond_3

    .line 124
    .line 125
    const/4 p2, 0x1

    .line 126
    goto :goto_2

    .line 127
    :cond_3
    move p2, v2

    .line 128
    :goto_2
    iput-boolean p2, v1, Lh9/c;->a0:Z

    .line 129
    .line 130
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isAddMusicToPlaylistMode()Z

    .line 131
    .line 132
    .line 133
    move-result p2

    .line 134
    if-eqz p2, :cond_6

    .line 135
    .line 136
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 137
    .line 138
    if-eqz v0, :cond_5

    .line 139
    .line 140
    iput-object v0, p2, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 141
    .line 142
    goto :goto_3

    .line 143
    :cond_5
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 144
    .line 145
    .line 146
    :goto_3
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 147
    .line 148
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 149
    .line 150
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPlaylistTrackCount()I

    .line 151
    .line 152
    .line 153
    move-result v0

    .line 154
    iput v0, p2, Lcom/apple/android/music/common/r;->c:I

    .line 155
    .line 156
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 157
    .line 158
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    invoke-virtual {v0, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 163
    .line 164
    .line 165
    move-result v0

    .line 166
    iput v0, p2, Lcom/apple/android/music/common/r;->y:I

    .line 167
    .line 168
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 169
    .line 170
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    invoke-virtual {v0, v3, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 175
    .line 176
    .line 177
    move-result v0

    .line 178
    iput-boolean v0, p2, Lcom/apple/android/music/common/r;->L:Z

    .line 179
    .line 180
    :cond_6
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 181
    .line 182
    iput p1, p2, Lh9/c;->V:I

    .line 183
    .line 184
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    invoke-virtual {p1, v5}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 189
    .line 190
    .line 191
    move-result p1

    .line 192
    iput-boolean p1, p2, Lcom/apple/android/music/common/r;->h:Z

    .line 193
    .line 194
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 195
    .line 196
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 197
    .line 198
    .line 199
    move-result p2

    .line 200
    iput-boolean p2, p1, Lh9/c;->W:Z

    .line 201
    .line 202
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 203
    .line 204
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 205
    .line 206
    .line 207
    move-result p2

    .line 208
    iput-boolean p2, p1, Lh9/c;->Z:Z

    .line 209
    .line 210
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 211
    .line 212
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 213
    .line 214
    invoke-virtual {p2}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getDetailTypeSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 215
    .line 216
    .line 217
    move-result-object p2

    .line 218
    iput-object p2, p1, Lh9/c;->b0:Lcom/apple/android/music/library/model/LibrarySections;

    .line 219
    .line 220
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 221
    .line 222
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 223
    .line 224
    invoke-virtual {p2}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getFilterByEntity()LF9/a;

    .line 225
    .line 226
    .line 227
    move-result-object p2

    .line 228
    iput-object p2, p1, Lcom/apple/android/music/common/r;->x:LF9/a;

    .line 229
    .line 230
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 231
    .line 232
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 233
    .line 234
    invoke-virtual {p2}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isTopLibrarySection()Z

    .line 235
    .line 236
    .line 237
    move-result p2

    .line 238
    iput-boolean p2, p1, Lh9/c;->c0:Z

    .line 239
    .line 240
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 241
    .line 242
    return-object p0
.end method

.method public final F1(ILf9/b;)Lcom/apple/android/music/library/fragments/z;
    .locals 6

    .line 1
    new-instance v0, Lcom/apple/android/music/library/fragments/z;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->getPlaylistSession()LJ9/a;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    move-object v4, p0

    .line 12
    move v5, p1

    .line 13
    move-object v2, p2

    .line 14
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/library/fragments/z;-><init>(Landroid/content/Context;Lf9/b;LJ9/a;Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;I)V

    .line 15
    .line 16
    .line 17
    iput v5, v0, Lh9/c;->V:I

    .line 18
    .line 19
    invoke-virtual {v4}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    iput-boolean p0, v0, Lh9/c;->W:Z

    .line 24
    .line 25
    invoke-virtual {v4}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    iput-boolean p0, v0, Lh9/c;->Z:Z

    .line 30
    .line 31
    iget-object p0, v4, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getDetailTypeSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    iput-object p0, v0, Lh9/c;->b0:Lcom/apple/android/music/library/model/LibrarySections;

    .line 38
    .line 39
    return-object v0
.end method

.method public final G1(ILandroid/content/Context;Z)I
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
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const p1, 0x7f0b0078

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getInteger(I)I

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    return p0

    .line 29
    :cond_0
    invoke-static {p1, p2, p3}, LW/K;->e(ILandroid/content/Context;Z)I

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    return p0
.end method

.method public final H1(I)Lcom/apple/android/music/common/F0;
    .locals 3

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
    move-result-object v0

    .line 11
    invoke-static {v0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    new-instance v0, Lcom/apple/android/music/common/F0;

    .line 18
    .line 19
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    const v2, 0x7f0700e6

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    const v2, 0x7f070527

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    invoke-direct {v0, p1, v1, p0}, Lcom/apple/android/music/common/F0;-><init>(III)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    new-instance v0, Lcom/apple/android/music/common/F0;

    .line 46
    .line 47
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/common/F0;-><init>(Landroid/content/Context;I)V

    .line 52
    .line 53
    .line 54
    :goto_0
    const/4 p0, 0x0

    .line 55
    iput-boolean p0, v0, Lcom/apple/android/music/common/F0;->j:Z

    .line 56
    .line 57
    return-object v0
.end method

.method public final I1(I)V
    .locals 4

    .line 1
    new-instance v0, Li9/a;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isAddMusicToPlaylistMode()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-direct {v0}, Lcom/apple/android/music/common/x;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-boolean v1, v0, Li9/a;->e:Z

    .line 11
    .line 12
    const v1, 0x7f0d03b8

    .line 13
    .line 14
    .line 15
    iput v1, v0, Li9/a;->c:I

    .line 16
    .line 17
    const v1, 0x7f0d03dc

    .line 18
    .line 19
    .line 20
    iput v1, v0, Li9/a;->d:I

    .line 21
    .line 22
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->W:Lcom/apple/android/music/common/x;

    .line 23
    .line 24
    new-instance v0, Lh9/c;

    .line 25
    .line 26
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    const/4 v2, 0x0

    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->getPlaylistSession()LJ9/a;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-direct {v0, v1, v2, v3, p0}, Lh9/c;-><init>(Landroid/content/Context;Lf9/b;LJ9/a;Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 39
    .line 40
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 41
    .line 42
    invoke-virtual {v1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPlaybackFilterContentType()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    iput v1, v0, Lh9/c;->V:I

    .line 47
    .line 48
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 49
    .line 50
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 51
    .line 52
    invoke-virtual {v1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPlaybackFilterId()J

    .line 53
    .line 54
    .line 55
    move-result-wide v1

    .line 56
    iput-wide v1, v0, Lh9/c;->U:J

    .line 57
    .line 58
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 59
    .line 60
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    iput-boolean v1, v0, Lh9/c;->W:Z

    .line 65
    .line 66
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    iput-boolean v1, v0, Lh9/c;->Z:Z

    .line 73
    .line 74
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 75
    .line 76
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 77
    .line 78
    invoke-virtual {v1}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getDetailTypeSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    iput-object v1, v0, Lh9/c;->b0:Lcom/apple/android/music/library/model/LibrarySections;

    .line 83
    .line 84
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 85
    .line 86
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getLibrarySearchAdamId()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    const/4 v1, 0x1

    .line 91
    if-eqz v0, :cond_0

    .line 92
    .line 93
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 94
    .line 95
    .line 96
    move-result v2

    .line 97
    if-nez v2, :cond_0

    .line 98
    .line 99
    const-string v2, "0"

    .line 100
    .line 101
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-nez v0, :cond_0

    .line 106
    .line 107
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 108
    .line 109
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isAddMusicToPlaylistMode()Z

    .line 110
    .line 111
    .line 112
    move-result v2

    .line 113
    xor-int/2addr v2, v1

    .line 114
    iput-boolean v2, v0, Lh9/c;->T:Z

    .line 115
    .line 116
    :cond_0
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$d;

    .line 117
    .line 118
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 119
    .line 120
    .line 121
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 122
    .line 123
    .line 124
    move-result v2

    .line 125
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    invoke-virtual {p0, p1, v3, v2}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->G1(ILandroid/content/Context;Z)I

    .line 130
    .line 131
    .line 132
    move-result v2

    .line 133
    invoke-direct {v0, p0, v2}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$d;-><init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;I)V

    .line 134
    .line 135
    .line 136
    new-instance v2, Lcom/apple/android/music/library/fragments/v;

    .line 137
    .line 138
    invoke-direct {v2, p0, p1}, Lcom/apple/android/music/library/fragments/v;-><init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;I)V

    .line 139
    .line 140
    .line 141
    iput-boolean v1, v2, Landroidx/recyclerview/widget/GridLayoutManager$c;->c:Z

    .line 142
    .line 143
    iput-boolean v1, v2, Landroidx/recyclerview/widget/GridLayoutManager$c;->d:Z

    .line 144
    .line 145
    iput-object v2, v0, Landroidx/recyclerview/widget/GridLayoutManager;->n0:Landroidx/recyclerview/widget/GridLayoutManager$c;

    .line 146
    .line 147
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 148
    .line 149
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 150
    .line 151
    .line 152
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$e;

    .line 153
    .line 154
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$e;-><init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V

    .line 155
    .line 156
    .line 157
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->Z:Le9/a;

    .line 158
    .line 159
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isAddMusicToPlaylistMode()Z

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    if-eqz v0, :cond_2

    .line 164
    .line 165
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 166
    .line 167
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->getPlaylistSession()LJ9/a;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    if-eqz v1, :cond_1

    .line 172
    .line 173
    iput-object v1, v0, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 174
    .line 175
    goto :goto_0

    .line 176
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 177
    .line 178
    .line 179
    goto :goto_0

    .line 180
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 181
    .line 182
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 183
    .line 184
    .line 185
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 186
    .line 187
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->getPlaylistSession()LJ9/a;

    .line 188
    .line 189
    .line 190
    move-result-object v1

    .line 191
    if-eqz v1, :cond_3

    .line 192
    .line 193
    iput-object v1, v0, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 194
    .line 195
    goto :goto_1

    .line 196
    :cond_3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 197
    .line 198
    .line 199
    :goto_1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 200
    .line 201
    new-instance v1, Lcom/apple/android/music/library/fragments/x;

    .line 202
    .line 203
    invoke-direct {v1, p0}, Lcom/apple/android/music/library/fragments/x;-><init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->g(Landroidx/recyclerview/widget/RecyclerView$m;)V

    .line 207
    .line 208
    .line 209
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 210
    .line 211
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 212
    .line 213
    .line 214
    move-result v1

    .line 215
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 216
    .line 217
    .line 218
    move-result-object v2

    .line 219
    invoke-virtual {p0, p1, v2, v1}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->G1(ILandroid/content/Context;Z)I

    .line 220
    .line 221
    .line 222
    move-result p1

    .line 223
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->H1(I)Lcom/apple/android/music/common/F0;

    .line 224
    .line 225
    .line 226
    move-result-object p0

    .line 227
    invoke-virtual {v0, p0}, Landroidx/recyclerview/widget/RecyclerView;->g(Landroidx/recyclerview/widget/RecyclerView$m;)V

    .line 228
    .line 229
    .line 230
    return-void
.end method

.method public final J1(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 2
    .line 3
    new-instance v1, Lcom/apple/android/music/library/fragments/A;

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    invoke-direct {v1, p0}, Lcom/apple/android/music/library/fragments/A;-><init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 12
    .line 13
    .line 14
    new-instance v0, Li9/b;

    .line 15
    .line 16
    invoke-direct {v0}, Li9/b;-><init>()V

    .line 17
    .line 18
    .line 19
    const v1, 0x7f0d03dc

    .line 20
    .line 21
    .line 22
    iput v1, v0, Li9/b;->d:I

    .line 23
    .line 24
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->W:Lcom/apple/android/music/common/x;

    .line 25
    .line 26
    new-instance v0, Le9/b;

    .line 27
    .line 28
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 29
    .line 30
    invoke-virtual {v1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isDisableNonOfflineContent()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    invoke-direct {v0, v1}, Le9/b;-><init>(Z)V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->Z:Le9/a;

    .line 38
    .line 39
    const/4 v0, 0x0

    .line 40
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->F1(ILf9/b;)Lcom/apple/android/music/library/fragments/z;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    const/16 v1, 0x1a

    .line 45
    .line 46
    if-eq p1, v1, :cond_0

    .line 47
    .line 48
    const/16 v1, 0x1b

    .line 49
    .line 50
    if-ne p1, v1, :cond_1

    .line 51
    .line 52
    :cond_0
    const/4 p1, 0x1

    .line 53
    iput-boolean p1, v0, Lh9/c;->Y:Z

    .line 54
    .line 55
    :cond_1
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 56
    .line 57
    return-void
.end method

.method public final K1(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isFavoritedArtist()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    const-string v1, "contextualAction"

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 31
    .line 32
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getDetailPageArtist()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-static {p1, v0, v1}, Lcom/apple/android/music/metrics/b;->S(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->unfavoriteArtist()V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 46
    .line 47
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getDetailPageArtist()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-static {p1, v0, v1}, Lcom/apple/android/music/metrics/b;->A(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 55
    .line 56
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->favoriteArtist()V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_2
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    invoke-static {p0}, Lcom/apple/android/music/common/r;->u0(Landroid/app/Activity;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public final L1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->onNetworkChange()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->Z:Le9/a;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    instance-of v1, v0, Le9/b;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    check-cast v0, Le9/b;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 17
    .line 18
    invoke-virtual {v1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isDisableNonOfflineContent()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    iput-boolean v1, v0, Le9/b;->b:Z

    .line 23
    .line 24
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->U:LZ6/d;

    .line 25
    .line 26
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView$f;->g()V

    .line 27
    .line 28
    .line 29
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->canLoadContent()Z

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    xor-int/lit8 p0, p0, 0x1

    .line 36
    .line 37
    invoke-virtual {v0, p0}, Lq8/s8;->t0(Z)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final M1()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isFragmentFinishing()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPageContentType()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v1, 0x1

    .line 17
    if-ne v0, v1, :cond_1

    .line 18
    .line 19
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->c0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$m;

    .line 26
    .line 27
    if-nez v1, :cond_1

    .line 28
    .line 29
    new-instance v1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$m;

    .line 30
    .line 31
    invoke-direct {v1, p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$m;-><init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V

    .line 32
    .line 33
    .line 34
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->c0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$m;

    .line 35
    .line 36
    invoke-virtual {v0, v1}, LJ4/B;->Y(Lz3/F$c;)V

    .line 37
    .line 38
    .line 39
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->c0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$m;

    .line 40
    .line 41
    invoke-virtual {v0}, LJ4/B;->i0()Lz3/y;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v1, v2}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$m;->onMediaMetadataChanged(Lz3/y;)V

    .line 46
    .line 47
    .line 48
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->c0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$m;

    .line 49
    .line 50
    const/4 v1, 0x4

    .line 51
    filled-new-array {v1}, [I

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-static {v1}, Lcom/apple/android/music/player/f1;->c([I)Lz3/F$b;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$m;->onEvents(Lz3/F;Lz3/F$b;)V

    .line 60
    .line 61
    .line 62
    :cond_1
    :goto_0
    return-void
.end method

.method public final N1()Z
    .locals 4

    .line 1
    sget-object v0, Lja/Y;->O:Ljava/lang/Boolean;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    sget-object v0, Lja/Y;->a:Lja/Y;

    .line 11
    .line 12
    monitor-enter v0

    .line 13
    :try_start_0
    sget-object v1, Lja/Y;->O:Ljava/lang/Boolean;

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 18
    .line 19
    .line 20
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    monitor-exit v0

    .line 22
    move v0, v1

    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception p0

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :try_start_1
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    sget-object v2, Lja/Y;->w:LO2/e$a;

    .line 31
    .line 32
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 33
    .line 34
    invoke-virtual {v1, v2, v3}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Ljava/lang/Boolean;

    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    sput-object v1, Lja/Y;->O:Ljava/lang/Boolean;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 45
    .line 46
    monitor-exit v0

    .line 47
    move v0, v2

    .line 48
    :goto_0
    if-nez v0, :cond_2

    .line 49
    .line 50
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 51
    .line 52
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPageContentType()I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    const/4 v1, 0x1

    .line 57
    if-ne v0, v1, :cond_2

    .line 58
    .line 59
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    if-nez p0, :cond_2

    .line 64
    .line 65
    return v1

    .line 66
    :cond_2
    const/4 p0, 0x0

    .line 67
    return p0

    .line 68
    :goto_1
    monitor-exit v0

    .line 69
    throw p0
.end method

.method public final O1()V
    .locals 3

    .line 1
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->c0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$m;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, LJ4/B;->i0()Lz3/y;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v1, v2}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$m;->onMediaMetadataChanged(Lz3/y;)V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->c0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$m;

    .line 19
    .line 20
    const/4 v1, 0x4

    .line 21
    filled-new-array {v1}, [I

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-static {v1}, Lcom/apple/android/music/player/f1;->c([I)Lz3/F$b;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$m;->onEvents(Lz3/F;Lz3/F$b;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->M1()V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final P1(ILf9/b;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 2
    .line 3
    invoke-virtual {v0, p2}, Lh9/c;->A0(Lf9/b;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getLibrarySearchAdamId()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x1

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-nez v2, :cond_0

    .line 20
    .line 21
    const-string v2, "0"

    .line 22
    .line 23
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isAddMusicToPlaylistMode()Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    xor-int/2addr v2, v1

    .line 36
    iput-boolean v2, v0, Lh9/c;->T:Z

    .line 37
    .line 38
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isAddMusicToPlaylistMode()Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_2

    .line 43
    .line 44
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->U:LZ6/d;

    .line 45
    .line 46
    iput-boolean v1, v0, LZ6/d;->h:Z

    .line 47
    .line 48
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 49
    .line 50
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->getPlaylistSession()LJ9/a;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    if-eqz v1, :cond_1

    .line 55
    .line 56
    iput-object v1, v0, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    :cond_2
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->U:LZ6/d;

    .line 63
    .line 64
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 65
    .line 66
    invoke-virtual {v0, v1}, LZ6/d;->z(Lcom/apple/android/music/common/R0;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->R1(ILf9/b;)V

    .line 70
    .line 71
    .line 72
    return-void
.end method

.method public final Q1(Lf9/b;JLjava/lang/String;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 2
    .line 3
    iput-wide p2, v0, Lh9/c;->U:J

    .line 4
    .line 5
    if-eqz p4, :cond_0

    .line 6
    .line 7
    invoke-virtual {p4}, Ljava/lang/String;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    const-string p2, "0"

    .line 14
    .line 15
    invoke-virtual {p2, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    if-nez p2, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isAddMusicToPlaylistMode()Z

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    xor-int/lit8 p2, p2, 0x1

    .line 26
    .line 27
    iput-boolean p2, v0, Lh9/c;->T:Z

    .line 28
    .line 29
    :cond_0
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 30
    .line 31
    invoke-virtual {p0, p5, p1}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->R1(ILf9/b;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final R1(ILf9/b;)V
    .locals 4

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->E1(ILf9/b;)Lh9/c;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isAddMusicToPlaylistMode()Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->Z:Le9/a;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x1

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    move v3, v2

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move v3, v1

    .line 17
    :goto_0
    and-int/2addr p1, v3

    .line 18
    if-eqz p1, :cond_2

    .line 19
    .line 20
    instance-of p1, v0, Le9/b;

    .line 21
    .line 22
    if-eqz p1, :cond_2

    .line 23
    .line 24
    check-cast v0, Le9/b;

    .line 25
    .line 26
    iget-object p1, p2, Lf9/b;->k:Lcom/apple/android/music/model/CollectionItemView;

    .line 27
    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    move p1, v2

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move p1, v1

    .line 33
    :goto_1
    iput-boolean p1, v0, Le9/b;->c:Z

    .line 34
    .line 35
    :cond_2
    if-eqz p2, :cond_5

    .line 36
    .line 37
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->U:LZ6/d;

    .line 38
    .line 39
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 40
    .line 41
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getDetailTypeSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    sget-object v0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$i;->a:[I

    .line 49
    .line 50
    iget-object v3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 51
    .line 52
    invoke-virtual {v3}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getDetailTypeSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    aget v0, v0, v3

    .line 61
    .line 62
    if-eq v0, v2, :cond_3

    .line 63
    .line 64
    const/4 v3, 0x2

    .line 65
    if-eq v0, v3, :cond_3

    .line 66
    .line 67
    const/4 v3, 0x3

    .line 68
    if-eq v0, v3, :cond_3

    .line 69
    .line 70
    const/4 v3, 0x4

    .line 71
    if-eq v0, v3, :cond_4

    .line 72
    .line 73
    move v2, v1

    .line 74
    goto :goto_2

    .line 75
    :cond_3
    const/4 v2, -0x1

    .line 76
    :cond_4
    :goto_2
    iput v2, p1, LZ6/d;->j:I

    .line 77
    .line 78
    :cond_5
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->U:LZ6/d;

    .line 79
    .line 80
    invoke-virtual {p1, p2}, LZ6/d;->A(LZ6/f;)V

    .line 81
    .line 82
    .line 83
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 84
    .line 85
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->S()V

    .line 86
    .line 87
    .line 88
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->U:LZ6/d;

    .line 89
    .line 90
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->Z:Le9/a;

    .line 91
    .line 92
    iput-object v0, p1, LZ6/d;->l:Lq8/w0;

    .line 93
    .line 94
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->O1()V

    .line 95
    .line 96
    .line 97
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->Y:Lf8/a;

    .line 98
    .line 99
    invoke-virtual {p0, p2, v1}, Lf8/a;->g(LZ6/f;Z)V

    .line 100
    .line 101
    .line 102
    return-void
.end method

.method public final dismissKeyboard()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isAdded()Z

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Landroid/app/Activity;->getCurrentFocus()Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object v0, v1

    .line 21
    :goto_0
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->dismissKeyboard()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isAdded()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-virtual {p0}, Landroid/app/Activity;->getCurrentFocus()Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    :cond_1
    instance-of p0, v1, Landroidx/appcompat/widget/SearchView$SearchAutoComplete;

    .line 48
    .line 49
    if-eqz p0, :cond_2

    .line 50
    .line 51
    invoke-virtual {v1}, Landroid/view/View;->clearFocus()V

    .line 52
    .line 53
    .line 54
    :cond_2
    return-void
.end method

.method public final getEditPlaylistSessionTrackCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPlaylistTrackCount()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getMetricImpressionLogger()LN8/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->g0:LN8/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPage()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->getMetricPageType()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, "_"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->getMetricPageId()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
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
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPageTitle()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const-string v1, "content"

    .line 13
    .line 14
    invoke-virtual {v0, v1, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isArtistDetailPage()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getLibrarySearchAdamId()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getMetricPageId()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getMetricPageId()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0

    .line 31
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getLibrarySearchAdamId()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_2

    .line 44
    .line 45
    const-string v1, "0"

    .line 46
    .line 47
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-nez v1, :cond_2

    .line 52
    .line 53
    return-object v0

    .line 54
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 55
    .line 56
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPageTitle()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    return-object p0
.end method

.method public final getMetricPageType()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isArtistDetailPage()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/figarometrics/events/Event$PageType;->Artist:Lcom/apple/android/music/figarometrics/events/Event$PageType;

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getDetailTypeSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    sget-object v0, Lcom/apple/android/music/library/model/LibrarySections;->PLAYLISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 23
    .line 24
    if-ne p0, v0, :cond_1

    .line 25
    .line 26
    sget-object p0, Lcom/apple/android/music/figarometrics/events/Event$PageType;->SeeAll:Lcom/apple/android/music/figarometrics/events/Event$PageType;

    .line 27
    .line 28
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0

    .line 33
    :cond_1
    sget-object p0, Lcom/apple/android/music/figarometrics/events/Event$PageType;->Library:Lcom/apple/android/music/figarometrics/events/Event$PageType;

    .line 34
    .line 35
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0
.end method

.method public final getRefUrl()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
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
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->loadData()V

    .line 6
    .line 7
    .line 8
    :cond_0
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
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->a0:Landroid/os/Parcelable;

    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final onAddToLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->loadData()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 4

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
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    sget-object p1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 16
    .line 17
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 26
    .line 27
    iget-object v2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 28
    .line 29
    invoke-virtual {v2}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPageContentType()I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    invoke-virtual {p0, v2, p1, v3}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->G1(ILandroid/content/Context;Z)I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    invoke-static {v0, v1, p1}, Lcom/apple/android/music/utils/f1;->l(Landroid/content/Context;Landroidx/recyclerview/widget/RecyclerView;I)V

    .line 42
    .line 43
    .line 44
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 45
    .line 46
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    instance-of p1, p1, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 51
    .line 52
    if-eqz p1, :cond_2

    .line 53
    .line 54
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 55
    .line 56
    invoke-virtual {p1}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isShowAlbumsListForContentType()Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-eqz p1, :cond_1

    .line 61
    .line 62
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 63
    .line 64
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    check-cast p1, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 69
    .line 70
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 71
    .line 72
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPageContentType()I

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    new-instance v1, Lcom/apple/android/music/library/fragments/v;

    .line 77
    .line 78
    invoke-direct {v1, p0, v0}, Lcom/apple/android/music/library/fragments/v;-><init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;I)V

    .line 79
    .line 80
    .line 81
    const/4 p0, 0x1

    .line 82
    iput-boolean p0, v1, Landroidx/recyclerview/widget/GridLayoutManager$c;->c:Z

    .line 83
    .line 84
    iput-boolean p0, v1, Landroidx/recyclerview/widget/GridLayoutManager$c;->d:Z

    .line 85
    .line 86
    iput-object v1, p1, Landroidx/recyclerview/widget/GridLayoutManager;->n0:Landroidx/recyclerview/widget/GridLayoutManager$c;

    .line 87
    .line 88
    return-void

    .line 89
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 90
    .line 91
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    check-cast p1, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 96
    .line 97
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 98
    .line 99
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPageContentType()I

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->D1(Landroidx/recyclerview/widget/GridLayoutManager;I)V

    .line 104
    .line 105
    .line 106
    :cond_2
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 5

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/library/fragments/g0;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, LN8/d;

    .line 5
    .line 6
    invoke-direct {p1}, LN8/d;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->g0:LN8/d;

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const-string v0, "owner"

    .line 16
    .line 17
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p1}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {p1}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    const-string v2, "factory"

    .line 33
    .line 34
    invoke-static {v1, v2, v0, v1, p1}, LC3/k;->c(Landroidx/lifecycle/e0$c;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    const-class v0, Lcom/apple/android/music/common/banner/ActionBannerViewModel;

    .line 39
    .line 40
    invoke-static {v0}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-interface {v0}, Lvi/d;->h()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    const-string v2, "Local and anonymous classes can not be ViewModels"

    .line 49
    .line 50
    if-eqz v1, :cond_2

    .line 51
    .line 52
    const-string v3, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 53
    .line 54
    invoke-virtual {v3, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {p1, v1, v0}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    check-cast p1, Lcom/apple/android/music/common/banner/ActionBannerViewModel;

    .line 63
    .line 64
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->f0:Lcom/apple/android/music/common/banner/ActionBannerViewModel;

    .line 65
    .line 66
    new-instance p1, Lic/a;

    .line 67
    .line 68
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-direct {p1, v0}, Lic/a;-><init>(Landroidx/fragment/app/t;)V

    .line 73
    .line 74
    .line 75
    invoke-interface {p0}, Landroidx/lifecycle/g0;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-interface {p0}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    const-string v4, "store"

    .line 84
    .line 85
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    const-string v4, "defaultCreationExtras"

    .line 89
    .line 90
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    new-instance v4, Lu3/d;

    .line 94
    .line 95
    invoke-direct {v4, v0, p1, v1}, Lu3/d;-><init>(Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)V

    .line 96
    .line 97
    .line 98
    const-class p1, Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 99
    .line 100
    invoke-static {p1}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-interface {p1}, Lvi/d;->h()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    if-eqz v0, :cond_1

    .line 109
    .line 110
    invoke-virtual {v3, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    invoke-virtual {v4, v0, p1}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    check-cast p1, Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 119
    .line 120
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 121
    .line 122
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    if-eqz p1, :cond_0

    .line 127
    .line 128
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 129
    .line 130
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->init(Landroid/os/Bundle;)V

    .line 131
    .line 132
    .line 133
    :cond_0
    return-void

    .line 134
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 135
    .line 136
    invoke-direct {p0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    throw p0

    .line 140
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 141
    .line 142
    invoke-direct {p0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    throw p0
.end method

.method public final onCreateOptionsMenu(Landroid/view/Menu;Landroid/view/MenuInflater;)V
    .locals 2

    .line 1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreateOptionsMenu(Landroid/view/Menu;Landroid/view/MenuInflater;)V

    .line 2
    .line 3
    .line 4
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 5
    .line 6
    invoke-virtual {p2}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getLibrarySectionToShowAlbumSubSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    sget-object v0, Lcom/apple/android/music/library/model/LibrarySections;->ARTISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 11
    .line 12
    if-ne p2, v0, :cond_0

    .line 13
    .line 14
    const p2, 0x7f0a03d9

    .line 15
    .line 16
    .line 17
    invoke-interface {p1, p2}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    if-eqz p2, :cond_0

    .line 22
    .line 23
    invoke-interface {p2}, Landroid/view/MenuItem;->getActionView()Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    if-eqz p2, :cond_0

    .line 28
    .line 29
    new-instance v0, Lcom/apple/android/music/common/activity/k;

    .line 30
    .line 31
    const/4 v1, 0x2

    .line 32
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/common/activity/k;-><init>(Ljava/lang/Object;I)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    const p2, 0x7f0a0081

    .line 39
    .line 40
    .line 41
    invoke-interface {p1, p2}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    const/16 p2, 0x8

    .line 46
    .line 47
    if-eqz p1, :cond_3

    .line 48
    .line 49
    invoke-interface {p1}, Landroid/view/MenuItem;->getActionView()Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->N1()Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-eqz v0, :cond_1

    .line 58
    .line 59
    if-eqz p1, :cond_2

    .line 60
    .line 61
    new-instance p2, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$g;

    .line 62
    .line 63
    invoke-direct {p2, p0, p1}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$g;-><init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;Landroid/view/View;)V

    .line 64
    .line 65
    .line 66
    invoke-static {p1, p2}, Lx2/N;->a(Landroid/view/View;Loi/l;)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->j0:Landroid/view/View;

    .line 71
    .line 72
    if-eqz v0, :cond_2

    .line 73
    .line 74
    invoke-virtual {v0, p2}, Landroid/view/View;->setVisibility(I)V

    .line 75
    .line 76
    .line 77
    :cond_2
    :goto_0
    if-eqz p1, :cond_4

    .line 78
    .line 79
    new-instance p2, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$h;

    .line 80
    .line 81
    invoke-direct {p2, p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$h;-><init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :cond_3
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->j0:Landroid/view/View;

    .line 89
    .line 90
    if-eqz p0, :cond_4

    .line 91
    .line 92
    invoke-virtual {p0, p2}, Landroid/view/View;->setVisibility(I)V

    .line 93
    .line 94
    .line 95
    :cond_4
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x2

    .line 4
    invoke-super {p0, p1, p2, p3}, LYb/f;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    if-eqz p3, :cond_0

    .line 8
    .line 9
    const-string v3, "recycler_state"

    .line 10
    .line 11
    invoke-virtual {p3, v3}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 12
    .line 13
    .line 14
    move-result-object p3

    .line 15
    iput-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->a0:Landroid/os/Parcelable;

    .line 16
    .line 17
    :cond_0
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 18
    .line 19
    const v3, 0x7f0d03f5

    .line 20
    .line 21
    .line 22
    invoke-static {p1, v3, p2, v0, p3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Lq8/s8;

    .line 27
    .line 28
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 29
    .line 30
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 31
    .line 32
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    if-eqz p2, :cond_1

    .line 37
    .line 38
    const-string p3, "intent_key_fragments_to_pop"

    .line 39
    .line 40
    invoke-virtual {p2, p3, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    iput p2, p0, Lcom/apple/android/music/common/BaseActivityFragment;->numOfFragmentsToPop:I

    .line 45
    .line 46
    :cond_1
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 47
    .line 48
    invoke-virtual {p2}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getSectionToDetail()I

    .line 49
    .line 50
    .line 51
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 52
    .line 53
    iget-object p3, p2, Lq8/s8;->d0:Lq8/A2;

    .line 54
    .line 55
    iget-object p3, p3, Lq8/A2;->b0:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 56
    .line 57
    iput-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 58
    .line 59
    iget-object p2, p2, Lq8/s8;->X:Lcom/google/android/material/appbar/AppBarLayout;

    .line 60
    .line 61
    iput-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->h0:Lcom/google/android/material/appbar/AppBarLayout;

    .line 62
    .line 63
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 64
    .line 65
    invoke-virtual {p2}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getSectionToDetail()I

    .line 66
    .line 67
    .line 68
    move-result p2

    .line 69
    const/16 p3, 0x21

    .line 70
    .line 71
    const/16 v3, 0x1a

    .line 72
    .line 73
    if-eq p2, p3, :cond_2

    .line 74
    .line 75
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 76
    .line 77
    invoke-virtual {p2}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getSectionToDetail()I

    .line 78
    .line 79
    .line 80
    move-result p2

    .line 81
    if-eq p2, v3, :cond_2

    .line 82
    .line 83
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 84
    .line 85
    invoke-virtual {p2}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getDetailTypeSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 86
    .line 87
    .line 88
    move-result-object p2

    .line 89
    sget-object v4, Lcom/apple/android/music/library/model/LibrarySections;->MADEFORYOU:Lcom/apple/android/music/library/model/LibrarySections;

    .line 90
    .line 91
    if-eq p2, v4, :cond_2

    .line 92
    .line 93
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 94
    .line 95
    iget-object v4, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->s0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$f;

    .line 96
    .line 97
    invoke-virtual {p2, v4}, Landroidx/recyclerview/widget/RecyclerView;->j(Landroidx/recyclerview/widget/RecyclerView$s;)V

    .line 98
    .line 99
    .line 100
    :cond_2
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 101
    .line 102
    iget-object v4, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->u0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$k;

    .line 103
    .line 104
    invoke-virtual {p2, v4}, Landroidx/recyclerview/widget/RecyclerView;->i(Landroidx/recyclerview/widget/RecyclerView$r;)V

    .line 105
    .line 106
    .line 107
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 108
    .line 109
    iget-object p2, p2, Lq8/s8;->d0:Lq8/A2;

    .line 110
    .line 111
    iget-object p2, p2, Lq8/A2;->c0:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 112
    .line 113
    iput-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->X:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 114
    .line 115
    iget-object v4, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->p0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$a;

    .line 116
    .line 117
    invoke-virtual {p2, v4}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setOnRefreshListener(Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$f;)V

    .line 118
    .line 119
    .line 120
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 121
    .line 122
    iget-object v4, p2, Lq8/s8;->d0:Lq8/A2;

    .line 123
    .line 124
    iget-object v5, v4, Lq8/A2;->a0:Lcom/apple/android/music/library/FastScroller;

    .line 125
    .line 126
    iput-object v5, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->M:Lcom/apple/android/music/library/FastScroller;

    .line 127
    .line 128
    iget-object v4, v4, Lq8/A2;->Y:Landroid/view/View;

    .line 129
    .line 130
    iput-object v4, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->h:Landroid/view/View;

    .line 131
    .line 132
    iget-object p2, p2, Lq8/s8;->g0:Lq8/T0;

    .line 133
    .line 134
    iget-object p2, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 135
    .line 136
    iput-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->j0:Landroid/view/View;

    .line 137
    .line 138
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->N1()Z

    .line 139
    .line 140
    .line 141
    move-result p2

    .line 142
    const/16 v4, 0x8

    .line 143
    .line 144
    if-eqz p2, :cond_3

    .line 145
    .line 146
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 147
    .line 148
    iget-object p2, p2, Lq8/s8;->g0:Lq8/T0;

    .line 149
    .line 150
    new-instance v5, Lcom/apple/android/music/library/fragments/C;

    .line 151
    .line 152
    invoke-direct {v5, p0}, Lcom/apple/android/music/library/fragments/C;-><init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {p2, v5}, Landroidx/databinding/a;->addOnPropertyChangedCallback(Landroidx/databinding/h$a;)V

    .line 156
    .line 157
    .line 158
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 159
    .line 160
    iget-object p2, p2, Lq8/s8;->g0:Lq8/T0;

    .line 161
    .line 162
    iget-object p2, p2, Lq8/T0;->Y:Landroid/widget/ImageView;

    .line 163
    .line 164
    new-instance v5, Lcom/apple/android/music/library/fragments/D;

    .line 165
    .line 166
    invoke-direct {v5, p0}, Lcom/apple/android/music/library/fragments/D;-><init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {p2, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 170
    .line 171
    .line 172
    goto :goto_0

    .line 173
    :cond_3
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 174
    .line 175
    iget-object p2, p2, Lq8/s8;->a0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 176
    .line 177
    invoke-virtual {p2, v4}, Landroid/view/View;->setVisibility(I)V

    .line 178
    .line 179
    .line 180
    :goto_0
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 181
    .line 182
    invoke-virtual {p2}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isArtistDetailPage()Z

    .line 183
    .line 184
    .line 185
    move-result p2

    .line 186
    const v5, 0x7f070527

    .line 187
    .line 188
    .line 189
    if-eqz p2, :cond_5

    .line 190
    .line 191
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 192
    .line 193
    .line 194
    move-result-object p2

    .line 195
    if-eqz p2, :cond_4

    .line 196
    .line 197
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 198
    .line 199
    .line 200
    move-result-object p2

    .line 201
    invoke-static {p2}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 202
    .line 203
    .line 204
    move-result p2

    .line 205
    if-eqz p2, :cond_4

    .line 206
    .line 207
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 208
    .line 209
    iget-object p2, p2, Lq8/s8;->Z:Lq8/u8;

    .line 210
    .line 211
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 212
    .line 213
    .line 214
    move-result-object v6

    .line 215
    invoke-virtual {v6, v5}, Landroid/content/res/Resources;->getDimension(I)F

    .line 216
    .line 217
    .line 218
    move-result v5

    .line 219
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 220
    .line 221
    .line 222
    move-result-object v5

    .line 223
    invoke-virtual {p2, v5}, Lq8/u8;->o0(Ljava/lang/Float;)V

    .line 224
    .line 225
    .line 226
    :cond_4
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 227
    .line 228
    iget-object v5, p2, Lq8/s8;->Z:Lq8/u8;

    .line 229
    .line 230
    iget-object v6, v5, Lq8/u8;->Z:Landroid/widget/RelativeLayout;

    .line 231
    .line 232
    iput-object v6, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->j:Landroid/widget/RelativeLayout;

    .line 233
    .line 234
    iget-object v5, v5, Lq8/u8;->Y:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 235
    .line 236
    iput-object v5, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->i0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 237
    .line 238
    iget-object p2, p2, Lq8/s8;->f0:Lq8/u8;

    .line 239
    .line 240
    iget-object p2, p2, Lq8/u8;->Z:Landroid/widget/RelativeLayout;

    .line 241
    .line 242
    invoke-virtual {p2, v4}, Landroid/view/View;->setVisibility(I)V

    .line 243
    .line 244
    .line 245
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 246
    .line 247
    iget-object p2, p2, Lq8/s8;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 248
    .line 249
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 250
    .line 251
    .line 252
    move-result-object p2

    .line 253
    check-cast p2, Landroidx/appcompat/widget/LinearLayoutCompat$a;

    .line 254
    .line 255
    sget v5, Lcom/apple/android/music/utils/f1;->a:I

    .line 256
    .line 257
    sget-object v5, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 258
    .line 259
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 260
    .line 261
    .line 262
    move-result-object v5

    .line 263
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 264
    .line 265
    .line 266
    move-result-object v5

    .line 267
    const v6, 0x7f0701d3

    .line 268
    .line 269
    .line 270
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getDimension(I)F

    .line 271
    .line 272
    .line 273
    move-result v5

    .line 274
    float-to-int v5, v5

    .line 275
    iput v5, p2, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 276
    .line 277
    iget-object v5, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 278
    .line 279
    iget-object v5, v5, Lq8/s8;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 280
    .line 281
    invoke-virtual {v5, p2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 282
    .line 283
    .line 284
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 285
    .line 286
    iget-object p2, p2, Lq8/s8;->f0:Lq8/u8;

    .line 287
    .line 288
    iget-object p2, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 289
    .line 290
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 291
    .line 292
    .line 293
    move-result-object p2

    .line 294
    check-cast p2, Landroidx/appcompat/widget/LinearLayoutCompat$a;

    .line 295
    .line 296
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 297
    .line 298
    .line 299
    move-result-object v5

    .line 300
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 301
    .line 302
    .line 303
    move-result-object v5

    .line 304
    const v6, 0x7f0701d2

    .line 305
    .line 306
    .line 307
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getDimension(I)F

    .line 308
    .line 309
    .line 310
    move-result v5

    .line 311
    float-to-int v5, v5

    .line 312
    iput v5, p2, Landroid/widget/LinearLayout$LayoutParams;->bottomMargin:I

    .line 313
    .line 314
    iget-object v5, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 315
    .line 316
    iget-object v5, v5, Lq8/s8;->f0:Lq8/u8;

    .line 317
    .line 318
    iget-object v5, v5, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 319
    .line 320
    invoke-virtual {v5, p2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 321
    .line 322
    .line 323
    goto :goto_1

    .line 324
    :cond_5
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 325
    .line 326
    .line 327
    move-result-object p2

    .line 328
    if-eqz p2, :cond_6

    .line 329
    .line 330
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 331
    .line 332
    .line 333
    move-result-object p2

    .line 334
    invoke-static {p2}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 335
    .line 336
    .line 337
    move-result p2

    .line 338
    if-eqz p2, :cond_6

    .line 339
    .line 340
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 341
    .line 342
    iget-object p2, p2, Lq8/s8;->f0:Lq8/u8;

    .line 343
    .line 344
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 345
    .line 346
    .line 347
    move-result-object v6

    .line 348
    invoke-virtual {v6, v5}, Landroid/content/res/Resources;->getDimension(I)F

    .line 349
    .line 350
    .line 351
    move-result v5

    .line 352
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 353
    .line 354
    .line 355
    move-result-object v5

    .line 356
    invoke-virtual {p2, v5}, Lq8/u8;->o0(Ljava/lang/Float;)V

    .line 357
    .line 358
    .line 359
    :cond_6
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 360
    .line 361
    iget-object p2, p2, Lq8/s8;->f0:Lq8/u8;

    .line 362
    .line 363
    iget-object v5, p2, Lq8/u8;->Z:Landroid/widget/RelativeLayout;

    .line 364
    .line 365
    iput-object v5, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->j:Landroid/widget/RelativeLayout;

    .line 366
    .line 367
    iget-object p2, p2, Lq8/u8;->Y:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 368
    .line 369
    iput-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->i0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 370
    .line 371
    :goto_1
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 372
    .line 373
    invoke-virtual {p2}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isArtistDetailPage()Z

    .line 374
    .line 375
    .line 376
    move-result p2

    .line 377
    if-eqz p2, :cond_7

    .line 378
    .line 379
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 380
    .line 381
    invoke-virtual {p2}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getArtworkUrl()Ljava/lang/String;

    .line 382
    .line 383
    .line 384
    move-result-object p2

    .line 385
    if-eqz p2, :cond_8

    .line 386
    .line 387
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 388
    .line 389
    iget-object v5, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 390
    .line 391
    invoke-virtual {v5}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getArtworkUrl()Ljava/lang/String;

    .line 392
    .line 393
    .line 394
    move-result-object v5

    .line 395
    invoke-virtual {p2, v5}, Lq8/s8;->p0(Ljava/lang/String;)V

    .line 396
    .line 397
    .line 398
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 399
    .line 400
    iget-object v5, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 401
    .line 402
    invoke-virtual {v5}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getArtworkBgColor()I

    .line 403
    .line 404
    .line 405
    move-result v5

    .line 406
    invoke-virtual {p2, v5}, Lq8/s8;->q0(I)V

    .line 407
    .line 408
    .line 409
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 410
    .line 411
    const v5, 0x7f080785

    .line 412
    .line 413
    .line 414
    invoke-virtual {p2, v5}, Lq8/s8;->o0(I)V

    .line 415
    .line 416
    .line 417
    goto :goto_2

    .line 418
    :cond_7
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 419
    .line 420
    iget-object p2, p2, Lq8/s8;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 421
    .line 422
    invoke-virtual {p2}, Landroid/view/View;->getVisibility()I

    .line 423
    .line 424
    .line 425
    move-result p2

    .line 426
    if-eq p2, v4, :cond_8

    .line 427
    .line 428
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 429
    .line 430
    iget-object p2, p2, Lq8/s8;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 431
    .line 432
    invoke-virtual {p2, v4}, Landroid/view/View;->setVisibility(I)V

    .line 433
    .line 434
    .line 435
    :cond_8
    :goto_2
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 436
    .line 437
    .line 438
    move-result p2

    .line 439
    if-eqz p2, :cond_a

    .line 440
    .line 441
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 442
    .line 443
    invoke-virtual {p2}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isTopLibrarySection()Z

    .line 444
    .line 445
    .line 446
    move-result p2

    .line 447
    if-eqz p2, :cond_9

    .line 448
    .line 449
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 450
    .line 451
    .line 452
    move-result p2

    .line 453
    if-nez p2, :cond_9

    .line 454
    .line 455
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 456
    .line 457
    invoke-virtual {p2}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPageTitle()Ljava/lang/String;

    .line 458
    .line 459
    .line 460
    move-result-object p2

    .line 461
    if-eqz p2, :cond_9

    .line 462
    .line 463
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMainViewModel()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 464
    .line 465
    .line 466
    move-result-object p2

    .line 467
    invoke-virtual {p2}, Lcom/apple/android/music/common/MainActivityViewModel;->getLibraryTabName()Landroidx/lifecycle/MutableLiveData;

    .line 468
    .line 469
    .line 470
    move-result-object p2

    .line 471
    iget-object v5, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 472
    .line 473
    invoke-virtual {v5}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPageTitle()Ljava/lang/String;

    .line 474
    .line 475
    .line 476
    move-result-object v5

    .line 477
    invoke-static {p2, v5}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 478
    .line 479
    .line 480
    :cond_9
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 481
    .line 482
    invoke-virtual {p2}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isTopLibrarySection()Z

    .line 483
    .line 484
    .line 485
    move-result p2

    .line 486
    if-eqz p2, :cond_a

    .line 487
    .line 488
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 489
    .line 490
    iget-object p2, p2, Lq8/s8;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 491
    .line 492
    invoke-virtual {p2, v4}, Landroid/view/View;->setVisibility(I)V

    .line 493
    .line 494
    .line 495
    :cond_a
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 496
    .line 497
    iget-object p2, p2, Lq8/s8;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 498
    .line 499
    iget-object v5, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 500
    .line 501
    invoke-virtual {v5}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPageTitle()Ljava/lang/String;

    .line 502
    .line 503
    .line 504
    move-result-object v5

    .line 505
    invoke-virtual {p2, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 506
    .line 507
    .line 508
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 509
    .line 510
    invoke-virtual {p2}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isArtistDetailPage()Z

    .line 511
    .line 512
    .line 513
    move-result p2

    .line 514
    if-eqz p2, :cond_b

    .line 515
    .line 516
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 517
    .line 518
    iget-object p2, p2, Lq8/s8;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 519
    .line 520
    invoke-virtual {p2, v1}, Landroid/widget/TextView;->setGravity(I)V

    .line 521
    .line 522
    .line 523
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 524
    .line 525
    iget-object p2, p2, Lq8/s8;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 526
    .line 527
    new-instance v5, Lcom/apple/android/music/library/fragments/u;

    .line 528
    .line 529
    invoke-direct {v5, p0}, Lcom/apple/android/music/library/fragments/u;-><init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V

    .line 530
    .line 531
    .line 532
    invoke-static {p2, v5}, Lx2/N;->a(Landroid/view/View;Loi/l;)V

    .line 533
    .line 534
    .line 535
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 536
    .line 537
    iget-object p2, p2, Lq8/s8;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 538
    .line 539
    new-instance v5, Lcom/apple/android/music/collection/fragment/b;

    .line 540
    .line 541
    invoke-direct {v5, p0, v1}, Lcom/apple/android/music/collection/fragment/b;-><init>(Landroidx/fragment/app/o;I)V

    .line 542
    .line 543
    .line 544
    invoke-virtual {p2, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 545
    .line 546
    .line 547
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 548
    .line 549
    iget-object p2, p2, Lq8/s8;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 550
    .line 551
    new-instance v5, Lcom/apple/android/music/collection/fragment/c;

    .line 552
    .line 553
    invoke-direct {v5, p0, v1}, Lcom/apple/android/music/collection/fragment/c;-><init>(Ljava/lang/Object;I)V

    .line 554
    .line 555
    .line 556
    invoke-virtual {p2, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 557
    .line 558
    .line 559
    :cond_b
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 560
    .line 561
    iget-object v5, p2, Lq8/s8;->Z:Lq8/u8;

    .line 562
    .line 563
    iget-object v5, v5, Lq8/u8;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 564
    .line 565
    iput-object v5, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->k0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 566
    .line 567
    iget-object p2, p2, Lq8/s8;->d0:Lq8/A2;

    .line 568
    .line 569
    iget-object p2, p2, Lq8/A2;->X:Lq8/l8;

    .line 570
    .line 571
    iget-object v5, p2, Lq8/l8;->Y:Landroid/widget/LinearLayout;

    .line 572
    .line 573
    iput-object v5, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->l0:Landroid/widget/LinearLayout;

    .line 574
    .line 575
    iget-object v5, p2, Lq8/l8;->Z:Lq8/n8;

    .line 576
    .line 577
    iget-object v5, v5, Lq8/n8;->X:Landroid/widget/LinearLayout;

    .line 578
    .line 579
    iget-object v6, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 580
    .line 581
    invoke-virtual {v6}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPageTitle()Ljava/lang/String;

    .line 582
    .line 583
    .line 584
    move-result-object v6

    .line 585
    filled-new-array {v6}, [Ljava/lang/Object;

    .line 586
    .line 587
    .line 588
    move-result-object v6

    .line 589
    const v7, 0x7f1405d5

    .line 590
    .line 591
    .line 592
    invoke-virtual {p0, v7, v6}, Landroidx/fragment/app/o;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 593
    .line 594
    .line 595
    move-result-object v6

    .line 596
    iget-object p2, p2, Lq8/l8;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 597
    .line 598
    invoke-virtual {p2, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 599
    .line 600
    .line 601
    new-instance p2, Lcom/apple/android/music/library/fragments/q;

    .line 602
    .line 603
    invoke-direct {p2, p0}, Lcom/apple/android/music/library/fragments/q;-><init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V

    .line 604
    .line 605
    .line 606
    invoke-virtual {v5, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 607
    .line 608
    .line 609
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 610
    .line 611
    invoke-virtual {p2}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isArtistDetailPage()Z

    .line 612
    .line 613
    .line 614
    move-result p2

    .line 615
    if-nez p2, :cond_d

    .line 616
    .line 617
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 618
    .line 619
    invoke-virtual {p2}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isComposerDetailPage()Z

    .line 620
    .line 621
    .line 622
    move-result p2

    .line 623
    if-nez p2, :cond_d

    .line 624
    .line 625
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 626
    .line 627
    invoke-virtual {p2}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getSectionToDetail()I

    .line 628
    .line 629
    .line 630
    move-result p2

    .line 631
    if-ne p2, v3, :cond_c

    .line 632
    .line 633
    goto :goto_3

    .line 634
    :cond_c
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 635
    .line 636
    sget v5, Lcom/apple/android/music/utils/f1;->a:I

    .line 637
    .line 638
    sget-object v5, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 639
    .line 640
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 641
    .line 642
    .line 643
    move-result-object v5

    .line 644
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 645
    .line 646
    .line 647
    move-result-object v5

    .line 648
    const v6, 0x7f0703c6

    .line 649
    .line 650
    .line 651
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getDimension(I)F

    .line 652
    .line 653
    .line 654
    move-result v5

    .line 655
    invoke-virtual {p2, v5}, Lq8/s8;->s0(F)V

    .line 656
    .line 657
    .line 658
    goto :goto_4

    .line 659
    :cond_d
    :goto_3
    iget-object p2, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->j:Landroid/widget/RelativeLayout;

    .line 660
    .line 661
    invoke-virtual {p2, v4}, Landroid/view/View;->setVisibility(I)V

    .line 662
    .line 663
    .line 664
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 665
    .line 666
    const/4 v5, 0x0

    .line 667
    invoke-virtual {p2, v5}, Lq8/s8;->s0(F)V

    .line 668
    .line 669
    .line 670
    :goto_4
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 671
    .line 672
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->canLoadContent()Z

    .line 673
    .line 674
    .line 675
    move-result v5

    .line 676
    xor-int/2addr v5, v1

    .line 677
    invoke-virtual {p2, v5}, Lq8/s8;->t0(Z)V

    .line 678
    .line 679
    .line 680
    iget-object p2, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->h:Landroid/view/View;

    .line 681
    .line 682
    const v5, 0x7f0a0370

    .line 683
    .line 684
    .line 685
    invoke-virtual {p2, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 686
    .line 687
    .line 688
    move-result-object p2

    .line 689
    check-cast p2, Lcom/apple/android/music/common/views/CustomTextButton;

    .line 690
    .line 691
    iget-object v5, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->h:Landroid/view/View;

    .line 692
    .line 693
    const v6, 0x7f0a0373

    .line 694
    .line 695
    .line 696
    invoke-virtual {v5, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 697
    .line 698
    .line 699
    move-result-object v5

    .line 700
    check-cast v5, Landroid/widget/TextView;

    .line 701
    .line 702
    iget-object v6, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->h:Landroid/view/View;

    .line 703
    .line 704
    const v7, 0x7f0a0371

    .line 705
    .line 706
    .line 707
    invoke-virtual {v6, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 708
    .line 709
    .line 710
    move-result-object v6

    .line 711
    check-cast v6, Landroid/widget/TextView;

    .line 712
    .line 713
    iget-object v7, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 714
    .line 715
    invoke-virtual {v7}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getDetailTypeSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 716
    .line 717
    .line 718
    move-result-object v7

    .line 719
    invoke-static {v7}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 720
    .line 721
    .line 722
    iget-object v7, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 723
    .line 724
    invoke-virtual {v7}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getDetailTypeSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 725
    .line 726
    .line 727
    move-result-object v7

    .line 728
    sget-object v8, Lcom/apple/android/music/library/model/LibrarySections;->PLAYLISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 729
    .line 730
    if-ne v7, v8, :cond_e

    .line 731
    .line 732
    iget-object v7, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 733
    .line 734
    iget-object v7, v7, Lq8/s8;->d0:Lq8/A2;

    .line 735
    .line 736
    iget-object v7, v7, Lq8/A2;->d0:Lcom/apple/android/music/common/views/Loader;

    .line 737
    .line 738
    iput-object v7, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->d0:Lcom/apple/android/music/common/views/Loader;

    .line 739
    .line 740
    invoke-virtual {v7, v1}, Lcom/apple/android/music/common/views/Loader;->setIsIndeterminate(Z)V

    .line 741
    .line 742
    .line 743
    iget-object v7, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 744
    .line 745
    invoke-virtual {v7}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPlaylistLoaderTextLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 746
    .line 747
    .line 748
    move-result-object v7

    .line 749
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 750
    .line 751
    .line 752
    move-result-object v8

    .line 753
    new-instance v9, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$6;

    .line 754
    .line 755
    invoke-direct {v9, p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$6;-><init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V

    .line 756
    .line 757
    .line 758
    invoke-virtual {v7, v8, v9}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 759
    .line 760
    .line 761
    iget-object v7, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 762
    .line 763
    invoke-virtual {v7}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPlaylistsLoaderVisibleLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 764
    .line 765
    .line 766
    move-result-object v7

    .line 767
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 768
    .line 769
    .line 770
    move-result-object v8

    .line 771
    new-instance v9, Lcom/apple/android/music/library/fragments/s;

    .line 772
    .line 773
    invoke-direct {v9, p0, v0}, Lcom/apple/android/music/library/fragments/s;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V

    .line 774
    .line 775
    .line 776
    invoke-virtual {v7, v8, v9}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 777
    .line 778
    .line 779
    iget-object v7, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 780
    .line 781
    invoke-virtual {v7}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPlaylistLoaderTextLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 782
    .line 783
    .line 784
    move-result-object v7

    .line 785
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 786
    .line 787
    .line 788
    move-result-object v8

    .line 789
    new-instance v9, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$7;

    .line 790
    .line 791
    invoke-direct {v9, p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$7;-><init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V

    .line 792
    .line 793
    .line 794
    invoke-virtual {v7, v8, v9}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 795
    .line 796
    .line 797
    iget-object v7, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 798
    .line 799
    invoke-virtual {v7}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPlaylistLoaderLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 800
    .line 801
    .line 802
    move-result-object v7

    .line 803
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 804
    .line 805
    .line 806
    move-result-object v8

    .line 807
    new-instance v9, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$8;

    .line 808
    .line 809
    invoke-direct {v9, p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$8;-><init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V

    .line 810
    .line 811
    .line 812
    invoke-virtual {v7, v8, v9}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 813
    .line 814
    .line 815
    iget-object v7, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 816
    .line 817
    invoke-virtual {v7}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getDismissFragmentLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 818
    .line 819
    .line 820
    move-result-object v7

    .line 821
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 822
    .line 823
    .line 824
    move-result-object v8

    .line 825
    new-instance v9, Lcom/apple/android/music/library/fragments/t;

    .line 826
    .line 827
    invoke-direct {v9, p0}, Lcom/apple/android/music/library/fragments/t;-><init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V

    .line 828
    .line 829
    .line 830
    invoke-virtual {v7, v8, v9}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 831
    .line 832
    .line 833
    :cond_e
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 834
    .line 835
    .line 836
    move-result v7

    .line 837
    if-eqz v7, :cond_10

    .line 838
    .line 839
    new-instance v7, Ljava/lang/StringBuffer;

    .line 840
    .line 841
    const-string v8, "library / "

    .line 842
    .line 843
    invoke-direct {v7, v8}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 844
    .line 845
    .line 846
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 847
    .line 848
    .line 849
    move-result v8

    .line 850
    if-eqz v8, :cond_f

    .line 851
    .line 852
    const-string v8, "downloaded_music / "

    .line 853
    .line 854
    invoke-virtual {v7, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 855
    .line 856
    .line 857
    :cond_f
    iget-object v8, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 858
    .line 859
    invoke-virtual {v8}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getDetailTypeSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 860
    .line 861
    .line 862
    move-result-object v8

    .line 863
    invoke-virtual {v8}, Lcom/apple/android/music/library/model/LibrarySections;->getPlayActivityFeatureName()Ljava/lang/String;

    .line 864
    .line 865
    .line 866
    move-result-object v8

    .line 867
    invoke-virtual {v7, v8}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 868
    .line 869
    .line 870
    invoke-virtual {v7}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 871
    .line 872
    .line 873
    move-result-object v7

    .line 874
    invoke-virtual {p0, v7}, Lcom/apple/android/music/common/BaseActivityFragment;->setPlayActivityFeatureName(Ljava/lang/String;)V

    .line 875
    .line 876
    .line 877
    :cond_10
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 878
    .line 879
    .line 880
    move-result-object v7

    .line 881
    check-cast v7, Landroid/widget/LinearLayout$LayoutParams;

    .line 882
    .line 883
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 884
    .line 885
    .line 886
    move-result-object v8

    .line 887
    sget-object v9, Lq8/G0;->a:Ljava/text/DateFormat;

    .line 888
    .line 889
    invoke-static {v8}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 890
    .line 891
    .line 892
    move-result v9

    .line 893
    if-eqz v9, :cond_11

    .line 894
    .line 895
    invoke-virtual {v8}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 896
    .line 897
    .line 898
    move-result-object v8

    .line 899
    invoke-virtual {v8}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 900
    .line 901
    .line 902
    move-result-object v8

    .line 903
    iget v8, v8, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 904
    .line 905
    div-int/lit8 v8, v8, 0x4

    .line 906
    .line 907
    :goto_5
    int-to-float v8, v8

    .line 908
    goto :goto_6

    .line 909
    :cond_11
    invoke-virtual {v8}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 910
    .line 911
    .line 912
    move-result-object v8

    .line 913
    const v9, 0x7f07013a

    .line 914
    .line 915
    .line 916
    invoke-virtual {v8, v9}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 917
    .line 918
    .line 919
    move-result v8

    .line 920
    goto :goto_5

    .line 921
    :goto_6
    float-to-int v8, v8

    .line 922
    invoke-virtual {v7, v8}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginStart(I)V

    .line 923
    .line 924
    .line 925
    invoke-virtual {v7}, Landroid/view/ViewGroup$MarginLayoutParams;->getMarginStart()I

    .line 926
    .line 927
    .line 928
    move-result v8

    .line 929
    invoke-virtual {v7, v8}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginEnd(I)V

    .line 930
    .line 931
    .line 932
    invoke-virtual {p2, v7}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 933
    .line 934
    .line 935
    const v7, 0x7f140784

    .line 936
    .line 937
    .line 938
    invoke-virtual {p0, v7}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 939
    .line 940
    .line 941
    move-result-object v7

    .line 942
    invoke-virtual {p2, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 943
    .line 944
    .line 945
    new-instance v7, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$l;

    .line 946
    .line 947
    invoke-direct {v7, p0, p2}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$l;-><init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;Lcom/apple/android/music/common/views/CustomTextButton;)V

    .line 948
    .line 949
    .line 950
    invoke-virtual {p2, v7}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 951
    .line 952
    .line 953
    iget-object v7, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 954
    .line 955
    invoke-virtual {v7}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPageContentType()I

    .line 956
    .line 957
    .line 958
    move-result v7

    .line 959
    iget-object v8, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 960
    .line 961
    invoke-virtual {v8}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isShowAlbumsListForContentType()Z

    .line 962
    .line 963
    .line 964
    move-result v8

    .line 965
    const/16 v9, 0x1b

    .line 966
    .line 967
    if-eqz v8, :cond_15

    .line 968
    .line 969
    iget-object v7, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->M:Lcom/apple/android/music/library/FastScroller;

    .line 970
    .line 971
    invoke-virtual {v7, v4}, Landroid/view/View;->setVisibility(I)V

    .line 972
    .line 973
    .line 974
    iget-object v7, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 975
    .line 976
    invoke-virtual {v7}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getSectionToDetail()I

    .line 977
    .line 978
    .line 979
    move-result v7

    .line 980
    const/4 v8, 0x6

    .line 981
    if-eq v7, v8, :cond_14

    .line 982
    .line 983
    if-eq v7, v3, :cond_13

    .line 984
    .line 985
    if-eq v7, p3, :cond_12

    .line 986
    .line 987
    invoke-virtual {p0, v7}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->I1(I)V

    .line 988
    .line 989
    .line 990
    goto/16 :goto_8

    .line 991
    .line 992
    :cond_12
    iget-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 993
    .line 994
    invoke-virtual {p3}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPageTitle()Ljava/lang/String;

    .line 995
    .line 996
    .line 997
    invoke-virtual {p0, v3}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->J1(I)V

    .line 998
    .line 999
    .line 1000
    goto/16 :goto_8

    .line 1001
    .line 1002
    :cond_13
    iget-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 1003
    .line 1004
    invoke-virtual {p3}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPageTitle()Ljava/lang/String;

    .line 1005
    .line 1006
    .line 1007
    invoke-virtual {p0, v9}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->J1(I)V

    .line 1008
    .line 1009
    .line 1010
    goto/16 :goto_8

    .line 1011
    .line 1012
    :cond_14
    iget-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 1013
    .line 1014
    invoke-virtual {p3}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getSectionToDetail()I

    .line 1015
    .line 1016
    .line 1017
    move-result p3

    .line 1018
    invoke-virtual {p0, p3}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->I1(I)V

    .line 1019
    .line 1020
    .line 1021
    goto/16 :goto_8

    .line 1022
    .line 1023
    :cond_15
    if-eq v7, v3, :cond_1b

    .line 1024
    .line 1025
    if-eq v7, v9, :cond_1a

    .line 1026
    .line 1027
    packed-switch v7, :pswitch_data_0

    .line 1028
    .line 1029
    .line 1030
    goto/16 :goto_8

    .line 1031
    .line 1032
    :pswitch_0
    iget-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 1033
    .line 1034
    const-string v3, "Genres"

    .line 1035
    .line 1036
    invoke-virtual {p3, v3}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->setMetricPageId(Ljava/lang/String;)V

    .line 1037
    .line 1038
    .line 1039
    invoke-virtual {p0, v7}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->C1(I)V

    .line 1040
    .line 1041
    .line 1042
    goto/16 :goto_8

    .line 1043
    .line 1044
    :pswitch_1
    iget-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 1045
    .line 1046
    const-string v3, "Composers"

    .line 1047
    .line 1048
    invoke-virtual {p3, v3}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->setMetricPageId(Ljava/lang/String;)V

    .line 1049
    .line 1050
    .line 1051
    invoke-virtual {p0, v7}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->C1(I)V

    .line 1052
    .line 1053
    .line 1054
    goto/16 :goto_8

    .line 1055
    .line 1056
    :pswitch_2
    iget-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 1057
    .line 1058
    const-string v3, "Artists"

    .line 1059
    .line 1060
    invoke-virtual {p3, v3}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->setMetricPageId(Ljava/lang/String;)V

    .line 1061
    .line 1062
    .line 1063
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 1064
    .line 1065
    .line 1066
    move-result p3

    .line 1067
    if-eqz p3, :cond_16

    .line 1068
    .line 1069
    invoke-virtual {p0, v7}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->B1(I)V

    .line 1070
    .line 1071
    .line 1072
    goto/16 :goto_8

    .line 1073
    .line 1074
    :cond_16
    invoke-virtual {p0, v7}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->C1(I)V

    .line 1075
    .line 1076
    .line 1077
    goto/16 :goto_8

    .line 1078
    .line 1079
    :pswitch_3
    iget-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 1080
    .line 1081
    const-string v3, "Compilations"

    .line 1082
    .line 1083
    invoke-virtual {p3, v3}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->setMetricPageId(Ljava/lang/String;)V

    .line 1084
    .line 1085
    .line 1086
    invoke-virtual {p0, v7}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->B1(I)V

    .line 1087
    .line 1088
    .line 1089
    goto :goto_8

    .line 1090
    :pswitch_4
    iget-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 1091
    .line 1092
    invoke-virtual {p3}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getDetailTypeSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 1093
    .line 1094
    .line 1095
    move-result-object p3

    .line 1096
    sget-object v3, Lcom/apple/android/music/library/model/LibrarySections;->MADEFORYOU:Lcom/apple/android/music/library/model/LibrarySections;

    .line 1097
    .line 1098
    if-ne p3, v3, :cond_17

    .line 1099
    .line 1100
    iget-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 1101
    .line 1102
    const-string v3, "MadeForYou"

    .line 1103
    .line 1104
    invoke-virtual {p3, v3}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->setMetricPageId(Ljava/lang/String;)V

    .line 1105
    .line 1106
    .line 1107
    goto :goto_7

    .line 1108
    :cond_17
    iget-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 1109
    .line 1110
    const-string v3, "LibraryPlaylistsMain"

    .line 1111
    .line 1112
    invoke-virtual {p3, v3}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->setMetricPageId(Ljava/lang/String;)V

    .line 1113
    .line 1114
    .line 1115
    :goto_7
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 1116
    .line 1117
    .line 1118
    move-result p3

    .line 1119
    if-eqz p3, :cond_18

    .line 1120
    .line 1121
    invoke-virtual {p0, v7}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->B1(I)V

    .line 1122
    .line 1123
    .line 1124
    goto :goto_8

    .line 1125
    :cond_18
    invoke-virtual {p0, v7}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->C1(I)V

    .line 1126
    .line 1127
    .line 1128
    goto :goto_8

    .line 1129
    :pswitch_5
    iget-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 1130
    .line 1131
    const-string v3, "Albums"

    .line 1132
    .line 1133
    invoke-virtual {p3, v3}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->setMetricPageId(Ljava/lang/String;)V

    .line 1134
    .line 1135
    .line 1136
    invoke-virtual {p0, v7}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->B1(I)V

    .line 1137
    .line 1138
    .line 1139
    goto :goto_8

    .line 1140
    :pswitch_6
    iget-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 1141
    .line 1142
    const-string v3, "Videos"

    .line 1143
    .line 1144
    invoke-virtual {p3, v3}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->setMetricPageId(Ljava/lang/String;)V

    .line 1145
    .line 1146
    .line 1147
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isAddMusicToPlaylistMode()Z

    .line 1148
    .line 1149
    .line 1150
    move-result p3

    .line 1151
    if-eqz p3, :cond_19

    .line 1152
    .line 1153
    invoke-virtual {p0, v7}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->C1(I)V

    .line 1154
    .line 1155
    .line 1156
    goto :goto_8

    .line 1157
    :cond_19
    invoke-virtual {p0, v7}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->B1(I)V

    .line 1158
    .line 1159
    .line 1160
    goto :goto_8

    .line 1161
    :pswitch_7
    iget-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 1162
    .line 1163
    const-string v3, "Songs"

    .line 1164
    .line 1165
    invoke-virtual {p3, v3}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->setMetricPageId(Ljava/lang/String;)V

    .line 1166
    .line 1167
    .line 1168
    invoke-virtual {p0, v7}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->C1(I)V

    .line 1169
    .line 1170
    .line 1171
    goto :goto_8

    .line 1172
    :cond_1a
    iget-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 1173
    .line 1174
    const-string v3, "TV Episodes"

    .line 1175
    .line 1176
    invoke-virtual {p3, v3}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->setMetricPageId(Ljava/lang/String;)V

    .line 1177
    .line 1178
    .line 1179
    invoke-virtual {p0, v7}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->C1(I)V

    .line 1180
    .line 1181
    .line 1182
    goto :goto_8

    .line 1183
    :cond_1b
    iget-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 1184
    .line 1185
    const-string v3, "TV Seasons"

    .line 1186
    .line 1187
    invoke-virtual {p3, v3}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->setMetricPageId(Ljava/lang/String;)V

    .line 1188
    .line 1189
    .line 1190
    invoke-virtual {p0, v7}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->C1(I)V

    .line 1191
    .line 1192
    .line 1193
    :goto_8
    iget-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 1194
    .line 1195
    invoke-virtual {p3}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPageContentType()I

    .line 1196
    .line 1197
    .line 1198
    move-result p3

    .line 1199
    iget-object v3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->W:Lcom/apple/android/music/common/x;

    .line 1200
    .line 1201
    const/4 v7, 0x0

    .line 1202
    invoke-virtual {p0, p3, v7}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->E1(ILf9/b;)Lh9/c;

    .line 1203
    .line 1204
    .line 1205
    move-result-object p3

    .line 1206
    new-instance v8, LZ6/d;

    .line 1207
    .line 1208
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 1209
    .line 1210
    .line 1211
    move-result-object v9

    .line 1212
    invoke-direct {v8, v9, v7, v3, v7}, LZ6/d;-><init>(Landroid/content/Context;LZ6/f;Lcom/apple/android/music/common/x;Lcom/apple/android/music/common/views/l0;)V

    .line 1213
    .line 1214
    .line 1215
    iput-object v8, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->U:LZ6/d;

    .line 1216
    .line 1217
    iget-object v3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->g0:LN8/d;

    .line 1218
    .line 1219
    iput-object v3, v8, LZ6/d;->m:LN8/d;

    .line 1220
    .line 1221
    iget-object v3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->Z:Le9/a;

    .line 1222
    .line 1223
    if-eqz v3, :cond_1c

    .line 1224
    .line 1225
    iput-object v3, v8, LZ6/d;->l:Lq8/w0;

    .line 1226
    .line 1227
    goto :goto_9

    .line 1228
    :cond_1c
    new-instance v3, Le9/a;

    .line 1229
    .line 1230
    invoke-direct {v3}, Lq8/W2;-><init>()V

    .line 1231
    .line 1232
    .line 1233
    iput-object v3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->Z:Le9/a;

    .line 1234
    .line 1235
    iget-object v8, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->U:LZ6/d;

    .line 1236
    .line 1237
    iput-object v3, v8, LZ6/d;->l:Lq8/w0;

    .line 1238
    .line 1239
    :goto_9
    iget-object v3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->U:LZ6/d;

    .line 1240
    .line 1241
    invoke-virtual {v3, p3}, LZ6/d;->z(Lcom/apple/android/music/common/R0;)V

    .line 1242
    .line 1243
    .line 1244
    iget-object v3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->U:LZ6/d;

    .line 1245
    .line 1246
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isAddMusicToPlaylistMode()Z

    .line 1247
    .line 1248
    .line 1249
    move-result v8

    .line 1250
    iput-boolean v8, v3, LZ6/d;->h:Z

    .line 1251
    .line 1252
    iget-object v3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->U:LZ6/d;

    .line 1253
    .line 1254
    iget-object v8, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 1255
    .line 1256
    invoke-virtual {v8}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getDetailTypeSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 1257
    .line 1258
    .line 1259
    move-result-object v8

    .line 1260
    sget-object v9, Lcom/apple/android/music/library/model/LibrarySections;->MADEFORYOU:Lcom/apple/android/music/library/model/LibrarySections;

    .line 1261
    .line 1262
    if-ne v8, v9, :cond_1d

    .line 1263
    .line 1264
    move v8, v1

    .line 1265
    goto :goto_a

    .line 1266
    :cond_1d
    move v8, v0

    .line 1267
    :goto_a
    iput-boolean v8, v3, LZ6/d;->i:Z

    .line 1268
    .line 1269
    iget-object v3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 1270
    .line 1271
    iget-object v8, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->U:LZ6/d;

    .line 1272
    .line 1273
    invoke-virtual {v3, v8}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 1274
    .line 1275
    .line 1276
    iget-object v3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->M:Lcom/apple/android/music/library/FastScroller;

    .line 1277
    .line 1278
    iget-object v8, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 1279
    .line 1280
    new-instance v9, Lcom/apple/android/music/library/FastScroller$d;

    .line 1281
    .line 1282
    invoke-direct {v9, v8, v3}, Lcom/apple/android/music/library/FastScroller$d;-><init>(Landroidx/recyclerview/widget/RecyclerView;Lcom/apple/android/music/library/FastScroller;)V

    .line 1283
    .line 1284
    .line 1285
    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    .line 1286
    .line 1287
    .line 1288
    move-result v8

    .line 1289
    if-eqz v8, :cond_1e

    .line 1290
    .line 1291
    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    .line 1292
    .line 1293
    .line 1294
    move-result v8

    .line 1295
    iput v8, v9, Lcom/apple/android/music/library/FastScroller$d;->c:I

    .line 1296
    .line 1297
    :cond_1e
    invoke-virtual {v3, v9}, Lcom/apple/android/music/library/FastScroller;->setScrollListener(Lcom/apple/android/music/library/FastScroller$d;)V

    .line 1298
    .line 1299
    .line 1300
    iget-object v3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->M:Lcom/apple/android/music/library/FastScroller;

    .line 1301
    .line 1302
    invoke-virtual {v3, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 1303
    .line 1304
    .line 1305
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->M:Lcom/apple/android/music/library/FastScroller;

    .line 1306
    .line 1307
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 1308
    .line 1309
    .line 1310
    new-instance v0, LIa/f;

    .line 1311
    .line 1312
    invoke-direct {v0}, LIa/f;-><init>()V

    .line 1313
    .line 1314
    .line 1315
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->Q:LIa/f;

    .line 1316
    .line 1317
    new-instance v0, Lf8/a;

    .line 1318
    .line 1319
    iget-object v3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->U:LZ6/d;

    .line 1320
    .line 1321
    iget-object v4, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 1322
    .line 1323
    invoke-virtual {v4}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 1324
    .line 1325
    .line 1326
    move-result-object v4

    .line 1327
    invoke-direct {v0, v3, v4, p3}, Lf8/a;-><init>(LZ6/d;Landroidx/recyclerview/widget/RecyclerView$n;Lcom/apple/android/music/common/R0;)V

    .line 1328
    .line 1329
    .line 1330
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->Y:Lf8/a;

    .line 1331
    .line 1332
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isAddMusicToPlaylistMode()Z

    .line 1333
    .line 1334
    .line 1335
    move-result p3

    .line 1336
    if-eqz p3, :cond_1f

    .line 1337
    .line 1338
    iget-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->Y:Lf8/a;

    .line 1339
    .line 1340
    iget-object p3, p3, Lf8/a;->c:LZ6/d;

    .line 1341
    .line 1342
    iput-boolean v1, p3, LZ6/d;->h:Z

    .line 1343
    .line 1344
    :cond_1f
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->O1()V

    .line 1345
    .line 1346
    .line 1347
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isAddMusicToPlaylistMode()Z

    .line 1348
    .line 1349
    .line 1350
    move-result p3

    .line 1351
    if-nez p3, :cond_20

    .line 1352
    .line 1353
    iget-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 1354
    .line 1355
    invoke-virtual {p3}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 1356
    .line 1357
    .line 1358
    move-result-object p3

    .line 1359
    instance-of p3, p3, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 1360
    .line 1361
    if-nez p3, :cond_20

    .line 1362
    .line 1363
    iget-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->Q:LIa/f;

    .line 1364
    .line 1365
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 1366
    .line 1367
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1368
    .line 1369
    .line 1370
    new-instance v1, Landroidx/recyclerview/widget/p;

    .line 1371
    .line 1372
    new-instance v3, LIa/e;

    .line 1373
    .line 1374
    invoke-direct {v3, p3, p0}, LIa/e;-><init>(LIa/f;Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V

    .line 1375
    .line 1376
    .line 1377
    invoke-direct {v1, v3}, Landroidx/recyclerview/widget/p;-><init>(Landroidx/recyclerview/widget/p$d;)V

    .line 1378
    .line 1379
    .line 1380
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/p;->i(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 1381
    .line 1382
    .line 1383
    :cond_20
    iget-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 1384
    .line 1385
    invoke-virtual {p3}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPlaylistErrorButtonLabelLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 1386
    .line 1387
    .line 1388
    move-result-object p3

    .line 1389
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 1390
    .line 1391
    .line 1392
    move-result-object v0

    .line 1393
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/b;

    .line 1394
    .line 1395
    invoke-direct {v1, p2, v2}, Lcom/apple/android/music/collection/mediaapi/fragment/b;-><init>(Ljava/lang/Object;I)V

    .line 1396
    .line 1397
    .line 1398
    invoke-virtual {p3, v0, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 1399
    .line 1400
    .line 1401
    iget-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 1402
    .line 1403
    invoke-virtual {p3}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getArtistWithNoContentLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 1404
    .line 1405
    .line 1406
    move-result-object p3

    .line 1407
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 1408
    .line 1409
    .line 1410
    move-result-object v0

    .line 1411
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/c;

    .line 1412
    .line 1413
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/collection/mediaapi/fragment/c;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V

    .line 1414
    .line 1415
    .line 1416
    invoke-virtual {p3, v0, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 1417
    .line 1418
    .line 1419
    iget-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 1420
    .line 1421
    invoke-virtual {p3}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getLibraryResponse()Landroidx/lifecycle/MutableLiveData;

    .line 1422
    .line 1423
    .line 1424
    move-result-object p3

    .line 1425
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 1426
    .line 1427
    .line 1428
    move-result-object v0

    .line 1429
    new-instance v1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$10;

    .line 1430
    .line 1431
    invoke-direct {v1, p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$10;-><init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V

    .line 1432
    .line 1433
    .line 1434
    invoke-virtual {p3, v0, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 1435
    .line 1436
    .line 1437
    iget-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 1438
    .line 1439
    invoke-virtual {p3}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getFastScrollerVisibleLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 1440
    .line 1441
    .line 1442
    move-result-object p3

    .line 1443
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 1444
    .line 1445
    .line 1446
    move-result-object v0

    .line 1447
    new-instance v1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$11;

    .line 1448
    .line 1449
    invoke-direct {v1, p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$11;-><init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V

    .line 1450
    .line 1451
    .line 1452
    invoke-virtual {p3, v0, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 1453
    .line 1454
    .line 1455
    iget-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 1456
    .line 1457
    invoke-virtual {p3}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isRefreshingLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 1458
    .line 1459
    .line 1460
    move-result-object p3

    .line 1461
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 1462
    .line 1463
    .line 1464
    move-result-object v0

    .line 1465
    new-instance v1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$12;

    .line 1466
    .line 1467
    invoke-direct {v1, p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$12;-><init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V

    .line 1468
    .line 1469
    .line 1470
    invoke-virtual {p3, v0, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 1471
    .line 1472
    .line 1473
    iget-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 1474
    .line 1475
    invoke-virtual {p3}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getRefreshLayoutEnabledLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 1476
    .line 1477
    .line 1478
    move-result-object p3

    .line 1479
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 1480
    .line 1481
    .line 1482
    move-result-object v0

    .line 1483
    new-instance v1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$13;

    .line 1484
    .line 1485
    invoke-direct {v1, p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$13;-><init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V

    .line 1486
    .line 1487
    .line 1488
    invoke-virtual {p3, v0, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 1489
    .line 1490
    .line 1491
    iget-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 1492
    .line 1493
    invoke-virtual {p3}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getErrorPageButtonVisible()Landroidx/lifecycle/MutableLiveData;

    .line 1494
    .line 1495
    .line 1496
    move-result-object p3

    .line 1497
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 1498
    .line 1499
    .line 1500
    move-result-object v0

    .line 1501
    new-instance v1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$14;

    .line 1502
    .line 1503
    invoke-direct {v1, p0, p2}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$14;-><init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;Lcom/apple/android/music/common/views/CustomTextButton;)V

    .line 1504
    .line 1505
    .line 1506
    invoke-virtual {p3, v0, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 1507
    .line 1508
    .line 1509
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 1510
    .line 1511
    invoke-virtual {p2}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getErrorTitleLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 1512
    .line 1513
    .line 1514
    move-result-object p2

    .line 1515
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 1516
    .line 1517
    .line 1518
    move-result-object p3

    .line 1519
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$15;

    .line 1520
    .line 1521
    invoke-direct {v0, p0, v5}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$15;-><init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;Landroid/widget/TextView;)V

    .line 1522
    .line 1523
    .line 1524
    invoke-virtual {p2, p3, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 1525
    .line 1526
    .line 1527
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 1528
    .line 1529
    invoke-virtual {p2}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getErrorDescriptionLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 1530
    .line 1531
    .line 1532
    move-result-object p2

    .line 1533
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 1534
    .line 1535
    .line 1536
    move-result-object p3

    .line 1537
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$16;

    .line 1538
    .line 1539
    invoke-direct {v0, p0, v6}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$16;-><init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;Landroid/widget/TextView;)V

    .line 1540
    .line 1541
    .line 1542
    invoke-virtual {p2, p3, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 1543
    .line 1544
    .line 1545
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 1546
    .line 1547
    invoke-virtual {p2}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isErrorLayoutVisibleLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 1548
    .line 1549
    .line 1550
    move-result-object p2

    .line 1551
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 1552
    .line 1553
    .line 1554
    move-result-object p3

    .line 1555
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$17;

    .line 1556
    .line 1557
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$17;-><init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V

    .line 1558
    .line 1559
    .line 1560
    invoke-virtual {p2, p3, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 1561
    .line 1562
    .line 1563
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 1564
    .line 1565
    invoke-virtual {p2}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getInvalidateOptionMenuLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 1566
    .line 1567
    .line 1568
    move-result-object p2

    .line 1569
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 1570
    .line 1571
    .line 1572
    move-result-object p3

    .line 1573
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/d;

    .line 1574
    .line 1575
    invoke-direct {v0, p0, v2}, Lcom/apple/android/music/collection/mediaapi/fragment/d;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V

    .line 1576
    .line 1577
    .line 1578
    invoke-virtual {p2, p3, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 1579
    .line 1580
    .line 1581
    iget-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 1582
    .line 1583
    invoke-virtual {p2}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getDisableArtistDetailPageHeaderLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 1584
    .line 1585
    .line 1586
    move-result-object p2

    .line 1587
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 1588
    .line 1589
    .line 1590
    move-result-object p3

    .line 1591
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/e;

    .line 1592
    .line 1593
    invoke-direct {v0, p0, v2}, Lcom/apple/android/music/collection/mediaapi/fragment/e;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V

    .line 1594
    .line 1595
    .line 1596
    invoke-virtual {p2, p3, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 1597
    .line 1598
    .line 1599
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isMetricEnabled()Z

    .line 1600
    .line 1601
    .line 1602
    move-result p2

    .line 1603
    if-eqz p2, :cond_21

    .line 1604
    .line 1605
    sget-object p2, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 1606
    .line 1607
    invoke-static {p0, v7}, Lcom/apple/android/music/metrics/c;->i(Ljava/lang/Object;Ljava/util/Map;)V

    .line 1608
    .line 1609
    .line 1610
    :cond_21
    return-object p1

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->m0:LHh/i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LHh/i;->e()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->m0:LHh/i;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->g0:LN8/d;

    .line 21
    .line 22
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->f0:Lcom/apple/android/music/common/banner/ActionBannerViewModel;

    .line 23
    .line 24
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 25
    .line 26
    invoke-super {p0}, Lcom/apple/android/music/library/fragments/g0;->onDestroy()V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final onDestroyView()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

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
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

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
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->b0:Landroid/os/Parcelable;

    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    iput-boolean v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->T:Z

    .line 25
    .line 26
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->X:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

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
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->M:Lcom/apple/android/music/library/FastScroller;

    .line 35
    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    iget-object v2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 39
    .line 40
    if-eqz v2, :cond_2

    .line 41
    .line 42
    invoke-virtual {v0}, Lcom/apple/android/music/library/FastScroller;->getScrollListener()Lcom/apple/android/music/library/FastScroller$d;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    if-eqz v0, :cond_2

    .line 47
    .line 48
    iget-object v2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 49
    .line 50
    invoke-virtual {v2, v0}, Landroidx/recyclerview/widget/RecyclerView;->l0(Landroidx/recyclerview/widget/RecyclerView$s;)V

    .line 51
    .line 52
    .line 53
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 54
    .line 55
    if-eqz v0, :cond_3

    .line 56
    .line 57
    iget-object v2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->s0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$f;

    .line 58
    .line 59
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/RecyclerView;->l0(Landroidx/recyclerview/widget/RecyclerView$s;)V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 63
    .line 64
    iget-object v2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->u0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$k;

    .line 65
    .line 66
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/RecyclerView;->k0(Landroidx/recyclerview/widget/RecyclerView$r;)V

    .line 67
    .line 68
    .line 69
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 70
    .line 71
    if-eqz v0, :cond_4

    .line 72
    .line 73
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->k0()V

    .line 74
    .line 75
    .line 76
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->U:LZ6/d;

    .line 77
    .line 78
    if-eqz v0, :cond_5

    .line 79
    .line 80
    iput-object v1, v0, LZ6/d;->n:Ll7/b;

    .line 81
    .line 82
    iput-object v1, v0, LZ6/d;->d:LZ6/f;

    .line 83
    .line 84
    iput-object v1, v0, LZ6/d;->k:Lcom/apple/android/music/common/R0;

    .line 85
    .line 86
    iput-object v1, v0, LZ6/d;->e:Lcom/apple/android/music/common/x;

    .line 87
    .line 88
    iput-object v1, v0, LZ6/d;->f:Lf8/g;

    .line 89
    .line 90
    :cond_5
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 91
    .line 92
    if-eqz v0, :cond_6

    .line 93
    .line 94
    iput-object v1, v0, Lcom/apple/android/music/common/r;->a:LZ6/f;

    .line 95
    .line 96
    iput-object v1, v0, Lh9/c;->b0:Lcom/apple/android/music/library/model/LibrarySections;

    .line 97
    .line 98
    :cond_6
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->Y:Lf8/a;

    .line 99
    .line 100
    if-eqz v0, :cond_7

    .line 101
    .line 102
    iput-object v1, v0, Lf8/a;->a:Landroidx/recyclerview/widget/RecyclerView$n;

    .line 103
    .line 104
    iput-object v1, v0, Lf8/a;->b:LZ6/f;

    .line 105
    .line 106
    iput-object v1, v0, Lf8/a;->c:LZ6/d;

    .line 107
    .line 108
    :cond_7
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->Q:LIa/f;

    .line 109
    .line 110
    if-eqz v0, :cond_8

    .line 111
    .line 112
    iput-object v1, v0, LIa/f;->a:LZ6/f;

    .line 113
    .line 114
    :cond_8
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 115
    .line 116
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 117
    .line 118
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->X:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 119
    .line 120
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->M:Lcom/apple/android/music/library/FastScroller;

    .line 121
    .line 122
    iput-object v1, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->h:Landroid/view/View;

    .line 123
    .line 124
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->j0:Landroid/view/View;

    .line 125
    .line 126
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->d0:Lcom/apple/android/music/common/views/Loader;

    .line 127
    .line 128
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->Q:LIa/f;

    .line 129
    .line 130
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->U:LZ6/d;

    .line 131
    .line 132
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->V:Lh9/c;

    .line 133
    .line 134
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->W:Lcom/apple/android/music/common/x;

    .line 135
    .line 136
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->Y:Lf8/a;

    .line 137
    .line 138
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->Z:Le9/a;

    .line 139
    .line 140
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->i0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 141
    .line 142
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->k0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 143
    .line 144
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->l0:Landroid/widget/LinearLayout;

    .line 145
    .line 146
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->h0:Lcom/google/android/material/appbar/AppBarLayout;

    .line 147
    .line 148
    iput-object v1, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->j:Landroid/widget/RelativeLayout;

    .line 149
    .line 150
    invoke-super {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->onDestroyView()V

    .line 151
    .line 152
    .line 153
    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/common/event/MediaControllerReadyEvent;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->M1()V

    .line 2
    .line 3
    .line 4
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
    const v1, 0x7f0a083b

    .line 6
    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 20
    .line 21
    invoke-virtual {v1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getParentPidForNewPlaylists()J

    .line 22
    .line 23
    .line 24
    move-result-wide v3

    .line 25
    invoke-virtual {p1, v0, v3, v4}, Lcom/apple/android/music/library2/LibraryViewModel;->createNewPlaylist(Landroid/content/Context;J)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    sget-object p1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 33
    .line 34
    sget-object v0, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->SELECT:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 35
    .line 36
    const-string v1, "NewPlaylist"

    .line 37
    .line 38
    const/4 v3, 0x0

    .line 39
    invoke-static {p0, p1, v0, v1, v3}, Lcom/apple/android/music/metrics/b;->v(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 40
    .line 41
    .line 42
    return v2

    .line 43
    :cond_0
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    const v1, 0x7f0a03d9

    .line 48
    .line 49
    .line 50
    if-ne v0, v1, :cond_1

    .line 51
    .line 52
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->K1(Landroid/content/Context;)V

    .line 57
    .line 58
    .line 59
    return v2

    .line 60
    :cond_1
    invoke-super {p0, p1}, Lcom/apple/android/music/library/fragments/g0;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 61
    .line 62
    .line 63
    move-result p0

    .line 64
    return p0
.end method

.method public final onPause()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/o;->onPause()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->dismissKeyboard()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->setHasOptionsMenu(Z)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final onPrepareOptionsMenu(Landroid/view/Menu;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getDetailTypeSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lcom/apple/android/music/library/model/LibrarySections;->PLAYLISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    const v0, 0x7f0a083b

    .line 13
    .line 14
    .line 15
    invoke-interface {p1, v0}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-interface {v0, v2}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getLibrarySectionToShowAlbumSubSection()Lcom/apple/android/music/library/model/LibrarySections;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sget-object v1, Lcom/apple/android/music/library/model/LibrarySections;->ARTISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 31
    .line 32
    if-ne v0, v1, :cond_4

    .line 33
    .line 34
    const v0, 0x7f0a03d9

    .line 35
    .line 36
    .line 37
    invoke-interface {p1, v0}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    if-eqz v0, :cond_4

    .line 42
    .line 43
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 44
    .line 45
    invoke-virtual {v1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isFavoritedArtist()Z

    .line 46
    .line 47
    .line 48
    invoke-interface {v0}, Landroid/view/MenuItem;->getActionView()Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    if-eqz v1, :cond_3

    .line 53
    .line 54
    const v3, 0x7f0a03d8

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    check-cast v1, Landroid/widget/ImageView;

    .line 62
    .line 63
    if-eqz v1, :cond_3

    .line 64
    .line 65
    iget-object v3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 66
    .line 67
    invoke-virtual {v3}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isFavoritedArtist()Z

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    if-eqz v3, :cond_1

    .line 72
    .line 73
    const v3, 0x7f140255

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0, v3}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    goto :goto_0

    .line 81
    :cond_1
    const v3, 0x7f140253

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0, v3}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    :goto_0
    invoke-virtual {v1, v3}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 89
    .line 90
    .line 91
    iget-object v3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 92
    .line 93
    invoke-virtual {v3}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isFavoritedArtist()Z

    .line 94
    .line 95
    .line 96
    move-result v3

    .line 97
    if-eqz v3, :cond_2

    .line 98
    .line 99
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    const v4, 0x7f0805e6

    .line 104
    .line 105
    .line 106
    invoke-virtual {v3, v4}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    goto :goto_1

    .line 111
    :cond_2
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    const v4, 0x7f0805e5

    .line 116
    .line 117
    .line 118
    invoke-virtual {v3, v4}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    :goto_1
    invoke-virtual {v1, v3}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 123
    .line 124
    .line 125
    :cond_3
    invoke-interface {v0, v2}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    .line 126
    .line 127
    .line 128
    :cond_4
    invoke-super {p0, p1}, Lcom/apple/android/music/library/fragments/g0;->onPrepareOptionsMenu(Landroid/view/Menu;)V

    .line 129
    .line 130
    .line 131
    const v0, 0x7f0a0081

    .line 132
    .line 133
    .line 134
    invoke-interface {p1, v0}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    if-eqz p1, :cond_5

    .line 139
    .line 140
    invoke-interface {p1}, Landroid/view/MenuItem;->isVisible()Z

    .line 141
    .line 142
    .line 143
    move-result p1

    .line 144
    if-eqz p1, :cond_5

    .line 145
    .line 146
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->v0:Landroidx/lifecycle/K;

    .line 147
    .line 148
    if-eqz p1, :cond_5

    .line 149
    .line 150
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->f0:Lcom/apple/android/music/common/banner/ActionBannerViewModel;

    .line 151
    .line 152
    invoke-virtual {v0}, Lcom/apple/android/music/common/banner/ActionBannerViewModel;->getSortBubbleTipVisibilityLiveResult()Landroidx/lifecycle/H;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 157
    .line 158
    .line 159
    move-result-object p0

    .line 160
    invoke-virtual {v0, p0, p1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 161
    .line 162
    .line 163
    :cond_5
    return-void
.end method

.method public final onRemoveFromLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->loadData()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final onRemoveOfflineAvailableSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V
    .locals 1

    .line 1
    iget p1, p1, LE9/b;->c:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPageContentType()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eq p1, v0, :cond_1

    .line 10
    .line 11
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isHasMixedContentTypes()Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-void

    .line 21
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->loadData()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final onResume()V
    .locals 4

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->isHasConnectivity()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    invoke-static {v2}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eq v0, v1, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L1()V

    .line 28
    .line 29
    .line 30
    :cond_0
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->c0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$m;

    .line 37
    .line 38
    if-eqz v1, :cond_1

    .line 39
    .line 40
    invoke-virtual {v0}, LJ4/B;->i0()Lz3/y;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {v1, v2}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$m;->onMediaMetadataChanged(Lz3/y;)V

    .line 45
    .line 46
    .line 47
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->c0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$m;

    .line 48
    .line 49
    const/4 v2, 0x4

    .line 50
    filled-new-array {v2}, [I

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-static {v2}, Lcom/apple/android/music/player/f1;->c([I)Lz3/F$b;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-virtual {v1, v0, v2}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$m;->onEvents(Lz3/F;Lz3/F$b;)V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->M1()V

    .line 63
    .line 64
    .line 65
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-eqz v0, :cond_2

    .line 70
    .line 71
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/g0;->getOptionsMenuLayout()I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-eqz v0, :cond_2

    .line 76
    .line 77
    const/4 v0, 0x1

    .line 78
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->setHasOptionsMenu(Z)V

    .line 79
    .line 80
    .line 81
    :cond_2
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    if-eqz v0, :cond_3

    .line 86
    .line 87
    new-instance v1, Lcom/apple/android/music/common/activity/c;

    .line 88
    .line 89
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    new-instance v3, Lcom/apple/android/music/library/fragments/y;

    .line 94
    .line 95
    invoke-direct {v3, p0}, Lcom/apple/android/music/library/fragments/y;-><init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V

    .line 96
    .line 97
    .line 98
    invoke-direct {v1, v2, v0, v3}, Lcom/apple/android/music/common/activity/c;-><init>(Landroidx/lifecycle/C;Landroidx/fragment/app/t;Loi/l;)V

    .line 99
    .line 100
    .line 101
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->loadData()V

    .line 102
    .line 103
    .line 104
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
    iget-boolean v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->T:Z

    .line 14
    .line 15
    const-string v1, "recycler_state"

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->b0:Landroid/os/Parcelable;

    .line 20
    .line 21
    invoke-virtual {p1, v1, p0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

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
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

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
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget p1, p1, Lcom/apple/android/music/medialibrary/events/SetOfflineAvailableSuccessMLEvent;->d:I

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPageContentType()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-ne p1, v0, :cond_1

    .line 18
    .line 19
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->loadData()V

    .line 20
    .line 21
    .line 22
    :cond_1
    return-void
.end method

.method public final onStart()V
    .locals 6

    .line 1
    const/4 v0, 0x7

    .line 2
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/a;->onStart()V

    .line 3
    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 6
    .line 7
    invoke-virtual {v1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->onStart()V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->U:LZ6/d;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iget-object v2, v1, LZ6/d;->m:LN8/d;

    .line 15
    .line 16
    if-nez v2, :cond_0

    .line 17
    .line 18
    iget-object v2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->g0:LN8/d;

    .line 19
    .line 20
    iput-object v2, v1, LZ6/d;->m:LN8/d;

    .line 21
    .line 22
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 29
    .line 30
    invoke-virtual {v1}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isTopLibrarySection()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_2

    .line 35
    .line 36
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->h0:Lcom/google/android/material/appbar/AppBarLayout;

    .line 37
    .line 38
    invoke-virtual {v1, p0}, Lcom/google/android/material/appbar/AppBarLayout;->a(Lcom/google/android/material/appbar/AppBarLayout$g;)V

    .line 39
    .line 40
    .line 41
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 42
    .line 43
    invoke-virtual {v1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPageContentType()I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_8

    .line 48
    .line 49
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 50
    .line 51
    invoke-virtual {v1}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->getSectionToDetail()I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    const/16 v2, 0x1a

    .line 56
    .line 57
    if-eq v1, v2, :cond_8

    .line 58
    .line 59
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->i0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 60
    .line 61
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    const/4 v2, 0x0

    .line 66
    if-eqz v1, :cond_3

    .line 67
    .line 68
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->i0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 69
    .line 70
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 71
    .line 72
    .line 73
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    const/4 v3, 0x2

    .line 78
    if-eqz v1, :cond_5

    .line 79
    .line 80
    iget-object v1, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->j:Landroid/widget/RelativeLayout;

    .line 81
    .line 82
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    check-cast v1, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 87
    .line 88
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    const v5, 0x7f07013a

    .line 93
    .line 94
    .line 95
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getDimension(I)F

    .line 96
    .line 97
    .line 98
    move-result v4

    .line 99
    float-to-int v4, v4

    .line 100
    sget v5, Lcom/apple/android/music/utils/f1;->a:I

    .line 101
    .line 102
    sget-object v5, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 103
    .line 104
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 105
    .line 106
    .line 107
    move-result-object v5

    .line 108
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 109
    .line 110
    .line 111
    move-result-object v5

    .line 112
    invoke-virtual {v5}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 113
    .line 114
    .line 115
    move-result-object v5

    .line 116
    iget v5, v5, Landroid/content/res/Configuration;->orientation:I

    .line 117
    .line 118
    if-ne v5, v3, :cond_4

    .line 119
    .line 120
    invoke-static {}, Lcom/apple/android/music/utils/f1;->g()Landroid/util/DisplayMetrics;

    .line 121
    .line 122
    .line 123
    move-result-object v4

    .line 124
    iget v4, v4, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 125
    .line 126
    invoke-static {}, Lcom/apple/android/music/utils/f1;->g()Landroid/util/DisplayMetrics;

    .line 127
    .line 128
    .line 129
    move-result-object v5

    .line 130
    iget v5, v5, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 131
    .line 132
    sub-int/2addr v4, v5

    .line 133
    invoke-static {v4}, Ljava/lang/Math;->abs(I)I

    .line 134
    .line 135
    .line 136
    move-result v4

    .line 137
    div-int/2addr v4, v3

    .line 138
    :cond_4
    iput v4, v1, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 139
    .line 140
    iput v4, v1, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 141
    .line 142
    iget-object v4, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->j:Landroid/widget/RelativeLayout;

    .line 143
    .line 144
    invoke-virtual {v4, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 145
    .line 146
    .line 147
    :cond_5
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->i0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 148
    .line 149
    invoke-virtual {v1, v2}, Landroidx/appcompat/widget/SearchView;->setIconifiedByDefault(Z)V

    .line 150
    .line 151
    .line 152
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->i0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 153
    .line 154
    iget-object v2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 155
    .line 156
    invoke-virtual {v2}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getSearchViewContentDescription()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    invoke-virtual {v1, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 161
    .line 162
    .line 163
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->i0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 164
    .line 165
    iget-object v2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 166
    .line 167
    invoke-virtual {v2}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getSearchViewQueryHint()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v2

    .line 171
    invoke-virtual {v1, v2}, Landroidx/appcompat/widget/SearchView;->setQueryHint(Ljava/lang/CharSequence;)V

    .line 172
    .line 173
    .line 174
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->i0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 175
    .line 176
    const v2, 0x7f0a098a

    .line 177
    .line 178
    .line 179
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    check-cast v1, Landroid/widget/EditText;

    .line 184
    .line 185
    if-eqz v1, :cond_6

    .line 186
    .line 187
    invoke-virtual {v1, v3}, Landroid/view/View;->setTextDirection(I)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v1, v3}, Landroid/view/View;->setTextAlignment(I)V

    .line 191
    .line 192
    .line 193
    :cond_6
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->i0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 194
    .line 195
    new-instance v2, Lcom/apple/android/music/library/fragments/r;

    .line 196
    .line 197
    invoke-direct {v2, p0}, Lcom/apple/android/music/library/fragments/r;-><init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v1, v2}, Landroidx/appcompat/widget/SearchView;->setOnQueryTextFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 201
    .line 202
    .line 203
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->m0:LHh/i;

    .line 204
    .line 205
    if-eqz v1, :cond_7

    .line 206
    .line 207
    invoke-virtual {v1}, LHh/i;->e()Z

    .line 208
    .line 209
    .line 210
    move-result v1

    .line 211
    if-nez v1, :cond_7

    .line 212
    .line 213
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->m0:LHh/i;

    .line 214
    .line 215
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 216
    .line 217
    .line 218
    invoke-static {v1}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 219
    .line 220
    .line 221
    :cond_7
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->i0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 222
    .line 223
    invoke-static {v1}, Lcom/apple/android/music/search/f;->a(Landroidx/appcompat/widget/SearchView;)LXh/b;

    .line 224
    .line 225
    .line 226
    move-result-object v1

    .line 227
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 228
    .line 229
    invoke-virtual {v1}, Lzh/i;->n()LKh/r;

    .line 230
    .line 231
    .line 232
    move-result-object v1

    .line 233
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 234
    .line 235
    .line 236
    move-result-object v3

    .line 237
    invoke-virtual {v1, v3}, Lzh/i;->i(Lzh/l;)LKh/p;

    .line 238
    .line 239
    .line 240
    move-result-object v1

    .line 241
    const-wide/16 v3, 0xfa

    .line 242
    .line 243
    invoke-virtual {v1, v3, v4, v2}, Lzh/i;->e(JLjava/util/concurrent/TimeUnit;)LKh/c;

    .line 244
    .line 245
    .line 246
    move-result-object v1

    .line 247
    new-instance v2, LJ4/S;

    .line 248
    .line 249
    invoke-direct {v2, p0, v0}, LJ4/S;-><init>(Ljava/lang/Object;I)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {v1, v2}, Lzh/i;->m(LDh/g;)Lzh/i;

    .line 253
    .line 254
    .line 255
    move-result-object v1

    .line 256
    new-instance v2, LH/a;

    .line 257
    .line 258
    invoke-direct {v2, v0}, LH/a;-><init>(I)V

    .line 259
    .line 260
    .line 261
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 262
    .line 263
    .line 264
    new-instance v0, LKh/q;

    .line 265
    .line 266
    invoke-direct {v0, v1, v2}, LKh/q;-><init>(Lzh/i;LDh/g;)V

    .line 267
    .line 268
    .line 269
    sget-object v1, LFh/a;->d:LFh/a$e;

    .line 270
    .line 271
    sget-object v2, LFh/a;->e:LFh/a$j;

    .line 272
    .line 273
    invoke-virtual {v0, v1, v2}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 274
    .line 275
    .line 276
    move-result-object v0

    .line 277
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->m0:LHh/i;

    .line 278
    .line 279
    :cond_8
    return-void
.end method

.method public final onStop()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->onStop()V

    .line 2
    .line 3
    .line 4
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->c0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$m;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0, v1}, LJ4/B;->m(Lz3/F$c;)V

    .line 15
    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->c0:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$m;

    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->m0:LHh/i;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {v0}, LHh/i;->e()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->m0:LHh/i;

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    invoke-static {v0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 36
    .line 37
    .line 38
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->h0:Lcom/google/android/material/appbar/AppBarLayout;

    .line 39
    .line 40
    iget-object v0, v0, Lcom/google/android/material/appbar/AppBarLayout;->h:Ljava/util/ArrayList;

    .line 41
    .line 42
    if-eqz v0, :cond_2

    .line 43
    .line 44
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 48
    .line 49
    const/4 v0, 0x1

    .line 50
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->setForceReloadData(Z)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 5
    .line 6
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    instance-of p1, p1, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 11
    .line 12
    const/4 p2, 0x1

    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isShowAlbumsListForContentType()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 24
    .line 25
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 30
    .line 31
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPageContentType()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    new-instance v1, Lcom/apple/android/music/library/fragments/v;

    .line 38
    .line 39
    invoke-direct {v1, p0, v0}, Lcom/apple/android/music/library/fragments/v;-><init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;I)V

    .line 40
    .line 41
    .line 42
    iput-boolean p2, v1, Landroidx/recyclerview/widget/GridLayoutManager$c;->c:Z

    .line 43
    .line 44
    iput-boolean p2, v1, Landroidx/recyclerview/widget/GridLayoutManager$c;->d:Z

    .line 45
    .line 46
    iput-object v1, p1, Landroidx/recyclerview/widget/GridLayoutManager;->n0:Landroidx/recyclerview/widget/GridLayoutManager$c;

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 50
    .line 51
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    check-cast p1, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 56
    .line 57
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 58
    .line 59
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPageContentType()I

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->D1(Landroidx/recyclerview/widget/GridLayoutManager;I)V

    .line 64
    .line 65
    .line 66
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->isAddMusicMode()Z

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    if-nez p1, :cond_3

    .line 71
    .line 72
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 73
    .line 74
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-virtual {v1}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->getContainerBottomGradientOverlayColor()Landroidx/lifecycle/H;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-static {p1, v0, v1}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a;->a(Landroidx/recyclerview/widget/RecyclerView;Landroidx/lifecycle/C;Landroidx/lifecycle/H;)V

    .line 87
    .line 88
    .line 89
    sget-object p1, Lcom/apple/android/music/library/fragments/h;->a:Lcom/apple/android/music/library/fragments/h;

    .line 90
    .line 91
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    if-eqz p1, :cond_2

    .line 96
    .line 97
    const v0, 0x7f0a0156

    .line 98
    .line 99
    .line 100
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    check-cast p1, Leightbitlab/com/blurview/BlurTarget;

    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_2
    const/4 p1, 0x0

    .line 108
    :goto_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    if-eqz v0, :cond_3

    .line 113
    .line 114
    const v1, 0x7f0a03f4

    .line 115
    .line 116
    .line 117
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    check-cast v0, Landroidx/compose/ui/platform/ComposeView;

    .line 122
    .line 123
    if-eqz v0, :cond_3

    .line 124
    .line 125
    sget-object v1, Lp1/i1$c;->a:Lp1/i1$c;

    .line 126
    .line 127
    invoke-virtual {v0, v1}, Lp1/a;->setViewCompositionStrategy(Lp1/i1;)V

    .line 128
    .line 129
    .line 130
    new-instance v1, Lcom/apple/android/music/library/fragments/l;

    .line 131
    .line 132
    invoke-direct {v1, p1, p0}, Lcom/apple/android/music/library/fragments/l;-><init>(Leightbitlab/com/blurview/BlurTarget;Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V

    .line 133
    .line 134
    .line 135
    new-instance p1, LH0/h;

    .line 136
    .line 137
    const v2, -0x556ec55c

    .line 138
    .line 139
    .line 140
    invoke-direct {p1, v2, v1, p2}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v0, p1}, Landroidx/compose/ui/platform/ComposeView;->setContent(Loi/p;)V

    .line 144
    .line 145
    .line 146
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 147
    .line 148
    invoke-virtual {p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getSearchResultsPageLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 153
    .line 154
    .line 155
    move-result-object p2

    .line 156
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$19;

    .line 157
    .line 158
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$19;-><init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {p1, p2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 162
    .line 163
    .line 164
    return-void
.end method

.method public final p(Lcom/google/android/material/appbar/AppBarLayout;I)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/library/LibrarySortOptionsViewModel;->isArtistDetailPage()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_2

    .line 8
    .line 9
    iget-object p1, p0, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->j:Landroid/widget/RelativeLayout;

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-nez p1, :cond_1

    .line 16
    .line 17
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->i0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/view/View;->hasFocus()Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    const p2, 0x7f0703c6

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    float-to-int p2, p1

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    const v0, 0x7f0701e5

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getDimension(I)F

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    const v0, 0x7f0701e6

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getDimension(I)F

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    if-eqz p1, :cond_3

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 68
    .line 69
    iget-object p1, p1, Lq8/s8;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 70
    .line 71
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 72
    .line 73
    .line 74
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    invoke-static {p0}, LM9/p;->j(Landroid/content/Context;)Landroidx/fragment/app/o;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    if-nez p0, :cond_4

    .line 83
    .line 84
    :goto_1
    return-void

    .line 85
    :cond_4
    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    .line 86
    .line 87
    .line 88
    return-void
.end method

.method public final refreshAdapter(I)V
    .locals 0

    .line 1
    if-gez p1, :cond_0

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$f;->g()V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 14
    .line 15
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$f;->h(I)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final reloadFromFavoriteUpdateEvent(Lcom/apple/android/music/common/v0;)V
    .locals 1

    .line 1
    iget-object p1, p1, Lcom/apple/android/music/common/v0;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isFragmentFinishing()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->getPageContentType()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-static {p1}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->a(Ljava/lang/Integer;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 28
    .line 29
    const/4 v0, 0x1

    .line 30
    invoke-virtual {p1, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->setForceReloadData(Z)V

    .line 31
    .line 32
    .line 33
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->loadData()V

    .line 36
    .line 37
    .line 38
    :cond_0
    return-void
.end method

.method public final s1()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final scrollToTop()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L:Lcom/apple/android/music/common/recyclerview/SafeRecyclerView;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView;->q0(I)V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public final setUserVisibleHint(Z)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->setUserVisibleHint(Z)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {v0, p1, p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->setUserVisibleHint(ZLandroid/os/Bundle;)V

    .line 13
    .line 14
    .line 15
    :cond_0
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
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->updateDownloadMusicMode(Landroid/os/Bundle;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->onDownloadedLibraryStateChanged()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->x1()V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public final u1()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->L1()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final w1()Ljava/lang/Class;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "Lcom/apple/android/music/library/LibraryDetailsViewModel;",
            ">;"
        }
    .end annotation

    .line 1
    const-class p0, Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 2
    .line 3
    return-object p0
.end method

.method public final x1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-virtual {v0, v1}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->setForceReloadData(Z)V

    .line 7
    .line 8
    .line 9
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->loadData()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final z1(I)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/library/fragments/g0;->z1(I)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->invalidateOptionsMenu()V

    .line 7
    .line 8
    .line 9
    return-void
.end method
