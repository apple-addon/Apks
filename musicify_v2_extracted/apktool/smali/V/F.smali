.class public final synthetic LV/F;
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
    iput p2, p0, LV/F;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LV/F;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LV/F;->c:Ljava/lang/Object;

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
    .locals 12

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    iget-object v3, p0, LV/F;->c:Ljava/lang/Object;

    .line 5
    .line 6
    iget-object v4, p0, LV/F;->b:Ljava/lang/Object;

    .line 7
    .line 8
    iget p0, p0, LV/F;->a:I

    .line 9
    .line 10
    packed-switch p0, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    check-cast p1, Lj8/C;

    .line 14
    .line 15
    check-cast v4, Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$b;

    .line 16
    .line 17
    check-cast v3, Loi/a;

    .line 18
    .line 19
    invoke-virtual {v4, p1, v3}, Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$b;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    .line 24
    return-object p0

    .line 25
    :pswitch_0
    check-cast p1, Lz0/S;

    .line 26
    .line 27
    const-string p0, "$this$DisposableEffect"

    .line 28
    .line 29
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    check-cast v4, Lz0/t0;

    .line 33
    .line 34
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    check-cast p0, Ljava/lang/Boolean;

    .line 39
    .line 40
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    check-cast v3, LN8/q;

    .line 45
    .line 46
    if-eqz p0, :cond_0

    .line 47
    .line 48
    new-instance p0, Lkotlin/Pair;

    .line 49
    .line 50
    const-string p1, "pageDisplayType"

    .line 51
    .line 52
    const-string v0, "cardView"

    .line 53
    .line 54
    invoke-direct {p0, p1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    invoke-static {p0}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    invoke-static {v3, p0}, Lcom/apple/android/music/metrics/c;->i(Ljava/lang/Object;Ljava/util/Map;)V

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    invoke-static {v3, v2}, Lcom/apple/android/music/metrics/c;->i(Ljava/lang/Object;Ljava/util/Map;)V

    .line 66
    .line 67
    .line 68
    :goto_0
    new-instance p0, Lk8/W;

    .line 69
    .line 70
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 71
    .line 72
    .line 73
    return-object p0

    .line 74
    :pswitch_1
    check-cast p1, LU/E;

    .line 75
    .line 76
    sget p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 77
    .line 78
    const-string p0, "$this$AlbumPageContent"

    .line 79
    .line 80
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    new-instance v9, LBa/f0;

    .line 84
    .line 85
    check-cast v3, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 86
    .line 87
    const/4 p0, 0x3

    .line 88
    invoke-direct {v9, v3, p0}, LBa/f0;-><init>(Ljava/lang/Object;I)V

    .line 89
    .line 90
    .line 91
    new-instance v10, Lcom/apple/android/music/collection2/fragment/k;

    .line 92
    .line 93
    invoke-direct {v10, v3}, Lcom/apple/android/music/collection2/fragment/k;-><init>(Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;)V

    .line 94
    .line 95
    .line 96
    new-instance v11, Lcom/apple/android/music/collection2/fragment/l;

    .line 97
    .line 98
    invoke-direct {v11, v3}, Lcom/apple/android/music/collection2/fragment/l;-><init>(Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;)V

    .line 99
    .line 100
    .line 101
    check-cast v4, Ljava/util/List;

    .line 102
    .line 103
    const-string p0, "sortedViews"

    .line 104
    .line 105
    invoke-static {v4, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 109
    .line 110
    .line 111
    move-result p0

    .line 112
    if-eqz p0, :cond_1

    .line 113
    .line 114
    goto :goto_3

    .line 115
    :cond_1
    check-cast v4, Ljava/lang/Iterable;

    .line 116
    .line 117
    new-instance v8, Ljava/util/ArrayList;

    .line 118
    .line 119
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 120
    .line 121
    .line 122
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    :cond_2
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 127
    .line 128
    .line 129
    move-result v3

    .line 130
    if-eqz v3, :cond_3

    .line 131
    .line 132
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v3

    .line 136
    move-object v4, v3

    .line 137
    check-cast v4, LC7/a;

    .line 138
    .line 139
    iget-object v4, v4, LC7/a;->c:Ljava/util/ArrayList;

    .line 140
    .line 141
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 142
    .line 143
    .line 144
    move-result v4

    .line 145
    if-nez v4, :cond_2

    .line 146
    .line 147
    invoke-virtual {v8, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    goto :goto_1

    .line 151
    :cond_3
    invoke-virtual {v8}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    move v7, v1

    .line 156
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 157
    .line 158
    .line 159
    move-result v1

    .line 160
    if-eqz v1, :cond_5

    .line 161
    .line 162
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    add-int/lit8 v3, v7, 0x1

    .line 167
    .line 168
    if-ltz v7, :cond_4

    .line 169
    .line 170
    move-object v6, v1

    .line 171
    check-cast v6, LC7/a;

    .line 172
    .line 173
    iget-object v1, v6, LC7/a;->a:Ljava/lang/String;

    .line 174
    .line 175
    const-string v4, "related:"

    .line 176
    .line 177
    invoke-static {v4, v1}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    new-instance v5, Lx7/b;

    .line 182
    .line 183
    invoke-direct/range {v5 .. v11}, Lx7/b;-><init>(LC7/a;ILjava/util/ArrayList;LBa/f0;Lcom/apple/android/music/collection2/fragment/k;Lcom/apple/android/music/collection2/fragment/l;)V

    .line 184
    .line 185
    .line 186
    new-instance v4, LH0/h;

    .line 187
    .line 188
    const v6, 0x1e253d7a

    .line 189
    .line 190
    .line 191
    invoke-direct {v4, v6, v5, v0}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 192
    .line 193
    .line 194
    const/4 v5, 0x2

    .line 195
    invoke-static {p1, v1, v4, v5}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 196
    .line 197
    .line 198
    move v7, v3

    .line 199
    goto :goto_2

    .line 200
    :cond_4
    invoke-static {}, Lbi/o;->z()V

    .line 201
    .line 202
    .line 203
    throw v2

    .line 204
    :cond_5
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 205
    .line 206
    return-object p0

    .line 207
    :pswitch_2
    check-cast p1, LX0/g;

    .line 208
    .line 209
    const-string p0, "$this$colorBlob"

    .line 210
    .line 211
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    check-cast v4, Lkotlin/Pair;

    .line 215
    .line 216
    invoke-virtual {v4}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object p0

    .line 220
    check-cast p0, Ljava/lang/Number;

    .line 221
    .line 222
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 223
    .line 224
    .line 225
    move-result p0

    .line 226
    const v0, -0x4199999a    # -0.225f

    .line 227
    .line 228
    .line 229
    mul-float/2addr p0, v0

    .line 230
    invoke-virtual {v4}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    check-cast v0, Ljava/lang/Number;

    .line 235
    .line 236
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 237
    .line 238
    .line 239
    move-result v0

    .line 240
    const v1, -0x414ccccd    # -0.35f

    .line 241
    .line 242
    .line 243
    mul-float/2addr v0, v1

    .line 244
    invoke-virtual {v4}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object v1

    .line 248
    check-cast v1, Ljava/lang/Number;

    .line 249
    .line 250
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 251
    .line 252
    .line 253
    move-result v1

    .line 254
    check-cast v3, LTa/f;

    .line 255
    .line 256
    iget-object v2, v3, LTa/f;->c:LTa/b;

    .line 257
    .line 258
    invoke-virtual {v2}, LTa/b;->b()Lkotlin/Pair;

    .line 259
    .line 260
    .line 261
    move-result-object v2

    .line 262
    invoke-virtual {v2}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v2

    .line 266
    check-cast v2, Ljava/lang/Number;

    .line 267
    .line 268
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 269
    .line 270
    .line 271
    move-result v2

    .line 272
    neg-float v2, v2

    .line 273
    mul-float/2addr v1, v2

    .line 274
    add-float/2addr v1, v0

    .line 275
    invoke-interface {p1, p0, v1}, LX0/g;->a(FF)V

    .line 276
    .line 277
    .line 278
    invoke-interface {p1}, LX0/g;->t()J

    .line 279
    .line 280
    .line 281
    move-result-wide v0

    .line 282
    const/high16 p0, 0x3fa00000    # 1.25f

    .line 283
    .line 284
    const v2, 0x3f333333    # 0.7f

    .line 285
    .line 286
    .line 287
    invoke-interface {p1, p0, v2, v0, v1}, LX0/g;->b(FFJ)V

    .line 288
    .line 289
    .line 290
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 291
    .line 292
    return-object p0

    .line 293
    :pswitch_3
    check-cast p1, Ljava/lang/Integer;

    .line 294
    .line 295
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 296
    .line 297
    .line 298
    move-result v6

    .line 299
    check-cast v4, LV/B;

    .line 300
    .line 301
    iget-object p0, v4, LV/K;->e:LV/S;

    .line 302
    .line 303
    invoke-virtual {p0, v6}, LV/S;->e(I)I

    .line 304
    .line 305
    .line 306
    move-result v8

    .line 307
    invoke-virtual {v4, v1, v8}, LV/K;->a(II)J

    .line 308
    .line 309
    .line 310
    move-result-wide v10

    .line 311
    move-object v5, v3

    .line 312
    check-cast v5, LV/A;

    .line 313
    .line 314
    iget v9, v5, LV/A;->d:I

    .line 315
    .line 316
    const/4 v7, 0x0

    .line 317
    invoke-virtual/range {v5 .. v11}, LV/A;->C(IIIIJ)LV/I;

    .line 318
    .line 319
    .line 320
    move-result-object p0

    .line 321
    return-object p0

    .line 322
    nop

    .line 323
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
