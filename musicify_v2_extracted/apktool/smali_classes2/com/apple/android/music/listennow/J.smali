.class public final synthetic Lcom/apple/android/music/listennow/J;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/listennow/ListenNowFragment;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/listennow/ListenNowFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/J;->a:Lcom/apple/android/music/listennow/ListenNowFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onChanged(Ljava/lang/Object;)V
    .locals 10

    .line 1
    check-cast p1, Lcom/apple/android/music/common/T0;

    .line 2
    .line 3
    sget-object v0, Lcom/apple/android/music/listennow/ListenNowFragment;->d0:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 4
    .line 5
    const-string v0, "inflectionResult"

    .line 6
    .line 7
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p1, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    const/4 v1, -0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sget-object v1, Lcom/apple/android/music/listennow/ListenNowFragment$b;->a:[I

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    aget v1, v1, v2

    .line 23
    .line 24
    :goto_0
    const/4 v2, 0x1

    .line 25
    if-ne v1, v2, :cond_5

    .line 26
    .line 27
    iget-object v3, p0, Lcom/apple/android/music/listennow/J;->a:Lcom/apple/android/music/listennow/ListenNowFragment;

    .line 28
    .line 29
    invoke-virtual {v3}, Lcom/apple/android/music/listennow/ListenNowFragment;->D1()Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getRecommendationsLiveResult()Landroidx/lifecycle/H;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    check-cast p0, Lcom/apple/android/music/common/T0;

    .line 42
    .line 43
    if-eqz p0, :cond_4

    .line 44
    .line 45
    iget-object p0, p0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 46
    .line 47
    move-object v4, p0

    .line 48
    check-cast v4, Ljava/util/List;

    .line 49
    .line 50
    invoke-virtual {v3}, Lcom/apple/android/music/listennow/ListenNowFragment;->D1()Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getUserSocialProfileLiveResult()Landroidx/lifecycle/H;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    check-cast p0, Lcom/apple/android/music/common/T0;

    .line 63
    .line 64
    const/4 v0, 0x0

    .line 65
    if-eqz p0, :cond_1

    .line 66
    .line 67
    iget-object p0, p0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast p0, Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 70
    .line 71
    move-object v5, p0

    .line 72
    goto :goto_1

    .line 73
    :cond_1
    move-object v5, v0

    .line 74
    :goto_1
    invoke-virtual {v3}, Lcom/apple/android/music/listennow/ListenNowFragment;->B1()Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    invoke-virtual {p0}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->getSocialBadgingLiveResult()Landroidx/lifecycle/H;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    check-cast p0, Lcom/apple/android/music/common/T0;

    .line 87
    .line 88
    if-eqz p0, :cond_2

    .line 89
    .line 90
    iget-object p0, p0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast p0, Ljava/util/Map;

    .line 93
    .line 94
    move-object v6, p0

    .line 95
    goto :goto_2

    .line 96
    :cond_2
    move-object v6, v0

    .line 97
    :goto_2
    iget-object p0, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 98
    .line 99
    move-object v7, p0

    .line 100
    check-cast v7, Ljava/util/Map;

    .line 101
    .line 102
    sget-object p0, LQ7/n;->a:LQ7/n$a;

    .line 103
    .line 104
    invoke-virtual {v3}, Lcom/apple/android/music/listennow/ListenNowFragment;->D1()Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-virtual {p1}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getUpsellBannerLiveResult()Landroidx/lifecycle/H;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    check-cast p1, Lcom/apple/android/music/common/T0;

    .line 117
    .line 118
    if-eqz p1, :cond_3

    .line 119
    .line 120
    iget-object p1, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 121
    .line 122
    move-object v0, p1

    .line 123
    check-cast v0, LR7/a;

    .line 124
    .line 125
    :cond_3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 126
    .line 127
    .line 128
    invoke-static {v0}, LQ7/n$a;->e(Lcom/apple/android/music/common/w0;)Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 129
    .line 130
    .line 131
    move-result-object v8

    .line 132
    invoke-virtual {v3}, Lcom/apple/android/music/listennow/ListenNowFragment;->A1()Lcom/apple/android/music/listennow/b;

    .line 133
    .line 134
    .line 135
    move-result-object v9

    .line 136
    invoke-virtual/range {v3 .. v9}, Lcom/apple/android/music/listennow/ListenNowFragment;->F1(Ljava/util/List;Lcom/apple/android/music/mediaapi/models/SocialProfile;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/model/BaseCollectionItemView;Lcom/apple/android/music/listennow/b;)V

    .line 137
    .line 138
    .line 139
    :cond_4
    return-void

    .line 140
    :cond_5
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    return-void
.end method
