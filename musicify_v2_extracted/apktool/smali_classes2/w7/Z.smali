.class public final Lw7/Z;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(JLjava/lang/String;Lz0/n;I)V
    .locals 9

    .line 1
    const v0, 0x70473cf2

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v6

    .line 8
    invoke-virtual {v6, p2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p3

    .line 12
    if-eqz p3, :cond_0

    .line 13
    .line 14
    const/4 p3, 0x4

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p3, 0x2

    .line 17
    :goto_0
    or-int/2addr p3, p4

    .line 18
    or-int/lit8 p3, p3, 0x30

    .line 19
    .line 20
    and-int/lit8 p3, p3, 0x13

    .line 21
    .line 22
    const/16 v0, 0x12

    .line 23
    .line 24
    if-ne p3, v0, :cond_2

    .line 25
    .line 26
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 27
    .line 28
    .line 29
    move-result p3

    .line 30
    if-nez p3, :cond_1

    .line 31
    .line 32
    goto :goto_2

    .line 33
    :cond_1
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 34
    .line 35
    .line 36
    :goto_1
    move-wide v4, p0

    .line 37
    goto :goto_3

    .line 38
    :cond_2
    :goto_2
    sget-wide p0, LV0/y;->f:J

    .line 39
    .line 40
    sget p3, Lw7/i0;->a:I

    .line 41
    .line 42
    invoke-static {p0, p1}, LV0/y;->i(J)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    sget-object p3, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 46
    .line 47
    invoke-virtual {v6, p3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p3

    .line 51
    check-cast p3, Landroid/content/Context;

    .line 52
    .line 53
    new-instance v0, Li6/g$a;

    .line 54
    .line 55
    invoke-direct {v0, p3}, Li6/g$a;-><init>(Landroid/content/Context;)V

    .line 56
    .line 57
    .line 58
    iput-object p2, v0, Li6/g$a;->c:Ljava/lang/Object;

    .line 59
    .line 60
    sget-object p3, Lj6/f;->FIT:Lj6/f;

    .line 61
    .line 62
    iput-object p3, v0, Li6/g$a;->t:Lj6/f;

    .line 63
    .line 64
    invoke-virtual {v0}, Li6/g$a;->a()Li6/g;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    sget-object v4, Lm1/k$a;->b:Lm1/k$a$e;

    .line 69
    .line 70
    const/4 v5, 0x0

    .line 71
    const v7, 0x180030

    .line 72
    .line 73
    .line 74
    const/4 v2, 0x0

    .line 75
    const/4 v3, 0x0

    .line 76
    const/16 v8, 0xfbc

    .line 77
    .line 78
    invoke-static/range {v1 .. v8}, LY5/r;->b(Ljava/lang/Object;Ljava/lang/String;LO0/i;Lm1/k;LV0/r;Lz0/n;II)V

    .line 79
    .line 80
    .line 81
    goto :goto_1

    .line 82
    :goto_3
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    if-eqz p0, :cond_3

    .line 87
    .line 88
    new-instance v0, LSb/O0;

    .line 89
    .line 90
    const/4 v3, 0x1

    .line 91
    move-object v1, p2

    .line 92
    move v2, p4

    .line 93
    invoke-direct/range {v0 .. v5}, LSb/O0;-><init>(Ljava/lang/Object;IIJ)V

    .line 94
    .line 95
    .line 96
    iput-object v0, p0, Lz0/S0;->d:Loi/p;

    .line 97
    .line 98
    :cond_3
    return-void
.end method

.method public static final b(ILO0/i;Ljava/util/List;Lz0/n;)V
    .locals 17

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    move-object/from16 v2, p2

    .line 4
    .line 5
    const-string v3, "modifier"

    .line 6
    .line 7
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v3, "legacyArtwork"

    .line 11
    .line 12
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const v3, 0x1c31c2d6

    .line 16
    .line 17
    .line 18
    move-object/from16 v4, p3

    .line 19
    .line 20
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    and-int/lit8 v4, p0, 0x6

    .line 25
    .line 26
    const/4 v6, 0x4

    .line 27
    if-nez v4, :cond_1

    .line 28
    .line 29
    invoke-virtual {v3, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-eqz v4, :cond_0

    .line 34
    .line 35
    move v4, v6

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 v4, 0x2

    .line 38
    :goto_0
    or-int v4, p0, v4

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    move/from16 v4, p0

    .line 42
    .line 43
    :goto_1
    and-int/lit8 v7, p0, 0x30

    .line 44
    .line 45
    if-nez v7, :cond_3

    .line 46
    .line 47
    invoke-virtual {v3, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v7

    .line 51
    if-eqz v7, :cond_2

    .line 52
    .line 53
    const/16 v7, 0x20

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_2
    const/16 v7, 0x10

    .line 57
    .line 58
    :goto_2
    or-int/2addr v4, v7

    .line 59
    :cond_3
    and-int/lit8 v4, v4, 0x13

    .line 60
    .line 61
    const/16 v7, 0x12

    .line 62
    .line 63
    if-ne v4, v7, :cond_5

    .line 64
    .line 65
    invoke-virtual {v3}, Lz0/q;->j()Z

    .line 66
    .line 67
    .line 68
    move-result v4

    .line 69
    if-nez v4, :cond_4

    .line 70
    .line 71
    goto :goto_3

    .line 72
    :cond_4
    invoke-virtual {v3}, Lz0/q;->I()V

    .line 73
    .line 74
    .line 75
    goto/16 :goto_7

    .line 76
    .line 77
    :cond_5
    :goto_3
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 78
    .line 79
    .line 80
    move-result v4

    .line 81
    if-ge v4, v6, :cond_6

    .line 82
    .line 83
    goto/16 :goto_7

    .line 84
    .line 85
    :cond_6
    const/16 v4, 0xb4

    .line 86
    .line 87
    int-to-float v4, v4

    .line 88
    invoke-static {v1, v4}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    sget-object v6, LS/e;->c:LS/e$l;

    .line 93
    .line 94
    sget-object v7, LO0/c$a;->m:LO0/e$a;

    .line 95
    .line 96
    const/4 v8, 0x0

    .line 97
    invoke-static {v6, v7, v3, v8}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 98
    .line 99
    .line 100
    move-result-object v6

    .line 101
    iget-wide v9, v3, Lz0/q;->T:J

    .line 102
    .line 103
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    .line 104
    .line 105
    .line 106
    move-result v7

    .line 107
    invoke-virtual {v3}, Lz0/q;->T()Lz0/J0;

    .line 108
    .line 109
    .line 110
    move-result-object v9

    .line 111
    invoke-static {v4, v3}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 112
    .line 113
    .line 114
    move-result-object v4

    .line 115
    sget-object v10, Lo1/g;->I:Lo1/g$a;

    .line 116
    .line 117
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 118
    .line 119
    .line 120
    sget-object v10, Lo1/g$a;->b:Lo1/E$a;

    .line 121
    .line 122
    invoke-virtual {v3}, Lz0/q;->G()V

    .line 123
    .line 124
    .line 125
    iget-boolean v11, v3, Lz0/q;->S:Z

    .line 126
    .line 127
    if-eqz v11, :cond_7

    .line 128
    .line 129
    invoke-virtual {v3, v10}, Lz0/q;->H(Loi/a;)V

    .line 130
    .line 131
    .line 132
    goto :goto_4

    .line 133
    :cond_7
    invoke-virtual {v3}, Lz0/q;->r()V

    .line 134
    .line 135
    .line 136
    :goto_4
    sget-object v11, Lo1/g$a;->f:Lo1/g$a$c;

    .line 137
    .line 138
    invoke-static {v6, v11, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 139
    .line 140
    .line 141
    sget-object v6, Lo1/g$a;->e:Lo1/g$a$e;

    .line 142
    .line 143
    invoke-static {v9, v6, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 144
    .line 145
    .line 146
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 147
    .line 148
    .line 149
    move-result-object v7

    .line 150
    sget-object v9, Lo1/g$a;->g:Lo1/g$a$b;

    .line 151
    .line 152
    invoke-static {v3, v7, v9}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 153
    .line 154
    .line 155
    sget-object v7, Lo1/g$a;->h:Lo1/g$a$a;

    .line 156
    .line 157
    invoke-static {v3, v7}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 158
    .line 159
    .line 160
    sget-object v12, Lo1/g$a;->d:Lo1/g$a$d;

    .line 161
    .line 162
    invoke-static {v4, v12, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 163
    .line 164
    .line 165
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 166
    .line 167
    sget-object v13, LS/e;->a:LS/e$k;

    .line 168
    .line 169
    sget-object v14, LO0/c$a;->j:LO0/e$b;

    .line 170
    .line 171
    invoke-static {v13, v14, v3, v8}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 172
    .line 173
    .line 174
    move-result-object v15

    .line 175
    move-object/from16 v16, v9

    .line 176
    .line 177
    iget-wide v8, v3, Lz0/q;->T:J

    .line 178
    .line 179
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 180
    .line 181
    .line 182
    move-result v8

    .line 183
    invoke-virtual {v3}, Lz0/q;->T()Lz0/J0;

    .line 184
    .line 185
    .line 186
    move-result-object v9

    .line 187
    invoke-static {v4, v3}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 188
    .line 189
    .line 190
    move-result-object v5

    .line 191
    invoke-virtual {v3}, Lz0/q;->G()V

    .line 192
    .line 193
    .line 194
    iget-boolean v0, v3, Lz0/q;->S:Z

    .line 195
    .line 196
    if-eqz v0, :cond_8

    .line 197
    .line 198
    invoke-virtual {v3, v10}, Lz0/q;->H(Loi/a;)V

    .line 199
    .line 200
    .line 201
    goto :goto_5

    .line 202
    :cond_8
    invoke-virtual {v3}, Lz0/q;->r()V

    .line 203
    .line 204
    .line 205
    :goto_5
    invoke-static {v15, v11, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 206
    .line 207
    .line 208
    invoke-static {v9, v6, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 209
    .line 210
    .line 211
    move-object/from16 v0, v16

    .line 212
    .line 213
    invoke-static {v8, v3, v0, v3, v7}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 214
    .line 215
    .line 216
    invoke-static {v5, v12, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 217
    .line 218
    .line 219
    const/4 v5, 0x0

    .line 220
    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object v8

    .line 224
    check-cast v8, Ljava/lang/String;

    .line 225
    .line 226
    move-object/from16 v16, v0

    .line 227
    .line 228
    const-wide/16 v0, 0x0

    .line 229
    .line 230
    invoke-static {v0, v1, v8, v3, v5}, Lw7/Z;->a(JLjava/lang/String;Lz0/n;I)V

    .line 231
    .line 232
    .line 233
    const/4 v8, 0x1

    .line 234
    invoke-interface {v2, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object v9

    .line 238
    check-cast v9, Ljava/lang/String;

    .line 239
    .line 240
    invoke-static {v0, v1, v9, v3, v5}, Lw7/Z;->a(JLjava/lang/String;Lz0/n;I)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {v3, v8}, Lz0/q;->Y(Z)V

    .line 244
    .line 245
    .line 246
    invoke-static {v13, v14, v3, v5}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 247
    .line 248
    .line 249
    move-result-object v9

    .line 250
    iget-wide v13, v3, Lz0/q;->T:J

    .line 251
    .line 252
    invoke-static {v13, v14}, Ljava/lang/Long;->hashCode(J)I

    .line 253
    .line 254
    .line 255
    move-result v5

    .line 256
    invoke-virtual {v3}, Lz0/q;->T()Lz0/J0;

    .line 257
    .line 258
    .line 259
    move-result-object v13

    .line 260
    invoke-static {v4, v3}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 261
    .line 262
    .line 263
    move-result-object v4

    .line 264
    invoke-virtual {v3}, Lz0/q;->G()V

    .line 265
    .line 266
    .line 267
    iget-boolean v14, v3, Lz0/q;->S:Z

    .line 268
    .line 269
    if-eqz v14, :cond_9

    .line 270
    .line 271
    invoke-virtual {v3, v10}, Lz0/q;->H(Loi/a;)V

    .line 272
    .line 273
    .line 274
    goto :goto_6

    .line 275
    :cond_9
    invoke-virtual {v3}, Lz0/q;->r()V

    .line 276
    .line 277
    .line 278
    :goto_6
    invoke-static {v9, v11, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 279
    .line 280
    .line 281
    invoke-static {v13, v6, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 282
    .line 283
    .line 284
    move-object/from16 v6, v16

    .line 285
    .line 286
    invoke-static {v5, v3, v6, v3, v7}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 287
    .line 288
    .line 289
    invoke-static {v4, v12, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 290
    .line 291
    .line 292
    const/4 v4, 0x2

    .line 293
    invoke-interface {v2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 294
    .line 295
    .line 296
    move-result-object v4

    .line 297
    check-cast v4, Ljava/lang/String;

    .line 298
    .line 299
    const/4 v5, 0x0

    .line 300
    invoke-static {v0, v1, v4, v3, v5}, Lw7/Z;->a(JLjava/lang/String;Lz0/n;I)V

    .line 301
    .line 302
    .line 303
    const/4 v4, 0x3

    .line 304
    invoke-interface {v2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 305
    .line 306
    .line 307
    move-result-object v4

    .line 308
    check-cast v4, Ljava/lang/String;

    .line 309
    .line 310
    invoke-static {v0, v1, v4, v3, v5}, Lw7/Z;->a(JLjava/lang/String;Lz0/n;I)V

    .line 311
    .line 312
    .line 313
    invoke-virtual {v3, v8}, Lz0/q;->Y(Z)V

    .line 314
    .line 315
    .line 316
    invoke-virtual {v3, v8}, Lz0/q;->Y(Z)V

    .line 317
    .line 318
    .line 319
    :goto_7
    invoke-virtual {v3}, Lz0/q;->a0()Lz0/S0;

    .line 320
    .line 321
    .line 322
    move-result-object v0

    .line 323
    if-eqz v0, :cond_a

    .line 324
    .line 325
    new-instance v1, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/l;

    .line 326
    .line 327
    const/4 v3, 0x1

    .line 328
    move/from16 v4, p0

    .line 329
    .line 330
    move-object/from16 v5, p1

    .line 331
    .line 332
    invoke-direct {v1, v4, v3, v5, v2}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/l;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 333
    .line 334
    .line 335
    iput-object v1, v0, Lz0/S0;->d:Loi/p;

    .line 336
    .line 337
    :cond_a
    return-void
.end method
