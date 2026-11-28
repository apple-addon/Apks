.class public final synthetic Lcom/apple/android/music/listennow/H;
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
    iput-object p1, p0, Lcom/apple/android/music/listennow/H;->a:Lcom/apple/android/music/listennow/ListenNowFragment;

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
    const-string v0, "bannerResult"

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
    iget-object v3, p0, Lcom/apple/android/music/listennow/H;->a:Lcom/apple/android/music/listennow/ListenNowFragment;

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
    sget-object v0, LQ7/n;->a:LQ7/n$a;

    .line 46
    .line 47
    iget-object p1, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast p1, Lcom/apple/android/music/common/w0;

    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    invoke-static {p1}, LQ7/n$a;->e(Lcom/apple/android/music/common/w0;)Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 55
    .line 56
    .line 57
    move-result-object v8

    .line 58
    iget-object p0, p0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 59
    .line 60
    move-object v4, p0

    .line 61
    check-cast v4, Ljava/util/List;

    .line 62
    .line 63
    invoke-virtual {v3}, Lcom/apple/android/music/listennow/ListenNowFragment;->D1()Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getUserSocialProfileLiveResult()Landroidx/lifecycle/H;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    check-cast p0, Lcom/apple/android/music/common/T0;

    .line 76
    .line 77
    const/4 p1, 0x0

    .line 78
    if-eqz p0, :cond_1

    .line 79
    .line 80
    iget-object p0, p0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast p0, Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 83
    .line 84
    move-object v5, p0

    .line 85
    goto :goto_1

    .line 86
    :cond_1
    move-object v5, p1

    .line 87
    :goto_1
    invoke-virtual {v3}, Lcom/apple/android/music/listennow/ListenNowFragment;->B1()Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    invoke-virtual {p0}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->getSocialBadgingLiveResult()Landroidx/lifecycle/H;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    check-cast p0, Lcom/apple/android/music/common/T0;

    .line 100
    .line 101
    if-eqz p0, :cond_2

    .line 102
    .line 103
    iget-object p0, p0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast p0, Ljava/util/Map;

    .line 106
    .line 107
    move-object v6, p0

    .line 108
    goto :goto_2

    .line 109
    :cond_2
    move-object v6, p1

    .line 110
    :goto_2
    invoke-virtual {v3}, Lcom/apple/android/music/listennow/ListenNowFragment;->D1()Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getLiveEventInflectionPointsLiveResult()Landroidx/lifecycle/H;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    check-cast p0, Lcom/apple/android/music/common/T0;

    .line 123
    .line 124
    if-eqz p0, :cond_3

    .line 125
    .line 126
    iget-object p0, p0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 127
    .line 128
    move-object p1, p0

    .line 129
    check-cast p1, Ljava/util/Map;

    .line 130
    .line 131
    :cond_3
    move-object v7, p1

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
    if-eqz v8, :cond_4

    .line 140
    .line 141
    iget-object p0, v3, Lcom/apple/android/music/listennow/ListenNowFragment;->y:Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 142
    .line 143
    if-eqz p0, :cond_4

    .line 144
    .line 145
    new-instance p1, Lcom/apple/android/music/listennow/ListenNowFragment$e;

    .line 146
    .line 147
    invoke-direct {p1, v3}, Lcom/apple/android/music/listennow/ListenNowFragment$e;-><init>(Lcom/apple/android/music/listennow/ListenNowFragment;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/r;->addModelBuildListener(Lcom/airbnb/epoxy/c0;)V

    .line 151
    .line 152
    .line 153
    :cond_4
    return-void

    .line 154
    :cond_5
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    return-void
.end method
