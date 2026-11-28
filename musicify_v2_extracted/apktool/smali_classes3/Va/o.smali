.class public final synthetic LVa/o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:F

.field public final synthetic c:LV0/v;

.field public final synthetic d:J

.field public final synthetic e:LTa/f;

.field public final synthetic f:LTa/m0;

.field public final synthetic g:LTa/f;

.field public final synthetic h:LTa/f;

.field public final synthetic j:Lkotlin/Pair;

.field public final synthetic k:LTa/f;

.field public final synthetic l:LTa/f;


# direct methods
.method public synthetic constructor <init>(FFLV0/v;JLTa/f;LTa/m0;LTa/f;LTa/f;Lkotlin/Pair;LTa/f;LTa/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LVa/o;->a:F

    .line 5
    .line 6
    iput p2, p0, LVa/o;->b:F

    .line 7
    .line 8
    iput-object p3, p0, LVa/o;->c:LV0/v;

    .line 9
    .line 10
    iput-wide p4, p0, LVa/o;->d:J

    .line 11
    .line 12
    iput-object p6, p0, LVa/o;->e:LTa/f;

    .line 13
    .line 14
    iput-object p7, p0, LVa/o;->f:LTa/m0;

    .line 15
    .line 16
    iput-object p8, p0, LVa/o;->g:LTa/f;

    .line 17
    .line 18
    iput-object p9, p0, LVa/o;->h:LTa/f;

    .line 19
    .line 20
    iput-object p10, p0, LVa/o;->j:Lkotlin/Pair;

    .line 21
    .line 22
    iput-object p11, p0, LVa/o;->k:LTa/f;

    .line 23
    .line 24
    iput-object p12, p0, LVa/o;->l:LTa/f;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LVa/o;->f:LTa/m0;

    .line 4
    .line 5
    iget-object v2, v0, LVa/o;->g:LTa/f;

    .line 6
    .line 7
    iget-object v3, v0, LVa/o;->h:LTa/f;

    .line 8
    .line 9
    iget-object v4, v0, LVa/o;->j:Lkotlin/Pair;

    .line 10
    .line 11
    iget-object v5, v0, LVa/o;->k:LTa/f;

    .line 12
    .line 13
    iget-object v6, v0, LVa/o;->l:LTa/f;

    .line 14
    .line 15
    move-object/from16 v7, p1

    .line 16
    .line 17
    check-cast v7, LX0/c;

    .line 18
    .line 19
    const-string v8, "$this$drawWithContent"

    .line 20
    .line 21
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {v7}, LX0/e;->c()J

    .line 25
    .line 26
    .line 27
    move-result-wide v8

    .line 28
    const/16 v10, 0x20

    .line 29
    .line 30
    shr-long/2addr v8, v10

    .line 31
    long-to-int v8, v8

    .line 32
    invoke-static {v8}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 33
    .line 34
    .line 35
    move-result v8

    .line 36
    const/4 v9, 0x2

    .line 37
    int-to-float v9, v9

    .line 38
    div-float/2addr v8, v9

    .line 39
    iget v11, v0, LVa/o;->a:F

    .line 40
    .line 41
    sub-float/2addr v8, v11

    .line 42
    invoke-interface {v7}, LX0/e;->c()J

    .line 43
    .line 44
    .line 45
    move-result-wide v11

    .line 46
    const-wide v13, 0xffffffffL

    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    and-long/2addr v11, v13

    .line 52
    long-to-int v11, v11

    .line 53
    invoke-static {v11}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 54
    .line 55
    .line 56
    move-result v11

    .line 57
    div-float/2addr v11, v9

    .line 58
    iget v9, v0, LVa/o;->b:F

    .line 59
    .line 60
    sub-float/2addr v11, v9

    .line 61
    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 62
    .line 63
    .line 64
    move-result v8

    .line 65
    int-to-long v8, v8

    .line 66
    invoke-static {v11}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 67
    .line 68
    .line 69
    move-result v11

    .line 70
    int-to-long v11, v11

    .line 71
    shl-long/2addr v8, v10

    .line 72
    and-long v10, v11, v13

    .line 73
    .line 74
    or-long v11, v8, v10

    .line 75
    .line 76
    sget-object v13, LX0/i;->a:LX0/i;

    .line 77
    .line 78
    iget-object v8, v0, LVa/o;->c:LV0/v;

    .line 79
    .line 80
    move-wide v9, v11

    .line 81
    iget-wide v11, v0, LVa/o;->d:J

    .line 82
    .line 83
    invoke-interface/range {v7 .. v13}, LX0/e;->D0(LV0/v;JJLX0/f;)V

    .line 84
    .line 85
    .line 86
    move-wide/from16 v24, v11

    .line 87
    .line 88
    move-wide v11, v9

    .line 89
    move-wide/from16 v8, v24

    .line 90
    .line 91
    const/4 v10, 0x1

    .line 92
    int-to-float v10, v10

    .line 93
    iget-object v0, v0, LVa/o;->e:LTa/f;

    .line 94
    .line 95
    iget-object v13, v0, LTa/f;->b:LTa/b;

    .line 96
    .line 97
    invoke-virtual {v13}, LTa/b;->b()Lkotlin/Pair;

    .line 98
    .line 99
    .line 100
    move-result-object v13

    .line 101
    invoke-virtual {v13}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v13

    .line 105
    check-cast v13, Ljava/lang/Number;

    .line 106
    .line 107
    invoke-virtual {v13}, Ljava/lang/Number;->floatValue()F

    .line 108
    .line 109
    .line 110
    move-result v13

    .line 111
    div-float v13, v10, v13

    .line 112
    .line 113
    iget-object v0, v0, LTa/f;->b:LTa/b;

    .line 114
    .line 115
    invoke-virtual {v0}, LTa/b;->b()Lkotlin/Pair;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-virtual {v0}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    check-cast v0, Ljava/lang/Number;

    .line 124
    .line 125
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    div-float/2addr v10, v0

    .line 130
    invoke-interface {v7}, LX0/e;->t()J

    .line 131
    .line 132
    .line 133
    move-result-wide v14

    .line 134
    move-object v0, v6

    .line 135
    invoke-interface {v7}, LX0/e;->E1()LX0/a$b;

    .line 136
    .line 137
    .line 138
    move-result-object v6

    .line 139
    move-object/from16 v18, v2

    .line 140
    .line 141
    move-object/from16 v19, v3

    .line 142
    .line 143
    invoke-virtual {v6}, LX0/a$b;->d()J

    .line 144
    .line 145
    .line 146
    move-result-wide v2

    .line 147
    invoke-virtual {v6}, LX0/a$b;->a()LV0/x;

    .line 148
    .line 149
    .line 150
    move-result-object v16

    .line 151
    invoke-interface/range {v16 .. v16}, LV0/x;->save()V

    .line 152
    .line 153
    .line 154
    move-object/from16 p0, v0

    .line 155
    .line 156
    :try_start_0
    iget-object v0, v6, LX0/a$b;->a:LX0/b;

    .line 157
    .line 158
    invoke-virtual {v0, v13, v10, v14, v15}, LX0/b;->b(FFJ)V

    .line 159
    .line 160
    .line 161
    sget-wide v13, LV0/y;->f:J

    .line 162
    .line 163
    const v0, 0x3f333333    # 0.7f

    .line 164
    .line 165
    .line 166
    invoke-static {v13, v14, v0}, LV0/y;->b(JF)J

    .line 167
    .line 168
    .line 169
    move-result-wide v13

    .line 170
    new-instance v15, LAa/i;

    .line 171
    .line 172
    const/4 v0, 0x2

    .line 173
    invoke-direct {v15, v4, v0, v5}, LAa/i;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 174
    .line 175
    .line 176
    new-instance v0, LU0/f;

    .line 177
    .line 178
    invoke-direct {v0, v8, v9}, LU0/f;-><init>(J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 179
    .line 180
    .line 181
    move-wide/from16 v16, v8

    .line 182
    .line 183
    move-wide v8, v13

    .line 184
    const/4 v13, 0x1

    .line 185
    const/4 v14, 0x0

    .line 186
    move-wide/from16 v20, v16

    .line 187
    .line 188
    const/16 v17, 0x262

    .line 189
    .line 190
    const/high16 v10, 0x43b40000    # 360.0f

    .line 191
    .line 192
    move-object/from16 v16, v0

    .line 193
    .line 194
    move-wide/from16 v22, v2

    .line 195
    .line 196
    move-wide/from16 v2, v20

    .line 197
    .line 198
    :try_start_1
    invoke-static/range {v7 .. v17}, LTa/a0;->b(LX0/c;JFJZLX0/f;Loi/l;LU0/f;I)V

    .line 199
    .line 200
    .line 201
    iget-wide v8, v1, LTa/m0;->m:J

    .line 202
    .line 203
    move-object/from16 v0, v18

    .line 204
    .line 205
    iget-object v5, v0, LTa/f;->d:LTa/b;

    .line 206
    .line 207
    invoke-virtual {v5}, LTa/b;->b()Lkotlin/Pair;

    .line 208
    .line 209
    .line 210
    move-result-object v5

    .line 211
    invoke-virtual {v5}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v5

    .line 215
    check-cast v5, Ljava/lang/Number;

    .line 216
    .line 217
    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    .line 218
    .line 219
    .line 220
    move-result v5

    .line 221
    invoke-static {v8, v9, v5}, LV0/y;->b(JF)J

    .line 222
    .line 223
    .line 224
    move-result-wide v8

    .line 225
    new-instance v15, LV/F;

    .line 226
    .line 227
    const/4 v5, 0x1

    .line 228
    invoke-direct {v15, v4, v5, v0}, LV/F;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 229
    .line 230
    .line 231
    new-instance v0, LU0/f;

    .line 232
    .line 233
    invoke-direct {v0, v2, v3}, LU0/f;-><init>(J)V

    .line 234
    .line 235
    .line 236
    const/4 v13, 0x1

    .line 237
    const/4 v14, 0x0

    .line 238
    const/16 v17, 0x262

    .line 239
    .line 240
    const/high16 v10, 0x43b40000    # 360.0f

    .line 241
    .line 242
    move-object/from16 v16, v0

    .line 243
    .line 244
    invoke-static/range {v7 .. v17}, LTa/a0;->b(LX0/c;JFJZLX0/f;Loi/l;LU0/f;I)V

    .line 245
    .line 246
    .line 247
    iget-wide v8, v1, LTa/m0;->n:J

    .line 248
    .line 249
    move-object/from16 v0, v19

    .line 250
    .line 251
    iget-object v5, v0, LTa/f;->d:LTa/b;

    .line 252
    .line 253
    invoke-virtual {v5}, LTa/b;->b()Lkotlin/Pair;

    .line 254
    .line 255
    .line 256
    move-result-object v5

    .line 257
    invoke-virtual {v5}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    move-result-object v5

    .line 261
    check-cast v5, Ljava/lang/Number;

    .line 262
    .line 263
    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    .line 264
    .line 265
    .line 266
    move-result v5

    .line 267
    invoke-static {v8, v9, v5}, LV0/y;->b(JF)J

    .line 268
    .line 269
    .line 270
    move-result-wide v8

    .line 271
    new-instance v15, LSa/P;

    .line 272
    .line 273
    const/4 v5, 0x1

    .line 274
    invoke-direct {v15, v4, v5, v0}, LSa/P;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 275
    .line 276
    .line 277
    new-instance v0, LU0/f;

    .line 278
    .line 279
    invoke-direct {v0, v2, v3}, LU0/f;-><init>(J)V

    .line 280
    .line 281
    .line 282
    const/4 v13, 0x1

    .line 283
    const/4 v14, 0x0

    .line 284
    const/16 v17, 0x262

    .line 285
    .line 286
    const/high16 v10, 0x43b40000    # 360.0f

    .line 287
    .line 288
    move-object/from16 v16, v0

    .line 289
    .line 290
    invoke-static/range {v7 .. v17}, LTa/a0;->b(LX0/c;JFJZLX0/f;Loi/l;LU0/f;I)V

    .line 291
    .line 292
    .line 293
    iget-wide v8, v1, LTa/m0;->g:J

    .line 294
    .line 295
    new-instance v15, LAa/l;

    .line 296
    .line 297
    const/4 v0, 0x1

    .line 298
    move-object/from16 v1, p0

    .line 299
    .line 300
    invoke-direct {v15, v4, v0, v1}, LAa/l;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 301
    .line 302
    .line 303
    new-instance v0, LU0/f;

    .line 304
    .line 305
    invoke-direct {v0, v2, v3}, LU0/f;-><init>(J)V

    .line 306
    .line 307
    .line 308
    const/4 v13, 0x1

    .line 309
    const/4 v14, 0x0

    .line 310
    const/16 v17, 0x262

    .line 311
    .line 312
    const/high16 v10, 0x43b40000    # 360.0f

    .line 313
    .line 314
    move-object/from16 v16, v0

    .line 315
    .line 316
    invoke-static/range {v7 .. v17}, LTa/a0;->b(LX0/c;JFJZLX0/f;Loi/l;LU0/f;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 317
    .line 318
    .line 319
    move-wide/from16 v1, v22

    .line 320
    .line 321
    invoke-static {v6, v1, v2}, LH/a;->i(LX0/a$b;J)V

    .line 322
    .line 323
    .line 324
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 325
    .line 326
    return-object v0

    .line 327
    :catchall_0
    move-exception v0

    .line 328
    move-wide/from16 v1, v22

    .line 329
    .line 330
    goto :goto_0

    .line 331
    :catchall_1
    move-exception v0

    .line 332
    move-wide v1, v2

    .line 333
    :goto_0
    invoke-static {v6, v1, v2}, LH/a;->i(LX0/a$b;J)V

    .line 334
    .line 335
    .line 336
    throw v0
.end method
