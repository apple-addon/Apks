.class public final Lcom/apple/android/music/ui/modal/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LH/U;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

.field public final synthetic b:LK/p1;

.field public final synthetic c:Lz0/D1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/D1<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Lq7/j;

.field public final synthetic e:LM0/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LM0/q<",
            "Lw7/p0;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:Lz0/t0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;LK/p1;Lz0/D1;Lq7/j;LM0/q;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/ui/modal/m;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/ui/modal/m;->b:LK/p1;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/ui/modal/m;->c:Lz0/D1;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/ui/modal/m;->d:Lq7/j;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/ui/modal/m;->e:LM0/q;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/ui/modal/m;->f:Lz0/t0;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LH/U;

    .line 6
    .line 7
    move-object/from16 v6, p2

    .line 8
    .line 9
    check-cast v6, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v2, p3

    .line 12
    .line 13
    check-cast v2, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    const-string v2, "$this$AnimatedVisibility"

    .line 19
    .line 20
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 24
    .line 25
    sget-object v2, LS/e;->c:LS/e$l;

    .line 26
    .line 27
    sget-object v3, LO0/c$a;->m:LO0/e$a;

    .line 28
    .line 29
    const/4 v4, 0x0

    .line 30
    invoke-static {v2, v3, v6, v4}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    invoke-interface {v6}, Lz0/n;->m()J

    .line 35
    .line 36
    .line 37
    move-result-wide v7

    .line 38
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 39
    .line 40
    .line 41
    move-result v7

    .line 42
    invoke-interface {v6}, Lz0/n;->q()Lz0/J0;

    .line 43
    .line 44
    .line 45
    move-result-object v8

    .line 46
    invoke-static {v1, v6}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 47
    .line 48
    .line 49
    move-result-object v9

    .line 50
    sget-object v10, Lo1/g;->I:Lo1/g$a;

    .line 51
    .line 52
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    sget-object v10, Lo1/g$a;->b:Lo1/E$a;

    .line 56
    .line 57
    invoke-interface {v6}, Lz0/n;->k()Lz0/c;

    .line 58
    .line 59
    .line 60
    move-result-object v11

    .line 61
    if-eqz v11, :cond_8

    .line 62
    .line 63
    invoke-interface {v6}, Lz0/n;->G()V

    .line 64
    .line 65
    .line 66
    invoke-interface {v6}, Lz0/n;->g()Z

    .line 67
    .line 68
    .line 69
    move-result v11

    .line 70
    if-eqz v11, :cond_0

    .line 71
    .line 72
    invoke-interface {v6, v10}, Lz0/n;->H(Loi/a;)V

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_0
    invoke-interface {v6}, Lz0/n;->r()V

    .line 77
    .line 78
    .line 79
    :goto_0
    sget-object v11, Lo1/g$a;->f:Lo1/g$a$c;

    .line 80
    .line 81
    invoke-static {v5, v11, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 82
    .line 83
    .line 84
    sget-object v5, Lo1/g$a;->e:Lo1/g$a$e;

    .line 85
    .line 86
    invoke-static {v8, v5, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 87
    .line 88
    .line 89
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 90
    .line 91
    .line 92
    move-result-object v7

    .line 93
    sget-object v8, Lo1/g$a;->g:Lo1/g$a$b;

    .line 94
    .line 95
    invoke-static {v6, v7, v8}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 96
    .line 97
    .line 98
    sget-object v7, Lo1/g$a;->h:Lo1/g$a$a;

    .line 99
    .line 100
    invoke-static {v6, v7}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 101
    .line 102
    .line 103
    sget-object v13, Lo1/g$a;->d:Lo1/g$a$d;

    .line 104
    .line 105
    invoke-static {v9, v13, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 106
    .line 107
    .line 108
    iget-object v9, v0, Lcom/apple/android/music/ui/modal/m;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 109
    .line 110
    invoke-virtual {v9}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->isFeatureInBeta()Z

    .line 111
    .line 112
    .line 113
    move-result v14

    .line 114
    invoke-static {v14, v6, v4}, Lw7/k;->a(ZLz0/n;I)V

    .line 115
    .line 116
    .line 117
    iget-object v14, v0, Lcom/apple/android/music/ui/modal/m;->b:LK/p1;

    .line 118
    .line 119
    const/4 v15, 0x1

    .line 120
    invoke-static {v1, v14, v15, v15}, LK/i1;->c(LO0/i;LK/p1;ZZ)LO0/i;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    iget-object v14, v0, Lcom/apple/android/music/ui/modal/m;->c:Lz0/D1;

    .line 125
    .line 126
    invoke-interface {v14}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v14

    .line 130
    check-cast v14, Ljava/lang/Number;

    .line 131
    .line 132
    invoke-virtual {v14}, Ljava/lang/Number;->floatValue()F

    .line 133
    .line 134
    .line 135
    move-result v14

    .line 136
    const/16 p1, 0x0

    .line 137
    .line 138
    const-string v12, "<this>"

    .line 139
    .line 140
    invoke-static {v1, v12}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    new-instance v12, LI/c1;

    .line 144
    .line 145
    move/from16 p2, v15

    .line 146
    .line 147
    const/4 v15, 0x3

    .line 148
    invoke-direct {v12, v15}, LI/c1;-><init>(I)V

    .line 149
    .line 150
    .line 151
    invoke-static {v1, v12}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    new-instance v12, LTa/X;

    .line 156
    .line 157
    invoke-direct {v12, v14}, LTa/X;-><init>(F)V

    .line 158
    .line 159
    .line 160
    invoke-static {v1, v12}, LS0/l;->c(LO0/i;Loi/l;)LO0/i;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    invoke-static {v2, v3, v6, v4}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 165
    .line 166
    .line 167
    move-result-object v2

    .line 168
    invoke-interface {v6}, Lz0/n;->m()J

    .line 169
    .line 170
    .line 171
    move-result-wide v14

    .line 172
    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    .line 173
    .line 174
    .line 175
    move-result v3

    .line 176
    invoke-interface {v6}, Lz0/n;->q()Lz0/J0;

    .line 177
    .line 178
    .line 179
    move-result-object v12

    .line 180
    invoke-static {v1, v6}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    invoke-interface {v6}, Lz0/n;->k()Lz0/c;

    .line 185
    .line 186
    .line 187
    move-result-object v14

    .line 188
    if-eqz v14, :cond_7

    .line 189
    .line 190
    invoke-interface {v6}, Lz0/n;->G()V

    .line 191
    .line 192
    .line 193
    invoke-interface {v6}, Lz0/n;->g()Z

    .line 194
    .line 195
    .line 196
    move-result v14

    .line 197
    if-eqz v14, :cond_1

    .line 198
    .line 199
    invoke-interface {v6, v10}, Lz0/n;->H(Loi/a;)V

    .line 200
    .line 201
    .line 202
    goto :goto_1

    .line 203
    :cond_1
    invoke-interface {v6}, Lz0/n;->r()V

    .line 204
    .line 205
    .line 206
    :goto_1
    invoke-static {v2, v11, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 207
    .line 208
    .line 209
    invoke-static {v12, v5, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 210
    .line 211
    .line 212
    invoke-static {v3, v6, v8, v6, v7}, LF9/k;->e(ILz0/n;Lo1/g$a$b;Lz0/n;Lo1/g$a$a;)V

    .line 213
    .line 214
    .line 215
    invoke-static {v1, v13, v6}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 216
    .line 217
    .line 218
    const v1, -0x2a470500

    .line 219
    .line 220
    .line 221
    invoke-interface {v6, v1}, Lz0/n;->P(I)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v9}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getPlaylistSession()LJ9/a;

    .line 225
    .line 226
    .line 227
    move-result-object v1

    .line 228
    if-eqz v1, :cond_2

    .line 229
    .line 230
    invoke-interface {v1}, LJ9/a;->numOfItems()I

    .line 231
    .line 232
    .line 233
    move-result v1

    .line 234
    goto :goto_2

    .line 235
    :cond_2
    move v1, v4

    .line 236
    :goto_2
    iget-object v2, v0, Lcom/apple/android/music/ui/modal/m;->f:Lz0/t0;

    .line 237
    .line 238
    if-nez v1, :cond_3

    .line 239
    .line 240
    invoke-virtual {v9}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getIdeasList()LM0/q;

    .line 241
    .line 242
    .line 243
    move-result-object v1

    .line 244
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object v3

    .line 248
    check-cast v3, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 249
    .line 250
    invoke-static {v3}, LTa/a0;->d(Lcom/apple/android/music/collection/mediaapi/viewmodel/j;)Z

    .line 251
    .line 252
    .line 253
    move-result v3

    .line 254
    xor-int/lit8 v3, v3, 0x1

    .line 255
    .line 256
    invoke-static {v1, v3, v4, v6, v4}, Lw7/g0;->a(LM0/q;ZILz0/n;I)V

    .line 257
    .line 258
    .line 259
    :cond_3
    invoke-interface {v6}, Lz0/n;->J()V

    .line 260
    .line 261
    .line 262
    const v1, -0x2a46c5c9

    .line 263
    .line 264
    .line 265
    invoke-interface {v6, v1}, Lz0/n;->P(I)V

    .line 266
    .line 267
    .line 268
    invoke-virtual {v9}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getPlaylistSession()LJ9/a;

    .line 269
    .line 270
    .line 271
    move-result-object v1

    .line 272
    if-eqz v1, :cond_4

    .line 273
    .line 274
    invoke-interface {v1}, LJ9/a;->numOfItems()I

    .line 275
    .line 276
    .line 277
    move-result v1

    .line 278
    goto :goto_3

    .line 279
    :cond_4
    move v1, v4

    .line 280
    :goto_3
    if-lez v1, :cond_6

    .line 281
    .line 282
    invoke-virtual {v9}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getTitleToShow()LQj/x0;

    .line 283
    .line 284
    .line 285
    move-result-object v1

    .line 286
    invoke-static {v1, v6}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 287
    .line 288
    .line 289
    move-result-object v1

    .line 290
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-result-object v1

    .line 294
    check-cast v1, Ljava/lang/String;

    .line 295
    .line 296
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 297
    .line 298
    .line 299
    move-result v1

    .line 300
    if-nez v1, :cond_5

    .line 301
    .line 302
    move/from16 v1, p2

    .line 303
    .line 304
    goto :goto_4

    .line 305
    :cond_5
    move v1, v4

    .line 306
    :goto_4
    invoke-virtual {v9, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getQuickActionData(Z)Ljava/util/List;

    .line 307
    .line 308
    .line 309
    move-result-object v1

    .line 310
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 311
    .line 312
    .line 313
    move-result-object v3

    .line 314
    check-cast v3, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 315
    .line 316
    invoke-static {v3}, LTa/a0;->d(Lcom/apple/android/music/collection/mediaapi/viewmodel/j;)Z

    .line 317
    .line 318
    .line 319
    move-result v3

    .line 320
    xor-int/lit8 v3, v3, 0x1

    .line 321
    .line 322
    invoke-static {v1, v3, v6, v4}, Ls7/D;->a(Ljava/util/List;ZLz0/n;I)V

    .line 323
    .line 324
    .line 325
    :cond_6
    invoke-interface {v6}, Lz0/n;->J()V

    .line 326
    .line 327
    .line 328
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 329
    .line 330
    .line 331
    move-result-object v1

    .line 332
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 333
    .line 334
    invoke-static {v1}, LTa/a0;->d(Lcom/apple/android/music/collection/mediaapi/viewmodel/j;)Z

    .line 335
    .line 336
    .line 337
    move-result v1

    .line 338
    xor-int/lit8 v5, v1, 0x1

    .line 339
    .line 340
    iget-object v2, v0, Lcom/apple/android/music/ui/modal/m;->d:Lq7/j;

    .line 341
    .line 342
    const/4 v7, 0x0

    .line 343
    iget-object v3, v0, Lcom/apple/android/music/ui/modal/m;->e:LM0/q;

    .line 344
    .line 345
    const/4 v4, 0x0

    .line 346
    invoke-static/range {v2 .. v7}, Lw7/o0;->a(Lq7/j;Ljava/util/List;IZLz0/n;I)V

    .line 347
    .line 348
    .line 349
    sget-object v0, LSb/v;->a:LSb/v;

    .line 350
    .line 351
    const/4 v1, 0x6

    .line 352
    invoke-virtual {v0, v6, v1}, LSb/v;->a(Lz0/n;I)V

    .line 353
    .line 354
    .line 355
    invoke-interface {v6}, Lz0/n;->u()V

    .line 356
    .line 357
    .line 358
    invoke-interface {v6}, Lz0/n;->u()V

    .line 359
    .line 360
    .line 361
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 362
    .line 363
    return-object v0

    .line 364
    :cond_7
    invoke-static {}, LNj/K;->g()V

    .line 365
    .line 366
    .line 367
    throw p1

    .line 368
    :cond_8
    const/16 p1, 0x0

    .line 369
    .line 370
    invoke-static {}, LNj/K;->g()V

    .line 371
    .line 372
    .line 373
    throw p1
.end method
