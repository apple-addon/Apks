.class public final Lcom/apple/android/music/concerts/ArtistConcertRoomFragment;
.super LYb/i;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0006\u00b2\u0006\u000c\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/concerts/ArtistConcertRoomFragment;",
        "LYb/i;",
        "<init>",
        "()V",
        "Lcom/apple/android/music/concerts/c;",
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
.field public final a:Landroidx/lifecycle/d0;

.field public final b:LZb/f;

.field public c:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, LYb/i;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LO4/u;

    .line 5
    .line 6
    const/4 v1, 0x7

    .line 7
    invoke-direct {v0, p0, v1}, LO4/u;-><init>(Ljava/lang/Object;I)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lcom/apple/android/music/concerts/ArtistConcertRoomFragment$b;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/apple/android/music/concerts/ArtistConcertRoomFragment$b;-><init>(Lcom/apple/android/music/concerts/ArtistConcertRoomFragment;)V

    .line 13
    .line 14
    .line 15
    sget-object v2, Lai/m;->NONE:Lai/m;

    .line 16
    .line 17
    new-instance v3, Lcom/apple/android/music/concerts/ArtistConcertRoomFragment$c;

    .line 18
    .line 19
    invoke-direct {v3, v1}, Lcom/apple/android/music/concerts/ArtistConcertRoomFragment$c;-><init>(Lcom/apple/android/music/concerts/ArtistConcertRoomFragment$b;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v2, v3}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 27
    .line 28
    const-class v3, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel;

    .line 29
    .line 30
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    new-instance v3, Lcom/apple/android/music/concerts/ArtistConcertRoomFragment$d;

    .line 35
    .line 36
    invoke-direct {v3, v1}, Lcom/apple/android/music/concerts/ArtistConcertRoomFragment$d;-><init>(Lai/k;)V

    .line 37
    .line 38
    .line 39
    new-instance v4, Lcom/apple/android/music/concerts/ArtistConcertRoomFragment$e;

    .line 40
    .line 41
    invoke-direct {v4, v1}, Lcom/apple/android/music/concerts/ArtistConcertRoomFragment$e;-><init>(Lai/k;)V

    .line 42
    .line 43
    .line 44
    invoke-static {p0, v2, v3, v4, v0}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iput-object v0, p0, Lcom/apple/android/music/concerts/ArtistConcertRoomFragment;->a:Landroidx/lifecycle/d0;

    .line 49
    .line 50
    new-instance v0, LZb/f;

    .line 51
    .line 52
    invoke-direct {v0}, LZb/f;-><init>()V

    .line 53
    .line 54
    .line 55
    iput-object v0, p0, Lcom/apple/android/music/concerts/ArtistConcertRoomFragment;->b:LZb/f;

    .line 56
    .line 57
    return-void
.end method


# virtual methods
.method public final PageContent(Lz0/n;I)V
    .locals 2

    .line 1
    const p2, -0x3bcd9572

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    iget-object p2, p0, Lcom/apple/android/music/concerts/ArtistConcertRoomFragment;->a:Landroidx/lifecycle/d0;

    .line 8
    .line 9
    invoke-virtual {p2}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    check-cast p2, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel;

    .line 14
    .line 15
    invoke-virtual {p2}, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel;->getUiState()LQj/x0;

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
    sget-object v0, LRb/n;->h:Lz0/E1;

    .line 24
    .line 25
    iget-object v1, p0, Lcom/apple/android/music/concerts/ArtistConcertRoomFragment;->b:LZb/f;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    new-instance v1, Lcom/apple/android/music/concerts/ArtistConcertRoomFragment$a;

    .line 32
    .line 33
    invoke-direct {v1, p0, p2}, Lcom/apple/android/music/concerts/ArtistConcertRoomFragment$a;-><init>(Lcom/apple/android/music/concerts/ArtistConcertRoomFragment;Lz0/t0;)V

    .line 34
    .line 35
    .line 36
    const p0, -0x37bbc232

    .line 37
    .line 38
    .line 39
    const/4 p2, 0x1

    .line 40
    invoke-static {p0, p2, v1, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    const/16 p2, 0x38

    .line 45
    .line 46
    invoke-static {v0, p0, p1, p2}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 47
    .line 48
    .line 49
    invoke-interface {p1}, Lz0/n;->J()V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method public final getLockupFactory()LZb/g;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ArtistConcertRoomFragment;->b:LZb/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ArtistConcertRoomFragment;->a:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel;->getUiState()LQj/x0;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-interface {p0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Lcom/apple/android/music/concerts/c;

    .line 18
    .line 19
    instance-of v0, p0, Lcom/apple/android/music/concerts/c$c;

    .line 20
    .line 21
    const-string v1, "UpcomingShows_"

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    check-cast p0, Lcom/apple/android/music/concerts/c$c;

    .line 27
    .line 28
    iget-object p0, p0, Lcom/apple/android/music/concerts/c$c;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    if-eqz p0, :cond_0

    .line 35
    .line 36
    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0

    .line 41
    :cond_0
    return-object v2

    .line 42
    :cond_1
    instance-of v0, p0, Lcom/apple/android/music/concerts/c$b;

    .line 43
    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    check-cast p0, Lcom/apple/android/music/concerts/c$b;

    .line 47
    .line 48
    iget-object p0, p0, Lcom/apple/android/music/concerts/c$b;->a:Ljava/lang/String;

    .line 49
    .line 50
    if-eqz p0, :cond_2

    .line 51
    .line 52
    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    return-object p0

    .line 57
    :cond_2
    return-object v2
.end method

.method public final getMetricPageType()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "SeeAll"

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
    const-string v0, "adamId"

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
    iput-object p1, p0, Lcom/apple/android/music/concerts/ArtistConcertRoomFragment;->c:Ljava/lang/String;

    .line 19
    .line 20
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
    iget-object p1, p0, Lcom/apple/android/music/concerts/ArtistConcertRoomFragment;->a:Landroidx/lifecycle/d0;

    .line 16
    .line 17
    invoke-virtual {p1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel;

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel;->getShareUrl()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    if-eqz p1, :cond_0

    .line 28
    .line 29
    sget-object v0, Lcom/apple/android/music/common/E0;->a:Lcom/apple/android/music/common/E0;

    .line 30
    .line 31
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    const-string v1, "requireContext(...)"

    .line 36
    .line 37
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    const/4 v0, 0x0

    .line 44
    invoke-static {p0, p1, v0}, Lcom/apple/android/music/common/E0;->b(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    :cond_0
    const/4 p0, 0x1

    .line 48
    return p0

    .line 49
    :cond_1
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    return p0
.end method

.method public final onPrepareOptionsMenu(Landroid/view/Menu;)V
    .locals 1

    .line 1
    const-string v0, "menu"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, 0x7f0a09c7

    .line 7
    .line 8
    .line 9
    invoke-interface {p1, v0}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/concerts/ArtistConcertRoomFragment;->a:Landroidx/lifecycle/d0;

    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel;->getShareUrl()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    if-eqz p0, :cond_0

    .line 28
    .line 29
    const/4 p0, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 p0, 0x0

    .line 32
    :goto_0
    invoke-interface {p1, p0}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void
.end method
