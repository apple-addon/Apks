.class public Lcom/auraudio/music/ui/fragment/R0$h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/R0;->w2(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/R0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/R0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 12

    .line 1
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x1

    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, -0x1

    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 11
    .line 12
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 13
    .line 14
    .line 15
    move-result-wide v3

    .line 16
    invoke-static {p1, v3, v4}, Lcom/auraudio/music/ui/fragment/R0;->P1(Lcom/auraudio/music/ui/fragment/R0;J)J

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 20
    .line 21
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    invoke-static {p1, v3}, Lcom/auraudio/music/ui/fragment/R0;->S1(Lcom/auraudio/music/ui/fragment/R0;F)F

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 29
    .line 30
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 31
    .line 32
    .line 33
    move-result p2

    .line 34
    invoke-static {p1, p2}, Lcom/auraudio/music/ui/fragment/R0;->U1(Lcom/auraudio/music/ui/fragment/R0;F)F

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 38
    .line 39
    invoke-static {p1, v1}, Lcom/auraudio/music/ui/fragment/R0;->W1(Lcom/auraudio/music/ui/fragment/R0;Z)Z

    .line 40
    .line 41
    .line 42
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 43
    .line 44
    iget-object p2, p1, Lcom/auraudio/music/ui/fragment/R0;->b:Landroid/widget/ListView;

    .line 45
    .line 46
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->Q1(Lcom/auraudio/music/ui/fragment/R0;)F

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    float-to-int p1, p1

    .line 51
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 52
    .line 53
    invoke-static {v3}, Lcom/auraudio/music/ui/fragment/R0;->T1(Lcom/auraudio/music/ui/fragment/R0;)F

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    float-to-int v3, v3

    .line 58
    invoke-virtual {p2, p1, v3}, Landroid/widget/AbsListView;->pointToPosition(II)I

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    if-ne p1, v2, :cond_8

    .line 63
    .line 64
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 65
    .line 66
    invoke-static {p1, v0}, Lcom/auraudio/music/ui/fragment/R0;->W1(Lcom/auraudio/music/ui/fragment/R0;Z)Z

    .line 67
    .line 68
    .line 69
    goto/16 :goto_0

    .line 70
    .line 71
    :cond_0
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    const/4 v3, 0x2

    .line 76
    const-wide/16 v4, 0x15e

    .line 77
    .line 78
    const-string v6, ""

    .line 79
    .line 80
    const/high16 v7, 0x41a00000    # 20.0f

    .line 81
    .line 82
    if-ne p1, v3, :cond_4

    .line 83
    .line 84
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 85
    .line 86
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->V1(Lcom/auraudio/music/ui/fragment/R0;)Z

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    if-eqz p1, :cond_8

    .line 91
    .line 92
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 93
    .line 94
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->u1(Lcom/auraudio/music/ui/fragment/R0;)Z

    .line 95
    .line 96
    .line 97
    move-result p1

    .line 98
    if-nez p1, :cond_8

    .line 99
    .line 100
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 101
    .line 102
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 103
    .line 104
    .line 105
    move-result-wide v8

    .line 106
    invoke-static {p1, v8, v9}, Lcom/auraudio/music/ui/fragment/R0;->Z1(Lcom/auraudio/music/ui/fragment/R0;J)J

    .line 107
    .line 108
    .line 109
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 110
    .line 111
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->X1(Lcom/auraudio/music/ui/fragment/R0;)J

    .line 112
    .line 113
    .line 114
    move-result-wide v8

    .line 115
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 116
    .line 117
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->O1(Lcom/auraudio/music/ui/fragment/R0;)J

    .line 118
    .line 119
    .line 120
    move-result-wide v10

    .line 121
    sub-long/2addr v8, v10

    .line 122
    cmp-long p1, v8, v4

    .line 123
    .line 124
    if-lez p1, :cond_8

    .line 125
    .line 126
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 127
    .line 128
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 129
    .line 130
    .line 131
    move-result v0

    .line 132
    invoke-static {p1, v0}, Lcom/auraudio/music/ui/fragment/R0;->b2(Lcom/auraudio/music/ui/fragment/R0;F)F

    .line 133
    .line 134
    .line 135
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 136
    .line 137
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 138
    .line 139
    .line 140
    move-result p2

    .line 141
    invoke-static {p1, p2}, Lcom/auraudio/music/ui/fragment/R0;->e2(Lcom/auraudio/music/ui/fragment/R0;F)F

    .line 142
    .line 143
    .line 144
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 145
    .line 146
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->a2(Lcom/auraudio/music/ui/fragment/R0;)F

    .line 147
    .line 148
    .line 149
    move-result p1

    .line 150
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 151
    .line 152
    invoke-static {p2}, Lcom/auraudio/music/ui/fragment/R0;->Q1(Lcom/auraudio/music/ui/fragment/R0;)F

    .line 153
    .line 154
    .line 155
    move-result p2

    .line 156
    sub-float/2addr p1, p2

    .line 157
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 158
    .line 159
    .line 160
    move-result p1

    .line 161
    cmpg-float p1, p1, v7

    .line 162
    .line 163
    if-gez p1, :cond_8

    .line 164
    .line 165
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 166
    .line 167
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->c2(Lcom/auraudio/music/ui/fragment/R0;)F

    .line 168
    .line 169
    .line 170
    move-result p1

    .line 171
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 172
    .line 173
    invoke-static {p2}, Lcom/auraudio/music/ui/fragment/R0;->T1(Lcom/auraudio/music/ui/fragment/R0;)F

    .line 174
    .line 175
    .line 176
    move-result p2

    .line 177
    sub-float/2addr p1, p2

    .line 178
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 179
    .line 180
    .line 181
    move-result p1

    .line 182
    cmpg-float p1, p1, v7

    .line 183
    .line 184
    if-gez p1, :cond_8

    .line 185
    .line 186
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 187
    .line 188
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->s1(Lcom/auraudio/music/ui/fragment/R0;)Z

    .line 189
    .line 190
    .line 191
    move-result p1

    .line 192
    if-nez p1, :cond_2

    .line 193
    .line 194
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 195
    .line 196
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->u1(Lcom/auraudio/music/ui/fragment/R0;)Z

    .line 197
    .line 198
    .line 199
    move-result p1

    .line 200
    if-nez p1, :cond_8

    .line 201
    .line 202
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 203
    .line 204
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->x1(Lcom/auraudio/music/ui/fragment/R0;)Landroid/widget/TextView;

    .line 205
    .line 206
    .line 207
    move-result-object p1

    .line 208
    invoke-virtual {p1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 209
    .line 210
    .line 211
    move-result-object p1

    .line 212
    invoke-virtual {p1, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    move-result p1

    .line 216
    if-nez p1, :cond_8

    .line 217
    .line 218
    new-instance p1, Ljava/io/File;

    .line 219
    .line 220
    invoke-static {}, Lcom/auraudio/music/tools/FileExplorer;->getInstance()Lcom/auraudio/music/tools/FileExplorer;

    .line 221
    .line 222
    .line 223
    move-result-object p2

    .line 224
    invoke-virtual {p2}, Lcom/auraudio/music/tools/FileExplorer;->getCurrentDirName()Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object p2

    .line 228
    invoke-direct {p1, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {p1}, Ljava/io/File;->canRead()Z

    .line 232
    .line 233
    .line 234
    move-result p1

    .line 235
    if-eqz p1, :cond_8

    .line 236
    .line 237
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 238
    .line 239
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 240
    .line 241
    iget-object p2, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->mDialog:LP6/A;

    .line 242
    .line 243
    if-nez p2, :cond_1

    .line 244
    .line 245
    new-instance p2, Ljava/io/File;

    .line 246
    .line 247
    invoke-static {}, Lcom/auraudio/music/tools/FileExplorer;->getInstance()Lcom/auraudio/music/tools/FileExplorer;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    invoke-virtual {v0}, Lcom/auraudio/music/tools/FileExplorer;->getCurrentDirName()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    invoke-direct {p2, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 256
    .line 257
    .line 258
    invoke-virtual {p1, v2, p2}, Lcom/auraudio/music/ui/adapters/FileAdapter;->showOptionMenu(ILjava/io/File;)V

    .line 259
    .line 260
    .line 261
    goto/16 :goto_0

    .line 262
    .line 263
    :cond_1
    invoke-virtual {p2}, Landroid/app/Dialog;->isShowing()Z

    .line 264
    .line 265
    .line 266
    move-result p1

    .line 267
    if-nez p1, :cond_8

    .line 268
    .line 269
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 270
    .line 271
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 272
    .line 273
    new-instance p2, Ljava/io/File;

    .line 274
    .line 275
    invoke-static {}, Lcom/auraudio/music/tools/FileExplorer;->getInstance()Lcom/auraudio/music/tools/FileExplorer;

    .line 276
    .line 277
    .line 278
    move-result-object v0

    .line 279
    invoke-virtual {v0}, Lcom/auraudio/music/tools/FileExplorer;->getCurrentDirName()Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object v0

    .line 283
    invoke-direct {p2, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 284
    .line 285
    .line 286
    invoke-virtual {p1, v2, p2}, Lcom/auraudio/music/ui/adapters/FileAdapter;->showOptionMenu(ILjava/io/File;)V

    .line 287
    .line 288
    .line 289
    goto/16 :goto_0

    .line 290
    .line 291
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 292
    .line 293
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->u1(Lcom/auraudio/music/ui/fragment/R0;)Z

    .line 294
    .line 295
    .line 296
    move-result p1

    .line 297
    if-nez p1, :cond_8

    .line 298
    .line 299
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 300
    .line 301
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->x1(Lcom/auraudio/music/ui/fragment/R0;)Landroid/widget/TextView;

    .line 302
    .line 303
    .line 304
    move-result-object p1

    .line 305
    invoke-virtual {p1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 306
    .line 307
    .line 308
    move-result-object p1

    .line 309
    invoke-virtual {p1, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 310
    .line 311
    .line 312
    move-result p1

    .line 313
    if-nez p1, :cond_8

    .line 314
    .line 315
    new-instance p1, Ljava/io/File;

    .line 316
    .line 317
    sget-object p2, Lcom/auraudio/music/ui/fragment/R0;->X:Ljava/lang/String;

    .line 318
    .line 319
    invoke-direct {p1, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 320
    .line 321
    .line 322
    invoke-virtual {p1}, Ljava/io/File;->canRead()Z

    .line 323
    .line 324
    .line 325
    move-result p1

    .line 326
    if-eqz p1, :cond_8

    .line 327
    .line 328
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 329
    .line 330
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 331
    .line 332
    iget-object p2, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->mDialog:LP6/A;

    .line 333
    .line 334
    if-nez p2, :cond_3

    .line 335
    .line 336
    new-instance p2, Ljava/io/File;

    .line 337
    .line 338
    sget-object v0, Lcom/auraudio/music/ui/fragment/R0;->X:Ljava/lang/String;

    .line 339
    .line 340
    invoke-direct {p2, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 341
    .line 342
    .line 343
    invoke-virtual {p1, v2, p2}, Lcom/auraudio/music/ui/adapters/FileAdapter;->showOptionMenu(ILjava/io/File;)V

    .line 344
    .line 345
    .line 346
    goto/16 :goto_0

    .line 347
    .line 348
    :cond_3
    invoke-virtual {p2}, Landroid/app/Dialog;->isShowing()Z

    .line 349
    .line 350
    .line 351
    move-result p1

    .line 352
    if-nez p1, :cond_8

    .line 353
    .line 354
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 355
    .line 356
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 357
    .line 358
    new-instance p2, Ljava/io/File;

    .line 359
    .line 360
    sget-object v0, Lcom/auraudio/music/ui/fragment/R0;->X:Ljava/lang/String;

    .line 361
    .line 362
    invoke-direct {p2, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 363
    .line 364
    .line 365
    invoke-virtual {p1, v2, p2}, Lcom/auraudio/music/ui/adapters/FileAdapter;->showOptionMenu(ILjava/io/File;)V

    .line 366
    .line 367
    .line 368
    goto/16 :goto_0

    .line 369
    .line 370
    :cond_4
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    .line 371
    .line 372
    .line 373
    move-result p1

    .line 374
    if-ne p1, v0, :cond_8

    .line 375
    .line 376
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 377
    .line 378
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->V1(Lcom/auraudio/music/ui/fragment/R0;)Z

    .line 379
    .line 380
    .line 381
    move-result p1

    .line 382
    if-eqz p1, :cond_8

    .line 383
    .line 384
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 385
    .line 386
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->u1(Lcom/auraudio/music/ui/fragment/R0;)Z

    .line 387
    .line 388
    .line 389
    move-result p1

    .line 390
    if-nez p1, :cond_8

    .line 391
    .line 392
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 393
    .line 394
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 395
    .line 396
    .line 397
    move-result-wide v8

    .line 398
    invoke-static {p1, v8, v9}, Lcom/auraudio/music/ui/fragment/R0;->Z1(Lcom/auraudio/music/ui/fragment/R0;J)J

    .line 399
    .line 400
    .line 401
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 402
    .line 403
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->X1(Lcom/auraudio/music/ui/fragment/R0;)J

    .line 404
    .line 405
    .line 406
    move-result-wide v8

    .line 407
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 408
    .line 409
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->O1(Lcom/auraudio/music/ui/fragment/R0;)J

    .line 410
    .line 411
    .line 412
    move-result-wide v10

    .line 413
    sub-long/2addr v8, v10

    .line 414
    cmp-long p1, v8, v4

    .line 415
    .line 416
    if-lez p1, :cond_8

    .line 417
    .line 418
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 419
    .line 420
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 421
    .line 422
    .line 423
    move-result v0

    .line 424
    invoke-static {p1, v0}, Lcom/auraudio/music/ui/fragment/R0;->b2(Lcom/auraudio/music/ui/fragment/R0;F)F

    .line 425
    .line 426
    .line 427
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 428
    .line 429
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 430
    .line 431
    .line 432
    move-result p2

    .line 433
    invoke-static {p1, p2}, Lcom/auraudio/music/ui/fragment/R0;->e2(Lcom/auraudio/music/ui/fragment/R0;F)F

    .line 434
    .line 435
    .line 436
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 437
    .line 438
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->a2(Lcom/auraudio/music/ui/fragment/R0;)F

    .line 439
    .line 440
    .line 441
    move-result p1

    .line 442
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 443
    .line 444
    invoke-static {p2}, Lcom/auraudio/music/ui/fragment/R0;->Q1(Lcom/auraudio/music/ui/fragment/R0;)F

    .line 445
    .line 446
    .line 447
    move-result p2

    .line 448
    sub-float/2addr p1, p2

    .line 449
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 450
    .line 451
    .line 452
    move-result p1

    .line 453
    cmpg-float p1, p1, v7

    .line 454
    .line 455
    if-gez p1, :cond_8

    .line 456
    .line 457
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 458
    .line 459
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->c2(Lcom/auraudio/music/ui/fragment/R0;)F

    .line 460
    .line 461
    .line 462
    move-result p1

    .line 463
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 464
    .line 465
    invoke-static {p2}, Lcom/auraudio/music/ui/fragment/R0;->T1(Lcom/auraudio/music/ui/fragment/R0;)F

    .line 466
    .line 467
    .line 468
    move-result p2

    .line 469
    sub-float/2addr p1, p2

    .line 470
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 471
    .line 472
    .line 473
    move-result p1

    .line 474
    cmpg-float p1, p1, v7

    .line 475
    .line 476
    if-gez p1, :cond_8

    .line 477
    .line 478
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 479
    .line 480
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->s1(Lcom/auraudio/music/ui/fragment/R0;)Z

    .line 481
    .line 482
    .line 483
    move-result p1

    .line 484
    if-nez p1, :cond_6

    .line 485
    .line 486
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 487
    .line 488
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->u1(Lcom/auraudio/music/ui/fragment/R0;)Z

    .line 489
    .line 490
    .line 491
    move-result p1

    .line 492
    if-nez p1, :cond_8

    .line 493
    .line 494
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 495
    .line 496
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->x1(Lcom/auraudio/music/ui/fragment/R0;)Landroid/widget/TextView;

    .line 497
    .line 498
    .line 499
    move-result-object p1

    .line 500
    invoke-virtual {p1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 501
    .line 502
    .line 503
    move-result-object p1

    .line 504
    invoke-virtual {p1, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 505
    .line 506
    .line 507
    move-result p1

    .line 508
    if-nez p1, :cond_8

    .line 509
    .line 510
    new-instance p1, Ljava/io/File;

    .line 511
    .line 512
    invoke-static {}, Lcom/auraudio/music/tools/FileExplorer;->getInstance()Lcom/auraudio/music/tools/FileExplorer;

    .line 513
    .line 514
    .line 515
    move-result-object p2

    .line 516
    invoke-virtual {p2}, Lcom/auraudio/music/tools/FileExplorer;->getCurrentDirName()Ljava/lang/String;

    .line 517
    .line 518
    .line 519
    move-result-object p2

    .line 520
    invoke-direct {p1, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 521
    .line 522
    .line 523
    invoke-virtual {p1}, Ljava/io/File;->canRead()Z

    .line 524
    .line 525
    .line 526
    move-result p1

    .line 527
    if-eqz p1, :cond_8

    .line 528
    .line 529
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 530
    .line 531
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 532
    .line 533
    iget-object p2, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->mDialog:LP6/A;

    .line 534
    .line 535
    if-nez p2, :cond_5

    .line 536
    .line 537
    new-instance p2, Ljava/io/File;

    .line 538
    .line 539
    invoke-static {}, Lcom/auraudio/music/tools/FileExplorer;->getInstance()Lcom/auraudio/music/tools/FileExplorer;

    .line 540
    .line 541
    .line 542
    move-result-object v0

    .line 543
    invoke-virtual {v0}, Lcom/auraudio/music/tools/FileExplorer;->getCurrentDirName()Ljava/lang/String;

    .line 544
    .line 545
    .line 546
    move-result-object v0

    .line 547
    invoke-direct {p2, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 548
    .line 549
    .line 550
    invoke-virtual {p1, v2, p2}, Lcom/auraudio/music/ui/adapters/FileAdapter;->showOptionMenu(ILjava/io/File;)V

    .line 551
    .line 552
    .line 553
    goto :goto_0

    .line 554
    :cond_5
    invoke-virtual {p2}, Landroid/app/Dialog;->isShowing()Z

    .line 555
    .line 556
    .line 557
    move-result p1

    .line 558
    if-nez p1, :cond_8

    .line 559
    .line 560
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 561
    .line 562
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 563
    .line 564
    new-instance p2, Ljava/io/File;

    .line 565
    .line 566
    invoke-static {}, Lcom/auraudio/music/tools/FileExplorer;->getInstance()Lcom/auraudio/music/tools/FileExplorer;

    .line 567
    .line 568
    .line 569
    move-result-object v0

    .line 570
    invoke-virtual {v0}, Lcom/auraudio/music/tools/FileExplorer;->getCurrentDirName()Ljava/lang/String;

    .line 571
    .line 572
    .line 573
    move-result-object v0

    .line 574
    invoke-direct {p2, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 575
    .line 576
    .line 577
    invoke-virtual {p1, v2, p2}, Lcom/auraudio/music/ui/adapters/FileAdapter;->showOptionMenu(ILjava/io/File;)V

    .line 578
    .line 579
    .line 580
    goto :goto_0

    .line 581
    :cond_6
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 582
    .line 583
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->u1(Lcom/auraudio/music/ui/fragment/R0;)Z

    .line 584
    .line 585
    .line 586
    move-result p1

    .line 587
    if-nez p1, :cond_8

    .line 588
    .line 589
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 590
    .line 591
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/R0;->x1(Lcom/auraudio/music/ui/fragment/R0;)Landroid/widget/TextView;

    .line 592
    .line 593
    .line 594
    move-result-object p1

    .line 595
    invoke-virtual {p1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 596
    .line 597
    .line 598
    move-result-object p1

    .line 599
    invoke-virtual {p1, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 600
    .line 601
    .line 602
    move-result p1

    .line 603
    if-nez p1, :cond_8

    .line 604
    .line 605
    new-instance p1, Ljava/io/File;

    .line 606
    .line 607
    sget-object p2, Lcom/auraudio/music/ui/fragment/R0;->X:Ljava/lang/String;

    .line 608
    .line 609
    invoke-direct {p1, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 610
    .line 611
    .line 612
    invoke-virtual {p1}, Ljava/io/File;->canRead()Z

    .line 613
    .line 614
    .line 615
    move-result p1

    .line 616
    if-eqz p1, :cond_8

    .line 617
    .line 618
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 619
    .line 620
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 621
    .line 622
    iget-object p2, p1, Lcom/auraudio/music/ui/adapters/FileAdapter;->mDialog:LP6/A;

    .line 623
    .line 624
    if-nez p2, :cond_7

    .line 625
    .line 626
    new-instance p2, Ljava/io/File;

    .line 627
    .line 628
    sget-object v0, Lcom/auraudio/music/ui/fragment/R0;->X:Ljava/lang/String;

    .line 629
    .line 630
    invoke-direct {p2, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 631
    .line 632
    .line 633
    invoke-virtual {p1, v2, p2}, Lcom/auraudio/music/ui/adapters/FileAdapter;->showOptionMenu(ILjava/io/File;)V

    .line 634
    .line 635
    .line 636
    goto :goto_0

    .line 637
    :cond_7
    invoke-virtual {p2}, Landroid/app/Dialog;->isShowing()Z

    .line 638
    .line 639
    .line 640
    move-result p1

    .line 641
    if-nez p1, :cond_8

    .line 642
    .line 643
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$h;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 644
    .line 645
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 646
    .line 647
    new-instance p2, Ljava/io/File;

    .line 648
    .line 649
    sget-object v0, Lcom/auraudio/music/ui/fragment/R0;->X:Ljava/lang/String;

    .line 650
    .line 651
    invoke-direct {p2, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 652
    .line 653
    .line 654
    invoke-virtual {p1, v2, p2}, Lcom/auraudio/music/ui/adapters/FileAdapter;->showOptionMenu(ILjava/io/File;)V

    .line 655
    .line 656
    .line 657
    :cond_8
    :goto_0
    return v1
.end method
