.class public final synthetic LX8/u;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/apple/android/music/common/BaseActivityFragment;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V
    .locals 0

    .line 1
    iput p2, p0, LX8/u;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LX8/u;->b:Lcom/apple/android/music/common/BaseActivityFragment;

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
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, LX8/u;->b:Lcom/apple/android/music/common/BaseActivityFragment;

    .line 3
    .line 4
    iget p0, p0, LX8/u;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast p1, Ljava/lang/Boolean;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$a;

    .line 15
    .line 16
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 17
    .line 18
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    new-instance p1, LSb/h5;

    .line 25
    .line 26
    invoke-direct {p1, v1, v0}, LSb/h5;-><init>(Ljava/lang/Object;I)V

    .line 27
    .line 28
    .line 29
    const-wide/16 v0, 0x2bc

    .line 30
    .line 31
    invoke-virtual {p0, p1, v0, v1}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void

    .line 35
    :pswitch_0
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;

    .line 36
    .line 37
    check-cast p1, Ljava/util/List;

    .line 38
    .line 39
    invoke-static {v1, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;->t1(Lcom/apple/android/music/collection/mediaapi/fragment/AddMusicPickerSheetFragment;Ljava/util/List;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :pswitch_1
    check-cast p1, Ljava/lang/Boolean;

    .line 44
    .line 45
    sget p0, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->k:I

    .line 46
    .line 47
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    check-cast v1, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;

    .line 55
    .line 56
    invoke-virtual {v1, p0}, Lcom/apple/android/music/common/fragment/a;->showLoader(Z)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :pswitch_2
    check-cast p1, Lcom/apple/android/music/common/T0;

    .line 61
    .line 62
    sget p0, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->j:I

    .line 63
    .line 64
    const-string p0, "groupingsResult"

    .line 65
    .line 66
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    check-cast v1, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;

    .line 70
    .line 71
    const/4 p0, 0x0

    .line 72
    invoke-virtual {v1, p0}, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->showLoader(Z)V

    .line 73
    .line 74
    .line 75
    iget-object v2, p1, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    .line 76
    .line 77
    if-nez v2, :cond_1

    .line 78
    .line 79
    const/4 v2, -0x1

    .line 80
    goto :goto_0

    .line 81
    :cond_1
    sget-object v3, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment$a;->a:[I

    .line 82
    .line 83
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    aget v2, v3, v2

    .line 88
    .line 89
    :goto_0
    if-eq v2, v0, :cond_6

    .line 90
    .line 91
    const/4 p1, 0x2

    .line 92
    if-eq v2, p1, :cond_5

    .line 93
    .line 94
    const/4 p1, 0x3

    .line 95
    if-eq v2, p1, :cond_4

    .line 96
    .line 97
    const/4 p0, 0x4

    .line 98
    if-eq v2, p0, :cond_2

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_2
    invoke-virtual {v1}, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->s1()Z

    .line 102
    .line 103
    .line 104
    move-result p0

    .line 105
    if-nez p0, :cond_3

    .line 106
    .line 107
    invoke-virtual {v1, v0}, Lcom/apple/android/music/common/fragment/a;->showResponseErrorPage(Z)V

    .line 108
    .line 109
    .line 110
    goto :goto_2

    .line 111
    :cond_3
    invoke-static {}, LC3/k;->e()V

    .line 112
    .line 113
    .line 114
    goto :goto_2

    .line 115
    :cond_4
    invoke-virtual {v1}, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->s1()Z

    .line 116
    .line 117
    .line 118
    move-result p1

    .line 119
    if-nez p1, :cond_3

    .line 120
    .line 121
    invoke-virtual {v1, p0}, Lcom/apple/android/music/common/fragment/a;->showResponseErrorPage(Z)V

    .line 122
    .line 123
    .line 124
    goto :goto_2

    .line 125
    :cond_5
    invoke-virtual {v1}, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->s1()Z

    .line 126
    .line 127
    .line 128
    move-result p0

    .line 129
    if-nez p0, :cond_3

    .line 130
    .line 131
    invoke-virtual {v1}, Lcom/apple/android/music/common/fragment/a;->showNetworkErrorPage()V

    .line 132
    .line 133
    .line 134
    goto :goto_2

    .line 135
    :cond_6
    invoke-virtual {v1}, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->r1()Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    invoke-virtual {p0}, Lcom/apple/android/music/groupings/EditorialGroupingPageViewModel;->getExtrasLiveResult()Landroidx/lifecycle/H;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    check-cast p0, LX8/o0;

    .line 148
    .line 149
    iget-object p1, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 150
    .line 151
    check-cast p1, Ljava/util/List;

    .line 152
    .line 153
    iget-object v0, v1, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->e:Landroidx/lifecycle/d0;

    .line 154
    .line 155
    invoke-virtual {v0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    check-cast v0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;

    .line 160
    .line 161
    invoke-virtual {v0}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->getSocialBadgingLiveResult()Landroidx/lifecycle/H;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    check-cast v0, Lcom/apple/android/music/common/T0;

    .line 170
    .line 171
    const/4 v2, 0x0

    .line 172
    if-eqz v0, :cond_7

    .line 173
    .line 174
    iget-object v0, v0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 175
    .line 176
    check-cast v0, Ljava/util/Map;

    .line 177
    .line 178
    goto :goto_1

    .line 179
    :cond_7
    move-object v0, v2

    .line 180
    :goto_1
    invoke-virtual {v1}, Lcom/apple/android/music/common/fragment/a;->removeErrorPage()V

    .line 181
    .line 182
    .line 183
    iget-object v3, v1, Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;->c:Lcom/apple/android/music/groupings/EditorialGroupingEpoxyController;

    .line 184
    .line 185
    if-eqz v3, :cond_8

    .line 186
    .line 187
    invoke-virtual {v3, v2, p1, p0, v0}, Lcom/airbnb/epoxy/Typed4EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    :cond_8
    iget-object p0, v1, Lcom/apple/android/music/common/BaseActivityFragment;->pageUrl:Ljava/lang/String;

    .line 191
    .line 192
    invoke-virtual {v1, p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onPageContentReady(Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    :goto_2
    return-void

    .line 196
    nop

    .line 197
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
