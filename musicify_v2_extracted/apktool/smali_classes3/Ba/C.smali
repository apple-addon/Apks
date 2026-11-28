.class public final LBa/C;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LBa/C$d;
    }
.end annotation


# static fields
.field public static final a:LBa/C;

.field public static final b:F

.field public static final c:F

.field public static final d:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LBa/C;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LBa/C;->a:LBa/C;

    .line 7
    .line 8
    const/16 v0, 0x10

    .line 9
    .line 10
    int-to-float v0, v0

    .line 11
    sput v0, LBa/C;->b:F

    .line 12
    .line 13
    const/16 v0, 0x1e

    .line 14
    .line 15
    int-to-float v0, v0

    .line 16
    sput v0, LBa/C;->c:F

    .line 17
    .line 18
    const/16 v0, 0x30

    .line 19
    .line 20
    int-to-float v0, v0

    .line 21
    sput v0, LBa/C;->d:F

    .line 22
    .line 23
    return-void
.end method

.method public static q(LX0/c;ZF)V
    .locals 13

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v1, p2, v0

    .line 3
    .line 4
    if-gtz v1, :cond_0

    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    sget v1, LBa/C;->b:F

    .line 8
    .line 9
    invoke-interface {p0, v1}, LO1/c;->A1(F)F

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/16 v3, 0x20

    .line 14
    .line 15
    if-eqz p1, :cond_1

    .line 16
    .line 17
    move v4, v0

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    invoke-interface {p0}, LX0/e;->c()J

    .line 20
    .line 21
    .line 22
    move-result-wide v4

    .line 23
    shr-long/2addr v4, v3

    .line 24
    long-to-int v4, v4

    .line 25
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    sub-float/2addr v4, v1

    .line 30
    :goto_0
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    int-to-long v4, v4

    .line 35
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 36
    .line 37
    .line 38
    move-result v6

    .line 39
    int-to-long v6, v6

    .line 40
    shl-long/2addr v4, v3

    .line 41
    const-wide v8, 0xffffffffL

    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    and-long/2addr v6, v8

    .line 47
    or-long/2addr v4, v6

    .line 48
    invoke-interface {p0}, LX0/e;->c()J

    .line 49
    .line 50
    .line 51
    move-result-wide v6

    .line 52
    and-long/2addr v6, v8

    .line 53
    long-to-int v6, v6

    .line 54
    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 55
    .line 56
    .line 57
    move-result v6

    .line 58
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 59
    .line 60
    .line 61
    move-result v7

    .line 62
    int-to-long v10, v7

    .line 63
    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 64
    .line 65
    .line 66
    move-result v6

    .line 67
    int-to-long v6, v6

    .line 68
    shl-long/2addr v10, v3

    .line 69
    and-long/2addr v6, v8

    .line 70
    or-long/2addr v6, v10

    .line 71
    sget-wide v8, LV0/y;->b:J

    .line 72
    .line 73
    const/high16 v10, 0x3f800000    # 1.0f

    .line 74
    .line 75
    cmpl-float v11, p2, v10

    .line 76
    .line 77
    if-lez v11, :cond_2

    .line 78
    .line 79
    move v11, v10

    .line 80
    goto :goto_1

    .line 81
    :cond_2
    move v11, p2

    .line 82
    :goto_1
    sub-float/2addr v10, v11

    .line 83
    invoke-static {v8, v9, v10}, LV0/y;->b(JF)J

    .line 84
    .line 85
    .line 86
    move-result-wide v10

    .line 87
    new-instance v12, LV0/y;

    .line 88
    .line 89
    invoke-direct {v12, v10, v11}, LV0/y;-><init>(J)V

    .line 90
    .line 91
    .line 92
    new-instance v10, LV0/y;

    .line 93
    .line 94
    invoke-direct {v10, v8, v9}, LV0/y;-><init>(J)V

    .line 95
    .line 96
    .line 97
    filled-new-array {v12, v10}, [LV0/y;

    .line 98
    .line 99
    .line 100
    move-result-object v8

    .line 101
    invoke-static {v8}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 102
    .line 103
    .line 104
    move-result-object v8

    .line 105
    if-eqz p1, :cond_3

    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_3
    invoke-interface {p0}, LX0/e;->c()J

    .line 109
    .line 110
    .line 111
    move-result-wide v9

    .line 112
    shr-long/2addr v9, v3

    .line 113
    long-to-int v0, v9

    .line 114
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    :goto_2
    if-eqz p1, :cond_4

    .line 119
    .line 120
    goto :goto_3

    .line 121
    :cond_4
    invoke-interface {p0}, LX0/e;->c()J

    .line 122
    .line 123
    .line 124
    move-result-wide v9

    .line 125
    shr-long/2addr v9, v3

    .line 126
    long-to-int v3, v9

    .line 127
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 128
    .line 129
    .line 130
    move-result v3

    .line 131
    sub-float v1, v3, v1

    .line 132
    .line 133
    :goto_3
    const/16 v3, 0x8

    .line 134
    .line 135
    invoke-static {v8, v0, v1, v3}, LV0/v$a;->a(Ljava/util/List;FFI)LV0/S;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    const/4 v10, 0x0

    .line 140
    const/4 v11, 0x6

    .line 141
    const/4 v8, 0x0

    .line 142
    const/4 v9, 0x0

    .line 143
    const/16 v12, 0x38

    .line 144
    .line 145
    move-object v2, p0

    .line 146
    invoke-static/range {v2 .. v12}, LX0/e;->J1(LX0/e;LV0/v;JJFLX0/f;LV0/z;II)V

    .line 147
    .line 148
    .line 149
    return-void
.end method


# virtual methods
.method public final a(Ljava/util/List;Loi/a;Lb1/d;Loi/a;Lz0/n;II)V
    .locals 24
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LBa/C$d;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lb1/d;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    const v0, 0x34a25617

    .line 2
    .line 3
    .line 4
    move-object/from16 v1, p5

    .line 5
    .line 6
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    and-int/lit8 v1, p7, 0x1

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    or-int/lit8 v2, p6, 0x6

    .line 15
    .line 16
    move v3, v2

    .line 17
    move-object/from16 v2, p1

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    move-object/from16 v2, p1

    .line 21
    .line 22
    invoke-virtual {v0, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-eqz v3, :cond_1

    .line 27
    .line 28
    const/4 v3, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/4 v3, 0x2

    .line 31
    :goto_0
    or-int v3, p6, v3

    .line 32
    .line 33
    :goto_1
    and-int/lit8 v4, p7, 0x2

    .line 34
    .line 35
    if-eqz v4, :cond_3

    .line 36
    .line 37
    or-int/lit8 v3, v3, 0x30

    .line 38
    .line 39
    :cond_2
    move-object/from16 v5, p2

    .line 40
    .line 41
    goto :goto_3

    .line 42
    :cond_3
    and-int/lit8 v5, p6, 0x30

    .line 43
    .line 44
    if-nez v5, :cond_2

    .line 45
    .line 46
    move-object/from16 v5, p2

    .line 47
    .line 48
    invoke-virtual {v0, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v6

    .line 52
    if-eqz v6, :cond_4

    .line 53
    .line 54
    const/16 v6, 0x20

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_4
    const/16 v6, 0x10

    .line 58
    .line 59
    :goto_2
    or-int/2addr v3, v6

    .line 60
    :goto_3
    and-int/lit8 v6, p7, 0x4

    .line 61
    .line 62
    if-eqz v6, :cond_5

    .line 63
    .line 64
    or-int/lit16 v3, v3, 0x180

    .line 65
    .line 66
    move-object/from16 v7, p3

    .line 67
    .line 68
    goto :goto_5

    .line 69
    :cond_5
    move-object/from16 v7, p3

    .line 70
    .line 71
    invoke-virtual {v0, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v8

    .line 75
    if-eqz v8, :cond_6

    .line 76
    .line 77
    const/16 v8, 0x100

    .line 78
    .line 79
    goto :goto_4

    .line 80
    :cond_6
    const/16 v8, 0x80

    .line 81
    .line 82
    :goto_4
    or-int/2addr v3, v8

    .line 83
    :goto_5
    and-int/lit8 v8, p7, 0x8

    .line 84
    .line 85
    if-eqz v8, :cond_7

    .line 86
    .line 87
    or-int/lit16 v3, v3, 0xc00

    .line 88
    .line 89
    move-object/from16 v9, p4

    .line 90
    .line 91
    goto :goto_7

    .line 92
    :cond_7
    move-object/from16 v9, p4

    .line 93
    .line 94
    invoke-virtual {v0, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v10

    .line 98
    if-eqz v10, :cond_8

    .line 99
    .line 100
    const/16 v10, 0x800

    .line 101
    .line 102
    goto :goto_6

    .line 103
    :cond_8
    const/16 v10, 0x400

    .line 104
    .line 105
    :goto_6
    or-int/2addr v3, v10

    .line 106
    :goto_7
    and-int/lit16 v3, v3, 0x493

    .line 107
    .line 108
    const/16 v10, 0x492

    .line 109
    .line 110
    if-ne v3, v10, :cond_a

    .line 111
    .line 112
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 113
    .line 114
    .line 115
    move-result v3

    .line 116
    if-nez v3, :cond_9

    .line 117
    .line 118
    goto :goto_8

    .line 119
    :cond_9
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 120
    .line 121
    .line 122
    move-object/from16 v18, v2

    .line 123
    .line 124
    move-object/from16 v19, v5

    .line 125
    .line 126
    move-object/from16 v20, v7

    .line 127
    .line 128
    move-object/from16 v21, v9

    .line 129
    .line 130
    goto/16 :goto_11

    .line 131
    .line 132
    :cond_a
    :goto_8
    const/4 v3, 0x0

    .line 133
    if-eqz v1, :cond_b

    .line 134
    .line 135
    move-object v11, v3

    .line 136
    goto :goto_9

    .line 137
    :cond_b
    move-object v11, v2

    .line 138
    :goto_9
    if-eqz v4, :cond_c

    .line 139
    .line 140
    move-object v12, v3

    .line 141
    goto :goto_a

    .line 142
    :cond_c
    move-object v12, v5

    .line 143
    :goto_a
    if-eqz v6, :cond_d

    .line 144
    .line 145
    move-object v14, v3

    .line 146
    goto :goto_b

    .line 147
    :cond_d
    move-object v14, v7

    .line 148
    :goto_b
    if-eqz v8, :cond_e

    .line 149
    .line 150
    move-object v15, v3

    .line 151
    goto :goto_c

    .line 152
    :cond_e
    move-object v15, v9

    .line 153
    :goto_c
    const v1, -0x14ee182a

    .line 154
    .line 155
    .line 156
    invoke-virtual {v0, v1}, Lz0/q;->P(I)V

    .line 157
    .line 158
    .line 159
    sget-object v1, Lf/g;->a:Lz0/J;

    .line 160
    .line 161
    invoke-virtual {v0, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    check-cast v1, Landroid/app/Activity;

    .line 166
    .line 167
    instance-of v2, v1, Le/i;

    .line 168
    .line 169
    if-eqz v2, :cond_16

    .line 170
    .line 171
    check-cast v1, Landroidx/lifecycle/g0;

    .line 172
    .line 173
    instance-of v2, v1, Landroidx/lifecycle/q;

    .line 174
    .line 175
    if-eqz v2, :cond_f

    .line 176
    .line 177
    move-object v2, v1

    .line 178
    check-cast v2, Landroidx/lifecycle/q;

    .line 179
    .line 180
    invoke-interface {v2}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 181
    .line 182
    .line 183
    move-result-object v2

    .line 184
    goto :goto_d

    .line 185
    :cond_f
    sget-object v2, Ls3/a$a;->b:Ls3/a$a;

    .line 186
    .line 187
    :goto_d
    sget-object v3, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 188
    .line 189
    const-class v4, Lcom/apple/android/music/common/NavTabsViewModel;

    .line 190
    .line 191
    invoke-virtual {v3, v4}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 192
    .line 193
    .line 194
    move-result-object v4

    .line 195
    invoke-static {v4, v1, v2, v0}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    const/4 v2, 0x0

    .line 200
    invoke-virtual {v0, v2}, Lz0/q;->Y(Z)V

    .line 201
    .line 202
    .line 203
    move-object v10, v1

    .line 204
    check-cast v10, Lcom/apple/android/music/common/NavTabsViewModel;

    .line 205
    .line 206
    invoke-static {v0}, Lt3/a;->a(Lz0/n;)Landroidx/lifecycle/g0;

    .line 207
    .line 208
    .line 209
    move-result-object v1

    .line 210
    if-eqz v1, :cond_15

    .line 211
    .line 212
    instance-of v4, v1, Landroidx/lifecycle/q;

    .line 213
    .line 214
    if-eqz v4, :cond_10

    .line 215
    .line 216
    move-object v4, v1

    .line 217
    check-cast v4, Landroidx/lifecycle/q;

    .line 218
    .line 219
    invoke-interface {v4}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 220
    .line 221
    .line 222
    move-result-object v4

    .line 223
    goto :goto_e

    .line 224
    :cond_10
    sget-object v4, Ls3/a$a;->b:Ls3/a$a;

    .line 225
    .line 226
    :goto_e
    const-class v5, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 227
    .line 228
    invoke-virtual {v3, v5}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 229
    .line 230
    .line 231
    move-result-object v3

    .line 232
    invoke-static {v3, v1, v4, v0}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 233
    .line 234
    .line 235
    move-result-object v1

    .line 236
    check-cast v1, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 237
    .line 238
    invoke-virtual {v1}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->getFloatingElementColorScheme()Landroidx/lifecycle/H;

    .line 239
    .line 240
    .line 241
    move-result-object v1

    .line 242
    invoke-static {v1, v0}, Lcom/apple/android/music/library3/librarypin/j;->g(Landroidx/lifecycle/H;Lz0/n;)Lz0/t0;

    .line 243
    .line 244
    .line 245
    move-result-object v13

    .line 246
    const v1, 0x30332c87

    .line 247
    .line 248
    .line 249
    invoke-virtual {v0, v1}, Lz0/q;->P(I)V

    .line 250
    .line 251
    .line 252
    invoke-interface {v13}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 253
    .line 254
    .line 255
    move-result-object v1

    .line 256
    check-cast v1, LBa/l0;

    .line 257
    .line 258
    const/4 v3, 0x1

    .line 259
    if-eqz v1, :cond_13

    .line 260
    .line 261
    invoke-interface {v13}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 262
    .line 263
    .line 264
    move-result-object v1

    .line 265
    check-cast v1, LBa/l0;

    .line 266
    .line 267
    sget-object v4, LBa/l0;->c:LBa/l0;

    .line 268
    .line 269
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 270
    .line 271
    .line 272
    move-result v1

    .line 273
    if-eqz v1, :cond_11

    .line 274
    .line 275
    goto :goto_f

    .line 276
    :cond_11
    invoke-interface {v13}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    move-result-object v1

    .line 280
    check-cast v1, LBa/l0;

    .line 281
    .line 282
    if-eqz v1, :cond_12

    .line 283
    .line 284
    iget-boolean v1, v1, LBa/l0;->a:Z

    .line 285
    .line 286
    if-ne v1, v3, :cond_12

    .line 287
    .line 288
    move v1, v3

    .line 289
    goto :goto_10

    .line 290
    :cond_12
    move v1, v2

    .line 291
    goto :goto_10

    .line 292
    :cond_13
    :goto_f
    invoke-static {v0}, LB3/h;->m(Lz0/n;)Z

    .line 293
    .line 294
    .line 295
    move-result v1

    .line 296
    :goto_10
    invoke-virtual {v0, v2}, Lz0/q;->Y(Z)V

    .line 297
    .line 298
    .line 299
    new-instance v9, LBa/C$a;

    .line 300
    .line 301
    invoke-direct/range {v9 .. v15}, LBa/C$a;-><init>(Lcom/apple/android/music/common/NavTabsViewModel;Ljava/util/List;Loi/a;Lz0/t0;Lb1/d;Loi/a;)V

    .line 302
    .line 303
    .line 304
    const v4, 0x35394729

    .line 305
    .line 306
    .line 307
    invoke-static {v4, v3, v9, v0}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 308
    .line 309
    .line 310
    move-result-object v3

    .line 311
    const/16 v4, 0x30

    .line 312
    .line 313
    invoke-static {v1, v3, v0, v4, v2}, Lbc/e;->b(ZLH0/h;Lz0/n;II)V

    .line 314
    .line 315
    .line 316
    move-object/from16 v18, v11

    .line 317
    .line 318
    move-object/from16 v19, v12

    .line 319
    .line 320
    move-object/from16 v20, v14

    .line 321
    .line 322
    move-object/from16 v21, v15

    .line 323
    .line 324
    :goto_11
    invoke-virtual {v0}, Lz0/q;->a0()Lz0/S0;

    .line 325
    .line 326
    .line 327
    move-result-object v0

    .line 328
    if-eqz v0, :cond_14

    .line 329
    .line 330
    new-instance v16, LBa/a;

    .line 331
    .line 332
    move-object/from16 v17, p0

    .line 333
    .line 334
    move/from16 v22, p6

    .line 335
    .line 336
    move/from16 v23, p7

    .line 337
    .line 338
    invoke-direct/range {v16 .. v23}, LBa/a;-><init>(LBa/C;Ljava/util/List;Loi/a;Lb1/d;Loi/a;II)V

    .line 339
    .line 340
    .line 341
    move-object/from16 v1, v16

    .line 342
    .line 343
    iput-object v1, v0, Lz0/S0;->d:Loi/p;

    .line 344
    .line 345
    :cond_14
    return-void

    .line 346
    :cond_15
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 347
    .line 348
    const-string v1, "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"

    .line 349
    .line 350
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 351
    .line 352
    .line 353
    throw v0

    .line 354
    :cond_16
    new-instance v0, Landroid/content/ActivityNotFoundException;

    .line 355
    .line 356
    if-eqz v1, :cond_17

    .line 357
    .line 358
    invoke-static {v1}, LC3/b;->f(Ljava/lang/Object;)Ljava/lang/String;

    .line 359
    .line 360
    .line 361
    move-result-object v3

    .line 362
    :cond_17
    const-string v1, "Activity ("

    .line 363
    .line 364
    const-string v2, ") is not a ViewModelStoreOwner"

    .line 365
    .line 366
    invoke-static {v1, v3, v2}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 367
    .line 368
    .line 369
    move-result-object v1

    .line 370
    invoke-direct {v0, v1}, Landroid/content/ActivityNotFoundException;-><init>(Ljava/lang/String;)V

    .line 371
    .line 372
    .line 373
    throw v0
.end method

.method public final b(Lz0/t0;LBa/l0;LH0/h;Lz0/n;I)V
    .locals 22

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    move-object/from16 v4, p3

    .line 6
    .line 7
    move/from16 v5, p5

    .line 8
    .line 9
    const v0, -0x5c95994b

    .line 10
    .line 11
    .line 12
    move-object/from16 v1, p4

    .line 13
    .line 14
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    and-int/lit8 v1, v5, 0x6

    .line 19
    .line 20
    const/4 v6, 0x4

    .line 21
    if-nez v1, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    move v1, v6

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v1, 0x2

    .line 32
    :goto_0
    or-int/2addr v1, v5

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    move v1, v5

    .line 35
    :goto_1
    and-int/lit8 v7, v5, 0x30

    .line 36
    .line 37
    if-nez v7, :cond_3

    .line 38
    .line 39
    invoke-virtual {v0, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v7

    .line 43
    if-eqz v7, :cond_2

    .line 44
    .line 45
    const/16 v7, 0x20

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    const/16 v7, 0x10

    .line 49
    .line 50
    :goto_2
    or-int/2addr v1, v7

    .line 51
    :cond_3
    and-int/lit16 v7, v5, 0x180

    .line 52
    .line 53
    if-nez v7, :cond_5

    .line 54
    .line 55
    invoke-virtual {v0, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v7

    .line 59
    if-eqz v7, :cond_4

    .line 60
    .line 61
    const/16 v7, 0x100

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_4
    const/16 v7, 0x80

    .line 65
    .line 66
    :goto_3
    or-int/2addr v1, v7

    .line 67
    :cond_5
    and-int/lit16 v7, v1, 0x93

    .line 68
    .line 69
    const/16 v8, 0x92

    .line 70
    .line 71
    if-ne v7, v8, :cond_7

    .line 72
    .line 73
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 74
    .line 75
    .line 76
    move-result v7

    .line 77
    if-nez v7, :cond_6

    .line 78
    .line 79
    goto :goto_4

    .line 80
    :cond_6
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 81
    .line 82
    .line 83
    move-object/from16 v19, v0

    .line 84
    .line 85
    goto :goto_6

    .line 86
    :cond_7
    :goto_4
    sget-object v7, LRb/n;->f:Lz0/E1;

    .line 87
    .line 88
    invoke-virtual {v0, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v7

    .line 92
    check-cast v7, Lbc/f;

    .line 93
    .line 94
    iget-object v13, v7, Lbc/f;->j:La0/g;

    .line 95
    .line 96
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v7

    .line 100
    check-cast v7, Ljava/lang/Boolean;

    .line 101
    .line 102
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    .line 103
    .line 104
    .line 105
    move-result v7

    .line 106
    sget-wide v14, LV0/y;->h:J

    .line 107
    .line 108
    const/4 v8, 0x0

    .line 109
    int-to-float v9, v8

    .line 110
    const v10, 0x2211e498

    .line 111
    .line 112
    .line 113
    invoke-virtual {v0, v10}, Lz0/q;->P(I)V

    .line 114
    .line 115
    .line 116
    and-int/lit8 v1, v1, 0xe

    .line 117
    .line 118
    const/4 v10, 0x1

    .line 119
    if-ne v1, v6, :cond_8

    .line 120
    .line 121
    move v1, v10

    .line 122
    goto :goto_5

    .line 123
    :cond_8
    move v1, v8

    .line 124
    :goto_5
    invoke-virtual {v0}, Lz0/q;->A()Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v6

    .line 128
    if-nez v1, :cond_9

    .line 129
    .line 130
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 131
    .line 132
    if-ne v6, v1, :cond_a

    .line 133
    .line 134
    :cond_9
    new-instance v6, LBa/k;

    .line 135
    .line 136
    const/4 v1, 0x0

    .line 137
    invoke-direct {v6, v2, v1}, LBa/k;-><init>(Lz0/t0;I)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v0, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    :cond_a
    check-cast v6, Loi/a;

    .line 144
    .line 145
    invoke-virtual {v0, v8}, Lz0/q;->Y(Z)V

    .line 146
    .line 147
    .line 148
    new-instance v1, LBa/D;

    .line 149
    .line 150
    invoke-direct {v1, v13, v3, v4}, LBa/D;-><init>(La0/g;LBa/l0;LH0/h;)V

    .line 151
    .line 152
    .line 153
    const v8, 0x5a81a3da

    .line 154
    .line 155
    .line 156
    invoke-static {v8, v10, v1, v0}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 157
    .line 158
    .line 159
    move-result-object v18

    .line 160
    const/16 v16, 0x0

    .line 161
    .line 162
    const/high16 v20, 0x30c00000

    .line 163
    .line 164
    const/4 v8, 0x0

    .line 165
    move/from16 v17, v9

    .line 166
    .line 167
    const-wide/16 v9, 0x0

    .line 168
    .line 169
    const/4 v11, 0x0

    .line 170
    const/4 v12, 0x0

    .line 171
    const/16 v21, 0x53c

    .line 172
    .line 173
    move/from16 v19, v7

    .line 174
    .line 175
    move-object v7, v6

    .line 176
    move/from16 v6, v19

    .line 177
    .line 178
    move-object/from16 v19, v0

    .line 179
    .line 180
    invoke-static/range {v6 .. v21}, Lw0/r;->a(ZLoi/a;LO0/i;JLK/p1;LS1/T;LV0/f0;JFFLH0/h;Lz0/n;II)V

    .line 181
    .line 182
    .line 183
    :goto_6
    invoke-virtual/range {v19 .. v19}, Lz0/q;->a0()Lz0/S0;

    .line 184
    .line 185
    .line 186
    move-result-object v6

    .line 187
    if-eqz v6, :cond_b

    .line 188
    .line 189
    new-instance v0, LBa/m;

    .line 190
    .line 191
    move-object/from16 v1, p0

    .line 192
    .line 193
    invoke-direct/range {v0 .. v5}, LBa/m;-><init>(LBa/C;Lz0/t0;LBa/l0;LH0/h;I)V

    .line 194
    .line 195
    .line 196
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 197
    .line 198
    :cond_b
    return-void
.end method

.method public final c(LO0/i;LS/R0;Lb1/d;Loi/a;Lz0/n;I)V
    .locals 16

    .line 1
    move-object/from16 v4, p3

    .line 2
    .line 3
    move-object/from16 v5, p4

    .line 4
    .line 5
    const v0, 0x6b597564

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p5

    .line 9
    .line 10
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v13

    .line 14
    move-object/from16 v2, p1

    .line 15
    .line 16
    invoke-virtual {v13, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    const/4 v0, 0x4

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v0, 0x2

    .line 25
    :goto_0
    or-int v0, p6, v0

    .line 26
    .line 27
    move-object/from16 v3, p2

    .line 28
    .line 29
    invoke-virtual {v13, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    const/16 v1, 0x20

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    const/16 v1, 0x10

    .line 39
    .line 40
    :goto_1
    or-int/2addr v0, v1

    .line 41
    invoke-virtual {v13, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_2

    .line 46
    .line 47
    const/16 v1, 0x100

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_2
    const/16 v1, 0x80

    .line 51
    .line 52
    :goto_2
    or-int/2addr v0, v1

    .line 53
    invoke-virtual {v13, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    const/16 v6, 0x800

    .line 58
    .line 59
    if-eqz v1, :cond_3

    .line 60
    .line 61
    move v1, v6

    .line 62
    goto :goto_3

    .line 63
    :cond_3
    const/16 v1, 0x400

    .line 64
    .line 65
    :goto_3
    or-int/2addr v0, v1

    .line 66
    and-int/lit16 v1, v0, 0x2493

    .line 67
    .line 68
    const/16 v7, 0x2492

    .line 69
    .line 70
    if-ne v1, v7, :cond_5

    .line 71
    .line 72
    invoke-virtual {v13}, Lz0/q;->j()Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-nez v1, :cond_4

    .line 77
    .line 78
    goto :goto_4

    .line 79
    :cond_4
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 80
    .line 81
    .line 82
    goto :goto_7

    .line 83
    :cond_5
    :goto_4
    sget-object v1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->f:Lz0/E1;

    .line 84
    .line 85
    invoke-virtual {v13, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    check-cast v1, Landroid/view/View;

    .line 90
    .line 91
    const v7, 0x7f140778

    .line 92
    .line 93
    .line 94
    invoke-static {v13, v7}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v9

    .line 98
    if-nez v4, :cond_6

    .line 99
    .line 100
    invoke-static {}, Lr0/a;->a()Lb1/d;

    .line 101
    .line 102
    .line 103
    move-result-object v7

    .line 104
    move-object v10, v7

    .line 105
    goto :goto_5

    .line 106
    :cond_6
    move-object v10, v4

    .line 107
    :goto_5
    const v7, -0x573b5130

    .line 108
    .line 109
    .line 110
    invoke-virtual {v13, v7}, Lz0/q;->P(I)V

    .line 111
    .line 112
    .line 113
    and-int/lit16 v7, v0, 0x1c00

    .line 114
    .line 115
    const/4 v8, 0x0

    .line 116
    if-ne v7, v6, :cond_7

    .line 117
    .line 118
    const/4 v6, 0x1

    .line 119
    goto :goto_6

    .line 120
    :cond_7
    move v6, v8

    .line 121
    :goto_6
    invoke-virtual {v13, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v7

    .line 125
    or-int/2addr v6, v7

    .line 126
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v7

    .line 130
    if-nez v6, :cond_8

    .line 131
    .line 132
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 133
    .line 134
    if-ne v7, v6, :cond_9

    .line 135
    .line 136
    :cond_8
    new-instance v7, LBa/u;

    .line 137
    .line 138
    const/4 v6, 0x0

    .line 139
    invoke-direct {v7, v5, v6, v1}, LBa/u;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v13, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    :cond_9
    move-object v12, v7

    .line 146
    check-cast v12, Loi/a;

    .line 147
    .line 148
    invoke-virtual {v13, v8}, Lz0/q;->Y(Z)V

    .line 149
    .line 150
    .line 151
    and-int/lit8 v0, v0, 0x7e

    .line 152
    .line 153
    const/high16 v1, 0x180000

    .line 154
    .line 155
    or-int v14, v0, v1

    .line 156
    .line 157
    const/16 v15, 0x10

    .line 158
    .line 159
    const/4 v11, 0x0

    .line 160
    move-object/from16 v6, p0

    .line 161
    .line 162
    move-object v7, v2

    .line 163
    move-object v8, v3

    .line 164
    invoke-virtual/range {v6 .. v15}, LBa/C;->f(LO0/i;LS/R0;Ljava/lang/String;Lb1/d;LV0/y;Loi/a;Lz0/n;II)V

    .line 165
    .line 166
    .line 167
    :goto_7
    invoke-virtual {v13}, Lz0/q;->a0()Lz0/S0;

    .line 168
    .line 169
    .line 170
    move-result-object v7

    .line 171
    if-eqz v7, :cond_a

    .line 172
    .line 173
    new-instance v0, LBa/v;

    .line 174
    .line 175
    move-object/from16 v1, p0

    .line 176
    .line 177
    move-object/from16 v2, p1

    .line 178
    .line 179
    move-object/from16 v3, p2

    .line 180
    .line 181
    move/from16 v6, p6

    .line 182
    .line 183
    invoke-direct/range {v0 .. v6}, LBa/v;-><init>(LBa/C;LO0/i;LS/R0;Lb1/d;Loi/a;I)V

    .line 184
    .line 185
    .line 186
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 187
    .line 188
    :cond_a
    return-void
.end method

.method public final d(Ljava/lang/String;ILz0/n;II)V
    .locals 9

    .line 1
    const-string v0, "title"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, 0x19f1d86d

    .line 7
    .line 8
    .line 9
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 10
    .line 11
    .line 12
    move-result-object v6

    .line 13
    invoke-virtual {v6, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v1, 0x2

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    const/4 v0, 0x4

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move v0, v1

    .line 23
    :goto_0
    or-int/2addr v0, p4

    .line 24
    and-int/lit8 v3, p5, 0x2

    .line 25
    .line 26
    if-eqz v3, :cond_1

    .line 27
    .line 28
    or-int/lit8 v0, v0, 0x30

    .line 29
    .line 30
    goto :goto_2

    .line 31
    :cond_1
    invoke-virtual {v6, p2}, Lz0/q;->e(I)Z

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    if-eqz v5, :cond_2

    .line 36
    .line 37
    const/16 v5, 0x20

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_2
    const/16 v5, 0x10

    .line 41
    .line 42
    :goto_1
    or-int/2addr v0, v5

    .line 43
    :goto_2
    and-int/lit8 v0, v0, 0x13

    .line 44
    .line 45
    const/16 v5, 0x12

    .line 46
    .line 47
    if-ne v0, v5, :cond_4

    .line 48
    .line 49
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-nez v0, :cond_3

    .line 54
    .line 55
    goto :goto_3

    .line 56
    :cond_3
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 57
    .line 58
    .line 59
    move v3, p2

    .line 60
    goto :goto_6

    .line 61
    :cond_4
    :goto_3
    if-eqz v3, :cond_5

    .line 62
    .line 63
    const/4 v0, 0x0

    .line 64
    goto :goto_4

    .line 65
    :cond_5
    move v0, p2

    .line 66
    :goto_4
    sget-object v3, LRb/n;->e:Lz0/E1;

    .line 67
    .line 68
    invoke-virtual {v6, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    check-cast v3, Lbc/g;

    .line 73
    .line 74
    iget-object v3, v3, Lbc/g;->n:Lg8/a;

    .line 75
    .line 76
    invoke-virtual {v3, v6}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    sget-object v4, LRb/n;->c:Lz0/E1;

    .line 81
    .line 82
    invoke-virtual {v6, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    check-cast v5, Lbc/l;

    .line 87
    .line 88
    iget v5, v5, Lbc/l;->t:F

    .line 89
    .line 90
    invoke-virtual {v6, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    check-cast v4, Lbc/l;

    .line 95
    .line 96
    iget v4, v4, Lbc/l;->u:F

    .line 97
    .line 98
    int-to-float v7, v1

    .line 99
    mul-float/2addr v4, v7

    .line 100
    add-float/2addr v4, v5

    .line 101
    const/4 v5, 0x1

    .line 102
    if-ge v0, v5, :cond_6

    .line 103
    .line 104
    move v7, v5

    .line 105
    goto :goto_5

    .line 106
    :cond_6
    move v7, v0

    .line 107
    :goto_5
    int-to-float v7, v7

    .line 108
    mul-float/2addr v4, v7

    .line 109
    sget-object v7, LO0/i$a;->a:LO0/i$a;

    .line 110
    .line 111
    const/high16 v8, 0x3f800000    # 1.0f

    .line 112
    .line 113
    invoke-static {v7, v8}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 114
    .line 115
    .line 116
    move-result-object v7

    .line 117
    sget v8, Lw0/k6;->a:F

    .line 118
    .line 119
    invoke-static {v7, v8}, LS/f1;->i(LO0/i;F)LO0/i;

    .line 120
    .line 121
    .line 122
    move-result-object v7

    .line 123
    const/4 v8, 0x0

    .line 124
    invoke-static {v7, v4, v8, v1}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    sget-object v4, LO0/c$a;->e:LO0/e;

    .line 129
    .line 130
    new-instance v7, LBa/C$b;

    .line 131
    .line 132
    invoke-direct {v7, p1, v3}, LBa/C$b;-><init>(Ljava/lang/String;Lz1/X;)V

    .line 133
    .line 134
    .line 135
    const v3, -0x5422d2a9

    .line 136
    .line 137
    .line 138
    invoke-static {v3, v5, v7, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 139
    .line 140
    .line 141
    move-result-object v5

    .line 142
    const/16 v7, 0xc30

    .line 143
    .line 144
    const/4 v8, 0x4

    .line 145
    move-object v3, v1

    .line 146
    invoke-static/range {v3 .. v8}, LS/u;->a(LO0/i;LO0/e;LH0/h;Lz0/n;II)V

    .line 147
    .line 148
    .line 149
    move v3, v0

    .line 150
    :goto_6
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 151
    .line 152
    .line 153
    move-result-object v6

    .line 154
    if-eqz v6, :cond_7

    .line 155
    .line 156
    new-instance v0, LBa/l;

    .line 157
    .line 158
    move-object v1, p0

    .line 159
    move-object v2, p1

    .line 160
    move v4, p4

    .line 161
    move v5, p5

    .line 162
    invoke-direct/range {v0 .. v5}, LBa/l;-><init>(LBa/C;Ljava/lang/String;III)V

    .line 163
    .line 164
    .line 165
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 166
    .line 167
    :cond_7
    return-void
.end method

.method public final e(LO0/i;LS/R0;Loi/a;LV0/y;LH0/h;Lz0/n;II)V
    .locals 31

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    move-object/from16 v9, p3

    .line 6
    .line 7
    move-object/from16 v0, p5

    .line 8
    .line 9
    move/from16 v1, p7

    .line 10
    .line 11
    const-string v4, "onClick"

    .line 12
    .line 13
    invoke-static {v9, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const v4, -0x187edc46

    .line 17
    .line 18
    .line 19
    move-object/from16 v5, p6

    .line 20
    .line 21
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    .line 22
    .line 23
    .line 24
    move-result-object v13

    .line 25
    and-int/lit8 v4, v1, 0x6

    .line 26
    .line 27
    if-nez v4, :cond_1

    .line 28
    .line 29
    invoke-virtual {v13, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-eqz v4, :cond_0

    .line 34
    .line 35
    const/4 v4, 0x4

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 v4, 0x2

    .line 38
    :goto_0
    or-int/2addr v4, v1

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    move v4, v1

    .line 41
    :goto_1
    and-int/lit8 v5, v1, 0x30

    .line 42
    .line 43
    if-nez v5, :cond_3

    .line 44
    .line 45
    invoke-virtual {v13, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    if-eqz v5, :cond_2

    .line 50
    .line 51
    const/16 v5, 0x20

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    const/16 v5, 0x10

    .line 55
    .line 56
    :goto_2
    or-int/2addr v4, v5

    .line 57
    :cond_3
    and-int/lit16 v5, v1, 0x180

    .line 58
    .line 59
    if-nez v5, :cond_5

    .line 60
    .line 61
    invoke-virtual {v13, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v5

    .line 65
    if-eqz v5, :cond_4

    .line 66
    .line 67
    const/16 v5, 0x100

    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_4
    const/16 v5, 0x80

    .line 71
    .line 72
    :goto_3
    or-int/2addr v4, v5

    .line 73
    :cond_5
    and-int/lit8 v5, p8, 0x8

    .line 74
    .line 75
    if-eqz v5, :cond_7

    .line 76
    .line 77
    or-int/lit16 v4, v4, 0xc00

    .line 78
    .line 79
    :cond_6
    move-object/from16 v6, p4

    .line 80
    .line 81
    goto :goto_5

    .line 82
    :cond_7
    and-int/lit16 v6, v1, 0xc00

    .line 83
    .line 84
    if-nez v6, :cond_6

    .line 85
    .line 86
    move-object/from16 v6, p4

    .line 87
    .line 88
    invoke-virtual {v13, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v7

    .line 92
    if-eqz v7, :cond_8

    .line 93
    .line 94
    const/16 v7, 0x800

    .line 95
    .line 96
    goto :goto_4

    .line 97
    :cond_8
    const/16 v7, 0x400

    .line 98
    .line 99
    :goto_4
    or-int/2addr v4, v7

    .line 100
    :goto_5
    and-int/lit16 v7, v1, 0x6000

    .line 101
    .line 102
    if-nez v7, :cond_a

    .line 103
    .line 104
    invoke-virtual {v13, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v7

    .line 108
    if-eqz v7, :cond_9

    .line 109
    .line 110
    const/16 v7, 0x4000

    .line 111
    .line 112
    goto :goto_6

    .line 113
    :cond_9
    const/16 v7, 0x2000

    .line 114
    .line 115
    :goto_6
    or-int/2addr v4, v7

    .line 116
    :cond_a
    and-int/lit16 v4, v4, 0x2493

    .line 117
    .line 118
    const/16 v7, 0x2492

    .line 119
    .line 120
    if-ne v4, v7, :cond_c

    .line 121
    .line 122
    invoke-virtual {v13}, Lz0/q;->j()Z

    .line 123
    .line 124
    .line 125
    move-result v4

    .line 126
    if-nez v4, :cond_b

    .line 127
    .line 128
    goto :goto_7

    .line 129
    :cond_b
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 130
    .line 131
    .line 132
    move-object v5, v6

    .line 133
    goto/16 :goto_14

    .line 134
    .line 135
    :cond_c
    :goto_7
    if-eqz v5, :cond_d

    .line 136
    .line 137
    const/4 v4, 0x0

    .line 138
    goto :goto_8

    .line 139
    :cond_d
    move-object v4, v6

    .line 140
    :goto_8
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 141
    .line 142
    sget-object v6, LO0/c$a;->a:LO0/e;

    .line 143
    .line 144
    const/4 v7, 0x0

    .line 145
    invoke-static {v6, v7}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 146
    .line 147
    .line 148
    move-result-object v6

    .line 149
    iget-wide v10, v13, Lz0/q;->T:J

    .line 150
    .line 151
    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    .line 152
    .line 153
    .line 154
    move-result v8

    .line 155
    invoke-virtual {v13}, Lz0/q;->T()Lz0/J0;

    .line 156
    .line 157
    .line 158
    move-result-object v10

    .line 159
    invoke-static {v5, v13}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 160
    .line 161
    .line 162
    move-result-object v11

    .line 163
    sget-object v12, Lo1/g;->I:Lo1/g$a;

    .line 164
    .line 165
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 166
    .line 167
    .line 168
    sget-object v12, Lo1/g$a;->b:Lo1/E$a;

    .line 169
    .line 170
    invoke-virtual {v13}, Lz0/q;->G()V

    .line 171
    .line 172
    .line 173
    iget-boolean v14, v13, Lz0/q;->S:Z

    .line 174
    .line 175
    if-eqz v14, :cond_e

    .line 176
    .line 177
    invoke-virtual {v13, v12}, Lz0/q;->H(Loi/a;)V

    .line 178
    .line 179
    .line 180
    goto :goto_9

    .line 181
    :cond_e
    invoke-virtual {v13}, Lz0/q;->r()V

    .line 182
    .line 183
    .line 184
    :goto_9
    sget-object v14, Lo1/g$a;->f:Lo1/g$a$c;

    .line 185
    .line 186
    invoke-static {v6, v14, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 187
    .line 188
    .line 189
    sget-object v6, Lo1/g$a;->e:Lo1/g$a$e;

    .line 190
    .line 191
    invoke-static {v10, v6, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 192
    .line 193
    .line 194
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 195
    .line 196
    .line 197
    move-result-object v8

    .line 198
    sget-object v10, Lo1/g$a;->g:Lo1/g$a$b;

    .line 199
    .line 200
    invoke-static {v13, v8, v10}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 201
    .line 202
    .line 203
    sget-object v8, Lo1/g$a;->h:Lo1/g$a$a;

    .line 204
    .line 205
    invoke-static {v13, v8}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 206
    .line 207
    .line 208
    sget-object v15, Lo1/g$a;->d:Lo1/g$a$d;

    .line 209
    .line 210
    invoke-static {v11, v15, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 211
    .line 212
    .line 213
    sget-object v11, LS/q;->a:LS/q;

    .line 214
    .line 215
    sget-object v7, Lf/g;->a:Lz0/J;

    .line 216
    .line 217
    invoke-virtual {v13, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    move-result-object v7

    .line 221
    check-cast v7, Landroid/app/Activity;

    .line 222
    .line 223
    sget-object v1, LRb/n;->a:Lz0/E1;

    .line 224
    .line 225
    invoke-virtual {v13, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v1

    .line 229
    check-cast v1, Leightbitlab/com/blurview/BlurTarget;

    .line 230
    .line 231
    move-object/from16 p6, v4

    .line 232
    .line 233
    sget-object v4, LRb/n;->b:Lz0/E1;

    .line 234
    .line 235
    invoke-virtual {v13, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    move-result-object v4

    .line 239
    check-cast v4, Lmh/w;

    .line 240
    .line 241
    move-object/from16 v16, v12

    .line 242
    .line 243
    sget-object v12, Lz0/n$a;->a:Lz0/n$a$a;

    .line 244
    .line 245
    if-eqz v7, :cond_11

    .line 246
    .line 247
    if-eqz v1, :cond_11

    .line 248
    .line 249
    const v4, 0x6b405c2e

    .line 250
    .line 251
    .line 252
    invoke-virtual {v13, v4}, Lz0/q;->P(I)V

    .line 253
    .line 254
    .line 255
    invoke-virtual {v11}, LS/q;->b()LO0/i;

    .line 256
    .line 257
    .line 258
    move-result-object v4

    .line 259
    invoke-static {v4, v3}, LS/O0;->e(LO0/i;LS/R0;)LO0/i;

    .line 260
    .line 261
    .line 262
    move-result-object v4

    .line 263
    sget-object v11, La0/h;->a:La0/g;

    .line 264
    .line 265
    invoke-static {v4, v11}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 266
    .line 267
    .line 268
    move-result-object v11

    .line 269
    const v4, -0x1d9275f2

    .line 270
    .line 271
    .line 272
    invoke-virtual {v13, v4}, Lz0/q;->P(I)V

    .line 273
    .line 274
    .line 275
    invoke-virtual {v13, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 276
    .line 277
    .line 278
    move-result v4

    .line 279
    invoke-virtual {v13, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 280
    .line 281
    .line 282
    move-result v17

    .line 283
    or-int v4, v4, v17

    .line 284
    .line 285
    move/from16 v17, v4

    .line 286
    .line 287
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 288
    .line 289
    .line 290
    move-result-object v4

    .line 291
    if-nez v17, :cond_10

    .line 292
    .line 293
    if-ne v4, v12, :cond_f

    .line 294
    .line 295
    goto :goto_a

    .line 296
    :cond_f
    move-object/from16 v17, v6

    .line 297
    .line 298
    goto :goto_b

    .line 299
    :cond_10
    :goto_a
    new-instance v4, LBa/g;

    .line 300
    .line 301
    move-object/from16 v17, v6

    .line 302
    .line 303
    const/4 v6, 0x0

    .line 304
    invoke-direct {v4, v7, v6, v1}, LBa/g;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 305
    .line 306
    .line 307
    invoke-virtual {v13, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 308
    .line 309
    .line 310
    :goto_b
    check-cast v4, Loi/l;

    .line 311
    .line 312
    const/4 v1, 0x0

    .line 313
    invoke-virtual {v13, v1}, Lz0/q;->Y(Z)V

    .line 314
    .line 315
    .line 316
    move-object v6, v15

    .line 317
    const/4 v15, 0x4

    .line 318
    move-object v7, v12

    .line 319
    const/4 v12, 0x0

    .line 320
    move-object/from16 v18, v14

    .line 321
    .line 322
    const/4 v14, 0x0

    .line 323
    move-object/from16 v30, v10

    .line 324
    .line 325
    move-object v10, v4

    .line 326
    move-object v4, v7

    .line 327
    move-object v7, v6

    .line 328
    move-object/from16 v6, v30

    .line 329
    .line 330
    invoke-static/range {v10 .. v15}, LR1/e;->b(Loi/l;LO0/i;Loi/l;Lz0/n;II)V

    .line 331
    .line 332
    .line 333
    invoke-virtual {v13, v1}, Lz0/q;->Y(Z)V

    .line 334
    .line 335
    .line 336
    move-object v1, v4

    .line 337
    goto/16 :goto_11

    .line 338
    .line 339
    :cond_11
    move-object/from16 v17, v6

    .line 340
    .line 341
    move-object v6, v10

    .line 342
    move-object v1, v12

    .line 343
    move-object/from16 v18, v14

    .line 344
    .line 345
    move-object v7, v15

    .line 346
    if-eqz v4, :cond_17

    .line 347
    .line 348
    const v10, 0x6b4f6c0c

    .line 349
    .line 350
    .line 351
    invoke-virtual {v13, v10}, Lz0/q;->P(I)V

    .line 352
    .line 353
    .line 354
    invoke-static {v13}, Lt3/a;->a(Lz0/n;)Landroidx/lifecycle/g0;

    .line 355
    .line 356
    .line 357
    move-result-object v10

    .line 358
    if-eqz v10, :cond_16

    .line 359
    .line 360
    instance-of v12, v10, Landroidx/lifecycle/q;

    .line 361
    .line 362
    if-eqz v12, :cond_12

    .line 363
    .line 364
    move-object v12, v10

    .line 365
    check-cast v12, Landroidx/lifecycle/q;

    .line 366
    .line 367
    invoke-interface {v12}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 368
    .line 369
    .line 370
    move-result-object v12

    .line 371
    goto :goto_c

    .line 372
    :cond_12
    sget-object v12, Ls3/a$a;->b:Ls3/a$a;

    .line 373
    .line 374
    :goto_c
    sget-object v14, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 375
    .line 376
    const-class v15, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 377
    .line 378
    invoke-virtual {v14, v15}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 379
    .line 380
    .line 381
    move-result-object v14

    .line 382
    invoke-static {v14, v10, v12, v13}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 383
    .line 384
    .line 385
    move-result-object v10

    .line 386
    check-cast v10, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 387
    .line 388
    invoke-virtual {v10}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->getFloatingElementColorScheme()Landroidx/lifecycle/H;

    .line 389
    .line 390
    .line 391
    move-result-object v10

    .line 392
    invoke-static {v10, v13}, Lcom/apple/android/music/library3/librarypin/j;->g(Landroidx/lifecycle/H;Lz0/n;)Lz0/t0;

    .line 393
    .line 394
    .line 395
    move-result-object v10

    .line 396
    invoke-interface {v10}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 397
    .line 398
    .line 399
    move-result-object v10

    .line 400
    check-cast v10, LBa/l0;

    .line 401
    .line 402
    if-nez v10, :cond_13

    .line 403
    .line 404
    sget-object v10, LBa/l0;->c:LBa/l0;

    .line 405
    .line 406
    :cond_13
    const v12, -0x1d91f535

    .line 407
    .line 408
    .line 409
    invoke-virtual {v13, v12}, Lz0/q;->P(I)V

    .line 410
    .line 411
    .line 412
    sget-object v12, LBa/l0;->c:LBa/l0;

    .line 413
    .line 414
    invoke-static {v10, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 415
    .line 416
    .line 417
    move-result v12

    .line 418
    if-eqz v12, :cond_14

    .line 419
    .line 420
    invoke-static {v13}, LB3/h;->m(Lz0/n;)Z

    .line 421
    .line 422
    .line 423
    move-result v10

    .line 424
    :goto_d
    const/4 v12, 0x0

    .line 425
    goto :goto_e

    .line 426
    :cond_14
    iget-boolean v10, v10, LBa/l0;->a:Z

    .line 427
    .line 428
    goto :goto_d

    .line 429
    :goto_e
    invoke-virtual {v13, v12}, Lz0/q;->Y(Z)V

    .line 430
    .line 431
    .line 432
    invoke-virtual {v11}, LS/q;->b()LO0/i;

    .line 433
    .line 434
    .line 435
    move-result-object v11

    .line 436
    invoke-static {v11, v3}, LS/O0;->e(LO0/i;LS/R0;)LO0/i;

    .line 437
    .line 438
    .line 439
    move-result-object v11

    .line 440
    sget-object v12, La0/h;->a:La0/g;

    .line 441
    .line 442
    invoke-static {v11, v12}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 443
    .line 444
    .line 445
    move-result-object v11

    .line 446
    new-instance v19, Lmh/x;

    .line 447
    .line 448
    if-eqz v10, :cond_15

    .line 449
    .line 450
    sget-wide v14, LV0/y;->b:J

    .line 451
    .line 452
    :goto_f
    move-wide/from16 v20, v14

    .line 453
    .line 454
    goto :goto_10

    .line 455
    :cond_15
    sget-wide v14, LV0/y;->e:J

    .line 456
    .line 457
    goto :goto_f

    .line 458
    :goto_10
    const/high16 v23, 0x41800000    # 16.0f

    .line 459
    .line 460
    const/16 v24, 0x0

    .line 461
    .line 462
    const/16 v22, 0x0

    .line 463
    .line 464
    const/16 v25, 0x18

    .line 465
    .line 466
    invoke-direct/range {v19 .. v25}, Lmh/x;-><init>(JLmh/z;FFI)V

    .line 467
    .line 468
    .line 469
    move-object/from16 v10, v19

    .line 470
    .line 471
    const-string v12, "<this>"

    .line 472
    .line 473
    invoke-static {v11, v12}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 474
    .line 475
    .line 476
    new-instance v12, LK/p;

    .line 477
    .line 478
    const/4 v14, 0x4

    .line 479
    invoke-direct {v12, v14}, LK/p;-><init>(I)V

    .line 480
    .line 481
    .line 482
    invoke-static {v11, v4, v10, v12}, Lmh/h;->a(LO0/i;Lmh/w;Lmh/x;Loi/l;)LO0/i;

    .line 483
    .line 484
    .line 485
    move-result-object v4

    .line 486
    const/4 v12, 0x0

    .line 487
    invoke-static {v4, v13, v12}, LS/l;->a(LO0/i;Lz0/n;I)V

    .line 488
    .line 489
    .line 490
    invoke-virtual {v13, v12}, Lz0/q;->Y(Z)V

    .line 491
    .line 492
    .line 493
    goto :goto_11

    .line 494
    :cond_16
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 495
    .line 496
    const-string v1, "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"

    .line 497
    .line 498
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 499
    .line 500
    .line 501
    throw v0

    .line 502
    :cond_17
    const/4 v12, 0x0

    .line 503
    const v4, 0x6b61b52b

    .line 504
    .line 505
    .line 506
    invoke-virtual {v13, v4}, Lz0/q;->P(I)V

    .line 507
    .line 508
    .line 509
    invoke-virtual {v13, v12}, Lz0/q;->Y(Z)V

    .line 510
    .line 511
    .line 512
    :goto_11
    invoke-static {v5, v3}, LS/O0;->e(LO0/i;LS/R0;)LO0/i;

    .line 513
    .line 514
    .line 515
    move-result-object v4

    .line 516
    invoke-interface {v4, v2}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 517
    .line 518
    .line 519
    move-result-object v4

    .line 520
    const v5, 0x7f070198

    .line 521
    .line 522
    .line 523
    invoke-static {v13, v5}, LE1/M;->f(Lz0/n;I)F

    .line 524
    .line 525
    .line 526
    move-result v5

    .line 527
    sget-object v10, La0/h;->a:La0/g;

    .line 528
    .line 529
    invoke-static {v4, v5, v10}, Lcom/apple/android/music/utils/ExtensionsKt;->d(LO0/i;FLV0/f0;)LO0/i;

    .line 530
    .line 531
    .line 532
    move-result-object v4

    .line 533
    sget-object v11, LRb/n;->d:Lz0/E1;

    .line 534
    .line 535
    invoke-virtual {v13, v11}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 536
    .line 537
    .line 538
    move-result-object v5

    .line 539
    check-cast v5, Lbc/a;

    .line 540
    .line 541
    iget-wide v14, v5, Lbc/a;->S:J

    .line 542
    .line 543
    invoke-static {v4, v14, v15, v10}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 544
    .line 545
    .line 546
    move-result-object v4

    .line 547
    const v5, 0x7f070062

    .line 548
    .line 549
    .line 550
    invoke-static {v13, v5}, LE1/M;->f(Lz0/n;I)F

    .line 551
    .line 552
    .line 553
    move-result v5

    .line 554
    invoke-virtual {v13, v11}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 555
    .line 556
    .line 557
    move-result-object v12

    .line 558
    check-cast v12, Lbc/a;

    .line 559
    .line 560
    iget-wide v14, v12, Lbc/a;->T:J

    .line 561
    .line 562
    invoke-static {v5, v14, v15, v4, v10}, LK/E;->a(FJLO0/i;LV0/f0;)LO0/i;

    .line 563
    .line 564
    .line 565
    move-result-object v4

    .line 566
    const v5, -0x1d911522

    .line 567
    .line 568
    .line 569
    invoke-virtual {v13, v5}, Lz0/q;->P(I)V

    .line 570
    .line 571
    .line 572
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 573
    .line 574
    .line 575
    move-result-object v5

    .line 576
    if-ne v5, v1, :cond_18

    .line 577
    .line 578
    invoke-static {v13}, LJ3/j;->c(Lz0/q;)LQ/l;

    .line 579
    .line 580
    .line 581
    move-result-object v5

    .line 582
    :cond_18
    check-cast v5, LQ/k;

    .line 583
    .line 584
    const/4 v12, 0x0

    .line 585
    invoke-virtual {v13, v12}, Lz0/q;->Y(Z)V

    .line 586
    .line 587
    .line 588
    const/4 v1, 0x0

    .line 589
    const-wide/16 v14, 0x0

    .line 590
    .line 591
    const/4 v10, 0x6

    .line 592
    invoke-static {v1, v10, v14, v15, v12}, Lw0/C3;->a(FIJZ)Lw0/D3;

    .line 593
    .line 594
    .line 595
    move-result-object v1

    .line 596
    move-object v10, v7

    .line 597
    const/4 v7, 0x0

    .line 598
    move-object v14, v8

    .line 599
    const/4 v8, 0x0

    .line 600
    move-object v15, v10

    .line 601
    const/16 v10, 0x1c

    .line 602
    .line 603
    move-object/from16 v27, v6

    .line 604
    .line 605
    move-object/from16 v28, v14

    .line 606
    .line 607
    move-object/from16 v29, v15

    .line 608
    .line 609
    move-object/from16 v14, v16

    .line 610
    .line 611
    move-object/from16 v26, v17

    .line 612
    .line 613
    move-object/from16 v15, v18

    .line 614
    .line 615
    move-object v6, v1

    .line 616
    move-object/from16 v1, p6

    .line 617
    .line 618
    invoke-static/range {v4 .. v10}, LK/U;->b(LO0/i;LQ/k;LK/I0;ZLw1/l;Loi/a;I)LO0/i;

    .line 619
    .line 620
    .line 621
    move-result-object v4

    .line 622
    sget-object v5, LO0/c$a;->e:LO0/e;

    .line 623
    .line 624
    invoke-static {v5, v12}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 625
    .line 626
    .line 627
    move-result-object v5

    .line 628
    iget-wide v6, v13, Lz0/q;->T:J

    .line 629
    .line 630
    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    .line 631
    .line 632
    .line 633
    move-result v6

    .line 634
    invoke-virtual {v13}, Lz0/q;->T()Lz0/J0;

    .line 635
    .line 636
    .line 637
    move-result-object v7

    .line 638
    invoke-static {v4, v13}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 639
    .line 640
    .line 641
    move-result-object v4

    .line 642
    invoke-virtual {v13}, Lz0/q;->G()V

    .line 643
    .line 644
    .line 645
    iget-boolean v8, v13, Lz0/q;->S:Z

    .line 646
    .line 647
    if-eqz v8, :cond_19

    .line 648
    .line 649
    invoke-virtual {v13, v14}, Lz0/q;->H(Loi/a;)V

    .line 650
    .line 651
    .line 652
    goto :goto_12

    .line 653
    :cond_19
    invoke-virtual {v13}, Lz0/q;->r()V

    .line 654
    .line 655
    .line 656
    :goto_12
    invoke-static {v5, v15, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 657
    .line 658
    .line 659
    move-object/from16 v5, v26

    .line 660
    .line 661
    invoke-static {v7, v5, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 662
    .line 663
    .line 664
    move-object/from16 v5, v27

    .line 665
    .line 666
    move-object/from16 v14, v28

    .line 667
    .line 668
    invoke-static {v6, v13, v5, v13, v14}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 669
    .line 670
    .line 671
    move-object/from16 v7, v29

    .line 672
    .line 673
    invoke-static {v4, v7, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 674
    .line 675
    .line 676
    sget-object v4, Lw0/w0;->a:Lz0/T;

    .line 677
    .line 678
    const v5, -0x34a5e941    # -1.4292671E7f

    .line 679
    .line 680
    .line 681
    invoke-virtual {v13, v5}, Lz0/q;->P(I)V

    .line 682
    .line 683
    .line 684
    if-nez v1, :cond_1a

    .line 685
    .line 686
    invoke-virtual {v13, v11}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 687
    .line 688
    .line 689
    move-result-object v5

    .line 690
    check-cast v5, Lbc/a;

    .line 691
    .line 692
    iget-wide v5, v5, Lbc/a;->z:J

    .line 693
    .line 694
    goto :goto_13

    .line 695
    :cond_1a
    iget-wide v5, v1, LV0/y;->a:J

    .line 696
    .line 697
    :goto_13
    invoke-virtual {v13, v12}, Lz0/q;->Y(Z)V

    .line 698
    .line 699
    .line 700
    new-instance v7, LV0/y;

    .line 701
    .line 702
    invoke-direct {v7, v5, v6}, LV0/y;-><init>(J)V

    .line 703
    .line 704
    .line 705
    invoke-virtual {v4, v7}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 706
    .line 707
    .line 708
    move-result-object v4

    .line 709
    new-instance v5, LBa/E;

    .line 710
    .line 711
    invoke-direct {v5, v0}, LBa/E;-><init>(LH0/h;)V

    .line 712
    .line 713
    .line 714
    const v6, 0x5eaf5506

    .line 715
    .line 716
    .line 717
    const/4 v7, 0x1

    .line 718
    invoke-static {v6, v7, v5, v13}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 719
    .line 720
    .line 721
    move-result-object v5

    .line 722
    const/16 v6, 0x38

    .line 723
    .line 724
    invoke-static {v4, v5, v13, v6}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 725
    .line 726
    .line 727
    invoke-virtual {v13, v7}, Lz0/q;->Y(Z)V

    .line 728
    .line 729
    .line 730
    invoke-virtual {v13, v7}, Lz0/q;->Y(Z)V

    .line 731
    .line 732
    .line 733
    move-object v5, v1

    .line 734
    :goto_14
    invoke-virtual {v13}, Lz0/q;->a0()Lz0/S0;

    .line 735
    .line 736
    .line 737
    move-result-object v9

    .line 738
    if-eqz v9, :cond_1b

    .line 739
    .line 740
    new-instance v0, LBa/h;

    .line 741
    .line 742
    move-object/from16 v1, p0

    .line 743
    .line 744
    move-object/from16 v4, p3

    .line 745
    .line 746
    move-object/from16 v6, p5

    .line 747
    .line 748
    move/from16 v7, p7

    .line 749
    .line 750
    move/from16 v8, p8

    .line 751
    .line 752
    invoke-direct/range {v0 .. v8}, LBa/h;-><init>(LBa/C;LO0/i;LS/R0;Loi/a;LV0/y;LH0/h;II)V

    .line 753
    .line 754
    .line 755
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 756
    .line 757
    :cond_1b
    return-void
.end method

.method public final f(LO0/i;LS/R0;Ljava/lang/String;Lb1/d;LV0/y;Loi/a;Lz0/n;II)V
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO0/i;",
            "LS/R0;",
            "Ljava/lang/String;",
            "Lb1/d;",
            "LV0/y;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v4, p3

    .line 2
    .line 3
    move-object/from16 v5, p4

    .line 4
    .line 5
    move-object/from16 v7, p6

    .line 6
    .line 7
    move/from16 v0, p8

    .line 8
    .line 9
    const-string v1, "contentDescription"

    .line 10
    .line 11
    invoke-static {v4, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v1, "imageVector"

    .line 15
    .line 16
    invoke-static {v5, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v1, "onClick"

    .line 20
    .line 21
    invoke-static {v7, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const v1, 0x3cc9cb48

    .line 25
    .line 26
    .line 27
    move-object/from16 v2, p7

    .line 28
    .line 29
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 30
    .line 31
    .line 32
    move-result-object v12

    .line 33
    and-int/lit8 v1, v0, 0x6

    .line 34
    .line 35
    move-object/from16 v2, p1

    .line 36
    .line 37
    if-nez v1, :cond_1

    .line 38
    .line 39
    invoke-virtual {v12, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_0

    .line 44
    .line 45
    const/4 v1, 0x4

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    const/4 v1, 0x2

    .line 48
    :goto_0
    or-int/2addr v1, v0

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    move v1, v0

    .line 51
    :goto_1
    and-int/lit8 v3, p9, 0x2

    .line 52
    .line 53
    if-eqz v3, :cond_3

    .line 54
    .line 55
    or-int/lit8 v1, v1, 0x30

    .line 56
    .line 57
    :cond_2
    move-object/from16 v6, p2

    .line 58
    .line 59
    goto :goto_3

    .line 60
    :cond_3
    and-int/lit8 v6, v0, 0x30

    .line 61
    .line 62
    if-nez v6, :cond_2

    .line 63
    .line 64
    move-object/from16 v6, p2

    .line 65
    .line 66
    invoke-virtual {v12, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v8

    .line 70
    if-eqz v8, :cond_4

    .line 71
    .line 72
    const/16 v8, 0x20

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_4
    const/16 v8, 0x10

    .line 76
    .line 77
    :goto_2
    or-int/2addr v1, v8

    .line 78
    :goto_3
    and-int/lit16 v8, v0, 0x180

    .line 79
    .line 80
    if-nez v8, :cond_6

    .line 81
    .line 82
    invoke-virtual {v12, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v8

    .line 86
    if-eqz v8, :cond_5

    .line 87
    .line 88
    const/16 v8, 0x100

    .line 89
    .line 90
    goto :goto_4

    .line 91
    :cond_5
    const/16 v8, 0x80

    .line 92
    .line 93
    :goto_4
    or-int/2addr v1, v8

    .line 94
    :cond_6
    and-int/lit16 v8, v0, 0xc00

    .line 95
    .line 96
    if-nez v8, :cond_8

    .line 97
    .line 98
    invoke-virtual {v12, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v8

    .line 102
    if-eqz v8, :cond_7

    .line 103
    .line 104
    const/16 v8, 0x800

    .line 105
    .line 106
    goto :goto_5

    .line 107
    :cond_7
    const/16 v8, 0x400

    .line 108
    .line 109
    :goto_5
    or-int/2addr v1, v8

    .line 110
    :cond_8
    and-int/lit8 v8, p9, 0x10

    .line 111
    .line 112
    if-eqz v8, :cond_a

    .line 113
    .line 114
    or-int/lit16 v1, v1, 0x6000

    .line 115
    .line 116
    :cond_9
    move-object/from16 v9, p5

    .line 117
    .line 118
    goto :goto_7

    .line 119
    :cond_a
    and-int/lit16 v9, v0, 0x6000

    .line 120
    .line 121
    if-nez v9, :cond_9

    .line 122
    .line 123
    move-object/from16 v9, p5

    .line 124
    .line 125
    invoke-virtual {v12, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v10

    .line 129
    if-eqz v10, :cond_b

    .line 130
    .line 131
    const/16 v10, 0x4000

    .line 132
    .line 133
    goto :goto_6

    .line 134
    :cond_b
    const/16 v10, 0x2000

    .line 135
    .line 136
    :goto_6
    or-int/2addr v1, v10

    .line 137
    :goto_7
    const/high16 v10, 0x30000

    .line 138
    .line 139
    and-int/2addr v10, v0

    .line 140
    if-nez v10, :cond_d

    .line 141
    .line 142
    invoke-virtual {v12, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-result v10

    .line 146
    if-eqz v10, :cond_c

    .line 147
    .line 148
    const/high16 v10, 0x20000

    .line 149
    .line 150
    goto :goto_8

    .line 151
    :cond_c
    const/high16 v10, 0x10000

    .line 152
    .line 153
    :goto_8
    or-int/2addr v1, v10

    .line 154
    :cond_d
    const/high16 v10, 0x180000

    .line 155
    .line 156
    and-int/2addr v10, v0

    .line 157
    if-nez v10, :cond_f

    .line 158
    .line 159
    invoke-virtual {v12, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result v10

    .line 163
    if-eqz v10, :cond_e

    .line 164
    .line 165
    const/high16 v10, 0x100000

    .line 166
    .line 167
    goto :goto_9

    .line 168
    :cond_e
    const/high16 v10, 0x80000

    .line 169
    .line 170
    :goto_9
    or-int/2addr v1, v10

    .line 171
    :cond_f
    const v10, 0x92493

    .line 172
    .line 173
    .line 174
    and-int/2addr v10, v1

    .line 175
    const v11, 0x92492

    .line 176
    .line 177
    .line 178
    if-ne v10, v11, :cond_11

    .line 179
    .line 180
    invoke-virtual {v12}, Lz0/q;->j()Z

    .line 181
    .line 182
    .line 183
    move-result v10

    .line 184
    if-nez v10, :cond_10

    .line 185
    .line 186
    goto :goto_a

    .line 187
    :cond_10
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 188
    .line 189
    .line 190
    move-object v3, v6

    .line 191
    move-object v6, v9

    .line 192
    goto :goto_c

    .line 193
    :cond_11
    :goto_a
    if-eqz v3, :cond_12

    .line 194
    .line 195
    sget-object v3, LS/R0;->a:LS/R0$b;

    .line 196
    .line 197
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 198
    .line 199
    .line 200
    sget-object v3, LS/R0$b;->b:LS/R0$a;

    .line 201
    .line 202
    move-object v6, v3

    .line 203
    :cond_12
    if-eqz v8, :cond_13

    .line 204
    .line 205
    const/4 v3, 0x0

    .line 206
    move-object v10, v3

    .line 207
    goto :goto_b

    .line 208
    :cond_13
    move-object v10, v9

    .line 209
    :goto_b
    new-instance v3, LBa/C$c;

    .line 210
    .line 211
    invoke-direct {v3, v5, v4}, LBa/C$c;-><init>(Lb1/d;Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    const v8, -0x2f8ad850

    .line 215
    .line 216
    .line 217
    const/4 v9, 0x1

    .line 218
    invoke-static {v8, v9, v3, v12}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 219
    .line 220
    .line 221
    move-result-object v11

    .line 222
    and-int/lit8 v3, v1, 0xe

    .line 223
    .line 224
    or-int/lit16 v3, v3, 0x6000

    .line 225
    .line 226
    and-int/lit8 v8, v1, 0x70

    .line 227
    .line 228
    or-int/2addr v3, v8

    .line 229
    shr-int/lit8 v8, v1, 0x9

    .line 230
    .line 231
    and-int/lit16 v8, v8, 0x380

    .line 232
    .line 233
    or-int/2addr v3, v8

    .line 234
    shr-int/lit8 v1, v1, 0x3

    .line 235
    .line 236
    and-int/lit16 v8, v1, 0x1c00

    .line 237
    .line 238
    or-int/2addr v3, v8

    .line 239
    const/high16 v8, 0x70000

    .line 240
    .line 241
    and-int/2addr v1, v8

    .line 242
    or-int v13, v3, v1

    .line 243
    .line 244
    const/4 v14, 0x0

    .line 245
    move-object v8, v6

    .line 246
    move-object v9, v7

    .line 247
    move-object v6, p0

    .line 248
    move-object v7, v2

    .line 249
    invoke-virtual/range {v6 .. v14}, LBa/C;->e(LO0/i;LS/R0;Loi/a;LV0/y;LH0/h;Lz0/n;II)V

    .line 250
    .line 251
    .line 252
    move-object v3, v8

    .line 253
    move-object v6, v10

    .line 254
    :goto_c
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 255
    .line 256
    .line 257
    move-result-object v10

    .line 258
    if-eqz v10, :cond_14

    .line 259
    .line 260
    new-instance v0, LBa/e;

    .line 261
    .line 262
    move-object v1, p0

    .line 263
    move-object/from16 v2, p1

    .line 264
    .line 265
    move-object/from16 v7, p6

    .line 266
    .line 267
    move/from16 v8, p8

    .line 268
    .line 269
    move/from16 v9, p9

    .line 270
    .line 271
    invoke-direct/range {v0 .. v9}, LBa/e;-><init>(LBa/C;LO0/i;LS/R0;Ljava/lang/String;Lb1/d;LV0/y;Loi/a;II)V

    .line 272
    .line 273
    .line 274
    iput-object v0, v10, Lz0/S0;->d:Loi/p;

    .line 275
    .line 276
    :cond_14
    return-void
.end method

.method public final g(LO0/i;LS/R0;Loi/a;Lz0/n;I)V
    .locals 16

    .line 1
    move/from16 v5, p5

    .line 2
    .line 3
    const v0, 0x1ba1c937

    .line 4
    .line 5
    .line 6
    move-object/from16 v1, p4

    .line 7
    .line 8
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v13

    .line 12
    and-int/lit8 v0, v5, 0x6

    .line 13
    .line 14
    move-object/from16 v2, p1

    .line 15
    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {v13, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v0, 0x2

    .line 27
    :goto_0
    or-int/2addr v0, v5

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move v0, v5

    .line 30
    :goto_1
    and-int/lit8 v1, v5, 0x30

    .line 31
    .line 32
    move-object/from16 v3, p2

    .line 33
    .line 34
    if-nez v1, :cond_3

    .line 35
    .line 36
    invoke-virtual {v13, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_2

    .line 41
    .line 42
    const/16 v1, 0x20

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_2
    const/16 v1, 0x10

    .line 46
    .line 47
    :goto_2
    or-int/2addr v0, v1

    .line 48
    :cond_3
    and-int/lit16 v1, v5, 0x180

    .line 49
    .line 50
    move-object/from16 v12, p3

    .line 51
    .line 52
    if-nez v1, :cond_5

    .line 53
    .line 54
    invoke-virtual {v13, v12}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-eqz v1, :cond_4

    .line 59
    .line 60
    const/16 v1, 0x100

    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_4
    const/16 v1, 0x80

    .line 64
    .line 65
    :goto_3
    or-int/2addr v0, v1

    .line 66
    :cond_5
    and-int/lit16 v1, v5, 0xc00

    .line 67
    .line 68
    if-nez v1, :cond_7

    .line 69
    .line 70
    move-object/from16 v1, p0

    .line 71
    .line 72
    invoke-virtual {v13, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    if-eqz v4, :cond_6

    .line 77
    .line 78
    const/16 v4, 0x800

    .line 79
    .line 80
    goto :goto_4

    .line 81
    :cond_6
    const/16 v4, 0x400

    .line 82
    .line 83
    :goto_4
    or-int/2addr v0, v4

    .line 84
    goto :goto_5

    .line 85
    :cond_7
    move-object/from16 v1, p0

    .line 86
    .line 87
    :goto_5
    and-int/lit16 v4, v0, 0x493

    .line 88
    .line 89
    const/16 v6, 0x492

    .line 90
    .line 91
    if-ne v4, v6, :cond_9

    .line 92
    .line 93
    invoke-virtual {v13}, Lz0/q;->j()Z

    .line 94
    .line 95
    .line 96
    move-result v4

    .line 97
    if-nez v4, :cond_8

    .line 98
    .line 99
    goto :goto_6

    .line 100
    :cond_8
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 101
    .line 102
    .line 103
    goto :goto_7

    .line 104
    :cond_9
    :goto_6
    const v4, 0x7f1406fa

    .line 105
    .line 106
    .line 107
    invoke-static {v13, v4}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v9

    .line 111
    const v4, 0x7f0805eb

    .line 112
    .line 113
    .line 114
    const/16 v6, 0x36

    .line 115
    .line 116
    invoke-static {v4, v13, v6}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 117
    .line 118
    .line 119
    move-result-object v10

    .line 120
    and-int/lit8 v4, v0, 0x7e

    .line 121
    .line 122
    shl-int/lit8 v0, v0, 0x9

    .line 123
    .line 124
    const/high16 v6, 0x70000

    .line 125
    .line 126
    and-int/2addr v6, v0

    .line 127
    or-int/2addr v4, v6

    .line 128
    const/high16 v6, 0x380000

    .line 129
    .line 130
    and-int/2addr v0, v6

    .line 131
    or-int v14, v4, v0

    .line 132
    .line 133
    const/16 v15, 0x10

    .line 134
    .line 135
    const/4 v11, 0x0

    .line 136
    move-object v6, v1

    .line 137
    move-object v7, v2

    .line 138
    move-object v8, v3

    .line 139
    invoke-virtual/range {v6 .. v15}, LBa/C;->f(LO0/i;LS/R0;Ljava/lang/String;Lb1/d;LV0/y;Loi/a;Lz0/n;II)V

    .line 140
    .line 141
    .line 142
    :goto_7
    invoke-virtual {v13}, Lz0/q;->a0()Lz0/S0;

    .line 143
    .line 144
    .line 145
    move-result-object v7

    .line 146
    if-eqz v7, :cond_a

    .line 147
    .line 148
    new-instance v0, LBa/c;

    .line 149
    .line 150
    const/4 v6, 0x0

    .line 151
    move-object/from16 v1, p0

    .line 152
    .line 153
    move-object/from16 v2, p1

    .line 154
    .line 155
    move-object/from16 v3, p2

    .line 156
    .line 157
    move-object/from16 v4, p3

    .line 158
    .line 159
    invoke-direct/range {v0 .. v6}, LBa/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Loi/a;II)V

    .line 160
    .line 161
    .line 162
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 163
    .line 164
    :cond_a
    return-void
.end method

.method public final h(Lz0/t0;LBa/l0;Ljava/util/ArrayList;Lz0/n;I)V
    .locals 11

    .line 1
    const v0, 0x482116d9

    .line 2
    .line 3
    .line 4
    invoke-interface {p4, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v9

    .line 8
    invoke-virtual {v9, p2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    const/16 v0, 0x20

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/16 v0, 0x10

    .line 18
    .line 19
    :goto_0
    or-int v0, p5, v0

    .line 20
    .line 21
    invoke-virtual {v9, p3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    const/16 v1, 0x100

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    const/16 v1, 0x80

    .line 31
    .line 32
    :goto_1
    or-int/2addr v0, v1

    .line 33
    and-int/lit16 v1, v0, 0x493

    .line 34
    .line 35
    const/16 v2, 0x492

    .line 36
    .line 37
    if-ne v1, v2, :cond_3

    .line 38
    .line 39
    invoke-virtual {v9}, Lz0/q;->j()Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_2

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 47
    .line 48
    .line 49
    goto :goto_3

    .line 50
    :cond_3
    :goto_2
    new-instance v1, LBa/I;

    .line 51
    .line 52
    invoke-direct {v1, p3, p1}, LBa/I;-><init>(Ljava/util/ArrayList;Lz0/t0;)V

    .line 53
    .line 54
    .line 55
    const v5, 0x6824df05

    .line 56
    .line 57
    .line 58
    const/4 v6, 0x1

    .line 59
    invoke-static {v5, v6, v1, v9}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 60
    .line 61
    .line 62
    move-result-object v8

    .line 63
    and-int/lit8 v0, v0, 0x70

    .line 64
    .line 65
    or-int/lit16 v10, v0, 0xd86

    .line 66
    .line 67
    move-object v5, p0

    .line 68
    move-object v6, p1

    .line 69
    move-object v7, p2

    .line 70
    invoke-virtual/range {v5 .. v10}, LBa/C;->b(Lz0/t0;LBa/l0;LH0/h;Lz0/n;I)V

    .line 71
    .line 72
    .line 73
    :goto_3
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 74
    .line 75
    .line 76
    move-result-object v7

    .line 77
    if-eqz v7, :cond_4

    .line 78
    .line 79
    new-instance v0, LBa/d;

    .line 80
    .line 81
    const/4 v6, 0x0

    .line 82
    move-object v1, p0

    .line 83
    move-object v2, p1

    .line 84
    move-object v3, p2

    .line 85
    move-object v4, p3

    .line 86
    move/from16 v5, p5

    .line 87
    .line 88
    invoke-direct/range {v0 .. v6}, LBa/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;II)V

    .line 89
    .line 90
    .line 91
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 92
    .line 93
    :cond_4
    return-void
.end method

.method public final i(LH0/h;Lz0/n;II)V
    .locals 7

    .line 1
    const v0, -0x35d02350    # -2881324.0f

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v4

    .line 8
    and-int/lit8 p2, p4, 0x1

    .line 9
    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    or-int/lit8 v0, p3, 0x6

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_0
    and-int/lit8 v0, p3, 0x6

    .line 16
    .line 17
    if-nez v0, :cond_2

    .line 18
    .line 19
    invoke-virtual {v4, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    const/4 v0, 0x4

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 v0, 0x2

    .line 28
    :goto_0
    or-int/2addr v0, p3

    .line 29
    goto :goto_1

    .line 30
    :cond_2
    move v0, p3

    .line 31
    :goto_1
    and-int/lit8 v1, v0, 0x13

    .line 32
    .line 33
    const/16 v2, 0x12

    .line 34
    .line 35
    if-ne v1, v2, :cond_4

    .line 36
    .line 37
    invoke-virtual {v4}, Lz0/q;->j()Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-nez v1, :cond_3

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_3
    invoke-virtual {v4}, Lz0/q;->I()V

    .line 45
    .line 46
    .line 47
    move-object v1, p0

    .line 48
    goto :goto_3

    .line 49
    :cond_4
    :goto_2
    if-eqz p2, :cond_5

    .line 50
    .line 51
    const/4 p1, 0x0

    .line 52
    :cond_5
    move-object v3, p1

    .line 53
    shl-int/lit8 p1, v0, 0x3

    .line 54
    .line 55
    and-int/lit8 p1, p1, 0x70

    .line 56
    .line 57
    or-int/lit16 v5, p1, 0x186

    .line 58
    .line 59
    const/4 v6, 0x0

    .line 60
    const/4 v2, 0x0

    .line 61
    move-object v1, p0

    .line 62
    invoke-virtual/range {v1 .. v6}, LBa/C;->l(ZLoi/p;Lz0/n;II)V

    .line 63
    .line 64
    .line 65
    move-object p1, v3

    .line 66
    :goto_3
    invoke-virtual {v4}, Lz0/q;->a0()Lz0/S0;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    if-eqz p0, :cond_6

    .line 71
    .line 72
    new-instance p2, LBa/o;

    .line 73
    .line 74
    invoke-direct {p2, v1, p1, p3, p4}, LBa/o;-><init>(LBa/C;LH0/h;II)V

    .line 75
    .line 76
    .line 77
    iput-object p2, p0, Lz0/S0;->d:Loi/p;

    .line 78
    .line 79
    :cond_6
    return-void
.end method

.method public final j(LU/L;Lz0/n;I)V
    .locals 7

    .line 1
    const-string v0, "lazyListState"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, -0x7791e41c

    .line 7
    .line 8
    .line 9
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    invoke-virtual {v4, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    const/4 v0, 0x4

    .line 18
    if-eqz p2, :cond_0

    .line 19
    .line 20
    move p2, v0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p2, 0x2

    .line 23
    :goto_0
    or-int/2addr p2, p3

    .line 24
    and-int/lit8 v1, p2, 0x13

    .line 25
    .line 26
    const/16 v2, 0x12

    .line 27
    .line 28
    if-ne v1, v2, :cond_2

    .line 29
    .line 30
    invoke-virtual {v4}, Lz0/q;->j()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_1

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    invoke-virtual {v4}, Lz0/q;->I()V

    .line 38
    .line 39
    .line 40
    move-object v1, p0

    .line 41
    goto :goto_4

    .line 42
    :cond_2
    :goto_1
    invoke-static {v4}, Lt3/a;->a(Lz0/n;)Landroidx/lifecycle/g0;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    if-eqz v1, :cond_8

    .line 47
    .line 48
    instance-of v2, v1, Landroidx/lifecycle/q;

    .line 49
    .line 50
    if-eqz v2, :cond_3

    .line 51
    .line 52
    move-object v2, v1

    .line 53
    check-cast v2, Landroidx/lifecycle/q;

    .line 54
    .line 55
    invoke-interface {v2}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    goto :goto_2

    .line 60
    :cond_3
    sget-object v2, Ls3/a$a;->b:Ls3/a$a;

    .line 61
    .line 62
    :goto_2
    sget-object v3, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 63
    .line 64
    const-class v5, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 65
    .line 66
    invoke-virtual {v3, v5}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    invoke-static {v3, v1, v2, v4}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    check-cast v1, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 75
    .line 76
    const v2, 0x353fde6b

    .line 77
    .line 78
    .line 79
    invoke-virtual {v4, v2}, Lz0/q;->P(I)V

    .line 80
    .line 81
    .line 82
    and-int/lit8 p2, p2, 0xe

    .line 83
    .line 84
    const/4 v2, 0x0

    .line 85
    if-ne p2, v0, :cond_4

    .line 86
    .line 87
    const/4 p2, 0x1

    .line 88
    goto :goto_3

    .line 89
    :cond_4
    move p2, v2

    .line 90
    :goto_3
    invoke-virtual {v4, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    or-int/2addr p2, v0

    .line 95
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    if-nez p2, :cond_5

    .line 100
    .line 101
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 102
    .line 103
    if-ne v0, p2, :cond_6

    .line 104
    .line 105
    :cond_5
    new-instance v0, LBa/C$e;

    .line 106
    .line 107
    const/4 p2, 0x0

    .line 108
    invoke-direct {v0, p1, v1, p2}, LBa/C$e;-><init>(LU/L;Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v4, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    :cond_6
    check-cast v0, Loi/p;

    .line 115
    .line 116
    invoke-virtual {v4, v2}, Lz0/q;->Y(Z)V

    .line 117
    .line 118
    .line 119
    invoke-static {p1, v0, v4}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v1}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->isPageTitleVisible()Landroidx/lifecycle/H;

    .line 123
    .line 124
    .line 125
    move-result-object p2

    .line 126
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 127
    .line 128
    const/16 v1, 0x30

    .line 129
    .line 130
    invoke-static {p2, v0, v4, v1}, Lcom/apple/android/music/library3/librarypin/j;->f(Landroidx/lifecycle/H;Ljava/lang/Object;Lz0/n;I)Lz0/t0;

    .line 131
    .line 132
    .line 133
    move-result-object p2

    .line 134
    invoke-interface {p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object p2

    .line 138
    check-cast p2, Ljava/lang/Boolean;

    .line 139
    .line 140
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 141
    .line 142
    .line 143
    move-result v2

    .line 144
    const/4 v6, 0x2

    .line 145
    const/4 v3, 0x0

    .line 146
    const/16 v5, 0x180

    .line 147
    .line 148
    move-object v1, p0

    .line 149
    invoke-virtual/range {v1 .. v6}, LBa/C;->l(ZLoi/p;Lz0/n;II)V

    .line 150
    .line 151
    .line 152
    :goto_4
    invoke-virtual {v4}, Lz0/q;->a0()Lz0/S0;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    if-eqz p0, :cond_7

    .line 157
    .line 158
    new-instance p2, LBa/b;

    .line 159
    .line 160
    const/4 v0, 0x0

    .line 161
    invoke-direct {p2, p3, v0, v1, p1}, LBa/b;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 162
    .line 163
    .line 164
    iput-object p2, p0, Lz0/S0;->d:Loi/p;

    .line 165
    .line 166
    :cond_7
    return-void

    .line 167
    :cond_8
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 168
    .line 169
    const-string p1, "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"

    .line 170
    .line 171
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    throw p0
.end method

.method public final k(LV/Z;LH0/h;Lz0/n;I)V
    .locals 7

    .line 1
    const v0, 0x507884bb

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v4

    .line 8
    invoke-virtual {v4, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p3

    .line 12
    const/4 v0, 0x4

    .line 13
    if-eqz p3, :cond_0

    .line 14
    .line 15
    move p3, v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p3, 0x2

    .line 18
    :goto_0
    or-int/2addr p3, p4

    .line 19
    and-int/lit16 v1, p3, 0x93

    .line 20
    .line 21
    const/16 v2, 0x92

    .line 22
    .line 23
    if-ne v1, v2, :cond_2

    .line 24
    .line 25
    invoke-virtual {v4}, Lz0/q;->j()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-nez v1, :cond_1

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    invoke-virtual {v4}, Lz0/q;->I()V

    .line 33
    .line 34
    .line 35
    move-object v1, p0

    .line 36
    move-object v3, p2

    .line 37
    goto/16 :goto_4

    .line 38
    .line 39
    :cond_2
    :goto_1
    invoke-static {v4}, Lt3/a;->a(Lz0/n;)Landroidx/lifecycle/g0;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    if-eqz v1, :cond_8

    .line 44
    .line 45
    instance-of v2, v1, Landroidx/lifecycle/q;

    .line 46
    .line 47
    if-eqz v2, :cond_3

    .line 48
    .line 49
    move-object v2, v1

    .line 50
    check-cast v2, Landroidx/lifecycle/q;

    .line 51
    .line 52
    invoke-interface {v2}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    goto :goto_2

    .line 57
    :cond_3
    sget-object v2, Ls3/a$a;->b:Ls3/a$a;

    .line 58
    .line 59
    :goto_2
    sget-object v3, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 60
    .line 61
    const-class v5, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 62
    .line 63
    invoke-virtual {v3, v5}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    invoke-static {v3, v1, v2, v4}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    check-cast v1, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 72
    .line 73
    const v2, 0x3540706b

    .line 74
    .line 75
    .line 76
    invoke-virtual {v4, v2}, Lz0/q;->P(I)V

    .line 77
    .line 78
    .line 79
    and-int/lit8 p3, p3, 0xe

    .line 80
    .line 81
    const/4 v2, 0x0

    .line 82
    if-ne p3, v0, :cond_4

    .line 83
    .line 84
    const/4 p3, 0x1

    .line 85
    goto :goto_3

    .line 86
    :cond_4
    move p3, v2

    .line 87
    :goto_3
    invoke-virtual {v4, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    or-int/2addr p3, v0

    .line 92
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    if-nez p3, :cond_5

    .line 97
    .line 98
    sget-object p3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 99
    .line 100
    if-ne v0, p3, :cond_6

    .line 101
    .line 102
    :cond_5
    new-instance v0, LBa/L;

    .line 103
    .line 104
    const/4 p3, 0x0

    .line 105
    invoke-direct {v0, p1, v1, p3}, LBa/L;-><init>(LV/Z;Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;Lkotlin/coroutines/Continuation;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v4, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    :cond_6
    check-cast v0, Loi/p;

    .line 112
    .line 113
    invoke-virtual {v4, v2}, Lz0/q;->Y(Z)V

    .line 114
    .line 115
    .line 116
    invoke-static {p1, v0, v4}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v1}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->isPageTitleVisible()Landroidx/lifecycle/H;

    .line 120
    .line 121
    .line 122
    move-result-object p3

    .line 123
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 124
    .line 125
    const/16 v1, 0x30

    .line 126
    .line 127
    invoke-static {p3, v0, v4, v1}, Lcom/apple/android/music/library3/librarypin/j;->f(Landroidx/lifecycle/H;Ljava/lang/Object;Lz0/n;I)Lz0/t0;

    .line 128
    .line 129
    .line 130
    move-result-object p3

    .line 131
    invoke-interface {p3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object p3

    .line 135
    check-cast p3, Ljava/lang/Boolean;

    .line 136
    .line 137
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 138
    .line 139
    .line 140
    move-result v2

    .line 141
    const/16 v5, 0x1b0

    .line 142
    .line 143
    const/4 v6, 0x0

    .line 144
    move-object v1, p0

    .line 145
    move-object v3, p2

    .line 146
    invoke-virtual/range {v1 .. v6}, LBa/C;->l(ZLoi/p;Lz0/n;II)V

    .line 147
    .line 148
    .line 149
    :goto_4
    invoke-virtual {v4}, Lz0/q;->a0()Lz0/S0;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    if-eqz p0, :cond_7

    .line 154
    .line 155
    new-instance p2, LBa/f;

    .line 156
    .line 157
    invoke-direct {p2, v1, p1, v3, p4}, LBa/f;-><init>(LBa/C;LV/Z;LH0/h;I)V

    .line 158
    .line 159
    .line 160
    iput-object p2, p0, Lz0/S0;->d:Loi/p;

    .line 161
    .line 162
    :cond_7
    return-void

    .line 163
    :cond_8
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 164
    .line 165
    const-string p1, "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"

    .line 166
    .line 167
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    throw p0
.end method

.method public final l(ZLoi/p;Lz0/n;II)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Loi/p<",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    const v0, -0x49a50f4

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v7

    .line 8
    and-int/lit8 p3, p4, 0x6

    .line 9
    .line 10
    const/4 v0, 0x2

    .line 11
    if-nez p3, :cond_1

    .line 12
    .line 13
    invoke-virtual {v7, p1}, Lz0/q;->c(Z)Z

    .line 14
    .line 15
    .line 16
    move-result p3

    .line 17
    if-eqz p3, :cond_0

    .line 18
    .line 19
    const/4 p3, 0x4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move p3, v0

    .line 22
    :goto_0
    or-int/2addr p3, p4

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    move p3, p4

    .line 25
    :goto_1
    and-int/lit8 v1, p5, 0x2

    .line 26
    .line 27
    if-eqz v1, :cond_2

    .line 28
    .line 29
    or-int/lit8 p3, p3, 0x30

    .line 30
    .line 31
    goto :goto_3

    .line 32
    :cond_2
    and-int/lit8 v2, p4, 0x30

    .line 33
    .line 34
    if-nez v2, :cond_4

    .line 35
    .line 36
    invoke-virtual {v7, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_3

    .line 41
    .line 42
    const/16 v2, 0x20

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_3
    const/16 v2, 0x10

    .line 46
    .line 47
    :goto_2
    or-int/2addr p3, v2

    .line 48
    :cond_4
    :goto_3
    and-int/lit8 p3, p3, 0x13

    .line 49
    .line 50
    const/16 v2, 0x12

    .line 51
    .line 52
    if-ne p3, v2, :cond_6

    .line 53
    .line 54
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 55
    .line 56
    .line 57
    move-result p3

    .line 58
    if-nez p3, :cond_5

    .line 59
    .line 60
    goto :goto_5

    .line 61
    :cond_5
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 62
    .line 63
    .line 64
    :goto_4
    move-object v3, p2

    .line 65
    goto :goto_6

    .line 66
    :cond_6
    :goto_5
    const/4 p3, 0x0

    .line 67
    if-eqz v1, :cond_7

    .line 68
    .line 69
    move-object p2, p3

    .line 70
    :cond_7
    xor-int/lit8 v1, p1, 0x1

    .line 71
    .line 72
    const/4 v2, 0x3

    .line 73
    invoke-static {p3, v2}, LH/p0;->e(LI/E;I)LH/N0;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    invoke-static {}, LI/m;->d()LI/j0;

    .line 78
    .line 79
    .line 80
    move-result-object p3

    .line 81
    invoke-static {p3, v0}, LH/p0;->f(LI/E;I)LH/P0;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    new-instance p3, LBa/C$f;

    .line 86
    .line 87
    invoke-direct {p3, p2}, LBa/C$f;-><init>(Loi/p;)V

    .line 88
    .line 89
    .line 90
    const v0, 0x1d26ffe4

    .line 91
    .line 92
    .line 93
    const/4 v2, 0x1

    .line 94
    invoke-static {v0, v2, p3, v7}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 95
    .line 96
    .line 97
    move-result-object v6

    .line 98
    const/4 v2, 0x0

    .line 99
    const/4 v5, 0x0

    .line 100
    const v8, 0x30d80

    .line 101
    .line 102
    .line 103
    const/16 v9, 0x12

    .line 104
    .line 105
    invoke-static/range {v1 .. v9}, LH/S;->d(ZLO0/i;LH/N0;LH/P0;Ljava/lang/String;LH0/h;Lz0/n;II)V

    .line 106
    .line 107
    .line 108
    goto :goto_4

    .line 109
    :goto_6
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    if-eqz p2, :cond_8

    .line 114
    .line 115
    new-instance v0, LBa/t;

    .line 116
    .line 117
    move-object v1, p0

    .line 118
    move v2, p1

    .line 119
    move v4, p4

    .line 120
    move v5, p5

    .line 121
    invoke-direct/range {v0 .. v5}, LBa/t;-><init>(LBa/C;ZLoi/p;II)V

    .line 122
    .line 123
    .line 124
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 125
    .line 126
    :cond_8
    return-void
.end method

.method public final m(Ljava/lang/String;Lz1/X;ILz0/n;I)V
    .locals 10

    .line 1
    const v0, -0x3566c536    # -5021029.0f

    .line 2
    .line 3
    .line 4
    invoke-interface {p4, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p4

    .line 8
    invoke-virtual {p4, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x4

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x2

    .line 17
    :goto_0
    or-int/2addr v0, p5

    .line 18
    invoke-virtual {p4, p2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    const/16 v1, 0x20

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const/16 v1, 0x10

    .line 28
    .line 29
    :goto_1
    or-int/2addr v0, v1

    .line 30
    invoke-virtual {p4, p3}, Lz0/q;->e(I)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    const/16 v1, 0x100

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_2
    const/16 v1, 0x80

    .line 40
    .line 41
    :goto_2
    or-int/2addr v0, v1

    .line 42
    and-int/lit16 v1, v0, 0x493

    .line 43
    .line 44
    const/16 v2, 0x492

    .line 45
    .line 46
    if-ne v1, v2, :cond_4

    .line 47
    .line 48
    invoke-virtual {p4}, Lz0/q;->j()Z

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    if-nez v1, :cond_3

    .line 53
    .line 54
    goto :goto_3

    .line 55
    :cond_3
    invoke-virtual {p4}, Lz0/q;->I()V

    .line 56
    .line 57
    .line 58
    goto/16 :goto_5

    .line 59
    .line 60
    :cond_4
    :goto_3
    invoke-static {p4}, LK/i1;->b(Lz0/n;)LK/p1;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    sget-object v2, Lp1/o0;->h:Lz0/E1;

    .line 65
    .line 66
    invoke-virtual {p4, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    check-cast v2, LO1/c;

    .line 71
    .line 72
    sget v3, LBa/C;->d:F

    .line 73
    .line 74
    invoke-interface {v2, v3}, LO1/c;->x0(F)I

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    add-int/2addr v4, p3

    .line 79
    sget v5, LBa/C;->c:F

    .line 80
    .line 81
    invoke-interface {v2, v5}, LO1/c;->A1(F)F

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 86
    .line 87
    .line 88
    move-result-object v5

    .line 89
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 90
    .line 91
    .line 92
    move-result-object v6

    .line 93
    const v7, 0x1740e5b0

    .line 94
    .line 95
    .line 96
    invoke-virtual {p4, v7}, Lz0/q;->P(I)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p4, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v7

    .line 103
    invoke-virtual {p4, v4}, Lz0/q;->e(I)Z

    .line 104
    .line 105
    .line 106
    move-result v8

    .line 107
    or-int/2addr v7, v8

    .line 108
    invoke-virtual {p4, v2}, Lz0/q;->d(F)Z

    .line 109
    .line 110
    .line 111
    move-result v8

    .line 112
    or-int/2addr v7, v8

    .line 113
    invoke-virtual {p4}, Lz0/q;->A()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v8

    .line 117
    sget-object v9, Lz0/n$a;->a:Lz0/n$a$a;

    .line 118
    .line 119
    if-nez v7, :cond_5

    .line 120
    .line 121
    if-ne v8, v9, :cond_6

    .line 122
    .line 123
    :cond_5
    new-instance v8, LBa/C$g;

    .line 124
    .line 125
    const/4 v7, 0x0

    .line 126
    invoke-direct {v8, v1, v4, v2, v7}, LBa/C$g;-><init>(LK/p1;IFLkotlin/coroutines/Continuation;)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p4, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    :cond_6
    check-cast v8, Loi/p;

    .line 133
    .line 134
    const/4 v2, 0x0

    .line 135
    invoke-virtual {p4, v2}, Lz0/q;->Y(Z)V

    .line 136
    .line 137
    .line 138
    invoke-static {v5, v6, v8, p4}, Lz0/V;->f(Ljava/lang/Object;Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 139
    .line 140
    .line 141
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 142
    .line 143
    const v6, 0x17414c0b

    .line 144
    .line 145
    .line 146
    invoke-virtual {p4, v6}, Lz0/q;->P(I)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {p4}, Lz0/q;->A()Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v6

    .line 153
    if-ne v6, v9, :cond_7

    .line 154
    .line 155
    new-instance v6, LBa/q;

    .line 156
    .line 157
    const/4 v7, 0x0

    .line 158
    invoke-direct {v6, v7}, LBa/q;-><init>(I)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {p4, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 162
    .line 163
    .line 164
    :cond_7
    check-cast v6, Loi/l;

    .line 165
    .line 166
    invoke-virtual {p4, v2}, Lz0/q;->Y(Z)V

    .line 167
    .line 168
    .line 169
    invoke-static {v5, v6}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 170
    .line 171
    .line 172
    move-result-object v5

    .line 173
    const v6, 0x17415a76

    .line 174
    .line 175
    .line 176
    invoke-virtual {p4, v6}, Lz0/q;->P(I)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {p4, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result v6

    .line 183
    invoke-virtual {p4, v4}, Lz0/q;->e(I)Z

    .line 184
    .line 185
    .line 186
    move-result v7

    .line 187
    or-int/2addr v6, v7

    .line 188
    invoke-virtual {p4}, Lz0/q;->A()Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v7

    .line 192
    if-nez v6, :cond_8

    .line 193
    .line 194
    if-ne v7, v9, :cond_9

    .line 195
    .line 196
    :cond_8
    new-instance v7, LBa/r;

    .line 197
    .line 198
    const/4 v6, 0x0

    .line 199
    invoke-direct {v7, v4, v6, v1}, LBa/r;-><init>(IILjava/lang/Object;)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {p4, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    :cond_9
    check-cast v7, Loi/l;

    .line 206
    .line 207
    invoke-virtual {p4, v2}, Lz0/q;->Y(Z)V

    .line 208
    .line 209
    .line 210
    invoke-static {v5, v7}, LS0/l;->c(LO0/i;Loi/l;)LO0/i;

    .line 211
    .line 212
    .line 213
    move-result-object v4

    .line 214
    const/16 v5, 0xc

    .line 215
    .line 216
    invoke-static {v4, v1, v5}, LK/i1;->a(LO0/i;LK/p1;I)LO0/i;

    .line 217
    .line 218
    .line 219
    move-result-object v1

    .line 220
    invoke-static {v3}, LS/e;->g(F)LS/e$j;

    .line 221
    .line 222
    .line 223
    move-result-object v3

    .line 224
    sget-object v4, LO0/c$a;->j:LO0/e$b;

    .line 225
    .line 226
    invoke-static {v3, v4, p4, v2}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 227
    .line 228
    .line 229
    move-result-object v2

    .line 230
    iget-wide v3, p4, Lz0/q;->T:J

    .line 231
    .line 232
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 233
    .line 234
    .line 235
    move-result v3

    .line 236
    invoke-virtual {p4}, Lz0/q;->T()Lz0/J0;

    .line 237
    .line 238
    .line 239
    move-result-object v4

    .line 240
    invoke-static {v1, p4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 241
    .line 242
    .line 243
    move-result-object v1

    .line 244
    sget-object v5, Lo1/g;->I:Lo1/g$a;

    .line 245
    .line 246
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 247
    .line 248
    .line 249
    sget-object v5, Lo1/g$a;->b:Lo1/E$a;

    .line 250
    .line 251
    invoke-virtual {p4}, Lz0/q;->G()V

    .line 252
    .line 253
    .line 254
    iget-boolean v6, p4, Lz0/q;->S:Z

    .line 255
    .line 256
    if-eqz v6, :cond_a

    .line 257
    .line 258
    invoke-virtual {p4, v5}, Lz0/q;->H(Loi/a;)V

    .line 259
    .line 260
    .line 261
    goto :goto_4

    .line 262
    :cond_a
    invoke-virtual {p4}, Lz0/q;->r()V

    .line 263
    .line 264
    .line 265
    :goto_4
    sget-object v5, Lo1/g$a;->f:Lo1/g$a$c;

    .line 266
    .line 267
    invoke-static {v2, v5, p4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 268
    .line 269
    .line 270
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 271
    .line 272
    invoke-static {v4, v2, p4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 273
    .line 274
    .line 275
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 276
    .line 277
    .line 278
    move-result-object v2

    .line 279
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 280
    .line 281
    invoke-static {p4, v2, v3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 282
    .line 283
    .line 284
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 285
    .line 286
    invoke-static {p4, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 287
    .line 288
    .line 289
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 290
    .line 291
    invoke-static {v1, v2, p4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 292
    .line 293
    .line 294
    and-int/lit8 v1, v0, 0xe

    .line 295
    .line 296
    or-int/lit16 v1, v1, 0x180

    .line 297
    .line 298
    and-int/lit8 v0, v0, 0x70

    .line 299
    .line 300
    or-int/2addr v0, v1

    .line 301
    sget-object v1, LBa/C;->a:LBa/C;

    .line 302
    .line 303
    invoke-virtual {v1, p1, p2, p4, v0}, LBa/C;->n(Ljava/lang/String;Lz1/X;Lz0/n;I)V

    .line 304
    .line 305
    .line 306
    invoke-virtual {v1, p1, p2, p4, v0}, LBa/C;->n(Ljava/lang/String;Lz1/X;Lz0/n;I)V

    .line 307
    .line 308
    .line 309
    const/4 v0, 0x1

    .line 310
    invoke-virtual {p4, v0}, Lz0/q;->Y(Z)V

    .line 311
    .line 312
    .line 313
    :goto_5
    invoke-virtual {p4}, Lz0/q;->a0()Lz0/S0;

    .line 314
    .line 315
    .line 316
    move-result-object p4

    .line 317
    if-eqz p4, :cond_b

    .line 318
    .line 319
    new-instance v0, LBa/s;

    .line 320
    .line 321
    move-object v1, p0

    .line 322
    move-object v2, p1

    .line 323
    move-object v3, p2

    .line 324
    move v4, p3

    .line 325
    move v5, p5

    .line 326
    invoke-direct/range {v0 .. v5}, LBa/s;-><init>(LBa/C;Ljava/lang/String;Lz1/X;II)V

    .line 327
    .line 328
    .line 329
    iput-object v0, p4, Lz0/S0;->d:Loi/p;

    .line 330
    .line 331
    :cond_b
    return-void
.end method

.method public final n(Ljava/lang/String;Lz1/X;Lz0/n;I)V
    .locals 26

    .line 1
    const v0, -0x37cb97bf

    .line 2
    .line 3
    .line 4
    move-object/from16 v1, p3

    .line 5
    .line 6
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    move-object/from16 v1, p1

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    const/4 v2, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v2, 0x2

    .line 21
    :goto_0
    or-int v2, p4, v2

    .line 22
    .line 23
    move-object/from16 v4, p2

    .line 24
    .line 25
    invoke-virtual {v0, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_1

    .line 30
    .line 31
    const/16 v3, 0x20

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    const/16 v3, 0x10

    .line 35
    .line 36
    :goto_1
    or-int/2addr v2, v3

    .line 37
    and-int/lit8 v3, v2, 0x13

    .line 38
    .line 39
    const/16 v5, 0x12

    .line 40
    .line 41
    if-ne v3, v5, :cond_3

    .line 42
    .line 43
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-nez v3, :cond_2

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_2
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 51
    .line 52
    .line 53
    move-object/from16 v22, v0

    .line 54
    .line 55
    goto :goto_3

    .line 56
    :cond_3
    :goto_2
    sget-object v3, LRb/n;->d:Lz0/E1;

    .line 57
    .line 58
    invoke-virtual {v0, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    check-cast v3, Lbc/a;

    .line 63
    .line 64
    iget-wide v6, v3, Lbc/a;->z:J

    .line 65
    .line 66
    and-int/lit8 v23, v2, 0xe

    .line 67
    .line 68
    const/high16 v3, 0x1c00000

    .line 69
    .line 70
    shl-int/2addr v2, v5

    .line 71
    and-int/2addr v2, v3

    .line 72
    or-int/lit16 v2, v2, 0x6d80

    .line 73
    .line 74
    const/16 v19, 0x0

    .line 75
    .line 76
    const/16 v20, 0x0

    .line 77
    .line 78
    move/from16 v24, v2

    .line 79
    .line 80
    const/4 v2, 0x0

    .line 81
    move-wide v3, v6

    .line 82
    const-wide/16 v5, 0x0

    .line 83
    .line 84
    const/4 v7, 0x0

    .line 85
    const/4 v8, 0x0

    .line 86
    const/4 v9, 0x0

    .line 87
    const-wide/16 v10, 0x0

    .line 88
    .line 89
    const/4 v12, 0x0

    .line 90
    const/4 v13, 0x0

    .line 91
    const-wide/16 v14, 0x0

    .line 92
    .line 93
    const/16 v16, 0x1

    .line 94
    .line 95
    const/16 v17, 0x0

    .line 96
    .line 97
    const/16 v18, 0x1

    .line 98
    .line 99
    const v25, 0x18ffa

    .line 100
    .line 101
    .line 102
    move-object/from16 v21, p2

    .line 103
    .line 104
    move-object/from16 v22, v0

    .line 105
    .line 106
    invoke-static/range {v1 .. v25}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 107
    .line 108
    .line 109
    :goto_3
    invoke-virtual/range {v22 .. v22}, Lz0/q;->a0()Lz0/S0;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    if-eqz v0, :cond_4

    .line 114
    .line 115
    new-instance v1, LBa/p;

    .line 116
    .line 117
    const/4 v6, 0x0

    .line 118
    move-object/from16 v2, p0

    .line 119
    .line 120
    move-object/from16 v3, p1

    .line 121
    .line 122
    move-object/from16 v4, p2

    .line 123
    .line 124
    move/from16 v5, p4

    .line 125
    .line 126
    invoke-direct/range {v1 .. v6}, LBa/p;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;II)V

    .line 127
    .line 128
    .line 129
    iput-object v1, v0, Lz0/S0;->d:Loi/p;

    .line 130
    .line 131
    :cond_4
    return-void
.end method

.method public final o(LO0/i;LS/R0;Ljava/util/List;Lz0/n;II)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO0/i;",
            "LS/R0;",
            "Ljava/util/List<",
            "LBa/C$d;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    const v0, 0x490fd082    # 589064.1f

    .line 2
    .line 3
    .line 4
    move-object/from16 v1, p4

    .line 5
    .line 6
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 7
    .line 8
    .line 9
    move-result-object v5

    .line 10
    or-int/lit8 v0, p5, 0x6

    .line 11
    .line 12
    and-int/lit8 v1, p6, 0x2

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    or-int/lit8 v0, p5, 0x36

    .line 17
    .line 18
    move-object/from16 v2, p2

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    move-object/from16 v2, p2

    .line 22
    .line 23
    invoke-virtual {v5, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-eqz v3, :cond_1

    .line 28
    .line 29
    const/16 v3, 0x20

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/16 v3, 0x10

    .line 33
    .line 34
    :goto_0
    or-int/2addr v0, v3

    .line 35
    :goto_1
    and-int/lit8 v3, p6, 0x4

    .line 36
    .line 37
    if-eqz v3, :cond_2

    .line 38
    .line 39
    or-int/lit16 v0, v0, 0x180

    .line 40
    .line 41
    move-object/from16 v4, p3

    .line 42
    .line 43
    goto :goto_3

    .line 44
    :cond_2
    move-object/from16 v4, p3

    .line 45
    .line 46
    invoke-virtual {v5, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v6

    .line 50
    if-eqz v6, :cond_3

    .line 51
    .line 52
    const/16 v6, 0x100

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_3
    const/16 v6, 0x80

    .line 56
    .line 57
    :goto_2
    or-int/2addr v0, v6

    .line 58
    :goto_3
    and-int/lit16 v6, v0, 0x93

    .line 59
    .line 60
    const/16 v7, 0x92

    .line 61
    .line 62
    if-ne v6, v7, :cond_5

    .line 63
    .line 64
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 65
    .line 66
    .line 67
    move-result v6

    .line 68
    if-nez v6, :cond_4

    .line 69
    .line 70
    goto :goto_4

    .line 71
    :cond_4
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 72
    .line 73
    .line 74
    move-object/from16 v11, p1

    .line 75
    .line 76
    move-object v12, v2

    .line 77
    move-object v13, v4

    .line 78
    goto/16 :goto_8

    .line 79
    .line 80
    :cond_5
    :goto_4
    sget-object v7, LO0/i$a;->a:LO0/i$a;

    .line 81
    .line 82
    if-eqz v1, :cond_6

    .line 83
    .line 84
    sget-object v1, LS/R0;->a:LS/R0$b;

    .line 85
    .line 86
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 87
    .line 88
    .line 89
    sget-object v1, LS/R0$b;->b:LS/R0$a;

    .line 90
    .line 91
    goto :goto_5

    .line 92
    :cond_6
    move-object v1, v2

    .line 93
    :goto_5
    if-eqz v3, :cond_7

    .line 94
    .line 95
    const/4 v2, 0x0

    .line 96
    move-object v8, v2

    .line 97
    goto :goto_6

    .line 98
    :cond_7
    move-object v8, v4

    .line 99
    :goto_6
    sget-object v2, LS/e;->c:LS/e$l;

    .line 100
    .line 101
    sget-object v3, LO0/c$a;->m:LO0/e$a;

    .line 102
    .line 103
    const/4 v4, 0x0

    .line 104
    invoke-static {v2, v3, v5, v4}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    iget-wide v9, v5, Lz0/q;->T:J

    .line 109
    .line 110
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    .line 111
    .line 112
    .line 113
    move-result v3

    .line 114
    invoke-virtual {v5}, Lz0/q;->T()Lz0/J0;

    .line 115
    .line 116
    .line 117
    move-result-object v6

    .line 118
    invoke-static {v7, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 119
    .line 120
    .line 121
    move-result-object v9

    .line 122
    sget-object v10, Lo1/g;->I:Lo1/g$a;

    .line 123
    .line 124
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 125
    .line 126
    .line 127
    sget-object v10, Lo1/g$a;->b:Lo1/E$a;

    .line 128
    .line 129
    invoke-virtual {v5}, Lz0/q;->G()V

    .line 130
    .line 131
    .line 132
    iget-boolean v11, v5, Lz0/q;->S:Z

    .line 133
    .line 134
    if-eqz v11, :cond_8

    .line 135
    .line 136
    invoke-virtual {v5, v10}, Lz0/q;->H(Loi/a;)V

    .line 137
    .line 138
    .line 139
    goto :goto_7

    .line 140
    :cond_8
    invoke-virtual {v5}, Lz0/q;->r()V

    .line 141
    .line 142
    .line 143
    :goto_7
    sget-object v10, Lo1/g$a;->f:Lo1/g$a$c;

    .line 144
    .line 145
    invoke-static {v2, v10, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 146
    .line 147
    .line 148
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 149
    .line 150
    invoke-static {v6, v2, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 151
    .line 152
    .line 153
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 158
    .line 159
    invoke-static {v5, v2, v3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 160
    .line 161
    .line 162
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 163
    .line 164
    invoke-static {v5, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 165
    .line 166
    .line 167
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 168
    .line 169
    invoke-static {v9, v2, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 170
    .line 171
    .line 172
    const v2, 0x18572211

    .line 173
    .line 174
    .line 175
    invoke-virtual {v5, v2}, Lz0/q;->P(I)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v2

    .line 182
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 183
    .line 184
    if-ne v2, v3, :cond_9

    .line 185
    .line 186
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 187
    .line 188
    invoke-static {v2}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 189
    .line 190
    .line 191
    move-result-object v2

    .line 192
    invoke-virtual {v5, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    :cond_9
    move-object v9, v2

    .line 196
    check-cast v9, Lz0/t0;

    .line 197
    .line 198
    invoke-virtual {v5, v4}, Lz0/q;->Y(Z)V

    .line 199
    .line 200
    .line 201
    const v2, 0x7f070550

    .line 202
    .line 203
    .line 204
    invoke-static {v5, v2}, LE1/M;->f(Lz0/n;I)F

    .line 205
    .line 206
    .line 207
    move-result v2

    .line 208
    invoke-static {v7, v2}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 209
    .line 210
    .line 211
    move-result-object v2

    .line 212
    const v6, 0x18573e37

    .line 213
    .line 214
    .line 215
    invoke-virtual {v5, v6}, Lz0/q;->P(I)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    move-result-object v6

    .line 222
    if-ne v6, v3, :cond_a

    .line 223
    .line 224
    new-instance v6, LBa/i;

    .line 225
    .line 226
    const/4 v3, 0x0

    .line 227
    invoke-direct {v6, v9, v3}, LBa/i;-><init>(Ljava/lang/Object;I)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v5, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 231
    .line 232
    .line 233
    :cond_a
    check-cast v6, Loi/a;

    .line 234
    .line 235
    invoke-virtual {v5, v4}, Lz0/q;->Y(Z)V

    .line 236
    .line 237
    .line 238
    and-int/lit8 v3, v0, 0x70

    .line 239
    .line 240
    or-int/lit16 v3, v3, 0xd80

    .line 241
    .line 242
    move-object v4, v6

    .line 243
    move v6, v3

    .line 244
    move-object v3, v1

    .line 245
    sget-object v1, LBa/C;->a:LBa/C;

    .line 246
    .line 247
    invoke-virtual/range {v1 .. v6}, LBa/C;->g(LO0/i;LS/R0;Loi/a;Lz0/n;I)V

    .line 248
    .line 249
    .line 250
    shr-int/lit8 v0, v0, 0x3

    .line 251
    .line 252
    and-int/lit8 v0, v0, 0x70

    .line 253
    .line 254
    or-int/lit16 v0, v0, 0x186

    .line 255
    .line 256
    invoke-virtual {v1, v9, v8, v5, v0}, LBa/C;->p(Lz0/t0;Ljava/util/List;Lz0/n;I)V

    .line 257
    .line 258
    .line 259
    const/4 v0, 0x1

    .line 260
    invoke-virtual {v5, v0}, Lz0/q;->Y(Z)V

    .line 261
    .line 262
    .line 263
    move-object v12, v3

    .line 264
    move-object v11, v7

    .line 265
    move-object v13, v8

    .line 266
    :goto_8
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 267
    .line 268
    .line 269
    move-result-object v0

    .line 270
    if-eqz v0, :cond_b

    .line 271
    .line 272
    new-instance v9, LBa/j;

    .line 273
    .line 274
    move-object/from16 v10, p0

    .line 275
    .line 276
    move/from16 v14, p5

    .line 277
    .line 278
    move/from16 v15, p6

    .line 279
    .line 280
    invoke-direct/range {v9 .. v15}, LBa/j;-><init>(LBa/C;LO0/i;LS/R0;Ljava/util/List;II)V

    .line 281
    .line 282
    .line 283
    iput-object v9, v0, Lz0/S0;->d:Loi/p;

    .line 284
    .line 285
    :cond_b
    return-void
.end method

.method public final p(Lz0/t0;Ljava/util/List;Lz0/n;I)V
    .locals 7

    .line 1
    const v0, 0x1b80f201

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v5

    .line 8
    and-int/lit8 p3, p4, 0x6

    .line 9
    .line 10
    if-nez p3, :cond_1

    .line 11
    .line 12
    invoke-virtual {v5, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result p3

    .line 16
    if-eqz p3, :cond_0

    .line 17
    .line 18
    const/4 p3, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p3, 0x2

    .line 21
    :goto_0
    or-int/2addr p3, p4

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move p3, p4

    .line 24
    :goto_1
    and-int/lit8 v0, p4, 0x30

    .line 25
    .line 26
    if-nez v0, :cond_3

    .line 27
    .line 28
    invoke-virtual {v5, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    const/16 v0, 0x20

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_2
    const/16 v0, 0x10

    .line 38
    .line 39
    :goto_2
    or-int/2addr p3, v0

    .line 40
    :cond_3
    and-int/lit16 v0, p4, 0x180

    .line 41
    .line 42
    if-nez v0, :cond_5

    .line 43
    .line 44
    invoke-virtual {v5, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_4

    .line 49
    .line 50
    const/16 v0, 0x100

    .line 51
    .line 52
    goto :goto_3

    .line 53
    :cond_4
    const/16 v0, 0x80

    .line 54
    .line 55
    :goto_3
    or-int/2addr p3, v0

    .line 56
    :cond_5
    and-int/lit16 v0, p3, 0x93

    .line 57
    .line 58
    const/16 v1, 0x92

    .line 59
    .line 60
    if-ne v0, v1, :cond_7

    .line 61
    .line 62
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-nez v0, :cond_6

    .line 67
    .line 68
    goto :goto_4

    .line 69
    :cond_6
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 70
    .line 71
    .line 72
    move-object v1, p0

    .line 73
    move-object v2, p1

    .line 74
    goto/16 :goto_6

    .line 75
    .line 76
    :cond_7
    :goto_4
    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 77
    .line 78
    invoke-virtual {v5, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    check-cast v0, Landroid/content/Context;

    .line 83
    .line 84
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    check-cast v1, Ljava/lang/Boolean;

    .line 89
    .line 90
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    const v2, 0x1791e11a

    .line 95
    .line 96
    .line 97
    invoke-virtual {v5, v2}, Lz0/q;->P(I)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v5, v1}, Lz0/q;->c(Z)Z

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    if-nez v1, :cond_8

    .line 109
    .line 110
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 111
    .line 112
    if-ne v2, v1, :cond_9

    .line 113
    .line 114
    :cond_8
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    invoke-virtual {v1}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    invoke-interface {v1}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->isLoggedIn()Z

    .line 123
    .line 124
    .line 125
    move-result v1

    .line 126
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    invoke-virtual {v5, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    :cond_9
    check-cast v2, Ljava/lang/Boolean;

    .line 134
    .line 135
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 136
    .line 137
    .line 138
    move-result v1

    .line 139
    const/4 v2, 0x0

    .line 140
    invoke-virtual {v5, v2}, Lz0/q;->Y(Z)V

    .line 141
    .line 142
    .line 143
    invoke-static {v5}, Lt3/a;->a(Lz0/n;)Landroidx/lifecycle/g0;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    if-eqz v2, :cond_c

    .line 148
    .line 149
    instance-of v3, v2, Landroidx/lifecycle/q;

    .line 150
    .line 151
    if-eqz v3, :cond_a

    .line 152
    .line 153
    move-object v3, v2

    .line 154
    check-cast v3, Landroidx/lifecycle/q;

    .line 155
    .line 156
    invoke-interface {v3}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 157
    .line 158
    .line 159
    move-result-object v3

    .line 160
    goto :goto_5

    .line 161
    :cond_a
    sget-object v3, Ls3/a$a;->b:Ls3/a$a;

    .line 162
    .line 163
    :goto_5
    sget-object v4, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 164
    .line 165
    const-class v6, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 166
    .line 167
    invoke-virtual {v4, v6}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 168
    .line 169
    .line 170
    move-result-object v4

    .line 171
    invoke-static {v4, v2, v3, v5}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 172
    .line 173
    .line 174
    move-result-object v2

    .line 175
    check-cast v2, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 176
    .line 177
    invoke-virtual {v2}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->getFloatingElementColorScheme()Landroidx/lifecycle/H;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    invoke-static {v2, v5}, Lcom/apple/android/music/library3/librarypin/j;->g(Landroidx/lifecycle/H;Lz0/n;)Lz0/t0;

    .line 182
    .line 183
    .line 184
    move-result-object v2

    .line 185
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v2

    .line 189
    move-object v3, v2

    .line 190
    check-cast v3, LBa/l0;

    .line 191
    .line 192
    new-instance v2, LBa/T;

    .line 193
    .line 194
    invoke-direct {v2, p2, v0, v1}, LBa/T;-><init>(Ljava/util/List;Landroid/content/Context;Z)V

    .line 195
    .line 196
    .line 197
    const v0, -0x2f0d85ab

    .line 198
    .line 199
    .line 200
    const/4 v1, 0x1

    .line 201
    invoke-static {v0, v1, v2, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 202
    .line 203
    .line 204
    move-result-object v4

    .line 205
    and-int/lit8 v0, p3, 0xe

    .line 206
    .line 207
    or-int/lit16 v0, v0, 0x180

    .line 208
    .line 209
    shl-int/lit8 p3, p3, 0x3

    .line 210
    .line 211
    and-int/lit16 p3, p3, 0x1c00

    .line 212
    .line 213
    or-int v6, v0, p3

    .line 214
    .line 215
    move-object v1, p0

    .line 216
    move-object v2, p1

    .line 217
    invoke-virtual/range {v1 .. v6}, LBa/C;->b(Lz0/t0;LBa/l0;LH0/h;Lz0/n;I)V

    .line 218
    .line 219
    .line 220
    :goto_6
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 221
    .line 222
    .line 223
    move-result-object p0

    .line 224
    if-eqz p0, :cond_b

    .line 225
    .line 226
    new-instance p1, LBa/n;

    .line 227
    .line 228
    invoke-direct {p1, v1, v2, p2, p4}, LBa/n;-><init>(LBa/C;Lz0/t0;Ljava/util/List;I)V

    .line 229
    .line 230
    .line 231
    iput-object p1, p0, Lz0/S0;->d:Loi/p;

    .line 232
    .line 233
    :cond_b
    return-void

    .line 234
    :cond_c
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 235
    .line 236
    const-string p1, "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"

    .line 237
    .line 238
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    throw p0
.end method
