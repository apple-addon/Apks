.class public final Lcom/apple/android/music/search/fragments/viewpager/b;
.super Lcom/apple/android/music/search/fragments/viewpager/v;
.source "MusicApp"

# interfaces
.implements LHa/b;
.implements LHa/c;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\t\u001a\u00020\u00082\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\u0008\t\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/apple/android/music/search/fragments/viewpager/b;",
        "Lcom/apple/android/music/search/fragments/viewpager/v;",
        "LHa/b;",
        "LHa/c;",
        "<init>",
        "()V",
        "Lcom/apple/android/music/events/ConnectedToCellularEvent;",
        "e",
        "",
        "onEventMainThread",
        "(Lcom/apple/android/music/events/ConnectedToCellularEvent;)V",
        "Lcom/apple/android/music/events/ConnectedToWifiEvent;",
        "(Lcom/apple/android/music/events/ConnectedToWifiEvent;)V",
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
.field public static final synthetic n0:I


# instance fields
.field public f0:Lq8/m5;

.field public g0:Z

.field public h0:Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;

.field public i0:Lcom/apple/android/music/metrics/d;

.field public final j0:Landroidx/lifecycle/d0;

.field public final k0:Landroidx/lifecycle/d0;

.field public l0:Lcom/apple/android/music/search/fragments/viewpager/b$b;

.field public m0:Lcom/apple/android/music/search/fragments/viewpager/b$a;


# direct methods
.method public constructor <init>()V
    .locals 7

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/search/fragments/viewpager/v;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LF7/b;

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    invoke-direct {v0, p0, v1}, LF7/b;-><init>(Ljava/lang/Object;I)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lcom/apple/android/music/search/fragments/viewpager/b$c;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/apple/android/music/search/fragments/viewpager/b$c;-><init>(Lcom/apple/android/music/search/fragments/viewpager/b;)V

    .line 13
    .line 14
    .line 15
    sget-object v2, Lai/m;->NONE:Lai/m;

    .line 16
    .line 17
    new-instance v3, Lcom/apple/android/music/search/fragments/viewpager/b$d;

    .line 18
    .line 19
    invoke-direct {v3, v1}, Lcom/apple/android/music/search/fragments/viewpager/b$d;-><init>(Lcom/apple/android/music/search/fragments/viewpager/b$c;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v2, v3}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    sget-object v3, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 27
    .line 28
    const-class v4, Lcom/apple/android/music/search2/RecentlySearchedViewModel;

    .line 29
    .line 30
    invoke-virtual {v3, v4}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    new-instance v5, Lcom/apple/android/music/search/fragments/viewpager/b$e;

    .line 35
    .line 36
    invoke-direct {v5, v1}, Lcom/apple/android/music/search/fragments/viewpager/b$e;-><init>(Lai/k;)V

    .line 37
    .line 38
    .line 39
    new-instance v6, Lcom/apple/android/music/search/fragments/viewpager/b$f;

    .line 40
    .line 41
    invoke-direct {v6, v1}, Lcom/apple/android/music/search/fragments/viewpager/b$f;-><init>(Lai/k;)V

    .line 42
    .line 43
    .line 44
    invoke-static {p0, v4, v5, v6, v0}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->j0:Landroidx/lifecycle/d0;

    .line 49
    .line 50
    new-instance v0, LF7/c;

    .line 51
    .line 52
    const/4 v1, 0x6

    .line 53
    invoke-direct {v0, p0, v1}, LF7/c;-><init>(Ljava/lang/Object;I)V

    .line 54
    .line 55
    .line 56
    new-instance v1, Lcom/apple/android/music/search/fragments/viewpager/b$g;

    .line 57
    .line 58
    invoke-direct {v1, p0}, Lcom/apple/android/music/search/fragments/viewpager/b$g;-><init>(Lcom/apple/android/music/search/fragments/viewpager/b;)V

    .line 59
    .line 60
    .line 61
    new-instance v4, Lcom/apple/android/music/search/fragments/viewpager/b$h;

    .line 62
    .line 63
    invoke-direct {v4, v1}, Lcom/apple/android/music/search/fragments/viewpager/b$h;-><init>(Lcom/apple/android/music/search/fragments/viewpager/b$g;)V

    .line 64
    .line 65
    .line 66
    invoke-static {v2, v4}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    const-class v2, Lcom/apple/android/music/search/Search2HintsViewModel;

    .line 71
    .line 72
    invoke-virtual {v3, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    new-instance v3, Lcom/apple/android/music/search/fragments/viewpager/b$i;

    .line 77
    .line 78
    invoke-direct {v3, v1}, Lcom/apple/android/music/search/fragments/viewpager/b$i;-><init>(Lai/k;)V

    .line 79
    .line 80
    .line 81
    new-instance v4, Lcom/apple/android/music/search/fragments/viewpager/b$j;

    .line 82
    .line 83
    invoke-direct {v4, v1}, Lcom/apple/android/music/search/fragments/viewpager/b$j;-><init>(Lai/k;)V

    .line 84
    .line 85
    .line 86
    invoke-static {p0, v2, v3, v4, v0}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->k0:Landroidx/lifecycle/d0;

    .line 91
    .line 92
    new-instance v0, Lcom/apple/android/music/search/fragments/viewpager/b$b;

    .line 93
    .line 94
    invoke-direct {v0, p0}, Lcom/apple/android/music/search/fragments/viewpager/b$b;-><init>(Lcom/apple/android/music/search/fragments/viewpager/b;)V

    .line 95
    .line 96
    .line 97
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->l0:Lcom/apple/android/music/search/fragments/viewpager/b$b;

    .line 98
    .line 99
    new-instance v0, Lcom/apple/android/music/search/fragments/viewpager/b$a;

    .line 100
    .line 101
    invoke-direct {v0, p0}, Lcom/apple/android/music/search/fragments/viewpager/b$a;-><init>(Lcom/apple/android/music/search/fragments/viewpager/b;)V

    .line 102
    .line 103
    .line 104
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->m0:Lcom/apple/android/music/search/fragments/viewpager/b$a;

    .line 105
    .line 106
    return-void
.end method


# virtual methods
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
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/b;->J1()Lcom/apple/android/music/search/Search2HintsViewModel;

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

.method public final H1(LDa/a$a;)V
    .locals 1

    .line 1
    const-string v0, "searchType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LDa/a;->D1()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final I1(Ljava/lang/String;LDa/a$a;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/b;->reload()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final J1()Lcom/apple/android/music/search/Search2HintsViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->k0:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/search/Search2HintsViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final K1(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "searchTerm"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LDa/a$a;->HINTS:LDa/a$a;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lcom/apple/android/music/search/fragments/viewpager/b;->H1(LDa/a$a;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/b;->J1()Lcom/apple/android/music/search/Search2HintsViewModel;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search/Search2HintsViewModel;->performHintSearch(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    :cond_0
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
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/b;->J1()Lcom/apple/android/music/search/Search2HintsViewModel;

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
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/b;->J1()Lcom/apple/android/music/search/Search2HintsViewModel;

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
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->i0:Lcom/apple/android/music/metrics/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPage()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Search_SearchHints"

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
    const-string p0, "Search"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageUrl()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/b;->J1()Lcom/apple/android/music/search/Search2HintsViewModel;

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
    invoke-virtual {v0}, Lcom/apple/android/music/search/Search2HintsViewModel;->getStoreFrontID()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, v1

    .line 14
    :goto_0
    if-eqz v0, :cond_2

    .line 15
    .line 16
    invoke-static {v0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/b;->J1()Lcom/apple/android/music/search/Search2HintsViewModel;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    if-eqz p0, :cond_2

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/search/Search2HintsViewModel;->getPageUrl()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0

    .line 34
    :cond_2
    :goto_1
    return-object v1
.end method

.method public final isItemInSession(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/b;->J1()Lcom/apple/android/music/search/Search2HintsViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/search/Search2ViewModel;->getPlaylistSession()LJ9/a;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    invoke-interface {p0, p1}, LJ9/a;->f(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 17
    .line 18
    .line 19
    :cond_0
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 20
    .line 21
    return-object p0
.end method

.method public final isMetricEnabled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->g0:Z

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
    iget-object p0, p0, LDa/a;->c0:Lcom/apple/android/music/search/SearchViewModel;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Search2Hint;->getSearchTerm()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search/SearchViewModel;->setNewSearchTerm(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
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
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->j0:Landroidx/lifecycle/d0;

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

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, LDa/a;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, LDa/a;->d0:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 5
    .line 6
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    invoke-virtual {p1, v0, v1}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->setPageRequestTime(J)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/b;->J1()Lcom/apple/android/music/search/Search2HintsViewModel;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isAddMusicToPlaylistMode()Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    invoke-virtual {p1, p0}, Lcom/apple/android/music/search/Search2ViewModel;->setAddMusicMode(Z)V

    .line 24
    .line 25
    .line 26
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
    const v0, 0x7f0d0257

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
    check-cast p1, Lq8/m5;

    .line 20
    .line 21
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->f0:Lq8/m5;

    .line 22
    .line 23
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    if-eqz p1, :cond_0

    .line 28
    .line 29
    invoke-static {p1}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    const/4 p2, 0x1

    .line 34
    if-ne p1, p2, :cond_0

    .line 35
    .line 36
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    const p2, 0x7f070194

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    const p3, 0x7f070527

    .line 52
    .line 53
    .line 54
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getDimension(I)F

    .line 55
    .line 56
    .line 57
    move-result p2

    .line 58
    iget-object p3, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->f0:Lq8/m5;

    .line 59
    .line 60
    if-eqz p3, :cond_0

    .line 61
    .line 62
    sub-float/2addr p2, p1

    .line 63
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-virtual {p3, p1}, Lq8/m5;->o0(Ljava/lang/Float;)V

    .line 68
    .line 69
    .line 70
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->f0:Lq8/m5;

    .line 71
    .line 72
    if-eqz p0, :cond_1

    .line 73
    .line 74
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 75
    .line 76
    return-object p0

    .line 77
    :cond_1
    const/4 p0, 0x0

    .line 78
    return-object p0
.end method

.method public final onDestroyView()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->l0:Lcom/apple/android/music/search/fragments/viewpager/b$b;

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
    iput-object v1, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->l0:Lcom/apple/android/music/search/fragments/viewpager/b$b;

    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->m0:Lcom/apple/android/music/search/fragments/viewpager/b$a;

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
    iput-object v1, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->m0:Lcom/apple/android/music/search/fragments/viewpager/b$a;

    .line 23
    .line 24
    :cond_1
    iput-object v1, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->h0:Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;

    .line 25
    .line 26
    iput-object v1, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->i0:Lcom/apple/android/music/metrics/d;

    .line 27
    .line 28
    iput-object v1, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->f0:Lq8/m5;

    .line 29
    .line 30
    invoke-super {p0}, LDa/a;->onDestroyView()V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final onEventMainThread(Lcom/apple/android/music/events/ConnectedToCellularEvent;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onEventMainThread(Lcom/apple/android/music/events/ConnectedToWifiEvent;)V
    .locals 0

    .line 2
    return-void
.end method

.method public final onStart()V
    .locals 2

    .line 1
    invoke-super {p0}, LDa/a;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->i0:Lcom/apple/android/music/metrics/d;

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
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->i0:Lcom/apple/android/music/metrics/d;

    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->i0:Lcom/apple/android/music/metrics/d;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    iget-object v1, p0, LDa/a;->T:Landroidx/recyclerview/widget/RecyclerView;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, LN8/d;->a(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 22
    .line 23
    .line 24
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->h0:Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;

    .line 25
    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->i0:Lcom/apple/android/music/metrics/d;

    .line 29
    .line 30
    invoke-virtual {v0, p0}, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;->setImpressionLogger(LN8/d;)V

    .line 31
    .line 32
    .line 33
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
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->i0:Lcom/apple/android/music/metrics/d;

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
    .locals 7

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
    invoke-virtual {p0}, LDa/a;->D1()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/b;->J1()Lcom/apple/android/music/search/Search2HintsViewModel;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/apple/android/music/common/StoreResponseViewModel;->getPageResponse()Landroidx/lifecycle/MutableLiveData;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    new-instance v0, Lcom/apple/android/music/search/fragments/viewpager/a;

    .line 29
    .line 30
    invoke-direct {v0, p0}, Lcom/apple/android/music/search/fragments/viewpager/a;-><init>(Lcom/apple/android/music/search/fragments/viewpager/b;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, p2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    if-eqz p1, :cond_1

    .line 41
    .line 42
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    if-eqz p1, :cond_1

    .line 47
    .line 48
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/b;->J1()Lcom/apple/android/music/search/Search2HintsViewModel;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    if-eqz p2, :cond_1

    .line 53
    .line 54
    invoke-virtual {p2}, Lcom/apple/android/music/search/Search2ViewModel;->getPidLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    if-eqz p2, :cond_1

    .line 59
    .line 60
    new-instance v0, Landroidx/lifecycle/m;

    .line 61
    .line 62
    const/4 v1, 0x2

    .line 63
    invoke-direct {v0, p0, v1}, Landroidx/lifecycle/m;-><init>(Ljava/lang/Object;I)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p2, p1, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 67
    .line 68
    .line 69
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/b;->J1()Lcom/apple/android/music/search/Search2HintsViewModel;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    if-eqz p1, :cond_2

    .line 74
    .line 75
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isAddMusicToPlaylistMode()Z

    .line 76
    .line 77
    .line 78
    move-result p2

    .line 79
    invoke-virtual {p1, p2}, Lcom/apple/android/music/search/Search2ViewModel;->setAddMusicMode(Z)V

    .line 80
    .line 81
    .line 82
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/b;->J1()Lcom/apple/android/music/search/Search2HintsViewModel;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    const-string p2, "getViewLifecycleOwner(...)"

    .line 87
    .line 88
    if-eqz p1, :cond_3

    .line 89
    .line 90
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-static {v0, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p1, v0}, Lcom/apple/android/music/search/Search2ViewModel;->observeWithLifeCycleOwner(Landroidx/lifecycle/C;)V

    .line 98
    .line 99
    .line 100
    :cond_3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    const v0, 0x7f07050c

    .line 105
    .line 106
    .line 107
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getDimension(I)F

    .line 108
    .line 109
    .line 110
    move-result p1

    .line 111
    new-instance v0, LV7/c;

    .line 112
    .line 113
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-direct {v0, p1, v1}, LV7/c;-><init>(FLandroid/content/Context;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    const v1, 0x7f06044c

    .line 125
    .line 126
    .line 127
    invoke-virtual {p1, v1}, Landroid/content/Context;->getColor(I)I

    .line 128
    .line 129
    .line 130
    move-result p1

    .line 131
    iget-object v1, v0, LV7/c;->a:Landroid/graphics/Paint;

    .line 132
    .line 133
    invoke-virtual {v1, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    const/high16 v1, 0x3f000000    # 0.5f

    .line 145
    .line 146
    const/4 v2, 0x1

    .line 147
    invoke-static {v2, v1, p1}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 148
    .line 149
    .line 150
    move-result p1

    .line 151
    float-to-int p1, p1

    .line 152
    int-to-float p1, p1

    .line 153
    iput p1, v0, LV7/c;->b:F

    .line 154
    .line 155
    iget-object p1, p0, LDa/a;->T:Landroidx/recyclerview/widget/RecyclerView;

    .line 156
    .line 157
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->g(Landroidx/recyclerview/widget/RecyclerView$m;)V

    .line 158
    .line 159
    .line 160
    new-instance p1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 161
    .line 162
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 163
    .line 164
    .line 165
    invoke-direct {p1, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 166
    .line 167
    .line 168
    new-instance v0, LGa/b;

    .line 169
    .line 170
    const/4 v1, 0x0

    .line 171
    invoke-direct {v0, v1, p0}, LGa/b;-><init>(ZLcom/apple/android/music/search/fragments/viewpager/v;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/b;->J1()Lcom/apple/android/music/search/Search2HintsViewModel;

    .line 175
    .line 176
    .line 177
    move-result-object v3

    .line 178
    const/4 v4, 0x0

    .line 179
    if-eqz v3, :cond_4

    .line 180
    .line 181
    invoke-virtual {v3}, Lcom/apple/android/music/search/Search2ViewModel;->getPlaylistSession()LJ9/a;

    .line 182
    .line 183
    .line 184
    move-result-object v3

    .line 185
    goto :goto_0

    .line 186
    :cond_4
    move-object v3, v4

    .line 187
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 188
    .line 189
    .line 190
    move-result-object v5

    .line 191
    if-eqz v5, :cond_5

    .line 192
    .line 193
    const-string v6, "intent_key_fragments_to_pop"

    .line 194
    .line 195
    invoke-virtual {v5, v6, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 196
    .line 197
    .line 198
    move-result v5

    .line 199
    goto :goto_1

    .line 200
    :cond_5
    move v5, v1

    .line 201
    :goto_1
    if-eqz v3, :cond_6

    .line 202
    .line 203
    iput-object v3, v0, Lcom/apple/android/music/common/r;->b:LJ9/a;

    .line 204
    .line 205
    iput v5, v0, Lcom/apple/android/music/common/r;->y:I

    .line 206
    .line 207
    :cond_6
    new-instance v3, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;

    .line 208
    .line 209
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 210
    .line 211
    .line 212
    move-result-object v5

    .line 213
    invoke-static {v5, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    invoke-direct {v3, p0, p0, v0, v5}, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;-><init>(LHa/b;LHa/c;LGa/b;Landroidx/lifecycle/C;)V

    .line 217
    .line 218
    .line 219
    iput-object v3, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->h0:Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;

    .line 220
    .line 221
    iget-object v0, p0, LDa/a;->T:Landroidx/recyclerview/widget/RecyclerView;

    .line 222
    .line 223
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/RecyclerView;->setHasFixedSize(Z)V

    .line 227
    .line 228
    .line 229
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->h0:Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;

    .line 230
    .line 231
    if-eqz p1, :cond_7

    .line 232
    .line 233
    invoke-virtual {p1}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    .line 234
    .line 235
    .line 236
    move-result-object v4

    .line 237
    :cond_7
    invoke-virtual {v0, v4}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isAddMusicToPlaylistMode()Z

    .line 241
    .line 242
    .line 243
    move-result p1

    .line 244
    if-nez p1, :cond_8

    .line 245
    .line 246
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 254
    .line 255
    .line 256
    move-result-object p2

    .line 257
    invoke-virtual {p2}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->getContainerBottomGradientOverlayColor()Landroidx/lifecycle/H;

    .line 258
    .line 259
    .line 260
    move-result-object p2

    .line 261
    const/16 v2, 0x18

    .line 262
    .line 263
    invoke-static {v0, p1, p2, v1, v2}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a;->c(Landroidx/recyclerview/widget/RecyclerView;Landroidx/lifecycle/C;Landroidx/lifecycle/H;ZI)V

    .line 264
    .line 265
    .line 266
    :cond_8
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->h0:Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;

    .line 267
    .line 268
    if-eqz p1, :cond_9

    .line 269
    .line 270
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isAddMusicToPlaylistMode()Z

    .line 271
    .line 272
    .line 273
    move-result p2

    .line 274
    invoke-virtual {p1, p2}, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;->setAddMusicMode(Z)V

    .line 275
    .line 276
    .line 277
    :cond_9
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->l0:Lcom/apple/android/music/search/fragments/viewpager/b$b;

    .line 278
    .line 279
    if-eqz p1, :cond_a

    .line 280
    .line 281
    iget-object p2, p0, LDa/a;->T:Landroidx/recyclerview/widget/RecyclerView;

    .line 282
    .line 283
    invoke-virtual {p2, p1}, Landroidx/recyclerview/widget/RecyclerView;->j(Landroidx/recyclerview/widget/RecyclerView$s;)V

    .line 284
    .line 285
    .line 286
    :cond_a
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->m0:Lcom/apple/android/music/search/fragments/viewpager/b$a;

    .line 287
    .line 288
    if-eqz p1, :cond_b

    .line 289
    .line 290
    iget-object p2, p0, LDa/a;->T:Landroidx/recyclerview/widget/RecyclerView;

    .line 291
    .line 292
    invoke-virtual {p2, p1}, Landroidx/recyclerview/widget/RecyclerView;->i(Landroidx/recyclerview/widget/RecyclerView$r;)V

    .line 293
    .line 294
    .line 295
    :cond_b
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isAddMusicToPlaylistMode()Z

    .line 296
    .line 297
    .line 298
    move-result p1

    .line 299
    if-nez p1, :cond_c

    .line 300
    .line 301
    sget-object p1, LIa/d;->a:Landroid/graphics/drawable/Drawable;

    .line 302
    .line 303
    iget-object p1, p0, LDa/a;->T:Landroidx/recyclerview/widget/RecyclerView;

    .line 304
    .line 305
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->h0:Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;

    .line 306
    .line 307
    invoke-static {p1, p0}, LIa/d$a;->b(Landroidx/recyclerview/widget/RecyclerView;LHa/a;)V

    .line 308
    .line 309
    .line 310
    :cond_c
    return-void
.end method

.method public final reload()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->canLoadContent()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_3

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->removeErrorPage()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getParentFragment()Landroidx/fragment/app/o;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move-object v0, v1

    .line 23
    :goto_0
    instance-of v2, v0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;

    .line 24
    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    check-cast v0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;

    .line 28
    .line 29
    iget-object v0, v0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->b:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    invoke-virtual {v0}, Landroidx/appcompat/widget/SearchView;->getQuery()Ljava/lang/CharSequence;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    :cond_1
    if-eqz v1, :cond_3

    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-nez v0, :cond_2

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_2
    invoke-virtual {p0, v1}, Lcom/apple/android/music/search/fragments/viewpager/b;->K1(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    :cond_3
    :goto_1
    return-void
.end method

.method public final reloadFromFavoriteUpdateEvent(Lcom/apple/android/music/common/v0;)V
    .locals 2

    .line 1
    const-string v0, "newFavoriteStateItem"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/b;->J1()Lcom/apple/android/music/search/Search2HintsViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/apple/android/music/search/Search2ViewModel;->getLastHintSearchTerm()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/b;->J1()Lcom/apple/android/music/search/Search2HintsViewModel;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    invoke-virtual {v0, v1}, Lcom/apple/android/music/search/Search2ViewModel;->setForceRequery(Z)V

    .line 26
    .line 27
    .line 28
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/b;->J1()Lcom/apple/android/music/search/Search2HintsViewModel;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    if-eqz p0, :cond_1

    .line 33
    .line 34
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search/Search2HintsViewModel;->performHintSearch(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    return-void
.end method

.method public final uncheckCheckboxItemAtPosition(Ljava/lang/String;I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->h0:Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p2}, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;->putBackSwipedItem(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
