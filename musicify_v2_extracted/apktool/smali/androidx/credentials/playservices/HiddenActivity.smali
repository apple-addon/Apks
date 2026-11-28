.class public Landroidx/credentials/playservices/HiddenActivity;
.super Landroid/app/Activity;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0017\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Landroidx/credentials/playservices/HiddenActivity;",
        "Landroid/app/Activity;",
        "<init>",
        "()V",
        "credentials-play-services-auth_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic c:I


# instance fields
.field public a:Landroid/os/ResultReceiver;

.field public b:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a(Landroid/os/ResultReceiver;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    sget-object v0, LD2/a;->a:Ljava/util/Set;

    .line 2
    .line 3
    invoke-static {p1, p2, p3}, LD2/a$a;->a(Landroid/os/ResultReceiver;Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onActivityResult(IILandroid/content/Intent;)V
    .locals 2

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroid/app/Activity;->onActivityResult(IILandroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Landroidx/credentials/playservices/HiddenActivity;->a:Landroid/os/ResultReceiver;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    sget-object v1, LD2/a;->a:Ljava/util/Set;

    .line 9
    .line 10
    invoke-static {v0, p1, p2, p3}, LD2/a$a;->b(Landroid/os/ResultReceiver;IILandroid/content/Intent;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    iput-boolean p1, p0, Landroidx/credentials/playservices/HiddenActivity;->b:Z

    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 14

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p0, v0, v0}, Landroid/app/Activity;->overridePendingTransition(II)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const-string v2, "TYPE"

    .line 13
    .line 14
    invoke-virtual {v1, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    const-string v3, "RESULT_RECEIVER"

    .line 23
    .line 24
    invoke-virtual {v2, v3}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    check-cast v2, Landroid/os/ResultReceiver;

    .line 29
    .line 30
    iput-object v2, p0, Landroidx/credentials/playservices/HiddenActivity;->a:Landroid/os/ResultReceiver;

    .line 31
    .line 32
    if-nez v2, :cond_0

    .line 33
    .line 34
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 35
    .line 36
    .line 37
    :cond_0
    if-eqz p1, :cond_1

    .line 38
    .line 39
    const-string v2, "androidx.credentials.playservices.AWAITING_RESULT"

    .line 40
    .line 41
    invoke-virtual {p1, v2, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    iput-boolean p1, p0, Landroidx/credentials/playservices/HiddenActivity;->b:Z

    .line 46
    .line 47
    :cond_1
    iget-boolean p1, p0, Landroidx/credentials/playservices/HiddenActivity;->b:Z

    .line 48
    .line 49
    if-eqz p1, :cond_2

    .line 50
    .line 51
    goto/16 :goto_0

    .line 52
    .line 53
    :cond_2
    if-eqz v1, :cond_c

    .line 54
    .line 55
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    const/4 v2, 0x0

    .line 60
    const/4 v3, 0x1

    .line 61
    const-string v4, "ACTIVITY_REQUEST_CODE"

    .line 62
    .line 63
    const-string v5, "REQUEST_TYPE"

    .line 64
    .line 65
    sparse-switch p1, :sswitch_data_0

    .line 66
    .line 67
    .line 68
    goto/16 :goto_1

    .line 69
    .line 70
    :sswitch_0
    const-string p1, "SIGN_IN_INTENT"

    .line 71
    .line 72
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    if-nez p1, :cond_3

    .line 77
    .line 78
    goto/16 :goto_1

    .line 79
    .line 80
    :cond_3
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-virtual {p1, v5}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    check-cast p1, LXd/d;

    .line 89
    .line 90
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    invoke-virtual {v1, v4, v3}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    if-eqz p1, :cond_4

    .line 99
    .line 100
    new-instance v2, LEe/l;

    .line 101
    .line 102
    new-instance v3, LXd/s;

    .line 103
    .line 104
    invoke-direct {v3}, LXd/s;-><init>()V

    .line 105
    .line 106
    .line 107
    invoke-direct {v2, p0, v3}, LEe/l;-><init>(Landroid/app/Activity;LXd/s;)V

    .line 108
    .line 109
    .line 110
    iget-object v5, p1, LXd/d;->a:Ljava/lang/String;

    .line 111
    .line 112
    invoke-static {v5}, Lne/m;->h(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    new-instance v4, LXd/d;

    .line 116
    .line 117
    iget-boolean v9, p1, LXd/d;->e:Z

    .line 118
    .line 119
    iget v10, p1, LXd/d;->f:I

    .line 120
    .line 121
    iget-object v6, p1, LXd/d;->b:Ljava/lang/String;

    .line 122
    .line 123
    iget-object v7, v2, LEe/l;->l:Ljava/lang/String;

    .line 124
    .line 125
    iget-object v8, p1, LXd/d;->d:Ljava/lang/String;

    .line 126
    .line 127
    invoke-direct/range {v4 .. v10}, LXd/d;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    .line 128
    .line 129
    .line 130
    invoke-static {}, Lle/p;->a()Lle/p$a;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    sget-object v3, LEe/n;->b:Lje/d;

    .line 135
    .line 136
    filled-new-array {v3}, [Lje/d;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    iput-object v3, p1, Lle/p$a;->c:[Lje/d;

    .line 141
    .line 142
    new-instance v3, LEe/g;

    .line 143
    .line 144
    invoke-direct {v3, v2, v4}, LEe/g;-><init>(LEe/l;LXd/d;)V

    .line 145
    .line 146
    .line 147
    iput-object v3, p1, Lle/p$a;->a:Lle/n;

    .line 148
    .line 149
    const/16 v3, 0x613

    .line 150
    .line 151
    iput v3, p1, Lle/p$a;->d:I

    .line 152
    .line 153
    invoke-virtual {p1}, Lle/p$a;->a()Lle/P;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    invoke-virtual {v2, v0, p1}, Lke/f;->d(ILle/P;)LVe/F;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    new-instance p1, LC2/l;

    .line 162
    .line 163
    invoke-direct {p1, p0, v1}, LC2/l;-><init>(Landroidx/credentials/playservices/HiddenActivity;I)V

    .line 164
    .line 165
    .line 166
    new-instance v1, LC2/e;

    .line 167
    .line 168
    invoke-direct {v1, p1, v0}, LC2/e;-><init>(Ljava/lang/Object;I)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 172
    .line 173
    .line 174
    sget-object p1, LVe/m;->a:LVe/E;

    .line 175
    .line 176
    invoke-virtual {v2, p1, v1}, LVe/F;->g(Ljava/util/concurrent/Executor;LVe/g;)LVe/F;

    .line 177
    .line 178
    .line 179
    new-instance v0, LC2/f;

    .line 180
    .line 181
    invoke-direct {v0, p0}, LC2/f;-><init>(Ljava/lang/Object;)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v2, p1, v0}, LVe/F;->e(Ljava/util/concurrent/Executor;LVe/f;)LVe/F;

    .line 185
    .line 186
    .line 187
    :cond_4
    if-nez v2, :cond_b

    .line 188
    .line 189
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 190
    .line 191
    .line 192
    return-void

    .line 193
    :sswitch_1
    const-string p1, "CREATE_PASSWORD"

    .line 194
    .line 195
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    move-result p1

    .line 199
    if-nez p1, :cond_5

    .line 200
    .line 201
    goto/16 :goto_1

    .line 202
    .line 203
    :cond_5
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 204
    .line 205
    .line 206
    move-result-object p1

    .line 207
    invoke-virtual {p1, v5}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 208
    .line 209
    .line 210
    move-result-object p1

    .line 211
    check-cast p1, LXd/e;

    .line 212
    .line 213
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 214
    .line 215
    .line 216
    move-result-object v1

    .line 217
    invoke-virtual {v1, v4, v3}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 218
    .line 219
    .line 220
    move-result v1

    .line 221
    if-eqz p1, :cond_6

    .line 222
    .line 223
    new-instance v2, LEe/d;

    .line 224
    .line 225
    new-instance v3, LXd/j;

    .line 226
    .line 227
    invoke-direct {v3}, LXd/j;-><init>()V

    .line 228
    .line 229
    .line 230
    invoke-direct {v2, p0, v3}, LEe/d;-><init>(Landroidx/credentials/playservices/HiddenActivity;LXd/j;)V

    .line 231
    .line 232
    .line 233
    new-instance v3, LXd/e;

    .line 234
    .line 235
    iget-object v4, p1, LXd/e;->a:LXd/g;

    .line 236
    .line 237
    iget-object v5, v2, LEe/d;->l:Ljava/lang/String;

    .line 238
    .line 239
    iget p1, p1, LXd/e;->c:I

    .line 240
    .line 241
    invoke-direct {v3, v4, v5, p1}, LXd/e;-><init>(LXd/g;Ljava/lang/String;I)V

    .line 242
    .line 243
    .line 244
    invoke-static {}, Lle/p;->a()Lle/p$a;

    .line 245
    .line 246
    .line 247
    move-result-object p1

    .line 248
    sget-object v4, LEe/n;->a:Lje/d;

    .line 249
    .line 250
    filled-new-array {v4}, [Lje/d;

    .line 251
    .line 252
    .line 253
    move-result-object v4

    .line 254
    iput-object v4, p1, Lle/p$a;->c:[Lje/d;

    .line 255
    .line 256
    new-instance v4, LB5/c;

    .line 257
    .line 258
    invoke-direct {v4, v2, v3}, LB5/c;-><init>(LEe/d;LXd/e;)V

    .line 259
    .line 260
    .line 261
    iput-object v4, p1, Lle/p$a;->a:Lle/n;

    .line 262
    .line 263
    iput-boolean v0, p1, Lle/p$a;->b:Z

    .line 264
    .line 265
    const/16 v3, 0x600

    .line 266
    .line 267
    iput v3, p1, Lle/p$a;->d:I

    .line 268
    .line 269
    invoke-virtual {p1}, Lle/p$a;->a()Lle/P;

    .line 270
    .line 271
    .line 272
    move-result-object p1

    .line 273
    invoke-virtual {v2, v0, p1}, Lke/f;->d(ILle/P;)LVe/F;

    .line 274
    .line 275
    .line 276
    move-result-object v2

    .line 277
    new-instance p1, LC2/j;

    .line 278
    .line 279
    invoke-direct {p1, p0, v1}, LC2/j;-><init>(Landroidx/credentials/playservices/HiddenActivity;I)V

    .line 280
    .line 281
    .line 282
    new-instance v1, LC2/c;

    .line 283
    .line 284
    invoke-direct {v1, p1, v0}, LC2/c;-><init>(Ljava/lang/Object;I)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 288
    .line 289
    .line 290
    sget-object p1, LVe/m;->a:LVe/E;

    .line 291
    .line 292
    invoke-virtual {v2, p1, v1}, LVe/F;->g(Ljava/util/concurrent/Executor;LVe/g;)LVe/F;

    .line 293
    .line 294
    .line 295
    new-instance v0, LC2/d;

    .line 296
    .line 297
    invoke-direct {v0, p0}, LC2/d;-><init>(Ljava/lang/Object;)V

    .line 298
    .line 299
    .line 300
    invoke-virtual {v2, p1, v0}, LVe/F;->e(Ljava/util/concurrent/Executor;LVe/f;)LVe/F;

    .line 301
    .line 302
    .line 303
    :cond_6
    if-nez v2, :cond_b

    .line 304
    .line 305
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 306
    .line 307
    .line 308
    return-void

    .line 309
    :sswitch_2
    const-string p1, "CREATE_PUBLIC_KEY_CREDENTIAL"

    .line 310
    .line 311
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 312
    .line 313
    .line 314
    move-result p1

    .line 315
    if-nez p1, :cond_7

    .line 316
    .line 317
    goto/16 :goto_1

    .line 318
    .line 319
    :cond_7
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 320
    .line 321
    .line 322
    move-result-object p1

    .line 323
    invoke-virtual {p1, v5}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 324
    .line 325
    .line 326
    move-result-object p1

    .line 327
    check-cast p1, Lze/j;

    .line 328
    .line 329
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 330
    .line 331
    .line 332
    move-result-object v1

    .line 333
    invoke-virtual {v1, v4, v3}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 334
    .line 335
    .line 336
    move-result v1

    .line 337
    if-eqz p1, :cond_8

    .line 338
    .line 339
    sget v2, Lxe/a;->a:I

    .line 340
    .line 341
    new-instance v3, Lye/a;

    .line 342
    .line 343
    sget-object v7, Lke/a$d;->G:Lke/a$d$c;

    .line 344
    .line 345
    new-instance v2, LEi/k0;

    .line 346
    .line 347
    const/16 v4, 0x9

    .line 348
    .line 349
    invoke-direct {v2, v4}, LEi/k0;-><init>(I)V

    .line 350
    .line 351
    .line 352
    invoke-virtual {p0}, Landroid/content/Context;->getMainLooper()Landroid/os/Looper;

    .line 353
    .line 354
    .line 355
    move-result-object v4

    .line 356
    const-string v5, "Looper must not be null."

    .line 357
    .line 358
    invoke-static {v4, v5}, Lne/m;->i(Ljava/lang/Object;Ljava/lang/String;)V

    .line 359
    .line 360
    .line 361
    new-instance v8, Lke/f$a;

    .line 362
    .line 363
    invoke-direct {v8, v2, v4}, Lke/f$a;-><init>(LEi/k0;Landroid/os/Looper;)V

    .line 364
    .line 365
    .line 366
    sget-object v6, Lye/a;->l:Lke/a;

    .line 367
    .line 368
    move-object v5, p0

    .line 369
    move-object v4, p0

    .line 370
    invoke-direct/range {v3 .. v8}, Lke/f;-><init>(Landroid/content/Context;Landroid/app/Activity;Lke/a;Lke/a$d;Lke/f$a;)V

    .line 371
    .line 372
    .line 373
    invoke-static {}, Lle/p;->a()Lle/p$a;

    .line 374
    .line 375
    .line 376
    move-result-object v2

    .line 377
    new-instance v4, Lcom/google/android/gms/internal/cast/g0;

    .line 378
    .line 379
    invoke-direct {v4, v3, p1}, Lcom/google/android/gms/internal/cast/g0;-><init>(Lye/a;Lze/j;)V

    .line 380
    .line 381
    .line 382
    iput-object v4, v2, Lle/p$a;->a:Lle/n;

    .line 383
    .line 384
    const/16 p1, 0x151f

    .line 385
    .line 386
    iput p1, v2, Lle/p$a;->d:I

    .line 387
    .line 388
    invoke-virtual {v2}, Lle/p$a;->a()Lle/P;

    .line 389
    .line 390
    .line 391
    move-result-object p1

    .line 392
    invoke-virtual {v3, v0, p1}, Lke/f;->d(ILle/P;)LVe/F;

    .line 393
    .line 394
    .line 395
    move-result-object v2

    .line 396
    new-instance p1, LC2/k;

    .line 397
    .line 398
    invoke-direct {p1, p0, v1}, LC2/k;-><init>(Landroidx/credentials/playservices/HiddenActivity;I)V

    .line 399
    .line 400
    .line 401
    new-instance v1, LC2/a;

    .line 402
    .line 403
    invoke-direct {v1, p1, v0}, LC2/a;-><init>(Ljava/lang/Object;I)V

    .line 404
    .line 405
    .line 406
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 407
    .line 408
    .line 409
    sget-object p1, LVe/m;->a:LVe/E;

    .line 410
    .line 411
    invoke-virtual {v2, p1, v1}, LVe/F;->g(Ljava/util/concurrent/Executor;LVe/g;)LVe/F;

    .line 412
    .line 413
    .line 414
    new-instance v1, LC2/b;

    .line 415
    .line 416
    invoke-direct {v1, p0, v0}, LC2/b;-><init>(Ljava/lang/Object;I)V

    .line 417
    .line 418
    .line 419
    invoke-virtual {v2, p1, v1}, LVe/F;->e(Ljava/util/concurrent/Executor;LVe/f;)LVe/F;

    .line 420
    .line 421
    .line 422
    :cond_8
    if-nez v2, :cond_b

    .line 423
    .line 424
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 425
    .line 426
    .line 427
    return-void

    .line 428
    :sswitch_3
    const-string p1, "BEGIN_SIGN_IN"

    .line 429
    .line 430
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 431
    .line 432
    .line 433
    move-result p1

    .line 434
    if-nez p1, :cond_9

    .line 435
    .line 436
    goto/16 :goto_1

    .line 437
    .line 438
    :cond_9
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 439
    .line 440
    .line 441
    move-result-object p1

    .line 442
    invoke-virtual {p1, v5}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 443
    .line 444
    .line 445
    move-result-object p1

    .line 446
    check-cast p1, LXd/a;

    .line 447
    .line 448
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 449
    .line 450
    .line 451
    move-result-object v1

    .line 452
    invoke-virtual {v1, v4, v3}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 453
    .line 454
    .line 455
    move-result v1

    .line 456
    if-eqz p1, :cond_a

    .line 457
    .line 458
    new-instance v3, LEe/l;

    .line 459
    .line 460
    new-instance v4, LXd/s;

    .line 461
    .line 462
    invoke-direct {v4}, LXd/s;-><init>()V

    .line 463
    .line 464
    .line 465
    invoke-direct {v3, p0, v4}, LEe/l;-><init>(Landroid/app/Activity;LXd/s;)V

    .line 466
    .line 467
    .line 468
    new-instance v4, LXd/a$d;

    .line 469
    .line 470
    invoke-direct {v4, v0}, LXd/a$d;-><init>(Z)V

    .line 471
    .line 472
    .line 473
    new-instance v5, LXd/a$a;

    .line 474
    .line 475
    const/4 v9, 0x1

    .line 476
    const/4 v10, 0x0

    .line 477
    const/4 v6, 0x0

    .line 478
    const/4 v7, 0x0

    .line 479
    const/4 v8, 0x0

    .line 480
    const/4 v11, 0x0

    .line 481
    const/4 v12, 0x0

    .line 482
    invoke-direct/range {v5 .. v12}, LXd/a$a;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/ArrayList;Z)V

    .line 483
    .line 484
    .line 485
    new-instance v4, LXd/a$c;

    .line 486
    .line 487
    invoke-direct {v4, v0, v2, v2}, LXd/a$c;-><init>(Z[BLjava/lang/String;)V

    .line 488
    .line 489
    .line 490
    new-instance v4, LXd/a$b;

    .line 491
    .line 492
    invoke-direct {v4, v0, v2}, LXd/a$b;-><init>(ZLjava/lang/String;)V

    .line 493
    .line 494
    .line 495
    iget-object v7, p1, LXd/a;->b:LXd/a$a;

    .line 496
    .line 497
    invoke-static {v7}, Lne/m;->h(Ljava/lang/Object;)V

    .line 498
    .line 499
    .line 500
    iget-object v6, p1, LXd/a;->a:LXd/a$d;

    .line 501
    .line 502
    invoke-static {v6}, Lne/m;->h(Ljava/lang/Object;)V

    .line 503
    .line 504
    .line 505
    iget-object v11, p1, LXd/a;->f:LXd/a$c;

    .line 506
    .line 507
    invoke-static {v11}, Lne/m;->h(Ljava/lang/Object;)V

    .line 508
    .line 509
    .line 510
    iget-object v12, p1, LXd/a;->g:LXd/a$b;

    .line 511
    .line 512
    invoke-static {v12}, Lne/m;->h(Ljava/lang/Object;)V

    .line 513
    .line 514
    .line 515
    new-instance v5, LXd/a;

    .line 516
    .line 517
    iget v10, p1, LXd/a;->e:I

    .line 518
    .line 519
    iget-boolean v13, p1, LXd/a;->h:Z

    .line 520
    .line 521
    iget-object v8, v3, LEe/l;->l:Ljava/lang/String;

    .line 522
    .line 523
    iget-boolean v9, p1, LXd/a;->d:Z

    .line 524
    .line 525
    invoke-direct/range {v5 .. v13}, LXd/a;-><init>(LXd/a$d;LXd/a$a;Ljava/lang/String;ZILXd/a$c;LXd/a$b;Z)V

    .line 526
    .line 527
    .line 528
    invoke-static {}, Lle/p;->a()Lle/p$a;

    .line 529
    .line 530
    .line 531
    move-result-object p1

    .line 532
    new-instance v2, Lje/d;

    .line 533
    .line 534
    const-string v4, "auth_api_credentials_begin_sign_in"

    .line 535
    .line 536
    const-wide/16 v6, 0x8

    .line 537
    .line 538
    invoke-direct {v2, v4, v6, v7}, Lje/d;-><init>(Ljava/lang/String;J)V

    .line 539
    .line 540
    .line 541
    filled-new-array {v2}, [Lje/d;

    .line 542
    .line 543
    .line 544
    move-result-object v2

    .line 545
    iput-object v2, p1, Lle/p$a;->c:[Lje/d;

    .line 546
    .line 547
    new-instance v2, LEe/f;

    .line 548
    .line 549
    invoke-direct {v2, v3, v5}, LEe/f;-><init>(LEe/l;LXd/a;)V

    .line 550
    .line 551
    .line 552
    iput-object v2, p1, Lle/p$a;->a:Lle/n;

    .line 553
    .line 554
    iput-boolean v0, p1, Lle/p$a;->b:Z

    .line 555
    .line 556
    const/16 v2, 0x611

    .line 557
    .line 558
    iput v2, p1, Lle/p$a;->d:I

    .line 559
    .line 560
    invoke-virtual {p1}, Lle/p$a;->a()Lle/P;

    .line 561
    .line 562
    .line 563
    move-result-object p1

    .line 564
    invoke-virtual {v3, v0, p1}, Lke/f;->d(ILle/P;)LVe/F;

    .line 565
    .line 566
    .line 567
    move-result-object v2

    .line 568
    new-instance p1, LC2/i;

    .line 569
    .line 570
    invoke-direct {p1, p0, v1}, LC2/i;-><init>(Landroidx/credentials/playservices/HiddenActivity;I)V

    .line 571
    .line 572
    .line 573
    new-instance v0, LC2/g;

    .line 574
    .line 575
    invoke-direct {v0, p1}, LC2/g;-><init>(Ljava/lang/Object;)V

    .line 576
    .line 577
    .line 578
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 579
    .line 580
    .line 581
    sget-object p1, LVe/m;->a:LVe/E;

    .line 582
    .line 583
    invoke-virtual {v2, p1, v0}, LVe/F;->g(Ljava/util/concurrent/Executor;LVe/g;)LVe/F;

    .line 584
    .line 585
    .line 586
    new-instance v0, LC2/h;

    .line 587
    .line 588
    invoke-direct {v0, p0}, LC2/h;-><init>(Ljava/lang/Object;)V

    .line 589
    .line 590
    .line 591
    invoke-virtual {v2, p1, v0}, LVe/F;->e(Ljava/util/concurrent/Executor;LVe/f;)LVe/F;

    .line 592
    .line 593
    .line 594
    :cond_a
    if-nez v2, :cond_b

    .line 595
    .line 596
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 597
    .line 598
    .line 599
    :cond_b
    :goto_0
    return-void

    .line 600
    :cond_c
    :goto_1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 601
    .line 602
    .line 603
    return-void

    .line 604
    nop

    .line 605
    :sswitch_data_0
    .sparse-switch
        -0x1a4a0ecf -> :sswitch_3
        0xed33ea -> :sswitch_2
        0x4a4e227e -> :sswitch_1
        0x760d02f4 -> :sswitch_0
    .end sparse-switch
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    const-string v0, "outState"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "androidx.credentials.playservices.AWAITING_RESULT"

    .line 7
    .line 8
    iget-boolean v1, p0, Landroidx/credentials/playservices/HiddenActivity;->b:Z

    .line 9
    .line 10
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 11
    .line 12
    .line 13
    invoke-super {p0, p1}, Landroid/app/Activity;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
