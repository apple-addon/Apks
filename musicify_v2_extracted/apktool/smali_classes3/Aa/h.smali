.class public final synthetic LAa/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LAa/h;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LAa/h;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LAa/h;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x1

    .line 5
    iget-object v4, p0, LAa/h;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object v5, p0, LAa/h;->b:Ljava/lang/Object;

    .line 8
    .line 9
    iget p0, p0, LAa/h;->a:I

    .line 10
    .line 11
    packed-switch p0, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    check-cast p1, Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 15
    .line 16
    check-cast v5, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;

    .line 17
    .line 18
    check-cast v4, Loi/q;

    .line 19
    .line 20
    invoke-static {v5, v4, p1}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->a(Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;Loi/q;Lcom/apple/android/music/storeapi/model/BagConfig;)Lkotlin/Unit;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :pswitch_0
    check-cast p1, Lo5/a;

    .line 26
    .line 27
    check-cast v5, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;

    .line 28
    .line 29
    check-cast v4, Ljava/util/List;

    .line 30
    .line 31
    invoke-static {v5, v4, p1}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->e(Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;Ljava/util/List;Lo5/a;)Lkotlin/Unit;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0

    .line 36
    :pswitch_1
    check-cast p1, Lq7/l;

    .line 37
    .line 38
    const-string p0, "multiSelectMode"

    .line 39
    .line 40
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 44
    .line 45
    check-cast v4, Lz0/t0;

    .line 46
    .line 47
    invoke-interface {v4, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    sget-object p0, Lq7/l;->SELECT_ALL:Lq7/l;

    .line 51
    .line 52
    check-cast v5, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 53
    .line 54
    if-ne p1, p0, :cond_0

    .line 55
    .line 56
    invoke-virtual {v5}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->A1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    invoke-virtual {p0, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->selectAllForDeletion(Z)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_0
    sget-object p0, Lq7/l;->DESELECT_ALL:Lq7/l;

    .line 65
    .line 66
    if-ne p1, p0, :cond_1

    .line 67
    .line 68
    invoke-virtual {v5}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->A1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    invoke-virtual {p0, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->selectAllForDeletion(Z)V

    .line 73
    .line 74
    .line 75
    :cond_1
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 76
    .line 77
    return-object p0

    .line 78
    :pswitch_2
    check-cast p1, Lm1/y0$a;

    .line 79
    .line 80
    check-cast v5, Ljava/util/ArrayList;

    .line 81
    .line 82
    if-eqz v5, :cond_2

    .line 83
    .line 84
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 85
    .line 86
    .line 87
    move-result p0

    .line 88
    move v6, v2

    .line 89
    :goto_1
    if-ge v6, p0, :cond_2

    .line 90
    .line 91
    invoke-interface {v5, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v7

    .line 95
    check-cast v7, Lkotlin/Pair;

    .line 96
    .line 97
    invoke-virtual {v7}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v8

    .line 101
    check-cast v8, Lm1/y0;

    .line 102
    .line 103
    invoke-virtual {v7}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v7

    .line 107
    check-cast v7, LO1/j;

    .line 108
    .line 109
    iget-wide v9, v7, LO1/j;->a:J

    .line 110
    .line 111
    invoke-static {p1, v8, v9, v10}, Lm1/y0$a;->j(Lm1/y0$a;Lm1/y0;J)V

    .line 112
    .line 113
    .line 114
    add-int/2addr v6, v3

    .line 115
    goto :goto_1

    .line 116
    :cond_2
    check-cast v4, Ljava/util/ArrayList;

    .line 117
    .line 118
    if-eqz v4, :cond_4

    .line 119
    .line 120
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 121
    .line 122
    .line 123
    move-result p0

    .line 124
    :goto_2
    if-ge v2, p0, :cond_4

    .line 125
    .line 126
    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v5

    .line 130
    check-cast v5, Lkotlin/Pair;

    .line 131
    .line 132
    invoke-virtual {v5}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v6

    .line 136
    check-cast v6, Lm1/y0;

    .line 137
    .line 138
    invoke-virtual {v5}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v5

    .line 142
    check-cast v5, Loi/a;

    .line 143
    .line 144
    if-eqz v5, :cond_3

    .line 145
    .line 146
    invoke-interface {v5}, Loi/a;->invoke()Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v5

    .line 150
    check-cast v5, LO1/j;

    .line 151
    .line 152
    iget-wide v7, v5, LO1/j;->a:J

    .line 153
    .line 154
    goto :goto_3

    .line 155
    :cond_3
    move-wide v7, v0

    .line 156
    :goto_3
    invoke-static {p1, v6, v7, v8}, Lm1/y0$a;->j(Lm1/y0$a;Lm1/y0;J)V

    .line 157
    .line 158
    .line 159
    add-int/2addr v2, v3

    .line 160
    goto :goto_2

    .line 161
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 162
    .line 163
    return-object p0

    .line 164
    :pswitch_3
    check-cast p1, Ljava/util/Map;

    .line 165
    .line 166
    new-instance p0, LW/v0;

    .line 167
    .line 168
    check-cast v4, LL0/l;

    .line 169
    .line 170
    check-cast v5, LL0/n;

    .line 171
    .line 172
    invoke-direct {p0, v5, p1, v4}, LW/v0;-><init>(LL0/n;Ljava/util/Map;LL0/l;)V

    .line 173
    .line 174
    .line 175
    return-object p0

    .line 176
    :pswitch_4
    check-cast p1, Lm1/A;

    .line 177
    .line 178
    const-string p0, "it"

    .line 179
    .line 180
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    invoke-interface {p1, v0, v1}, Lm1/A;->I(J)J

    .line 184
    .line 185
    .line 186
    move-result-wide v0

    .line 187
    new-instance p0, LU0/c;

    .line 188
    .line 189
    invoke-direct {p0, v0, v1}, LU0/c;-><init>(J)V

    .line 190
    .line 191
    .line 192
    check-cast v5, Lz0/t0;

    .line 193
    .line 194
    invoke-interface {v5, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 195
    .line 196
    .line 197
    invoke-interface {p1}, Lm1/A;->a()J

    .line 198
    .line 199
    .line 200
    move-result-wide p0

    .line 201
    new-instance v0, LO1/l;

    .line 202
    .line 203
    invoke-direct {v0, p0, p1}, LO1/l;-><init>(J)V

    .line 204
    .line 205
    .line 206
    check-cast v4, Lz0/t0;

    .line 207
    .line 208
    invoke-interface {v4, v0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 209
    .line 210
    .line 211
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 212
    .line 213
    return-object p0

    .line 214
    :pswitch_5
    check-cast p1, Landroid/content/Context;

    .line 215
    .line 216
    const-string p0, "context"

    .line 217
    .line 218
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 222
    .line 223
    .line 224
    move-result-object p0

    .line 225
    sget-object p1, Landroidx/databinding/g;->b:Lq8/W2;

    .line 226
    .line 227
    const v0, 0x7f0d049e

    .line 228
    .line 229
    .line 230
    const/4 v1, 0x0

    .line 231
    invoke-static {p0, v0, v1, v2, p1}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 232
    .line 233
    .line 234
    move-result-object p0

    .line 235
    check-cast p0, Lq8/Na;

    .line 236
    .line 237
    iget-object p0, p0, Lq8/Na;->X:Leightbitlab/com/blurview/BlurView;

    .line 238
    .line 239
    check-cast v5, Landroid/app/Activity;

    .line 240
    .line 241
    invoke-virtual {v5}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 242
    .line 243
    .line 244
    move-result-object p1

    .line 245
    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 246
    .line 247
    .line 248
    move-result-object p1

    .line 249
    const-string v0, "getDecorView(...)"

    .line 250
    .line 251
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 252
    .line 253
    .line 254
    check-cast v4, Leightbitlab/com/blurview/BlurTarget;

    .line 255
    .line 256
    invoke-virtual {p0, v4}, Leightbitlab/com/blurview/BlurView;->b(Leightbitlab/com/blurview/BlurTarget;)Lnh/a;

    .line 257
    .line 258
    .line 259
    move-result-object v0

    .line 260
    invoke-interface {v0}, Lnh/a;->c()Lnh/a;

    .line 261
    .line 262
    .line 263
    move-result-object v0

    .line 264
    invoke-virtual {p1}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 265
    .line 266
    .line 267
    move-result-object p1

    .line 268
    invoke-interface {v0, p1}, Lnh/a;->d(Landroid/graphics/drawable/Drawable;)Lnh/a;

    .line 269
    .line 270
    .line 271
    return-object p0

    .line 272
    :pswitch_6
    check-cast p1, LU/E;

    .line 273
    .line 274
    const-string p0, "$this$StackedListScreen"

    .line 275
    .line 276
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 277
    .line 278
    .line 279
    check-cast v4, Lcom/apple/android/music/room2/b$c;

    .line 280
    .line 281
    iget-object p0, v4, Lcom/apple/android/music/room2/b$c;->b:Ljava/lang/String;

    .line 282
    .line 283
    check-cast v5, Lcom/apple/android/music/room2/PathRoomFragment;

    .line 284
    .line 285
    iget-object v0, v4, Lcom/apple/android/music/room2/b$c;->c:Ljava/lang/String;

    .line 286
    .line 287
    iget-object v1, v4, Lcom/apple/android/music/room2/b$c;->d:Ljava/util/List;

    .line 288
    .line 289
    invoke-virtual {v5, p1, p0, v0, v1}, Lcom/apple/android/music/room2/PathRoomFragment;->headers(LU/E;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V

    .line 290
    .line 291
    .line 292
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 293
    .line 294
    return-object p0

    .line 295
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
