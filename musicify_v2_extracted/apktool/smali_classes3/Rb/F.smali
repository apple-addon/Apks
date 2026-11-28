.class public final synthetic LRb/F;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LRb/F;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LRb/F;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LRb/F;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 15

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, LRb/F;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v3, p0, LRb/F;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iget p0, p0, LRb/F;->a:I

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast v3, Lz0/t0;

    .line 13
    .line 14
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, LO1/l;

    .line 19
    .line 20
    iget-wide v3, p0, LO1/l;->a:J

    .line 21
    .line 22
    check-cast v2, Lp0/p0;

    .line 23
    .line 24
    invoke-virtual {v2}, Lp0/p0;->i()LU0/c;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    const-wide v5, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    if-eqz p0, :cond_7

    .line 34
    .line 35
    invoke-virtual {v2}, Lp0/p0;->m()Lz1/c;

    .line 36
    .line 37
    .line 38
    move-result-object v7

    .line 39
    if-eqz v7, :cond_7

    .line 40
    .line 41
    iget-object v7, v7, Lz1/c;->b:Ljava/lang/String;

    .line 42
    .line 43
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 44
    .line 45
    .line 46
    move-result v7

    .line 47
    if-nez v7, :cond_0

    .line 48
    .line 49
    goto/16 :goto_3

    .line 50
    .line 51
    :cond_0
    iget-object v7, v2, Lp0/p0;->s:Lz0/C0;

    .line 52
    .line 53
    invoke-virtual {v7}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v7

    .line 57
    check-cast v7, Lb0/F0;

    .line 58
    .line 59
    const/4 v8, -0x1

    .line 60
    if-nez v7, :cond_1

    .line 61
    .line 62
    move v7, v8

    .line 63
    goto :goto_0

    .line 64
    :cond_1
    sget-object v9, Lp0/s0$c;->a:[I

    .line 65
    .line 66
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 67
    .line 68
    .line 69
    move-result v7

    .line 70
    aget v7, v9, v7

    .line 71
    .line 72
    :goto_0
    if-eq v7, v8, :cond_7

    .line 73
    .line 74
    const-wide v8, 0xffffffffL

    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    const/4 v10, 0x2

    .line 80
    const/16 v11, 0x20

    .line 81
    .line 82
    if-eq v7, v1, :cond_3

    .line 83
    .line 84
    if-eq v7, v10, :cond_3

    .line 85
    .line 86
    const/4 v1, 0x3

    .line 87
    if-ne v7, v1, :cond_2

    .line 88
    .line 89
    invoke-virtual {v2}, Lp0/p0;->n()LE1/L;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    iget-wide v12, v1, LE1/L;->b:J

    .line 94
    .line 95
    sget v1, Lz1/W;->c:I

    .line 96
    .line 97
    and-long/2addr v12, v8

    .line 98
    :goto_1
    long-to-int v1, v12

    .line 99
    goto :goto_2

    .line 100
    :cond_2
    new-instance p0, Lai/n;

    .line 101
    .line 102
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 103
    .line 104
    .line 105
    throw p0

    .line 106
    :cond_3
    invoke-virtual {v2}, Lp0/p0;->n()LE1/L;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    iget-wide v12, v1, LE1/L;->b:J

    .line 111
    .line 112
    sget v1, Lz1/W;->c:I

    .line 113
    .line 114
    shr-long/2addr v12, v11

    .line 115
    goto :goto_1

    .line 116
    :goto_2
    iget-object v7, v2, Lp0/p0;->d:Lb0/U0;

    .line 117
    .line 118
    if-eqz v7, :cond_7

    .line 119
    .line 120
    invoke-virtual {v7}, Lb0/U0;->d()Lb0/O1;

    .line 121
    .line 122
    .line 123
    move-result-object v7

    .line 124
    if-nez v7, :cond_4

    .line 125
    .line 126
    goto/16 :goto_3

    .line 127
    .line 128
    :cond_4
    iget-object v12, v2, Lp0/p0;->d:Lb0/U0;

    .line 129
    .line 130
    if-eqz v12, :cond_7

    .line 131
    .line 132
    iget-object v12, v12, Lb0/U0;->a:Lb0/k1;

    .line 133
    .line 134
    iget-object v12, v12, Lb0/k1;->a:Lz1/c;

    .line 135
    .line 136
    if-nez v12, :cond_5

    .line 137
    .line 138
    goto :goto_3

    .line 139
    :cond_5
    iget-object v2, v2, Lp0/p0;->b:LE1/B;

    .line 140
    .line 141
    invoke-interface {v2, v1}, LE1/B;->b(I)I

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    iget-object v2, v12, Lz1/c;->b:Ljava/lang/String;

    .line 146
    .line 147
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 148
    .line 149
    .line 150
    move-result v2

    .line 151
    invoke-static {v1, v0, v2}, Lui/j;->h(III)I

    .line 152
    .line 153
    .line 154
    move-result v0

    .line 155
    iget-wide v1, p0, LU0/c;->a:J

    .line 156
    .line 157
    invoke-virtual {v7, v1, v2}, Lb0/O1;->d(J)J

    .line 158
    .line 159
    .line 160
    move-result-wide v1

    .line 161
    shr-long/2addr v1, v11

    .line 162
    long-to-int p0, v1

    .line 163
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 164
    .line 165
    .line 166
    move-result p0

    .line 167
    iget-object v1, v7, Lb0/O1;->a:Lz1/Q;

    .line 168
    .line 169
    iget-object v2, v1, Lz1/Q;->b:Lz1/s;

    .line 170
    .line 171
    invoke-virtual {v2, v0}, Lz1/s;->d(I)I

    .line 172
    .line 173
    .line 174
    move-result v0

    .line 175
    invoke-virtual {v1, v0}, Lz1/Q;->f(I)F

    .line 176
    .line 177
    .line 178
    move-result v7

    .line 179
    invoke-virtual {v1, v0}, Lz1/Q;->g(I)F

    .line 180
    .line 181
    .line 182
    move-result v1

    .line 183
    invoke-static {v7, v1}, Ljava/lang/Math;->min(FF)F

    .line 184
    .line 185
    .line 186
    move-result v12

    .line 187
    invoke-static {v7, v1}, Ljava/lang/Math;->max(FF)F

    .line 188
    .line 189
    .line 190
    move-result v1

    .line 191
    invoke-static {p0, v12, v1}, Lui/j;->g(FFF)F

    .line 192
    .line 193
    .line 194
    move-result v1

    .line 195
    const-wide/16 v12, 0x0

    .line 196
    .line 197
    invoke-static {v3, v4, v12, v13}, LO1/l;->b(JJ)Z

    .line 198
    .line 199
    .line 200
    move-result v7

    .line 201
    if-nez v7, :cond_6

    .line 202
    .line 203
    sub-float/2addr p0, v1

    .line 204
    invoke-static {p0}, Ljava/lang/Math;->abs(F)F

    .line 205
    .line 206
    .line 207
    move-result p0

    .line 208
    shr-long/2addr v3, v11

    .line 209
    long-to-int v3, v3

    .line 210
    div-int/2addr v3, v10

    .line 211
    int-to-float v3, v3

    .line 212
    cmpl-float p0, p0, v3

    .line 213
    .line 214
    if-lez p0, :cond_6

    .line 215
    .line 216
    goto :goto_3

    .line 217
    :cond_6
    invoke-virtual {v2, v0}, Lz1/s;->f(I)F

    .line 218
    .line 219
    .line 220
    move-result p0

    .line 221
    invoke-virtual {v2, v0}, Lz1/s;->b(I)F

    .line 222
    .line 223
    .line 224
    move-result v0

    .line 225
    sub-float/2addr v0, p0

    .line 226
    int-to-float v2, v10

    .line 227
    div-float/2addr v0, v2

    .line 228
    add-float/2addr v0, p0

    .line 229
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 230
    .line 231
    .line 232
    move-result p0

    .line 233
    int-to-long v1, p0

    .line 234
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 235
    .line 236
    .line 237
    move-result p0

    .line 238
    int-to-long v3, p0

    .line 239
    shl-long v0, v1, v11

    .line 240
    .line 241
    and-long v2, v3, v8

    .line 242
    .line 243
    or-long v5, v0, v2

    .line 244
    .line 245
    :cond_7
    :goto_3
    new-instance p0, LU0/c;

    .line 246
    .line 247
    invoke-direct {p0, v5, v6}, LU0/c;-><init>(J)V

    .line 248
    .line 249
    .line 250
    return-object p0

    .line 251
    :pswitch_0
    check-cast v2, Loi/a;

    .line 252
    .line 253
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 257
    .line 258
    sget-object v6, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 259
    .line 260
    const/4 v12, 0x0

    .line 261
    const/4 v13, 0x0

    .line 262
    move-object v4, v3

    .line 263
    check-cast v4, LN8/q;

    .line 264
    .line 265
    const-string v7, "GenresFilter"

    .line 266
    .line 267
    const/4 v8, 0x0

    .line 268
    const/4 v9, 0x0

    .line 269
    const/4 v10, 0x0

    .line 270
    const/4 v11, 0x0

    .line 271
    const/16 v14, 0x3f0

    .line 272
    .line 273
    invoke-static/range {v4 .. v14}, Lcom/apple/android/music/metrics/c;->h(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;I)V

    .line 274
    .line 275
    .line 276
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 277
    .line 278
    return-object p0

    .line 279
    :pswitch_1
    check-cast v2, Loi/a;

    .line 280
    .line 281
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    check-cast v3, Loi/a;

    .line 285
    .line 286
    invoke-interface {v3}, Loi/a;->invoke()Ljava/lang/Object;

    .line 287
    .line 288
    .line 289
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 290
    .line 291
    return-object p0

    .line 292
    :pswitch_2
    check-cast v3, Lz0/t0;

    .line 293
    .line 294
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    move-result-object p0

    .line 298
    check-cast p0, Landroidx/lifecycle/u$b;

    .line 299
    .line 300
    sget-object v3, Landroidx/lifecycle/u$b;->STARTED:Landroidx/lifecycle/u$b;

    .line 301
    .line 302
    invoke-virtual {p0, v3}, Landroidx/lifecycle/u$b;->a(Landroidx/lifecycle/u$b;)Z

    .line 303
    .line 304
    .line 305
    move-result p0

    .line 306
    if-eqz p0, :cond_8

    .line 307
    .line 308
    check-cast v2, Loi/a;

    .line 309
    .line 310
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 311
    .line 312
    .line 313
    move-result-object p0

    .line 314
    check-cast p0, Ljava/lang/Boolean;

    .line 315
    .line 316
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 317
    .line 318
    .line 319
    move-result p0

    .line 320
    if-eqz p0, :cond_8

    .line 321
    .line 322
    move v0, v1

    .line 323
    :cond_8
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 324
    .line 325
    .line 326
    move-result-object p0

    .line 327
    return-object p0

    .line 328
    :pswitch_3
    check-cast v2, Landroid/content/ContentResolver;

    .line 329
    .line 330
    check-cast v3, LRb/G$a;

    .line 331
    .line 332
    invoke-virtual {v2, v3}, Landroid/content/ContentResolver;->unregisterContentObserver(Landroid/database/ContentObserver;)V

    .line 333
    .line 334
    .line 335
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 336
    .line 337
    return-object p0

    .line 338
    nop

    .line 339
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
