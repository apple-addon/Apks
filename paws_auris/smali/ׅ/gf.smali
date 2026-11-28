.class public Lׅ/gf;
.super Lׅ/i1;
.source "_"


# instance fields
.field public final synthetic A:I

.field public final х:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/gf;->A:I

    iput-object p2, p0, Lׅ/gf;->х:Ljava/lang/Object;

    invoke-direct {p0}, Lׅ/i1;-><init>()V

    return-void
.end method

.method public constructor <init>(Lcom/google/android/material/textfield/TextInputLayout;)V
    .locals 1

    const/4 v0, 0x6

    iput v0, p0, Lׅ/gf;->A:I

    .line 2
    invoke-direct {p0}, Lׅ/i1;-><init>()V

    .line 3
    iput-object p1, p0, Lׅ/gf;->х:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public A(Landroid/view/View;Lׅ/n1;)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    iget v3, v0, Lׅ/gf;->A:I

    .line 8
    .line 9
    const/high16 v4, 0x100000

    .line 10
    .line 11
    const/4 v5, -0x1

    .line 12
    const/4 v6, 0x0

    .line 13
    const/4 v7, 0x1

    .line 14
    iget-object v8, v0, Lׅ/gf;->х:Ljava/lang/Object;

    .line 15
    .line 16
    iget-object v9, v0, Lׅ/i1;->В:Landroid/view/View$AccessibilityDelegate;

    .line 17
    .line 18
    packed-switch v3, :pswitch_data_0

    .line 19
    .line 20
    .line 21
    iget-object v3, v2, Lׅ/n1;->В:Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 22
    .line 23
    invoke-virtual {v9, v1, v3}, Landroid/view/View$AccessibilityDelegate;->onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 24
    .line 25
    .line 26
    const-string v1, "androidx.viewpager.widget.ViewPager"

    .line 27
    .line 28
    invoke-virtual {v3, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClassName(Ljava/lang/CharSequence;)V

    .line 29
    .line 30
    .line 31
    check-cast v8, Landroidx/viewpager/widget/ViewPager;

    .line 32
    .line 33
    iget-object v1, v8, Landroidx/viewpager/widget/ViewPager;->K:Lׅ/h80;

    .line 34
    .line 35
    if-eqz v1, :cond_0

    .line 36
    .line 37
    invoke-virtual {v1}, Lׅ/h80;->А()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-le v1, v7, :cond_0

    .line 42
    .line 43
    const/4 v6, 0x1

    .line 44
    :cond_0
    invoke-virtual {v3, v6}, Landroid/view/accessibility/AccessibilityNodeInfo;->setScrollable(Z)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v8, v7}, Landroidx/viewpager/widget/ViewPager;->canScrollHorizontally(I)Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-eqz v1, :cond_1

    .line 52
    .line 53
    const/16 v1, 0x1000

    .line 54
    .line 55
    invoke-virtual {v2, v1}, Lׅ/n1;->В(I)V

    .line 56
    .line 57
    .line 58
    :cond_1
    invoke-virtual {v8, v5}, Landroidx/viewpager/widget/ViewPager;->canScrollHorizontally(I)Z

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    if-eqz v1, :cond_2

    .line 63
    .line 64
    const/16 v1, 0x2000

    .line 65
    .line 66
    invoke-virtual {v2, v1}, Lׅ/n1;->В(I)V

    .line 67
    .line 68
    .line 69
    :cond_2
    return-void

    .line 70
    :pswitch_0
    iget-object v3, v2, Lׅ/n1;->В:Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 71
    .line 72
    invoke-virtual {v9, v1, v3}, Landroid/view/View$AccessibilityDelegate;->onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 73
    .line 74
    .line 75
    check-cast v8, Lcom/google/android/material/textfield/TextInputLayout;

    .line 76
    .line 77
    iget-object v1, v8, Lcom/google/android/material/textfield/TextInputLayout;->K:Landroid/widget/EditText;

    .line 78
    .line 79
    const/4 v4, 0x0

    .line 80
    if-eqz v1, :cond_3

    .line 81
    .line 82
    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 83
    .line 84
    .line 85
    move-result-object v9

    .line 86
    goto :goto_0

    .line 87
    :cond_3
    move-object v9, v4

    .line 88
    :goto_0
    invoke-virtual {v8}, Lcom/google/android/material/textfield/TextInputLayout;->x()Ljava/lang/CharSequence;

    .line 89
    .line 90
    .line 91
    move-result-object v10

    .line 92
    invoke-virtual {v8}, Lcom/google/android/material/textfield/TextInputLayout;->X()Ljava/lang/CharSequence;

    .line 93
    .line 94
    .line 95
    move-result-object v11

    .line 96
    iget-boolean v12, v8, Lcom/google/android/material/textfield/TextInputLayout;->c:Z

    .line 97
    .line 98
    if-eqz v12, :cond_4

    .line 99
    .line 100
    iget-object v12, v8, Lcom/google/android/material/textfield/TextInputLayout;->С:Ljava/lang/CharSequence;

    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_4
    move-object v12, v4

    .line 104
    :goto_1
    iget v13, v8, Lcom/google/android/material/textfield/TextInputLayout;->О:I

    .line 105
    .line 106
    iget-boolean v14, v8, Lcom/google/android/material/textfield/TextInputLayout;->p:Z

    .line 107
    .line 108
    if-eqz v14, :cond_5

    .line 109
    .line 110
    iget-boolean v14, v8, Lcom/google/android/material/textfield/TextInputLayout;->O:Z

    .line 111
    .line 112
    if-eqz v14, :cond_5

    .line 113
    .line 114
    iget-object v14, v8, Lcom/google/android/material/textfield/TextInputLayout;->о:Lׅ/g8;

    .line 115
    .line 116
    if-eqz v14, :cond_5

    .line 117
    .line 118
    invoke-virtual {v14}, Landroid/view/View;->getContentDescription()Ljava/lang/CharSequence;

    .line 119
    .line 120
    .line 121
    move-result-object v4

    .line 122
    :cond_5
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 123
    .line 124
    .line 125
    move-result v14

    .line 126
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 127
    .line 128
    .line 129
    move-result v15

    .line 130
    iget-boolean v8, v8, Lcom/google/android/material/textfield/TextInputLayout;->w0:Z

    .line 131
    .line 132
    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 133
    .line 134
    .line 135
    move-result v16

    .line 136
    if-eqz v16, :cond_6

    .line 137
    .line 138
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 139
    .line 140
    .line 141
    move-result v17

    .line 142
    if-nez v17, :cond_7

    .line 143
    .line 144
    :cond_6
    const/4 v6, 0x1

    .line 145
    :cond_7
    if-nez v15, :cond_8

    .line 146
    .line 147
    invoke-interface {v10}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v7

    .line 151
    goto :goto_2

    .line 152
    :cond_8
    const-string v7, ""

    .line 153
    .line 154
    :goto_2
    const-string v10, ", "

    .line 155
    .line 156
    if-nez v14, :cond_9

    .line 157
    .line 158
    invoke-virtual {v2, v9}, Lׅ/n1;->H(Ljava/lang/CharSequence;)V

    .line 159
    .line 160
    .line 161
    goto :goto_3

    .line 162
    :cond_9
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 163
    .line 164
    .line 165
    move-result v15

    .line 166
    if-nez v15, :cond_a

    .line 167
    .line 168
    invoke-virtual {v2, v7}, Lׅ/n1;->H(Ljava/lang/CharSequence;)V

    .line 169
    .line 170
    .line 171
    if-nez v8, :cond_b

    .line 172
    .line 173
    if-eqz v12, :cond_b

    .line 174
    .line 175
    new-instance v8, Ljava/lang/StringBuilder;

    .line 176
    .line 177
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 178
    .line 179
    .line 180
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    invoke-virtual {v8, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v8

    .line 193
    invoke-virtual {v2, v8}, Lׅ/n1;->H(Ljava/lang/CharSequence;)V

    .line 194
    .line 195
    .line 196
    goto :goto_3

    .line 197
    :cond_a
    if-eqz v12, :cond_b

    .line 198
    .line 199
    invoke-virtual {v2, v12}, Lׅ/n1;->H(Ljava/lang/CharSequence;)V

    .line 200
    .line 201
    .line 202
    :cond_b
    :goto_3
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 203
    .line 204
    .line 205
    move-result v8

    .line 206
    if-nez v8, :cond_e

    .line 207
    .line 208
    sget v8, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 209
    .line 210
    const/16 v12, 0x1a

    .line 211
    .line 212
    if-lt v8, v12, :cond_c

    .line 213
    .line 214
    invoke-virtual {v2, v7}, Lׅ/n1;->у(Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    goto :goto_4

    .line 218
    :cond_c
    if-nez v14, :cond_d

    .line 219
    .line 220
    new-instance v8, Ljava/lang/StringBuilder;

    .line 221
    .line 222
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 223
    .line 224
    .line 225
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 226
    .line 227
    .line 228
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 229
    .line 230
    .line 231
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 232
    .line 233
    .line 234
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v7

    .line 238
    :cond_d
    invoke-virtual {v2, v7}, Lׅ/n1;->H(Ljava/lang/CharSequence;)V

    .line 239
    .line 240
    .line 241
    :goto_4
    invoke-virtual {v2, v14}, Lׅ/n1;->Н(Z)V

    .line 242
    .line 243
    .line 244
    :cond_e
    if-eqz v9, :cond_f

    .line 245
    .line 246
    invoke-interface {v9}, Ljava/lang/CharSequence;->length()I

    .line 247
    .line 248
    .line 249
    move-result v2

    .line 250
    if-ne v2, v13, :cond_f

    .line 251
    .line 252
    move v5, v13

    .line 253
    :cond_f
    invoke-virtual {v3, v5}, Landroid/view/accessibility/AccessibilityNodeInfo;->setMaxTextLength(I)V

    .line 254
    .line 255
    .line 256
    if-eqz v6, :cond_11

    .line 257
    .line 258
    if-nez v16, :cond_10

    .line 259
    .line 260
    goto :goto_5

    .line 261
    :cond_10
    move-object v11, v4

    .line 262
    :goto_5
    invoke-virtual {v3, v11}, Landroid/view/accessibility/AccessibilityNodeInfo;->setError(Ljava/lang/CharSequence;)V

    .line 263
    .line 264
    .line 265
    :cond_11
    if-eqz v1, :cond_12

    .line 266
    .line 267
    const v2, 0x7f0d080b

    .line 268
    .line 269
    .line 270
    invoke-virtual {v1, v2}, Landroid/view/View;->setLabelFor(I)V

    .line 271
    .line 272
    .line 273
    :cond_12
    return-void

    .line 274
    :pswitch_1
    iget-object v2, v2, Lׅ/n1;->В:Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 275
    .line 276
    invoke-virtual {v9, v1, v2}, Landroid/view/View$AccessibilityDelegate;->onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 277
    .line 278
    .line 279
    check-cast v8, Lcom/google/android/material/internal/NavigationMenuItemView;

    .line 280
    .line 281
    iget-boolean v1, v8, Lcom/google/android/material/internal/NavigationMenuItemView;->f:Z

    .line 282
    .line 283
    invoke-virtual {v2, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setCheckable(Z)V

    .line 284
    .line 285
    .line 286
    return-void

    .line 287
    :pswitch_2
    iget-object v3, v2, Lׅ/n1;->В:Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 288
    .line 289
    invoke-virtual {v9, v1, v3}, Landroid/view/View$AccessibilityDelegate;->onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 290
    .line 291
    .line 292
    check-cast v8, Lcom/google/android/material/datepicker/H;

    .line 293
    .line 294
    iget-object v1, v8, Lcom/google/android/material/datepicker/H;->G1:Landroid/view/View;

    .line 295
    .line 296
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 297
    .line 298
    .line 299
    move-result v1

    .line 300
    if-nez v1, :cond_13

    .line 301
    .line 302
    const v1, 0x7f0803db

    .line 303
    .line 304
    .line 305
    invoke-virtual {v8, v1}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v1

    .line 309
    goto :goto_6

    .line 310
    :cond_13
    const v1, 0x7f0803d8

    .line 311
    .line 312
    .line 313
    invoke-virtual {v8, v1}, Landroidx/fragment/app/B;->getString(I)Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object v1

    .line 317
    :goto_6
    invoke-virtual {v2, v1}, Lׅ/n1;->у(Ljava/lang/String;)V

    .line 318
    .line 319
    .line 320
    return-void

    .line 321
    :pswitch_3
    iget-object v2, v2, Lׅ/n1;->В:Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 322
    .line 323
    invoke-virtual {v9, v1, v2}, Landroid/view/View$AccessibilityDelegate;->onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 324
    .line 325
    .line 326
    check-cast v8, Lcom/google/android/material/button/MaterialButtonToggleGroup;

    .line 327
    .line 328
    sget v3, Lcom/google/android/material/button/MaterialButtonToggleGroup;->О:I

    .line 329
    .line 330
    instance-of v3, v1, Lcom/google/android/material/button/MaterialButton;

    .line 331
    .line 332
    if-nez v3, :cond_15

    .line 333
    .line 334
    :cond_14
    const/4 v11, -0x1

    .line 335
    goto :goto_8

    .line 336
    :cond_15
    const/4 v3, 0x0

    .line 337
    :goto_7
    invoke-virtual {v8}, Landroid/view/ViewGroup;->getChildCount()I

    .line 338
    .line 339
    .line 340
    move-result v4

    .line 341
    if-ge v6, v4, :cond_14

    .line 342
    .line 343
    invoke-virtual {v8, v6}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 344
    .line 345
    .line 346
    move-result-object v4

    .line 347
    if-ne v4, v1, :cond_16

    .line 348
    .line 349
    move v11, v3

    .line 350
    goto :goto_8

    .line 351
    :cond_16
    invoke-virtual {v8, v6}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 352
    .line 353
    .line 354
    move-result-object v4

    .line 355
    instance-of v4, v4, Lcom/google/android/material/button/MaterialButton;

    .line 356
    .line 357
    if-eqz v4, :cond_17

    .line 358
    .line 359
    invoke-virtual {v8, v6}, Lcom/google/android/material/button/MaterialButtonToggleGroup;->А(I)Z

    .line 360
    .line 361
    .line 362
    move-result v4

    .line 363
    if-eqz v4, :cond_17

    .line 364
    .line 365
    add-int/lit8 v3, v3, 0x1

    .line 366
    .line 367
    :cond_17
    add-int/lit8 v6, v6, 0x1

    .line 368
    .line 369
    goto :goto_7

    .line 370
    :goto_8
    check-cast v1, Lcom/google/android/material/button/MaterialButton;

    .line 371
    .line 372
    iget-boolean v14, v1, Lcom/google/android/material/button/MaterialButton;->o:Z

    .line 373
    .line 374
    const/4 v13, 0x0

    .line 375
    const/4 v9, 0x0

    .line 376
    const/4 v10, 0x1

    .line 377
    const/4 v12, 0x1

    .line 378
    invoke-static/range {v9 .. v14}, Landroid/view/accessibility/AccessibilityNodeInfo$CollectionItemInfo;->obtain(IIIIZZ)Landroid/view/accessibility/AccessibilityNodeInfo$CollectionItemInfo;

    .line 379
    .line 380
    .line 381
    move-result-object v1

    .line 382
    invoke-virtual {v2, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setCollectionItemInfo(Landroid/view/accessibility/AccessibilityNodeInfo$CollectionItemInfo;)V

    .line 383
    .line 384
    .line 385
    return-void

    .line 386
    :pswitch_4
    iget-object v2, v2, Lׅ/n1;->В:Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 387
    .line 388
    invoke-virtual {v9, v1, v2}, Landroid/view/View$AccessibilityDelegate;->onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 389
    .line 390
    .line 391
    check-cast v8, Lcom/google/android/material/internal/CheckableImageButton;

    .line 392
    .line 393
    iget-boolean v1, v8, Lcom/google/android/material/internal/CheckableImageButton;->K:Z

    .line 394
    .line 395
    invoke-virtual {v2, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setCheckable(Z)V

    .line 396
    .line 397
    .line 398
    iget-boolean v1, v8, Lcom/google/android/material/internal/CheckableImageButton;->y:Z

    .line 399
    .line 400
    invoke-virtual {v2, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setChecked(Z)V

    .line 401
    .line 402
    .line 403
    return-void

    .line 404
    :pswitch_5
    iget-object v3, v2, Lׅ/n1;->В:Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 405
    .line 406
    invoke-virtual {v9, v1, v3}, Landroid/view/View$AccessibilityDelegate;->onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 407
    .line 408
    .line 409
    check-cast v8, Lׅ/qh;

    .line 410
    .line 411
    iget-boolean v1, v8, Lׅ/qh;->р:Z

    .line 412
    .line 413
    if-eqz v1, :cond_18

    .line 414
    .line 415
    invoke-virtual {v2, v4}, Lׅ/n1;->В(I)V

    .line 416
    .line 417
    .line 418
    invoke-virtual {v3, v7}, Landroid/view/accessibility/AccessibilityNodeInfo;->setDismissable(Z)V

    .line 419
    .line 420
    .line 421
    goto :goto_9

    .line 422
    :cond_18
    invoke-virtual {v3, v6}, Landroid/view/accessibility/AccessibilityNodeInfo;->setDismissable(Z)V

    .line 423
    .line 424
    .line 425
    :goto_9
    return-void

    .line 426
    :pswitch_6
    iget-object v3, v2, Lׅ/n1;->В:Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 427
    .line 428
    invoke-virtual {v9, v1, v3}, Landroid/view/View$AccessibilityDelegate;->onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 429
    .line 430
    .line 431
    invoke-virtual {v2, v4}, Lׅ/n1;->В(I)V

    .line 432
    .line 433
    .line 434
    invoke-virtual {v3, v7}, Landroid/view/accessibility/AccessibilityNodeInfo;->setDismissable(Z)V

    .line 435
    .line 436
    .line 437
    return-void

    .line 438
    nop

    .line 439
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public X(Landroid/view/View;ILandroid/os/Bundle;)Z
    .locals 2

    .line 1
    iget v0, p0, Lׅ/gf;->A:I

    .line 2
    .line 3
    sparse-switch v0, :sswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2, p3}, Lׅ/i1;->X(Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1

    .line 11
    :sswitch_0
    iget-object v0, p0, Lׅ/gf;->х:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Landroidx/viewpager/widget/ViewPager;

    .line 14
    .line 15
    invoke-super {p0, p1, p2, p3}, Lׅ/i1;->X(Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    const/4 p3, 0x1

    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/16 p1, 0x1000

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    if-eq p2, p1, :cond_3

    .line 27
    .line 28
    const/16 p1, 0x2000

    .line 29
    .line 30
    if-eq p2, p1, :cond_2

    .line 31
    .line 32
    :cond_1
    const/4 p3, 0x0

    .line 33
    goto :goto_0

    .line 34
    :cond_2
    const/4 p1, -0x1

    .line 35
    invoke-virtual {v0, p1}, Landroidx/viewpager/widget/ViewPager;->canScrollHorizontally(I)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-eqz p1, :cond_1

    .line 40
    .line 41
    iget p1, v0, Landroidx/viewpager/widget/ViewPager;->H:I

    .line 42
    .line 43
    sub-int/2addr p1, p3

    .line 44
    invoke-virtual {v0, p1}, Landroidx/viewpager/widget/ViewPager;->с(I)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_3
    invoke-virtual {v0, p3}, Landroidx/viewpager/widget/ViewPager;->canScrollHorizontally(I)Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-eqz p1, :cond_1

    .line 53
    .line 54
    iget p1, v0, Landroidx/viewpager/widget/ViewPager;->H:I

    .line 55
    .line 56
    add-int/2addr p1, p3

    .line 57
    invoke-virtual {v0, p1}, Landroidx/viewpager/widget/ViewPager;->с(I)V

    .line 58
    .line 59
    .line 60
    :goto_0
    return p3

    .line 61
    :sswitch_1
    const/high16 v0, 0x100000

    .line 62
    .line 63
    if-ne p2, v0, :cond_4

    .line 64
    .line 65
    iget-object v0, p0, Lׅ/gf;->х:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v0, Lׅ/qh;

    .line 68
    .line 69
    iget-boolean v1, v0, Lׅ/qh;->р:Z

    .line 70
    .line 71
    if-eqz v1, :cond_4

    .line 72
    .line 73
    invoke-virtual {v0}, Lׅ/qh;->cancel()V

    .line 74
    .line 75
    .line 76
    const/4 p1, 0x1

    .line 77
    goto :goto_1

    .line 78
    :cond_4
    invoke-super {p0, p1, p2, p3}, Lׅ/i1;->X(Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    :goto_1
    return p1

    .line 83
    :sswitch_2
    const/high16 v0, 0x100000

    .line 84
    .line 85
    if-ne p2, v0, :cond_5

    .line 86
    .line 87
    iget-object p1, p0, Lׅ/gf;->х:Ljava/lang/Object;

    .line 88
    .line 89
    check-cast p1, Lׅ/mf;

    .line 90
    .line 91
    check-cast p1, Lׅ/zv1;

    .line 92
    .line 93
    const/4 p2, 0x3

    .line 94
    invoke-virtual {p1, p2}, Lׅ/mf;->В(I)V

    .line 95
    .line 96
    .line 97
    const/4 p1, 0x1

    .line 98
    goto :goto_2

    .line 99
    :cond_5
    invoke-super {p0, p1, p2, p3}, Lׅ/i1;->X(Landroid/view/View;ILandroid/os/Bundle;)Z

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    :goto_2
    return p1

    .line 104
    nop

    .line 105
    :sswitch_data_0
    .sparse-switch
        0x0 -> :sswitch_2
        0x1 -> :sswitch_1
        0x7 -> :sswitch_0
    .end sparse-switch
.end method

.method public А(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/gf;->A:I

    .line 2
    .line 3
    sparse-switch v0, :sswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Lׅ/i1;->А(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :sswitch_0
    iget-object v0, p0, Lׅ/gf;->х:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Landroidx/viewpager/widget/ViewPager;

    .line 13
    .line 14
    invoke-super {p0, p1, p2}, Lׅ/i1;->А(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V

    .line 15
    .line 16
    .line 17
    const-class p1, Landroidx/viewpager/widget/ViewPager;

    .line 18
    .line 19
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p2, p1}, Landroid/view/accessibility/AccessibilityRecord;->setClassName(Ljava/lang/CharSequence;)V

    .line 24
    .line 25
    .line 26
    iget-object p1, v0, Landroidx/viewpager/widget/ViewPager;->K:Lׅ/h80;

    .line 27
    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    invoke-virtual {p1}, Lׅ/h80;->А()I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    const/4 v1, 0x1

    .line 35
    if-le p1, v1, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 v1, 0x0

    .line 39
    :goto_0
    invoke-virtual {p2, v1}, Landroid/view/accessibility/AccessibilityRecord;->setScrollable(Z)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p2}, Landroid/view/accessibility/AccessibilityEvent;->getEventType()I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    const/16 v1, 0x1000

    .line 47
    .line 48
    if-ne p1, v1, :cond_1

    .line 49
    .line 50
    iget-object p1, v0, Landroidx/viewpager/widget/ViewPager;->K:Lׅ/h80;

    .line 51
    .line 52
    if-eqz p1, :cond_1

    .line 53
    .line 54
    invoke-virtual {p1}, Lׅ/h80;->А()I

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    invoke-virtual {p2, p1}, Landroid/view/accessibility/AccessibilityRecord;->setItemCount(I)V

    .line 59
    .line 60
    .line 61
    iget p1, v0, Landroidx/viewpager/widget/ViewPager;->H:I

    .line 62
    .line 63
    invoke-virtual {p2, p1}, Landroid/view/accessibility/AccessibilityRecord;->setFromIndex(I)V

    .line 64
    .line 65
    .line 66
    iget p1, v0, Landroidx/viewpager/widget/ViewPager;->H:I

    .line 67
    .line 68
    invoke-virtual {p2, p1}, Landroid/view/accessibility/AccessibilityRecord;->setToIndex(I)V

    .line 69
    .line 70
    .line 71
    :cond_1
    return-void

    .line 72
    :sswitch_1
    invoke-super {p0, p1, p2}, Lׅ/i1;->А(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V

    .line 73
    .line 74
    .line 75
    iget-object p1, p0, Lׅ/gf;->х:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast p1, Lcom/google/android/material/internal/CheckableImageButton;

    .line 78
    .line 79
    iget-boolean p1, p1, Lcom/google/android/material/internal/CheckableImageButton;->y:Z

    .line 80
    .line 81
    invoke-virtual {p2, p1}, Landroid/view/accessibility/AccessibilityRecord;->setChecked(Z)V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :sswitch_data_0
    .sparse-switch
        0x2 -> :sswitch_1
        0x7 -> :sswitch_0
    .end sparse-switch
.end method
