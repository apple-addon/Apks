.class public final Landroidx/compose/ui/platform/b$c;
.super Ly2/k;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/ui/platform/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation


# instance fields
.field public final synthetic b:Landroidx/compose/ui/platform/b;


# direct methods
.method public constructor <init>(Landroidx/compose/ui/platform/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/compose/ui/platform/b$c;->b:Landroidx/compose/ui/platform/b;

    .line 2
    .line 3
    invoke-direct {p0}, Ly2/k;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(ILy2/j;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/compose/ui/platform/b$c;->b:Landroidx/compose/ui/platform/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/compose/ui/platform/b;->j(ILy2/j;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final b(I)Ly2/j;
    .locals 37

    .line 1
    move/from16 v0, p1

    .line 2
    .line 3
    const/4 v2, 0x4

    .line 4
    move-object/from16 v6, p0

    .line 5
    .line 6
    iget-object v6, v6, Landroidx/compose/ui/platform/b$c;->b:Landroidx/compose/ui/platform/b;

    .line 7
    .line 8
    iget-object v7, v6, Landroidx/compose/ui/platform/b;->d:Landroidx/compose/ui/platform/a;

    .line 9
    .line 10
    invoke-virtual {v7}, Landroidx/compose/ui/platform/a;->getViewTreeOwners()Landroidx/compose/ui/platform/a$b;

    .line 11
    .line 12
    .line 13
    move-result-object v8

    .line 14
    if-eqz v8, :cond_0

    .line 15
    .line 16
    iget-object v8, v8, Landroidx/compose/ui/platform/a$b;->a:Landroidx/lifecycle/C;

    .line 17
    .line 18
    invoke-interface {v8}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 19
    .line 20
    .line 21
    move-result-object v8

    .line 22
    if-eqz v8, :cond_0

    .line 23
    .line 24
    invoke-virtual {v8}, Landroidx/lifecycle/u;->b()Landroidx/lifecycle/u$b;

    .line 25
    .line 26
    .line 27
    move-result-object v8

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v8, 0x0

    .line 30
    :goto_0
    sget-object v9, Landroidx/lifecycle/u$b;->DESTROYED:Landroidx/lifecycle/u$b;

    .line 31
    .line 32
    iget-object v10, v6, Landroidx/compose/ui/platform/b;->g:Landroid/view/accessibility/AccessibilityManager;

    .line 33
    .line 34
    if-ne v8, v9, :cond_1

    .line 35
    .line 36
    invoke-virtual {v10}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-nez v1, :cond_4

    .line 41
    .line 42
    invoke-static {}, Landroid/view/accessibility/AccessibilityNodeInfo;->obtain()Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    new-instance v4, Ly2/j;

    .line 47
    .line 48
    invoke-direct {v4, v1}, Ly2/j;-><init>(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 49
    .line 50
    .line 51
    goto/16 :goto_59

    .line 52
    .line 53
    :cond_1
    invoke-virtual {v6}, Landroidx/compose/ui/platform/b;->s()LF/k;

    .line 54
    .line 55
    .line 56
    move-result-object v8

    .line 57
    invoke-virtual {v8, v0}, LF/k;->b(I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v8

    .line 61
    check-cast v8, Lw1/A;

    .line 62
    .line 63
    if-nez v8, :cond_2

    .line 64
    .line 65
    invoke-virtual {v10}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    if-nez v1, :cond_4

    .line 70
    .line 71
    invoke-static {}, Landroid/view/accessibility/AccessibilityNodeInfo;->obtain()Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    new-instance v4, Ly2/j;

    .line 76
    .line 77
    invoke-direct {v4, v1}, Ly2/j;-><init>(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 78
    .line 79
    .line 80
    goto/16 :goto_59

    .line 81
    .line 82
    :cond_2
    iget-object v9, v8, Lw1/A;->a:Lw1/y;

    .line 83
    .line 84
    invoke-virtual {v9}, Lw1/y;->k()Lw1/q;

    .line 85
    .line 86
    .line 87
    move-result-object v11

    .line 88
    sget-object v12, Lw1/D;->n:Lw1/K;

    .line 89
    .line 90
    invoke-static {v11, v12}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v11

    .line 94
    sget-object v12, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 95
    .line 96
    invoke-static {v11, v12}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v11

    .line 100
    const/16 v12, 0x22

    .line 101
    .line 102
    if-eqz v11, :cond_5

    .line 103
    .line 104
    sget v13, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 105
    .line 106
    if-lt v13, v12, :cond_3

    .line 107
    .line 108
    invoke-static {v10}, Ly2/c;->a(Landroid/view/accessibility/AccessibilityManager;)Z

    .line 109
    .line 110
    .line 111
    move-result v13

    .line 112
    goto :goto_1

    .line 113
    :cond_3
    const/4 v13, 0x1

    .line 114
    :goto_1
    if-nez v13, :cond_5

    .line 115
    .line 116
    :cond_4
    const/4 v4, 0x0

    .line 117
    goto/16 :goto_59

    .line 118
    .line 119
    :cond_5
    invoke-static {}, Landroid/view/accessibility/AccessibilityNodeInfo;->obtain()Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 120
    .line 121
    .line 122
    move-result-object v13

    .line 123
    new-instance v14, Ly2/j;

    .line 124
    .line 125
    invoke-direct {v14, v13}, Ly2/j;-><init>(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 126
    .line 127
    .line 128
    iget-object v15, v14, Ly2/j;->a:Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 129
    .line 130
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 131
    .line 132
    const/4 v1, 0x0

    .line 133
    if-lt v4, v12, :cond_6

    .line 134
    .line 135
    invoke-static {v13, v11}, Ly2/j$c;->e(Landroid/view/accessibility/AccessibilityNodeInfo;Z)V

    .line 136
    .line 137
    .line 138
    const/16 v17, 0x1

    .line 139
    .line 140
    goto :goto_3

    .line 141
    :cond_6
    const/16 v17, 0x1

    .line 142
    .line 143
    invoke-virtual {v13}, Landroid/view/accessibility/AccessibilityNodeInfo;->getExtras()Landroid/os/Bundle;

    .line 144
    .line 145
    .line 146
    move-result-object v5

    .line 147
    if-eqz v5, :cond_8

    .line 148
    .line 149
    const-string v12, "androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY"

    .line 150
    .line 151
    invoke-virtual {v5, v12, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 152
    .line 153
    .line 154
    move-result v18

    .line 155
    and-int/lit8 v18, v18, -0x41

    .line 156
    .line 157
    if-eqz v11, :cond_7

    .line 158
    .line 159
    const/16 v11, 0x40

    .line 160
    .line 161
    goto :goto_2

    .line 162
    :cond_7
    move v11, v1

    .line 163
    :goto_2
    or-int v11, v18, v11

    .line 164
    .line 165
    invoke-virtual {v5, v12, v11}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 166
    .line 167
    .line 168
    :cond_8
    :goto_3
    const/4 v5, -0x1

    .line 169
    if-ne v0, v5, :cond_a

    .line 170
    .line 171
    invoke-virtual {v7}, Landroid/view/View;->getParentForAccessibility()Landroid/view/ViewParent;

    .line 172
    .line 173
    .line 174
    move-result-object v11

    .line 175
    instance-of v12, v11, Landroid/view/View;

    .line 176
    .line 177
    if-eqz v12, :cond_9

    .line 178
    .line 179
    check-cast v11, Landroid/view/View;

    .line 180
    .line 181
    goto :goto_4

    .line 182
    :cond_9
    const/4 v11, 0x0

    .line 183
    :goto_4
    iput v5, v14, Ly2/j;->b:I

    .line 184
    .line 185
    invoke-virtual {v13, v11}, Landroid/view/accessibility/AccessibilityNodeInfo;->setParent(Landroid/view/View;)V

    .line 186
    .line 187
    .line 188
    goto :goto_6

    .line 189
    :cond_a
    invoke-virtual {v9}, Lw1/y;->l()Lw1/y;

    .line 190
    .line 191
    .line 192
    move-result-object v11

    .line 193
    if-eqz v11, :cond_b

    .line 194
    .line 195
    iget v11, v11, Lw1/y;->g:I

    .line 196
    .line 197
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 198
    .line 199
    .line 200
    move-result-object v11

    .line 201
    goto :goto_5

    .line 202
    :cond_b
    const/4 v11, 0x0

    .line 203
    :goto_5
    if-eqz v11, :cond_a1

    .line 204
    .line 205
    invoke-virtual {v11}, Ljava/lang/Number;->intValue()I

    .line 206
    .line 207
    .line 208
    move-result v11

    .line 209
    invoke-virtual {v7}, Landroidx/compose/ui/platform/a;->getSemanticsOwner()Lw1/B;

    .line 210
    .line 211
    .line 212
    move-result-object v12

    .line 213
    invoke-virtual {v12}, Lw1/B;->a()Lw1/y;

    .line 214
    .line 215
    .line 216
    move-result-object v12

    .line 217
    iget v12, v12, Lw1/y;->g:I

    .line 218
    .line 219
    if-ne v11, v12, :cond_c

    .line 220
    .line 221
    move v11, v5

    .line 222
    :cond_c
    iput v11, v14, Ly2/j;->b:I

    .line 223
    .line 224
    invoke-virtual {v13, v7, v11}, Landroid/view/accessibility/AccessibilityNodeInfo;->setParent(Landroid/view/View;I)V

    .line 225
    .line 226
    .line 227
    :goto_6
    iput v0, v14, Ly2/j;->c:I

    .line 228
    .line 229
    invoke-virtual {v13, v7, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setSource(Landroid/view/View;I)V

    .line 230
    .line 231
    .line 232
    invoke-virtual {v6, v8}, Landroidx/compose/ui/platform/b;->k(Lw1/A;)Landroid/graphics/Rect;

    .line 233
    .line 234
    .line 235
    move-result-object v8

    .line 236
    invoke-virtual {v13, v8}, Landroid/view/accessibility/AccessibilityNodeInfo;->setBoundsInScreen(Landroid/graphics/Rect;)V

    .line 237
    .line 238
    .line 239
    invoke-virtual {v7}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 240
    .line 241
    .line 242
    move-result-object v8

    .line 243
    invoke-virtual {v8}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 244
    .line 245
    .line 246
    move-result-object v8

    .line 247
    const-string v11, "android.view.View"

    .line 248
    .line 249
    invoke-virtual {v14, v11}, Ly2/j;->h(Ljava/lang/CharSequence;)V

    .line 250
    .line 251
    .line 252
    sget-object v11, Lw1/D;->F:Lw1/K;

    .line 253
    .line 254
    iget-object v12, v9, Lw1/y;->d:Lw1/q;

    .line 255
    .line 256
    iget-object v1, v12, Lw1/q;->a:LF/K;

    .line 257
    .line 258
    invoke-virtual {v1, v11}, LF/V;->b(Ljava/lang/Object;)Z

    .line 259
    .line 260
    .line 261
    move-result v11

    .line 262
    if-eqz v11, :cond_d

    .line 263
    .line 264
    const-string v11, "android.widget.EditText"

    .line 265
    .line 266
    invoke-virtual {v14, v11}, Ly2/j;->h(Ljava/lang/CharSequence;)V

    .line 267
    .line 268
    .line 269
    :cond_d
    sget-object v11, Lw1/D;->B:Lw1/K;

    .line 270
    .line 271
    invoke-virtual {v1, v11}, LF/V;->b(Ljava/lang/Object;)Z

    .line 272
    .line 273
    .line 274
    move-result v11

    .line 275
    if-eqz v11, :cond_e

    .line 276
    .line 277
    const-string v11, "android.widget.TextView"

    .line 278
    .line 279
    invoke-virtual {v14, v11}, Ly2/j;->h(Ljava/lang/CharSequence;)V

    .line 280
    .line 281
    .line 282
    :cond_e
    sget-object v11, Lw1/D;->y:Lw1/K;

    .line 283
    .line 284
    invoke-static {v12, v11}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 285
    .line 286
    .line 287
    move-result-object v11

    .line 288
    check-cast v11, Lw1/l;

    .line 289
    .line 290
    if-eqz v11, :cond_14

    .line 291
    .line 292
    iget-boolean v5, v9, Lw1/y;->e:Z

    .line 293
    .line 294
    if-nez v5, :cond_f

    .line 295
    .line 296
    invoke-static {v2, v9}, Lw1/y;->j(ILw1/y;)Ljava/util/List;

    .line 297
    .line 298
    .line 299
    move-result-object v5

    .line 300
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    .line 301
    .line 302
    .line 303
    move-result v5

    .line 304
    if-eqz v5, :cond_13

    .line 305
    .line 306
    :cond_f
    const-string v5, "AccessibilityNodeInfo.roleDescription"

    .line 307
    .line 308
    iget v3, v11, Lw1/l;->a:I

    .line 309
    .line 310
    if-ne v3, v2, :cond_10

    .line 311
    .line 312
    const v3, 0x7f140b18

    .line 313
    .line 314
    .line 315
    invoke-virtual {v8, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 316
    .line 317
    .line 318
    move-result-object v3

    .line 319
    invoke-virtual {v13}, Landroid/view/accessibility/AccessibilityNodeInfo;->getExtras()Landroid/os/Bundle;

    .line 320
    .line 321
    .line 322
    move-result-object v2

    .line 323
    invoke-virtual {v2, v5, v3}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 324
    .line 325
    .line 326
    goto :goto_7

    .line 327
    :cond_10
    const/4 v2, 0x2

    .line 328
    if-ne v3, v2, :cond_11

    .line 329
    .line 330
    const v2, 0x7f140b14

    .line 331
    .line 332
    .line 333
    invoke-virtual {v8, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 334
    .line 335
    .line 336
    move-result-object v2

    .line 337
    invoke-virtual {v13}, Landroid/view/accessibility/AccessibilityNodeInfo;->getExtras()Landroid/os/Bundle;

    .line 338
    .line 339
    .line 340
    move-result-object v3

    .line 341
    invoke-virtual {v3, v5, v2}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 342
    .line 343
    .line 344
    goto :goto_7

    .line 345
    :cond_11
    invoke-static {v3}, Lp1/Y0;->d(I)Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object v2

    .line 349
    const/4 v5, 0x5

    .line 350
    if-ne v3, v5, :cond_12

    .line 351
    .line 352
    invoke-virtual {v9}, Lw1/y;->o()Z

    .line 353
    .line 354
    .line 355
    move-result v3

    .line 356
    if-nez v3, :cond_12

    .line 357
    .line 358
    iget-boolean v3, v12, Lw1/q;->c:Z

    .line 359
    .line 360
    if-eqz v3, :cond_13

    .line 361
    .line 362
    :cond_12
    invoke-virtual {v14, v2}, Ly2/j;->h(Ljava/lang/CharSequence;)V

    .line 363
    .line 364
    .line 365
    :cond_13
    :goto_7
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 366
    .line 367
    :cond_14
    invoke-virtual {v7}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 368
    .line 369
    .line 370
    move-result-object v2

    .line 371
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 372
    .line 373
    .line 374
    move-result-object v2

    .line 375
    invoke-virtual {v13, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->setPackageName(Ljava/lang/CharSequence;)V

    .line 376
    .line 377
    .line 378
    invoke-static {v9}, Lw1/C;->d(Lw1/y;)Z

    .line 379
    .line 380
    .line 381
    move-result v2

    .line 382
    invoke-virtual {v13, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->setImportantForAccessibility(Z)V

    .line 383
    .line 384
    .line 385
    const/16 v2, 0x22

    .line 386
    .line 387
    if-lt v4, v2, :cond_15

    .line 388
    .line 389
    invoke-static {v10}, Ly2/c;->a(Landroid/view/accessibility/AccessibilityManager;)Z

    .line 390
    .line 391
    .line 392
    move-result v2

    .line 393
    :goto_8
    const/4 v3, 0x4

    .line 394
    goto :goto_9

    .line 395
    :cond_15
    move/from16 v2, v17

    .line 396
    .line 397
    goto :goto_8

    .line 398
    :goto_9
    invoke-static {v3, v9}, Lw1/y;->j(ILw1/y;)Ljava/util/List;

    .line 399
    .line 400
    .line 401
    move-result-object v4

    .line 402
    move-object v3, v4

    .line 403
    check-cast v3, Ljava/util/Collection;

    .line 404
    .line 405
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 406
    .line 407
    .line 408
    move-result v3

    .line 409
    move/from16 p0, v2

    .line 410
    .line 411
    const/4 v5, 0x0

    .line 412
    const/4 v10, 0x0

    .line 413
    :goto_a
    iget-object v2, v6, Landroidx/compose/ui/platform/b;->m0:LF/z;

    .line 414
    .line 415
    if-ge v5, v3, :cond_1c

    .line 416
    .line 417
    invoke-interface {v4, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 418
    .line 419
    .line 420
    move-result-object v20

    .line 421
    move/from16 v21, v3

    .line 422
    .line 423
    move-object/from16 v3, v20

    .line 424
    .line 425
    check-cast v3, Lw1/y;

    .line 426
    .line 427
    move-object/from16 v20, v4

    .line 428
    .line 429
    invoke-virtual {v6}, Landroidx/compose/ui/platform/b;->s()LF/k;

    .line 430
    .line 431
    .line 432
    move-result-object v4

    .line 433
    move/from16 v22, v5

    .line 434
    .line 435
    iget v5, v3, Lw1/y;->g:I

    .line 436
    .line 437
    invoke-virtual {v4, v5}, LF/k;->a(I)Z

    .line 438
    .line 439
    .line 440
    move-result v4

    .line 441
    if-eqz v4, :cond_1b

    .line 442
    .line 443
    invoke-virtual {v7}, Landroidx/compose/ui/platform/a;->getAndroidViewsHandler$ui()Lp1/X;

    .line 444
    .line 445
    .line 446
    move-result-object v4

    .line 447
    invoke-virtual {v4}, Lp1/X;->getLayoutNodeToHolder()Ljava/util/HashMap;

    .line 448
    .line 449
    .line 450
    move-result-object v4

    .line 451
    iget-object v5, v3, Lw1/y;->c:Lo1/E;

    .line 452
    .line 453
    invoke-virtual {v4, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 454
    .line 455
    .line 456
    move-result-object v4

    .line 457
    check-cast v4, LR1/b;

    .line 458
    .line 459
    iget v3, v3, Lw1/y;->g:I

    .line 460
    .line 461
    const/4 v5, -0x1

    .line 462
    if-ne v3, v5, :cond_16

    .line 463
    .line 464
    goto :goto_d

    .line 465
    :cond_16
    if-eqz v4, :cond_17

    .line 466
    .line 467
    invoke-virtual {v15, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->addChild(Landroid/view/View;)V

    .line 468
    .line 469
    .line 470
    goto :goto_c

    .line 471
    :cond_17
    invoke-virtual {v6}, Landroidx/compose/ui/platform/b;->s()LF/k;

    .line 472
    .line 473
    .line 474
    move-result-object v4

    .line 475
    invoke-virtual {v4, v3}, LF/k;->b(I)Ljava/lang/Object;

    .line 476
    .line 477
    .line 478
    move-result-object v4

    .line 479
    check-cast v4, Lw1/A;

    .line 480
    .line 481
    if-eqz v4, :cond_18

    .line 482
    .line 483
    iget-object v4, v4, Lw1/A;->a:Lw1/y;

    .line 484
    .line 485
    if-eqz v4, :cond_18

    .line 486
    .line 487
    invoke-virtual {v4}, Lw1/y;->k()Lw1/q;

    .line 488
    .line 489
    .line 490
    move-result-object v4

    .line 491
    sget-object v5, Lw1/D;->n:Lw1/K;

    .line 492
    .line 493
    invoke-static {v4, v5}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 494
    .line 495
    .line 496
    move-result-object v4

    .line 497
    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 498
    .line 499
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 500
    .line 501
    .line 502
    move-result v4

    .line 503
    goto :goto_b

    .line 504
    :cond_18
    const/4 v4, 0x0

    .line 505
    :goto_b
    if-nez p0, :cond_19

    .line 506
    .line 507
    if-nez v4, :cond_1a

    .line 508
    .line 509
    :cond_19
    invoke-virtual {v15, v7, v3}, Landroid/view/accessibility/AccessibilityNodeInfo;->addChild(Landroid/view/View;I)V

    .line 510
    .line 511
    .line 512
    :cond_1a
    :goto_c
    invoke-virtual {v2, v3, v10}, LF/z;->f(II)V

    .line 513
    .line 514
    .line 515
    add-int/lit8 v10, v10, 0x1

    .line 516
    .line 517
    :cond_1b
    :goto_d
    add-int/lit8 v5, v22, 0x1

    .line 518
    .line 519
    move-object/from16 v4, v20

    .line 520
    .line 521
    move/from16 v3, v21

    .line 522
    .line 523
    goto :goto_a

    .line 524
    :cond_1c
    iget v3, v6, Landroidx/compose/ui/platform/b;->x:I

    .line 525
    .line 526
    if-ne v0, v3, :cond_1d

    .line 527
    .line 528
    move/from16 v3, v17

    .line 529
    .line 530
    invoke-virtual {v15, v3}, Landroid/view/accessibility/AccessibilityNodeInfo;->setAccessibilityFocused(Z)V

    .line 531
    .line 532
    .line 533
    sget-object v3, Ly2/j$a;->i:Ly2/j$a;

    .line 534
    .line 535
    invoke-virtual {v14, v3}, Ly2/j;->b(Ly2/j$a;)V

    .line 536
    .line 537
    .line 538
    goto :goto_e

    .line 539
    :cond_1d
    const/4 v3, 0x0

    .line 540
    invoke-virtual {v15, v3}, Landroid/view/accessibility/AccessibilityNodeInfo;->setAccessibilityFocused(Z)V

    .line 541
    .line 542
    .line 543
    sget-object v3, Ly2/j$a;->h:Ly2/j$a;

    .line 544
    .line 545
    invoke-virtual {v14, v3}, Ly2/j;->b(Ly2/j$a;)V

    .line 546
    .line 547
    .line 548
    :goto_e
    invoke-static {v9}, Lp1/v;->f(Lw1/y;)Lz1/c;

    .line 549
    .line 550
    .line 551
    move-result-object v3

    .line 552
    if-eqz v3, :cond_40

    .line 553
    .line 554
    iget-object v4, v6, Landroidx/compose/ui/platform/b;->d:Landroidx/compose/ui/platform/a;

    .line 555
    .line 556
    invoke-virtual {v4}, Landroidx/compose/ui/platform/a;->getFontFamilyResolver()LD1/f$a;

    .line 557
    .line 558
    .line 559
    invoke-virtual {v4}, Landroidx/compose/ui/platform/a;->getDensity()LO1/c;

    .line 560
    .line 561
    .line 562
    move-result-object v23

    .line 563
    new-instance v4, Landroid/text/SpannableString;

    .line 564
    .line 565
    iget-object v5, v3, Lz1/c;->b:Ljava/lang/String;

    .line 566
    .line 567
    invoke-direct {v4, v5}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 568
    .line 569
    .line 570
    iget-object v10, v3, Lz1/c;->c:Ljava/util/ArrayList;

    .line 571
    .line 572
    move-object/from16 v26, v5

    .line 573
    .line 574
    if-eqz v10, :cond_2e

    .line 575
    .line 576
    invoke-interface {v10}, Ljava/util/Collection;->size()I

    .line 577
    .line 578
    .line 579
    move-result v5

    .line 580
    move-object/from16 v27, v7

    .line 581
    .line 582
    const/4 v7, 0x0

    .line 583
    :goto_f
    if-ge v7, v5, :cond_2d

    .line 584
    .line 585
    invoke-interface {v10, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 586
    .line 587
    .line 588
    move-result-object v20

    .line 589
    move/from16 v28, v5

    .line 590
    .line 591
    move-object/from16 v5, v20

    .line 592
    .line 593
    check-cast v5, Lz1/c$d;

    .line 594
    .line 595
    move/from16 v29, v7

    .line 596
    .line 597
    iget-object v7, v5, Lz1/c$d;->a:Ljava/lang/Object;

    .line 598
    .line 599
    check-cast v7, Lz1/L;

    .line 600
    .line 601
    move-object/from16 v30, v10

    .line 602
    .line 603
    iget-object v10, v7, Lz1/L;->a:LK1/k;

    .line 604
    .line 605
    move-object/from16 v31, v11

    .line 606
    .line 607
    invoke-interface {v10}, LK1/k;->a()J

    .line 608
    .line 609
    .line 610
    move-result-wide v10

    .line 611
    move-object/from16 v32, v2

    .line 612
    .line 613
    iget-object v2, v7, Lz1/L;->a:LK1/k;

    .line 614
    .line 615
    move-object/from16 v34, v8

    .line 616
    .line 617
    move-object/from16 v33, v9

    .line 618
    .line 619
    invoke-interface {v2}, LK1/k;->a()J

    .line 620
    .line 621
    .line 622
    move-result-wide v8

    .line 623
    invoke-static {v10, v11, v8, v9}, LV0/y;->c(JJ)Z

    .line 624
    .line 625
    .line 626
    move-result v8

    .line 627
    const-wide/16 v35, 0x10

    .line 628
    .line 629
    if-eqz v8, :cond_1e

    .line 630
    .line 631
    goto :goto_10

    .line 632
    :cond_1e
    cmp-long v2, v10, v35

    .line 633
    .line 634
    if-eqz v2, :cond_1f

    .line 635
    .line 636
    new-instance v2, LK1/c;

    .line 637
    .line 638
    invoke-direct {v2, v10, v11}, LK1/c;-><init>(J)V

    .line 639
    .line 640
    .line 641
    goto :goto_10

    .line 642
    :cond_1f
    sget-object v2, LK1/k$a;->a:LK1/k$a;

    .line 643
    .line 644
    :goto_10
    invoke-interface {v2}, LK1/k;->a()J

    .line 645
    .line 646
    .line 647
    move-result-wide v8

    .line 648
    iget v2, v5, Lz1/c$d;->b:I

    .line 649
    .line 650
    iget v5, v5, Lz1/c$d;->c:I

    .line 651
    .line 652
    invoke-static {v4, v8, v9, v2, v5}, LI1/b;->c(Landroid/text/Spannable;JII)V

    .line 653
    .line 654
    .line 655
    iget-wide v8, v7, Lz1/L;->b:J

    .line 656
    .line 657
    move/from16 v24, v2

    .line 658
    .line 659
    move-object/from16 v20, v4

    .line 660
    .line 661
    move/from16 v25, v5

    .line 662
    .line 663
    move-wide/from16 v21, v8

    .line 664
    .line 665
    invoke-static/range {v20 .. v25}, LI1/b;->d(Landroid/text/Spannable;JLO1/c;II)V

    .line 666
    .line 667
    .line 668
    move-object/from16 v2, v20

    .line 669
    .line 670
    move/from16 v4, v24

    .line 671
    .line 672
    iget-object v8, v7, Lz1/L;->c:LD1/p;

    .line 673
    .line 674
    iget-object v9, v7, Lz1/L;->d:LD1/n;

    .line 675
    .line 676
    if-nez v8, :cond_21

    .line 677
    .line 678
    if-eqz v9, :cond_20

    .line 679
    .line 680
    goto :goto_11

    .line 681
    :cond_20
    const/16 v8, 0x21

    .line 682
    .line 683
    goto :goto_17

    .line 684
    :cond_21
    :goto_11
    if-nez v8, :cond_22

    .line 685
    .line 686
    sget-object v8, LD1/p;->d:LD1/p;

    .line 687
    .line 688
    :cond_22
    if-eqz v9, :cond_23

    .line 689
    .line 690
    iget v9, v9, LD1/n;->a:I

    .line 691
    .line 692
    goto :goto_12

    .line 693
    :cond_23
    const/4 v9, 0x0

    .line 694
    :goto_12
    new-instance v10, Landroid/text/style/StyleSpan;

    .line 695
    .line 696
    sget-object v11, LD1/p;->b:LD1/p;

    .line 697
    .line 698
    iget v8, v8, LD1/p;->a:I

    .line 699
    .line 700
    iget v11, v11, LD1/p;->a:I

    .line 701
    .line 702
    invoke-static {v8, v11}, Lkotlin/jvm/internal/l;->h(II)I

    .line 703
    .line 704
    .line 705
    move-result v8

    .line 706
    if-ltz v8, :cond_24

    .line 707
    .line 708
    const/4 v8, 0x1

    .line 709
    :goto_13
    const/4 v11, 0x1

    .line 710
    goto :goto_14

    .line 711
    :cond_24
    const/4 v8, 0x0

    .line 712
    goto :goto_13

    .line 713
    :goto_14
    if-ne v9, v11, :cond_25

    .line 714
    .line 715
    const/4 v9, 0x1

    .line 716
    goto :goto_15

    .line 717
    :cond_25
    const/4 v9, 0x0

    .line 718
    :goto_15
    if-eqz v9, :cond_26

    .line 719
    .line 720
    if-eqz v8, :cond_26

    .line 721
    .line 722
    const/4 v8, 0x3

    .line 723
    goto :goto_16

    .line 724
    :cond_26
    if-eqz v8, :cond_27

    .line 725
    .line 726
    const/4 v8, 0x1

    .line 727
    goto :goto_16

    .line 728
    :cond_27
    if-eqz v9, :cond_28

    .line 729
    .line 730
    const/4 v8, 0x2

    .line 731
    goto :goto_16

    .line 732
    :cond_28
    const/4 v8, 0x0

    .line 733
    :goto_16
    invoke-direct {v10, v8}, Landroid/text/style/StyleSpan;-><init>(I)V

    .line 734
    .line 735
    .line 736
    const/16 v8, 0x21

    .line 737
    .line 738
    invoke-virtual {v2, v10, v4, v5, v8}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 739
    .line 740
    .line 741
    :goto_17
    iget-object v9, v7, Lz1/L;->m:LK1/i;

    .line 742
    .line 743
    if-eqz v9, :cond_2a

    .line 744
    .line 745
    iget v9, v9, LK1/i;->a:I

    .line 746
    .line 747
    const/16 v17, 0x1

    .line 748
    .line 749
    or-int/lit8 v10, v9, 0x1

    .line 750
    .line 751
    if-ne v10, v9, :cond_29

    .line 752
    .line 753
    new-instance v10, Landroid/text/style/UnderlineSpan;

    .line 754
    .line 755
    invoke-direct {v10}, Landroid/text/style/UnderlineSpan;-><init>()V

    .line 756
    .line 757
    .line 758
    invoke-virtual {v2, v10, v4, v5, v8}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 759
    .line 760
    .line 761
    :cond_29
    const/16 v19, 0x2

    .line 762
    .line 763
    or-int/lit8 v10, v9, 0x2

    .line 764
    .line 765
    if-ne v10, v9, :cond_2a

    .line 766
    .line 767
    new-instance v9, Landroid/text/style/StrikethroughSpan;

    .line 768
    .line 769
    invoke-direct {v9}, Landroid/text/style/StrikethroughSpan;-><init>()V

    .line 770
    .line 771
    .line 772
    invoke-virtual {v2, v9, v4, v5, v8}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 773
    .line 774
    .line 775
    :cond_2a
    iget-object v9, v7, Lz1/L;->j:LK1/l;

    .line 776
    .line 777
    if-eqz v9, :cond_2b

    .line 778
    .line 779
    new-instance v10, Landroid/text/style/ScaleXSpan;

    .line 780
    .line 781
    iget v9, v9, LK1/l;->a:F

    .line 782
    .line 783
    invoke-direct {v10, v9}, Landroid/text/style/ScaleXSpan;-><init>(F)V

    .line 784
    .line 785
    .line 786
    invoke-virtual {v2, v10, v4, v5, v8}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 787
    .line 788
    .line 789
    :cond_2b
    iget-object v8, v7, Lz1/L;->k:LG1/c;

    .line 790
    .line 791
    invoke-static {v2, v8, v4, v5}, LI1/b;->e(Landroid/text/Spannable;LG1/c;II)V

    .line 792
    .line 793
    .line 794
    iget-wide v7, v7, Lz1/L;->l:J

    .line 795
    .line 796
    cmp-long v9, v7, v35

    .line 797
    .line 798
    if-eqz v9, :cond_2c

    .line 799
    .line 800
    new-instance v9, Landroid/text/style/BackgroundColorSpan;

    .line 801
    .line 802
    invoke-static {v7, v8}, LF3/m;->L(J)I

    .line 803
    .line 804
    .line 805
    move-result v7

    .line 806
    invoke-direct {v9, v7}, Landroid/text/style/BackgroundColorSpan;-><init>(I)V

    .line 807
    .line 808
    .line 809
    const/16 v8, 0x21

    .line 810
    .line 811
    invoke-virtual {v2, v9, v4, v5, v8}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 812
    .line 813
    .line 814
    :cond_2c
    const/16 v17, 0x1

    .line 815
    .line 816
    add-int/lit8 v7, v29, 0x1

    .line 817
    .line 818
    move-object v4, v2

    .line 819
    move/from16 v5, v28

    .line 820
    .line 821
    move-object/from16 v10, v30

    .line 822
    .line 823
    move-object/from16 v11, v31

    .line 824
    .line 825
    move-object/from16 v2, v32

    .line 826
    .line 827
    move-object/from16 v9, v33

    .line 828
    .line 829
    move-object/from16 v8, v34

    .line 830
    .line 831
    goto/16 :goto_f

    .line 832
    .line 833
    :cond_2d
    :goto_18
    move-object/from16 v32, v2

    .line 834
    .line 835
    move-object v2, v4

    .line 836
    move-object/from16 v34, v8

    .line 837
    .line 838
    move-object/from16 v33, v9

    .line 839
    .line 840
    move-object/from16 v31, v11

    .line 841
    .line 842
    goto :goto_19

    .line 843
    :cond_2e
    move-object/from16 v27, v7

    .line 844
    .line 845
    goto :goto_18

    .line 846
    :goto_19
    invoke-virtual/range {v26 .. v26}, Ljava/lang/String;->length()I

    .line 847
    .line 848
    .line 849
    move-result v4

    .line 850
    sget-object v5, Lbi/x;->a:Lbi/x;

    .line 851
    .line 852
    iget-object v7, v3, Lz1/c;->a:Ljava/util/List;

    .line 853
    .line 854
    if-eqz v7, :cond_32

    .line 855
    .line 856
    new-instance v8, Ljava/util/ArrayList;

    .line 857
    .line 858
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 859
    .line 860
    .line 861
    move-result v9

    .line 862
    invoke-direct {v8, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 863
    .line 864
    .line 865
    move-object v9, v7

    .line 866
    check-cast v9, Ljava/util/Collection;

    .line 867
    .line 868
    invoke-interface {v9}, Ljava/util/Collection;->size()I

    .line 869
    .line 870
    .line 871
    move-result v9

    .line 872
    const/4 v10, 0x0

    .line 873
    :goto_1a
    if-ge v10, v9, :cond_31

    .line 874
    .line 875
    invoke-interface {v7, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 876
    .line 877
    .line 878
    move-result-object v11

    .line 879
    move-object/from16 v20, v5

    .line 880
    .line 881
    move-object v5, v11

    .line 882
    check-cast v5, Lz1/c$d;

    .line 883
    .line 884
    move/from16 v21, v9

    .line 885
    .line 886
    iget-object v9, v5, Lz1/c$d;->a:Ljava/lang/Object;

    .line 887
    .line 888
    instance-of v9, v9, Lz1/Z;

    .line 889
    .line 890
    if-eqz v9, :cond_30

    .line 891
    .line 892
    iget v9, v5, Lz1/c$d;->b:I

    .line 893
    .line 894
    iget v5, v5, Lz1/c$d;->c:I

    .line 895
    .line 896
    move/from16 v22, v10

    .line 897
    .line 898
    const/4 v10, 0x0

    .line 899
    invoke-static {v10, v4, v9, v5}, Lz1/e;->b(IIII)Z

    .line 900
    .line 901
    .line 902
    move-result v5

    .line 903
    if-eqz v5, :cond_2f

    .line 904
    .line 905
    invoke-virtual {v8, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 906
    .line 907
    .line 908
    :cond_2f
    :goto_1b
    const/16 v17, 0x1

    .line 909
    .line 910
    goto :goto_1c

    .line 911
    :cond_30
    move/from16 v22, v10

    .line 912
    .line 913
    goto :goto_1b

    .line 914
    :goto_1c
    add-int/lit8 v10, v22, 0x1

    .line 915
    .line 916
    move-object/from16 v5, v20

    .line 917
    .line 918
    move/from16 v9, v21

    .line 919
    .line 920
    goto :goto_1a

    .line 921
    :cond_31
    move-object/from16 v20, v5

    .line 922
    .line 923
    goto :goto_1d

    .line 924
    :cond_32
    move-object/from16 v20, v5

    .line 925
    .line 926
    move-object/from16 v8, v20

    .line 927
    .line 928
    :goto_1d
    move-object v4, v8

    .line 929
    check-cast v4, Ljava/util/Collection;

    .line 930
    .line 931
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 932
    .line 933
    .line 934
    move-result v4

    .line 935
    const/4 v5, 0x0

    .line 936
    :goto_1e
    if-ge v5, v4, :cond_34

    .line 937
    .line 938
    invoke-interface {v8, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 939
    .line 940
    .line 941
    move-result-object v9

    .line 942
    check-cast v9, Lz1/c$d;

    .line 943
    .line 944
    iget-object v10, v9, Lz1/c$d;->a:Ljava/lang/Object;

    .line 945
    .line 946
    check-cast v10, Lz1/Z;

    .line 947
    .line 948
    instance-of v11, v10, Lz1/b0;

    .line 949
    .line 950
    if-eqz v11, :cond_33

    .line 951
    .line 952
    check-cast v10, Lz1/b0;

    .line 953
    .line 954
    new-instance v11, Landroid/text/style/TtsSpan$VerbatimBuilder;

    .line 955
    .line 956
    iget-object v10, v10, Lz1/b0;->a:Ljava/lang/String;

    .line 957
    .line 958
    invoke-direct {v11, v10}, Landroid/text/style/TtsSpan$VerbatimBuilder;-><init>(Ljava/lang/String;)V

    .line 959
    .line 960
    .line 961
    invoke-virtual {v11}, Landroid/text/style/TtsSpan$Builder;->build()Landroid/text/style/TtsSpan;

    .line 962
    .line 963
    .line 964
    move-result-object v10

    .line 965
    iget v11, v9, Lz1/c$d;->b:I

    .line 966
    .line 967
    iget v9, v9, Lz1/c$d;->c:I

    .line 968
    .line 969
    move/from16 v21, v4

    .line 970
    .line 971
    const/16 v4, 0x21

    .line 972
    .line 973
    invoke-virtual {v2, v10, v11, v9, v4}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 974
    .line 975
    .line 976
    const/16 v17, 0x1

    .line 977
    .line 978
    add-int/lit8 v5, v5, 0x1

    .line 979
    .line 980
    move/from16 v4, v21

    .line 981
    .line 982
    goto :goto_1e

    .line 983
    :cond_33
    new-instance v0, Lai/n;

    .line 984
    .line 985
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 986
    .line 987
    .line 988
    throw v0

    .line 989
    :cond_34
    invoke-virtual/range {v26 .. v26}, Ljava/lang/String;->length()I

    .line 990
    .line 991
    .line 992
    move-result v4

    .line 993
    if-eqz v7, :cond_37

    .line 994
    .line 995
    new-instance v5, Ljava/util/ArrayList;

    .line 996
    .line 997
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 998
    .line 999
    .line 1000
    move-result v8

    .line 1001
    invoke-direct {v5, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 1002
    .line 1003
    .line 1004
    move-object v8, v7

    .line 1005
    check-cast v8, Ljava/util/Collection;

    .line 1006
    .line 1007
    invoke-interface {v8}, Ljava/util/Collection;->size()I

    .line 1008
    .line 1009
    .line 1010
    move-result v8

    .line 1011
    const/4 v9, 0x0

    .line 1012
    :goto_1f
    if-ge v9, v8, :cond_38

    .line 1013
    .line 1014
    invoke-interface {v7, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1015
    .line 1016
    .line 1017
    move-result-object v10

    .line 1018
    move-object v11, v10

    .line 1019
    check-cast v11, Lz1/c$d;

    .line 1020
    .line 1021
    move-object/from16 v21, v7

    .line 1022
    .line 1023
    iget-object v7, v11, Lz1/c$d;->a:Ljava/lang/Object;

    .line 1024
    .line 1025
    instance-of v7, v7, Lz1/a0;

    .line 1026
    .line 1027
    if-eqz v7, :cond_36

    .line 1028
    .line 1029
    iget v7, v11, Lz1/c$d;->b:I

    .line 1030
    .line 1031
    iget v11, v11, Lz1/c$d;->c:I

    .line 1032
    .line 1033
    move/from16 v20, v8

    .line 1034
    .line 1035
    const/4 v8, 0x0

    .line 1036
    invoke-static {v8, v4, v7, v11}, Lz1/e;->b(IIII)Z

    .line 1037
    .line 1038
    .line 1039
    move-result v7

    .line 1040
    if-eqz v7, :cond_35

    .line 1041
    .line 1042
    invoke-virtual {v5, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1043
    .line 1044
    .line 1045
    :cond_35
    :goto_20
    const/16 v17, 0x1

    .line 1046
    .line 1047
    goto :goto_21

    .line 1048
    :cond_36
    move/from16 v20, v8

    .line 1049
    .line 1050
    goto :goto_20

    .line 1051
    :goto_21
    add-int/lit8 v9, v9, 0x1

    .line 1052
    .line 1053
    move/from16 v8, v20

    .line 1054
    .line 1055
    move-object/from16 v7, v21

    .line 1056
    .line 1057
    goto :goto_1f

    .line 1058
    :cond_37
    move-object/from16 v5, v20

    .line 1059
    .line 1060
    :cond_38
    move-object v4, v5

    .line 1061
    check-cast v4, Ljava/util/Collection;

    .line 1062
    .line 1063
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 1064
    .line 1065
    .line 1066
    move-result v4

    .line 1067
    const/4 v7, 0x0

    .line 1068
    :goto_22
    iget-object v8, v6, Landroidx/compose/ui/platform/b;->i0:LH1/p;

    .line 1069
    .line 1070
    if-ge v7, v4, :cond_3a

    .line 1071
    .line 1072
    invoke-interface {v5, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1073
    .line 1074
    .line 1075
    move-result-object v9

    .line 1076
    check-cast v9, Lz1/c$d;

    .line 1077
    .line 1078
    iget-object v10, v9, Lz1/c$d;->a:Ljava/lang/Object;

    .line 1079
    .line 1080
    check-cast v10, Lz1/a0;

    .line 1081
    .line 1082
    iget-object v8, v8, LH1/p;->a:Ljava/util/WeakHashMap;

    .line 1083
    .line 1084
    invoke-virtual {v8, v10}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1085
    .line 1086
    .line 1087
    move-result-object v11

    .line 1088
    if-nez v11, :cond_39

    .line 1089
    .line 1090
    new-instance v11, Landroid/text/style/URLSpan;

    .line 1091
    .line 1092
    move/from16 v20, v4

    .line 1093
    .line 1094
    iget-object v4, v10, Lz1/a0;->a:Ljava/lang/String;

    .line 1095
    .line 1096
    invoke-direct {v11, v4}, Landroid/text/style/URLSpan;-><init>(Ljava/lang/String;)V

    .line 1097
    .line 1098
    .line 1099
    invoke-virtual {v8, v10, v11}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1100
    .line 1101
    .line 1102
    goto :goto_23

    .line 1103
    :cond_39
    move/from16 v20, v4

    .line 1104
    .line 1105
    :goto_23
    check-cast v11, Landroid/text/style/URLSpan;

    .line 1106
    .line 1107
    iget v4, v9, Lz1/c$d;->b:I

    .line 1108
    .line 1109
    iget v8, v9, Lz1/c$d;->c:I

    .line 1110
    .line 1111
    const/16 v9, 0x21

    .line 1112
    .line 1113
    invoke-virtual {v2, v11, v4, v8, v9}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 1114
    .line 1115
    .line 1116
    const/16 v17, 0x1

    .line 1117
    .line 1118
    add-int/lit8 v7, v7, 0x1

    .line 1119
    .line 1120
    move/from16 v4, v20

    .line 1121
    .line 1122
    goto :goto_22

    .line 1123
    :cond_3a
    invoke-virtual/range {v26 .. v26}, Ljava/lang/String;->length()I

    .line 1124
    .line 1125
    .line 1126
    move-result v4

    .line 1127
    invoke-virtual {v3, v4}, Lz1/c;->b(I)Ljava/util/List;

    .line 1128
    .line 1129
    .line 1130
    move-result-object v3

    .line 1131
    move-object v4, v3

    .line 1132
    check-cast v4, Ljava/util/Collection;

    .line 1133
    .line 1134
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 1135
    .line 1136
    .line 1137
    move-result v4

    .line 1138
    const/4 v5, 0x0

    .line 1139
    :goto_24
    if-ge v5, v4, :cond_3f

    .line 1140
    .line 1141
    invoke-interface {v3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1142
    .line 1143
    .line 1144
    move-result-object v7

    .line 1145
    check-cast v7, Lz1/c$d;

    .line 1146
    .line 1147
    iget v9, v7, Lz1/c$d;->b:I

    .line 1148
    .line 1149
    iget v10, v7, Lz1/c$d;->c:I

    .line 1150
    .line 1151
    if-eq v9, v10, :cond_3e

    .line 1152
    .line 1153
    iget-object v11, v7, Lz1/c$d;->a:Ljava/lang/Object;

    .line 1154
    .line 1155
    move-object/from16 v20, v3

    .line 1156
    .line 1157
    move-object v3, v11

    .line 1158
    check-cast v3, Lz1/o;

    .line 1159
    .line 1160
    move/from16 v21, v4

    .line 1161
    .line 1162
    instance-of v4, v3, Lz1/o$b;

    .line 1163
    .line 1164
    if-eqz v4, :cond_3c

    .line 1165
    .line 1166
    move-object v4, v3

    .line 1167
    check-cast v4, Lz1/o$b;

    .line 1168
    .line 1169
    iget-object v4, v4, Lz1/o$b;->c:Lz1/p;

    .line 1170
    .line 1171
    if-nez v4, :cond_3c

    .line 1172
    .line 1173
    new-instance v3, Lz1/c$d;

    .line 1174
    .line 1175
    const-string v4, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url"

    .line 1176
    .line 1177
    invoke-static {v11, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1178
    .line 1179
    .line 1180
    check-cast v11, Lz1/o$b;

    .line 1181
    .line 1182
    invoke-direct {v3, v9, v10, v11}, Lz1/c$d;-><init>(IILjava/lang/Object;)V

    .line 1183
    .line 1184
    .line 1185
    iget-object v4, v8, LH1/p;->b:Ljava/util/WeakHashMap;

    .line 1186
    .line 1187
    invoke-virtual {v4, v3}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1188
    .line 1189
    .line 1190
    move-result-object v7

    .line 1191
    if-nez v7, :cond_3b

    .line 1192
    .line 1193
    new-instance v7, Landroid/text/style/URLSpan;

    .line 1194
    .line 1195
    iget-object v11, v11, Lz1/o$b;->a:Ljava/lang/String;

    .line 1196
    .line 1197
    invoke-direct {v7, v11}, Landroid/text/style/URLSpan;-><init>(Ljava/lang/String;)V

    .line 1198
    .line 1199
    .line 1200
    invoke-virtual {v4, v3, v7}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1201
    .line 1202
    .line 1203
    :cond_3b
    check-cast v7, Landroid/text/style/URLSpan;

    .line 1204
    .line 1205
    const/16 v4, 0x21

    .line 1206
    .line 1207
    invoke-virtual {v2, v7, v9, v10, v4}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 1208
    .line 1209
    .line 1210
    :goto_25
    const/16 v17, 0x1

    .line 1211
    .line 1212
    goto :goto_26

    .line 1213
    :cond_3c
    iget-object v4, v8, LH1/p;->c:Ljava/util/WeakHashMap;

    .line 1214
    .line 1215
    invoke-virtual {v4, v7}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1216
    .line 1217
    .line 1218
    move-result-object v11

    .line 1219
    if-nez v11, :cond_3d

    .line 1220
    .line 1221
    new-instance v11, LH1/h;

    .line 1222
    .line 1223
    invoke-direct {v11, v3}, LH1/h;-><init>(Lz1/o;)V

    .line 1224
    .line 1225
    .line 1226
    invoke-virtual {v4, v7, v11}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1227
    .line 1228
    .line 1229
    :cond_3d
    check-cast v11, Landroid/text/style/ClickableSpan;

    .line 1230
    .line 1231
    const/16 v4, 0x21

    .line 1232
    .line 1233
    invoke-virtual {v2, v11, v9, v10, v4}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 1234
    .line 1235
    .line 1236
    goto :goto_25

    .line 1237
    :cond_3e
    move-object/from16 v20, v3

    .line 1238
    .line 1239
    move/from16 v21, v4

    .line 1240
    .line 1241
    const/16 v4, 0x21

    .line 1242
    .line 1243
    goto :goto_25

    .line 1244
    :goto_26
    add-int/lit8 v5, v5, 0x1

    .line 1245
    .line 1246
    move-object/from16 v3, v20

    .line 1247
    .line 1248
    move/from16 v4, v21

    .line 1249
    .line 1250
    goto :goto_24

    .line 1251
    :cond_3f
    invoke-static {v2}, Landroidx/compose/ui/platform/b;->P(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 1252
    .line 1253
    .line 1254
    move-result-object v2

    .line 1255
    check-cast v2, Landroid/text/SpannableString;

    .line 1256
    .line 1257
    goto :goto_27

    .line 1258
    :cond_40
    move-object/from16 v32, v2

    .line 1259
    .line 1260
    move-object/from16 v27, v7

    .line 1261
    .line 1262
    move-object/from16 v34, v8

    .line 1263
    .line 1264
    move-object/from16 v33, v9

    .line 1265
    .line 1266
    move-object/from16 v31, v11

    .line 1267
    .line 1268
    const/4 v2, 0x0

    .line 1269
    :goto_27
    invoke-virtual {v14, v2}, Ly2/j;->l(Ljava/lang/CharSequence;)V

    .line 1270
    .line 1271
    .line 1272
    sget-object v2, Lw1/D;->L:Lw1/K;

    .line 1273
    .line 1274
    invoke-virtual {v1, v2}, LF/V;->b(Ljava/lang/Object;)Z

    .line 1275
    .line 1276
    .line 1277
    move-result v3

    .line 1278
    if-eqz v3, :cond_41

    .line 1279
    .line 1280
    const/4 v3, 0x1

    .line 1281
    invoke-virtual {v13, v3}, Landroid/view/accessibility/AccessibilityNodeInfo;->setContentInvalid(Z)V

    .line 1282
    .line 1283
    .line 1284
    invoke-static {v12, v2}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 1285
    .line 1286
    .line 1287
    move-result-object v2

    .line 1288
    check-cast v2, Ljava/lang/CharSequence;

    .line 1289
    .line 1290
    invoke-virtual {v15, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->setError(Ljava/lang/CharSequence;)V

    .line 1291
    .line 1292
    .line 1293
    :cond_41
    move-object/from16 v2, v33

    .line 1294
    .line 1295
    move-object/from16 v3, v34

    .line 1296
    .line 1297
    invoke-static {v2, v3}, Lp1/v;->e(Lw1/y;Landroid/content/res/Resources;)Ljava/lang/String;

    .line 1298
    .line 1299
    .line 1300
    move-result-object v4

    .line 1301
    invoke-virtual {v15, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->setStateDescription(Ljava/lang/CharSequence;)V

    .line 1302
    .line 1303
    .line 1304
    invoke-static {v2}, Lp1/v;->d(Lw1/y;)Z

    .line 1305
    .line 1306
    .line 1307
    move-result v4

    .line 1308
    invoke-virtual {v15, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->setCheckable(Z)V

    .line 1309
    .line 1310
    .line 1311
    sget-object v4, Lw1/D;->J:Lw1/K;

    .line 1312
    .line 1313
    invoke-static {v12, v4}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 1314
    .line 1315
    .line 1316
    move-result-object v4

    .line 1317
    check-cast v4, Ly1/a;

    .line 1318
    .line 1319
    if-eqz v4, :cond_44

    .line 1320
    .line 1321
    sget-object v5, Ly1/a;->On:Ly1/a;

    .line 1322
    .line 1323
    if-ne v4, v5, :cond_42

    .line 1324
    .line 1325
    const/4 v11, 0x1

    .line 1326
    invoke-virtual {v15, v11}, Landroid/view/accessibility/AccessibilityNodeInfo;->setChecked(Z)V

    .line 1327
    .line 1328
    .line 1329
    goto :goto_28

    .line 1330
    :cond_42
    sget-object v5, Ly1/a;->Off:Ly1/a;

    .line 1331
    .line 1332
    if-ne v4, v5, :cond_43

    .line 1333
    .line 1334
    const/4 v8, 0x0

    .line 1335
    invoke-virtual {v15, v8}, Landroid/view/accessibility/AccessibilityNodeInfo;->setChecked(Z)V

    .line 1336
    .line 1337
    .line 1338
    :cond_43
    :goto_28
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1339
    .line 1340
    :cond_44
    sget-object v4, Lw1/D;->I:Lw1/K;

    .line 1341
    .line 1342
    invoke-static {v12, v4}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 1343
    .line 1344
    .line 1345
    move-result-object v4

    .line 1346
    check-cast v4, Ljava/lang/Boolean;

    .line 1347
    .line 1348
    if-eqz v4, :cond_47

    .line 1349
    .line 1350
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1351
    .line 1352
    .line 1353
    move-result v4

    .line 1354
    if-nez v31, :cond_45

    .line 1355
    .line 1356
    move-object/from16 v11, v31

    .line 1357
    .line 1358
    goto :goto_29

    .line 1359
    :cond_45
    move-object/from16 v11, v31

    .line 1360
    .line 1361
    iget v5, v11, Lw1/l;->a:I

    .line 1362
    .line 1363
    const/4 v7, 0x4

    .line 1364
    if-ne v5, v7, :cond_46

    .line 1365
    .line 1366
    invoke-virtual {v15, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->setSelected(Z)V

    .line 1367
    .line 1368
    .line 1369
    goto :goto_2a

    .line 1370
    :cond_46
    :goto_29
    invoke-virtual {v15, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->setChecked(Z)V

    .line 1371
    .line 1372
    .line 1373
    :goto_2a
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1374
    .line 1375
    goto :goto_2b

    .line 1376
    :cond_47
    move-object/from16 v11, v31

    .line 1377
    .line 1378
    :goto_2b
    iget-boolean v4, v12, Lw1/q;->c:Z

    .line 1379
    .line 1380
    if-eqz v4, :cond_48

    .line 1381
    .line 1382
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1383
    .line 1384
    .line 1385
    const/4 v7, 0x4

    .line 1386
    invoke-static {v7, v2}, Lw1/y;->j(ILw1/y;)Ljava/util/List;

    .line 1387
    .line 1388
    .line 1389
    move-result-object v4

    .line 1390
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 1391
    .line 1392
    .line 1393
    move-result v4

    .line 1394
    if-eqz v4, :cond_4a

    .line 1395
    .line 1396
    :cond_48
    sget-object v4, Lw1/D;->a:Lw1/K;

    .line 1397
    .line 1398
    invoke-static {v12, v4}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 1399
    .line 1400
    .line 1401
    move-result-object v4

    .line 1402
    check-cast v4, Ljava/util/List;

    .line 1403
    .line 1404
    if-eqz v4, :cond_49

    .line 1405
    .line 1406
    invoke-static {v4}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 1407
    .line 1408
    .line 1409
    move-result-object v4

    .line 1410
    check-cast v4, Ljava/lang/String;

    .line 1411
    .line 1412
    goto :goto_2c

    .line 1413
    :cond_49
    const/4 v4, 0x0

    .line 1414
    :goto_2c
    invoke-virtual {v15, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 1415
    .line 1416
    .line 1417
    :cond_4a
    sget-object v4, Lw1/D;->z:Lw1/K;

    .line 1418
    .line 1419
    invoke-static {v12, v4}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 1420
    .line 1421
    .line 1422
    move-result-object v4

    .line 1423
    check-cast v4, Ljava/lang/String;

    .line 1424
    .line 1425
    if-eqz v4, :cond_4d

    .line 1426
    .line 1427
    move-object v5, v2

    .line 1428
    :goto_2d
    if-eqz v5, :cond_4c

    .line 1429
    .line 1430
    sget-object v7, Lw1/E;->a:Lw1/K;

    .line 1431
    .line 1432
    iget-object v8, v5, Lw1/y;->d:Lw1/q;

    .line 1433
    .line 1434
    iget-object v9, v8, Lw1/q;->a:LF/K;

    .line 1435
    .line 1436
    invoke-virtual {v9, v7}, LF/V;->b(Ljava/lang/Object;)Z

    .line 1437
    .line 1438
    .line 1439
    move-result v9

    .line 1440
    if-eqz v9, :cond_4b

    .line 1441
    .line 1442
    invoke-virtual {v8, v7}, Lw1/q;->g(Lw1/K;)Ljava/lang/Object;

    .line 1443
    .line 1444
    .line 1445
    move-result-object v5

    .line 1446
    check-cast v5, Ljava/lang/Boolean;

    .line 1447
    .line 1448
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1449
    .line 1450
    .line 1451
    move-result v5

    .line 1452
    goto :goto_2e

    .line 1453
    :cond_4b
    invoke-virtual {v5}, Lw1/y;->l()Lw1/y;

    .line 1454
    .line 1455
    .line 1456
    move-result-object v5

    .line 1457
    goto :goto_2d

    .line 1458
    :cond_4c
    const/4 v5, 0x0

    .line 1459
    :goto_2e
    if-eqz v5, :cond_4d

    .line 1460
    .line 1461
    invoke-virtual {v13, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->setViewIdResourceName(Ljava/lang/String;)V

    .line 1462
    .line 1463
    .line 1464
    :cond_4d
    sget-object v4, Lw1/D;->h:Lw1/K;

    .line 1465
    .line 1466
    invoke-static {v12, v4}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 1467
    .line 1468
    .line 1469
    move-result-object v4

    .line 1470
    check-cast v4, Lkotlin/Unit;

    .line 1471
    .line 1472
    if-eqz v4, :cond_4e

    .line 1473
    .line 1474
    const/4 v4, 0x1

    .line 1475
    invoke-virtual {v15, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->setHeading(Z)V

    .line 1476
    .line 1477
    .line 1478
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1479
    .line 1480
    :cond_4e
    const/4 v5, -0x1

    .line 1481
    if-eq v0, v5, :cond_4f

    .line 1482
    .line 1483
    iget v4, v2, Lw1/y;->g:I

    .line 1484
    .line 1485
    move-object/from16 v7, v32

    .line 1486
    .line 1487
    invoke-virtual {v7, v4}, LF/f;->b(I)I

    .line 1488
    .line 1489
    .line 1490
    move-result v4

    .line 1491
    if-eq v4, v5, :cond_4f

    .line 1492
    .line 1493
    invoke-virtual {v13, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->setDrawingOrder(I)V

    .line 1494
    .line 1495
    .line 1496
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1497
    .line 1498
    :cond_4f
    sget-object v4, Lw1/D;->K:Lw1/K;

    .line 1499
    .line 1500
    invoke-virtual {v1, v4}, LF/V;->b(Ljava/lang/Object;)Z

    .line 1501
    .line 1502
    .line 1503
    move-result v4

    .line 1504
    invoke-virtual {v13, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->setPassword(Z)V

    .line 1505
    .line 1506
    .line 1507
    sget-object v4, Lw1/D;->N:Lw1/K;

    .line 1508
    .line 1509
    invoke-virtual {v1, v4}, LF/V;->b(Ljava/lang/Object;)Z

    .line 1510
    .line 1511
    .line 1512
    move-result v4

    .line 1513
    invoke-virtual {v13, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->setEditable(Z)V

    .line 1514
    .line 1515
    .line 1516
    sget-object v4, Lw1/D;->O:Lw1/K;

    .line 1517
    .line 1518
    invoke-static {v12, v4}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 1519
    .line 1520
    .line 1521
    move-result-object v4

    .line 1522
    check-cast v4, Ljava/lang/Integer;

    .line 1523
    .line 1524
    if-eqz v4, :cond_50

    .line 1525
    .line 1526
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 1527
    .line 1528
    .line 1529
    move-result v4

    .line 1530
    goto :goto_2f

    .line 1531
    :cond_50
    const/4 v4, -0x1

    .line 1532
    :goto_2f
    invoke-virtual {v15, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->setMaxTextLength(I)V

    .line 1533
    .line 1534
    .line 1535
    invoke-static {v2}, Lp1/v;->a(Lw1/y;)Z

    .line 1536
    .line 1537
    .line 1538
    move-result v4

    .line 1539
    invoke-virtual {v15, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->setEnabled(Z)V

    .line 1540
    .line 1541
    .line 1542
    sget-object v4, Lw1/D;->k:Lw1/K;

    .line 1543
    .line 1544
    invoke-virtual {v1, v4}, LF/V;->b(Ljava/lang/Object;)Z

    .line 1545
    .line 1546
    .line 1547
    move-result v5

    .line 1548
    invoke-virtual {v15, v5}, Landroid/view/accessibility/AccessibilityNodeInfo;->setFocusable(Z)V

    .line 1549
    .line 1550
    .line 1551
    invoke-virtual {v13}, Landroid/view/accessibility/AccessibilityNodeInfo;->isFocusable()Z

    .line 1552
    .line 1553
    .line 1554
    move-result v5

    .line 1555
    if-eqz v5, :cond_52

    .line 1556
    .line 1557
    invoke-virtual {v12, v4}, Lw1/q;->g(Lw1/K;)Ljava/lang/Object;

    .line 1558
    .line 1559
    .line 1560
    move-result-object v5

    .line 1561
    check-cast v5, Ljava/lang/Boolean;

    .line 1562
    .line 1563
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1564
    .line 1565
    .line 1566
    move-result v5

    .line 1567
    invoke-virtual {v15, v5}, Landroid/view/accessibility/AccessibilityNodeInfo;->setFocused(Z)V

    .line 1568
    .line 1569
    .line 1570
    invoke-virtual {v13}, Landroid/view/accessibility/AccessibilityNodeInfo;->isFocused()Z

    .line 1571
    .line 1572
    .line 1573
    move-result v5

    .line 1574
    if-eqz v5, :cond_51

    .line 1575
    .line 1576
    const/4 v5, 0x2

    .line 1577
    invoke-virtual {v14, v5}, Ly2/j;->a(I)V

    .line 1578
    .line 1579
    .line 1580
    iput v0, v6, Landroidx/compose/ui/platform/b;->y:I

    .line 1581
    .line 1582
    :goto_30
    const/4 v7, 0x1

    .line 1583
    goto :goto_31

    .line 1584
    :cond_51
    const/4 v5, 0x2

    .line 1585
    const/4 v7, 0x1

    .line 1586
    invoke-virtual {v14, v7}, Ly2/j;->a(I)V

    .line 1587
    .line 1588
    .line 1589
    goto :goto_31

    .line 1590
    :cond_52
    const/4 v5, 0x2

    .line 1591
    goto :goto_30

    .line 1592
    :goto_31
    invoke-static {v2}, Lw1/C;->c(Lw1/y;)Z

    .line 1593
    .line 1594
    .line 1595
    move-result v8

    .line 1596
    xor-int/2addr v8, v7

    .line 1597
    invoke-virtual {v15, v8}, Landroid/view/accessibility/AccessibilityNodeInfo;->setVisibleToUser(Z)V

    .line 1598
    .line 1599
    .line 1600
    sget-object v7, Lw1/D;->j:Lw1/K;

    .line 1601
    .line 1602
    invoke-static {v12, v7}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 1603
    .line 1604
    .line 1605
    move-result-object v7

    .line 1606
    check-cast v7, Lw1/i;

    .line 1607
    .line 1608
    if-eqz v7, :cond_57

    .line 1609
    .line 1610
    iget v7, v7, Lw1/i;->a:I

    .line 1611
    .line 1612
    if-nez v7, :cond_53

    .line 1613
    .line 1614
    const/4 v8, 0x1

    .line 1615
    goto :goto_32

    .line 1616
    :cond_53
    const/4 v8, 0x0

    .line 1617
    :goto_32
    if-eqz v8, :cond_55

    .line 1618
    .line 1619
    :cond_54
    const/4 v5, 0x1

    .line 1620
    goto :goto_34

    .line 1621
    :cond_55
    const/4 v8, 0x1

    .line 1622
    if-ne v7, v8, :cond_56

    .line 1623
    .line 1624
    const/4 v7, 0x1

    .line 1625
    goto :goto_33

    .line 1626
    :cond_56
    const/4 v7, 0x0

    .line 1627
    :goto_33
    if-eqz v7, :cond_54

    .line 1628
    .line 1629
    :goto_34
    invoke-virtual {v13, v5}, Landroid/view/accessibility/AccessibilityNodeInfo;->setLiveRegion(I)V

    .line 1630
    .line 1631
    .line 1632
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1633
    .line 1634
    :cond_57
    const/4 v8, 0x0

    .line 1635
    invoke-virtual {v15, v8}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClickable(Z)V

    .line 1636
    .line 1637
    .line 1638
    sget-object v5, Lw1/p;->b:Lw1/K;

    .line 1639
    .line 1640
    invoke-static {v12, v5}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 1641
    .line 1642
    .line 1643
    move-result-object v5

    .line 1644
    check-cast v5, Lw1/a;

    .line 1645
    .line 1646
    if-eqz v5, :cond_61

    .line 1647
    .line 1648
    sget-object v7, Lw1/D;->I:Lw1/K;

    .line 1649
    .line 1650
    invoke-static {v12, v7}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 1651
    .line 1652
    .line 1653
    move-result-object v7

    .line 1654
    sget-object v8, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 1655
    .line 1656
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1657
    .line 1658
    .line 1659
    move-result v7

    .line 1660
    if-nez v11, :cond_59

    .line 1661
    .line 1662
    :cond_58
    const/4 v8, 0x0

    .line 1663
    goto :goto_35

    .line 1664
    :cond_59
    iget v8, v11, Lw1/l;->a:I

    .line 1665
    .line 1666
    const/4 v9, 0x4

    .line 1667
    if-ne v8, v9, :cond_58

    .line 1668
    .line 1669
    const/4 v8, 0x1

    .line 1670
    :goto_35
    if-nez v8, :cond_5d

    .line 1671
    .line 1672
    if-nez v11, :cond_5b

    .line 1673
    .line 1674
    :cond_5a
    const/4 v8, 0x0

    .line 1675
    goto :goto_36

    .line 1676
    :cond_5b
    iget v8, v11, Lw1/l;->a:I

    .line 1677
    .line 1678
    const/4 v9, 0x3

    .line 1679
    if-ne v8, v9, :cond_5a

    .line 1680
    .line 1681
    const/4 v8, 0x1

    .line 1682
    :goto_36
    if-eqz v8, :cond_5c

    .line 1683
    .line 1684
    goto :goto_37

    .line 1685
    :cond_5c
    const/4 v8, 0x0

    .line 1686
    goto :goto_38

    .line 1687
    :cond_5d
    :goto_37
    const/4 v8, 0x1

    .line 1688
    :goto_38
    if-eqz v8, :cond_5f

    .line 1689
    .line 1690
    if-eqz v8, :cond_5e

    .line 1691
    .line 1692
    if-nez v7, :cond_5e

    .line 1693
    .line 1694
    goto :goto_39

    .line 1695
    :cond_5e
    const/4 v7, 0x0

    .line 1696
    goto :goto_3a

    .line 1697
    :cond_5f
    :goto_39
    const/4 v7, 0x1

    .line 1698
    :goto_3a
    invoke-virtual {v15, v7}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClickable(Z)V

    .line 1699
    .line 1700
    .line 1701
    invoke-static {v2}, Lp1/v;->a(Lw1/y;)Z

    .line 1702
    .line 1703
    .line 1704
    move-result v7

    .line 1705
    if-eqz v7, :cond_60

    .line 1706
    .line 1707
    invoke-virtual {v13}, Landroid/view/accessibility/AccessibilityNodeInfo;->isClickable()Z

    .line 1708
    .line 1709
    .line 1710
    move-result v7

    .line 1711
    if-eqz v7, :cond_60

    .line 1712
    .line 1713
    new-instance v7, Ly2/j$a;

    .line 1714
    .line 1715
    const/16 v8, 0x10

    .line 1716
    .line 1717
    iget-object v5, v5, Lw1/a;->a:Ljava/lang/String;

    .line 1718
    .line 1719
    invoke-direct {v7, v8, v5}, Ly2/j$a;-><init>(ILjava/lang/String;)V

    .line 1720
    .line 1721
    .line 1722
    invoke-virtual {v14, v7}, Ly2/j;->b(Ly2/j$a;)V

    .line 1723
    .line 1724
    .line 1725
    :cond_60
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1726
    .line 1727
    :cond_61
    const/4 v8, 0x0

    .line 1728
    invoke-virtual {v15, v8}, Landroid/view/accessibility/AccessibilityNodeInfo;->setLongClickable(Z)V

    .line 1729
    .line 1730
    .line 1731
    sget-object v5, Lw1/p;->c:Lw1/K;

    .line 1732
    .line 1733
    invoke-static {v12, v5}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 1734
    .line 1735
    .line 1736
    move-result-object v5

    .line 1737
    check-cast v5, Lw1/a;

    .line 1738
    .line 1739
    if-eqz v5, :cond_63

    .line 1740
    .line 1741
    const/4 v11, 0x1

    .line 1742
    invoke-virtual {v15, v11}, Landroid/view/accessibility/AccessibilityNodeInfo;->setLongClickable(Z)V

    .line 1743
    .line 1744
    .line 1745
    invoke-static {v2}, Lp1/v;->a(Lw1/y;)Z

    .line 1746
    .line 1747
    .line 1748
    move-result v7

    .line 1749
    if-eqz v7, :cond_62

    .line 1750
    .line 1751
    new-instance v7, Ly2/j$a;

    .line 1752
    .line 1753
    const/16 v8, 0x20

    .line 1754
    .line 1755
    iget-object v5, v5, Lw1/a;->a:Ljava/lang/String;

    .line 1756
    .line 1757
    invoke-direct {v7, v8, v5}, Ly2/j$a;-><init>(ILjava/lang/String;)V

    .line 1758
    .line 1759
    .line 1760
    invoke-virtual {v14, v7}, Ly2/j;->b(Ly2/j$a;)V

    .line 1761
    .line 1762
    .line 1763
    :cond_62
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1764
    .line 1765
    :cond_63
    sget-object v5, Lw1/p;->q:Lw1/K;

    .line 1766
    .line 1767
    invoke-static {v12, v5}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 1768
    .line 1769
    .line 1770
    move-result-object v5

    .line 1771
    check-cast v5, Lw1/a;

    .line 1772
    .line 1773
    if-eqz v5, :cond_64

    .line 1774
    .line 1775
    new-instance v7, Ly2/j$a;

    .line 1776
    .line 1777
    const/16 v8, 0x4000

    .line 1778
    .line 1779
    iget-object v5, v5, Lw1/a;->a:Ljava/lang/String;

    .line 1780
    .line 1781
    invoke-direct {v7, v8, v5}, Ly2/j$a;-><init>(ILjava/lang/String;)V

    .line 1782
    .line 1783
    .line 1784
    invoke-virtual {v14, v7}, Ly2/j;->b(Ly2/j$a;)V

    .line 1785
    .line 1786
    .line 1787
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1788
    .line 1789
    :cond_64
    invoke-static {v2}, Lp1/v;->a(Lw1/y;)Z

    .line 1790
    .line 1791
    .line 1792
    move-result v5

    .line 1793
    if-eqz v5, :cond_6a

    .line 1794
    .line 1795
    sget-object v5, Lw1/p;->k:Lw1/K;

    .line 1796
    .line 1797
    invoke-static {v12, v5}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 1798
    .line 1799
    .line 1800
    move-result-object v5

    .line 1801
    check-cast v5, Lw1/a;

    .line 1802
    .line 1803
    if-eqz v5, :cond_65

    .line 1804
    .line 1805
    new-instance v7, Ly2/j$a;

    .line 1806
    .line 1807
    const/high16 v8, 0x200000

    .line 1808
    .line 1809
    iget-object v5, v5, Lw1/a;->a:Ljava/lang/String;

    .line 1810
    .line 1811
    invoke-direct {v7, v8, v5}, Ly2/j$a;-><init>(ILjava/lang/String;)V

    .line 1812
    .line 1813
    .line 1814
    invoke-virtual {v14, v7}, Ly2/j;->b(Ly2/j$a;)V

    .line 1815
    .line 1816
    .line 1817
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1818
    .line 1819
    :cond_65
    sget-object v5, Lw1/p;->p:Lw1/K;

    .line 1820
    .line 1821
    invoke-static {v12, v5}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 1822
    .line 1823
    .line 1824
    move-result-object v5

    .line 1825
    check-cast v5, Lw1/a;

    .line 1826
    .line 1827
    if-eqz v5, :cond_66

    .line 1828
    .line 1829
    new-instance v7, Ly2/j$a;

    .line 1830
    .line 1831
    const v8, 0x1020054

    .line 1832
    .line 1833
    .line 1834
    iget-object v5, v5, Lw1/a;->a:Ljava/lang/String;

    .line 1835
    .line 1836
    invoke-direct {v7, v8, v5}, Ly2/j$a;-><init>(ILjava/lang/String;)V

    .line 1837
    .line 1838
    .line 1839
    invoke-virtual {v14, v7}, Ly2/j;->b(Ly2/j$a;)V

    .line 1840
    .line 1841
    .line 1842
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1843
    .line 1844
    :cond_66
    sget-object v5, Lw1/p;->r:Lw1/K;

    .line 1845
    .line 1846
    invoke-static {v12, v5}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 1847
    .line 1848
    .line 1849
    move-result-object v5

    .line 1850
    check-cast v5, Lw1/a;

    .line 1851
    .line 1852
    if-eqz v5, :cond_67

    .line 1853
    .line 1854
    new-instance v7, Ly2/j$a;

    .line 1855
    .line 1856
    const/high16 v8, 0x10000

    .line 1857
    .line 1858
    iget-object v5, v5, Lw1/a;->a:Ljava/lang/String;

    .line 1859
    .line 1860
    invoke-direct {v7, v8, v5}, Ly2/j$a;-><init>(ILjava/lang/String;)V

    .line 1861
    .line 1862
    .line 1863
    invoke-virtual {v14, v7}, Ly2/j;->b(Ly2/j$a;)V

    .line 1864
    .line 1865
    .line 1866
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1867
    .line 1868
    :cond_67
    sget-object v5, Lw1/p;->s:Lw1/K;

    .line 1869
    .line 1870
    invoke-static {v12, v5}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 1871
    .line 1872
    .line 1873
    move-result-object v5

    .line 1874
    check-cast v5, Lw1/a;

    .line 1875
    .line 1876
    if-eqz v5, :cond_6a

    .line 1877
    .line 1878
    invoke-virtual {v13}, Landroid/view/accessibility/AccessibilityNodeInfo;->isFocused()Z

    .line 1879
    .line 1880
    .line 1881
    move-result v7

    .line 1882
    if-eqz v7, :cond_69

    .line 1883
    .line 1884
    invoke-virtual/range {v27 .. v27}, Landroidx/compose/ui/platform/a;->getClipboardManager()Lp1/j;

    .line 1885
    .line 1886
    .line 1887
    move-result-object v7

    .line 1888
    iget-object v7, v7, Lp1/j;->a:Landroid/content/ClipboardManager;

    .line 1889
    .line 1890
    invoke-virtual {v7}, Landroid/content/ClipboardManager;->getPrimaryClipDescription()Landroid/content/ClipDescription;

    .line 1891
    .line 1892
    .line 1893
    move-result-object v7

    .line 1894
    if-eqz v7, :cond_68

    .line 1895
    .line 1896
    const-string v8, "text/*"

    .line 1897
    .line 1898
    invoke-virtual {v7, v8}, Landroid/content/ClipDescription;->hasMimeType(Ljava/lang/String;)Z

    .line 1899
    .line 1900
    .line 1901
    move-result v7

    .line 1902
    goto :goto_3b

    .line 1903
    :cond_68
    const/4 v7, 0x0

    .line 1904
    :goto_3b
    if-eqz v7, :cond_69

    .line 1905
    .line 1906
    new-instance v7, Ly2/j$a;

    .line 1907
    .line 1908
    const v8, 0x8000

    .line 1909
    .line 1910
    .line 1911
    iget-object v5, v5, Lw1/a;->a:Ljava/lang/String;

    .line 1912
    .line 1913
    invoke-direct {v7, v8, v5}, Ly2/j$a;-><init>(ILjava/lang/String;)V

    .line 1914
    .line 1915
    .line 1916
    invoke-virtual {v14, v7}, Ly2/j;->b(Ly2/j$a;)V

    .line 1917
    .line 1918
    .line 1919
    :cond_69
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1920
    .line 1921
    :cond_6a
    invoke-static {v2}, Landroidx/compose/ui/platform/b;->t(Lw1/y;)Ljava/lang/String;

    .line 1922
    .line 1923
    .line 1924
    move-result-object v5

    .line 1925
    if-eqz v5, :cond_6c

    .line 1926
    .line 1927
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 1928
    .line 1929
    .line 1930
    move-result v5

    .line 1931
    if-nez v5, :cond_6b

    .line 1932
    .line 1933
    goto :goto_3c

    .line 1934
    :cond_6b
    const/4 v5, 0x0

    .line 1935
    goto :goto_3d

    .line 1936
    :cond_6c
    :goto_3c
    const/4 v5, 0x1

    .line 1937
    :goto_3d
    iget-object v7, v2, Lw1/y;->c:Lo1/E;

    .line 1938
    .line 1939
    if-nez v5, :cond_73

    .line 1940
    .line 1941
    invoke-virtual {v6, v2}, Landroidx/compose/ui/platform/b;->r(Lw1/y;)I

    .line 1942
    .line 1943
    .line 1944
    move-result v5

    .line 1945
    invoke-virtual {v6, v2}, Landroidx/compose/ui/platform/b;->q(Lw1/y;)I

    .line 1946
    .line 1947
    .line 1948
    move-result v8

    .line 1949
    invoke-virtual {v13, v5, v8}, Landroid/view/accessibility/AccessibilityNodeInfo;->setTextSelection(II)V

    .line 1950
    .line 1951
    .line 1952
    sget-object v5, Lw1/p;->j:Lw1/K;

    .line 1953
    .line 1954
    invoke-static {v12, v5}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 1955
    .line 1956
    .line 1957
    move-result-object v5

    .line 1958
    check-cast v5, Lw1/a;

    .line 1959
    .line 1960
    new-instance v8, Ly2/j$a;

    .line 1961
    .line 1962
    if-eqz v5, :cond_6d

    .line 1963
    .line 1964
    iget-object v5, v5, Lw1/a;->a:Ljava/lang/String;

    .line 1965
    .line 1966
    goto :goto_3e

    .line 1967
    :cond_6d
    const/4 v5, 0x0

    .line 1968
    :goto_3e
    const/high16 v9, 0x20000

    .line 1969
    .line 1970
    invoke-direct {v8, v9, v5}, Ly2/j$a;-><init>(ILjava/lang/String;)V

    .line 1971
    .line 1972
    .line 1973
    invoke-virtual {v14, v8}, Ly2/j;->b(Ly2/j$a;)V

    .line 1974
    .line 1975
    .line 1976
    const/16 v5, 0x100

    .line 1977
    .line 1978
    invoke-virtual {v14, v5}, Ly2/j;->a(I)V

    .line 1979
    .line 1980
    .line 1981
    const/16 v5, 0x200

    .line 1982
    .line 1983
    invoke-virtual {v14, v5}, Ly2/j;->a(I)V

    .line 1984
    .line 1985
    .line 1986
    const/16 v5, 0xb

    .line 1987
    .line 1988
    invoke-virtual {v15, v5}, Landroid/view/accessibility/AccessibilityNodeInfo;->setMovementGranularities(I)V

    .line 1989
    .line 1990
    .line 1991
    sget-object v5, Lw1/D;->a:Lw1/K;

    .line 1992
    .line 1993
    invoke-static {v12, v5}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 1994
    .line 1995
    .line 1996
    move-result-object v5

    .line 1997
    check-cast v5, Ljava/util/List;

    .line 1998
    .line 1999
    check-cast v5, Ljava/util/Collection;

    .line 2000
    .line 2001
    if-eqz v5, :cond_6f

    .line 2002
    .line 2003
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 2004
    .line 2005
    .line 2006
    move-result v5

    .line 2007
    if-eqz v5, :cond_6e

    .line 2008
    .line 2009
    goto :goto_3f

    .line 2010
    :cond_6e
    const/4 v5, 0x0

    .line 2011
    goto :goto_40

    .line 2012
    :cond_6f
    :goto_3f
    const/4 v5, 0x1

    .line 2013
    :goto_40
    if-eqz v5, :cond_73

    .line 2014
    .line 2015
    sget-object v5, Lw1/p;->a:Lw1/K;

    .line 2016
    .line 2017
    invoke-virtual {v1, v5}, LF/V;->b(Ljava/lang/Object;)Z

    .line 2018
    .line 2019
    .line 2020
    move-result v5

    .line 2021
    if-eqz v5, :cond_73

    .line 2022
    .line 2023
    sget-object v5, Lw1/D;->F:Lw1/K;

    .line 2024
    .line 2025
    invoke-virtual {v1, v5}, LF/V;->b(Ljava/lang/Object;)Z

    .line 2026
    .line 2027
    .line 2028
    move-result v1

    .line 2029
    if-eqz v1, :cond_70

    .line 2030
    .line 2031
    invoke-static {v12, v4}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 2032
    .line 2033
    .line 2034
    move-result-object v1

    .line 2035
    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 2036
    .line 2037
    invoke-static {v1, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2038
    .line 2039
    .line 2040
    move-result v1

    .line 2041
    if-nez v1, :cond_70

    .line 2042
    .line 2043
    goto :goto_42

    .line 2044
    :cond_70
    sget-object v1, Lp1/w;->a:Lp1/w;

    .line 2045
    .line 2046
    invoke-static {v7, v1}, Lp1/v;->c(Lo1/E;Loi/l;)Lo1/E;

    .line 2047
    .line 2048
    .line 2049
    move-result-object v1

    .line 2050
    if-eqz v1, :cond_72

    .line 2051
    .line 2052
    invoke-virtual {v1}, Lo1/E;->u()Lw1/q;

    .line 2053
    .line 2054
    .line 2055
    move-result-object v1

    .line 2056
    if-eqz v1, :cond_71

    .line 2057
    .line 2058
    invoke-static {v1, v4}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 2059
    .line 2060
    .line 2061
    move-result-object v1

    .line 2062
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 2063
    .line 2064
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2065
    .line 2066
    .line 2067
    move-result v1

    .line 2068
    goto :goto_41

    .line 2069
    :cond_71
    const/4 v1, 0x0

    .line 2070
    :goto_41
    if-nez v1, :cond_72

    .line 2071
    .line 2072
    :goto_42
    const/4 v1, 0x1

    .line 2073
    goto :goto_43

    .line 2074
    :cond_72
    const/4 v1, 0x0

    .line 2075
    :goto_43
    if-nez v1, :cond_73

    .line 2076
    .line 2077
    invoke-virtual {v13}, Landroid/view/accessibility/AccessibilityNodeInfo;->getMovementGranularities()I

    .line 2078
    .line 2079
    .line 2080
    move-result v1

    .line 2081
    or-int/lit8 v1, v1, 0x14

    .line 2082
    .line 2083
    invoke-virtual {v15, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setMovementGranularities(I)V

    .line 2084
    .line 2085
    .line 2086
    :cond_73
    new-instance v1, Ljava/util/ArrayList;

    .line 2087
    .line 2088
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 2089
    .line 2090
    .line 2091
    const-string v4, "androidx.compose.ui.semantics.id"

    .line 2092
    .line 2093
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 2094
    .line 2095
    .line 2096
    invoke-virtual {v14}, Ly2/j;->g()Ljava/lang/CharSequence;

    .line 2097
    .line 2098
    .line 2099
    move-result-object v4

    .line 2100
    if-eqz v4, :cond_75

    .line 2101
    .line 2102
    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    .line 2103
    .line 2104
    .line 2105
    move-result v4

    .line 2106
    if-nez v4, :cond_74

    .line 2107
    .line 2108
    goto :goto_44

    .line 2109
    :cond_74
    const/4 v4, 0x0

    .line 2110
    goto :goto_45

    .line 2111
    :cond_75
    :goto_44
    const/4 v4, 0x1

    .line 2112
    :goto_45
    if-nez v4, :cond_76

    .line 2113
    .line 2114
    invoke-virtual {v2}, Lw1/y;->m()Lw1/q;

    .line 2115
    .line 2116
    .line 2117
    move-result-object v4

    .line 2118
    sget-object v5, Lw1/p;->a:Lw1/K;

    .line 2119
    .line 2120
    invoke-virtual {v4, v5}, Lw1/q;->e(Lw1/K;)Z

    .line 2121
    .line 2122
    .line 2123
    move-result v4

    .line 2124
    if-eqz v4, :cond_76

    .line 2125
    .line 2126
    const-string v4, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY"

    .line 2127
    .line 2128
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 2129
    .line 2130
    .line 2131
    :cond_76
    invoke-virtual {v2}, Lw1/y;->m()Lw1/q;

    .line 2132
    .line 2133
    .line 2134
    move-result-object v4

    .line 2135
    sget-object v5, Lw1/D;->z:Lw1/K;

    .line 2136
    .line 2137
    invoke-virtual {v4, v5}, Lw1/q;->e(Lw1/K;)Z

    .line 2138
    .line 2139
    .line 2140
    move-result v4

    .line 2141
    if-eqz v4, :cond_77

    .line 2142
    .line 2143
    const-string v4, "androidx.compose.ui.semantics.testTag"

    .line 2144
    .line 2145
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 2146
    .line 2147
    .line 2148
    :cond_77
    invoke-virtual {v2}, Lw1/y;->m()Lw1/q;

    .line 2149
    .line 2150
    .line 2151
    move-result-object v4

    .line 2152
    sget-object v5, Lw1/D;->P:Lw1/K;

    .line 2153
    .line 2154
    invoke-virtual {v4, v5}, Lw1/q;->e(Lw1/K;)Z

    .line 2155
    .line 2156
    .line 2157
    move-result v4

    .line 2158
    if-eqz v4, :cond_78

    .line 2159
    .line 2160
    const-string v4, "androidx.compose.ui.semantics.shapeType"

    .line 2161
    .line 2162
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 2163
    .line 2164
    .line 2165
    const-string v4, "androidx.compose.ui.semantics.shapeRect"

    .line 2166
    .line 2167
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 2168
    .line 2169
    .line 2170
    const-string v4, "androidx.compose.ui.semantics.shapeCorners"

    .line 2171
    .line 2172
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 2173
    .line 2174
    .line 2175
    const-string v4, "androidx.compose.ui.semantics.shapeRegion"

    .line 2176
    .line 2177
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 2178
    .line 2179
    .line 2180
    :cond_78
    invoke-virtual {v2}, Lw1/y;->m()Lw1/q;

    .line 2181
    .line 2182
    .line 2183
    move-result-object v4

    .line 2184
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2185
    .line 2186
    .line 2187
    invoke-virtual {v15, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setAvailableExtraData(Ljava/util/List;)V

    .line 2188
    .line 2189
    .line 2190
    invoke-virtual {v2}, Lw1/y;->m()Lw1/q;

    .line 2191
    .line 2192
    .line 2193
    move-result-object v1

    .line 2194
    sget-object v4, Lw1/D;->c:Lw1/K;

    .line 2195
    .line 2196
    invoke-static {v1, v4}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 2197
    .line 2198
    .line 2199
    move-result-object v1

    .line 2200
    check-cast v1, Lw1/k;

    .line 2201
    .line 2202
    if-eqz v1, :cond_7e

    .line 2203
    .line 2204
    invoke-virtual {v2}, Lw1/y;->m()Lw1/q;

    .line 2205
    .line 2206
    .line 2207
    move-result-object v4

    .line 2208
    sget-object v5, Lw1/p;->i:Lw1/K;

    .line 2209
    .line 2210
    invoke-virtual {v4, v5}, Lw1/q;->e(Lw1/K;)Z

    .line 2211
    .line 2212
    .line 2213
    move-result v4

    .line 2214
    if-eqz v4, :cond_79

    .line 2215
    .line 2216
    const-string v4, "android.widget.SeekBar"

    .line 2217
    .line 2218
    invoke-virtual {v14, v4}, Ly2/j;->h(Ljava/lang/CharSequence;)V

    .line 2219
    .line 2220
    .line 2221
    goto :goto_46

    .line 2222
    :cond_79
    const-string v4, "android.widget.ProgressBar"

    .line 2223
    .line 2224
    invoke-virtual {v14, v4}, Ly2/j;->h(Ljava/lang/CharSequence;)V

    .line 2225
    .line 2226
    .line 2227
    :goto_46
    sget-object v4, Lw1/k;->d:Lw1/k;

    .line 2228
    .line 2229
    sget-object v4, Lw1/k;->d:Lw1/k;

    .line 2230
    .line 2231
    iget v8, v1, Lw1/k;->a:F

    .line 2232
    .line 2233
    if-eq v1, v4, :cond_7a

    .line 2234
    .line 2235
    invoke-virtual {v1}, Lw1/k;->a()Lui/b;

    .line 2236
    .line 2237
    .line 2238
    move-result-object v4

    .line 2239
    check-cast v4, Lui/a;

    .line 2240
    .line 2241
    invoke-virtual {v4}, Lui/a;->e()Ljava/lang/Comparable;

    .line 2242
    .line 2243
    .line 2244
    move-result-object v4

    .line 2245
    check-cast v4, Ljava/lang/Number;

    .line 2246
    .line 2247
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 2248
    .line 2249
    .line 2250
    move-result v4

    .line 2251
    invoke-virtual {v1}, Lw1/k;->a()Lui/b;

    .line 2252
    .line 2253
    .line 2254
    move-result-object v9

    .line 2255
    check-cast v9, Lui/a;

    .line 2256
    .line 2257
    invoke-virtual {v9}, Lui/a;->f()Ljava/lang/Comparable;

    .line 2258
    .line 2259
    .line 2260
    move-result-object v9

    .line 2261
    check-cast v9, Ljava/lang/Number;

    .line 2262
    .line 2263
    invoke-virtual {v9}, Ljava/lang/Number;->floatValue()F

    .line 2264
    .line 2265
    .line 2266
    move-result v9

    .line 2267
    new-instance v10, Ly2/j$f;

    .line 2268
    .line 2269
    const/4 v11, 0x1

    .line 2270
    invoke-static {v11, v4, v9, v8}, Landroid/view/accessibility/AccessibilityNodeInfo$RangeInfo;->obtain(IFFF)Landroid/view/accessibility/AccessibilityNodeInfo$RangeInfo;

    .line 2271
    .line 2272
    .line 2273
    move-result-object v4

    .line 2274
    invoke-direct {v10, v4}, Ly2/j$f;-><init>(Landroid/view/accessibility/AccessibilityNodeInfo$RangeInfo;)V

    .line 2275
    .line 2276
    .line 2277
    iget-object v4, v10, Ly2/j$f;->a:Landroid/view/accessibility/AccessibilityNodeInfo$RangeInfo;

    .line 2278
    .line 2279
    invoke-virtual {v15, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->setRangeInfo(Landroid/view/accessibility/AccessibilityNodeInfo$RangeInfo;)V

    .line 2280
    .line 2281
    .line 2282
    :cond_7a
    invoke-virtual {v2}, Lw1/y;->m()Lw1/q;

    .line 2283
    .line 2284
    .line 2285
    move-result-object v4

    .line 2286
    invoke-virtual {v4, v5}, Lw1/q;->e(Lw1/K;)Z

    .line 2287
    .line 2288
    .line 2289
    move-result v4

    .line 2290
    if-eqz v4, :cond_7e

    .line 2291
    .line 2292
    invoke-static {v2}, Lp1/v;->a(Lw1/y;)Z

    .line 2293
    .line 2294
    .line 2295
    move-result v4

    .line 2296
    if-eqz v4, :cond_7e

    .line 2297
    .line 2298
    invoke-virtual {v1}, Lw1/k;->a()Lui/b;

    .line 2299
    .line 2300
    .line 2301
    move-result-object v4

    .line 2302
    check-cast v4, Lui/a;

    .line 2303
    .line 2304
    invoke-virtual {v4}, Lui/a;->f()Ljava/lang/Comparable;

    .line 2305
    .line 2306
    .line 2307
    move-result-object v4

    .line 2308
    check-cast v4, Ljava/lang/Number;

    .line 2309
    .line 2310
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 2311
    .line 2312
    .line 2313
    move-result v4

    .line 2314
    invoke-virtual {v1}, Lw1/k;->a()Lui/b;

    .line 2315
    .line 2316
    .line 2317
    move-result-object v5

    .line 2318
    check-cast v5, Lui/a;

    .line 2319
    .line 2320
    invoke-virtual {v5}, Lui/a;->e()Ljava/lang/Comparable;

    .line 2321
    .line 2322
    .line 2323
    move-result-object v5

    .line 2324
    check-cast v5, Ljava/lang/Number;

    .line 2325
    .line 2326
    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    .line 2327
    .line 2328
    .line 2329
    move-result v5

    .line 2330
    cmpg-float v9, v4, v5

    .line 2331
    .line 2332
    if-gez v9, :cond_7b

    .line 2333
    .line 2334
    move v4, v5

    .line 2335
    :cond_7b
    cmpg-float v4, v8, v4

    .line 2336
    .line 2337
    if-gez v4, :cond_7c

    .line 2338
    .line 2339
    sget-object v4, Ly2/j$a;->j:Ly2/j$a;

    .line 2340
    .line 2341
    invoke-virtual {v14, v4}, Ly2/j;->b(Ly2/j$a;)V

    .line 2342
    .line 2343
    .line 2344
    :cond_7c
    invoke-virtual {v1}, Lw1/k;->a()Lui/b;

    .line 2345
    .line 2346
    .line 2347
    move-result-object v4

    .line 2348
    check-cast v4, Lui/a;

    .line 2349
    .line 2350
    invoke-virtual {v4}, Lui/a;->e()Ljava/lang/Comparable;

    .line 2351
    .line 2352
    .line 2353
    move-result-object v4

    .line 2354
    check-cast v4, Ljava/lang/Number;

    .line 2355
    .line 2356
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 2357
    .line 2358
    .line 2359
    move-result v4

    .line 2360
    invoke-virtual {v1}, Lw1/k;->a()Lui/b;

    .line 2361
    .line 2362
    .line 2363
    move-result-object v1

    .line 2364
    check-cast v1, Lui/a;

    .line 2365
    .line 2366
    invoke-virtual {v1}, Lui/a;->f()Ljava/lang/Comparable;

    .line 2367
    .line 2368
    .line 2369
    move-result-object v1

    .line 2370
    check-cast v1, Ljava/lang/Number;

    .line 2371
    .line 2372
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 2373
    .line 2374
    .line 2375
    move-result v1

    .line 2376
    cmpl-float v5, v4, v1

    .line 2377
    .line 2378
    if-lez v5, :cond_7d

    .line 2379
    .line 2380
    move v4, v1

    .line 2381
    :cond_7d
    cmpl-float v1, v8, v4

    .line 2382
    .line 2383
    if-lez v1, :cond_7e

    .line 2384
    .line 2385
    sget-object v1, Ly2/j$a;->k:Ly2/j$a;

    .line 2386
    .line 2387
    invoke-virtual {v14, v1}, Ly2/j;->b(Ly2/j$a;)V

    .line 2388
    .line 2389
    .line 2390
    :cond_7e
    invoke-static {v2}, Lp1/v;->a(Lw1/y;)Z

    .line 2391
    .line 2392
    .line 2393
    move-result v1

    .line 2394
    if-eqz v1, :cond_7f

    .line 2395
    .line 2396
    sget-object v1, Lw1/p;->i:Lw1/K;

    .line 2397
    .line 2398
    iget-object v4, v2, Lw1/y;->d:Lw1/q;

    .line 2399
    .line 2400
    invoke-static {v4, v1}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 2401
    .line 2402
    .line 2403
    move-result-object v1

    .line 2404
    check-cast v1, Lw1/a;

    .line 2405
    .line 2406
    if-eqz v1, :cond_7f

    .line 2407
    .line 2408
    new-instance v4, Ly2/j$a;

    .line 2409
    .line 2410
    const v5, 0x102003d

    .line 2411
    .line 2412
    .line 2413
    iget-object v1, v1, Lw1/a;->a:Ljava/lang/String;

    .line 2414
    .line 2415
    invoke-direct {v4, v5, v1}, Ly2/j$a;-><init>(ILjava/lang/String;)V

    .line 2416
    .line 2417
    .line 2418
    invoke-virtual {v14, v4}, Ly2/j;->b(Ly2/j$a;)V

    .line 2419
    .line 2420
    .line 2421
    :cond_7f
    invoke-static {v2, v14}, Lq1/a;->b(Lw1/y;Ly2/j;)V

    .line 2422
    .line 2423
    .line 2424
    invoke-static {v2, v14}, Lq1/a;->c(Lw1/y;Ly2/j;)V

    .line 2425
    .line 2426
    .line 2427
    invoke-virtual {v2}, Lw1/y;->m()Lw1/q;

    .line 2428
    .line 2429
    .line 2430
    move-result-object v1

    .line 2431
    sget-object v4, Lw1/D;->u:Lw1/K;

    .line 2432
    .line 2433
    invoke-static {v1, v4}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 2434
    .line 2435
    .line 2436
    move-result-object v1

    .line 2437
    check-cast v1, Lw1/n;

    .line 2438
    .line 2439
    invoke-virtual {v2}, Lw1/y;->m()Lw1/q;

    .line 2440
    .line 2441
    .line 2442
    move-result-object v4

    .line 2443
    sget-object v5, Lw1/p;->d:Lw1/K;

    .line 2444
    .line 2445
    invoke-static {v4, v5}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 2446
    .line 2447
    .line 2448
    move-result-object v4

    .line 2449
    check-cast v4, Lw1/a;

    .line 2450
    .line 2451
    const/4 v5, 0x0

    .line 2452
    if-eqz v1, :cond_89

    .line 2453
    .line 2454
    if-eqz v4, :cond_89

    .line 2455
    .line 2456
    invoke-virtual {v2}, Lw1/y;->k()Lw1/q;

    .line 2457
    .line 2458
    .line 2459
    move-result-object v8

    .line 2460
    sget-object v9, Lw1/D;->f:Lw1/K;

    .line 2461
    .line 2462
    invoke-static {v8, v9}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 2463
    .line 2464
    .line 2465
    move-result-object v8

    .line 2466
    if-nez v8, :cond_81

    .line 2467
    .line 2468
    invoke-virtual {v2}, Lw1/y;->k()Lw1/q;

    .line 2469
    .line 2470
    .line 2471
    move-result-object v8

    .line 2472
    sget-object v9, Lw1/D;->e:Lw1/K;

    .line 2473
    .line 2474
    invoke-static {v8, v9}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 2475
    .line 2476
    .line 2477
    move-result-object v8

    .line 2478
    if-eqz v8, :cond_80

    .line 2479
    .line 2480
    goto :goto_47

    .line 2481
    :cond_80
    const/4 v8, 0x0

    .line 2482
    goto :goto_48

    .line 2483
    :cond_81
    :goto_47
    const/4 v8, 0x1

    .line 2484
    :goto_48
    if-nez v8, :cond_82

    .line 2485
    .line 2486
    const-string v8, "android.widget.HorizontalScrollView"

    .line 2487
    .line 2488
    invoke-virtual {v14, v8}, Ly2/j;->h(Ljava/lang/CharSequence;)V

    .line 2489
    .line 2490
    .line 2491
    :cond_82
    iget-object v8, v1, Lw1/n;->b:Loi/a;

    .line 2492
    .line 2493
    invoke-interface {v8}, Loi/a;->invoke()Ljava/lang/Object;

    .line 2494
    .line 2495
    .line 2496
    move-result-object v8

    .line 2497
    check-cast v8, Ljava/lang/Number;

    .line 2498
    .line 2499
    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    .line 2500
    .line 2501
    .line 2502
    move-result v8

    .line 2503
    cmpl-float v8, v8, v5

    .line 2504
    .line 2505
    if-lez v8, :cond_83

    .line 2506
    .line 2507
    const/4 v11, 0x1

    .line 2508
    invoke-virtual {v14, v11}, Ly2/j;->k(Z)V

    .line 2509
    .line 2510
    .line 2511
    :cond_83
    invoke-static {v2}, Lp1/v;->a(Lw1/y;)Z

    .line 2512
    .line 2513
    .line 2514
    move-result v8

    .line 2515
    if-eqz v8, :cond_89

    .line 2516
    .line 2517
    invoke-static {v1}, Landroidx/compose/ui/platform/b;->z(Lw1/n;)Z

    .line 2518
    .line 2519
    .line 2520
    move-result v8

    .line 2521
    if-eqz v8, :cond_86

    .line 2522
    .line 2523
    sget-object v8, Ly2/j$a;->j:Ly2/j$a;

    .line 2524
    .line 2525
    invoke-virtual {v14, v8}, Ly2/j;->b(Ly2/j$a;)V

    .line 2526
    .line 2527
    .line 2528
    iget-object v8, v7, Lo1/E;->c0:LO1/n;

    .line 2529
    .line 2530
    sget-object v9, LO1/n;->Rtl:LO1/n;

    .line 2531
    .line 2532
    if-ne v8, v9, :cond_84

    .line 2533
    .line 2534
    const/4 v8, 0x1

    .line 2535
    goto :goto_49

    .line 2536
    :cond_84
    const/4 v8, 0x0

    .line 2537
    :goto_49
    if-nez v8, :cond_85

    .line 2538
    .line 2539
    sget-object v8, Ly2/j$a;->r:Ly2/j$a;

    .line 2540
    .line 2541
    goto :goto_4a

    .line 2542
    :cond_85
    sget-object v8, Ly2/j$a;->p:Ly2/j$a;

    .line 2543
    .line 2544
    :goto_4a
    invoke-virtual {v14, v8}, Ly2/j;->b(Ly2/j$a;)V

    .line 2545
    .line 2546
    .line 2547
    :cond_86
    invoke-static {v1}, Landroidx/compose/ui/platform/b;->y(Lw1/n;)Z

    .line 2548
    .line 2549
    .line 2550
    move-result v1

    .line 2551
    if-eqz v1, :cond_89

    .line 2552
    .line 2553
    sget-object v1, Ly2/j$a;->k:Ly2/j$a;

    .line 2554
    .line 2555
    invoke-virtual {v14, v1}, Ly2/j;->b(Ly2/j$a;)V

    .line 2556
    .line 2557
    .line 2558
    iget-object v1, v7, Lo1/E;->c0:LO1/n;

    .line 2559
    .line 2560
    sget-object v7, LO1/n;->Rtl:LO1/n;

    .line 2561
    .line 2562
    if-ne v1, v7, :cond_87

    .line 2563
    .line 2564
    const/4 v1, 0x1

    .line 2565
    goto :goto_4b

    .line 2566
    :cond_87
    const/4 v1, 0x0

    .line 2567
    :goto_4b
    if-nez v1, :cond_88

    .line 2568
    .line 2569
    sget-object v1, Ly2/j$a;->p:Ly2/j$a;

    .line 2570
    .line 2571
    goto :goto_4c

    .line 2572
    :cond_88
    sget-object v1, Ly2/j$a;->r:Ly2/j$a;

    .line 2573
    .line 2574
    :goto_4c
    invoke-virtual {v14, v1}, Ly2/j;->b(Ly2/j$a;)V

    .line 2575
    .line 2576
    .line 2577
    :cond_89
    invoke-virtual {v2}, Lw1/y;->m()Lw1/q;

    .line 2578
    .line 2579
    .line 2580
    move-result-object v1

    .line 2581
    sget-object v7, Lw1/D;->v:Lw1/K;

    .line 2582
    .line 2583
    invoke-static {v1, v7}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 2584
    .line 2585
    .line 2586
    move-result-object v1

    .line 2587
    check-cast v1, Lw1/n;

    .line 2588
    .line 2589
    if-eqz v1, :cond_8f

    .line 2590
    .line 2591
    if-eqz v4, :cond_8f

    .line 2592
    .line 2593
    invoke-virtual {v2}, Lw1/y;->k()Lw1/q;

    .line 2594
    .line 2595
    .line 2596
    move-result-object v4

    .line 2597
    sget-object v7, Lw1/D;->f:Lw1/K;

    .line 2598
    .line 2599
    invoke-static {v4, v7}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 2600
    .line 2601
    .line 2602
    move-result-object v4

    .line 2603
    if-nez v4, :cond_8b

    .line 2604
    .line 2605
    invoke-virtual {v2}, Lw1/y;->k()Lw1/q;

    .line 2606
    .line 2607
    .line 2608
    move-result-object v4

    .line 2609
    sget-object v7, Lw1/D;->e:Lw1/K;

    .line 2610
    .line 2611
    invoke-static {v4, v7}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 2612
    .line 2613
    .line 2614
    move-result-object v4

    .line 2615
    if-eqz v4, :cond_8a

    .line 2616
    .line 2617
    goto :goto_4d

    .line 2618
    :cond_8a
    const/4 v4, 0x0

    .line 2619
    goto :goto_4e

    .line 2620
    :cond_8b
    :goto_4d
    const/4 v4, 0x1

    .line 2621
    :goto_4e
    if-nez v4, :cond_8c

    .line 2622
    .line 2623
    const-string v4, "android.widget.ScrollView"

    .line 2624
    .line 2625
    invoke-virtual {v14, v4}, Ly2/j;->h(Ljava/lang/CharSequence;)V

    .line 2626
    .line 2627
    .line 2628
    :cond_8c
    iget-object v4, v1, Lw1/n;->b:Loi/a;

    .line 2629
    .line 2630
    invoke-interface {v4}, Loi/a;->invoke()Ljava/lang/Object;

    .line 2631
    .line 2632
    .line 2633
    move-result-object v4

    .line 2634
    check-cast v4, Ljava/lang/Number;

    .line 2635
    .line 2636
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 2637
    .line 2638
    .line 2639
    move-result v4

    .line 2640
    cmpl-float v4, v4, v5

    .line 2641
    .line 2642
    if-lez v4, :cond_8d

    .line 2643
    .line 2644
    const/4 v11, 0x1

    .line 2645
    invoke-virtual {v14, v11}, Ly2/j;->k(Z)V

    .line 2646
    .line 2647
    .line 2648
    :cond_8d
    invoke-static {v2}, Lp1/v;->a(Lw1/y;)Z

    .line 2649
    .line 2650
    .line 2651
    move-result v4

    .line 2652
    if-eqz v4, :cond_8f

    .line 2653
    .line 2654
    invoke-static {v1}, Landroidx/compose/ui/platform/b;->z(Lw1/n;)Z

    .line 2655
    .line 2656
    .line 2657
    move-result v4

    .line 2658
    if-eqz v4, :cond_8e

    .line 2659
    .line 2660
    sget-object v4, Ly2/j$a;->j:Ly2/j$a;

    .line 2661
    .line 2662
    invoke-virtual {v14, v4}, Ly2/j;->b(Ly2/j$a;)V

    .line 2663
    .line 2664
    .line 2665
    sget-object v4, Ly2/j$a;->q:Ly2/j$a;

    .line 2666
    .line 2667
    invoke-virtual {v14, v4}, Ly2/j;->b(Ly2/j$a;)V

    .line 2668
    .line 2669
    .line 2670
    :cond_8e
    invoke-static {v1}, Landroidx/compose/ui/platform/b;->y(Lw1/n;)Z

    .line 2671
    .line 2672
    .line 2673
    move-result v1

    .line 2674
    if-eqz v1, :cond_8f

    .line 2675
    .line 2676
    sget-object v1, Ly2/j$a;->k:Ly2/j$a;

    .line 2677
    .line 2678
    invoke-virtual {v14, v1}, Ly2/j;->b(Ly2/j$a;)V

    .line 2679
    .line 2680
    .line 2681
    sget-object v1, Ly2/j$a;->o:Ly2/j$a;

    .line 2682
    .line 2683
    invoke-virtual {v14, v1}, Ly2/j;->b(Ly2/j$a;)V

    .line 2684
    .line 2685
    .line 2686
    :cond_8f
    invoke-static {v2, v14}, Landroidx/compose/ui/platform/b$b;->a(Lw1/y;Ly2/j;)V

    .line 2687
    .line 2688
    .line 2689
    invoke-virtual {v2}, Lw1/y;->m()Lw1/q;

    .line 2690
    .line 2691
    .line 2692
    move-result-object v1

    .line 2693
    sget-object v4, Lw1/D;->d:Lw1/K;

    .line 2694
    .line 2695
    invoke-static {v1, v4}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 2696
    .line 2697
    .line 2698
    move-result-object v1

    .line 2699
    check-cast v1, Ljava/lang/CharSequence;

    .line 2700
    .line 2701
    invoke-virtual {v15, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setPaneTitle(Ljava/lang/CharSequence;)V

    .line 2702
    .line 2703
    .line 2704
    invoke-static {v2}, Lp1/v;->a(Lw1/y;)Z

    .line 2705
    .line 2706
    .line 2707
    move-result v1

    .line 2708
    if-eqz v1, :cond_9a

    .line 2709
    .line 2710
    invoke-virtual {v2}, Lw1/y;->m()Lw1/q;

    .line 2711
    .line 2712
    .line 2713
    move-result-object v1

    .line 2714
    sget-object v4, Lw1/p;->t:Lw1/K;

    .line 2715
    .line 2716
    invoke-static {v1, v4}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 2717
    .line 2718
    .line 2719
    move-result-object v1

    .line 2720
    check-cast v1, Lw1/a;

    .line 2721
    .line 2722
    if-eqz v1, :cond_90

    .line 2723
    .line 2724
    new-instance v4, Ly2/j$a;

    .line 2725
    .line 2726
    const/high16 v5, 0x40000

    .line 2727
    .line 2728
    iget-object v1, v1, Lw1/a;->a:Ljava/lang/String;

    .line 2729
    .line 2730
    invoke-direct {v4, v5, v1}, Ly2/j$a;-><init>(ILjava/lang/String;)V

    .line 2731
    .line 2732
    .line 2733
    invoke-virtual {v14, v4}, Ly2/j;->b(Ly2/j$a;)V

    .line 2734
    .line 2735
    .line 2736
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2737
    .line 2738
    :cond_90
    invoke-virtual {v2}, Lw1/y;->m()Lw1/q;

    .line 2739
    .line 2740
    .line 2741
    move-result-object v1

    .line 2742
    sget-object v4, Lw1/p;->u:Lw1/K;

    .line 2743
    .line 2744
    invoke-static {v1, v4}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 2745
    .line 2746
    .line 2747
    move-result-object v1

    .line 2748
    check-cast v1, Lw1/a;

    .line 2749
    .line 2750
    if-eqz v1, :cond_91

    .line 2751
    .line 2752
    new-instance v4, Ly2/j$a;

    .line 2753
    .line 2754
    const/high16 v5, 0x80000

    .line 2755
    .line 2756
    iget-object v1, v1, Lw1/a;->a:Ljava/lang/String;

    .line 2757
    .line 2758
    invoke-direct {v4, v5, v1}, Ly2/j$a;-><init>(ILjava/lang/String;)V

    .line 2759
    .line 2760
    .line 2761
    invoke-virtual {v14, v4}, Ly2/j;->b(Ly2/j$a;)V

    .line 2762
    .line 2763
    .line 2764
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2765
    .line 2766
    :cond_91
    invoke-virtual {v2}, Lw1/y;->m()Lw1/q;

    .line 2767
    .line 2768
    .line 2769
    move-result-object v1

    .line 2770
    sget-object v4, Lw1/p;->v:Lw1/K;

    .line 2771
    .line 2772
    invoke-static {v1, v4}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 2773
    .line 2774
    .line 2775
    move-result-object v1

    .line 2776
    check-cast v1, Lw1/a;

    .line 2777
    .line 2778
    if-eqz v1, :cond_92

    .line 2779
    .line 2780
    new-instance v4, Ly2/j$a;

    .line 2781
    .line 2782
    const/high16 v5, 0x100000

    .line 2783
    .line 2784
    iget-object v1, v1, Lw1/a;->a:Ljava/lang/String;

    .line 2785
    .line 2786
    invoke-direct {v4, v5, v1}, Ly2/j$a;-><init>(ILjava/lang/String;)V

    .line 2787
    .line 2788
    .line 2789
    invoke-virtual {v14, v4}, Ly2/j;->b(Ly2/j$a;)V

    .line 2790
    .line 2791
    .line 2792
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2793
    .line 2794
    :cond_92
    invoke-virtual {v2}, Lw1/y;->m()Lw1/q;

    .line 2795
    .line 2796
    .line 2797
    move-result-object v1

    .line 2798
    sget-object v4, Lw1/p;->x:Lw1/K;

    .line 2799
    .line 2800
    invoke-virtual {v1, v4}, Lw1/q;->e(Lw1/K;)Z

    .line 2801
    .line 2802
    .line 2803
    move-result v1

    .line 2804
    if-eqz v1, :cond_9a

    .line 2805
    .line 2806
    invoke-virtual {v2}, Lw1/y;->m()Lw1/q;

    .line 2807
    .line 2808
    .line 2809
    move-result-object v1

    .line 2810
    invoke-virtual {v1, v4}, Lw1/q;->g(Lw1/K;)Ljava/lang/Object;

    .line 2811
    .line 2812
    .line 2813
    move-result-object v1

    .line 2814
    check-cast v1, Ljava/util/List;

    .line 2815
    .line 2816
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 2817
    .line 2818
    .line 2819
    move-result v4

    .line 2820
    sget-object v5, Landroidx/compose/ui/platform/b;->q0:LF/A;

    .line 2821
    .line 2822
    iget v7, v5, LF/i;->b:I

    .line 2823
    .line 2824
    if-ge v4, v7, :cond_99

    .line 2825
    .line 2826
    new-instance v4, LF/c0;

    .line 2827
    .line 2828
    const/4 v8, 0x0

    .line 2829
    invoke-direct {v4, v8}, LF/c0;-><init>(I)V

    .line 2830
    .line 2831
    .line 2832
    invoke-static {}, LF/O;->a()LF/G;

    .line 2833
    .line 2834
    .line 2835
    move-result-object v7

    .line 2836
    iget-object v9, v6, Landroidx/compose/ui/platform/b;->V:LF/c0;

    .line 2837
    .line 2838
    invoke-virtual {v9, v0}, LF/c0;->c(I)Z

    .line 2839
    .line 2840
    .line 2841
    move-result v10

    .line 2842
    if-eqz v10, :cond_97

    .line 2843
    .line 2844
    invoke-virtual {v9, v0}, LF/c0;->e(I)Ljava/lang/Object;

    .line 2845
    .line 2846
    .line 2847
    move-result-object v10

    .line 2848
    check-cast v10, LF/G;

    .line 2849
    .line 2850
    new-instance v11, LF/A;

    .line 2851
    .line 2852
    invoke-direct {v11}, LF/A;-><init>()V

    .line 2853
    .line 2854
    .line 2855
    iget-object v12, v5, LF/i;->a:[I

    .line 2856
    .line 2857
    iget v5, v5, LF/i;->b:I

    .line 2858
    .line 2859
    move v13, v8

    .line 2860
    :goto_4f
    if-ge v13, v5, :cond_93

    .line 2861
    .line 2862
    aget v8, v12, v13

    .line 2863
    .line 2864
    invoke-virtual {v11, v8}, LF/A;->e(I)V

    .line 2865
    .line 2866
    .line 2867
    const/16 v17, 0x1

    .line 2868
    .line 2869
    add-int/lit8 v13, v13, 0x1

    .line 2870
    .line 2871
    const/4 v8, 0x0

    .line 2872
    goto :goto_4f

    .line 2873
    :cond_93
    new-instance v5, Ljava/util/ArrayList;

    .line 2874
    .line 2875
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 2876
    .line 2877
    .line 2878
    move-object v8, v1

    .line 2879
    check-cast v8, Ljava/util/Collection;

    .line 2880
    .line 2881
    invoke-interface {v8}, Ljava/util/Collection;->size()I

    .line 2882
    .line 2883
    .line 2884
    move-result v8

    .line 2885
    const/4 v12, 0x0

    .line 2886
    :goto_50
    if-ge v12, v8, :cond_96

    .line 2887
    .line 2888
    invoke-interface {v1, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2889
    .line 2890
    .line 2891
    move-result-object v13

    .line 2892
    check-cast v13, Lw1/g;

    .line 2893
    .line 2894
    invoke-static {v10}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 2895
    .line 2896
    .line 2897
    move/from16 p0, v8

    .line 2898
    .line 2899
    invoke-virtual {v13}, Lw1/g;->a()Ljava/lang/String;

    .line 2900
    .line 2901
    .line 2902
    move-result-object v8

    .line 2903
    invoke-virtual {v10, v8}, LF/N;->a(Ljava/lang/Object;)I

    .line 2904
    .line 2905
    .line 2906
    move-result v8

    .line 2907
    if-ltz v8, :cond_94

    .line 2908
    .line 2909
    const/4 v8, 0x1

    .line 2910
    goto :goto_51

    .line 2911
    :cond_94
    const/4 v8, 0x0

    .line 2912
    :goto_51
    if-eqz v8, :cond_95

    .line 2913
    .line 2914
    invoke-virtual {v13}, Lw1/g;->a()Ljava/lang/String;

    .line 2915
    .line 2916
    .line 2917
    move-result-object v8

    .line 2918
    invoke-virtual {v10, v8}, LF/N;->b(Ljava/lang/Object;)I

    .line 2919
    .line 2920
    .line 2921
    move-result v8

    .line 2922
    move-object/from16 v16, v10

    .line 2923
    .line 2924
    invoke-virtual {v13}, Lw1/g;->a()Ljava/lang/String;

    .line 2925
    .line 2926
    .line 2927
    move-result-object v10

    .line 2928
    invoke-virtual {v4, v8, v10}, LF/c0;->g(ILjava/lang/Object;)V

    .line 2929
    .line 2930
    .line 2931
    invoke-virtual {v13}, Lw1/g;->a()Ljava/lang/String;

    .line 2932
    .line 2933
    .line 2934
    move-result-object v10

    .line 2935
    invoke-virtual {v7, v8, v10}, LF/G;->h(ILjava/lang/Object;)V

    .line 2936
    .line 2937
    .line 2938
    invoke-virtual {v11, v8}, LF/A;->g(I)V

    .line 2939
    .line 2940
    .line 2941
    new-instance v10, Ly2/j$a;

    .line 2942
    .line 2943
    invoke-virtual {v13}, Lw1/g;->a()Ljava/lang/String;

    .line 2944
    .line 2945
    .line 2946
    move-result-object v13

    .line 2947
    invoke-direct {v10, v8, v13}, Ly2/j$a;-><init>(ILjava/lang/String;)V

    .line 2948
    .line 2949
    .line 2950
    invoke-virtual {v14, v10}, Ly2/j;->b(Ly2/j$a;)V

    .line 2951
    .line 2952
    .line 2953
    sget-object v8, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 2954
    .line 2955
    :goto_52
    const/16 v17, 0x1

    .line 2956
    .line 2957
    goto :goto_53

    .line 2958
    :cond_95
    move-object/from16 v16, v10

    .line 2959
    .line 2960
    invoke-virtual {v5, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 2961
    .line 2962
    .line 2963
    goto :goto_52

    .line 2964
    :goto_53
    add-int/lit8 v12, v12, 0x1

    .line 2965
    .line 2966
    move/from16 v8, p0

    .line 2967
    .line 2968
    move-object/from16 v10, v16

    .line 2969
    .line 2970
    goto :goto_50

    .line 2971
    :cond_96
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 2972
    .line 2973
    .line 2974
    move-result v1

    .line 2975
    const/4 v8, 0x0

    .line 2976
    :goto_54
    if-ge v8, v1, :cond_98

    .line 2977
    .line 2978
    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 2979
    .line 2980
    .line 2981
    move-result-object v10

    .line 2982
    check-cast v10, Lw1/g;

    .line 2983
    .line 2984
    invoke-virtual {v11, v8}, LF/i;->b(I)I

    .line 2985
    .line 2986
    .line 2987
    move-result v12

    .line 2988
    invoke-virtual {v10}, Lw1/g;->a()Ljava/lang/String;

    .line 2989
    .line 2990
    .line 2991
    move-result-object v13

    .line 2992
    invoke-virtual {v4, v12, v13}, LF/c0;->g(ILjava/lang/Object;)V

    .line 2993
    .line 2994
    .line 2995
    invoke-virtual {v10}, Lw1/g;->a()Ljava/lang/String;

    .line 2996
    .line 2997
    .line 2998
    move-result-object v13

    .line 2999
    invoke-virtual {v7, v12, v13}, LF/G;->h(ILjava/lang/Object;)V

    .line 3000
    .line 3001
    .line 3002
    new-instance v13, Ly2/j$a;

    .line 3003
    .line 3004
    invoke-virtual {v10}, Lw1/g;->a()Ljava/lang/String;

    .line 3005
    .line 3006
    .line 3007
    move-result-object v10

    .line 3008
    invoke-direct {v13, v12, v10}, Ly2/j$a;-><init>(ILjava/lang/String;)V

    .line 3009
    .line 3010
    .line 3011
    invoke-virtual {v14, v13}, Ly2/j;->b(Ly2/j$a;)V

    .line 3012
    .line 3013
    .line 3014
    const/16 v17, 0x1

    .line 3015
    .line 3016
    add-int/lit8 v8, v8, 0x1

    .line 3017
    .line 3018
    goto :goto_54

    .line 3019
    :cond_97
    move-object v8, v1

    .line 3020
    check-cast v8, Ljava/util/Collection;

    .line 3021
    .line 3022
    invoke-interface {v8}, Ljava/util/Collection;->size()I

    .line 3023
    .line 3024
    .line 3025
    move-result v8

    .line 3026
    const/4 v10, 0x0

    .line 3027
    :goto_55
    if-ge v10, v8, :cond_98

    .line 3028
    .line 3029
    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 3030
    .line 3031
    .line 3032
    move-result-object v11

    .line 3033
    check-cast v11, Lw1/g;

    .line 3034
    .line 3035
    invoke-virtual {v5, v10}, LF/i;->b(I)I

    .line 3036
    .line 3037
    .line 3038
    move-result v12

    .line 3039
    invoke-virtual {v11}, Lw1/g;->a()Ljava/lang/String;

    .line 3040
    .line 3041
    .line 3042
    move-result-object v13

    .line 3043
    invoke-virtual {v4, v12, v13}, LF/c0;->g(ILjava/lang/Object;)V

    .line 3044
    .line 3045
    .line 3046
    invoke-virtual {v11}, Lw1/g;->a()Ljava/lang/String;

    .line 3047
    .line 3048
    .line 3049
    move-result-object v13

    .line 3050
    invoke-virtual {v7, v12, v13}, LF/G;->h(ILjava/lang/Object;)V

    .line 3051
    .line 3052
    .line 3053
    new-instance v13, Ly2/j$a;

    .line 3054
    .line 3055
    invoke-virtual {v11}, Lw1/g;->a()Ljava/lang/String;

    .line 3056
    .line 3057
    .line 3058
    move-result-object v11

    .line 3059
    invoke-direct {v13, v12, v11}, Ly2/j$a;-><init>(ILjava/lang/String;)V

    .line 3060
    .line 3061
    .line 3062
    invoke-virtual {v14, v13}, Ly2/j;->b(Ly2/j$a;)V

    .line 3063
    .line 3064
    .line 3065
    const/16 v17, 0x1

    .line 3066
    .line 3067
    add-int/lit8 v10, v10, 0x1

    .line 3068
    .line 3069
    goto :goto_55

    .line 3070
    :cond_98
    iget-object v1, v6, Landroidx/compose/ui/platform/b;->U:LF/c0;

    .line 3071
    .line 3072
    invoke-virtual {v1, v0, v4}, LF/c0;->g(ILjava/lang/Object;)V

    .line 3073
    .line 3074
    .line 3075
    invoke-virtual {v9, v0, v7}, LF/c0;->g(ILjava/lang/Object;)V

    .line 3076
    .line 3077
    .line 3078
    goto :goto_56

    .line 3079
    :cond_99
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 3080
    .line 3081
    new-instance v1, Ljava/lang/StringBuilder;

    .line 3082
    .line 3083
    const-string v2, "Can\'t have more than "

    .line 3084
    .line 3085
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 3086
    .line 3087
    .line 3088
    iget v2, v5, LF/i;->b:I

    .line 3089
    .line 3090
    const-string v3, " custom actions for one widget"

    .line 3091
    .line 3092
    invoke-static {v2, v3, v1}, LG8/m;->b(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 3093
    .line 3094
    .line 3095
    move-result-object v1

    .line 3096
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 3097
    .line 3098
    .line 3099
    throw v0

    .line 3100
    :cond_9a
    :goto_56
    invoke-static {v2, v3}, Lp1/v;->b(Lw1/y;Landroid/content/res/Resources;)Z

    .line 3101
    .line 3102
    .line 3103
    move-result v1

    .line 3104
    invoke-virtual {v15, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setScreenReaderFocusable(Z)V

    .line 3105
    .line 3106
    .line 3107
    iget-object v1, v6, Landroidx/compose/ui/platform/b;->e0:LF/z;

    .line 3108
    .line 3109
    invoke-virtual {v1, v0}, LF/f;->b(I)I

    .line 3110
    .line 3111
    .line 3112
    move-result v1

    .line 3113
    const/4 v5, -0x1

    .line 3114
    if-eq v1, v5, :cond_9c

    .line 3115
    .line 3116
    invoke-virtual/range {v27 .. v27}, Landroidx/compose/ui/platform/a;->getAndroidViewsHandler$ui()Lp1/X;

    .line 3117
    .line 3118
    .line 3119
    move-result-object v3

    .line 3120
    invoke-static {v3, v1}, Lp1/Y0;->c(Lp1/X;I)LR1/b;

    .line 3121
    .line 3122
    .line 3123
    move-result-object v3

    .line 3124
    if-eqz v3, :cond_9b

    .line 3125
    .line 3126
    invoke-virtual {v15, v3}, Landroid/view/accessibility/AccessibilityNodeInfo;->setTraversalBefore(Landroid/view/View;)V

    .line 3127
    .line 3128
    .line 3129
    move-object/from16 v3, v27

    .line 3130
    .line 3131
    goto :goto_57

    .line 3132
    :cond_9b
    move-object/from16 v3, v27

    .line 3133
    .line 3134
    invoke-virtual {v15, v3, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setTraversalBefore(Landroid/view/View;I)V

    .line 3135
    .line 3136
    .line 3137
    :goto_57
    iget-object v1, v6, Landroidx/compose/ui/platform/b;->g0:Ljava/lang/String;

    .line 3138
    .line 3139
    const/4 v4, 0x0

    .line 3140
    invoke-virtual {v6, v0, v14, v1, v4}, Landroidx/compose/ui/platform/b;->j(ILy2/j;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 3141
    .line 3142
    .line 3143
    goto :goto_58

    .line 3144
    :cond_9c
    move-object/from16 v3, v27

    .line 3145
    .line 3146
    :goto_58
    iget-object v1, v6, Landroidx/compose/ui/platform/b;->f0:LF/z;

    .line 3147
    .line 3148
    invoke-virtual {v1, v0}, LF/f;->b(I)I

    .line 3149
    .line 3150
    .line 3151
    move-result v1

    .line 3152
    const/4 v5, -0x1

    .line 3153
    if-eq v1, v5, :cond_9d

    .line 3154
    .line 3155
    invoke-virtual {v3}, Landroidx/compose/ui/platform/a;->getAndroidViewsHandler$ui()Lp1/X;

    .line 3156
    .line 3157
    .line 3158
    move-result-object v3

    .line 3159
    invoke-static {v3, v1}, Lp1/Y0;->c(Lp1/X;I)LR1/b;

    .line 3160
    .line 3161
    .line 3162
    move-result-object v1

    .line 3163
    if-eqz v1, :cond_9d

    .line 3164
    .line 3165
    invoke-virtual {v15, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setTraversalAfter(Landroid/view/View;)V

    .line 3166
    .line 3167
    .line 3168
    iget-object v1, v6, Landroidx/compose/ui/platform/b;->h0:Ljava/lang/String;

    .line 3169
    .line 3170
    const/4 v4, 0x0

    .line 3171
    invoke-virtual {v6, v0, v14, v1, v4}, Landroidx/compose/ui/platform/b;->j(ILy2/j;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 3172
    .line 3173
    .line 3174
    :cond_9d
    invoke-virtual {v2}, Lw1/y;->m()Lw1/q;

    .line 3175
    .line 3176
    .line 3177
    move-result-object v1

    .line 3178
    sget-object v2, Lw1/E;->b:Lw1/K;

    .line 3179
    .line 3180
    invoke-static {v1, v2}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 3181
    .line 3182
    .line 3183
    move-result-object v1

    .line 3184
    check-cast v1, Ljava/lang/String;

    .line 3185
    .line 3186
    if-eqz v1, :cond_9e

    .line 3187
    .line 3188
    invoke-virtual {v14, v1}, Ly2/j;->h(Ljava/lang/CharSequence;)V

    .line 3189
    .line 3190
    .line 3191
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3192
    .line 3193
    :cond_9e
    move-object v4, v14

    .line 3194
    :goto_59
    iget-boolean v1, v6, Landroidx/compose/ui/platform/b;->M:Z

    .line 3195
    .line 3196
    if-eqz v1, :cond_a0

    .line 3197
    .line 3198
    iget v1, v6, Landroidx/compose/ui/platform/b;->x:I

    .line 3199
    .line 3200
    if-ne v0, v1, :cond_9f

    .line 3201
    .line 3202
    iput-object v4, v6, Landroidx/compose/ui/platform/b;->H:Ly2/j;

    .line 3203
    .line 3204
    :cond_9f
    iget v1, v6, Landroidx/compose/ui/platform/b;->y:I

    .line 3205
    .line 3206
    if-ne v0, v1, :cond_a0

    .line 3207
    .line 3208
    iput-object v4, v6, Landroidx/compose/ui/platform/b;->L:Ly2/j;

    .line 3209
    .line 3210
    :cond_a0
    return-object v4

    .line 3211
    :cond_a1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 3212
    .line 3213
    const-string v2, "semanticsNode "

    .line 3214
    .line 3215
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 3216
    .line 3217
    .line 3218
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 3219
    .line 3220
    .line 3221
    const-string v0, " has null parent"

    .line 3222
    .line 3223
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 3224
    .line 3225
    .line 3226
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 3227
    .line 3228
    .line 3229
    move-result-object v0

    .line 3230
    invoke-static {v0}, Ll1/a;->c(Ljava/lang/String;)Ljava/lang/Void;

    .line 3231
    .line 3232
    .line 3233
    new-instance v0, Lai/h;

    .line 3234
    .line 3235
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 3236
    .line 3237
    .line 3238
    throw v0
.end method

.method public final c(I)Ly2/j;
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, Landroidx/compose/ui/platform/b$c;->b:Landroidx/compose/ui/platform/b;

    .line 3
    .line 4
    if-eq p1, v0, :cond_1

    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    if-ne p1, v0, :cond_0

    .line 8
    .line 9
    iget p1, v1, Landroidx/compose/ui/platform/b;->x:I

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Landroidx/compose/ui/platform/b$c;->b(I)Ly2/j;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 17
    .line 18
    const-string v0, "Unknown focus type: "

    .line 19
    .line 20
    invoke-static {p1, v0}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0

    .line 28
    :cond_1
    iget p1, v1, Landroidx/compose/ui/platform/b;->y:I

    .line 29
    .line 30
    const/high16 v0, -0x80000000

    .line 31
    .line 32
    if-ne p1, v0, :cond_2

    .line 33
    .line 34
    const/4 p0, 0x0

    .line 35
    return-object p0

    .line 36
    :cond_2
    invoke-virtual {p0, p1}, Landroidx/compose/ui/platform/b$c;->b(I)Ly2/j;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method

.method public final d(IILandroid/os/Bundle;)Z
    .locals 20

    .line 1
    move/from16 v0, p1

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v3, p0

    .line 8
    .line 9
    iget-object v3, v3, Landroidx/compose/ui/platform/b$c;->b:Landroidx/compose/ui/platform/b;

    .line 10
    .line 11
    invoke-virtual {v3}, Landroidx/compose/ui/platform/b;->s()LF/k;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    invoke-virtual {v4, v0}, LF/k;->b(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    check-cast v4, Lw1/A;

    .line 20
    .line 21
    if-eqz v4, :cond_0

    .line 22
    .line 23
    iget-object v7, v4, Lw1/A;->a:Lw1/y;

    .line 24
    .line 25
    if-nez v7, :cond_1

    .line 26
    .line 27
    :cond_0
    :goto_0
    const/16 v18, 0x0

    .line 28
    .line 29
    goto/16 :goto_30

    .line 30
    .line 31
    :cond_1
    sget-object v4, Lw1/D;->n:Lw1/K;

    .line 32
    .line 33
    iget-object v6, v7, Lw1/y;->d:Lw1/q;

    .line 34
    .line 35
    invoke-static {v6, v4}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    sget-object v8, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 40
    .line 41
    invoke-static {v4, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    const/4 v14, 0x1

    .line 46
    iget-object v9, v3, Landroidx/compose/ui/platform/b;->g:Landroid/view/accessibility/AccessibilityManager;

    .line 47
    .line 48
    if-eqz v4, :cond_3

    .line 49
    .line 50
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 51
    .line 52
    const/16 v10, 0x22

    .line 53
    .line 54
    if-lt v4, v10, :cond_2

    .line 55
    .line 56
    invoke-static {v9}, Ly2/c;->a(Landroid/view/accessibility/AccessibilityManager;)Z

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    goto :goto_1

    .line 61
    :cond_2
    move v4, v14

    .line 62
    :goto_1
    if-nez v4, :cond_3

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_3
    const/high16 v4, 0x10000

    .line 66
    .line 67
    const/4 v11, 0x0

    .line 68
    const/16 v12, 0x40

    .line 69
    .line 70
    const/high16 v13, -0x80000000

    .line 71
    .line 72
    iget-object v15, v3, Landroidx/compose/ui/platform/b;->d:Landroidx/compose/ui/platform/a;

    .line 73
    .line 74
    if-eq v1, v12, :cond_66

    .line 75
    .line 76
    const/16 v9, 0x80

    .line 77
    .line 78
    if-eq v1, v9, :cond_64

    .line 79
    .line 80
    iget-object v4, v6, Lw1/q;->a:LF/K;

    .line 81
    .line 82
    const/16 v12, 0x200

    .line 83
    .line 84
    const/4 v13, 0x2

    .line 85
    const/16 v9, 0x100

    .line 86
    .line 87
    iget v10, v7, Lw1/y;->g:I

    .line 88
    .line 89
    if-eq v1, v9, :cond_44

    .line 90
    .line 91
    if-eq v1, v12, :cond_44

    .line 92
    .line 93
    const/16 v9, 0x4000

    .line 94
    .line 95
    if-eq v1, v9, :cond_43

    .line 96
    .line 97
    const/high16 v9, 0x20000

    .line 98
    .line 99
    if-eq v1, v9, :cond_3f

    .line 100
    .line 101
    invoke-static {v7}, Lp1/v;->a(Lw1/y;)Z

    .line 102
    .line 103
    .line 104
    move-result v9

    .line 105
    if-nez v9, :cond_4

    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_4
    if-eq v1, v14, :cond_3d

    .line 109
    .line 110
    if-eq v1, v13, :cond_3c

    .line 111
    .line 112
    const/4 v8, 0x0

    .line 113
    iget-object v9, v7, Lw1/y;->c:Lo1/E;

    .line 114
    .line 115
    sparse-switch v1, :sswitch_data_0

    .line 116
    .line 117
    .line 118
    packed-switch v1, :pswitch_data_0

    .line 119
    .line 120
    .line 121
    packed-switch v1, :pswitch_data_1

    .line 122
    .line 123
    .line 124
    iget-object v2, v3, Landroidx/compose/ui/platform/b;->U:LF/c0;

    .line 125
    .line 126
    invoke-virtual {v2, v0}, LF/c0;->e(I)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    check-cast v0, LF/c0;

    .line 131
    .line 132
    if-eqz v0, :cond_0

    .line 133
    .line 134
    invoke-virtual {v0, v1}, LF/c0;->e(I)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    check-cast v0, Ljava/lang/CharSequence;

    .line 139
    .line 140
    if-nez v0, :cond_5

    .line 141
    .line 142
    goto :goto_0

    .line 143
    :cond_5
    sget-object v1, Lw1/p;->x:Lw1/K;

    .line 144
    .line 145
    invoke-static {v6, v1}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    check-cast v1, Ljava/util/List;

    .line 150
    .line 151
    if-nez v1, :cond_6

    .line 152
    .line 153
    goto :goto_0

    .line 154
    :cond_6
    move-object v2, v1

    .line 155
    check-cast v2, Ljava/util/Collection;

    .line 156
    .line 157
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 158
    .line 159
    .line 160
    move-result v2

    .line 161
    const/4 v3, 0x0

    .line 162
    :goto_2
    if-ge v3, v2, :cond_0

    .line 163
    .line 164
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v4

    .line 168
    check-cast v4, Lw1/g;

    .line 169
    .line 170
    iget-object v6, v4, Lw1/g;->a:Ljava/lang/String;

    .line 171
    .line 172
    invoke-static {v6, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    move-result v6

    .line 176
    if-eqz v6, :cond_7

    .line 177
    .line 178
    iget-object v0, v4, Lw1/g;->b:Loi/a;

    .line 179
    .line 180
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    check-cast v0, Ljava/lang/Boolean;

    .line 185
    .line 186
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 187
    .line 188
    .line 189
    move-result v0

    .line 190
    return v0

    .line 191
    :cond_7
    add-int/lit8 v3, v3, 0x1

    .line 192
    .line 193
    goto :goto_2

    .line 194
    :pswitch_0
    sget-object v0, Lw1/p;->B:Lw1/K;

    .line 195
    .line 196
    invoke-static {v6, v0}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    check-cast v0, Lw1/a;

    .line 201
    .line 202
    if-eqz v0, :cond_0

    .line 203
    .line 204
    iget-object v0, v0, Lw1/a;->b:Lai/f;

    .line 205
    .line 206
    check-cast v0, Loi/a;

    .line 207
    .line 208
    if-eqz v0, :cond_0

    .line 209
    .line 210
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    check-cast v0, Ljava/lang/Boolean;

    .line 215
    .line 216
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 217
    .line 218
    .line 219
    move-result v0

    .line 220
    return v0

    .line 221
    :pswitch_1
    sget-object v0, Lw1/p;->z:Lw1/K;

    .line 222
    .line 223
    invoke-static {v6, v0}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    check-cast v0, Lw1/a;

    .line 228
    .line 229
    if-eqz v0, :cond_0

    .line 230
    .line 231
    iget-object v0, v0, Lw1/a;->b:Lai/f;

    .line 232
    .line 233
    check-cast v0, Loi/a;

    .line 234
    .line 235
    if-eqz v0, :cond_0

    .line 236
    .line 237
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    check-cast v0, Ljava/lang/Boolean;

    .line 242
    .line 243
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 244
    .line 245
    .line 246
    move-result v0

    .line 247
    return v0

    .line 248
    :pswitch_2
    sget-object v0, Lw1/p;->A:Lw1/K;

    .line 249
    .line 250
    invoke-static {v6, v0}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    move-result-object v0

    .line 254
    check-cast v0, Lw1/a;

    .line 255
    .line 256
    if-eqz v0, :cond_0

    .line 257
    .line 258
    iget-object v0, v0, Lw1/a;->b:Lai/f;

    .line 259
    .line 260
    check-cast v0, Loi/a;

    .line 261
    .line 262
    if-eqz v0, :cond_0

    .line 263
    .line 264
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object v0

    .line 268
    check-cast v0, Ljava/lang/Boolean;

    .line 269
    .line 270
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 271
    .line 272
    .line 273
    move-result v0

    .line 274
    return v0

    .line 275
    :pswitch_3
    sget-object v0, Lw1/p;->y:Lw1/K;

    .line 276
    .line 277
    invoke-static {v6, v0}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    move-result-object v0

    .line 281
    check-cast v0, Lw1/a;

    .line 282
    .line 283
    if-eqz v0, :cond_0

    .line 284
    .line 285
    iget-object v0, v0, Lw1/a;->b:Lai/f;

    .line 286
    .line 287
    check-cast v0, Loi/a;

    .line 288
    .line 289
    if-eqz v0, :cond_0

    .line 290
    .line 291
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 292
    .line 293
    .line 294
    move-result-object v0

    .line 295
    check-cast v0, Ljava/lang/Boolean;

    .line 296
    .line 297
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 298
    .line 299
    .line 300
    move-result v0

    .line 301
    return v0

    .line 302
    :sswitch_0
    sget-object v0, Lw1/p;->p:Lw1/K;

    .line 303
    .line 304
    invoke-static {v6, v0}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 305
    .line 306
    .line 307
    move-result-object v0

    .line 308
    check-cast v0, Lw1/a;

    .line 309
    .line 310
    if-eqz v0, :cond_0

    .line 311
    .line 312
    iget-object v0, v0, Lw1/a;->b:Lai/f;

    .line 313
    .line 314
    check-cast v0, Loi/a;

    .line 315
    .line 316
    if-eqz v0, :cond_0

    .line 317
    .line 318
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 319
    .line 320
    .line 321
    move-result-object v0

    .line 322
    check-cast v0, Ljava/lang/Boolean;

    .line 323
    .line 324
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 325
    .line 326
    .line 327
    move-result v0

    .line 328
    return v0

    .line 329
    :sswitch_1
    if-eqz v2, :cond_0

    .line 330
    .line 331
    const-string v0, "android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"

    .line 332
    .line 333
    invoke-virtual {v2, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 334
    .line 335
    .line 336
    move-result v1

    .line 337
    if-nez v1, :cond_8

    .line 338
    .line 339
    goto/16 :goto_0

    .line 340
    .line 341
    :cond_8
    sget-object v1, Lw1/p;->i:Lw1/K;

    .line 342
    .line 343
    invoke-static {v6, v1}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 344
    .line 345
    .line 346
    move-result-object v1

    .line 347
    check-cast v1, Lw1/a;

    .line 348
    .line 349
    if-eqz v1, :cond_0

    .line 350
    .line 351
    iget-object v1, v1, Lw1/a;->b:Lai/f;

    .line 352
    .line 353
    check-cast v1, Loi/l;

    .line 354
    .line 355
    if-eqz v1, :cond_0

    .line 356
    .line 357
    invoke-virtual {v2, v0}, Landroid/os/Bundle;->getFloat(Ljava/lang/String;)F

    .line 358
    .line 359
    .line 360
    move-result v0

    .line 361
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 362
    .line 363
    .line 364
    move-result-object v0

    .line 365
    invoke-interface {v1, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 366
    .line 367
    .line 368
    move-result-object v0

    .line 369
    check-cast v0, Ljava/lang/Boolean;

    .line 370
    .line 371
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 372
    .line 373
    .line 374
    move-result v0

    .line 375
    return v0

    .line 376
    :sswitch_2
    invoke-virtual {v7}, Lw1/y;->l()Lw1/y;

    .line 377
    .line 378
    .line 379
    move-result-object v0

    .line 380
    if-eqz v0, :cond_9

    .line 381
    .line 382
    iget-object v1, v0, Lw1/y;->d:Lw1/q;

    .line 383
    .line 384
    sget-object v2, Lw1/p;->d:Lw1/K;

    .line 385
    .line 386
    invoke-static {v1, v2}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 387
    .line 388
    .line 389
    move-result-object v1

    .line 390
    check-cast v1, Lw1/a;

    .line 391
    .line 392
    goto :goto_3

    .line 393
    :cond_9
    move-object v1, v11

    .line 394
    :goto_3
    if-eqz v0, :cond_b

    .line 395
    .line 396
    if-eqz v1, :cond_a

    .line 397
    .line 398
    goto :goto_4

    .line 399
    :cond_a
    invoke-virtual {v0}, Lw1/y;->l()Lw1/y;

    .line 400
    .line 401
    .line 402
    move-result-object v0

    .line 403
    if-eqz v0, :cond_9

    .line 404
    .line 405
    iget-object v1, v0, Lw1/y;->d:Lw1/q;

    .line 406
    .line 407
    sget-object v2, Lw1/p;->d:Lw1/K;

    .line 408
    .line 409
    invoke-static {v1, v2}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 410
    .line 411
    .line 412
    move-result-object v1

    .line 413
    check-cast v1, Lw1/a;

    .line 414
    .line 415
    goto :goto_3

    .line 416
    :cond_b
    :goto_4
    if-nez v0, :cond_c

    .line 417
    .line 418
    invoke-virtual {v7}, Lw1/y;->g()LU0/d;

    .line 419
    .line 420
    .line 421
    move-result-object v0

    .line 422
    new-instance v1, Landroid/graphics/Rect;

    .line 423
    .line 424
    iget v2, v0, LU0/d;->a:F

    .line 425
    .line 426
    float-to-double v2, v2

    .line 427
    invoke-static {v2, v3}, Ljava/lang/Math;->floor(D)D

    .line 428
    .line 429
    .line 430
    move-result-wide v2

    .line 431
    double-to-float v2, v2

    .line 432
    float-to-int v2, v2

    .line 433
    iget v3, v0, LU0/d;->b:F

    .line 434
    .line 435
    float-to-double v3, v3

    .line 436
    invoke-static {v3, v4}, Ljava/lang/Math;->floor(D)D

    .line 437
    .line 438
    .line 439
    move-result-wide v3

    .line 440
    double-to-float v3, v3

    .line 441
    float-to-int v3, v3

    .line 442
    iget v4, v0, LU0/d;->c:F

    .line 443
    .line 444
    float-to-double v4, v4

    .line 445
    invoke-static {v4, v5}, Ljava/lang/Math;->ceil(D)D

    .line 446
    .line 447
    .line 448
    move-result-wide v4

    .line 449
    double-to-float v4, v4

    .line 450
    invoke-static {v4}, Lqi/a;->b(F)I

    .line 451
    .line 452
    .line 453
    move-result v4

    .line 454
    iget v0, v0, LU0/d;->d:F

    .line 455
    .line 456
    float-to-double v5, v0

    .line 457
    invoke-static {v5, v6}, Ljava/lang/Math;->ceil(D)D

    .line 458
    .line 459
    .line 460
    move-result-wide v5

    .line 461
    double-to-float v0, v5

    .line 462
    invoke-static {v0}, Lqi/a;->b(F)I

    .line 463
    .line 464
    .line 465
    move-result v0

    .line 466
    invoke-direct {v1, v2, v3, v4, v0}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 467
    .line 468
    .line 469
    invoke-virtual {v15, v1}, Landroid/view/View;->requestRectangleOnScreen(Landroid/graphics/Rect;)Z

    .line 470
    .line 471
    .line 472
    move-result v0

    .line 473
    return v0

    .line 474
    :cond_c
    iget-object v2, v0, Lw1/y;->c:Lo1/E;

    .line 475
    .line 476
    iget-object v3, v2, Lo1/E;->i0:Lo1/b0;

    .line 477
    .line 478
    iget-object v3, v3, Lo1/b0;->c:Lo1/v;

    .line 479
    .line 480
    invoke-static {v3}, LGj/a;->f(Lm1/A;)LU0/d;

    .line 481
    .line 482
    .line 483
    move-result-object v3

    .line 484
    iget-object v2, v2, Lo1/E;->i0:Lo1/b0;

    .line 485
    .line 486
    iget-object v2, v2, Lo1/b0;->c:Lo1/v;

    .line 487
    .line 488
    invoke-virtual {v2}, Lo1/d0;->E()Lm1/A;

    .line 489
    .line 490
    .line 491
    move-result-object v2

    .line 492
    const-wide/16 v12, 0x0

    .line 493
    .line 494
    if-eqz v2, :cond_d

    .line 495
    .line 496
    check-cast v2, Lo1/d0;

    .line 497
    .line 498
    invoke-virtual {v2, v12, v13}, Lo1/d0;->I(J)J

    .line 499
    .line 500
    .line 501
    move-result-wide v15

    .line 502
    move-wide v5, v15

    .line 503
    goto :goto_5

    .line 504
    :cond_d
    move-wide v5, v12

    .line 505
    :goto_5
    invoke-virtual {v3, v5, v6}, LU0/d;->k(J)LU0/d;

    .line 506
    .line 507
    .line 508
    move-result-object v2

    .line 509
    invoke-virtual {v7}, Lw1/y;->d()Lo1/d0;

    .line 510
    .line 511
    .line 512
    move-result-object v3

    .line 513
    if-eqz v3, :cond_f

    .line 514
    .line 515
    invoke-virtual {v3}, Lo1/d0;->n1()LO0/i$c;

    .line 516
    .line 517
    .line 518
    move-result-object v4

    .line 519
    iget-boolean v4, v4, LO0/i$c;->H:Z

    .line 520
    .line 521
    if-eqz v4, :cond_e

    .line 522
    .line 523
    move-object v11, v3

    .line 524
    :cond_e
    if-eqz v11, :cond_f

    .line 525
    .line 526
    invoke-virtual {v11, v12, v13}, Lo1/d0;->I(J)J

    .line 527
    .line 528
    .line 529
    move-result-wide v3

    .line 530
    goto :goto_6

    .line 531
    :cond_f
    move-wide v3, v12

    .line 532
    :goto_6
    invoke-virtual {v7}, Lw1/y;->d()Lo1/d0;

    .line 533
    .line 534
    .line 535
    move-result-object v5

    .line 536
    if-eqz v5, :cond_10

    .line 537
    .line 538
    iget-wide v12, v5, Lm1/y0;->c:J

    .line 539
    .line 540
    :cond_10
    invoke-static {v12, v13}, LO1/m;->c(J)J

    .line 541
    .line 542
    .line 543
    move-result-wide v5

    .line 544
    invoke-static {v3, v4, v5, v6}, LL0/a;->e(JJ)LU0/d;

    .line 545
    .line 546
    .line 547
    move-result-object v3

    .line 548
    sget-object v4, Lw1/D;->u:Lw1/K;

    .line 549
    .line 550
    iget-object v0, v0, Lw1/y;->d:Lw1/q;

    .line 551
    .line 552
    invoke-static {v0, v4}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 553
    .line 554
    .line 555
    move-result-object v4

    .line 556
    check-cast v4, Lw1/n;

    .line 557
    .line 558
    sget-object v4, Lw1/D;->v:Lw1/K;

    .line 559
    .line 560
    invoke-static {v0, v4}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 561
    .line 562
    .line 563
    move-result-object v0

    .line 564
    check-cast v0, Lw1/n;

    .line 565
    .line 566
    iget v0, v3, LU0/d;->a:F

    .line 567
    .line 568
    iget v4, v2, LU0/d;->a:F

    .line 569
    .line 570
    sub-float/2addr v0, v4

    .line 571
    iget v4, v3, LU0/d;->c:F

    .line 572
    .line 573
    iget v5, v2, LU0/d;->c:F

    .line 574
    .line 575
    sub-float/2addr v4, v5

    .line 576
    invoke-static {v0}, Ljava/lang/Math;->signum(F)F

    .line 577
    .line 578
    .line 579
    move-result v5

    .line 580
    invoke-static {v4}, Ljava/lang/Math;->signum(F)F

    .line 581
    .line 582
    .line 583
    move-result v6

    .line 584
    cmpg-float v5, v5, v6

    .line 585
    .line 586
    if-nez v5, :cond_12

    .line 587
    .line 588
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 589
    .line 590
    .line 591
    move-result v5

    .line 592
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 593
    .line 594
    .line 595
    move-result v6

    .line 596
    cmpg-float v5, v5, v6

    .line 597
    .line 598
    if-gez v5, :cond_11

    .line 599
    .line 600
    goto :goto_7

    .line 601
    :cond_11
    move v0, v4

    .line 602
    goto :goto_7

    .line 603
    :cond_12
    move v0, v8

    .line 604
    :goto_7
    iget-object v4, v9, Lo1/E;->c0:LO1/n;

    .line 605
    .line 606
    sget-object v5, LO1/n;->Rtl:LO1/n;

    .line 607
    .line 608
    if-ne v4, v5, :cond_13

    .line 609
    .line 610
    move v4, v14

    .line 611
    goto :goto_8

    .line 612
    :cond_13
    const/4 v4, 0x0

    .line 613
    :goto_8
    if-eqz v4, :cond_14

    .line 614
    .line 615
    neg-float v0, v0

    .line 616
    :cond_14
    iget v4, v3, LU0/d;->b:F

    .line 617
    .line 618
    iget v5, v2, LU0/d;->b:F

    .line 619
    .line 620
    sub-float/2addr v4, v5

    .line 621
    iget v3, v3, LU0/d;->d:F

    .line 622
    .line 623
    iget v2, v2, LU0/d;->d:F

    .line 624
    .line 625
    sub-float/2addr v3, v2

    .line 626
    invoke-static {v4}, Ljava/lang/Math;->signum(F)F

    .line 627
    .line 628
    .line 629
    move-result v2

    .line 630
    invoke-static {v3}, Ljava/lang/Math;->signum(F)F

    .line 631
    .line 632
    .line 633
    move-result v5

    .line 634
    cmpg-float v2, v2, v5

    .line 635
    .line 636
    if-nez v2, :cond_16

    .line 637
    .line 638
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 639
    .line 640
    .line 641
    move-result v2

    .line 642
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 643
    .line 644
    .line 645
    move-result v5

    .line 646
    cmpg-float v2, v2, v5

    .line 647
    .line 648
    if-gez v2, :cond_15

    .line 649
    .line 650
    move v8, v4

    .line 651
    goto :goto_9

    .line 652
    :cond_15
    move v8, v3

    .line 653
    :cond_16
    :goto_9
    if-eqz v1, :cond_0

    .line 654
    .line 655
    iget-object v1, v1, Lw1/a;->b:Lai/f;

    .line 656
    .line 657
    check-cast v1, Loi/p;

    .line 658
    .line 659
    if-eqz v1, :cond_0

    .line 660
    .line 661
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 662
    .line 663
    .line 664
    move-result-object v0

    .line 665
    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 666
    .line 667
    .line 668
    move-result-object v2

    .line 669
    invoke-interface {v1, v0, v2}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 670
    .line 671
    .line 672
    move-result-object v0

    .line 673
    check-cast v0, Ljava/lang/Boolean;

    .line 674
    .line 675
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 676
    .line 677
    .line 678
    move-result v0

    .line 679
    if-ne v0, v14, :cond_0

    .line 680
    .line 681
    return v14

    .line 682
    :sswitch_3
    if-eqz v2, :cond_17

    .line 683
    .line 684
    const-string v0, "ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE"

    .line 685
    .line 686
    invoke-virtual {v2, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 687
    .line 688
    .line 689
    move-result-object v11

    .line 690
    :cond_17
    sget-object v0, Lw1/p;->k:Lw1/K;

    .line 691
    .line 692
    invoke-static {v6, v0}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 693
    .line 694
    .line 695
    move-result-object v0

    .line 696
    check-cast v0, Lw1/a;

    .line 697
    .line 698
    if-eqz v0, :cond_0

    .line 699
    .line 700
    iget-object v0, v0, Lw1/a;->b:Lai/f;

    .line 701
    .line 702
    check-cast v0, Loi/l;

    .line 703
    .line 704
    if-eqz v0, :cond_0

    .line 705
    .line 706
    new-instance v1, Lz1/c;

    .line 707
    .line 708
    if-nez v11, :cond_18

    .line 709
    .line 710
    const-string v11, ""

    .line 711
    .line 712
    :cond_18
    invoke-direct {v1, v11}, Lz1/c;-><init>(Ljava/lang/String;)V

    .line 713
    .line 714
    .line 715
    invoke-interface {v0, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 716
    .line 717
    .line 718
    move-result-object v0

    .line 719
    check-cast v0, Ljava/lang/Boolean;

    .line 720
    .line 721
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 722
    .line 723
    .line 724
    move-result v0

    .line 725
    return v0

    .line 726
    :sswitch_4
    sget-object v0, Lw1/p;->v:Lw1/K;

    .line 727
    .line 728
    invoke-static {v6, v0}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 729
    .line 730
    .line 731
    move-result-object v0

    .line 732
    check-cast v0, Lw1/a;

    .line 733
    .line 734
    if-eqz v0, :cond_0

    .line 735
    .line 736
    iget-object v0, v0, Lw1/a;->b:Lai/f;

    .line 737
    .line 738
    check-cast v0, Loi/a;

    .line 739
    .line 740
    if-eqz v0, :cond_0

    .line 741
    .line 742
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 743
    .line 744
    .line 745
    move-result-object v0

    .line 746
    check-cast v0, Ljava/lang/Boolean;

    .line 747
    .line 748
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 749
    .line 750
    .line 751
    move-result v0

    .line 752
    return v0

    .line 753
    :sswitch_5
    sget-object v0, Lw1/p;->u:Lw1/K;

    .line 754
    .line 755
    invoke-static {v6, v0}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 756
    .line 757
    .line 758
    move-result-object v0

    .line 759
    check-cast v0, Lw1/a;

    .line 760
    .line 761
    if-eqz v0, :cond_0

    .line 762
    .line 763
    iget-object v0, v0, Lw1/a;->b:Lai/f;

    .line 764
    .line 765
    check-cast v0, Loi/a;

    .line 766
    .line 767
    if-eqz v0, :cond_0

    .line 768
    .line 769
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 770
    .line 771
    .line 772
    move-result-object v0

    .line 773
    check-cast v0, Ljava/lang/Boolean;

    .line 774
    .line 775
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 776
    .line 777
    .line 778
    move-result v0

    .line 779
    return v0

    .line 780
    :sswitch_6
    sget-object v0, Lw1/p;->t:Lw1/K;

    .line 781
    .line 782
    invoke-static {v6, v0}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 783
    .line 784
    .line 785
    move-result-object v0

    .line 786
    check-cast v0, Lw1/a;

    .line 787
    .line 788
    if-eqz v0, :cond_0

    .line 789
    .line 790
    iget-object v0, v0, Lw1/a;->b:Lai/f;

    .line 791
    .line 792
    check-cast v0, Loi/a;

    .line 793
    .line 794
    if-eqz v0, :cond_0

    .line 795
    .line 796
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 797
    .line 798
    .line 799
    move-result-object v0

    .line 800
    check-cast v0, Ljava/lang/Boolean;

    .line 801
    .line 802
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 803
    .line 804
    .line 805
    move-result v0

    .line 806
    return v0

    .line 807
    :sswitch_7
    sget-object v0, Lw1/p;->r:Lw1/K;

    .line 808
    .line 809
    invoke-static {v6, v0}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 810
    .line 811
    .line 812
    move-result-object v0

    .line 813
    check-cast v0, Lw1/a;

    .line 814
    .line 815
    if-eqz v0, :cond_0

    .line 816
    .line 817
    iget-object v0, v0, Lw1/a;->b:Lai/f;

    .line 818
    .line 819
    check-cast v0, Loi/a;

    .line 820
    .line 821
    if-eqz v0, :cond_0

    .line 822
    .line 823
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 824
    .line 825
    .line 826
    move-result-object v0

    .line 827
    check-cast v0, Ljava/lang/Boolean;

    .line 828
    .line 829
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 830
    .line 831
    .line 832
    move-result v0

    .line 833
    return v0

    .line 834
    :sswitch_8
    sget-object v0, Lw1/p;->s:Lw1/K;

    .line 835
    .line 836
    invoke-static {v6, v0}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 837
    .line 838
    .line 839
    move-result-object v0

    .line 840
    check-cast v0, Lw1/a;

    .line 841
    .line 842
    if-eqz v0, :cond_0

    .line 843
    .line 844
    iget-object v0, v0, Lw1/a;->b:Lai/f;

    .line 845
    .line 846
    check-cast v0, Loi/a;

    .line 847
    .line 848
    if-eqz v0, :cond_0

    .line 849
    .line 850
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 851
    .line 852
    .line 853
    move-result-object v0

    .line 854
    check-cast v0, Ljava/lang/Boolean;

    .line 855
    .line 856
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 857
    .line 858
    .line 859
    move-result v0

    .line 860
    return v0

    .line 861
    :pswitch_4
    :sswitch_9
    const/16 v0, 0x1000

    .line 862
    .line 863
    if-ne v1, v0, :cond_19

    .line 864
    .line 865
    move v0, v14

    .line 866
    goto :goto_a

    .line 867
    :cond_19
    const/4 v0, 0x0

    .line 868
    :goto_a
    const/16 v2, 0x2000

    .line 869
    .line 870
    if-ne v1, v2, :cond_1a

    .line 871
    .line 872
    move v2, v14

    .line 873
    goto :goto_b

    .line 874
    :cond_1a
    const/4 v2, 0x0

    .line 875
    :goto_b
    const v3, 0x1020039

    .line 876
    .line 877
    .line 878
    if-ne v1, v3, :cond_1b

    .line 879
    .line 880
    move v3, v14

    .line 881
    goto :goto_c

    .line 882
    :cond_1b
    const/4 v3, 0x0

    .line 883
    :goto_c
    const v5, 0x102003b

    .line 884
    .line 885
    .line 886
    if-ne v1, v5, :cond_1c

    .line 887
    .line 888
    move v5, v14

    .line 889
    goto :goto_d

    .line 890
    :cond_1c
    const/4 v5, 0x0

    .line 891
    :goto_d
    const v7, 0x1020038

    .line 892
    .line 893
    .line 894
    if-ne v1, v7, :cond_1d

    .line 895
    .line 896
    move v7, v14

    .line 897
    goto :goto_e

    .line 898
    :cond_1d
    const/4 v7, 0x0

    .line 899
    :goto_e
    const v10, 0x102003a

    .line 900
    .line 901
    .line 902
    if-ne v1, v10, :cond_1e

    .line 903
    .line 904
    move v1, v14

    .line 905
    goto :goto_f

    .line 906
    :cond_1e
    const/4 v1, 0x0

    .line 907
    :goto_f
    if-nez v3, :cond_20

    .line 908
    .line 909
    if-nez v5, :cond_20

    .line 910
    .line 911
    if-nez v0, :cond_20

    .line 912
    .line 913
    if-eqz v2, :cond_1f

    .line 914
    .line 915
    goto :goto_10

    .line 916
    :cond_1f
    const/4 v10, 0x0

    .line 917
    goto :goto_11

    .line 918
    :cond_20
    :goto_10
    move v10, v14

    .line 919
    :goto_11
    if-nez v7, :cond_22

    .line 920
    .line 921
    if-nez v1, :cond_22

    .line 922
    .line 923
    if-nez v0, :cond_22

    .line 924
    .line 925
    if-eqz v2, :cond_21

    .line 926
    .line 927
    goto :goto_12

    .line 928
    :cond_21
    const/4 v1, 0x0

    .line 929
    goto :goto_13

    .line 930
    :cond_22
    :goto_12
    move v1, v14

    .line 931
    :goto_13
    if-nez v0, :cond_23

    .line 932
    .line 933
    if-eqz v2, :cond_28

    .line 934
    .line 935
    :cond_23
    sget-object v0, Lw1/D;->c:Lw1/K;

    .line 936
    .line 937
    invoke-static {v6, v0}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 938
    .line 939
    .line 940
    move-result-object v0

    .line 941
    check-cast v0, Lw1/k;

    .line 942
    .line 943
    sget-object v12, Lw1/p;->i:Lw1/K;

    .line 944
    .line 945
    invoke-static {v6, v12}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 946
    .line 947
    .line 948
    move-result-object v12

    .line 949
    check-cast v12, Lw1/a;

    .line 950
    .line 951
    if-eqz v0, :cond_28

    .line 952
    .line 953
    if-eqz v12, :cond_28

    .line 954
    .line 955
    iget-object v1, v0, Lw1/k;->b:Lui/a;

    .line 956
    .line 957
    iget v3, v1, Lui/a;->b:F

    .line 958
    .line 959
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 960
    .line 961
    .line 962
    move-result-object v3

    .line 963
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 964
    .line 965
    .line 966
    move-result v3

    .line 967
    iget v4, v1, Lui/a;->a:F

    .line 968
    .line 969
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 970
    .line 971
    .line 972
    move-result-object v5

    .line 973
    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    .line 974
    .line 975
    .line 976
    move-result v5

    .line 977
    cmpg-float v6, v3, v5

    .line 978
    .line 979
    if-gez v6, :cond_24

    .line 980
    .line 981
    move v3, v5

    .line 982
    :cond_24
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 983
    .line 984
    .line 985
    move-result-object v4

    .line 986
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 987
    .line 988
    .line 989
    move-result v4

    .line 990
    iget v1, v1, Lui/a;->b:F

    .line 991
    .line 992
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 993
    .line 994
    .line 995
    move-result-object v1

    .line 996
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 997
    .line 998
    .line 999
    move-result v1

    .line 1000
    cmpl-float v5, v4, v1

    .line 1001
    .line 1002
    if-lez v5, :cond_25

    .line 1003
    .line 1004
    move v4, v1

    .line 1005
    :cond_25
    iget v1, v0, Lw1/k;->c:I

    .line 1006
    .line 1007
    if-lez v1, :cond_26

    .line 1008
    .line 1009
    sub-float/2addr v3, v4

    .line 1010
    add-int/2addr v1, v14

    .line 1011
    :goto_14
    int-to-float v1, v1

    .line 1012
    div-float/2addr v3, v1

    .line 1013
    goto :goto_15

    .line 1014
    :cond_26
    sub-float/2addr v3, v4

    .line 1015
    const/16 v1, 0x14

    .line 1016
    .line 1017
    goto :goto_14

    .line 1018
    :goto_15
    if-eqz v2, :cond_27

    .line 1019
    .line 1020
    neg-float v3, v3

    .line 1021
    :cond_27
    iget-object v1, v12, Lw1/a;->b:Lai/f;

    .line 1022
    .line 1023
    check-cast v1, Loi/l;

    .line 1024
    .line 1025
    if-eqz v1, :cond_0

    .line 1026
    .line 1027
    iget v0, v0, Lw1/k;->a:F

    .line 1028
    .line 1029
    add-float/2addr v0, v3

    .line 1030
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1031
    .line 1032
    .line 1033
    move-result-object v0

    .line 1034
    invoke-interface {v1, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1035
    .line 1036
    .line 1037
    move-result-object v0

    .line 1038
    check-cast v0, Ljava/lang/Boolean;

    .line 1039
    .line 1040
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1041
    .line 1042
    .line 1043
    move-result v0

    .line 1044
    return v0

    .line 1045
    :cond_28
    iget-object v0, v9, Lo1/E;->i0:Lo1/b0;

    .line 1046
    .line 1047
    iget-object v0, v0, Lo1/b0;->c:Lo1/v;

    .line 1048
    .line 1049
    invoke-static {v0}, LGj/a;->f(Lm1/A;)LU0/d;

    .line 1050
    .line 1051
    .line 1052
    move-result-object v0

    .line 1053
    invoke-virtual {v0}, LU0/d;->e()J

    .line 1054
    .line 1055
    .line 1056
    move-result-wide v12

    .line 1057
    new-instance v0, Ljava/util/ArrayList;

    .line 1058
    .line 1059
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 1060
    .line 1061
    .line 1062
    sget-object v15, Lw1/p;->C:Lw1/K;

    .line 1063
    .line 1064
    invoke-static {v6, v15}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 1065
    .line 1066
    .line 1067
    move-result-object v15

    .line 1068
    check-cast v15, Lw1/a;

    .line 1069
    .line 1070
    if-eqz v15, :cond_29

    .line 1071
    .line 1072
    iget-object v15, v15, Lw1/a;->b:Lai/f;

    .line 1073
    .line 1074
    check-cast v15, Loi/l;

    .line 1075
    .line 1076
    if-eqz v15, :cond_29

    .line 1077
    .line 1078
    invoke-interface {v15, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1079
    .line 1080
    .line 1081
    move-result-object v15

    .line 1082
    check-cast v15, Ljava/lang/Boolean;

    .line 1083
    .line 1084
    invoke-virtual {v15}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1085
    .line 1086
    .line 1087
    move-result v15

    .line 1088
    if-eqz v15, :cond_29

    .line 1089
    .line 1090
    const/4 v15, 0x0

    .line 1091
    invoke-virtual {v0, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1092
    .line 1093
    .line 1094
    move-result-object v0

    .line 1095
    move-object v11, v0

    .line 1096
    check-cast v11, Ljava/lang/Float;

    .line 1097
    .line 1098
    :cond_29
    sget-object v0, Lw1/p;->d:Lw1/K;

    .line 1099
    .line 1100
    invoke-static {v6, v0}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 1101
    .line 1102
    .line 1103
    move-result-object v0

    .line 1104
    check-cast v0, Lw1/a;

    .line 1105
    .line 1106
    if-nez v0, :cond_2a

    .line 1107
    .line 1108
    goto/16 :goto_0

    .line 1109
    .line 1110
    :cond_2a
    sget-object v15, Lw1/D;->u:Lw1/K;

    .line 1111
    .line 1112
    invoke-static {v6, v15}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 1113
    .line 1114
    .line 1115
    move-result-object v15

    .line 1116
    check-cast v15, Lw1/n;

    .line 1117
    .line 1118
    iget-object v0, v0, Lw1/a;->b:Lai/f;

    .line 1119
    .line 1120
    if-eqz v15, :cond_34

    .line 1121
    .line 1122
    if-eqz v10, :cond_34

    .line 1123
    .line 1124
    if-eqz v11, :cond_2b

    .line 1125
    .line 1126
    invoke-virtual {v11}, Ljava/lang/Float;->floatValue()F

    .line 1127
    .line 1128
    .line 1129
    move-result v10

    .line 1130
    move-object/from16 p0, v15

    .line 1131
    .line 1132
    goto :goto_16

    .line 1133
    :cond_2b
    const/16 v10, 0x20

    .line 1134
    .line 1135
    move-object/from16 p0, v15

    .line 1136
    .line 1137
    shr-long v14, v12, v10

    .line 1138
    .line 1139
    long-to-int v10, v14

    .line 1140
    invoke-static {v10}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 1141
    .line 1142
    .line 1143
    move-result v10

    .line 1144
    :goto_16
    if-nez v3, :cond_2c

    .line 1145
    .line 1146
    if-eqz v2, :cond_2d

    .line 1147
    .line 1148
    :cond_2c
    neg-float v10, v10

    .line 1149
    :cond_2d
    iget-object v9, v9, Lo1/E;->c0:LO1/n;

    .line 1150
    .line 1151
    sget-object v14, LO1/n;->Rtl:LO1/n;

    .line 1152
    .line 1153
    if-ne v9, v14, :cond_2e

    .line 1154
    .line 1155
    const/4 v14, 0x1

    .line 1156
    goto :goto_17

    .line 1157
    :cond_2e
    const/4 v14, 0x0

    .line 1158
    :goto_17
    if-eqz v14, :cond_30

    .line 1159
    .line 1160
    if-nez v3, :cond_2f

    .line 1161
    .line 1162
    if-eqz v5, :cond_30

    .line 1163
    .line 1164
    :cond_2f
    neg-float v10, v10

    .line 1165
    :cond_30
    move-object/from16 v15, p0

    .line 1166
    .line 1167
    invoke-static {v15, v10}, Landroidx/compose/ui/platform/b;->x(Lw1/n;F)Z

    .line 1168
    .line 1169
    .line 1170
    move-result v3

    .line 1171
    if-eqz v3, :cond_34

    .line 1172
    .line 1173
    sget-object v1, Lw1/p;->z:Lw1/K;

    .line 1174
    .line 1175
    invoke-virtual {v4, v1}, LF/V;->b(Ljava/lang/Object;)Z

    .line 1176
    .line 1177
    .line 1178
    move-result v2

    .line 1179
    if-nez v2, :cond_32

    .line 1180
    .line 1181
    sget-object v2, Lw1/p;->B:Lw1/K;

    .line 1182
    .line 1183
    invoke-virtual {v4, v2}, LF/V;->b(Ljava/lang/Object;)Z

    .line 1184
    .line 1185
    .line 1186
    move-result v2

    .line 1187
    if-eqz v2, :cond_31

    .line 1188
    .line 1189
    goto :goto_18

    .line 1190
    :cond_31
    check-cast v0, Loi/p;

    .line 1191
    .line 1192
    if-eqz v0, :cond_0

    .line 1193
    .line 1194
    invoke-static {v10}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1195
    .line 1196
    .line 1197
    move-result-object v1

    .line 1198
    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1199
    .line 1200
    .line 1201
    move-result-object v2

    .line 1202
    invoke-interface {v0, v1, v2}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1203
    .line 1204
    .line 1205
    move-result-object v0

    .line 1206
    check-cast v0, Ljava/lang/Boolean;

    .line 1207
    .line 1208
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1209
    .line 1210
    .line 1211
    move-result v0

    .line 1212
    return v0

    .line 1213
    :cond_32
    :goto_18
    cmpl-float v0, v10, v8

    .line 1214
    .line 1215
    if-lez v0, :cond_33

    .line 1216
    .line 1217
    sget-object v0, Lw1/p;->B:Lw1/K;

    .line 1218
    .line 1219
    invoke-static {v6, v0}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 1220
    .line 1221
    .line 1222
    move-result-object v0

    .line 1223
    check-cast v0, Lw1/a;

    .line 1224
    .line 1225
    goto :goto_19

    .line 1226
    :cond_33
    invoke-static {v6, v1}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 1227
    .line 1228
    .line 1229
    move-result-object v0

    .line 1230
    check-cast v0, Lw1/a;

    .line 1231
    .line 1232
    :goto_19
    if-eqz v0, :cond_0

    .line 1233
    .line 1234
    iget-object v0, v0, Lw1/a;->b:Lai/f;

    .line 1235
    .line 1236
    check-cast v0, Loi/a;

    .line 1237
    .line 1238
    if-eqz v0, :cond_0

    .line 1239
    .line 1240
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 1241
    .line 1242
    .line 1243
    move-result-object v0

    .line 1244
    check-cast v0, Ljava/lang/Boolean;

    .line 1245
    .line 1246
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1247
    .line 1248
    .line 1249
    move-result v0

    .line 1250
    return v0

    .line 1251
    :cond_34
    sget-object v3, Lw1/D;->v:Lw1/K;

    .line 1252
    .line 1253
    invoke-static {v6, v3}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 1254
    .line 1255
    .line 1256
    move-result-object v3

    .line 1257
    check-cast v3, Lw1/n;

    .line 1258
    .line 1259
    if-eqz v3, :cond_0

    .line 1260
    .line 1261
    if-eqz v1, :cond_0

    .line 1262
    .line 1263
    if-eqz v11, :cond_35

    .line 1264
    .line 1265
    invoke-virtual {v11}, Ljava/lang/Float;->floatValue()F

    .line 1266
    .line 1267
    .line 1268
    move-result v1

    .line 1269
    goto :goto_1a

    .line 1270
    :cond_35
    const-wide v9, 0xffffffffL

    .line 1271
    .line 1272
    .line 1273
    .line 1274
    .line 1275
    and-long/2addr v9, v12

    .line 1276
    long-to-int v1, v9

    .line 1277
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 1278
    .line 1279
    .line 1280
    move-result v1

    .line 1281
    :goto_1a
    if-nez v7, :cond_36

    .line 1282
    .line 1283
    if-eqz v2, :cond_37

    .line 1284
    .line 1285
    :cond_36
    neg-float v1, v1

    .line 1286
    :cond_37
    invoke-static {v3, v1}, Landroidx/compose/ui/platform/b;->x(Lw1/n;F)Z

    .line 1287
    .line 1288
    .line 1289
    move-result v2

    .line 1290
    if-eqz v2, :cond_0

    .line 1291
    .line 1292
    sget-object v2, Lw1/p;->y:Lw1/K;

    .line 1293
    .line 1294
    invoke-virtual {v4, v2}, LF/V;->b(Ljava/lang/Object;)Z

    .line 1295
    .line 1296
    .line 1297
    move-result v3

    .line 1298
    if-nez v3, :cond_39

    .line 1299
    .line 1300
    sget-object v3, Lw1/p;->A:Lw1/K;

    .line 1301
    .line 1302
    invoke-virtual {v4, v3}, LF/V;->b(Ljava/lang/Object;)Z

    .line 1303
    .line 1304
    .line 1305
    move-result v3

    .line 1306
    if-eqz v3, :cond_38

    .line 1307
    .line 1308
    goto :goto_1b

    .line 1309
    :cond_38
    check-cast v0, Loi/p;

    .line 1310
    .line 1311
    if-eqz v0, :cond_0

    .line 1312
    .line 1313
    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1314
    .line 1315
    .line 1316
    move-result-object v2

    .line 1317
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 1318
    .line 1319
    .line 1320
    move-result-object v1

    .line 1321
    invoke-interface {v0, v2, v1}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1322
    .line 1323
    .line 1324
    move-result-object v0

    .line 1325
    check-cast v0, Ljava/lang/Boolean;

    .line 1326
    .line 1327
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1328
    .line 1329
    .line 1330
    move-result v0

    .line 1331
    return v0

    .line 1332
    :cond_39
    :goto_1b
    cmpl-float v0, v1, v8

    .line 1333
    .line 1334
    if-lez v0, :cond_3a

    .line 1335
    .line 1336
    sget-object v0, Lw1/p;->A:Lw1/K;

    .line 1337
    .line 1338
    invoke-static {v6, v0}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 1339
    .line 1340
    .line 1341
    move-result-object v0

    .line 1342
    check-cast v0, Lw1/a;

    .line 1343
    .line 1344
    goto :goto_1c

    .line 1345
    :cond_3a
    invoke-static {v6, v2}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 1346
    .line 1347
    .line 1348
    move-result-object v0

    .line 1349
    check-cast v0, Lw1/a;

    .line 1350
    .line 1351
    :goto_1c
    if-eqz v0, :cond_0

    .line 1352
    .line 1353
    iget-object v0, v0, Lw1/a;->b:Lai/f;

    .line 1354
    .line 1355
    check-cast v0, Loi/a;

    .line 1356
    .line 1357
    if-eqz v0, :cond_0

    .line 1358
    .line 1359
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 1360
    .line 1361
    .line 1362
    move-result-object v0

    .line 1363
    check-cast v0, Ljava/lang/Boolean;

    .line 1364
    .line 1365
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1366
    .line 1367
    .line 1368
    move-result v0

    .line 1369
    return v0

    .line 1370
    :sswitch_a
    sget-object v0, Lw1/p;->c:Lw1/K;

    .line 1371
    .line 1372
    invoke-static {v6, v0}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 1373
    .line 1374
    .line 1375
    move-result-object v0

    .line 1376
    check-cast v0, Lw1/a;

    .line 1377
    .line 1378
    if-eqz v0, :cond_0

    .line 1379
    .line 1380
    iget-object v0, v0, Lw1/a;->b:Lai/f;

    .line 1381
    .line 1382
    check-cast v0, Loi/a;

    .line 1383
    .line 1384
    if-eqz v0, :cond_0

    .line 1385
    .line 1386
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 1387
    .line 1388
    .line 1389
    move-result-object v0

    .line 1390
    check-cast v0, Ljava/lang/Boolean;

    .line 1391
    .line 1392
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1393
    .line 1394
    .line 1395
    move-result v0

    .line 1396
    return v0

    .line 1397
    :sswitch_b
    sget-object v1, Lw1/p;->b:Lw1/K;

    .line 1398
    .line 1399
    invoke-static {v6, v1}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 1400
    .line 1401
    .line 1402
    move-result-object v1

    .line 1403
    check-cast v1, Lw1/a;

    .line 1404
    .line 1405
    if-eqz v1, :cond_3b

    .line 1406
    .line 1407
    iget-object v1, v1, Lw1/a;->b:Lai/f;

    .line 1408
    .line 1409
    check-cast v1, Loi/a;

    .line 1410
    .line 1411
    if-eqz v1, :cond_3b

    .line 1412
    .line 1413
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 1414
    .line 1415
    .line 1416
    move-result-object v1

    .line 1417
    check-cast v1, Ljava/lang/Boolean;

    .line 1418
    .line 1419
    :goto_1d
    const/4 v2, 0x1

    .line 1420
    const/16 v4, 0xc

    .line 1421
    .line 1422
    goto :goto_1e

    .line 1423
    :cond_3b
    move-object v1, v11

    .line 1424
    goto :goto_1d

    .line 1425
    :goto_1e
    invoke-static {v3, v0, v2, v11, v4}, Landroidx/compose/ui/platform/b;->E(Landroidx/compose/ui/platform/b;IILjava/lang/Integer;I)V

    .line 1426
    .line 1427
    .line 1428
    if-eqz v1, :cond_0

    .line 1429
    .line 1430
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1431
    .line 1432
    .line 1433
    move-result v0

    .line 1434
    return v0

    .line 1435
    :cond_3c
    move v2, v14

    .line 1436
    sget-object v0, Lw1/D;->k:Lw1/K;

    .line 1437
    .line 1438
    invoke-static {v6, v0}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 1439
    .line 1440
    .line 1441
    move-result-object v0

    .line 1442
    invoke-static {v0, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1443
    .line 1444
    .line 1445
    move-result v0

    .line 1446
    if-eqz v0, :cond_0

    .line 1447
    .line 1448
    invoke-virtual {v15}, Landroidx/compose/ui/platform/a;->getFocusOwner()LT0/r;

    .line 1449
    .line 1450
    .line 1451
    move-result-object v0

    .line 1452
    const/16 v1, 0x8

    .line 1453
    .line 1454
    const/4 v15, 0x0

    .line 1455
    invoke-interface {v0, v1, v15, v2}, LT0/r;->r(IZZ)Z

    .line 1456
    .line 1457
    .line 1458
    return v2

    .line 1459
    :cond_3d
    invoke-virtual {v15}, Landroid/view/View;->isInTouchMode()Z

    .line 1460
    .line 1461
    .line 1462
    move-result v0

    .line 1463
    if-eqz v0, :cond_3e

    .line 1464
    .line 1465
    invoke-virtual {v15}, Landroid/view/View;->requestFocusFromTouch()Z

    .line 1466
    .line 1467
    .line 1468
    :cond_3e
    sget-object v0, Lw1/p;->w:Lw1/K;

    .line 1469
    .line 1470
    invoke-static {v6, v0}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 1471
    .line 1472
    .line 1473
    move-result-object v0

    .line 1474
    check-cast v0, Lw1/a;

    .line 1475
    .line 1476
    if-eqz v0, :cond_0

    .line 1477
    .line 1478
    iget-object v0, v0, Lw1/a;->b:Lai/f;

    .line 1479
    .line 1480
    check-cast v0, Loi/a;

    .line 1481
    .line 1482
    if-eqz v0, :cond_0

    .line 1483
    .line 1484
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 1485
    .line 1486
    .line 1487
    move-result-object v0

    .line 1488
    check-cast v0, Ljava/lang/Boolean;

    .line 1489
    .line 1490
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1491
    .line 1492
    .line 1493
    move-result v0

    .line 1494
    return v0

    .line 1495
    :cond_3f
    if-eqz v2, :cond_40

    .line 1496
    .line 1497
    const-string v0, "ACTION_ARGUMENT_SELECTION_START_INT"

    .line 1498
    .line 1499
    const/4 v1, -0x1

    .line 1500
    invoke-virtual {v2, v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 1501
    .line 1502
    .line 1503
    move-result v17

    .line 1504
    move/from16 v0, v17

    .line 1505
    .line 1506
    goto :goto_1f

    .line 1507
    :cond_40
    const/4 v1, -0x1

    .line 1508
    move v0, v1

    .line 1509
    :goto_1f
    if-eqz v2, :cond_41

    .line 1510
    .line 1511
    const-string v4, "ACTION_ARGUMENT_SELECTION_END_INT"

    .line 1512
    .line 1513
    invoke-virtual {v2, v4, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 1514
    .line 1515
    .line 1516
    move-result v1

    .line 1517
    :goto_20
    const/4 v15, 0x0

    .line 1518
    goto :goto_21

    .line 1519
    :cond_41
    const/4 v1, -0x1

    .line 1520
    goto :goto_20

    .line 1521
    :goto_21
    invoke-virtual {v3, v7, v0, v1, v15}, Landroidx/compose/ui/platform/b;->K(Lw1/y;IIZ)Z

    .line 1522
    .line 1523
    .line 1524
    move-result v0

    .line 1525
    if-eqz v0, :cond_42

    .line 1526
    .line 1527
    invoke-virtual {v3, v10}, Landroidx/compose/ui/platform/b;->A(I)I

    .line 1528
    .line 1529
    .line 1530
    move-result v1

    .line 1531
    const/16 v4, 0xc

    .line 1532
    .line 1533
    invoke-static {v3, v1, v15, v11, v4}, Landroidx/compose/ui/platform/b;->E(Landroidx/compose/ui/platform/b;IILjava/lang/Integer;I)V

    .line 1534
    .line 1535
    .line 1536
    :cond_42
    return v0

    .line 1537
    :cond_43
    sget-object v0, Lw1/p;->q:Lw1/K;

    .line 1538
    .line 1539
    invoke-static {v6, v0}, Lw1/r;->a(Lw1/q;Lw1/K;)Ljava/lang/Object;

    .line 1540
    .line 1541
    .line 1542
    move-result-object v0

    .line 1543
    check-cast v0, Lw1/a;

    .line 1544
    .line 1545
    if-eqz v0, :cond_0

    .line 1546
    .line 1547
    iget-object v0, v0, Lw1/a;->b:Lai/f;

    .line 1548
    .line 1549
    check-cast v0, Loi/a;

    .line 1550
    .line 1551
    if-eqz v0, :cond_0

    .line 1552
    .line 1553
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 1554
    .line 1555
    .line 1556
    move-result-object v0

    .line 1557
    check-cast v0, Ljava/lang/Boolean;

    .line 1558
    .line 1559
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1560
    .line 1561
    .line 1562
    move-result v0

    .line 1563
    return v0

    .line 1564
    :cond_44
    if-eqz v2, :cond_0

    .line 1565
    .line 1566
    const-string v0, "ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT"

    .line 1567
    .line 1568
    invoke-virtual {v2, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 1569
    .line 1570
    .line 1571
    move-result v0

    .line 1572
    const-string v5, "ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN"

    .line 1573
    .line 1574
    invoke-virtual {v2, v5}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 1575
    .line 1576
    .line 1577
    move-result v2

    .line 1578
    if-ne v1, v9, :cond_45

    .line 1579
    .line 1580
    const/4 v1, 0x1

    .line 1581
    goto :goto_22

    .line 1582
    :cond_45
    const/4 v1, 0x0

    .line 1583
    :goto_22
    iget-object v5, v3, Landroidx/compose/ui/platform/b;->X:Ljava/lang/Integer;

    .line 1584
    .line 1585
    if-nez v5, :cond_46

    .line 1586
    .line 1587
    :goto_23
    const/4 v5, -0x1

    .line 1588
    goto :goto_24

    .line 1589
    :cond_46
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 1590
    .line 1591
    .line 1592
    move-result v5

    .line 1593
    if-eq v10, v5, :cond_47

    .line 1594
    .line 1595
    goto :goto_23

    .line 1596
    :goto_24
    iput v5, v3, Landroidx/compose/ui/platform/b;->W:I

    .line 1597
    .line 1598
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1599
    .line 1600
    .line 1601
    move-result-object v5

    .line 1602
    iput-object v5, v3, Landroidx/compose/ui/platform/b;->X:Ljava/lang/Integer;

    .line 1603
    .line 1604
    :cond_47
    invoke-static {v7}, Landroidx/compose/ui/platform/b;->t(Lw1/y;)Ljava/lang/String;

    .line 1605
    .line 1606
    .line 1607
    move-result-object v5

    .line 1608
    if-eqz v5, :cond_0

    .line 1609
    .line 1610
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 1611
    .line 1612
    .line 1613
    move-result v8

    .line 1614
    if-nez v8, :cond_48

    .line 1615
    .line 1616
    goto/16 :goto_0

    .line 1617
    .line 1618
    :cond_48
    invoke-static {v7}, Landroidx/compose/ui/platform/b;->t(Lw1/y;)Ljava/lang/String;

    .line 1619
    .line 1620
    .line 1621
    move-result-object v8

    .line 1622
    if-eqz v8, :cond_58

    .line 1623
    .line 1624
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 1625
    .line 1626
    .line 1627
    move-result v10

    .line 1628
    if-nez v10, :cond_49

    .line 1629
    .line 1630
    goto/16 :goto_25

    .line 1631
    .line 1632
    :cond_49
    const/4 v10, 0x1

    .line 1633
    if-eq v0, v10, :cond_55

    .line 1634
    .line 1635
    if-eq v0, v13, :cond_52

    .line 1636
    .line 1637
    const/4 v10, 0x4

    .line 1638
    if-eq v0, v10, :cond_4c

    .line 1639
    .line 1640
    const/16 v13, 0x8

    .line 1641
    .line 1642
    if-eq v0, v13, :cond_4a

    .line 1643
    .line 1644
    const/16 v13, 0x10

    .line 1645
    .line 1646
    if-eq v0, v13, :cond_4c

    .line 1647
    .line 1648
    goto/16 :goto_25

    .line 1649
    .line 1650
    :cond_4a
    sget-object v6, Lp1/e;->c:Lp1/e;

    .line 1651
    .line 1652
    if-nez v6, :cond_4b

    .line 1653
    .line 1654
    new-instance v6, Lp1/e;

    .line 1655
    .line 1656
    const/4 v10, 0x4

    .line 1657
    invoke-direct {v6, v10}, LAj/C;-><init>(I)V

    .line 1658
    .line 1659
    .line 1660
    sput-object v6, Lp1/e;->c:Lp1/e;

    .line 1661
    .line 1662
    :cond_4b
    sget-object v11, Lp1/e;->c:Lp1/e;

    .line 1663
    .line 1664
    const-string v6, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.ParagraphTextSegmentIterator"

    .line 1665
    .line 1666
    invoke-static {v11, v6}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1667
    .line 1668
    .line 1669
    iput-object v8, v11, LAj/C;->a:Ljava/lang/Object;

    .line 1670
    .line 1671
    goto/16 :goto_25

    .line 1672
    .line 1673
    :cond_4c
    sget-object v13, Lw1/p;->a:Lw1/K;

    .line 1674
    .line 1675
    invoke-virtual {v4, v13}, LF/V;->b(Ljava/lang/Object;)Z

    .line 1676
    .line 1677
    .line 1678
    move-result v13

    .line 1679
    if-nez v13, :cond_4d

    .line 1680
    .line 1681
    goto/16 :goto_25

    .line 1682
    .line 1683
    :cond_4d
    invoke-static {v6}, Lp1/Y0;->b(Lw1/q;)Lz1/Q;

    .line 1684
    .line 1685
    .line 1686
    move-result-object v6

    .line 1687
    if-nez v6, :cond_4e

    .line 1688
    .line 1689
    goto/16 :goto_25

    .line 1690
    .line 1691
    :cond_4e
    if-ne v0, v10, :cond_50

    .line 1692
    .line 1693
    sget-object v10, Lp1/c;->d:Lp1/c;

    .line 1694
    .line 1695
    if-nez v10, :cond_4f

    .line 1696
    .line 1697
    new-instance v10, Lp1/c;

    .line 1698
    .line 1699
    const/4 v11, 0x4

    .line 1700
    invoke-direct {v10, v11}, LAj/C;-><init>(I)V

    .line 1701
    .line 1702
    .line 1703
    sput-object v10, Lp1/c;->d:Lp1/c;

    .line 1704
    .line 1705
    :cond_4f
    sget-object v11, Lp1/c;->d:Lp1/c;

    .line 1706
    .line 1707
    const-string v10, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator"

    .line 1708
    .line 1709
    invoke-static {v11, v10}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1710
    .line 1711
    .line 1712
    iput-object v8, v11, LAj/C;->a:Ljava/lang/Object;

    .line 1713
    .line 1714
    iput-object v6, v11, Lp1/c;->c:Lz1/Q;

    .line 1715
    .line 1716
    goto/16 :goto_25

    .line 1717
    .line 1718
    :cond_50
    sget-object v10, Lp1/d;->e:Lp1/d;

    .line 1719
    .line 1720
    if-nez v10, :cond_51

    .line 1721
    .line 1722
    new-instance v10, Lp1/d;

    .line 1723
    .line 1724
    const/4 v11, 0x4

    .line 1725
    invoke-direct {v10, v11}, LAj/C;-><init>(I)V

    .line 1726
    .line 1727
    .line 1728
    new-instance v11, Landroid/graphics/Rect;

    .line 1729
    .line 1730
    invoke-direct {v11}, Landroid/graphics/Rect;-><init>()V

    .line 1731
    .line 1732
    .line 1733
    sput-object v10, Lp1/d;->e:Lp1/d;

    .line 1734
    .line 1735
    :cond_51
    sget-object v11, Lp1/d;->e:Lp1/d;

    .line 1736
    .line 1737
    const-string v10, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator"

    .line 1738
    .line 1739
    invoke-static {v11, v10}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1740
    .line 1741
    .line 1742
    iput-object v8, v11, LAj/C;->a:Ljava/lang/Object;

    .line 1743
    .line 1744
    iput-object v6, v11, Lp1/d;->c:Lz1/Q;

    .line 1745
    .line 1746
    iput-object v7, v11, Lp1/d;->d:Lw1/y;

    .line 1747
    .line 1748
    goto :goto_25

    .line 1749
    :cond_52
    invoke-virtual {v15}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 1750
    .line 1751
    .line 1752
    move-result-object v6

    .line 1753
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 1754
    .line 1755
    .line 1756
    move-result-object v6

    .line 1757
    invoke-virtual {v6}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 1758
    .line 1759
    .line 1760
    move-result-object v6

    .line 1761
    iget-object v6, v6, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 1762
    .line 1763
    sget-object v10, Lp1/f;->d:Lp1/f;

    .line 1764
    .line 1765
    if-nez v10, :cond_53

    .line 1766
    .line 1767
    new-instance v10, Lp1/f;

    .line 1768
    .line 1769
    const/4 v11, 0x4

    .line 1770
    invoke-direct {v10, v11}, LAj/C;-><init>(I)V

    .line 1771
    .line 1772
    .line 1773
    invoke-static {v6}, Ljava/text/BreakIterator;->getWordInstance(Ljava/util/Locale;)Ljava/text/BreakIterator;

    .line 1774
    .line 1775
    .line 1776
    move-result-object v6

    .line 1777
    iput-object v6, v10, Lp1/f;->c:Ljava/text/BreakIterator;

    .line 1778
    .line 1779
    sput-object v10, Lp1/f;->d:Lp1/f;

    .line 1780
    .line 1781
    :cond_53
    sget-object v11, Lp1/f;->d:Lp1/f;

    .line 1782
    .line 1783
    const-string v6, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.WordTextSegmentIterator"

    .line 1784
    .line 1785
    invoke-static {v11, v6}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1786
    .line 1787
    .line 1788
    iput-object v8, v11, LAj/C;->a:Ljava/lang/Object;

    .line 1789
    .line 1790
    iget-object v6, v11, Lp1/f;->c:Ljava/text/BreakIterator;

    .line 1791
    .line 1792
    if-eqz v6, :cond_54

    .line 1793
    .line 1794
    invoke-virtual {v6, v8}, Ljava/text/BreakIterator;->setText(Ljava/lang/String;)V

    .line 1795
    .line 1796
    .line 1797
    goto :goto_25

    .line 1798
    :cond_54
    const-string v0, "impl"

    .line 1799
    .line 1800
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1801
    .line 1802
    .line 1803
    const/4 v0, 0x0

    .line 1804
    throw v0

    .line 1805
    :cond_55
    invoke-virtual {v15}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 1806
    .line 1807
    .line 1808
    move-result-object v6

    .line 1809
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 1810
    .line 1811
    .line 1812
    move-result-object v6

    .line 1813
    invoke-virtual {v6}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 1814
    .line 1815
    .line 1816
    move-result-object v6

    .line 1817
    iget-object v6, v6, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 1818
    .line 1819
    sget-object v10, Lp1/b;->d:Lp1/b;

    .line 1820
    .line 1821
    if-nez v10, :cond_56

    .line 1822
    .line 1823
    new-instance v10, Lp1/b;

    .line 1824
    .line 1825
    const/4 v11, 0x4

    .line 1826
    invoke-direct {v10, v11}, LAj/C;-><init>(I)V

    .line 1827
    .line 1828
    .line 1829
    invoke-static {v6}, Ljava/text/BreakIterator;->getCharacterInstance(Ljava/util/Locale;)Ljava/text/BreakIterator;

    .line 1830
    .line 1831
    .line 1832
    move-result-object v6

    .line 1833
    iput-object v6, v10, Lp1/b;->c:Ljava/text/BreakIterator;

    .line 1834
    .line 1835
    sput-object v10, Lp1/b;->d:Lp1/b;

    .line 1836
    .line 1837
    :cond_56
    sget-object v11, Lp1/b;->d:Lp1/b;

    .line 1838
    .line 1839
    const-string v6, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.CharacterTextSegmentIterator"

    .line 1840
    .line 1841
    invoke-static {v11, v6}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1842
    .line 1843
    .line 1844
    iput-object v8, v11, LAj/C;->a:Ljava/lang/Object;

    .line 1845
    .line 1846
    iget-object v6, v11, Lp1/b;->c:Ljava/text/BreakIterator;

    .line 1847
    .line 1848
    if-eqz v6, :cond_57

    .line 1849
    .line 1850
    invoke-virtual {v6, v8}, Ljava/text/BreakIterator;->setText(Ljava/lang/String;)V

    .line 1851
    .line 1852
    .line 1853
    goto :goto_25

    .line 1854
    :cond_57
    const-string v0, "impl"

    .line 1855
    .line 1856
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1857
    .line 1858
    .line 1859
    const/4 v0, 0x0

    .line 1860
    throw v0

    .line 1861
    :cond_58
    :goto_25
    if-nez v11, :cond_59

    .line 1862
    .line 1863
    goto/16 :goto_0

    .line 1864
    .line 1865
    :cond_59
    invoke-virtual {v3, v7}, Landroidx/compose/ui/platform/b;->q(Lw1/y;)I

    .line 1866
    .line 1867
    .line 1868
    move-result v6

    .line 1869
    const/4 v8, -0x1

    .line 1870
    if-ne v6, v8, :cond_5b

    .line 1871
    .line 1872
    if-eqz v1, :cond_5a

    .line 1873
    .line 1874
    const/4 v5, 0x0

    .line 1875
    goto :goto_26

    .line 1876
    :cond_5a
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 1877
    .line 1878
    .line 1879
    move-result v5

    .line 1880
    :goto_26
    move v6, v5

    .line 1881
    :cond_5b
    if-eqz v1, :cond_5c

    .line 1882
    .line 1883
    invoke-virtual {v11, v6}, LAj/C;->e(I)[I

    .line 1884
    .line 1885
    .line 1886
    move-result-object v5

    .line 1887
    goto :goto_27

    .line 1888
    :cond_5c
    invoke-virtual {v11, v6}, LAj/C;->h(I)[I

    .line 1889
    .line 1890
    .line 1891
    move-result-object v5

    .line 1892
    :goto_27
    if-nez v5, :cond_5d

    .line 1893
    .line 1894
    goto/16 :goto_0

    .line 1895
    .line 1896
    :cond_5d
    const/16 v18, 0x0

    .line 1897
    .line 1898
    aget v10, v5, v18

    .line 1899
    .line 1900
    const/16 v19, 0x1

    .line 1901
    .line 1902
    aget v11, v5, v19

    .line 1903
    .line 1904
    if-eqz v2, :cond_61

    .line 1905
    .line 1906
    sget-object v2, Lw1/D;->a:Lw1/K;

    .line 1907
    .line 1908
    invoke-virtual {v4, v2}, LF/V;->b(Ljava/lang/Object;)Z

    .line 1909
    .line 1910
    .line 1911
    move-result v2

    .line 1912
    if-nez v2, :cond_61

    .line 1913
    .line 1914
    sget-object v2, Lw1/D;->F:Lw1/K;

    .line 1915
    .line 1916
    invoke-virtual {v4, v2}, LF/V;->b(Ljava/lang/Object;)Z

    .line 1917
    .line 1918
    .line 1919
    move-result v2

    .line 1920
    if-eqz v2, :cond_61

    .line 1921
    .line 1922
    invoke-virtual {v3, v7}, Landroidx/compose/ui/platform/b;->r(Lw1/y;)I

    .line 1923
    .line 1924
    .line 1925
    move-result v2

    .line 1926
    const/4 v5, -0x1

    .line 1927
    if-ne v2, v5, :cond_5f

    .line 1928
    .line 1929
    if-eqz v1, :cond_5e

    .line 1930
    .line 1931
    move v2, v10

    .line 1932
    goto :goto_28

    .line 1933
    :cond_5e
    move v2, v11

    .line 1934
    :cond_5f
    :goto_28
    if-eqz v1, :cond_60

    .line 1935
    .line 1936
    move v4, v11

    .line 1937
    goto :goto_2a

    .line 1938
    :cond_60
    move v4, v10

    .line 1939
    goto :goto_2a

    .line 1940
    :cond_61
    if-eqz v1, :cond_62

    .line 1941
    .line 1942
    move v2, v11

    .line 1943
    goto :goto_29

    .line 1944
    :cond_62
    move v2, v10

    .line 1945
    :goto_29
    move v4, v2

    .line 1946
    :goto_2a
    if-eqz v1, :cond_63

    .line 1947
    .line 1948
    move v8, v9

    .line 1949
    goto :goto_2b

    .line 1950
    :cond_63
    move v8, v12

    .line 1951
    :goto_2b
    new-instance v6, Landroidx/compose/ui/platform/b$d;

    .line 1952
    .line 1953
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 1954
    .line 1955
    .line 1956
    move-result-wide v12

    .line 1957
    move v9, v0

    .line 1958
    invoke-direct/range {v6 .. v13}, Landroidx/compose/ui/platform/b$d;-><init>(Lw1/y;IIIIJ)V

    .line 1959
    .line 1960
    .line 1961
    iput-object v6, v3, Landroidx/compose/ui/platform/b;->b0:Landroidx/compose/ui/platform/b$d;

    .line 1962
    .line 1963
    const/4 v10, 0x1

    .line 1964
    invoke-virtual {v3, v7, v2, v4, v10}, Landroidx/compose/ui/platform/b;->K(Lw1/y;IIZ)Z

    .line 1965
    .line 1966
    .line 1967
    return v10

    .line 1968
    :cond_64
    iget v1, v3, Landroidx/compose/ui/platform/b;->x:I

    .line 1969
    .line 1970
    if-ne v1, v0, :cond_65

    .line 1971
    .line 1972
    const/4 v1, 0x1

    .line 1973
    goto :goto_2c

    .line 1974
    :cond_65
    const/4 v1, 0x0

    .line 1975
    :goto_2c
    if-eqz v1, :cond_0

    .line 1976
    .line 1977
    iput v13, v3, Landroidx/compose/ui/platform/b;->x:I

    .line 1978
    .line 1979
    iput-object v11, v3, Landroidx/compose/ui/platform/b;->H:Ly2/j;

    .line 1980
    .line 1981
    invoke-virtual {v15}, Landroid/view/View;->invalidate()V

    .line 1982
    .line 1983
    .line 1984
    const/16 v1, 0xc

    .line 1985
    .line 1986
    invoke-static {v3, v0, v4, v11, v1}, Landroidx/compose/ui/platform/b;->E(Landroidx/compose/ui/platform/b;IILjava/lang/Integer;I)V

    .line 1987
    .line 1988
    .line 1989
    :goto_2d
    const/16 v19, 0x1

    .line 1990
    .line 1991
    return v19

    .line 1992
    :cond_66
    invoke-virtual {v9}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 1993
    .line 1994
    .line 1995
    move-result v1

    .line 1996
    if-eqz v1, :cond_67

    .line 1997
    .line 1998
    invoke-virtual {v9}, Landroid/view/accessibility/AccessibilityManager;->isTouchExplorationEnabled()Z

    .line 1999
    .line 2000
    .line 2001
    move-result v1

    .line 2002
    if-eqz v1, :cond_67

    .line 2003
    .line 2004
    const/4 v1, 0x1

    .line 2005
    goto :goto_2e

    .line 2006
    :cond_67
    const/4 v1, 0x0

    .line 2007
    :goto_2e
    if-nez v1, :cond_68

    .line 2008
    .line 2009
    goto/16 :goto_0

    .line 2010
    .line 2011
    :cond_68
    iget v1, v3, Landroidx/compose/ui/platform/b;->x:I

    .line 2012
    .line 2013
    if-ne v1, v0, :cond_69

    .line 2014
    .line 2015
    const/4 v2, 0x1

    .line 2016
    goto :goto_2f

    .line 2017
    :cond_69
    const/4 v2, 0x0

    .line 2018
    :goto_2f
    if-nez v2, :cond_0

    .line 2019
    .line 2020
    const/16 v2, 0xc

    .line 2021
    .line 2022
    if-eq v1, v13, :cond_6a

    .line 2023
    .line 2024
    invoke-static {v3, v1, v4, v11, v2}, Landroidx/compose/ui/platform/b;->E(Landroidx/compose/ui/platform/b;IILjava/lang/Integer;I)V

    .line 2025
    .line 2026
    .line 2027
    :cond_6a
    iput v0, v3, Landroidx/compose/ui/platform/b;->x:I

    .line 2028
    .line 2029
    invoke-virtual {v15}, Landroid/view/View;->invalidate()V

    .line 2030
    .line 2031
    .line 2032
    const v1, 0x8000

    .line 2033
    .line 2034
    .line 2035
    invoke-static {v3, v0, v1, v11, v2}, Landroidx/compose/ui/platform/b;->E(Landroidx/compose/ui/platform/b;IILjava/lang/Integer;I)V

    .line 2036
    .line 2037
    .line 2038
    goto :goto_2d

    .line 2039
    :goto_30
    return v18

    .line 2040
    nop

    .line 2041
    :sswitch_data_0
    .sparse-switch
        0x10 -> :sswitch_b
        0x20 -> :sswitch_a
        0x1000 -> :sswitch_9
        0x2000 -> :sswitch_9
        0x8000 -> :sswitch_8
        0x10000 -> :sswitch_7
        0x40000 -> :sswitch_6
        0x80000 -> :sswitch_5
        0x100000 -> :sswitch_4
        0x200000 -> :sswitch_3
        0x1020036 -> :sswitch_2
        0x102003d -> :sswitch_1
        0x1020054 -> :sswitch_0
    .end sparse-switch

    .line 2042
    .line 2043
    .line 2044
    .line 2045
    .line 2046
    .line 2047
    .line 2048
    .line 2049
    .line 2050
    .line 2051
    .line 2052
    .line 2053
    .line 2054
    .line 2055
    .line 2056
    .line 2057
    .line 2058
    .line 2059
    .line 2060
    .line 2061
    .line 2062
    .line 2063
    .line 2064
    .line 2065
    .line 2066
    .line 2067
    .line 2068
    .line 2069
    .line 2070
    .line 2071
    .line 2072
    .line 2073
    .line 2074
    .line 2075
    .line 2076
    .line 2077
    .line 2078
    .line 2079
    .line 2080
    .line 2081
    .line 2082
    .line 2083
    .line 2084
    .line 2085
    .line 2086
    .line 2087
    .line 2088
    .line 2089
    .line 2090
    .line 2091
    .line 2092
    .line 2093
    .line 2094
    .line 2095
    :pswitch_data_0
    .packed-switch 0x1020038
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
    .end packed-switch

    .line 2096
    .line 2097
    .line 2098
    .line 2099
    .line 2100
    .line 2101
    .line 2102
    .line 2103
    .line 2104
    .line 2105
    .line 2106
    .line 2107
    :pswitch_data_1
    .packed-switch 0x1020046
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
