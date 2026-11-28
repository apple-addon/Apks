.class public final Lce/b;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final n:Lge/b;

.field public static final o:Ljava/lang/Object;

.field public static volatile p:Lce/b;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lce/s;

.field public final c:Lce/j;

.field public final d:Lce/n;

.field public final e:Lce/c;

.field public final f:Lge/B;

.field public final g:Lcom/google/android/gms/internal/cast/F;

.field public final h:Lcom/google/android/gms/internal/cast/Z;

.field public final i:Lcom/google/android/gms/internal/cast/U;

.field public final j:Ljava/util/List;

.field public final k:Lcom/google/android/gms/internal/cast/d0;

.field public final l:Lcom/google/android/gms/internal/cast/J;

.field public m:Lce/d;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lge/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "CastContext"

    .line 5
    .line 6
    invoke-direct {v0, v2, v1}, Lge/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lce/b;->n:Lge/b;

    .line 10
    .line 11
    new-instance v0, Ljava/lang/Object;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    sput-object v0, Lce/b;->o:Ljava/lang/Object;

    .line 17
    .line 18
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lce/c;Ljava/util/List;Lcom/google/android/gms/internal/cast/Z;Lge/B;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lce/f;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lce/b;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Lce/b;->e:Lce/c;

    .line 7
    .line 8
    iput-object p4, p0, Lce/b;->h:Lcom/google/android/gms/internal/cast/Z;

    .line 9
    .line 10
    iput-object p5, p0, Lce/b;->f:Lge/B;

    .line 11
    .line 12
    iput-object p3, p0, Lce/b;->j:Ljava/util/List;

    .line 13
    .line 14
    new-instance v0, Lcom/google/android/gms/internal/cast/U;

    .line 15
    .line 16
    invoke-direct {v0, p1}, Lcom/google/android/gms/internal/cast/U;-><init>(Landroid/content/Context;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lce/b;->i:Lcom/google/android/gms/internal/cast/U;

    .line 20
    .line 21
    iget-object v0, p4, Lcom/google/android/gms/internal/cast/Z;->i:Lcom/google/android/gms/internal/cast/d0;

    .line 22
    .line 23
    iput-object v0, p0, Lce/b;->k:Lcom/google/android/gms/internal/cast/d0;

    .line 24
    .line 25
    iget-object v0, p2, Lce/c;->a:Ljava/lang/String;

    .line 26
    .line 27
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    new-instance v0, Lcom/google/android/gms/internal/cast/J;

    .line 34
    .line 35
    invoke-direct {v0, p1, p2, p4}, Lcom/google/android/gms/internal/cast/J;-><init>(Landroid/content/Context;Lce/c;Lcom/google/android/gms/internal/cast/Z;)V

    .line 36
    .line 37
    .line 38
    :goto_0
    iput-object v0, p0, Lce/b;->l:Lcom/google/android/gms/internal/cast/J;

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_0
    const/4 v0, 0x0

    .line 42
    goto :goto_0

    .line 43
    :goto_1
    new-instance v0, Ljava/util/HashMap;

    .line 44
    .line 45
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 46
    .line 47
    .line 48
    iget-object v1, p0, Lce/b;->l:Lcom/google/android/gms/internal/cast/J;

    .line 49
    .line 50
    if-eqz v1, :cond_1

    .line 51
    .line 52
    iget-object v2, v1, Lce/l;->b:Ljava/lang/String;

    .line 53
    .line 54
    iget-object v1, v1, Lce/l;->c:Lce/L;

    .line 55
    .line 56
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    :cond_1
    const/4 v1, 0x1

    .line 60
    if-eqz p3, :cond_2

    .line 61
    .line 62
    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 63
    .line 64
    .line 65
    move-result-object p3

    .line 66
    :goto_2
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    if-eqz v2, :cond_2

    .line 71
    .line 72
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    check-cast v2, Lce/l;

    .line 77
    .line 78
    const-string v3, "Additional SessionProvider must not be null."

    .line 79
    .line 80
    invoke-static {v2, v3}, Lne/m;->i(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    const-string v3, "Category for SessionProvider must not be null or empty string."

    .line 84
    .line 85
    iget-object v4, v2, Lce/l;->b:Ljava/lang/String;

    .line 86
    .line 87
    invoke-static {v4, v3}, Lne/m;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, v4}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v3

    .line 94
    xor-int/2addr v3, v1

    .line 95
    new-instance v5, Ljava/lang/StringBuilder;

    .line 96
    .line 97
    const-string v6, "SessionProvider for category "

    .line 98
    .line 99
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    const-string v6, " already added"

    .line 106
    .line 107
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v5

    .line 114
    invoke-static {v5, v3}, Lne/m;->a(Ljava/lang/String;Z)V

    .line 115
    .line 116
    .line 117
    iget-object v2, v2, Lce/l;->c:Lce/L;

    .line 118
    .line 119
    invoke-virtual {v0, v4, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    goto :goto_2

    .line 123
    :cond_2
    new-instance p3, Lce/Q;

    .line 124
    .line 125
    invoke-direct {p3, v1}, Lce/Q;-><init>(I)V

    .line 126
    .line 127
    .line 128
    iput-object p3, p2, Lce/c;->M:Lce/Q;

    .line 129
    .line 130
    :try_start_0
    invoke-static {p1}, Lcom/google/android/gms/internal/cast/G;->a(Landroid/content/Context;)Lcom/google/android/gms/internal/cast/L;

    .line 131
    .line 132
    .line 133
    move-result-object p3

    .line 134
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    new-instance v3, Lve/b;

    .line 139
    .line 140
    invoke-direct {v3, v2}, Lve/b;-><init>(Ljava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    invoke-interface {p3, v3, p2, p4, v0}, Lcom/google/android/gms/internal/cast/L;->U1(Lve/b;Lce/c;Lcom/google/android/gms/internal/cast/Z;Ljava/util/HashMap;)Lce/s;

    .line 144
    .line 145
    .line 146
    move-result-object p3
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_3

    .line 147
    iput-object p3, p0, Lce/b;->b:Lce/s;

    .line 148
    .line 149
    :try_start_1
    invoke-interface {p3}, Lce/s;->g()Lce/x;

    .line 150
    .line 151
    .line 152
    move-result-object p4
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_2

    .line 153
    new-instance v0, Lce/n;

    .line 154
    .line 155
    invoke-direct {v0, p4}, Lce/n;-><init>(Lce/x;)V

    .line 156
    .line 157
    .line 158
    iput-object v0, p0, Lce/b;->d:Lce/n;

    .line 159
    .line 160
    :try_start_2
    invoke-interface {p3}, Lce/s;->h()Lce/F;

    .line 161
    .line 162
    .line 163
    move-result-object p4
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_1

    .line 164
    new-instance v0, Lce/j;

    .line 165
    .line 166
    invoke-direct {v0, p4, p1}, Lce/j;-><init>(Lce/F;Landroid/content/Context;)V

    .line 167
    .line 168
    .line 169
    iput-object v0, p0, Lce/b;->c:Lce/j;

    .line 170
    .line 171
    const-string p4, "The log tag cannot be null or empty."

    .line 172
    .line 173
    const-string v2, "PrecacheManager"

    .line 174
    .line 175
    invoke-static {v2, p4}, Lne/m;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    iget-object p4, p0, Lce/b;->k:Lcom/google/android/gms/internal/cast/d0;

    .line 179
    .line 180
    if-eqz p4, :cond_3

    .line 181
    .line 182
    iput-object v0, p4, Lcom/google/android/gms/internal/cast/d0;->g:Lce/j;

    .line 183
    .line 184
    iget-object v0, p4, Lcom/google/android/gms/internal/cast/d0;->c:Lcom/google/android/gms/internal/cast/s0;

    .line 185
    .line 186
    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    new-instance v2, Lcom/apple/android/music/common/views/b;

    .line 190
    .line 191
    const/4 v3, 0x1

    .line 192
    invoke-direct {v2, p4, v3}, Lcom/apple/android/music/common/views/b;-><init>(Ljava/lang/Object;I)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 196
    .line 197
    .line 198
    :cond_3
    new-instance p4, Lcom/google/android/gms/internal/cast/r0;

    .line 199
    .line 200
    const/4 v0, 0x3

    .line 201
    invoke-static {v0}, Ljava/util/concurrent/Executors;->newFixedThreadPool(I)Ljava/util/concurrent/ExecutorService;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    instance-of v2, v0, Lcom/google/android/gms/internal/cast/b6;

    .line 206
    .line 207
    if-eqz v2, :cond_4

    .line 208
    .line 209
    check-cast v0, Lcom/google/android/gms/internal/cast/b6;

    .line 210
    .line 211
    goto :goto_4

    .line 212
    :cond_4
    instance-of v2, v0, Ljava/util/concurrent/ScheduledExecutorService;

    .line 213
    .line 214
    if-eqz v2, :cond_5

    .line 215
    .line 216
    new-instance v2, Lcom/google/android/gms/internal/cast/f6;

    .line 217
    .line 218
    check-cast v0, Ljava/util/concurrent/ScheduledExecutorService;

    .line 219
    .line 220
    invoke-direct {v2, v0}, Lcom/google/android/gms/internal/cast/f6;-><init>(Ljava/util/concurrent/ScheduledExecutorService;)V

    .line 221
    .line 222
    .line 223
    :goto_3
    move-object v0, v2

    .line 224
    goto :goto_4

    .line 225
    :cond_5
    new-instance v2, Lcom/google/android/gms/internal/cast/c6;

    .line 226
    .line 227
    invoke-direct {v2, v0}, Lcom/google/android/gms/internal/cast/c6;-><init>(Ljava/util/concurrent/ExecutorService;)V

    .line 228
    .line 229
    .line 230
    goto :goto_3

    .line 231
    :goto_4
    invoke-direct {p4, p1, v0}, Lcom/google/android/gms/internal/cast/r0;-><init>(Landroid/content/Context;Lcom/google/android/gms/internal/cast/b6;)V

    .line 232
    .line 233
    .line 234
    const-string p1, "BaseNetUtils"

    .line 235
    .line 236
    const-string v0, "The log tag cannot be null or empty."

    .line 237
    .line 238
    invoke-static {p1, v0}, Lne/m;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    const/4 p1, 0x0

    .line 242
    new-array v0, p1, [Ljava/lang/Object;

    .line 243
    .line 244
    sget-object v2, Lcom/google/android/gms/internal/cast/r0;->l:Lge/b;

    .line 245
    .line 246
    const-string v3, "Start monitoring connectivity changes"

    .line 247
    .line 248
    invoke-virtual {v2, v3, v0}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 249
    .line 250
    .line 251
    iget-boolean v0, p4, Lcom/google/android/gms/internal/cast/r0;->f:Z

    .line 252
    .line 253
    if-eqz v0, :cond_6

    .line 254
    .line 255
    goto :goto_6

    .line 256
    :cond_6
    iget-object v0, p4, Lcom/google/android/gms/internal/cast/r0;->c:Landroid/net/ConnectivityManager;

    .line 257
    .line 258
    if-eqz v0, :cond_9

    .line 259
    .line 260
    const-string v2, "android.permission.ACCESS_NETWORK_STATE"

    .line 261
    .line 262
    iget-object v3, p4, Lcom/google/android/gms/internal/cast/r0;->g:Landroid/content/Context;

    .line 263
    .line 264
    invoke-static {v3, v2}, Ll2/a;->a(Landroid/content/Context;Ljava/lang/String;)I

    .line 265
    .line 266
    .line 267
    move-result v2

    .line 268
    if-nez v2, :cond_9

    .line 269
    .line 270
    invoke-virtual {v0}, Landroid/net/ConnectivityManager;->getActiveNetwork()Landroid/net/Network;

    .line 271
    .line 272
    .line 273
    move-result-object v2

    .line 274
    if-eqz v2, :cond_7

    .line 275
    .line 276
    invoke-virtual {v0, v2}, Landroid/net/ConnectivityManager;->getLinkProperties(Landroid/net/Network;)Landroid/net/LinkProperties;

    .line 277
    .line 278
    .line 279
    move-result-object v4

    .line 280
    if-eqz v4, :cond_7

    .line 281
    .line 282
    invoke-virtual {p4, v2, v4}, Lcom/google/android/gms/internal/cast/r0;->a(Landroid/net/Network;Landroid/net/LinkProperties;)V

    .line 283
    .line 284
    .line 285
    :cond_7
    new-instance v2, Landroid/net/NetworkRequest$Builder;

    .line 286
    .line 287
    invoke-direct {v2}, Landroid/net/NetworkRequest$Builder;-><init>()V

    .line 288
    .line 289
    .line 290
    invoke-virtual {v2, v1}, Landroid/net/NetworkRequest$Builder;->addTransportType(I)Landroid/net/NetworkRequest$Builder;

    .line 291
    .line 292
    .line 293
    move-result-object v2

    .line 294
    iget-boolean v4, p4, Lcom/google/android/gms/internal/cast/r0;->i:Z

    .line 295
    .line 296
    if-eqz v4, :cond_8

    .line 297
    .line 298
    invoke-static {v2}, LJ3/x0;->c(Landroid/net/NetworkRequest$Builder;)V

    .line 299
    .line 300
    .line 301
    goto :goto_5

    .line 302
    :cond_8
    iget-object v4, p4, Lcom/google/android/gms/internal/cast/r0;->j:Lcom/google/android/gms/internal/cast/p0;

    .line 303
    .line 304
    new-instance v5, Landroid/content/IntentFilter;

    .line 305
    .line 306
    const-string v6, "android.net.wifi.STATE_CHANGE"

    .line 307
    .line 308
    invoke-direct {v5, v6}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 309
    .line 310
    .line 311
    invoke-virtual {v3, v4, v5}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 312
    .line 313
    .line 314
    :goto_5
    invoke-virtual {v2}, Landroid/net/NetworkRequest$Builder;->build()Landroid/net/NetworkRequest;

    .line 315
    .line 316
    .line 317
    move-result-object v2

    .line 318
    iget-object v3, p4, Lcom/google/android/gms/internal/cast/r0;->b:Lcom/google/android/gms/internal/cast/o0;

    .line 319
    .line 320
    invoke-virtual {v0, v2, v3}, Landroid/net/ConnectivityManager;->registerNetworkCallback(Landroid/net/NetworkRequest;Landroid/net/ConnectivityManager$NetworkCallback;)V

    .line 321
    .line 322
    .line 323
    iput-boolean v1, p4, Lcom/google/android/gms/internal/cast/r0;->f:Z

    .line 324
    .line 325
    :cond_9
    :goto_6
    new-instance p4, Lcom/google/android/gms/internal/cast/F;

    .line 326
    .line 327
    invoke-direct {p4}, Lcom/google/android/gms/internal/cast/F;-><init>()V

    .line 328
    .line 329
    .line 330
    iput-object p4, p0, Lce/b;->g:Lcom/google/android/gms/internal/cast/F;

    .line 331
    .line 332
    :try_start_3
    invoke-interface {p3, p4}, Lce/s;->v1(Lcom/google/android/gms/internal/cast/F;)V
    :try_end_3
    .catch Landroid/os/RemoteException; {:try_start_3 .. :try_end_3} :catch_0

    .line 333
    .line 334
    .line 335
    iget-object p3, p0, Lce/b;->i:Lcom/google/android/gms/internal/cast/U;

    .line 336
    .line 337
    iget-object p3, p3, Lcom/google/android/gms/internal/cast/U;->a:Lcom/google/android/gms/internal/cast/S;

    .line 338
    .line 339
    iget-object p4, p4, Lcom/google/android/gms/internal/cast/F;->f:Ljava/util/Set;

    .line 340
    .line 341
    invoke-interface {p4, p3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 342
    .line 343
    .line 344
    iget-object p2, p2, Lce/c;->x:Ljava/util/ArrayList;

    .line 345
    .line 346
    invoke-static {p2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 347
    .line 348
    .line 349
    move-result-object p2

    .line 350
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 351
    .line 352
    .line 353
    move-result p2

    .line 354
    if-nez p2, :cond_d

    .line 355
    .line 356
    sget-object p2, Lce/b;->n:Lge/b;

    .line 357
    .line 358
    iget-object p3, p0, Lce/b;->e:Lce/c;

    .line 359
    .line 360
    iget-object p3, p3, Lce/c;->x:Ljava/util/ArrayList;

    .line 361
    .line 362
    invoke-static {p3}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 363
    .line 364
    .line 365
    move-result-object p3

    .line 366
    invoke-static {p3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 367
    .line 368
    .line 369
    move-result-object p3

    .line 370
    new-array p4, p1, [Ljava/lang/Object;

    .line 371
    .line 372
    const-string v0, "Setting Route Discovery for appIds: "

    .line 373
    .line 374
    invoke-virtual {v0, p3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    move-result-object p3

    .line 378
    invoke-virtual {p2, p3, p4}, Lge/b;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 379
    .line 380
    .line 381
    iget-object p2, p0, Lce/b;->i:Lcom/google/android/gms/internal/cast/U;

    .line 382
    .line 383
    iget-object p3, p0, Lce/b;->e:Lce/c;

    .line 384
    .line 385
    iget-object p3, p3, Lce/c;->x:Ljava/util/ArrayList;

    .line 386
    .line 387
    invoke-static {p3}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 388
    .line 389
    .line 390
    move-result-object p3

    .line 391
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 392
    .line 393
    .line 394
    sget-object p4, Lcom/google/android/gms/internal/cast/U;->f:Lge/b;

    .line 395
    .line 396
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 397
    .line 398
    .line 399
    move-result v0

    .line 400
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 401
    .line 402
    .line 403
    move-result-object v1

    .line 404
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 405
    .line 406
    .line 407
    move-result v1

    .line 408
    new-instance v2, Ljava/lang/StringBuilder;

    .line 409
    .line 410
    add-int/lit8 v1, v1, 0x1a

    .line 411
    .line 412
    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 413
    .line 414
    .line 415
    const-string v1, "SetRouteDiscovery for "

    .line 416
    .line 417
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 418
    .line 419
    .line 420
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 421
    .line 422
    .line 423
    const-string v0, " IDs"

    .line 424
    .line 425
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 426
    .line 427
    .line 428
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 429
    .line 430
    .line 431
    move-result-object v0

    .line 432
    new-array v1, p1, [Ljava/lang/Object;

    .line 433
    .line 434
    invoke-virtual {p4, v0, v1}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 435
    .line 436
    .line 437
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 438
    .line 439
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 440
    .line 441
    .line 442
    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 443
    .line 444
    .line 445
    move-result-object p3

    .line 446
    :goto_7
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 447
    .line 448
    .line 449
    move-result v1

    .line 450
    if-eqz v1, :cond_a

    .line 451
    .line 452
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 453
    .line 454
    .line 455
    move-result-object v1

    .line 456
    check-cast v1, Ljava/lang/String;

    .line 457
    .line 458
    invoke-static {v1}, Lcom/google/android/gms/internal/cast/A2;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 459
    .line 460
    .line 461
    move-result-object v1

    .line 462
    invoke-virtual {v0, v1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 463
    .line 464
    .line 465
    goto :goto_7

    .line 466
    :cond_a
    iget-object p3, p2, Lcom/google/android/gms/internal/cast/U;->c:Ljava/util/Map;

    .line 467
    .line 468
    invoke-interface {p3}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 469
    .line 470
    .line 471
    move-result-object v1

    .line 472
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 473
    .line 474
    .line 475
    move-result-object v1

    .line 476
    new-array v2, p1, [Ljava/lang/Object;

    .line 477
    .line 478
    const-string v3, "resetting routes. appIdToRouteInfo has these appId route keys: "

    .line 479
    .line 480
    invoke-virtual {v3, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 481
    .line 482
    .line 483
    move-result-object v1

    .line 484
    invoke-virtual {p4, v1, v2}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 485
    .line 486
    .line 487
    new-instance v1, Ljava/util/HashMap;

    .line 488
    .line 489
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 490
    .line 491
    .line 492
    monitor-enter p3

    .line 493
    :try_start_4
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 494
    .line 495
    .line 496
    move-result-object v2

    .line 497
    :cond_b
    :goto_8
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 498
    .line 499
    .line 500
    move-result v3

    .line 501
    if-eqz v3, :cond_c

    .line 502
    .line 503
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 504
    .line 505
    .line 506
    move-result-object v3

    .line 507
    check-cast v3, Ljava/lang/String;

    .line 508
    .line 509
    invoke-static {v3}, Lcom/google/android/gms/internal/cast/A2;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 510
    .line 511
    .line 512
    move-result-object v4

    .line 513
    invoke-interface {p3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 514
    .line 515
    .line 516
    move-result-object v4

    .line 517
    check-cast v4, Lcom/google/android/gms/internal/cast/Q;

    .line 518
    .line 519
    if-eqz v4, :cond_b

    .line 520
    .line 521
    invoke-virtual {v1, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 522
    .line 523
    .line 524
    goto :goto_8

    .line 525
    :catchall_0
    move-exception v0

    .line 526
    move-object p0, v0

    .line 527
    goto :goto_9

    .line 528
    :cond_c
    invoke-interface {p3}, Ljava/util/Map;->clear()V

    .line 529
    .line 530
    .line 531
    invoke-interface {p3, v1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 532
    .line 533
    .line 534
    monitor-exit p3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 535
    invoke-interface {p3}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 536
    .line 537
    .line 538
    move-result-object p3

    .line 539
    invoke-static {p3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 540
    .line 541
    .line 542
    move-result-object p3

    .line 543
    const-string v1, "Routes reset. appIdToRouteInfo has these appId route keys: "

    .line 544
    .line 545
    invoke-virtual {v1, p3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 546
    .line 547
    .line 548
    move-result-object p3

    .line 549
    new-array v1, p1, [Ljava/lang/Object;

    .line 550
    .line 551
    invoke-virtual {p4, p3, v1}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 552
    .line 553
    .line 554
    iget-object p4, p2, Lcom/google/android/gms/internal/cast/U;->d:Ljava/util/LinkedHashSet;

    .line 555
    .line 556
    monitor-enter p4

    .line 557
    :try_start_5
    invoke-virtual {p4}, Ljava/util/AbstractCollection;->clear()V

    .line 558
    .line 559
    .line 560
    invoke-virtual {p4, v0}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    .line 561
    .line 562
    .line 563
    monitor-exit p4
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 564
    invoke-virtual {p2}, Lcom/google/android/gms/internal/cast/U;->b()V

    .line 565
    .line 566
    .line 567
    goto :goto_a

    .line 568
    :catchall_1
    move-exception v0

    .line 569
    move-object p0, v0

    .line 570
    :try_start_6
    monitor-exit p4
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 571
    throw p0

    .line 572
    :goto_9
    :try_start_7
    monitor-exit p3
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 573
    throw p0

    .line 574
    :cond_d
    :goto_a
    const-string v0, "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED"

    .line 575
    .line 576
    const-string v1, "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE"

    .line 577
    .line 578
    const-string v2, "com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE"

    .line 579
    .line 580
    const-string v3, "com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE"

    .line 581
    .line 582
    const-string v4, "com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED"

    .line 583
    .line 584
    const-string v5, "com.google.android.gms.cast.FLAG_CLIENT_ANALYTICS_ENABLED"

    .line 585
    .line 586
    const-string v6, "com.google.android.gms.cast.FLAG_ANALYTICS_CONSENT_TIMEOUT_SECONDS"

    .line 587
    .line 588
    filled-new-array/range {v0 .. v6}, [Ljava/lang/String;

    .line 589
    .line 590
    .line 591
    move-result-object p2

    .line 592
    invoke-virtual {p5, p2}, Lge/B;->e([Ljava/lang/String;)LVe/F;

    .line 593
    .line 594
    .line 595
    move-result-object p2

    .line 596
    new-instance p3, LRe/E0;

    .line 597
    .line 598
    invoke-direct {p3, p0}, LRe/E0;-><init>(Ljava/lang/Object;)V

    .line 599
    .line 600
    .line 601
    invoke-virtual {p2, p3}, LVe/F;->f(LVe/g;)LVe/F;

    .line 602
    .line 603
    .line 604
    const-string p2, "com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES"

    .line 605
    .line 606
    filled-new-array {p2}, [Ljava/lang/String;

    .line 607
    .line 608
    .line 609
    move-result-object p2

    .line 610
    invoke-static {}, Lle/p;->a()Lle/p$a;

    .line 611
    .line 612
    .line 613
    move-result-object p3

    .line 614
    new-instance p4, LOd/n;

    .line 615
    .line 616
    invoke-direct {p4, p5, p2}, LOd/n;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 617
    .line 618
    .line 619
    iput-object p4, p3, Lle/p$a;->a:Lle/n;

    .line 620
    .line 621
    sget-object p2, Lbe/A;->d:Lje/d;

    .line 622
    .line 623
    filled-new-array {p2}, [Lje/d;

    .line 624
    .line 625
    .line 626
    move-result-object p2

    .line 627
    iput-object p2, p3, Lle/p$a;->c:[Lje/d;

    .line 628
    .line 629
    iput-boolean p1, p3, Lle/p$a;->b:Z

    .line 630
    .line 631
    const/16 p2, 0x20eb

    .line 632
    .line 633
    iput p2, p3, Lle/p$a;->d:I

    .line 634
    .line 635
    invoke-virtual {p3}, Lle/p$a;->a()Lle/P;

    .line 636
    .line 637
    .line 638
    move-result-object p2

    .line 639
    invoke-virtual {p5, p1, p2}, Lke/f;->d(ILle/P;)LVe/F;

    .line 640
    .line 641
    .line 642
    move-result-object p1

    .line 643
    new-instance p2, Lce/M;

    .line 644
    .line 645
    invoke-direct {p2, p0}, Lce/M;-><init>(Lce/b;)V

    .line 646
    .line 647
    .line 648
    invoke-virtual {p1, p2}, LVe/F;->f(LVe/g;)LVe/F;

    .line 649
    .line 650
    .line 651
    return-void

    .line 652
    :catch_0
    move-exception v0

    .line 653
    move-object p0, v0

    .line 654
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 655
    .line 656
    const-string p2, "Failed to call addAppVisibilityListener"

    .line 657
    .line 658
    invoke-direct {p1, p2, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 659
    .line 660
    .line 661
    throw p1

    .line 662
    :catch_1
    move-exception v0

    .line 663
    move-object p0, v0

    .line 664
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 665
    .line 666
    const-string p2, "Failed to call getSessionManagerImpl"

    .line 667
    .line 668
    invoke-direct {p1, p2, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 669
    .line 670
    .line 671
    throw p1

    .line 672
    :catch_2
    move-exception v0

    .line 673
    move-object p0, v0

    .line 674
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 675
    .line 676
    const-string p2, "Failed to call getDiscoveryManagerImpl"

    .line 677
    .line 678
    invoke-direct {p1, p2, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 679
    .line 680
    .line 681
    throw p1

    .line 682
    :catch_3
    move-exception v0

    .line 683
    move-object p0, v0

    .line 684
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 685
    .line 686
    const-string p2, "Failed to call newCastContextImpl"

    .line 687
    .line 688
    invoke-direct {p1, p2, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 689
    .line 690
    .line 691
    throw p1
.end method

.method public static d(Landroid/content/Context;Ljava/util/concurrent/ExecutorService;)LVe/F;
    .locals 7

    .line 1
    const-string v0, "Must be called from the main thread."

    .line 2
    .line 3
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lce/b;->p:Lce/b;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-static {v2}, Lce/b;->g(Landroid/content/Context;)Lce/g;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    invoke-interface {v4, v2}, Lce/g;->getCastOptions(Landroid/content/Context;)Lce/c;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    new-instance v6, Lge/B;

    .line 23
    .line 24
    invoke-direct {v6, v2}, Lge/B;-><init>(Landroid/content/Context;)V

    .line 25
    .line 26
    .line 27
    new-instance v5, Lcom/google/android/gms/internal/cast/Z;

    .line 28
    .line 29
    invoke-static {v2}, LN4/m;->d(Landroid/content/Context;)LN4/m;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-direct {v5, v2, p0, v3, v6}, Lcom/google/android/gms/internal/cast/Z;-><init>(Landroid/content/Context;LN4/m;Lce/c;Lge/B;)V

    .line 34
    .line 35
    .line 36
    new-instance v1, Lce/N;

    .line 37
    .line 38
    invoke-direct/range {v1 .. v6}, Lce/N;-><init>(Landroid/content/Context;Lce/c;Lce/g;Lcom/google/android/gms/internal/cast/Z;Lge/B;)V

    .line 39
    .line 40
    .line 41
    invoke-static {p1, v1}, LVe/n;->c(Ljava/util/concurrent/Executor;Ljava/util/concurrent/Callable;)LVe/F;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    return-object p0

    .line 46
    :cond_0
    sget-object p0, Lce/b;->p:Lce/b;

    .line 47
    .line 48
    invoke-static {p0}, LVe/n;->e(Ljava/lang/Object;)LVe/F;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    return-object p0
.end method

.method public static e(Landroid/content/Context;)Lce/b;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    const-string v0, "Must be called from the main thread."

    .line 2
    .line 3
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lce/b;->p:Lce/b;

    .line 7
    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    sget-object v1, Lce/b;->o:Ljava/lang/Object;

    .line 11
    .line 12
    monitor-enter v1

    .line 13
    :try_start_0
    sget-object v0, Lce/b;->p:Lce/b;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-static {v3}, Lce/b;->g(Landroid/content/Context;)Lce/g;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-interface {p0, v3}, Lce/g;->getCastOptions(Landroid/content/Context;)Lce/c;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    new-instance v7, Lge/B;

    .line 30
    .line 31
    invoke-direct {v7, v3}, Lge/B;-><init>(Landroid/content/Context;)V

    .line 32
    .line 33
    .line 34
    new-instance v6, Lcom/google/android/gms/internal/cast/Z;

    .line 35
    .line 36
    invoke-static {v3}, LN4/m;->d(Landroid/content/Context;)LN4/m;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-direct {v6, v3, v0, v4, v7}, Lcom/google/android/gms/internal/cast/Z;-><init>(Landroid/content/Context;LN4/m;Lce/c;Lge/B;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    .line 42
    .line 43
    :try_start_1
    new-instance v2, Lce/b;

    .line 44
    .line 45
    invoke-interface {p0, v3}, Lce/g;->getAdditionalSessionProviders(Landroid/content/Context;)Ljava/util/List;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    invoke-direct/range {v2 .. v7}, Lce/b;-><init>(Landroid/content/Context;Lce/c;Ljava/util/List;Lcom/google/android/gms/internal/cast/Z;Lge/B;)V

    .line 50
    .line 51
    .line 52
    sput-object v2, Lce/b;->p:Lce/b;
    :try_end_1
    .catch Lce/f; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :catchall_0
    move-exception v0

    .line 56
    move-object p0, v0

    .line 57
    goto :goto_1

    .line 58
    :catch_0
    move-exception v0

    .line 59
    move-object p0, v0

    .line 60
    :try_start_2
    new-instance v0, Ljava/lang/RuntimeException;

    .line 61
    .line 62
    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 63
    .line 64
    .line 65
    throw v0

    .line 66
    :cond_0
    :goto_0
    monitor-exit v1

    .line 67
    goto :goto_2

    .line 68
    :goto_1
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 69
    throw p0

    .line 70
    :cond_1
    :goto_2
    sget-object p0, Lce/b;->p:Lce/b;

    .line 71
    .line 72
    return-object p0
.end method

.method public static g(Landroid/content/Context;)Lce/g;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-static {p0}, Lue/c;->a(Landroid/content/Context;)Lue/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const/16 v1, 0x80

    .line 10
    .line 11
    invoke-virtual {v0, v1, p0}, Lue/b;->a(ILjava/lang/String;)Landroid/content/pm/ApplicationInfo;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    iget-object p0, p0, Landroid/content/pm/ApplicationInfo;->metaData:Landroid/os/Bundle;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    if-nez p0, :cond_0

    .line 19
    .line 20
    sget-object v1, Lce/b;->n:Lge/b;

    .line 21
    .line 22
    const-string v2, "Bundle is null"

    .line 23
    .line 24
    new-array v3, v0, [Ljava/lang/Object;

    .line 25
    .line 26
    invoke-virtual {v1, v2, v3}, Lge/b;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    const-string v1, "com.google.android.gms.cast.framework.OPTIONS_PROVIDER_CLASS_NAME"

    .line 30
    .line 31
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    if-eqz p0, :cond_1

    .line 36
    .line 37
    invoke-static {p0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    const-class v1, Lce/g;

    .line 42
    .line 43
    invoke-virtual {p0, v1}, Ljava/lang/Class;->asSubclass(Ljava/lang/Class;)Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    new-array v1, v0, [Ljava/lang/Class;

    .line 48
    .line 49
    invoke-virtual {p0, v1}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    new-array v0, v0, [Ljava/lang/Object;

    .line 54
    .line 55
    invoke-virtual {p0, v0}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    check-cast p0, Lce/g;

    .line 60
    .line 61
    return-object p0

    .line 62
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 63
    .line 64
    const-string v0, "The fully qualified name of the implementation of OptionsProvider must be provided as a metadata in the AndroidManifest.xml with key com.google.android.gms.cast.framework.OPTIONS_PROVIDER_CLASS_NAME."

    .line 65
    .line 66
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw p0
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0

    .line 70
    :catch_0
    move-exception p0

    .line 71
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 72
    .line 73
    const-string v1, "Failed to initialize CastContext."

    .line 74
    .line 75
    invoke-direct {v0, v1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 76
    .line 77
    .line 78
    throw v0
.end method


# virtual methods
.method public final a(I)I
    .locals 2

    .line 1
    iget-object p0, p0, Lce/b;->m:Lce/d;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-nez p0, :cond_0

    .line 5
    .line 6
    new-array p0, v0, [Ljava/lang/Object;

    .line 7
    .line 8
    sget-object p1, Lce/b;->n:Lge/b;

    .line 9
    .line 10
    const-string v1, "castReasonCodes hasn\'t been initialized yet"

    .line 11
    .line 12
    invoke-virtual {p1, v1, p0}, Lge/b;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return v0

    .line 16
    :cond_0
    iget-object p0, p0, Lce/d;->a:Ljava/util/Map;

    .line 17
    .line 18
    if-eqz p0, :cond_2

    .line 19
    .line 20
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-interface {p0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    check-cast p0, Ljava/lang/Integer;

    .line 36
    .line 37
    if-eqz p0, :cond_2

    .line 38
    .line 39
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    return p0

    .line 44
    :cond_2
    :goto_0
    return v0
.end method

.method public final b()LN4/l;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    const-string v0, "Must be called from the main thread."

    .line 2
    .line 3
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object p0, p0, Lce/b;->b:Lce/s;

    .line 7
    .line 8
    invoke-interface {p0}, Lce/s;->d()Landroid/os/Bundle;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-static {p0}, LN4/l;->b(Landroid/os/Bundle;)LN4/l;

    .line 13
    .line 14
    .line 15
    move-result-object p0
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    return-object p0

    .line 17
    :catch_0
    const-class p0, Lce/s;

    .line 18
    .line 19
    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    const-string v0, "getMergedSelectorAsBundle"

    .line 24
    .line 25
    filled-new-array {v0, p0}, [Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    const-string v0, "Unable to call %s on %s."

    .line 30
    .line 31
    sget-object v1, Lce/b;->n:Lge/b;

    .line 32
    .line 33
    invoke-virtual {v1, v0, p0}, Lge/b;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    const/4 p0, 0x0

    .line 37
    return-object p0
.end method

.method public final c()Lce/j;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    const-string v0, "Must be called from the main thread."

    .line 2
    .line 3
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lce/b;->c:Lce/j;

    .line 7
    .line 8
    return-object p0
.end method

.method public final f(Lce/m;)V
    .locals 5

    .line 1
    const-string v0, "Must be called from the main thread."

    .line 2
    .line 3
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, Lce/b;->h:Lcom/google/android/gms/internal/cast/Z;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/google/android/gms/internal/cast/Z;->i:Lcom/google/android/gms/internal/cast/d0;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    const-string v3, "unregister callback = %s"

    .line 20
    .line 21
    sget-object v4, Lcom/google/android/gms/internal/cast/d0;->j:Lge/b;

    .line 22
    .line 23
    invoke-virtual {v4, v3, v2}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-static {v0}, Lne/m;->d(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, v1, Lcom/google/android/gms/internal/cast/d0;->b:Ljava/util/Set;

    .line 30
    .line 31
    invoke-interface {v0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/Z;->f:LN4/m;

    .line 35
    .line 36
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    invoke-static {}, LN4/m;->b()V

    .line 40
    .line 41
    .line 42
    invoke-static {}, LN4/m;->c()LN4/a;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    const/4 p1, 0x0

    .line 47
    iput-object p1, p0, LN4/a;->f:Lcom/google/android/gms/internal/cast/X;

    .line 48
    .line 49
    :cond_0
    return-void
.end method
