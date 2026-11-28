.class public LM4/b;
.super LM4/s;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM4/b$a;
    }
.end annotation


# static fields
.field public static final m:Ljava/lang/String; = "Bar"

.field public static final n:I = 0xc


# instance fields
.field public k:LM4/b$a;

.field public l:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, LM4/s;-><init>()V

    .line 2
    sget-object v0, LM4/b$a;->a:LM4/b$a;

    iput-object v0, p0, LM4/b;->k:LM4/b$a;

    return-void
.end method

.method public constructor <init>(LM4/b$a;)V
    .locals 1

    .line 3
    invoke-direct {p0}, LM4/s;-><init>()V

    .line 4
    sget-object v0, LM4/b$a;->a:LM4/b$a;

    .line 5
    iput-object p1, p0, LM4/b;->k:LM4/b$a;

    return-void
.end method

.method public constructor <init>(LN4/g;LO4/e;LM4/b$a;)V
    .locals 0

    .line 6
    invoke-direct {p0, p1, p2}, LM4/s;-><init>(LN4/g;LO4/e;)V

    .line 7
    sget-object p1, LM4/b$a;->a:LM4/b$a;

    .line 8
    iput-object p3, p0, LM4/b;->k:LM4/b$a;

    return-void
.end method


# virtual methods
.method public B()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "Bar"

    .line 2
    .line 3
    return-object v0
.end method

.method public D()D
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public M()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public Y(Landroid/graphics/Canvas;FFFFFIILandroid/graphics/Paint;)V
    .locals 10

    .line 1
    move-object v9, p0

    .line 2
    move/from16 v7, p8

    .line 3
    .line 4
    iget-object v0, v9, LM4/s;->a:LN4/g;

    .line 5
    .line 6
    invoke-virtual {v0, v7}, LN4/g;->f(I)LN4/h;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, LN4/h;->s()I

    .line 11
    .line 12
    .line 13
    move-result v6

    .line 14
    iget-object v0, v9, LM4/b;->k:LM4/b$a;

    .line 15
    .line 16
    sget-object v1, LM4/b$a;->b:LM4/b$a;

    .line 17
    .line 18
    if-eq v0, v1, :cond_1

    .line 19
    .line 20
    sget-object v1, LM4/b$a;->c:LM4/b$a;

    .line 21
    .line 22
    if-ne v0, v1, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move/from16 v0, p7

    .line 26
    .line 27
    int-to-float v0, v0

    .line 28
    mul-float v0, v0, p6

    .line 29
    .line 30
    sub-float v0, p2, v0

    .line 31
    .line 32
    mul-int/lit8 v1, v7, 0x2

    .line 33
    .line 34
    int-to-float v1, v1

    .line 35
    mul-float v1, v1, p6

    .line 36
    .line 37
    add-float v2, v0, v1

    .line 38
    .line 39
    const/high16 v0, 0x40000000    # 2.0f

    .line 40
    .line 41
    mul-float v0, v0, p6

    .line 42
    .line 43
    add-float v4, v2, v0

    .line 44
    .line 45
    move-object v0, p0

    .line 46
    move-object v1, p1

    .line 47
    move v3, p5

    .line 48
    move v5, p3

    .line 49
    move/from16 v7, p8

    .line 50
    .line 51
    move-object/from16 v8, p9

    .line 52
    .line 53
    invoke-virtual/range {v0 .. v8}, LM4/b;->Z(Landroid/graphics/Canvas;FFFFIILandroid/graphics/Paint;)V

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_1
    :goto_0
    sub-float v2, p2, p6

    .line 58
    .line 59
    add-float v4, p4, p6

    .line 60
    .line 61
    move-object v0, p0

    .line 62
    move-object v1, p1

    .line 63
    move v3, p5

    .line 64
    move v5, p3

    .line 65
    move/from16 v7, p8

    .line 66
    .line 67
    move-object/from16 v8, p9

    .line 68
    .line 69
    invoke-virtual/range {v0 .. v8}, LM4/b;->Z(Landroid/graphics/Canvas;FFFFIILandroid/graphics/Paint;)V

    .line 70
    .line 71
    .line 72
    :goto_1
    return-void
.end method

.method public Z(Landroid/graphics/Canvas;FFFFIILandroid/graphics/Paint;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p6

    .line 4
    .line 5
    move-object/from16 v2, p8

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x2

    .line 9
    const/4 v5, 0x1

    .line 10
    cmpl-float v6, p2, p4

    .line 11
    .line 12
    if-lez v6, :cond_0

    .line 13
    .line 14
    move/from16 v7, p2

    .line 15
    .line 16
    move/from16 v6, p4

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move/from16 v6, p2

    .line 20
    .line 21
    move/from16 v7, p4

    .line 22
    .line 23
    :goto_0
    cmpl-float v8, p3, p5

    .line 24
    .line 25
    if-lez v8, :cond_1

    .line 26
    .line 27
    move/from16 v9, p3

    .line 28
    .line 29
    move/from16 v8, p5

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move/from16 v8, p3

    .line 33
    .line 34
    move/from16 v9, p5

    .line 35
    .line 36
    :goto_1
    iget-object v10, v0, LM4/s;->b:LO4/e;

    .line 37
    .line 38
    move/from16 v11, p7

    .line 39
    .line 40
    invoke-virtual {v10, v11}, LO4/b;->p(I)LO4/d;

    .line 41
    .line 42
    .line 43
    move-result-object v10

    .line 44
    invoke-virtual {v10}, LO4/d;->i()Z

    .line 45
    .line 46
    .line 47
    move-result v11

    .line 48
    if-eqz v11, :cond_4

    .line 49
    .line 50
    invoke-virtual {v10}, LO4/d;->f()D

    .line 51
    .line 52
    .line 53
    move-result-wide v11

    .line 54
    const-wide/16 v13, 0x0

    .line 55
    .line 56
    new-array v15, v4, [D

    .line 57
    .line 58
    aput-wide v13, v15, v3

    .line 59
    .line 60
    aput-wide v11, v15, v5

    .line 61
    .line 62
    invoke-virtual {v0, v15, v1}, LM4/s;->W([DI)[D

    .line 63
    .line 64
    .line 65
    move-result-object v11

    .line 66
    aget-wide v13, v11, v5

    .line 67
    .line 68
    double-to-float v11, v13

    .line 69
    invoke-virtual {v10}, LO4/d;->d()D

    .line 70
    .line 71
    .line 72
    move-result-wide v12

    .line 73
    new-array v4, v4, [D

    .line 74
    .line 75
    const-wide/16 v14, 0x0

    .line 76
    .line 77
    aput-wide v14, v4, v3

    .line 78
    .line 79
    aput-wide v12, v4, v5

    .line 80
    .line 81
    invoke-virtual {v0, v4, v1}, LM4/s;->W([DI)[D

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    aget-wide v3, v1, v5

    .line 86
    .line 87
    double-to-float v1, v3

    .line 88
    invoke-static {v8, v9}, Ljava/lang/Math;->min(FF)F

    .line 89
    .line 90
    .line 91
    move-result v3

    .line 92
    invoke-static {v11, v3}, Ljava/lang/Math;->max(FF)F

    .line 93
    .line 94
    .line 95
    move-result v3

    .line 96
    invoke-static {v8, v9}, Ljava/lang/Math;->max(FF)F

    .line 97
    .line 98
    .line 99
    move-result v4

    .line 100
    invoke-static {v1, v4}, Ljava/lang/Math;->min(FF)F

    .line 101
    .line 102
    .line 103
    move-result v4

    .line 104
    invoke-virtual {v10}, LO4/d;->e()I

    .line 105
    .line 106
    .line 107
    move-result v5

    .line 108
    invoke-virtual {v10}, LO4/d;->c()I

    .line 109
    .line 110
    .line 111
    move-result v10

    .line 112
    cmpg-float v12, v8, v11

    .line 113
    .line 114
    if-gez v12, :cond_2

    .line 115
    .line 116
    invoke-virtual {v2, v5}, Landroid/graphics/Paint;->setColor(I)V

    .line 117
    .line 118
    .line 119
    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    .line 120
    .line 121
    .line 122
    move-result v12

    .line 123
    int-to-float v12, v12

    .line 124
    invoke-static {v8}, Ljava/lang/Math;->round(F)I

    .line 125
    .line 126
    .line 127
    move-result v8

    .line 128
    int-to-float v8, v8

    .line 129
    invoke-static {v7}, Ljava/lang/Math;->round(F)I

    .line 130
    .line 131
    .line 132
    move-result v13

    .line 133
    int-to-float v13, v13

    .line 134
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 135
    .line 136
    .line 137
    move-result v14

    .line 138
    int-to-float v14, v14

    .line 139
    move-object/from16 p2, p1

    .line 140
    .line 141
    move/from16 p3, v12

    .line 142
    .line 143
    move/from16 p4, v8

    .line 144
    .line 145
    move/from16 p5, v13

    .line 146
    .line 147
    move/from16 p6, v14

    .line 148
    .line 149
    move-object/from16 p7, p8

    .line 150
    .line 151
    invoke-virtual/range {p2 .. p7}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 152
    .line 153
    .line 154
    move v8, v5

    .line 155
    goto :goto_2

    .line 156
    :cond_2
    sub-float v8, v1, v3

    .line 157
    .line 158
    sub-float v12, v1, v11

    .line 159
    .line 160
    div-float/2addr v8, v12

    .line 161
    invoke-virtual {v0, v5, v10, v8}, LM4/b;->c0(IIF)I

    .line 162
    .line 163
    .line 164
    move-result v8

    .line 165
    :goto_2
    cmpl-float v12, v9, v1

    .line 166
    .line 167
    if-lez v12, :cond_3

    .line 168
    .line 169
    invoke-virtual {v2, v10}, Landroid/graphics/Paint;->setColor(I)V

    .line 170
    .line 171
    .line 172
    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    .line 173
    .line 174
    .line 175
    move-result v1

    .line 176
    int-to-float v1, v1

    .line 177
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 178
    .line 179
    .line 180
    move-result v5

    .line 181
    int-to-float v5, v5

    .line 182
    invoke-static {v7}, Ljava/lang/Math;->round(F)I

    .line 183
    .line 184
    .line 185
    move-result v11

    .line 186
    int-to-float v11, v11

    .line 187
    invoke-static {v9}, Ljava/lang/Math;->round(F)I

    .line 188
    .line 189
    .line 190
    move-result v9

    .line 191
    int-to-float v9, v9

    .line 192
    move-object/from16 p2, p1

    .line 193
    .line 194
    move/from16 p3, v1

    .line 195
    .line 196
    move/from16 p4, v5

    .line 197
    .line 198
    move/from16 p5, v11

    .line 199
    .line 200
    move/from16 p6, v9

    .line 201
    .line 202
    move-object/from16 p7, p8

    .line 203
    .line 204
    invoke-virtual/range {p2 .. p7}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 205
    .line 206
    .line 207
    goto :goto_3

    .line 208
    :cond_3
    sub-float v2, v4, v11

    .line 209
    .line 210
    sub-float/2addr v1, v11

    .line 211
    div-float/2addr v2, v1

    .line 212
    invoke-virtual {v0, v10, v5, v2}, LM4/b;->c0(IIF)I

    .line 213
    .line 214
    .line 215
    move-result v10

    .line 216
    :goto_3
    new-instance v1, Landroid/graphics/drawable/GradientDrawable;

    .line 217
    .line 218
    sget-object v2, Landroid/graphics/drawable/GradientDrawable$Orientation;->BOTTOM_TOP:Landroid/graphics/drawable/GradientDrawable$Orientation;

    .line 219
    .line 220
    filled-new-array {v10, v8}, [I

    .line 221
    .line 222
    .line 223
    move-result-object v5

    .line 224
    invoke-direct {v1, v2, v5}, Landroid/graphics/drawable/GradientDrawable;-><init>(Landroid/graphics/drawable/GradientDrawable$Orientation;[I)V

    .line 225
    .line 226
    .line 227
    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    .line 228
    .line 229
    .line 230
    move-result v2

    .line 231
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 232
    .line 233
    .line 234
    move-result v3

    .line 235
    invoke-static {v7}, Ljava/lang/Math;->round(F)I

    .line 236
    .line 237
    .line 238
    move-result v5

    .line 239
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 240
    .line 241
    .line 242
    move-result v4

    .line 243
    invoke-virtual {v1, v2, v3, v5, v4}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 244
    .line 245
    .line 246
    move-object/from16 v3, p1

    .line 247
    .line 248
    invoke-virtual {v1, v3}, Landroid/graphics/drawable/GradientDrawable;->draw(Landroid/graphics/Canvas;)V

    .line 249
    .line 250
    .line 251
    goto :goto_5

    .line 252
    :cond_4
    move-object/from16 v3, p1

    .line 253
    .line 254
    sub-float v1, v8, v9

    .line 255
    .line 256
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 257
    .line 258
    .line 259
    move-result v1

    .line 260
    const/high16 v4, 0x3f800000    # 1.0f

    .line 261
    .line 262
    cmpg-float v1, v1, v4

    .line 263
    .line 264
    if-gez v1, :cond_6

    .line 265
    .line 266
    cmpg-float v1, v8, v9

    .line 267
    .line 268
    if-gez v1, :cond_5

    .line 269
    .line 270
    add-float v9, v8, v4

    .line 271
    .line 272
    goto :goto_4

    .line 273
    :cond_5
    sub-float v9, v8, v4

    .line 274
    .line 275
    :cond_6
    :goto_4
    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    .line 276
    .line 277
    .line 278
    move-result v1

    .line 279
    int-to-float v1, v1

    .line 280
    invoke-static {v8}, Ljava/lang/Math;->round(F)I

    .line 281
    .line 282
    .line 283
    move-result v4

    .line 284
    int-to-float v4, v4

    .line 285
    invoke-static {v7}, Ljava/lang/Math;->round(F)I

    .line 286
    .line 287
    .line 288
    move-result v5

    .line 289
    int-to-float v5, v5

    .line 290
    invoke-static {v9}, Ljava/lang/Math;->round(F)I

    .line 291
    .line 292
    .line 293
    move-result v6

    .line 294
    int-to-float v6, v6

    .line 295
    move/from16 p2, v1

    .line 296
    .line 297
    move/from16 p3, v4

    .line 298
    .line 299
    move/from16 p4, v5

    .line 300
    .line 301
    move/from16 p5, v6

    .line 302
    .line 303
    move-object/from16 p6, p8

    .line 304
    .line 305
    invoke-virtual/range {p1 .. p6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 306
    .line 307
    .line 308
    :goto_5
    return-void
.end method

.method public b0()F
    .locals 1

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    return v0
.end method

.method public c0(IIF)I
    .locals 5

    .line 1
    invoke-static {p1}, Landroid/graphics/Color;->alpha(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-float v0, v0

    .line 6
    mul-float v0, v0, p3

    .line 7
    .line 8
    const/high16 v1, 0x3f800000    # 1.0f

    .line 9
    .line 10
    sub-float/2addr v1, p3

    .line 11
    invoke-static {p2}, Landroid/graphics/Color;->alpha(I)I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    int-to-float v2, v2

    .line 16
    mul-float v2, v2, v1

    .line 17
    .line 18
    add-float/2addr v0, v2

    .line 19
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    invoke-static {p1}, Landroid/graphics/Color;->red(I)I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    int-to-float v2, v2

    .line 28
    mul-float v2, v2, p3

    .line 29
    .line 30
    invoke-static {p2}, Landroid/graphics/Color;->red(I)I

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    int-to-float v3, v3

    .line 35
    mul-float v3, v3, v1

    .line 36
    .line 37
    add-float/2addr v2, v3

    .line 38
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    invoke-static {p1}, Landroid/graphics/Color;->green(I)I

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    int-to-float v3, v3

    .line 47
    mul-float v3, v3, p3

    .line 48
    .line 49
    invoke-static {p2}, Landroid/graphics/Color;->green(I)I

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    int-to-float v4, v4

    .line 54
    mul-float v4, v4, v1

    .line 55
    .line 56
    add-float/2addr v3, v4

    .line 57
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    invoke-static {p1}, Landroid/graphics/Color;->blue(I)I

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    int-to-float p1, p1

    .line 66
    mul-float p3, p3, p1

    .line 67
    .line 68
    invoke-static {p2}, Landroid/graphics/Color;->blue(I)I

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    int-to-float p1, p1

    .line 73
    mul-float v1, v1, p1

    .line 74
    .line 75
    add-float/2addr p3, v1

    .line 76
    invoke-static {p3}, Ljava/lang/Math;->round(F)I

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    invoke-static {v0, v2, v3, p1}, Landroid/graphics/Color;->argb(IIII)I

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    return p1
.end method

.method public d0(Ljava/util/List;II)F
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;II)F"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LM4/s;->b:LO4/e;

    .line 2
    .line 3
    invoke-virtual {v0}, LO4/e;->a1()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    cmpl-float v2, v0, v1

    .line 9
    .line 10
    if-lez v2, :cond_0

    .line 11
    .line 12
    const/high16 p1, 0x40000000    # 2.0f

    .line 13
    .line 14
    div-float/2addr v0, p1

    .line 15
    return v0

    .line 16
    :cond_0
    const/4 v0, 0x2

    .line 17
    if-le p2, v0, :cond_1

    .line 18
    .line 19
    add-int/lit8 v2, p2, -0x2

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    move v2, p2

    .line 23
    :goto_0
    sub-int/2addr p2, v0

    .line 24
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    check-cast p2, Ljava/lang/Float;

    .line 29
    .line 30
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 31
    .line 32
    .line 33
    move-result p2

    .line 34
    const/4 v0, 0x0

    .line 35
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Ljava/lang/Float;

    .line 40
    .line 41
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    sub-float/2addr p2, p1

    .line 46
    int-to-float p1, v2

    .line 47
    div-float/2addr p2, p1

    .line 48
    cmpl-float p1, p2, v1

    .line 49
    .line 50
    if-nez p1, :cond_2

    .line 51
    .line 52
    const/high16 p2, 0x41200000    # 10.0f

    .line 53
    .line 54
    :cond_2
    iget-object p1, p0, LM4/b;->k:LM4/b$a;

    .line 55
    .line 56
    sget-object v0, LM4/b$a;->b:LM4/b$a;

    .line 57
    .line 58
    if-eq p1, v0, :cond_3

    .line 59
    .line 60
    sget-object v0, LM4/b$a;->c:LM4/b$a;

    .line 61
    .line 62
    if-eq p1, v0, :cond_3

    .line 63
    .line 64
    int-to-float p1, p3

    .line 65
    div-float/2addr p2, p1

    .line 66
    :cond_3
    float-to-double p1, p2

    .line 67
    invoke-virtual {p0}, LM4/b;->b0()F

    .line 68
    .line 69
    .line 70
    move-result p3

    .line 71
    float-to-double v0, p3

    .line 72
    iget-object p3, p0, LM4/s;->b:LO4/e;

    .line 73
    .line 74
    invoke-virtual {p3}, LO4/e;->Z0()D

    .line 75
    .line 76
    .line 77
    move-result-wide v2

    .line 78
    const-wide/high16 v4, 0x3ff0000000000000L    # 1.0

    .line 79
    .line 80
    add-double/2addr v2, v4

    .line 81
    mul-double v0, v0, v2

    .line 82
    .line 83
    div-double/2addr p1, v0

    .line 84
    double-to-float p1, p1

    .line 85
    return p1
.end method

.method public f(Landroid/graphics/Canvas;LO4/d;FFILandroid/graphics/Paint;)V
    .locals 6

    .line 1
    const/high16 p2, 0x40c00000    # 6.0f

    .line 2
    .line 3
    sub-float v2, p4, p2

    .line 4
    .line 5
    const/high16 p5, 0x41400000    # 12.0f

    .line 6
    .line 7
    add-float v3, p3, p5

    .line 8
    .line 9
    add-float v4, p4, p2

    .line 10
    .line 11
    move-object v0, p1

    .line 12
    move v1, p3

    .line 13
    move-object v5, p6

    .line 14
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public m(I)I
    .locals 0

    .line 1
    const/16 p1, 0xc

    .line 2
    .line 3
    return p1
.end method

.method public r(Ljava/util/List;Ljava/util/List;FII)[LM4/d;
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/Double;",
            ">;FII)[",
            "LM4/d;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move/from16 v3, p3

    .line 8
    .line 9
    iget-object v4, v0, LM4/s;->a:LN4/g;

    .line 10
    .line 11
    invoke-virtual {v4}, LN4/g;->g()I

    .line 12
    .line 13
    .line 14
    move-result v4

    .line 15
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->size()I

    .line 16
    .line 17
    .line 18
    move-result v5

    .line 19
    div-int/lit8 v6, v5, 0x2

    .line 20
    .line 21
    new-array v6, v6, [LM4/d;

    .line 22
    .line 23
    invoke-virtual {v0, v1, v5, v4}, LM4/b;->d0(Ljava/util/List;II)F

    .line 24
    .line 25
    .line 26
    move-result v7

    .line 27
    const/4 v8, 0x0

    .line 28
    :goto_0
    if-ge v8, v5, :cond_2

    .line 29
    .line 30
    invoke-interface {v1, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v9

    .line 34
    check-cast v9, Ljava/lang/Float;

    .line 35
    .line 36
    invoke-virtual {v9}, Ljava/lang/Float;->floatValue()F

    .line 37
    .line 38
    .line 39
    move-result v9

    .line 40
    add-int/lit8 v10, v8, 0x1

    .line 41
    .line 42
    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v11

    .line 46
    check-cast v11, Ljava/lang/Float;

    .line 47
    .line 48
    invoke-virtual {v11}, Ljava/lang/Float;->floatValue()F

    .line 49
    .line 50
    .line 51
    move-result v11

    .line 52
    iget-object v12, v0, LM4/b;->k:LM4/b$a;

    .line 53
    .line 54
    sget-object v13, LM4/b$a;->b:LM4/b$a;

    .line 55
    .line 56
    if-eq v12, v13, :cond_1

    .line 57
    .line 58
    sget-object v13, LM4/b$a;->c:LM4/b$a;

    .line 59
    .line 60
    if-ne v12, v13, :cond_0

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_0
    int-to-float v12, v4

    .line 64
    mul-float v12, v12, v7

    .line 65
    .line 66
    sub-float/2addr v9, v12

    .line 67
    mul-int/lit8 v12, p4, 0x2

    .line 68
    .line 69
    int-to-float v12, v12

    .line 70
    mul-float v12, v12, v7

    .line 71
    .line 72
    add-float/2addr v9, v12

    .line 73
    div-int/lit8 v12, v8, 0x2

    .line 74
    .line 75
    new-instance v19, LM4/d;

    .line 76
    .line 77
    new-instance v14, Landroid/graphics/RectF;

    .line 78
    .line 79
    invoke-static {v11, v3}, Ljava/lang/Math;->min(FF)F

    .line 80
    .line 81
    .line 82
    move-result v13

    .line 83
    const/high16 v15, 0x40000000    # 2.0f

    .line 84
    .line 85
    mul-float v15, v15, v7

    .line 86
    .line 87
    add-float/2addr v15, v9

    .line 88
    invoke-static {v11, v3}, Ljava/lang/Math;->max(FF)F

    .line 89
    .line 90
    .line 91
    move-result v11

    .line 92
    invoke-direct {v14, v9, v13, v15, v11}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 93
    .line 94
    .line 95
    invoke-interface {v2, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v9

    .line 99
    check-cast v9, Ljava/lang/Double;

    .line 100
    .line 101
    invoke-virtual {v9}, Ljava/lang/Double;->doubleValue()D

    .line 102
    .line 103
    .line 104
    move-result-wide v15

    .line 105
    invoke-interface {v2, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v9

    .line 109
    check-cast v9, Ljava/lang/Double;

    .line 110
    .line 111
    invoke-virtual {v9}, Ljava/lang/Double;->doubleValue()D

    .line 112
    .line 113
    .line 114
    move-result-wide v17

    .line 115
    move-object/from16 v13, v19

    .line 116
    .line 117
    invoke-direct/range {v13 .. v18}, LM4/d;-><init>(Landroid/graphics/RectF;DD)V

    .line 118
    .line 119
    .line 120
    aput-object v19, v6, v12

    .line 121
    .line 122
    goto :goto_2

    .line 123
    :cond_1
    :goto_1
    div-int/lit8 v12, v8, 0x2

    .line 124
    .line 125
    new-instance v19, LM4/d;

    .line 126
    .line 127
    new-instance v14, Landroid/graphics/RectF;

    .line 128
    .line 129
    sub-float v13, v9, v7

    .line 130
    .line 131
    invoke-static {v11, v3}, Ljava/lang/Math;->min(FF)F

    .line 132
    .line 133
    .line 134
    move-result v15

    .line 135
    add-float/2addr v9, v7

    .line 136
    invoke-static {v11, v3}, Ljava/lang/Math;->max(FF)F

    .line 137
    .line 138
    .line 139
    move-result v11

    .line 140
    invoke-direct {v14, v13, v15, v9, v11}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 141
    .line 142
    .line 143
    invoke-interface {v2, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v9

    .line 147
    check-cast v9, Ljava/lang/Double;

    .line 148
    .line 149
    invoke-virtual {v9}, Ljava/lang/Double;->doubleValue()D

    .line 150
    .line 151
    .line 152
    move-result-wide v15

    .line 153
    invoke-interface {v2, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v9

    .line 157
    check-cast v9, Ljava/lang/Double;

    .line 158
    .line 159
    invoke-virtual {v9}, Ljava/lang/Double;->doubleValue()D

    .line 160
    .line 161
    .line 162
    move-result-wide v17

    .line 163
    move-object/from16 v13, v19

    .line 164
    .line 165
    invoke-direct/range {v13 .. v18}, LM4/d;-><init>(Landroid/graphics/RectF;DD)V

    .line 166
    .line 167
    .line 168
    aput-object v19, v6, v12

    .line 169
    .line 170
    :goto_2
    add-int/lit8 v8, v8, 0x2

    .line 171
    .line 172
    goto/16 :goto_0

    .line 173
    .line 174
    :cond_2
    return-object v6
.end method

.method public s(Landroid/graphics/Canvas;LN4/h;LO4/f;Landroid/graphics/Paint;Ljava/util/List;II)V
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Canvas;",
            "LN4/h;",
            "LO4/f;",
            "Landroid/graphics/Paint;",
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;II)V"
        }
    .end annotation

    .line 1
    move-object v7, p0

    .line 2
    move-object/from16 v8, p5

    .line 3
    .line 4
    iget-object v0, v7, LM4/s;->a:LN4/g;

    .line 5
    .line 6
    invoke-virtual {v0}, LN4/g;->g()I

    .line 7
    .line 8
    .line 9
    move-result v9

    .line 10
    invoke-interface/range {p5 .. p5}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result v10

    .line 14
    invoke-virtual {p0, v8, v10, v9}, LM4/b;->d0(Ljava/util/List;II)F

    .line 15
    .line 16
    .line 17
    move-result v11

    .line 18
    const/4 v0, 0x0

    .line 19
    const/4 v12, 0x0

    .line 20
    :goto_0
    if-ge v12, v10, :cond_3

    .line 21
    .line 22
    div-int/lit8 v0, v12, 0x2

    .line 23
    .line 24
    add-int v0, p7, v0

    .line 25
    .line 26
    move-object/from16 v13, p2

    .line 27
    .line 28
    invoke-virtual {v13, v0}, LN4/h;->w(I)D

    .line 29
    .line 30
    .line 31
    move-result-wide v0

    .line 32
    invoke-virtual {p0, v0, v1}, LM4/a;->p(D)Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-nez v2, :cond_2

    .line 37
    .line 38
    invoke-interface {v8, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    check-cast v2, Ljava/lang/Float;

    .line 43
    .line 44
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    iget-object v3, v7, LM4/b;->k:LM4/b$a;

    .line 49
    .line 50
    sget-object v4, LM4/b$a;->a:LM4/b$a;

    .line 51
    .line 52
    if-ne v3, v4, :cond_0

    .line 53
    .line 54
    mul-int/lit8 v3, p6, 0x2

    .line 55
    .line 56
    int-to-float v3, v3

    .line 57
    mul-float v3, v3, v11

    .line 58
    .line 59
    int-to-float v4, v9

    .line 60
    const/high16 v5, 0x3fc00000    # 1.5f

    .line 61
    .line 62
    sub-float/2addr v4, v5

    .line 63
    mul-float v4, v4, v11

    .line 64
    .line 65
    sub-float/2addr v3, v4

    .line 66
    add-float/2addr v2, v3

    .line 67
    :cond_0
    move v3, v2

    .line 68
    const-wide/16 v4, 0x0

    .line 69
    .line 70
    cmpl-double v2, v0, v4

    .line 71
    .line 72
    if-ltz v2, :cond_1

    .line 73
    .line 74
    invoke-virtual/range {p3 .. p3}, LO4/d;->a()Ljava/text/NumberFormat;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-virtual {p0, v2, v0, v1}, LM4/a;->l(Ljava/text/NumberFormat;D)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    add-int/lit8 v0, v12, 0x1

    .line 83
    .line 84
    invoke-interface {v8, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    check-cast v0, Ljava/lang/Float;

    .line 89
    .line 90
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    invoke-virtual/range {p3 .. p3}, LO4/f;->y()F

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    sub-float v4, v0, v1

    .line 99
    .line 100
    const/4 v6, 0x0

    .line 101
    move-object v0, p0

    .line 102
    move-object v1, p1

    .line 103
    move-object/from16 v5, p4

    .line 104
    .line 105
    invoke-virtual/range {v0 .. v6}, LM4/s;->w(Landroid/graphics/Canvas;Ljava/lang/String;FFLandroid/graphics/Paint;F)V

    .line 106
    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_1
    invoke-virtual/range {p3 .. p3}, LO4/d;->a()Ljava/text/NumberFormat;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    invoke-virtual {p0, v2, v0, v1}, LM4/a;->l(Ljava/text/NumberFormat;D)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    add-int/lit8 v0, v12, 0x1

    .line 118
    .line 119
    invoke-interface {v8, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    check-cast v0, Ljava/lang/Float;

    .line 124
    .line 125
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    invoke-virtual/range {p3 .. p3}, LO4/f;->A()F

    .line 130
    .line 131
    .line 132
    move-result v1

    .line 133
    add-float/2addr v0, v1

    .line 134
    invoke-virtual/range {p3 .. p3}, LO4/f;->y()F

    .line 135
    .line 136
    .line 137
    move-result v1

    .line 138
    add-float/2addr v0, v1

    .line 139
    const/high16 v1, 0x40400000    # 3.0f

    .line 140
    .line 141
    sub-float v4, v0, v1

    .line 142
    .line 143
    const/4 v6, 0x0

    .line 144
    move-object v0, p0

    .line 145
    move-object v1, p1

    .line 146
    move-object/from16 v5, p4

    .line 147
    .line 148
    invoke-virtual/range {v0 .. v6}, LM4/s;->w(Landroid/graphics/Canvas;Ljava/lang/String;FFLandroid/graphics/Paint;F)V

    .line 149
    .line 150
    .line 151
    :cond_2
    :goto_1
    add-int/lit8 v12, v12, 0x2

    .line 152
    .line 153
    goto/16 :goto_0

    .line 154
    .line 155
    :cond_3
    return-void
.end method

.method public v(Landroid/graphics/Canvas;Landroid/graphics/Paint;Ljava/util/List;LO4/f;FII)V
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Canvas;",
            "Landroid/graphics/Paint;",
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;",
            "LO4/f;",
            "FII)V"
        }
    .end annotation

    .line 1
    move-object/from16 v10, p0

    .line 2
    .line 3
    move-object/from16 v11, p2

    .line 4
    .line 5
    move-object/from16 v12, p3

    .line 6
    .line 7
    iget-object v0, v10, LM4/s;->a:LN4/g;

    .line 8
    .line 9
    invoke-virtual {v0}, LN4/g;->g()I

    .line 10
    .line 11
    .line 12
    move-result v13

    .line 13
    invoke-interface/range {p3 .. p3}, Ljava/util/List;->size()I

    .line 14
    .line 15
    .line 16
    move-result v14

    .line 17
    invoke-virtual/range {p4 .. p4}, LO4/d;->b()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-virtual {v11, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 22
    .line 23
    .line 24
    sget-object v0, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 25
    .line 26
    invoke-virtual {v11, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v10, v12, v14, v13}, LM4/b;->d0(Ljava/util/List;II)F

    .line 30
    .line 31
    .line 32
    move-result v15

    .line 33
    const/4 v0, 0x0

    .line 34
    const/4 v9, 0x0

    .line 35
    :goto_0
    if-ge v9, v14, :cond_1

    .line 36
    .line 37
    invoke-interface {v12, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Ljava/lang/Float;

    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    add-int/lit8 v0, v9, 0x1

    .line 48
    .line 49
    invoke-interface {v12, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    check-cast v1, Ljava/lang/Float;

    .line 54
    .line 55
    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    iget-object v1, v10, LM4/b;->k:LM4/b$a;

    .line 60
    .line 61
    sget-object v2, LM4/b$a;->c:LM4/b$a;

    .line 62
    .line 63
    if-ne v1, v2, :cond_0

    .line 64
    .line 65
    if-lez p6, :cond_0

    .line 66
    .line 67
    iget-object v1, v10, LM4/b;->l:Ljava/util/List;

    .line 68
    .line 69
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    check-cast v1, Ljava/lang/Float;

    .line 74
    .line 75
    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    sub-float v1, v3, p5

    .line 80
    .line 81
    add-float/2addr v5, v1

    .line 82
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-interface {v12, v0, v1}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-object/from16 v0, p0

    .line 90
    .line 91
    move-object/from16 v1, p1

    .line 92
    .line 93
    move v2, v4

    .line 94
    move v6, v15

    .line 95
    move v7, v13

    .line 96
    move/from16 v8, p6

    .line 97
    .line 98
    move/from16 v16, v9

    .line 99
    .line 100
    move-object/from16 v9, p2

    .line 101
    .line 102
    invoke-virtual/range {v0 .. v9}, LM4/b;->Y(Landroid/graphics/Canvas;FFFFFIILandroid/graphics/Paint;)V

    .line 103
    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_0
    move/from16 v16, v9

    .line 107
    .line 108
    move-object/from16 v0, p0

    .line 109
    .line 110
    move-object/from16 v1, p1

    .line 111
    .line 112
    move v2, v4

    .line 113
    move/from16 v3, p5

    .line 114
    .line 115
    move v6, v15

    .line 116
    move v7, v13

    .line 117
    move/from16 v8, p6

    .line 118
    .line 119
    move-object/from16 v9, p2

    .line 120
    .line 121
    invoke-virtual/range {v0 .. v9}, LM4/b;->Y(Landroid/graphics/Canvas;FFFFFIILandroid/graphics/Paint;)V

    .line 122
    .line 123
    .line 124
    :goto_1
    add-int/lit8 v9, v16, 0x2

    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_1
    invoke-virtual/range {p4 .. p4}, LO4/d;->b()I

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    invoke-virtual {v11, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 132
    .line 133
    .line 134
    iput-object v12, v10, LM4/b;->l:Ljava/util/List;

    .line 135
    .line 136
    return-void
.end method
