.class public final Lcom/apple/android/music/common/X$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/X;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/X$a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LQj/h;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/MainActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/MainActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/X$a;->a:Lcom/apple/android/music/common/MainActivity;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c(LP9/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LP9/a;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/common/X$a$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/common/X$a$b;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/common/X$a$b;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/common/X$a$b;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/common/X$a$b;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/common/X$a$b;-><init>(Lcom/apple/android/music/common/X$a;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/common/X$a$b;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/common/X$a$b;->e:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x2

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v3, :cond_2

    .line 36
    .line 37
    if-ne v2, v4, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, Lcom/apple/android/music/common/X$a$b;->a:Ljava/lang/Object;

    .line 40
    .line 41
    move-object p1, p0

    .line 42
    check-cast p1, LP9/a;

    .line 43
    .line 44
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 45
    .line 46
    .line 47
    goto/16 :goto_7

    .line 48
    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    iget-object p1, v0, Lcom/apple/android/music/common/X$a$b;->b:LP9/a;

    .line 58
    .line 59
    iget-object p0, v0, Lcom/apple/android/music/common/X$a$b;->a:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast p0, Lcom/apple/android/music/common/X$a;

    .line 62
    .line 63
    :try_start_1
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 64
    .line 65
    .line 66
    goto/16 :goto_3

    .line 67
    .line 68
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    :try_start_2
    iget-object p2, p1, LP9/a;->a:Lcom/apple/android/music/viewmodel/e;

    .line 72
    .line 73
    sget-object v2, Lcom/apple/android/music/common/X$a$a;->a:[I

    .line 74
    .line 75
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 76
    .line 77
    .line 78
    move-result p2

    .line 79
    aget p2, v2, p2

    .line 80
    .line 81
    const/4 v2, 0x3

    .line 82
    if-eq p2, v3, :cond_c

    .line 83
    .line 84
    const/4 v5, 0x0

    .line 85
    if-eq p2, v4, :cond_9

    .line 86
    .line 87
    if-eq p2, v2, :cond_8

    .line 88
    .line 89
    const/4 v2, 0x4

    .line 90
    if-eq p2, v2, :cond_7

    .line 91
    .line 92
    const/4 p0, 0x5

    .line 93
    if-eq p2, p0, :cond_4

    .line 94
    .line 95
    goto/16 :goto_7

    .line 96
    .line 97
    :cond_4
    sget p0, Lcom/apple/android/music/common/MainActivity;->n1:I

    .line 98
    .line 99
    invoke-static {}, Lcom/apple/android/music/utils/i;->i()I

    .line 100
    .line 101
    .line 102
    move-result p0

    .line 103
    sget-object p2, Lja/U;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 104
    .line 105
    if-eqz p0, :cond_6

    .line 106
    .line 107
    if-eq p0, v3, :cond_5

    .line 108
    .line 109
    if-eq p0, v4, :cond_5

    .line 110
    .line 111
    invoke-static {}, Lja/U;->a()Z

    .line 112
    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_5
    invoke-static {v5}, Lja/U;->d(Z)V

    .line 116
    .line 117
    .line 118
    goto :goto_1

    .line 119
    :cond_6
    invoke-static {v3}, Lja/U;->d(Z)V

    .line 120
    .line 121
    .line 122
    :goto_1
    invoke-static {}, Lja/U;->a()Z

    .line 123
    .line 124
    .line 125
    goto/16 :goto_7

    .line 126
    .line 127
    :cond_7
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 128
    .line 129
    .line 130
    move-result-object p2

    .line 131
    iget-object v2, p0, Lcom/apple/android/music/common/X$a;->a:Lcom/apple/android/music/common/MainActivity;

    .line 132
    .line 133
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 134
    .line 135
    .line 136
    invoke-static {v2}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 137
    .line 138
    .line 139
    move-result p2

    .line 140
    iget-object v2, p0, Lcom/apple/android/music/common/X$a;->a:Lcom/apple/android/music/common/MainActivity;

    .line 141
    .line 142
    sget v3, Lcom/apple/android/music/common/MainActivity;->n1:I

    .line 143
    .line 144
    invoke-virtual {v2}, Lcom/apple/android/music/common/MainActivity;->h1()Lcom/apple/android/music/mli/MLIViewModel;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    iget-object p0, p0, Lcom/apple/android/music/common/X$a;->a:Lcom/apple/android/music/common/MainActivity;

    .line 149
    .line 150
    iput-object p1, v0, Lcom/apple/android/music/common/X$a$b;->a:Ljava/lang/Object;

    .line 151
    .line 152
    iput v4, v0, Lcom/apple/android/music/common/X$a$b;->e:I

    .line 153
    .line 154
    invoke-virtual {v2, p2, p0, v0}, Lcom/apple/android/music/mli/MLIViewModel;->onNetworkStateChanged(ZLcom/apple/android/music/mli/MLIViewModel$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    if-ne p0, v1, :cond_11

    .line 159
    .line 160
    goto :goto_2

    .line 161
    :cond_8
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    const-string p2, "getInstance(...)"

    .line 166
    .line 167
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getSubscriptionStatus()I

    .line 171
    .line 172
    .line 173
    move-result p2

    .line 174
    if-nez p2, :cond_11

    .line 175
    .line 176
    sget-object p2, LQb/a;->a:LQb/a;

    .line 177
    .line 178
    invoke-static {}, Lja/a1;->i()Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 183
    .line 184
    .line 185
    invoke-static {v0}, LQb/a;->e(Lcom/apple/android/music/model/subscription/MusicStatus;)I

    .line 186
    .line 187
    .line 188
    move-result p2

    .line 189
    invoke-virtual {p0, p2}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setSubscriptionStatus(I)V

    .line 190
    .line 191
    .line 192
    goto/16 :goto_7

    .line 193
    .line 194
    :cond_9
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 195
    .line 196
    .line 197
    move-result-object p2

    .line 198
    invoke-virtual {p2}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 199
    .line 200
    .line 201
    move-result-object p2

    .line 202
    invoke-interface {p2}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->isLoggedIn()Z

    .line 203
    .line 204
    .line 205
    move-result p2

    .line 206
    if-eqz p2, :cond_a

    .line 207
    .line 208
    sget-object p2, LQb/a;->a:LQb/a;

    .line 209
    .line 210
    iput-object p0, v0, Lcom/apple/android/music/common/X$a$b;->a:Ljava/lang/Object;

    .line 211
    .line 212
    iput-object p1, v0, Lcom/apple/android/music/common/X$a$b;->b:LP9/a;

    .line 213
    .line 214
    iput v3, v0, Lcom/apple/android/music/common/X$a$b;->e:I

    .line 215
    .line 216
    invoke-static {p2, v5, v0, v2}, LQb/a;->d(LQb/a;ZLkotlin/coroutines/Continuation;I)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object p2

    .line 220
    if-ne p2, v1, :cond_a

    .line 221
    .line 222
    :goto_2
    return-object v1

    .line 223
    :cond_a
    :goto_3
    iget-object p2, p0, Lcom/apple/android/music/common/X$a;->a:Lcom/apple/android/music/common/MainActivity;

    .line 224
    .line 225
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 226
    .line 227
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    invoke-static {v0}, Lcom/apple/android/music/utils/i;->v(Landroid/content/Context;)Z

    .line 232
    .line 233
    .line 234
    move-result v0

    .line 235
    if-eqz v0, :cond_b

    .line 236
    .line 237
    iget-object p0, p0, Lcom/apple/android/music/common/X$a;->a:Lcom/apple/android/music/common/MainActivity;

    .line 238
    .line 239
    iget-object p0, p0, Lcom/apple/android/music/common/MainActivity;->i1:Landroidx/lifecycle/d0;

    .line 240
    .line 241
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 242
    .line 243
    .line 244
    move-result-object p0

    .line 245
    check-cast p0, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 246
    .line 247
    invoke-virtual {p0, p2}, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;->checkForPendingPanamaTasks(Landroidx/lifecycle/C;)V

    .line 248
    .line 249
    .line 250
    :cond_b
    sget-object p0, LQb/a;->a:LQb/a;

    .line 251
    .line 252
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 253
    .line 254
    .line 255
    invoke-static {}, LQb/a;->b()V

    .line 256
    .line 257
    .line 258
    goto/16 :goto_7

    .line 259
    .line 260
    :cond_c
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 261
    .line 262
    .line 263
    move-result-object p2

    .line 264
    invoke-virtual {p2}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 265
    .line 266
    .line 267
    move-result-object p2

    .line 268
    invoke-interface {p2}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->isLoggedIn()Z

    .line 269
    .line 270
    .line 271
    move-result p2

    .line 272
    if-nez p2, :cond_d

    .line 273
    .line 274
    sget-object v0, Lcom/apple/android/music/download/controller/a;->c:Lcom/apple/android/music/download/controller/DownloadService$d;

    .line 275
    .line 276
    if-eqz v0, :cond_f

    .line 277
    .line 278
    iget-object v0, v0, Lcom/apple/android/music/download/controller/DownloadService$d;->f:Ljava/lang/ref/WeakReference;

    .line 279
    .line 280
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    check-cast v0, Lcom/apple/android/music/download/controller/DownloadService;

    .line 285
    .line 286
    if-eqz v0, :cond_f

    .line 287
    .line 288
    sget v1, Lcom/apple/android/music/download/controller/DownloadService;->M:I

    .line 289
    .line 290
    invoke-virtual {v0}, Lcom/apple/android/music/download/controller/DownloadService;->f()V

    .line 291
    .line 292
    .line 293
    goto :goto_4

    .line 294
    :cond_d
    iget-object v0, p0, Lcom/apple/android/music/common/X$a;->a:Lcom/apple/android/music/common/MainActivity;

    .line 295
    .line 296
    iget-object v1, v0, Lcom/apple/android/music/common/MainActivity;->k1:LNj/J0;

    .line 297
    .line 298
    if-eqz v1, :cond_e

    .line 299
    .line 300
    invoke-virtual {v1}, LNj/x0;->isActive()Z

    .line 301
    .line 302
    .line 303
    move-result v1

    .line 304
    if-ne v1, v3, :cond_e

    .line 305
    .line 306
    goto :goto_4

    .line 307
    :cond_e
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 308
    .line 309
    .line 310
    move-result-object v1

    .line 311
    new-instance v3, Lcom/apple/android/music/common/c0;

    .line 312
    .line 313
    const/4 v4, 0x0

    .line 314
    invoke-direct {v3, v0, v4}, Lcom/apple/android/music/common/c0;-><init>(Lcom/apple/android/music/common/MainActivity;Lkotlin/coroutines/Continuation;)V

    .line 315
    .line 316
    .line 317
    invoke-static {v1, v4, v4, v3, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 318
    .line 319
    .line 320
    move-result-object v1

    .line 321
    iput-object v1, v0, Lcom/apple/android/music/common/MainActivity;->k1:LNj/J0;

    .line 322
    .line 323
    :cond_f
    :goto_4
    iget-object p0, p0, Lcom/apple/android/music/common/X$a;->a:Lcom/apple/android/music/common/MainActivity;

    .line 324
    .line 325
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainActivity;->l1()V

    .line 326
    .line 327
    .line 328
    new-instance v0, Lcom/apple/android/music/navigation/deeplink/b;

    .line 329
    .line 330
    if-eqz p2, :cond_10

    .line 331
    .line 332
    sget-object p0, Lcom/apple/android/music/common/z;->HOME:Lcom/apple/android/music/common/z;

    .line 333
    .line 334
    :goto_5
    move-object v3, p0

    .line 335
    goto :goto_6

    .line 336
    :cond_10
    sget-object p0, Lcom/apple/android/music/common/z;->NEW:Lcom/apple/android/music/common/z;

    .line 337
    .line 338
    goto :goto_5

    .line 339
    :goto_6
    const/4 v4, 0x0

    .line 340
    const/4 v5, 0x0

    .line 341
    const/16 v6, 0x1a

    .line 342
    .line 343
    const v1, 0x7f0a0088

    .line 344
    .line 345
    .line 346
    const/4 v2, 0x0

    .line 347
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/navigation/deeplink/b;-><init>(ILandroid/os/Bundle;Lcom/apple/android/music/common/z;LO4/L;ZI)V

    .line 348
    .line 349
    .line 350
    sget-object p0, LM9/p;->f:LPj/c;

    .line 351
    .line 352
    invoke-interface {p0, v0}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 353
    .line 354
    .line 355
    goto :goto_7

    .line 356
    :catch_0
    move-exception v0

    .line 357
    move-object p0, v0

    .line 358
    goto :goto_8

    .line 359
    :catch_1
    sget p0, Lcom/apple/android/music/common/MainActivity;->n1:I

    .line 360
    .line 361
    iget-object p0, p1, LP9/a;->a:Lcom/apple/android/music/viewmodel/e;

    .line 362
    .line 363
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 364
    .line 365
    .line 366
    :cond_11
    :goto_7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 367
    .line 368
    return-object p0

    .line 369
    :goto_8
    throw p0
.end method

.method public final bridge synthetic emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LP9/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/X$a;->c(LP9/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
