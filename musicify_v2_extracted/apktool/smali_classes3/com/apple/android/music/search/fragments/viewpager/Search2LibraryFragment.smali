.class public final Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;
.super Lcom/apple/android/music/search/fragments/viewpager/v;
.source "MusicApp"

# interfaces
.implements LHa/b;
.implements LHa/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;",
        "Lcom/apple/android/music/search/fragments/viewpager/v;",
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
.field public static final synthetic o0:I


# instance fields
.field public f0:LHh/i;

.field public g0:Lcom/apple/android/music/search/fragments/viewpager/c;

.field public h0:Z

.field public i0:Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;

.field public j0:Lcom/apple/android/music/metrics/d;

.field public final k0:Landroidx/lifecycle/d0;

.field public final l0:Landroidx/lifecycle/d0;

.field public m0:Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$b;

.field public n0:Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$c;


# direct methods
.method public constructor <init>()V
    .locals 7

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/search/fragments/viewpager/v;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LF7/f;

    .line 5
    .line 6
    const/16 v1, 0x9

    .line 7
    .line 8
    invoke-direct {v0, p0, v1}, LF7/f;-><init>(Ljava/lang/Object;I)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$d;

    .line 12
    .line 13
    invoke-direct {v1, p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$d;-><init>(Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;)V

    .line 14
    .line 15
    .line 16
    sget-object v2, Lai/m;->NONE:Lai/m;

    .line 17
    .line 18
    new-instance v3, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$e;

    .line 19
    .line 20
    invoke-direct {v3, v1}, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$e;-><init>(Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$d;)V

    .line 21
    .line 22
    .line 23
    invoke-static {v2, v3}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    sget-object v3, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 28
    .line 29
    const-class v4, Lcom/apple/android/music/search2/RecentlySearchedViewModel;

    .line 30
    .line 31
    invoke-virtual {v3, v4}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    new-instance v5, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$f;

    .line 36
    .line 37
    invoke-direct {v5, v1}, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$f;-><init>(Lai/k;)V

    .line 38
    .line 39
    .line 40
    new-instance v6, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$g;

    .line 41
    .line 42
    invoke-direct {v6, v1}, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$g;-><init>(Lai/k;)V

    .line 43
    .line 44
    .line 45
    invoke-static {p0, v4, v5, v6, v0}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->k0:Landroidx/lifecycle/d0;

    .line 50
    .line 51
    new-instance v0, LF7/g;

    .line 52
    .line 53
    const/4 v1, 0x5

    .line 54
    invoke-direct {v0, p0, v1}, LF7/g;-><init>(Ljava/lang/Object;I)V

    .line 55
    .line 56
    .line 57
    new-instance v1, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$h;

    .line 58
    .line 59
    invoke-direct {v1, p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$h;-><init>(Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;)V

    .line 60
    .line 61
    .line 62
    new-instance v4, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$i;

    .line 63
    .line 64
    invoke-direct {v4, v1}, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$i;-><init>(Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$h;)V

    .line 65
    .line 66
    .line 67
    invoke-static {v2, v4}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    const-class v2, Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 72
    .line 73
    invoke-virtual {v3, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    new-instance v3, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$j;

    .line 78
    .line 79
    invoke-direct {v3, v1}, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$j;-><init>(Lai/k;)V

    .line 80
    .line 81
    .line 82
    new-instance v4, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$k;

    .line 83
    .line 84
    invoke-direct {v4, v1}, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$k;-><init>(Lai/k;)V

    .line 85
    .line 86
    .line 87
    invoke-static {p0, v2, v3, v4, v0}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->l0:Landroidx/lifecycle/d0;

    .line 92
    .line 93
    new-instance v0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$b;

    .line 94
    .line 95
    invoke-direct {v0, p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$b;-><init>(Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;)V

    .line 96
    .line 97
    .line 98
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->m0:Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$b;

    .line 99
    .line 100
    new-instance v0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$c;

    .line 101
    .line 102
    invoke-direct {v0, p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$c;-><init>(Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;)V

    .line 103
    .line 104
    .line 105
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->n0:Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$c;

    .line 106
    .line 107
    return-void
.end method


# virtual methods
.method public final A1(Z)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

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
    move-object v2, v0

    .line 9
    check-cast v2, Lcom/apple/android/medialibrary/library/a;

    .line 10
    .line 11
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/library/a;->E()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move v2, v1

    .line 17
    :goto_0
    if-eqz v0, :cond_1

    .line 18
    .line 19
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    move v0, v1

    .line 27
    :goto_1
    if-nez v2, :cond_3

    .line 28
    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    goto :goto_2

    .line 32
    :cond_2
    invoke-super {p0, p1}, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->A1(Z)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_3
    :goto_2
    invoke-super {p0, v1}, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->A1(Z)V

    .line 37
    .line 38
    .line 39
    return-void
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
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->J1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/search/Search2ViewModel;->getPlaylistSession()LJ9/a;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    const/16 v0, 0x8

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-static {p0, p1, v1, p2, v0}, LJ9/a;->e(LJ9/a;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;II)V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method

.method public final I1(Ljava/lang/String;LDa/a$a;)V
    .locals 0

    .line 1
    const-string p0, "searchType"

    .line 2
    .line 3
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final J1()Lcom/apple/android/music/search/Search2PageResultsViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->l0:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final K1(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-static {}, LF9/o;->t()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->J1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    sget-object v0, LDa/a$a;->LIBRARY:LDa/a$a;

    .line 14
    .line 15
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->performSearch(Ljava/lang/String;LDa/a$a;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void

    .line 19
    :cond_1
    new-instance p1, Ljava/lang/RuntimeException;

    .line 20
    .line 21
    const-string v0, "library_not_initialized"

    .line 22
    .line 23
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    sget-object v0, LDa/a$a;->LIBRARY:LDa/a$a;

    .line 27
    .line 28
    invoke-virtual {p0, p1, v0}, LDa/a;->G1(Ljava/lang/Throwable;LDa/a$a;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final L1()V
    .locals 2

    .line 1
    iget-object v0, p0, LDa/a;->c0:Lcom/apple/android/music/search/SearchViewModel;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/search/SearchViewModel;->getCurrentQueryTerm()Landroidx/lifecycle/H;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, LDa/a;->c0:Lcom/apple/android/music/search/SearchViewModel;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/apple/android/music/search/SearchViewModel;->getCurrentQueryTerm()Landroidx/lifecycle/H;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Ljava/lang/CharSequence;

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    :goto_0
    const-string v0, ""

    .line 26
    .line 27
    :goto_1
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    if-eqz v0, :cond_3

    .line 31
    .line 32
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-nez v1, :cond_2

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {p0, v0}, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->K1(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    :cond_3
    :goto_2
    return-void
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
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->J1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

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
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->J1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search/Search2ViewModel;->getPid(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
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

.method public final getMetricImpressionLogger()LN8/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->j0:Lcom/apple/android/music/metrics/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPage()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Library_SearchHints"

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
    const-string p0, "SearchHints"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageSearchTerm()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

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
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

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
    instance-of v1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;

    .line 15
    .line 16
    if-eqz v1, :cond_4

    .line 17
    .line 18
    check-cast p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;

    .line 19
    .line 20
    iget-object v1, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->b:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    invoke-virtual {v1}, Landroidx/appcompat/widget/SearchView;->getQuery()Ljava/lang/CharSequence;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    :cond_1
    if-eqz v0, :cond_3

    .line 35
    .line 36
    invoke-static {v0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_2

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_2
    return-object v0

    .line 44
    :cond_3
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->k:Ljava/lang/String;

    .line 45
    .line 46
    return-object p0

    .line 47
    :cond_4
    return-object v0
.end method

.method public final getMetricPageType()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Library"

    .line 2
    .line 3
    return-object p0
.end method

.method public final initUI()V
    .locals 6

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/a;->initUI()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-static {}, LF9/o;->t()Z

    .line 9
    .line 10
    .line 11
    sget-object v1, LQb/a;->a:LQb/a;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    invoke-static {}, LQb/a;->h()Z

    .line 17
    .line 18
    .line 19
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    invoke-static {}, LQb/a;->h()Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    const/4 v2, 0x0

    .line 27
    if-eqz v1, :cond_b

    .line 28
    .line 29
    if-nez v0, :cond_0

    .line 30
    .line 31
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->M:Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 32
    .line 33
    const/4 v0, 0x0

    .line 34
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->showErrorView(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_0
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 39
    .line 40
    iget-object v1, v0, Lcom/apple/android/medialibrary/library/a;->k:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 41
    .line 42
    const/4 v3, 0x1

    .line 43
    if-eqz v1, :cond_3

    .line 44
    .line 45
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->k:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 53
    .line 54
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    sget-object v1, Lcom/apple/android/medialibrary/results/SVMediaError$a;->DeviceOutOfMemory:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 59
    .line 60
    if-ne v0, v1, :cond_1

    .line 61
    .line 62
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->M:Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 63
    .line 64
    invoke-virtual {p0, v1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->showErrorView(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :cond_1
    invoke-static {}, LF9/o;->t()Z

    .line 69
    .line 70
    .line 71
    invoke-static {}, LF9/o;->t()Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-eqz v0, :cond_2

    .line 76
    .line 77
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->z1()V

    .line 78
    .line 79
    .line 80
    invoke-static {v3}, Lja/Y;->x(Z)V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->M:Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 85
    .line 86
    invoke-virtual {p0, v2}, Lcom/apple/android/music/library/LibraryBaseViewModel;->showErrorView(Z)V

    .line 87
    .line 88
    .line 89
    return-void

    .line 90
    :cond_3
    invoke-static {}, LF9/o;->t()Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    if-eqz v1, :cond_4

    .line 95
    .line 96
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->z1()V

    .line 97
    .line 98
    .line 99
    invoke-static {v3}, Lja/Y;->x(Z)V

    .line 100
    .line 101
    .line 102
    return-void

    .line 103
    :cond_4
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->y:Lcom/apple/android/music/common/views/Loader;

    .line 104
    .line 105
    if-eqz v1, :cond_5

    .line 106
    .line 107
    invoke-virtual {v1, v3}, Lcom/apple/android/music/common/views/Loader;->e(Z)V

    .line 108
    .line 109
    .line 110
    :cond_5
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->y:Lcom/apple/android/music/common/views/Loader;

    .line 111
    .line 112
    if-eqz v1, :cond_6

    .line 113
    .line 114
    invoke-virtual {v1, v3}, Lcom/apple/android/music/common/views/Loader;->setIsIndeterminate(Z)V

    .line 115
    .line 116
    .line 117
    :cond_6
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->M:Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 118
    .line 119
    invoke-virtual {v1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getLatestUpdateEvent()Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    if-nez v1, :cond_a

    .line 124
    .line 125
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 126
    .line 127
    sget-object v1, Lcom/apple/android/music/library/fragments/LibraryBaseFragment$a;->a:[I

    .line 128
    .line 129
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    aget v0, v1, v0

    .line 134
    .line 135
    const v1, 0x7f1405f8

    .line 136
    .line 137
    .line 138
    if-eq v0, v3, :cond_9

    .line 139
    .line 140
    const/4 v4, 0x2

    .line 141
    if-eq v0, v4, :cond_8

    .line 142
    .line 143
    const/4 v4, 0x3

    .line 144
    if-eq v0, v4, :cond_8

    .line 145
    .line 146
    const/4 v4, 0x4

    .line 147
    if-eq v0, v4, :cond_7

    .line 148
    .line 149
    goto :goto_0

    .line 150
    :cond_7
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->L:Landroid/view/View;

    .line 151
    .line 152
    const v4, 0x7f0a0373

    .line 153
    .line 154
    .line 155
    invoke-virtual {v0, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 160
    .line 161
    iget-object v4, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->L:Landroid/view/View;

    .line 162
    .line 163
    const v5, 0x7f0a0371

    .line 164
    .line 165
    .line 166
    invoke-virtual {v4, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 167
    .line 168
    .line 169
    move-result-object v4

    .line 170
    const/16 v5, 0x8

    .line 171
    .line 172
    invoke-virtual {v4, v5}, Landroid/view/View;->setVisibility(I)V

    .line 173
    .line 174
    .line 175
    iget-object v4, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->L:Landroid/view/View;

    .line 176
    .line 177
    const v5, 0x7f0a0370

    .line 178
    .line 179
    .line 180
    invoke-virtual {v4, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 181
    .line 182
    .line 183
    move-result-object v4

    .line 184
    check-cast v4, Lcom/apple/android/music/common/views/CustomTextButton;

    .line 185
    .line 186
    iget-object v5, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->M:Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 187
    .line 188
    invoke-virtual {v5}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getLoadingErrorTitle()Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v5

    .line 192
    invoke-virtual {v0, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 193
    .line 194
    .line 195
    const v0, 0x7f1405f9

    .line 196
    .line 197
    .line 198
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    invoke-virtual {v4, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v4, v2}, Landroid/view/View;->setVisibility(I)V

    .line 206
    .line 207
    .line 208
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment$b;

    .line 209
    .line 210
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/fragments/LibraryBaseFragment$b;-><init>(Lcom/apple/android/music/library/fragments/LibraryBaseFragment;)V

    .line 211
    .line 212
    .line 213
    invoke-virtual {v4, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 214
    .line 215
    .line 216
    :goto_0
    invoke-virtual {p0, v1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v0

    .line 220
    goto :goto_1

    .line 221
    :cond_8
    const v0, 0x7f1405f7

    .line 222
    .line 223
    .line 224
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    goto :goto_1

    .line 229
    :cond_9
    invoke-virtual {p0, v1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v0

    .line 233
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->M:Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 234
    .line 235
    invoke-virtual {p0, v3, v0, v2}, Lcom/apple/android/music/library/LibraryBaseViewModel;->updateMainLoader(ZLjava/lang/String;I)V

    .line 236
    .line 237
    .line 238
    return-void

    .line 239
    :cond_a
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->M:Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 240
    .line 241
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->getLatestUpdateEvent()Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->M:Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 246
    .line 247
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/LibraryBaseViewModel;->updateMainLoaderWithEvent(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V

    .line 248
    .line 249
    .line 250
    return-void

    .line 251
    :cond_b
    invoke-static {v2}, Lja/Y;->x(Z)V

    .line 252
    .line 253
    .line 254
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->y:Lcom/apple/android/music/common/views/Loader;

    .line 255
    .line 256
    if-eqz v0, :cond_c

    .line 257
    .line 258
    invoke-virtual {v0}, Lcom/apple/android/music/common/views/Loader;->b()V

    .line 259
    .line 260
    .line 261
    :cond_c
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->z1()V

    .line 262
    .line 263
    .line 264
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
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->J1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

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

.method public final isMetricEnabled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->h0:Z

    .line 2
    .line 3
    return p0
.end method

.method public final j0()V
    .locals 0

    .line 1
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
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->k0:Landroidx/lifecycle/d0;

    .line 17
    .line 18
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Lcom/apple/android/music/search2/RecentlySearchedViewModel;

    .line 23
    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search2/RecentlySearchedViewModel;->addToRecentlySearched(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    :goto_0
    return-void
.end method

.method public final onAttach(Landroid/content/Context;)V
    .locals 2

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->onAttach(Landroid/content/Context;)V

    .line 7
    .line 8
    .line 9
    sget-object p1, Lcom/apple/android/medialibrary/library/a;->F:LXh/c;

    .line 10
    .line 11
    new-instance v0, LW6/a;

    .line 12
    .line 13
    invoke-direct {v0, p0}, LW6/a;-><init>(Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    new-instance v1, LKh/o;

    .line 20
    .line 21
    invoke-direct {v1, p1, v0}, LKh/o;-><init>(Lzh/i;LDh/g;)V

    .line 22
    .line 23
    .line 24
    sget-object p1, Lcom/apple/android/music/search/fragments/viewpager/d;->a:Lcom/apple/android/music/search/fragments/viewpager/d;

    .line 25
    .line 26
    sget-object v0, Lcom/apple/android/music/search/fragments/viewpager/e;->a:Lcom/apple/android/music/search/fragments/viewpager/e;

    .line 27
    .line 28
    invoke-virtual {v1, p1, v0}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->f0:LHh/i;

    .line 33
    .line 34
    return-void
.end method

.method public final onDestroyView()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->n0:Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-object v2, p0, LDa/a;->T:Landroidx/recyclerview/widget/RecyclerView;

    .line 7
    .line 8
    invoke-virtual {v2, v0}, Landroidx/recyclerview/widget/RecyclerView;->l0(Landroidx/recyclerview/widget/RecyclerView$s;)V

    .line 9
    .line 10
    .line 11
    iput-object v1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->n0:Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$c;

    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->m0:Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$b;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    iget-object v2, p0, LDa/a;->T:Landroidx/recyclerview/widget/RecyclerView;

    .line 18
    .line 19
    invoke-virtual {v2, v0}, Landroidx/recyclerview/widget/RecyclerView;->k0(Landroidx/recyclerview/widget/RecyclerView$r;)V

    .line 20
    .line 21
    .line 22
    iput-object v1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->m0:Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$b;

    .line 23
    .line 24
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->f0:LHh/i;

    .line 25
    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    invoke-virtual {v0}, LHh/i;->e()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_2

    .line 33
    .line 34
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->f0:LHh/i;

    .line 35
    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    invoke-static {v0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 39
    .line 40
    .line 41
    :cond_2
    iput-object v1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;

    .line 42
    .line 43
    invoke-super {p0}, LDa/a;->onDestroyView()V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final onDetach()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/o;->onDetach()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->g0:Lcom/apple/android/music/search/fragments/viewpager/c;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, LSh/a;->e()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->g0:Lcom/apple/android/music/search/fragments/viewpager/c;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, LSh/a;->dispose()V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->f0:LHh/i;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {v0}, LHh/i;->e()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_1

    .line 30
    .line 31
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->f0:LHh/i;

    .line 32
    .line 33
    if-eqz p0, :cond_1

    .line 34
    .line 35
    invoke-static {p0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 36
    .line 37
    .line 38
    :cond_1
    return-void
.end method

.method public final onStart()V
    .locals 2

    .line 1
    invoke-super {p0}, LDa/a;->onStart()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->initUI()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->j0:Lcom/apple/android/music/metrics/d;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/metrics/d;

    .line 12
    .line 13
    invoke-direct {v0}, LN8/d;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->j0:Lcom/apple/android/music/metrics/d;

    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->j0:Lcom/apple/android/music/metrics/d;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    iget-object v1, p0, LDa/a;->T:Landroidx/recyclerview/widget/RecyclerView;

    .line 23
    .line 24
    invoke-virtual {v0, v1}, LN8/d;->a(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 25
    .line 26
    .line 27
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;

    .line 28
    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->j0:Lcom/apple/android/music/metrics/d;

    .line 32
    .line 33
    invoke-virtual {v0, p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->setImpressionLogger(LN8/d;)V

    .line 34
    .line 35
    .line 36
    :cond_2
    return-void
.end method

.method public final onStop()V
    .locals 2

    .line 1
    invoke-super {p0}, LDa/a;->onStop()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LDa/a;->d0:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    sget-object v1, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->collectData()V

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lcom/apple/android/music/metrics/f;->f()Lcom/apple/android/music/metrics/f;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1, v0}, LN8/j;->d(Lcom/apple/android/music/figarometrics/events/Event;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->j0:Lcom/apple/android/music/metrics/d;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    iget-object p0, p0, LDa/a;->T:Landroidx/recyclerview/widget/RecyclerView;

    .line 25
    .line 26
    invoke-virtual {v0, p0}, LN8/d;->m(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 6

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/search/fragments/viewpager/v;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const/4 p2, 0x0

    .line 14
    const/4 v0, 0x1

    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    invoke-static {p1}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-ne p1, v0, :cond_1

    .line 22
    .line 23
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->x:Landroidx/databinding/ViewDataBinding;

    .line 24
    .line 25
    instance-of v1, p1, Lq8/p5;

    .line 26
    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    check-cast p1, Lq8/p5;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    move-object p1, p2

    .line 33
    :goto_0
    if-eqz p1, :cond_1

    .line 34
    .line 35
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    const v2, 0x7f070194

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    const v3, 0x7f070527

    .line 51
    .line 52
    .line 53
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimension(I)F

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    sub-float/2addr v2, v1

    .line 58
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-virtual {p1, v1}, Lq8/p5;->o0(Ljava/lang/Float;)V

    .line 63
    .line 64
    .line 65
    :cond_1
    invoke-virtual {p0}, LDa/a;->D1()V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->J1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    if-eqz p1, :cond_2

    .line 73
    .line 74
    invoke-virtual {p1}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->getSearchResultsPageLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    if-eqz p1, :cond_2

    .line 79
    .line 80
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    new-instance v2, LC9/k;

    .line 85
    .line 86
    const/16 v3, 0xb

    .line 87
    .line 88
    invoke-direct {v2, p0, v3}, LC9/k;-><init>(Ljava/lang/Object;I)V

    .line 89
    .line 90
    .line 91
    new-instance v3, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$sam$androidx_lifecycle_Observer$0;

    .line 92
    .line 93
    invoke-direct {v3, v2}, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1, v1, v3}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 97
    .line 98
    .line 99
    :cond_2
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    if-eqz p1, :cond_3

    .line 104
    .line 105
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    if-eqz p1, :cond_3

    .line 110
    .line 111
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->J1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    if-eqz v1, :cond_3

    .line 116
    .line 117
    invoke-virtual {v1}, Lcom/apple/android/music/search/Search2ViewModel;->getPidLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    if-eqz v1, :cond_3

    .line 122
    .line 123
    new-instance v2, LSb/K1;

    .line 124
    .line 125
    const/4 v3, 0x7

    .line 126
    invoke-direct {v2, p0, v3}, LSb/K1;-><init>(Ljava/lang/Object;I)V

    .line 127
    .line 128
    .line 129
    new-instance v3, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$sam$androidx_lifecycle_Observer$0;

    .line 130
    .line 131
    invoke-direct {v3, v2}, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v1, p1, v3}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 135
    .line 136
    .line 137
    :cond_3
    new-instance p1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 138
    .line 139
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 140
    .line 141
    .line 142
    invoke-direct {p1, v0}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 143
    .line 144
    .line 145
    new-instance v1, LGa/b;

    .line 146
    .line 147
    invoke-direct {v1, v0, p0}, LGa/b;-><init>(ZLcom/apple/android/music/search/fragments/viewpager/v;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->J1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    if-eqz v2, :cond_4

    .line 155
    .line 156
    invoke-virtual {v2}, Lcom/apple/android/music/search/Search2ViewModel;->getPlaylistSession()LJ9/a;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    goto :goto_1

    .line 161
    :cond_4
    move-object v2, p2

    .line 162
    :goto_1
    if-eqz v2, :cond_5

    .line 163
    .line 164
    iput-object v2, v1, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 165
    .line 166
    :cond_5
    new-instance v2, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;

    .line 167
    .line 168
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 169
    .line 170
    .line 171
    move-result-object v3

    .line 172
    const-string v4, "getViewLifecycleOwner(...)"

    .line 173
    .line 174
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    invoke-direct {v2, p0, p0, v1, v3}, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;-><init>(LHa/b;LHa/c;LGa/b;Landroidx/lifecycle/C;)V

    .line 178
    .line 179
    .line 180
    iput-object v2, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;

    .line 181
    .line 182
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isAddMusicToPlaylistMode()Z

    .line 183
    .line 184
    .line 185
    move-result v1

    .line 186
    invoke-virtual {v2, v1}, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->setAddMusicMode(Z)V

    .line 187
    .line 188
    .line 189
    sget-object v1, Lcom/apple/android/music/player/e;->g:LQj/l0;

    .line 190
    .line 191
    const/4 v2, 0x3

    .line 192
    invoke-static {v1, p2, v2}, Landroidx/lifecycle/n;->b(LQj/g;Lei/e;I)Landroidx/lifecycle/CoroutineLiveData;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    new-instance v3, LSb/F5;

    .line 201
    .line 202
    const/16 v5, 0x9

    .line 203
    .line 204
    invoke-direct {v3, p0, v5}, LSb/F5;-><init>(Ljava/lang/Object;I)V

    .line 205
    .line 206
    .line 207
    new-instance v5, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$sam$androidx_lifecycle_Observer$0;

    .line 208
    .line 209
    invoke-direct {v5, v3}, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v1, v2, v5}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 213
    .line 214
    .line 215
    iget-object v1, p0, LDa/a;->T:Landroidx/recyclerview/widget/RecyclerView;

    .line 216
    .line 217
    invoke-virtual {v1, p1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setHasFixedSize(Z)V

    .line 221
    .line 222
    .line 223
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;

    .line 224
    .line 225
    if-eqz p1, :cond_6

    .line 226
    .line 227
    invoke-virtual {p1}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    .line 228
    .line 229
    .line 230
    move-result-object p2

    .line 231
    :cond_6
    invoke-virtual {v1, p2}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 232
    .line 233
    .line 234
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isAddMusicToPlaylistMode()Z

    .line 235
    .line 236
    .line 237
    move-result p1

    .line 238
    if-nez p1, :cond_7

    .line 239
    .line 240
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 241
    .line 242
    .line 243
    move-result-object p1

    .line 244
    invoke-static {p1, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 248
    .line 249
    .line 250
    move-result-object p2

    .line 251
    invoke-virtual {p2}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->getContainerBottomGradientOverlayColor()Landroidx/lifecycle/H;

    .line 252
    .line 253
    .line 254
    move-result-object p2

    .line 255
    const/16 v0, 0x18

    .line 256
    .line 257
    const/4 v2, 0x0

    .line 258
    invoke-static {v1, p1, p2, v2, v0}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a;->c(Landroidx/recyclerview/widget/RecyclerView;Landroidx/lifecycle/C;Landroidx/lifecycle/H;ZI)V

    .line 259
    .line 260
    .line 261
    :cond_7
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->n0:Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$c;

    .line 262
    .line 263
    if-eqz p1, :cond_8

    .line 264
    .line 265
    iget-object p2, p0, LDa/a;->T:Landroidx/recyclerview/widget/RecyclerView;

    .line 266
    .line 267
    invoke-virtual {p2, p1}, Landroidx/recyclerview/widget/RecyclerView;->j(Landroidx/recyclerview/widget/RecyclerView$s;)V

    .line 268
    .line 269
    .line 270
    :cond_8
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->m0:Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment$b;

    .line 271
    .line 272
    if-eqz p1, :cond_9

    .line 273
    .line 274
    iget-object p2, p0, LDa/a;->T:Landroidx/recyclerview/widget/RecyclerView;

    .line 275
    .line 276
    invoke-virtual {p2, p1}, Landroidx/recyclerview/widget/RecyclerView;->i(Landroidx/recyclerview/widget/RecyclerView$r;)V

    .line 277
    .line 278
    .line 279
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isAddMusicToPlaylistMode()Z

    .line 280
    .line 281
    .line 282
    move-result p1

    .line 283
    if-nez p1, :cond_a

    .line 284
    .line 285
    sget-object p1, LIa/d;->a:Landroid/graphics/drawable/Drawable;

    .line 286
    .line 287
    iget-object p1, p0, LDa/a;->T:Landroidx/recyclerview/widget/RecyclerView;

    .line 288
    .line 289
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;

    .line 290
    .line 291
    invoke-static {p1, p0}, LIa/d$a;->b(Landroidx/recyclerview/widget/RecyclerView;LHa/a;)V

    .line 292
    .line 293
    .line 294
    :cond_a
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
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->J1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    invoke-virtual {p1, v0}, Lcom/apple/android/music/search/Search2ViewModel;->setForceRequery(Z)V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->L1()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final uncheckCheckboxItemAtPosition(Ljava/lang/String;I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p2}, Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;->putBackSwipedItem(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final w1()Ljava/lang/Class;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "+",
            "Lcom/apple/android/music/library/LibraryBaseViewModel;",
            ">;"
        }
    .end annotation

    .line 1
    const-class p0, Lcom/apple/android/music/library/Search2LibraryTabViewModelImp;

    .line 2
    .line 3
    return-object p0
.end method

.method public final x1()I
    .locals 0

    .line 1
    const p0, 0x7f0d0259

    .line 2
    .line 3
    .line 4
    return p0
.end method
