.class public final Lcom/apple/android/music/songcredits2/SongCreditsFragment;
.super LYb/i;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0006\u00b2\u0006\u000c\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/songcredits2/SongCreditsFragment;",
        "LYb/i;",
        "<init>",
        "()V",
        "Lcom/apple/android/music/songcredits2/viewmodel/a;",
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
.field public static final synthetic d:I


# instance fields
.field public final a:LZb/f;

.field public final b:Landroidx/lifecycle/d0;

.field public c:Z


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, LYb/i;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LZb/f;

    .line 5
    .line 6
    invoke-direct {v0}, LZb/f;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/songcredits2/SongCreditsFragment;->a:LZb/f;

    .line 10
    .line 11
    new-instance v0, LI/q0;

    .line 12
    .line 13
    const/16 v1, 0xb

    .line 14
    .line 15
    invoke-direct {v0, p0, v1}, LI/q0;-><init>(Ljava/lang/Object;I)V

    .line 16
    .line 17
    .line 18
    new-instance v1, Lcom/apple/android/music/songcredits2/SongCreditsFragment$b;

    .line 19
    .line 20
    invoke-direct {v1, p0}, Lcom/apple/android/music/songcredits2/SongCreditsFragment$b;-><init>(Lcom/apple/android/music/songcredits2/SongCreditsFragment;)V

    .line 21
    .line 22
    .line 23
    sget-object v2, Lai/m;->NONE:Lai/m;

    .line 24
    .line 25
    new-instance v3, Lcom/apple/android/music/songcredits2/SongCreditsFragment$c;

    .line 26
    .line 27
    invoke-direct {v3, v1}, Lcom/apple/android/music/songcredits2/SongCreditsFragment$c;-><init>(Lcom/apple/android/music/songcredits2/SongCreditsFragment$b;)V

    .line 28
    .line 29
    .line 30
    invoke-static {v2, v3}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 35
    .line 36
    const-class v3, Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel;

    .line 37
    .line 38
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    new-instance v3, Lcom/apple/android/music/songcredits2/SongCreditsFragment$d;

    .line 43
    .line 44
    invoke-direct {v3, v1}, Lcom/apple/android/music/songcredits2/SongCreditsFragment$d;-><init>(Lai/k;)V

    .line 45
    .line 46
    .line 47
    new-instance v4, Lcom/apple/android/music/songcredits2/SongCreditsFragment$e;

    .line 48
    .line 49
    invoke-direct {v4, v1}, Lcom/apple/android/music/songcredits2/SongCreditsFragment$e;-><init>(Lai/k;)V

    .line 50
    .line 51
    .line 52
    invoke-static {p0, v2, v3, v4, v0}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    iput-object v0, p0, Lcom/apple/android/music/songcredits2/SongCreditsFragment;->b:Landroidx/lifecycle/d0;

    .line 57
    .line 58
    return-void
.end method


# virtual methods
.method public final PageContent(Lz0/n;I)V
    .locals 2

    .line 1
    const p2, -0x691effe8

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    iget-object p2, p0, Lcom/apple/android/music/songcredits2/SongCreditsFragment;->b:Landroidx/lifecycle/d0;

    .line 8
    .line 9
    invoke-virtual {p2}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    check-cast p2, Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel;

    .line 14
    .line 15
    invoke-virtual {p2}, Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel;->getSongCreditsUiState()LQj/x0;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-static {p2, p1}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    const v0, 0x59ff1b09

    .line 24
    .line 25
    .line 26
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 27
    .line 28
    .line 29
    invoke-interface {p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Lcom/apple/android/music/songcredits2/viewmodel/a;

    .line 34
    .line 35
    instance-of v0, v0, Lcom/apple/android/music/songcredits2/viewmodel/a$c;

    .line 36
    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    const v0, 0x59ff233b

    .line 40
    .line 41
    .line 42
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 43
    .line 44
    .line 45
    invoke-interface {p1, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    if-nez v0, :cond_0

    .line 54
    .line 55
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 56
    .line 57
    if-ne v1, v0, :cond_1

    .line 58
    .line 59
    :cond_0
    new-instance v1, LFj/m;

    .line 60
    .line 61
    const/16 v0, 0xc

    .line 62
    .line 63
    invoke-direct {v1, p0, v0}, LFj/m;-><init>(Ljava/lang/Object;I)V

    .line 64
    .line 65
    .line 66
    invoke-interface {p1, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    :cond_1
    check-cast v1, Loi/a;

    .line 70
    .line 71
    invoke-interface {p1}, Lz0/n;->J()V

    .line 72
    .line 73
    .line 74
    invoke-interface {p1, v1}, Lz0/n;->D(Loi/a;)V

    .line 75
    .line 76
    .line 77
    :cond_2
    invoke-interface {p1}, Lz0/n;->J()V

    .line 78
    .line 79
    .line 80
    sget-object v0, LRb/n;->h:Lz0/E1;

    .line 81
    .line 82
    iget-object v1, p0, Lcom/apple/android/music/songcredits2/SongCreditsFragment;->a:LZb/f;

    .line 83
    .line 84
    invoke-virtual {v0, v1}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    new-instance v1, Lcom/apple/android/music/songcredits2/SongCreditsFragment$a;

    .line 89
    .line 90
    invoke-direct {v1, p0, p2}, Lcom/apple/android/music/songcredits2/SongCreditsFragment$a;-><init>(Lcom/apple/android/music/songcredits2/SongCreditsFragment;Lz0/t0;)V

    .line 91
    .line 92
    .line 93
    const p0, 0x3e9a1358

    .line 94
    .line 95
    .line 96
    const/4 p2, 0x1

    .line 97
    invoke-static {p0, p2, v1, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    const/16 p2, 0x38

    .line 102
    .line 103
    invoke-static {v0, p0, p1, p2}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 104
    .line 105
    .line 106
    invoke-interface {p1}, Lz0/n;->J()V

    .line 107
    .line 108
    .line 109
    return-void
.end method

.method public final getHasDarkHeader()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/songcredits2/SongCreditsFragment;->c:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getLockupFactory()LZb/g;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/songcredits2/SongCreditsFragment;->a:LZb/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/songcredits2/SongCreditsFragment;->b:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel;->getSongCreditsData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return-object p0
.end method

.method public final getMetricPageType()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Credits"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getOptionsMenuLayout()I
    .locals 0

    .line 1
    const p0, 0x7f0f0001

    .line 2
    .line 3
    .line 4
    return p0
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
    if-ne v0, v1, :cond_1

    .line 14
    .line 15
    iget-object p1, p0, Lcom/apple/android/music/songcredits2/SongCreditsFragment;->b:Landroidx/lifecycle/d0;

    .line 16
    .line 17
    invoke-virtual {p1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel;

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel;->getSongCreditsData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const/4 v0, 0x1

    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    invoke-virtual {p0}, LYb/i;->getViewController()Lcom/apple/android/music/common/t0;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    const v2, 0x7f0a0823

    .line 35
    .line 36
    .line 37
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    new-instance v3, Ljava/lang/ref/WeakReference;

    .line 42
    .line 43
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-direct {v3, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    new-instance p0, Lkotlin/Pair;

    .line 51
    .line 52
    invoke-direct {p0, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    invoke-static {p0}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    new-instance v2, Landroid/os/Bundle;

    .line 60
    .line 61
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 62
    .line 63
    .line 64
    const-string v3, "is_song_credits"

    .line 65
    .line 66
    invoke-virtual {v2, v3, v0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 67
    .line 68
    .line 69
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 70
    .line 71
    const/4 v3, 0x0

    .line 72
    invoke-virtual {v1, p1, p0, v3, v2}, Lcom/apple/android/music/common/t0;->E0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;ILandroid/os/Bundle;)V

    .line 73
    .line 74
    .line 75
    :cond_0
    return v0

    .line 76
    :cond_1
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 77
    .line 78
    .line 79
    move-result p0

    .line 80
    return p0
.end method

.method public final setHasDarkHeader(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/songcredits2/SongCreditsFragment;->c:Z

    .line 2
    .line 3
    return-void
.end method
