.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/E1;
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
    iput p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/E1;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/E1;->b:Lcom/apple/android/music/common/BaseActivityFragment;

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
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/E1;->b:Lcom/apple/android/music/common/BaseActivityFragment;

    .line 4
    .line 5
    const/4 v3, 0x1

    .line 6
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/E1;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast p1, Lcom/apple/android/music/common/T0;

    .line 12
    .line 13
    sget-object p0, Lcom/apple/android/music/listennow/ListenNowFragment;->d0:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 14
    .line 15
    const-string p0, "refreshResult"

    .line 16
    .line 17
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iget-object p0, p1, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    .line 21
    .line 22
    if-nez p0, :cond_0

    .line 23
    .line 24
    const/4 v4, -0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    sget-object v4, Lcom/apple/android/music/listennow/ListenNowFragment$b;->a:[I

    .line 27
    .line 28
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 29
    .line 30
    .line 31
    move-result v5

    .line 32
    aget v4, v4, v5

    .line 33
    .line 34
    :goto_0
    if-ne v4, v3, :cond_6

    .line 35
    .line 36
    iget-object p0, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p0, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 39
    .line 40
    if-eqz p0, :cond_7

    .line 41
    .line 42
    move-object v4, v2

    .line 43
    check-cast v4, Lcom/apple/android/music/listennow/ListenNowFragment;

    .line 44
    .line 45
    invoke-virtual {v4}, Lcom/apple/android/music/listennow/ListenNowFragment;->D1()Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p1}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getRecommendationsLiveResult()Landroidx/lifecycle/H;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    check-cast p1, Lcom/apple/android/music/common/T0;

    .line 58
    .line 59
    if-eqz p1, :cond_7

    .line 60
    .line 61
    iget-object p1, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 62
    .line 63
    move-object v5, p1

    .line 64
    check-cast v5, Ljava/util/List;

    .line 65
    .line 66
    if-eqz v5, :cond_7

    .line 67
    .line 68
    move-object p1, v5

    .line 69
    check-cast p1, Ljava/util/Collection;

    .line 70
    .line 71
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    :goto_1
    if-ge v1, p1, :cond_7

    .line 76
    .line 77
    invoke-interface {v5, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    check-cast v2, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 82
    .line 83
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    if-eqz v2, :cond_5

    .line 88
    .line 89
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v6

    .line 93
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v2

    .line 97
    if-ne v2, v3, :cond_5

    .line 98
    .line 99
    invoke-interface {v5, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    invoke-interface {v5, v1, p0}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v4}, Lcom/apple/android/music/listennow/ListenNowFragment;->D1()Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getUserSocialProfileLiveResult()Landroidx/lifecycle/H;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    check-cast p0, Lcom/apple/android/music/common/T0;

    .line 125
    .line 126
    if-eqz p0, :cond_1

    .line 127
    .line 128
    iget-object p0, p0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 129
    .line 130
    check-cast p0, Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 131
    .line 132
    move-object v6, p0

    .line 133
    goto :goto_2

    .line 134
    :cond_1
    move-object v6, v0

    .line 135
    :goto_2
    invoke-virtual {v4}, Lcom/apple/android/music/listennow/ListenNowFragment;->B1()Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    invoke-virtual {p0}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->getSocialBadgingLiveResult()Landroidx/lifecycle/H;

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
    check-cast p0, Lcom/apple/android/music/common/T0;

    .line 148
    .line 149
    if-eqz p0, :cond_2

    .line 150
    .line 151
    iget-object p0, p0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 152
    .line 153
    check-cast p0, Ljava/util/Map;

    .line 154
    .line 155
    move-object v7, p0

    .line 156
    goto :goto_3

    .line 157
    :cond_2
    move-object v7, v0

    .line 158
    :goto_3
    invoke-virtual {v4}, Lcom/apple/android/music/listennow/ListenNowFragment;->D1()Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getLiveEventInflectionPointsLiveResult()Landroidx/lifecycle/H;

    .line 163
    .line 164
    .line 165
    move-result-object p0

    .line 166
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    check-cast p0, Lcom/apple/android/music/common/T0;

    .line 171
    .line 172
    if-eqz p0, :cond_3

    .line 173
    .line 174
    iget-object p0, p0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 175
    .line 176
    check-cast p0, Ljava/util/Map;

    .line 177
    .line 178
    move-object v8, p0

    .line 179
    goto :goto_4

    .line 180
    :cond_3
    move-object v8, v0

    .line 181
    :goto_4
    sget-object p0, LQ7/n;->a:LQ7/n$a;

    .line 182
    .line 183
    invoke-virtual {v4}, Lcom/apple/android/music/listennow/ListenNowFragment;->D1()Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    invoke-virtual {p1}, Lcom/apple/android/music/listennow/ListenNowViewModel;->getUpsellBannerLiveResult()Landroidx/lifecycle/H;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object p1

    .line 195
    check-cast p1, Lcom/apple/android/music/common/T0;

    .line 196
    .line 197
    if-eqz p1, :cond_4

    .line 198
    .line 199
    iget-object p1, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 200
    .line 201
    move-object v0, p1

    .line 202
    check-cast v0, LR7/a;

    .line 203
    .line 204
    :cond_4
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 205
    .line 206
    .line 207
    invoke-static {v0}, LQ7/n$a;->e(Lcom/apple/android/music/common/w0;)Lcom/apple/android/music/model/BaseCollectionItemView;

    .line 208
    .line 209
    .line 210
    move-result-object v9

    .line 211
    invoke-virtual {v4}, Lcom/apple/android/music/listennow/ListenNowFragment;->A1()Lcom/apple/android/music/listennow/b;

    .line 212
    .line 213
    .line 214
    move-result-object v10

    .line 215
    invoke-virtual/range {v4 .. v10}, Lcom/apple/android/music/listennow/ListenNowFragment;->F1(Ljava/util/List;Lcom/apple/android/music/mediaapi/models/SocialProfile;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/model/BaseCollectionItemView;Lcom/apple/android/music/listennow/b;)V

    .line 216
    .line 217
    .line 218
    goto :goto_5

    .line 219
    :cond_5
    add-int/2addr v1, v3

    .line 220
    goto/16 :goto_1

    .line 221
    .line 222
    :cond_6
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    :cond_7
    :goto_5
    return-void

    .line 226
    :pswitch_0
    check-cast p1, Ljava/lang/Boolean;

    .line 227
    .line 228
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 229
    .line 230
    .line 231
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 232
    .line 233
    iget-boolean p0, v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->k:Z

    .line 234
    .line 235
    if-nez p0, :cond_8

    .line 236
    .line 237
    goto :goto_6

    .line 238
    :cond_8
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->z1()Lm7/f;

    .line 239
    .line 240
    .line 241
    move-result-object p0

    .line 242
    invoke-virtual {v2, p0, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->v1(Lm7/f;Z)V

    .line 243
    .line 244
    .line 245
    iget-object p0, v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 246
    .line 247
    const-string p1, "playlistPageController"

    .line 248
    .line 249
    if-eqz p0, :cond_a

    .line 250
    .line 251
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->clearCachedHeader()V

    .line 252
    .line 253
    .line 254
    iget-object p0, v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 255
    .line 256
    if-eqz p0, :cond_9

    .line 257
    .line 258
    invoke-virtual {p0}, Lcom/airbnb/epoxy/paging/PagedListEpoxyController;->requestForcedModelBuild()V

    .line 259
    .line 260
    .line 261
    :goto_6
    return-void

    .line 262
    :cond_9
    invoke-static {p1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 263
    .line 264
    .line 265
    throw v0

    .line 266
    :cond_a
    invoke-static {p1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    throw v0

    .line 270
    nop

    .line 271
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
