.class public final Lcom/apple/android/music/settings2/fragment/DiagnosticsFragment;
.super LYb/f;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/apple/android/music/settings2/fragment/DiagnosticsFragment;",
        "LYb/f;",
        "<init>",
        "()V",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LYb/f;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final PageContent(Lz0/n;I)V
    .locals 29

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v3, p1

    .line 4
    .line 5
    const v1, -0x33b11bb4    # -5.423544E7f

    .line 6
    .line 7
    .line 8
    invoke-interface {v3, v1}, Lz0/n;->P(I)V

    .line 9
    .line 10
    .line 11
    sget v1, Lz1/c;->e:I

    .line 12
    .line 13
    const v1, 0x7f140445

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const-string v2, "getString(...)"

    .line 21
    .line 22
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    new-instance v4, Lz1/S;

    .line 26
    .line 27
    new-instance v5, Lz1/L;

    .line 28
    .line 29
    sget-object v6, LRb/n;->d:Lz0/E1;

    .line 30
    .line 31
    invoke-interface {v3, v6}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v7

    .line 35
    check-cast v7, Lbc/a;

    .line 36
    .line 37
    iget-wide v7, v7, Lbc/a;->J:J

    .line 38
    .line 39
    sget-object v22, LK1/i;->c:LK1/i;

    .line 40
    .line 41
    const-wide/16 v20, 0x0

    .line 42
    .line 43
    const/16 v23, 0x0

    .line 44
    .line 45
    move-object v10, v6

    .line 46
    move-wide v6, v7

    .line 47
    const-wide/16 v8, 0x0

    .line 48
    .line 49
    move-object v11, v10

    .line 50
    const/4 v10, 0x0

    .line 51
    move-object v12, v11

    .line 52
    const/4 v11, 0x0

    .line 53
    move-object v13, v12

    .line 54
    const/4 v12, 0x0

    .line 55
    move-object v14, v13

    .line 56
    const/4 v13, 0x0

    .line 57
    move-object v15, v14

    .line 58
    const/4 v14, 0x0

    .line 59
    move-object/from16 v17, v15

    .line 60
    .line 61
    const-wide/16 v15, 0x0

    .line 62
    .line 63
    move-object/from16 v18, v17

    .line 64
    .line 65
    const/16 v17, 0x0

    .line 66
    .line 67
    move-object/from16 v19, v18

    .line 68
    .line 69
    const/16 v18, 0x0

    .line 70
    .line 71
    move-object/from16 v24, v19

    .line 72
    .line 73
    const/16 v19, 0x0

    .line 74
    .line 75
    move-object/from16 v25, v24

    .line 76
    .line 77
    const v24, 0xeffe

    .line 78
    .line 79
    .line 80
    move-object/from16 v26, v25

    .line 81
    .line 82
    invoke-direct/range {v5 .. v24}, Lz1/L;-><init>(JJLD1/p;LD1/n;LD1/o;LD1/f;Ljava/lang/String;JLK1/a;LK1/l;LG1/c;JLK1/i;LV0/e0;I)V

    .line 83
    .line 84
    .line 85
    const/16 v6, 0xe

    .line 86
    .line 87
    invoke-direct {v4, v5, v6}, Lz1/S;-><init>(Lz1/L;I)V

    .line 88
    .line 89
    .line 90
    const/4 v5, 0x4

    .line 91
    invoke-static {v1, v4, v5}, Lz1/n;->a(Ljava/lang/String;Lz1/S;I)Lz1/c;

    .line 92
    .line 93
    .line 94
    move-result-object v6

    .line 95
    invoke-static {v3}, LGj/f;->m(Lz0/n;)Lmh/w;

    .line 96
    .line 97
    .line 98
    move-result-object v7

    .line 99
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 100
    .line 101
    const/4 v4, 0x6

    .line 102
    const/4 v5, 0x0

    .line 103
    invoke-static {v1, v7, v5, v4}, LGj/f;->k(LO0/i;Lmh/w;FI)LO0/i;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    invoke-static {v3}, LK/i1;->b(Lz0/n;)LK/p1;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    const/4 v8, 0x1

    .line 112
    invoke-static {v1, v4, v8, v8}, LK/i1;->c(LO0/i;LK/p1;ZZ)LO0/i;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    sget-object v4, LSb/v;->a:LSb/v;

    .line 117
    .line 118
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 119
    .line 120
    .line 121
    const/4 v4, 0x0

    .line 122
    const/16 v8, 0x186

    .line 123
    .line 124
    const/4 v9, 0x2

    .line 125
    invoke-static {v4, v5, v3, v8, v9}, LSb/v;->e(ZFLz0/n;II)LS/T0;

    .line 126
    .line 127
    .line 128
    move-result-object v8

    .line 129
    invoke-static {v1, v8}, LS/O0;->e(LO0/i;LS/R0;)LO0/i;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    sget-object v8, LRb/n;->c:Lz0/E1;

    .line 134
    .line 135
    invoke-interface {v3, v8}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v8

    .line 139
    check-cast v8, Lbc/l;

    .line 140
    .line 141
    iget v8, v8, Lbc/l;->b:F

    .line 142
    .line 143
    invoke-static {v1, v8, v5, v9}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    sget-object v5, LS/e;->c:LS/e$l;

    .line 148
    .line 149
    sget-object v8, LO0/c$a;->m:LO0/e$a;

    .line 150
    .line 151
    invoke-static {v5, v8, v3, v4}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 152
    .line 153
    .line 154
    move-result-object v4

    .line 155
    invoke-interface {v3}, Lz0/n;->m()J

    .line 156
    .line 157
    .line 158
    move-result-wide v8

    .line 159
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 160
    .line 161
    .line 162
    move-result v5

    .line 163
    invoke-interface {v3}, Lz0/n;->q()Lz0/J0;

    .line 164
    .line 165
    .line 166
    move-result-object v8

    .line 167
    invoke-static {v1, v3}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    sget-object v9, Lo1/g;->I:Lo1/g$a;

    .line 172
    .line 173
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 174
    .line 175
    .line 176
    sget-object v9, Lo1/g$a;->b:Lo1/E$a;

    .line 177
    .line 178
    invoke-interface {v3}, Lz0/n;->k()Lz0/c;

    .line 179
    .line 180
    .line 181
    move-result-object v10

    .line 182
    if-eqz v10, :cond_1

    .line 183
    .line 184
    invoke-interface {v3}, Lz0/n;->G()V

    .line 185
    .line 186
    .line 187
    invoke-interface {v3}, Lz0/n;->g()Z

    .line 188
    .line 189
    .line 190
    move-result v10

    .line 191
    if-eqz v10, :cond_0

    .line 192
    .line 193
    invoke-interface {v3, v9}, Lz0/n;->H(Loi/a;)V

    .line 194
    .line 195
    .line 196
    goto :goto_0

    .line 197
    :cond_0
    invoke-interface {v3}, Lz0/n;->r()V

    .line 198
    .line 199
    .line 200
    :goto_0
    sget-object v9, Lo1/g$a;->f:Lo1/g$a$c;

    .line 201
    .line 202
    invoke-static {v4, v9, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 203
    .line 204
    .line 205
    sget-object v4, Lo1/g$a;->e:Lo1/g$a$e;

    .line 206
    .line 207
    invoke-static {v8, v4, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 208
    .line 209
    .line 210
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 211
    .line 212
    .line 213
    move-result-object v4

    .line 214
    sget-object v5, Lo1/g$a;->g:Lo1/g$a$b;

    .line 215
    .line 216
    invoke-static {v3, v4, v5}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 217
    .line 218
    .line 219
    sget-object v4, Lo1/g$a;->h:Lo1/g$a$a;

    .line 220
    .line 221
    invoke-static {v3, v4}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 222
    .line 223
    .line 224
    sget-object v4, Lo1/g$a;->d:Lo1/g$a$d;

    .line 225
    .line 226
    invoke-static {v1, v4, v3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 227
    .line 228
    .line 229
    sget-object v1, LBa/C;->a:LBa/C;

    .line 230
    .line 231
    const v4, 0x7f140446

    .line 232
    .line 233
    .line 234
    invoke-virtual {v0, v4}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v0

    .line 238
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    const/4 v5, 0x2

    .line 242
    const/4 v2, 0x0

    .line 243
    const/16 v4, 0x180

    .line 244
    .line 245
    move-object/from16 v28, v1

    .line 246
    .line 247
    move-object v1, v0

    .line 248
    move-object/from16 v0, v28

    .line 249
    .line 250
    invoke-virtual/range {v0 .. v5}, LBa/C;->d(Ljava/lang/String;ILz0/n;II)V

    .line 251
    .line 252
    .line 253
    sget-object v0, LRb/n;->e:Lz0/E1;

    .line 254
    .line 255
    invoke-interface {v3, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    move-result-object v0

    .line 259
    check-cast v0, Lbc/g;

    .line 260
    .line 261
    iget-object v0, v0, Lbc/g;->l:Lg8/a;

    .line 262
    .line 263
    invoke-virtual {v0, v3}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 264
    .line 265
    .line 266
    move-result-object v17

    .line 267
    move-object/from16 v13, v26

    .line 268
    .line 269
    invoke-interface {v3, v13}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    check-cast v0, Lbc/a;

    .line 274
    .line 275
    iget-wide v0, v0, Lbc/a;->z:J

    .line 276
    .line 277
    const/16 v16, 0x0

    .line 278
    .line 279
    const/16 v19, 0x0

    .line 280
    .line 281
    move-wide v2, v0

    .line 282
    const/4 v1, 0x0

    .line 283
    const-wide/16 v4, 0x0

    .line 284
    .line 285
    move-object v0, v6

    .line 286
    move-object v8, v7

    .line 287
    const-wide/16 v6, 0x0

    .line 288
    .line 289
    move-object v9, v8

    .line 290
    const/4 v8, 0x0

    .line 291
    move-object v11, v9

    .line 292
    const-wide/16 v9, 0x0

    .line 293
    .line 294
    move-object v12, v11

    .line 295
    const/4 v11, 0x0

    .line 296
    move-object v13, v12

    .line 297
    const/4 v12, 0x0

    .line 298
    move-object v14, v13

    .line 299
    const/4 v13, 0x0

    .line 300
    move-object v15, v14

    .line 301
    const/4 v14, 0x0

    .line 302
    move-object/from16 v18, v15

    .line 303
    .line 304
    const/4 v15, 0x0

    .line 305
    const/16 v20, 0x0

    .line 306
    .line 307
    const v21, 0x3fffa

    .line 308
    .line 309
    .line 310
    move-object/from16 v27, v18

    .line 311
    .line 312
    move-object/from16 v18, p1

    .line 313
    .line 314
    invoke-static/range {v0 .. v21}, Lw0/S5;->c(Lz1/c;LO0/i;JJJLK1/h;JIZIILjava/util/Map;Loi/l;Lz1/X;Lz0/n;III)V

    .line 315
    .line 316
    .line 317
    move-object/from16 v3, v18

    .line 318
    .line 319
    invoke-interface {v3}, Lz0/n;->u()V

    .line 320
    .line 321
    .line 322
    sget-object v0, LRb/n;->b:Lz0/E1;

    .line 323
    .line 324
    move-object/from16 v13, v27

    .line 325
    .line 326
    invoke-virtual {v0, v13}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 327
    .line 328
    .line 329
    move-result-object v0

    .line 330
    sget-object v1, Lcom/apple/android/music/settings2/fragment/q;->a:LH0/h;

    .line 331
    .line 332
    const/16 v2, 0x38

    .line 333
    .line 334
    invoke-static {v0, v1, v3, v2}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 335
    .line 336
    .line 337
    invoke-interface {v3}, Lz0/n;->J()V

    .line 338
    .line 339
    .line 340
    return-void

    .line 341
    :cond_1
    invoke-static {}, LNj/K;->g()V

    .line 342
    .line 343
    .line 344
    const/4 v0, 0x0

    .line 345
    throw v0
.end method
