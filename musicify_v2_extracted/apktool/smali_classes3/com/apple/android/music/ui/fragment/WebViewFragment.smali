.class public final Lcom/apple/android/music/ui/fragment/WebViewFragment;
.super LYb/f;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0008\u00b2\u0006\u000c\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010\u0007\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/ui/fragment/WebViewFragment;",
        "LYb/f;",
        "<init>",
        "()V",
        "",
        "jsInjectedPadding",
        "",
        "prevBottomPaddingDp",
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


# static fields
.field public static final synthetic a:I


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
    .locals 13
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "SetJavaScriptEnabled"
        }
    .end annotation

    .line 1
    const v0, 0x19c8be7

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireArguments()Landroid/os/Bundle;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "webpage_url"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v6

    .line 17
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireArguments()Landroid/os/Bundle;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v1, "webpage_title"

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireArguments()Landroid/os/Bundle;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const-string v2, "webpage_javascript"

    .line 32
    .line 33
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v7

    .line 37
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 38
    .line 39
    sget-object v2, LSb/v;->a:LSb/v;

    .line 40
    .line 41
    const/4 v8, 0x1

    .line 42
    const/4 v3, 0x0

    .line 43
    if-nez v1, :cond_0

    .line 44
    .line 45
    move v4, v8

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    move v4, v3

    .line 48
    :goto_0
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    const/16 v9, 0x30

    .line 52
    .line 53
    invoke-static {v4, p1, v9, v3}, LSb/v;->g(ZLz0/n;II)LS/T0;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-static {v0, v2}, LS/O0;->e(LO0/i;LS/R0;)LO0/i;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    sget-object v2, LS/e;->c:LS/e$l;

    .line 62
    .line 63
    sget-object v4, LO0/c$a;->m:LO0/e$a;

    .line 64
    .line 65
    invoke-static {v2, v4, p1, v3}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-interface {p1}, Lz0/n;->m()J

    .line 70
    .line 71
    .line 72
    move-result-wide v3

    .line 73
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    invoke-interface {p1}, Lz0/n;->q()Lz0/J0;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    invoke-static {v0, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    sget-object v10, Lo1/g;->I:Lo1/g$a;

    .line 86
    .line 87
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    .line 89
    .line 90
    sget-object v10, Lo1/g$a;->b:Lo1/E$a;

    .line 91
    .line 92
    invoke-interface {p1}, Lz0/n;->k()Lz0/c;

    .line 93
    .line 94
    .line 95
    move-result-object v11

    .line 96
    if-eqz v11, :cond_b

    .line 97
    .line 98
    invoke-interface {p1}, Lz0/n;->G()V

    .line 99
    .line 100
    .line 101
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 102
    .line 103
    .line 104
    move-result v11

    .line 105
    if-eqz v11, :cond_1

    .line 106
    .line 107
    invoke-interface {p1, v10}, Lz0/n;->H(Loi/a;)V

    .line 108
    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_1
    invoke-interface {p1}, Lz0/n;->r()V

    .line 112
    .line 113
    .line 114
    :goto_1
    sget-object v10, Lo1/g$a;->f:Lo1/g$a$c;

    .line 115
    .line 116
    invoke-static {v2, v10, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 117
    .line 118
    .line 119
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 120
    .line 121
    invoke-static {v4, v2, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 122
    .line 123
    .line 124
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 129
    .line 130
    invoke-static {p1, v2, v3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 131
    .line 132
    .line 133
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 134
    .line 135
    invoke-static {p1, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 136
    .line 137
    .line 138
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 139
    .line 140
    invoke-static {v0, v2, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 141
    .line 142
    .line 143
    const v0, 0x62f5d96a

    .line 144
    .line 145
    .line 146
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 147
    .line 148
    .line 149
    if-eqz v1, :cond_2

    .line 150
    .line 151
    sget-object v0, LBa/C;->a:LBa/C;

    .line 152
    .line 153
    const/4 v5, 0x2

    .line 154
    const/4 v2, 0x0

    .line 155
    const/16 v4, 0x180

    .line 156
    .line 157
    move-object v3, p1

    .line 158
    invoke-virtual/range {v0 .. v5}, LBa/C;->d(Ljava/lang/String;ILz0/n;II)V

    .line 159
    .line 160
    .line 161
    :cond_2
    invoke-interface {p1}, Lz0/n;->J()V

    .line 162
    .line 163
    .line 164
    const/4 v0, 0x0

    .line 165
    invoke-static {v0, p1, v9, v8}, LSb/v;->d(FLz0/n;II)LS/T0;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    iget v0, v0, LS/T0;->e:F

    .line 170
    .line 171
    invoke-static {v0}, Lqi/a;->b(F)I

    .line 172
    .line 173
    .line 174
    move-result v0

    .line 175
    new-instance v1, Ljava/lang/StringBuilder;

    .line 176
    .line 177
    const-string v2, "document.body.style.paddingBottom = \'"

    .line 178
    .line 179
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    const-string v2, "px\';"

    .line 186
    .line 187
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 188
    .line 189
    .line 190
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v1

    .line 194
    invoke-static {v1, p1}, LC4/f;->j(Ljava/lang/Object;Lz0/n;)Lz0/t0;

    .line 195
    .line 196
    .line 197
    move-result-object v1

    .line 198
    const v2, 0x62f61f4a

    .line 199
    .line 200
    .line 201
    invoke-interface {p1, v2}, Lz0/n;->P(I)V

    .line 202
    .line 203
    .line 204
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object v2

    .line 208
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 209
    .line 210
    if-ne v2, v3, :cond_3

    .line 211
    .line 212
    new-instance v2, Lcom/apple/android/music/ui/fragment/WebViewFragment$a;

    .line 213
    .line 214
    invoke-direct {v2, v1, v7}, Lcom/apple/android/music/ui/fragment/WebViewFragment$a;-><init>(Lz0/t0;Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    invoke-interface {p1, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 218
    .line 219
    .line 220
    :cond_3
    check-cast v2, Lcom/apple/android/music/ui/fragment/WebViewFragment$a;

    .line 221
    .line 222
    const v4, 0x62f65d20

    .line 223
    .line 224
    .line 225
    invoke-static {p1, v4}, LA/b;->c(Lz0/n;I)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object v4

    .line 229
    if-ne v4, v3, :cond_4

    .line 230
    .line 231
    new-instance v4, Lz0/A0;

    .line 232
    .line 233
    const/high16 v7, -0x80000000

    .line 234
    .line 235
    invoke-direct {v4, v7}, Lz0/A0;-><init>(I)V

    .line 236
    .line 237
    .line 238
    invoke-interface {p1, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 239
    .line 240
    .line 241
    :cond_4
    check-cast v4, Lz0/r0;

    .line 242
    .line 243
    invoke-interface {p1}, Lz0/n;->J()V

    .line 244
    .line 245
    .line 246
    const/high16 v7, 0x3f800000    # 1.0f

    .line 247
    .line 248
    float-to-double v9, v7

    .line 249
    const-wide/16 v11, 0x0

    .line 250
    .line 251
    cmpl-double v9, v9, v11

    .line 252
    .line 253
    if-lez v9, :cond_5

    .line 254
    .line 255
    goto :goto_2

    .line 256
    :cond_5
    const-string v9, "invalid weight; must be greater than zero"

    .line 257
    .line 258
    invoke-static {v9}, LT/a;->a(Ljava/lang/String;)V

    .line 259
    .line 260
    .line 261
    :goto_2
    new-instance v9, LS/x0;

    .line 262
    .line 263
    invoke-direct {v9, v7, v8}, LS/x0;-><init>(FZ)V

    .line 264
    .line 265
    .line 266
    const v7, 0x62f6997b

    .line 267
    .line 268
    .line 269
    invoke-interface {p1, v7}, Lz0/n;->P(I)V

    .line 270
    .line 271
    .line 272
    invoke-interface {p1, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 273
    .line 274
    .line 275
    move-result v7

    .line 276
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    move-result-object v8

    .line 280
    if-nez v7, :cond_6

    .line 281
    .line 282
    if-ne v8, v3, :cond_7

    .line 283
    .line 284
    :cond_6
    new-instance v8, LO/b0;

    .line 285
    .line 286
    const/4 v7, 0x2

    .line 287
    invoke-direct {v8, v2, v7, v6}, LO/b0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 288
    .line 289
    .line 290
    invoke-interface {p1, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 291
    .line 292
    .line 293
    :cond_7
    check-cast v8, Loi/l;

    .line 294
    .line 295
    const v6, 0x62f789a7

    .line 296
    .line 297
    .line 298
    invoke-static {p1, v6}, LA/b;->c(Lz0/n;I)Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object v6

    .line 302
    if-ne v6, v3, :cond_8

    .line 303
    .line 304
    new-instance v6, LFj/o;

    .line 305
    .line 306
    const/4 v7, 0x4

    .line 307
    invoke-direct {v6, v7}, LFj/o;-><init>(I)V

    .line 308
    .line 309
    .line 310
    invoke-interface {p1, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 311
    .line 312
    .line 313
    :cond_8
    check-cast v6, Loi/l;

    .line 314
    .line 315
    invoke-interface {p1}, Lz0/n;->J()V

    .line 316
    .line 317
    .line 318
    const v7, 0x62f74245

    .line 319
    .line 320
    .line 321
    invoke-interface {p1, v7}, Lz0/n;->P(I)V

    .line 322
    .line 323
    .line 324
    invoke-interface {p1, v0}, Lz0/n;->e(I)Z

    .line 325
    .line 326
    .line 327
    move-result v7

    .line 328
    invoke-interface {p1, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 329
    .line 330
    .line 331
    move-result v10

    .line 332
    or-int/2addr v7, v10

    .line 333
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 334
    .line 335
    .line 336
    move-result-object v10

    .line 337
    if-nez v7, :cond_9

    .line 338
    .line 339
    if-ne v10, v3, :cond_a

    .line 340
    .line 341
    :cond_9
    new-instance v10, LYb/j;

    .line 342
    .line 343
    invoke-direct {v10, v0, v2, v4, v1}, LYb/j;-><init>(ILcom/apple/android/music/ui/fragment/WebViewFragment$a;Lz0/r0;Lz0/t0;)V

    .line 344
    .line 345
    .line 346
    invoke-interface {p1, v10}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 347
    .line 348
    .line 349
    :cond_a
    move-object v4, v10

    .line 350
    check-cast v4, Loi/l;

    .line 351
    .line 352
    invoke-interface {p1}, Lz0/n;->J()V

    .line 353
    .line 354
    .line 355
    const/4 v7, 0x4

    .line 356
    const/4 v2, 0x0

    .line 357
    move-object v3, v6

    .line 358
    const/16 v6, 0xc00

    .line 359
    .line 360
    move-object v5, p1

    .line 361
    move-object v0, v8

    .line 362
    move-object v1, v9

    .line 363
    invoke-static/range {v0 .. v7}, LR1/e;->a(Loi/l;LO0/i;Loi/l;Loi/l;Loi/l;Lz0/n;II)V

    .line 364
    .line 365
    .line 366
    invoke-interface {p1}, Lz0/n;->u()V

    .line 367
    .line 368
    .line 369
    sget-object v0, LBa/C;->a:LBa/C;

    .line 370
    .line 371
    const/4 v3, 0x0

    .line 372
    const/4 v4, 0x0

    .line 373
    const/4 v1, 0x0

    .line 374
    const/16 v6, 0x6000

    .line 375
    .line 376
    const/16 v7, 0xf

    .line 377
    .line 378
    invoke-virtual/range {v0 .. v7}, LBa/C;->a(Ljava/util/List;Loi/a;Lb1/d;Loi/a;Lz0/n;II)V

    .line 379
    .line 380
    .line 381
    invoke-interface {p1}, Lz0/n;->J()V

    .line 382
    .line 383
    .line 384
    return-void

    .line 385
    :cond_b
    invoke-static {}, LNj/K;->g()V

    .line 386
    .line 387
    .line 388
    const/4 v0, 0x0

    .line 389
    throw v0
.end method
