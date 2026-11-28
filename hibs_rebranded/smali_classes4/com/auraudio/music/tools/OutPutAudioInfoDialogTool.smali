.class public Lcom/auraudio/music/tools/OutPutAudioInfoDialogTool;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final ANDROID:Ljava/lang/String;

.field private final BIT:Ljava/lang/String;

.field private final BITS:Ljava/lang/String;

.field private final BITS_0:Ljava/lang/String;

.field private final DSDDOP:I

.field private final DSDNATIVE:I

.field private final DSDRAW:I

.field private final DSD_DOP:Ljava/lang/String;

.field private final DSD_NATIVE:Ljava/lang/String;

.field private final DSD_RAW:Ljava/lang/String;

.field private final HIBY_MAGIC_DEVICE:Ljava/lang/String;

.field private final HIFI:Ljava/lang/String;

.field private final KHz:Ljava/lang/String;

.field private final KHz_0:Ljava/lang/String;

.field private final O:Ljava/lang/String;

.field private final PCM:I

.field private final PCM_STR:Ljava/lang/String;

.field private final USBDAC_STR:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput v0, p0, Lcom/auraudio/music/tools/OutPutAudioInfoDialogTool;->PCM:I

    .line 6
    .line 7
    const/4 v0, 0x2

    .line 8
    iput v0, p0, Lcom/auraudio/music/tools/OutPutAudioInfoDialogTool;->DSDDOP:I

    .line 9
    .line 10
    const/4 v0, 0x3

    .line 11
    iput v0, p0, Lcom/auraudio/music/tools/OutPutAudioInfoDialogTool;->DSDRAW:I

    .line 12
    .line 13
    const/4 v0, 0x4

    .line 14
    iput v0, p0, Lcom/auraudio/music/tools/OutPutAudioInfoDialogTool;->DSDNATIVE:I

    .line 15
    .line 16
    const-string v0, ": USB DAC"

    .line 17
    .line 18
    iput-object v0, p0, Lcom/auraudio/music/tools/OutPutAudioInfoDialogTool;->USBDAC_STR:Ljava/lang/String;

    .line 19
    .line 20
    const-string v0, " HiFi"

    .line 21
    .line 22
    iput-object v0, p0, Lcom/auraudio/music/tools/OutPutAudioInfoDialogTool;->HIFI:Ljava/lang/String;

    .line 23
    .line 24
    const-string v0, ": Hiby Magic Device"

    .line 25
    .line 26
    iput-object v0, p0, Lcom/auraudio/music/tools/OutPutAudioInfoDialogTool;->HIBY_MAGIC_DEVICE:Ljava/lang/String;

    .line 27
    .line 28
    const-string v0, ": Android"

    .line 29
    .line 30
    iput-object v0, p0, Lcom/auraudio/music/tools/OutPutAudioInfoDialogTool;->ANDROID:Ljava/lang/String;

    .line 31
    .line 32
    const-string v0, ": 0 kHz"

    .line 33
    .line 34
    iput-object v0, p0, Lcom/auraudio/music/tools/OutPutAudioInfoDialogTool;->KHz_0:Ljava/lang/String;

    .line 35
    .line 36
    const-string v0, " kHz"

    .line 37
    .line 38
    iput-object v0, p0, Lcom/auraudio/music/tools/OutPutAudioInfoDialogTool;->KHz:Ljava/lang/String;

    .line 39
    .line 40
    const-string v0, ": 0 bits"

    .line 41
    .line 42
    iput-object v0, p0, Lcom/auraudio/music/tools/OutPutAudioInfoDialogTool;->BITS_0:Ljava/lang/String;

    .line 43
    .line 44
    const-string v0, " bit"

    .line 45
    .line 46
    iput-object v0, p0, Lcom/auraudio/music/tools/OutPutAudioInfoDialogTool;->BIT:Ljava/lang/String;

    .line 47
    .line 48
    const-string v0, " bits"

    .line 49
    .line 50
    iput-object v0, p0, Lcom/auraudio/music/tools/OutPutAudioInfoDialogTool;->BITS:Ljava/lang/String;

    .line 51
    .line 52
    const-string v0, ": 0"

    .line 53
    .line 54
    iput-object v0, p0, Lcom/auraudio/music/tools/OutPutAudioInfoDialogTool;->O:Ljava/lang/String;

    .line 55
    .line 56
    const-string v0, ": PCM"

    .line 57
    .line 58
    iput-object v0, p0, Lcom/auraudio/music/tools/OutPutAudioInfoDialogTool;->PCM_STR:Ljava/lang/String;

    .line 59
    .line 60
    const-string v0, ": DSD(DoP)"

    .line 61
    .line 62
    iput-object v0, p0, Lcom/auraudio/music/tools/OutPutAudioInfoDialogTool;->DSD_DOP:Ljava/lang/String;

    .line 63
    .line 64
    const-string v0, ": DSD(RAW)"

    .line 65
    .line 66
    iput-object v0, p0, Lcom/auraudio/music/tools/OutPutAudioInfoDialogTool;->DSD_RAW:Ljava/lang/String;

    .line 67
    .line 68
    const-string v0, ": DSD(NATIVE)"

    .line 69
    .line 70
    iput-object v0, p0, Lcom/auraudio/music/tools/OutPutAudioInfoDialogTool;->DSD_NATIVE:Ljava/lang/String;

    .line 71
    .line 72
    return-void
.end method


# virtual methods
.method public showSongInfo(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 9

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    const v1, 0x7f140154

    .line 4
    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    invoke-direct {v0, p1, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v2}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 11
    .line 12
    .line 13
    const v1, 0x7f0d00af

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 17
    .line 18
    .line 19
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 20
    .line 21
    const v3, 0x7f1300b1

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 29
    .line 30
    .line 31
    iget-object v3, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 32
    .line 33
    const v4, 0x7f1304b8

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {v3, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 41
    .line 42
    .line 43
    new-instance p1, Lcom/auraudio/music/tools/OutPutAudioInfoDialogTool$1;

    .line 44
    .line 45
    invoke-direct {p1, p0, v0}, Lcom/auraudio/music/tools/OutPutAudioInfoDialogTool$1;-><init>(Lcom/auraudio/music/tools/OutPutAudioInfoDialogTool;LP6/A;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    const v3, 0x7f0a024b

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    check-cast v3, Landroid/widget/TextView;

    .line 67
    .line 68
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    const-string v5, ": "

    .line 77
    .line 78
    if-eqz v4, :cond_9

    .line 79
    .line 80
    invoke-virtual {v4}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 81
    .line 82
    .line 83
    move-result v6

    .line 84
    const/16 v7, 0xdf

    .line 85
    .line 86
    if-eq v6, v7, :cond_8

    .line 87
    .line 88
    const/16 v7, 0xe1

    .line 89
    .line 90
    if-eq v6, v7, :cond_7

    .line 91
    .line 92
    const/16 v7, 0xe6

    .line 93
    .line 94
    const-string v8, ""

    .line 95
    .line 96
    if-eq v6, v7, :cond_4

    .line 97
    .line 98
    const/16 v7, 0xe3

    .line 99
    .line 100
    if-eq v6, v7, :cond_1

    .line 101
    .line 102
    const/16 v4, 0xe4

    .line 103
    .line 104
    if-eq v6, v4, :cond_0

    .line 105
    .line 106
    goto/16 :goto_2

    .line 107
    .line 108
    :cond_0
    new-instance v4, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    sget-object v6, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 117
    .line 118
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    const-string v6, " "

    .line 122
    .line 123
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    sget-object v6, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 127
    .line 128
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    const-string v6, " HiFi"

    .line 132
    .line 133
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v4

    .line 140
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 141
    .line 142
    .line 143
    goto :goto_2

    .line 144
    :cond_1
    invoke-virtual {v4}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->displayName()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    if-eqz v4, :cond_3

    .line 149
    .line 150
    invoke-virtual {v4, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v6

    .line 154
    if-eqz v6, :cond_2

    .line 155
    .line 156
    goto :goto_0

    .line 157
    :cond_2
    new-instance v6, Ljava/lang/StringBuilder;

    .line 158
    .line 159
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 163
    .line 164
    .line 165
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v4

    .line 172
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 173
    .line 174
    .line 175
    goto :goto_2

    .line 176
    :cond_3
    :goto_0
    const-string v4, ": USB DAC"

    .line 177
    .line 178
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 179
    .line 180
    .line 181
    goto :goto_2

    .line 182
    :cond_4
    invoke-virtual {v4}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->displayName()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v4

    .line 186
    if-eqz v4, :cond_6

    .line 187
    .line 188
    invoke-virtual {v4, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    move-result v6

    .line 192
    if-eqz v6, :cond_5

    .line 193
    .line 194
    goto :goto_1

    .line 195
    :cond_5
    new-instance v6, Ljava/lang/StringBuilder;

    .line 196
    .line 197
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v4

    .line 210
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 211
    .line 212
    .line 213
    goto :goto_2

    .line 214
    :cond_6
    :goto_1
    const-string v4, ": Smart Render"

    .line 215
    .line 216
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 217
    .line 218
    .line 219
    goto :goto_2

    .line 220
    :cond_7
    const-string v4, ": Hiby Magic Device"

    .line 221
    .line 222
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 223
    .line 224
    .line 225
    goto :goto_2

    .line 226
    :cond_8
    invoke-virtual {v4}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->displayName()Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v4

    .line 230
    new-instance v6, Ljava/lang/StringBuilder;

    .line 231
    .line 232
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 233
    .line 234
    .line 235
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 236
    .line 237
    .line 238
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 239
    .line 240
    .line 241
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v4

    .line 245
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 246
    .line 247
    .line 248
    :cond_9
    :goto_2
    const v3, 0x7f0a0750

    .line 249
    .line 250
    .line 251
    invoke-virtual {p1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 252
    .line 253
    .line 254
    move-result-object v3

    .line 255
    check-cast v3, Landroid/widget/TextView;

    .line 256
    .line 257
    if-nez p2, :cond_a

    .line 258
    .line 259
    const-string v4, ": 0 kHz"

    .line 260
    .line 261
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 262
    .line 263
    .line 264
    goto :goto_3

    .line 265
    :cond_a
    new-instance v4, Ljava/lang/StringBuilder;

    .line 266
    .line 267
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 268
    .line 269
    .line 270
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 271
    .line 272
    .line 273
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getOutputSampleRate()I

    .line 274
    .line 275
    .line 276
    move-result v6

    .line 277
    div-int/lit16 v6, v6, 0x3e8

    .line 278
    .line 279
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 280
    .line 281
    .line 282
    const-string v6, " kHz"

    .line 283
    .line 284
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 285
    .line 286
    .line 287
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object v4

    .line 291
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 292
    .line 293
    .line 294
    :goto_3
    const v3, 0x7f0a00e6

    .line 295
    .line 296
    .line 297
    invoke-virtual {p1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 298
    .line 299
    .line 300
    move-result-object v3

    .line 301
    check-cast v3, Landroid/widget/TextView;

    .line 302
    .line 303
    if-nez p2, :cond_b

    .line 304
    .line 305
    const-string v4, ": 0 bits"

    .line 306
    .line 307
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 308
    .line 309
    .line 310
    goto :goto_5

    .line 311
    :cond_b
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getOutputBits()I

    .line 312
    .line 313
    .line 314
    move-result v4

    .line 315
    new-instance v6, Ljava/lang/StringBuilder;

    .line 316
    .line 317
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 318
    .line 319
    .line 320
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 321
    .line 322
    .line 323
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 324
    .line 325
    .line 326
    if-ne v4, v2, :cond_c

    .line 327
    .line 328
    const-string v4, " bit"

    .line 329
    .line 330
    goto :goto_4

    .line 331
    :cond_c
    const-string v4, " bits"

    .line 332
    .line 333
    :goto_4
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 334
    .line 335
    .line 336
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v4

    .line 340
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 341
    .line 342
    .line 343
    :goto_5
    const v3, 0x7f0a0375

    .line 344
    .line 345
    .line 346
    invoke-virtual {p1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 347
    .line 348
    .line 349
    move-result-object p1

    .line 350
    check-cast p1, Landroid/widget/TextView;

    .line 351
    .line 352
    if-nez p2, :cond_d

    .line 353
    .line 354
    const-string p2, ": 0"

    .line 355
    .line 356
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 357
    .line 358
    .line 359
    goto :goto_6

    .line 360
    :cond_d
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getOutputFormat()I

    .line 361
    .line 362
    .line 363
    move-result p2

    .line 364
    if-eq p2, v2, :cond_11

    .line 365
    .line 366
    const/4 v1, 0x2

    .line 367
    if-eq p2, v1, :cond_10

    .line 368
    .line 369
    const/4 v1, 0x3

    .line 370
    if-eq p2, v1, :cond_f

    .line 371
    .line 372
    const/4 v1, 0x4

    .line 373
    if-eq p2, v1, :cond_e

    .line 374
    .line 375
    goto :goto_6

    .line 376
    :cond_e
    const-string p2, ": DSD(NATIVE)"

    .line 377
    .line 378
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 379
    .line 380
    .line 381
    goto :goto_6

    .line 382
    :cond_f
    const-string p2, ": DSD(RAW)"

    .line 383
    .line 384
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 385
    .line 386
    .line 387
    goto :goto_6

    .line 388
    :cond_10
    const-string p2, ": DSD(DoP)"

    .line 389
    .line 390
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 391
    .line 392
    .line 393
    goto :goto_6

    .line 394
    :cond_11
    const-string p2, ": PCM"

    .line 395
    .line 396
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 397
    .line 398
    .line 399
    :goto_6
    invoke-virtual {v0}, LP6/A;->show()V

    .line 400
    .line 401
    .line 402
    return-void
.end method
