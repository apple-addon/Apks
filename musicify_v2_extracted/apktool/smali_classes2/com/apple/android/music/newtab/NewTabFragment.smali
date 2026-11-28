.class public final Lcom/apple/android/music/newtab/NewTabFragment;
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
        "Lcom/apple/android/music/newtab/NewTabFragment;",
        "LYb/i;",
        "LN8/r;",
        "<init>",
        "()V",
        "Lcom/apple/android/music/newtab/f;",
        "newTabUiState",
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
.field public static final synthetic c:I


# instance fields
.field public final a:Landroidx/lifecycle/d0;

.field public final b:LO9/d;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, LYb/i;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/newtab/NewTabFragment$b;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/newtab/NewTabFragment$b;-><init>(Lcom/apple/android/music/newtab/NewTabFragment;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/newtab/NewTabFragment$c;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/newtab/NewTabFragment$c;-><init>(Lcom/apple/android/music/newtab/NewTabFragment$b;)V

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
    const-class v2, Lcom/apple/android/music/newtab/NewTabViewModel;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lcom/apple/android/music/newtab/NewTabFragment$d;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Lcom/apple/android/music/newtab/NewTabFragment$d;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/newtab/NewTabFragment$e;

    .line 34
    .line 35
    invoke-direct {v3, v0}, Lcom/apple/android/music/newtab/NewTabFragment$e;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/newtab/NewTabFragment$f;

    .line 39
    .line 40
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/newtab/NewTabFragment$f;-><init>(Lcom/apple/android/music/newtab/NewTabFragment;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/newtab/NewTabFragment;->a:Landroidx/lifecycle/d0;

    .line 48
    .line 49
    new-instance v0, LO9/d;

    .line 50
    .line 51
    invoke-direct {v0}, LZb/f;-><init>()V

    .line 52
    .line 53
    .line 54
    iput-object v0, p0, Lcom/apple/android/music/newtab/NewTabFragment;->b:LO9/d;

    .line 55
    .line 56
    return-void
.end method


# virtual methods
.method public final F0()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/newtab/NewTabFragment;->t1()Lcom/apple/android/music/newtab/NewTabViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/newtab/NewTabViewModel;->getPageRecoId()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/newtab/NewTabFragment;->t1()Lcom/apple/android/music/newtab/NewTabViewModel;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    if-eqz p0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/newtab/NewTabViewModel;->getPageRecoId()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_1
    const/4 p0, 0x0

    .line 22
    return-object p0
.end method

.method public final PageContent(Lz0/n;I)V
    .locals 2

    .line 1
    const p2, 0x641c928a

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/newtab/NewTabFragment;->t1()Lcom/apple/android/music/newtab/NewTabViewModel;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-virtual {p2}, Lcom/apple/android/music/newtab/NewTabViewModel;->getNewTabUiStateFlow()LQj/x0;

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
    invoke-interface {p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Lcom/apple/android/music/newtab/f;

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    sget-object v0, LRb/n;->h:Lz0/E1;

    .line 29
    .line 30
    iget-object v1, p0, Lcom/apple/android/music/newtab/NewTabFragment;->b:LO9/d;

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    new-instance v1, Lcom/apple/android/music/newtab/NewTabFragment$a;

    .line 37
    .line 38
    invoke-direct {v1, p0, p2}, Lcom/apple/android/music/newtab/NewTabFragment$a;-><init>(Lcom/apple/android/music/newtab/NewTabFragment;Lz0/t0;)V

    .line 39
    .line 40
    .line 41
    const p0, -0x3b1bda36

    .line 42
    .line 43
    .line 44
    const/4 p2, 0x1

    .line 45
    invoke-static {p0, p2, v1, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    const/16 p2, 0x38

    .line 50
    .line 51
    invoke-static {v0, p0, p1, p2}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 52
    .line 53
    .line 54
    invoke-interface {p1}, Lz0/n;->J()V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public final getLockupFactory()LZb/g;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/newtab/NewTabFragment;->b:LO9/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPage()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/newtab/NewTabFragment;->getMetricPageId()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "New_"

    .line 6
    .line 7
    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final getMetricPageContext()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "New"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageDetails()Ljava/util/HashMap;
    .locals 0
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
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/newtab/NewTabFragment;->t1()Lcom/apple/android/music/newtab/NewTabViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/newtab/NewTabViewModel;->getPageId()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    const-string p0, "MusicBrowseNavigation"

    .line 12
    .line 13
    :cond_0
    return-object p0
.end method

.method public final getMetricPageType()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "New"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageUrl()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/newtab/NewTabFragment;->getPageUrl()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    const-string p0, ""

    .line 8
    .line 9
    :cond_0
    return-object p0
.end method

.method public final getOptionsMenuLayout()I
    .locals 0

    .line 1
    const p0, 0x7f0f000b

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public final getPageUrl()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig;->getMediaApiDefaultDomain()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    :cond_0
    const-string v0, "amp-api.music.apple.com"

    .line 14
    .line 15
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/newtab/NewTabFragment;->t1()Lcom/apple/android/music/newtab/NewTabViewModel;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/newtab/NewTabViewModel;->getRootUrl()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    if-eqz p0, :cond_2

    .line 24
    .line 25
    new-instance v1, Landroid/net/Uri$Builder;

    .line 26
    .line 27
    invoke-direct {v1}, Landroid/net/Uri$Builder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v2, "https"

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Landroid/net/Uri$Builder;->scheme(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v1, v0}, Landroid/net/Uri$Builder;->authority(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0, p0}, Landroid/net/Uri$Builder;->path(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-virtual {p0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-virtual {p0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    return-object p0

    .line 53
    :cond_2
    const/4 p0, 0x0

    .line 54
    return-object p0
.end method

.method public final isMetricImpressionEnabled()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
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
    const-string v0, "new"

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->setPlayActivityFeatureName(Ljava/lang/String;)V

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

.method public final onFragmentChange(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onFragmentChange(Z)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/newtab/NewTabFragment;->t1()Lcom/apple/android/music/newtab/NewTabViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/newtab/NewTabViewModel;->reload()V

    .line 11
    .line 12
    .line 13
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
    invoke-virtual {p0}, Lcom/apple/android/music/newtab/NewTabFragment;->t1()Lcom/apple/android/music/newtab/NewTabViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/newtab/NewTabViewModel;->reload()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onSubscriptionStatusUpdateEvent(LI7/b;)V
    .locals 1

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onSubscriptionStatusUpdateEvent(LI7/b;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/newtab/NewTabFragment;->t1()Lcom/apple/android/music/newtab/NewTabViewModel;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/newtab/NewTabViewModel;->reload()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final refreshViews()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/newtab/NewTabFragment;->t1()Lcom/apple/android/music/newtab/NewTabViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/newtab/NewTabViewModel;->reload()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final reload()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/newtab/NewTabFragment;->t1()Lcom/apple/android/music/newtab/NewTabViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/newtab/NewTabViewModel;->reload()V

    .line 6
    .line 7
    .line 8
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
    invoke-virtual {p0}, Lcom/apple/android/music/newtab/NewTabFragment;->t1()Lcom/apple/android/music/newtab/NewTabViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/newtab/NewTabViewModel;->reload()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final reloadViews()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/newtab/NewTabFragment;->t1()Lcom/apple/android/music/newtab/NewTabViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/newtab/NewTabViewModel;->reload()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final t1()Lcom/apple/android/music/newtab/NewTabViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/newtab/NewTabFragment;->a:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/newtab/NewTabViewModel;

    .line 8
    .line 9
    return-object p0
.end method
