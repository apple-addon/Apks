.class public final Lf2/s;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lf2/s$b;
    }
.end annotation


# instance fields
.field public final a:Lf2/q;

.field public final b:Lg2/f;

.field public c:Lf2/s$b;

.field public final d:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lf2/s$b;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Lf2/s$b;

.field public final f:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lf2/s$b;",
            ">;"
        }
    .end annotation
.end field

.field public final g:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Landroidx/constraintlayout/widget/c;",
            ">;"
        }
    .end annotation
.end field

.field public final h:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final i:Landroid/util/SparseIntArray;

.field public j:I

.field public k:I

.field public l:Landroid/view/MotionEvent;

.field public m:Z

.field public n:Z

.field public o:Lf2/q$g;

.field public p:Z

.field public final q:Lf2/y;

.field public r:F

.field public s:F


# direct methods
.method public constructor <init>(Landroid/content/Context;Lf2/q;I)V
    .locals 11

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lf2/s;->b:Lg2/f;

    .line 6
    .line 7
    iput-object v0, p0, Lf2/s;->c:Lf2/s$b;

    .line 8
    .line 9
    new-instance v1, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v1, p0, Lf2/s;->d:Ljava/util/ArrayList;

    .line 15
    .line 16
    iput-object v0, p0, Lf2/s;->e:Lf2/s$b;

    .line 17
    .line 18
    new-instance v2, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v2, p0, Lf2/s;->f:Ljava/util/ArrayList;

    .line 24
    .line 25
    new-instance v2, Landroid/util/SparseArray;

    .line 26
    .line 27
    invoke-direct {v2}, Landroid/util/SparseArray;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v2, p0, Lf2/s;->g:Landroid/util/SparseArray;

    .line 31
    .line 32
    new-instance v2, Ljava/util/HashMap;

    .line 33
    .line 34
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object v2, p0, Lf2/s;->h:Ljava/util/HashMap;

    .line 38
    .line 39
    new-instance v2, Landroid/util/SparseIntArray;

    .line 40
    .line 41
    invoke-direct {v2}, Landroid/util/SparseIntArray;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object v2, p0, Lf2/s;->i:Landroid/util/SparseIntArray;

    .line 45
    .line 46
    const/16 v2, 0x190

    .line 47
    .line 48
    iput v2, p0, Lf2/s;->j:I

    .line 49
    .line 50
    const/4 v2, 0x0

    .line 51
    iput v2, p0, Lf2/s;->k:I

    .line 52
    .line 53
    iput-boolean v2, p0, Lf2/s;->m:Z

    .line 54
    .line 55
    iput-boolean v2, p0, Lf2/s;->n:Z

    .line 56
    .line 57
    iput-object p2, p0, Lf2/s;->a:Lf2/q;

    .line 58
    .line 59
    new-instance v3, Lf2/y;

    .line 60
    .line 61
    invoke-direct {v3, p2}, Lf2/y;-><init>(Lf2/q;)V

    .line 62
    .line 63
    .line 64
    iput-object v3, p0, Lf2/s;->q:Lf2/y;

    .line 65
    .line 66
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getXml(I)Landroid/content/res/XmlResourceParser;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    :try_start_0
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getEventType()I

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    move-object v4, v0

    .line 79
    :goto_0
    const/4 v5, 0x1

    .line 80
    if-eq v3, v5, :cond_8

    .line 81
    .line 82
    if-eqz v3, :cond_6

    .line 83
    .line 84
    const/4 v6, 0x2

    .line 85
    if-eq v3, v6, :cond_0

    .line 86
    .line 87
    goto/16 :goto_4

    .line 88
    .line 89
    :cond_0
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 94
    .line 95
    .line 96
    move-result v7

    .line 97
    const/4 v8, 0x5

    .line 98
    const/4 v9, 0x4

    .line 99
    const/4 v10, -0x1

    .line 100
    sparse-switch v7, :sswitch_data_0

    .line 101
    .line 102
    .line 103
    goto/16 :goto_1

    .line 104
    .line 105
    :sswitch_0
    const-string v5, "include"

    .line 106
    .line 107
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v3

    .line 111
    if-eqz v3, :cond_1

    .line 112
    .line 113
    const/4 v5, 0x6

    .line 114
    goto/16 :goto_2

    .line 115
    .line 116
    :catch_0
    move-exception p1

    .line 117
    goto/16 :goto_5

    .line 118
    .line 119
    :catch_1
    move-exception p1

    .line 120
    goto/16 :goto_6

    .line 121
    .line 122
    :sswitch_1
    const-string v5, "StateSet"

    .line 123
    .line 124
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v3

    .line 128
    if-eqz v3, :cond_1

    .line 129
    .line 130
    move v5, v9

    .line 131
    goto :goto_2

    .line 132
    :sswitch_2
    const-string v5, "MotionScene"

    .line 133
    .line 134
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v3

    .line 138
    if-eqz v3, :cond_1

    .line 139
    .line 140
    move v5, v2

    .line 141
    goto :goto_2

    .line 142
    :sswitch_3
    const-string v5, "OnSwipe"

    .line 143
    .line 144
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v3

    .line 148
    if-eqz v3, :cond_1

    .line 149
    .line 150
    move v5, v6

    .line 151
    goto :goto_2

    .line 152
    :sswitch_4
    const-string v5, "OnClick"

    .line 153
    .line 154
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result v3

    .line 158
    if-eqz v3, :cond_1

    .line 159
    .line 160
    const/4 v5, 0x3

    .line 161
    goto :goto_2

    .line 162
    :sswitch_5
    const-string v6, "Transition"

    .line 163
    .line 164
    invoke-virtual {v3, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v3

    .line 168
    if-eqz v3, :cond_1

    .line 169
    .line 170
    goto :goto_2

    .line 171
    :sswitch_6
    const-string v5, "ViewTransition"

    .line 172
    .line 173
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v3

    .line 177
    if-eqz v3, :cond_1

    .line 178
    .line 179
    const/16 v5, 0x9

    .line 180
    .line 181
    goto :goto_2

    .line 182
    :sswitch_7
    const-string v5, "Include"

    .line 183
    .line 184
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    move-result v3

    .line 188
    if-eqz v3, :cond_1

    .line 189
    .line 190
    const/4 v5, 0x7

    .line 191
    goto :goto_2

    .line 192
    :sswitch_8
    const-string v5, "KeyFrameSet"

    .line 193
    .line 194
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    move-result v3

    .line 198
    if-eqz v3, :cond_1

    .line 199
    .line 200
    const/16 v5, 0x8

    .line 201
    .line 202
    goto :goto_2

    .line 203
    :sswitch_9
    const-string v5, "ConstraintSet"

    .line 204
    .line 205
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result v3

    .line 209
    if-eqz v3, :cond_1

    .line 210
    .line 211
    move v5, v8

    .line 212
    goto :goto_2

    .line 213
    :cond_1
    :goto_1
    move v5, v10

    .line 214
    :goto_2
    packed-switch v5, :pswitch_data_0

    .line 215
    .line 216
    .line 217
    goto/16 :goto_4

    .line 218
    .line 219
    :pswitch_0
    new-instance v3, Lf2/x;

    .line 220
    .line 221
    invoke-direct {v3, p1, p2}, Lf2/x;-><init>(Landroid/content/Context;Landroid/content/res/XmlResourceParser;)V

    .line 222
    .line 223
    .line 224
    iget-object v5, p0, Lf2/s;->q:Lf2/y;

    .line 225
    .line 226
    iget-object v6, v5, Lf2/y;->b:Ljava/util/ArrayList;

    .line 227
    .line 228
    invoke-virtual {v6, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 229
    .line 230
    .line 231
    iput-object v0, v5, Lf2/y;->c:Ljava/util/HashSet;

    .line 232
    .line 233
    iget v5, v3, Lf2/x;->b:I

    .line 234
    .line 235
    if-ne v5, v9, :cond_2

    .line 236
    .line 237
    invoke-static {v3}, Lf2/y;->a(Lf2/x;)V

    .line 238
    .line 239
    .line 240
    goto/16 :goto_4

    .line 241
    .line 242
    :cond_2
    if-ne v5, v8, :cond_7

    .line 243
    .line 244
    invoke-static {v3}, Lf2/y;->a(Lf2/x;)V

    .line 245
    .line 246
    .line 247
    goto/16 :goto_4

    .line 248
    .line 249
    :pswitch_1
    new-instance v3, Lf2/g;

    .line 250
    .line 251
    invoke-direct {v3, p1, p2}, Lf2/g;-><init>(Landroid/content/Context;Landroid/content/res/XmlResourceParser;)V

    .line 252
    .line 253
    .line 254
    if-eqz v4, :cond_7

    .line 255
    .line 256
    iget-object v5, v4, Lf2/s$b;->k:Ljava/util/ArrayList;

    .line 257
    .line 258
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 259
    .line 260
    .line 261
    goto/16 :goto_4

    .line 262
    .line 263
    :pswitch_2
    invoke-virtual {p0, p1, p2}, Lf2/s;->j(Landroid/content/Context;Landroid/content/res/XmlResourceParser;)V

    .line 264
    .line 265
    .line 266
    goto/16 :goto_4

    .line 267
    .line 268
    :pswitch_3
    invoke-virtual {p0, p1, p2}, Lf2/s;->h(Landroid/content/Context;Landroid/content/res/XmlResourceParser;)I

    .line 269
    .line 270
    .line 271
    goto :goto_4

    .line 272
    :pswitch_4
    new-instance v3, Lg2/f;

    .line 273
    .line 274
    invoke-direct {v3, p1, p2}, Lg2/f;-><init>(Landroid/content/Context;Landroid/content/res/XmlResourceParser;)V

    .line 275
    .line 276
    .line 277
    iput-object v3, p0, Lf2/s;->b:Lg2/f;

    .line 278
    .line 279
    goto :goto_4

    .line 280
    :pswitch_5
    if-eqz v4, :cond_7

    .line 281
    .line 282
    new-instance v3, Lf2/s$b$a;

    .line 283
    .line 284
    invoke-direct {v3, p1, v4, p2}, Lf2/s$b$a;-><init>(Landroid/content/Context;Lf2/s$b;Landroid/content/res/XmlResourceParser;)V

    .line 285
    .line 286
    .line 287
    iget-object v5, v4, Lf2/s$b;->m:Ljava/util/ArrayList;

    .line 288
    .line 289
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    goto :goto_4

    .line 293
    :pswitch_6
    if-nez v4, :cond_3

    .line 294
    .line 295
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 296
    .line 297
    .line 298
    move-result-object v3

    .line 299
    invoke-virtual {v3, p3}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getLineNumber()I

    .line 303
    .line 304
    .line 305
    :cond_3
    if-eqz v4, :cond_7

    .line 306
    .line 307
    new-instance v3, Lf2/v;

    .line 308
    .line 309
    iget-object v5, p0, Lf2/s;->a:Lf2/q;

    .line 310
    .line 311
    invoke-direct {v3, p1, v5, p2}, Lf2/v;-><init>(Landroid/content/Context;Lf2/q;Landroid/content/res/XmlResourceParser;)V

    .line 312
    .line 313
    .line 314
    iput-object v3, v4, Lf2/s$b;->l:Lf2/v;

    .line 315
    .line 316
    goto :goto_4

    .line 317
    :pswitch_7
    new-instance v4, Lf2/s$b;

    .line 318
    .line 319
    invoke-direct {v4, p0, p1, p2}, Lf2/s$b;-><init>(Lf2/s;Landroid/content/Context;Landroid/content/res/XmlResourceParser;)V

    .line 320
    .line 321
    .line 322
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 323
    .line 324
    .line 325
    iget-object v3, p0, Lf2/s;->c:Lf2/s$b;

    .line 326
    .line 327
    if-nez v3, :cond_4

    .line 328
    .line 329
    iget-boolean v3, v4, Lf2/s$b;->b:Z

    .line 330
    .line 331
    if-nez v3, :cond_4

    .line 332
    .line 333
    iput-object v4, p0, Lf2/s;->c:Lf2/s$b;

    .line 334
    .line 335
    iget-object v3, v4, Lf2/s$b;->l:Lf2/v;

    .line 336
    .line 337
    if-eqz v3, :cond_4

    .line 338
    .line 339
    iget-boolean v5, p0, Lf2/s;->p:Z

    .line 340
    .line 341
    invoke-virtual {v3, v5}, Lf2/v;->c(Z)V

    .line 342
    .line 343
    .line 344
    :cond_4
    iget-boolean v3, v4, Lf2/s$b;->b:Z

    .line 345
    .line 346
    if-eqz v3, :cond_7

    .line 347
    .line 348
    iget v3, v4, Lf2/s$b;->c:I

    .line 349
    .line 350
    if-ne v3, v10, :cond_5

    .line 351
    .line 352
    iput-object v4, p0, Lf2/s;->e:Lf2/s$b;

    .line 353
    .line 354
    goto :goto_3

    .line 355
    :cond_5
    iget-object v3, p0, Lf2/s;->f:Ljava/util/ArrayList;

    .line 356
    .line 357
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 358
    .line 359
    .line 360
    :goto_3
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 361
    .line 362
    .line 363
    goto :goto_4

    .line 364
    :pswitch_8
    invoke-virtual {p0, p1, p2}, Lf2/s;->k(Landroid/content/Context;Landroid/content/res/XmlResourceParser;)V

    .line 365
    .line 366
    .line 367
    goto :goto_4

    .line 368
    :cond_6
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 369
    .line 370
    .line 371
    :cond_7
    :goto_4
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 372
    .line 373
    .line 374
    move-result v3
    :try_end_0
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 375
    goto/16 :goto_0

    .line 376
    .line 377
    :goto_5
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 378
    .line 379
    .line 380
    goto :goto_7

    .line 381
    :goto_6
    invoke-virtual {p1}, Lorg/xmlpull/v1/XmlPullParserException;->printStackTrace()V

    .line 382
    .line 383
    .line 384
    :cond_8
    :goto_7
    iget-object p1, p0, Lf2/s;->g:Landroid/util/SparseArray;

    .line 385
    .line 386
    new-instance p2, Landroidx/constraintlayout/widget/c;

    .line 387
    .line 388
    invoke-direct {p2}, Landroidx/constraintlayout/widget/c;-><init>()V

    .line 389
    .line 390
    .line 391
    const p3, 0x7f0a07b1

    .line 392
    .line 393
    .line 394
    invoke-virtual {p1, p3, p2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 395
    .line 396
    .line 397
    iget-object p0, p0, Lf2/s;->h:Ljava/util/HashMap;

    .line 398
    .line 399
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 400
    .line 401
    .line 402
    move-result-object p1

    .line 403
    const-string p2, "motion_base"

    .line 404
    .line 405
    invoke-virtual {p0, p2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 406
    .line 407
    .line 408
    return-void

    :sswitch_data_0
    .sparse-switch
        -0x50764adb -> :sswitch_9
        -0x49df9cec -> :sswitch_8
        -0x28fe1378 -> :sswitch_7
        0x3b205fa -> :sswitch_6
        0x100d4975 -> :sswitch_5
        0x12a432c9 -> :sswitch_4
        0x138aac7b -> :sswitch_3
        0x2f487256 -> :sswitch_2
        0x526c4e31 -> :sswitch_1
        0x73c954a8 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final a(ILf2/q;)Z
    .locals 6

    .line 1
    iget-object v0, p0, Lf2/s;->o:Lf2/q$g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_1

    .line 6
    .line 7
    :cond_0
    iget-object v0, p0, Lf2/s;->d:Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_9

    .line 18
    .line 19
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Lf2/s$b;

    .line 24
    .line 25
    iget v2, v1, Lf2/s$b;->n:I

    .line 26
    .line 27
    if-nez v2, :cond_2

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    iget-object v3, p0, Lf2/s;->c:Lf2/s$b;

    .line 31
    .line 32
    const/4 v4, 0x2

    .line 33
    if-ne v3, v1, :cond_3

    .line 34
    .line 35
    iget v3, v3, Lf2/s$b;->r:I

    .line 36
    .line 37
    and-int/2addr v3, v4

    .line 38
    if-eqz v3, :cond_3

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_3
    iget v3, v1, Lf2/s$b;->d:I

    .line 42
    .line 43
    const/4 v5, 0x1

    .line 44
    if-ne p1, v3, :cond_6

    .line 45
    .line 46
    const/4 v3, 0x4

    .line 47
    if-eq v2, v3, :cond_4

    .line 48
    .line 49
    if-ne v2, v4, :cond_6

    .line 50
    .line 51
    :cond_4
    sget-object p0, Lf2/q$j;->FINISHED:Lf2/q$j;

    .line 52
    .line 53
    invoke-virtual {p2, p0}, Lf2/q;->setState(Lf2/q$j;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p2, v1}, Lf2/q;->setTransition(Lf2/s$b;)V

    .line 57
    .line 58
    .line 59
    iget p1, v1, Lf2/s$b;->n:I

    .line 60
    .line 61
    const/high16 v0, 0x3f800000    # 1.0f

    .line 62
    .line 63
    if-ne p1, v3, :cond_5

    .line 64
    .line 65
    invoke-virtual {p2, v0}, Lf2/q;->r(F)V

    .line 66
    .line 67
    .line 68
    const/4 p0, 0x0

    .line 69
    iput-object p0, p2, Lf2/q;->Y0:LA3/i;

    .line 70
    .line 71
    sget-object p0, Lf2/q$j;->SETUP:Lf2/q$j;

    .line 72
    .line 73
    invoke-virtual {p2, p0}, Lf2/q;->setState(Lf2/q$j;)V

    .line 74
    .line 75
    .line 76
    sget-object p0, Lf2/q$j;->MOVING:Lf2/q$j;

    .line 77
    .line 78
    invoke-virtual {p2, p0}, Lf2/q;->setState(Lf2/q$j;)V

    .line 79
    .line 80
    .line 81
    return v5

    .line 82
    :cond_5
    invoke-virtual {p2, v0}, Lf2/q;->setProgress(F)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p2, v5}, Lf2/q;->t(Z)V

    .line 86
    .line 87
    .line 88
    sget-object p1, Lf2/q$j;->SETUP:Lf2/q$j;

    .line 89
    .line 90
    invoke-virtual {p2, p1}, Lf2/q;->setState(Lf2/q$j;)V

    .line 91
    .line 92
    .line 93
    sget-object p1, Lf2/q$j;->MOVING:Lf2/q$j;

    .line 94
    .line 95
    invoke-virtual {p2, p1}, Lf2/q;->setState(Lf2/q$j;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p2, p0}, Lf2/q;->setState(Lf2/q$j;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p2}, Lf2/q;->z()V

    .line 102
    .line 103
    .line 104
    return v5

    .line 105
    :cond_6
    iget v3, v1, Lf2/s$b;->c:I

    .line 106
    .line 107
    if-ne p1, v3, :cond_1

    .line 108
    .line 109
    const/4 v3, 0x3

    .line 110
    if-eq v2, v3, :cond_7

    .line 111
    .line 112
    if-ne v2, v5, :cond_1

    .line 113
    .line 114
    :cond_7
    sget-object p0, Lf2/q$j;->FINISHED:Lf2/q$j;

    .line 115
    .line 116
    invoke-virtual {p2, p0}, Lf2/q;->setState(Lf2/q$j;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p2, v1}, Lf2/q;->setTransition(Lf2/s$b;)V

    .line 120
    .line 121
    .line 122
    iget p1, v1, Lf2/s$b;->n:I

    .line 123
    .line 124
    const/4 v0, 0x0

    .line 125
    if-ne p1, v3, :cond_8

    .line 126
    .line 127
    invoke-virtual {p2, v0}, Lf2/q;->r(F)V

    .line 128
    .line 129
    .line 130
    sget-object p0, Lf2/q$j;->SETUP:Lf2/q$j;

    .line 131
    .line 132
    invoke-virtual {p2, p0}, Lf2/q;->setState(Lf2/q$j;)V

    .line 133
    .line 134
    .line 135
    sget-object p0, Lf2/q$j;->MOVING:Lf2/q$j;

    .line 136
    .line 137
    invoke-virtual {p2, p0}, Lf2/q;->setState(Lf2/q$j;)V

    .line 138
    .line 139
    .line 140
    return v5

    .line 141
    :cond_8
    invoke-virtual {p2, v0}, Lf2/q;->setProgress(F)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {p2, v5}, Lf2/q;->t(Z)V

    .line 145
    .line 146
    .line 147
    sget-object p1, Lf2/q$j;->SETUP:Lf2/q$j;

    .line 148
    .line 149
    invoke-virtual {p2, p1}, Lf2/q;->setState(Lf2/q$j;)V

    .line 150
    .line 151
    .line 152
    sget-object p1, Lf2/q$j;->MOVING:Lf2/q$j;

    .line 153
    .line 154
    invoke-virtual {p2, p1}, Lf2/q;->setState(Lf2/q$j;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {p2, p0}, Lf2/q;->setState(Lf2/q$j;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {p2}, Lf2/q;->z()V

    .line 161
    .line 162
    .line 163
    return v5

    .line 164
    :cond_9
    :goto_1
    const/4 p0, 0x0

    .line 165
    return p0
.end method

.method public final b(I)Landroidx/constraintlayout/widget/c;
    .locals 3

    .line 1
    iget-object v0, p0, Lf2/s;->g:Landroid/util/SparseArray;

    .line 2
    .line 3
    iget-object v1, p0, Lf2/s;->b:Lg2/f;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {v1, p1}, Lg2/f;->a(I)I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, -0x1

    .line 12
    if-eq v1, v2, :cond_0

    .line 13
    .line 14
    move p1, v1

    .line 15
    :cond_0
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-nez v1, :cond_1

    .line 20
    .line 21
    iget-object p0, p0, Lf2/s;->a:Lf2/q;

    .line 22
    .line 23
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-static {p0, p1}, Lf2/a;->b(Landroid/content/Context;I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    const/4 p0, 0x0

    .line 31
    invoke-virtual {v0, p0}, Landroid/util/SparseArray;->keyAt(I)I

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    invoke-virtual {v0, p0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    check-cast p0, Landroidx/constraintlayout/widget/c;

    .line 40
    .line 41
    return-object p0

    .line 42
    :cond_1
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    check-cast p0, Landroidx/constraintlayout/widget/c;

    .line 47
    .line 48
    return-object p0
.end method

.method public final c(Landroid/content/Context;Ljava/lang/String;)I
    .locals 4

    .line 1
    const-string p0, "/"

    .line 2
    .line 3
    invoke-virtual {p2, p0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    const/4 v0, 0x1

    .line 8
    const/4 v1, -0x1

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    const/16 p0, 0x2f

    .line 12
    .line 13
    invoke-virtual {p2, p0}, Ljava/lang/String;->indexOf(I)I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    add-int/2addr p0, v0

    .line 18
    invoke-virtual {p2, p0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const-string v3, "id"

    .line 27
    .line 28
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {v2, p0, v3, p1}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    move p0, v1

    .line 38
    :goto_0
    if-ne p0, v1, :cond_1

    .line 39
    .line 40
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    if-le p1, v0, :cond_1

    .line 45
    .line 46
    invoke-virtual {p2, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-static {p0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    :cond_1
    return p0
.end method

.method public final d()Landroid/view/animation/Interpolator;
    .locals 3

    .line 1
    iget-object v0, p0, Lf2/s;->c:Lf2/s$b;

    .line 2
    .line 3
    iget v1, v0, Lf2/s$b;->e:I

    .line 4
    .line 5
    const/4 v2, -0x2

    .line 6
    if-eq v1, v2, :cond_7

    .line 7
    .line 8
    const/4 p0, -0x1

    .line 9
    if-eq v1, p0, :cond_6

    .line 10
    .line 11
    if-eqz v1, :cond_5

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    if-eq v1, p0, :cond_4

    .line 15
    .line 16
    const/4 p0, 0x2

    .line 17
    if-eq v1, p0, :cond_3

    .line 18
    .line 19
    const/4 p0, 0x4

    .line 20
    if-eq v1, p0, :cond_2

    .line 21
    .line 22
    const/4 p0, 0x5

    .line 23
    if-eq v1, p0, :cond_1

    .line 24
    .line 25
    const/4 p0, 0x6

    .line 26
    if-eq v1, p0, :cond_0

    .line 27
    .line 28
    const/4 p0, 0x0

    .line 29
    return-object p0

    .line 30
    :cond_0
    new-instance p0, Landroid/view/animation/AnticipateInterpolator;

    .line 31
    .line 32
    invoke-direct {p0}, Landroid/view/animation/AnticipateInterpolator;-><init>()V

    .line 33
    .line 34
    .line 35
    return-object p0

    .line 36
    :cond_1
    new-instance p0, Landroid/view/animation/OvershootInterpolator;

    .line 37
    .line 38
    invoke-direct {p0}, Landroid/view/animation/OvershootInterpolator;-><init>()V

    .line 39
    .line 40
    .line 41
    return-object p0

    .line 42
    :cond_2
    new-instance p0, Landroid/view/animation/BounceInterpolator;

    .line 43
    .line 44
    invoke-direct {p0}, Landroid/view/animation/BounceInterpolator;-><init>()V

    .line 45
    .line 46
    .line 47
    return-object p0

    .line 48
    :cond_3
    new-instance p0, Landroid/view/animation/DecelerateInterpolator;

    .line 49
    .line 50
    invoke-direct {p0}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 51
    .line 52
    .line 53
    return-object p0

    .line 54
    :cond_4
    new-instance p0, Landroid/view/animation/AccelerateInterpolator;

    .line 55
    .line 56
    invoke-direct {p0}, Landroid/view/animation/AccelerateInterpolator;-><init>()V

    .line 57
    .line 58
    .line 59
    return-object p0

    .line 60
    :cond_5
    new-instance p0, Landroid/view/animation/AccelerateDecelerateInterpolator;

    .line 61
    .line 62
    invoke-direct {p0}, Landroid/view/animation/AccelerateDecelerateInterpolator;-><init>()V

    .line 63
    .line 64
    .line 65
    return-object p0

    .line 66
    :cond_6
    iget-object p0, v0, Lf2/s$b;->f:Ljava/lang/String;

    .line 67
    .line 68
    invoke-static {p0}, LX1/c;->c(Ljava/lang/String;)LX1/c;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    new-instance v0, Lf2/s$a;

    .line 73
    .line 74
    invoke-direct {v0, p0}, Lf2/s$a;-><init>(LX1/c;)V

    .line 75
    .line 76
    .line 77
    return-object v0

    .line 78
    :cond_7
    iget-object v0, p0, Lf2/s;->a:Lf2/q;

    .line 79
    .line 80
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    iget-object p0, p0, Lf2/s;->c:Lf2/s$b;

    .line 85
    .line 86
    iget p0, p0, Lf2/s$b;->g:I

    .line 87
    .line 88
    invoke-static {v0, p0}, Landroid/view/animation/AnimationUtils;->loadInterpolator(Landroid/content/Context;I)Landroid/view/animation/Interpolator;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    return-object p0
.end method

.method public final e(Lf2/n;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lf2/s;->c:Lf2/s$b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lf2/s;->e:Lf2/s$b;

    .line 6
    .line 7
    if-eqz p0, :cond_1

    .line 8
    .line 9
    iget-object p0, p0, Lf2/s$b;->k:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Lf2/g;

    .line 26
    .line 27
    invoke-virtual {v0, p1}, Lf2/g;->a(Lf2/n;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iget-object p0, v0, Lf2/s$b;->k:Ljava/util/ArrayList;

    .line 32
    .line 33
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Lf2/g;

    .line 48
    .line 49
    invoke-virtual {v0, p1}, Lf2/g;->a(Lf2/n;)V

    .line 50
    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    return-void
.end method

.method public final f()F
    .locals 0

    .line 1
    iget-object p0, p0, Lf2/s;->c:Lf2/s$b;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lf2/s$b;->l:Lf2/v;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    iget p0, p0, Lf2/v;->t:F

    .line 10
    .line 11
    return p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0
.end method

.method public final g()I
    .locals 0

    .line 1
    iget-object p0, p0, Lf2/s;->c:Lf2/s$b;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const/4 p0, -0x1

    .line 6
    return p0

    .line 7
    :cond_0
    iget p0, p0, Lf2/s$b;->d:I

    .line 8
    .line 9
    return p0
.end method

.method public final h(Landroid/content/Context;Landroid/content/res/XmlResourceParser;)I
    .locals 17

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
    const/4 v3, 0x4

    .line 8
    const/4 v4, 0x3

    .line 9
    const/4 v5, 0x2

    .line 10
    const/4 v7, 0x0

    .line 11
    const/4 v8, 0x1

    .line 12
    new-instance v9, Landroidx/constraintlayout/widget/c;

    .line 13
    .line 14
    invoke-direct {v9}, Landroidx/constraintlayout/widget/c;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-boolean v7, v9, Landroidx/constraintlayout/widget/c;->e:Z

    .line 18
    .line 19
    invoke-interface {v2}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeCount()I

    .line 20
    .line 21
    .line 22
    move-result v10

    .line 23
    move v11, v7

    .line 24
    const/4 v12, -0x1

    .line 25
    const/4 v13, -0x1

    .line 26
    :goto_0
    if-ge v11, v10, :cond_9

    .line 27
    .line 28
    invoke-interface {v2, v11}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeName(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v14

    .line 32
    invoke-interface {v2, v11}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v15

    .line 36
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v14}, Ljava/lang/String;->hashCode()I

    .line 40
    .line 41
    .line 42
    move-result v16

    .line 43
    sparse-switch v16, :sswitch_data_0

    .line 44
    .line 45
    .line 46
    :goto_1
    const/4 v6, -0x1

    .line 47
    goto :goto_2

    .line 48
    :sswitch_0
    const-string v6, "id"

    .line 49
    .line 50
    invoke-virtual {v14, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    if-nez v6, :cond_0

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_0
    move v6, v5

    .line 58
    goto :goto_2

    .line 59
    :sswitch_1
    const-string v6, "constraintRotate"

    .line 60
    .line 61
    invoke-virtual {v14, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v6

    .line 65
    if-nez v6, :cond_1

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_1
    move v6, v8

    .line 69
    goto :goto_2

    .line 70
    :sswitch_2
    const-string v6, "deriveConstraintsFrom"

    .line 71
    .line 72
    invoke-virtual {v14, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v6

    .line 76
    if-nez v6, :cond_2

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_2
    move v6, v7

    .line 80
    :goto_2
    packed-switch v6, :pswitch_data_0

    .line 81
    .line 82
    .line 83
    goto/16 :goto_6

    .line 84
    .line 85
    :pswitch_0
    invoke-virtual {v0, v1, v15}, Lf2/s;->c(Landroid/content/Context;Ljava/lang/String;)I

    .line 86
    .line 87
    .line 88
    move-result v12

    .line 89
    const/16 v6, 0x2f

    .line 90
    .line 91
    invoke-virtual {v15, v6}, Ljava/lang/String;->indexOf(I)I

    .line 92
    .line 93
    .line 94
    move-result v6

    .line 95
    if-gez v6, :cond_3

    .line 96
    .line 97
    goto :goto_3

    .line 98
    :cond_3
    add-int/2addr v6, v8

    .line 99
    invoke-virtual {v15, v6}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v15

    .line 103
    :goto_3
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 104
    .line 105
    .line 106
    move-result-object v6

    .line 107
    iget-object v14, v0, Lf2/s;->h:Ljava/util/HashMap;

    .line 108
    .line 109
    invoke-virtual {v14, v15, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    invoke-static {v1, v12}, Lf2/a;->b(Landroid/content/Context;I)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v6

    .line 116
    iput-object v6, v9, Landroidx/constraintlayout/widget/c;->a:Ljava/lang/String;

    .line 117
    .line 118
    goto/16 :goto_6

    .line 119
    .line 120
    :pswitch_1
    :try_start_0
    invoke-static {v15}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 121
    .line 122
    .line 123
    move-result v6

    .line 124
    iput v6, v9, Landroidx/constraintlayout/widget/c;->c:I
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 125
    .line 126
    goto/16 :goto_6

    .line 127
    .line 128
    :catch_0
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v15}, Ljava/lang/String;->hashCode()I

    .line 132
    .line 133
    .line 134
    move-result v6

    .line 135
    sparse-switch v6, :sswitch_data_1

    .line 136
    .line 137
    .line 138
    :goto_4
    const/4 v6, -0x1

    .line 139
    goto :goto_5

    .line 140
    :sswitch_3
    const-string v6, "x_right"

    .line 141
    .line 142
    invoke-virtual {v15, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-result v6

    .line 146
    if-nez v6, :cond_4

    .line 147
    .line 148
    goto :goto_4

    .line 149
    :cond_4
    move v6, v3

    .line 150
    goto :goto_5

    .line 151
    :sswitch_4
    const-string v6, "right"

    .line 152
    .line 153
    invoke-virtual {v15, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v6

    .line 157
    if-nez v6, :cond_5

    .line 158
    .line 159
    goto :goto_4

    .line 160
    :cond_5
    move v6, v4

    .line 161
    goto :goto_5

    .line 162
    :sswitch_5
    const-string v6, "none"

    .line 163
    .line 164
    invoke-virtual {v15, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v6

    .line 168
    if-nez v6, :cond_6

    .line 169
    .line 170
    goto :goto_4

    .line 171
    :cond_6
    move v6, v5

    .line 172
    goto :goto_5

    .line 173
    :sswitch_6
    const-string v6, "left"

    .line 174
    .line 175
    invoke-virtual {v15, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    move-result v6

    .line 179
    if-nez v6, :cond_7

    .line 180
    .line 181
    goto :goto_4

    .line 182
    :cond_7
    move v6, v8

    .line 183
    goto :goto_5

    .line 184
    :sswitch_7
    const-string v6, "x_left"

    .line 185
    .line 186
    invoke-virtual {v15, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result v6

    .line 190
    if-nez v6, :cond_8

    .line 191
    .line 192
    goto :goto_4

    .line 193
    :cond_8
    move v6, v7

    .line 194
    :goto_5
    packed-switch v6, :pswitch_data_1

    .line 195
    .line 196
    .line 197
    goto :goto_6

    .line 198
    :pswitch_2
    iput v4, v9, Landroidx/constraintlayout/widget/c;->c:I

    .line 199
    .line 200
    goto :goto_6

    .line 201
    :pswitch_3
    iput v8, v9, Landroidx/constraintlayout/widget/c;->c:I

    .line 202
    .line 203
    goto :goto_6

    .line 204
    :pswitch_4
    iput v7, v9, Landroidx/constraintlayout/widget/c;->c:I

    .line 205
    .line 206
    goto :goto_6

    .line 207
    :pswitch_5
    iput v5, v9, Landroidx/constraintlayout/widget/c;->c:I

    .line 208
    .line 209
    goto :goto_6

    .line 210
    :pswitch_6
    iput v3, v9, Landroidx/constraintlayout/widget/c;->c:I

    .line 211
    .line 212
    goto :goto_6

    .line 213
    :pswitch_7
    invoke-virtual {v0, v1, v15}, Lf2/s;->c(Landroid/content/Context;Ljava/lang/String;)I

    .line 214
    .line 215
    .line 216
    move-result v13

    .line 217
    :goto_6
    add-int/2addr v11, v8

    .line 218
    goto/16 :goto_0

    .line 219
    .line 220
    :cond_9
    const/4 v6, -0x1

    .line 221
    if-eq v12, v6, :cond_b

    .line 222
    .line 223
    iget-object v3, v0, Lf2/s;->a:Lf2/q;

    .line 224
    .line 225
    iget v3, v3, Lf2/q;->r0:I

    .line 226
    .line 227
    invoke-virtual {v9, v1, v2}, Landroidx/constraintlayout/widget/c;->l(Landroid/content/Context;Landroid/content/res/XmlResourceParser;)V

    .line 228
    .line 229
    .line 230
    if-eq v13, v6, :cond_a

    .line 231
    .line 232
    iget-object v1, v0, Lf2/s;->i:Landroid/util/SparseIntArray;

    .line 233
    .line 234
    invoke-virtual {v1, v12, v13}, Landroid/util/SparseIntArray;->put(II)V

    .line 235
    .line 236
    .line 237
    :cond_a
    iget-object v0, v0, Lf2/s;->g:Landroid/util/SparseArray;

    .line 238
    .line 239
    invoke-virtual {v0, v12, v9}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 240
    .line 241
    .line 242
    :cond_b
    return v12

    .line 243
    :sswitch_data_0
    .sparse-switch
        -0x59328327 -> :sswitch_2
        -0x44bbba68 -> :sswitch_1
        0xd1b -> :sswitch_0
    .end sparse-switch

    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    :sswitch_data_1
    .sparse-switch
        -0x2dcd1c92 -> :sswitch_7
        0x32a007 -> :sswitch_6
        0x33af38 -> :sswitch_5
        0x677c21c -> :sswitch_4
        0x747feb95 -> :sswitch_3
    .end sparse-switch

    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
    .end packed-switch
.end method

.method public final i(Landroid/content/Context;I)I
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getXml(I)Landroid/content/res/XmlResourceParser;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    :try_start_0
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getEventType()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    :goto_0
    const/4 v1, 0x1

    .line 14
    if-eq v0, v1, :cond_1

    .line 15
    .line 16
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const/4 v2, 0x2

    .line 21
    if-ne v2, v0, :cond_0

    .line 22
    .line 23
    const-string v0, "ConstraintSet"

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    invoke-virtual {p0, p1, p2}, Lf2/s;->h(Landroid/content/Context;Landroid/content/res/XmlResourceParser;)I

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    return p0

    .line 36
    :cond_0
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 37
    .line 38
    .line 39
    move-result v0
    :try_end_0
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    goto :goto_0

    .line 41
    :catch_0
    move-exception p0

    .line 42
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :catch_1
    move-exception p0

    .line 47
    invoke-virtual {p0}, Lorg/xmlpull/v1/XmlPullParserException;->printStackTrace()V

    .line 48
    .line 49
    .line 50
    :cond_1
    :goto_1
    const/4 p0, -0x1

    .line 51
    return p0
.end method

.method public final j(Landroid/content/Context;Landroid/content/res/XmlResourceParser;)V
    .locals 4

    .line 1
    invoke-static {p2}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    sget-object v0, Lg2/d;->z:[I

    .line 6
    .line 7
    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->getIndexCount()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    :goto_0
    if-ge v1, v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p2, v1}, Landroid/content/res/TypedArray;->getIndex(I)I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-nez v2, :cond_0

    .line 23
    .line 24
    const/4 v3, -0x1

    .line 25
    invoke-virtual {p2, v2, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    invoke-virtual {p0, p1, v2}, Lf2/s;->i(Landroid/content/Context;I)I

    .line 30
    .line 31
    .line 32
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public final k(Landroid/content/Context;Landroid/content/res/XmlResourceParser;)V
    .locals 4

    .line 1
    invoke-static {p2}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    sget-object v0, Lg2/d;->p:[I

    .line 6
    .line 7
    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->getIndexCount()I

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    const/4 v0, 0x0

    .line 16
    move v1, v0

    .line 17
    :goto_0
    if-ge v1, p2, :cond_2

    .line 18
    .line 19
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getIndex(I)I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-nez v2, :cond_0

    .line 24
    .line 25
    iget v3, p0, Lf2/s;->j:I

    .line 26
    .line 27
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    iput v2, p0, Lf2/s;->j:I

    .line 32
    .line 33
    const/16 v3, 0x8

    .line 34
    .line 35
    if-ge v2, v3, :cond_1

    .line 36
    .line 37
    iput v3, p0, Lf2/s;->j:I

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_0
    const/4 v3, 0x1

    .line 41
    if-ne v2, v3, :cond_1

    .line 42
    .line 43
    invoke-virtual {p1, v2, v0}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    iput v2, p0, Lf2/s;->k:I

    .line 48
    .line 49
    :cond_1
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public final l(ILf2/q;)V
    .locals 10

    .line 1
    iget-object v0, p0, Lf2/s;->g:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Landroidx/constraintlayout/widget/c;

    .line 8
    .line 9
    iget-object v2, v1, Landroidx/constraintlayout/widget/c;->a:Ljava/lang/String;

    .line 10
    .line 11
    iput-object v2, v1, Landroidx/constraintlayout/widget/c;->b:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v2, p0, Lf2/s;->i:Landroid/util/SparseIntArray;

    .line 14
    .line 15
    invoke-virtual {v2, p1}, Landroid/util/SparseIntArray;->get(I)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    iget-object v2, v1, Landroidx/constraintlayout/widget/c;->f:Ljava/util/HashMap;

    .line 20
    .line 21
    if-lez p1, :cond_9

    .line 22
    .line 23
    invoke-virtual {p0, p1, p2}, Lf2/s;->l(ILf2/q;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    check-cast p2, Landroidx/constraintlayout/widget/c;

    .line 31
    .line 32
    if-nez p2, :cond_0

    .line 33
    .line 34
    iget-object p0, p0, Lf2/s;->a:Lf2/q;

    .line 35
    .line 36
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-static {p0, p1}, Lf2/a;->b(Landroid/content/Context;I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_0
    new-instance p0, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 47
    .line 48
    .line 49
    iget-object p1, v1, Landroidx/constraintlayout/widget/c;->b:Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string p1, "/"

    .line 55
    .line 56
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    iget-object p1, p2, Landroidx/constraintlayout/widget/c;->b:Ljava/lang/String;

    .line 60
    .line 61
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    iput-object p0, v1, Landroidx/constraintlayout/widget/c;->b:Ljava/lang/String;

    .line 69
    .line 70
    iget-object p0, p2, Landroidx/constraintlayout/widget/c;->f:Ljava/util/HashMap;

    .line 71
    .line 72
    invoke-virtual {p0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 81
    .line 82
    .line 83
    move-result p2

    .line 84
    if-eqz p2, :cond_14

    .line 85
    .line 86
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    check-cast p2, Ljava/lang/Integer;

    .line 91
    .line 92
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    check-cast v0, Landroidx/constraintlayout/widget/c$a;

    .line 100
    .line 101
    invoke-virtual {v2, p2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v3

    .line 105
    if-nez v3, :cond_2

    .line 106
    .line 107
    new-instance v3, Landroidx/constraintlayout/widget/c$a;

    .line 108
    .line 109
    invoke-direct {v3}, Landroidx/constraintlayout/widget/c$a;-><init>()V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v2, p2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    :cond_2
    invoke-virtual {v2, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p2

    .line 119
    check-cast p2, Landroidx/constraintlayout/widget/c$a;

    .line 120
    .line 121
    if-nez p2, :cond_3

    .line 122
    .line 123
    goto :goto_0

    .line 124
    :cond_3
    iget-object v3, p2, Landroidx/constraintlayout/widget/c$a;->e:Landroidx/constraintlayout/widget/c$b;

    .line 125
    .line 126
    iget-boolean v4, v3, Landroidx/constraintlayout/widget/c$b;->b:Z

    .line 127
    .line 128
    if-nez v4, :cond_4

    .line 129
    .line 130
    iget-object v4, v0, Landroidx/constraintlayout/widget/c$a;->e:Landroidx/constraintlayout/widget/c$b;

    .line 131
    .line 132
    invoke-virtual {v3, v4}, Landroidx/constraintlayout/widget/c$b;->a(Landroidx/constraintlayout/widget/c$b;)V

    .line 133
    .line 134
    .line 135
    :cond_4
    iget-object v3, p2, Landroidx/constraintlayout/widget/c$a;->c:Landroidx/constraintlayout/widget/c$d;

    .line 136
    .line 137
    iget-boolean v4, v3, Landroidx/constraintlayout/widget/c$d;->a:Z

    .line 138
    .line 139
    if-nez v4, :cond_5

    .line 140
    .line 141
    iget-object v4, v0, Landroidx/constraintlayout/widget/c$a;->c:Landroidx/constraintlayout/widget/c$d;

    .line 142
    .line 143
    iget-boolean v5, v4, Landroidx/constraintlayout/widget/c$d;->a:Z

    .line 144
    .line 145
    iput-boolean v5, v3, Landroidx/constraintlayout/widget/c$d;->a:Z

    .line 146
    .line 147
    iget v5, v4, Landroidx/constraintlayout/widget/c$d;->b:I

    .line 148
    .line 149
    iput v5, v3, Landroidx/constraintlayout/widget/c$d;->b:I

    .line 150
    .line 151
    iget v5, v4, Landroidx/constraintlayout/widget/c$d;->d:F

    .line 152
    .line 153
    iput v5, v3, Landroidx/constraintlayout/widget/c$d;->d:F

    .line 154
    .line 155
    iget v5, v4, Landroidx/constraintlayout/widget/c$d;->e:F

    .line 156
    .line 157
    iput v5, v3, Landroidx/constraintlayout/widget/c$d;->e:F

    .line 158
    .line 159
    iget v4, v4, Landroidx/constraintlayout/widget/c$d;->c:I

    .line 160
    .line 161
    iput v4, v3, Landroidx/constraintlayout/widget/c$d;->c:I

    .line 162
    .line 163
    :cond_5
    iget-object v3, p2, Landroidx/constraintlayout/widget/c$a;->f:Landroidx/constraintlayout/widget/c$e;

    .line 164
    .line 165
    iget-boolean v4, v3, Landroidx/constraintlayout/widget/c$e;->a:Z

    .line 166
    .line 167
    if-nez v4, :cond_6

    .line 168
    .line 169
    iget-object v4, v0, Landroidx/constraintlayout/widget/c$a;->f:Landroidx/constraintlayout/widget/c$e;

    .line 170
    .line 171
    invoke-virtual {v3, v4}, Landroidx/constraintlayout/widget/c$e;->a(Landroidx/constraintlayout/widget/c$e;)V

    .line 172
    .line 173
    .line 174
    :cond_6
    iget-object v3, p2, Landroidx/constraintlayout/widget/c$a;->d:Landroidx/constraintlayout/widget/c$c;

    .line 175
    .line 176
    iget-boolean v4, v3, Landroidx/constraintlayout/widget/c$c;->a:Z

    .line 177
    .line 178
    if-nez v4, :cond_7

    .line 179
    .line 180
    iget-object v4, v0, Landroidx/constraintlayout/widget/c$a;->d:Landroidx/constraintlayout/widget/c$c;

    .line 181
    .line 182
    invoke-virtual {v3, v4}, Landroidx/constraintlayout/widget/c$c;->a(Landroidx/constraintlayout/widget/c$c;)V

    .line 183
    .line 184
    .line 185
    :cond_7
    iget-object v3, v0, Landroidx/constraintlayout/widget/c$a;->g:Ljava/util/HashMap;

    .line 186
    .line 187
    invoke-virtual {v3}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 188
    .line 189
    .line 190
    move-result-object v3

    .line 191
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 192
    .line 193
    .line 194
    move-result-object v3

    .line 195
    :cond_8
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 196
    .line 197
    .line 198
    move-result v4

    .line 199
    if-eqz v4, :cond_1

    .line 200
    .line 201
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v4

    .line 205
    check-cast v4, Ljava/lang/String;

    .line 206
    .line 207
    iget-object v5, p2, Landroidx/constraintlayout/widget/c$a;->g:Ljava/util/HashMap;

    .line 208
    .line 209
    invoke-virtual {v5, v4}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-result v5

    .line 213
    if-nez v5, :cond_8

    .line 214
    .line 215
    iget-object v5, p2, Landroidx/constraintlayout/widget/c$a;->g:Ljava/util/HashMap;

    .line 216
    .line 217
    iget-object v6, v0, Landroidx/constraintlayout/widget/c$a;->g:Ljava/util/HashMap;

    .line 218
    .line 219
    invoke-virtual {v6, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v6

    .line 223
    check-cast v6, Landroidx/constraintlayout/widget/a;

    .line 224
    .line 225
    invoke-virtual {v5, v4, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    goto :goto_1

    .line 229
    :cond_9
    new-instance p0, Ljava/lang/StringBuilder;

    .line 230
    .line 231
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 232
    .line 233
    .line 234
    iget-object p1, v1, Landroidx/constraintlayout/widget/c;->b:Ljava/lang/String;

    .line 235
    .line 236
    const-string v0, "  layout"

    .line 237
    .line 238
    invoke-static {p0, p1, v0}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object p0

    .line 242
    iput-object p0, v1, Landroidx/constraintlayout/widget/c;->b:Ljava/lang/String;

    .line 243
    .line 244
    invoke-virtual {p2}, Landroid/view/ViewGroup;->getChildCount()I

    .line 245
    .line 246
    .line 247
    move-result p0

    .line 248
    const/4 p1, 0x0

    .line 249
    :goto_2
    if-ge p1, p0, :cond_14

    .line 250
    .line 251
    invoke-virtual {p2, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 256
    .line 257
    .line 258
    move-result-object v3

    .line 259
    check-cast v3, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 260
    .line 261
    invoke-virtual {v0}, Landroid/view/View;->getId()I

    .line 262
    .line 263
    .line 264
    move-result v4

    .line 265
    iget-boolean v5, v1, Landroidx/constraintlayout/widget/c;->e:Z

    .line 266
    .line 267
    if-eqz v5, :cond_b

    .line 268
    .line 269
    const/4 v5, -0x1

    .line 270
    if-eq v4, v5, :cond_a

    .line 271
    .line 272
    goto :goto_3

    .line 273
    :cond_a
    new-instance p0, Ljava/lang/RuntimeException;

    .line 274
    .line 275
    const-string p1, "All children of ConstraintLayout must have ids to use ConstraintSet"

    .line 276
    .line 277
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 278
    .line 279
    .line 280
    throw p0

    .line 281
    :cond_b
    :goto_3
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 282
    .line 283
    .line 284
    move-result-object v5

    .line 285
    invoke-virtual {v2, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 286
    .line 287
    .line 288
    move-result v5

    .line 289
    if-nez v5, :cond_c

    .line 290
    .line 291
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 292
    .line 293
    .line 294
    move-result-object v5

    .line 295
    new-instance v6, Landroidx/constraintlayout/widget/c$a;

    .line 296
    .line 297
    invoke-direct {v6}, Landroidx/constraintlayout/widget/c$a;-><init>()V

    .line 298
    .line 299
    .line 300
    invoke-virtual {v2, v5, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    :cond_c
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 304
    .line 305
    .line 306
    move-result-object v5

    .line 307
    invoke-virtual {v2, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 308
    .line 309
    .line 310
    move-result-object v5

    .line 311
    check-cast v5, Landroidx/constraintlayout/widget/c$a;

    .line 312
    .line 313
    if-nez v5, :cond_d

    .line 314
    .line 315
    goto/16 :goto_4

    .line 316
    .line 317
    :cond_d
    iget-object v6, v5, Landroidx/constraintlayout/widget/c$a;->e:Landroidx/constraintlayout/widget/c$b;

    .line 318
    .line 319
    iget-boolean v7, v6, Landroidx/constraintlayout/widget/c$b;->b:Z

    .line 320
    .line 321
    const/4 v8, 0x1

    .line 322
    if-nez v7, :cond_f

    .line 323
    .line 324
    invoke-virtual {v5, v4, v3}, Landroidx/constraintlayout/widget/c$a;->c(ILandroidx/constraintlayout/widget/ConstraintLayout$b;)V

    .line 325
    .line 326
    .line 327
    instance-of v3, v0, Landroidx/constraintlayout/widget/b;

    .line 328
    .line 329
    if-eqz v3, :cond_e

    .line 330
    .line 331
    move-object v3, v0

    .line 332
    check-cast v3, Landroidx/constraintlayout/widget/b;

    .line 333
    .line 334
    invoke-virtual {v3}, Landroidx/constraintlayout/widget/b;->getReferencedIds()[I

    .line 335
    .line 336
    .line 337
    move-result-object v3

    .line 338
    iput-object v3, v6, Landroidx/constraintlayout/widget/c$b;->j0:[I

    .line 339
    .line 340
    instance-of v3, v0, Landroidx/constraintlayout/widget/Barrier;

    .line 341
    .line 342
    if-eqz v3, :cond_e

    .line 343
    .line 344
    move-object v3, v0

    .line 345
    check-cast v3, Landroidx/constraintlayout/widget/Barrier;

    .line 346
    .line 347
    invoke-virtual {v3}, Landroidx/constraintlayout/widget/Barrier;->getAllowsGoneWidget()Z

    .line 348
    .line 349
    .line 350
    move-result v4

    .line 351
    iput-boolean v4, v6, Landroidx/constraintlayout/widget/c$b;->o0:Z

    .line 352
    .line 353
    invoke-virtual {v3}, Landroidx/constraintlayout/widget/Barrier;->getType()I

    .line 354
    .line 355
    .line 356
    move-result v4

    .line 357
    iput v4, v6, Landroidx/constraintlayout/widget/c$b;->g0:I

    .line 358
    .line 359
    invoke-virtual {v3}, Landroidx/constraintlayout/widget/Barrier;->getMargin()I

    .line 360
    .line 361
    .line 362
    move-result v3

    .line 363
    iput v3, v6, Landroidx/constraintlayout/widget/c$b;->h0:I

    .line 364
    .line 365
    :cond_e
    iput-boolean v8, v6, Landroidx/constraintlayout/widget/c$b;->b:Z

    .line 366
    .line 367
    :cond_f
    iget-object v3, v5, Landroidx/constraintlayout/widget/c$a;->c:Landroidx/constraintlayout/widget/c$d;

    .line 368
    .line 369
    iget-boolean v4, v3, Landroidx/constraintlayout/widget/c$d;->a:Z

    .line 370
    .line 371
    if-nez v4, :cond_10

    .line 372
    .line 373
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 374
    .line 375
    .line 376
    move-result v4

    .line 377
    iput v4, v3, Landroidx/constraintlayout/widget/c$d;->b:I

    .line 378
    .line 379
    invoke-virtual {v0}, Landroid/view/View;->getAlpha()F

    .line 380
    .line 381
    .line 382
    move-result v4

    .line 383
    iput v4, v3, Landroidx/constraintlayout/widget/c$d;->d:F

    .line 384
    .line 385
    iput-boolean v8, v3, Landroidx/constraintlayout/widget/c$d;->a:Z

    .line 386
    .line 387
    :cond_10
    iget-object v3, v5, Landroidx/constraintlayout/widget/c$a;->f:Landroidx/constraintlayout/widget/c$e;

    .line 388
    .line 389
    iget-boolean v4, v3, Landroidx/constraintlayout/widget/c$e;->a:Z

    .line 390
    .line 391
    if-nez v4, :cond_13

    .line 392
    .line 393
    iput-boolean v8, v3, Landroidx/constraintlayout/widget/c$e;->a:Z

    .line 394
    .line 395
    invoke-virtual {v0}, Landroid/view/View;->getRotation()F

    .line 396
    .line 397
    .line 398
    move-result v4

    .line 399
    iput v4, v3, Landroidx/constraintlayout/widget/c$e;->b:F

    .line 400
    .line 401
    invoke-virtual {v0}, Landroid/view/View;->getRotationX()F

    .line 402
    .line 403
    .line 404
    move-result v4

    .line 405
    iput v4, v3, Landroidx/constraintlayout/widget/c$e;->c:F

    .line 406
    .line 407
    invoke-virtual {v0}, Landroid/view/View;->getRotationY()F

    .line 408
    .line 409
    .line 410
    move-result v4

    .line 411
    iput v4, v3, Landroidx/constraintlayout/widget/c$e;->d:F

    .line 412
    .line 413
    invoke-virtual {v0}, Landroid/view/View;->getScaleX()F

    .line 414
    .line 415
    .line 416
    move-result v4

    .line 417
    iput v4, v3, Landroidx/constraintlayout/widget/c$e;->e:F

    .line 418
    .line 419
    invoke-virtual {v0}, Landroid/view/View;->getScaleY()F

    .line 420
    .line 421
    .line 422
    move-result v4

    .line 423
    iput v4, v3, Landroidx/constraintlayout/widget/c$e;->f:F

    .line 424
    .line 425
    invoke-virtual {v0}, Landroid/view/View;->getPivotX()F

    .line 426
    .line 427
    .line 428
    move-result v4

    .line 429
    invoke-virtual {v0}, Landroid/view/View;->getPivotY()F

    .line 430
    .line 431
    .line 432
    move-result v5

    .line 433
    float-to-double v6, v4

    .line 434
    const-wide/16 v8, 0x0

    .line 435
    .line 436
    cmpl-double v6, v6, v8

    .line 437
    .line 438
    if-nez v6, :cond_11

    .line 439
    .line 440
    float-to-double v6, v5

    .line 441
    cmpl-double v6, v6, v8

    .line 442
    .line 443
    if-eqz v6, :cond_12

    .line 444
    .line 445
    :cond_11
    iput v4, v3, Landroidx/constraintlayout/widget/c$e;->g:F

    .line 446
    .line 447
    iput v5, v3, Landroidx/constraintlayout/widget/c$e;->h:F

    .line 448
    .line 449
    :cond_12
    invoke-virtual {v0}, Landroid/view/View;->getTranslationX()F

    .line 450
    .line 451
    .line 452
    move-result v4

    .line 453
    iput v4, v3, Landroidx/constraintlayout/widget/c$e;->j:F

    .line 454
    .line 455
    invoke-virtual {v0}, Landroid/view/View;->getTranslationY()F

    .line 456
    .line 457
    .line 458
    move-result v4

    .line 459
    iput v4, v3, Landroidx/constraintlayout/widget/c$e;->k:F

    .line 460
    .line 461
    invoke-virtual {v0}, Landroid/view/View;->getTranslationZ()F

    .line 462
    .line 463
    .line 464
    move-result v4

    .line 465
    iput v4, v3, Landroidx/constraintlayout/widget/c$e;->l:F

    .line 466
    .line 467
    iget-boolean v4, v3, Landroidx/constraintlayout/widget/c$e;->m:Z

    .line 468
    .line 469
    if-eqz v4, :cond_13

    .line 470
    .line 471
    invoke-virtual {v0}, Landroid/view/View;->getElevation()F

    .line 472
    .line 473
    .line 474
    move-result v0

    .line 475
    iput v0, v3, Landroidx/constraintlayout/widget/c$e;->n:F

    .line 476
    .line 477
    :cond_13
    :goto_4
    add-int/lit8 p1, p1, 0x1

    .line 478
    .line 479
    goto/16 :goto_2

    .line 480
    .line 481
    :cond_14
    invoke-virtual {v2}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 482
    .line 483
    .line 484
    move-result-object p0

    .line 485
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 486
    .line 487
    .line 488
    move-result-object p0

    .line 489
    :cond_15
    :goto_5
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 490
    .line 491
    .line 492
    move-result p1

    .line 493
    if-eqz p1, :cond_18

    .line 494
    .line 495
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 496
    .line 497
    .line 498
    move-result-object p1

    .line 499
    check-cast p1, Landroidx/constraintlayout/widget/c$a;

    .line 500
    .line 501
    iget-object p2, p1, Landroidx/constraintlayout/widget/c$a;->h:Landroidx/constraintlayout/widget/c$a$a;

    .line 502
    .line 503
    if-eqz p2, :cond_15

    .line 504
    .line 505
    iget-object p2, p1, Landroidx/constraintlayout/widget/c$a;->b:Ljava/lang/String;

    .line 506
    .line 507
    if-eqz p2, :cond_17

    .line 508
    .line 509
    invoke-virtual {v2}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 510
    .line 511
    .line 512
    move-result-object p2

    .line 513
    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 514
    .line 515
    .line 516
    move-result-object p2

    .line 517
    :cond_16
    :goto_6
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 518
    .line 519
    .line 520
    move-result v0

    .line 521
    if-eqz v0, :cond_15

    .line 522
    .line 523
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 524
    .line 525
    .line 526
    move-result-object v0

    .line 527
    check-cast v0, Ljava/lang/Integer;

    .line 528
    .line 529
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 530
    .line 531
    .line 532
    move-result v0

    .line 533
    invoke-virtual {v1, v0}, Landroidx/constraintlayout/widget/c;->j(I)Landroidx/constraintlayout/widget/c$a;

    .line 534
    .line 535
    .line 536
    move-result-object v0

    .line 537
    iget-object v3, v0, Landroidx/constraintlayout/widget/c$a;->e:Landroidx/constraintlayout/widget/c$b;

    .line 538
    .line 539
    iget-object v3, v3, Landroidx/constraintlayout/widget/c$b;->l0:Ljava/lang/String;

    .line 540
    .line 541
    if-eqz v3, :cond_16

    .line 542
    .line 543
    iget-object v4, p1, Landroidx/constraintlayout/widget/c$a;->b:Ljava/lang/String;

    .line 544
    .line 545
    invoke-virtual {v4, v3}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    .line 546
    .line 547
    .line 548
    move-result v3

    .line 549
    if-eqz v3, :cond_16

    .line 550
    .line 551
    iget-object v3, p1, Landroidx/constraintlayout/widget/c$a;->h:Landroidx/constraintlayout/widget/c$a$a;

    .line 552
    .line 553
    invoke-virtual {v3, v0}, Landroidx/constraintlayout/widget/c$a$a;->e(Landroidx/constraintlayout/widget/c$a;)V

    .line 554
    .line 555
    .line 556
    iget-object v0, v0, Landroidx/constraintlayout/widget/c$a;->g:Ljava/util/HashMap;

    .line 557
    .line 558
    iget-object v3, p1, Landroidx/constraintlayout/widget/c$a;->g:Ljava/util/HashMap;

    .line 559
    .line 560
    invoke-virtual {v3}, Ljava/util/HashMap;->clone()Ljava/lang/Object;

    .line 561
    .line 562
    .line 563
    move-result-object v3

    .line 564
    check-cast v3, Ljava/util/HashMap;

    .line 565
    .line 566
    invoke-virtual {v0, v3}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 567
    .line 568
    .line 569
    goto :goto_6

    .line 570
    :cond_17
    iget p2, p1, Landroidx/constraintlayout/widget/c$a;->a:I

    .line 571
    .line 572
    invoke-virtual {v1, p2}, Landroidx/constraintlayout/widget/c;->j(I)Landroidx/constraintlayout/widget/c$a;

    .line 573
    .line 574
    .line 575
    move-result-object p2

    .line 576
    iget-object p1, p1, Landroidx/constraintlayout/widget/c$a;->h:Landroidx/constraintlayout/widget/c$a$a;

    .line 577
    .line 578
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/widget/c$a$a;->e(Landroidx/constraintlayout/widget/c$a;)V

    .line 579
    .line 580
    .line 581
    goto :goto_5

    .line 582
    :cond_18
    return-void
.end method

.method public final m(II)V
    .locals 8

    .line 1
    iget-object v0, p0, Lf2/s;->b:Lg2/f;

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Lg2/f;->a(I)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v0, p1

    .line 14
    :goto_0
    iget-object v2, p0, Lf2/s;->b:Lg2/f;

    .line 15
    .line 16
    invoke-virtual {v2, p2}, Lg2/f;->a(I)I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eq v2, v1, :cond_1

    .line 21
    .line 22
    goto :goto_2

    .line 23
    :cond_1
    :goto_1
    move v2, p2

    .line 24
    goto :goto_2

    .line 25
    :cond_2
    move v0, p1

    .line 26
    goto :goto_1

    .line 27
    :goto_2
    iget-object v3, p0, Lf2/s;->c:Lf2/s$b;

    .line 28
    .line 29
    if-eqz v3, :cond_3

    .line 30
    .line 31
    iget v4, v3, Lf2/s$b;->c:I

    .line 32
    .line 33
    if-ne v4, p2, :cond_3

    .line 34
    .line 35
    iget v3, v3, Lf2/s$b;->d:I

    .line 36
    .line 37
    if-ne v3, p1, :cond_3

    .line 38
    .line 39
    goto :goto_3

    .line 40
    :cond_3
    iget-object v3, p0, Lf2/s;->d:Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    :cond_4
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    if-eqz v5, :cond_8

    .line 51
    .line 52
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    check-cast v5, Lf2/s$b;

    .line 57
    .line 58
    iget v6, v5, Lf2/s$b;->c:I

    .line 59
    .line 60
    if-ne v6, v2, :cond_5

    .line 61
    .line 62
    iget v7, v5, Lf2/s$b;->d:I

    .line 63
    .line 64
    if-eq v7, v0, :cond_6

    .line 65
    .line 66
    :cond_5
    if-ne v6, p2, :cond_4

    .line 67
    .line 68
    iget v6, v5, Lf2/s$b;->d:I

    .line 69
    .line 70
    if-ne v6, p1, :cond_4

    .line 71
    .line 72
    :cond_6
    iput-object v5, p0, Lf2/s;->c:Lf2/s$b;

    .line 73
    .line 74
    iget-object p1, v5, Lf2/s$b;->l:Lf2/v;

    .line 75
    .line 76
    if-eqz p1, :cond_7

    .line 77
    .line 78
    iget-boolean p0, p0, Lf2/s;->p:Z

    .line 79
    .line 80
    invoke-virtual {p1, p0}, Lf2/v;->c(Z)V

    .line 81
    .line 82
    .line 83
    :cond_7
    :goto_3
    return-void

    .line 84
    :cond_8
    iget-object p1, p0, Lf2/s;->e:Lf2/s$b;

    .line 85
    .line 86
    iget-object v4, p0, Lf2/s;->f:Ljava/util/ArrayList;

    .line 87
    .line 88
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    :cond_9
    :goto_4
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 93
    .line 94
    .line 95
    move-result v5

    .line 96
    if-eqz v5, :cond_a

    .line 97
    .line 98
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v5

    .line 102
    check-cast v5, Lf2/s$b;

    .line 103
    .line 104
    iget v6, v5, Lf2/s$b;->c:I

    .line 105
    .line 106
    if-ne v6, p2, :cond_9

    .line 107
    .line 108
    move-object p1, v5

    .line 109
    goto :goto_4

    .line 110
    :cond_a
    new-instance p2, Lf2/s$b;

    .line 111
    .line 112
    invoke-direct {p2, p0, p1}, Lf2/s$b;-><init>(Lf2/s;Lf2/s$b;)V

    .line 113
    .line 114
    .line 115
    iput v0, p2, Lf2/s$b;->d:I

    .line 116
    .line 117
    iput v2, p2, Lf2/s$b;->c:I

    .line 118
    .line 119
    if-eq v0, v1, :cond_b

    .line 120
    .line 121
    invoke-virtual {v3, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    :cond_b
    iput-object p2, p0, Lf2/s;->c:Lf2/s$b;

    .line 125
    .line 126
    return-void
.end method

.method public final n()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lf2/s;->d:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x1

    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Lf2/s$b;

    .line 19
    .line 20
    iget-object v1, v1, Lf2/s$b;->l:Lf2/v;

    .line 21
    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    return v2

    .line 25
    :cond_1
    iget-object p0, p0, Lf2/s;->c:Lf2/s$b;

    .line 26
    .line 27
    if-eqz p0, :cond_2

    .line 28
    .line 29
    iget-object p0, p0, Lf2/s$b;->l:Lf2/v;

    .line 30
    .line 31
    if-eqz p0, :cond_2

    .line 32
    .line 33
    return v2

    .line 34
    :cond_2
    const/4 p0, 0x0

    .line 35
    return p0
.end method
