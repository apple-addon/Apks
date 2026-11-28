.class public final Lcom/apple/android/music/listennow/ListenNowRoomFragment;
.super Lcom/apple/android/music/room/BaseMediaApiRoomFragment;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/room/BaseMediaApiRoomFragment<",
        "Lcom/apple/android/music/mediaapi/models/Recommendation;",
        "Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController<",
        "Lcom/apple/android/music/mediaapi/models/Recommendation;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "Lcom/apple/android/music/listennow/ListenNowRoomFragment;",
        "Lcom/apple/android/music/room/BaseMediaApiRoomFragment;",
        "Lcom/apple/android/music/mediaapi/models/Recommendation;",
        "Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;",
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
.field public static final synthetic j:I


# instance fields
.field public final g:Landroidx/lifecycle/d0;

.field public h:Z


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowRoomFragment$a;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/listennow/ListenNowRoomFragment$a;-><init>(Lcom/apple/android/music/listennow/ListenNowRoomFragment;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/listennow/ListenNowRoomFragment$b;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/listennow/ListenNowRoomFragment$b;-><init>(Lcom/apple/android/music/listennow/ListenNowRoomFragment$a;)V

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
    const-class v2, Lcom/apple/android/music/listennow/ListenNowRoomViewModel;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lcom/apple/android/music/listennow/ListenNowRoomFragment$c;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Lcom/apple/android/music/listennow/ListenNowRoomFragment$c;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/listennow/ListenNowRoomFragment$d;

    .line 34
    .line 35
    invoke-direct {v3, v0}, Lcom/apple/android/music/listennow/ListenNowRoomFragment$d;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/listennow/ListenNowRoomFragment$e;

    .line 39
    .line 40
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/listennow/ListenNowRoomFragment$e;-><init>(Lcom/apple/android/music/listennow/ListenNowRoomFragment;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/listennow/ListenNowRoomFragment;->g:Landroidx/lifecycle/d0;

    .line 48
    .line 49
    return-void
.end method


# virtual methods
.method public final getMetricPageContext()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Home"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowRoomFragment;->g:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/listennow/ListenNowRoomViewModel;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;->getRecommendationId()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 5

    .line 1
    const-string v0, "inflater"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowRoomFragment;->g:Landroidx/lifecycle/d0;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Lcom/apple/android/music/listennow/ListenNowRoomViewModel;

    .line 13
    .line 14
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    const/4 v3, 0x0

    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    const-string v4, "adamId"

    .line 22
    .line 23
    invoke-virtual {v2, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move-object v2, v3

    .line 29
    :goto_0
    invoke-virtual {v1, v2}, Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;->setRecommendationId(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Lcom/apple/android/music/listennow/ListenNowRoomViewModel;

    .line 37
    .line 38
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    if-eqz v1, :cond_1

    .line 43
    .line 44
    const-string v2, "intent_key_media_api_force_refresh"

    .line 45
    .line 46
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    :cond_1
    invoke-virtual {v0, v3}, Lcom/apple/android/music/listennow/ListenNowRoomViewModel;->setRequestForceRefresh(Ljava/lang/Boolean;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    const/4 v1, 0x0

    .line 62
    if-eqz v0, :cond_2

    .line 63
    .line 64
    const-string v2, "intent_key_enable_animation"

    .line 65
    .line 66
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    const/4 v2, 0x1

    .line 71
    if-ne v0, v2, :cond_2

    .line 72
    .line 73
    move v1, v2

    .line 74
    :cond_2
    iput-boolean v1, p0, Lcom/apple/android/music/listennow/ListenNowRoomFragment;->h:Z

    .line 75
    .line 76
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    return-object p0
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    iget-boolean p1, p0, Lcom/apple/android/music/listennow/ListenNowRoomFragment;->h:Z

    .line 10
    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    const/4 p1, 0x0

    .line 18
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView;->setItemAnimator(Landroidx/recyclerview/widget/RecyclerView$k;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final r1(Ljava/lang/String;)Lcom/airbnb/epoxy/r;
    .locals 8

    .line 1
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowRoomEpoxyController;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-string v2, "requireContext(...)"

    .line 8
    .line 9
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object v2, p0, Lcom/apple/android/music/listennow/ListenNowRoomFragment;->g:Landroidx/lifecycle/d0;

    .line 13
    .line 14
    invoke-virtual {v2}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    check-cast v2, Lcom/apple/android/music/listennow/ListenNowRoomViewModel;

    .line 19
    .line 20
    new-instance v3, Lya/k;

    .line 21
    .line 22
    new-instance v4, LXa/b;

    .line 23
    .line 24
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 25
    .line 26
    .line 27
    move-result-object v5

    .line 28
    const-string v6, "getViewLifecycleOwner(...)"

    .line 29
    .line 30
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->t1()Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;

    .line 34
    .line 35
    .line 36
    move-result-object v7

    .line 37
    invoke-direct {v4, v5, v7}, LXa/b;-><init>(Landroidx/lifecycle/C;Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-static {p0, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-direct {v3, v4, p0}, Lya/k;-><init>(LXa/b;Landroidx/lifecycle/C;)V

    .line 48
    .line 49
    .line 50
    invoke-direct {v0, v1, v2, v3, p1}, Lcom/apple/android/music/listennow/ListenNowRoomEpoxyController;-><init>(Landroid/content/Context;Lcom/apple/android/music/listennow/ListenNowRoomViewModel;Lya/k;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    return-object v0
.end method

.method public final u1()Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowRoomFragment;->g:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/listennow/ListenNowRoomViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final z1(Ljava/lang/Object;Ljava/util/Map;)V
    .locals 2

    .line 1
    check-cast p1, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 2
    .line 3
    iget-boolean v0, p0, Lcom/apple/android/music/listennow/ListenNowRoomFragment;->h:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->c:Lcom/airbnb/epoxy/r;

    .line 8
    .line 9
    check-cast v0, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    new-instance v1, Lcom/apple/android/music/listennow/P;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lcom/apple/android/music/listennow/P;-><init>(Lcom/apple/android/music/listennow/ListenNowRoomFragment;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/airbnb/epoxy/r;->addModelBuildListener(Lcom/airbnb/epoxy/c0;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->z1(Ljava/lang/Object;Ljava/util/Map;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method
