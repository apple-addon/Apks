.class public final Lla/I;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:F

.field public static final b:F

.field public static final c:F

.field public static final d:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final e:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/Integer;",
            "LV0/u;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const/16 v0, 0x18

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Lla/I;->a:F

    .line 5
    .line 6
    const/16 v0, 0x14

    .line 7
    .line 8
    int-to-float v0, v0

    .line 9
    sput v0, Lla/I;->b:F

    .line 10
    .line 11
    const/16 v0, 0xc

    .line 12
    .line 13
    int-to-float v0, v0

    .line 14
    sput v0, Lla/I;->c:F

    .line 15
    .line 16
    const-string v0, "ALL_UPCOMING_CONCERTS"

    .line 17
    .line 18
    const-string v1, "nearby-upcoming-concerts"

    .line 19
    .line 20
    const-string v2, "MORE_TO_HEAR"

    .line 21
    .line 22
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-static {v0}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sput-object v0, Lla/I;->d:Ljava/util/Set;

    .line 31
    .line 32
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 33
    .line 34
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 35
    .line 36
    .line 37
    sput-object v0, Lla/I;->e:Ljava/util/concurrent/ConcurrentHashMap;

    .line 38
    .line 39
    return-void
.end method

.method public static final a(Lcom/apple/android/music/profiles2/ArtistViewModel;Lcom/apple/android/music/collection/mediaapi/controller/b;Lla/t1;Lla/d;LO0/i$a;Lz0/n;I)V
    .locals 10

    .line 1
    const-string v0, "vm"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "detailPresenter"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "lockupFactory"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "callbacks"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const v0, -0x4379a554

    .line 22
    .line 23
    .line 24
    invoke-interface {p5, v0}, Lz0/n;->i(I)Lz0/q;

    .line 25
    .line 26
    .line 27
    move-result-object p5

    .line 28
    invoke-virtual {p5, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    const/4 v0, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v0, 0x2

    .line 37
    :goto_0
    or-int v0, p6, v0

    .line 38
    .line 39
    invoke-virtual {p5, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_1

    .line 44
    .line 45
    const/16 v1, 0x20

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    const/16 v1, 0x10

    .line 49
    .line 50
    :goto_1
    or-int/2addr v0, v1

    .line 51
    invoke-virtual {p5, p2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_2

    .line 56
    .line 57
    const/16 v1, 0x100

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_2
    const/16 v1, 0x80

    .line 61
    .line 62
    :goto_2
    or-int/2addr v0, v1

    .line 63
    or-int/lit16 v0, v0, 0x6000

    .line 64
    .line 65
    and-int/lit16 v0, v0, 0x2493

    .line 66
    .line 67
    const/16 v1, 0x2492

    .line 68
    .line 69
    if-ne v0, v1, :cond_4

    .line 70
    .line 71
    invoke-virtual {p5}, Lz0/q;->j()Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-nez v0, :cond_3

    .line 76
    .line 77
    goto :goto_4

    .line 78
    :cond_3
    invoke-virtual {p5}, Lz0/q;->I()V

    .line 79
    .line 80
    .line 81
    :goto_3
    move-object v8, p4

    .line 82
    goto :goto_5

    .line 83
    :cond_4
    :goto_4
    sget-object p4, LO0/i$a;->a:LO0/i$a;

    .line 84
    .line 85
    sget-object v0, LRb/n;->h:Lz0/E1;

    .line 86
    .line 87
    invoke-virtual {v0, p2}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    new-instance v1, Lcom/apple/android/music/profiles2/a;

    .line 92
    .line 93
    invoke-direct {v1, p0, p3, p1}, Lcom/apple/android/music/profiles2/a;-><init>(Lcom/apple/android/music/profiles2/ArtistViewModel;Lla/d;Lcom/apple/android/music/collection/mediaapi/controller/b;)V

    .line 94
    .line 95
    .line 96
    const v2, -0x2c67b214

    .line 97
    .line 98
    .line 99
    const/4 v3, 0x1

    .line 100
    invoke-static {v2, v3, v1, p5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    const/16 v2, 0x38

    .line 105
    .line 106
    invoke-static {v0, v1, p5, v2}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 107
    .line 108
    .line 109
    goto :goto_3

    .line 110
    :goto_5
    invoke-virtual {p5}, Lz0/q;->a0()Lz0/S0;

    .line 111
    .line 112
    .line 113
    move-result-object p4

    .line 114
    if-eqz p4, :cond_5

    .line 115
    .line 116
    new-instance v3, Lla/e;

    .line 117
    .line 118
    move-object v4, p0

    .line 119
    move-object v5, p1

    .line 120
    move-object v6, p2

    .line 121
    move-object v7, p3

    .line 122
    move/from16 v9, p6

    .line 123
    .line 124
    invoke-direct/range {v3 .. v9}, Lla/e;-><init>(Lcom/apple/android/music/profiles2/ArtistViewModel;Lcom/apple/android/music/collection/mediaapi/controller/b;Lla/t1;Lla/d;LO0/i$a;I)V

    .line 125
    .line 126
    .line 127
    iput-object v3, p4, Lz0/S0;->d:Loi/p;

    .line 128
    .line 129
    :cond_5
    return-void
.end method

.method public static final b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lla/m2;Ljava/lang/String;Lz0/D1;LI/c;ZZZZLmh/w;Lz0/D1;Lz0/n;I)V
    .locals 27

    .line 1
    move-object/from16 v4, p3

    .line 2
    .line 3
    move-object/from16 v5, p4

    .line 4
    .line 5
    move/from16 v6, p5

    .line 6
    .line 7
    move/from16 v7, p6

    .line 8
    .line 9
    move/from16 v8, p7

    .line 10
    .line 11
    move/from16 v9, p8

    .line 12
    .line 13
    move-object/from16 v10, p9

    .line 14
    .line 15
    move/from16 v12, p12

    .line 16
    .line 17
    const v0, -0x19c9589a

    .line 18
    .line 19
    .line 20
    move-object/from16 v1, p11

    .line 21
    .line 22
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 23
    .line 24
    .line 25
    move-result-object v11

    .line 26
    and-int/lit8 v0, v12, 0x6

    .line 27
    .line 28
    move-object/from16 v1, p0

    .line 29
    .line 30
    if-nez v0, :cond_1

    .line 31
    .line 32
    invoke-virtual {v11, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    const/4 v0, 0x4

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 v0, 0x2

    .line 41
    :goto_0
    or-int/2addr v0, v12

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    move v0, v12

    .line 44
    :goto_1
    and-int/lit8 v2, v12, 0x30

    .line 45
    .line 46
    if-nez v2, :cond_3

    .line 47
    .line 48
    move-object/from16 v2, p1

    .line 49
    .line 50
    invoke-virtual {v11, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    if-eqz v3, :cond_2

    .line 55
    .line 56
    const/16 v3, 0x20

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_2
    const/16 v3, 0x10

    .line 60
    .line 61
    :goto_2
    or-int/2addr v0, v3

    .line 62
    goto :goto_3

    .line 63
    :cond_3
    move-object/from16 v2, p1

    .line 64
    .line 65
    :goto_3
    and-int/lit16 v3, v12, 0x180

    .line 66
    .line 67
    if-nez v3, :cond_5

    .line 68
    .line 69
    move-object/from16 v3, p2

    .line 70
    .line 71
    invoke-virtual {v11, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v13

    .line 75
    if-eqz v13, :cond_4

    .line 76
    .line 77
    const/16 v13, 0x100

    .line 78
    .line 79
    goto :goto_4

    .line 80
    :cond_4
    const/16 v13, 0x80

    .line 81
    .line 82
    :goto_4
    or-int/2addr v0, v13

    .line 83
    goto :goto_5

    .line 84
    :cond_5
    move-object/from16 v3, p2

    .line 85
    .line 86
    :goto_5
    and-int/lit16 v13, v12, 0xc00

    .line 87
    .line 88
    const/16 v14, 0x800

    .line 89
    .line 90
    if-nez v13, :cond_7

    .line 91
    .line 92
    invoke-virtual {v11, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v13

    .line 96
    if-eqz v13, :cond_6

    .line 97
    .line 98
    move v13, v14

    .line 99
    goto :goto_6

    .line 100
    :cond_6
    const/16 v13, 0x400

    .line 101
    .line 102
    :goto_6
    or-int/2addr v0, v13

    .line 103
    :cond_7
    and-int/lit16 v13, v12, 0x6000

    .line 104
    .line 105
    const v16, 0x8000

    .line 106
    .line 107
    .line 108
    if-nez v13, :cond_a

    .line 109
    .line 110
    and-int v13, v12, v16

    .line 111
    .line 112
    if-nez v13, :cond_8

    .line 113
    .line 114
    invoke-virtual {v11, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v13

    .line 118
    goto :goto_7

    .line 119
    :cond_8
    invoke-virtual {v11, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v13

    .line 123
    :goto_7
    if-eqz v13, :cond_9

    .line 124
    .line 125
    const/16 v13, 0x4000

    .line 126
    .line 127
    goto :goto_8

    .line 128
    :cond_9
    const/16 v13, 0x2000

    .line 129
    .line 130
    :goto_8
    or-int/2addr v0, v13

    .line 131
    :cond_a
    const/high16 v13, 0x30000

    .line 132
    .line 133
    and-int/2addr v13, v12

    .line 134
    if-nez v13, :cond_c

    .line 135
    .line 136
    invoke-virtual {v11, v6}, Lz0/q;->c(Z)Z

    .line 137
    .line 138
    .line 139
    move-result v13

    .line 140
    if-eqz v13, :cond_b

    .line 141
    .line 142
    const/high16 v13, 0x20000

    .line 143
    .line 144
    goto :goto_9

    .line 145
    :cond_b
    const/high16 v13, 0x10000

    .line 146
    .line 147
    :goto_9
    or-int/2addr v0, v13

    .line 148
    :cond_c
    const/high16 v13, 0x180000

    .line 149
    .line 150
    and-int/2addr v13, v12

    .line 151
    if-nez v13, :cond_e

    .line 152
    .line 153
    invoke-virtual {v11, v7}, Lz0/q;->c(Z)Z

    .line 154
    .line 155
    .line 156
    move-result v13

    .line 157
    if-eqz v13, :cond_d

    .line 158
    .line 159
    const/high16 v13, 0x100000

    .line 160
    .line 161
    goto :goto_a

    .line 162
    :cond_d
    const/high16 v13, 0x80000

    .line 163
    .line 164
    :goto_a
    or-int/2addr v0, v13

    .line 165
    :cond_e
    const/high16 v13, 0xc00000

    .line 166
    .line 167
    and-int/2addr v13, v12

    .line 168
    if-nez v13, :cond_10

    .line 169
    .line 170
    invoke-virtual {v11, v8}, Lz0/q;->c(Z)Z

    .line 171
    .line 172
    .line 173
    move-result v13

    .line 174
    if-eqz v13, :cond_f

    .line 175
    .line 176
    const/high16 v13, 0x800000

    .line 177
    .line 178
    goto :goto_b

    .line 179
    :cond_f
    const/high16 v13, 0x400000

    .line 180
    .line 181
    :goto_b
    or-int/2addr v0, v13

    .line 182
    :cond_10
    const/high16 v13, 0x6000000

    .line 183
    .line 184
    and-int/2addr v13, v12

    .line 185
    if-nez v13, :cond_12

    .line 186
    .line 187
    invoke-virtual {v11, v9}, Lz0/q;->c(Z)Z

    .line 188
    .line 189
    .line 190
    move-result v13

    .line 191
    if-eqz v13, :cond_11

    .line 192
    .line 193
    const/high16 v13, 0x4000000

    .line 194
    .line 195
    goto :goto_c

    .line 196
    :cond_11
    const/high16 v13, 0x2000000

    .line 197
    .line 198
    :goto_c
    or-int/2addr v0, v13

    .line 199
    :cond_12
    const/high16 v13, 0x30000000

    .line 200
    .line 201
    and-int/2addr v13, v12

    .line 202
    if-nez v13, :cond_14

    .line 203
    .line 204
    invoke-virtual {v11, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    move-result v13

    .line 208
    if-eqz v13, :cond_13

    .line 209
    .line 210
    const/high16 v13, 0x20000000

    .line 211
    .line 212
    goto :goto_d

    .line 213
    :cond_13
    const/high16 v13, 0x10000000

    .line 214
    .line 215
    :goto_d
    or-int/2addr v0, v13

    .line 216
    :cond_14
    const v13, 0x12492493

    .line 217
    .line 218
    .line 219
    and-int/2addr v13, v0

    .line 220
    const v15, 0x12492492

    .line 221
    .line 222
    .line 223
    if-ne v13, v15, :cond_16

    .line 224
    .line 225
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 226
    .line 227
    .line 228
    move-result v13

    .line 229
    if-nez v13, :cond_15

    .line 230
    .line 231
    goto :goto_e

    .line 232
    :cond_15
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 233
    .line 234
    .line 235
    move-object v7, v4

    .line 236
    move-object v8, v5

    .line 237
    goto/16 :goto_1d

    .line 238
    .line 239
    :cond_16
    :goto_e
    if-eqz v8, :cond_17

    .line 240
    .line 241
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 242
    .line 243
    .line 244
    move-result-object v13

    .line 245
    if-eqz v13, :cond_2c

    .line 246
    .line 247
    new-instance v0, Lla/g;

    .line 248
    .line 249
    move-object/from16 v11, p10

    .line 250
    .line 251
    invoke-direct/range {v0 .. v12}, Lla/g;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lla/m2;Ljava/lang/String;Lz0/D1;LI/c;ZZZZLmh/w;Lz0/D1;I)V

    .line 252
    .line 253
    .line 254
    iput-object v0, v13, Lz0/S0;->d:Loi/p;

    .line 255
    .line 256
    return-void

    .line 257
    :cond_17
    move-object v7, v4

    .line 258
    move-object v8, v5

    .line 259
    const-wide/16 v1, 0x0

    .line 260
    .line 261
    const/4 v9, 0x1

    .line 262
    invoke-static {v1, v2, v11, v9}, LRb/a;->a(JLz0/n;I)J

    .line 263
    .line 264
    .line 265
    move-result-wide v12

    .line 266
    sget-object v1, Lp1/o0;->h:Lz0/E1;

    .line 267
    .line 268
    invoke-virtual {v11, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object v1

    .line 272
    check-cast v1, LO1/c;

    .line 273
    .line 274
    invoke-interface {v1}, LO1/c;->getDensity()F

    .line 275
    .line 276
    .line 277
    move-result v1

    .line 278
    invoke-static {v11}, LRb/I;->e(Lz0/n;)Z

    .line 279
    .line 280
    .line 281
    move-result v2

    .line 282
    const v3, 0x3764750f

    .line 283
    .line 284
    .line 285
    invoke-virtual {v11, v3}, Lz0/q;->P(I)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {v11, v1}, Lz0/q;->d(F)Z

    .line 289
    .line 290
    .line 291
    move-result v3

    .line 292
    and-int/lit16 v4, v0, 0x1c00

    .line 293
    .line 294
    const/4 v15, 0x0

    .line 295
    if-ne v4, v14, :cond_18

    .line 296
    .line 297
    move v5, v9

    .line 298
    goto :goto_f

    .line 299
    :cond_18
    move v5, v15

    .line 300
    :goto_f
    or-int/2addr v3, v5

    .line 301
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object v5

    .line 305
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 306
    .line 307
    if-nez v3, :cond_19

    .line 308
    .line 309
    if-ne v5, v6, :cond_1a

    .line 310
    .line 311
    :cond_19
    new-instance v3, Lla/h;

    .line 312
    .line 313
    invoke-direct {v3, v7, v1}, Lla/h;-><init>(Lz0/D1;F)V

    .line 314
    .line 315
    .line 316
    invoke-static {v3}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 317
    .line 318
    .line 319
    move-result-object v5

    .line 320
    invoke-virtual {v11, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 321
    .line 322
    .line 323
    :cond_1a
    check-cast v5, Lz0/D1;

    .line 324
    .line 325
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 326
    .line 327
    .line 328
    const v3, 0x3764c842

    .line 329
    .line 330
    .line 331
    invoke-virtual {v11, v3}, Lz0/q;->P(I)V

    .line 332
    .line 333
    .line 334
    invoke-virtual {v11, v1}, Lz0/q;->d(F)Z

    .line 335
    .line 336
    .line 337
    move-result v3

    .line 338
    if-ne v4, v14, :cond_1b

    .line 339
    .line 340
    move/from16 v17, v9

    .line 341
    .line 342
    goto :goto_10

    .line 343
    :cond_1b
    move/from16 v17, v15

    .line 344
    .line 345
    :goto_10
    or-int v3, v3, v17

    .line 346
    .line 347
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 348
    .line 349
    .line 350
    move-result-object v9

    .line 351
    if-nez v3, :cond_1d

    .line 352
    .line 353
    if-ne v9, v6, :cond_1c

    .line 354
    .line 355
    goto :goto_11

    .line 356
    :cond_1c
    move-object/from16 v3, p10

    .line 357
    .line 358
    goto :goto_12

    .line 359
    :cond_1d
    :goto_11
    new-instance v9, Lla/i;

    .line 360
    .line 361
    move-object/from16 v3, p10

    .line 362
    .line 363
    invoke-direct {v9, v7, v3, v1}, Lla/i;-><init>(Lz0/D1;Lz0/D1;F)V

    .line 364
    .line 365
    .line 366
    invoke-virtual {v11, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 367
    .line 368
    .line 369
    :goto_12
    check-cast v9, Loi/a;

    .line 370
    .line 371
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 372
    .line 373
    .line 374
    sget-object v14, LO0/i$a;->a:LO0/i$a;

    .line 375
    .line 376
    const/high16 v15, 0x3f800000    # 1.0f

    .line 377
    .line 378
    move/from16 v18, v0

    .line 379
    .line 380
    invoke-static {v14, v15}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 381
    .line 382
    .line 383
    move-result-object v0

    .line 384
    const/4 v15, 0x0

    .line 385
    const/4 v3, 0x6

    .line 386
    invoke-static {v0, v10, v15, v3}, LGj/f;->k(LO0/i;Lmh/w;FI)LO0/i;

    .line 387
    .line 388
    .line 389
    move-result-object v0

    .line 390
    sget-object v3, LO0/c$a;->a:LO0/e;

    .line 391
    .line 392
    move-object/from16 v21, v5

    .line 393
    .line 394
    move/from16 v20, v15

    .line 395
    .line 396
    const/4 v15, 0x0

    .line 397
    invoke-static {v3, v15}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 398
    .line 399
    .line 400
    move-result-object v5

    .line 401
    move-wide/from16 v22, v12

    .line 402
    .line 403
    iget-wide v12, v11, Lz0/q;->T:J

    .line 404
    .line 405
    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    .line 406
    .line 407
    .line 408
    move-result v12

    .line 409
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 410
    .line 411
    .line 412
    move-result-object v13

    .line 413
    invoke-static {v0, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 414
    .line 415
    .line 416
    move-result-object v0

    .line 417
    sget-object v15, Lo1/g;->I:Lo1/g$a;

    .line 418
    .line 419
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 420
    .line 421
    .line 422
    sget-object v15, Lo1/g$a;->b:Lo1/E$a;

    .line 423
    .line 424
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 425
    .line 426
    .line 427
    iget-boolean v10, v11, Lz0/q;->S:Z

    .line 428
    .line 429
    if-eqz v10, :cond_1e

    .line 430
    .line 431
    invoke-virtual {v11, v15}, Lz0/q;->H(Loi/a;)V

    .line 432
    .line 433
    .line 434
    goto :goto_13

    .line 435
    :cond_1e
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 436
    .line 437
    .line 438
    :goto_13
    sget-object v10, Lo1/g$a;->f:Lo1/g$a$c;

    .line 439
    .line 440
    invoke-static {v5, v10, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 441
    .line 442
    .line 443
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 444
    .line 445
    invoke-static {v13, v5, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 446
    .line 447
    .line 448
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 449
    .line 450
    .line 451
    move-result-object v12

    .line 452
    sget-object v13, Lo1/g$a;->g:Lo1/g$a$b;

    .line 453
    .line 454
    invoke-static {v11, v12, v13}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 455
    .line 456
    .line 457
    sget-object v12, Lo1/g$a;->h:Lo1/g$a$a;

    .line 458
    .line 459
    invoke-static {v11, v12}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 460
    .line 461
    .line 462
    move-object/from16 v24, v9

    .line 463
    .line 464
    sget-object v9, Lo1/g$a;->d:Lo1/g$a$d;

    .line 465
    .line 466
    invoke-static {v0, v9, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 467
    .line 468
    .line 469
    move-object/from16 v25, v9

    .line 470
    .line 471
    const/high16 v0, 0x3f800000    # 1.0f

    .line 472
    .line 473
    invoke-static {v14, v0}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 474
    .line 475
    .line 476
    move-result-object v9

    .line 477
    const v0, 0x39a091b4

    .line 478
    .line 479
    .line 480
    invoke-virtual {v11, v0}, Lz0/q;->P(I)V

    .line 481
    .line 482
    .line 483
    const v0, 0xe000

    .line 484
    .line 485
    .line 486
    and-int v0, v18, v0

    .line 487
    .line 488
    move-object/from16 v26, v14

    .line 489
    .line 490
    const/16 v14, 0x4000

    .line 491
    .line 492
    if-eq v0, v14, :cond_20

    .line 493
    .line 494
    and-int v0, v18, v16

    .line 495
    .line 496
    if-eqz v0, :cond_1f

    .line 497
    .line 498
    invoke-virtual {v11, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 499
    .line 500
    .line 501
    move-result v0

    .line 502
    if-eqz v0, :cond_1f

    .line 503
    .line 504
    goto :goto_15

    .line 505
    :cond_1f
    const/4 v0, 0x0

    .line 506
    :goto_14
    const/16 v14, 0x800

    .line 507
    .line 508
    goto :goto_16

    .line 509
    :cond_20
    :goto_15
    const/4 v0, 0x1

    .line 510
    goto :goto_14

    .line 511
    :goto_16
    if-ne v4, v14, :cond_21

    .line 512
    .line 513
    const/4 v4, 0x1

    .line 514
    goto :goto_17

    .line 515
    :cond_21
    const/4 v4, 0x0

    .line 516
    :goto_17
    or-int/2addr v0, v4

    .line 517
    invoke-virtual {v11, v1}, Lz0/q;->d(F)Z

    .line 518
    .line 519
    .line 520
    move-result v4

    .line 521
    or-int/2addr v0, v4

    .line 522
    invoke-virtual {v11, v2}, Lz0/q;->c(Z)Z

    .line 523
    .line 524
    .line 525
    move-result v4

    .line 526
    or-int/2addr v0, v4

    .line 527
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 528
    .line 529
    .line 530
    move-result-object v4

    .line 531
    if-nez v0, :cond_22

    .line 532
    .line 533
    if-ne v4, v6, :cond_23

    .line 534
    .line 535
    :cond_22
    new-instance v4, Lla/j;

    .line 536
    .line 537
    invoke-direct {v4, v8, v7, v1, v2}, Lla/j;-><init>(LI/c;Lz0/D1;FZ)V

    .line 538
    .line 539
    .line 540
    invoke-virtual {v11, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 541
    .line 542
    .line 543
    :cond_23
    check-cast v4, Loi/l;

    .line 544
    .line 545
    const/4 v0, 0x0

    .line 546
    invoke-virtual {v11, v0}, Lz0/q;->Y(Z)V

    .line 547
    .line 548
    .line 549
    invoke-static {v9, v4}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 550
    .line 551
    .line 552
    move-result-object v2

    .line 553
    invoke-static {v3, v0}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 554
    .line 555
    .line 556
    move-result-object v3

    .line 557
    move/from16 p11, v1

    .line 558
    .line 559
    iget-wide v0, v11, Lz0/q;->T:J

    .line 560
    .line 561
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 562
    .line 563
    .line 564
    move-result v0

    .line 565
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 566
    .line 567
    .line 568
    move-result-object v1

    .line 569
    invoke-static {v2, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 570
    .line 571
    .line 572
    move-result-object v2

    .line 573
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 574
    .line 575
    .line 576
    iget-boolean v4, v11, Lz0/q;->S:Z

    .line 577
    .line 578
    if-eqz v4, :cond_24

    .line 579
    .line 580
    invoke-virtual {v11, v15}, Lz0/q;->H(Loi/a;)V

    .line 581
    .line 582
    .line 583
    goto :goto_18

    .line 584
    :cond_24
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 585
    .line 586
    .line 587
    :goto_18
    invoke-static {v3, v10, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 588
    .line 589
    .line 590
    invoke-static {v1, v5, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 591
    .line 592
    .line 593
    invoke-static {v0, v11, v13, v11, v12}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 594
    .line 595
    .line 596
    move-object/from16 v0, v25

    .line 597
    .line 598
    invoke-static {v2, v0, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 599
    .line 600
    .line 601
    invoke-virtual {v8}, LI/c;->d()Ljava/lang/Object;

    .line 602
    .line 603
    .line 604
    move-result-object v0

    .line 605
    check-cast v0, Ljava/lang/Number;

    .line 606
    .line 607
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 608
    .line 609
    .line 610
    move-result v0

    .line 611
    div-float v0, v0, p11

    .line 612
    .line 613
    cmpg-float v1, v0, v20

    .line 614
    .line 615
    if-gez v1, :cond_25

    .line 616
    .line 617
    move/from16 v15, v20

    .line 618
    .line 619
    goto :goto_19

    .line 620
    :cond_25
    move v15, v0

    .line 621
    :goto_19
    const v0, 0x3b03126f    # 0.002f

    .line 622
    .line 623
    .line 624
    mul-float/2addr v15, v0

    .line 625
    const/high16 v19, 0x3f800000    # 1.0f

    .line 626
    .line 627
    add-float v5, v15, v19

    .line 628
    .line 629
    sget-object v0, LRb/n;->n:Lz0/E1;

    .line 630
    .line 631
    move-object/from16 v9, v24

    .line 632
    .line 633
    invoke-virtual {v0, v9}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 634
    .line 635
    .line 636
    move-result-object v9

    .line 637
    new-instance v0, Lla/H;

    .line 638
    .line 639
    move-object/from16 v2, p0

    .line 640
    .line 641
    move-object/from16 v3, p1

    .line 642
    .line 643
    move-object/from16 v4, p2

    .line 644
    .line 645
    move/from16 v1, p6

    .line 646
    .line 647
    move-object v10, v6

    .line 648
    move-object/from16 v12, v21

    .line 649
    .line 650
    move/from16 v6, p5

    .line 651
    .line 652
    invoke-direct/range {v0 .. v6}, Lla/H;-><init>(ZLcom/apple/android/music/mediaapi/models/MediaEntity;Lla/m2;Ljava/lang/String;FZ)V

    .line 653
    .line 654
    .line 655
    const v1, 0x7f2c9cb2

    .line 656
    .line 657
    .line 658
    const/4 v2, 0x1

    .line 659
    invoke-static {v1, v2, v0, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 660
    .line 661
    .line 662
    move-result-object v0

    .line 663
    const/16 v1, 0x38

    .line 664
    .line 665
    invoke-static {v9, v0, v11, v1}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 666
    .line 667
    .line 668
    invoke-virtual {v11, v2}, Lz0/q;->Y(Z)V

    .line 669
    .line 670
    .line 671
    const v0, 0x39a33d51

    .line 672
    .line 673
    .line 674
    invoke-virtual {v11, v0}, Lz0/q;->P(I)V

    .line 675
    .line 676
    .line 677
    if-nez p8, :cond_2b

    .line 678
    .line 679
    const/high16 v0, 0x40400000    # 3.0f

    .line 680
    .line 681
    if-eqz p6, :cond_26

    .line 682
    .line 683
    goto :goto_1a

    .line 684
    :cond_26
    if-eqz p5, :cond_27

    .line 685
    .line 686
    goto :goto_1a

    .line 687
    :cond_27
    const/high16 v0, 0x40000000    # 2.0f

    .line 688
    .line 689
    :goto_1a
    if-eqz p5, :cond_28

    .line 690
    .line 691
    const/high16 v1, 0x3f000000    # 0.5f

    .line 692
    .line 693
    goto :goto_1b

    .line 694
    :cond_28
    const/high16 v1, 0x3f800000    # 1.0f

    .line 695
    .line 696
    :goto_1b
    sget-object v2, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:Lz0/T;

    .line 697
    .line 698
    invoke-virtual {v11, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 699
    .line 700
    .line 701
    move-result-object v2

    .line 702
    check-cast v2, Landroid/content/res/Configuration;

    .line 703
    .line 704
    iget v2, v2, Landroid/content/res/Configuration;->screenWidthDp:I

    .line 705
    .line 706
    int-to-float v2, v2

    .line 707
    mul-float/2addr v2, v1

    .line 708
    const/high16 v1, 0x3f800000    # 1.0f

    .line 709
    .line 710
    add-float/2addr v0, v1

    .line 711
    mul-float/2addr v0, v2

    .line 712
    move-object/from16 v2, v26

    .line 713
    .line 714
    invoke-static {v2, v1}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 715
    .line 716
    .line 717
    move-result-object v1

    .line 718
    invoke-static {v1, v0}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 719
    .line 720
    .line 721
    move-result-object v0

    .line 722
    const v1, 0x39a3d269

    .line 723
    .line 724
    .line 725
    invoke-virtual {v11, v1}, Lz0/q;->P(I)V

    .line 726
    .line 727
    .line 728
    invoke-virtual {v11, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 729
    .line 730
    .line 731
    move-result v1

    .line 732
    move-wide/from16 v2, v22

    .line 733
    .line 734
    invoke-virtual {v11, v2, v3}, Lz0/q;->f(J)Z

    .line 735
    .line 736
    .line 737
    move-result v4

    .line 738
    or-int/2addr v1, v4

    .line 739
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 740
    .line 741
    .line 742
    move-result-object v4

    .line 743
    if-nez v1, :cond_29

    .line 744
    .line 745
    if-ne v4, v10, :cond_2a

    .line 746
    .line 747
    :cond_29
    new-instance v4, Lla/k;

    .line 748
    .line 749
    invoke-direct {v4, v2, v3, v12}, Lla/k;-><init>(JLz0/D1;)V

    .line 750
    .line 751
    .line 752
    invoke-virtual {v11, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 753
    .line 754
    .line 755
    :cond_2a
    check-cast v4, Loi/l;

    .line 756
    .line 757
    const/4 v15, 0x0

    .line 758
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 759
    .line 760
    .line 761
    invoke-static {v0, v4}, LS0/l;->a(LO0/i;Loi/l;)LO0/i;

    .line 762
    .line 763
    .line 764
    move-result-object v0

    .line 765
    invoke-static {v0, v11, v15}, LS/l;->a(LO0/i;Lz0/n;I)V

    .line 766
    .line 767
    .line 768
    goto :goto_1c

    .line 769
    :cond_2b
    const/4 v15, 0x0

    .line 770
    :goto_1c
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 771
    .line 772
    .line 773
    const/4 v2, 0x1

    .line 774
    invoke-virtual {v11, v2}, Lz0/q;->Y(Z)V

    .line 775
    .line 776
    .line 777
    :goto_1d
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 778
    .line 779
    .line 780
    move-result-object v13

    .line 781
    if-eqz v13, :cond_2c

    .line 782
    .line 783
    new-instance v0, Lla/l;

    .line 784
    .line 785
    move-object/from16 v1, p0

    .line 786
    .line 787
    move-object/from16 v2, p1

    .line 788
    .line 789
    move-object/from16 v3, p2

    .line 790
    .line 791
    move/from16 v6, p5

    .line 792
    .line 793
    move/from16 v9, p8

    .line 794
    .line 795
    move-object/from16 v10, p9

    .line 796
    .line 797
    move-object/from16 v11, p10

    .line 798
    .line 799
    move/from16 v12, p12

    .line 800
    .line 801
    move-object v4, v7

    .line 802
    move-object v5, v8

    .line 803
    move/from16 v7, p6

    .line 804
    .line 805
    move/from16 v8, p7

    .line 806
    .line 807
    invoke-direct/range {v0 .. v12}, Lla/l;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lla/m2;Ljava/lang/String;Lz0/D1;LI/c;ZZZZLmh/w;Lz0/D1;I)V

    .line 808
    .line 809
    .line 810
    iput-object v0, v13, Lz0/S0;->d:Loi/p;

    .line 811
    .line 812
    :cond_2c
    return-void
.end method

.method public static final c(Lcom/apple/android/music/profiles2/ArtistViewModel;Lcom/apple/android/music/collection/mediaapi/controller/b;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lla/m2;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmh/w;Lla/d;Lz0/n;I)V
    .locals 48

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p2

    .line 4
    .line 5
    move-object/from16 v4, p3

    .line 6
    .line 7
    move/from16 v0, p4

    .line 8
    .line 9
    move-object/from16 v7, p6

    .line 10
    .line 11
    move-object/from16 v15, p7

    .line 12
    .line 13
    move-object/from16 v3, p9

    .line 14
    .line 15
    const v5, -0x727e306d    # -8.0002105E-31f

    .line 16
    .line 17
    .line 18
    move-object/from16 v6, p10

    .line 19
    .line 20
    invoke-interface {v6, v5}, Lz0/n;->i(I)Lz0/q;

    .line 21
    .line 22
    .line 23
    move-result-object v11

    .line 24
    invoke-virtual {v11, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v5

    .line 28
    const/4 v6, 0x2

    .line 29
    if-eqz v5, :cond_0

    .line 30
    .line 31
    const/4 v5, 0x4

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move v5, v6

    .line 34
    :goto_0
    or-int v5, p11, v5

    .line 35
    .line 36
    move-object/from16 v14, p1

    .line 37
    .line 38
    invoke-virtual {v11, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v8

    .line 42
    if-eqz v8, :cond_1

    .line 43
    .line 44
    const/16 v8, 0x20

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    const/16 v8, 0x10

    .line 48
    .line 49
    :goto_1
    or-int/2addr v5, v8

    .line 50
    invoke-virtual {v11, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v8

    .line 54
    if-eqz v8, :cond_2

    .line 55
    .line 56
    const/16 v8, 0x100

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_2
    const/16 v8, 0x80

    .line 60
    .line 61
    :goto_2
    or-int/2addr v5, v8

    .line 62
    invoke-virtual {v11, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v8

    .line 66
    if-eqz v8, :cond_3

    .line 67
    .line 68
    const/16 v8, 0x800

    .line 69
    .line 70
    goto :goto_3

    .line 71
    :cond_3
    const/16 v8, 0x400

    .line 72
    .line 73
    :goto_3
    or-int/2addr v5, v8

    .line 74
    invoke-virtual {v11, v0}, Lz0/q;->c(Z)Z

    .line 75
    .line 76
    .line 77
    move-result v8

    .line 78
    if-eqz v8, :cond_4

    .line 79
    .line 80
    const/16 v8, 0x4000

    .line 81
    .line 82
    goto :goto_4

    .line 83
    :cond_4
    const/16 v8, 0x2000

    .line 84
    .line 85
    :goto_4
    or-int/2addr v5, v8

    .line 86
    move-object/from16 v8, p5

    .line 87
    .line 88
    invoke-virtual {v11, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v10

    .line 92
    if-eqz v10, :cond_5

    .line 93
    .line 94
    const/high16 v10, 0x20000

    .line 95
    .line 96
    goto :goto_5

    .line 97
    :cond_5
    const/high16 v10, 0x10000

    .line 98
    .line 99
    :goto_5
    or-int/2addr v5, v10

    .line 100
    invoke-virtual {v11, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v10

    .line 104
    if-eqz v10, :cond_6

    .line 105
    .line 106
    const/high16 v10, 0x100000

    .line 107
    .line 108
    goto :goto_6

    .line 109
    :cond_6
    const/high16 v10, 0x80000

    .line 110
    .line 111
    :goto_6
    or-int/2addr v5, v10

    .line 112
    invoke-virtual {v11, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v10

    .line 116
    if-eqz v10, :cond_7

    .line 117
    .line 118
    const/high16 v10, 0x800000

    .line 119
    .line 120
    goto :goto_7

    .line 121
    :cond_7
    const/high16 v10, 0x400000

    .line 122
    .line 123
    :goto_7
    or-int/2addr v5, v10

    .line 124
    move-object/from16 v10, p8

    .line 125
    .line 126
    invoke-virtual {v11, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v16

    .line 130
    if-eqz v16, :cond_8

    .line 131
    .line 132
    const/high16 v16, 0x4000000

    .line 133
    .line 134
    goto :goto_8

    .line 135
    :cond_8
    const/high16 v16, 0x2000000

    .line 136
    .line 137
    :goto_8
    or-int v5, v5, v16

    .line 138
    .line 139
    invoke-virtual {v11, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result v16

    .line 143
    if-eqz v16, :cond_9

    .line 144
    .line 145
    const/high16 v16, 0x20000000

    .line 146
    .line 147
    goto :goto_9

    .line 148
    :cond_9
    const/high16 v16, 0x10000000

    .line 149
    .line 150
    :goto_9
    or-int v5, v5, v16

    .line 151
    .line 152
    const v16, 0x12492493

    .line 153
    .line 154
    .line 155
    and-int v9, v5, v16

    .line 156
    .line 157
    const v12, 0x12492492

    .line 158
    .line 159
    .line 160
    if-ne v9, v12, :cond_b

    .line 161
    .line 162
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 163
    .line 164
    .line 165
    move-result v9

    .line 166
    if-nez v9, :cond_a

    .line 167
    .line 168
    goto :goto_a

    .line 169
    :cond_a
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 170
    .line 171
    .line 172
    goto/16 :goto_28

    .line 173
    .line 174
    :cond_b
    :goto_a
    invoke-static {v11}, LRb/I;->a(Lz0/n;)Z

    .line 175
    .line 176
    .line 177
    move-result v7

    .line 178
    sget-object v9, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:Lz0/T;

    .line 179
    .line 180
    invoke-virtual {v11, v9}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v9

    .line 184
    check-cast v9, Landroid/content/res/Configuration;

    .line 185
    .line 186
    iget v9, v9, Landroid/content/res/Configuration;->orientation:I

    .line 187
    .line 188
    const/4 v13, 0x0

    .line 189
    if-ne v9, v6, :cond_c

    .line 190
    .line 191
    const/4 v6, 0x1

    .line 192
    goto :goto_b

    .line 193
    :cond_c
    move v6, v13

    .line 194
    :goto_b
    if-eqz v7, :cond_d

    .line 195
    .line 196
    if-eqz v6, :cond_d

    .line 197
    .line 198
    const/4 v6, 0x1

    .line 199
    goto :goto_c

    .line 200
    :cond_d
    move v6, v13

    .line 201
    :goto_c
    iget-object v9, v4, Lla/m2;->a:Ljava/lang/String;

    .line 202
    .line 203
    if-eqz v9, :cond_f

    .line 204
    .line 205
    invoke-static {v9}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 206
    .line 207
    .line 208
    move-result v20

    .line 209
    if-eqz v20, :cond_e

    .line 210
    .line 211
    goto :goto_d

    .line 212
    :cond_e
    move/from16 v20, v13

    .line 213
    .line 214
    goto :goto_e

    .line 215
    :cond_f
    :goto_d
    const/16 v20, 0x1

    .line 216
    .line 217
    :goto_e
    if-eqz v7, :cond_11

    .line 218
    .line 219
    if-eqz v0, :cond_10

    .line 220
    .line 221
    if-eqz v9, :cond_10

    .line 222
    .line 223
    invoke-static {v9}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 224
    .line 225
    .line 226
    move-result v21

    .line 227
    if-eqz v21, :cond_11

    .line 228
    .line 229
    :cond_10
    const/16 v21, 0x1

    .line 230
    .line 231
    goto :goto_f

    .line 232
    :cond_11
    move/from16 v21, v13

    .line 233
    .line 234
    :goto_f
    if-nez v7, :cond_14

    .line 235
    .line 236
    if-eqz v9, :cond_12

    .line 237
    .line 238
    invoke-static {v9}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 239
    .line 240
    .line 241
    move-result v9

    .line 242
    if-eqz v9, :cond_14

    .line 243
    .line 244
    :cond_12
    if-eqz p6, :cond_13

    .line 245
    .line 246
    invoke-static/range {p6 .. p6}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 247
    .line 248
    .line 249
    move-result v9

    .line 250
    if-eqz v9, :cond_14

    .line 251
    .line 252
    :cond_13
    const/16 v22, 0x1

    .line 253
    .line 254
    goto :goto_10

    .line 255
    :cond_14
    move/from16 v22, v13

    .line 256
    .line 257
    :goto_10
    const/4 v9, 0x3

    .line 258
    invoke-static {v13, v11, v9}, LU/O;->a(ILz0/n;I)LU/L;

    .line 259
    .line 260
    .line 261
    move-result-object v9

    .line 262
    invoke-static {v9, v11}, LNj/K;->h(LU/L;Lz0/n;)Lz0/D1;

    .line 263
    .line 264
    .line 265
    move-result-object v8

    .line 266
    const v12, 0x150ca8f7

    .line 267
    .line 268
    .line 269
    invoke-virtual {v11, v12}, Lz0/q;->P(I)V

    .line 270
    .line 271
    .line 272
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object v12

    .line 276
    sget-object v13, Lz0/n$a;->a:Lz0/n$a$a;

    .line 277
    .line 278
    if-ne v12, v13, :cond_15

    .line 279
    .line 280
    const/4 v12, 0x0

    .line 281
    invoke-static {v12}, LI/e;->a(F)LI/c;

    .line 282
    .line 283
    .line 284
    move-result-object v12

    .line 285
    invoke-virtual {v11, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 286
    .line 287
    .line 288
    :cond_15
    check-cast v12, LI/c;

    .line 289
    .line 290
    const/4 v0, 0x0

    .line 291
    invoke-virtual {v11, v0}, Lz0/q;->Y(Z)V

    .line 292
    .line 293
    .line 294
    invoke-static {v9, v12, v11}, LNj/K;->i(LU/L;LI/c;Lz0/n;)Lla/x1;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    move/from16 v25, v5

    .line 299
    .line 300
    const-wide/16 v4, 0x0

    .line 301
    .line 302
    const/4 v2, 0x1

    .line 303
    invoke-static {v4, v5, v11, v2}, LRb/a;->a(JLz0/n;I)J

    .line 304
    .line 305
    .line 306
    move-result-wide v4

    .line 307
    move-object/from16 v23, v12

    .line 308
    .line 309
    const/4 v12, 0x0

    .line 310
    move-object/from16 v26, v13

    .line 311
    .line 312
    const/4 v13, 0x4

    .line 313
    move/from16 v24, v6

    .line 314
    .line 315
    move-object/from16 v27, v9

    .line 316
    .line 317
    move-object/from16 v6, v23

    .line 318
    .line 319
    const/high16 v17, 0x4000000

    .line 320
    .line 321
    const/16 v18, 0x800

    .line 322
    .line 323
    move/from16 v23, v2

    .line 324
    .line 325
    move-wide v9, v4

    .line 326
    move-object/from16 v4, v26

    .line 327
    .line 328
    const/high16 v2, 0x20000

    .line 329
    .line 330
    const/4 v5, 0x0

    .line 331
    invoke-static/range {v8 .. v13}, LNj/K;->j(Lz0/D1;JLz0/n;II)Lz0/D1;

    .line 332
    .line 333
    .line 334
    move-result-object v9

    .line 335
    invoke-static {v11}, Lt3/a;->a(Lz0/n;)Landroidx/lifecycle/g0;

    .line 336
    .line 337
    .line 338
    move-result-object v10

    .line 339
    if-eqz v10, :cond_38

    .line 340
    .line 341
    instance-of v12, v10, Landroidx/lifecycle/q;

    .line 342
    .line 343
    if-eqz v12, :cond_16

    .line 344
    .line 345
    move-object v12, v10

    .line 346
    check-cast v12, Landroidx/lifecycle/q;

    .line 347
    .line 348
    invoke-interface {v12}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 349
    .line 350
    .line 351
    move-result-object v12

    .line 352
    goto :goto_11

    .line 353
    :cond_16
    sget-object v12, Ls3/a$a;->b:Ls3/a$a;

    .line 354
    .line 355
    :goto_11
    sget-object v13, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 356
    .line 357
    const-class v2, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 358
    .line 359
    invoke-virtual {v13, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 360
    .line 361
    .line 362
    move-result-object v2

    .line 363
    invoke-static {v2, v10, v12, v11}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 364
    .line 365
    .line 366
    move-result-object v2

    .line 367
    check-cast v2, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 368
    .line 369
    const v10, 0x150d4d3b

    .line 370
    .line 371
    .line 372
    invoke-virtual {v11, v10}, Lz0/q;->P(I)V

    .line 373
    .line 374
    .line 375
    invoke-virtual {v11, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 376
    .line 377
    .line 378
    move-result v10

    .line 379
    invoke-virtual {v11, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 380
    .line 381
    .line 382
    move-result v12

    .line 383
    or-int/2addr v10, v12

    .line 384
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 385
    .line 386
    .line 387
    move-result-object v12

    .line 388
    const/4 v13, 0x0

    .line 389
    if-nez v10, :cond_17

    .line 390
    .line 391
    if-ne v12, v4, :cond_18

    .line 392
    .line 393
    :cond_17
    new-instance v12, Lla/I$a;

    .line 394
    .line 395
    invoke-direct {v12, v9, v2, v13}, Lla/I$a;-><init>(Lz0/D1;Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 396
    .line 397
    .line 398
    invoke-virtual {v11, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 399
    .line 400
    .line 401
    :cond_18
    check-cast v12, Loi/p;

    .line 402
    .line 403
    invoke-virtual {v11, v5}, Lz0/q;->Y(Z)V

    .line 404
    .line 405
    .line 406
    invoke-static {v2, v9, v12, v11}, Lz0/V;->f(Ljava/lang/Object;Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 407
    .line 408
    .line 409
    const v10, 0x150dcbae

    .line 410
    .line 411
    .line 412
    invoke-virtual {v11, v10}, Lz0/q;->P(I)V

    .line 413
    .line 414
    .line 415
    invoke-virtual {v11, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 416
    .line 417
    .line 418
    move-result v10

    .line 419
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 420
    .line 421
    .line 422
    move-result-object v12

    .line 423
    if-nez v10, :cond_19

    .line 424
    .line 425
    if-ne v12, v4, :cond_1a

    .line 426
    .line 427
    :cond_19
    new-instance v12, LBa/c0;

    .line 428
    .line 429
    const/16 v10, 0xa

    .line 430
    .line 431
    invoke-direct {v12, v2, v10}, LBa/c0;-><init>(Ljava/lang/Object;I)V

    .line 432
    .line 433
    .line 434
    invoke-virtual {v11, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 435
    .line 436
    .line 437
    :cond_1a
    check-cast v12, Loi/l;

    .line 438
    .line 439
    invoke-virtual {v11, v5}, Lz0/q;->Y(Z)V

    .line 440
    .line 441
    .line 442
    invoke-static {v2, v12, v11}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 443
    .line 444
    .line 445
    sget-object v2, LRb/n;->c:Lz0/E1;

    .line 446
    .line 447
    invoke-virtual {v11, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 448
    .line 449
    .line 450
    move-result-object v10

    .line 451
    check-cast v10, Lbc/l;

    .line 452
    .line 453
    iget v10, v10, Lbc/l;->b:F

    .line 454
    .line 455
    const v12, 0x150e02b1

    .line 456
    .line 457
    .line 458
    invoke-virtual {v11, v12}, Lz0/q;->P(I)V

    .line 459
    .line 460
    .line 461
    if-eqz v7, :cond_1b

    .line 462
    .line 463
    invoke-virtual {v11, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 464
    .line 465
    .line 466
    move-result-object v26

    .line 467
    const/16 v28, 0x6

    .line 468
    .line 469
    move-object/from16 v12, v26

    .line 470
    .line 471
    check-cast v12, Lbc/l;

    .line 472
    .line 473
    iget-object v12, v12, Lbc/l;->a:Loi/q;

    .line 474
    .line 475
    sget-object v13, LW8/c;->a:LW8/c;

    .line 476
    .line 477
    invoke-static/range {v28 .. v28}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 478
    .line 479
    .line 480
    move-result-object v5

    .line 481
    invoke-interface {v12, v13, v11, v5}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 482
    .line 483
    .line 484
    move-result-object v5

    .line 485
    check-cast v5, LW8/b;

    .line 486
    .line 487
    iget v5, v5, LW8/b;->c:F

    .line 488
    .line 489
    float-to-int v12, v5

    .line 490
    const/4 v5, 0x0

    .line 491
    goto :goto_12

    .line 492
    :cond_1b
    const/16 v28, 0x6

    .line 493
    .line 494
    move/from16 v12, v23

    .line 495
    .line 496
    :goto_12
    invoke-virtual {v11, v5}, Lz0/q;->Y(Z)V

    .line 497
    .line 498
    .line 499
    invoke-virtual {v11, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 500
    .line 501
    .line 502
    move-result-object v5

    .line 503
    check-cast v5, Lbc/l;

    .line 504
    .line 505
    iget-object v5, v5, Lbc/l;->D:Lbc/z;

    .line 506
    .line 507
    iget v5, v5, Lbc/z;->b:I

    .line 508
    .line 509
    const v13, 0x150e3d71

    .line 510
    .line 511
    .line 512
    invoke-virtual {v11, v13}, Lz0/q;->P(I)V

    .line 513
    .line 514
    .line 515
    if-eqz v7, :cond_1c

    .line 516
    .line 517
    invoke-virtual {v11, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 518
    .line 519
    .line 520
    move-result-object v13

    .line 521
    check-cast v13, Lbc/l;

    .line 522
    .line 523
    iget-object v13, v13, Lbc/l;->a:Loi/q;

    .line 524
    .line 525
    move/from16 v29, v5

    .line 526
    .line 527
    sget-object v5, LW8/c;->d:LW8/c;

    .line 528
    .line 529
    move-object/from16 v30, v6

    .line 530
    .line 531
    invoke-static/range {v28 .. v28}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 532
    .line 533
    .line 534
    move-result-object v6

    .line 535
    invoke-interface {v13, v5, v11, v6}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 536
    .line 537
    .line 538
    move-result-object v5

    .line 539
    check-cast v5, LW8/b;

    .line 540
    .line 541
    iget v5, v5, LW8/b;->c:F

    .line 542
    .line 543
    float-to-int v5, v5

    .line 544
    :goto_13
    const/4 v6, 0x0

    .line 545
    goto :goto_14

    .line 546
    :cond_1c
    move/from16 v29, v5

    .line 547
    .line 548
    move-object/from16 v30, v6

    .line 549
    .line 550
    move/from16 v5, v23

    .line 551
    .line 552
    goto :goto_13

    .line 553
    :goto_14
    invoke-virtual {v11, v6}, Lz0/q;->Y(Z)V

    .line 554
    .line 555
    .line 556
    if-eqz v7, :cond_1d

    .line 557
    .line 558
    if-nez v24, :cond_1d

    .line 559
    .line 560
    invoke-static/range {v28 .. v28}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 561
    .line 562
    .line 563
    move-result-object v6

    .line 564
    goto :goto_15

    .line 565
    :cond_1d
    const/4 v6, 0x0

    .line 566
    :goto_15
    invoke-virtual {v11, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 567
    .line 568
    .line 569
    move-result-object v2

    .line 570
    check-cast v2, Lbc/l;

    .line 571
    .line 572
    iget v2, v2, Lbc/l;->h:F

    .line 573
    .line 574
    invoke-virtual/range {p2 .. p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 575
    .line 576
    .line 577
    move-result-object v13

    .line 578
    move/from16 v28, v2

    .line 579
    .line 580
    if-eqz v13, :cond_1e

    .line 581
    .line 582
    const-string v2, "canvas"

    .line 583
    .line 584
    invoke-interface {v13, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 585
    .line 586
    .line 587
    move-result-object v2

    .line 588
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 589
    .line 590
    if-eqz v2, :cond_1e

    .line 591
    .line 592
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 593
    .line 594
    .line 595
    move-result-object v2

    .line 596
    goto :goto_16

    .line 597
    :cond_1e
    const/4 v2, 0x0

    .line 598
    :goto_16
    const v13, 0x150f0d6b

    .line 599
    .line 600
    .line 601
    invoke-virtual {v11, v13}, Lz0/q;->P(I)V

    .line 602
    .line 603
    .line 604
    const/high16 v13, 0x1c00000

    .line 605
    .line 606
    and-int v13, v25, v13

    .line 607
    .line 608
    move-object/from16 v31, v2

    .line 609
    .line 610
    const/high16 v2, 0x800000

    .line 611
    .line 612
    if-ne v13, v2, :cond_1f

    .line 613
    .line 614
    move/from16 v19, v23

    .line 615
    .line 616
    goto :goto_17

    .line 617
    :cond_1f
    const/16 v19, 0x0

    .line 618
    .line 619
    :goto_17
    const/high16 v32, 0x70000000

    .line 620
    .line 621
    and-int v15, v25, v32

    .line 622
    .line 623
    const/high16 v2, 0x20000000

    .line 624
    .line 625
    if-ne v15, v2, :cond_20

    .line 626
    .line 627
    move/from16 v16, v23

    .line 628
    .line 629
    goto :goto_18

    .line 630
    :cond_20
    const/16 v16, 0x0

    .line 631
    .line 632
    :goto_18
    or-int v16, v19, v16

    .line 633
    .line 634
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 635
    .line 636
    .line 637
    move-result-object v2

    .line 638
    if-nez v16, :cond_21

    .line 639
    .line 640
    if-ne v2, v4, :cond_23

    .line 641
    .line 642
    :cond_21
    if-nez p7, :cond_22

    .line 643
    .line 644
    const/4 v2, 0x0

    .line 645
    goto :goto_19

    .line 646
    :cond_22
    iget-object v2, v3, Lla/d;->j:LSa/p;

    .line 647
    .line 648
    :goto_19
    invoke-virtual {v11, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 649
    .line 650
    .line 651
    :cond_23
    check-cast v2, Loi/a;

    .line 652
    .line 653
    move-object/from16 v16, v2

    .line 654
    .line 655
    const/4 v2, 0x0

    .line 656
    invoke-virtual {v11, v2}, Lz0/q;->Y(Z)V

    .line 657
    .line 658
    .line 659
    const v2, 0x150f1cc4

    .line 660
    .line 661
    .line 662
    invoke-virtual {v11, v2}, Lz0/q;->P(I)V

    .line 663
    .line 664
    .line 665
    const/16 v2, 0x1b0

    .line 666
    .line 667
    if-nez v20, :cond_24

    .line 668
    .line 669
    sget-object v3, LBa/j0;->a:LBa/j0;

    .line 670
    .line 671
    move/from16 v33, v15

    .line 672
    .line 673
    move-object/from16 v15, v27

    .line 674
    .line 675
    invoke-virtual {v3, v15, v11, v2}, LBa/j0;->g(LU/L;Lz0/n;I)V

    .line 676
    .line 677
    .line 678
    :goto_1a
    const/4 v3, 0x0

    .line 679
    goto :goto_1b

    .line 680
    :cond_24
    move/from16 v33, v15

    .line 681
    .line 682
    move-object/from16 v15, v27

    .line 683
    .line 684
    goto :goto_1a

    .line 685
    :goto_1b
    invoke-virtual {v11, v3}, Lz0/q;->Y(Z)V

    .line 686
    .line 687
    .line 688
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 689
    .line 690
    move-object/from16 v27, v15

    .line 691
    .line 692
    const/high16 v15, 0x3f800000    # 1.0f

    .line 693
    .line 694
    invoke-static {v3, v15}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 695
    .line 696
    .line 697
    move-result-object v34

    .line 698
    invoke-static/range {v34 .. v34}, LKf/f;->g(LO0/i;)LO0/i;

    .line 699
    .line 700
    .line 701
    move-result-object v2

    .line 702
    const/4 v15, 0x0

    .line 703
    invoke-static {v2, v0, v15}, Lh1/f;->a(LO0/i;Lh1/a;Lh1/b;)LO0/i;

    .line 704
    .line 705
    .line 706
    move-result-object v0

    .line 707
    sget-object v2, LO0/c$a;->a:LO0/e;

    .line 708
    .line 709
    const/4 v15, 0x0

    .line 710
    invoke-static {v2, v15}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 711
    .line 712
    .line 713
    move-result-object v2

    .line 714
    move v15, v5

    .line 715
    move-object/from16 v35, v6

    .line 716
    .line 717
    iget-wide v5, v11, Lz0/q;->T:J

    .line 718
    .line 719
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    .line 720
    .line 721
    .line 722
    move-result v5

    .line 723
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 724
    .line 725
    .line 726
    move-result-object v6

    .line 727
    invoke-static {v0, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 728
    .line 729
    .line 730
    move-result-object v0

    .line 731
    sget-object v36, Lo1/g;->I:Lo1/g$a;

    .line 732
    .line 733
    invoke-virtual/range {v36 .. v36}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 734
    .line 735
    .line 736
    move-object/from16 v36, v3

    .line 737
    .line 738
    sget-object v3, Lo1/g$a;->b:Lo1/E$a;

    .line 739
    .line 740
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 741
    .line 742
    .line 743
    move/from16 v37, v5

    .line 744
    .line 745
    iget-boolean v5, v11, Lz0/q;->S:Z

    .line 746
    .line 747
    if-eqz v5, :cond_25

    .line 748
    .line 749
    invoke-virtual {v11, v3}, Lz0/q;->H(Loi/a;)V

    .line 750
    .line 751
    .line 752
    goto :goto_1c

    .line 753
    :cond_25
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 754
    .line 755
    .line 756
    :goto_1c
    sget-object v3, Lo1/g$a;->f:Lo1/g$a$c;

    .line 757
    .line 758
    invoke-static {v2, v3, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 759
    .line 760
    .line 761
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 762
    .line 763
    invoke-static {v6, v2, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 764
    .line 765
    .line 766
    invoke-static/range {v37 .. v37}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 767
    .line 768
    .line 769
    move-result-object v2

    .line 770
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 771
    .line 772
    invoke-static {v11, v2, v3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 773
    .line 774
    .line 775
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 776
    .line 777
    invoke-static {v11, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 778
    .line 779
    .line 780
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 781
    .line 782
    invoke-static {v0, v2, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 783
    .line 784
    .line 785
    sget-object v0, LS/q;->a:LS/q;

    .line 786
    .line 787
    sget-object v2, Lq3/c;->a:Lz0/O0;

    .line 788
    .line 789
    invoke-virtual {v11, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 790
    .line 791
    .line 792
    move-result-object v2

    .line 793
    check-cast v2, Landroidx/lifecycle/C;

    .line 794
    .line 795
    invoke-interface {v2}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 796
    .line 797
    .line 798
    move-result-object v2

    .line 799
    invoke-virtual {v2}, Landroidx/lifecycle/u;->c()LQj/l0;

    .line 800
    .line 801
    .line 802
    move-result-object v2

    .line 803
    invoke-static {v2, v11}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 804
    .line 805
    .line 806
    move-result-object v2

    .line 807
    invoke-virtual {v1}, Lcom/apple/android/music/profiles2/ArtistViewModel;->isHostHiddenFlow()LQj/x0;

    .line 808
    .line 809
    .line 810
    move-result-object v3

    .line 811
    invoke-static {v3, v11}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 812
    .line 813
    .line 814
    move-result-object v3

    .line 815
    invoke-virtual {v1}, Lcom/apple/android/music/profiles2/ArtistViewModel;->isPlayerExpandedFlow()LQj/x0;

    .line 816
    .line 817
    .line 818
    move-result-object v5

    .line 819
    invoke-static {v5, v11}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 820
    .line 821
    .line 822
    move-result-object v5

    .line 823
    const v6, -0x48bf7fca

    .line 824
    .line 825
    .line 826
    invoke-virtual {v11, v6}, Lz0/q;->P(I)V

    .line 827
    .line 828
    .line 829
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 830
    .line 831
    .line 832
    move-result-object v6

    .line 833
    if-ne v6, v4, :cond_26

    .line 834
    .line 835
    new-instance v6, Lcom/apple/android/music/player/c;

    .line 836
    .line 837
    invoke-direct {v6, v3, v5, v2}, Lcom/apple/android/music/player/c;-><init>(Lz0/t0;Lz0/t0;Lz0/t0;)V

    .line 838
    .line 839
    .line 840
    invoke-static {v6}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 841
    .line 842
    .line 843
    move-result-object v6

    .line 844
    invoke-virtual {v11, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 845
    .line 846
    .line 847
    :cond_26
    check-cast v6, Lz0/D1;

    .line 848
    .line 849
    const/4 v5, 0x0

    .line 850
    invoke-virtual {v11, v5}, Lz0/q;->Y(Z)V

    .line 851
    .line 852
    .line 853
    shr-int/lit8 v2, v25, 0x6

    .line 854
    .line 855
    and-int/lit8 v2, v2, 0x7e

    .line 856
    .line 857
    shr-int/lit8 v3, v25, 0xc

    .line 858
    .line 859
    and-int/lit16 v3, v3, 0x380

    .line 860
    .line 861
    or-int/2addr v2, v3

    .line 862
    const v3, 0x8000

    .line 863
    .line 864
    .line 865
    or-int/2addr v2, v3

    .line 866
    shl-int/lit8 v3, v25, 0x3

    .line 867
    .line 868
    and-int v3, v3, v32

    .line 869
    .line 870
    or-int/2addr v2, v3

    .line 871
    move-object/from16 v3, p3

    .line 872
    .line 873
    move v14, v2

    .line 874
    move-object v5, v8

    .line 875
    move/from16 v38, v10

    .line 876
    .line 877
    move/from16 v39, v12

    .line 878
    .line 879
    move/from16 v44, v13

    .line 880
    .line 881
    move/from16 v41, v15

    .line 882
    .line 883
    move-object/from16 v45, v16

    .line 884
    .line 885
    move/from16 v10, v22

    .line 886
    .line 887
    move/from16 v8, v24

    .line 888
    .line 889
    move/from16 v43, v28

    .line 890
    .line 891
    move/from16 v40, v29

    .line 892
    .line 893
    move-object/from16 v1, v31

    .line 894
    .line 895
    move-object/from16 v42, v35

    .line 896
    .line 897
    move-object/from16 v46, v36

    .line 898
    .line 899
    const/16 v26, 0x0

    .line 900
    .line 901
    move-object/from16 v2, p2

    .line 902
    .line 903
    move-object/from16 v16, v0

    .line 904
    .line 905
    move-object v0, v4

    .line 906
    move-object v12, v6

    .line 907
    move-object v15, v9

    .line 908
    move-object v13, v11

    .line 909
    move/from16 v9, v21

    .line 910
    .line 911
    move-object/from16 v6, v30

    .line 912
    .line 913
    move-object/from16 v4, p6

    .line 914
    .line 915
    move-object/from16 v11, p8

    .line 916
    .line 917
    invoke-static/range {v2 .. v14}, Lla/I;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lla/m2;Ljava/lang/String;Lz0/D1;LI/c;ZZZZLmh/w;Lz0/D1;Lz0/n;I)V

    .line 918
    .line 919
    .line 920
    move-object v12, v6

    .line 921
    move v5, v7

    .line 922
    move v6, v8

    .line 923
    move v7, v9

    .line 924
    move v8, v10

    .line 925
    move-object v3, v13

    .line 926
    invoke-virtual/range {v16 .. v16}, LS/q;->b()LO0/i;

    .line 927
    .line 928
    .line 929
    move-result-object v4

    .line 930
    const v9, -0x48becf50

    .line 931
    .line 932
    .line 933
    invoke-virtual {v3, v9}, Lz0/q;->P(I)V

    .line 934
    .line 935
    .line 936
    invoke-virtual {v3, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 937
    .line 938
    .line 939
    move-result v9

    .line 940
    invoke-virtual {v3}, Lz0/q;->A()Ljava/lang/Object;

    .line 941
    .line 942
    .line 943
    move-result-object v10

    .line 944
    if-nez v9, :cond_27

    .line 945
    .line 946
    if-ne v10, v0, :cond_28

    .line 947
    .line 948
    :cond_27
    new-instance v10, Lla/w;

    .line 949
    .line 950
    const/4 v9, 0x0

    .line 951
    invoke-direct {v10, v15, v9}, Lla/w;-><init>(Lz0/D1;I)V

    .line 952
    .line 953
    .line 954
    invoke-virtual {v3, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 955
    .line 956
    .line 957
    :cond_28
    check-cast v10, Loi/l;

    .line 958
    .line 959
    const/4 v15, 0x0

    .line 960
    invoke-virtual {v3, v15}, Lz0/q;->Y(Z)V

    .line 961
    .line 962
    .line 963
    invoke-static {v4, v10}, LS0/l;->a(LO0/i;Loi/l;)LO0/i;

    .line 964
    .line 965
    .line 966
    move-result-object v4

    .line 967
    invoke-static {v4, v3}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 968
    .line 969
    .line 970
    sget-object v4, LRb/n;->i:Lz0/E1;

    .line 971
    .line 972
    invoke-virtual {v3, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 973
    .line 974
    .line 975
    move-result-object v4

    .line 976
    check-cast v4, LN8/q;

    .line 977
    .line 978
    invoke-interface {v4}, LN8/q;->getMetricImpressionLogger()LN8/d;

    .line 979
    .line 980
    .line 981
    move-result-object v13

    .line 982
    const v4, -0x48beabb2

    .line 983
    .line 984
    .line 985
    invoke-virtual {v3, v4}, Lz0/q;->P(I)V

    .line 986
    .line 987
    .line 988
    invoke-virtual {v3, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 989
    .line 990
    .line 991
    move-result v1

    .line 992
    invoke-virtual {v3}, Lz0/q;->A()Ljava/lang/Object;

    .line 993
    .line 994
    .line 995
    move-result-object v4

    .line 996
    if-nez v1, :cond_29

    .line 997
    .line 998
    if-ne v4, v0, :cond_2c

    .line 999
    .line 1000
    :cond_29
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1001
    .line 1002
    .line 1003
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/controller/b;->t(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/collection/mediaapi/controller/b$b;

    .line 1004
    .line 1005
    .line 1006
    move-result-object v1

    .line 1007
    if-nez v1, :cond_2a

    .line 1008
    .line 1009
    move-object/from16 v1, v26

    .line 1010
    .line 1011
    goto :goto_1e

    .line 1012
    :cond_2a
    iget v1, v1, Lcom/apple/android/music/collection/mediaapi/controller/b$b;->a:I

    .line 1013
    .line 1014
    if-lez v1, :cond_2b

    .line 1015
    .line 1016
    const-string v1, "Nearby Shows"

    .line 1017
    .line 1018
    goto :goto_1d

    .line 1019
    :cond_2b
    const-string v1, "On Tour"

    .line 1020
    .line 1021
    :goto_1d
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 1022
    .line 1023
    new-instance v9, Lkotlin/Pair;

    .line 1024
    .line 1025
    invoke-direct {v9, v1, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1026
    .line 1027
    .line 1028
    invoke-static {v9}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 1029
    .line 1030
    .line 1031
    move-result-object v1

    .line 1032
    :goto_1e
    invoke-virtual {v3, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1033
    .line 1034
    .line 1035
    move-object v4, v1

    .line 1036
    :cond_2c
    move-object v10, v4

    .line 1037
    check-cast v10, Ljava/util/Map;

    .line 1038
    .line 1039
    const/4 v15, 0x0

    .line 1040
    invoke-virtual {v3, v15}, Lz0/q;->Y(Z)V

    .line 1041
    .line 1042
    .line 1043
    move-object/from16 v1, v46

    .line 1044
    .line 1045
    const/high16 v4, 0x3f800000    # 1.0f

    .line 1046
    .line 1047
    invoke-static {v1, v4}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 1048
    .line 1049
    .line 1050
    move-result-object v1

    .line 1051
    const v4, -0x48be92dc

    .line 1052
    .line 1053
    .line 1054
    invoke-virtual {v3, v4}, Lz0/q;->P(I)V

    .line 1055
    .line 1056
    .line 1057
    invoke-virtual {v3, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 1058
    .line 1059
    .line 1060
    move-result v4

    .line 1061
    invoke-virtual {v3}, Lz0/q;->A()Ljava/lang/Object;

    .line 1062
    .line 1063
    .line 1064
    move-result-object v9

    .line 1065
    if-nez v4, :cond_2d

    .line 1066
    .line 1067
    if-ne v9, v0, :cond_2e

    .line 1068
    .line 1069
    :cond_2d
    new-instance v9, Lla/x;

    .line 1070
    .line 1071
    const/4 v4, 0x0

    .line 1072
    invoke-direct {v9, v12, v4}, Lla/x;-><init>(LI/c;I)V

    .line 1073
    .line 1074
    .line 1075
    invoke-virtual {v3, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1076
    .line 1077
    .line 1078
    :cond_2e
    check-cast v9, Loi/l;

    .line 1079
    .line 1080
    const/4 v15, 0x0

    .line 1081
    invoke-virtual {v3, v15}, Lz0/q;->Y(Z)V

    .line 1082
    .line 1083
    .line 1084
    invoke-static {v1, v9}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 1085
    .line 1086
    .line 1087
    move-result-object v21

    .line 1088
    sget v1, Lla/I;->a:F

    .line 1089
    .line 1090
    if-nez v20, :cond_2f

    .line 1091
    .line 1092
    if-nez v7, :cond_2f

    .line 1093
    .line 1094
    const v4, 0x30ee7978

    .line 1095
    .line 1096
    .line 1097
    invoke-virtual {v3, v4}, Lz0/q;->P(I)V

    .line 1098
    .line 1099
    .line 1100
    sget-object v4, LSb/v;->a:LSb/v;

    .line 1101
    .line 1102
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1103
    .line 1104
    .line 1105
    const/16 v4, 0x36

    .line 1106
    .line 1107
    invoke-static {v1, v3, v4, v15}, LSb/v;->d(FLz0/n;II)LS/T0;

    .line 1108
    .line 1109
    .line 1110
    move-result-object v1

    .line 1111
    invoke-virtual {v3, v15}, Lz0/q;->Y(Z)V

    .line 1112
    .line 1113
    .line 1114
    const/4 v4, 0x1

    .line 1115
    :goto_1f
    move-object/from16 v22, v1

    .line 1116
    .line 1117
    goto :goto_20

    .line 1118
    :cond_2f
    const v4, 0x30f03da2

    .line 1119
    .line 1120
    .line 1121
    invoke-virtual {v3, v4}, Lz0/q;->P(I)V

    .line 1122
    .line 1123
    .line 1124
    sget-object v4, LSb/v;->a:LSb/v;

    .line 1125
    .line 1126
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1127
    .line 1128
    .line 1129
    const/4 v4, 0x1

    .line 1130
    const/16 v9, 0x1b0

    .line 1131
    .line 1132
    invoke-static {v15, v1, v3, v9, v4}, LSb/v;->e(ZFLz0/n;II)LS/T0;

    .line 1133
    .line 1134
    .line 1135
    move-result-object v1

    .line 1136
    invoke-virtual {v3, v15}, Lz0/q;->Y(Z)V

    .line 1137
    .line 1138
    .line 1139
    goto :goto_1f

    .line 1140
    :goto_20
    const v1, -0x48be5db7

    .line 1141
    .line 1142
    .line 1143
    invoke-virtual {v3, v1}, Lz0/q;->P(I)V

    .line 1144
    .line 1145
    .line 1146
    move-object/from16 v1, p0

    .line 1147
    .line 1148
    invoke-virtual {v3, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 1149
    .line 1150
    .line 1151
    move-result v9

    .line 1152
    invoke-virtual {v3, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 1153
    .line 1154
    .line 1155
    move-result v11

    .line 1156
    or-int/2addr v9, v11

    .line 1157
    const/high16 v11, 0x70000

    .line 1158
    .line 1159
    and-int v11, v25, v11

    .line 1160
    .line 1161
    const/high16 v12, 0x20000

    .line 1162
    .line 1163
    if-ne v11, v12, :cond_30

    .line 1164
    .line 1165
    move v12, v4

    .line 1166
    goto :goto_21

    .line 1167
    :cond_30
    move v12, v15

    .line 1168
    :goto_21
    or-int/2addr v9, v12

    .line 1169
    move/from16 v11, v25

    .line 1170
    .line 1171
    and-int/lit16 v12, v11, 0x1c00

    .line 1172
    .line 1173
    const/16 v14, 0x800

    .line 1174
    .line 1175
    if-ne v12, v14, :cond_31

    .line 1176
    .line 1177
    move v12, v4

    .line 1178
    goto :goto_22

    .line 1179
    :cond_31
    move v12, v15

    .line 1180
    :goto_22
    or-int/2addr v9, v12

    .line 1181
    invoke-virtual {v3, v5}, Lz0/q;->c(Z)Z

    .line 1182
    .line 1183
    .line 1184
    move-result v12

    .line 1185
    or-int/2addr v9, v12

    .line 1186
    invoke-virtual {v3, v6}, Lz0/q;->c(Z)Z

    .line 1187
    .line 1188
    .line 1189
    move-result v12

    .line 1190
    or-int/2addr v9, v12

    .line 1191
    invoke-virtual {v3, v7}, Lz0/q;->c(Z)Z

    .line 1192
    .line 1193
    .line 1194
    move-result v12

    .line 1195
    or-int/2addr v9, v12

    .line 1196
    invoke-virtual {v3, v8}, Lz0/q;->c(Z)Z

    .line 1197
    .line 1198
    .line 1199
    move-result v12

    .line 1200
    or-int/2addr v9, v12

    .line 1201
    move/from16 v14, v44

    .line 1202
    .line 1203
    const/high16 v12, 0x800000

    .line 1204
    .line 1205
    if-ne v14, v12, :cond_32

    .line 1206
    .line 1207
    move v12, v4

    .line 1208
    goto :goto_23

    .line 1209
    :cond_32
    move v12, v15

    .line 1210
    :goto_23
    or-int/2addr v9, v12

    .line 1211
    invoke-virtual {v3, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 1212
    .line 1213
    .line 1214
    move-result v12

    .line 1215
    or-int/2addr v9, v12

    .line 1216
    const/high16 v12, 0xe000000

    .line 1217
    .line 1218
    and-int/2addr v11, v12

    .line 1219
    const/high16 v12, 0x4000000

    .line 1220
    .line 1221
    if-ne v11, v12, :cond_33

    .line 1222
    .line 1223
    move v12, v4

    .line 1224
    goto :goto_24

    .line 1225
    :cond_33
    move v12, v15

    .line 1226
    :goto_24
    or-int/2addr v9, v12

    .line 1227
    move-object/from16 v12, v45

    .line 1228
    .line 1229
    invoke-virtual {v3, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 1230
    .line 1231
    .line 1232
    move-result v11

    .line 1233
    or-int/2addr v9, v11

    .line 1234
    invoke-virtual {v3, v13}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 1235
    .line 1236
    .line 1237
    move-result v11

    .line 1238
    or-int/2addr v9, v11

    .line 1239
    move/from16 v14, v33

    .line 1240
    .line 1241
    const/high16 v11, 0x20000000

    .line 1242
    .line 1243
    if-ne v14, v11, :cond_34

    .line 1244
    .line 1245
    move v11, v4

    .line 1246
    goto :goto_25

    .line 1247
    :cond_34
    move v11, v15

    .line 1248
    :goto_25
    or-int/2addr v9, v11

    .line 1249
    move/from16 v11, v38

    .line 1250
    .line 1251
    invoke-virtual {v3, v11}, Lz0/q;->d(F)Z

    .line 1252
    .line 1253
    .line 1254
    move-result v14

    .line 1255
    or-int/2addr v9, v14

    .line 1256
    move/from16 v14, v39

    .line 1257
    .line 1258
    invoke-virtual {v3, v14}, Lz0/q;->e(I)Z

    .line 1259
    .line 1260
    .line 1261
    move-result v16

    .line 1262
    or-int v9, v9, v16

    .line 1263
    .line 1264
    move/from16 v4, v40

    .line 1265
    .line 1266
    invoke-virtual {v3, v4}, Lz0/q;->e(I)Z

    .line 1267
    .line 1268
    .line 1269
    move-result v16

    .line 1270
    or-int v9, v9, v16

    .line 1271
    .line 1272
    move/from16 v15, v41

    .line 1273
    .line 1274
    invoke-virtual {v3, v15}, Lz0/q;->e(I)Z

    .line 1275
    .line 1276
    .line 1277
    move-result v16

    .line 1278
    or-int v9, v9, v16

    .line 1279
    .line 1280
    move-object/from16 v1, v42

    .line 1281
    .line 1282
    invoke-virtual {v3, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 1283
    .line 1284
    .line 1285
    move-result v16

    .line 1286
    or-int v9, v9, v16

    .line 1287
    .line 1288
    move-object/from16 v35, v1

    .line 1289
    .line 1290
    move/from16 v1, v43

    .line 1291
    .line 1292
    invoke-virtual {v3, v1}, Lz0/q;->d(F)Z

    .line 1293
    .line 1294
    .line 1295
    move-result v16

    .line 1296
    or-int v9, v9, v16

    .line 1297
    .line 1298
    move/from16 v28, v1

    .line 1299
    .line 1300
    invoke-virtual {v3}, Lz0/q;->A()Ljava/lang/Object;

    .line 1301
    .line 1302
    .line 1303
    move-result-object v1

    .line 1304
    if-nez v9, :cond_36

    .line 1305
    .line 1306
    if-ne v1, v0, :cond_35

    .line 1307
    .line 1308
    goto :goto_26

    .line 1309
    :cond_35
    move-object v11, v3

    .line 1310
    goto :goto_27

    .line 1311
    :cond_36
    :goto_26
    new-instance v0, Lla/y;

    .line 1312
    .line 1313
    move-object/from16 v1, p0

    .line 1314
    .line 1315
    move-object/from16 v9, p7

    .line 1316
    .line 1317
    move-object/from16 v47, v3

    .line 1318
    .line 1319
    move/from16 v17, v4

    .line 1320
    .line 1321
    move/from16 v16, v14

    .line 1322
    .line 1323
    move/from16 v18, v15

    .line 1324
    .line 1325
    move/from16 v20, v28

    .line 1326
    .line 1327
    move-object/from16 v19, v35

    .line 1328
    .line 1329
    move-object/from16 v4, p3

    .line 1330
    .line 1331
    move-object/from16 v3, p5

    .line 1332
    .line 1333
    move-object/from16 v14, p9

    .line 1334
    .line 1335
    move v15, v11

    .line 1336
    move-object/from16 v11, p8

    .line 1337
    .line 1338
    invoke-direct/range {v0 .. v20}, Lla/y;-><init>(Lcom/apple/android/music/profiles2/ArtistViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Lla/m2;ZZZZLjava/lang/String;Ljava/util/Map;Lmh/w;Loi/a;LN8/d;Lla/d;FIIILjava/lang/Integer;F)V

    .line 1339
    .line 1340
    .line 1341
    move-object/from16 v11, v47

    .line 1342
    .line 1343
    invoke-virtual {v11, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1344
    .line 1345
    .line 1346
    move-object v1, v0

    .line 1347
    :goto_27
    move-object v14, v1

    .line 1348
    check-cast v14, Loi/l;

    .line 1349
    .line 1350
    const/4 v15, 0x0

    .line 1351
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 1352
    .line 1353
    .line 1354
    const/4 v12, 0x0

    .line 1355
    const/4 v13, 0x0

    .line 1356
    const/4 v9, 0x0

    .line 1357
    const/4 v10, 0x0

    .line 1358
    move-object/from16 v47, v11

    .line 1359
    .line 1360
    const/4 v11, 0x0

    .line 1361
    const/16 v16, 0x0

    .line 1362
    .line 1363
    const/16 v17, 0x1f8

    .line 1364
    .line 1365
    move-object/from16 v6, v21

    .line 1366
    .line 1367
    move-object/from16 v8, v22

    .line 1368
    .line 1369
    move-object/from16 v7, v27

    .line 1370
    .line 1371
    move-object/from16 v15, v47

    .line 1372
    .line 1373
    invoke-static/range {v6 .. v17}, LU/c;->a(LO0/i;LU/L;LS/T0;LS/e$m;LO0/e$a;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V

    .line 1374
    .line 1375
    .line 1376
    move-object v11, v15

    .line 1377
    const/4 v4, 0x1

    .line 1378
    invoke-virtual {v11, v4}, Lz0/q;->Y(Z)V

    .line 1379
    .line 1380
    .line 1381
    :goto_28
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 1382
    .line 1383
    .line 1384
    move-result-object v12

    .line 1385
    if-eqz v12, :cond_37

    .line 1386
    .line 1387
    new-instance v0, Lla/z;

    .line 1388
    .line 1389
    move-object/from16 v1, p0

    .line 1390
    .line 1391
    move-object/from16 v2, p1

    .line 1392
    .line 1393
    move-object/from16 v3, p2

    .line 1394
    .line 1395
    move-object/from16 v4, p3

    .line 1396
    .line 1397
    move/from16 v5, p4

    .line 1398
    .line 1399
    move-object/from16 v6, p5

    .line 1400
    .line 1401
    move-object/from16 v7, p6

    .line 1402
    .line 1403
    move-object/from16 v8, p7

    .line 1404
    .line 1405
    move-object/from16 v9, p8

    .line 1406
    .line 1407
    move-object/from16 v10, p9

    .line 1408
    .line 1409
    move/from16 v11, p11

    .line 1410
    .line 1411
    invoke-direct/range {v0 .. v11}, Lla/z;-><init>(Lcom/apple/android/music/profiles2/ArtistViewModel;Lcom/apple/android/music/collection/mediaapi/controller/b;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lla/m2;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmh/w;Lla/d;I)V

    .line 1412
    .line 1413
    .line 1414
    iput-object v0, v12, Lz0/S0;->d:Loi/p;

    .line 1415
    .line 1416
    :cond_37
    return-void

    .line 1417
    :cond_38
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 1418
    .line 1419
    const-string v1, "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"

    .line 1420
    .line 1421
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1422
    .line 1423
    .line 1424
    throw v0
.end method

.method public static final d(LN8/d;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lz0/n;I)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN8/d;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const v0, -0x642a57f4

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v7

    .line 8
    invoke-virtual {v7, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p3

    .line 12
    if-eqz p3, :cond_0

    .line 13
    .line 14
    const/4 p3, 0x4

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p3, 0x2

    .line 17
    :goto_0
    or-int/2addr p3, p4

    .line 18
    invoke-virtual {v7, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    const/16 v0, 0x20

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const/16 v0, 0x10

    .line 28
    .line 29
    :goto_1
    or-int/2addr p3, v0

    .line 30
    invoke-virtual {v7, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    const/16 v0, 0x100

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_2
    const/16 v0, 0x80

    .line 40
    .line 41
    :goto_2
    or-int/2addr p3, v0

    .line 42
    and-int/lit16 v0, p3, 0x93

    .line 43
    .line 44
    const/16 v1, 0x92

    .line 45
    .line 46
    if-ne v0, v1, :cond_4

    .line 47
    .line 48
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-nez v0, :cond_3

    .line 53
    .line 54
    goto :goto_3

    .line 55
    :cond_3
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 56
    .line 57
    .line 58
    move-object v5, p0

    .line 59
    move-object p0, p1

    .line 60
    move-object v3, p2

    .line 61
    goto/16 :goto_6

    .line 62
    .line 63
    :cond_4
    :goto_3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    if-nez v0, :cond_5

    .line 68
    .line 69
    const-string v0, ""

    .line 70
    .line 71
    :cond_5
    move-object v2, v0

    .line 72
    const v0, -0x2b8cc683

    .line 73
    .line 74
    .line 75
    invoke-virtual {v7, v0}, Lz0/q;->P(I)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v7, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 87
    .line 88
    if-nez v0, :cond_6

    .line 89
    .line 90
    if-ne v1, v3, :cond_7

    .line 91
    .line 92
    :cond_6
    new-instance v1, LF5/j;

    .line 93
    .line 94
    const/16 v0, 0x9

    .line 95
    .line 96
    invoke-direct {v1, p1, v0}, LF5/j;-><init>(Ljava/lang/Object;I)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v7, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    :cond_7
    move-object v0, v1

    .line 103
    check-cast v0, Loi/a;

    .line 104
    .line 105
    const/4 v8, 0x0

    .line 106
    invoke-virtual {v7, v8}, Lz0/q;->Y(Z)V

    .line 107
    .line 108
    .line 109
    const v1, -0x2b8cbccb

    .line 110
    .line 111
    .line 112
    invoke-virtual {v7, v1}, Lz0/q;->P(I)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v7, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    invoke-virtual {v7, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v4

    .line 123
    or-int/2addr v1, v4

    .line 124
    invoke-virtual {v7, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v4

    .line 128
    or-int/2addr v1, v4

    .line 129
    invoke-virtual {v7, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v4

    .line 133
    or-int/2addr v1, v4

    .line 134
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v4

    .line 138
    if-nez v1, :cond_9

    .line 139
    .line 140
    if-ne v4, v3, :cond_8

    .line 141
    .line 142
    goto :goto_4

    .line 143
    :cond_8
    move-object v5, p0

    .line 144
    move-object p0, p1

    .line 145
    move-object v3, p2

    .line 146
    goto :goto_5

    .line 147
    :cond_9
    :goto_4
    new-instance v1, Lk8/o0;

    .line 148
    .line 149
    const/4 v6, 0x1

    .line 150
    move-object v5, p0

    .line 151
    move-object v3, p1

    .line 152
    move-object v4, p2

    .line 153
    invoke-direct/range {v1 .. v6}, Lk8/o0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 154
    .line 155
    .line 156
    move-object p0, v3

    .line 157
    move-object v3, v4

    .line 158
    invoke-virtual {v7, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    move-object v4, v1

    .line 162
    :goto_5
    check-cast v4, Loi/a;

    .line 163
    .line 164
    invoke-virtual {v7, v8}, Lz0/q;->Y(Z)V

    .line 165
    .line 166
    .line 167
    and-int/lit16 v8, p3, 0x38e

    .line 168
    .line 169
    const/16 v9, 0x20

    .line 170
    .line 171
    const/4 v6, 0x0

    .line 172
    move-object v1, v5

    .line 173
    move-object v5, v4

    .line 174
    move-object v4, v0

    .line 175
    invoke-static/range {v1 .. v9}, LG/b;->b(LN8/d;Ljava/lang/String;Ljava/lang/Object;Loi/a;Loi/a;Loi/a;Lz0/n;II)V

    .line 176
    .line 177
    .line 178
    move-object v5, v1

    .line 179
    :goto_6
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    if-eqz p1, :cond_a

    .line 184
    .line 185
    new-instance p2, Lla/A;

    .line 186
    .line 187
    invoke-direct {p2, v5, p0, v3, p4}, Lla/A;-><init>(LN8/d;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;I)V

    .line 188
    .line 189
    .line 190
    iput-object p2, p1, Lz0/S0;->d:Loi/p;

    .line 191
    .line 192
    :cond_a
    return-void
.end method

.method public static final e(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/lang/String;FLz0/n;I)V
    .locals 7

    .line 1
    const v0, -0x2f0883ac

    .line 2
    .line 3
    .line 4
    invoke-interface {p4, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v5

    .line 8
    invoke-virtual {v5, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p4

    .line 12
    if-eqz p4, :cond_0

    .line 13
    .line 14
    const/4 p4, 0x4

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p4, 0x2

    .line 17
    :goto_0
    or-int/2addr p4, p5

    .line 18
    invoke-virtual {v5, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    const/16 v0, 0x20

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const/16 v0, 0x10

    .line 28
    .line 29
    :goto_1
    or-int/2addr p4, v0

    .line 30
    invoke-virtual {v5, p2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    const/16 v0, 0x100

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_2
    const/16 v0, 0x80

    .line 40
    .line 41
    :goto_2
    or-int/2addr p4, v0

    .line 42
    invoke-virtual {v5, p3}, Lz0/q;->d(F)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_3

    .line 47
    .line 48
    const/16 v0, 0x800

    .line 49
    .line 50
    goto :goto_3

    .line 51
    :cond_3
    const/16 v0, 0x400

    .line 52
    .line 53
    :goto_3
    or-int/2addr p4, v0

    .line 54
    and-int/lit16 v0, p4, 0x493

    .line 55
    .line 56
    const/16 v1, 0x492

    .line 57
    .line 58
    if-ne v0, v1, :cond_5

    .line 59
    .line 60
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-nez v0, :cond_4

    .line 65
    .line 66
    goto :goto_4

    .line 67
    :cond_4
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 68
    .line 69
    .line 70
    move p4, p3

    .line 71
    move-object p3, p2

    .line 72
    move-object p2, p1

    .line 73
    move-object p1, p0

    .line 74
    goto :goto_5

    .line 75
    :cond_5
    :goto_4
    and-int/lit16 v6, p4, 0x1ffe

    .line 76
    .line 77
    move-object v1, p0

    .line 78
    move-object v2, p1

    .line 79
    move-object v3, p2

    .line 80
    move v4, p3

    .line 81
    invoke-static/range {v1 .. v6}, Lla/C0;->e(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/lang/String;FLz0/n;I)V

    .line 82
    .line 83
    .line 84
    move-object p1, v1

    .line 85
    move-object p2, v2

    .line 86
    move-object p3, v3

    .line 87
    move p4, v4

    .line 88
    :goto_5
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    if-eqz v0, :cond_6

    .line 93
    .line 94
    new-instance p0, Lla/m;

    .line 95
    .line 96
    invoke-direct/range {p0 .. p5}, Lla/m;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/lang/String;FI)V

    .line 97
    .line 98
    .line 99
    iput-object p0, v0, Lz0/S0;->d:Loi/p;

    .line 100
    .line 101
    :cond_6
    return-void
.end method

.method public static final f(LN8/d;Ljava/lang/String;ILjava/lang/String;Lz0/n;I)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v9, p2

    .line 6
    .line 7
    move-object/from16 v10, p3

    .line 8
    .line 9
    const v2, 0x187feb1b

    .line 10
    .line 11
    .line 12
    move-object/from16 v3, p4

    .line 13
    .line 14
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v6

    .line 18
    invoke-virtual {v6, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    const/4 v2, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v2, 0x2

    .line 27
    :goto_0
    or-int v2, p5, v2

    .line 28
    .line 29
    invoke-virtual {v6, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    const/16 v4, 0x20

    .line 34
    .line 35
    if-eqz v3, :cond_1

    .line 36
    .line 37
    move v3, v4

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    const/16 v3, 0x10

    .line 40
    .line 41
    :goto_1
    or-int/2addr v2, v3

    .line 42
    invoke-virtual {v6, v9}, Lz0/q;->e(I)Z

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    const/16 v5, 0x100

    .line 47
    .line 48
    if-eqz v3, :cond_2

    .line 49
    .line 50
    move v3, v5

    .line 51
    goto :goto_2

    .line 52
    :cond_2
    const/16 v3, 0x80

    .line 53
    .line 54
    :goto_2
    or-int/2addr v2, v3

    .line 55
    invoke-virtual {v6, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    const/16 v7, 0x800

    .line 60
    .line 61
    if-eqz v3, :cond_3

    .line 62
    .line 63
    move v3, v7

    .line 64
    goto :goto_3

    .line 65
    :cond_3
    const/16 v3, 0x400

    .line 66
    .line 67
    :goto_3
    or-int/2addr v2, v3

    .line 68
    and-int/lit16 v3, v2, 0x493

    .line 69
    .line 70
    const/16 v8, 0x492

    .line 71
    .line 72
    if-ne v3, v8, :cond_5

    .line 73
    .line 74
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    if-nez v3, :cond_4

    .line 79
    .line 80
    goto :goto_4

    .line 81
    :cond_4
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 82
    .line 83
    .line 84
    goto/16 :goto_a

    .line 85
    .line 86
    :cond_5
    :goto_4
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    const v8, 0x212b61a9

    .line 91
    .line 92
    .line 93
    invoke-virtual {v6, v8}, Lz0/q;->P(I)V

    .line 94
    .line 95
    .line 96
    and-int/lit16 v8, v2, 0x380

    .line 97
    .line 98
    const/4 v11, 0x0

    .line 99
    if-ne v8, v5, :cond_6

    .line 100
    .line 101
    const/4 v13, 0x1

    .line 102
    goto :goto_5

    .line 103
    :cond_6
    move v13, v11

    .line 104
    :goto_5
    and-int/lit16 v14, v2, 0x1c00

    .line 105
    .line 106
    if-ne v14, v7, :cond_7

    .line 107
    .line 108
    const/4 v15, 0x1

    .line 109
    goto :goto_6

    .line 110
    :cond_7
    move v15, v11

    .line 111
    :goto_6
    or-int/2addr v13, v15

    .line 112
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v15

    .line 116
    sget-object v12, Lz0/n$a;->a:Lz0/n$a$a;

    .line 117
    .line 118
    if-nez v13, :cond_8

    .line 119
    .line 120
    if-ne v15, v12, :cond_9

    .line 121
    .line 122
    :cond_8
    new-instance v15, Lla/t;

    .line 123
    .line 124
    invoke-direct {v15, v9, v10}, Lla/t;-><init>(ILjava/lang/String;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v6, v15}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    :cond_9
    check-cast v15, Loi/a;

    .line 131
    .line 132
    invoke-virtual {v6, v11}, Lz0/q;->Y(Z)V

    .line 133
    .line 134
    .line 135
    const v13, 0x212b6c4d

    .line 136
    .line 137
    .line 138
    invoke-virtual {v6, v13}, Lz0/q;->P(I)V

    .line 139
    .line 140
    .line 141
    and-int/lit8 v13, v2, 0x70

    .line 142
    .line 143
    if-ne v13, v4, :cond_a

    .line 144
    .line 145
    const/4 v4, 0x1

    .line 146
    goto :goto_7

    .line 147
    :cond_a
    move v4, v11

    .line 148
    :goto_7
    if-ne v8, v5, :cond_b

    .line 149
    .line 150
    const/4 v5, 0x1

    .line 151
    goto :goto_8

    .line 152
    :cond_b
    move v5, v11

    .line 153
    :goto_8
    or-int/2addr v4, v5

    .line 154
    if-ne v14, v7, :cond_c

    .line 155
    .line 156
    const/4 v5, 0x1

    .line 157
    goto :goto_9

    .line 158
    :cond_c
    move v5, v11

    .line 159
    :goto_9
    or-int/2addr v4, v5

    .line 160
    invoke-virtual {v6, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v5

    .line 164
    or-int/2addr v4, v5

    .line 165
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v5

    .line 169
    if-nez v4, :cond_d

    .line 170
    .line 171
    if-ne v5, v12, :cond_e

    .line 172
    .line 173
    :cond_d
    new-instance v5, Lla/u;

    .line 174
    .line 175
    invoke-direct {v5, v9, v0, v1, v10}, Lla/u;-><init>(ILN8/d;Ljava/lang/String;Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v6, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    :cond_e
    move-object v4, v5

    .line 182
    check-cast v4, Loi/a;

    .line 183
    .line 184
    invoke-virtual {v6, v11}, Lz0/q;->Y(Z)V

    .line 185
    .line 186
    .line 187
    and-int/lit16 v7, v2, 0x3fe

    .line 188
    .line 189
    const/16 v8, 0x20

    .line 190
    .line 191
    const/4 v5, 0x0

    .line 192
    move-object v2, v3

    .line 193
    move-object v3, v15

    .line 194
    invoke-static/range {v0 .. v8}, LG/b;->b(LN8/d;Ljava/lang/String;Ljava/lang/Object;Loi/a;Loi/a;Loi/a;Lz0/n;II)V

    .line 195
    .line 196
    .line 197
    :goto_a
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 198
    .line 199
    .line 200
    move-result-object v6

    .line 201
    if-eqz v6, :cond_f

    .line 202
    .line 203
    new-instance v0, Lla/v;

    .line 204
    .line 205
    move-object/from16 v1, p0

    .line 206
    .line 207
    move-object/from16 v2, p1

    .line 208
    .line 209
    move/from16 v5, p5

    .line 210
    .line 211
    move v3, v9

    .line 212
    move-object v4, v10

    .line 213
    invoke-direct/range {v0 .. v5}, Lla/v;-><init>(LN8/d;Ljava/lang/String;ILjava/lang/String;I)V

    .line 214
    .line 215
    .line 216
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 217
    .line 218
    :cond_f
    return-void
.end method

.method public static final g(FILcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Lla/i2;Lla/m2;Lz0/n;)V
    .locals 8

    .line 1
    const v0, 0x9f87f6c

    .line 2
    .line 3
    .line 4
    invoke-interface {p6, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v7

    .line 8
    invoke-virtual {v7, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p6

    .line 12
    if-eqz p6, :cond_0

    .line 13
    .line 14
    const/4 p6, 0x4

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p6, 0x2

    .line 17
    :goto_0
    or-int/2addr p6, p1

    .line 18
    invoke-virtual {v7, p5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    const/16 v0, 0x20

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const/16 v0, 0x10

    .line 28
    .line 29
    :goto_1
    or-int/2addr p6, v0

    .line 30
    invoke-virtual {v7, p3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    const/16 v0, 0x100

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_2
    const/16 v0, 0x80

    .line 40
    .line 41
    :goto_2
    or-int/2addr p6, v0

    .line 42
    invoke-virtual {v7, p0}, Lz0/q;->d(F)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_3

    .line 47
    .line 48
    const/16 v0, 0x4000

    .line 49
    .line 50
    goto :goto_3

    .line 51
    :cond_3
    const/16 v0, 0x2000

    .line 52
    .line 53
    :goto_3
    or-int/2addr p6, v0

    .line 54
    and-int/lit16 v0, p6, 0x2493

    .line 55
    .line 56
    const/16 v1, 0x2492

    .line 57
    .line 58
    if-ne v0, v1, :cond_5

    .line 59
    .line 60
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-nez v0, :cond_4

    .line 65
    .line 66
    goto :goto_4

    .line 67
    :cond_4
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 68
    .line 69
    .line 70
    move v1, p0

    .line 71
    move-object p6, p5

    .line 72
    move-object p5, p4

    .line 73
    move-object p4, p3

    .line 74
    move-object p3, p2

    .line 75
    goto :goto_5

    .line 76
    :cond_5
    :goto_4
    and-int/lit8 v0, p6, 0x7e

    .line 77
    .line 78
    or-int/lit16 v0, v0, 0x180

    .line 79
    .line 80
    shl-int/lit8 v1, p6, 0x3

    .line 81
    .line 82
    and-int/lit16 v1, v1, 0x1c00

    .line 83
    .line 84
    or-int/2addr v0, v1

    .line 85
    const v1, 0xe000

    .line 86
    .line 87
    .line 88
    and-int/2addr p6, v1

    .line 89
    or-int v2, v0, p6

    .line 90
    .line 91
    move v1, p0

    .line 92
    move-object v3, p2

    .line 93
    move-object v4, p3

    .line 94
    move-object v5, p4

    .line 95
    move-object v6, p5

    .line 96
    invoke-static/range {v1 .. v7}, Lla/T0;->g(FILcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Lla/i2;Lla/m2;Lz0/n;)V

    .line 97
    .line 98
    .line 99
    move-object p3, v3

    .line 100
    move-object p4, v4

    .line 101
    move-object p5, v5

    .line 102
    move-object p6, v6

    .line 103
    :goto_5
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    if-eqz v0, :cond_6

    .line 108
    .line 109
    new-instance p0, Lla/s;

    .line 110
    .line 111
    move p2, p1

    .line 112
    move p1, v1

    .line 113
    invoke-direct/range {p0 .. p6}, Lla/s;-><init>(FILcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Lla/i2;Lla/m2;)V

    .line 114
    .line 115
    .line 116
    iput-object p0, v0, Lz0/S0;->d:Loi/p;

    .line 117
    .line 118
    :cond_6
    return-void
.end method

.method public static final h(Lcom/apple/android/music/profiles2/ArtistViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/a;Lla/d;Lz0/n;I)V
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/profiles2/ArtistViewModel;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lla/d;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v0, p6

    .line 6
    .line 7
    const v3, -0x7c9546bb

    .line 8
    .line 9
    .line 10
    move-object/from16 v4, p7

    .line 11
    .line 12
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v12

    .line 16
    invoke-virtual {v12, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-eqz v3, :cond_0

    .line 21
    .line 22
    const/4 v3, 0x4

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v3, 0x2

    .line 25
    :goto_0
    or-int v3, p8, v3

    .line 26
    .line 27
    invoke-virtual {v12, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    if-eqz v4, :cond_1

    .line 32
    .line 33
    const/16 v4, 0x20

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const/16 v4, 0x10

    .line 37
    .line 38
    :goto_1
    or-int/2addr v3, v4

    .line 39
    move-object/from16 v4, p2

    .line 40
    .line 41
    invoke-virtual {v12, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    if-eqz v5, :cond_2

    .line 46
    .line 47
    const/16 v5, 0x100

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_2
    const/16 v5, 0x80

    .line 51
    .line 52
    :goto_2
    or-int/2addr v3, v5

    .line 53
    move-object/from16 v5, p3

    .line 54
    .line 55
    invoke-virtual {v12, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v6

    .line 59
    if-eqz v6, :cond_3

    .line 60
    .line 61
    const/16 v6, 0x800

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_3
    const/16 v6, 0x400

    .line 65
    .line 66
    :goto_3
    or-int/2addr v3, v6

    .line 67
    move-object/from16 v7, p4

    .line 68
    .line 69
    invoke-virtual {v12, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v6

    .line 73
    if-eqz v6, :cond_4

    .line 74
    .line 75
    const/16 v6, 0x4000

    .line 76
    .line 77
    goto :goto_4

    .line 78
    :cond_4
    const/16 v6, 0x2000

    .line 79
    .line 80
    :goto_4
    or-int/2addr v3, v6

    .line 81
    move-object/from16 v11, p5

    .line 82
    .line 83
    invoke-virtual {v12, v11}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v6

    .line 87
    if-eqz v6, :cond_5

    .line 88
    .line 89
    const/high16 v6, 0x20000

    .line 90
    .line 91
    goto :goto_5

    .line 92
    :cond_5
    const/high16 v6, 0x10000

    .line 93
    .line 94
    :goto_5
    or-int/2addr v3, v6

    .line 95
    invoke-virtual {v12, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v6

    .line 99
    const/high16 v8, 0x100000

    .line 100
    .line 101
    if-eqz v6, :cond_6

    .line 102
    .line 103
    move v6, v8

    .line 104
    goto :goto_6

    .line 105
    :cond_6
    const/high16 v6, 0x80000

    .line 106
    .line 107
    :goto_6
    or-int/2addr v3, v6

    .line 108
    const v6, 0x92493

    .line 109
    .line 110
    .line 111
    and-int/2addr v6, v3

    .line 112
    const v9, 0x92492

    .line 113
    .line 114
    .line 115
    if-ne v6, v9, :cond_8

    .line 116
    .line 117
    invoke-virtual {v12}, Lz0/q;->j()Z

    .line 118
    .line 119
    .line 120
    move-result v6

    .line 121
    if-nez v6, :cond_7

    .line 122
    .line 123
    goto :goto_7

    .line 124
    :cond_7
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 125
    .line 126
    .line 127
    goto/16 :goto_b

    .line 128
    .line 129
    :cond_8
    :goto_7
    invoke-static {v1, v12}, Lla/I;->m(Lcom/apple/android/music/profiles2/ArtistViewModel;Lz0/n;)Lz0/t0;

    .line 130
    .line 131
    .line 132
    move-result-object v6

    .line 133
    move-object v9, v6

    .line 134
    invoke-static {v12}, LRb/I;->d(Lz0/n;)Z

    .line 135
    .line 136
    .line 137
    move-result v6

    .line 138
    invoke-interface {v9}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v9

    .line 142
    check-cast v9, Ljava/lang/Boolean;

    .line 143
    .line 144
    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    .line 145
    .line 146
    .line 147
    move-result v9

    .line 148
    const v10, -0x14fcefad

    .line 149
    .line 150
    .line 151
    invoke-virtual {v12, v10}, Lz0/q;->P(I)V

    .line 152
    .line 153
    .line 154
    const/high16 v10, 0x380000

    .line 155
    .line 156
    and-int/2addr v10, v3

    .line 157
    const/4 v13, 0x0

    .line 158
    if-ne v10, v8, :cond_9

    .line 159
    .line 160
    const/4 v15, 0x1

    .line 161
    goto :goto_8

    .line 162
    :cond_9
    move v15, v13

    .line 163
    :goto_8
    invoke-virtual {v12, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    move-result v16

    .line 167
    or-int v15, v15, v16

    .line 168
    .line 169
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v14

    .line 173
    sget-object v8, Lz0/n$a;->a:Lz0/n$a$a;

    .line 174
    .line 175
    if-nez v15, :cond_a

    .line 176
    .line 177
    if-ne v14, v8, :cond_b

    .line 178
    .line 179
    :cond_a
    new-instance v14, LWb/k;

    .line 180
    .line 181
    const/4 v15, 0x1

    .line 182
    invoke-direct {v14, v0, v15, v2}, LWb/k;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v12, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 186
    .line 187
    .line 188
    :cond_b
    check-cast v14, Loi/a;

    .line 189
    .line 190
    invoke-virtual {v12, v13}, Lz0/q;->Y(Z)V

    .line 191
    .line 192
    .line 193
    const v15, -0x14fce80d

    .line 194
    .line 195
    .line 196
    invoke-virtual {v12, v15}, Lz0/q;->P(I)V

    .line 197
    .line 198
    .line 199
    const/high16 v15, 0x100000

    .line 200
    .line 201
    if-ne v10, v15, :cond_c

    .line 202
    .line 203
    const/4 v15, 0x1

    .line 204
    goto :goto_9

    .line 205
    :cond_c
    move v15, v13

    .line 206
    :goto_9
    invoke-virtual {v12, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    move-result v17

    .line 210
    or-int v15, v15, v17

    .line 211
    .line 212
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object v13

    .line 216
    if-nez v15, :cond_d

    .line 217
    .line 218
    if-ne v13, v8, :cond_e

    .line 219
    .line 220
    :cond_d
    new-instance v13, Lcom/apple/android/music/common/fragment/x;

    .line 221
    .line 222
    const/4 v15, 0x1

    .line 223
    invoke-direct {v13, v0, v15, v2}, Lcom/apple/android/music/common/fragment/x;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v12, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 227
    .line 228
    .line 229
    :cond_e
    check-cast v13, Loi/a;

    .line 230
    .line 231
    const/4 v15, 0x0

    .line 232
    invoke-virtual {v12, v15}, Lz0/q;->Y(Z)V

    .line 233
    .line 234
    .line 235
    const v15, -0x14fcdfe9

    .line 236
    .line 237
    .line 238
    invoke-virtual {v12, v15}, Lz0/q;->P(I)V

    .line 239
    .line 240
    .line 241
    const/high16 v15, 0x100000

    .line 242
    .line 243
    if-ne v10, v15, :cond_f

    .line 244
    .line 245
    const/4 v10, 0x1

    .line 246
    goto :goto_a

    .line 247
    :cond_f
    const/4 v10, 0x0

    .line 248
    :goto_a
    invoke-virtual {v12, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    move-result v15

    .line 252
    or-int/2addr v10, v15

    .line 253
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v15

    .line 257
    if-nez v10, :cond_10

    .line 258
    .line 259
    if-ne v15, v8, :cond_11

    .line 260
    .line 261
    :cond_10
    new-instance v15, LG5/k;

    .line 262
    .line 263
    const/4 v8, 0x7

    .line 264
    invoke-direct {v15, v0, v8, v2}, LG5/k;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 265
    .line 266
    .line 267
    invoke-virtual {v12, v15}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 268
    .line 269
    .line 270
    :cond_11
    move-object v10, v15

    .line 271
    check-cast v10, Loi/a;

    .line 272
    .line 273
    const/4 v15, 0x0

    .line 274
    invoke-virtual {v12, v15}, Lz0/q;->Y(Z)V

    .line 275
    .line 276
    .line 277
    shr-int/lit8 v8, v3, 0x3

    .line 278
    .line 279
    and-int/lit16 v8, v8, 0x3fe

    .line 280
    .line 281
    const/high16 v15, 0x70000

    .line 282
    .line 283
    shl-int/lit8 v16, v3, 0x3

    .line 284
    .line 285
    and-int v15, v16, v15

    .line 286
    .line 287
    or-int/2addr v8, v15

    .line 288
    shl-int/lit8 v3, v3, 0xc

    .line 289
    .line 290
    const/high16 v15, 0x70000000

    .line 291
    .line 292
    and-int/2addr v3, v15

    .line 293
    or-int/2addr v3, v8

    .line 294
    move-object v8, v13

    .line 295
    move v13, v3

    .line 296
    move-object v3, v4

    .line 297
    move-object v4, v5

    .line 298
    move v5, v9

    .line 299
    move-object v9, v8

    .line 300
    move-object v8, v14

    .line 301
    invoke-static/range {v2 .. v13}, Lla/T0;->e(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Loi/a;Loi/a;Loi/a;Loi/a;Lz0/n;I)V

    .line 302
    .line 303
    .line 304
    :goto_b
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 305
    .line 306
    .line 307
    move-result-object v9

    .line 308
    if-eqz v9, :cond_12

    .line 309
    .line 310
    new-instance v0, Lla/f;

    .line 311
    .line 312
    move-object/from16 v2, p1

    .line 313
    .line 314
    move-object/from16 v3, p2

    .line 315
    .line 316
    move-object/from16 v4, p3

    .line 317
    .line 318
    move-object/from16 v5, p4

    .line 319
    .line 320
    move-object/from16 v6, p5

    .line 321
    .line 322
    move-object/from16 v7, p6

    .line 323
    .line 324
    move/from16 v8, p8

    .line 325
    .line 326
    invoke-direct/range {v0 .. v8}, Lla/f;-><init>(Lcom/apple/android/music/profiles2/ArtistViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/a;Lla/d;I)V

    .line 327
    .line 328
    .line 329
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 330
    .line 331
    :cond_12
    return-void
.end method

.method public static final i(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_1

    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    if-eqz p0, :cond_1

    .line 9
    .line 10
    array-length v1, p0

    .line 11
    move v2, v0

    .line 12
    :goto_0
    if-ge v2, v1, :cond_1

    .line 13
    .line 14
    aget-object v3, p0, v2

    .line 15
    .line 16
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    if-eqz v3, :cond_0

    .line 21
    .line 22
    const/4 p0, 0x1

    .line 23
    return p0

    .line 24
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    return v0
.end method

.method public static final j(IILjava/lang/String;I)I
    .locals 1

    .line 1
    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sparse-switch v0, :sswitch_data_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :sswitch_0
    const-string p0, "ESSENTIALS"

    .line 10
    .line 11
    invoke-virtual {p2, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-nez p0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    return p3

    .line 19
    :sswitch_1
    const-string p1, "MORE_TO_HEAR"

    .line 20
    .line 21
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-nez p1, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    return p0

    .line 29
    :sswitch_2
    const-string p0, "nearby-upcoming-concerts"

    .line 30
    .line 31
    invoke-virtual {p2, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    if-nez p0, :cond_2

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :sswitch_3
    const-string p0, "ALL_UPCOMING_CONCERTS"

    .line 39
    .line 40
    invoke-virtual {p2, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    if-nez p0, :cond_2

    .line 45
    .line 46
    :goto_0
    const/4 p0, 0x1

    .line 47
    return p0

    .line 48
    :cond_2
    return p1

    .line 49
    :sswitch_data_0
    .sparse-switch
        -0x6c2314ee -> :sswitch_3
        -0x4aa1c3b0 -> :sswitch_2
        -0x12bf81b8 -> :sswitch_1
        0x63e6e2e5 -> :sswitch_0
    .end sparse-switch
.end method

.method public static final k(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
            ")",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation

    .line 1
    if-eqz p0, :cond_2

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_2

    .line 8
    .line 9
    new-instance v0, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    array-length v1, p0

    .line 15
    const/4 v2, 0x0

    .line 16
    :goto_0
    if-ge v2, v1, :cond_1

    .line 17
    .line 18
    aget-object v3, p0, v2

    .line 19
    .line 20
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    if-eqz v4, :cond_0

    .line 25
    .line 26
    invoke-interface {v0, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    return-object v0

    .line 33
    :cond_2
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 34
    .line 35
    return-object p0
.end method

.method public static final l(Lcom/apple/android/music/mediaapi/models/internals/Relationship;Ljava/lang/String;II)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lla/f0;->A(Lcom/apple/android/music/mediaapi/models/internals/Relationship;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-nez p0, :cond_1

    .line 6
    .line 7
    if-nez p1, :cond_1

    .line 8
    .line 9
    if-le p3, p2, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0

    .line 14
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 15
    return p0
.end method

.method public static final m(Lcom/apple/android/music/profiles2/ArtistViewModel;Lz0/n;)Lz0/t0;
    .locals 1

    .line 1
    const-string v0, "vm"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, 0x5237f066

    .line 7
    .line 8
    .line 9
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/ArtistViewModel;->isArtistFavoriteFlow()LQj/x0;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-static {p0, p1}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-interface {p1}, Lz0/n;->J()V

    .line 21
    .line 22
    .line 23
    return-object p0
.end method

.method public static final n(I)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "featured/TOP_SONGS#"

    .line 2
    .line 3
    invoke-static {p0, v0}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
