.class public final synthetic LUa/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic H:Lkotlin/Pair;

.field public final synthetic L:Lkotlin/Pair;

.field public final synthetic a:LTa/m0;

.field public final synthetic b:LUa/A;

.field public final synthetic c:LI/c;

.field public final synthetic d:J

.field public final synthetic e:Lkotlin/Pair;

.field public final synthetic f:Lkotlin/Pair;

.field public final synthetic g:Lkotlin/Pair;

.field public final synthetic h:Lkotlin/Pair;

.field public final synthetic j:Lkotlin/Pair;

.field public final synthetic k:Lkotlin/Pair;

.field public final synthetic l:Lkotlin/Pair;

.field public final synthetic x:Lkotlin/Pair;

.field public final synthetic y:Lkotlin/Pair;


# direct methods
.method public synthetic constructor <init>(LTa/m0;LUa/A;LI/c;JLkotlin/Pair;Lkotlin/Pair;Lkotlin/Pair;Lkotlin/Pair;Lkotlin/Pair;Lkotlin/Pair;Lkotlin/Pair;Lkotlin/Pair;Lkotlin/Pair;Lkotlin/Pair;Lkotlin/Pair;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LUa/r;->a:LTa/m0;

    .line 5
    .line 6
    iput-object p2, p0, LUa/r;->b:LUa/A;

    .line 7
    .line 8
    iput-object p3, p0, LUa/r;->c:LI/c;

    .line 9
    .line 10
    iput-wide p4, p0, LUa/r;->d:J

    .line 11
    .line 12
    iput-object p6, p0, LUa/r;->e:Lkotlin/Pair;

    .line 13
    .line 14
    iput-object p7, p0, LUa/r;->f:Lkotlin/Pair;

    .line 15
    .line 16
    iput-object p8, p0, LUa/r;->g:Lkotlin/Pair;

    .line 17
    .line 18
    iput-object p9, p0, LUa/r;->h:Lkotlin/Pair;

    .line 19
    .line 20
    iput-object p10, p0, LUa/r;->j:Lkotlin/Pair;

    .line 21
    .line 22
    iput-object p11, p0, LUa/r;->k:Lkotlin/Pair;

    .line 23
    .line 24
    iput-object p12, p0, LUa/r;->l:Lkotlin/Pair;

    .line 25
    .line 26
    iput-object p13, p0, LUa/r;->x:Lkotlin/Pair;

    .line 27
    .line 28
    iput-object p14, p0, LUa/r;->y:Lkotlin/Pair;

    .line 29
    .line 30
    iput-object p15, p0, LUa/r;->H:Lkotlin/Pair;

    .line 31
    .line 32
    move-object/from16 p1, p16

    .line 33
    .line 34
    iput-object p1, p0, LUa/r;->L:Lkotlin/Pair;

    .line 35
    .line 36
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LX0/c;

    .line 6
    .line 7
    const-string v2, "$this$onDrawWithContent"

    .line 8
    .line 9
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object v12, v0, LUa/r;->a:LTa/m0;

    .line 13
    .line 14
    iget-wide v2, v12, LTa/m0;->g:J

    .line 15
    .line 16
    new-instance v9, LUa/f;

    .line 17
    .line 18
    iget-object v4, v0, LUa/r;->e:Lkotlin/Pair;

    .line 19
    .line 20
    iget-object v13, v0, LUa/r;->c:LI/c;

    .line 21
    .line 22
    iget-wide v14, v0, LUa/r;->d:J

    .line 23
    .line 24
    invoke-direct {v9, v13, v14, v15, v4}, LUa/f;-><init>(LI/c;JLkotlin/Pair;)V

    .line 25
    .line 26
    .line 27
    const/4 v8, 0x0

    .line 28
    const/4 v10, 0x0

    .line 29
    const/4 v4, 0x0

    .line 30
    const-wide/16 v5, 0x0

    .line 31
    .line 32
    const/4 v7, 0x1

    .line 33
    const/16 v11, 0x36e

    .line 34
    .line 35
    invoke-static/range {v1 .. v11}, LTa/a0;->b(LX0/c;JFJZLX0/f;Loi/l;LU0/f;I)V

    .line 36
    .line 37
    .line 38
    iget-wide v2, v12, LTa/m0;->h:J

    .line 39
    .line 40
    const v4, 0x3f4ccccd    # 0.8f

    .line 41
    .line 42
    .line 43
    invoke-static {v2, v3, v4}, LV0/y;->b(JF)J

    .line 44
    .line 45
    .line 46
    move-result-wide v2

    .line 47
    new-instance v9, LUa/s;

    .line 48
    .line 49
    iget-object v5, v0, LUa/r;->f:Lkotlin/Pair;

    .line 50
    .line 51
    invoke-direct {v9, v13, v14, v15, v5}, LUa/s;-><init>(LI/c;JLkotlin/Pair;)V

    .line 52
    .line 53
    .line 54
    const/4 v8, 0x0

    .line 55
    const/4 v10, 0x0

    .line 56
    move v5, v4

    .line 57
    const/4 v4, 0x0

    .line 58
    move v7, v5

    .line 59
    const-wide/16 v5, 0x0

    .line 60
    .line 61
    move v11, v7

    .line 62
    const/4 v7, 0x1

    .line 63
    move/from16 v16, v11

    .line 64
    .line 65
    const/16 v11, 0x36e

    .line 66
    .line 67
    move-object/from16 p1, v13

    .line 68
    .line 69
    move/from16 v13, v16

    .line 70
    .line 71
    invoke-static/range {v1 .. v11}, LTa/a0;->b(LX0/c;JFJZLX0/f;Loi/l;LU0/f;I)V

    .line 72
    .line 73
    .line 74
    iget-wide v2, v12, LTa/m0;->k:J

    .line 75
    .line 76
    move-wide v4, v2

    .line 77
    invoke-static {v4, v5, v13}, LV0/y;->b(JF)J

    .line 78
    .line 79
    .line 80
    move-result-wide v2

    .line 81
    iget-object v6, v0, LUa/r;->b:LUa/A;

    .line 82
    .line 83
    iget-object v8, v6, LUa/A;->a:LX0/j;

    .line 84
    .line 85
    new-instance v9, LUa/t;

    .line 86
    .line 87
    iget-object v7, v0, LUa/r;->g:Lkotlin/Pair;

    .line 88
    .line 89
    move-object/from16 v10, p1

    .line 90
    .line 91
    invoke-direct {v9, v10, v14, v15, v7}, LUa/t;-><init>(LI/c;JLkotlin/Pair;)V

    .line 92
    .line 93
    .line 94
    const/4 v7, 0x0

    .line 95
    move-object v11, v10

    .line 96
    const/4 v10, 0x0

    .line 97
    move-wide/from16 v16, v4

    .line 98
    .line 99
    const/high16 v4, 0x43340000    # 180.0f

    .line 100
    .line 101
    move-object/from16 v18, v6

    .line 102
    .line 103
    const-wide/16 v5, 0x0

    .line 104
    .line 105
    move-object/from16 v19, v11

    .line 106
    .line 107
    const/16 v11, 0x34a

    .line 108
    .line 109
    move-wide/from16 v21, v16

    .line 110
    .line 111
    move-object/from16 v23, v18

    .line 112
    .line 113
    move-object/from16 v20, v19

    .line 114
    .line 115
    invoke-static/range {v1 .. v11}, LTa/a0;->b(LX0/c;JFJZLX0/f;Loi/l;LU0/f;I)V

    .line 116
    .line 117
    .line 118
    iget-wide v2, v12, LTa/m0;->n:J

    .line 119
    .line 120
    invoke-static {v2, v3, v13}, LV0/y;->b(JF)J

    .line 121
    .line 122
    .line 123
    move-result-wide v2

    .line 124
    new-instance v9, LUa/u;

    .line 125
    .line 126
    iget-object v4, v0, LUa/r;->h:Lkotlin/Pair;

    .line 127
    .line 128
    move-object/from16 v5, v20

    .line 129
    .line 130
    invoke-direct {v9, v5, v14, v15, v4}, LUa/u;-><init>(LI/c;JLkotlin/Pair;)V

    .line 131
    .line 132
    .line 133
    move-object/from16 v4, v23

    .line 134
    .line 135
    iget-object v8, v4, LUa/A;->b:LX0/j;

    .line 136
    .line 137
    const/4 v10, 0x0

    .line 138
    move-object/from16 v18, v4

    .line 139
    .line 140
    const/high16 v4, 0x43340000    # 180.0f

    .line 141
    .line 142
    move-object/from16 v19, v5

    .line 143
    .line 144
    const-wide/16 v5, 0x0

    .line 145
    .line 146
    const/4 v7, 0x0

    .line 147
    const/16 v11, 0x34a

    .line 148
    .line 149
    move-object/from16 v25, v18

    .line 150
    .line 151
    move-object/from16 v24, v19

    .line 152
    .line 153
    invoke-static/range {v1 .. v11}, LTa/a0;->b(LX0/c;JFJZLX0/f;Loi/l;LU0/f;I)V

    .line 154
    .line 155
    .line 156
    move-wide/from16 v4, v21

    .line 157
    .line 158
    invoke-static {v4, v5, v13}, LV0/y;->b(JF)J

    .line 159
    .line 160
    .line 161
    move-result-wide v2

    .line 162
    new-instance v9, LUa/v;

    .line 163
    .line 164
    iget-object v4, v0, LUa/r;->j:Lkotlin/Pair;

    .line 165
    .line 166
    move-object/from16 v5, v24

    .line 167
    .line 168
    invoke-direct {v9, v5, v14, v15, v4}, LUa/v;-><init>(LI/c;JLkotlin/Pair;)V

    .line 169
    .line 170
    .line 171
    move-object/from16 v4, v25

    .line 172
    .line 173
    iget-object v8, v4, LUa/A;->c:LX0/j;

    .line 174
    .line 175
    const/4 v10, 0x0

    .line 176
    move-object/from16 v18, v4

    .line 177
    .line 178
    const/high16 v4, 0x43340000    # 180.0f

    .line 179
    .line 180
    move-object/from16 v19, v5

    .line 181
    .line 182
    const-wide/16 v5, 0x0

    .line 183
    .line 184
    const/4 v7, 0x0

    .line 185
    const/16 v11, 0x34a

    .line 186
    .line 187
    move-object/from16 v27, v18

    .line 188
    .line 189
    move-object/from16 v26, v19

    .line 190
    .line 191
    invoke-static/range {v1 .. v11}, LTa/a0;->b(LX0/c;JFJZLX0/f;Loi/l;LU0/f;I)V

    .line 192
    .line 193
    .line 194
    iget-wide v2, v12, LTa/m0;->f:J

    .line 195
    .line 196
    invoke-static {v2, v3, v13}, LV0/y;->b(JF)J

    .line 197
    .line 198
    .line 199
    move-result-wide v2

    .line 200
    new-instance v9, LUa/w;

    .line 201
    .line 202
    iget-object v4, v0, LUa/r;->k:Lkotlin/Pair;

    .line 203
    .line 204
    move-object/from16 v13, v26

    .line 205
    .line 206
    invoke-direct {v9, v13, v14, v15, v4}, LUa/w;-><init>(LI/c;JLkotlin/Pair;)V

    .line 207
    .line 208
    .line 209
    move-object/from16 v4, v27

    .line 210
    .line 211
    iget-object v8, v4, LUa/A;->d:LX0/j;

    .line 212
    .line 213
    const/4 v10, 0x0

    .line 214
    move-object/from16 v18, v4

    .line 215
    .line 216
    const/high16 v4, 0x43340000    # 180.0f

    .line 217
    .line 218
    const-wide/16 v5, 0x0

    .line 219
    .line 220
    const/4 v7, 0x0

    .line 221
    const/16 v11, 0x34a

    .line 222
    .line 223
    move-object/from16 v16, v12

    .line 224
    .line 225
    move-object/from16 v12, v18

    .line 226
    .line 227
    invoke-static/range {v1 .. v11}, LTa/a0;->b(LX0/c;JFJZLX0/f;Loi/l;LU0/f;I)V

    .line 228
    .line 229
    .line 230
    new-instance v9, LUa/x;

    .line 231
    .line 232
    iget-object v2, v0, LUa/r;->l:Lkotlin/Pair;

    .line 233
    .line 234
    invoke-direct {v9, v13, v14, v15, v2}, LUa/x;-><init>(LI/c;JLkotlin/Pair;)V

    .line 235
    .line 236
    .line 237
    iget-object v8, v12, LUa/A;->e:LX0/j;

    .line 238
    .line 239
    const/4 v10, 0x0

    .line 240
    move-object/from16 v12, v16

    .line 241
    .line 242
    iget-wide v2, v12, LTa/m0;->a:J

    .line 243
    .line 244
    const/high16 v4, 0x43340000    # 180.0f

    .line 245
    .line 246
    const-wide/16 v5, 0x0

    .line 247
    .line 248
    const/4 v7, 0x0

    .line 249
    const/16 v11, 0x34a

    .line 250
    .line 251
    invoke-static/range {v1 .. v11}, LTa/a0;->b(LX0/c;JFJZLX0/f;Loi/l;LU0/f;I)V

    .line 252
    .line 253
    .line 254
    new-instance v9, LUa/y;

    .line 255
    .line 256
    iget-object v2, v0, LUa/r;->x:Lkotlin/Pair;

    .line 257
    .line 258
    invoke-direct {v9, v13, v14, v15, v2}, LUa/y;-><init>(LI/c;JLkotlin/Pair;)V

    .line 259
    .line 260
    .line 261
    const/4 v8, 0x0

    .line 262
    const/4 v10, 0x0

    .line 263
    iget-wide v2, v12, LTa/m0;->l:J

    .line 264
    .line 265
    const/4 v4, 0x0

    .line 266
    const-wide/16 v5, 0x0

    .line 267
    .line 268
    const/4 v7, 0x1

    .line 269
    const/16 v11, 0x36e

    .line 270
    .line 271
    invoke-static/range {v1 .. v11}, LTa/a0;->b(LX0/c;JFJZLX0/f;Loi/l;LU0/f;I)V

    .line 272
    .line 273
    .line 274
    new-instance v9, LUa/z;

    .line 275
    .line 276
    iget-object v2, v0, LUa/r;->y:Lkotlin/Pair;

    .line 277
    .line 278
    invoke-direct {v9, v13, v14, v15, v2}, LUa/z;-><init>(LI/c;JLkotlin/Pair;)V

    .line 279
    .line 280
    .line 281
    const/4 v8, 0x0

    .line 282
    const/4 v10, 0x0

    .line 283
    iget-wide v2, v12, LTa/m0;->b:J

    .line 284
    .line 285
    const/4 v4, 0x0

    .line 286
    const-wide/16 v5, 0x0

    .line 287
    .line 288
    const/4 v7, 0x1

    .line 289
    const/16 v11, 0x36e

    .line 290
    .line 291
    invoke-static/range {v1 .. v11}, LTa/a0;->b(LX0/c;JFJZLX0/f;Loi/l;LU0/f;I)V

    .line 292
    .line 293
    .line 294
    new-instance v9, LUa/g;

    .line 295
    .line 296
    iget-object v2, v0, LUa/r;->H:Lkotlin/Pair;

    .line 297
    .line 298
    invoke-direct {v9, v13, v14, v15, v2}, LUa/g;-><init>(LI/c;JLkotlin/Pair;)V

    .line 299
    .line 300
    .line 301
    const/4 v8, 0x0

    .line 302
    const/4 v10, 0x0

    .line 303
    iget-wide v2, v12, LTa/m0;->a:J

    .line 304
    .line 305
    const/4 v4, 0x0

    .line 306
    const-wide/16 v5, 0x0

    .line 307
    .line 308
    const/4 v7, 0x1

    .line 309
    const/16 v11, 0x36e

    .line 310
    .line 311
    invoke-static/range {v1 .. v11}, LTa/a0;->b(LX0/c;JFJZLX0/f;Loi/l;LU0/f;I)V

    .line 312
    .line 313
    .line 314
    new-instance v8, LUa/q;

    .line 315
    .line 316
    iget-object v0, v0, LUa/r;->L:Lkotlin/Pair;

    .line 317
    .line 318
    invoke-direct {v8, v13, v14, v15, v0}, LUa/q;-><init>(LI/c;JLkotlin/Pair;)V

    .line 319
    .line 320
    .line 321
    const/4 v7, 0x0

    .line 322
    const/4 v9, 0x0

    .line 323
    iget-wide v2, v12, LTa/m0;->l:J

    .line 324
    .line 325
    move-object v0, v1

    .line 326
    move-wide v1, v2

    .line 327
    const/4 v3, 0x0

    .line 328
    const-wide/16 v4, 0x0

    .line 329
    .line 330
    const/4 v6, 0x1

    .line 331
    const/16 v10, 0x36e

    .line 332
    .line 333
    invoke-static/range {v0 .. v10}, LTa/a0;->b(LX0/c;JFJZLX0/f;Loi/l;LU0/f;I)V

    .line 334
    .line 335
    .line 336
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 337
    .line 338
    return-object v0
.end method
