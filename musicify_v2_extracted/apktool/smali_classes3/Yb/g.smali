.class public final LYb/g;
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
.field public final synthetic a:LYb/f;


# direct methods
.method public constructor <init>(LYb/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LYb/g;->a:LYb/f;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    and-int/lit8 p1, p1, 0x3

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    if-ne p1, p2, :cond_1

    .line 14
    .line 15
    invoke-interface {v4}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v4}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto/16 :goto_3

    .line 26
    .line 27
    :cond_1
    :goto_0
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 28
    .line 29
    sget-object p2, LO0/c$a;->a:LO0/e;

    .line 30
    .line 31
    const/4 v11, 0x0

    .line 32
    invoke-static {p2, v11}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    invoke-interface {v4}, Lz0/n;->m()J

    .line 37
    .line 38
    .line 39
    move-result-wide v0

    .line 40
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    invoke-interface {v4}, Lz0/n;->q()Lz0/J0;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-static {p1, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    sget-object v2, Lo1/g;->I:Lo1/g$a;

    .line 53
    .line 54
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    .line 56
    .line 57
    sget-object v2, Lo1/g$a;->b:Lo1/E$a;

    .line 58
    .line 59
    invoke-interface {v4}, Lz0/n;->k()Lz0/c;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    const/4 v5, 0x0

    .line 64
    if-eqz v3, :cond_f

    .line 65
    .line 66
    invoke-interface {v4}, Lz0/n;->G()V

    .line 67
    .line 68
    .line 69
    invoke-interface {v4}, Lz0/n;->g()Z

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    if-eqz v3, :cond_2

    .line 74
    .line 75
    invoke-interface {v4, v2}, Lz0/n;->H(Loi/a;)V

    .line 76
    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_2
    invoke-interface {v4}, Lz0/n;->r()V

    .line 80
    .line 81
    .line 82
    :goto_1
    sget-object v2, Lo1/g$a;->f:Lo1/g$a$c;

    .line 83
    .line 84
    invoke-static {p2, v2, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 85
    .line 86
    .line 87
    sget-object p2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 88
    .line 89
    invoke-static {v1, p2, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 90
    .line 91
    .line 92
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 93
    .line 94
    .line 95
    move-result-object p2

    .line 96
    sget-object v0, Lo1/g$a;->g:Lo1/g$a$b;

    .line 97
    .line 98
    invoke-static {v4, p2, v0}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 99
    .line 100
    .line 101
    sget-object p2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 102
    .line 103
    invoke-static {v4, p2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 104
    .line 105
    .line 106
    sget-object p2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 107
    .line 108
    invoke-static {p1, p2, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 109
    .line 110
    .line 111
    iget-object p0, p0, LYb/g;->a:LYb/f;

    .line 112
    .line 113
    invoke-virtual {p0, v4, v11}, LYb/f;->PageContent(Lz0/n;I)V

    .line 114
    .line 115
    .line 116
    const p1, -0x285f36e7

    .line 117
    .line 118
    .line 119
    invoke-interface {v4, p1}, Lz0/n;->P(I)V

    .line 120
    .line 121
    .line 122
    invoke-interface {v4}, Lz0/n;->J()V

    .line 123
    .line 124
    .line 125
    invoke-interface {v4}, Lz0/n;->u()V

    .line 126
    .line 127
    .line 128
    invoke-static {p0}, LYb/f;->access$getFragmentViewModel(LYb/f;)Lcom/apple/android/music/ui/fragment/ComposeHostViewModel;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    invoke-virtual {p1}, Lcom/apple/android/music/ui/fragment/ComposeHostViewModel;->getShowBottomSheet()Lcom/apple/android/music/ui/modal/O0;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    const p2, 0x430d73d9

    .line 137
    .line 138
    .line 139
    invoke-interface {v4, p2}, Lz0/n;->P(I)V

    .line 140
    .line 141
    .line 142
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 143
    .line 144
    if-eqz p1, :cond_9

    .line 145
    .line 146
    instance-of v0, p1, Lcom/apple/android/music/ui/modal/i1;

    .line 147
    .line 148
    if-eqz v0, :cond_5

    .line 149
    .line 150
    const v0, 0x1ea29a49

    .line 151
    .line 152
    .line 153
    invoke-interface {v4, v0}, Lz0/n;->P(I)V

    .line 154
    .line 155
    .line 156
    check-cast p1, Lcom/apple/android/music/ui/modal/i1;

    .line 157
    .line 158
    const v0, 0x430db53e

    .line 159
    .line 160
    .line 161
    invoke-interface {v4, v0}, Lz0/n;->P(I)V

    .line 162
    .line 163
    .line 164
    invoke-interface {v4, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v0

    .line 168
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    if-nez v0, :cond_3

    .line 173
    .line 174
    if-ne v1, p2, :cond_4

    .line 175
    .line 176
    :cond_3
    new-instance v1, LN5/S;

    .line 177
    .line 178
    const/4 v0, 0x1

    .line 179
    invoke-direct {v1, p0, v0}, LN5/S;-><init>(Ljava/lang/Object;I)V

    .line 180
    .line 181
    .line 182
    invoke-interface {v4, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    :cond_4
    move-object v3, v1

    .line 186
    check-cast v3, Loi/a;

    .line 187
    .line 188
    invoke-interface {v4}, Lz0/n;->J()V

    .line 189
    .line 190
    .line 191
    iget-object v1, p1, Lcom/apple/android/music/ui/modal/O0;->c:LO0/i;

    .line 192
    .line 193
    const/4 v0, 0x0

    .line 194
    iget-object v2, p1, Lcom/apple/android/music/ui/modal/i1;->f:Ljava/lang/String;

    .line 195
    .line 196
    iget-boolean v5, p1, Lcom/apple/android/music/ui/modal/O0;->e:Z

    .line 197
    .line 198
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/ui/modal/h1;->a(ILO0/i;Ljava/lang/String;Loi/a;Lz0/n;Z)V

    .line 199
    .line 200
    .line 201
    invoke-interface {v4}, Lz0/n;->J()V

    .line 202
    .line 203
    .line 204
    goto :goto_2

    .line 205
    :cond_5
    const v0, 0x1eacdd6a

    .line 206
    .line 207
    .line 208
    invoke-interface {v4, v0}, Lz0/n;->P(I)V

    .line 209
    .line 210
    .line 211
    instance-of v0, p1, Lcom/apple/android/music/ui/modal/d1;

    .line 212
    .line 213
    if-eqz v0, :cond_6

    .line 214
    .line 215
    move-object v0, p1

    .line 216
    check-cast v0, Lcom/apple/android/music/ui/modal/d1;

    .line 217
    .line 218
    iget-object v5, v0, Lcom/apple/android/music/ui/modal/d1;->f:Ljava/util/ArrayList;

    .line 219
    .line 220
    :cond_6
    const v0, 0x430e4bbe

    .line 221
    .line 222
    .line 223
    invoke-interface {v4, v0}, Lz0/n;->P(I)V

    .line 224
    .line 225
    .line 226
    invoke-interface {v4, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    move-result v0

    .line 230
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v1

    .line 234
    if-nez v0, :cond_7

    .line 235
    .line 236
    if-ne v1, p2, :cond_8

    .line 237
    .line 238
    :cond_7
    new-instance v1, LN5/T;

    .line 239
    .line 240
    const/4 v0, 0x1

    .line 241
    invoke-direct {v1, p0, v0}, LN5/T;-><init>(Ljava/lang/Object;I)V

    .line 242
    .line 243
    .line 244
    invoke-interface {v4, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 245
    .line 246
    .line 247
    :cond_8
    move-object v8, v1

    .line 248
    check-cast v8, Loi/a;

    .line 249
    .line 250
    invoke-interface {v4}, Lz0/n;->J()V

    .line 251
    .line 252
    .line 253
    move-object v9, v4

    .line 254
    move-object v4, v5

    .line 255
    iget-boolean v5, p1, Lcom/apple/android/music/ui/modal/O0;->e:Z

    .line 256
    .line 257
    const/4 v10, 0x0

    .line 258
    iget-object v0, p1, Lcom/apple/android/music/ui/modal/O0;->c:LO0/i;

    .line 259
    .line 260
    iget-object v1, p1, Lcom/apple/android/music/ui/modal/O0;->a:Ljava/util/List;

    .line 261
    .line 262
    iget-object v2, p1, Lcom/apple/android/music/ui/modal/O0;->b:Lcom/apple/android/music/ui/modal/y0;

    .line 263
    .line 264
    iget-object v3, p1, Lcom/apple/android/music/ui/modal/O0;->d:Lcom/apple/android/music/ui/modal/b1;

    .line 265
    .line 266
    const/4 v6, 0x0

    .line 267
    const/4 v7, 0x0

    .line 268
    invoke-static/range {v0 .. v10}, Lcom/apple/android/music/ui/modal/D;->a(LO0/i;Ljava/util/List;Lcom/apple/android/music/ui/modal/y0;Lcom/apple/android/music/ui/modal/b1;Ljava/util/List;ZFLS/T0;Loi/a;Lz0/n;I)V

    .line 269
    .line 270
    .line 271
    move-object v4, v9

    .line 272
    invoke-interface {v4}, Lz0/n;->J()V

    .line 273
    .line 274
    .line 275
    :cond_9
    :goto_2
    invoke-interface {v4}, Lz0/n;->J()V

    .line 276
    .line 277
    .line 278
    invoke-static {p0}, LYb/f;->access$getFragmentViewModel(LYb/f;)Lcom/apple/android/music/ui/fragment/ComposeHostViewModel;

    .line 279
    .line 280
    .line 281
    move-result-object p1

    .line 282
    invoke-virtual {p1}, Lcom/apple/android/music/ui/fragment/ComposeHostViewModel;->getShowAlertDialog()Lcom/apple/android/music/ui/modal/a;

    .line 283
    .line 284
    .line 285
    move-result-object p1

    .line 286
    if-eqz p1, :cond_e

    .line 287
    .line 288
    instance-of v0, p1, Lcom/apple/android/music/ui/modal/B0;

    .line 289
    .line 290
    if-eqz v0, :cond_a

    .line 291
    .line 292
    const p0, 0x1ec2bef8

    .line 293
    .line 294
    .line 295
    invoke-interface {v4, p0}, Lz0/n;->P(I)V

    .line 296
    .line 297
    .line 298
    check-cast p1, Lcom/apple/android/music/ui/modal/B0;

    .line 299
    .line 300
    iget-object p0, p1, Lcom/apple/android/music/ui/modal/a;->a:Ljava/lang/String;

    .line 301
    .line 302
    iget-object p1, p1, Lcom/apple/android/music/ui/modal/a;->c:Loi/a;

    .line 303
    .line 304
    invoke-static {p0, p1, v4, v11}, Lcom/apple/android/music/ui/modal/A0;->a(Ljava/lang/String;Loi/a;Lz0/n;I)V

    .line 305
    .line 306
    .line 307
    invoke-interface {v4}, Lz0/n;->J()V

    .line 308
    .line 309
    .line 310
    goto :goto_3

    .line 311
    :cond_a
    instance-of v0, p1, Lcom/apple/android/music/ui/modal/V;

    .line 312
    .line 313
    if-eqz v0, :cond_d

    .line 314
    .line 315
    const v0, 0x1ecbf982

    .line 316
    .line 317
    .line 318
    invoke-interface {v4, v0}, Lz0/n;->P(I)V

    .line 319
    .line 320
    .line 321
    check-cast p1, Lcom/apple/android/music/ui/modal/V;

    .line 322
    .line 323
    const v0, 0x430eebc5

    .line 324
    .line 325
    .line 326
    invoke-interface {v4, v0}, Lz0/n;->P(I)V

    .line 327
    .line 328
    .line 329
    invoke-interface {v4, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 330
    .line 331
    .line 332
    move-result v0

    .line 333
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 334
    .line 335
    .line 336
    move-result-object v1

    .line 337
    if-nez v0, :cond_b

    .line 338
    .line 339
    if-ne v1, p2, :cond_c

    .line 340
    .line 341
    :cond_b
    new-instance v1, LFj/m;

    .line 342
    .line 343
    const/4 p2, 0x4

    .line 344
    invoke-direct {v1, p0, p2}, LFj/m;-><init>(Ljava/lang/Object;I)V

    .line 345
    .line 346
    .line 347
    invoke-interface {v4, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 348
    .line 349
    .line 350
    :cond_c
    check-cast v1, Loi/a;

    .line 351
    .line 352
    invoke-interface {v4}, Lz0/n;->J()V

    .line 353
    .line 354
    .line 355
    invoke-static {p1, v1, v4, v11}, Lcom/apple/android/music/ui/modal/U;->a(Lcom/apple/android/music/ui/modal/V;Loi/a;Lz0/n;I)V

    .line 356
    .line 357
    .line 358
    invoke-interface {v4}, Lz0/n;->J()V

    .line 359
    .line 360
    .line 361
    goto :goto_3

    .line 362
    :cond_d
    const p0, 0x1ed0cc2e

    .line 363
    .line 364
    .line 365
    invoke-interface {v4, p0}, Lz0/n;->P(I)V

    .line 366
    .line 367
    .line 368
    iget-object p0, p1, Lcom/apple/android/music/ui/modal/a;->c:Loi/a;

    .line 369
    .line 370
    iget-object p2, p1, Lcom/apple/android/music/ui/modal/a;->a:Ljava/lang/String;

    .line 371
    .line 372
    iget-object p1, p1, Lcom/apple/android/music/ui/modal/a;->b:Ljava/lang/String;

    .line 373
    .line 374
    invoke-static {p2, p1, p0, v4, v11}, Lcom/apple/android/music/ui/modal/s0;->a(Ljava/lang/String;Ljava/lang/String;Loi/a;Lz0/n;I)V

    .line 375
    .line 376
    .line 377
    invoke-interface {v4}, Lz0/n;->J()V

    .line 378
    .line 379
    .line 380
    :cond_e
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 381
    .line 382
    return-object p0

    .line 383
    :cond_f
    invoke-static {}, LNj/K;->g()V

    .line 384
    .line 385
    .line 386
    throw v5
.end method
