.class public final Lׅ/bd1;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Landroid/content/pm/PackageManager;

.field public final B:Lׅ/aa0;

.field public X:Z

.field public final x:Lׅ/t6;

.field public final y:Lׅ/q0;

.field public final А:Landroid/os/Handler;

.field public final В:Landroid/content/Context;

.field public Х:Z

.field public final х:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lׅ/aa0;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lׅ/bd1;->х:Ljava/util/ArrayList;

    .line 10
    .line 11
    new-instance v0, Lׅ/t6;

    .line 12
    .line 13
    const/4 v1, 0x4

    .line 14
    invoke-direct {v0, v1, p0}, Lׅ/t6;-><init>(ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lׅ/bd1;->x:Lׅ/t6;

    .line 18
    .line 19
    new-instance v0, Lׅ/q0;

    .line 20
    .line 21
    const/16 v1, 0x10

    .line 22
    .line 23
    invoke-direct {v0, v1, p0}, Lׅ/q0;-><init>(ILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Lׅ/bd1;->y:Lׅ/q0;

    .line 27
    .line 28
    iput-object p1, p0, Lׅ/bd1;->В:Landroid/content/Context;

    .line 29
    .line 30
    iput-object p2, p0, Lׅ/bd1;->B:Lׅ/aa0;

    .line 31
    .line 32
    new-instance p2, Landroid/os/Handler;

    .line 33
    .line 34
    invoke-direct {p2}, Landroid/os/Handler;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object p2, p0, Lׅ/bd1;->А:Landroid/os/Handler;

    .line 38
    .line 39
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    iput-object p1, p0, Lׅ/bd1;->A:Landroid/content/pm/PackageManager;

    .line 44
    .line 45
    return-void
.end method


# virtual methods
.method public final В()V
    .locals 15

    .line 1
    iget-boolean v0, p0, Lׅ/bd1;->X:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_9

    .line 6
    .line 7
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 13
    .line 14
    const/16 v2, 0x1e

    .line 15
    .line 16
    iget-object v3, p0, Lׅ/bd1;->В:Landroid/content/Context;

    .line 17
    .line 18
    iget-object v4, p0, Lׅ/bd1;->A:Landroid/content/pm/PackageManager;

    .line 19
    .line 20
    const/4 v5, 0x0

    .line 21
    if-lt v1, v2, :cond_3

    .line 22
    .line 23
    new-instance v0, Landroid/content/Intent;

    .line 24
    .line 25
    const-string v1, "android.media.MediaRoute2ProviderService"

    .line 26
    .line 27
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    new-instance v1, Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v4, v0, v5}, Landroid/content/pm/PackageManager;->queryIntentServices(Landroid/content/Intent;I)Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-eqz v2, :cond_2

    .line 48
    .line 49
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    check-cast v2, Landroid/content/pm/ResolveInfo;

    .line 54
    .line 55
    iget-object v2, v2, Landroid/content/pm/ResolveInfo;->serviceInfo:Landroid/content/pm/ServiceInfo;

    .line 56
    .line 57
    iget-boolean v6, p0, Lׅ/bd1;->Х:Z

    .line 58
    .line 59
    if-eqz v6, :cond_1

    .line 60
    .line 61
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v6

    .line 65
    iget-object v7, v2, Landroid/content/pm/ServiceInfo;->packageName:Ljava/lang/String;

    .line 66
    .line 67
    invoke-static {v6, v7}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 68
    .line 69
    .line 70
    move-result v6

    .line 71
    if-nez v6, :cond_1

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_1
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_2
    move-object v0, v1

    .line 79
    :cond_3
    new-instance v1, Landroid/content/Intent;

    .line 80
    .line 81
    const-string v2, "android.media.MediaRouteProviderService"

    .line 82
    .line 83
    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v4, v1, v5}, Landroid/content/pm/PackageManager;->queryIntentServices(Landroid/content/Intent;I)Ljava/util/List;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    const/4 v2, 0x0

    .line 95
    :cond_4
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 96
    .line 97
    .line 98
    move-result v4

    .line 99
    iget-object v6, p0, Lׅ/bd1;->B:Lׅ/aa0;

    .line 100
    .line 101
    const/4 v7, 0x1

    .line 102
    iget-object v8, p0, Lׅ/bd1;->х:Ljava/util/ArrayList;

    .line 103
    .line 104
    if-eqz v4, :cond_13

    .line 105
    .line 106
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v4

    .line 110
    check-cast v4, Landroid/content/pm/ResolveInfo;

    .line 111
    .line 112
    iget-object v4, v4, Landroid/content/pm/ResolveInfo;->serviceInfo:Landroid/content/pm/ServiceInfo;

    .line 113
    .line 114
    if-nez v4, :cond_5

    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_5
    sget-object v9, Lׅ/os0;->А:Lׅ/aa0;

    .line 118
    .line 119
    if-nez v9, :cond_6

    .line 120
    .line 121
    const/4 v9, 0x0

    .line 122
    goto :goto_2

    .line 123
    :cond_6
    invoke-static {}, Lׅ/os0;->А()Lׅ/aa0;

    .line 124
    .line 125
    .line 126
    move-result-object v9

    .line 127
    invoke-virtual {v9}, Lׅ/aa0;->X()Z

    .line 128
    .line 129
    .line 130
    move-result v9

    .line 131
    :goto_2
    if-eqz v9, :cond_a

    .line 132
    .line 133
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 134
    .line 135
    .line 136
    move-result v9

    .line 137
    if-eqz v9, :cond_8

    .line 138
    .line 139
    :cond_7
    const/4 v9, 0x0

    .line 140
    goto :goto_3

    .line 141
    :cond_8
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 142
    .line 143
    .line 144
    move-result v9

    .line 145
    const/4 v10, 0x0

    .line 146
    :cond_9
    if-ge v10, v9, :cond_7

    .line 147
    .line 148
    invoke-virtual {v0, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v11

    .line 152
    add-int/lit8 v10, v10, 0x1

    .line 153
    .line 154
    check-cast v11, Landroid/content/pm/ServiceInfo;

    .line 155
    .line 156
    iget-object v12, v4, Landroid/content/pm/ServiceInfo;->packageName:Ljava/lang/String;

    .line 157
    .line 158
    iget-object v13, v11, Landroid/content/pm/ServiceInfo;->packageName:Ljava/lang/String;

    .line 159
    .line 160
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v12

    .line 164
    if-eqz v12, :cond_9

    .line 165
    .line 166
    iget-object v12, v4, Landroid/content/pm/ServiceInfo;->name:Ljava/lang/String;

    .line 167
    .line 168
    iget-object v11, v11, Landroid/content/pm/ServiceInfo;->name:Ljava/lang/String;

    .line 169
    .line 170
    invoke-virtual {v12, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-result v11

    .line 174
    if-eqz v11, :cond_9

    .line 175
    .line 176
    const/4 v9, 0x1

    .line 177
    :goto_3
    if-eqz v9, :cond_a

    .line 178
    .line 179
    goto :goto_1

    .line 180
    :cond_a
    iget-object v9, v4, Landroid/content/pm/ServiceInfo;->packageName:Ljava/lang/String;

    .line 181
    .line 182
    iget-object v10, v4, Landroid/content/pm/ServiceInfo;->name:Ljava/lang/String;

    .line 183
    .line 184
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 185
    .line 186
    .line 187
    move-result v11

    .line 188
    const/4 v12, 0x0

    .line 189
    :goto_4
    if-ge v12, v11, :cond_c

    .line 190
    .line 191
    invoke-virtual {v8, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v13

    .line 195
    check-cast v13, Lׅ/ad1;

    .line 196
    .line 197
    iget-object v13, v13, Lׅ/ad1;->y:Landroid/content/ComponentName;

    .line 198
    .line 199
    invoke-virtual {v13}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v14

    .line 203
    invoke-virtual {v14, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    move-result v14

    .line 207
    if-eqz v14, :cond_b

    .line 208
    .line 209
    invoke-virtual {v13}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v13

    .line 213
    invoke-virtual {v13, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    move-result v13

    .line 217
    if-eqz v13, :cond_b

    .line 218
    .line 219
    goto :goto_5

    .line 220
    :cond_b
    add-int/lit8 v12, v12, 0x1

    .line 221
    .line 222
    goto :goto_4

    .line 223
    :cond_c
    const/4 v12, -0x1

    .line 224
    :goto_5
    if-gez v12, :cond_e

    .line 225
    .line 226
    new-instance v9, Lׅ/ad1;

    .line 227
    .line 228
    new-instance v10, Landroid/content/ComponentName;

    .line 229
    .line 230
    iget-object v11, v4, Landroid/content/pm/ServiceInfo;->packageName:Ljava/lang/String;

    .line 231
    .line 232
    iget-object v4, v4, Landroid/content/pm/ServiceInfo;->name:Ljava/lang/String;

    .line 233
    .line 234
    invoke-direct {v10, v11, v4}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    invoke-direct {v9, v3, v10}, Lׅ/ad1;-><init>(Landroid/content/Context;Landroid/content/ComponentName;)V

    .line 238
    .line 239
    .line 240
    new-instance v4, Lׅ/X;

    .line 241
    .line 242
    invoke-direct {v4, p0, v9}, Lׅ/X;-><init>(Lׅ/bd1;Lׅ/ad1;)V

    .line 243
    .line 244
    .line 245
    iput-object v4, v9, Lׅ/ad1;->P:Lׅ/X;

    .line 246
    .line 247
    iget-boolean v4, v9, Lׅ/ad1;->K:Z

    .line 248
    .line 249
    if-nez v4, :cond_d

    .line 250
    .line 251
    iput-boolean v7, v9, Lׅ/ad1;->K:Z

    .line 252
    .line 253
    invoke-virtual {v9}, Lׅ/ad1;->K()V

    .line 254
    .line 255
    .line 256
    :cond_d
    add-int/lit8 v4, v2, 0x1

    .line 257
    .line 258
    invoke-virtual {v8, v2, v9}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 259
    .line 260
    .line 261
    invoke-virtual {v6, v9, v5}, Lׅ/aa0;->В(Lׅ/fs0;Z)V

    .line 262
    .line 263
    .line 264
    :goto_6
    move v2, v4

    .line 265
    goto/16 :goto_1

    .line 266
    .line 267
    :cond_e
    if-lt v12, v2, :cond_4

    .line 268
    .line 269
    invoke-virtual {v8, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v4

    .line 273
    check-cast v4, Lׅ/ad1;

    .line 274
    .line 275
    iget-boolean v6, v4, Lׅ/ad1;->K:Z

    .line 276
    .line 277
    if-nez v6, :cond_f

    .line 278
    .line 279
    iput-boolean v7, v4, Lׅ/ad1;->K:Z

    .line 280
    .line 281
    invoke-virtual {v4}, Lׅ/ad1;->K()V

    .line 282
    .line 283
    .line 284
    :cond_f
    iget-object v6, v4, Lׅ/ad1;->H:Lׅ/vc1;

    .line 285
    .line 286
    if-nez v6, :cond_12

    .line 287
    .line 288
    iget-boolean v6, v4, Lׅ/ad1;->K:Z

    .line 289
    .line 290
    if-eqz v6, :cond_11

    .line 291
    .line 292
    iget-object v6, v4, Lׅ/fs0;->х:Lׅ/zr0;

    .line 293
    .line 294
    if-eqz v6, :cond_10

    .line 295
    .line 296
    goto :goto_7

    .line 297
    :cond_10
    iget-object v6, v4, Lׅ/ad1;->К:Ljava/util/ArrayList;

    .line 298
    .line 299
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    .line 300
    .line 301
    .line 302
    move-result v6

    .line 303
    if-nez v6, :cond_11

    .line 304
    .line 305
    goto :goto_7

    .line 306
    :cond_11
    const/4 v7, 0x0

    .line 307
    :goto_7
    if-eqz v7, :cond_12

    .line 308
    .line 309
    invoke-virtual {v4}, Lׅ/ad1;->К()V

    .line 310
    .line 311
    .line 312
    invoke-virtual {v4}, Lׅ/ad1;->x()V

    .line 313
    .line 314
    .line 315
    :cond_12
    add-int/lit8 v4, v2, 0x1

    .line 316
    .line 317
    invoke-static {v8, v12, v2}, Ljava/util/Collections;->swap(Ljava/util/List;II)V

    .line 318
    .line 319
    .line 320
    goto :goto_6

    .line 321
    :cond_13
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 322
    .line 323
    .line 324
    move-result v0

    .line 325
    if-ge v2, v0, :cond_16

    .line 326
    .line 327
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 328
    .line 329
    .line 330
    move-result v0

    .line 331
    sub-int/2addr v0, v7

    .line 332
    :goto_8
    if-lt v0, v2, :cond_16

    .line 333
    .line 334
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 335
    .line 336
    .line 337
    move-result-object v1

    .line 338
    check-cast v1, Lׅ/ad1;

    .line 339
    .line 340
    invoke-virtual {v6, v1}, Lׅ/aa0;->A(Lׅ/fs0;)Lׅ/ms0;

    .line 341
    .line 342
    .line 343
    move-result-object v3

    .line 344
    const/4 v4, 0x0

    .line 345
    if-eqz v3, :cond_14

    .line 346
    .line 347
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 348
    .line 349
    .line 350
    invoke-static {}, Lׅ/os0;->B()V

    .line 351
    .line 352
    .line 353
    iput-object v4, v1, Lׅ/fs0;->A:Lׅ/w90;

    .line 354
    .line 355
    invoke-virtual {v1, v4}, Lׅ/fs0;->X(Lׅ/zr0;)V

    .line 356
    .line 357
    .line 358
    invoke-virtual {v6, v3, v4}, Lׅ/aa0;->Н(Lׅ/ms0;Lׅ/gs0;)V

    .line 359
    .line 360
    .line 361
    iget-object v7, v6, Lׅ/aa0;->В:Lׅ/x90;

    .line 362
    .line 363
    const/16 v9, 0x202

    .line 364
    .line 365
    invoke-virtual {v7, v9, v3}, Lׅ/x90;->B(ILjava/lang/Object;)V

    .line 366
    .line 367
    .line 368
    iget-object v7, v6, Lׅ/aa0;->K:Ljava/util/ArrayList;

    .line 369
    .line 370
    invoke-virtual {v7, v3}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 371
    .line 372
    .line 373
    :cond_14
    invoke-virtual {v8, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 374
    .line 375
    .line 376
    iput-object v4, v1, Lׅ/ad1;->P:Lׅ/X;

    .line 377
    .line 378
    iget-boolean v3, v1, Lׅ/ad1;->K:Z

    .line 379
    .line 380
    if-eqz v3, :cond_15

    .line 381
    .line 382
    iput-boolean v5, v1, Lׅ/ad1;->K:Z

    .line 383
    .line 384
    invoke-virtual {v1}, Lׅ/ad1;->K()V

    .line 385
    .line 386
    .line 387
    :cond_15
    add-int/lit8 v0, v0, -0x1

    .line 388
    .line 389
    goto :goto_8

    .line 390
    :cond_16
    :goto_9
    return-void
.end method
