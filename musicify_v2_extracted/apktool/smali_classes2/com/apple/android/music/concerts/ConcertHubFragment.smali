.class public final Lcom/apple/android/music/concerts/ConcertHubFragment;
.super LYb/i;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0014\u00b2\u0006\u000c\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010\u0007\u001a\u0004\u0018\u00010\u00068\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010\t\u001a\u0004\u0018\u00010\u00088\nX\u008a\u0084\u0002\u00b2\u0006\u0012\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\n8\nX\u008a\u0084\u0002\u00b2\u0006\u0014\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010\u0010\u001a\u0004\u0018\u00010\u00068\nX\u008a\u0084\u0002\u00b2\u0006\u0012\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u00120\u00118\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/concerts/ConcertHubFragment;",
        "LYb/i;",
        "<init>",
        "()V",
        "Lcom/apple/android/music/concerts/y;",
        "shelvesUiState",
        "Lj8/C;",
        "locationFilterState",
        "Lj8/x;",
        "dateFilterState",
        "",
        "Lj8/A;",
        "genreFilterState",
        "",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "allGenres",
        "showTooltip",
        "",
        "LBa/C$d;",
        "accumulator",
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
.field public static final synthetic d:I


# instance fields
.field public final a:Landroidx/lifecycle/d0;

.field public final b:Lj8/h;

.field public c:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, LYb/i;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/concerts/ConcertHubFragment$c;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/concerts/ConcertHubFragment$c;-><init>(Lcom/apple/android/music/concerts/ConcertHubFragment;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/concerts/ConcertHubFragment$d;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/concerts/ConcertHubFragment$d;-><init>(Lcom/apple/android/music/concerts/ConcertHubFragment$c;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v1, v2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 21
    .line 22
    const-class v2, Lcom/apple/android/music/concerts/ConcertHubViewModel;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lcom/apple/android/music/concerts/ConcertHubFragment$e;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Lcom/apple/android/music/concerts/ConcertHubFragment$e;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/concerts/ConcertHubFragment$f;

    .line 34
    .line 35
    invoke-direct {v3, v0}, Lcom/apple/android/music/concerts/ConcertHubFragment$f;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/concerts/ConcertHubFragment$g;

    .line 39
    .line 40
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/concerts/ConcertHubFragment$g;-><init>(Lcom/apple/android/music/concerts/ConcertHubFragment;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/concerts/ConcertHubFragment;->a:Landroidx/lifecycle/d0;

    .line 48
    .line 49
    new-instance v0, Lj8/h;

    .line 50
    .line 51
    invoke-direct {v0}, Lj8/h;-><init>()V

    .line 52
    .line 53
    .line 54
    iput-object v0, p0, Lcom/apple/android/music/concerts/ConcertHubFragment;->b:Lj8/h;

    .line 55
    .line 56
    return-void
.end method


# virtual methods
.method public final PageContent(Lz0/n;I)V
    .locals 9

    .line 1
    const p2, -0x3fbb588e

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/concerts/ConcertHubFragment;->t1()Lcom/apple/android/music/concerts/ConcertHubViewModel;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-virtual {p2}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->getShelvesUiStateFlow()LQj/x0;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-static {p2, p1}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/concerts/ConcertHubFragment;->t1()Lcom/apple/android/music/concerts/ConcertHubViewModel;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-virtual {p2}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->getSelectedLocationStateFlow()LQj/x0;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    invoke-static {p2, p1}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/concerts/ConcertHubFragment;->t1()Lcom/apple/android/music/concerts/ConcertHubViewModel;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    invoke-virtual {p2}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->getSelectedDateRangeStateFlow()LQj/x0;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    invoke-static {p2, p1}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    invoke-virtual {p0}, Lcom/apple/android/music/concerts/ConcertHubFragment;->t1()Lcom/apple/android/music/concerts/ConcertHubViewModel;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    invoke-virtual {p2}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->getSelectedGenresStateFlow()LQj/x0;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    invoke-static {p2, p1}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    invoke-virtual {p0}, Lcom/apple/android/music/concerts/ConcertHubFragment;->t1()Lcom/apple/android/music/concerts/ConcertHubViewModel;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    invoke-virtual {p2}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->getAllGenres()LQj/x0;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-static {p2, p1}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    invoke-virtual {p0}, Lcom/apple/android/music/concerts/ConcertHubFragment;->t1()Lcom/apple/android/music/concerts/ConcertHubViewModel;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    invoke-virtual {p2}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->getShowTooltipStateFlow()LQj/x0;

    .line 72
    .line 73
    .line 74
    move-result-object p2

    .line 75
    invoke-static {p2, p1}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 76
    .line 77
    .line 78
    move-result-object v7

    .line 79
    invoke-virtual {p0}, Lcom/apple/android/music/concerts/ConcertHubFragment;->t1()Lcom/apple/android/music/concerts/ConcertHubViewModel;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    invoke-virtual {p2}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->getShowDateBottomSheetState()Lz0/t0;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    invoke-interface {p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    invoke-interface {v6}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    check-cast v0, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 96
    .line 97
    const v1, -0x3c1f9272

    .line 98
    .line 99
    .line 100
    invoke-interface {p1, v1}, Lz0/n;->P(I)V

    .line 101
    .line 102
    .line 103
    invoke-interface {p1, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    invoke-interface {p1, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v8

    .line 111
    or-int/2addr v1, v8

    .line 112
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v8

    .line 116
    if-nez v1, :cond_0

    .line 117
    .line 118
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 119
    .line 120
    if-ne v8, v1, :cond_1

    .line 121
    .line 122
    :cond_0
    new-instance v8, LU5/J;

    .line 123
    .line 124
    const/4 v1, 0x4

    .line 125
    invoke-direct {v8, p0, v1, v6}, LU5/J;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    invoke-interface {p1, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    :cond_1
    check-cast v8, Loi/l;

    .line 132
    .line 133
    invoke-interface {p1}, Lz0/n;->J()V

    .line 134
    .line 135
    .line 136
    invoke-static {p2, v0, v8, p1}, Lz0/V;->a(Ljava/lang/Object;Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 137
    .line 138
    .line 139
    sget-object p2, LRb/n;->h:Lz0/E1;

    .line 140
    .line 141
    iget-object v0, p0, Lcom/apple/android/music/concerts/ConcertHubFragment;->b:Lj8/h;

    .line 142
    .line 143
    invoke-virtual {p2, v0}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 144
    .line 145
    .line 146
    move-result-object p2

    .line 147
    new-instance v0, Lcom/apple/android/music/concerts/ConcertHubFragment$a;

    .line 148
    .line 149
    move-object v1, p0

    .line 150
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/concerts/ConcertHubFragment$a;-><init>(Lcom/apple/android/music/concerts/ConcertHubFragment;Lz0/t0;Lz0/t0;Lz0/t0;Lz0/t0;Lz0/t0;Lz0/t0;)V

    .line 151
    .line 152
    .line 153
    const p0, -0x5fe2d54e

    .line 154
    .line 155
    .line 156
    const/4 v1, 0x1

    .line 157
    invoke-static {p0, v1, v0, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    const/16 v0, 0x38

    .line 162
    .line 163
    invoke-static {p2, p0, p1, v0}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 164
    .line 165
    .line 166
    invoke-interface {p1}, Lz0/n;->J()V

    .line 167
    .line 168
    .line 169
    return-void
.end method

.method public final getLockupFactory()LZb/g;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubFragment;->b:Lj8/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/concerts/ConcertHubFragment;->t1()Lcom/apple/android/music/concerts/ConcertHubViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->getShowDateBottomSheetState()Lz0/t0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/lang/Boolean;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    const-string p0, "DatePicker"

    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/concerts/ConcertHubFragment;->t1()Lcom/apple/android/music/concerts/ConcertHubViewModel;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->getAllGenres()LQj/x0;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-interface {v0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    const-string p0, "GenrePicker"

    .line 39
    .line 40
    return-object p0

    .line 41
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/concerts/ConcertHubFragment;->t1()Lcom/apple/android/music/concerts/ConcertHubViewModel;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->isLocationHydrated()Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_2

    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/apple/android/music/concerts/ConcertHubFragment;->t1()Lcom/apple/android/music/concerts/ConcertHubViewModel;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-virtual {p0}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->getSelectedLocationStateFlow()LQj/x0;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-interface {p0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    if-eqz p0, :cond_2

    .line 64
    .line 65
    const-string p0, "ConcertsLanding"

    .line 66
    .line 67
    return-object p0

    .line 68
    :cond_2
    const-string p0, "ConcertsLandingNoLocation"

    .line 69
    .line 70
    return-object p0
.end method

.method public final getMetricPageType()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Concerts"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getOptionsMenuLayout()I
    .locals 0

    .line 1
    const p0, 0x7f0f000e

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

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 1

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
    if-eqz p1, :cond_0

    .line 9
    .line 10
    const-string v0, "playActivityFeatureName"

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    :goto_0
    if-eqz p1, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->setPlayActivityFeatureName(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    :cond_1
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
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const-string v1, "url"

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    :goto_0
    iput-object v0, p0, Lcom/apple/android/music/concerts/ConcertHubFragment;->c:Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->invalidateOptionsMenu()V

    .line 23
    .line 24
    .line 25
    invoke-super {p0, p1, p2, p3}, LYb/f;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method

.method public final onFragmentHidden(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onFragmentHidden(Z)V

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
    invoke-virtual {p0}, Lcom/apple/android/music/concerts/ConcertHubFragment;->t1()Lcom/apple/android/music/concerts/ConcertHubViewModel;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0, p1}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->initUIStates(Landroid/content/Context;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .locals 2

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
    const v1, 0x7f0a09c7

    .line 11
    .line 12
    .line 13
    if-ne v0, v1, :cond_1

    .line 14
    .line 15
    iget-object p1, p0, Lcom/apple/android/music/concerts/ConcertHubFragment;->c:Ljava/lang/String;

    .line 16
    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    sget-object v0, Lcom/apple/android/music/common/E0;->a:Lcom/apple/android/music/common/E0;

    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    const-string v1, "requireContext(...)"

    .line 26
    .line 27
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    const/4 v0, 0x0

    .line 34
    invoke-static {p0, p1, v0}, Lcom/apple/android/music/common/E0;->b(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    const/4 p0, 0x1

    .line 38
    return p0

    .line 39
    :cond_1
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    return p0
.end method

.method public final onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/concerts/ConcertHubFragment;->t1()Lcom/apple/android/music/concerts/ConcertHubViewModel;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0, v0}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->initUIStates(Landroid/content/Context;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final t1()Lcom/apple/android/music/concerts/ConcertHubViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubFragment;->a:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/concerts/ConcertHubViewModel;

    .line 8
    .line 9
    return-object p0
.end method
