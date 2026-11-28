.class public final Lcb/P;
.super LZb/f;
.source "MusicApp"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LZb/f;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a(LO0/i;ILjava/util/List;LW8/d;ZLjava/lang/String;Loi/q;Loi/p;ZLz0/n;I)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO0/i;",
            "I",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "LW8/d;",
            "Z",
            "Ljava/lang/String;",
            "Loi/q<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;-",
            "Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/p<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Lkotlin/Unit;",
            ">;Z",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move/from16 v2, p2

    .line 2
    .line 3
    move-object/from16 v3, p3

    .line 4
    .line 5
    move-object/from16 v7, p7

    .line 6
    .line 7
    move-object/from16 v8, p8

    .line 8
    .line 9
    move-object/from16 v10, p10

    .line 10
    .line 11
    const-string v0, "modifier"

    .line 12
    .line 13
    move-object/from16 v1, p1

    .line 14
    .line 15
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string v0, "entities"

    .line 19
    .line 20
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const-string v0, "gridType"

    .line 24
    .line 25
    move-object/from16 v4, p4

    .line 26
    .line 27
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const-string v0, "onClicked"

    .line 31
    .line 32
    invoke-static {v7, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const-string v0, "onLongClicked"

    .line 36
    .line 37
    invoke-static {v8, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const v0, 0xb5607c9

    .line 41
    .line 42
    .line 43
    invoke-interface {v10, v0}, Lz0/n;->P(I)V

    .line 44
    .line 45
    .line 46
    invoke-static/range {p2 .. p3}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 51
    .line 52
    if-nez v0, :cond_0

    .line 53
    .line 54
    invoke-interface {v10}, Lz0/n;->J()V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_0
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    sget-object v6, Lcom/apple/android/music/mediaapi/models/Type;->SOCIAL_PROFILES:Lcom/apple/android/music/mediaapi/models/Type;

    .line 63
    .line 64
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v5

    .line 72
    if-eqz v5, :cond_13

    .line 73
    .line 74
    const v4, 0x1da0ca7d

    .line 75
    .line 76
    .line 77
    invoke-interface {v10, v4}, Lz0/n;->P(I)V

    .line 78
    .line 79
    .line 80
    const v4, -0x17d1652e

    .line 81
    .line 82
    .line 83
    invoke-interface {v10, v4}, Lz0/n;->P(I)V

    .line 84
    .line 85
    .line 86
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 91
    .line 92
    if-ne v4, v5, :cond_1

    .line 93
    .line 94
    invoke-static {v10}, LH4/b;->b(Lz0/n;)LQ/l;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    :cond_1
    check-cast v4, LQ/k;

    .line 99
    .line 100
    invoke-interface {v10}, Lz0/n;->J()V

    .line 101
    .line 102
    .line 103
    const v6, -0x17d16f0c

    .line 104
    .line 105
    .line 106
    invoke-interface {v10, v6}, Lz0/n;->P(I)V

    .line 107
    .line 108
    .line 109
    const/high16 v6, 0x1c00000

    .line 110
    .line 111
    and-int v6, p11, v6

    .line 112
    .line 113
    const/high16 v9, 0xc00000

    .line 114
    .line 115
    xor-int/2addr v6, v9

    .line 116
    const/high16 v11, 0x800000

    .line 117
    .line 118
    const/4 v12, 0x0

    .line 119
    const/4 v13, 0x1

    .line 120
    if-le v6, v11, :cond_2

    .line 121
    .line 122
    invoke-interface {v10, v8}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v6

    .line 126
    if-nez v6, :cond_3

    .line 127
    .line 128
    :cond_2
    and-int v6, p11, v9

    .line 129
    .line 130
    if-ne v6, v11, :cond_4

    .line 131
    .line 132
    :cond_3
    move v6, v13

    .line 133
    goto :goto_0

    .line 134
    :cond_4
    move v6, v12

    .line 135
    :goto_0
    and-int/lit8 v9, p11, 0x70

    .line 136
    .line 137
    xor-int/lit8 v9, v9, 0x30

    .line 138
    .line 139
    const/16 v11, 0x20

    .line 140
    .line 141
    if-le v9, v11, :cond_5

    .line 142
    .line 143
    invoke-interface {v10, v2}, Lz0/n;->e(I)Z

    .line 144
    .line 145
    .line 146
    move-result v14

    .line 147
    if-nez v14, :cond_6

    .line 148
    .line 149
    :cond_5
    and-int/lit8 v14, p11, 0x30

    .line 150
    .line 151
    if-ne v14, v11, :cond_7

    .line 152
    .line 153
    :cond_6
    move v14, v13

    .line 154
    goto :goto_1

    .line 155
    :cond_7
    move v14, v12

    .line 156
    :goto_1
    or-int/2addr v6, v14

    .line 157
    invoke-interface {v10, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v14

    .line 161
    or-int/2addr v6, v14

    .line 162
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v14

    .line 166
    if-nez v6, :cond_8

    .line 167
    .line 168
    if-ne v14, v5, :cond_9

    .line 169
    .line 170
    :cond_8
    new-instance v14, Lcb/N;

    .line 171
    .line 172
    invoke-direct {v14, v2, v3, v8}, Lcb/N;-><init>(ILjava/util/List;Loi/p;)V

    .line 173
    .line 174
    .line 175
    invoke-interface {v10, v14}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    :cond_9
    check-cast v14, Loi/a;

    .line 179
    .line 180
    invoke-interface {v10}, Lz0/n;->J()V

    .line 181
    .line 182
    .line 183
    const v6, -0x17d17c4a

    .line 184
    .line 185
    .line 186
    invoke-interface {v10, v6}, Lz0/n;->P(I)V

    .line 187
    .line 188
    .line 189
    const/high16 v6, 0x380000

    .line 190
    .line 191
    and-int v6, p11, v6

    .line 192
    .line 193
    const/high16 v8, 0x180000

    .line 194
    .line 195
    xor-int/2addr v6, v8

    .line 196
    const/high16 v15, 0x100000

    .line 197
    .line 198
    if-le v6, v15, :cond_a

    .line 199
    .line 200
    invoke-interface {v10, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    move-result v6

    .line 204
    if-nez v6, :cond_b

    .line 205
    .line 206
    :cond_a
    and-int v6, p11, v8

    .line 207
    .line 208
    if-ne v6, v15, :cond_c

    .line 209
    .line 210
    :cond_b
    move v6, v13

    .line 211
    goto :goto_2

    .line 212
    :cond_c
    move v6, v12

    .line 213
    :goto_2
    if-le v9, v11, :cond_d

    .line 214
    .line 215
    invoke-interface {v10, v2}, Lz0/n;->e(I)Z

    .line 216
    .line 217
    .line 218
    move-result v8

    .line 219
    if-nez v8, :cond_e

    .line 220
    .line 221
    :cond_d
    and-int/lit8 v8, p11, 0x30

    .line 222
    .line 223
    if-ne v8, v11, :cond_f

    .line 224
    .line 225
    :cond_e
    move v12, v13

    .line 226
    :cond_f
    or-int/2addr v6, v12

    .line 227
    invoke-interface {v10, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    move-result v8

    .line 231
    or-int/2addr v6, v8

    .line 232
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v8

    .line 236
    if-nez v6, :cond_10

    .line 237
    .line 238
    if-ne v8, v5, :cond_11

    .line 239
    .line 240
    :cond_10
    new-instance v8, Lcb/O;

    .line 241
    .line 242
    invoke-direct {v8, v7, v2, v3}, Lcb/O;-><init>(Loi/q;ILjava/util/List;)V

    .line 243
    .line 244
    .line 245
    invoke-interface {v10, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 246
    .line 247
    .line 248
    :cond_11
    check-cast v8, Loi/a;

    .line 249
    .line 250
    invoke-interface {v10}, Lz0/n;->J()V

    .line 251
    .line 252
    .line 253
    const/4 v2, 0x0

    .line 254
    const/4 v3, 0x0

    .line 255
    const/16 v5, 0x1bc

    .line 256
    .line 257
    move-object/from16 p2, v1

    .line 258
    .line 259
    move-object/from16 p4, v2

    .line 260
    .line 261
    move/from16 p5, v3

    .line 262
    .line 263
    move-object/from16 p3, v4

    .line 264
    .line 265
    move/from16 p8, v5

    .line 266
    .line 267
    move-object/from16 p7, v8

    .line 268
    .line 269
    move-object/from16 p6, v14

    .line 270
    .line 271
    invoke-static/range {p2 .. p8}, LK/U;->d(LO0/i;LQ/k;Lw0/D3;ZLoi/a;Loi/a;I)LO0/i;

    .line 272
    .line 273
    .line 274
    move-result-object v1

    .line 275
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v2

    .line 279
    if-nez v2, :cond_12

    .line 280
    .line 281
    const-string v2, ""

    .line 282
    .line 283
    :cond_12
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object v0

    .line 287
    const/4 v3, 0x0

    .line 288
    const/4 v4, 0x0

    .line 289
    move-object/from16 p2, v0

    .line 290
    .line 291
    move-object/from16 p0, v1

    .line 292
    .line 293
    move-object/from16 p1, v2

    .line 294
    .line 295
    move/from16 p5, v3

    .line 296
    .line 297
    move-object/from16 p3, v4

    .line 298
    .line 299
    move-object/from16 p4, v10

    .line 300
    .line 301
    invoke-static/range {p0 .. p5}, LVb/u0;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;LVb/I;Lz0/n;I)V

    .line 302
    .line 303
    .line 304
    invoke-interface {v10}, Lz0/n;->J()V

    .line 305
    .line 306
    .line 307
    goto :goto_3

    .line 308
    :cond_13
    const v0, 0x1da95590

    .line 309
    .line 310
    .line 311
    invoke-interface {v10, v0}, Lz0/n;->P(I)V

    .line 312
    .line 313
    .line 314
    const v0, 0x7ffffffe

    .line 315
    .line 316
    .line 317
    and-int v11, p11, v0

    .line 318
    .line 319
    move-object/from16 v0, p0

    .line 320
    .line 321
    move-object/from16 v1, p1

    .line 322
    .line 323
    move/from16 v5, p5

    .line 324
    .line 325
    move-object/from16 v6, p6

    .line 326
    .line 327
    move/from16 v9, p9

    .line 328
    .line 329
    invoke-super/range {v0 .. v11}, LZb/f;->a(LO0/i;ILjava/util/List;LW8/d;ZLjava/lang/String;Loi/q;Loi/p;ZLz0/n;I)V

    .line 330
    .line 331
    .line 332
    invoke-interface/range {p10 .. p10}, Lz0/n;->J()V

    .line 333
    .line 334
    .line 335
    :goto_3
    invoke-interface/range {p10 .. p10}, Lz0/n;->J()V

    .line 336
    .line 337
    .line 338
    return-void
.end method
