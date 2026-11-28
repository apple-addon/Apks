.class public Lcom/auris/audioplayer/dialogs/ExpiredActivity;
.super Lcom/auris/audioplayer/BaseDialogActivity;
.source "_"


# static fields
.field public static final synthetic g:I


# instance fields
.field public f:Lcom/auris/widget/MsgBus;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auris/audioplayer/BaseDialogActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/auris/widget/MsgBus;->В:Lׅ/wx0;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auris/audioplayer/dialogs/ExpiredActivity;->f:Lcom/auris/widget/MsgBus;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p5}, Lcom/auris/audioplayer/common/BaseActivity;->onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d018b

    .line 5
    .line 6
    .line 7
    if-ne p2, p1, :cond_0

    .line 8
    .line 9
    sget-boolean p1, Lׅ/u8;->A:Z

    .line 10
    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/auris/audioplayer/BaseDialogActivity;->finish()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/auris/audioplayer/BaseDialogActivity;->onCreate(Landroid/os/Bundle;)V

    # PAWS: verified entitlement must never surface the expiry dialog.
    sget-object v0, Lׅ/aj0;->H:Lׅ/pg0;
    iget v1, v0, Lׅ/qg0;->А:I
    const/16 v2, 0x110
    if-ge v1, v2, :cond_license_ok
    goto :cond_continue
    :cond_license_ok
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V
    return-void
    :cond_continue

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    const p1, 0x7f0d015b

    .line 12
    .line 13
    .line 14
    invoke-static {p0, p1}, Lcom/auris/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/auris/widget/StateBus;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const v0, 0x7f0d043d

    .line 19
    .line 20
    .line 21
    invoke-interface {p1, v0}, Lcom/auris/widget/StateBus;->getBooleanState(I)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/auris/audioplayer/BaseDialogActivity;->finish()V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_1
    invoke-interface {p1}, Lcom/auris/widget/StateBus;->getStateMsgBus()Lcom/auris/widget/MsgBus;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iput-object p1, p0, Lcom/auris/audioplayer/dialogs/ExpiredActivity;->f:Lcom/auris/widget/MsgBus;

    .line 36
    .line 37
    invoke-interface {p1, p0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/auris/audioplayer/dialogs/ExpiredActivity;->y()V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public final onDestroy()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auris/audioplayer/dialogs/ExpiredActivity;->f:Lcom/auris/widget/MsgBus;

    .line 2
    .line 3
    sget-object v1, Lcom/auris/widget/MsgBus;->В:Lׅ/wx0;

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 8
    .line 9
    .line 10
    iput-object v1, p0, Lcom/auris/audioplayer/dialogs/ExpiredActivity;->f:Lcom/auris/widget/MsgBus;

    .line 11
    .line 12
    :cond_0
    invoke-super {p0}, Lcom/auris/audioplayer/common/BaseActivity;->onDestroy()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final onNewIntent(Landroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auris/widget/app/BasePowerWidgetActivity;->onNewIntent(Landroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/auris/audioplayer/dialogs/ExpiredActivity;->y()V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public final y()V
    .locals 12

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "ecv"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x1

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v3, "ecvs"

    .line 20
    .line 21
    invoke-virtual {v0, v3}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-string v3, "true"

    .line 26
    .line 27
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v0, 0x0

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 37
    :goto_1
    const v3, 0x7f0d026b

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v3}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    check-cast v3, Landroid/widget/TextView;

    .line 45
    .line 46
    const v4, 0x7f0d0234

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, v4}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    check-cast v4, Lcom/auris/widget/base/FastButton;

    .line 54
    .line 55
    const v5, 0x7f0d0233

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, v5}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    check-cast v5, Lcom/auris/widget/base/FastButton;

    .line 63
    .line 64
    const v6, 0x7f0d0232

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0, v6}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object v6

    .line 71
    check-cast v6, Lcom/auris/widget/base/FastButton;

    .line 72
    .line 73
    invoke-virtual {v4, v1}, Lcom/auris/widget/base/FastButton;->setEnabled(Z)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v5, v1}, Lcom/auris/widget/base/FastButton;->setEnabled(Z)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v6, v1}, Lcom/auris/widget/base/FastButton;->setEnabled(Z)V

    .line 80
    .line 81
    .line 82
    invoke-static {p0}, Lcom/auris/widget/base/DialogBehavior;->H(Landroid/content/Context;)Lcom/auris/widget/base/DialogBehavior;

    .line 83
    .line 84
    .line 85
    move-result-object v7

    .line 86
    invoke-virtual {v7, v2}, Lcom/auris/widget/base/DialogBehavior;->O(Z)V

    .line 87
    .line 88
    .line 89
    const/16 v7, 0x8

    .line 90
    .line 91
    invoke-virtual {v6, v7}, Landroid/view/View;->setVisibility(I)V

    .line 92
    .line 93
    .line 94
    const v7, 0x7f0803da

    .line 95
    .line 96
    .line 97
    if-eqz v0, :cond_9

    .line 98
    .line 99
    const v0, 0x7f0804a3

    .line 100
    .line 101
    .line 102
    invoke-virtual {p0, v0}, Lcom/auris/audioplayer/BaseDialogActivity;->setTitle(I)V

    .line 103
    .line 104
    .line 105
    sget-object v0, Lׅ/aj0;->O:Lׅ/ey1;

    .line 106
    .line 107
    iget-object v0, v0, Lׅ/fy1;->А:Ljava/lang/String;

    .line 108
    .line 109
    const-string v8, "unknown"

    .line 110
    .line 111
    if-eqz v0, :cond_2

    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_2
    move-object v0, v8

    .line 115
    :goto_2
    sget-object v9, Lׅ/aj0;->о:Lׅ/ey1;

    .line 116
    .line 117
    iget-object v9, v9, Lׅ/fy1;->А:Ljava/lang/String;

    .line 118
    .line 119
    if-eqz v9, :cond_3

    .line 120
    .line 121
    goto :goto_3

    .line 122
    :cond_3
    move-object v9, v8

    .line 123
    :goto_3
    sget-object v10, Lׅ/aj0;->Р:Lׅ/pg0;

    .line 124
    .line 125
    iget v10, v10, Lׅ/qg0;->А:I

    .line 126
    .line 127
    invoke-static {v0}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 128
    .line 129
    .line 130
    move-result v11

    .line 131
    if-eqz v11, :cond_4

    .line 132
    .line 133
    move-object v0, v8

    .line 134
    :cond_4
    invoke-static {v9}, Lcom/auris/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 135
    .line 136
    .line 137
    move-result v11

    .line 138
    if-eqz v11, :cond_5

    .line 139
    .line 140
    goto :goto_4

    .line 141
    :cond_5
    move-object v8, v9

    .line 142
    :goto_4
    const-string v9, "\n\n"

    .line 143
    .line 144
    if-eq v10, v1, :cond_8

    .line 145
    .line 146
    const/16 v11, 0x9

    .line 147
    .line 148
    if-ne v10, v11, :cond_6

    .line 149
    .line 150
    goto :goto_5

    .line 151
    :cond_6
    const-string v10, "NO_MORE_ACTIVATIONS_LEFT"

    .line 152
    .line 153
    invoke-virtual {v8, v10}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 154
    .line 155
    .line 156
    move-result v10

    .line 157
    if-nez v10, :cond_7

    .line 158
    .line 159
    const-string v10, "NO_ORDER_FOR_ACT"

    .line 160
    .line 161
    invoke-virtual {v8, v10}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 162
    .line 163
    .line 164
    move-result v10

    .line 165
    if-nez v10, :cond_7

    .line 166
    .line 167
    new-instance v10, Ljava/lang/StringBuilder;

    .line 168
    .line 169
    invoke-direct {v10, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    const v9, 0x7f0802d4

    .line 173
    .line 174
    .line 175
    invoke-virtual {p0, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v9

    .line 179
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 180
    .line 181
    .line 182
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v9

    .line 186
    goto :goto_6

    .line 187
    :cond_7
    const/4 v9, 0x0

    .line 188
    goto :goto_6

    .line 189
    :cond_8
    :goto_5
    new-instance v10, Ljava/lang/StringBuilder;

    .line 190
    .line 191
    invoke-direct {v10, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 192
    .line 193
    .line 194
    const v11, 0x7f0802d5

    .line 195
    .line 196
    .line 197
    invoke-virtual {p0, v11}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v11

    .line 201
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 205
    .line 206
    .line 207
    const v9, 0x7f0802d7

    .line 208
    .line 209
    .line 210
    invoke-virtual {p0, v9}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v9

    .line 214
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v9

    .line 221
    :goto_6
    invoke-static {}, Landroid/text/method/LinkMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    .line 222
    .line 223
    .line 224
    move-result-object v10

    .line 225
    invoke-virtual {v3, v10}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 226
    .line 227
    .line 228
    new-instance v10, Ljava/lang/StringBuilder;

    .line 229
    .line 230
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 231
    .line 232
    .line 233
    new-instance v11, Ljava/lang/StringBuilder;

    .line 234
    .line 235
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 236
    .line 237
    .line 238
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 239
    .line 240
    .line 241
    const-string v0, " / "

    .line 242
    .line 243
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 244
    .line 245
    .line 246
    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 247
    .line 248
    .line 249
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v0

    .line 253
    invoke-static {v0}, Landroid/text/TextUtils;->htmlEncode(Ljava/lang/String;)Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    new-array v1, v1, [Ljava/lang/Object;

    .line 258
    .line 259
    aput-object v0, v1, v2

    .line 260
    .line 261
    const v0, 0x7f0804a2

    .line 262
    .line 263
    .line 264
    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v0

    .line 268
    invoke-static {v0}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 269
    .line 270
    .line 271
    move-result-object v0

    .line 272
    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 273
    .line 274
    .line 275
    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 276
    .line 277
    .line 278
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 279
    .line 280
    .line 281
    move-result-object v0

    .line 282
    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 283
    .line 284
    .line 285
    invoke-virtual {v4, v2}, Landroid/view/View;->setVisibility(I)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {v4, v7}, Lcom/auris/widget/base/FastTextView;->I(I)V

    .line 289
    .line 290
    .line 291
    new-instance v0, Lׅ/s20;

    .line 292
    .line 293
    invoke-direct {v0, p0, v2}, Lׅ/s20;-><init>(Lcom/auris/audioplayer/dialogs/ExpiredActivity;I)V

    .line 294
    .line 295
    .line 296
    invoke-virtual {v4, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 297
    .line 298
    .line 299
    const v0, 0x7f080252

    .line 300
    .line 301
    .line 302
    invoke-virtual {v5, v0}, Lcom/auris/widget/base/FastTextView;->I(I)V

    .line 303
    .line 304
    .line 305
    new-instance v0, Lׅ/t20;

    .line 306
    .line 307
    invoke-direct {v0, p0, v2, v8}, Lׅ/t20;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 308
    .line 309
    .line 310
    invoke-virtual {v5, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 311
    .line 312
    .line 313
    invoke-virtual {v6, v2}, Landroid/view/View;->setVisibility(I)V

    .line 314
    .line 315
    .line 316
    const v0, 0x7f0807fd

    .line 317
    .line 318
    .line 319
    invoke-virtual {v6, v0}, Lcom/auris/widget/base/FastTextView;->I(I)V

    .line 320
    .line 321
    .line 322
    new-instance v0, Lׅ/u20;

    .line 323
    .line 324
    invoke-direct {v0, p0, v4, v5, v6}, Lׅ/u20;-><init>(Lcom/auris/audioplayer/dialogs/ExpiredActivity;Lcom/auris/widget/base/FastButton;Lcom/auris/widget/base/FastButton;Lcom/auris/widget/base/FastButton;)V

    .line 325
    .line 326
    .line 327
    invoke-virtual {v6, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 328
    .line 329
    .line 330
    return-void

    .line 331
    :cond_9
    new-instance v0, Ljava/lang/StringBuilder;

    .line 332
    .line 333
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 334
    .line 335
    .line 336
    const v6, 0x7f0804a5

    .line 337
    .line 338
    .line 339
    invoke-virtual {p0, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object v6

    .line 343
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 344
    .line 345
    .line 346
    const-string v6, ""

    .line 347
    .line 348
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 349
    .line 350
    .line 351
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 352
    .line 353
    .line 354
    move-result-object v0

    .line 355
    invoke-static {v0}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 356
    .line 357
    .line 358
    move-result-object v0

    .line 359
    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 360
    .line 361
    .line 362
    const v0, 0x7f0804a4

    .line 363
    .line 364
    .line 365
    invoke-virtual {p0, v0}, Lcom/auris/audioplayer/BaseDialogActivity;->setTitle(I)V

    .line 366
    .line 367
    .line 368
    const v0, 0x7f0800d0

    .line 369
    .line 370
    .line 371
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 372
    .line 373
    .line 374
    move-result-object v0

    .line 375
    const-string v3, "Buy"

    .line 376
    .line 377
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 378
    .line 379
    .line 380
    move-result v3

    .line 381
    if-eqz v3, :cond_a

    .line 382
    .line 383
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 384
    .line 385
    .line 386
    move-result-object v3

    .line 387
    invoke-virtual {v3}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 388
    .line 389
    .line 390
    move-result-object v3

    .line 391
    const-string v6, "en"

    .line 392
    .line 393
    invoke-virtual {v6, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 394
    .line 395
    .line 396
    move-result v3

    .line 397
    if-nez v3, :cond_a

    .line 398
    .line 399
    const v0, 0x7f0804f4

    .line 400
    .line 401
    .line 402
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 403
    .line 404
    .line 405
    move-result-object v0

    .line 406
    :cond_a
    invoke-virtual {v5, v0}, Lcom/auris/widget/base/FastTextView;->Q(Ljava/lang/String;)V

    .line 407
    .line 408
    .line 409
    new-instance v0, Lׅ/s20;

    .line 410
    .line 411
    invoke-direct {v0, p0, v1}, Lׅ/s20;-><init>(Lcom/auris/audioplayer/dialogs/ExpiredActivity;I)V

    .line 412
    .line 413
    .line 414
    invoke-virtual {v5, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 415
    .line 416
    .line 417
    invoke-virtual {v4, v2}, Landroid/view/View;->setVisibility(I)V

    .line 418
    .line 419
    .line 420
    invoke-virtual {v4, v7}, Lcom/auris/widget/base/FastTextView;->I(I)V

    .line 421
    .line 422
    .line 423
    new-instance v0, Lׅ/s20;

    .line 424
    .line 425
    const/4 v1, 0x2

    .line 426
    invoke-direct {v0, p0, v1}, Lׅ/s20;-><init>(Lcom/auris/audioplayer/dialogs/ExpiredActivity;I)V

    .line 427
    .line 428
    .line 429
    invoke-virtual {v4, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 430
    .line 431
    .line 432
    return-void
.end method
