.class public Lcom/auraudio/music/dingfang/PayQRCompleteActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"


# static fields
.field private static final TAG:Ljava/lang/String; = "PayQRCompleteActivity"


# instance fields
.field private bottomPlayBar:Lcom/auraudio/music/widget/m;

.field private pay_complete_bottom_btn:Landroid/widget/Button;

.field private pay_complete_state_iv:Landroid/widget/ImageView;

.field private pay_complete_state_tv:Landroid/widget/TextView;

.field private pay_indata_tv:Landroid/widget/TextView;

.field private pay_orderprice_tv:Landroid/widget/TextView;

.field private pay_paytime_tv:Landroid/widget/TextView;

.field private pay_paywayname_tv:Landroid/widget/TextView;

.field private pay_price_tv:Landroid/widget/TextView;

.field private pay_time_tv:Landroid/widget/TextView;

.field private pay_timedescribe_tv:Landroid/widget/TextView;

.field private payment_modle:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/dingfang/PayQRCompleteActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/PayQRCompleteActivity;->notifyPayCompleted()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private initBottom()V
    .locals 2

    .line 1
    const v0, 0x7f0a054e

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 9
    .line 10
    new-instance v1, Lcom/auraudio/music/widget/m;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/auraudio/music/widget/m;-><init>(Landroid/app/Activity;)V

    .line 13
    .line 14
    .line 15
    iput-object v1, p0, Lcom/auraudio/music/dingfang/PayQRCompleteActivity;->bottomPlayBar:Lcom/auraudio/music/widget/m;

    .line 16
    .line 17
    invoke-virtual {v1}, Lcom/auraudio/music/widget/m;->Q()Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method private initData()V
    .locals 0

    return-void
.end method

.method private initView()V
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    const v1, 0x7f0d011d

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 6
    .line 7
    .line 8
    const v1, 0x7f0a094a

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, Landroid/widget/TextView;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    const v3, 0x7f1304d1

    .line 22
    .line 23
    .line 24
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 29
    .line 30
    .line 31
    const v1, 0x7f0a03e9

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Landroid/widget/ImageButton;

    .line 39
    .line 40
    new-instance v2, Lcom/auraudio/music/dingfang/PayQRCompleteActivity$1;

    .line 41
    .line 42
    invoke-direct {v2, p0}, Lcom/auraudio/music/dingfang/PayQRCompleteActivity$1;-><init>(Lcom/auraudio/music/dingfang/PayQRCompleteActivity;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 46
    .line 47
    .line 48
    const v1, 0x7f0a065c

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    check-cast v1, Landroid/widget/Button;

    .line 56
    .line 57
    iput-object v1, p0, Lcom/auraudio/music/dingfang/PayQRCompleteActivity;->pay_complete_bottom_btn:Landroid/widget/Button;

    .line 58
    .line 59
    const v1, 0x7f0a065e

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    check-cast v1, Landroid/widget/TextView;

    .line 67
    .line 68
    iput-object v1, p0, Lcom/auraudio/music/dingfang/PayQRCompleteActivity;->pay_complete_state_tv:Landroid/widget/TextView;

    .line 69
    .line 70
    const v1, 0x7f0a065d

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    check-cast v1, Landroid/widget/ImageView;

    .line 78
    .line 79
    iput-object v1, p0, Lcom/auraudio/music/dingfang/PayQRCompleteActivity;->pay_complete_state_iv:Landroid/widget/ImageView;

    .line 80
    .line 81
    const v1, 0x7f0a0664

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    check-cast v1, Landroid/widget/TextView;

    .line 89
    .line 90
    iput-object v1, p0, Lcom/auraudio/music/dingfang/PayQRCompleteActivity;->pay_paytime_tv:Landroid/widget/TextView;

    .line 91
    .line 92
    const v1, 0x7f0a0663

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    check-cast v1, Landroid/widget/TextView;

    .line 100
    .line 101
    iput-object v1, p0, Lcom/auraudio/music/dingfang/PayQRCompleteActivity;->pay_orderprice_tv:Landroid/widget/TextView;

    .line 102
    .line 103
    const v1, 0x7f0a0666

    .line 104
    .line 105
    .line 106
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    check-cast v1, Landroid/widget/TextView;

    .line 111
    .line 112
    iput-object v1, p0, Lcom/auraudio/music/dingfang/PayQRCompleteActivity;->pay_paywayname_tv:Landroid/widget/TextView;

    .line 113
    .line 114
    const v1, 0x7f0a0668

    .line 115
    .line 116
    .line 117
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    check-cast v1, Landroid/widget/TextView;

    .line 122
    .line 123
    iput-object v1, p0, Lcom/auraudio/music/dingfang/PayQRCompleteActivity;->pay_timedescribe_tv:Landroid/widget/TextView;

    .line 124
    .line 125
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    const-string v2, "payment_mode"

    .line 130
    .line 131
    const/4 v3, 0x1

    .line 132
    invoke-virtual {v1, v2, v3}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 133
    .line 134
    .line 135
    move-result v2

    .line 136
    iput v2, p0, Lcom/auraudio/music/dingfang/PayQRCompleteActivity;->payment_modle:I

    .line 137
    .line 138
    const/4 v4, 0x2

    .line 139
    const-string v5, ""

    .line 140
    .line 141
    const/4 v6, 0x3

    .line 142
    if-ne v2, v3, :cond_1

    .line 143
    .line 144
    sget-object v2, Lcom/auraudio/music/dingfang/PaymentActivity;->PAYMENT_MONTH:Ljava/lang/String;

    .line 145
    .line 146
    invoke-virtual {v1, v2, v0}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 147
    .line 148
    .line 149
    move-result v2

    .line 150
    sget-object v7, Lcom/auraudio/music/dingfang/PaymentActivity;->PAYMENT_SONGCOUNT:Ljava/lang/String;

    .line 151
    .line 152
    invoke-virtual {v1, v7, v0}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 153
    .line 154
    .line 155
    move-result v7

    .line 156
    iget-object v8, p0, Lcom/auraudio/music/dingfang/PayQRCompleteActivity;->pay_timedescribe_tv:Landroid/widget/TextView;

    .line 157
    .line 158
    new-instance v9, Ljava/lang/StringBuilder;

    .line 159
    .line 160
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 161
    .line 162
    .line 163
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    new-array v10, v3, [Ljava/lang/Object;

    .line 168
    .line 169
    aput-object v2, v10, v0

    .line 170
    .line 171
    const v2, 0x7f1304dd

    .line 172
    .line 173
    .line 174
    invoke-virtual {p0, v2, v10}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v2

    .line 178
    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    if-nez v7, :cond_0

    .line 182
    .line 183
    move-object v2, v5

    .line 184
    goto :goto_0

    .line 185
    :cond_0
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 186
    .line 187
    .line 188
    move-result-object v2

    .line 189
    new-array v7, v3, [Ljava/lang/Object;

    .line 190
    .line 191
    aput-object v2, v7, v0

    .line 192
    .line 193
    const v2, 0x7f130582

    .line 194
    .line 195
    .line 196
    invoke-virtual {p0, v2, v7}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    :goto_0
    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v2

    .line 207
    invoke-virtual {v8, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 208
    .line 209
    .line 210
    sget-object v2, Lcom/auraudio/music/dingfang/PaymentActivity;->PAYMENT_INDATE:Ljava/lang/String;

    .line 211
    .line 212
    invoke-virtual {v1, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v2

    .line 216
    iget-object v7, p0, Lcom/auraudio/music/dingfang/PayQRCompleteActivity;->pay_paytime_tv:Landroid/widget/TextView;

    .line 217
    .line 218
    invoke-virtual {v7, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 219
    .line 220
    .line 221
    goto/16 :goto_3

    .line 222
    .line 223
    :cond_1
    if-ne v2, v6, :cond_2

    .line 224
    .line 225
    goto/16 :goto_3

    .line 226
    .line 227
    :cond_2
    sget-object v2, Lcom/auraudio/music/dingfang/PaymentActivity;->MODLE_SONG_TYPE:Ljava/lang/String;

    .line 228
    .line 229
    sget v7, Lcom/auraudio/music/dingfang/PaymentActivity;->PAY_SONG:I

    .line 230
    .line 231
    invoke-virtual {v1, v2, v7}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 232
    .line 233
    .line 234
    move-result v2

    .line 235
    sget-object v7, Lcom/auraudio/music/dingfang/PaymentActivity;->SONG_NAME:Ljava/lang/String;

    .line 236
    .line 237
    invoke-virtual {v1, v7}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v7

    .line 241
    const-string v8, ":"

    .line 242
    .line 243
    if-ne v2, v3, :cond_3

    .line 244
    .line 245
    new-instance v2, Ljava/lang/StringBuilder;

    .line 246
    .line 247
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 248
    .line 249
    .line 250
    const v9, 0x7f130628

    .line 251
    .line 252
    .line 253
    invoke-virtual {p0, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v9

    .line 257
    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 258
    .line 259
    .line 260
    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 261
    .line 262
    .line 263
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 264
    .line 265
    .line 266
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object v2

    .line 270
    goto :goto_1

    .line 271
    :cond_3
    if-ne v2, v4, :cond_4

    .line 272
    .line 273
    new-instance v2, Ljava/lang/StringBuilder;

    .line 274
    .line 275
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 276
    .line 277
    .line 278
    const v9, 0x7f130065

    .line 279
    .line 280
    .line 281
    invoke-virtual {p0, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v9

    .line 285
    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 286
    .line 287
    .line 288
    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 289
    .line 290
    .line 291
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 292
    .line 293
    .line 294
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v2

    .line 298
    goto :goto_1

    .line 299
    :cond_4
    if-ne v2, v6, :cond_5

    .line 300
    .line 301
    new-instance v2, Ljava/lang/StringBuilder;

    .line 302
    .line 303
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 304
    .line 305
    .line 306
    const v9, 0x7f1304d6

    .line 307
    .line 308
    .line 309
    invoke-virtual {p0, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object v9

    .line 313
    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 314
    .line 315
    .line 316
    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 317
    .line 318
    .line 319
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 320
    .line 321
    .line 322
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object v2

    .line 326
    goto :goto_1

    .line 327
    :cond_5
    const/4 v2, 0x0

    .line 328
    :goto_1
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 329
    .line 330
    .line 331
    move-result v7

    .line 332
    const/16 v8, 0x8

    .line 333
    .line 334
    if-nez v7, :cond_6

    .line 335
    .line 336
    iget-object v7, p0, Lcom/auraudio/music/dingfang/PayQRCompleteActivity;->pay_timedescribe_tv:Landroid/widget/TextView;

    .line 337
    .line 338
    invoke-virtual {v7, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 339
    .line 340
    .line 341
    goto :goto_2

    .line 342
    :cond_6
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCompleteActivity;->pay_timedescribe_tv:Landroid/widget/TextView;

    .line 343
    .line 344
    invoke-virtual {v2, v8}, Landroid/view/View;->setVisibility(I)V

    .line 345
    .line 346
    .line 347
    :goto_2
    const v2, 0x7f0a0661

    .line 348
    .line 349
    .line 350
    invoke-virtual {p0, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 351
    .line 352
    .line 353
    move-result-object v2

    .line 354
    check-cast v2, Landroid/widget/TextView;

    .line 355
    .line 356
    invoke-virtual {v2, v8}, Landroid/view/View;->setVisibility(I)V

    .line 357
    .line 358
    .line 359
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCompleteActivity;->pay_paytime_tv:Landroid/widget/TextView;

    .line 360
    .line 361
    invoke-virtual {v2, v8}, Landroid/view/View;->setVisibility(I)V

    .line 362
    .line 363
    .line 364
    :goto_3
    const-string v2, "payQR_status"

    .line 365
    .line 366
    invoke-virtual {v1, v2, v6}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 367
    .line 368
    .line 369
    move-result v2

    .line 370
    if-ne v2, v4, :cond_7

    .line 371
    .line 372
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCompleteActivity;->pay_complete_state_tv:Landroid/widget/TextView;

    .line 373
    .line 374
    const v4, 0x7f1304d5

    .line 375
    .line 376
    .line 377
    invoke-virtual {p0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 378
    .line 379
    .line 380
    move-result-object v4

    .line 381
    invoke-virtual {v2, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 382
    .line 383
    .line 384
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCompleteActivity;->pay_complete_state_iv:Landroid/widget/ImageView;

    .line 385
    .line 386
    const v4, 0x7f08019b

    .line 387
    .line 388
    .line 389
    invoke-virtual {v2, v4}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 390
    .line 391
    .line 392
    goto :goto_4

    .line 393
    :cond_7
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCompleteActivity;->pay_complete_state_tv:Landroid/widget/TextView;

    .line 394
    .line 395
    const v4, 0x7f1304cd

    .line 396
    .line 397
    .line 398
    invoke-virtual {p0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 399
    .line 400
    .line 401
    move-result-object v4

    .line 402
    invoke-virtual {v2, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 403
    .line 404
    .line 405
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCompleteActivity;->pay_complete_state_iv:Landroid/widget/ImageView;

    .line 406
    .line 407
    const v4, 0x7f08019a

    .line 408
    .line 409
    .line 410
    invoke-virtual {v2, v4}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 411
    .line 412
    .line 413
    :goto_4
    const-string v2, "payQR_channel"

    .line 414
    .line 415
    invoke-virtual {v1, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 416
    .line 417
    .line 418
    move-result-object v2

    .line 419
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 420
    .line 421
    .line 422
    move-result v4

    .line 423
    if-nez v4, :cond_9

    .line 424
    .line 425
    const-string v4, "ALI_OFFLINE_QRCODE"

    .line 426
    .line 427
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 428
    .line 429
    .line 430
    move-result v4

    .line 431
    if-eqz v4, :cond_8

    .line 432
    .line 433
    goto :goto_5

    .line 434
    :cond_8
    const-string v4, "WX_NATIVE"

    .line 435
    .line 436
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 437
    .line 438
    .line 439
    move-result v2

    .line 440
    if-eqz v2, :cond_a

    .line 441
    .line 442
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCompleteActivity;->pay_paywayname_tv:Landroid/widget/TextView;

    .line 443
    .line 444
    const v4, 0x7f1307ad

    .line 445
    .line 446
    .line 447
    invoke-virtual {p0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 448
    .line 449
    .line 450
    move-result-object v4

    .line 451
    invoke-virtual {v2, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 452
    .line 453
    .line 454
    goto :goto_6

    .line 455
    :cond_9
    :goto_5
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCompleteActivity;->pay_paywayname_tv:Landroid/widget/TextView;

    .line 456
    .line 457
    const v4, 0x7f130063

    .line 458
    .line 459
    .line 460
    invoke-virtual {p0, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 461
    .line 462
    .line 463
    move-result-object v4

    .line 464
    invoke-virtual {v2, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 465
    .line 466
    .line 467
    :cond_a
    :goto_6
    sget-object v2, Lcom/auraudio/music/dingfang/PaymentActivity;->PAYMENT_MONEY:Ljava/lang/String;

    .line 468
    .line 469
    const-wide/16 v6, 0x0

    .line 470
    .line 471
    invoke-virtual {v1, v2, v6, v7}, Landroid/content/Intent;->getDoubleExtra(Ljava/lang/String;D)D

    .line 472
    .line 473
    .line 474
    move-result-wide v1

    .line 475
    iget-object v4, p0, Lcom/auraudio/music/dingfang/PayQRCompleteActivity;->pay_orderprice_tv:Landroid/widget/TextView;

    .line 476
    .line 477
    new-instance v6, Ljava/lang/StringBuilder;

    .line 478
    .line 479
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 480
    .line 481
    .line 482
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 483
    .line 484
    .line 485
    invoke-virtual {v6, v1, v2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 486
    .line 487
    .line 488
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 489
    .line 490
    .line 491
    move-result-object v1

    .line 492
    new-array v2, v3, [Ljava/lang/Object;

    .line 493
    .line 494
    aput-object v1, v2, v0

    .line 495
    .line 496
    const v0, 0x7f1304d0

    .line 497
    .line 498
    .line 499
    invoke-virtual {p0, v0, v2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 500
    .line 501
    .line 502
    move-result-object v0

    .line 503
    invoke-virtual {v4, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 504
    .line 505
    .line 506
    iget-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCompleteActivity;->pay_complete_bottom_btn:Landroid/widget/Button;

    .line 507
    .line 508
    new-instance v1, Lcom/auraudio/music/dingfang/PayQRCompleteActivity$2;

    .line 509
    .line 510
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/PayQRCompleteActivity$2;-><init>(Lcom/auraudio/music/dingfang/PayQRCompleteActivity;)V

    .line 511
    .line 512
    .line 513
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 514
    .line 515
    .line 516
    return-void
.end method

.method private notifyPayCompleted()V
    .locals 3

    .line 1
    invoke-static {p0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Landroid/content/Intent;

    .line 6
    .line 7
    sget-object v2, Lcom/auraudio/music/dingfang/PaymentActivity;->KEY_CLOSE_ACTIVITY:Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 0

    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
        .locals 0
        # PAY-PROTECT-NEUTRALIZED: payment/redemption screen immediately closes
        invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V
        invoke-virtual {p0}, Landroid/app/Activity;->finish()V
        return-void
    
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCompleteActivity;->bottomPlayBar:Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/widget/m;->N()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/PayQRCompleteActivity;->notifyPayCompleted()V

    .line 9
    .line 10
    .line 11
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 12
    .line 13
    .line 14
    return-void
.end method
