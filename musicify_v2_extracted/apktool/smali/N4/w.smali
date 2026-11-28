.class public final LN4/w;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LN4/a;

.field public final c:Landroid/os/Handler;

.field public final d:Landroid/content/pm/PackageManager;

.field public final e:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "LN4/v;",
            ">;"
        }
    .end annotation
.end field

.field public f:Z

.field public g:Z

.field public final h:LN4/w$a;

.field public final i:LN4/w$b;


# direct methods
.method public constructor <init>(Landroid/content/Context;LN4/a;)V
    .locals 1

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
    iput-object v0, p0, LN4/w;->e:Ljava/util/ArrayList;

    .line 10
    .line 11
    new-instance v0, LN4/w$a;

    .line 12
    .line 13
    invoke-direct {v0, p0}, LN4/w$a;-><init>(LN4/w;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LN4/w;->h:LN4/w$a;

    .line 17
    .line 18
    new-instance v0, LN4/w$b;

    .line 19
    .line 20
    invoke-direct {v0, p0}, LN4/w$b;-><init>(LN4/w;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, LN4/w;->i:LN4/w$b;

    .line 24
    .line 25
    iput-object p1, p0, LN4/w;->a:Landroid/content/Context;

    .line 26
    .line 27
    iput-object p2, p0, LN4/w;->b:LN4/a;

    .line 28
    .line 29
    new-instance p2, Landroid/os/Handler;

    .line 30
    .line 31
    invoke-direct {p2}, Landroid/os/Handler;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object p2, p0, LN4/w;->c:Landroid/os/Handler;

    .line 35
    .line 36
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iput-object p1, p0, LN4/w;->d:Landroid/content/pm/PackageManager;

    .line 41
    .line 42
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 15

    .line 1
    iget-boolean v0, p0, LN4/w;->g:Z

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
    new-instance v0, Landroid/content/Intent;

    .line 13
    .line 14
    const-string v1, "android.media.MediaRoute2ProviderService"

    .line 15
    .line 16
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    new-instance v1, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 22
    .line 23
    .line 24
    iget-object v2, p0, LN4/w;->d:Landroid/content/pm/PackageManager;

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    invoke-virtual {v2, v0, v3}, Landroid/content/pm/PackageManager;->queryIntentServices(Landroid/content/Intent;I)Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    iget-object v5, p0, LN4/w;->a:Landroid/content/Context;

    .line 40
    .line 41
    if-eqz v4, :cond_2

    .line 42
    .line 43
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    check-cast v4, Landroid/content/pm/ResolveInfo;

    .line 48
    .line 49
    iget-object v4, v4, Landroid/content/pm/ResolveInfo;->serviceInfo:Landroid/content/pm/ServiceInfo;

    .line 50
    .line 51
    iget-boolean v6, p0, LN4/w;->f:Z

    .line 52
    .line 53
    if-eqz v6, :cond_1

    .line 54
    .line 55
    invoke-virtual {v5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    iget-object v6, v4, Landroid/content/pm/ServiceInfo;->packageName:Ljava/lang/String;

    .line 60
    .line 61
    invoke-static {v5, v6}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 62
    .line 63
    .line 64
    move-result v5

    .line 65
    if-nez v5, :cond_1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_2
    new-instance v0, Landroid/content/Intent;

    .line 73
    .line 74
    const-string v4, "android.media.MediaRouteProviderService"

    .line 75
    .line 76
    invoke-direct {v0, v4}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v2, v0, v3}, Landroid/content/pm/PackageManager;->queryIntentServices(Landroid/content/Intent;I)Ljava/util/List;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    move v2, v3

    .line 88
    :cond_3
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 89
    .line 90
    .line 91
    move-result v4

    .line 92
    iget-object v6, p0, LN4/w;->e:Ljava/util/ArrayList;

    .line 93
    .line 94
    const/4 v7, 0x1

    .line 95
    iget-object v8, p0, LN4/w;->b:LN4/a;

    .line 96
    .line 97
    if-eqz v4, :cond_11

    .line 98
    .line 99
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v4

    .line 103
    check-cast v4, Landroid/content/pm/ResolveInfo;

    .line 104
    .line 105
    iget-object v4, v4, Landroid/content/pm/ResolveInfo;->serviceInfo:Landroid/content/pm/ServiceInfo;

    .line 106
    .line 107
    if-nez v4, :cond_4

    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_4
    sget-object v9, LN4/m;->c:LN4/a;

    .line 111
    .line 112
    if-nez v9, :cond_5

    .line 113
    .line 114
    move v9, v3

    .line 115
    goto :goto_2

    .line 116
    :cond_5
    invoke-static {}, LN4/m;->c()LN4/a;

    .line 117
    .line 118
    .line 119
    move-result-object v9

    .line 120
    invoke-virtual {v9}, LN4/a;->i()Z

    .line 121
    .line 122
    .line 123
    move-result v9

    .line 124
    :goto_2
    if-eqz v9, :cond_8

    .line 125
    .line 126
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 127
    .line 128
    .line 129
    move-result v9

    .line 130
    if-eqz v9, :cond_6

    .line 131
    .line 132
    goto :goto_3

    .line 133
    :cond_6
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 134
    .line 135
    .line 136
    move-result-object v9

    .line 137
    :cond_7
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 138
    .line 139
    .line 140
    move-result v10

    .line 141
    if-eqz v10, :cond_8

    .line 142
    .line 143
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v10

    .line 147
    check-cast v10, Landroid/content/pm/ServiceInfo;

    .line 148
    .line 149
    iget-object v11, v4, Landroid/content/pm/ServiceInfo;->packageName:Ljava/lang/String;

    .line 150
    .line 151
    iget-object v12, v10, Landroid/content/pm/ServiceInfo;->packageName:Ljava/lang/String;

    .line 152
    .line 153
    invoke-virtual {v11, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v11

    .line 157
    if-eqz v11, :cond_7

    .line 158
    .line 159
    iget-object v11, v4, Landroid/content/pm/ServiceInfo;->name:Ljava/lang/String;

    .line 160
    .line 161
    iget-object v10, v10, Landroid/content/pm/ServiceInfo;->name:Ljava/lang/String;

    .line 162
    .line 163
    invoke-virtual {v11, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    move-result v10

    .line 167
    if-eqz v10, :cond_7

    .line 168
    .line 169
    goto :goto_1

    .line 170
    :cond_8
    :goto_3
    iget-object v9, v4, Landroid/content/pm/ServiceInfo;->packageName:Ljava/lang/String;

    .line 171
    .line 172
    iget-object v10, v4, Landroid/content/pm/ServiceInfo;->name:Ljava/lang/String;

    .line 173
    .line 174
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 175
    .line 176
    .line 177
    move-result v11

    .line 178
    move v12, v3

    .line 179
    :goto_4
    if-ge v12, v11, :cond_a

    .line 180
    .line 181
    invoke-virtual {v6, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v13

    .line 185
    check-cast v13, LN4/v;

    .line 186
    .line 187
    iget-object v13, v13, LN4/v;->j:Landroid/content/ComponentName;

    .line 188
    .line 189
    invoke-virtual {v13}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v14

    .line 193
    invoke-virtual {v14, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    move-result v14

    .line 197
    if-eqz v14, :cond_9

    .line 198
    .line 199
    invoke-virtual {v13}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v13

    .line 203
    invoke-virtual {v13, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    move-result v13

    .line 207
    if-eqz v13, :cond_9

    .line 208
    .line 209
    goto :goto_5

    .line 210
    :cond_9
    add-int/lit8 v12, v12, 0x1

    .line 211
    .line 212
    goto :goto_4

    .line 213
    :cond_a
    const/4 v12, -0x1

    .line 214
    :goto_5
    if-gez v12, :cond_c

    .line 215
    .line 216
    new-instance v9, LN4/v;

    .line 217
    .line 218
    new-instance v10, Landroid/content/ComponentName;

    .line 219
    .line 220
    iget-object v11, v4, Landroid/content/pm/ServiceInfo;->packageName:Ljava/lang/String;

    .line 221
    .line 222
    iget-object v4, v4, Landroid/content/pm/ServiceInfo;->name:Ljava/lang/String;

    .line 223
    .line 224
    invoke-direct {v10, v11, v4}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    invoke-direct {v9, v5, v10}, LN4/v;-><init>(Landroid/content/Context;Landroid/content/ComponentName;)V

    .line 228
    .line 229
    .line 230
    new-instance v4, LC2/b;

    .line 231
    .line 232
    invoke-direct {v4, p0, v9}, LC2/b;-><init>(LN4/w;LN4/v;)V

    .line 233
    .line 234
    .line 235
    iput-object v4, v9, LN4/v;->M:LC2/b;

    .line 236
    .line 237
    iget-boolean v4, v9, LN4/v;->x:Z

    .line 238
    .line 239
    if-nez v4, :cond_b

    .line 240
    .line 241
    iput-boolean v7, v9, LN4/v;->x:Z

    .line 242
    .line 243
    invoke-virtual {v9}, LN4/v;->l()V

    .line 244
    .line 245
    .line 246
    :cond_b
    add-int/lit8 v4, v2, 0x1

    .line 247
    .line 248
    invoke-virtual {v6, v2, v9}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 249
    .line 250
    .line 251
    invoke-virtual {v8, v9, v3}, LN4/a;->a(LN4/i;Z)V

    .line 252
    .line 253
    .line 254
    :goto_6
    move v2, v4

    .line 255
    goto/16 :goto_1

    .line 256
    .line 257
    :cond_c
    if-lt v12, v2, :cond_3

    .line 258
    .line 259
    invoke-virtual {v6, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object v4

    .line 263
    check-cast v4, LN4/v;

    .line 264
    .line 265
    iget-boolean v8, v4, LN4/v;->x:Z

    .line 266
    .line 267
    if-nez v8, :cond_d

    .line 268
    .line 269
    iput-boolean v7, v4, LN4/v;->x:Z

    .line 270
    .line 271
    invoke-virtual {v4}, LN4/v;->l()V

    .line 272
    .line 273
    .line 274
    :cond_d
    iget-object v8, v4, LN4/v;->H:LN4/v$a;

    .line 275
    .line 276
    if-nez v8, :cond_10

    .line 277
    .line 278
    iget-boolean v8, v4, LN4/v;->x:Z

    .line 279
    .line 280
    if-eqz v8, :cond_f

    .line 281
    .line 282
    iget-object v8, v4, LN4/i;->e:LN4/h;

    .line 283
    .line 284
    if-eqz v8, :cond_e

    .line 285
    .line 286
    goto :goto_7

    .line 287
    :cond_e
    iget-object v8, v4, LN4/v;->l:Ljava/util/ArrayList;

    .line 288
    .line 289
    invoke-virtual {v8}, Ljava/util/ArrayList;->isEmpty()Z

    .line 290
    .line 291
    .line 292
    move-result v8

    .line 293
    if-nez v8, :cond_f

    .line 294
    .line 295
    goto :goto_7

    .line 296
    :cond_f
    move v7, v3

    .line 297
    :goto_7
    if-eqz v7, :cond_10

    .line 298
    .line 299
    invoke-virtual {v4}, LN4/v;->k()V

    .line 300
    .line 301
    .line 302
    invoke-virtual {v4}, LN4/v;->h()V

    .line 303
    .line 304
    .line 305
    :cond_10
    add-int/lit8 v4, v2, 0x1

    .line 306
    .line 307
    invoke-static {v6, v12, v2}, Ljava/util/Collections;->swap(Ljava/util/List;II)V

    .line 308
    .line 309
    .line 310
    goto :goto_6

    .line 311
    :cond_11
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 312
    .line 313
    .line 314
    move-result p0

    .line 315
    if-ge v2, p0, :cond_14

    .line 316
    .line 317
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 318
    .line 319
    .line 320
    move-result p0

    .line 321
    sub-int/2addr p0, v7

    .line 322
    :goto_8
    if-lt p0, v2, :cond_14

    .line 323
    .line 324
    invoke-virtual {v6, p0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 325
    .line 326
    .line 327
    move-result-object v0

    .line 328
    check-cast v0, LN4/v;

    .line 329
    .line 330
    invoke-virtual {v8, v0}, LN4/a;->d(LN4/i;)LN4/m$f;

    .line 331
    .line 332
    .line 333
    move-result-object v1

    .line 334
    const/4 v4, 0x0

    .line 335
    if-eqz v1, :cond_12

    .line 336
    .line 337
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 338
    .line 339
    .line 340
    invoke-static {}, LN4/m;->b()V

    .line 341
    .line 342
    .line 343
    iput-object v4, v0, LN4/i;->d:LN4/i$a;

    .line 344
    .line 345
    invoke-virtual {v0, v4}, LN4/i;->g(LN4/h;)V

    .line 346
    .line 347
    .line 348
    invoke-virtual {v8, v1, v4}, LN4/a;->p(LN4/m$f;LN4/k;)V

    .line 349
    .line 350
    .line 351
    iget-object v5, v8, LN4/a;->a:LN4/a$b;

    .line 352
    .line 353
    const/16 v7, 0x202

    .line 354
    .line 355
    invoke-virtual {v5, v7, v1}, LN4/a$b;->b(ILjava/lang/Object;)V

    .line 356
    .line 357
    .line 358
    iget-object v5, v8, LN4/a;->m:Ljava/util/ArrayList;

    .line 359
    .line 360
    invoke-virtual {v5, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 361
    .line 362
    .line 363
    :cond_12
    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 364
    .line 365
    .line 366
    iput-object v4, v0, LN4/v;->M:LC2/b;

    .line 367
    .line 368
    iget-boolean v1, v0, LN4/v;->x:Z

    .line 369
    .line 370
    if-eqz v1, :cond_13

    .line 371
    .line 372
    iput-boolean v3, v0, LN4/v;->x:Z

    .line 373
    .line 374
    invoke-virtual {v0}, LN4/v;->l()V

    .line 375
    .line 376
    .line 377
    :cond_13
    add-int/lit8 p0, p0, -0x1

    .line 378
    .line 379
    goto :goto_8

    .line 380
    :cond_14
    :goto_9
    return-void
.end method
