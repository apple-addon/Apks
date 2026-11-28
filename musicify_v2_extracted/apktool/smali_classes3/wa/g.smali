.class public final Lwa/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Loi/p;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lwa/g;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lwa/g;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lwa/g;->c:Loi/p;

    .line 9
    .line 10
    iput-object p4, p0, Lwa/g;->d:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v6, p1

    .line 4
    .line 5
    check-cast v6, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x3

    .line 16
    and-int/2addr v1, v2

    .line 17
    const/4 v3, 0x2

    .line 18
    if-ne v1, v3, :cond_1

    .line 19
    .line 20
    invoke-interface {v6}, Lz0/n;->j()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface {v6}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_3

    .line 31
    .line 32
    :cond_1
    :goto_0
    sget-object v1, LS/q;->a:LS/q;

    .line 33
    .line 34
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 35
    .line 36
    sget-object v4, LO0/c$a;->e:LO0/e;

    .line 37
    .line 38
    invoke-virtual {v1, v3, v4}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    sget-object v4, LO0/c$a;->n:LO0/e$a;

    .line 43
    .line 44
    sget-object v5, LS/e;->c:LS/e$l;

    .line 45
    .line 46
    const/16 v7, 0x30

    .line 47
    .line 48
    invoke-static {v5, v4, v6, v7}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    invoke-interface {v6}, Lz0/n;->m()J

    .line 53
    .line 54
    .line 55
    move-result-wide v7

    .line 56
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    invoke-interface {v6}, Lz0/n;->q()Lz0/J0;

    .line 61
    .line 62
    .line 63
    move-result-object v7

    .line 64
    invoke-static {v1, v6}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    sget-object v8, Lo1/g;->I:Lo1/g$a;

    .line 69
    .line 70
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    sget-object v8, Lo1/g$a;->b:Lo1/E$a;

    .line 74
    .line 75
    invoke-interface {v6}, Lz0/n;->k()Lz0/c;

    .line 76
    .line 77
    .line 78
    move-result-object v9

    .line 79
    const/4 v10, 0x0

    .line 80
    if-eqz v9, :cond_7

    .line 81
    .line 82
    invoke-interface {v6}, Lz0/n;->G()V

    .line 83
    .line 84
    .line 85
    invoke-interface {v6}, Lz0/n;->g()Z

    .line 86
    .line 87
    .line 88
    move-result v9

    .line 89
    if-eqz v9, :cond_2

    .line 90
    .line 91
    invoke-interface {v6, v8}, Lz0/n;->H(Loi/a;)V

    .line 92
    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_2
    invoke-interface {v6}, Lz0/n;->r()V

    .line 96
    .line 97
    .line 98
    :goto_1
    sget-object v8, Lo1/g$a;->f:Lo1/g$a$c;

    .line 99
    .line 100
    invoke-static {v4, v8, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 101
    .line 102
    .line 103
    sget-object v4, Lo1/g$a;->e:Lo1/g$a$e;

    .line 104
    .line 105
    invoke-static {v7, v4, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 106
    .line 107
    .line 108
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 109
    .line 110
    .line 111
    move-result-object v4

    .line 112
    sget-object v5, Lo1/g$a;->g:Lo1/g$a$b;

    .line 113
    .line 114
    invoke-static {v6, v4, v5}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 115
    .line 116
    .line 117
    sget-object v4, Lo1/g$a;->h:Lo1/g$a$a;

    .line 118
    .line 119
    invoke-static {v6, v4}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 120
    .line 121
    .line 122
    sget-object v4, Lo1/g$a;->d:Lo1/g$a$d;

    .line 123
    .line 124
    invoke-static {v1, v4, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 125
    .line 126
    .line 127
    const v1, 0x1b221b3d

    .line 128
    .line 129
    .line 130
    invoke-interface {v6, v1}, Lz0/n;->P(I)V

    .line 131
    .line 132
    .line 133
    iget-object v1, v0, Lwa/g;->a:Ljava/lang/String;

    .line 134
    .line 135
    if-eqz v1, :cond_3

    .line 136
    .line 137
    sget-object v4, LRb/n;->c:Lz0/E1;

    .line 138
    .line 139
    invoke-interface {v6, v4}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v4

    .line 143
    check-cast v4, Lbc/l;

    .line 144
    .line 145
    iget v4, v4, Lbc/l;->j:F

    .line 146
    .line 147
    invoke-static {v3, v4}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 148
    .line 149
    .line 150
    move-result-object v4

    .line 151
    sget v5, Lz1/c;->e:I

    .line 152
    .line 153
    invoke-static {v1, v6}, Lcom/apple/android/music/replayinapp/q;->c(Ljava/lang/String;Lz0/n;)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v5

    .line 157
    const/4 v7, 0x6

    .line 158
    invoke-static {v5, v10, v7}, Lz1/n;->a(Ljava/lang/String;Lz1/S;I)Lz1/c;

    .line 159
    .line 160
    .line 161
    move-result-object v5

    .line 162
    sget-object v7, LRb/n;->e:Lz0/E1;

    .line 163
    .line 164
    invoke-interface {v6, v7}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v7

    .line 168
    check-cast v7, Lbc/g;

    .line 169
    .line 170
    iget-object v7, v7, Lbc/g;->b:Lg8/a;

    .line 171
    .line 172
    invoke-virtual {v7, v6}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 173
    .line 174
    .line 175
    move-result-object v18

    .line 176
    sget-object v7, LRb/n;->d:Lz0/E1;

    .line 177
    .line 178
    invoke-interface {v6, v7}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v7

    .line 182
    check-cast v7, Lbc/a;

    .line 183
    .line 184
    iget-wide v7, v7, Lbc/a;->z:J

    .line 185
    .line 186
    sget v9, Lwa/i;->a:F

    .line 187
    .line 188
    const v9, 0x3f333333    # 0.7f

    .line 189
    .line 190
    .line 191
    invoke-static {v7, v8, v9}, LV0/y;->b(JF)J

    .line 192
    .line 193
    .line 194
    move-result-wide v7

    .line 195
    new-instance v9, LK1/h;

    .line 196
    .line 197
    invoke-direct {v9, v2}, LK1/h;-><init>(I)V

    .line 198
    .line 199
    .line 200
    const/16 v21, 0x0

    .line 201
    .line 202
    const v22, 0x3fbf8

    .line 203
    .line 204
    .line 205
    move-object v2, v1

    .line 206
    move-object v1, v5

    .line 207
    move-object/from16 v19, v6

    .line 208
    .line 209
    const-wide/16 v5, 0x0

    .line 210
    .line 211
    move-object v11, v2

    .line 212
    move-object v10, v3

    .line 213
    move-object v2, v4

    .line 214
    move-wide v3, v7

    .line 215
    const-wide/16 v7, 0x0

    .line 216
    .line 217
    move-object v12, v10

    .line 218
    move-object v13, v11

    .line 219
    const-wide/16 v10, 0x0

    .line 220
    .line 221
    move-object v14, v12

    .line 222
    const/4 v12, 0x0

    .line 223
    move-object v15, v13

    .line 224
    const/4 v13, 0x0

    .line 225
    move-object/from16 v16, v14

    .line 226
    .line 227
    const/4 v14, 0x0

    .line 228
    move-object/from16 v17, v15

    .line 229
    .line 230
    const/4 v15, 0x0

    .line 231
    move-object/from16 v20, v16

    .line 232
    .line 233
    const/16 v16, 0x0

    .line 234
    .line 235
    move-object/from16 v23, v17

    .line 236
    .line 237
    const/16 v17, 0x0

    .line 238
    .line 239
    move-object/from16 v24, v20

    .line 240
    .line 241
    const/16 v20, 0x0

    .line 242
    .line 243
    move-object/from16 v25, v23

    .line 244
    .line 245
    invoke-static/range {v1 .. v22}, Lw0/S5;->c(Lz1/c;LO0/i;JJJLK1/h;JIZIILjava/util/Map;Loi/l;Lz1/X;Lz0/n;III)V

    .line 246
    .line 247
    .line 248
    move-object/from16 v6, v19

    .line 249
    .line 250
    goto :goto_2

    .line 251
    :cond_3
    move-object/from16 v25, v1

    .line 252
    .line 253
    move-object/from16 v24, v3

    .line 254
    .line 255
    :goto_2
    invoke-interface {v6}, Lz0/n;->J()V

    .line 256
    .line 257
    .line 258
    const v1, 0x1b2266f6

    .line 259
    .line 260
    .line 261
    invoke-interface {v6, v1}, Lz0/n;->P(I)V

    .line 262
    .line 263
    .line 264
    iget-object v1, v0, Lwa/g;->b:Ljava/lang/String;

    .line 265
    .line 266
    if-eqz v1, :cond_6

    .line 267
    .line 268
    sget v9, Lwa/i;->b:F

    .line 269
    .line 270
    const/4 v8, 0x0

    .line 271
    const/16 v12, 0xd

    .line 272
    .line 273
    const/4 v10, 0x0

    .line 274
    const/4 v11, 0x0

    .line 275
    move-object/from16 v7, v24

    .line 276
    .line 277
    invoke-static/range {v7 .. v12}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 278
    .line 279
    .line 280
    move-result-object v2

    .line 281
    sget-object v3, LRb/n;->d:Lz0/E1;

    .line 282
    .line 283
    invoke-interface {v6, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 284
    .line 285
    .line 286
    move-result-object v3

    .line 287
    check-cast v3, Lbc/a;

    .line 288
    .line 289
    iget-wide v3, v3, Lbc/a;->a:J

    .line 290
    .line 291
    const v5, 0x3e4ccccd    # 0.2f

    .line 292
    .line 293
    .line 294
    invoke-static {v3, v4, v5}, LV0/y;->b(JF)J

    .line 295
    .line 296
    .line 297
    move-result-wide v3

    .line 298
    const v5, 0x1b229b5c

    .line 299
    .line 300
    .line 301
    invoke-interface {v6, v5}, Lz0/n;->P(I)V

    .line 302
    .line 303
    .line 304
    iget-object v5, v0, Lwa/g;->c:Loi/p;

    .line 305
    .line 306
    invoke-interface {v6, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 307
    .line 308
    .line 309
    move-result v7

    .line 310
    iget-object v0, v0, Lwa/g;->d:Ljava/lang/String;

    .line 311
    .line 312
    invoke-interface {v6, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 313
    .line 314
    .line 315
    move-result v8

    .line 316
    or-int/2addr v7, v8

    .line 317
    move-object/from16 v13, v25

    .line 318
    .line 319
    invoke-interface {v6, v13}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 320
    .line 321
    .line 322
    move-result v8

    .line 323
    or-int/2addr v7, v8

    .line 324
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 325
    .line 326
    .line 327
    move-result-object v8

    .line 328
    if-nez v7, :cond_4

    .line 329
    .line 330
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 331
    .line 332
    if-ne v8, v7, :cond_5

    .line 333
    .line 334
    :cond_4
    new-instance v8, Lwa/f;

    .line 335
    .line 336
    invoke-direct {v8, v5, v0, v13}, Lwa/f;-><init>(Loi/p;Ljava/lang/String;Ljava/lang/String;)V

    .line 337
    .line 338
    .line 339
    invoke-interface {v6, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 340
    .line 341
    .line 342
    :cond_5
    move-object v5, v8

    .line 343
    check-cast v5, Loi/a;

    .line 344
    .line 345
    invoke-interface {v6}, Lz0/n;->J()V

    .line 346
    .line 347
    .line 348
    move-object v0, v2

    .line 349
    const v2, 0x7f0803b6

    .line 350
    .line 351
    .line 352
    const/16 v7, 0x186

    .line 353
    .line 354
    invoke-static/range {v0 .. v7}, LSb/m3;->a(LO0/i;Ljava/lang/String;IJLoi/a;Lz0/n;I)V

    .line 355
    .line 356
    .line 357
    :cond_6
    move-object/from16 v19, v6

    .line 358
    .line 359
    invoke-interface/range {v19 .. v19}, Lz0/n;->J()V

    .line 360
    .line 361
    .line 362
    invoke-interface/range {v19 .. v19}, Lz0/n;->u()V

    .line 363
    .line 364
    .line 365
    :goto_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 366
    .line 367
    return-object v0

    .line 368
    :cond_7
    invoke-static {}, LNj/K;->g()V

    .line 369
    .line 370
    .line 371
    throw v10
.end method
