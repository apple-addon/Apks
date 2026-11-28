.class public final Lcom/apple/android/music/settings2/fragment/SDKLinkedAppsSettingsFragment;
.super LYb/f;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0006\u00b2\u0006\u000c\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/settings2/fragment/SDKLinkedAppsSettingsFragment;",
        "LYb/f;",
        "<init>",
        "()V",
        "Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;",
        "state",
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
.field public static final synthetic b:I


# instance fields
.field public final a:Landroidx/lifecycle/d0;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, LYb/f;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/settings2/fragment/SDKLinkedAppsSettingsFragment$b;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/settings2/fragment/SDKLinkedAppsSettingsFragment$b;-><init>(Lcom/apple/android/music/settings2/fragment/SDKLinkedAppsSettingsFragment;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/settings2/fragment/SDKLinkedAppsSettingsFragment$c;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/settings2/fragment/SDKLinkedAppsSettingsFragment$c;-><init>(Lcom/apple/android/music/settings2/fragment/SDKLinkedAppsSettingsFragment$b;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v1, v2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 21
    .line 22
    const-class v2, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lcom/apple/android/music/settings2/fragment/SDKLinkedAppsSettingsFragment$d;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Lcom/apple/android/music/settings2/fragment/SDKLinkedAppsSettingsFragment$d;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/settings2/fragment/SDKLinkedAppsSettingsFragment$e;

    .line 34
    .line 35
    invoke-direct {v3, v0}, Lcom/apple/android/music/settings2/fragment/SDKLinkedAppsSettingsFragment$e;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/settings2/fragment/SDKLinkedAppsSettingsFragment$f;

    .line 39
    .line 40
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/settings2/fragment/SDKLinkedAppsSettingsFragment$f;-><init>(Lcom/apple/android/music/settings2/fragment/SDKLinkedAppsSettingsFragment;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/SDKLinkedAppsSettingsFragment;->a:Landroidx/lifecycle/d0;

    .line 48
    .line 49
    return-void
.end method


# virtual methods
.method public final PageContent(Lz0/n;I)V
    .locals 21

    .line 1
    move-object/from16 v2, p0

    .line 2
    .line 3
    move-object/from16 v9, p1

    .line 4
    .line 5
    const v0, 0x16fb7c14

    .line 6
    .line 7
    .line 8
    invoke-interface {v9, v0}, Lz0/n;->P(I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v2}, Lcom/apple/android/music/settings2/fragment/SDKLinkedAppsSettingsFragment;->s1()Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;->getState()LQj/x0;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {v0, v9}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;

    .line 28
    .line 29
    iget-object v1, v1, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;->a:Ljava/util/List;

    .line 30
    .line 31
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    check-cast v3, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;

    .line 36
    .line 37
    iget-object v3, v3, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;->a:Ljava/util/List;

    .line 38
    .line 39
    if-nez v3, :cond_0

    .line 40
    .line 41
    const v0, -0x56b91914

    .line 42
    .line 43
    .line 44
    invoke-interface {v9, v0}, Lz0/n;->P(I)V

    .line 45
    .line 46
    .line 47
    const/4 v0, 0x1

    .line 48
    const/4 v1, 0x0

    .line 49
    const/4 v2, 0x0

    .line 50
    invoke-static {v1, v9, v2, v0}, LSb/E1;->b(LO0/i;Lz0/n;II)V

    .line 51
    .line 52
    .line 53
    invoke-interface {v9}, Lz0/n;->J()V

    .line 54
    .line 55
    .line 56
    goto/16 :goto_5

    .line 57
    .line 58
    :cond_0
    move-object v3, v1

    .line 59
    check-cast v3, Ljava/util/Collection;

    .line 60
    .line 61
    if-eqz v3, :cond_d

    .line 62
    .line 63
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    if-eqz v3, :cond_1

    .line 68
    .line 69
    goto/16 :goto_4

    .line 70
    .line 71
    :cond_1
    const v3, 0x7f98fe31

    .line 72
    .line 73
    .line 74
    invoke-interface {v9, v3}, Lz0/n;->P(I)V

    .line 75
    .line 76
    .line 77
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    check-cast v3, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;

    .line 82
    .line 83
    iget-boolean v3, v3, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;->b:Z

    .line 84
    .line 85
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    check-cast v4, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;

    .line 90
    .line 91
    iget-object v4, v4, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;->c:Ljava/util/Set;

    .line 92
    .line 93
    const v5, -0x56b8ea6c

    .line 94
    .line 95
    .line 96
    invoke-interface {v9, v5}, Lz0/n;->P(I)V

    .line 97
    .line 98
    .line 99
    invoke-interface {v9, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v5

    .line 103
    invoke-interface {v9, v3}, Lz0/n;->c(Z)Z

    .line 104
    .line 105
    .line 106
    move-result v3

    .line 107
    or-int/2addr v3, v5

    .line 108
    invoke-interface {v9, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v4

    .line 112
    or-int/2addr v3, v4

    .line 113
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v4

    .line 117
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 118
    .line 119
    if-nez v3, :cond_2

    .line 120
    .line 121
    if-ne v4, v7, :cond_3

    .line 122
    .line 123
    :cond_2
    invoke-virtual {v2}, Lcom/apple/android/music/settings2/fragment/SDKLinkedAppsSettingsFragment;->s1()Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v4

    .line 131
    check-cast v4, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;

    .line 132
    .line 133
    iget-boolean v4, v4, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;->b:Z

    .line 134
    .line 135
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v5

    .line 139
    check-cast v5, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;

    .line 140
    .line 141
    iget-object v5, v5, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;->c:Ljava/util/Set;

    .line 142
    .line 143
    new-instance v10, Lcom/apple/android/music/settings2/fragment/SDKLinkedAppsSettingsFragment$a;

    .line 144
    .line 145
    invoke-virtual {v2}, Lcom/apple/android/music/settings2/fragment/SDKLinkedAppsSettingsFragment;->s1()Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;

    .line 146
    .line 147
    .line 148
    move-result-object v12

    .line 149
    const-string v15, "setSelection(Ljava/lang/String;Z)V"

    .line 150
    .line 151
    const/16 v16, 0x0

    .line 152
    .line 153
    const/4 v11, 0x2

    .line 154
    const-class v13, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;

    .line 155
    .line 156
    const-string v14, "setSelection"

    .line 157
    .line 158
    invoke-direct/range {v10 .. v16}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v3, v1, v4, v5, v10}, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;->getPreferenceItems(Ljava/util/List;ZLjava/util/Set;Loi/p;)Ljava/util/List;

    .line 162
    .line 163
    .line 164
    move-result-object v4

    .line 165
    invoke-interface {v9, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    :cond_3
    move-object v8, v4

    .line 169
    check-cast v8, Ljava/util/List;

    .line 170
    .line 171
    invoke-interface {v9}, Lz0/n;->J()V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v2}, Lcom/apple/android/music/settings2/fragment/SDKLinkedAppsSettingsFragment;->s1()Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;

    .line 175
    .line 176
    .line 177
    move-result-object v1

    .line 178
    invoke-virtual {v1}, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;->getSettingsManager()Lja/E0;

    .line 179
    .line 180
    .line 181
    move-result-object v10

    .line 182
    const v1, 0x7f140142

    .line 183
    .line 184
    .line 185
    invoke-static {v9, v1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v11

    .line 189
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    move-object v12, v0

    .line 194
    check-cast v12, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;

    .line 195
    .line 196
    const v0, -0x5e7f3f1b

    .line 197
    .line 198
    .line 199
    invoke-interface {v9, v0}, Lz0/n;->P(I)V

    .line 200
    .line 201
    .line 202
    const v0, 0x640eab26

    .line 203
    .line 204
    .line 205
    invoke-interface {v9, v0}, Lz0/n;->P(I)V

    .line 206
    .line 207
    .line 208
    iget-boolean v0, v12, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;->b:Z

    .line 209
    .line 210
    if-nez v0, :cond_6

    .line 211
    .line 212
    const v0, 0x7f1407fe

    .line 213
    .line 214
    .line 215
    invoke-static {v9, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v13

    .line 219
    const v0, 0x640ecd5e

    .line 220
    .line 221
    .line 222
    invoke-interface {v9, v0}, Lz0/n;->P(I)V

    .line 223
    .line 224
    .line 225
    invoke-interface {v9, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 226
    .line 227
    .line 228
    move-result v0

    .line 229
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v1

    .line 233
    if-nez v0, :cond_4

    .line 234
    .line 235
    if-ne v1, v7, :cond_5

    .line 236
    .line 237
    :cond_4
    new-instance v1, LF7/l;

    .line 238
    .line 239
    const/16 v0, 0x9

    .line 240
    .line 241
    invoke-direct {v1, v2, v0}, LF7/l;-><init>(Ljava/lang/Object;I)V

    .line 242
    .line 243
    .line 244
    invoke-interface {v9, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 245
    .line 246
    .line 247
    :cond_5
    move-object/from16 v17, v1

    .line 248
    .line 249
    check-cast v17, Loi/a;

    .line 250
    .line 251
    invoke-interface {v9}, Lz0/n;->J()V

    .line 252
    .line 253
    .line 254
    new-instance v12, LBa/C$d;

    .line 255
    .line 256
    const/4 v15, 0x0

    .line 257
    const/16 v16, 0x0

    .line 258
    .line 259
    const v14, 0x7f080790

    .line 260
    .line 261
    .line 262
    const/16 v18, 0xc

    .line 263
    .line 264
    invoke-direct/range {v12 .. v18}, LBa/C$d;-><init>(Ljava/lang/String;ILV0/y;Loi/l;Loi/a;I)V

    .line 265
    .line 266
    .line 267
    invoke-static {v12}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 268
    .line 269
    .line 270
    move-result-object v0

    .line 271
    invoke-interface {v9}, Lz0/n;->J()V

    .line 272
    .line 273
    .line 274
    invoke-interface {v9}, Lz0/n;->J()V

    .line 275
    .line 276
    .line 277
    :goto_0
    move-object v6, v0

    .line 278
    goto/16 :goto_3

    .line 279
    .line 280
    :cond_6
    invoke-interface {v9}, Lz0/n;->J()V

    .line 281
    .line 282
    .line 283
    const v0, 0x7f1407fd

    .line 284
    .line 285
    .line 286
    invoke-static {v9, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v14

    .line 290
    const v0, 0x640ef1b3

    .line 291
    .line 292
    .line 293
    invoke-interface {v9, v0}, Lz0/n;->P(I)V

    .line 294
    .line 295
    .line 296
    invoke-interface {v9, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 297
    .line 298
    .line 299
    move-result v0

    .line 300
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v1

    .line 304
    if-nez v0, :cond_7

    .line 305
    .line 306
    if-ne v1, v7, :cond_8

    .line 307
    .line 308
    :cond_7
    new-instance v0, Lcom/apple/android/music/settings2/fragment/D;

    .line 309
    .line 310
    const-string v5, "revokeSelectedApps()V"

    .line 311
    .line 312
    const/4 v6, 0x0

    .line 313
    const/4 v1, 0x0

    .line 314
    const-class v3, Lcom/apple/android/music/settings2/fragment/SDKLinkedAppsSettingsFragment;

    .line 315
    .line 316
    const-string v4, "revokeSelectedApps"

    .line 317
    .line 318
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 319
    .line 320
    .line 321
    invoke-interface {v9, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 322
    .line 323
    .line 324
    move-object v1, v0

    .line 325
    :cond_8
    check-cast v1, Lvi/g;

    .line 326
    .line 327
    invoke-interface {v9}, Lz0/n;->J()V

    .line 328
    .line 329
    .line 330
    move-object/from16 v18, v1

    .line 331
    .line 332
    check-cast v18, Loi/a;

    .line 333
    .line 334
    new-instance v13, LBa/C$d;

    .line 335
    .line 336
    const/16 v16, 0x0

    .line 337
    .line 338
    const/16 v17, 0x0

    .line 339
    .line 340
    const v15, 0x7f08063f

    .line 341
    .line 342
    .line 343
    const/16 v19, 0xc

    .line 344
    .line 345
    invoke-direct/range {v13 .. v19}, LBa/C$d;-><init>(Ljava/lang/String;ILV0/y;Loi/l;Loi/a;I)V

    .line 346
    .line 347
    .line 348
    const v0, 0x7f14046c

    .line 349
    .line 350
    .line 351
    invoke-static {v9, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 352
    .line 353
    .line 354
    move-result-object v15

    .line 355
    sget-wide v0, LV0/y;->i:J

    .line 356
    .line 357
    new-instance v3, LV0/y;

    .line 358
    .line 359
    invoke-direct {v3, v0, v1}, LV0/y;-><init>(J)V

    .line 360
    .line 361
    .line 362
    const v0, 0x640f151f

    .line 363
    .line 364
    .line 365
    invoke-interface {v9, v0}, Lz0/n;->P(I)V

    .line 366
    .line 367
    .line 368
    invoke-interface {v9, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 369
    .line 370
    .line 371
    move-result v0

    .line 372
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 373
    .line 374
    .line 375
    move-result-object v1

    .line 376
    if-nez v0, :cond_9

    .line 377
    .line 378
    if-ne v1, v7, :cond_a

    .line 379
    .line 380
    :cond_9
    new-instance v1, LF7/m;

    .line 381
    .line 382
    const/16 v0, 0x8

    .line 383
    .line 384
    invoke-direct {v1, v2, v0}, LF7/m;-><init>(Ljava/lang/Object;I)V

    .line 385
    .line 386
    .line 387
    invoke-interface {v9, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 388
    .line 389
    .line 390
    :cond_a
    move-object/from16 v19, v1

    .line 391
    .line 392
    check-cast v19, Loi/a;

    .line 393
    .line 394
    invoke-interface {v9}, Lz0/n;->J()V

    .line 395
    .line 396
    .line 397
    new-instance v14, LBa/C$d;

    .line 398
    .line 399
    const v16, 0x7f0804f0

    .line 400
    .line 401
    .line 402
    const/16 v18, 0x0

    .line 403
    .line 404
    const/16 v20, 0x8

    .line 405
    .line 406
    move-object/from16 v17, v3

    .line 407
    .line 408
    invoke-direct/range {v14 .. v20}, LBa/C$d;-><init>(Ljava/lang/String;ILV0/y;Loi/l;Loi/a;I)V

    .line 409
    .line 410
    .line 411
    iget-object v0, v12, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;->c:Ljava/util/Set;

    .line 412
    .line 413
    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    .line 414
    .line 415
    .line 416
    move-result v0

    .line 417
    if-nez v0, :cond_c

    .line 418
    .line 419
    iget-boolean v0, v12, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;->d:Z

    .line 420
    .line 421
    if-eqz v0, :cond_b

    .line 422
    .line 423
    goto :goto_1

    .line 424
    :cond_b
    filled-new-array {v13, v14}, [LBa/C$d;

    .line 425
    .line 426
    .line 427
    move-result-object v0

    .line 428
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 429
    .line 430
    .line 431
    move-result-object v0

    .line 432
    goto :goto_2

    .line 433
    :cond_c
    :goto_1
    invoke-static {v14}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 434
    .line 435
    .line 436
    move-result-object v0

    .line 437
    :goto_2
    invoke-interface {v9}, Lz0/n;->J()V

    .line 438
    .line 439
    .line 440
    goto/16 :goto_0

    .line 441
    .line 442
    :goto_3
    const/4 v7, 0x0

    .line 443
    move-object v0, v8

    .line 444
    const/4 v8, 0x0

    .line 445
    const/4 v2, 0x0

    .line 446
    const/4 v3, 0x0

    .line 447
    const/4 v5, 0x0

    .line 448
    move-object v1, v10

    .line 449
    const/4 v10, 0x0

    .line 450
    move-object v4, v11

    .line 451
    const/16 v11, 0x1ac

    .line 452
    .line 453
    invoke-static/range {v0 .. v11}, LSb/o2;->a(Ljava/util/List;Lja/E0;LO0/i;LO2/e;Ljava/lang/String;FLjava/util/List;LH0/h;LH0/h;Lz0/n;II)V

    .line 454
    .line 455
    .line 456
    invoke-interface {v9}, Lz0/n;->J()V

    .line 457
    .line 458
    .line 459
    goto :goto_5

    .line 460
    :cond_d
    :goto_4
    const v0, -0x56b9123f

    .line 461
    .line 462
    .line 463
    invoke-interface {v9, v0}, Lz0/n;->P(I)V

    .line 464
    .line 465
    .line 466
    const v0, 0x7f1408c2

    .line 467
    .line 468
    .line 469
    invoke-static {v9, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 470
    .line 471
    .line 472
    move-result-object v3

    .line 473
    const/4 v2, 0x0

    .line 474
    const/4 v4, 0x0

    .line 475
    const/4 v0, 0x0

    .line 476
    const/16 v1, 0xe

    .line 477
    .line 478
    move-object v5, v9

    .line 479
    invoke-static/range {v0 .. v5}, LSb/Z0;->b(IILO0/i;Ljava/lang/String;Ljava/lang/String;Lz0/n;)V

    .line 480
    .line 481
    .line 482
    invoke-interface/range {p1 .. p1}, Lz0/n;->J()V

    .line 483
    .line 484
    .line 485
    :goto_5
    invoke-interface/range {p1 .. p1}, Lz0/n;->J()V

    .line 486
    .line 487
    .line 488
    return-void
.end method

.method public final s1()Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/fragment/SDKLinkedAppsSettingsFragment;->a:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;

    .line 8
    .line 9
    return-object p0
.end method
