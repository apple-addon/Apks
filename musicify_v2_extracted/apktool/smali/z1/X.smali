.class public final Lz1/X;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final d:Lz1/X;


# instance fields
.field public final a:Lz1/L;

.field public final b:Lz1/y;

.field public final c:Lz1/D;


# direct methods
.method static constructor <clinit>()V
    .locals 16

    .line 1
    new-instance v0, Lz1/X;

    .line 2
    .line 3
    const/4 v12, 0x0

    .line 4
    const-wide/16 v13, 0x0

    .line 5
    .line 6
    const-wide/16 v1, 0x0

    .line 7
    .line 8
    const-wide/16 v3, 0x0

    .line 9
    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v7, 0x0

    .line 13
    const/4 v8, 0x0

    .line 14
    const-wide/16 v9, 0x0

    .line 15
    .line 16
    const/4 v11, 0x0

    .line 17
    const v15, 0xffffff

    .line 18
    .line 19
    .line 20
    invoke-direct/range {v0 .. v15}, Lz1/X;-><init>(JJLD1/p;LD1/n;LD1/f;Ljava/lang/String;JIIJI)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lz1/X;->d:Lz1/X;

    .line 24
    .line 25
    return-void
.end method

.method public constructor <init>(JJLD1/p;LD1/n;LD1/f;Ljava/lang/String;JIIJI)V
    .locals 26

    move/from16 v0, p15

    and-int/lit8 v1, v0, 0x1

    if-eqz v1, :cond_0

    .line 9
    sget-wide v1, LV0/y;->i:J

    move-wide v4, v1

    goto :goto_0

    :cond_0
    move-wide/from16 v4, p1

    :goto_0
    and-int/lit8 v1, v0, 0x2

    if-eqz v1, :cond_1

    .line 10
    sget-wide v1, LO1/p;->c:J

    move-wide v6, v1

    goto :goto_1

    :cond_1
    move-wide/from16 v6, p3

    :goto_1
    and-int/lit8 v1, v0, 0x4

    const/16 v22, 0x0

    if-eqz v1, :cond_2

    move-object/from16 v8, v22

    goto :goto_2

    :cond_2
    move-object/from16 v8, p5

    :goto_2
    and-int/lit8 v1, v0, 0x8

    if-eqz v1, :cond_3

    move-object/from16 v9, v22

    goto :goto_3

    :cond_3
    move-object/from16 v9, p6

    :goto_3
    and-int/lit8 v1, v0, 0x20

    if-eqz v1, :cond_4

    move-object/from16 v11, v22

    goto :goto_4

    :cond_4
    move-object/from16 v11, p7

    :goto_4
    and-int/lit8 v1, v0, 0x40

    if-eqz v1, :cond_5

    move-object/from16 v12, v22

    goto :goto_5

    :cond_5
    move-object/from16 v12, p8

    :goto_5
    and-int/lit16 v1, v0, 0x80

    if-eqz v1, :cond_6

    .line 11
    sget-wide v1, LO1/p;->c:J

    move-wide v13, v1

    goto :goto_6

    :cond_6
    move-wide/from16 v13, p9

    .line 12
    :goto_6
    sget-wide v18, LV0/y;->i:J

    const v1, 0x8000

    and-int/2addr v1, v0

    const/4 v2, 0x0

    if-eqz v1, :cond_7

    move v1, v2

    goto :goto_7

    :cond_7
    move/from16 v1, p11

    :goto_7
    const/high16 v3, 0x10000

    and-int/2addr v3, v0

    if-eqz v3, :cond_8

    move/from16 v23, v2

    goto :goto_8

    :cond_8
    move/from16 v23, p12

    :goto_8
    const/high16 v3, 0x20000

    and-int/2addr v3, v0

    if-eqz v3, :cond_9

    .line 13
    sget-wide v15, LO1/p;->c:J

    move-wide/from16 v24, v15

    goto :goto_9

    :cond_9
    move-wide/from16 v24, p13

    :goto_9
    const/high16 v3, 0x400000

    and-int/2addr v0, v3

    if-eqz v0, :cond_a

    goto :goto_a

    :cond_a
    const/4 v2, 0x2

    .line 14
    :goto_a
    new-instance v3, Lz1/L;

    const/4 v10, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    invoke-direct/range {v3 .. v22}, Lz1/L;-><init>(JJLD1/p;LD1/n;LD1/o;LD1/f;Ljava/lang/String;JLK1/a;LK1/l;LG1/c;JLK1/i;LV0/e0;Lz1/C;)V

    .line 15
    new-instance v0, Lz1/y;

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object/from16 p1, v0

    move/from16 p2, v1

    move/from16 p10, v2

    move-object/from16 p6, v4

    move-object/from16 p8, v5

    move/from16 p9, v6

    move-object/from16 p11, v7

    move-object/from16 p7, v22

    move/from16 p3, v23

    move-wide/from16 p4, v24

    invoke-direct/range {p1 .. p11}, Lz1/y;-><init>(IIJLK1/m;Lz1/B;LK1/f;IILK1/n;)V

    const/4 v1, 0x0

    move-object/from16 v2, p0

    .line 16
    invoke-direct {v2, v3, v0, v1}, Lz1/X;-><init>(Lz1/L;Lz1/y;Lz1/D;)V

    return-void
.end method

.method public constructor <init>(Lz1/L;Lz1/y;)V
    .locals 3

    .line 5
    iget-object v0, p1, Lz1/L;->o:Lz1/C;

    .line 6
    iget-object v1, p2, Lz1/y;->e:Lz1/B;

    if-nez v0, :cond_0

    if-nez v1, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    .line 7
    :cond_0
    new-instance v2, Lz1/D;

    invoke-direct {v2, v0, v1}, Lz1/D;-><init>(Lz1/C;Lz1/B;)V

    move-object v0, v2

    .line 8
    :goto_0
    invoke-direct {p0, p1, p2, v0}, Lz1/X;-><init>(Lz1/L;Lz1/y;Lz1/D;)V

    return-void
.end method

.method public constructor <init>(Lz1/L;Lz1/y;Lz1/D;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lz1/X;->a:Lz1/L;

    .line 3
    iput-object p2, p0, Lz1/X;->b:Lz1/y;

    .line 4
    iput-object p3, p0, Lz1/X;->c:Lz1/D;

    return-void
.end method

.method public static a(Lz1/X;JJLD1/p;LD1/f;JLV0/e0;IJLz1/D;LK1/f;II)Lz1/X;
    .locals 30

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p16

    .line 4
    .line 5
    and-int/lit8 v2, v1, 0x1

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    iget-object v2, v0, Lz1/X;->a:Lz1/L;

    .line 10
    .line 11
    iget-object v2, v2, Lz1/L;->a:LK1/k;

    .line 12
    .line 13
    invoke-interface {v2}, LK1/k;->a()J

    .line 14
    .line 15
    .line 16
    move-result-wide v2

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move-wide/from16 v2, p1

    .line 19
    .line 20
    :goto_0
    and-int/lit8 v4, v1, 0x2

    .line 21
    .line 22
    if-eqz v4, :cond_1

    .line 23
    .line 24
    iget-object v4, v0, Lz1/X;->a:Lz1/L;

    .line 25
    .line 26
    iget-wide v4, v4, Lz1/L;->b:J

    .line 27
    .line 28
    move-wide v8, v4

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move-wide/from16 v8, p3

    .line 31
    .line 32
    :goto_1
    and-int/lit8 v4, v1, 0x4

    .line 33
    .line 34
    if-eqz v4, :cond_2

    .line 35
    .line 36
    iget-object v4, v0, Lz1/X;->a:Lz1/L;

    .line 37
    .line 38
    iget-object v4, v4, Lz1/L;->c:LD1/p;

    .line 39
    .line 40
    move-object v10, v4

    .line 41
    goto :goto_2

    .line 42
    :cond_2
    move-object/from16 v10, p5

    .line 43
    .line 44
    :goto_2
    iget-object v4, v0, Lz1/X;->a:Lz1/L;

    .line 45
    .line 46
    iget-object v11, v4, Lz1/L;->d:LD1/n;

    .line 47
    .line 48
    iget-object v12, v4, Lz1/L;->e:LD1/o;

    .line 49
    .line 50
    and-int/lit8 v5, v1, 0x20

    .line 51
    .line 52
    if-eqz v5, :cond_3

    .line 53
    .line 54
    iget-object v5, v4, Lz1/L;->f:LD1/f;

    .line 55
    .line 56
    move-object v13, v5

    .line 57
    goto :goto_3

    .line 58
    :cond_3
    move-object/from16 v13, p6

    .line 59
    .line 60
    :goto_3
    iget-object v14, v4, Lz1/L;->g:Ljava/lang/String;

    .line 61
    .line 62
    and-int/lit16 v5, v1, 0x80

    .line 63
    .line 64
    if-eqz v5, :cond_4

    .line 65
    .line 66
    iget-wide v5, v4, Lz1/L;->h:J

    .line 67
    .line 68
    move-wide v15, v5

    .line 69
    goto :goto_4

    .line 70
    :cond_4
    move-wide/from16 v15, p7

    .line 71
    .line 72
    :goto_4
    iget-object v5, v4, Lz1/L;->i:LK1/a;

    .line 73
    .line 74
    iget-object v6, v4, Lz1/L;->j:LK1/l;

    .line 75
    .line 76
    iget-object v7, v4, Lz1/L;->k:LG1/c;

    .line 77
    .line 78
    move-object/from16 v17, v5

    .line 79
    .line 80
    move-object/from16 v18, v6

    .line 81
    .line 82
    iget-wide v5, v4, Lz1/L;->l:J

    .line 83
    .line 84
    move-wide/from16 v20, v5

    .line 85
    .line 86
    iget-object v5, v4, Lz1/L;->m:LK1/i;

    .line 87
    .line 88
    and-int/lit16 v6, v1, 0x2000

    .line 89
    .line 90
    if-eqz v6, :cond_5

    .line 91
    .line 92
    iget-object v6, v4, Lz1/L;->n:LV0/e0;

    .line 93
    .line 94
    move-object/from16 v23, v6

    .line 95
    .line 96
    goto :goto_5

    .line 97
    :cond_5
    move-object/from16 v23, p9

    .line 98
    .line 99
    :goto_5
    iget-object v6, v4, Lz1/L;->p:LX0/f;

    .line 100
    .line 101
    const v19, 0x8000

    .line 102
    .line 103
    .line 104
    and-int v19, v1, v19

    .line 105
    .line 106
    if-eqz v19, :cond_6

    .line 107
    .line 108
    iget-object v1, v0, Lz1/X;->b:Lz1/y;

    .line 109
    .line 110
    iget v1, v1, Lz1/y;->a:I

    .line 111
    .line 112
    goto :goto_6

    .line 113
    :cond_6
    move/from16 v1, p10

    .line 114
    .line 115
    :goto_6
    const/high16 v19, 0x10000

    .line 116
    .line 117
    and-int v19, p16, v19

    .line 118
    .line 119
    move/from16 p1, v1

    .line 120
    .line 121
    if-eqz v19, :cond_7

    .line 122
    .line 123
    iget-object v1, v0, Lz1/X;->b:Lz1/y;

    .line 124
    .line 125
    iget v1, v1, Lz1/y;->b:I

    .line 126
    .line 127
    goto :goto_7

    .line 128
    :cond_7
    const/4 v1, 0x3

    .line 129
    :goto_7
    const/high16 v19, 0x20000

    .line 130
    .line 131
    and-int v19, p16, v19

    .line 132
    .line 133
    move/from16 p2, v1

    .line 134
    .line 135
    if-eqz v19, :cond_8

    .line 136
    .line 137
    iget-object v1, v0, Lz1/X;->b:Lz1/y;

    .line 138
    .line 139
    move-object/from16 v22, v5

    .line 140
    .line 141
    move-object/from16 v25, v6

    .line 142
    .line 143
    iget-wide v5, v1, Lz1/y;->c:J

    .line 144
    .line 145
    move-wide/from16 v26, v5

    .line 146
    .line 147
    goto :goto_8

    .line 148
    :cond_8
    move-object/from16 v22, v5

    .line 149
    .line 150
    move-object/from16 v25, v6

    .line 151
    .line 152
    move-wide/from16 v26, p11

    .line 153
    .line 154
    :goto_8
    iget-object v1, v0, Lz1/X;->b:Lz1/y;

    .line 155
    .line 156
    iget-object v5, v1, Lz1/y;->d:LK1/m;

    .line 157
    .line 158
    const/high16 v6, 0x80000

    .line 159
    .line 160
    and-int v6, p16, v6

    .line 161
    .line 162
    if-eqz v6, :cond_9

    .line 163
    .line 164
    iget-object v0, v0, Lz1/X;->c:Lz1/D;

    .line 165
    .line 166
    goto :goto_9

    .line 167
    :cond_9
    move-object/from16 v0, p13

    .line 168
    .line 169
    :goto_9
    const/high16 v6, 0x100000

    .line 170
    .line 171
    and-int v6, p16, v6

    .line 172
    .line 173
    if-eqz v6, :cond_a

    .line 174
    .line 175
    iget-object v6, v1, Lz1/y;->f:LK1/f;

    .line 176
    .line 177
    move-object/from16 v28, v6

    .line 178
    .line 179
    goto :goto_a

    .line 180
    :cond_a
    move-object/from16 v28, p14

    .line 181
    .line 182
    :goto_a
    const/high16 v6, 0x200000

    .line 183
    .line 184
    and-int v6, p16, v6

    .line 185
    .line 186
    if-eqz v6, :cond_b

    .line 187
    .line 188
    iget v6, v1, Lz1/y;->g:I

    .line 189
    .line 190
    move/from16 v29, v6

    .line 191
    .line 192
    goto :goto_b

    .line 193
    :cond_b
    move/from16 v29, p15

    .line 194
    .line 195
    :goto_b
    iget v6, v1, Lz1/y;->h:I

    .line 196
    .line 197
    iget-object v1, v1, Lz1/y;->i:LK1/n;

    .line 198
    .line 199
    move-object/from16 p10, v1

    .line 200
    .line 201
    new-instance v1, Lz1/X;

    .line 202
    .line 203
    move/from16 v19, v6

    .line 204
    .line 205
    new-instance v6, Lz1/L;

    .line 206
    .line 207
    move-object/from16 p5, v5

    .line 208
    .line 209
    iget-object v5, v4, Lz1/L;->a:LK1/k;

    .line 210
    .line 211
    move-object/from16 p0, v6

    .line 212
    .line 213
    invoke-interface {v5}, LK1/k;->a()J

    .line 214
    .line 215
    .line 216
    move-result-wide v5

    .line 217
    invoke-static {v2, v3, v5, v6}, LV0/y;->c(JJ)Z

    .line 218
    .line 219
    .line 220
    move-result v5

    .line 221
    if-eqz v5, :cond_c

    .line 222
    .line 223
    iget-object v2, v4, Lz1/L;->a:LK1/k;

    .line 224
    .line 225
    goto :goto_c

    .line 226
    :cond_c
    const-wide/16 v4, 0x10

    .line 227
    .line 228
    cmp-long v4, v2, v4

    .line 229
    .line 230
    if-eqz v4, :cond_d

    .line 231
    .line 232
    new-instance v4, LK1/c;

    .line 233
    .line 234
    invoke-direct {v4, v2, v3}, LK1/c;-><init>(J)V

    .line 235
    .line 236
    .line 237
    move-object v2, v4

    .line 238
    goto :goto_c

    .line 239
    :cond_d
    sget-object v2, LK1/k$a;->a:LK1/k$a;

    .line 240
    .line 241
    :goto_c
    const/4 v3, 0x0

    .line 242
    if-eqz v0, :cond_e

    .line 243
    .line 244
    iget-object v4, v0, Lz1/D;->a:Lz1/C;

    .line 245
    .line 246
    move-object/from16 v24, v4

    .line 247
    .line 248
    :goto_d
    move-object v6, v7

    .line 249
    move-object v7, v2

    .line 250
    move/from16 v2, v19

    .line 251
    .line 252
    move-object/from16 v19, v6

    .line 253
    .line 254
    move-object/from16 v6, p0

    .line 255
    .line 256
    goto :goto_e

    .line 257
    :cond_e
    move-object/from16 v24, v3

    .line 258
    .line 259
    goto :goto_d

    .line 260
    :goto_e
    invoke-direct/range {v6 .. v25}, Lz1/L;-><init>(LK1/k;JLD1/p;LD1/n;LD1/o;LD1/f;Ljava/lang/String;JLK1/a;LK1/l;LG1/c;JLK1/i;LV0/e0;Lz1/C;LX0/f;)V

    .line 261
    .line 262
    .line 263
    new-instance v4, Lz1/y;

    .line 264
    .line 265
    if-eqz v0, :cond_f

    .line 266
    .line 267
    iget-object v3, v0, Lz1/D;->b:Lz1/B;

    .line 268
    .line 269
    :cond_f
    move/from16 p9, v2

    .line 270
    .line 271
    move-object/from16 p6, v3

    .line 272
    .line 273
    move-object/from16 p0, v4

    .line 274
    .line 275
    move-wide/from16 p3, v26

    .line 276
    .line 277
    move-object/from16 p7, v28

    .line 278
    .line 279
    move/from16 p8, v29

    .line 280
    .line 281
    invoke-direct/range {p0 .. p10}, Lz1/y;-><init>(IIJLK1/m;Lz1/B;LK1/f;IILK1/n;)V

    .line 282
    .line 283
    .line 284
    move-object/from16 v2, p0

    .line 285
    .line 286
    invoke-direct {v1, v6, v2, v0}, Lz1/X;-><init>(Lz1/L;Lz1/y;Lz1/D;)V

    .line 287
    .line 288
    .line 289
    return-object v1
.end method

.method public static e(Lz1/X;JJLD1/p;LD1/n;LD1/f;JLK1/i;IJI)Lz1/X;
    .locals 29

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p14

    .line 4
    .line 5
    and-int/lit8 v2, v1, 0x1

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    sget-wide v2, LV0/y;->i:J

    .line 10
    .line 11
    move-wide v5, v2

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-wide/from16 v5, p1

    .line 14
    .line 15
    :goto_0
    and-int/lit8 v2, v1, 0x2

    .line 16
    .line 17
    if-eqz v2, :cond_1

    .line 18
    .line 19
    sget-wide v2, LO1/p;->c:J

    .line 20
    .line 21
    move-wide v9, v2

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move-wide/from16 v9, p3

    .line 24
    .line 25
    :goto_1
    and-int/lit8 v2, v1, 0x4

    .line 26
    .line 27
    const/16 v25, 0x0

    .line 28
    .line 29
    if-eqz v2, :cond_2

    .line 30
    .line 31
    move-object/from16 v11, v25

    .line 32
    .line 33
    goto :goto_2

    .line 34
    :cond_2
    move-object/from16 v11, p5

    .line 35
    .line 36
    :goto_2
    and-int/lit8 v2, v1, 0x8

    .line 37
    .line 38
    if-eqz v2, :cond_3

    .line 39
    .line 40
    move-object/from16 v12, v25

    .line 41
    .line 42
    goto :goto_3

    .line 43
    :cond_3
    move-object/from16 v12, p6

    .line 44
    .line 45
    :goto_3
    and-int/lit8 v2, v1, 0x20

    .line 46
    .line 47
    if-eqz v2, :cond_4

    .line 48
    .line 49
    move-object/from16 v14, v25

    .line 50
    .line 51
    goto :goto_4

    .line 52
    :cond_4
    move-object/from16 v14, p7

    .line 53
    .line 54
    :goto_4
    and-int/lit16 v2, v1, 0x80

    .line 55
    .line 56
    if-eqz v2, :cond_5

    .line 57
    .line 58
    sget-wide v2, LO1/p;->c:J

    .line 59
    .line 60
    move-wide/from16 v16, v2

    .line 61
    .line 62
    goto :goto_5

    .line 63
    :cond_5
    move-wide/from16 v16, p8

    .line 64
    .line 65
    :goto_5
    sget-wide v21, LV0/y;->i:J

    .line 66
    .line 67
    and-int/lit16 v2, v1, 0x1000

    .line 68
    .line 69
    if-eqz v2, :cond_6

    .line 70
    .line 71
    move-object/from16 v23, v25

    .line 72
    .line 73
    goto :goto_6

    .line 74
    :cond_6
    move-object/from16 v23, p10

    .line 75
    .line 76
    :goto_6
    const v2, 0x8000

    .line 77
    .line 78
    .line 79
    and-int/2addr v2, v1

    .line 80
    if-eqz v2, :cond_7

    .line 81
    .line 82
    const/4 v2, 0x0

    .line 83
    goto :goto_7

    .line 84
    :cond_7
    move/from16 v2, p11

    .line 85
    .line 86
    :goto_7
    const/high16 v3, 0x20000

    .line 87
    .line 88
    and-int/2addr v1, v3

    .line 89
    if-eqz v1, :cond_8

    .line 90
    .line 91
    sget-wide v3, LO1/p;->c:J

    .line 92
    .line 93
    move-wide/from16 v27, v3

    .line 94
    .line 95
    goto :goto_8

    .line 96
    :cond_8
    move-wide/from16 v27, p12

    .line 97
    .line 98
    :goto_8
    iget-object v4, v0, Lz1/X;->a:Lz1/L;

    .line 99
    .line 100
    const/4 v7, 0x0

    .line 101
    const/high16 v8, 0x7fc00000    # Float.NaN

    .line 102
    .line 103
    const/4 v13, 0x0

    .line 104
    const/4 v15, 0x0

    .line 105
    const/16 v18, 0x0

    .line 106
    .line 107
    const/16 v19, 0x0

    .line 108
    .line 109
    const/16 v20, 0x0

    .line 110
    .line 111
    const/16 v24, 0x0

    .line 112
    .line 113
    const/16 v26, 0x0

    .line 114
    .line 115
    invoke-static/range {v4 .. v26}, Lz1/M;->a(Lz1/L;JLV0/v;FJLD1/p;LD1/n;LD1/o;LD1/f;Ljava/lang/String;JLK1/a;LK1/l;LG1/c;JLK1/i;LV0/e0;Lz1/C;LX0/f;)Lz1/L;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    iget-object v3, v0, Lz1/X;->b:Lz1/y;

    .line 120
    .line 121
    const/4 v4, 0x0

    .line 122
    const/4 v5, 0x0

    .line 123
    const/4 v6, 0x0

    .line 124
    const/4 v7, 0x0

    .line 125
    const/4 v8, 0x0

    .line 126
    const/4 v9, 0x0

    .line 127
    move/from16 p2, v2

    .line 128
    .line 129
    move-object/from16 p1, v3

    .line 130
    .line 131
    move/from16 p3, v4

    .line 132
    .line 133
    move-object/from16 p6, v5

    .line 134
    .line 135
    move-object/from16 p8, v6

    .line 136
    .line 137
    move/from16 p9, v7

    .line 138
    .line 139
    move/from16 p10, v8

    .line 140
    .line 141
    move-object/from16 p11, v9

    .line 142
    .line 143
    move-object/from16 p7, v25

    .line 144
    .line 145
    move-wide/from16 p4, v27

    .line 146
    .line 147
    invoke-static/range {p1 .. p11}, Lz1/z;->a(Lz1/y;IIJLK1/m;Lz1/B;LK1/f;IILK1/n;)Lz1/y;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    iget-object v3, v0, Lz1/X;->a:Lz1/L;

    .line 152
    .line 153
    if-ne v3, v1, :cond_9

    .line 154
    .line 155
    iget-object v3, v0, Lz1/X;->b:Lz1/y;

    .line 156
    .line 157
    if-ne v3, v2, :cond_9

    .line 158
    .line 159
    return-object v0

    .line 160
    :cond_9
    new-instance v0, Lz1/X;

    .line 161
    .line 162
    invoke-direct {v0, v1, v2}, Lz1/X;-><init>(Lz1/L;Lz1/y;)V

    .line 163
    .line 164
    .line 165
    return-object v0
.end method


# virtual methods
.method public final b()J
    .locals 2

    .line 1
    iget-object p0, p0, Lz1/X;->a:Lz1/L;

    .line 2
    .line 3
    iget-object p0, p0, Lz1/L;->a:LK1/k;

    .line 4
    .line 5
    invoke-interface {p0}, LK1/k;->a()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public final c(Lz1/X;)Z
    .locals 2

    .line 1
    if-eq p0, p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p1, Lz1/X;->b:Lz1/y;

    .line 4
    .line 5
    iget-object v1, p0, Lz1/X;->b:Lz1/y;

    .line 6
    .line 7
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object p0, p0, Lz1/X;->a:Lz1/L;

    .line 14
    .line 15
    iget-object p1, p1, Lz1/X;->a:Lz1/L;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lz1/L;->a(Lz1/L;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 p0, 0x0

    .line 25
    return p0

    .line 26
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 27
    return p0
.end method

.method public final d(Lz1/X;)Lz1/X;
    .locals 3

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    sget-object v0, Lz1/X;->d:Lz1/X;

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Lz1/X;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    new-instance v0, Lz1/X;

    .line 13
    .line 14
    iget-object v1, p0, Lz1/X;->a:Lz1/L;

    .line 15
    .line 16
    iget-object v2, p1, Lz1/X;->a:Lz1/L;

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Lz1/L;->c(Lz1/L;)Lz1/L;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    iget-object p0, p0, Lz1/X;->b:Lz1/y;

    .line 23
    .line 24
    iget-object p1, p1, Lz1/X;->b:Lz1/y;

    .line 25
    .line 26
    invoke-virtual {p0, p1}, Lz1/y;->a(Lz1/y;)Lz1/y;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-direct {v0, v1, p0}, Lz1/X;-><init>(Lz1/L;Lz1/y;)V

    .line 31
    .line 32
    .line 33
    return-object v0

    .line 34
    :cond_1
    :goto_0
    return-object p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lz1/X;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lz1/X;

    .line 12
    .line 13
    iget-object v1, p1, Lz1/X;->a:Lz1/L;

    .line 14
    .line 15
    iget-object v3, p0, Lz1/X;->a:Lz1/L;

    .line 16
    .line 17
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    iget-object v1, p0, Lz1/X;->b:Lz1/y;

    .line 25
    .line 26
    iget-object v3, p1, Lz1/X;->b:Lz1/y;

    .line 27
    .line 28
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_3

    .line 33
    .line 34
    return v2

    .line 35
    :cond_3
    iget-object p0, p0, Lz1/X;->c:Lz1/D;

    .line 36
    .line 37
    iget-object p1, p1, Lz1/X;->c:Lz1/D;

    .line 38
    .line 39
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    if-nez p0, :cond_4

    .line 44
    .line 45
    return v2

    .line 46
    :cond_4
    return v0
.end method

.method public final hashCode()I
    .locals 2

    .line 1
    iget-object v0, p0, Lz1/X;->a:Lz1/L;

    .line 2
    .line 3
    invoke-virtual {v0}, Lz1/L;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-object v1, p0, Lz1/X;->b:Lz1/y;

    .line 10
    .line 11
    invoke-virtual {v1}, Lz1/y;->hashCode()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    add-int/2addr v1, v0

    .line 16
    mul-int/lit8 v1, v1, 0x1f

    .line 17
    .line 18
    iget-object p0, p0, Lz1/X;->c:Lz1/D;

    .line 19
    .line 20
    if-eqz p0, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Lz1/D;->hashCode()I

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 p0, 0x0

    .line 28
    :goto_0
    add-int/2addr v1, p0

    .line 29
    return v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "TextStyle(color="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lz1/X;->b()J

    .line 9
    .line 10
    .line 11
    move-result-wide v1

    .line 12
    invoke-static {v1, v2}, LV0/y;->i(J)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v1, ", brush="

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, Lz1/X;->a:Lz1/L;

    .line 25
    .line 26
    iget-object v2, v1, Lz1/L;->a:LK1/k;

    .line 27
    .line 28
    invoke-interface {v2}, LK1/k;->d()LV0/v;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v2, ", alpha="

    .line 36
    .line 37
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    iget-object v2, v1, Lz1/L;->a:LK1/k;

    .line 41
    .line 42
    invoke-interface {v2}, LK1/k;->getAlpha()F

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string v2, ", fontSize="

    .line 50
    .line 51
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    iget-wide v2, v1, Lz1/L;->b:J

    .line 55
    .line 56
    invoke-static {v2, v3}, LO1/p;->e(J)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v2, ", fontWeight="

    .line 64
    .line 65
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    iget-object v2, v1, Lz1/L;->c:LD1/p;

    .line 69
    .line 70
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string v2, ", fontStyle="

    .line 74
    .line 75
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    iget-object v2, v1, Lz1/L;->d:LD1/n;

    .line 79
    .line 80
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    const-string v2, ", fontSynthesis="

    .line 84
    .line 85
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    iget-object v2, v1, Lz1/L;->e:LD1/o;

    .line 89
    .line 90
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    const-string v2, ", fontFamily="

    .line 94
    .line 95
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    iget-object v2, v1, Lz1/L;->f:LD1/f;

    .line 99
    .line 100
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    const-string v2, ", fontFeatureSettings="

    .line 104
    .line 105
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    iget-object v2, v1, Lz1/L;->g:Ljava/lang/String;

    .line 109
    .line 110
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    const-string v2, ", letterSpacing="

    .line 114
    .line 115
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    iget-wide v2, v1, Lz1/L;->h:J

    .line 119
    .line 120
    invoke-static {v2, v3}, LO1/p;->e(J)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    const-string v2, ", baselineShift="

    .line 128
    .line 129
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    iget-object v2, v1, Lz1/L;->i:LK1/a;

    .line 133
    .line 134
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    const-string v2, ", textGeometricTransform="

    .line 138
    .line 139
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    iget-object v2, v1, Lz1/L;->j:LK1/l;

    .line 143
    .line 144
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    const-string v2, ", localeList="

    .line 148
    .line 149
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    iget-object v2, v1, Lz1/L;->k:LG1/c;

    .line 153
    .line 154
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    const-string v2, ", background="

    .line 158
    .line 159
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    iget-wide v2, v1, Lz1/L;->l:J

    .line 163
    .line 164
    const-string v4, ", textDecoration="

    .line 165
    .line 166
    invoke-static {v2, v3, v4, v0}, LG4/c;->f(JLjava/lang/String;Ljava/lang/StringBuilder;)V

    .line 167
    .line 168
    .line 169
    iget-object v2, v1, Lz1/L;->m:LK1/i;

    .line 170
    .line 171
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    const-string v2, ", shadow="

    .line 175
    .line 176
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    iget-object v2, v1, Lz1/L;->n:LV0/e0;

    .line 180
    .line 181
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    const-string v2, ", drawStyle="

    .line 185
    .line 186
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    iget-object v1, v1, Lz1/L;->p:LX0/f;

    .line 190
    .line 191
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    const-string v1, ", textAlign="

    .line 195
    .line 196
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 197
    .line 198
    .line 199
    iget-object v1, p0, Lz1/X;->b:Lz1/y;

    .line 200
    .line 201
    iget v2, v1, Lz1/y;->a:I

    .line 202
    .line 203
    invoke-static {v2}, LK1/h;->a(I)Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v2

    .line 207
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 208
    .line 209
    .line 210
    const-string v2, ", textDirection="

    .line 211
    .line 212
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 213
    .line 214
    .line 215
    iget v2, v1, Lz1/y;->b:I

    .line 216
    .line 217
    invoke-static {v2}, LK1/j;->a(I)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v2

    .line 221
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    const-string v2, ", lineHeight="

    .line 225
    .line 226
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 227
    .line 228
    .line 229
    iget-wide v2, v1, Lz1/y;->c:J

    .line 230
    .line 231
    invoke-static {v2, v3}, LO1/p;->e(J)Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v2

    .line 235
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 236
    .line 237
    .line 238
    const-string v2, ", textIndent="

    .line 239
    .line 240
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 241
    .line 242
    .line 243
    iget-object v2, v1, Lz1/y;->d:LK1/m;

    .line 244
    .line 245
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 246
    .line 247
    .line 248
    const-string v2, ", platformStyle="

    .line 249
    .line 250
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 251
    .line 252
    .line 253
    iget-object p0, p0, Lz1/X;->c:Lz1/D;

    .line 254
    .line 255
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 256
    .line 257
    .line 258
    const-string p0, ", lineHeightStyle="

    .line 259
    .line 260
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 261
    .line 262
    .line 263
    iget-object p0, v1, Lz1/y;->f:LK1/f;

    .line 264
    .line 265
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 266
    .line 267
    .line 268
    const-string p0, ", lineBreak="

    .line 269
    .line 270
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 271
    .line 272
    .line 273
    iget p0, v1, Lz1/y;->g:I

    .line 274
    .line 275
    invoke-static {p0}, LK1/e;->a(I)Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object p0

    .line 279
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 280
    .line 281
    .line 282
    const-string p0, ", hyphens="

    .line 283
    .line 284
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 285
    .line 286
    .line 287
    iget p0, v1, Lz1/y;->h:I

    .line 288
    .line 289
    invoke-static {p0}, LK1/d;->a(I)Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object p0

    .line 293
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 294
    .line 295
    .line 296
    const-string p0, ", textMotion="

    .line 297
    .line 298
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 299
    .line 300
    .line 301
    iget-object p0, v1, Lz1/y;->i:LK1/n;

    .line 302
    .line 303
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 304
    .line 305
    .line 306
    const/16 p0, 0x29

    .line 307
    .line 308
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 309
    .line 310
    .line 311
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object p0

    .line 315
    return-object p0
.end method
