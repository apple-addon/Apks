.class public final Li1/l;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Li1/l$a;
    }
.end annotation


# instance fields
.field public a:J

.field public final b:Landroid/util/SparseLongArray;

.field public final c:Landroid/util/SparseBooleanArray;

.field public final d:Ljava/util/ArrayList;

.field public final e:LF/u;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/u<",
            "Li1/l$a;",
            ">;"
        }
    .end annotation
.end field

.field public f:I

.field public g:I


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/util/SparseLongArray;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/util/SparseLongArray;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Li1/l;->b:Landroid/util/SparseLongArray;

    .line 10
    .line 11
    new-instance v0, Landroid/util/SparseBooleanArray;

    .line 12
    .line 13
    invoke-direct {v0}, Landroid/util/SparseBooleanArray;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Li1/l;->c:Landroid/util/SparseBooleanArray;

    .line 17
    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Li1/l;->d:Ljava/util/ArrayList;

    .line 24
    .line 25
    new-instance v0, LF/u;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-direct {v0, v1}, LF/u;-><init>(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, Li1/l;->e:LF/u;

    .line 32
    .line 33
    const/4 v0, -0x1

    .line 34
    iput v0, p0, Li1/l;->f:I

    .line 35
    .line 36
    iput v0, p0, Li1/l;->g:I

    .line 37
    .line 38
    return-void
.end method


# virtual methods
.method public final a(Landroid/view/MotionEvent;)V
    .locals 7

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-wide/16 v1, 0x1

    .line 6
    .line 7
    iget-object v3, p0, Li1/l;->b:Landroid/util/SparseLongArray;

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    const/4 v4, 0x5

    .line 12
    if-eq v0, v4, :cond_1

    .line 13
    .line 14
    const/16 v4, 0x9

    .line 15
    .line 16
    if-eq v0, v4, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    invoke-virtual {v3, p1}, Landroid/util/SparseLongArray;->indexOfKey(I)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-gez v0, :cond_2

    .line 29
    .line 30
    iget-wide v4, p0, Li1/l;->a:J

    .line 31
    .line 32
    add-long/2addr v1, v4

    .line 33
    iput-wide v1, p0, Li1/l;->a:J

    .line 34
    .line 35
    invoke-virtual {v3, p1, v4, v5}, Landroid/util/SparseLongArray;->put(IJ)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    invoke-virtual {v3, v4}, Landroid/util/SparseLongArray;->indexOfKey(I)I

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    if-gez v5, :cond_2

    .line 52
    .line 53
    iget-wide v5, p0, Li1/l;->a:J

    .line 54
    .line 55
    add-long/2addr v1, v5

    .line 56
    iput-wide v1, p0, Li1/l;->a:J

    .line 57
    .line 58
    invoke-virtual {v3, v4, v5, v6}, Landroid/util/SparseLongArray;->put(IJ)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getToolType(I)I

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    const/4 v0, 0x3

    .line 66
    if-ne p1, v0, :cond_2

    .line 67
    .line 68
    iget-object p0, p0, Li1/l;->c:Landroid/util/SparseBooleanArray;

    .line 69
    .line 70
    const/4 p1, 0x1

    .line 71
    invoke-virtual {p0, v4, p1}, Landroid/util/SparseBooleanArray;->put(IZ)V

    .line 72
    .line 73
    .line 74
    :cond_2
    :goto_0
    return-void
.end method

.method public final b(Landroid/view/MotionEvent;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPointerCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getToolType(I)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getSource()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    iget v1, p0, Li1/l;->f:I

    .line 19
    .line 20
    if-ne v0, v1, :cond_2

    .line 21
    .line 22
    iget v1, p0, Li1/l;->g:I

    .line 23
    .line 24
    if-eq p1, v1, :cond_1

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    :goto_0
    return-void

    .line 28
    :cond_2
    :goto_1
    iput v0, p0, Li1/l;->f:I

    .line 29
    .line 30
    iput p1, p0, Li1/l;->g:I

    .line 31
    .line 32
    iget-object p1, p0, Li1/l;->c:Landroid/util/SparseBooleanArray;

    .line 33
    .line 34
    invoke-virtual {p1}, Landroid/util/SparseBooleanArray;->clear()V

    .line 35
    .line 36
    .line 37
    iget-object p0, p0, Li1/l;->b:Landroid/util/SparseLongArray;

    .line 38
    .line 39
    invoke-virtual {p0}, Landroid/util/SparseLongArray;->clear()V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public final c(Landroid/view/MotionEvent;Landroidx/compose/ui/platform/a;)Li1/z;
    .locals 44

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
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    iget-object v4, v0, Li1/l;->c:Landroid/util/SparseBooleanArray;

    .line 12
    .line 13
    iget-object v5, v0, Li1/l;->b:Landroid/util/SparseLongArray;

    .line 14
    .line 15
    const/4 v6, 0x3

    .line 16
    if-eq v3, v6, :cond_13

    .line 17
    .line 18
    const/4 v7, 0x4

    .line 19
    if-eq v3, v7, :cond_13

    .line 20
    .line 21
    invoke-virtual/range {p0 .. p1}, Li1/l;->b(Landroid/view/MotionEvent;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual/range {p0 .. p1}, Li1/l;->a(Landroid/view/MotionEvent;)V

    .line 25
    .line 26
    .line 27
    const/4 v8, 0x1

    .line 28
    const/16 v9, 0xa

    .line 29
    .line 30
    const/16 v10, 0x9

    .line 31
    .line 32
    if-eq v3, v10, :cond_1

    .line 33
    .line 34
    const/4 v12, 0x7

    .line 35
    if-eq v3, v12, :cond_1

    .line 36
    .line 37
    if-ne v3, v9, :cond_0

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 v12, 0x0

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    :goto_0
    move v12, v8

    .line 43
    :goto_1
    const/16 v13, 0x8

    .line 44
    .line 45
    if-ne v3, v13, :cond_2

    .line 46
    .line 47
    move v14, v8

    .line 48
    goto :goto_2

    .line 49
    :cond_2
    const/4 v14, 0x0

    .line 50
    :goto_2
    if-eqz v12, :cond_3

    .line 51
    .line 52
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getActionIndex()I

    .line 53
    .line 54
    .line 55
    move-result v15

    .line 56
    invoke-virtual {v1, v15}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 57
    .line 58
    .line 59
    move-result v15

    .line 60
    invoke-virtual {v4, v15, v8}, Landroid/util/SparseBooleanArray;->put(IZ)V

    .line 61
    .line 62
    .line 63
    :cond_3
    if-eq v3, v8, :cond_5

    .line 64
    .line 65
    const/4 v15, 0x6

    .line 66
    if-eq v3, v15, :cond_4

    .line 67
    .line 68
    const/4 v3, -0x1

    .line 69
    goto :goto_3

    .line 70
    :cond_4
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getActionIndex()I

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    goto :goto_3

    .line 75
    :cond_5
    const/4 v3, 0x0

    .line 76
    :goto_3
    iget-object v15, v0, Li1/l;->d:Ljava/util/ArrayList;

    .line 77
    .line 78
    invoke-virtual {v15}, Ljava/util/ArrayList;->clear()V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getPointerCount()I

    .line 82
    .line 83
    .line 84
    move-result v11

    .line 85
    const/4 v10, 0x0

    .line 86
    :goto_4
    if-ge v10, v11, :cond_12

    .line 87
    .line 88
    if-nez v12, :cond_7

    .line 89
    .line 90
    if-eq v10, v3, :cond_7

    .line 91
    .line 92
    if-eqz v14, :cond_6

    .line 93
    .line 94
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getButtonState()I

    .line 95
    .line 96
    .line 97
    move-result v17

    .line 98
    if-eqz v17, :cond_7

    .line 99
    .line 100
    :cond_6
    move/from16 v27, v8

    .line 101
    .line 102
    goto :goto_5

    .line 103
    :cond_7
    const/16 v27, 0x0

    .line 104
    .line 105
    :goto_5
    invoke-virtual {v1, v10}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 106
    .line 107
    .line 108
    move-result v9

    .line 109
    invoke-virtual {v5, v9}, Landroid/util/SparseLongArray;->indexOfKey(I)I

    .line 110
    .line 111
    .line 112
    move-result v13

    .line 113
    if-ltz v13, :cond_8

    .line 114
    .line 115
    invoke-virtual {v5, v13}, Landroid/util/SparseLongArray;->valueAt(I)J

    .line 116
    .line 117
    .line 118
    move-result-wide v18

    .line 119
    move/from16 v36, v14

    .line 120
    .line 121
    goto :goto_6

    .line 122
    :cond_8
    iget-wide v7, v0, Li1/l;->a:J

    .line 123
    .line 124
    const-wide/16 v18, 0x1

    .line 125
    .line 126
    move/from16 v36, v14

    .line 127
    .line 128
    add-long v13, v7, v18

    .line 129
    .line 130
    iput-wide v13, v0, Li1/l;->a:J

    .line 131
    .line 132
    invoke-virtual {v5, v9, v7, v8}, Landroid/util/SparseLongArray;->put(IJ)V

    .line 133
    .line 134
    .line 135
    move-wide/from16 v18, v7

    .line 136
    .line 137
    :goto_6
    invoke-virtual {v1, v10}, Landroid/view/MotionEvent;->getPressure(I)F

    .line 138
    .line 139
    .line 140
    move-result v28

    .line 141
    invoke-virtual {v1, v10}, Landroid/view/MotionEvent;->getX(I)F

    .line 142
    .line 143
    .line 144
    move-result v7

    .line 145
    invoke-virtual {v1, v10}, Landroid/view/MotionEvent;->getY(I)F

    .line 146
    .line 147
    .line 148
    move-result v8

    .line 149
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 150
    .line 151
    .line 152
    move-result v7

    .line 153
    int-to-long v13, v7

    .line 154
    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 155
    .line 156
    .line 157
    move-result v7

    .line 158
    int-to-long v7, v7

    .line 159
    const/16 v9, 0x20

    .line 160
    .line 161
    shl-long/2addr v13, v9

    .line 162
    const-wide v21, 0xffffffffL

    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    and-long v7, v7, v21

    .line 168
    .line 169
    or-long/2addr v7, v13

    .line 170
    const/4 v13, 0x0

    .line 171
    invoke-static {v7, v8, v13, v6}, LU0/c;->a(JFI)J

    .line 172
    .line 173
    .line 174
    move-result-wide v34

    .line 175
    if-nez v10, :cond_9

    .line 176
    .line 177
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getRawX()F

    .line 178
    .line 179
    .line 180
    move-result v7

    .line 181
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getRawY()F

    .line 182
    .line 183
    .line 184
    move-result v8

    .line 185
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 186
    .line 187
    .line 188
    move-result v7

    .line 189
    move/from16 v23, v13

    .line 190
    .line 191
    int-to-long v13, v7

    .line 192
    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 193
    .line 194
    .line 195
    move-result v7

    .line 196
    int-to-long v7, v7

    .line 197
    shl-long/2addr v13, v9

    .line 198
    and-long v7, v7, v21

    .line 199
    .line 200
    or-long/2addr v7, v13

    .line 201
    invoke-virtual {v2, v7, v8}, Landroidx/compose/ui/platform/a;->M(J)J

    .line 202
    .line 203
    .line 204
    move-result-wide v13

    .line 205
    :goto_7
    move-wide/from16 v25, v13

    .line 206
    .line 207
    goto :goto_8

    .line 208
    :cond_9
    move/from16 v23, v13

    .line 209
    .line 210
    invoke-virtual {v1, v10}, Landroid/view/MotionEvent;->getRawX(I)F

    .line 211
    .line 212
    .line 213
    move-result v7

    .line 214
    invoke-virtual {v1, v10}, Landroid/view/MotionEvent;->getRawY(I)F

    .line 215
    .line 216
    .line 217
    move-result v8

    .line 218
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 219
    .line 220
    .line 221
    move-result v7

    .line 222
    int-to-long v13, v7

    .line 223
    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 224
    .line 225
    .line 226
    move-result v7

    .line 227
    int-to-long v7, v7

    .line 228
    shl-long/2addr v13, v9

    .line 229
    and-long v7, v7, v21

    .line 230
    .line 231
    or-long/2addr v7, v13

    .line 232
    invoke-virtual {v2, v7, v8}, Landroidx/compose/ui/platform/a;->M(J)J

    .line 233
    .line 234
    .line 235
    move-result-wide v13

    .line 236
    goto :goto_7

    .line 237
    :goto_8
    invoke-virtual {v1, v10}, Landroid/view/MotionEvent;->getToolType(I)I

    .line 238
    .line 239
    .line 240
    move-result v13

    .line 241
    if-eqz v13, :cond_e

    .line 242
    .line 243
    const/4 v14, 0x1

    .line 244
    if-eq v13, v14, :cond_d

    .line 245
    .line 246
    move/from16 v24, v9

    .line 247
    .line 248
    const/4 v9, 0x2

    .line 249
    if-eq v13, v9, :cond_c

    .line 250
    .line 251
    if-eq v13, v6, :cond_b

    .line 252
    .line 253
    const/4 v6, 0x4

    .line 254
    if-eq v13, v6, :cond_a

    .line 255
    .line 256
    :goto_9
    const/16 v29, 0x0

    .line 257
    .line 258
    goto :goto_a

    .line 259
    :cond_a
    move/from16 v29, v6

    .line 260
    .line 261
    goto :goto_a

    .line 262
    :cond_b
    const/4 v6, 0x4

    .line 263
    move/from16 v29, v9

    .line 264
    .line 265
    goto :goto_a

    .line 266
    :cond_c
    const/4 v6, 0x4

    .line 267
    const/16 v29, 0x3

    .line 268
    .line 269
    goto :goto_a

    .line 270
    :cond_d
    move/from16 v24, v9

    .line 271
    .line 272
    const/4 v6, 0x4

    .line 273
    move/from16 v29, v14

    .line 274
    .line 275
    goto :goto_a

    .line 276
    :cond_e
    move/from16 v24, v9

    .line 277
    .line 278
    const/4 v6, 0x4

    .line 279
    const/4 v14, 0x1

    .line 280
    goto :goto_9

    .line 281
    :goto_a
    new-instance v9, Ljava/util/ArrayList;

    .line 282
    .line 283
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getHistorySize()I

    .line 284
    .line 285
    .line 286
    move-result v13

    .line 287
    invoke-direct {v9, v13}, Ljava/util/ArrayList;-><init>(I)V

    .line 288
    .line 289
    .line 290
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getHistorySize()I

    .line 291
    .line 292
    .line 293
    move-result v13

    .line 294
    const/4 v6, 0x0

    .line 295
    :goto_b
    if-ge v6, v13, :cond_10

    .line 296
    .line 297
    invoke-virtual {v1, v10, v6}, Landroid/view/MotionEvent;->getHistoricalX(II)F

    .line 298
    .line 299
    .line 300
    move-result v20

    .line 301
    invoke-virtual {v1, v10, v6}, Landroid/view/MotionEvent;->getHistoricalY(II)F

    .line 302
    .line 303
    .line 304
    move-result v30

    .line 305
    invoke-static/range {v20 .. v20}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 306
    .line 307
    .line 308
    move-result v31

    .line 309
    const v32, 0x7fffffff

    .line 310
    .line 311
    .line 312
    and-int v14, v31, v32

    .line 313
    .line 314
    const/high16 v0, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 315
    .line 316
    if-ge v14, v0, :cond_f

    .line 317
    .line 318
    invoke-static/range {v30 .. v30}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 319
    .line 320
    .line 321
    move-result v14

    .line 322
    and-int v14, v14, v32

    .line 323
    .line 324
    if-ge v14, v0, :cond_f

    .line 325
    .line 326
    invoke-static/range {v20 .. v20}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 327
    .line 328
    .line 329
    move-result v0

    .line 330
    move v14, v3

    .line 331
    int-to-long v2, v0

    .line 332
    invoke-static/range {v30 .. v30}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 333
    .line 334
    .line 335
    move-result v0

    .line 336
    move-wide/from16 v30, v2

    .line 337
    .line 338
    int-to-long v2, v0

    .line 339
    shl-long v30, v30, v24

    .line 340
    .line 341
    and-long v2, v2, v21

    .line 342
    .line 343
    or-long v40, v30, v2

    .line 344
    .line 345
    new-instance v37, Li1/e;

    .line 346
    .line 347
    invoke-virtual {v1, v6}, Landroid/view/MotionEvent;->getHistoricalEventTime(I)J

    .line 348
    .line 349
    .line 350
    move-result-wide v38

    .line 351
    move-wide/from16 v42, v40

    .line 352
    .line 353
    invoke-direct/range {v37 .. v43}, Li1/e;-><init>(JJJ)V

    .line 354
    .line 355
    .line 356
    move-object/from16 v0, v37

    .line 357
    .line 358
    invoke-virtual {v9, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 359
    .line 360
    .line 361
    goto :goto_c

    .line 362
    :cond_f
    move v14, v3

    .line 363
    :goto_c
    add-int/lit8 v6, v6, 0x1

    .line 364
    .line 365
    move-object/from16 v0, p0

    .line 366
    .line 367
    move-object/from16 v2, p2

    .line 368
    .line 369
    move v3, v14

    .line 370
    const/4 v14, 0x1

    .line 371
    goto :goto_b

    .line 372
    :cond_10
    move v14, v3

    .line 373
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 374
    .line 375
    .line 376
    move-result v0

    .line 377
    const/16 v2, 0x8

    .line 378
    .line 379
    if-ne v0, v2, :cond_11

    .line 380
    .line 381
    const/16 v0, 0xa

    .line 382
    .line 383
    invoke-virtual {v1, v0}, Landroid/view/MotionEvent;->getAxisValue(I)F

    .line 384
    .line 385
    .line 386
    move-result v3

    .line 387
    const/16 v6, 0x9

    .line 388
    .line 389
    invoke-virtual {v1, v6}, Landroid/view/MotionEvent;->getAxisValue(I)F

    .line 390
    .line 391
    .line 392
    move-result v13

    .line 393
    neg-float v13, v13

    .line 394
    add-float v13, v13, v23

    .line 395
    .line 396
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 397
    .line 398
    .line 399
    move-result v3

    .line 400
    int-to-long v2, v3

    .line 401
    invoke-static {v13}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 402
    .line 403
    .line 404
    move-result v13

    .line 405
    move-wide/from16 v16, v7

    .line 406
    .line 407
    int-to-long v6, v13

    .line 408
    shl-long v2, v2, v24

    .line 409
    .line 410
    and-long v6, v6, v21

    .line 411
    .line 412
    or-long/2addr v2, v6

    .line 413
    :goto_d
    move-wide/from16 v32, v2

    .line 414
    .line 415
    goto :goto_e

    .line 416
    :cond_11
    move-wide/from16 v16, v7

    .line 417
    .line 418
    const/16 v0, 0xa

    .line 419
    .line 420
    const-wide/16 v2, 0x0

    .line 421
    .line 422
    goto :goto_d

    .line 423
    :goto_e
    invoke-virtual {v1, v10}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 424
    .line 425
    .line 426
    move-result v2

    .line 427
    const/4 v3, 0x0

    .line 428
    invoke-virtual {v4, v2, v3}, Landroid/util/SparseBooleanArray;->get(IZ)Z

    .line 429
    .line 430
    .line 431
    move-result v30

    .line 432
    move-wide/from16 v19, v18

    .line 433
    .line 434
    new-instance v18, Li1/A;

    .line 435
    .line 436
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getEventTime()J

    .line 437
    .line 438
    .line 439
    move-result-wide v21

    .line 440
    move-object/from16 v31, v9

    .line 441
    .line 442
    move-wide/from16 v23, v16

    .line 443
    .line 444
    invoke-direct/range {v18 .. v35}, Li1/A;-><init>(JJJJZFIZLjava/util/ArrayList;JJ)V

    .line 445
    .line 446
    .line 447
    move-object/from16 v2, v18

    .line 448
    .line 449
    invoke-virtual {v15, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 450
    .line 451
    .line 452
    add-int/lit8 v10, v10, 0x1

    .line 453
    .line 454
    const/4 v6, 0x3

    .line 455
    const/4 v7, 0x4

    .line 456
    const/4 v8, 0x1

    .line 457
    const/16 v13, 0x8

    .line 458
    .line 459
    move-object/from16 v2, p2

    .line 460
    .line 461
    move v9, v0

    .line 462
    move v3, v14

    .line 463
    move/from16 v14, v36

    .line 464
    .line 465
    move-object/from16 v0, p0

    .line 466
    .line 467
    goto/16 :goto_4

    .line 468
    .line 469
    :cond_12
    invoke-virtual/range {p0 .. p1}, Li1/l;->d(Landroid/view/MotionEvent;)V

    .line 470
    .line 471
    .line 472
    new-instance v0, Li1/z;

    .line 473
    .line 474
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getEventTime()J

    .line 475
    .line 476
    .line 477
    invoke-direct {v0, v15, v1}, Li1/z;-><init>(Ljava/util/ArrayList;Landroid/view/MotionEvent;)V

    .line 478
    .line 479
    .line 480
    return-object v0

    .line 481
    :cond_13
    invoke-virtual {v5}, Landroid/util/SparseLongArray;->clear()V

    .line 482
    .line 483
    .line 484
    invoke-virtual {v4}, Landroid/util/SparseBooleanArray;->clear()V

    .line 485
    .line 486
    .line 487
    const/4 v0, 0x0

    .line 488
    return-object v0
.end method

.method public final d(Landroid/view/MotionEvent;)V
    .locals 7

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    iget-object v2, p0, Li1/l;->c:Landroid/util/SparseBooleanArray;

    .line 7
    .line 8
    const/4 v3, 0x1

    .line 9
    iget-object p0, p0, Li1/l;->b:Landroid/util/SparseLongArray;

    .line 10
    .line 11
    if-eq v0, v3, :cond_0

    .line 12
    .line 13
    const/4 v4, 0x6

    .line 14
    if-eq v0, v4, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    invoke-virtual {v2, v0, v1}, Landroid/util/SparseBooleanArray;->get(IZ)Z

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    if-nez v4, :cond_1

    .line 30
    .line 31
    invoke-virtual {p0, v0}, Landroid/util/SparseLongArray;->delete(I)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v2, v0}, Landroid/util/SparseBooleanArray;->delete(I)V

    .line 35
    .line 36
    .line 37
    :cond_1
    :goto_0
    invoke-virtual {p0}, Landroid/util/SparseLongArray;->size()I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPointerCount()I

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    if-le v0, v4, :cond_4

    .line 46
    .line 47
    invoke-virtual {p0}, Landroid/util/SparseLongArray;->size()I

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    sub-int/2addr v0, v3

    .line 52
    :goto_1
    const/4 v3, -0x1

    .line 53
    if-ge v3, v0, :cond_4

    .line 54
    .line 55
    invoke-virtual {p0, v0}, Landroid/util/SparseLongArray;->keyAt(I)I

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPointerCount()I

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    move v5, v1

    .line 64
    :goto_2
    if-ge v5, v4, :cond_3

    .line 65
    .line 66
    invoke-virtual {p1, v5}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 67
    .line 68
    .line 69
    move-result v6

    .line 70
    if-ne v6, v3, :cond_2

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_2
    add-int/lit8 v5, v5, 0x1

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_3
    invoke-virtual {p0, v0}, Landroid/util/SparseLongArray;->removeAt(I)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v2, v3}, Landroid/util/SparseBooleanArray;->delete(I)V

    .line 80
    .line 81
    .line 82
    :goto_3
    add-int/lit8 v0, v0, -0x1

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_4
    return-void
.end method
