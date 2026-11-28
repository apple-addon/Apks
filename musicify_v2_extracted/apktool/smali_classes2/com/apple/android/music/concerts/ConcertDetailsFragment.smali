.class public final Lcom/apple/android/music/concerts/ConcertDetailsFragment;
.super LYb/i;
.source "MusicApp"

# interfaces
.implements LN8/r;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0007\u00b2\u0006\u000c\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/concerts/ConcertDetailsFragment;",
        "LYb/i;",
        "LN8/r;",
        "<init>",
        "()V",
        "Lcom/apple/android/music/concerts/l;",
        "uiState",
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
.field public static final synthetic g:I


# instance fields
.field public final a:Landroidx/lifecycle/d0;

.field public b:Z

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/String;

.field public e:Ljava/lang/String;

.field public final f:LZb/f;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, LYb/i;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LF7/l;

    .line 5
    .line 6
    const/16 v1, 0xb

    .line 7
    .line 8
    invoke-direct {v0, p0, v1}, LF7/l;-><init>(Ljava/lang/Object;I)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lcom/apple/android/music/concerts/ConcertDetailsFragment$b;

    .line 12
    .line 13
    invoke-direct {v1, p0}, Lcom/apple/android/music/concerts/ConcertDetailsFragment$b;-><init>(Lcom/apple/android/music/concerts/ConcertDetailsFragment;)V

    .line 14
    .line 15
    .line 16
    sget-object v2, Lai/m;->NONE:Lai/m;

    .line 17
    .line 18
    new-instance v3, Lcom/apple/android/music/concerts/ConcertDetailsFragment$c;

    .line 19
    .line 20
    invoke-direct {v3, v1}, Lcom/apple/android/music/concerts/ConcertDetailsFragment$c;-><init>(Lcom/apple/android/music/concerts/ConcertDetailsFragment$b;)V

    .line 21
    .line 22
    .line 23
    invoke-static {v2, v3}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 28
    .line 29
    const-class v3, Lcom/apple/android/music/concerts/ConcertDetailsViewModel;

    .line 30
    .line 31
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    new-instance v3, Lcom/apple/android/music/concerts/ConcertDetailsFragment$d;

    .line 36
    .line 37
    invoke-direct {v3, v1}, Lcom/apple/android/music/concerts/ConcertDetailsFragment$d;-><init>(Lai/k;)V

    .line 38
    .line 39
    .line 40
    new-instance v4, Lcom/apple/android/music/concerts/ConcertDetailsFragment$e;

    .line 41
    .line 42
    invoke-direct {v4, v1}, Lcom/apple/android/music/concerts/ConcertDetailsFragment$e;-><init>(Lai/k;)V

    .line 43
    .line 44
    .line 45
    invoke-static {p0, v2, v3, v4, v0}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    iput-object v0, p0, Lcom/apple/android/music/concerts/ConcertDetailsFragment;->a:Landroidx/lifecycle/d0;

    .line 50
    .line 51
    const/4 v0, 0x1

    .line 52
    iput-boolean v0, p0, Lcom/apple/android/music/concerts/ConcertDetailsFragment;->b:Z

    .line 53
    .line 54
    new-instance v0, LZb/f;

    .line 55
    .line 56
    invoke-direct {v0}, LZb/f;-><init>()V

    .line 57
    .line 58
    .line 59
    iput-object v0, p0, Lcom/apple/android/music/concerts/ConcertDetailsFragment;->f:LZb/f;

    .line 60
    .line 61
    return-void
.end method


# virtual methods
.method public final F0()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertDetailsFragment;->e:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final PageContent(Lz0/n;I)V
    .locals 2

    .line 1
    const p2, -0x72a04ae

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/concerts/ConcertDetailsFragment;->t1()Lcom/apple/android/music/concerts/ConcertDetailsViewModel;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-virtual {p2}, Lcom/apple/android/music/concerts/ConcertDetailsViewModel;->getConcertDetailsUiState()LQj/x0;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-static {p2, p1}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    sget-object v0, LRb/n;->h:Lz0/E1;

    .line 20
    .line 21
    iget-object v1, p0, Lcom/apple/android/music/concerts/ConcertDetailsFragment;->f:LZb/f;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    new-instance v1, Lcom/apple/android/music/concerts/ConcertDetailsFragment$a;

    .line 28
    .line 29
    invoke-direct {v1, p0, p2}, Lcom/apple/android/music/concerts/ConcertDetailsFragment$a;-><init>(Lcom/apple/android/music/concerts/ConcertDetailsFragment;Lz0/t0;)V

    .line 30
    .line 31
    .line 32
    const p0, -0x6968c16e

    .line 33
    .line 34
    .line 35
    const/4 p2, 0x1

    .line 36
    invoke-static {p0, p2, v1, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    const/16 p2, 0x38

    .line 41
    .line 42
    invoke-static {v0, p0, p1, p2}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 43
    .line 44
    .line 45
    invoke-interface {p1}, Lz0/n;->J()V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public final getHasDarkHeader()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/concerts/ConcertDetailsFragment;->b:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getLockupFactory()LZb/g;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertDetailsFragment;->f:LZb/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/concerts/ConcertDetailsFragment;->t1()Lcom/apple/android/music/concerts/ConcertDetailsViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/concerts/ConcertDetailsViewModel;->getConcertDetailsUiState()LQj/x0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lcom/apple/android/music/concerts/l;

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/concerts/ConcertDetailsFragment;->t1()Lcom/apple/android/music/concerts/ConcertDetailsViewModel;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/concerts/ConcertDetailsViewModel;->getShowTicketSheetState()Lz0/t0;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, Ljava/lang/Boolean;

    .line 28
    .line 29
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    if-eqz p0, :cond_0

    .line 34
    .line 35
    const-string p0, "GetTickets"

    .line 36
    .line 37
    return-object p0

    .line 38
    :cond_0
    instance-of p0, v0, Lcom/apple/android/music/concerts/l$c;

    .line 39
    .line 40
    if-eqz p0, :cond_1

    .line 41
    .line 42
    check-cast v0, Lcom/apple/android/music/concerts/l$c;

    .line 43
    .line 44
    iget-object p0, v0, Lcom/apple/android/music/concerts/l$c;->e:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0

    .line 51
    :cond_1
    instance-of p0, v0, Lcom/apple/android/music/concerts/l$b;

    .line 52
    .line 53
    if-eqz p0, :cond_2

    .line 54
    .line 55
    check-cast v0, Lcom/apple/android/music/concerts/l$b;

    .line 56
    .line 57
    iget-object p0, v0, Lcom/apple/android/music/concerts/l$b;->a:Ljava/lang/String;

    .line 58
    .line 59
    return-object p0

    .line 60
    :cond_2
    const/4 p0, 0x0

    .line 61
    return-object p0
.end method

.method public final getMetricPageType()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "ConcertDetails"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getOptionsMenuLayout()I
    .locals 0

    .line 1
    const p0, 0x7f0f000d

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

.method public final onBackPressed()Z
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 6
    .line 7
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 8
    .line 9
    const/4 v5, 0x0

    .line 10
    const/4 v6, 0x0

    .line 11
    const-string v3, "Back"

    .line 12
    .line 13
    const/4 v4, 0x0

    .line 14
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 15
    .line 16
    .line 17
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onBackPressed()Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    const/4 v0, 0x0

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const-string v1, "adamId"

    .line 12
    .line 13
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move-object p1, v0

    .line 19
    :goto_0
    iput-object p1, p0, Lcom/apple/android/music/concerts/ConcertDetailsFragment;->c:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    const-string v1, "artist"

    .line 28
    .line 29
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    move-object p1, v0

    .line 35
    :goto_1
    iput-object p1, p0, Lcom/apple/android/music/concerts/ConcertDetailsFragment;->d:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    if-eqz p1, :cond_2

    .line 42
    .line 43
    const-string v0, "intent_key_recommendation_id"

    .line 44
    .line 45
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    :cond_2
    iput-object v0, p0, Lcom/apple/android/music/concerts/ConcertDetailsFragment;->e:Ljava/lang/String;

    .line 50
    .line 51
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    const-string v0, "inflater"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "concert_detail"

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->pushPlayActivityFeatureName(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-super {p0, p1, p2, p3}, LYb/f;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public final onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .locals 4

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const v1, 0x7f0a0081

    .line 11
    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    if-eq v0, v1, :cond_1

    .line 15
    .line 16
    const v1, 0x7f0a09c7

    .line 17
    .line 18
    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    return p0

    .line 26
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/concerts/ConcertDetailsFragment;->t1()Lcom/apple/android/music/concerts/ConcertDetailsViewModel;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1}, Lcom/apple/android/music/concerts/ConcertDetailsViewModel;->getConcertDetailsUiState()LQj/x0;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-interface {p1}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    check-cast p1, Lcom/apple/android/music/concerts/l;

    .line 39
    .line 40
    instance-of v0, p1, Lcom/apple/android/music/concerts/l$c;

    .line 41
    .line 42
    if-eqz v0, :cond_2

    .line 43
    .line 44
    check-cast p1, Lcom/apple/android/music/concerts/l$c;

    .line 45
    .line 46
    iget-object v0, p1, Lcom/apple/android/music/concerts/l$c;->l:Ljava/lang/String;

    .line 47
    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    sget-object v1, Lcom/apple/android/music/common/E0;->a:Lcom/apple/android/music/common/E0;

    .line 51
    .line 52
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    const-string v3, "requireContext(...)"

    .line 57
    .line 58
    invoke-static {p0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    iget-object p1, p1, Lcom/apple/android/music/concerts/l$c;->k:Ljava/lang/String;

    .line 65
    .line 66
    invoke-static {p0, v0, p1}, Lcom/apple/android/music/common/E0;->b(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    return v2

    .line 70
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/concerts/ConcertDetailsFragment;->t1()Lcom/apple/android/music/concerts/ConcertDetailsViewModel;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-virtual {p1}, Lcom/apple/android/music/concerts/ConcertDetailsViewModel;->getConcertData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    if-eqz p1, :cond_2

    .line 79
    .line 80
    invoke-virtual {p0}, LYb/i;->getViewController()Lcom/apple/android/music/common/t0;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    const v1, 0x7f0a0823

    .line 85
    .line 86
    .line 87
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    new-instance v3, Ljava/lang/ref/WeakReference;

    .line 92
    .line 93
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    invoke-direct {v3, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    new-instance p0, Lkotlin/Pair;

    .line 101
    .line 102
    invoke-direct {p0, v1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    invoke-static {p0}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    const/4 v1, 0x0

    .line 110
    const/4 v3, 0x0

    .line 111
    invoke-virtual {v0, p1, p0, v1, v3}, Lcom/apple/android/music/common/t0;->E0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;ILandroid/os/Bundle;)V

    .line 112
    .line 113
    .line 114
    :cond_2
    return v2
.end method

.method public final setHasDarkHeader(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/concerts/ConcertDetailsFragment;->b:Z

    .line 2
    .line 3
    return-void
.end method

.method public final t1()Lcom/apple/android/music/concerts/ConcertDetailsViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertDetailsFragment;->a:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/concerts/ConcertDetailsViewModel;

    .line 8
    .line 9
    return-object p0
.end method
