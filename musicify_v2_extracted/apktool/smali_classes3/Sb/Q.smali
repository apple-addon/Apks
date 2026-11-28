.class public final LSb/Q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LV0/f0;


# static fields
.field public static final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field public static final e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field public static final f:F


# instance fields
.field public final a:F

.field public final b:F

.field public final c:F


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    const v0, 0x3f266666    # 0.65f

    .line 2
    .line 3
    .line 4
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    const v3, 0x3f19999a    # 0.6f

    .line 14
    .line 15
    .line 16
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    const v4, 0x3f733333    # 0.95f

    .line 21
    .line 22
    .line 23
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    filled-new-array {v0, v2, v3, v4}, [Ljava/lang/Float;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, LSb/Q;->d:Ljava/util/List;

    .line 36
    .line 37
    const v0, 0x3f045a1d    # 0.517f

    .line 38
    .line 39
    .line 40
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    const v2, 0x3f2d0e56    # 0.676f

    .line 49
    .line 50
    .line 51
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    const/high16 v3, 0x3f800000    # 1.0f

    .line 56
    .line 57
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    filled-new-array {v0, v1, v2, v3}, [Ljava/lang/Float;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    sput-object v0, LSb/Q;->e:Ljava/util/List;

    .line 70
    .line 71
    const/high16 v0, 0x40000000    # 2.0f

    .line 72
    .line 73
    float-to-double v0, v0

    .line 74
    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    .line 75
    .line 76
    .line 77
    move-result-wide v0

    .line 78
    double-to-float v0, v0

    .line 79
    sput v0, LSb/Q;->f:F

    .line 80
    .line 81
    return-void
.end method

.method public constructor <init>(FFF)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LSb/Q;->a:F

    .line 5
    .line 6
    iput p2, p0, LSb/Q;->b:F

    .line 7
    .line 8
    iput p3, p0, LSb/Q;->c:F

    .line 9
    .line 10
    return-void
.end method

.method public static final b(LV0/k;FFFFFFFFFF)V
    .locals 13

    .line 1
    move/from16 v0, p5

    .line 2
    .line 3
    move/from16 v1, p6

    .line 4
    .line 5
    move/from16 v2, p7

    .line 6
    .line 7
    move/from16 v3, p8

    .line 8
    .line 9
    move/from16 v4, p9

    .line 10
    .line 11
    move/from16 v5, p10

    .line 12
    .line 13
    invoke-static {v4, v2, p1, v0}, LI6/P;->a(FFFF)F

    .line 14
    .line 15
    .line 16
    move-result v11

    .line 17
    invoke-static {v5, v3, p1, v1}, LI6/P;->a(FFFF)F

    .line 18
    .line 19
    .line 20
    move-result v12

    .line 21
    add-float p1, v2, v4

    .line 22
    .line 23
    sget v6, LSb/Q;->f:F

    .line 24
    .line 25
    div-float/2addr p1, v6

    .line 26
    add-float v7, v3, v5

    .line 27
    .line 28
    div-float/2addr v7, v6

    .line 29
    mul-float/2addr v2, p2

    .line 30
    sub-float v2, v0, v2

    .line 31
    .line 32
    mul-float/2addr v3, p2

    .line 33
    sub-float v8, v1, v3

    .line 34
    .line 35
    mul-float p1, p1, p3

    .line 36
    .line 37
    sub-float v9, v11, p1

    .line 38
    .line 39
    mul-float v3, p3, v7

    .line 40
    .line 41
    sub-float v10, v12, v3

    .line 42
    .line 43
    move-object v6, p0

    .line 44
    move v7, v2

    .line 45
    invoke-virtual/range {v6 .. v12}, LV0/k;->K(FFFFFF)V

    .line 46
    .line 47
    .line 48
    add-float/2addr v11, p1

    .line 49
    add-float/2addr v12, v3

    .line 50
    mul-float p1, p2, v4

    .line 51
    .line 52
    add-float/2addr p1, v0

    .line 53
    mul-float v2, p2, v5

    .line 54
    .line 55
    add-float/2addr v2, v1

    .line 56
    mul-float v3, p4, v4

    .line 57
    .line 58
    add-float/2addr v3, v0

    .line 59
    mul-float v0, p4, v5

    .line 60
    .line 61
    add-float/2addr v0, v1

    .line 62
    move-object p2, p0

    .line 63
    move/from16 p5, p1

    .line 64
    .line 65
    move/from16 p8, v0

    .line 66
    .line 67
    move/from16 p6, v2

    .line 68
    .line 69
    move/from16 p7, v3

    .line 70
    .line 71
    move/from16 p3, v11

    .line 72
    .line 73
    move/from16 p4, v12

    .line 74
    .line 75
    invoke-virtual/range {p2 .. p8}, LV0/k;->K(FFFFFF)V

    .line 76
    .line 77
    .line 78
    return-void
.end method


# virtual methods
.method public final a(JLO1/n;LO1/c;)LV0/U;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p4

    .line 4
    .line 5
    const-string v2, "layoutDirection"

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v2, "density"

    .line 13
    .line 14
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget v2, v0, LSb/Q;->b:F

    .line 18
    .line 19
    invoke-interface {v1, v2}, LO1/c;->A1(F)F

    .line 20
    .line 21
    .line 22
    move-result v9

    .line 23
    iget v2, v0, LSb/Q;->c:F

    .line 24
    .line 25
    invoke-interface {v1, v2}, LO1/c;->A1(F)F

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    invoke-static {}, LV0/m;->a()LV0/k;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    const-wide v3, 0xffffffffL

    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    and-long v3, p1, v3

    .line 39
    .line 40
    long-to-int v3, v3

    .line 41
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 42
    .line 43
    .line 44
    move-result v16

    .line 45
    const/16 v3, 0x20

    .line 46
    .line 47
    shr-long v3, p1, v3

    .line 48
    .line 49
    long-to-int v14, v3

    .line 50
    invoke-static {v14}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 51
    .line 52
    .line 53
    move-result v15

    .line 54
    const v3, 0x3fc5a1cb    # 1.544f

    .line 55
    .line 56
    .line 57
    mul-float/2addr v1, v3

    .line 58
    sub-float v3, v16, v9

    .line 59
    .line 60
    invoke-static {v15, v3}, Ljava/lang/Math;->min(FF)F

    .line 61
    .line 62
    .line 63
    move-result v3

    .line 64
    const/high16 v21, 0x40000000    # 2.0f

    .line 65
    .line 66
    div-float v3, v3, v21

    .line 67
    .line 68
    cmpl-float v4, v1, v3

    .line 69
    .line 70
    if-lez v4, :cond_0

    .line 71
    .line 72
    move v7, v3

    .line 73
    goto :goto_0

    .line 74
    :cond_0
    move v7, v1

    .line 75
    :goto_0
    const v1, 0x3e439581    # 0.191f

    .line 76
    .line 77
    .line 78
    mul-float v11, v7, v1

    .line 79
    .line 80
    const v1, 0x3ee45a1d    # 0.446f

    .line 81
    .line 82
    .line 83
    mul-float/2addr v1, v7

    .line 84
    sub-float v12, v7, v1

    .line 85
    .line 86
    sget v1, LSb/Q;->f:F

    .line 87
    .line 88
    mul-float v13, v11, v1

    .line 89
    .line 90
    invoke-static {}, LV0/m;->a()LV0/k;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    invoke-virtual {v3, v7, v9}, LV0/k;->J(FF)V

    .line 95
    .line 96
    .line 97
    sub-float v1, v15, v7

    .line 98
    .line 99
    invoke-virtual {v3, v1, v9}, LV0/k;->M(FF)V

    .line 100
    .line 101
    .line 102
    move v5, v12

    .line 103
    const/4 v12, 0x0

    .line 104
    move v6, v13

    .line 105
    const/high16 v13, 0x3f800000    # 1.0f

    .line 106
    .line 107
    const/high16 v10, 0x3f800000    # 1.0f

    .line 108
    .line 109
    move v4, v11

    .line 110
    const/4 v11, 0x0

    .line 111
    move v8, v15

    .line 112
    invoke-static/range {v3 .. v13}, LSb/Q;->b(LV0/k;FFFFFFFFFF)V

    .line 113
    .line 114
    .line 115
    sub-float v1, v16, v7

    .line 116
    .line 117
    invoke-virtual {v3, v15, v1}, LV0/k;->M(FF)V

    .line 118
    .line 119
    .line 120
    const/high16 v19, -0x40800000    # -1.0f

    .line 121
    .line 122
    const/16 v20, 0x0

    .line 123
    .line 124
    const/16 v17, 0x0

    .line 125
    .line 126
    const/high16 v18, 0x3f800000    # 1.0f

    .line 127
    .line 128
    move-object v10, v3

    .line 129
    move v11, v4

    .line 130
    move v12, v5

    .line 131
    move v13, v6

    .line 132
    move v1, v14

    .line 133
    move v14, v7

    .line 134
    invoke-static/range {v10 .. v20}, LSb/Q;->b(LV0/k;FFFFFFFFFF)V

    .line 135
    .line 136
    .line 137
    move/from16 v3, v16

    .line 138
    .line 139
    invoke-virtual {v10, v7, v3}, LV0/k;->M(FF)V

    .line 140
    .line 141
    .line 142
    const/16 v19, 0x0

    .line 143
    .line 144
    const/high16 v20, -0x40800000    # -1.0f

    .line 145
    .line 146
    const/4 v15, 0x0

    .line 147
    const/high16 v17, -0x40800000    # -1.0f

    .line 148
    .line 149
    const/16 v18, 0x0

    .line 150
    .line 151
    invoke-static/range {v10 .. v20}, LSb/Q;->b(LV0/k;FFFFFFFFFF)V

    .line 152
    .line 153
    .line 154
    move-object v3, v10

    .line 155
    add-float v8, v9, v7

    .line 156
    .line 157
    const/4 v14, 0x0

    .line 158
    invoke-virtual {v3, v14, v8}, LV0/k;->M(FF)V

    .line 159
    .line 160
    .line 161
    const/high16 v12, 0x3f800000    # 1.0f

    .line 162
    .line 163
    const/4 v13, 0x0

    .line 164
    const/4 v8, 0x0

    .line 165
    const/4 v10, 0x0

    .line 166
    const/high16 v11, -0x40800000    # -1.0f

    .line 167
    .line 168
    invoke-static/range {v3 .. v13}, LSb/Q;->b(LV0/k;FFFFFFFFFF)V

    .line 169
    .line 170
    .line 171
    move-object v10, v3

    .line 172
    invoke-virtual {v10}, LV0/k;->close()V

    .line 173
    .line 174
    .line 175
    const/4 v3, 0x0

    .line 176
    sget-object v4, LSb/Q;->e:Ljava/util/List;

    .line 177
    .line 178
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v3

    .line 182
    check-cast v3, Ljava/lang/Number;

    .line 183
    .line 184
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 185
    .line 186
    .line 187
    move-result v3

    .line 188
    const/4 v5, 0x1

    .line 189
    invoke-interface {v4, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v5

    .line 193
    check-cast v5, Ljava/lang/Number;

    .line 194
    .line 195
    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    .line 196
    .line 197
    .line 198
    move-result v5

    .line 199
    const/4 v11, 0x2

    .line 200
    invoke-interface {v4, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v6

    .line 204
    check-cast v6, Ljava/lang/Number;

    .line 205
    .line 206
    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    .line 207
    .line 208
    .line 209
    move-result v6

    .line 210
    const/4 v7, 0x3

    .line 211
    invoke-interface {v4, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v4

    .line 215
    check-cast v4, Ljava/lang/Number;

    .line 216
    .line 217
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 218
    .line 219
    .line 220
    move-result v4

    .line 221
    const v7, 0x3fc1eb85    # 1.515f

    .line 222
    .line 223
    .line 224
    mul-float/2addr v7, v9

    .line 225
    iget v0, v0, LSb/Q;->a:F

    .line 226
    .line 227
    cmpg-float v8, v0, v14

    .line 228
    .line 229
    if-gez v8, :cond_1

    .line 230
    .line 231
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 232
    .line 233
    .line 234
    move-result v0

    .line 235
    div-float v0, v0, v21

    .line 236
    .line 237
    :cond_1
    move/from16 v17, v0

    .line 238
    .line 239
    sub-float v0, v17, v7

    .line 240
    .line 241
    add-float v8, v17, v7

    .line 242
    .line 243
    invoke-static {}, LV0/m;->a()LV0/k;

    .line 244
    .line 245
    .line 246
    move-result-object v12

    .line 247
    invoke-virtual {v12, v0, v9}, LV0/k;->J(FF)V

    .line 248
    .line 249
    .line 250
    sub-float v1, v17, v0

    .line 251
    .line 252
    const/16 v18, 0x0

    .line 253
    .line 254
    sub-float v7, v18, v9

    .line 255
    .line 256
    mul-float v13, v3, v1

    .line 257
    .line 258
    add-float/2addr v13, v0

    .line 259
    mul-float/2addr v5, v7

    .line 260
    add-float v14, v5, v9

    .line 261
    .line 262
    mul-float/2addr v1, v6

    .line 263
    add-float v15, v1, v0

    .line 264
    .line 265
    mul-float/2addr v4, v7

    .line 266
    add-float v16, v4, v9

    .line 267
    .line 268
    invoke-virtual/range {v12 .. v18}, LV0/k;->K(FFFFFF)V

    .line 269
    .line 270
    .line 271
    sub-float v0, v8, v17

    .line 272
    .line 273
    mul-float/2addr v6, v0

    .line 274
    neg-float v1, v6

    .line 275
    add-float v4, v1, v8

    .line 276
    .line 277
    mul-float/2addr v3, v0

    .line 278
    neg-float v0, v3

    .line 279
    add-float v6, v0, v8

    .line 280
    .line 281
    move-object v3, v12

    .line 282
    move v7, v14

    .line 283
    move/from16 v5, v16

    .line 284
    .line 285
    invoke-virtual/range {v3 .. v9}, LV0/k;->K(FFFFFF)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {v12}, LV0/k;->close()V

    .line 289
    .line 290
    .line 291
    invoke-virtual {v2, v10, v12, v11}, LV0/k;->b(LV0/X;LV0/X;I)Z

    .line 292
    .line 293
    .line 294
    new-instance v0, LV0/U$a;

    .line 295
    .line 296
    invoke-direct {v0, v2}, LV0/U$a;-><init>(LV0/k;)V

    .line 297
    .line 298
    .line 299
    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, LSb/Q;

    .line 6
    .line 7
    if-nez v1, :cond_1

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_1
    check-cast p1, LSb/Q;

    .line 11
    .line 12
    iget v1, p1, LSb/Q;->a:F

    .line 13
    .line 14
    iget v2, p0, LSb/Q;->a:F

    .line 15
    .line 16
    invoke-static {v2, v1}, Ljava/lang/Float;->compare(FF)I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_2

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_2
    iget v1, p0, LSb/Q;->b:F

    .line 24
    .line 25
    iget v2, p1, LSb/Q;->b:F

    .line 26
    .line 27
    invoke-static {v1, v2}, LO1/f;->e(FF)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-nez v1, :cond_3

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_3
    iget p0, p0, LSb/Q;->c:F

    .line 35
    .line 36
    iget p1, p1, LSb/Q;->c:F

    .line 37
    .line 38
    invoke-static {p0, p1}, LO1/f;->e(FF)Z

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    if-nez p0, :cond_4

    .line 43
    .line 44
    :goto_0
    const/4 p0, 0x0

    .line 45
    return p0

    .line 46
    :cond_4
    return v0
.end method

.method public final hashCode()I
    .locals 3

    .line 1
    iget v0, p0, LSb/Q;->a:F

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Float;->hashCode(F)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 8
    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget v2, p0, LSb/Q;->b:F

    .line 11
    .line 12
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget p0, p0, LSb/Q;->c:F

    .line 17
    .line 18
    invoke-static {p0, v0, v1}, LF9/g;->b(FII)I

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    const/4 v0, 0x1

    .line 23
    invoke-static {v0}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    add-int/2addr v0, p0

    .line 28
    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 4

    .line 1
    iget v0, p0, LSb/Q;->b:F

    .line 2
    .line 3
    invoke-static {v0}, LO1/f;->g(F)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, LSb/Q;->c:F

    .line 8
    .line 9
    invoke-static {v1}, LO1/f;->g(F)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    new-instance v2, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    const-string v3, "BubbleTipPointerShape(pointerCenterXPx="

    .line 16
    .line 17
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iget p0, p0, LSb/Q;->a:F

    .line 21
    .line 22
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string p0, ", pointerHeight="

    .line 26
    .line 27
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string p0, ", cornerRadius="

    .line 34
    .line 35
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string p0, ", useWidePointer=true)"

    .line 39
    .line 40
    invoke-static {v2, v1, p0}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0
.end method
