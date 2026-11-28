.class public final synthetic Lcom/apple/android/music/library3/h;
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
    iput p2, p0, Lcom/apple/android/music/library3/h;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/library3/h;->b:Lcom/apple/android/music/common/BaseActivityFragment;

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
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library3/h;->b:Lcom/apple/android/music/common/BaseActivityFragment;

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/library3/h;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast p1, Lcom/apple/android/music/common/T0;

    .line 9
    .line 10
    sget-object p0, Lcom/apple/android/music/listennow/ListenNowFragment;->d0:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 11
    .line 12
    const-string p0, "badgingResult"

    .line 13
    .line 14
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-object p0, p1, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    .line 18
    .line 19
    if-nez p0, :cond_0

    .line 20
    .line 21
    const/4 v1, -0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    sget-object v1, Lcom/apple/android/music/listennow/ListenNowFragment$b;->a:[I

    .line 24
    .line 25
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    aget v1, v1, v2

    .line 30
    .line 31
    :goto_0
    const/4 v2, 0x1

    .line 32
    if-ne v1, v2, :cond_4

    .line 33
    .line 34
    move-object v3, v0

    .line 35
    check-cast v3, Lcom/apple/android/music/listennow/ListenNowFragment;

    .line 36
    .line 37
    invoke-virtual {v3}, Lcom/apple/android/music/listennow/ListenNowFragment;->D1()Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getRecommendationsLiveResult()Landroidx/lifecycle/H;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    check-cast p0, Lcom/apple/android/music/common/T0;

    .line 50
    .line 51
    if-eqz p0, :cond_5

    .line 52
    .line 53
    iget-object p0, p0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 54
    .line 55
    move-object v4, p0

    .line 56
    check-cast v4, Ljava/util/List;

    .line 57
    .line 58
    invoke-virtual {v3}, Lcom/apple/android/music/listennow/ListenNowFragment;->D1()Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getUserSocialProfileLiveResult()Landroidx/lifecycle/H;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    check-cast p0, Lcom/apple/android/music/common/T0;

    .line 71
    .line 72
    const/4 v0, 0x0

    .line 73
    if-eqz p0, :cond_1

    .line 74
    .line 75
    iget-object p0, p0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast p0, Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 78
    .line 79
    move-object v5, p0

    .line 80
    goto :goto_1

    .line 81
    :cond_1
    move-object v5, v0

    .line 82
    :goto_1
    iget-object p0, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 83
    .line 84
    move-object v6, p0

    .line 85
    check-cast v6, Ljava/util/Map;

    .line 86
    .line 87
    invoke-virtual {v3}, Lcom/apple/android/music/listennow/ListenNowFragment;->D1()Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getLiveEventInflectionPointsLiveResult()Landroidx/lifecycle/H;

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
    move-object v7, p0

    .line 108
    goto :goto_2

    .line 109
    :cond_2
    move-object v7, v0

    .line 110
    :goto_2
    sget-object p0, LQ7/n;->a:LQ7/n$a;

    .line 111
    .line 112
    invoke-virtual {v3}, Lcom/apple/android/music/listennow/ListenNowFragment;->D1()Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    invoke-virtual {p1}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getUpsellBannerLiveResult()Landroidx/lifecycle/H;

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
    if-eqz p1, :cond_3

    .line 127
    .line 128
    iget-object p1, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 129
    .line 130
    move-object v0, p1

    .line 131
    check-cast v0, LR7/a;

    .line 132
    .line 133
    :cond_3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 134
    .line 135
    .line 136
    invoke-static {v0}, LQ7/n$a;->e(Lcom/apple/android/music/common/w0;)Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 137
    .line 138
    .line 139
    move-result-object v8

    .line 140
    invoke-virtual {v3}, Lcom/apple/android/music/listennow/ListenNowFragment;->A1()Lcom/apple/android/music/listennow/b;

    .line 141
    .line 142
    .line 143
    move-result-object v9

    .line 144
    invoke-virtual/range {v3 .. v9}, Lcom/apple/android/music/listennow/ListenNowFragment;->F1(Ljava/util/List;Lcom/apple/android/music/mediaapi/models/SocialProfile;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/model/BaseCollectionItemView;Lcom/apple/android/music/listennow/b;)V

    .line 145
    .line 146
    .line 147
    goto :goto_3

    .line 148
    :cond_4
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    :cond_5
    :goto_3
    return-void

    .line 152
    :pswitch_0
    check-cast p1, Lcom/apple/android/music/library/model/LibraryState;

    .line 153
    .line 154
    sget p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 155
    .line 156
    const-string p0, "newState"

    .line 157
    .line 158
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    sget-object p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$l;->a:[I

    .line 162
    .line 163
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 164
    .line 165
    .line 166
    move-result v1

    .line 167
    aget p0, p0, v1

    .line 168
    .line 169
    check-cast v0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 170
    .line 171
    const-string v1, "Refresh loading spinner is explicitly dismissed; cancel the Library page refresh wait task."

    .line 172
    .line 173
    const/4 v2, 0x0

    .line 174
    packed-switch p0, :pswitch_data_1

    .line 175
    .line 176
    .line 177
    new-instance p0, Lai/n;

    .line 178
    .line 179
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 180
    .line 181
    .line 182
    throw p0

    .line 183
    :pswitch_1
    invoke-virtual {v0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 184
    .line 185
    .line 186
    move-result-object p0

    .line 187
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getLibraryRefreshingState()LQj/x0;

    .line 188
    .line 189
    .line 190
    move-result-object p0

    .line 191
    invoke-interface {p0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object p0

    .line 195
    check-cast p0, Ljava/lang/Boolean;

    .line 196
    .line 197
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 198
    .line 199
    .line 200
    move-result p0

    .line 201
    if-eqz p0, :cond_8

    .line 202
    .line 203
    iget-object p0, v0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->y:LNj/J0;

    .line 204
    .line 205
    if-eqz p0, :cond_6

    .line 206
    .line 207
    new-instance p1, Ljava/util/concurrent/CancellationException;

    .line 208
    .line 209
    invoke-direct {p1, v1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {p0, p1}, LNj/x0;->Q(Ljava/util/concurrent/CancellationException;)V

    .line 213
    .line 214
    .line 215
    :cond_6
    invoke-virtual {v0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 216
    .line 217
    .line 218
    move-result-object p0

    .line 219
    invoke-virtual {p0, v2}, Lcom/apple/android/music/library2/LibraryViewModel;->updatePullToRefreshState(Z)V

    .line 220
    .line 221
    .line 222
    goto :goto_4

    .line 223
    :pswitch_2
    invoke-interface {v0, v2}, Lcom/apple/android/music/library2/J;->l(Z)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 227
    .line 228
    .line 229
    move-result-object p0

    .line 230
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getLibraryRefreshingState()LQj/x0;

    .line 231
    .line 232
    .line 233
    move-result-object p0

    .line 234
    invoke-interface {p0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object p0

    .line 238
    check-cast p0, Ljava/lang/Boolean;

    .line 239
    .line 240
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 241
    .line 242
    .line 243
    move-result p0

    .line 244
    if-eqz p0, :cond_8

    .line 245
    .line 246
    sget-object p0, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 247
    .line 248
    if-ne p1, p0, :cond_8

    .line 249
    .line 250
    iget-object p0, v0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->y:LNj/J0;

    .line 251
    .line 252
    if-eqz p0, :cond_7

    .line 253
    .line 254
    new-instance p1, Ljava/util/concurrent/CancellationException;

    .line 255
    .line 256
    invoke-direct {p1, v1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    invoke-virtual {p0, p1}, LNj/x0;->Q(Ljava/util/concurrent/CancellationException;)V

    .line 260
    .line 261
    .line 262
    :cond_7
    invoke-virtual {v0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 263
    .line 264
    .line 265
    move-result-object p0

    .line 266
    invoke-virtual {p0, v2}, Lcom/apple/android/music/library2/LibraryViewModel;->updatePullToRefreshState(Z)V

    .line 267
    .line 268
    .line 269
    :cond_8
    :goto_4
    return-void

    .line 270
    nop

    .line 271
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch

    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch
.end method
