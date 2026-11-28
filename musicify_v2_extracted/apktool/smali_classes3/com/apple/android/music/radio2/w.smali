.class public final Lcom/apple/android/music/radio2/w;
.super Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/common/J0;


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/radio2/w$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "Lcom/apple/android/music/radio2/w;",
        "Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;",
        "Lcom/apple/android/music/common/J0;",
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
.field public static final U:Lcom/apple/android/music/model/notifications/BannerTargetLocation;


# instance fields
.field public H:Lcom/apple/android/music/library2/x;

.field public L:Lcom/apple/android/music/library2/y;

.field public M:Z

.field public final Q:Lcom/apple/android/music/radio2/w$b;

.field public final T:Lcom/apple/android/music/radio2/w$c;

.field public final f:Lai/t;

.field public g:Lq8/z4;

.field public h:Lcom/apple/android/music/radio2/RadioEpoxyController;

.field public final j:Landroidx/lifecycle/d0;

.field public final k:Landroidx/lifecycle/d0;

.field public l:Lcom/apple/android/music/radio2/v;

.field public x:Lcom/apple/android/music/library3/l;

.field public y:Lcom/apple/android/music/common/actionsheet/b0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/model/notifications/BannerTargetLocation;->Radio:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 2
    .line 3
    sput-object v0, Lcom/apple/android/music/radio2/w;->U:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 4
    .line 5
    return-void
.end method

.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LK/V0;

    .line 5
    .line 6
    const/4 v1, 0x4

    .line 7
    invoke-direct {v0, v1}, LK/V0;-><init>(I)V

    .line 8
    .line 9
    .line 10
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, Lcom/apple/android/music/radio2/w;->f:Lai/t;

    .line 15
    .line 16
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 17
    .line 18
    const-class v1, Lcom/apple/android/music/radio2/RadioViewModel;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    new-instance v2, Lcom/apple/android/music/radio2/w$e;

    .line 25
    .line 26
    invoke-direct {v2, p0}, Lcom/apple/android/music/radio2/w$e;-><init>(Lcom/apple/android/music/radio2/w;)V

    .line 27
    .line 28
    .line 29
    new-instance v3, Lcom/apple/android/music/radio2/w$f;

    .line 30
    .line 31
    invoke-direct {v3, p0}, Lcom/apple/android/music/radio2/w$f;-><init>(Lcom/apple/android/music/radio2/w;)V

    .line 32
    .line 33
    .line 34
    new-instance v4, Lcom/apple/android/music/radio2/w$g;

    .line 35
    .line 36
    invoke-direct {v4, p0}, Lcom/apple/android/music/radio2/w$g;-><init>(Lcom/apple/android/music/radio2/w;)V

    .line 37
    .line 38
    .line 39
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    iput-object v1, p0, Lcom/apple/android/music/radio2/w;->j:Landroidx/lifecycle/d0;

    .line 44
    .line 45
    const-class v1, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    new-instance v1, Lcom/apple/android/music/radio2/w$h;

    .line 52
    .line 53
    invoke-direct {v1, p0}, Lcom/apple/android/music/radio2/w$h;-><init>(Lcom/apple/android/music/radio2/w;)V

    .line 54
    .line 55
    .line 56
    new-instance v2, Lcom/apple/android/music/radio2/w$i;

    .line 57
    .line 58
    invoke-direct {v2, p0}, Lcom/apple/android/music/radio2/w$i;-><init>(Lcom/apple/android/music/radio2/w;)V

    .line 59
    .line 60
    .line 61
    new-instance v3, Lcom/apple/android/music/radio2/w$j;

    .line 62
    .line 63
    invoke-direct {v3, p0}, Lcom/apple/android/music/radio2/w$j;-><init>(Lcom/apple/android/music/radio2/w;)V

    .line 64
    .line 65
    .line 66
    invoke-static {p0, v0, v1, v2, v3}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    iput-object v0, p0, Lcom/apple/android/music/radio2/w;->k:Landroidx/lifecycle/d0;

    .line 71
    .line 72
    new-instance v0, Lcom/apple/android/music/radio2/w$b;

    .line 73
    .line 74
    invoke-direct {v0, p0}, Lcom/apple/android/music/radio2/w$b;-><init>(Lcom/apple/android/music/radio2/w;)V

    .line 75
    .line 76
    .line 77
    iput-object v0, p0, Lcom/apple/android/music/radio2/w;->Q:Lcom/apple/android/music/radio2/w$b;

    .line 78
    .line 79
    new-instance v0, Lcom/apple/android/music/radio2/w$c;

    .line 80
    .line 81
    invoke-direct {v0, p0}, Lcom/apple/android/music/radio2/w$c;-><init>(Lcom/apple/android/music/radio2/w;)V

    .line 82
    .line 83
    .line 84
    iput-object v0, p0, Lcom/apple/android/music/radio2/w;->T:Lcom/apple/android/music/radio2/w$c;

    .line 85
    .line 86
    return-void
.end method

.method public static v1(Lcom/apple/android/music/radio2/w;)Lkotlin/Unit;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/radio2/w;->l:Lcom/apple/android/music/radio2/v;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/w;->y1()Lcom/apple/android/music/radio2/RadioViewModel;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Lcom/apple/android/music/radio2/RadioViewModel;->loadRadioGroupings()Landroidx/lifecycle/H;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    invoke-super {p0, v0}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->showLoader(Z)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/radio2/w;->x:Lcom/apple/android/music/library3/l;

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/w;->y1()Lcom/apple/android/music/radio2/RadioViewModel;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v1}, Lcom/apple/android/music/radio2/RadioViewModel;->getRadioRecentsLiveResult()Landroidx/lifecycle/H;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {v1, v2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 42
    .line 43
    .line 44
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/radio2/w;->y:Lcom/apple/android/music/common/actionsheet/b0;

    .line 45
    .line 46
    if-eqz v0, :cond_2

    .line 47
    .line 48
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/w;->x1()Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v1}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->getSocialBadgingLiveResult()Landroidx/lifecycle/H;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-virtual {v1, v2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 61
    .line 62
    .line 63
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/radio2/w;->H:Lcom/apple/android/music/library2/x;

    .line 64
    .line 65
    if-eqz v0, :cond_3

    .line 66
    .line 67
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/w;->y1()Lcom/apple/android/music/radio2/RadioViewModel;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-virtual {v1}, Lcom/apple/android/music/radio2/RadioViewModel;->getBannerLiveResult()Landroidx/lifecycle/H;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-virtual {v1, v2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 80
    .line 81
    .line 82
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/radio2/w;->L:Lcom/apple/android/music/library2/y;

    .line 83
    .line 84
    if-eqz v0, :cond_4

    .line 85
    .line 86
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/w;->y1()Lcom/apple/android/music/radio2/RadioViewModel;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-virtual {v1}, Lcom/apple/android/music/radio2/RadioViewModel;->getPersonalGenreStationItemResult()Landroidx/lifecycle/MutableLiveData;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    invoke-virtual {v1, p0, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 99
    .line 100
    .line 101
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 102
    .line 103
    return-object p0
.end method

.method public static w1(Lcom/apple/android/music/radio2/w;Lcom/apple/android/music/common/T0;)V
    .locals 6

    .line 1
    const-string v0, "groupingsResult"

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
    iget-object v1, p1, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    .line 11
    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    const/4 v2, -0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sget-object v2, Lcom/apple/android/music/radio2/w$a;->a:[I

    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    aget v2, v2, v3

    .line 23
    .line 24
    :goto_0
    const/4 v3, 0x1

    .line 25
    if-eq v2, v3, :cond_7

    .line 26
    .line 27
    const/4 p1, 0x2

    .line 28
    if-eq v2, p1, :cond_5

    .line 29
    .line 30
    const/4 p1, 0x3

    .line 31
    if-eq v2, p1, :cond_3

    .line 32
    .line 33
    const/4 p1, 0x4

    .line 34
    if-eq v2, p1, :cond_1

    .line 35
    .line 36
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->r1()Z

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    if-nez p1, :cond_2

    .line 45
    .line 46
    invoke-virtual {p0, v3}, Lcom/apple/android/music/common/fragment/a;->showResponseErrorPage(Z)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_2
    invoke-static {}, LC3/k;->e()V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->r1()Z

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    if-nez p1, :cond_4

    .line 59
    .line 60
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/fragment/a;->showResponseErrorPage(Z)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_4
    invoke-static {}, LC3/k;->e()V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->r1()Z

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    if-nez p1, :cond_6

    .line 73
    .line 74
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->showNetworkErrorPage()V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :cond_6
    invoke-static {}, LC3/k;->e()V

    .line 79
    .line 80
    .line 81
    return-void

    .line 82
    :cond_7
    iget-object p1, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v2, p1

    .line 85
    check-cast v2, Ljava/util/List;

    .line 86
    .line 87
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/w;->y1()Lcom/apple/android/music/radio2/RadioViewModel;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-virtual {p1}, Lcom/apple/android/music/radio2/RadioViewModel;->getRadioRecentsLiveResult()Landroidx/lifecycle/H;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    check-cast p1, Lcom/apple/android/music/common/T0;

    .line 100
    .line 101
    const/4 v0, 0x0

    .line 102
    if-eqz p1, :cond_8

    .line 103
    .line 104
    iget-object p1, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 105
    .line 106
    check-cast p1, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 107
    .line 108
    move-object v3, p1

    .line 109
    goto :goto_1

    .line 110
    :cond_8
    move-object v3, v0

    .line 111
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/w;->x1()Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-virtual {p1}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->getSocialBadgingLiveResult()Landroidx/lifecycle/H;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    check-cast p1, Lcom/apple/android/music/common/T0;

    .line 124
    .line 125
    if-eqz p1, :cond_9

    .line 126
    .line 127
    iget-object p1, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 128
    .line 129
    check-cast p1, Ljava/util/Map;

    .line 130
    .line 131
    move-object v4, p1

    .line 132
    goto :goto_2

    .line 133
    :cond_9
    move-object v4, v0

    .line 134
    :goto_2
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/w;->y1()Lcom/apple/android/music/radio2/RadioViewModel;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    invoke-virtual {p1}, Lcom/apple/android/music/radio2/RadioViewModel;->getBannerLiveResult()Landroidx/lifecycle/H;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    check-cast p1, Lcom/apple/android/music/common/T0;

    .line 147
    .line 148
    if-eqz p1, :cond_a

    .line 149
    .line 150
    iget-object p1, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 151
    .line 152
    move-object v0, p1

    .line 153
    check-cast v0, LR7/a;

    .line 154
    .line 155
    :cond_a
    move-object v5, v0

    .line 156
    new-instance v0, LCk/g;

    .line 157
    .line 158
    move-object v1, p0

    .line 159
    invoke-direct/range {v0 .. v5}, LCk/g;-><init>(Lcom/apple/android/music/radio2/w;Ljava/util/List;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;LR7/a;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v1, v0}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->t1(Loi/a;)V

    .line 163
    .line 164
    .line 165
    return-void
.end method


# virtual methods
.method public final A1()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->c:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isResumed()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/w;->y1()Lcom/apple/android/music/radio2/RadioViewModel;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/apple/android/music/radio2/RadioViewModel;->fetchRadioRecentlyPlayed()V

    .line 16
    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    iput-boolean v0, p0, Lcom/apple/android/music/radio2/w;->M:Z

    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    const/4 v0, 0x1

    .line 23
    iput-boolean v0, p0, Lcom/apple/android/music/radio2/w;->M:Z

    .line 24
    .line 25
    return-void
.end method

.method public final P()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/w;->y1()Lcom/apple/android/music/radio2/RadioViewModel;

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
    invoke-virtual {v0, p0}, Lcom/apple/android/music/radio2/RadioViewModel;->refreshForBanner(Landroidx/lifecycle/C;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final getMetricPageContext()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Radio"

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
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    if-eqz v3, :cond_1

    .line 45
    .line 46
    if-eqz v2, :cond_1

    .line 47
    .line 48
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_2
    const v1, 0x7f14084d

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, v1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    const-string v1, "grouping"

    .line 68
    .line 69
    invoke-interface {v0, v1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    return-object v0
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/w;->y1()Lcom/apple/android/music/radio2/RadioViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getPageIdResult()Landroidx/lifecycle/H;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, LX8/o0;

    .line 14
    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    iget-object p0, p0, LX8/o0;->a:Ljava/lang/String;

    .line 18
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
    const-string p0, "Genre"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageUrl()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/w;->y1()Lcom/apple/android/music/radio2/RadioViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/radio2/RadioViewModel;->getPageIdResult()Landroidx/lifecycle/H;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, LX8/o0;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    iget-object v0, v0, LX8/o0;->b:Ljava/lang/String;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    new-instance v1, Landroid/net/Uri$Builder;

    .line 22
    .line 23
    invoke-direct {v1}, Landroid/net/Uri$Builder;-><init>()V

    .line 24
    .line 25
    .line 26
    const-string v2, "https"

    .line 27
    .line 28
    invoke-virtual {v1, v2}, Landroid/net/Uri$Builder;->scheme(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/w;->y1()Lcom/apple/android/music/radio2/RadioViewModel;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getMediaApiDefaultDomain()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-virtual {v1, p0}, Landroid/net/Uri$Builder;->authority(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-virtual {p0, v0}, Landroid/net/Uri$Builder;->path(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-virtual {p0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-virtual {p0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    if-nez p0, :cond_0

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    return-object p0

    .line 60
    :cond_1
    :goto_0
    const-string p0, ""

    .line 61
    .line 62
    return-object p0
.end method

.method public final getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/radio2/w;->g:Lq8/z4;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lq8/z4;->a0:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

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
    iget-object p0, p0, Lcom/apple/android/music/radio2/w;->f:Lai/t;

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
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/w;->y1()Lcom/apple/android/music/radio2/RadioViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getBannerLiveResult()Landroidx/lifecycle/H;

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
    iget-object p0, p0, Lcom/apple/android/music/radio2/w;->h:Lcom/apple/android/music/radio2/RadioEpoxyController;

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
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/w;->y1()Lcom/apple/android/music/radio2/RadioViewModel;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iget-object p0, p0, Lcom/apple/android/music/radio2/w;->h:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 27
    .line 28
    invoke-virtual {p1, p0}, Lcom/apple/android/music/radio2/RadioViewModel;->onRestoreInstanceState(Lcom/apple/android/music/radio2/RadioEpoxyController;)V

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
    iget-object p0, p0, Lcom/apple/android/music/radio2/w;->h:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/RadioEpoxyController;->restartMotion()V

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
    iget-object p0, p0, Lcom/apple/android/music/radio2/w;->h:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/RadioEpoxyController;->pauseMotion()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final onBrowserConnected(LJ4/x;)V
    .locals 1

    .line 1
    const-string v0, "mediaBrowser"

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
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/radio2/w;->z1(Landroid/os/Bundle;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    const/4 v0, 0x0

    .line 9
    iget-object v1, p0, Lcom/apple/android/music/radio2/w;->Q:Lcom/apple/android/music/radio2/w$b;

    .line 10
    .line 11
    invoke-virtual {p1, v0, v1, v0}, Llh/b;->j(ILjava/lang/Object;Z)V

    .line 12
    .line 13
    .line 14
    new-instance p1, Lcom/apple/android/music/radio2/v;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/radio2/v;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lcom/apple/android/music/radio2/w;->l:Lcom/apple/android/music/radio2/v;

    .line 21
    .line 22
    new-instance p1, Lcom/apple/android/music/library3/l;

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/library3/l;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V

    .line 26
    .line 27
    .line 28
    iput-object p1, p0, Lcom/apple/android/music/radio2/w;->x:Lcom/apple/android/music/library3/l;

    .line 29
    .line 30
    new-instance p1, Lcom/apple/android/music/common/actionsheet/b0;

    .line 31
    .line 32
    const/4 v0, 0x2

    .line 33
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/common/actionsheet/b0;-><init>(Landroidx/fragment/app/o;I)V

    .line 34
    .line 35
    .line 36
    iput-object p1, p0, Lcom/apple/android/music/radio2/w;->y:Lcom/apple/android/music/common/actionsheet/b0;

    .line 37
    .line 38
    new-instance p1, Lcom/apple/android/music/library2/x;

    .line 39
    .line 40
    const/4 v0, 0x1

    .line 41
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/library2/x;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, Lcom/apple/android/music/radio2/w;->H:Lcom/apple/android/music/library2/x;

    .line 45
    .line 46
    new-instance p1, Lcom/apple/android/music/library2/y;

    .line 47
    .line 48
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/library2/y;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V

    .line 49
    .line 50
    .line 51
    iput-object p1, p0, Lcom/apple/android/music/radio2/w;->L:Lcom/apple/android/music/library2/y;

    .line 52
    .line 53
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 9

    .line 1
    const-string v0, "inflater"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    const-string p3, "radio"

    .line 10
    .line 11
    invoke-virtual {p0, p3}, Lcom/apple/android/music/common/BaseActivityFragment;->setPlayActivityFeatureName(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 15
    .line 16
    const v0, 0x7f0d0242

    .line 17
    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-static {p1, v0, p2, v1, p3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Lq8/z4;

    .line 25
    .line 26
    iget-object p2, p1, Lq8/z4;->Y:Landroidx/compose/ui/platform/ComposeView;

    .line 27
    .line 28
    sget-object p3, Lp1/i1$c;->a:Lp1/i1$c;

    .line 29
    .line 30
    invoke-virtual {p2, p3}, Lp1/a;->setViewCompositionStrategy(Lp1/i1;)V

    .line 31
    .line 32
    .line 33
    sget-object p3, Lcom/apple/android/music/radio2/a;->b:LH0/h;

    .line 34
    .line 35
    invoke-virtual {p2, p3}, Landroidx/compose/ui/platform/ComposeView;->setContent(Loi/p;)V

    .line 36
    .line 37
    .line 38
    iget-object p2, p1, Lq8/z4;->a0:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 39
    .line 40
    const-string p3, "groupingRecycler"

    .line 41
    .line 42
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 46
    .line 47
    .line 48
    move-result-object p3

    .line 49
    const-string v0, "getViewLifecycleOwner(...)"

    .line 50
    .line 51
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-virtual {v2}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->getContainerBottomGradientOverlayColor()Landroidx/lifecycle/H;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-static {p2, p3, v2, v1}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a;->d(Landroidx/recyclerview/widget/RecyclerView;Landroidx/lifecycle/C;Landroidx/lifecycle/H;Z)V

    .line 63
    .line 64
    .line 65
    iput-object p1, p0, Lcom/apple/android/music/radio2/w;->g:Lq8/z4;

    .line 66
    .line 67
    new-instance v3, Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 68
    .line 69
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    const-string p1, "requireActivity(...)"

    .line 74
    .line 75
    invoke-static {v4, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/w;->y1()Lcom/apple/android/music/radio2/RadioViewModel;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    new-instance v7, LXa/b;

    .line 87
    .line 88
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/w;->x1()Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    invoke-direct {v7, p1, p2}, LXa/b;-><init>(Landroidx/lifecycle/C;Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 103
    .line 104
    .line 105
    move-result-object v8

    .line 106
    invoke-static {v8, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    invoke-direct/range {v3 .. v8}, Lcom/apple/android/music/radio2/RadioEpoxyController;-><init>(Landroid/content/Context;Lcom/apple/android/music/radio2/RadioViewModel;Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;LXa/b;Landroidx/lifecycle/C;)V

    .line 110
    .line 111
    .line 112
    iget-object p1, p0, Lcom/apple/android/music/radio2/w;->g:Lq8/z4;

    .line 113
    .line 114
    const/4 p2, 0x0

    .line 115
    const-string p3, "mBinding"

    .line 116
    .line 117
    if-eqz p1, :cond_1

    .line 118
    .line 119
    iget-object p1, p1, Lq8/z4;->a0:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 120
    .line 121
    invoke-virtual {p1, v3}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setController(Lcom/airbnb/epoxy/r;)V

    .line 122
    .line 123
    .line 124
    iput-object v3, p0, Lcom/apple/android/music/radio2/w;->h:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 125
    .line 126
    sget-object p1, Lja/u0;->a:Lja/u0;

    .line 127
    .line 128
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 129
    .line 130
    .line 131
    invoke-static {}, Lja/u0;->l()LQj/b0;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    const/4 v0, 0x3

    .line 136
    invoke-static {p1, p2, v0}, Landroidx/lifecycle/n;->b(LQj/g;Lei/e;I)Landroidx/lifecycle/CoroutineLiveData;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    new-instance v1, Lcom/apple/android/music/radio2/RadioFragment$setupListeners$1;

    .line 145
    .line 146
    invoke-direct {v1, p0}, Lcom/apple/android/music/radio2/RadioFragment$setupListeners$1;-><init>(Lcom/apple/android/music/radio2/w;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {p1, v0, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 150
    .line 151
    .line 152
    iget-object p0, p0, Lcom/apple/android/music/radio2/w;->g:Lq8/z4;

    .line 153
    .line 154
    if-eqz p0, :cond_0

    .line 155
    .line 156
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 157
    .line 158
    return-object p0

    .line 159
    :cond_0
    invoke-static {p3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    throw p2

    .line 163
    :cond_1
    invoke-static {p3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    throw p2
.end method

.method public final onDestroy()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onDestroy()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object p0, p0, Lcom/apple/android/music/radio2/w;->Q:Lcom/apple/android/music/radio2/w$b;

    .line 9
    .line 10
    invoke-virtual {v0, p0}, Llh/b;->l(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final onDestroyView()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/radio2/w;->g:Lq8/z4;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, v0, Lq8/z4;->a0:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->z0()V

    .line 12
    .line 13
    .line 14
    iput-object v1, p0, Lcom/apple/android/music/radio2/w;->h:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    const-string p0, "mBinding"

    .line 18
    .line 19
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw v1
.end method

.method public final onFragmentChange(Z)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onFragmentChange(Z)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_4

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/w;->reload()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/w;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const/4 v0, 0x0

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-object p1, v0

    .line 22
    :goto_0
    instance-of v1, p1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 23
    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    check-cast p1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move-object p1, v0

    .line 30
    :goto_1
    if-eqz p1, :cond_4

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/w;->y1()Lcom/apple/android/music/radio2/RadioViewModel;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getBannerLiveResult()Landroidx/lifecycle/H;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    check-cast p0, Lcom/apple/android/music/common/T0;

    .line 45
    .line 46
    if-eqz p0, :cond_2

    .line 47
    .line 48
    iget-object p0, p0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast p0, LR7/a;

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    move-object p0, v0

    .line 54
    :goto_2
    if-eqz p0, :cond_3

    .line 55
    .line 56
    move-object v0, p0

    .line 57
    :cond_3
    if-eqz v0, :cond_4

    .line 58
    .line 59
    sget-object p0, LQ7/n;->a:LQ7/n$a;

    .line 60
    .line 61
    invoke-virtual {p1}, Landroidx/recyclerview/widget/LinearLayoutManager;->e1()I

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    invoke-static {v0, p1}, LQ7/n$a;->f(LR7/a;I)V

    .line 69
    .line 70
    .line 71
    :cond_4
    return-void
.end method

.method public final onFragmentHidden(Z)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->onFragmentHidden(Z)V

    .line 2
    .line 3
    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    iget-boolean v0, p0, Lcom/apple/android/music/radio2/w;->M:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/w;->A1()V

    .line 11
    .line 12
    .line 13
    :cond_0
    if-eqz p1, :cond_1

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/radio2/w;->h:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 16
    .line 17
    if-eqz p0, :cond_2

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/RadioEpoxyController;->pauseMotion()V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/radio2/w;->h:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 24
    .line 25
    if-eqz p0, :cond_2

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/RadioEpoxyController;->restartMotion()V

    .line 28
    .line 29
    .line 30
    :cond_2
    return-void
.end method

.method public final onNewIntent(Landroid/content/Intent;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onNewIntent(Landroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p0, p1}, Lcom/apple/android/music/radio2/w;->z1(Landroid/os/Bundle;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public final onPause()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/o;->onPause()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/w;->y1()Lcom/apple/android/music/radio2/RadioViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object p0, p0, Lcom/apple/android/music/radio2/w;->h:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 9
    .line 10
    invoke-virtual {v0, p0}, Lcom/apple/android/music/radio2/RadioViewModel;->onSaveInstanceState(Lcom/apple/android/music/radio2/RadioEpoxyController;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/apple/android/music/radio2/w;->M:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/w;->A1()V

    .line 9
    .line 10
    .line 11
    :cond_0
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
    iget-object p0, p0, Lcom/apple/android/music/radio2/w;->h:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/r;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final onStart()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/a;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/radio2/w;->h:Lcom/apple/android/music/radio2/RadioEpoxyController;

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
    invoke-virtual {v0, v1}, Lcom/apple/android/music/radio2/RadioEpoxyController;->setImpressionLogger(LN8/d;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/w;->reload()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    new-instance v1, Landroid/content/IntentFilter;

    .line 25
    .line 26
    const-string v2, "android.intent.action.TIME_TICK"

    .line 27
    .line 28
    invoke-direct {v1, v2}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object p0, p0, Lcom/apple/android/music/radio2/w;->T:Lcom/apple/android/music/radio2/w$c;

    .line 32
    .line 33
    invoke-virtual {v0, p0, v1}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 34
    .line 35
    .line 36
    :cond_1
    return-void
.end method

.method public final onStop()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onStop()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/radio2/w;->T:Lcom/apple/android/music/radio2/w$c;

    .line 11
    .line 12
    invoke-virtual {v0, p0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 13
    .line 14
    .line 15
    :cond_0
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
    invoke-virtual {p1}, LI7/b;->c()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1}, LI7/b;->a()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/w;->reload()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/w;->A1()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/w;->P()V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    invoke-virtual {p1}, LI7/b;->d()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_2

    .line 33
    .line 34
    invoke-virtual {p1}, LI7/b;->a()Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    if-nez p1, :cond_1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    return-void

    .line 42
    :cond_2
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/w;->reload()V

    .line 43
    .line 44
    .line 45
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
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->initLoadContent()Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    iget-object p1, p0, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->d:Ljava/util/LinkedHashSet;

    .line 16
    .line 17
    invoke-interface {p1}, Ljava/util/Set;->isEmpty()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    invoke-virtual {p0, p1}, Lcom/apple/android/music/radio2/w;->showLoader(Z)V

    .line 25
    .line 26
    .line 27
    new-instance p1, LO4/C;

    .line 28
    .line 29
    const/4 p2, 0x3

    .line 30
    invoke-direct {p1, p0, p2}, LO4/C;-><init>(Ljava/lang/Object;I)V

    .line 31
    .line 32
    .line 33
    const/4 p2, 0x0

    .line 34
    invoke-virtual {p0, p2, p1}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->s1(Lcom/apple/android/music/storeapi/model/BagConfig;Loi/a;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->pageUrl:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onPageContentReady(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public final reload()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->removeErrorPage()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->initLoadContent()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->d:Ljava/util/LinkedHashSet;

    .line 11
    .line 12
    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    invoke-virtual {p0, v0}, Lcom/apple/android/music/radio2/w;->showLoader(Z)V

    .line 20
    .line 21
    .line 22
    new-instance v0, LO4/C;

    .line 23
    .line 24
    const/4 v1, 0x3

    .line 25
    invoke-direct {v0, p0, v1}, LO4/C;-><init>(Ljava/lang/Object;I)V

    .line 26
    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    invoke-virtual {p0, v1, v0}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->s1(Lcom/apple/android/music/storeapi/model/BagConfig;Loi/a;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method

.method public final showLoader(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/radio2/w;->h:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget v0, v0, Lcom/airbnb/epoxy/s;->l:I

    .line 14
    .line 15
    if-lez v0, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-super {p0, p1}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->showLoader(Z)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final u1()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/w;->x1()Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-virtual {p0, v0}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->reload(Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final x1()Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/radio2/w;->k:Landroidx/lifecycle/d0;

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

.method public final y1()Lcom/apple/android/music/radio2/RadioViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/radio2/w;->j:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/radio2/RadioViewModel;

    .line 8
    .line 9
    return-object p0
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
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/w;->y1()Lcom/apple/android/music/radio2/RadioViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getBannerLiveResult()Landroidx/lifecycle/H;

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

.method public final z1(Landroid/os/Bundle;)V
    .locals 9

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-virtual {p1}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const-string v0, "intent_key_play_content_url"

    .line 33
    .line 34
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    const-string v2, "intent_key_is_url_from_user_tap"

    .line 39
    .line 40
    const/4 v3, 0x0

    .line 41
    invoke-virtual {p1, v2, v3}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    const-string v5, "requireContext(...)"

    .line 46
    .line 47
    const/4 v6, -0x1

    .line 48
    const-string v7, "page_code"

    .line 49
    .line 50
    if-eqz v4, :cond_4

    .line 51
    .line 52
    invoke-virtual {p1, v7, v6}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    const/16 v8, 0x39

    .line 57
    .line 58
    if-eq v4, v8, :cond_3

    .line 59
    .line 60
    const/16 v8, 0x3a

    .line 61
    .line 62
    if-eq v4, v8, :cond_2

    .line 63
    .line 64
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    invoke-static {p0, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-static {p0, v1}, Lcom/apple/android/music/player/L0;->J(Landroid/content/Context;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/w;->y1()Lcom/apple/android/music/radio2/RadioViewModel;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    invoke-virtual {p0, v1}, Lcom/apple/android/music/radio2/RadioViewModel;->getGenreStationId(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/w;->y1()Lcom/apple/android/music/radio2/RadioViewModel;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    invoke-virtual {p0, v1}, Lcom/apple/android/music/radio2/RadioViewModel;->getPersonalStationItem(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    invoke-static {p0, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    invoke-static {p0, v1}, Lcom/apple/android/music/player/L0;->J(Landroid/content/Context;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    :goto_1
    invoke-virtual {p1, v2, v3}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p1, v7, v6}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 105
    .line 106
    .line 107
    const/4 p0, 0x0

    .line 108
    invoke-virtual {p1, v0, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    return-void
.end method
