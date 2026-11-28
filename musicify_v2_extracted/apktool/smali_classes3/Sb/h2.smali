.class public final LSb/h2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/r<",
        "LU/d;",
        "Ljava/lang/Integer;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/settings2/model/b$a;

.field public final synthetic b:LO2/e;

.field public final synthetic c:Lja/E0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings2/model/b$a;LO2/e;Lja/E0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/h2;->a:Lcom/apple/android/music/settings2/model/b$a;

    .line 5
    .line 6
    iput-object p2, p0, LSb/h2;->b:LO2/e;

    .line 7
    .line 8
    iput-object p3, p0, LSb/h2;->c:Lja/E0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LU/d;

    .line 6
    .line 7
    move-object/from16 v2, p2

    .line 8
    .line 9
    check-cast v2, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    move-object/from16 v7, p3

    .line 16
    .line 17
    check-cast v7, Lz0/n;

    .line 18
    .line 19
    move-object/from16 v3, p4

    .line 20
    .line 21
    check-cast v3, Ljava/lang/Number;

    .line 22
    .line 23
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    const-string v4, "$this$items"

    .line 28
    .line 29
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    and-int/lit8 v1, v3, 0x30

    .line 33
    .line 34
    if-nez v1, :cond_1

    .line 35
    .line 36
    invoke-interface {v7, v2}, Lz0/n;->e(I)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_0

    .line 41
    .line 42
    const/16 v1, 0x20

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    const/16 v1, 0x10

    .line 46
    .line 47
    :goto_0
    or-int/2addr v3, v1

    .line 48
    :cond_1
    and-int/lit16 v1, v3, 0x91

    .line 49
    .line 50
    const/16 v3, 0x90

    .line 51
    .line 52
    if-ne v1, v3, :cond_3

    .line 53
    .line 54
    invoke-interface {v7}, Lz0/n;->j()Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-nez v1, :cond_2

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_2
    invoke-interface {v7}, Lz0/n;->I()V

    .line 62
    .line 63
    .line 64
    goto/16 :goto_7

    .line 65
    .line 66
    :cond_3
    :goto_1
    const/4 v1, 0x0

    .line 67
    const/4 v3, 0x1

    .line 68
    if-nez v2, :cond_4

    .line 69
    .line 70
    move v4, v3

    .line 71
    goto :goto_2

    .line 72
    :cond_4
    move v4, v1

    .line 73
    :goto_2
    iget-object v10, v0, LSb/h2;->a:Lcom/apple/android/music/settings2/model/b$a;

    .line 74
    .line 75
    iget-object v5, v10, Lcom/apple/android/music/settings2/model/b$a;->c:Ljava/util/List;

    .line 76
    .line 77
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 78
    .line 79
    .line 80
    move-result v5

    .line 81
    sub-int/2addr v5, v3

    .line 82
    if-ne v2, v5, :cond_5

    .line 83
    .line 84
    move v11, v3

    .line 85
    goto :goto_3

    .line 86
    :cond_5
    move v11, v1

    .line 87
    :goto_3
    const v5, 0x7f070585

    .line 88
    .line 89
    .line 90
    invoke-static {v7, v5}, LE1/M;->f(Lz0/n;I)F

    .line 91
    .line 92
    .line 93
    move-result v13

    .line 94
    sget-object v12, LO0/i$a;->a:LO0/i$a;

    .line 95
    .line 96
    const v5, 0x547595cc

    .line 97
    .line 98
    .line 99
    invoke-interface {v7, v5}, Lz0/n;->P(I)V

    .line 100
    .line 101
    .line 102
    if-eqz v4, :cond_6

    .line 103
    .line 104
    if-eqz v11, :cond_6

    .line 105
    .line 106
    goto :goto_4

    .line 107
    :cond_6
    move v3, v1

    .line 108
    :goto_4
    const v5, 0x7f0700d8

    .line 109
    .line 110
    .line 111
    invoke-static {v7, v5}, LE1/M;->f(Lz0/n;I)F

    .line 112
    .line 113
    .line 114
    move-result v5

    .line 115
    sget-object v6, LV0/a0;->a:LV0/a0$a;

    .line 116
    .line 117
    if-eqz v3, :cond_7

    .line 118
    .line 119
    invoke-static {v5}, La0/h;->a(F)La0/g;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    goto :goto_5

    .line 124
    :cond_7
    const/4 v3, 0x0

    .line 125
    if-eqz v4, :cond_8

    .line 126
    .line 127
    const/16 v4, 0xc

    .line 128
    .line 129
    invoke-static {v5, v5, v3, v3, v4}, La0/h;->b(FFFFI)La0/g;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    goto :goto_5

    .line 134
    :cond_8
    if-eqz v11, :cond_9

    .line 135
    .line 136
    const/4 v4, 0x3

    .line 137
    invoke-static {v3, v3, v5, v5, v4}, La0/h;->b(FFFFI)La0/g;

    .line 138
    .line 139
    .line 140
    move-result-object v3

    .line 141
    goto :goto_5

    .line 142
    :cond_9
    move-object v3, v6

    .line 143
    :goto_5
    invoke-interface {v7}, Lz0/n;->J()V

    .line 144
    .line 145
    .line 146
    invoke-static {v12, v3}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 147
    .line 148
    .line 149
    move-result-object v3

    .line 150
    sget-object v14, LRb/n;->d:Lz0/E1;

    .line 151
    .line 152
    invoke-interface {v7, v14}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v4

    .line 156
    check-cast v4, Lbc/a;

    .line 157
    .line 158
    iget-wide v4, v4, Lbc/a;->q:J

    .line 159
    .line 160
    invoke-static {v3, v4, v5, v6}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 161
    .line 162
    .line 163
    move-result-object v6

    .line 164
    iget-object v15, v10, Lcom/apple/android/music/settings2/model/b$a;->c:Ljava/util/List;

    .line 165
    .line 166
    invoke-interface {v15, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v3

    .line 170
    check-cast v3, Lcom/apple/android/music/settings2/model/b$b;

    .line 171
    .line 172
    const/4 v8, 0x0

    .line 173
    const/4 v9, 0x0

    .line 174
    iget-object v4, v0, LSb/h2;->b:LO2/e;

    .line 175
    .line 176
    iget-object v5, v0, LSb/h2;->c:Lja/E0;

    .line 177
    .line 178
    invoke-static/range {v3 .. v9}, LSb/r2;->a(Lcom/apple/android/music/settings2/model/b$b;LO2/e;Lja/E0;LO0/i;Lz0/n;II)V

    .line 179
    .line 180
    .line 181
    if-nez v11, :cond_c

    .line 182
    .line 183
    iget-boolean v0, v10, Lcom/apple/android/music/settings2/model/b$a;->e:Z

    .line 184
    .line 185
    if-eqz v0, :cond_c

    .line 186
    .line 187
    invoke-interface {v15, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    check-cast v0, Lcom/apple/android/music/settings2/model/b$b;

    .line 192
    .line 193
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/model/b$b;->b()Z

    .line 194
    .line 195
    .line 196
    move-result v0

    .line 197
    if-eqz v0, :cond_c

    .line 198
    .line 199
    const v0, 0x7f0701be

    .line 200
    .line 201
    .line 202
    invoke-static {v7, v0}, LE1/M;->f(Lz0/n;I)F

    .line 203
    .line 204
    .line 205
    move-result v4

    .line 206
    invoke-static {v12, v4}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    sget-object v2, LO0/c$a;->a:LO0/e;

    .line 211
    .line 212
    invoke-static {v2, v1}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 213
    .line 214
    .line 215
    move-result-object v1

    .line 216
    invoke-interface {v7}, Lz0/n;->m()J

    .line 217
    .line 218
    .line 219
    move-result-wide v2

    .line 220
    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    .line 221
    .line 222
    .line 223
    move-result v2

    .line 224
    invoke-interface {v7}, Lz0/n;->q()Lz0/J0;

    .line 225
    .line 226
    .line 227
    move-result-object v3

    .line 228
    invoke-static {v0, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 229
    .line 230
    .line 231
    move-result-object v0

    .line 232
    sget-object v5, Lo1/g;->I:Lo1/g$a;

    .line 233
    .line 234
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 235
    .line 236
    .line 237
    sget-object v5, Lo1/g$a;->b:Lo1/E$a;

    .line 238
    .line 239
    invoke-interface {v7}, Lz0/n;->k()Lz0/c;

    .line 240
    .line 241
    .line 242
    move-result-object v6

    .line 243
    if-eqz v6, :cond_b

    .line 244
    .line 245
    invoke-interface {v7}, Lz0/n;->G()V

    .line 246
    .line 247
    .line 248
    invoke-interface {v7}, Lz0/n;->g()Z

    .line 249
    .line 250
    .line 251
    move-result v6

    .line 252
    if-eqz v6, :cond_a

    .line 253
    .line 254
    invoke-interface {v7, v5}, Lz0/n;->H(Loi/a;)V

    .line 255
    .line 256
    .line 257
    goto :goto_6

    .line 258
    :cond_a
    invoke-interface {v7}, Lz0/n;->r()V

    .line 259
    .line 260
    .line 261
    :goto_6
    sget-object v5, Lo1/g$a;->f:Lo1/g$a$c;

    .line 262
    .line 263
    invoke-static {v1, v5, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 264
    .line 265
    .line 266
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 267
    .line 268
    invoke-static {v3, v1, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 269
    .line 270
    .line 271
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 272
    .line 273
    .line 274
    move-result-object v1

    .line 275
    sget-object v2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 276
    .line 277
    invoke-static {v7, v1, v2}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 278
    .line 279
    .line 280
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 281
    .line 282
    invoke-static {v7, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 283
    .line 284
    .line 285
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 286
    .line 287
    invoke-static {v0, v1, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 288
    .line 289
    .line 290
    invoke-interface {v7, v14}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object v0

    .line 294
    check-cast v0, Lbc/a;

    .line 295
    .line 296
    iget-wide v5, v0, Lbc/a;->q:J

    .line 297
    .line 298
    const/4 v3, 0x0

    .line 299
    const/4 v8, 0x0

    .line 300
    const/4 v9, 0x1

    .line 301
    invoke-static/range {v3 .. v9}, Lw0/C1;->a(LO0/i;FJLz0/n;II)V

    .line 302
    .line 303
    .line 304
    const/16 v16, 0x0

    .line 305
    .line 306
    const/16 v17, 0xa

    .line 307
    .line 308
    move-object v0, v14

    .line 309
    const/4 v14, 0x0

    .line 310
    iget v15, v10, Lcom/apple/android/music/settings2/model/b$a;->f:F

    .line 311
    .line 312
    invoke-static/range {v12 .. v17}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 313
    .line 314
    .line 315
    move-result-object v3

    .line 316
    invoke-interface {v7, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 317
    .line 318
    .line 319
    move-result-object v0

    .line 320
    check-cast v0, Lbc/a;

    .line 321
    .line 322
    iget-wide v5, v0, Lbc/a;->G:J

    .line 323
    .line 324
    const/4 v8, 0x0

    .line 325
    const/4 v9, 0x0

    .line 326
    invoke-static/range {v3 .. v9}, Lw0/C1;->a(LO0/i;FJLz0/n;II)V

    .line 327
    .line 328
    .line 329
    invoke-interface {v7}, Lz0/n;->u()V

    .line 330
    .line 331
    .line 332
    goto :goto_7

    .line 333
    :cond_b
    invoke-static {}, LNj/K;->g()V

    .line 334
    .line 335
    .line 336
    const/4 v0, 0x0

    .line 337
    throw v0

    .line 338
    :cond_c
    :goto_7
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 339
    .line 340
    return-object v0
.end method
