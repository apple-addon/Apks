.class public final synthetic LV/z;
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
    iput p2, p0, LV/z;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LV/z;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LV/z;->c:Ljava/lang/Object;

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
    iget v0, p0, LV/z;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lo5/a;

    .line 7
    .line 8
    const-string v0, "_connection"

    .line 9
    .line 10
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, LV/z;->b:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, Lp9/l;

    .line 16
    .line 17
    iget-object v0, v0, Lp9/l;->b:Lp9/l$a;

    .line 18
    .line 19
    iget-object p0, p0, LV/z;->c:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast p0, Ljava/util/List;

    .line 22
    .line 23
    check-cast p0, Ljava/lang/Iterable;

    .line 24
    .line 25
    invoke-virtual {v0, p1, p0}, Landroidx/room/f;->insert(Lo5/a;Ljava/lang/Iterable;)V

    .line 26
    .line 27
    .line 28
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    .line 30
    return-object p0

    .line 31
    :pswitch_0
    check-cast p1, Lj8/C;

    .line 32
    .line 33
    iget-object v0, p0, LV/z;->b:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v0, Loi/l;

    .line 36
    .line 37
    invoke-interface {v0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->listItem:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 41
    .line 42
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->SELECT:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 43
    .line 44
    const/4 v9, 0x0

    .line 45
    const/4 v10, 0x0

    .line 46
    iget-object p0, p0, LV/z;->c:Ljava/lang/Object;

    .line 47
    .line 48
    move-object v1, p0

    .line 49
    check-cast v1, LN8/q;

    .line 50
    .line 51
    const-string v4, "Location"

    .line 52
    .line 53
    const/4 v5, 0x0

    .line 54
    const/4 v6, 0x0

    .line 55
    const/4 v7, 0x0

    .line 56
    const/4 v8, 0x0

    .line 57
    const/16 v11, 0x3f0

    .line 58
    .line 59
    invoke-static/range {v1 .. v11}, Lcom/apple/android/music/metrics/c;->h(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;I)V

    .line 60
    .line 61
    .line 62
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    .line 64
    return-object p0

    .line 65
    :pswitch_1
    iget-object v0, p0, LV/z;->c:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v0, LPe/a;

    .line 68
    .line 69
    check-cast p1, Landroid/location/Location;

    .line 70
    .line 71
    iget-object p0, p0, LV/z;->b:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

    .line 74
    .line 75
    invoke-static {p0, v0, p1}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->d(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;LPe/a;Landroid/location/Location;)Lkotlin/Unit;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    return-object p0

    .line 80
    :pswitch_2
    check-cast p1, Lo5/a;

    .line 81
    .line 82
    iget-object v0, p0, LV/z;->b:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v0, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;

    .line 85
    .line 86
    iget-object p0, p0, LV/z;->c:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast p0, [Lcom/apple/android/music/data/emoji/db/entities/Emoji;

    .line 89
    .line 90
    invoke-static {v0, p0, p1}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->n(Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;[Lcom/apple/android/music/data/emoji/db/entities/Emoji;Lo5/a;)Lkotlin/Unit;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    return-object p0

    .line 95
    :pswitch_3
    check-cast p1, LV0/M;

    .line 96
    .line 97
    iget-object v0, p0, LV/z;->b:Ljava/lang/Object;

    .line 98
    .line 99
    check-cast v0, Lb0/T1;

    .line 100
    .line 101
    iget-object v1, v0, Lb0/T1;->b:Lz1/c;

    .line 102
    .line 103
    iget-object v0, v0, Lb0/T1;->a:Lz0/C0;

    .line 104
    .line 105
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    check-cast v2, Lz1/Q;

    .line 110
    .line 111
    const/4 v3, 0x0

    .line 112
    if-eqz v2, :cond_0

    .line 113
    .line 114
    iget-object v2, v2, Lz1/Q;->a:Lz1/P;

    .line 115
    .line 116
    iget-object v2, v2, Lz1/P;->a:Lz1/c;

    .line 117
    .line 118
    goto :goto_0

    .line 119
    :cond_0
    move-object v2, v3

    .line 120
    :goto_0
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v1

    .line 124
    const/4 v2, 0x1

    .line 125
    if-nez v1, :cond_2

    .line 126
    .line 127
    :cond_1
    :goto_1
    move-object v4, v3

    .line 128
    goto :goto_3

    .line 129
    :cond_2
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    check-cast v0, Lz1/Q;

    .line 134
    .line 135
    if-eqz v0, :cond_1

    .line 136
    .line 137
    iget-object p0, p0, LV/z;->c:Ljava/lang/Object;

    .line 138
    .line 139
    check-cast p0, Lz1/c$d;

    .line 140
    .line 141
    invoke-static {p0, v0}, Lb0/T1;->c(Lz1/c$d;Lz1/Q;)Lz1/c$d;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    if-nez p0, :cond_3

    .line 146
    .line 147
    goto :goto_1

    .line 148
    :cond_3
    iget v1, p0, Lz1/c$d;->b:I

    .line 149
    .line 150
    iget p0, p0, Lz1/c$d;->c:I

    .line 151
    .line 152
    invoke-virtual {v0, v1, p0}, Lz1/Q;->j(II)LV0/k;

    .line 153
    .line 154
    .line 155
    move-result-object v4

    .line 156
    invoke-virtual {v0, v1}, Lz1/Q;->b(I)LU0/d;

    .line 157
    .line 158
    .line 159
    move-result-object v5

    .line 160
    sub-int/2addr p0, v2

    .line 161
    invoke-virtual {v0, p0}, Lz1/Q;->b(I)LU0/d;

    .line 162
    .line 163
    .line 164
    move-result-object v6

    .line 165
    iget-object v0, v0, Lz1/Q;->b:Lz1/s;

    .line 166
    .line 167
    invoke-virtual {v0, v1}, Lz1/s;->d(I)I

    .line 168
    .line 169
    .line 170
    move-result v1

    .line 171
    invoke-virtual {v0, p0}, Lz1/s;->d(I)I

    .line 172
    .line 173
    .line 174
    move-result p0

    .line 175
    if-ne v1, p0, :cond_4

    .line 176
    .line 177
    iget p0, v6, LU0/d;->a:F

    .line 178
    .line 179
    iget v0, v5, LU0/d;->a:F

    .line 180
    .line 181
    invoke-static {p0, v0}, Ljava/lang/Math;->min(FF)F

    .line 182
    .line 183
    .line 184
    move-result p0

    .line 185
    goto :goto_2

    .line 186
    :cond_4
    const/4 p0, 0x0

    .line 187
    :goto_2
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 188
    .line 189
    .line 190
    move-result p0

    .line 191
    int-to-long v0, p0

    .line 192
    iget p0, v5, LU0/d;->b:F

    .line 193
    .line 194
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 195
    .line 196
    .line 197
    move-result p0

    .line 198
    int-to-long v5, p0

    .line 199
    const/16 p0, 0x20

    .line 200
    .line 201
    shl-long/2addr v0, p0

    .line 202
    const-wide v7, 0xffffffffL

    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    and-long/2addr v5, v7

    .line 208
    or-long/2addr v0, v5

    .line 209
    const-wide v5, -0x7fffffff80000000L    # -1.0609978955E-314

    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    xor-long/2addr v0, v5

    .line 215
    invoke-virtual {v4, v0, v1}, LV0/k;->C(J)V

    .line 216
    .line 217
    .line 218
    :goto_3
    if-eqz v4, :cond_5

    .line 219
    .line 220
    new-instance v3, Lb0/U1;

    .line 221
    .line 222
    invoke-direct {v3, v4}, Lb0/U1;-><init>(LV0/k;)V

    .line 223
    .line 224
    .line 225
    :cond_5
    if-eqz v3, :cond_6

    .line 226
    .line 227
    invoke-interface {p1, v3}, LV0/M;->B1(LV0/f0;)V

    .line 228
    .line 229
    .line 230
    invoke-interface {p1, v2}, LV0/M;->v0(Z)V

    .line 231
    .line 232
    .line 233
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 234
    .line 235
    return-object p0

    .line 236
    :pswitch_4
    check-cast p1, Ljava/lang/Integer;

    .line 237
    .line 238
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 239
    .line 240
    .line 241
    move-result p1

    .line 242
    iget-object v0, p0, LV/z;->b:Ljava/lang/Object;

    .line 243
    .line 244
    check-cast v0, LV/S;

    .line 245
    .line 246
    invoke-virtual {v0, p1}, LV/S;->b(I)LV/S$c;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    new-instance v0, Ljava/util/ArrayList;

    .line 251
    .line 252
    iget-object v1, p1, LV/S$c;->b:Ljava/lang/Object;

    .line 253
    .line 254
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 255
    .line 256
    .line 257
    move-result v2

    .line 258
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 259
    .line 260
    .line 261
    move-object v2, v1

    .line 262
    check-cast v2, Ljava/util/Collection;

    .line 263
    .line 264
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 265
    .line 266
    .line 267
    move-result v2

    .line 268
    const/4 v3, 0x0

    .line 269
    iget p1, p1, LV/S$c;->a:I

    .line 270
    .line 271
    move v4, v3

    .line 272
    :goto_4
    if-ge v3, v2, :cond_7

    .line 273
    .line 274
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 275
    .line 276
    .line 277
    move-result-object v5

    .line 278
    check-cast v5, LV/c;

    .line 279
    .line 280
    iget-wide v5, v5, LV/c;->a:J

    .line 281
    .line 282
    long-to-int v5, v5

    .line 283
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 284
    .line 285
    .line 286
    move-result-object v6

    .line 287
    iget-object v7, p0, LV/z;->c:Ljava/lang/Object;

    .line 288
    .line 289
    check-cast v7, LV/B;

    .line 290
    .line 291
    invoke-virtual {v7, v4, v5}, LV/K;->a(II)J

    .line 292
    .line 293
    .line 294
    move-result-wide v7

    .line 295
    new-instance v9, LO1/a;

    .line 296
    .line 297
    invoke-direct {v9, v7, v8}, LO1/a;-><init>(J)V

    .line 298
    .line 299
    .line 300
    new-instance v7, Lkotlin/Pair;

    .line 301
    .line 302
    invoke-direct {v7, v6, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 303
    .line 304
    .line 305
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 306
    .line 307
    .line 308
    add-int/lit8 p1, p1, 0x1

    .line 309
    .line 310
    add-int/2addr v4, v5

    .line 311
    add-int/lit8 v3, v3, 0x1

    .line 312
    .line 313
    goto :goto_4

    .line 314
    :cond_7
    return-object v0

    .line 315
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
