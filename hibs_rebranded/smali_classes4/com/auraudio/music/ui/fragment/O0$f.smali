.class public Lcom/auraudio/music/ui/fragment/O0$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/O0;->c2(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/O0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/O0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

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
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 11
    .line 12
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 13
    .line 14
    .line 15
    move-result-wide v3

    .line 16
    invoke-static {p1, v3, v4}, Lcom/auraudio/music/ui/fragment/O0;->y1(Lcom/auraudio/music/ui/fragment/O0;J)J

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 20
    .line 21
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    invoke-static {p1, v3}, Lcom/auraudio/music/ui/fragment/O0;->A1(Lcom/auraudio/music/ui/fragment/O0;F)F

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 29
    .line 30
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 31
    .line 32
    .line 33
    move-result p2

    .line 34
    invoke-static {p1, p2}, Lcom/auraudio/music/ui/fragment/O0;->C1(Lcom/auraudio/music/ui/fragment/O0;F)F

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 38
    .line 39
    invoke-static {p1, v1}, Lcom/auraudio/music/ui/fragment/O0;->F1(Lcom/auraudio/music/ui/fragment/O0;Z)Z

    .line 40
    .line 41
    .line 42
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 43
    .line 44
    iget-object p2, p1, Lcom/auraudio/music/ui/fragment/O0;->b:Landroid/widget/ListView;

    .line 45
    .line 46
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/O0;->z1(Lcom/auraudio/music/ui/fragment/O0;)F

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    float-to-int p1, p1

    .line 51
    iget-object v3, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 52
    .line 53
    invoke-static {v3}, Lcom/auraudio/music/ui/fragment/O0;->B1(Lcom/auraudio/music/ui/fragment/O0;)F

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
    if-ne p1, v2, :cond_4

    .line 63
    .line 64
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 65
    .line 66
    invoke-static {p1, v0}, Lcom/auraudio/music/ui/fragment/O0;->F1(Lcom/auraudio/music/ui/fragment/O0;Z)Z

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
    const-string v4, ""

    .line 77
    .line 78
    const-wide/16 v5, 0x15e

    .line 79
    .line 80
    const/high16 v7, 0x41a00000    # 20.0f

    .line 81
    .line 82
    if-ne p1, v3, :cond_2

    .line 83
    .line 84
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 85
    .line 86
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/O0;->E1(Lcom/auraudio/music/ui/fragment/O0;)Z

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    if-eqz p1, :cond_4

    .line 91
    .line 92
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 93
    .line 94
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/O0;->G1(Lcom/auraudio/music/ui/fragment/O0;)Z

    .line 95
    .line 96
    .line 97
    move-result p1

    .line 98
    if-nez p1, :cond_4

    .line 99
    .line 100
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 101
    .line 102
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 103
    .line 104
    .line 105
    move-result-wide v8

    .line 106
    invoke-static {p1, v8, v9}, Lcom/auraudio/music/ui/fragment/O0;->M1(Lcom/auraudio/music/ui/fragment/O0;J)J

    .line 107
    .line 108
    .line 109
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 110
    .line 111
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/O0;->H1(Lcom/auraudio/music/ui/fragment/O0;)J

    .line 112
    .line 113
    .line 114
    move-result-wide v8

    .line 115
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 116
    .line 117
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/O0;->x1(Lcom/auraudio/music/ui/fragment/O0;)J

    .line 118
    .line 119
    .line 120
    move-result-wide v10

    .line 121
    sub-long/2addr v8, v10

    .line 122
    cmp-long p1, v8, v5

    .line 123
    .line 124
    if-lez p1, :cond_4

    .line 125
    .line 126
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 127
    .line 128
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 129
    .line 130
    .line 131
    move-result v0

    .line 132
    invoke-static {p1, v0}, Lcom/auraudio/music/ui/fragment/O0;->O1(Lcom/auraudio/music/ui/fragment/O0;F)F

    .line 133
    .line 134
    .line 135
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 136
    .line 137
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 138
    .line 139
    .line 140
    move-result p2

    .line 141
    invoke-static {p1, p2}, Lcom/auraudio/music/ui/fragment/O0;->Q1(Lcom/auraudio/music/ui/fragment/O0;F)F

    .line 142
    .line 143
    .line 144
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 145
    .line 146
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/O0;->N1(Lcom/auraudio/music/ui/fragment/O0;)F

    .line 147
    .line 148
    .line 149
    move-result p1

    .line 150
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 151
    .line 152
    invoke-static {p2}, Lcom/auraudio/music/ui/fragment/O0;->z1(Lcom/auraudio/music/ui/fragment/O0;)F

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
    if-gez p1, :cond_4

    .line 164
    .line 165
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 166
    .line 167
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/O0;->P1(Lcom/auraudio/music/ui/fragment/O0;)F

    .line 168
    .line 169
    .line 170
    move-result p1

    .line 171
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 172
    .line 173
    invoke-static {p2}, Lcom/auraudio/music/ui/fragment/O0;->B1(Lcom/auraudio/music/ui/fragment/O0;)F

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
    if-gez p1, :cond_4

    .line 185
    .line 186
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 187
    .line 188
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/O0;->G1(Lcom/auraudio/music/ui/fragment/O0;)Z

    .line 189
    .line 190
    .line 191
    move-result p1

    .line 192
    if-nez p1, :cond_4

    .line 193
    .line 194
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 195
    .line 196
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/O0;->X1(Lcom/auraudio/music/ui/fragment/O0;)Landroid/widget/TextView;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    invoke-virtual {p1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 201
    .line 202
    .line 203
    move-result-object p1

    .line 204
    invoke-virtual {p1, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    move-result p1

    .line 208
    if-nez p1, :cond_4

    .line 209
    .line 210
    new-instance p1, Ljava/io/File;

    .line 211
    .line 212
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 213
    .line 214
    invoke-static {p2}, Lcom/auraudio/music/ui/fragment/O0;->S1(Lcom/auraudio/music/ui/fragment/O0;)Lcom/auraudio/music/tools/FileExplorer;

    .line 215
    .line 216
    .line 217
    move-result-object p2

    .line 218
    invoke-virtual {p2}, Lcom/auraudio/music/tools/FileExplorer;->getCurrentDirName()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object p2

    .line 222
    invoke-direct {p1, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {p1}, Ljava/io/File;->canRead()Z

    .line 226
    .line 227
    .line 228
    move-result p1

    .line 229
    if-eqz p1, :cond_4

    .line 230
    .line 231
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 232
    .line 233
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/O0;->d:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 234
    .line 235
    iget-object p2, p1, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mDialog:LP6/A;

    .line 236
    .line 237
    if-nez p2, :cond_1

    .line 238
    .line 239
    new-instance p2, Ljava/io/File;

    .line 240
    .line 241
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 242
    .line 243
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/O0;->S1(Lcom/auraudio/music/ui/fragment/O0;)Lcom/auraudio/music/tools/FileExplorer;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    invoke-virtual {v0}, Lcom/auraudio/music/tools/FileExplorer;->getCurrentDirName()Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    invoke-direct {p2, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 252
    .line 253
    .line 254
    invoke-virtual {p1, v2, p2}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->showOptionMenu(ILjava/io/File;)V

    .line 255
    .line 256
    .line 257
    goto/16 :goto_0

    .line 258
    .line 259
    :cond_1
    invoke-virtual {p2}, Landroid/app/Dialog;->isShowing()Z

    .line 260
    .line 261
    .line 262
    move-result p1

    .line 263
    if-nez p1, :cond_4

    .line 264
    .line 265
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 266
    .line 267
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/O0;->d:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 268
    .line 269
    new-instance p2, Ljava/io/File;

    .line 270
    .line 271
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 272
    .line 273
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/O0;->S1(Lcom/auraudio/music/ui/fragment/O0;)Lcom/auraudio/music/tools/FileExplorer;

    .line 274
    .line 275
    .line 276
    move-result-object v0

    .line 277
    invoke-virtual {v0}, Lcom/auraudio/music/tools/FileExplorer;->getCurrentDirName()Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v0

    .line 281
    invoke-direct {p2, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    invoke-virtual {p1, v2, p2}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->showOptionMenu(ILjava/io/File;)V

    .line 285
    .line 286
    .line 287
    goto/16 :goto_0

    .line 288
    .line 289
    :cond_2
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    .line 290
    .line 291
    .line 292
    move-result p1

    .line 293
    if-ne p1, v0, :cond_4

    .line 294
    .line 295
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 296
    .line 297
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/O0;->E1(Lcom/auraudio/music/ui/fragment/O0;)Z

    .line 298
    .line 299
    .line 300
    move-result p1

    .line 301
    if-eqz p1, :cond_4

    .line 302
    .line 303
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 304
    .line 305
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/O0;->G1(Lcom/auraudio/music/ui/fragment/O0;)Z

    .line 306
    .line 307
    .line 308
    move-result p1

    .line 309
    if-nez p1, :cond_4

    .line 310
    .line 311
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 312
    .line 313
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 314
    .line 315
    .line 316
    move-result-wide v8

    .line 317
    invoke-static {p1, v8, v9}, Lcom/auraudio/music/ui/fragment/O0;->M1(Lcom/auraudio/music/ui/fragment/O0;J)J

    .line 318
    .line 319
    .line 320
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 321
    .line 322
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/O0;->H1(Lcom/auraudio/music/ui/fragment/O0;)J

    .line 323
    .line 324
    .line 325
    move-result-wide v8

    .line 326
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 327
    .line 328
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/O0;->x1(Lcom/auraudio/music/ui/fragment/O0;)J

    .line 329
    .line 330
    .line 331
    move-result-wide v10

    .line 332
    sub-long/2addr v8, v10

    .line 333
    cmp-long p1, v8, v5

    .line 334
    .line 335
    if-lez p1, :cond_4

    .line 336
    .line 337
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 338
    .line 339
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 340
    .line 341
    .line 342
    move-result v0

    .line 343
    invoke-static {p1, v0}, Lcom/auraudio/music/ui/fragment/O0;->O1(Lcom/auraudio/music/ui/fragment/O0;F)F

    .line 344
    .line 345
    .line 346
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 347
    .line 348
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 349
    .line 350
    .line 351
    move-result p2

    .line 352
    invoke-static {p1, p2}, Lcom/auraudio/music/ui/fragment/O0;->Q1(Lcom/auraudio/music/ui/fragment/O0;F)F

    .line 353
    .line 354
    .line 355
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 356
    .line 357
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/O0;->N1(Lcom/auraudio/music/ui/fragment/O0;)F

    .line 358
    .line 359
    .line 360
    move-result p1

    .line 361
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 362
    .line 363
    invoke-static {p2}, Lcom/auraudio/music/ui/fragment/O0;->z1(Lcom/auraudio/music/ui/fragment/O0;)F

    .line 364
    .line 365
    .line 366
    move-result p2

    .line 367
    sub-float/2addr p1, p2

    .line 368
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 369
    .line 370
    .line 371
    move-result p1

    .line 372
    cmpg-float p1, p1, v7

    .line 373
    .line 374
    if-gez p1, :cond_4

    .line 375
    .line 376
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 377
    .line 378
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/O0;->P1(Lcom/auraudio/music/ui/fragment/O0;)F

    .line 379
    .line 380
    .line 381
    move-result p1

    .line 382
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 383
    .line 384
    invoke-static {p2}, Lcom/auraudio/music/ui/fragment/O0;->B1(Lcom/auraudio/music/ui/fragment/O0;)F

    .line 385
    .line 386
    .line 387
    move-result p2

    .line 388
    sub-float/2addr p1, p2

    .line 389
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 390
    .line 391
    .line 392
    move-result p1

    .line 393
    cmpg-float p1, p1, v7

    .line 394
    .line 395
    if-gez p1, :cond_4

    .line 396
    .line 397
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 398
    .line 399
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/O0;->G1(Lcom/auraudio/music/ui/fragment/O0;)Z

    .line 400
    .line 401
    .line 402
    move-result p1

    .line 403
    if-nez p1, :cond_4

    .line 404
    .line 405
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 406
    .line 407
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/O0;->X1(Lcom/auraudio/music/ui/fragment/O0;)Landroid/widget/TextView;

    .line 408
    .line 409
    .line 410
    move-result-object p1

    .line 411
    invoke-virtual {p1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 412
    .line 413
    .line 414
    move-result-object p1

    .line 415
    invoke-virtual {p1, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 416
    .line 417
    .line 418
    move-result p1

    .line 419
    if-nez p1, :cond_4

    .line 420
    .line 421
    new-instance p1, Ljava/io/File;

    .line 422
    .line 423
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 424
    .line 425
    invoke-static {p2}, Lcom/auraudio/music/ui/fragment/O0;->S1(Lcom/auraudio/music/ui/fragment/O0;)Lcom/auraudio/music/tools/FileExplorer;

    .line 426
    .line 427
    .line 428
    move-result-object p2

    .line 429
    invoke-virtual {p2}, Lcom/auraudio/music/tools/FileExplorer;->getCurrentDirName()Ljava/lang/String;

    .line 430
    .line 431
    .line 432
    move-result-object p2

    .line 433
    invoke-direct {p1, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 434
    .line 435
    .line 436
    invoke-virtual {p1}, Ljava/io/File;->canRead()Z

    .line 437
    .line 438
    .line 439
    move-result p1

    .line 440
    if-eqz p1, :cond_4

    .line 441
    .line 442
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 443
    .line 444
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/O0;->d:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 445
    .line 446
    iget-object p2, p1, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mDialog:LP6/A;

    .line 447
    .line 448
    if-nez p2, :cond_3

    .line 449
    .line 450
    new-instance p2, Ljava/io/File;

    .line 451
    .line 452
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 453
    .line 454
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/O0;->S1(Lcom/auraudio/music/ui/fragment/O0;)Lcom/auraudio/music/tools/FileExplorer;

    .line 455
    .line 456
    .line 457
    move-result-object v0

    .line 458
    invoke-virtual {v0}, Lcom/auraudio/music/tools/FileExplorer;->getCurrentDirName()Ljava/lang/String;

    .line 459
    .line 460
    .line 461
    move-result-object v0

    .line 462
    invoke-direct {p2, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 463
    .line 464
    .line 465
    invoke-virtual {p1, v2, p2}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->showOptionMenu(ILjava/io/File;)V

    .line 466
    .line 467
    .line 468
    goto :goto_0

    .line 469
    :cond_3
    invoke-virtual {p2}, Landroid/app/Dialog;->isShowing()Z

    .line 470
    .line 471
    .line 472
    move-result p1

    .line 473
    if-nez p1, :cond_4

    .line 474
    .line 475
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 476
    .line 477
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/O0;->d:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 478
    .line 479
    new-instance p2, Ljava/io/File;

    .line 480
    .line 481
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/O0$f;->a:Lcom/auraudio/music/ui/fragment/O0;

    .line 482
    .line 483
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/O0;->S1(Lcom/auraudio/music/ui/fragment/O0;)Lcom/auraudio/music/tools/FileExplorer;

    .line 484
    .line 485
    .line 486
    move-result-object v0

    .line 487
    invoke-virtual {v0}, Lcom/auraudio/music/tools/FileExplorer;->getCurrentDirName()Ljava/lang/String;

    .line 488
    .line 489
    .line 490
    move-result-object v0

    .line 491
    invoke-direct {p2, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 492
    .line 493
    .line 494
    invoke-virtual {p1, v2, p2}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->showOptionMenu(ILjava/io/File;)V

    .line 495
    .line 496
    .line 497
    :cond_4
    :goto_0
    return v1
.end method
