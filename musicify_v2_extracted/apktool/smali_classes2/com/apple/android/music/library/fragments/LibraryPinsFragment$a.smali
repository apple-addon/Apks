.class public final Lcom/apple/android/music/library/fragments/LibraryPinsFragment$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->x1(Ljava/util/List;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/r<",
        "LCk/q;",
        "Ljava/lang/Boolean;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b:Lcom/apple/android/music/library/fragments/LibraryPinsFragment;

.field public final synthetic c:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:I

.field public final synthetic f:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;>;"
        }
    .end annotation
.end field

.field public final synthetic g:Lz0/t0;

.field public final synthetic h:Landroid/content/Context;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/library/fragments/LibraryPinsFragment;Loi/l;Loi/a;ILz0/t0;Lz0/t0;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$a;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$a;->b:Lcom/apple/android/music/library/fragments/LibraryPinsFragment;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$a;->c:Loi/l;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$a;->d:Loi/a;

    .line 11
    .line 12
    iput p5, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$a;->e:I

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$a;->f:Lz0/t0;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$a;->g:Lz0/t0;

    .line 17
    .line 18
    iput-object p8, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$a;->h:Landroid/content/Context;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, LCk/q;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Boolean;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    move-object v7, p3

    .line 10
    check-cast v7, Lz0/n;

    .line 11
    .line 12
    check-cast p4, Ljava/lang/Number;

    .line 13
    .line 14
    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    const-string p2, "$this$ReorderableItem"

    .line 19
    .line 20
    invoke-static {v0, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    and-int/lit8 p2, p1, 0x6

    .line 24
    .line 25
    if-nez p2, :cond_1

    .line 26
    .line 27
    invoke-interface {v7, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    if-eqz p2, :cond_0

    .line 32
    .line 33
    const/4 p2, 0x4

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 p2, 0x2

    .line 36
    :goto_0
    or-int/2addr p1, p2

    .line 37
    :cond_1
    and-int/lit16 p2, p1, 0x83

    .line 38
    .line 39
    const/16 p3, 0x82

    .line 40
    .line 41
    if-ne p2, p3, :cond_3

    .line 42
    .line 43
    invoke-interface {v7}, Lz0/n;->j()Z

    .line 44
    .line 45
    .line 46
    move-result p2

    .line 47
    if-nez p2, :cond_2

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_2
    invoke-interface {v7}, Lz0/n;->I()V

    .line 51
    .line 52
    .line 53
    goto/16 :goto_3

    .line 54
    .line 55
    :cond_3
    :goto_1
    iget-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$a;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 56
    .line 57
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    const p3, -0x35a3b1ba    # -3609489.5f

    .line 62
    .line 63
    .line 64
    invoke-interface {v7, p3}, Lz0/n;->P(I)V

    .line 65
    .line 66
    .line 67
    invoke-interface {v7, p2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result p2

    .line 71
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p3

    .line 75
    sget-object p4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 76
    .line 77
    if-nez p2, :cond_4

    .line 78
    .line 79
    if-ne p3, p4, :cond_5

    .line 80
    .line 81
    :cond_4
    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 82
    .line 83
    invoke-static {p2}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 84
    .line 85
    .line 86
    move-result-object p3

    .line 87
    invoke-interface {v7, p3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    :cond_5
    check-cast p3, Lz0/t0;

    .line 91
    .line 92
    invoke-interface {v7}, Lz0/n;->J()V

    .line 93
    .line 94
    .line 95
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 96
    .line 97
    sget-object v2, LO0/c$a;->a:LO0/e;

    .line 98
    .line 99
    const/4 v3, 0x0

    .line 100
    invoke-static {v2, v3}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    invoke-interface {v7}, Lz0/n;->m()J

    .line 105
    .line 106
    .line 107
    move-result-wide v3

    .line 108
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 109
    .line 110
    .line 111
    move-result v3

    .line 112
    invoke-interface {v7}, Lz0/n;->q()Lz0/J0;

    .line 113
    .line 114
    .line 115
    move-result-object v4

    .line 116
    invoke-static {p2, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    sget-object v5, Lo1/g;->I:Lo1/g$a;

    .line 121
    .line 122
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 123
    .line 124
    .line 125
    sget-object v5, Lo1/g$a;->b:Lo1/E$a;

    .line 126
    .line 127
    invoke-interface {v7}, Lz0/n;->k()Lz0/c;

    .line 128
    .line 129
    .line 130
    move-result-object v6

    .line 131
    if-eqz v6, :cond_12

    .line 132
    .line 133
    invoke-interface {v7}, Lz0/n;->G()V

    .line 134
    .line 135
    .line 136
    invoke-interface {v7}, Lz0/n;->g()Z

    .line 137
    .line 138
    .line 139
    move-result v6

    .line 140
    if-eqz v6, :cond_6

    .line 141
    .line 142
    invoke-interface {v7, v5}, Lz0/n;->H(Loi/a;)V

    .line 143
    .line 144
    .line 145
    goto :goto_2

    .line 146
    :cond_6
    invoke-interface {v7}, Lz0/n;->r()V

    .line 147
    .line 148
    .line 149
    :goto_2
    sget-object v5, Lo1/g$a;->f:Lo1/g$a$c;

    .line 150
    .line 151
    invoke-static {v2, v5, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 152
    .line 153
    .line 154
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 155
    .line 156
    invoke-static {v4, v2, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 157
    .line 158
    .line 159
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 160
    .line 161
    .line 162
    move-result-object v2

    .line 163
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 164
    .line 165
    invoke-static {v7, v2, v3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 166
    .line 167
    .line 168
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 169
    .line 170
    invoke-static {v7, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 171
    .line 172
    .line 173
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 174
    .line 175
    invoke-static {p2, v2, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 176
    .line 177
    .line 178
    sget p2, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->Q:I

    .line 179
    .line 180
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    invoke-interface {p3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object p2

    .line 190
    check-cast p2, Ljava/lang/Boolean;

    .line 191
    .line 192
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 193
    .line 194
    .line 195
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getFetchableArtworkToken()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    const p2, -0x1237833b

    .line 202
    .line 203
    .line 204
    invoke-interface {v7, p2}, Lz0/n;->P(I)V

    .line 205
    .line 206
    .line 207
    invoke-interface {p3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object p2

    .line 211
    check-cast p2, Ljava/lang/Boolean;

    .line 212
    .line 213
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 214
    .line 215
    .line 216
    move-result p2

    .line 217
    move-object v8, v7

    .line 218
    iget-object v7, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$a;->b:Lcom/apple/android/music/library/fragments/LibraryPinsFragment;

    .line 219
    .line 220
    if-eqz p2, :cond_b

    .line 221
    .line 222
    invoke-virtual {v7}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 223
    .line 224
    .line 225
    move-result-object v2

    .line 226
    iget-object v3, v7, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->x:Lcom/apple/android/music/library/fragments/U;

    .line 227
    .line 228
    const p2, -0x12375897

    .line 229
    .line 230
    .line 231
    invoke-interface {v8, p2}, Lz0/n;->P(I)V

    .line 232
    .line 233
    .line 234
    invoke-interface {v8, v7}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 235
    .line 236
    .line 237
    move-result p2

    .line 238
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    move-result-object v4

    .line 242
    if-nez p2, :cond_7

    .line 243
    .line 244
    if-ne v4, p4, :cond_8

    .line 245
    .line 246
    :cond_7
    new-instance v4, Lcom/apple/android/music/library/fragments/S;

    .line 247
    .line 248
    invoke-direct {v4, v7}, Lcom/apple/android/music/library/fragments/S;-><init>(Lcom/apple/android/music/library/fragments/LibraryPinsFragment;)V

    .line 249
    .line 250
    .line 251
    invoke-interface {v8, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 252
    .line 253
    .line 254
    :cond_8
    check-cast v4, Loi/a;

    .line 255
    .line 256
    invoke-interface {v8}, Lz0/n;->J()V

    .line 257
    .line 258
    .line 259
    const p2, -0x12373a94

    .line 260
    .line 261
    .line 262
    invoke-interface {v8, p2}, Lz0/n;->P(I)V

    .line 263
    .line 264
    .line 265
    invoke-interface {v8, v7}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 266
    .line 267
    .line 268
    move-result p2

    .line 269
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v5

    .line 273
    if-nez p2, :cond_9

    .line 274
    .line 275
    if-ne v5, p4, :cond_a

    .line 276
    .line 277
    :cond_9
    new-instance v5, Lcom/apple/android/music/library/fragments/T;

    .line 278
    .line 279
    invoke-direct {v5, v7}, Lcom/apple/android/music/library/fragments/T;-><init>(Lcom/apple/android/music/library/fragments/LibraryPinsFragment;)V

    .line 280
    .line 281
    .line 282
    invoke-interface {v8, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 283
    .line 284
    .line 285
    :cond_a
    move-object v6, v5

    .line 286
    check-cast v6, Loi/l;

    .line 287
    .line 288
    invoke-interface {v8}, Lz0/n;->J()V

    .line 289
    .line 290
    .line 291
    iget-object v5, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$a;->c:Loi/l;

    .line 292
    .line 293
    invoke-static/range {v1 .. v8}, Lcom/apple/android/music/library3/librarypin/k;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/common/t0;Loi/a;Loi/l;Loi/l;LN8/q;Lz0/n;)Lcom/apple/android/music/ui/modal/O0;

    .line 294
    .line 295
    .line 296
    move-result-object p2

    .line 297
    invoke-virtual {v7, p2}, LYb/f;->showModalBottomSheet(Lcom/apple/android/music/ui/modal/O0;)V

    .line 298
    .line 299
    .line 300
    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 301
    .line 302
    invoke-interface {p3, p2}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 303
    .line 304
    .line 305
    :cond_b
    invoke-interface {v8}, Lz0/n;->J()V

    .line 306
    .line 307
    .line 308
    const p2, -0x1236df5c

    .line 309
    .line 310
    .line 311
    invoke-interface {v8, p2}, Lz0/n;->P(I)V

    .line 312
    .line 313
    .line 314
    invoke-interface {v8, v7}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 315
    .line 316
    .line 317
    move-result p2

    .line 318
    invoke-interface {v8, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 319
    .line 320
    .line 321
    move-result v2

    .line 322
    or-int/2addr p2, v2

    .line 323
    iget v2, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$a;->e:I

    .line 324
    .line 325
    invoke-interface {v8, v2}, Lz0/n;->e(I)Z

    .line 326
    .line 327
    .line 328
    move-result v3

    .line 329
    or-int/2addr p2, v3

    .line 330
    iget-object v3, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$a;->f:Lz0/t0;

    .line 331
    .line 332
    invoke-interface {v8, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 333
    .line 334
    .line 335
    move-result v4

    .line 336
    or-int/2addr p2, v4

    .line 337
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 338
    .line 339
    .line 340
    move-result-object v4

    .line 341
    if-nez p2, :cond_c

    .line 342
    .line 343
    if-ne v4, p4, :cond_d

    .line 344
    .line 345
    :cond_c
    new-instance v4, Lcom/apple/android/music/library/fragments/O;

    .line 346
    .line 347
    invoke-direct {v4, v7, v1, v2, v3}, Lcom/apple/android/music/library/fragments/O;-><init>(Lcom/apple/android/music/library/fragments/LibraryPinsFragment;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILz0/t0;)V

    .line 348
    .line 349
    .line 350
    invoke-interface {v8, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 351
    .line 352
    .line 353
    :cond_d
    move-object v3, v4

    .line 354
    check-cast v3, Loi/a;

    .line 355
    .line 356
    invoke-interface {v8}, Lz0/n;->J()V

    .line 357
    .line 358
    .line 359
    const p2, -0x1236a7b8

    .line 360
    .line 361
    .line 362
    invoke-interface {v8, p2}, Lz0/n;->P(I)V

    .line 363
    .line 364
    .line 365
    invoke-interface {v8, p3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 366
    .line 367
    .line 368
    move-result p2

    .line 369
    iget-object v2, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$a;->g:Lz0/t0;

    .line 370
    .line 371
    invoke-interface {v8, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 372
    .line 373
    .line 374
    move-result v4

    .line 375
    or-int/2addr p2, v4

    .line 376
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 377
    .line 378
    .line 379
    move-result-object v4

    .line 380
    if-nez p2, :cond_e

    .line 381
    .line 382
    if-ne v4, p4, :cond_f

    .line 383
    .line 384
    :cond_e
    new-instance v4, Lcom/apple/android/music/library/fragments/P;

    .line 385
    .line 386
    invoke-direct {v4, v2, p3}, Lcom/apple/android/music/library/fragments/P;-><init>(Lz0/t0;Lz0/t0;)V

    .line 387
    .line 388
    .line 389
    invoke-interface {v8, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 390
    .line 391
    .line 392
    :cond_f
    check-cast v4, Loi/a;

    .line 393
    .line 394
    invoke-interface {v8}, Lz0/n;->J()V

    .line 395
    .line 396
    .line 397
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 398
    .line 399
    .line 400
    move-result-object p2

    .line 401
    check-cast p2, Ljava/lang/Boolean;

    .line 402
    .line 403
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 404
    .line 405
    .line 406
    move-result v5

    .line 407
    const p2, -0x12368117

    .line 408
    .line 409
    .line 410
    invoke-interface {v8, p2}, Lz0/n;->P(I)V

    .line 411
    .line 412
    .line 413
    invoke-interface {v8, v7}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 414
    .line 415
    .line 416
    move-result p2

    .line 417
    iget-object p3, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$a;->h:Landroid/content/Context;

    .line 418
    .line 419
    invoke-interface {v8, p3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 420
    .line 421
    .line 422
    move-result v2

    .line 423
    or-int/2addr p2, v2

    .line 424
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 425
    .line 426
    .line 427
    move-result-object v2

    .line 428
    if-nez p2, :cond_10

    .line 429
    .line 430
    if-ne v2, p4, :cond_11

    .line 431
    .line 432
    :cond_10
    new-instance v2, Lcom/apple/android/music/library/fragments/Q;

    .line 433
    .line 434
    invoke-direct {v2, v7, p3}, Lcom/apple/android/music/library/fragments/Q;-><init>(Lcom/apple/android/music/library/fragments/LibraryPinsFragment;Landroid/content/Context;)V

    .line 435
    .line 436
    .line 437
    invoke-interface {v8, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 438
    .line 439
    .line 440
    :cond_11
    move-object v6, v2

    .line 441
    check-cast v6, Loi/l;

    .line 442
    .line 443
    invoke-interface {v8}, Lz0/n;->J()V

    .line 444
    .line 445
    .line 446
    and-int/lit8 p1, p1, 0xe

    .line 447
    .line 448
    iget-object v2, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$a;->d:Loi/a;

    .line 449
    .line 450
    move-object v7, v8

    .line 451
    move v8, p1

    .line 452
    invoke-static/range {v0 .. v8}, Lcom/apple/android/music/library3/librarypin/LibraryPinKt;->b(LCk/q;Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/a;Loi/a;Loi/a;ZLoi/l;Lz0/n;I)V

    .line 453
    .line 454
    .line 455
    move-object v8, v7

    .line 456
    invoke-interface {v8}, Lz0/n;->u()V

    .line 457
    .line 458
    .line 459
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 460
    .line 461
    return-object p0

    .line 462
    :cond_12
    invoke-static {}, LNj/K;->g()V

    .line 463
    .line 464
    .line 465
    const/4 p0, 0x0

    .line 466
    throw p0
.end method
