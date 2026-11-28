.class public final Lcom/apple/android/music/search2/RecentlySearchedFragment;
.super LDa/a;
.source "MusicApp"

# interfaces
.implements LHa/b;
.implements LHa/c;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "Lcom/apple/android/music/search2/RecentlySearchedFragment;",
        "LDa/a;",
        "LHa/b;",
        "LHa/c;",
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
.field public static final synthetic m0:I


# instance fields
.field public f0:Lq8/Ob;

.field public g0:Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;

.field public h0:LGa/d;

.field public i0:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

.field public j0:Lcom/apple/android/music/search2/RecentlySearchedFragment$a;

.field public final k0:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final l0:Landroidx/lifecycle/d0;


# direct methods
.method public constructor <init>()V
    .locals 8

    .line 1
    invoke-direct {p0}, LDa/a;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x4

    .line 5
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v0, 0x6

    .line 10
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    const/4 v0, 0x3

    .line 15
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    const/4 v0, 0x1

    .line 20
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    const/16 v0, 0x24

    .line 25
    .line 26
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    const/4 v0, 0x2

    .line 31
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object v6

    .line 35
    const/4 v0, 0x5

    .line 36
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object v7

    .line 40
    filled-new-array/range {v1 .. v7}, [Ljava/lang/Integer;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-static {v0}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iput-object v0, p0, Lcom/apple/android/music/search2/RecentlySearchedFragment;->k0:Ljava/util/Set;

    .line 49
    .line 50
    new-instance v0, LF7/b;

    .line 51
    .line 52
    const/4 v1, 0x3

    .line 53
    invoke-direct {v0, p0, v1}, LF7/b;-><init>(Ljava/lang/Object;I)V

    .line 54
    .line 55
    .line 56
    new-instance v1, Lcom/apple/android/music/search2/RecentlySearchedFragment$b;

    .line 57
    .line 58
    invoke-direct {v1, p0}, Lcom/apple/android/music/search2/RecentlySearchedFragment$b;-><init>(Lcom/apple/android/music/search2/RecentlySearchedFragment;)V

    .line 59
    .line 60
    .line 61
    sget-object v2, Lai/m;->NONE:Lai/m;

    .line 62
    .line 63
    new-instance v3, Lcom/apple/android/music/search2/RecentlySearchedFragment$c;

    .line 64
    .line 65
    invoke-direct {v3, v1}, Lcom/apple/android/music/search2/RecentlySearchedFragment$c;-><init>(Lcom/apple/android/music/search2/RecentlySearchedFragment$b;)V

    .line 66
    .line 67
    .line 68
    invoke-static {v2, v3}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 73
    .line 74
    const-class v3, Lcom/apple/android/music/search2/RecentlySearchedViewModel;

    .line 75
    .line 76
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    new-instance v3, Lcom/apple/android/music/search2/RecentlySearchedFragment$d;

    .line 81
    .line 82
    invoke-direct {v3, v1}, Lcom/apple/android/music/search2/RecentlySearchedFragment$d;-><init>(Lai/k;)V

    .line 83
    .line 84
    .line 85
    new-instance v4, Lcom/apple/android/music/search2/RecentlySearchedFragment$e;

    .line 86
    .line 87
    invoke-direct {v4, v1}, Lcom/apple/android/music/search2/RecentlySearchedFragment$e;-><init>(Lai/k;)V

    .line 88
    .line 89
    .line 90
    invoke-static {p0, v2, v3, v4, v0}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    iput-object v0, p0, Lcom/apple/android/music/search2/RecentlySearchedFragment;->l0:Landroidx/lifecycle/d0;

    .line 95
    .line 96
    return-void
.end method


# virtual methods
.method public final B1()Lt8/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search2/RecentlySearchedFragment;->g0:Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;->getContainerDownloadProgressListener()Lt8/c;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public final C0(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 2

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/search2/RecentlySearchedFragment;->I1()Lcom/apple/android/music/search2/RecentlySearchedViewModel;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    if-eqz p0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/search/Search2ViewModel;->getPlaylistSession()LJ9/a;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    if-eqz p0, :cond_0

    .line 26
    .line 27
    const/16 v0, 0x8

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    invoke-static {p0, p1, v1, p2, v0}, LJ9/a;->e(LJ9/a;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;II)V

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void
.end method

.method public final I1()Lcom/apple/android/music/search2/RecentlySearchedViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search2/RecentlySearchedFragment;->l0:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/search2/RecentlySearchedViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final U0(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 1

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/search2/RecentlySearchedFragment;->I1()Lcom/apple/android/music/search2/RecentlySearchedViewModel;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/search/Search2ViewModel;->getPlaylistSession()LJ9/a;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    if-eqz p0, :cond_0

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    invoke-interface {p0, p1, v0}, LJ9/a;->n(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public final Y(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    const-wide/16 v2, 0x0

    .line 12
    .line 13
    cmp-long v0, v0, v2

    .line 14
    .line 15
    if-gtz v0, :cond_1

    .line 16
    .line 17
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/search2/RecentlySearchedFragment;->I1()Lcom/apple/android/music/search2/RecentlySearchedViewModel;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    if-eqz p0, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search/Search2ViewModel;->getPid(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    return-void
.end method

.method public final Y0(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z
    .locals 0

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lcom/apple/android/music/search2/RecentlySearchedFragment;->I1()Lcom/apple/android/music/search2/RecentlySearchedViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/search/Search2ViewModel;->getPlaylistSession()LJ9/a;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    :goto_0
    if-eqz p0, :cond_4

    .line 14
    .line 15
    invoke-interface {p0}, LJ9/a;->C()Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-eqz p0, :cond_4

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    instance-of p0, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 26
    .line 27
    if-eqz p0, :cond_4

    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isAvailable()Z

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    if-eqz p0, :cond_3

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 40
    .line 41
    if-eqz p0, :cond_2

    .line 42
    .line 43
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getEndPointType()Ljava/lang/Integer;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    if-nez p0, :cond_1

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 51
    .line 52
    .line 53
    move-result p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 54
    const/4 p1, 0x2

    .line 55
    if-ne p0, p1, :cond_2

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_2
    :goto_1
    const/4 p0, 0x1

    .line 59
    return p0

    .line 60
    :cond_3
    :goto_2
    const/4 p0, 0x0

    .line 61
    return p0

    .line 62
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isAvailable()Z

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    return p0

    .line 67
    :catch_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isAvailable()Z

    .line 68
    .line 69
    .line 70
    move-result p0

    .line 71
    return p0
.end method

.method public final adapterAllowsExternalRefresh()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final c0()V
    .locals 3

    .line 1
    invoke-static {}, LA/b;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget-object v0, LQb/a;->a:LQb/a;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-static {}, LQb/a;->j()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-static {p0}, Lcom/apple/android/music/common/r;->u0(Landroid/app/Activity;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    new-instance v0, Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;

    .line 27
    .line 28
    const-string v1, "subscribe"

    .line 29
    .line 30
    const/4 v2, 0x0

    .line 31
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    const/16 v1, 0xf

    .line 35
    .line 36
    invoke-virtual {p0, v1, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->notifyActivityOfEvent(ILjava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final getMetricPage()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Search_recent"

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
    const-string p0, "recent"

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
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final initUI()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/search2/RecentlySearchedFragment$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/android/music/search2/RecentlySearchedFragment$a;-><init>(Lcom/apple/android/music/search2/RecentlySearchedFragment;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/search2/RecentlySearchedFragment;->j0:Lcom/apple/android/music/search2/RecentlySearchedFragment$a;

    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/search2/RecentlySearchedFragment;->i0:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 9
    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView;->i(Landroidx/recyclerview/widget/RecyclerView$r;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final isItemInSession(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/search2/RecentlySearchedFragment;->I1()Lcom/apple/android/music/search2/RecentlySearchedViewModel;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/search/Search2ViewModel;->getPlaylistSession()LJ9/a;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    invoke-interface {p0, p1}, LJ9/a;->f(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0

    .line 28
    :cond_0
    const/4 p0, 0x0

    .line 29
    return-object p0
.end method

.method public final isPageReadyForMetric()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final j0()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isFragmentFinishing()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/search2/RecentlySearchedFragment;->I1()Lcom/apple/android/music/search2/RecentlySearchedViewModel;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/apple/android/music/search2/RecentlySearchedViewModel;->clearAllRecentlySearched()V

    .line 21
    .line 22
    .line 23
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/search2/RecentlySearchedFragment;->g0:Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;

    .line 24
    .line 25
    if-eqz p0, :cond_2

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->requestModelBuild()V

    .line 28
    .line 29
    .line 30
    :cond_2
    :goto_0
    return-void
.end method

.method public final l0(Lcom/apple/android/music/mediaapi/models/Search2Hint;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final o(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isFragmentFinishing()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/search2/RecentlySearchedFragment;->I1()Lcom/apple/android/music/search2/RecentlySearchedViewModel;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    if-eqz p0, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search2/RecentlySearchedViewModel;->addToRecentlySearched(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 23
    .line 24
    .line 25
    :cond_1
    :goto_0
    return-void
.end method

.method public final onAddToLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V
    .locals 1

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/search2/RecentlySearchedFragment;->g0:Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;->onAddToLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 2

    .line 1
    const-string v0, "inflater"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 10
    .line 11
    const v0, 0x7f0d052b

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
    check-cast p1, Lq8/Ob;

    .line 20
    .line 21
    iput-object p1, p0, Lcom/apple/android/music/search2/RecentlySearchedFragment;->f0:Lq8/Ob;

    .line 22
    .line 23
    const/4 p2, 0x0

    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 27
    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    const p3, 0x7f0a0998

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    check-cast p1, Landroidx/appcompat/widget/SearchView;

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    move-object p1, p2

    .line 41
    :goto_0
    iget-object p3, p0, Lcom/apple/android/music/search2/RecentlySearchedFragment;->f0:Lq8/Ob;

    .line 42
    .line 43
    if-eqz p3, :cond_1

    .line 44
    .line 45
    iget-object p3, p3, Lq8/Ob;->X:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    move-object p3, p2

    .line 49
    :goto_1
    iput-object p3, p0, Lcom/apple/android/music/search2/RecentlySearchedFragment;->i0:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 50
    .line 51
    if-eqz p1, :cond_2

    .line 52
    .line 53
    const p3, 0x7f0a098a

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    check-cast p1, Landroid/widget/EditText;

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_2
    move-object p1, p2

    .line 64
    :goto_2
    const/4 p3, 0x2

    .line 65
    if-eqz p1, :cond_3

    .line 66
    .line 67
    invoke-virtual {p1, p3}, Landroid/view/View;->setTextDirection(I)V

    .line 68
    .line 69
    .line 70
    :cond_3
    if-eqz p1, :cond_4

    .line 71
    .line 72
    invoke-virtual {p1, p3}, Landroid/view/View;->setTextAlignment(I)V

    .line 73
    .line 74
    .line 75
    :cond_4
    const-string p1, "search"

    .line 76
    .line 77
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->setPlayActivityFeatureName(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0}, Lcom/apple/android/music/search2/RecentlySearchedFragment;->initUI()V

    .line 81
    .line 82
    .line 83
    iget-object p0, p0, Lcom/apple/android/music/search2/RecentlySearchedFragment;->f0:Lq8/Ob;

    .line 84
    .line 85
    if-eqz p0, :cond_5

    .line 86
    .line 87
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 88
    .line 89
    return-object p0

    .line 90
    :cond_5
    return-object p2
.end method

.method public final onDestroyView()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/search2/RecentlySearchedFragment;->j0:Lcom/apple/android/music/search2/RecentlySearchedFragment$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    iget-object v2, p0, Lcom/apple/android/music/search2/RecentlySearchedFragment;->i0:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 7
    .line 8
    if-eqz v2, :cond_0

    .line 9
    .line 10
    invoke-virtual {v2, v0}, Landroidx/recyclerview/widget/RecyclerView;->k0(Landroidx/recyclerview/widget/RecyclerView$r;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    iput-object v1, p0, Lcom/apple/android/music/search2/RecentlySearchedFragment;->j0:Lcom/apple/android/music/search2/RecentlySearchedFragment$a;

    .line 14
    .line 15
    :cond_1
    iput-object v1, p0, Lcom/apple/android/music/search2/RecentlySearchedFragment;->g0:Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;

    .line 16
    .line 17
    iput-object v1, p0, Lcom/apple/android/music/search2/RecentlySearchedFragment;->h0:LGa/d;

    .line 18
    .line 19
    iput-object v1, p0, Lcom/apple/android/music/search2/RecentlySearchedFragment;->i0:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 20
    .line 21
    iput-object v1, p0, Lcom/apple/android/music/search2/RecentlySearchedFragment;->f0:Lq8/Ob;

    .line 22
    .line 23
    invoke-super {p0}, LDa/a;->onDestroyView()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final onRemoveFromLibraryFailedMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;)V
    .locals 1

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/search2/RecentlySearchedFragment;->g0:Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;->onRemoveFromLibraryFailedMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final onRemoveFromLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V
    .locals 1

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/search2/RecentlySearchedFragment;->g0:Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;->onRemoveFromLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final onRemoveOfflineAvailableSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V
    .locals 1

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/search2/RecentlySearchedFragment;->g0:Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;->onRemoveOfflineAvailableSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final onStart()V
    .locals 2

    .line 1
    invoke-super {p0}, LDa/a;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LDa/a;->e0:LN8/d;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/search2/RecentlySearchedFragment;->i0:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, LN8/d;->a(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/search2/RecentlySearchedFragment;->g0:Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    iget-object p0, p0, LDa/a;->e0:LN8/d;

    .line 18
    .line 19
    invoke-virtual {v0, p0}, Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;->setImpressionLogger(LN8/d;)V

    .line 20
    .line 21
    .line 22
    :cond_1
    return-void
.end method

.method public final onStop()V
    .locals 1

    .line 1
    invoke-super {p0}, LDa/a;->onStop()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LDa/a;->e0:LN8/d;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/search2/RecentlySearchedFragment;->i0:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 9
    .line 10
    invoke-virtual {v0, p0}, LN8/d;->m(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 10

    .line 1
    const/4 v0, 0x3

    .line 2
    const-string v1, "view"

    .line 3
    .line 4
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-super {p0, p1, p2}, LDa/a;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 8
    .line 9
    .line 10
    new-instance p1, LGa/d;

    .line 11
    .line 12
    invoke-direct {p1, p0}, LGa/d;-><init>(Lcom/apple/android/music/search2/RecentlySearchedFragment;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lcom/apple/android/music/search2/RecentlySearchedFragment;->h0:LGa/d;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/search2/RecentlySearchedFragment;->I1()Lcom/apple/android/music/search2/RecentlySearchedViewModel;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    const/4 v1, 0x0

    .line 22
    if-eqz p2, :cond_0

    .line 23
    .line 24
    invoke-virtual {p2}, Lcom/apple/android/music/search/Search2ViewModel;->getPlaylistSession()LJ9/a;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move-object p2, v1

    .line 30
    :goto_0
    if-eqz p2, :cond_1

    .line 31
    .line 32
    iput-object p2, p1, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 33
    .line 34
    :cond_1
    new-instance v2, Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;

    .line 35
    .line 36
    iget-object v3, p0, Lcom/apple/android/music/search2/RecentlySearchedFragment;->h0:LGa/d;

    .line 37
    .line 38
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 39
    .line 40
    .line 41
    move-result-object v6

    .line 42
    const-string p1, "getViewLifecycleOwner(...)"

    .line 43
    .line 44
    invoke-static {v6, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    const/4 v8, 0x0

    .line 52
    const/4 v9, 0x1

    .line 53
    if-eqz p2, :cond_2

    .line 54
    .line 55
    invoke-static {p2}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 56
    .line 57
    .line 58
    move-result p2

    .line 59
    if-ne p2, v9, :cond_2

    .line 60
    .line 61
    move v7, v9

    .line 62
    goto :goto_1

    .line 63
    :cond_2
    move v7, v8

    .line 64
    :goto_1
    move-object v5, p0

    .line 65
    move-object v4, p0

    .line 66
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;-><init>(LGa/d;LHa/b;LHa/c;Landroidx/lifecycle/C;Z)V

    .line 67
    .line 68
    .line 69
    iput-object v2, v4, Lcom/apple/android/music/search2/RecentlySearchedFragment;->g0:Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;

    .line 70
    .line 71
    invoke-virtual {v4}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isAddMusicToPlaylistMode()Z

    .line 72
    .line 73
    .line 74
    move-result p0

    .line 75
    invoke-virtual {v2, p0}, Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;->setAddMusicMode(Z)V

    .line 76
    .line 77
    .line 78
    sget-object p0, Lcom/apple/android/music/player/e;->g:LQj/l0;

    .line 79
    .line 80
    invoke-static {p0, v1, v0}, Landroidx/lifecycle/n;->b(LQj/g;Lei/e;I)Landroidx/lifecycle/CoroutineLiveData;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/g;

    .line 89
    .line 90
    invoke-direct {v1, v4, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/g;-><init>(Ljava/lang/Object;I)V

    .line 91
    .line 92
    .line 93
    new-instance v0, Lcom/apple/android/music/search2/RecentlySearchedFragment$sam$androidx_lifecycle_Observer$0;

    .line 94
    .line 95
    invoke-direct {v0, v1}, Lcom/apple/android/music/search2/RecentlySearchedFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0, p2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v4}, Lcom/apple/android/music/search2/RecentlySearchedFragment;->I1()Lcom/apple/android/music/search2/RecentlySearchedViewModel;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    if-eqz p0, :cond_3

    .line 106
    .line 107
    invoke-virtual {p0}, Lcom/apple/android/music/search2/RecentlySearchedViewModel;->getRecentlySearchedPageResponse()Landroidx/lifecycle/H;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    if-eqz p0, :cond_3

    .line 112
    .line 113
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 114
    .line 115
    .line 116
    move-result-object p2

    .line 117
    new-instance v0, LI/t0;

    .line 118
    .line 119
    const/4 v1, 0x6

    .line 120
    invoke-direct {v0, v4, v1}, LI/t0;-><init>(Ljava/lang/Object;I)V

    .line 121
    .line 122
    .line 123
    new-instance v1, Lcom/apple/android/music/search2/RecentlySearchedFragment$sam$androidx_lifecycle_Observer$0;

    .line 124
    .line 125
    invoke-direct {v1, v0}, Lcom/apple/android/music/search2/RecentlySearchedFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {p0, p2, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 129
    .line 130
    .line 131
    :cond_3
    invoke-virtual {v4}, Lcom/apple/android/music/search2/RecentlySearchedFragment;->I1()Lcom/apple/android/music/search2/RecentlySearchedViewModel;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    if-eqz p0, :cond_4

    .line 136
    .line 137
    invoke-virtual {p0}, Lcom/apple/android/music/search/Search2ViewModel;->getPidLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    if-eqz p0, :cond_4

    .line 142
    .line 143
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 144
    .line 145
    .line 146
    move-result-object p2

    .line 147
    new-instance v0, LD0/g;

    .line 148
    .line 149
    const/4 v1, 0x5

    .line 150
    invoke-direct {v0, v4, v1}, LD0/g;-><init>(Ljava/lang/Object;I)V

    .line 151
    .line 152
    .line 153
    new-instance v1, Lcom/apple/android/music/search2/RecentlySearchedFragment$sam$androidx_lifecycle_Observer$0;

    .line 154
    .line 155
    invoke-direct {v1, v0}, Lcom/apple/android/music/search2/RecentlySearchedFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {p0, p2, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 159
    .line 160
    .line 161
    :cond_4
    invoke-virtual {v4}, Lcom/apple/android/music/search2/RecentlySearchedFragment;->I1()Lcom/apple/android/music/search2/RecentlySearchedViewModel;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    if-eqz p0, :cond_5

    .line 166
    .line 167
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 168
    .line 169
    .line 170
    move-result-object p2

    .line 171
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {p0, p2}, Lcom/apple/android/music/search/Search2ViewModel;->observeWithLifeCycleOwner(Landroidx/lifecycle/C;)V

    .line 175
    .line 176
    .line 177
    :cond_5
    new-instance p0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 178
    .line 179
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 180
    .line 181
    .line 182
    invoke-direct {p0, v9}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 183
    .line 184
    .line 185
    iget-object p2, v4, Lcom/apple/android/music/search2/RecentlySearchedFragment;->i0:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 186
    .line 187
    if-eqz p2, :cond_7

    .line 188
    .line 189
    invoke-virtual {p2, p0}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {p2, v9}, Landroidx/recyclerview/widget/RecyclerView;->setHasFixedSize(Z)V

    .line 193
    .line 194
    .line 195
    iget-object p0, v4, Lcom/apple/android/music/search2/RecentlySearchedFragment;->g0:Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;

    .line 196
    .line 197
    if-eqz p0, :cond_6

    .line 198
    .line 199
    invoke-virtual {p2, p0}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setController(Lcom/airbnb/epoxy/r;)V

    .line 200
    .line 201
    .line 202
    :cond_6
    invoke-virtual {v4}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isAddMusicToPlaylistMode()Z

    .line 203
    .line 204
    .line 205
    move-result p0

    .line 206
    if-nez p0, :cond_7

    .line 207
    .line 208
    invoke-virtual {v4}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 209
    .line 210
    .line 211
    move-result-object p0

    .line 212
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v4}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 216
    .line 217
    .line 218
    move-result-object p1

    .line 219
    invoke-virtual {p1}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->getContainerBottomGradientOverlayColor()Landroidx/lifecycle/H;

    .line 220
    .line 221
    .line 222
    move-result-object p1

    .line 223
    const/16 v0, 0x18

    .line 224
    .line 225
    invoke-static {p2, p0, p1, v8, v0}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a;->c(Landroidx/recyclerview/widget/RecyclerView;Landroidx/lifecycle/C;Landroidx/lifecycle/H;ZI)V

    .line 226
    .line 227
    .line 228
    :cond_7
    invoke-virtual {v4}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isAddMusicToPlaylistMode()Z

    .line 229
    .line 230
    .line 231
    move-result p0

    .line 232
    if-nez p0, :cond_8

    .line 233
    .line 234
    sget-object p0, LIa/d;->a:Landroid/graphics/drawable/Drawable;

    .line 235
    .line 236
    iget-object p0, v4, Lcom/apple/android/music/search2/RecentlySearchedFragment;->i0:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 237
    .line 238
    iget-object p1, v4, Lcom/apple/android/music/search2/RecentlySearchedFragment;->g0:Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;

    .line 239
    .line 240
    invoke-static {p0, p1}, LIa/d$a;->b(Landroidx/recyclerview/widget/RecyclerView;LHa/a;)V

    .line 241
    .line 242
    .line 243
    :cond_8
    invoke-virtual {v4}, Lcom/apple/android/music/search2/RecentlySearchedFragment;->I1()Lcom/apple/android/music/search2/RecentlySearchedViewModel;

    .line 244
    .line 245
    .line 246
    move-result-object p0

    .line 247
    if-eqz p0, :cond_9

    .line 248
    .line 249
    invoke-virtual {p0}, Lcom/apple/android/music/search2/RecentlySearchedViewModel;->getRecentlySearchedItems()V

    .line 250
    .line 251
    .line 252
    :cond_9
    return-void
.end method

.method public final reload()V
    .locals 0

    .line 1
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
    invoke-virtual {p0}, Lcom/apple/android/music/search2/RecentlySearchedFragment;->I1()Lcom/apple/android/music/search2/RecentlySearchedViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/search2/RecentlySearchedViewModel;->getRecentlySearchedItems()V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final uncheckCheckboxItemAtPosition(Ljava/lang/String;I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search2/RecentlySearchedFragment;->g0:Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p2}, Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;->putBackSwipedItem(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
