.class public final Lw0/z3;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:F

.field public static final b:F

.field public static final c:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const/4 v0, 0x2

    .line 2
    int-to-float v0, v0

    .line 3
    sput v0, Lw0/z3;->a:F

    .line 4
    .line 5
    const/16 v1, 0xc

    .line 6
    .line 7
    int-to-float v1, v1

    .line 8
    sput v1, Lw0/z3;->b:F

    .line 9
    .line 10
    sput v0, Lw0/z3;->c:F

    .line 11
    .line 12
    return-void
.end method

.method public static final a(ZLO0/i;ZLw0/x3;Lz0/n;II)V
    .locals 13

    .line 1
    move-object/from16 v4, p3

    .line 2
    .line 3
    const v0, 0x185a72e8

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
    move-result-object v8

    .line 12
    invoke-virtual {v8, p0}, Lz0/q;->c(Z)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v1, 0x2

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const/4 v0, 0x4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v0, v1

    .line 22
    :goto_0
    or-int v0, p5, v0

    .line 23
    .line 24
    and-int/lit8 v2, p6, 0x4

    .line 25
    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    or-int/lit16 v0, v0, 0x180

    .line 29
    .line 30
    goto :goto_2

    .line 31
    :cond_1
    invoke-virtual {v8, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    if-eqz v3, :cond_2

    .line 36
    .line 37
    const/16 v3, 0x100

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_2
    const/16 v3, 0x80

    .line 41
    .line 42
    :goto_1
    or-int/2addr v0, v3

    .line 43
    :goto_2
    and-int/lit8 v3, p6, 0x8

    .line 44
    .line 45
    if-eqz v3, :cond_3

    .line 46
    .line 47
    or-int/lit16 v0, v0, 0xc00

    .line 48
    .line 49
    goto :goto_4

    .line 50
    :cond_3
    invoke-virtual {v8, p2}, Lz0/q;->c(Z)Z

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    if-eqz v6, :cond_4

    .line 55
    .line 56
    const/16 v6, 0x800

    .line 57
    .line 58
    goto :goto_3

    .line 59
    :cond_4
    const/16 v6, 0x400

    .line 60
    .line 61
    :goto_3
    or-int/2addr v0, v6

    .line 62
    :goto_4
    invoke-virtual {v8, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v6

    .line 66
    if-eqz v6, :cond_5

    .line 67
    .line 68
    const/16 v6, 0x4000

    .line 69
    .line 70
    goto :goto_5

    .line 71
    :cond_5
    const/16 v6, 0x2000

    .line 72
    .line 73
    :goto_5
    or-int/2addr v0, v6

    .line 74
    const/high16 v6, 0x30000

    .line 75
    .line 76
    or-int/2addr v0, v6

    .line 77
    const v6, 0x12493

    .line 78
    .line 79
    .line 80
    and-int/2addr v6, v0

    .line 81
    const v7, 0x12492

    .line 82
    .line 83
    .line 84
    const/4 v9, 0x1

    .line 85
    const/4 v11, 0x0

    .line 86
    if-eq v6, v7, :cond_6

    .line 87
    .line 88
    move v6, v9

    .line 89
    goto :goto_6

    .line 90
    :cond_6
    move v6, v11

    .line 91
    :goto_6
    and-int/2addr v0, v9

    .line 92
    invoke-virtual {v8, v0, v6}, Lz0/q;->s(IZ)Z

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    if-eqz v0, :cond_12

    .line 97
    .line 98
    invoke-virtual {v8}, Lz0/q;->z0()V

    .line 99
    .line 100
    .line 101
    and-int/lit8 v0, p5, 0x1

    .line 102
    .line 103
    sget-object v12, LO0/i$a;->a:LO0/i$a;

    .line 104
    .line 105
    if-eqz v0, :cond_8

    .line 106
    .line 107
    invoke-virtual {v8}, Lz0/q;->g0()Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    if-eqz v0, :cond_7

    .line 112
    .line 113
    goto :goto_7

    .line 114
    :cond_7
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 115
    .line 116
    .line 117
    move v0, p2

    .line 118
    goto :goto_9

    .line 119
    :cond_8
    :goto_7
    if-eqz v2, :cond_9

    .line 120
    .line 121
    move-object p1, v12

    .line 122
    :cond_9
    if-eqz v3, :cond_a

    .line 123
    .line 124
    goto :goto_8

    .line 125
    :cond_a
    move v9, p2

    .line 126
    :goto_8
    move v0, v9

    .line 127
    :goto_9
    invoke-virtual {v8}, Lz0/q;->Z()V

    .line 128
    .line 129
    .line 130
    if-eqz p0, :cond_b

    .line 131
    .line 132
    sget v2, Lw0/z3;->b:F

    .line 133
    .line 134
    int-to-float v3, v1

    .line 135
    div-float/2addr v2, v3

    .line 136
    :goto_a
    move v5, v2

    .line 137
    goto :goto_b

    .line 138
    :cond_b
    int-to-float v2, v11

    .line 139
    goto :goto_a

    .line 140
    :goto_b
    sget-object v2, Ly0/A;->FastSpatial:Ly0/A;

    .line 141
    .line 142
    invoke-static {v2, v8}, Lw0/U2;->b(Ly0/A;Lz0/n;)LI/E;

    .line 143
    .line 144
    .line 145
    move-result-object v6

    .line 146
    const/16 v10, 0xc

    .line 147
    .line 148
    const/4 v7, 0x0

    .line 149
    const/4 v9, 0x0

    .line 150
    invoke-static/range {v5 .. v10}, LI/g;->a(FLI/E;Ljava/lang/String;Lz0/n;II)Lz0/D1;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    if-eqz v0, :cond_c

    .line 155
    .line 156
    if-eqz p0, :cond_c

    .line 157
    .line 158
    iget-wide v5, v4, Lw0/x3;->a:J

    .line 159
    .line 160
    goto :goto_c

    .line 161
    :cond_c
    if-eqz v0, :cond_d

    .line 162
    .line 163
    if-nez p0, :cond_d

    .line 164
    .line 165
    iget-wide v5, v4, Lw0/x3;->b:J

    .line 166
    .line 167
    goto :goto_c

    .line 168
    :cond_d
    if-nez v0, :cond_e

    .line 169
    .line 170
    if-eqz p0, :cond_e

    .line 171
    .line 172
    iget-wide v5, v4, Lw0/x3;->c:J

    .line 173
    .line 174
    goto :goto_c

    .line 175
    :cond_e
    iget-wide v5, v4, Lw0/x3;->d:J

    .line 176
    .line 177
    :goto_c
    if-eqz v0, :cond_f

    .line 178
    .line 179
    const v3, 0x47359f1d

    .line 180
    .line 181
    .line 182
    invoke-virtual {v8, v3}, Lz0/q;->P(I)V

    .line 183
    .line 184
    .line 185
    sget-object v3, Ly0/A;->DefaultEffects:Ly0/A;

    .line 186
    .line 187
    invoke-static {v3, v8}, Lw0/U2;->b(Ly0/A;Lz0/n;)LI/E;

    .line 188
    .line 189
    .line 190
    move-result-object v3

    .line 191
    invoke-static {v5, v6, v3, v8}, LH/W0;->a(JLI/E;Lz0/n;)Lz0/D1;

    .line 192
    .line 193
    .line 194
    move-result-object v3

    .line 195
    invoke-virtual {v8, v11}, Lz0/q;->Y(Z)V

    .line 196
    .line 197
    .line 198
    goto :goto_d

    .line 199
    :cond_f
    const v3, 0x4738551a

    .line 200
    .line 201
    .line 202
    invoke-virtual {v8, v3}, Lz0/q;->P(I)V

    .line 203
    .line 204
    .line 205
    new-instance v3, LV0/y;

    .line 206
    .line 207
    invoke-direct {v3, v5, v6}, LV0/y;-><init>(J)V

    .line 208
    .line 209
    .line 210
    invoke-static {v3, v8}, LC4/f;->j(Ljava/lang/Object;Lz0/n;)Lz0/t0;

    .line 211
    .line 212
    .line 213
    move-result-object v3

    .line 214
    invoke-virtual {v8, v11}, Lz0/q;->Y(Z)V

    .line 215
    .line 216
    .line 217
    :goto_d
    invoke-interface {p1, v12}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 218
    .line 219
    .line 220
    move-result-object v5

    .line 221
    invoke-interface {v5, v12}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 222
    .line 223
    .line 224
    move-result-object v5

    .line 225
    sget-object v6, LO0/c$a;->e:LO0/e;

    .line 226
    .line 227
    invoke-static {v5, v6, v1}, LS/f1;->w(LO0/i;LO0/e;I)LO0/i;

    .line 228
    .line 229
    .line 230
    move-result-object v1

    .line 231
    sget v5, Lw0/z3;->a:F

    .line 232
    .line 233
    invoke-static {v1, v5}, LS/O0;->f(LO0/i;F)LO0/i;

    .line 234
    .line 235
    .line 236
    move-result-object v1

    .line 237
    sget v5, Ly0/H;->a:F

    .line 238
    .line 239
    invoke-static {v1, v5}, LS/f1;->k(LO0/i;F)LO0/i;

    .line 240
    .line 241
    .line 242
    move-result-object v1

    .line 243
    invoke-virtual {v8, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 244
    .line 245
    .line 246
    move-result v5

    .line 247
    invoke-virtual {v8, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 248
    .line 249
    .line 250
    move-result v6

    .line 251
    or-int/2addr v5, v6

    .line 252
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 253
    .line 254
    .line 255
    move-result-object v6

    .line 256
    if-nez v5, :cond_10

    .line 257
    .line 258
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 259
    .line 260
    if-ne v6, v5, :cond_11

    .line 261
    .line 262
    :cond_10
    new-instance v6, Lo9/b;

    .line 263
    .line 264
    const/4 v5, 0x1

    .line 265
    invoke-direct {v6, v3, v5, v2}, Lo9/b;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 266
    .line 267
    .line 268
    invoke-virtual {v8, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 269
    .line 270
    .line 271
    :cond_11
    check-cast v6, Loi/l;

    .line 272
    .line 273
    invoke-static {v1, v6, v8, v11}, LH1/n;->c(LO0/i;Loi/l;Lz0/n;I)V

    .line 274
    .line 275
    .line 276
    move v3, v0

    .line 277
    :goto_e
    move-object v2, p1

    .line 278
    goto :goto_f

    .line 279
    :cond_12
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 280
    .line 281
    .line 282
    move v3, p2

    .line 283
    goto :goto_e

    .line 284
    :goto_f
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 285
    .line 286
    .line 287
    move-result-object p1

    .line 288
    if-eqz p1, :cond_13

    .line 289
    .line 290
    new-instance v0, Lw0/y3;

    .line 291
    .line 292
    move v1, p0

    .line 293
    move/from16 v5, p5

    .line 294
    .line 295
    move/from16 v6, p6

    .line 296
    .line 297
    invoke-direct/range {v0 .. v6}, Lw0/y3;-><init>(ZLO0/i;ZLw0/x3;II)V

    .line 298
    .line 299
    .line 300
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 301
    .line 302
    :cond_13
    return-void
.end method
