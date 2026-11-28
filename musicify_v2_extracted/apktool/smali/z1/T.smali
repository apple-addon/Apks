.class public final Lz1/T;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:LD1/f$a;

.field public final b:LO1/c;

.field public final c:LO1/n;

.field public final d:Lbe/C;


# direct methods
.method public constructor <init>(LD1/f$a;LO1/c;LO1/n;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lz1/T;->a:LD1/f$a;

    .line 5
    .line 6
    iput-object p2, p0, Lz1/T;->b:LO1/c;

    .line 7
    .line 8
    iput-object p3, p0, Lz1/T;->c:LO1/n;

    .line 9
    .line 10
    if-lez p4, :cond_0

    .line 11
    .line 12
    new-instance p1, Lbe/C;

    .line 13
    .line 14
    invoke-direct {p1, p4}, Lbe/C;-><init>(I)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    :goto_0
    iput-object p1, p0, Lz1/T;->d:Lbe/C;

    .line 20
    .line 21
    return-void
.end method

.method public static a(Lz1/T;Ljava/lang/String;Lz1/X;IJI)Lz1/Q;
    .locals 12

    .line 1
    and-int/lit8 v1, p6, 0x4

    .line 2
    .line 3
    const/4 v2, 0x1

    .line 4
    if-eqz v1, :cond_0

    .line 5
    .line 6
    move v3, v2

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v1, 0x2

    .line 9
    move v3, v1

    .line 10
    :goto_0
    and-int/lit8 v1, p6, 0x8

    .line 11
    .line 12
    const/4 v4, 0x0

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_1
    move v2, v4

    .line 17
    :goto_1
    and-int/lit8 v1, p6, 0x10

    .line 18
    .line 19
    if-eqz v1, :cond_2

    .line 20
    .line 21
    const v1, 0x7fffffff

    .line 22
    .line 23
    .line 24
    move v5, v1

    .line 25
    goto :goto_2

    .line 26
    :cond_2
    move v5, p3

    .line 27
    :goto_2
    and-int/lit8 v1, p6, 0x20

    .line 28
    .line 29
    if-eqz v1, :cond_3

    .line 30
    .line 31
    const/16 v1, 0xf

    .line 32
    .line 33
    invoke-static {v4, v4, v1}, LO1/b;->b(III)J

    .line 34
    .line 35
    .line 36
    move-result-wide v6

    .line 37
    goto :goto_3

    .line 38
    :cond_3
    move-wide/from16 v6, p4

    .line 39
    .line 40
    :goto_3
    iget-object v8, p0, Lz1/T;->c:LO1/n;

    .line 41
    .line 42
    iget-object v9, p0, Lz1/T;->b:LO1/c;

    .line 43
    .line 44
    iget-object v10, p0, Lz1/T;->a:LD1/f$a;

    .line 45
    .line 46
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    new-instance v1, Lz1/c;

    .line 50
    .line 51
    invoke-direct {v1, p1}, Lz1/c;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    const/16 v11, 0x20

    .line 55
    .line 56
    move-object v0, p0

    .line 57
    move v4, v2

    .line 58
    move-object v2, p2

    .line 59
    invoke-static/range {v0 .. v11}, Lz1/T;->b(Lz1/T;Lz1/c;Lz1/X;IZIJLO1/n;LO1/c;LD1/f$a;I)Lz1/Q;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    return-object v0
.end method

.method public static b(Lz1/T;Lz1/c;Lz1/X;IZIJLO1/n;LO1/c;LD1/f$a;I)Lz1/Q;
    .locals 16

    .line 1
    const/4 v12, 0x4

    .line 2
    and-int/lit8 v0, p11, 0x4

    .line 3
    .line 4
    const/4 v13, 0x1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    move v6, v13

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move/from16 v6, p3

    .line 10
    .line 11
    :goto_0
    sget-object v3, Lbi/x;->a:Lbi/x;

    .line 12
    .line 13
    invoke-virtual/range {p0 .. p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    new-instance v0, Lz1/P;

    .line 17
    .line 18
    move-object/from16 v1, p1

    .line 19
    .line 20
    move-object/from16 v2, p2

    .line 21
    .line 22
    move/from16 v5, p4

    .line 23
    .line 24
    move/from16 v4, p5

    .line 25
    .line 26
    move-wide/from16 v10, p6

    .line 27
    .line 28
    move-object/from16 v8, p8

    .line 29
    .line 30
    move-object/from16 v7, p9

    .line 31
    .line 32
    move-object/from16 v9, p10

    .line 33
    .line 34
    invoke-direct/range {v0 .. v11}, Lz1/P;-><init>(Lz1/c;Lz1/X;Ljava/util/List;IZILO1/c;LO1/n;LD1/f$a;J)V

    .line 35
    .line 36
    .line 37
    move-object v7, v0

    .line 38
    const/4 v0, 0x0

    .line 39
    move-object/from16 v1, p0

    .line 40
    .line 41
    iget-object v8, v1, Lz1/T;->d:Lbe/C;

    .line 42
    .line 43
    if-eqz v8, :cond_4

    .line 44
    .line 45
    new-instance v1, Lz1/k;

    .line 46
    .line 47
    invoke-direct {v1, v7}, Lz1/k;-><init>(Lz1/P;)V

    .line 48
    .line 49
    .line 50
    iget-object v2, v8, Lbe/C;->a:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v2, LF/w;

    .line 53
    .line 54
    if-eqz v2, :cond_1

    .line 55
    .line 56
    invoke-virtual {v2, v1}, LF/w;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    check-cast v1, Lz1/Q;

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_1
    iget-object v2, v8, Lbe/C;->b:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v2, Lz1/k;

    .line 66
    .line 67
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-eqz v1, :cond_4

    .line 72
    .line 73
    iget-object v1, v8, Lbe/C;->c:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v1, Lz1/Q;

    .line 76
    .line 77
    :goto_1
    if-nez v1, :cond_2

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_2
    iget-object v2, v1, Lz1/Q;->b:Lz1/s;

    .line 81
    .line 82
    iget-object v2, v2, Lz1/s;->a:Lz1/t;

    .line 83
    .line 84
    invoke-virtual {v2}, Lz1/t;->a()Z

    .line 85
    .line 86
    .line 87
    move-result v2

    .line 88
    if-eqz v2, :cond_3

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_3
    move-object v0, v1

    .line 92
    :cond_4
    :goto_2
    const/16 v9, 0x20

    .line 93
    .line 94
    const-wide v14, 0xffffffffL

    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    if-eqz v0, :cond_5

    .line 100
    .line 101
    iget-object v0, v0, Lz1/Q;->b:Lz1/s;

    .line 102
    .line 103
    iget v1, v0, Lz1/s;->d:F

    .line 104
    .line 105
    float-to-double v1, v1

    .line 106
    invoke-static {v1, v2}, Ljava/lang/Math;->ceil(D)D

    .line 107
    .line 108
    .line 109
    move-result-wide v1

    .line 110
    double-to-float v1, v1

    .line 111
    float-to-int v1, v1

    .line 112
    iget v2, v0, Lz1/s;->e:F

    .line 113
    .line 114
    float-to-double v2, v2

    .line 115
    invoke-static {v2, v3}, Ljava/lang/Math;->ceil(D)D

    .line 116
    .line 117
    .line 118
    move-result-wide v2

    .line 119
    double-to-float v2, v2

    .line 120
    float-to-int v2, v2

    .line 121
    int-to-long v3, v1

    .line 122
    shl-long/2addr v3, v9

    .line 123
    int-to-long v1, v2

    .line 124
    and-long/2addr v1, v14

    .line 125
    or-long/2addr v1, v3

    .line 126
    invoke-static {v10, v11, v1, v2}, LO1/b;->d(JJ)J

    .line 127
    .line 128
    .line 129
    move-result-wide v1

    .line 130
    new-instance v3, Lz1/Q;

    .line 131
    .line 132
    invoke-direct {v3, v7, v0, v1, v2}, Lz1/Q;-><init>(Lz1/P;Lz1/s;J)V

    .line 133
    .line 134
    .line 135
    return-object v3

    .line 136
    :cond_5
    move-object/from16 v2, p2

    .line 137
    .line 138
    move-object/from16 v0, p8

    .line 139
    .line 140
    invoke-static {v2, v0}, Lz1/Y;->a(Lz1/X;LO1/n;)Lz1/X;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    new-instance v0, Lz1/t;

    .line 145
    .line 146
    move-object/from16 v1, p1

    .line 147
    .line 148
    move-object/from16 v4, p9

    .line 149
    .line 150
    move-object/from16 v5, p10

    .line 151
    .line 152
    invoke-direct/range {v0 .. v5}, Lz1/t;-><init>(Lz1/c;Lz1/X;Ljava/util/List;LO1/c;LD1/f$a;)V

    .line 153
    .line 154
    .line 155
    invoke-static {v10, v11}, LO1/a;->j(J)I

    .line 156
    .line 157
    .line 158
    move-result v1

    .line 159
    const/4 v2, 0x5

    .line 160
    const/4 v3, 0x2

    .line 161
    if-nez p4, :cond_8

    .line 162
    .line 163
    if-ne v6, v3, :cond_6

    .line 164
    .line 165
    goto :goto_3

    .line 166
    :cond_6
    if-ne v6, v12, :cond_7

    .line 167
    .line 168
    goto :goto_3

    .line 169
    :cond_7
    if-ne v6, v2, :cond_9

    .line 170
    .line 171
    :cond_8
    :goto_3
    invoke-static {v10, v11}, LO1/a;->d(J)Z

    .line 172
    .line 173
    .line 174
    move-result v4

    .line 175
    if-eqz v4, :cond_9

    .line 176
    .line 177
    invoke-static {v10, v11}, LO1/a;->h(J)I

    .line 178
    .line 179
    .line 180
    move-result v4

    .line 181
    goto :goto_4

    .line 182
    :cond_9
    const v4, 0x7fffffff

    .line 183
    .line 184
    .line 185
    :goto_4
    if-nez p4, :cond_c

    .line 186
    .line 187
    if-ne v6, v3, :cond_a

    .line 188
    .line 189
    goto :goto_5

    .line 190
    :cond_a
    if-ne v6, v12, :cond_b

    .line 191
    .line 192
    goto :goto_5

    .line 193
    :cond_b
    if-ne v6, v2, :cond_c

    .line 194
    .line 195
    goto :goto_5

    .line 196
    :cond_c
    move/from16 v13, p5

    .line 197
    .line 198
    :goto_5
    if-ne v1, v4, :cond_d

    .line 199
    .line 200
    goto :goto_6

    .line 201
    :cond_d
    invoke-virtual {v0}, Lz1/t;->b()F

    .line 202
    .line 203
    .line 204
    move-result v2

    .line 205
    float-to-double v2, v2

    .line 206
    invoke-static {v2, v3}, Ljava/lang/Math;->ceil(D)D

    .line 207
    .line 208
    .line 209
    move-result-wide v2

    .line 210
    double-to-float v2, v2

    .line 211
    float-to-int v2, v2

    .line 212
    invoke-static {v2, v1, v4}, Lui/j;->h(III)I

    .line 213
    .line 214
    .line 215
    move-result v4

    .line 216
    :goto_6
    new-instance v1, Lz1/s;

    .line 217
    .line 218
    invoke-static {v10, v11}, LO1/a;->g(J)I

    .line 219
    .line 220
    .line 221
    move-result v2

    .line 222
    const/4 v3, 0x0

    .line 223
    invoke-static {v3, v4, v3, v2}, LO1/a$a;->b(IIII)J

    .line 224
    .line 225
    .line 226
    move-result-wide v2

    .line 227
    move-object/from16 p1, v0

    .line 228
    .line 229
    move-object/from16 p0, v1

    .line 230
    .line 231
    move-wide/from16 p2, v2

    .line 232
    .line 233
    move/from16 p5, v6

    .line 234
    .line 235
    move/from16 p4, v13

    .line 236
    .line 237
    invoke-direct/range {p0 .. p5}, Lz1/s;-><init>(Lz1/t;JII)V

    .line 238
    .line 239
    .line 240
    move-object/from16 v0, p0

    .line 241
    .line 242
    new-instance v1, Lz1/Q;

    .line 243
    .line 244
    iget v2, v0, Lz1/s;->d:F

    .line 245
    .line 246
    float-to-double v2, v2

    .line 247
    invoke-static {v2, v3}, Ljava/lang/Math;->ceil(D)D

    .line 248
    .line 249
    .line 250
    move-result-wide v2

    .line 251
    double-to-float v2, v2

    .line 252
    float-to-int v2, v2

    .line 253
    iget v3, v0, Lz1/s;->e:F

    .line 254
    .line 255
    float-to-double v3, v3

    .line 256
    invoke-static {v3, v4}, Ljava/lang/Math;->ceil(D)D

    .line 257
    .line 258
    .line 259
    move-result-wide v3

    .line 260
    double-to-float v3, v3

    .line 261
    float-to-int v3, v3

    .line 262
    int-to-long v4, v2

    .line 263
    shl-long/2addr v4, v9

    .line 264
    int-to-long v2, v3

    .line 265
    and-long/2addr v2, v14

    .line 266
    or-long/2addr v2, v4

    .line 267
    invoke-static {v10, v11, v2, v3}, LO1/b;->d(JJ)J

    .line 268
    .line 269
    .line 270
    move-result-wide v2

    .line 271
    invoke-direct {v1, v7, v0, v2, v3}, Lz1/Q;-><init>(Lz1/P;Lz1/s;J)V

    .line 272
    .line 273
    .line 274
    if-eqz v8, :cond_f

    .line 275
    .line 276
    iget-object v0, v8, Lbe/C;->a:Ljava/lang/Object;

    .line 277
    .line 278
    check-cast v0, LF/w;

    .line 279
    .line 280
    if-eqz v0, :cond_e

    .line 281
    .line 282
    new-instance v2, Lz1/k;

    .line 283
    .line 284
    invoke-direct {v2, v7}, Lz1/k;-><init>(Lz1/P;)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {v0, v2, v1}, LF/w;->d(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 288
    .line 289
    .line 290
    return-object v1

    .line 291
    :cond_e
    new-instance v0, Lz1/k;

    .line 292
    .line 293
    invoke-direct {v0, v7}, Lz1/k;-><init>(Lz1/P;)V

    .line 294
    .line 295
    .line 296
    iput-object v0, v8, Lbe/C;->b:Ljava/lang/Object;

    .line 297
    .line 298
    iput-object v1, v8, Lbe/C;->c:Ljava/lang/Object;

    .line 299
    .line 300
    :cond_f
    return-object v1
.end method
