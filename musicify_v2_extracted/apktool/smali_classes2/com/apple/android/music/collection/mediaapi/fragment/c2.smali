.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/c2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroidx/fragment/app/o;


# direct methods
.method public synthetic constructor <init>(Landroidx/fragment/app/o;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/c2;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/c2;->b:Landroidx/fragment/app/o;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onChanged(Ljava/lang/Object;)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/c2;->b:Landroidx/fragment/app/o;

    .line 4
    .line 5
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/c2;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast p1, Lcom/apple/android/music/common/T0;

    .line 11
    .line 12
    sget p0, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->f:I

    .line 13
    .line 14
    check-cast v2, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;

    .line 15
    .line 16
    const/4 p0, 0x0

    .line 17
    invoke-virtual {v2, p0}, Lcom/apple/android/music/common/fragment/a;->showLoader(Z)V

    .line 18
    .line 19
    .line 20
    iget-object v3, p1, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    .line 21
    .line 22
    if-nez v3, :cond_0

    .line 23
    .line 24
    const/4 v3, -0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    sget-object v4, Lcom/apple/android/music/room/BaseMediaApiRoomFragment$a;->a:[I

    .line 27
    .line 28
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    aget v3, v4, v3

    .line 33
    .line 34
    :goto_0
    if-eq v3, v1, :cond_4

    .line 35
    .line 36
    const/4 v0, 0x2

    .line 37
    if-eq v3, v0, :cond_3

    .line 38
    .line 39
    const/4 v0, 0x3

    .line 40
    if-eq v3, v0, :cond_2

    .line 41
    .line 42
    const/4 p0, 0x4

    .line 43
    if-eq v3, p0, :cond_1

    .line 44
    .line 45
    iget-object p0, p1, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    .line 46
    .line 47
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    invoke-virtual {v2, v1}, Lcom/apple/android/music/common/fragment/a;->showResponseErrorPage(Z)V

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_2
    invoke-virtual {v2, p0}, Lcom/apple/android/music/common/fragment/a;->showResponseErrorPage(Z)V

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_3
    invoke-virtual {v2}, Lcom/apple/android/music/common/fragment/a;->showNetworkErrorPage()V

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_4
    invoke-virtual {v2}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->t1()Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-virtual {p0}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->getSocialBadgingLiveResult()Landroidx/lifecycle/H;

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
    if-eqz p0, :cond_5

    .line 78
    .line 79
    iget-object p0, p0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 80
    .line 81
    move-object v0, p0

    .line 82
    check-cast v0, Ljava/util/Map;

    .line 83
    .line 84
    :cond_5
    iget-object p0, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 85
    .line 86
    invoke-virtual {v2, p0, v0}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->z1(Ljava/lang/Object;Ljava/util/Map;)V

    .line 87
    .line 88
    .line 89
    :goto_1
    return-void

    .line 90
    :pswitch_0
    check-cast p1, Ljava/lang/Integer;

    .line 91
    .line 92
    check-cast v2, Lcom/apple/android/music/commerce/fragments/OffersFragment;

    .line 93
    .line 94
    iget-object p0, v2, Lcom/apple/android/music/commerce/fragments/OffersFragment;->f:Ljava/lang/String;

    .line 95
    .line 96
    if-nez p1, :cond_6

    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_6
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 100
    .line 101
    .line 102
    move-result p0

    .line 103
    if-nez p0, :cond_7

    .line 104
    .line 105
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->n1()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    invoke-virtual {p0, v1}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->setPurchaseSuccessful(Z)V

    .line 110
    .line 111
    .line 112
    :cond_7
    :goto_2
    return-void

    .line 113
    :pswitch_1
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 114
    .line 115
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->x:Ljava/util/HashMap;

    .line 116
    .line 117
    const-string p0, "userPlaylists"

    .line 118
    .line 119
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;

    .line 123
    .line 124
    iget-object p0, v2, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->k:Lcom/apple/android/medialibrary/results/l;

    .line 125
    .line 126
    if-eqz p0, :cond_8

    .line 127
    .line 128
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 129
    .line 130
    .line 131
    :cond_8
    iput-object p1, v2, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->k:Lcom/apple/android/medialibrary/results/l;

    .line 132
    .line 133
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->s1()Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->getSuggestedPlaylistResultLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    check-cast p0, Ljava/util/List;

    .line 146
    .line 147
    if-eqz p0, :cond_9

    .line 148
    .line 149
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->s1()Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->getLibraryUserPlaylistWithAddToPlaylistItem()Landroidx/lifecycle/H;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    invoke-virtual {v1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    check-cast v1, Ljava/util/Set;

    .line 162
    .line 163
    iget-object v2, v2, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->b:Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;

    .line 164
    .line 165
    if-eqz v2, :cond_9

    .line 166
    .line 167
    invoke-virtual {v2, p0, p1, v0, v1}, Lcom/airbnb/epoxy/Typed4EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 168
    .line 169
    .line 170
    :cond_9
    return-void

    .line 171
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
