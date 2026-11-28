.class public final Lcom/apple/android/music/listennow/ListenNowFragment;
.super Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;
.source "MusicApp"

# interfaces
.implements LN8/r;
.implements Lcom/apple/android/music/common/J0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/listennow/ListenNowFragment$a;,
        Lcom/apple/android/music/listennow/ListenNowFragment$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0006B\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u00a8\u0006\u0007"
    }
    d2 = {
        "Lcom/apple/android/music/listennow/ListenNowFragment;",
        "Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;",
        "LN8/r;",
        "Lcom/apple/android/music/common/J0;",
        "<init>",
        "()V",
        "a",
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
.field public static final d0:Lcom/apple/android/music/model/notifications/BannerTargetLocation;


# instance fields
.field public H:Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;

.field public L:LX8/v;

.field public M:Lcom/apple/android/music/library/fragments/s;

.field public Q:Lcom/apple/android/music/collection/mediaapi/fragment/E1;

.field public T:Lcom/apple/android/music/collection/mediaapi/viewmodel/n;

.field public U:Lcom/apple/android/music/library3/h;

.field public V:Lcom/apple/android/music/listennow/J;

.field public W:Lcom/apple/android/music/listennow/H;

.field public X:Ljava/lang/String;

.field public Y:Lcom/airbnb/epoxy/r;

.field public final Z:Lai/t;

.field public a0:LNj/J0;

.field public final b0:Lai/t;

.field public c0:LNj/J0;

.field public final f:Lai/t;

.field public g:Lcom/apple/android/music/listennow/ListenNowFragment$a;

.field public final h:Landroidx/lifecycle/d0;

.field public final j:Landroidx/lifecycle/d0;

.field public final k:Landroidx/lifecycle/d0;

.field public final l:Lai/t;

.field public x:Lq8/L4;

.field public y:Lcom/apple/android/music/listennow/ListenNowEpoxyController;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/model/notifications/BannerTargetLocation;->ForYou:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 2
    .line 3
    sput-object v0, Lcom/apple/android/music/listennow/ListenNowFragment;->d0:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 4
    .line 5
    return-void
.end method

.method public constructor <init>()V
    .locals 7

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LRb/e;

    .line 5
    .line 6
    const/4 v1, 0x3

    .line 7
    invoke-direct {v0, v1}, LRb/e;-><init>(I)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->f:Lai/t;

    .line 15
    .line 16
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowFragment$l;

    .line 17
    .line 18
    invoke-direct {v0, p0}, Lcom/apple/android/music/listennow/ListenNowFragment$l;-><init>(Lcom/apple/android/music/listennow/ListenNowFragment;)V

    .line 19
    .line 20
    .line 21
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 22
    .line 23
    new-instance v2, Lcom/apple/android/music/listennow/ListenNowFragment$m;

    .line 24
    .line 25
    invoke-direct {v2, v0}, Lcom/apple/android/music/listennow/ListenNowFragment$m;-><init>(Lcom/apple/android/music/listennow/ListenNowFragment$l;)V

    .line 26
    .line 27
    .line 28
    invoke-static {v1, v2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 33
    .line 34
    const-class v3, Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 35
    .line 36
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    new-instance v4, Lcom/apple/android/music/listennow/ListenNowFragment$n;

    .line 41
    .line 42
    invoke-direct {v4, v0}, Lcom/apple/android/music/listennow/ListenNowFragment$n;-><init>(Lai/k;)V

    .line 43
    .line 44
    .line 45
    new-instance v5, Lcom/apple/android/music/listennow/ListenNowFragment$o;

    .line 46
    .line 47
    invoke-direct {v5, v0}, Lcom/apple/android/music/listennow/ListenNowFragment$o;-><init>(Lai/k;)V

    .line 48
    .line 49
    .line 50
    new-instance v6, Lcom/apple/android/music/listennow/ListenNowFragment$p;

    .line 51
    .line 52
    invoke-direct {v6, p0, v0}, Lcom/apple/android/music/listennow/ListenNowFragment$p;-><init>(Lcom/apple/android/music/listennow/ListenNowFragment;Lai/k;)V

    .line 53
    .line 54
    .line 55
    invoke-static {p0, v3, v4, v5, v6}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iput-object v0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->h:Landroidx/lifecycle/d0;

    .line 60
    .line 61
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowFragment$q;

    .line 62
    .line 63
    invoke-direct {v0, p0}, Lcom/apple/android/music/listennow/ListenNowFragment$q;-><init>(Lcom/apple/android/music/listennow/ListenNowFragment;)V

    .line 64
    .line 65
    .line 66
    new-instance v3, Lcom/apple/android/music/listennow/ListenNowFragment$r;

    .line 67
    .line 68
    invoke-direct {v3, v0}, Lcom/apple/android/music/listennow/ListenNowFragment$r;-><init>(Lcom/apple/android/music/listennow/ListenNowFragment$q;)V

    .line 69
    .line 70
    .line 71
    invoke-static {v1, v3}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    const-class v1, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;

    .line 76
    .line 77
    invoke-virtual {v2, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    new-instance v3, Lcom/apple/android/music/listennow/ListenNowFragment$s;

    .line 82
    .line 83
    invoke-direct {v3, v0}, Lcom/apple/android/music/listennow/ListenNowFragment$s;-><init>(Lai/k;)V

    .line 84
    .line 85
    .line 86
    new-instance v4, Lcom/apple/android/music/listennow/ListenNowFragment$t;

    .line 87
    .line 88
    invoke-direct {v4, v0}, Lcom/apple/android/music/listennow/ListenNowFragment$t;-><init>(Lai/k;)V

    .line 89
    .line 90
    .line 91
    new-instance v5, Lcom/apple/android/music/listennow/ListenNowFragment$k;

    .line 92
    .line 93
    invoke-direct {v5, p0, v0}, Lcom/apple/android/music/listennow/ListenNowFragment$k;-><init>(Lcom/apple/android/music/listennow/ListenNowFragment;Lai/k;)V

    .line 94
    .line 95
    .line 96
    invoke-static {p0, v1, v3, v4, v5}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    iput-object v0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->j:Landroidx/lifecycle/d0;

    .line 101
    .line 102
    const-class v0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;

    .line 103
    .line 104
    invoke-virtual {v2, v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    new-instance v1, Lcom/apple/android/music/listennow/ListenNowFragment$h;

    .line 109
    .line 110
    invoke-direct {v1, p0}, Lcom/apple/android/music/listennow/ListenNowFragment$h;-><init>(Lcom/apple/android/music/listennow/ListenNowFragment;)V

    .line 111
    .line 112
    .line 113
    new-instance v2, Lcom/apple/android/music/listennow/ListenNowFragment$i;

    .line 114
    .line 115
    invoke-direct {v2, p0}, Lcom/apple/android/music/listennow/ListenNowFragment$i;-><init>(Lcom/apple/android/music/listennow/ListenNowFragment;)V

    .line 116
    .line 117
    .line 118
    new-instance v3, Lcom/apple/android/music/listennow/ListenNowFragment$j;

    .line 119
    .line 120
    invoke-direct {v3, p0}, Lcom/apple/android/music/listennow/ListenNowFragment$j;-><init>(Lcom/apple/android/music/listennow/ListenNowFragment;)V

    .line 121
    .line 122
    .line 123
    invoke-static {p0, v0, v1, v2, v3}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    iput-object v0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->k:Landroidx/lifecycle/d0;

    .line 128
    .line 129
    new-instance v0, LRb/j;

    .line 130
    .line 131
    const/4 v1, 0x7

    .line 132
    invoke-direct {v0, v1}, LRb/j;-><init>(I)V

    .line 133
    .line 134
    .line 135
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    iput-object v0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->l:Lai/t;

    .line 140
    .line 141
    new-instance v0, LN5/P;

    .line 142
    .line 143
    const/4 v1, 0x6

    .line 144
    invoke-direct {v0, p0, v1}, LN5/P;-><init>(Ljava/lang/Object;I)V

    .line 145
    .line 146
    .line 147
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    iput-object v0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->Z:Lai/t;

    .line 152
    .line 153
    new-instance v0, LN5/Q;

    .line 154
    .line 155
    const/4 v1, 0x4

    .line 156
    invoke-direct {v0, p0, v1}, LN5/Q;-><init>(Ljava/lang/Object;I)V

    .line 157
    .line 158
    .line 159
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    iput-object v0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->b0:Lai/t;

    .line 164
    .line 165
    return-void
.end method

.method public static v1(Lcom/apple/android/music/listennow/ListenNowFragment;)Lkotlin/Unit;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->M:Lcom/apple/android/music/library/fragments/s;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->C1()Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->isCarrier()Z

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->C1()Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->loadUnsubscribedMarketingItems()Landroidx/lifecycle/H;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-virtual {v1, p0, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v0, 0x0

    .line 29
    invoke-super {p0, v0}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->showLoader(Z)V

    .line 30
    .line 31
    .line 32
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    .line 34
    return-object p0
.end method

.method public static w1(Lcom/apple/android/music/listennow/ListenNowFragment;)Lkotlin/Unit;
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->L:LX8/v;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->D1()Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    invoke-virtual {v2, v1}, Lcom/apple/android/music/listennow/ListenNowViewModel;->loadRecommendations(Z)Landroidx/lifecycle/H;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v1, v2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-super {p0, v1}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->showLoader(Z)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->Q:Lcom/apple/android/music/collection/mediaapi/fragment/E1;

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    sget-object v1, Lcom/apple/android/music/listennow/RecommendationHelper;->c:Lai/t;

    .line 30
    .line 31
    invoke-static {}, Lcom/apple/android/music/listennow/RecommendationHelper$b;->a()Lcom/apple/android/music/listennow/RecommendationHelper;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, Lcom/apple/android/music/listennow/RecommendationHelper;->a()Landroidx/lifecycle/MediatorLiveData;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v1, v2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 44
    .line 45
    .line 46
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->T:Lcom/apple/android/music/collection/mediaapi/viewmodel/n;

    .line 47
    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->D1()Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {v1}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getUserSocialProfileLiveResult()Landroidx/lifecycle/H;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v1, v2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 63
    .line 64
    .line 65
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->U:Lcom/apple/android/music/library3/h;

    .line 66
    .line 67
    if-eqz v0, :cond_3

    .line 68
    .line 69
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->B1()Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-virtual {v1}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->getSocialBadgingLiveResult()Landroidx/lifecycle/H;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    invoke-virtual {v1, v2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 82
    .line 83
    .line 84
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->V:Lcom/apple/android/music/listennow/J;

    .line 85
    .line 86
    if-eqz v0, :cond_4

    .line 87
    .line 88
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->D1()Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    invoke-virtual {v1}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getLiveEventInflectionPointsLiveResult()Landroidx/lifecycle/H;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    invoke-virtual {v1, v2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 101
    .line 102
    .line 103
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->W:Lcom/apple/android/music/listennow/H;

    .line 104
    .line 105
    if-eqz v0, :cond_5

    .line 106
    .line 107
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->D1()Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    invoke-virtual {v1}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getUpsellBannerLiveResult()Landroidx/lifecycle/H;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    invoke-virtual {v1, v2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 120
    .line 121
    .line 122
    :cond_5
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->a0:LNj/J0;

    .line 123
    .line 124
    const/4 v1, 0x3

    .line 125
    const/4 v2, 0x0

    .line 126
    const-string v3, "getViewLifecycleOwner(...)"

    .line 127
    .line 128
    const/4 v4, 0x1

    .line 129
    if-eqz v0, :cond_6

    .line 130
    .line 131
    invoke-virtual {v0}, LNj/x0;->isActive()Z

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    if-ne v0, v4, :cond_6

    .line 136
    .line 137
    goto :goto_1

    .line 138
    :cond_6
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    new-instance v5, Lcom/apple/android/music/listennow/K;

    .line 150
    .line 151
    invoke-direct {v5, p0, v2}, Lcom/apple/android/music/listennow/K;-><init>(Lcom/apple/android/music/listennow/ListenNowFragment;Lkotlin/coroutines/Continuation;)V

    .line 152
    .line 153
    .line 154
    invoke-static {v0, v2, v2, v5, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    iput-object v0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->a0:LNj/J0;

    .line 159
    .line 160
    :goto_1
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->c0:LNj/J0;

    .line 161
    .line 162
    if-eqz v0, :cond_7

    .line 163
    .line 164
    invoke-virtual {v0}, LNj/x0;->isActive()Z

    .line 165
    .line 166
    .line 167
    move-result v0

    .line 168
    if-ne v0, v4, :cond_7

    .line 169
    .line 170
    goto :goto_2

    .line 171
    :cond_7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    new-instance v3, Lcom/apple/android/music/listennow/L;

    .line 183
    .line 184
    invoke-direct {v3, p0, v2}, Lcom/apple/android/music/listennow/L;-><init>(Lcom/apple/android/music/listennow/ListenNowFragment;Lkotlin/coroutines/Continuation;)V

    .line 185
    .line 186
    .line 187
    invoke-static {v0, v2, v2, v3, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    iput-object v0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->c0:LNj/J0;

    .line 192
    .line 193
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 194
    .line 195
    return-object p0
.end method

.method public static x1(Lcom/apple/android/music/listennow/ListenNowFragment;Lcom/apple/android/music/common/T0;)V
    .locals 4

    .line 1
    const-string v0, "itemsResult"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-super {p0, v0}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->showLoader(Z)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->x:Lq8/L4;

    .line 11
    .line 12
    if-eqz v1, :cond_b

    .line 13
    .line 14
    iget-object v1, v1, Lq8/L4;->b0:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 15
    .line 16
    invoke-virtual {v1, v0}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p1, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    .line 20
    .line 21
    if-nez p1, :cond_0

    .line 22
    .line 23
    const/4 v1, -0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    sget-object v1, Lcom/apple/android/music/listennow/ListenNowFragment$b;->a:[I

    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    aget v1, v1, v2

    .line 32
    .line 33
    :goto_0
    const/4 v2, 0x1

    .line 34
    if-eq v1, v2, :cond_8

    .line 35
    .line 36
    const/4 v3, 0x2

    .line 37
    if-eq v1, v3, :cond_6

    .line 38
    .line 39
    const/4 v3, 0x3

    .line 40
    if-eq v1, v3, :cond_4

    .line 41
    .line 42
    const/4 v0, 0x4

    .line 43
    if-eq v1, v0, :cond_2

    .line 44
    .line 45
    const/4 v0, 0x5

    .line 46
    if-eq v1, v0, :cond_1

    .line 47
    .line 48
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_1
    invoke-virtual {p0, v2}, Lcom/apple/android/music/common/fragment/a;->showResponseErrorPage(Z)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->r1()Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-nez p1, :cond_3

    .line 61
    .line 62
    invoke-virtual {p0, v2}, Lcom/apple/android/music/common/fragment/a;->showResponseErrorPage(Z)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :cond_3
    invoke-static {}, LC3/k;->e()V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->r1()Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    if-nez p1, :cond_5

    .line 75
    .line 76
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/fragment/a;->showResponseErrorPage(Z)V

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :cond_5
    invoke-static {}, LC3/k;->e()V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->r1()Z

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    if-nez p1, :cond_7

    .line 89
    .line 90
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->showNetworkErrorPage()V

    .line 91
    .line 92
    .line 93
    return-void

    .line 94
    :cond_7
    invoke-static {}, LC3/k;->e()V

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->C1()Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    invoke-virtual {p1}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->getMarketingItemsLiveResult()Landroidx/lifecycle/H;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    check-cast p1, Lcom/apple/android/music/common/T0;

    .line 111
    .line 112
    if-eqz p1, :cond_a

    .line 113
    .line 114
    iget-object p1, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 115
    .line 116
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    check-cast p1, Ljava/util/List;

    .line 120
    .line 121
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->H:Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;

    .line 122
    .line 123
    if-eqz v0, :cond_9

    .line 124
    .line 125
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->C1()Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    invoke-virtual {v1}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->isCarrier()Z

    .line 130
    .line 131
    .line 132
    move-result v1

    .line 133
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    invoke-virtual {v0, p1, v1}, Lcom/airbnb/epoxy/Typed2EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    :cond_9
    iget-object p1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->pageUrl:Ljava/lang/String;

    .line 141
    .line 142
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onPageContentReady(Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    :cond_a
    return-void

    .line 146
    :cond_b
    const-string p0, "mBinding"

    .line 147
    .line 148
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    const/4 p0, 0x0

    .line 152
    throw p0
.end method

.method public static y1(Lcom/apple/android/music/listennow/ListenNowFragment;Lcom/apple/android/music/common/T0;)V
    .locals 10

    .line 1
    const-string v0, "recommendationsResult"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-super {p0, v0}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->showLoader(Z)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->x:Lq8/L4;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    if-eqz v1, :cond_d

    .line 14
    .line 15
    iget-object v1, v1, Lq8/L4;->b0:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    .line 18
    .line 19
    .line 20
    iget-object v1, p1, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    .line 21
    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    const/4 v3, -0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    sget-object v3, Lcom/apple/android/music/listennow/ListenNowFragment$b;->a:[I

    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    aget v3, v3, v4

    .line 33
    .line 34
    :goto_0
    const/4 v4, 0x1

    .line 35
    if-eq v3, v4, :cond_8

    .line 36
    .line 37
    const/4 p1, 0x2

    .line 38
    if-eq v3, p1, :cond_6

    .line 39
    .line 40
    const/4 p1, 0x3

    .line 41
    if-eq v3, p1, :cond_4

    .line 42
    .line 43
    const/4 p1, 0x4

    .line 44
    if-eq v3, p1, :cond_2

    .line 45
    .line 46
    const/4 p1, 0x5

    .line 47
    if-eq v3, p1, :cond_1

    .line 48
    .line 49
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_1
    new-instance p1, Ljava/lang/Throwable;

    .line 54
    .line 55
    invoke-direct {p1}, Ljava/lang/Throwable;-><init>()V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1}, Ljava/lang/Throwable;->fillInStackTrace()Ljava/lang/Throwable;

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0, v4}, Lcom/apple/android/music/common/fragment/a;->showResponseErrorPage(Z)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->r1()Z

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    if-nez p1, :cond_3

    .line 70
    .line 71
    invoke-virtual {p0, v4}, Lcom/apple/android/music/common/fragment/a;->showResponseErrorPage(Z)V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :cond_3
    invoke-static {}, LC3/k;->e()V

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->r1()Z

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    if-nez p1, :cond_5

    .line 84
    .line 85
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/fragment/a;->showResponseErrorPage(Z)V

    .line 86
    .line 87
    .line 88
    return-void

    .line 89
    :cond_5
    invoke-static {}, LC3/k;->e()V

    .line 90
    .line 91
    .line 92
    return-void

    .line 93
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->r1()Z

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    if-nez p1, :cond_7

    .line 98
    .line 99
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->showNetworkErrorPage()V

    .line 100
    .line 101
    .line 102
    return-void

    .line 103
    :cond_7
    invoke-static {}, LC3/k;->e()V

    .line 104
    .line 105
    .line 106
    return-void

    .line 107
    :cond_8
    iget-object p1, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 108
    .line 109
    move-object v4, p1

    .line 110
    check-cast v4, Ljava/util/List;

    .line 111
    .line 112
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->D1()Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    invoke-virtual {p1}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getUserSocialProfileLiveResult()Landroidx/lifecycle/H;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    check-cast p1, Lcom/apple/android/music/common/T0;

    .line 125
    .line 126
    if-eqz p1, :cond_9

    .line 127
    .line 128
    iget-object p1, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 129
    .line 130
    check-cast p1, Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 131
    .line 132
    move-object v5, p1

    .line 133
    goto :goto_1

    .line 134
    :cond_9
    move-object v5, v2

    .line 135
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->B1()Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    invoke-virtual {p1}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->getSocialBadgingLiveResult()Landroidx/lifecycle/H;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    check-cast p1, Lcom/apple/android/music/common/T0;

    .line 148
    .line 149
    if-eqz p1, :cond_a

    .line 150
    .line 151
    iget-object p1, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 152
    .line 153
    check-cast p1, Ljava/util/Map;

    .line 154
    .line 155
    move-object v6, p1

    .line 156
    goto :goto_2

    .line 157
    :cond_a
    move-object v6, v2

    .line 158
    :goto_2
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->D1()Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    invoke-virtual {p1}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getLiveEventInflectionPointsLiveResult()Landroidx/lifecycle/H;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    check-cast p1, Lcom/apple/android/music/common/T0;

    .line 171
    .line 172
    if-eqz p1, :cond_b

    .line 173
    .line 174
    iget-object p1, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 175
    .line 176
    check-cast p1, Ljava/util/Map;

    .line 177
    .line 178
    move-object v7, p1

    .line 179
    goto :goto_3

    .line 180
    :cond_b
    move-object v7, v2

    .line 181
    :goto_3
    sget-object p1, LQ7/n;->a:LQ7/n$a;

    .line 182
    .line 183
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->D1()Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    invoke-virtual {v0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getUpsellBannerLiveResult()Landroidx/lifecycle/H;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    check-cast v0, Lcom/apple/android/music/common/T0;

    .line 196
    .line 197
    if-eqz v0, :cond_c

    .line 198
    .line 199
    iget-object v0, v0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 200
    .line 201
    move-object v2, v0

    .line 202
    check-cast v2, LR7/a;

    .line 203
    .line 204
    :cond_c
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 205
    .line 206
    .line 207
    invoke-static {v2}, LQ7/n$a;->e(Lcom/apple/android/music/common/w0;)Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 208
    .line 209
    .line 210
    move-result-object v8

    .line 211
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->A1()Lcom/apple/android/music/listennow/b;

    .line 212
    .line 213
    .line 214
    move-result-object v9

    .line 215
    move-object v3, p0

    .line 216
    invoke-virtual/range {v3 .. v9}, Lcom/apple/android/music/listennow/ListenNowFragment;->F1(Ljava/util/List;Lcom/apple/android/music/mediaapi/models/SocialProfile;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/model/BaseCollectionItemView;Lcom/apple/android/music/listennow/b;)V

    .line 217
    .line 218
    .line 219
    return-void

    .line 220
    :cond_d
    const-string p0, "mBinding"

    .line 221
    .line 222
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    throw v2
.end method


# virtual methods
.method public final A1()Lcom/apple/android/music/listennow/b;
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/listennow/b;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->Z:Lai/t;

    .line 4
    .line 5
    invoke-virtual {v1}, Lai/t;->isInitialized()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    const/4 v3, 0x1

    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    invoke-virtual {v1}, Lai/t;->getValue()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lcom/apple/android/music/listennow/ListenNowFragment$d;

    .line 17
    .line 18
    iget-object v1, v1, Ln8/a;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Ljava/lang/Boolean;

    .line 25
    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->b0:Lai/t;

    .line 33
    .line 34
    invoke-virtual {p0}, Lai/t;->isInitialized()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_1

    .line 39
    .line 40
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    check-cast p0, Lcom/apple/android/music/listennow/ListenNowFragment$c;

    .line 45
    .line 46
    iget-object p0, p0, Ln8/a;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 47
    .line 48
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    check-cast p0, Lj8/B;

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    const/4 p0, 0x0

    .line 56
    :goto_0
    invoke-direct {v0, v3, p0}, Lcom/apple/android/music/listennow/b;-><init>(ZLj8/B;)V

    .line 57
    .line 58
    .line 59
    return-object v0
.end method

.method public final B1()Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->k:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final C1()Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->j:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final D1()Lcom/apple/android/music/listennow/ListenNowViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->h:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final E1()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->Y:Lcom/airbnb/epoxy/r;

    .line 2
    .line 3
    const-string v1, "mBinding"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v3, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->y:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 9
    .line 10
    if-eq v0, v3, :cond_3

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->y:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 13
    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    iget-object v3, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->x:Lq8/L4;

    .line 17
    .line 18
    if-eqz v3, :cond_1

    .line 19
    .line 20
    iget-object v3, v3, Lq8/L4;->a0:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 21
    .line 22
    invoke-virtual {v3, v0}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setController(Lcom/airbnb/epoxy/r;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw v2

    .line 30
    :cond_2
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->y:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 31
    .line 32
    iput-object v0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->Y:Lcom/airbnb/epoxy/r;

    .line 33
    .line 34
    iput-object v2, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->H:Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;

    .line 35
    .line 36
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->x:Lq8/L4;

    .line 37
    .line 38
    if-eqz v0, :cond_7

    .line 39
    .line 40
    const-string v3, "listenNowRefreshLayout"

    .line 41
    .line 42
    iget-object v0, v0, Lq8/L4;->b0:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 43
    .line 44
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    const/4 v4, 0x1

    .line 52
    if-eqz v3, :cond_4

    .line 53
    .line 54
    invoke-static {v3}, Lcom/apple/android/music/utils/i;->w(Landroid/content/Context;)Z

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    if-nez v3, :cond_5

    .line 59
    .line 60
    invoke-virtual {v0, v4}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setEnabled(Z)V

    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_4
    invoke-virtual {v0, v4}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setEnabled(Z)V

    .line 65
    .line 66
    .line 67
    :cond_5
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->x:Lq8/L4;

    .line 68
    .line 69
    if-eqz p0, :cond_6

    .line 70
    .line 71
    iget-object p0, p0, Lq8/L4;->a0:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 72
    .line 73
    invoke-virtual {p0, v4}, Landroid/view/View;->setOverScrollMode(I)V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_6
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    throw v2

    .line 81
    :cond_7
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw v2
.end method

.method public final F0()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->X:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final F1(Ljava/util/List;Lcom/apple/android/music/mediaapi/models/SocialProfile;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/model/BaseCollectionItemView;Lcom/apple/android/music/listennow/b;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/Recommendation;",
            ">;",
            "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/List<",
            "Lcom/apple/android/music/utils/t0<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/SocialProfile;",
            ">;>;>;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;",
            ">;",
            "Lcom/apple/android/music/model/BaseCollectionItemView;",
            "Lcom/apple/android/music/listennow/b;",
            ")V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/listennow/I;

    .line 2
    .line 3
    move-object v1, p0

    .line 4
    move-object v2, p1

    .line 5
    move-object v3, p2

    .line 6
    move-object v4, p3

    .line 7
    move-object v5, p4

    .line 8
    move-object v6, p5

    .line 9
    move-object v7, p6

    .line 10
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/listennow/I;-><init>(Lcom/apple/android/music/listennow/ListenNowFragment;Ljava/util/List;Lcom/apple/android/music/mediaapi/models/SocialProfile;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/model/BaseCollectionItemView;Lcom/apple/android/music/listennow/b;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, v0}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->t1(Loi/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final P()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->D1()Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const-string v1, "getViewLifecycleOwner(...)"

    .line 13
    .line 14
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->refreshForUpsellBanner(Landroidx/lifecycle/C;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final getMetricPageContext()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Home"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageDetails()Ljava/util/HashMap;
    .locals 4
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
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMetricPageDetails()Ljava/util/HashMap;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v1, 0x0

    .line 14
    :goto_0
    if-eqz v1, :cond_2

    .line 15
    .line 16
    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    :cond_1
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_2

    .line 29
    .line 30
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    check-cast v2, Ljava/util/Map$Entry;

    .line 35
    .line 36
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    if-eqz v3, :cond_1

    .line 41
    .line 42
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_2
    const v1, 0x7f140627

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0, v1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    const-string v1, "name"

    .line 70
    .line 71
    invoke-interface {v0, v1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    return-object v0
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "HomeLanding"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageType()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Home"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->x:Lq8/L4;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lq8/L4;->a0:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    const-string p0, "mBinding"

    .line 9
    .line 10
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const/4 p0, 0x0

    .line 14
    throw p0
.end method

.method public final getTitleScrollListenerViewBundles()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lh8/a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->l:Lai/t;

    .line 2
    .line 3
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/util/List;

    .line 8
    .line 9
    return-object p0
.end method

.method public final h0(Ljava/lang/String;)Z
    .locals 1

    .line 1
    const-string v0, "bannerSetId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->D1()Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getUpsellBannerLiveResult()Landroidx/lifecycle/H;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/common/T0;

    .line 19
    .line 20
    if-eqz p0, :cond_0

    .line 21
    .line 22
    iget-object p0, p0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast p0, LR7/a;

    .line 25
    .line 26
    if-eqz p0, :cond_0

    .line 27
    .line 28
    invoke-virtual {p0}, LR7/a;->b()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 p0, 0x0

    .line 34
    :goto_0
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    return p0
.end method

.method public final observeChangesForNavigationFragment()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesForNavigationFragment()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->g:Lcom/apple/android/music/listennow/ListenNowFragment$a;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-interface {v1, v0}, Lcom/apple/android/music/viewmodel/d;->clearAllObservers(Landroidx/lifecycle/C;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

    .line 16
    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    new-instance v2, Lcom/apple/android/music/listennow/ListenNowFragment$observeChangesForNavigationFragment$1$1;

    .line 20
    .line 21
    invoke-direct {v2, v0, p0}, Lcom/apple/android/music/listennow/ListenNowFragment$observeChangesForNavigationFragment$1$1;-><init>(Lcom/apple/android/music/listennow/ListenNowFragment$a;Lcom/apple/android/music/listennow/ListenNowFragment;)V

    .line 22
    .line 23
    .line 24
    const/16 p0, 0x48

    .line 25
    .line 26
    invoke-interface {v1, p0, v2}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    return-void
.end method

.method public final onActivityCreated(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onActivityCreated(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_1

    .line 5
    .line 6
    const-string v0, "saved_state_view_holders"

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->y:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 15
    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/r;->onRestoreInstanceState(Landroid/os/Bundle;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void

    .line 22
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->D1()Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->y:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 27
    .line 28
    invoke-virtual {p1, p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->onRestoreInstanceState(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final onBottomSheetCollapsed()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onBottomSheetCollapsed()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->y:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->restartMotion()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final onBottomSheetExpanded()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->onBottomSheetExpanded()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->y:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->pauseMotion()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lcom/apple/android/music/listennow/ListenNowFragment$a;

    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-string v1, "requireActivity(...)"

    .line 11
    .line 12
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {p1, v0}, Lcom/apple/android/music/listennow/ListenNowFragment$a;-><init>(Landroidx/fragment/app/t;)V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->g:Lcom/apple/android/music/listennow/ListenNowFragment$a;

    .line 19
    .line 20
    new-instance p1, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 21
    .line 22
    invoke-direct {p1, p0}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;-><init>(LN8/q;)V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 26
    .line 27
    new-instance p1, LX8/v;

    .line 28
    .line 29
    const/4 v0, 0x2

    .line 30
    invoke-direct {p1, p0, v0}, LX8/v;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->L:LX8/v;

    .line 34
    .line 35
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/E1;

    .line 36
    .line 37
    const/4 v0, 0x1

    .line 38
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/E1;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V

    .line 39
    .line 40
    .line 41
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->Q:Lcom/apple/android/music/collection/mediaapi/fragment/E1;

    .line 42
    .line 43
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/n;

    .line 44
    .line 45
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/n;-><init>(Ljava/lang/Object;I)V

    .line 46
    .line 47
    .line 48
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->T:Lcom/apple/android/music/collection/mediaapi/viewmodel/n;

    .line 49
    .line 50
    new-instance p1, Lcom/apple/android/music/library3/h;

    .line 51
    .line 52
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/library3/h;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V

    .line 53
    .line 54
    .line 55
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->U:Lcom/apple/android/music/library3/h;

    .line 56
    .line 57
    new-instance p1, Lcom/apple/android/music/listennow/J;

    .line 58
    .line 59
    invoke-direct {p1, p0}, Lcom/apple/android/music/listennow/J;-><init>(Lcom/apple/android/music/listennow/ListenNowFragment;)V

    .line 60
    .line 61
    .line 62
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->V:Lcom/apple/android/music/listennow/J;

    .line 63
    .line 64
    new-instance p1, Lcom/apple/android/music/listennow/H;

    .line 65
    .line 66
    invoke-direct {p1, p0}, Lcom/apple/android/music/listennow/H;-><init>(Lcom/apple/android/music/listennow/ListenNowFragment;)V

    .line 67
    .line 68
    .line 69
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->W:Lcom/apple/android/music/listennow/H;

    .line 70
    .line 71
    new-instance p1, Lcom/apple/android/music/library/fragments/s;

    .line 72
    .line 73
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/library/fragments/s;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V

    .line 74
    .line 75
    .line 76
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->M:Lcom/apple/android/music/library/fragments/s;

    .line 77
    .line 78
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 14

    .line 1
    const-string v1, "inflater"

    .line 2
    .line 3
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super/range {p0 .. p3}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    const-string v1, "home"

    .line 10
    .line 11
    invoke-virtual {p0, v1}, Lcom/apple/android/music/common/BaseActivityFragment;->setPlayActivityFeatureName(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    sget-object v1, Landroidx/databinding/g;->b:Lq8/W2;

    .line 15
    .line 16
    const v3, 0x7f0d0248

    .line 17
    .line 18
    .line 19
    const/4 v4, 0x0

    .line 20
    move-object/from16 v5, p2

    .line 21
    .line 22
    invoke-static {p1, v3, v5, v4, v1}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Lq8/L4;

    .line 27
    .line 28
    iget-object v1, v0, Lq8/L4;->Y:Landroidx/compose/ui/platform/ComposeView;

    .line 29
    .line 30
    sget-object v3, Lp1/i1$c;->a:Lp1/i1$c;

    .line 31
    .line 32
    invoke-virtual {v1, v3}, Lp1/a;->setViewCompositionStrategy(Lp1/i1;)V

    .line 33
    .line 34
    .line 35
    new-instance v3, Lcom/apple/android/music/listennow/ListenNowFragment$f;

    .line 36
    .line 37
    invoke-direct {v3, p0, v0}, Lcom/apple/android/music/listennow/ListenNowFragment$f;-><init>(Lcom/apple/android/music/listennow/ListenNowFragment;Lq8/L4;)V

    .line 38
    .line 39
    .line 40
    new-instance v5, LH0/h;

    .line 41
    .line 42
    const v6, 0xe4b2a7f

    .line 43
    .line 44
    .line 45
    const/4 v7, 0x1

    .line 46
    invoke-direct {v5, v6, v3, v7}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1, v5}, Landroidx/compose/ui/platform/ComposeView;->setContent(Loi/p;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-static {v1}, Lcom/apple/android/music/utils/i;->w(Landroid/content/Context;)Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    xor-int/2addr v1, v7

    .line 61
    iget-object v3, v0, Lq8/L4;->b0:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 62
    .line 63
    invoke-virtual {v3, v1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setEnabled(Z)V

    .line 64
    .line 65
    .line 66
    iget-object v1, v0, Lq8/L4;->a0:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 67
    .line 68
    const-string v3, "listenNowRecycler"

    .line 69
    .line 70
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    const-string v7, "getViewLifecycleOwner(...)"

    .line 78
    .line 79
    invoke-static {v3, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    invoke-virtual {v5}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->getContainerBottomGradientOverlayColor()Landroidx/lifecycle/H;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    invoke-static {v1, v3, v5, v4}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a;->d(Landroidx/recyclerview/widget/RecyclerView;Landroidx/lifecycle/C;Landroidx/lifecycle/H;Z)V

    .line 91
    .line 92
    .line 93
    iput-object v0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->x:Lq8/L4;

    .line 94
    .line 95
    new-instance v8, Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 96
    .line 97
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 98
    .line 99
    .line 100
    move-result-object v9

    .line 101
    const-string v0, "requireActivity(...)"

    .line 102
    .line 103
    invoke-static {v9, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->D1()Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 107
    .line 108
    .line 109
    move-result-object v10

    .line 110
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowFragment$g;

    .line 111
    .line 112
    const-string v5, "showConcertLocationPicker()V"

    .line 113
    .line 114
    const/4 v6, 0x0

    .line 115
    const/4 v1, 0x0

    .line 116
    const-class v3, Lcom/apple/android/music/listennow/ListenNowFragment;

    .line 117
    .line 118
    const-string v4, "showConcertLocationPicker"

    .line 119
    .line 120
    move-object v2, p0

    .line 121
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 122
    .line 123
    .line 124
    new-instance v12, LXa/b;

    .line 125
    .line 126
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    invoke-static {v1, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->B1()Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;

    .line 134
    .line 135
    .line 136
    move-result-object v3

    .line 137
    invoke-direct {v12, v1, v3}, LXa/b;-><init>(Landroidx/lifecycle/C;Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 141
    .line 142
    .line 143
    move-result-object v13

    .line 144
    invoke-static {v13, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    move-object v11, v0

    .line 148
    invoke-direct/range {v8 .. v13}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;-><init>(Landroid/content/Context;Lcom/apple/android/music/listennow/ListenNowViewModel;Loi/a;LXa/b;Landroidx/lifecycle/C;)V

    .line 149
    .line 150
    .line 151
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->x:Lq8/L4;

    .line 152
    .line 153
    const/4 v1, 0x0

    .line 154
    const-string v3, "mBinding"

    .line 155
    .line 156
    if-eqz v0, :cond_3

    .line 157
    .line 158
    iget-object v0, v0, Lq8/L4;->a0:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 159
    .line 160
    invoke-virtual {v0, v8}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setController(Lcom/airbnb/epoxy/r;)V

    .line 161
    .line 162
    .line 163
    iput-object v8, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->y:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 164
    .line 165
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->x:Lq8/L4;

    .line 166
    .line 167
    if-eqz v0, :cond_2

    .line 168
    .line 169
    new-instance v4, Lcom/apple/android/music/listennow/N;

    .line 170
    .line 171
    invoke-direct {v4, p0}, Lcom/apple/android/music/listennow/N;-><init>(Lcom/apple/android/music/listennow/ListenNowFragment;)V

    .line 172
    .line 173
    .line 174
    iget-object v0, v0, Lq8/L4;->b0:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 175
    .line 176
    invoke-virtual {v0, v4}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setOnRefreshListener(Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$f;)V

    .line 177
    .line 178
    .line 179
    sget-object v0, Lcom/apple/android/music/utils/StoreListener;->i:Landroidx/lifecycle/MutableLiveData;

    .line 180
    .line 181
    if-eqz v0, :cond_0

    .line 182
    .line 183
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 184
    .line 185
    .line 186
    move-result-object v4

    .line 187
    new-instance v5, Lcom/apple/android/music/listennow/ListenNowFragment$setupListeners$2;

    .line 188
    .line 189
    invoke-direct {v5, p0}, Lcom/apple/android/music/listennow/ListenNowFragment$setupListeners$2;-><init>(Lcom/apple/android/music/listennow/ListenNowFragment;)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v0, v4, v5}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 193
    .line 194
    .line 195
    :cond_0
    sget-object v0, Lja/u0;->a:Lja/u0;

    .line 196
    .line 197
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 198
    .line 199
    .line 200
    invoke-static {}, Lja/u0;->l()LQj/b0;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    const/4 v4, 0x3

    .line 205
    invoke-static {v0, v1, v4}, Landroidx/lifecycle/n;->b(LQj/g;Lei/e;I)Landroidx/lifecycle/CoroutineLiveData;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 210
    .line 211
    .line 212
    move-result-object v4

    .line 213
    new-instance v5, Lcom/apple/android/music/listennow/ListenNowFragment$setupListeners$3;

    .line 214
    .line 215
    invoke-direct {v5, p0}, Lcom/apple/android/music/listennow/ListenNowFragment$setupListeners$3;-><init>(Lcom/apple/android/music/listennow/ListenNowFragment;)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {v0, v4, v5}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 219
    .line 220
    .line 221
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->x:Lq8/L4;

    .line 222
    .line 223
    if-eqz v0, :cond_1

    .line 224
    .line 225
    iget-object v0, v0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 226
    .line 227
    return-object v0

    .line 228
    :cond_1
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    throw v1

    .line 232
    :cond_2
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    throw v1

    .line 236
    :cond_3
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 237
    .line 238
    .line 239
    throw v1
.end method

.method public final onDestroy()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onDestroy()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->g:Lcom/apple/android/music/listennow/ListenNowFragment$a;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

    .line 9
    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    invoke-interface {p0, v0}, Lcom/apple/android/music/viewmodel/d;->clearAllObservers(Landroidx/lifecycle/C;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final onDestroyView()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->x:Lq8/L4;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, v0, Lq8/L4;->a0:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->z0()V

    .line 12
    .line 13
    .line 14
    iput-object v1, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->y:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 15
    .line 16
    iput-object v1, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->Y:Lcom/airbnb/epoxy/r;

    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    const-string p0, "mBinding"

    .line 20
    .line 21
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw v1
.end method

.method public final onFragmentChange(Z)V
    .locals 4

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onFragmentChange(Z)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->f:Lai/t;

    .line 5
    .line 6
    invoke-virtual {v0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lcom/apple/android/music/common/Q0;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v0, LQb/a;->a:LQb/a;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    invoke-static {}, LQb/a;->h()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    const/4 v1, 0x1

    .line 25
    if-eqz p1, :cond_8

    .line 26
    .line 27
    iget-object p1, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->Y:Lcom/airbnb/epoxy/r;

    .line 28
    .line 29
    iget-object v2, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->y:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 30
    .line 31
    if-ne p1, v2, :cond_0

    .line 32
    .line 33
    move p1, v1

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 p1, 0x0

    .line 36
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->C1()Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v2}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->isCarrier()Z

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    if-eqz p1, :cond_1

    .line 47
    .line 48
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->reload()V

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->y:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 52
    .line 53
    if-eqz p1, :cond_3

    .line 54
    .line 55
    invoke-virtual {p1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->onListenNowTabShown()V

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_1
    xor-int/2addr p1, v0

    .line 60
    if-eqz p1, :cond_2

    .line 61
    .line 62
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->z1()V

    .line 63
    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_2
    if-nez v0, :cond_3

    .line 67
    .line 68
    if-eqz v2, :cond_3

    .line 69
    .line 70
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->z1()V

    .line 71
    .line 72
    .line 73
    :cond_3
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    const/4 v2, 0x0

    .line 78
    if-eqz p1, :cond_4

    .line 79
    .line 80
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    goto :goto_2

    .line 85
    :cond_4
    move-object p1, v2

    .line 86
    :goto_2
    instance-of v3, p1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 87
    .line 88
    if-eqz v3, :cond_5

    .line 89
    .line 90
    check-cast p1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 91
    .line 92
    goto :goto_3

    .line 93
    :cond_5
    move-object p1, v2

    .line 94
    :goto_3
    if-eqz p1, :cond_8

    .line 95
    .line 96
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->D1()Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    invoke-virtual {v3}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getUpsellBannerLiveResult()Landroidx/lifecycle/H;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    invoke-virtual {v3}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    check-cast v3, Lcom/apple/android/music/common/T0;

    .line 109
    .line 110
    if-eqz v3, :cond_6

    .line 111
    .line 112
    iget-object v3, v3, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v3, LR7/a;

    .line 115
    .line 116
    goto :goto_4

    .line 117
    :cond_6
    move-object v3, v2

    .line 118
    :goto_4
    if-eqz v3, :cond_7

    .line 119
    .line 120
    move-object v2, v3

    .line 121
    :cond_7
    if-eqz v2, :cond_8

    .line 122
    .line 123
    sget-object v3, LQ7/n;->a:LQ7/n$a;

    .line 124
    .line 125
    invoke-virtual {p1}, Landroidx/recyclerview/widget/LinearLayoutManager;->e1()I

    .line 126
    .line 127
    .line 128
    move-result p1

    .line 129
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 130
    .line 131
    .line 132
    invoke-static {v2, p1}, LQ7/n$a;->f(LR7/a;I)V

    .line 133
    .line 134
    .line 135
    :cond_8
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    if-eqz p1, :cond_9

    .line 140
    .line 141
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    invoke-virtual {p1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->areMusicVideosAllowed()Z

    .line 146
    .line 147
    .line 148
    move-result p1

    .line 149
    iget-boolean v2, p0, Lcom/apple/android/music/common/BaseActivityFragment;->areMusicVideosAllowed:Z

    .line 150
    .line 151
    if-eq p1, v2, :cond_9

    .line 152
    .line 153
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    invoke-virtual {p1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->areMusicVideosAllowed()Z

    .line 158
    .line 159
    .line 160
    move-result p1

    .line 161
    iput-boolean p1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->areMusicVideosAllowed:Z

    .line 162
    .line 163
    if-eqz v0, :cond_9

    .line 164
    .line 165
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->D1()Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    invoke-virtual {p0, v1}, Lcom/apple/android/music/listennow/ListenNowViewModel;->reload(Z)V

    .line 170
    .line 171
    .line 172
    :cond_9
    return-void
.end method

.method public final onFragmentHidden(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->onFragmentHidden(Z)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->y:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 7
    .line 8
    if-eqz p0, :cond_1

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->pauseMotion()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->y:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 15
    .line 16
    if-eqz p0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->restartMotion()V

    .line 19
    .line 20
    .line 21
    :cond_1
    return-void
.end method

.method public final onPause()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/o;->onPause()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->D1()Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->y:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 9
    .line 10
    invoke-virtual {v0, p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->onSaveInstanceState(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const-string v0, "outState"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isCurrentNavigationDestination()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->y:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 16
    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/r;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public final onStart()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/a;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->y:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMetricImpressionLogger()LN8/d;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->setImpressionLogger(LN8/d;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->C1()Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->C1()Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    const/4 v0, 0x0

    .line 26
    invoke-virtual {p0, v0}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->setShowTasteProfileUpsell(Z)V

    .line 27
    .line 28
    .line 29
    :cond_1
    return-void
.end method

.method public final onSubscriptionStatusUpdateEvent(LI7/b;)V
    .locals 2

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LI7/b;->c()Z

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, LI7/b;->a()Z

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, LI7/b;->d()Z

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, LI7/b;->c()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p1}, LI7/b;->a()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    invoke-virtual {p1}, LI7/b;->b()Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_0

    .line 32
    .line 33
    iget-object p1, p0, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->d:Ljava/util/LinkedHashSet;

    .line 34
    .line 35
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_0

    .line 44
    .line 45
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    check-cast v0, LNj/r0;

    .line 50
    .line 51
    const/4 v1, 0x0

    .line 52
    invoke-static {v0, v1}, LJ3/I;->a(LNj/r0;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->z1()V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_1
    invoke-virtual {p1}, LI7/b;->d()Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-eqz v0, :cond_2

    .line 65
    .line 66
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->C1()Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    const/4 v0, 0x1

    .line 71
    invoke-virtual {p1, v0}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->setCarrier(Z)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->z1()V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :cond_2
    invoke-virtual {p1}, LI7/b;->c()Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    if-nez v0, :cond_3

    .line 83
    .line 84
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->z1()V

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :cond_3
    invoke-virtual {p1}, LI7/b;->b()Z

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    if-eqz p1, :cond_4

    .line 93
    .line 94
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->z1()V

    .line 95
    .line 96
    .line 97
    :cond_4
    return-void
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
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->f:Lai/t;

    .line 10
    .line 11
    invoke-virtual {p1}, Lai/t;->getValue()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lcom/apple/android/music/common/Q0;

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    sget-object p1, LQb/a;->a:LQb/a;

    .line 21
    .line 22
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    invoke-static {}, LQb/a;->h()Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_0

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->z1()V

    .line 32
    .line 33
    .line 34
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->pageUrl:Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onPageContentReady(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final reload()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->removeErrorPage()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->z1()V

    .line 5
    .line 6
    .line 7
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
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->D1()Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    const/4 p1, 0x0

    .line 11
    invoke-virtual {p0, p1}, Lcom/apple/android/music/listennow/ListenNowViewModel;->reload(Z)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final showLoader(Z)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->Y:Lcom/airbnb/epoxy/r;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->y:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->y:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    iget v0, v0, Lcom/airbnb/epoxy/s;->l:I

    .line 24
    .line 25
    if-lez v0, :cond_0

    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    invoke-super {p0, p1}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->showLoader(Z)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final u1()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->D1()Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Lcom/apple/android/music/listennow/ListenNowViewModel;->reload(Z)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->B1()Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const/4 v0, 0x1

    .line 14
    invoke-virtual {p0, v0}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->reload(Z)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final z(Ljava/lang/String;)Z
    .locals 1

    .line 1
    const-string v0, "bannerId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->D1()Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getUpsellBannerLiveResult()Landroidx/lifecycle/H;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/common/T0;

    .line 19
    .line 20
    if-eqz p0, :cond_0

    .line 21
    .line 22
    iget-object p0, p0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast p0, LR7/a;

    .line 25
    .line 26
    if-eqz p0, :cond_0

    .line 27
    .line 28
    invoke-virtual {p0}, LR7/a;->j()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 p0, 0x0

    .line 34
    :goto_0
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    return p0
.end method

.method public final z1()V
    .locals 7

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->initLoadContent()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_7

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->f:Lai/t;

    .line 8
    .line 9
    invoke-virtual {v0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Lcom/apple/android/music/common/Q0;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    sget-object v1, LQb/a;->a:LQb/a;

    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    invoke-static {}, LQb/a;->h()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    iget-object v2, p0, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->d:Ljava/util/LinkedHashSet;

    .line 28
    .line 29
    const/4 v3, 0x0

    .line 30
    const/4 v4, 0x1

    .line 31
    if-eqz v1, :cond_0

    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->C1()Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v1}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->getShowTasteProfileUpsell()Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-nez v1, :cond_0

    .line 42
    .line 43
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->E1()V

    .line 44
    .line 45
    .line 46
    invoke-interface {v2}, Ljava/util/Set;->isEmpty()Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_7

    .line 51
    .line 52
    invoke-virtual {p0, v4}, Lcom/apple/android/music/listennow/ListenNowFragment;->showLoader(Z)V

    .line 53
    .line 54
    .line 55
    new-instance v0, LN5/S;

    .line 56
    .line 57
    const/4 v1, 0x4

    .line 58
    invoke-direct {v0, p0, v1}, LN5/S;-><init>(Ljava/lang/Object;I)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0, v3, v0}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->s1(Lcom/apple/android/music/storeapi/model/BagConfig;Loi/a;)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_0
    invoke-static {}, Lcom/apple/android/music/utils/i;->s()Lcom/apple/android/music/utils/x;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    sget-object v5, Lcom/apple/android/music/utils/x;->HAS_CIP_LINKED_INDICATOR:Lcom/apple/android/music/utils/x;

    .line 70
    .line 71
    if-ne v1, v5, :cond_1

    .line 72
    .line 73
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->E1()V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->Y:Lcom/airbnb/epoxy/r;

    .line 78
    .line 79
    if-eqz v1, :cond_2

    .line 80
    .line 81
    iget-object v5, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->H:Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;

    .line 82
    .line 83
    if-eq v1, v5, :cond_3

    .line 84
    .line 85
    :cond_2
    new-instance v1, Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;

    .line 86
    .line 87
    new-instance v5, Ljava/lang/ref/WeakReference;

    .line 88
    .line 89
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 90
    .line 91
    .line 92
    move-result-object v6

    .line 93
    invoke-direct {v5, v6}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    invoke-direct {v1, v5}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;-><init>(Ljava/lang/ref/WeakReference;)V

    .line 97
    .line 98
    .line 99
    iget-object v5, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->x:Lq8/L4;

    .line 100
    .line 101
    if-eqz v5, :cond_6

    .line 102
    .line 103
    iget-object v5, v5, Lq8/L4;->a0:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 104
    .line 105
    invoke-virtual {v5, v1}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setController(Lcom/airbnb/epoxy/r;)V

    .line 106
    .line 107
    .line 108
    iput-object v1, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->H:Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;

    .line 109
    .line 110
    iput-object v1, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->Y:Lcom/airbnb/epoxy/r;

    .line 111
    .line 112
    :cond_3
    invoke-virtual {v0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    check-cast v0, Lcom/apple/android/music/common/Q0;

    .line 117
    .line 118
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 119
    .line 120
    .line 121
    invoke-static {}, LQb/a;->h()Z

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    if-nez v0, :cond_4

    .line 126
    .line 127
    invoke-interface {v2}, Ljava/util/Set;->isEmpty()Z

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    if-eqz v0, :cond_7

    .line 132
    .line 133
    invoke-virtual {p0, v4}, Lcom/apple/android/music/listennow/ListenNowFragment;->showLoader(Z)V

    .line 134
    .line 135
    .line 136
    new-instance v0, LQ9/f;

    .line 137
    .line 138
    const/4 v1, 0x5

    .line 139
    invoke-direct {v0, p0, v1}, LQ9/f;-><init>(Ljava/lang/Object;I)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p0, v3, v0}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->s1(Lcom/apple/android/music/storeapi/model/BagConfig;Loi/a;)V

    .line 143
    .line 144
    .line 145
    return-void

    .line 146
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowFragment;->H:Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;

    .line 147
    .line 148
    if-eqz v0, :cond_5

    .line 149
    .line 150
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->C1()Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    invoke-virtual {v1}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->isCarrier()Z

    .line 155
    .line 156
    .line 157
    move-result v1

    .line 158
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    invoke-virtual {v0, v3, v1}, Lcom/airbnb/epoxy/Typed2EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    :cond_5
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->pageUrl:Ljava/lang/String;

    .line 166
    .line 167
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->onPageContentReady(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    return-void

    .line 171
    :cond_6
    const-string p0, "mBinding"

    .line 172
    .line 173
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    throw v3

    .line 177
    :cond_7
    return-void
.end method
