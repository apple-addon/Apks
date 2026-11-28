.class public Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure$А;
.super Landroidx/fragment/app/B;
.source "_"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "\u0410"
.end annotation


# instance fields
.field public w1:Landroid/view/ViewGroup;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/B;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 9

    .line 1
    iget-object p3, p0, Landroidx/fragment/app/B;->z0:Landroid/os/Bundle;

    .line 2
    .line 3
    const-string v0, "layoutId"

    .line 4
    .line 5
    invoke-virtual {p3, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {p1, v0, p2, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Landroid/view/ViewGroup;

    .line 15
    .line 16
    iput-object p1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure$А;->w1:Landroid/view/ViewGroup;

    .line 17
    .line 18
    invoke-virtual {p0}, Landroidx/fragment/app/B;->getActivity()Lׅ/f60;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    move-object v2, p1

    .line 23
    check-cast v2, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;

    .line 24
    .line 25
    iget-object v3, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure$А;->w1:Landroid/view/ViewGroup;

    .line 26
    .line 27
    const-string p1, "index"

    .line 28
    .line 29
    invoke-virtual {p3, p1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    const/4 p2, 0x0

    .line 34
    const/4 p3, 0x1

    .line 35
    if-eqz p1, :cond_4

    .line 36
    .line 37
    if-eq p1, p3, :cond_2

    .line 38
    .line 39
    const/4 p2, 0x2

    .line 40
    if-eq p1, p2, :cond_1

    .line 41
    .line 42
    const/4 p2, 0x3

    .line 43
    if-eq p1, p2, :cond_0

    .line 44
    .line 45
    goto/16 :goto_6

    .line 46
    .line 47
    :cond_0
    invoke-virtual {v2, v3}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->C(Landroid/view/ViewGroup;)V

    .line 48
    .line 49
    .line 50
    goto/16 :goto_6

    .line 51
    .line 52
    :cond_1
    invoke-virtual {v2, v3}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->o(Landroid/view/ViewGroup;)V

    .line 53
    .line 54
    .line 55
    goto/16 :goto_6

    .line 56
    .line 57
    :cond_2
    const p1, 0x7f0d036b

    .line 58
    .line 59
    .line 60
    invoke-virtual {v3, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    iget-object p3, v2, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->L:Lׅ/bg;

    .line 65
    .line 66
    if-eqz p1, :cond_3

    .line 67
    .line 68
    check-cast p1, Landroid/widget/Button;

    .line 69
    .line 70
    invoke-virtual {p1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1, p2, p2, p3, p2}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 74
    .line 75
    .line 76
    :cond_3
    const v6, 0x7f0f0080

    .line 77
    .line 78
    .line 79
    const-string v7, " *"

    .line 80
    .line 81
    const v4, 0x7f0d036c

    .line 82
    .line 83
    .line 84
    const v5, 0x7f0f007f

    .line 85
    .line 86
    .line 87
    invoke-virtual/range {v2 .. v7}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->С(Landroid/view/ViewGroup;IIILjava/lang/String;)V

    .line 88
    .line 89
    .line 90
    const p1, 0x7f0d05d3

    .line 91
    .line 92
    .line 93
    invoke-virtual {v3, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    check-cast p1, Landroid/widget/SeekBar;

    .line 98
    .line 99
    invoke-virtual {p1, v2}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 100
    .line 101
    .line 102
    const/16 p2, 0xa

    .line 103
    .line 104
    invoke-virtual {p1, p2}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 105
    .line 106
    .line 107
    const p1, 0x7f0d05d2

    .line 108
    .line 109
    .line 110
    invoke-virtual {v3, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    check-cast p1, Landroid/widget/SeekBar;

    .line 115
    .line 116
    invoke-virtual {p1, v2}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p1, p2}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 120
    .line 121
    .line 122
    const p1, 0x7f0d036d

    .line 123
    .line 124
    .line 125
    invoke-virtual {v3, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    check-cast p1, Lcom/maxmpz/widget/base/FastCheckBox;

    .line 130
    .line 131
    iput-object v2, p1, Lcom/maxmpz/widget/base/FastCheckBox;->y0:Ljava/lang/Object;

    .line 132
    .line 133
    const p1, 0x7f0d0370

    .line 134
    .line 135
    .line 136
    invoke-virtual {v3, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    check-cast p1, Lcom/maxmpz/widget/base/FastCheckBox;

    .line 141
    .line 142
    iput-object v2, p1, Lcom/maxmpz/widget/base/FastCheckBox;->y0:Ljava/lang/Object;

    .line 143
    .line 144
    const p1, 0x7f0d036e

    .line 145
    .line 146
    .line 147
    invoke-virtual {v3, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    check-cast p1, Lcom/maxmpz/widget/base/FastCheckBox;

    .line 152
    .line 153
    iput-object v2, p1, Lcom/maxmpz/widget/base/FastCheckBox;->y0:Ljava/lang/Object;

    .line 154
    .line 155
    const p1, 0x7f0d0371

    .line 156
    .line 157
    .line 158
    invoke-virtual {v3, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    check-cast p1, Lcom/maxmpz/widget/base/FastCheckBox;

    .line 163
    .line 164
    iput-object v2, p1, Lcom/maxmpz/widget/base/FastCheckBox;->y0:Ljava/lang/Object;

    .line 165
    .line 166
    const p1, 0x7f0d07e1

    .line 167
    .line 168
    .line 169
    invoke-virtual {v3, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    check-cast p1, Lcom/maxmpz/widget/base/FastCheckBox;

    .line 174
    .line 175
    iput-object v2, p1, Lcom/maxmpz/widget/base/FastCheckBox;->y0:Ljava/lang/Object;

    .line 176
    .line 177
    const p1, 0x7f0d07e0

    .line 178
    .line 179
    .line 180
    invoke-virtual {v3, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    check-cast p1, Lcom/maxmpz/widget/base/FastCheckBox;

    .line 185
    .line 186
    iput-object v2, p1, Lcom/maxmpz/widget/base/FastCheckBox;->y0:Ljava/lang/Object;

    .line 187
    .line 188
    const p1, 0x7f0d07e2

    .line 189
    .line 190
    .line 191
    invoke-virtual {v3, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 192
    .line 193
    .line 194
    move-result-object p1

    .line 195
    check-cast p1, Lcom/maxmpz/widget/base/FastCheckBox;

    .line 196
    .line 197
    iput-object v2, p1, Lcom/maxmpz/widget/base/FastCheckBox;->y0:Ljava/lang/Object;

    .line 198
    .line 199
    const p1, 0x7f0d001d

    .line 200
    .line 201
    .line 202
    invoke-virtual {v3, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 203
    .line 204
    .line 205
    move-result-object p1

    .line 206
    check-cast p1, Landroid/widget/CompoundButton;

    .line 207
    .line 208
    invoke-virtual {p1, v2}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 209
    .line 210
    .line 211
    const p1, 0x7f0d0491

    .line 212
    .line 213
    .line 214
    invoke-virtual {v3, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 215
    .line 216
    .line 217
    move-result-object p1

    .line 218
    check-cast p1, Landroid/widget/CompoundButton;

    .line 219
    .line 220
    invoke-virtual {p1, v2}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 221
    .line 222
    .line 223
    goto/16 :goto_6

    .line 224
    .line 225
    :cond_4
    iget p1, v2, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->q:I

    .line 226
    .line 227
    const v0, 0x7f0d0361

    .line 228
    .line 229
    .line 230
    invoke-virtual {v3, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    iget-object v4, v2, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->J:Lׅ/bg;

    .line 235
    .line 236
    if-eqz v0, :cond_5

    .line 237
    .line 238
    check-cast v0, Landroid/widget/Button;

    .line 239
    .line 240
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {v0, p2, p2, v4, p2}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 244
    .line 245
    .line 246
    :cond_5
    const p2, 0x7f0d0365

    .line 247
    .line 248
    .line 249
    invoke-virtual {v3, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 250
    .line 251
    .line 252
    move-result-object p2

    .line 253
    check-cast p2, Landroid/widget/SeekBar;

    .line 254
    .line 255
    const v0, 0x7f0d0366

    .line 256
    .line 257
    .line 258
    invoke-virtual {v3, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 259
    .line 260
    .line 261
    move-result-object v0

    .line 262
    check-cast v0, Landroid/widget/SeekBar;

    .line 263
    .line 264
    const v4, 0x7f0d06c4

    .line 265
    .line 266
    .line 267
    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 268
    .line 269
    .line 270
    move-result-object v4

    .line 271
    check-cast v4, Landroid/widget/SeekBar;

    .line 272
    .line 273
    const v5, 0x7f0d04b7

    .line 274
    .line 275
    .line 276
    invoke-virtual {v3, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 277
    .line 278
    .line 279
    move-result-object v6

    .line 280
    check-cast v6, Landroid/widget/CompoundButton;

    .line 281
    .line 282
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->y()I

    .line 283
    .line 284
    .line 285
    move-result v7

    .line 286
    const/16 v8, 0x8

    .line 287
    .line 288
    if-nez v7, :cond_6

    .line 289
    .line 290
    const v7, 0x7f0d054a

    .line 291
    .line 292
    .line 293
    invoke-virtual {v3, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 294
    .line 295
    .line 296
    move-result-object v7

    .line 297
    invoke-virtual {v7, v8}, Landroid/view/View;->setVisibility(I)V

    .line 298
    .line 299
    .line 300
    invoke-virtual {v4, v8}, Landroid/view/View;->setVisibility(I)V

    .line 301
    .line 302
    .line 303
    goto :goto_0

    .line 304
    :cond_6
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->y()I

    .line 305
    .line 306
    .line 307
    move-result v7

    .line 308
    invoke-virtual {v4, v7}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 309
    .line 310
    .line 311
    invoke-virtual {v4, v2}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 312
    .line 313
    .line 314
    :goto_0
    invoke-virtual {p2, v2}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 315
    .line 316
    .line 317
    sget-boolean p2, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->O:Z

    .line 318
    .line 319
    if-eqz p2, :cond_7

    .line 320
    .line 321
    const v4, 0x7f0d06f3

    .line 322
    .line 323
    .line 324
    invoke-virtual {v3, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 325
    .line 326
    .line 327
    move-result-object v4

    .line 328
    invoke-virtual {v4, v8}, Landroid/view/View;->setVisibility(I)V

    .line 329
    .line 330
    .line 331
    invoke-virtual {v0, v8}, Landroid/view/View;->setVisibility(I)V

    .line 332
    .line 333
    .line 334
    goto :goto_1

    .line 335
    :cond_7
    invoke-virtual {v0, v2}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 336
    .line 337
    .line 338
    :goto_1
    if-eqz v6, :cond_9

    .line 339
    .line 340
    if-eqz p2, :cond_8

    .line 341
    .line 342
    invoke-virtual {v6, v2}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 343
    .line 344
    .line 345
    goto :goto_2

    .line 346
    :cond_8
    invoke-virtual {v3, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 347
    .line 348
    .line 349
    move-result-object p2

    .line 350
    invoke-virtual {p2, v8}, Landroid/view/View;->setVisibility(I)V

    .line 351
    .line 352
    .line 353
    :cond_9
    :goto_2
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getResources()Landroid/content/res/Resources;

    .line 354
    .line 355
    .line 356
    move-result-object p2

    .line 357
    new-instance v0, Ljava/util/ArrayList;

    .line 358
    .line 359
    add-int/lit8 v4, p1, 0x1

    .line 360
    .line 361
    invoke-direct {v0, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 362
    .line 363
    .line 364
    const v4, 0x7f080a92

    .line 365
    .line 366
    .line 367
    invoke-virtual {p2, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 368
    .line 369
    .line 370
    move-result-object v4

    .line 371
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 372
    .line 373
    .line 374
    const/4 v4, 0x1

    .line 375
    :goto_3
    if-gt v4, p1, :cond_a

    .line 376
    .line 377
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 378
    .line 379
    .line 380
    move-result-object v5

    .line 381
    new-array v6, p3, [Ljava/lang/Object;

    .line 382
    .line 383
    aput-object v5, v6, v1

    .line 384
    .line 385
    const v5, 0x7f080a95

    .line 386
    .line 387
    .line 388
    invoke-virtual {p2, v5, v6}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 389
    .line 390
    .line 391
    move-result-object v5

    .line 392
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 393
    .line 394
    .line 395
    add-int/lit8 v4, v4, 0x1

    .line 396
    .line 397
    goto :goto_3

    .line 398
    :cond_a
    new-array p1, v1, [Ljava/lang/CharSequence;

    .line 399
    .line 400
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 401
    .line 402
    .line 403
    move-result-object p1

    .line 404
    check-cast p1, [Ljava/lang/CharSequence;

    .line 405
    .line 406
    const p2, 0x7f0d0362

    .line 407
    .line 408
    .line 409
    invoke-virtual {v3, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 410
    .line 411
    .line 412
    move-result-object p2

    .line 413
    check-cast p2, Landroid/widget/Spinner;

    .line 414
    .line 415
    if-eqz p2, :cond_b

    .line 416
    .line 417
    new-instance p3, Landroid/widget/ArrayAdapter;

    .line 418
    .line 419
    const v0, 0x7f040250

    .line 420
    .line 421
    .line 422
    invoke-direct {p3, v2, v0, v1, p1}, Landroid/widget/ArrayAdapter;-><init>(Landroid/content/Context;II[Ljava/lang/Object;)V

    .line 423
    .line 424
    .line 425
    const p1, 0x7f04024f

    .line 426
    .line 427
    .line 428
    invoke-virtual {p3, p1}, Landroid/widget/ArrayAdapter;->setDropDownViewResource(I)V

    .line 429
    .line 430
    .line 431
    invoke-virtual {p2, p3}, Landroid/widget/Spinner;->setAdapter(Landroid/widget/SpinnerAdapter;)V

    .line 432
    .line 433
    .line 434
    invoke-virtual {v2, p2, v1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->m(Landroid/widget/Spinner;I)V

    .line 435
    .line 436
    .line 437
    invoke-virtual {p2, v2}, Landroid/widget/AdapterView;->setOnItemSelectedListener(Landroid/widget/AdapterView$OnItemSelectedListener;)V

    .line 438
    .line 439
    .line 440
    :cond_b
    const p1, 0x7f0d0697

    .line 441
    .line 442
    .line 443
    invoke-virtual {v3, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 444
    .line 445
    .line 446
    move-result-object p1

    .line 447
    check-cast p1, Landroid/widget/SeekBar;

    .line 448
    .line 449
    if-eqz p1, :cond_d

    .line 450
    .line 451
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->К()I

    .line 452
    .line 453
    .line 454
    move-result p2

    .line 455
    if-lez p2, :cond_c

    .line 456
    .line 457
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->K()I

    .line 458
    .line 459
    .line 460
    move-result p3

    .line 461
    sub-int/2addr p2, p3

    .line 462
    int-to-float p2, p2

    .line 463
    invoke-static {p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->e(F)I

    .line 464
    .line 465
    .line 466
    move-result p2

    .line 467
    invoke-virtual {p1, p2}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 468
    .line 469
    .line 470
    invoke-virtual {p1, v2}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 471
    .line 472
    .line 473
    goto :goto_4

    .line 474
    :cond_c
    invoke-virtual {p1, v8}, Landroid/view/View;->setVisibility(I)V

    .line 475
    .line 476
    .line 477
    const p1, 0x7f0d0698

    .line 478
    .line 479
    .line 480
    invoke-virtual {v3, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 481
    .line 482
    .line 483
    move-result-object p1

    .line 484
    invoke-virtual {p1, v8}, Landroid/view/View;->setVisibility(I)V

    .line 485
    .line 486
    .line 487
    :cond_d
    :goto_4
    const p1, 0x7f0d069c

    .line 488
    .line 489
    .line 490
    invoke-virtual {v3, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 491
    .line 492
    .line 493
    move-result-object p1

    .line 494
    check-cast p1, Landroid/widget/SeekBar;

    .line 495
    .line 496
    if-eqz p1, :cond_f

    .line 497
    .line 498
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->Р()I

    .line 499
    .line 500
    .line 501
    move-result p2

    .line 502
    if-lez p2, :cond_e

    .line 503
    .line 504
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->P()I

    .line 505
    .line 506
    .line 507
    move-result p3

    .line 508
    sub-int/2addr p2, p3

    .line 509
    int-to-float p2, p2

    .line 510
    invoke-static {p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->e(F)I

    .line 511
    .line 512
    .line 513
    move-result p2

    .line 514
    invoke-virtual {p1, p2}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 515
    .line 516
    .line 517
    invoke-virtual {p1, v2}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 518
    .line 519
    .line 520
    goto :goto_5

    .line 521
    :cond_e
    invoke-virtual {p1, v8}, Landroid/view/View;->setVisibility(I)V

    .line 522
    .line 523
    .line 524
    const p1, 0x7f0d06a5

    .line 525
    .line 526
    .line 527
    invoke-virtual {v3, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 528
    .line 529
    .line 530
    move-result-object p1

    .line 531
    invoke-virtual {p1, v8}, Landroid/view/View;->setVisibility(I)V

    .line 532
    .line 533
    .line 534
    :cond_f
    :goto_5
    const p1, 0x7f0d069d

    .line 535
    .line 536
    .line 537
    invoke-virtual {v3, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 538
    .line 539
    .line 540
    move-result-object p1

    .line 541
    check-cast p1, Landroid/widget/SeekBar;

    .line 542
    .line 543
    if-eqz p1, :cond_11

    .line 544
    .line 545
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->Н()I

    .line 546
    .line 547
    .line 548
    move-result p2

    .line 549
    const p3, 0x7f0d06a4

    .line 550
    .line 551
    .line 552
    if-lez p2, :cond_10

    .line 553
    .line 554
    invoke-virtual {v3, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 555
    .line 556
    .line 557
    move-result-object p3

    .line 558
    invoke-virtual {p3, v1}, Landroid/view/View;->setVisibility(I)V

    .line 559
    .line 560
    .line 561
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 562
    .line 563
    .line 564
    invoke-virtual {v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->H()I

    .line 565
    .line 566
    .line 567
    move-result p3

    .line 568
    sub-int/2addr p2, p3

    .line 569
    int-to-float p2, p2

    .line 570
    invoke-static {p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->e(F)I

    .line 571
    .line 572
    .line 573
    move-result p2

    .line 574
    invoke-virtual {p1, p2}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 575
    .line 576
    .line 577
    invoke-virtual {p1, v2}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 578
    .line 579
    .line 580
    goto :goto_6

    .line 581
    :cond_10
    const/4 p2, 0x4

    .line 582
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 583
    .line 584
    .line 585
    invoke-virtual {v3, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 586
    .line 587
    .line 588
    move-result-object p1

    .line 589
    invoke-virtual {p1, v8}, Landroid/view/View;->setVisibility(I)V

    .line 590
    .line 591
    .line 592
    :cond_11
    :goto_6
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure$А;->w1:Landroid/view/ViewGroup;

    .line 593
    .line 594
    return-object p1
.end method

.method public final onResume()V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/fragment/app/B;->a1:Z

    .line 3
    .line 4
    iget-object v0, p0, Landroidx/fragment/app/B;->z0:Landroid/os/Bundle;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/B;->getActivity()Lׅ/f60;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;

    .line 13
    .line 14
    const-string v2, "index"

    .line 15
    .line 16
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getCurrentStyle()Lׅ/s92;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v1, v0, v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->D(ILׅ/s92;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/os/Bundle;->clear()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
