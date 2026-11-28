.class public final Lz1/Y;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lz1/Y$a;
    }
.end annotation


# direct methods
.method public static final a(Lz1/X;LO1/n;)Lz1/X;
    .locals 30

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Lz1/X;

    .line 4
    .line 5
    iget-object v2, v0, Lz1/X;->a:Lz1/L;

    .line 6
    .line 7
    sget-object v3, Lz1/M;->d:LK1/k;

    .line 8
    .line 9
    iget-object v3, v2, Lz1/L;->a:LK1/k;

    .line 10
    .line 11
    new-instance v4, LSa/e;

    .line 12
    .line 13
    const/4 v5, 0x6

    .line 14
    invoke-direct {v4, v5}, LSa/e;-><init>(I)V

    .line 15
    .line 16
    .line 17
    invoke-interface {v3, v4}, LK1/k;->b(Loi/a;)LK1/k;

    .line 18
    .line 19
    .line 20
    move-result-object v7

    .line 21
    sget-object v3, LO1/p;->b:[LO1/r;

    .line 22
    .line 23
    iget-wide v3, v2, Lz1/L;->b:J

    .line 24
    .line 25
    const-wide v26, 0xff00000000L

    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    and-long v5, v3, v26

    .line 31
    .line 32
    const-wide/16 v28, 0x0

    .line 33
    .line 34
    cmp-long v5, v5, v28

    .line 35
    .line 36
    if-nez v5, :cond_0

    .line 37
    .line 38
    sget-wide v3, Lz1/M;->a:J

    .line 39
    .line 40
    :cond_0
    move-wide v8, v3

    .line 41
    iget-object v3, v2, Lz1/L;->c:LD1/p;

    .line 42
    .line 43
    if-nez v3, :cond_1

    .line 44
    .line 45
    sget-object v3, LD1/p;->d:LD1/p;

    .line 46
    .line 47
    :cond_1
    move-object v10, v3

    .line 48
    iget-object v3, v2, Lz1/L;->d:LD1/n;

    .line 49
    .line 50
    if-eqz v3, :cond_2

    .line 51
    .line 52
    iget v3, v3, LD1/n;->a:I

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_2
    const/4 v3, 0x0

    .line 56
    :goto_0
    new-instance v11, LD1/n;

    .line 57
    .line 58
    invoke-direct {v11, v3}, LD1/n;-><init>(I)V

    .line 59
    .line 60
    .line 61
    iget-object v3, v2, Lz1/L;->e:LD1/o;

    .line 62
    .line 63
    if-eqz v3, :cond_3

    .line 64
    .line 65
    iget v3, v3, LD1/o;->a:I

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_3
    const v3, 0xffff

    .line 69
    .line 70
    .line 71
    :goto_1
    new-instance v12, LD1/o;

    .line 72
    .line 73
    invoke-direct {v12, v3}, LD1/o;-><init>(I)V

    .line 74
    .line 75
    .line 76
    iget-object v3, v2, Lz1/L;->f:LD1/f;

    .line 77
    .line 78
    if-nez v3, :cond_4

    .line 79
    .line 80
    sget-object v3, LD1/f;->a:LD1/d;

    .line 81
    .line 82
    :cond_4
    move-object v13, v3

    .line 83
    iget-object v3, v2, Lz1/L;->g:Ljava/lang/String;

    .line 84
    .line 85
    if-nez v3, :cond_5

    .line 86
    .line 87
    const-string v3, ""

    .line 88
    .line 89
    :cond_5
    move-object v14, v3

    .line 90
    iget-wide v3, v2, Lz1/L;->h:J

    .line 91
    .line 92
    and-long v5, v3, v26

    .line 93
    .line 94
    cmp-long v5, v5, v28

    .line 95
    .line 96
    if-nez v5, :cond_6

    .line 97
    .line 98
    sget-wide v3, Lz1/M;->b:J

    .line 99
    .line 100
    :cond_6
    move-wide v15, v3

    .line 101
    const/4 v3, 0x0

    .line 102
    iget-object v4, v2, Lz1/L;->i:LK1/a;

    .line 103
    .line 104
    if-eqz v4, :cond_7

    .line 105
    .line 106
    iget v4, v4, LK1/a;->a:F

    .line 107
    .line 108
    goto :goto_2

    .line 109
    :cond_7
    move v4, v3

    .line 110
    :goto_2
    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    .line 111
    .line 112
    .line 113
    move-result v5

    .line 114
    if-eqz v5, :cond_8

    .line 115
    .line 116
    goto :goto_3

    .line 117
    :cond_8
    move v3, v4

    .line 118
    :goto_3
    new-instance v4, LK1/a;

    .line 119
    .line 120
    invoke-direct {v4, v3}, LK1/a;-><init>(F)V

    .line 121
    .line 122
    .line 123
    iget-object v3, v2, Lz1/L;->j:LK1/l;

    .line 124
    .line 125
    if-nez v3, :cond_9

    .line 126
    .line 127
    sget-object v3, LK1/l;->c:LK1/l;

    .line 128
    .line 129
    :cond_9
    move-object/from16 v18, v3

    .line 130
    .line 131
    iget-object v3, v2, Lz1/L;->k:LG1/c;

    .line 132
    .line 133
    if-nez v3, :cond_a

    .line 134
    .line 135
    sget-object v3, LG1/c;->c:LG1/c;

    .line 136
    .line 137
    sget-object v3, LG1/d;->a:LG1/a;

    .line 138
    .line 139
    invoke-virtual {v3}, LG1/a;->a()LG1/c;

    .line 140
    .line 141
    .line 142
    move-result-object v3

    .line 143
    :cond_a
    move-object/from16 v19, v3

    .line 144
    .line 145
    const-wide/16 v20, 0x10

    .line 146
    .line 147
    iget-wide v5, v2, Lz1/L;->l:J

    .line 148
    .line 149
    cmp-long v3, v5, v20

    .line 150
    .line 151
    if-eqz v3, :cond_b

    .line 152
    .line 153
    :goto_4
    move-wide/from16 v20, v5

    .line 154
    .line 155
    goto :goto_5

    .line 156
    :cond_b
    sget-wide v5, Lz1/M;->c:J

    .line 157
    .line 158
    goto :goto_4

    .line 159
    :goto_5
    iget-object v3, v2, Lz1/L;->m:LK1/i;

    .line 160
    .line 161
    if-nez v3, :cond_c

    .line 162
    .line 163
    sget-object v3, LK1/i;->b:LK1/i;

    .line 164
    .line 165
    :cond_c
    move-object/from16 v22, v3

    .line 166
    .line 167
    iget-object v3, v2, Lz1/L;->n:LV0/e0;

    .line 168
    .line 169
    if-nez v3, :cond_d

    .line 170
    .line 171
    sget-object v3, LV0/e0;->d:LV0/e0;

    .line 172
    .line 173
    :cond_d
    move-object/from16 v23, v3

    .line 174
    .line 175
    iget-object v3, v2, Lz1/L;->p:LX0/f;

    .line 176
    .line 177
    if-nez v3, :cond_e

    .line 178
    .line 179
    sget-object v3, LX0/i;->a:LX0/i;

    .line 180
    .line 181
    :cond_e
    move-object/from16 v25, v3

    .line 182
    .line 183
    new-instance v6, Lz1/L;

    .line 184
    .line 185
    iget-object v2, v2, Lz1/L;->o:Lz1/C;

    .line 186
    .line 187
    move-object/from16 v24, v2

    .line 188
    .line 189
    move-object/from16 v17, v4

    .line 190
    .line 191
    invoke-direct/range {v6 .. v25}, Lz1/L;-><init>(LK1/k;JLD1/p;LD1/n;LD1/o;LD1/f;Ljava/lang/String;JLK1/a;LK1/l;LG1/c;JLK1/i;LV0/e0;Lz1/C;LX0/f;)V

    .line 192
    .line 193
    .line 194
    sget v2, Lz1/z;->b:I

    .line 195
    .line 196
    new-instance v7, Lz1/y;

    .line 197
    .line 198
    iget-object v2, v0, Lz1/X;->b:Lz1/y;

    .line 199
    .line 200
    iget v3, v2, Lz1/y;->a:I

    .line 201
    .line 202
    const/4 v4, 0x5

    .line 203
    if-nez v3, :cond_f

    .line 204
    .line 205
    move v8, v4

    .line 206
    goto :goto_6

    .line 207
    :cond_f
    move v8, v3

    .line 208
    :goto_6
    const/4 v3, 0x3

    .line 209
    const/4 v5, 0x1

    .line 210
    iget v9, v2, Lz1/y;->b:I

    .line 211
    .line 212
    const/4 v10, 0x2

    .line 213
    if-ne v9, v3, :cond_12

    .line 214
    .line 215
    sget-object v3, Lz1/Y$a;->a:[I

    .line 216
    .line 217
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Enum;->ordinal()I

    .line 218
    .line 219
    .line 220
    move-result v9

    .line 221
    aget v3, v3, v9

    .line 222
    .line 223
    if-eq v3, v5, :cond_11

    .line 224
    .line 225
    if-ne v3, v10, :cond_10

    .line 226
    .line 227
    :goto_7
    move v9, v4

    .line 228
    goto :goto_8

    .line 229
    :cond_10
    new-instance v0, Lai/n;

    .line 230
    .line 231
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 232
    .line 233
    .line 234
    throw v0

    .line 235
    :cond_11
    const/4 v4, 0x4

    .line 236
    goto :goto_7

    .line 237
    :cond_12
    if-nez v9, :cond_15

    .line 238
    .line 239
    sget-object v3, Lz1/Y$a;->a:[I

    .line 240
    .line 241
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Enum;->ordinal()I

    .line 242
    .line 243
    .line 244
    move-result v4

    .line 245
    aget v3, v3, v4

    .line 246
    .line 247
    if-eq v3, v5, :cond_14

    .line 248
    .line 249
    if-ne v3, v10, :cond_13

    .line 250
    .line 251
    move v9, v10

    .line 252
    goto :goto_8

    .line 253
    :cond_13
    new-instance v0, Lai/n;

    .line 254
    .line 255
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 256
    .line 257
    .line 258
    throw v0

    .line 259
    :cond_14
    move v9, v5

    .line 260
    :cond_15
    :goto_8
    iget-wide v3, v2, Lz1/y;->c:J

    .line 261
    .line 262
    and-long v10, v3, v26

    .line 263
    .line 264
    cmp-long v10, v10, v28

    .line 265
    .line 266
    if-nez v10, :cond_16

    .line 267
    .line 268
    sget-wide v3, Lz1/z;->a:J

    .line 269
    .line 270
    :cond_16
    move-wide v10, v3

    .line 271
    iget-object v3, v2, Lz1/y;->d:LK1/m;

    .line 272
    .line 273
    if-nez v3, :cond_17

    .line 274
    .line 275
    sget-object v3, LK1/m;->c:LK1/m;

    .line 276
    .line 277
    :cond_17
    move-object v12, v3

    .line 278
    iget v3, v2, Lz1/y;->g:I

    .line 279
    .line 280
    if-nez v3, :cond_18

    .line 281
    .line 282
    sget v3, LK1/e;->b:I

    .line 283
    .line 284
    :cond_18
    move v15, v3

    .line 285
    iget v3, v2, Lz1/y;->h:I

    .line 286
    .line 287
    if-nez v3, :cond_19

    .line 288
    .line 289
    move/from16 v16, v5

    .line 290
    .line 291
    goto :goto_9

    .line 292
    :cond_19
    move/from16 v16, v3

    .line 293
    .line 294
    :goto_9
    iget-object v3, v2, Lz1/y;->i:LK1/n;

    .line 295
    .line 296
    if-nez v3, :cond_1a

    .line 297
    .line 298
    sget-object v3, LK1/n;->c:LK1/n;

    .line 299
    .line 300
    :cond_1a
    move-object/from16 v17, v3

    .line 301
    .line 302
    iget-object v13, v2, Lz1/y;->e:Lz1/B;

    .line 303
    .line 304
    iget-object v14, v2, Lz1/y;->f:LK1/f;

    .line 305
    .line 306
    invoke-direct/range {v7 .. v17}, Lz1/y;-><init>(IIJLK1/m;Lz1/B;LK1/f;IILK1/n;)V

    .line 307
    .line 308
    .line 309
    iget-object v0, v0, Lz1/X;->c:Lz1/D;

    .line 310
    .line 311
    invoke-direct {v1, v6, v7, v0}, Lz1/X;-><init>(Lz1/L;Lz1/y;Lz1/D;)V

    .line 312
    .line 313
    .line 314
    return-object v1
.end method
