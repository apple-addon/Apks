.class public Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"


# static fields
.field private static final TAG:Ljava/lang/String; = "PayQRCompleteActivity"


# instance fields
.field private bottomPlayBar:Lcom/auraudio/music/widget/m;

.field private pay_complete_bottom_btn:Landroid/widget/Button;

.field private pay_complete_state_iv:Landroid/widget/ImageView;

.field private pay_complete_state_tv:Landroid/widget/TextView;

.field private pay_orderprice_tv:Landroid/widget/TextView;

.field private pay_paytime_tv:Landroid/widget/TextView;

.field private pay_paywayname_tv:Landroid/widget/TextView;

.field private pay_timedescribe_tv:Landroid/widget/TextView;

.field private wid_code:Ljava/lang/String;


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

.method public static synthetic access$000(Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;->notifyPayCompleted()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;->wid_code:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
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
    iput-object v1, p0, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;->bottomPlayBar:Lcom/auraudio/music/widget/m;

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
    .locals 9

    .line 1
    const v0, 0x7f0d011d

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 5
    .line 6
    .line 7
    const v0, 0x7f0a094a

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Landroid/widget/TextView;

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const v2, 0x7f1304d1

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 28
    .line 29
    .line 30
    const v0, 0x7f0a03e9

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Landroid/widget/ImageButton;

    .line 38
    .line 39
    new-instance v1, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity$1;

    .line 40
    .line 41
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity$1;-><init>(Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 45
    .line 46
    .line 47
    const v0, 0x7f0a065c

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    check-cast v0, Landroid/widget/Button;

    .line 55
    .line 56
    iput-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;->pay_complete_bottom_btn:Landroid/widget/Button;

    .line 57
    .line 58
    const v0, 0x7f0a065e

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    check-cast v0, Landroid/widget/TextView;

    .line 66
    .line 67
    iput-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;->pay_complete_state_tv:Landroid/widget/TextView;

    .line 68
    .line 69
    const v0, 0x7f0a065d

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    check-cast v0, Landroid/widget/ImageView;

    .line 77
    .line 78
    iput-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;->pay_complete_state_iv:Landroid/widget/ImageView;

    .line 79
    .line 80
    const v0, 0x7f0a0664

    .line 81
    .line 82
    .line 83
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    check-cast v0, Landroid/widget/TextView;

    .line 88
    .line 89
    iput-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;->pay_paytime_tv:Landroid/widget/TextView;

    .line 90
    .line 91
    const v0, 0x7f0a0663

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    check-cast v0, Landroid/widget/TextView;

    .line 99
    .line 100
    iput-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;->pay_orderprice_tv:Landroid/widget/TextView;

    .line 101
    .line 102
    const v0, 0x7f0a0666

    .line 103
    .line 104
    .line 105
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    check-cast v0, Landroid/widget/TextView;

    .line 110
    .line 111
    iput-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;->pay_paywayname_tv:Landroid/widget/TextView;

    .line 112
    .line 113
    const v0, 0x7f0a0668

    .line 114
    .line 115
    .line 116
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    check-cast v0, Landroid/widget/TextView;

    .line 121
    .line 122
    iput-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;->pay_timedescribe_tv:Landroid/widget/TextView;

    .line 123
    .line 124
    const v0, 0x7f0a0661

    .line 125
    .line 126
    .line 127
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    check-cast v0, Landroid/widget/TextView;

    .line 132
    .line 133
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    const-string v2, "payment_name"

    .line 138
    .line 139
    invoke-virtual {v1, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    const-string v3, "wid_code"

    .line 144
    .line 145
    invoke-virtual {v1, v3}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v3

    .line 149
    iput-object v3, p0, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;->wid_code:Ljava/lang/String;

    .line 150
    .line 151
    const-string v3, "payQR_status"

    .line 152
    .line 153
    const/4 v4, 0x3

    .line 154
    invoke-virtual {v1, v3, v4}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 155
    .line 156
    .line 157
    move-result v3

    .line 158
    const/4 v4, 0x2

    .line 159
    if-ne v3, v4, :cond_0

    .line 160
    .line 161
    iget-object v5, p0, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;->pay_complete_state_tv:Landroid/widget/TextView;

    .line 162
    .line 163
    const v6, 0x7f1304d5

    .line 164
    .line 165
    .line 166
    invoke-virtual {p0, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v6

    .line 170
    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 171
    .line 172
    .line 173
    iget-object v5, p0, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;->pay_complete_state_iv:Landroid/widget/ImageView;

    .line 174
    .line 175
    const v6, 0x7f08019b

    .line 176
    .line 177
    .line 178
    invoke-virtual {v5, v6}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 179
    .line 180
    .line 181
    goto :goto_0

    .line 182
    :cond_0
    iget-object v5, p0, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;->pay_complete_state_tv:Landroid/widget/TextView;

    .line 183
    .line 184
    const v6, 0x7f1304cd

    .line 185
    .line 186
    .line 187
    invoke-virtual {p0, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v6

    .line 191
    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 192
    .line 193
    .line 194
    iget-object v5, p0, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;->pay_complete_state_iv:Landroid/widget/ImageView;

    .line 195
    .line 196
    const v6, 0x7f08019a

    .line 197
    .line 198
    .line 199
    invoke-virtual {v5, v6}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 200
    .line 201
    .line 202
    :goto_0
    const-string v5, "a2b3c4d5e6f7g8"

    .line 203
    .line 204
    iget-object v6, p0, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;->wid_code:Ljava/lang/String;

    .line 205
    .line 206
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    move-result v5

    .line 210
    const/4 v6, 0x0

    .line 211
    const/16 v7, 0x8

    .line 212
    .line 213
    if-eqz v5, :cond_2

    .line 214
    .line 215
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 216
    .line 217
    .line 218
    move-result v5

    .line 219
    if-nez v5, :cond_1

    .line 220
    .line 221
    iget-object v5, p0, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;->pay_timedescribe_tv:Landroid/widget/TextView;

    .line 222
    .line 223
    invoke-virtual {v5, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 224
    .line 225
    .line 226
    :cond_1
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;->pay_paytime_tv:Landroid/widget/TextView;

    .line 227
    .line 228
    invoke-virtual {v2, v7}, Landroid/view/View;->setVisibility(I)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v0, v7}, Landroid/view/View;->setVisibility(I)V

    .line 232
    .line 233
    .line 234
    if-ne v3, v4, :cond_7

    .line 235
    .line 236
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 237
    .line 238
    .line 239
    move-result-object v0

    .line 240
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    invoke-virtual {v0, v6}, Lcom/auraudio/music/smartplayer/user/HibyUser;->updateHifiVipData(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 245
    .line 246
    .line 247
    goto :goto_2

    .line 248
    :cond_2
    const-string v5, "a3b4c5d6e7f8g9"

    .line 249
    .line 250
    iget-object v8, p0, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;->wid_code:Ljava/lang/String;

    .line 251
    .line 252
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 253
    .line 254
    .line 255
    move-result v5

    .line 256
    if-eqz v5, :cond_4

    .line 257
    .line 258
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 259
    .line 260
    .line 261
    move-result v5

    .line 262
    if-nez v5, :cond_3

    .line 263
    .line 264
    iget-object v5, p0, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;->pay_timedescribe_tv:Landroid/widget/TextView;

    .line 265
    .line 266
    invoke-virtual {v5, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 267
    .line 268
    .line 269
    :cond_3
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;->pay_paytime_tv:Landroid/widget/TextView;

    .line 270
    .line 271
    invoke-virtual {v2, v7}, Landroid/view/View;->setVisibility(I)V

    .line 272
    .line 273
    .line 274
    invoke-virtual {v0, v7}, Landroid/view/View;->setVisibility(I)V

    .line 275
    .line 276
    .line 277
    if-ne v3, v4, :cond_7

    .line 278
    .line 279
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 280
    .line 281
    .line 282
    move-result-object v0

    .line 283
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 284
    .line 285
    .line 286
    move-result-object v0

    .line 287
    invoke-virtual {v0, v6}, Lcom/auraudio/music/smartplayer/user/HibyUser;->updateSonyVipData(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 288
    .line 289
    .line 290
    goto :goto_2

    .line 291
    :cond_4
    const-string v5, "a1b2c3d4e5f6g7"

    .line 292
    .line 293
    iget-object v8, p0, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;->wid_code:Ljava/lang/String;

    .line 294
    .line 295
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 296
    .line 297
    .line 298
    move-result v5

    .line 299
    if-eqz v5, :cond_5

    .line 300
    .line 301
    iget-object v5, p0, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;->pay_timedescribe_tv:Landroid/widget/TextView;

    .line 302
    .line 303
    invoke-virtual {v5, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 304
    .line 305
    .line 306
    invoke-virtual {v0, v7}, Landroid/view/View;->setVisibility(I)V

    .line 307
    .line 308
    .line 309
    iget-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;->pay_paytime_tv:Landroid/widget/TextView;

    .line 310
    .line 311
    invoke-virtual {v0, v7}, Landroid/view/View;->setVisibility(I)V

    .line 312
    .line 313
    .line 314
    if-ne v3, v4, :cond_7

    .line 315
    .line 316
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 317
    .line 318
    .line 319
    move-result-object v0

    .line 320
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 321
    .line 322
    .line 323
    move-result-object v0

    .line 324
    invoke-virtual {v0, v6}, Lcom/auraudio/music/smartplayer/user/HibyUser;->updateMmqStatus(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 325
    .line 326
    .line 327
    goto :goto_2

    .line 328
    :cond_5
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 329
    .line 330
    .line 331
    move-result v4

    .line 332
    if-nez v4, :cond_6

    .line 333
    .line 334
    iget-object v4, p0, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;->pay_timedescribe_tv:Landroid/widget/TextView;

    .line 335
    .line 336
    invoke-virtual {v4, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 337
    .line 338
    .line 339
    goto :goto_1

    .line 340
    :cond_6
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;->pay_timedescribe_tv:Landroid/widget/TextView;

    .line 341
    .line 342
    invoke-virtual {v2, v7}, Landroid/view/View;->setVisibility(I)V

    .line 343
    .line 344
    .line 345
    :goto_1
    invoke-virtual {v0, v7}, Landroid/view/View;->setVisibility(I)V

    .line 346
    .line 347
    .line 348
    iget-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;->pay_paytime_tv:Landroid/widget/TextView;

    .line 349
    .line 350
    invoke-virtual {v0, v7}, Landroid/view/View;->setVisibility(I)V

    .line 351
    .line 352
    .line 353
    :cond_7
    :goto_2
    const-string v0, "payQR_channel"

    .line 354
    .line 355
    invoke-virtual {v1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 356
    .line 357
    .line 358
    move-result-object v0

    .line 359
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 360
    .line 361
    .line 362
    move-result v2

    .line 363
    if-nez v2, :cond_9

    .line 364
    .line 365
    const-string v2, "ALI_OFFLINE_QRCODE"

    .line 366
    .line 367
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 368
    .line 369
    .line 370
    move-result v2

    .line 371
    if-eqz v2, :cond_8

    .line 372
    .line 373
    goto :goto_3

    .line 374
    :cond_8
    const-string v2, "WX_NATIVE"

    .line 375
    .line 376
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 377
    .line 378
    .line 379
    move-result v0

    .line 380
    if-eqz v0, :cond_a

    .line 381
    .line 382
    iget-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;->pay_paywayname_tv:Landroid/widget/TextView;

    .line 383
    .line 384
    const v2, 0x7f1307ad

    .line 385
    .line 386
    .line 387
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 388
    .line 389
    .line 390
    move-result-object v2

    .line 391
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 392
    .line 393
    .line 394
    goto :goto_4

    .line 395
    :cond_9
    :goto_3
    iget-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;->pay_paywayname_tv:Landroid/widget/TextView;

    .line 396
    .line 397
    const v2, 0x7f130063

    .line 398
    .line 399
    .line 400
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 401
    .line 402
    .line 403
    move-result-object v2

    .line 404
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 405
    .line 406
    .line 407
    :cond_a
    :goto_4
    sget-object v0, Lcom/auraudio/music/dingfang/PaymentActivity;->PAYMENT_MONEY:Ljava/lang/String;

    .line 408
    .line 409
    const-wide/16 v4, 0x0

    .line 410
    .line 411
    invoke-virtual {v1, v0, v4, v5}, Landroid/content/Intent;->getDoubleExtra(Ljava/lang/String;D)D

    .line 412
    .line 413
    .line 414
    move-result-wide v0

    .line 415
    iget-object v2, p0, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;->pay_orderprice_tv:Landroid/widget/TextView;

    .line 416
    .line 417
    new-instance v4, Ljava/lang/StringBuilder;

    .line 418
    .line 419
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 420
    .line 421
    .line 422
    const-string v5, ""

    .line 423
    .line 424
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 425
    .line 426
    .line 427
    invoke-virtual {v4, v0, v1}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 428
    .line 429
    .line 430
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 431
    .line 432
    .line 433
    move-result-object v0

    .line 434
    const/4 v1, 0x1

    .line 435
    new-array v1, v1, [Ljava/lang/Object;

    .line 436
    .line 437
    const/4 v4, 0x0

    .line 438
    aput-object v0, v1, v4

    .line 439
    .line 440
    const v0, 0x7f1304d0

    .line 441
    .line 442
    .line 443
    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 444
    .line 445
    .line 446
    move-result-object v0

    .line 447
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 448
    .line 449
    .line 450
    iget-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;->pay_complete_bottom_btn:Landroid/widget/Button;

    .line 451
    .line 452
    new-instance v1, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity$2;

    .line 453
    .line 454
    invoke-direct {v1, p0, v3}, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity$2;-><init>(Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;I)V

    .line 455
    .line 456
    .line 457
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 458
    .line 459
    .line 460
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
    iget-object v0, p0, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;->bottomPlayBar:Lcom/auraudio/music/widget/m;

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
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/PayQRCodeCompleteActivity;->notifyPayCompleted()V

    .line 9
    .line 10
    .line 11
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 12
    .line 13
    .line 14
    return-void
.end method
