.class public final Lcom/apple/android/music/utils/y;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/utils/y$a;,
        Lcom/apple/android/music/utils/y$b;,
        Lcom/apple/android/music/utils/y$c;,
        Lcom/apple/android/music/utils/y$d;,
        Lcom/apple/android/music/utils/y$e;,
        Lcom/apple/android/music/utils/y$f;,
        Lcom/apple/android/music/utils/y$g;
    }
.end annotation


# static fields
.field public static s:Z


# instance fields
.field public final a:Landroidx/fragment/app/o;

.field public final b:Lcom/apple/android/music/commerce/WebViewModel$b$a;

.field public c:Lcom/apple/android/music/commerce/WebViewModel$b$b;

.field public final d:Landroid/content/Context;

.field public e:Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;

.field public final f:Landroid/os/Handler;

.field public g:Z

.field public h:Ljava/lang/String;

.field public i:I

.field public j:Landroid/net/ConnectivityManager;

.field public k:Z

.field public l:Lcom/apple/android/music/utils/y$b;

.field public final m:Lcom/apple/android/music/utils/y$e;

.field public n:Z

.field public o:Ljava/lang/String;

.field public p:I

.field public q:Ljava/lang/String;

.field public final r:Lcom/apple/android/music/utils/A;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/fragment/app/o;Lcom/apple/android/music/commerce/WebViewModel$b$a;Lcom/apple/android/music/commerce/WebViewModel$b$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/utils/y;->a:Landroidx/fragment/app/o;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/utils/y;->b:Lcom/apple/android/music/commerce/WebViewModel$b$a;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/utils/y;->c:Lcom/apple/android/music/commerce/WebViewModel$b$b;

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    :goto_0
    iput-object p1, p0, Lcom/apple/android/music/utils/y;->d:Landroid/content/Context;

    .line 19
    .line 20
    new-instance p1, Landroid/os/Handler;

    .line 21
    .line 22
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    invoke-direct {p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Lcom/apple/android/music/utils/y;->f:Landroid/os/Handler;

    .line 30
    .line 31
    new-instance p1, Lcom/apple/android/music/utils/y$e;

    .line 32
    .line 33
    invoke-direct {p1, p0}, Lcom/apple/android/music/utils/y$e;-><init>(Lcom/apple/android/music/utils/y;)V

    .line 34
    .line 35
    .line 36
    iput-object p1, p0, Lcom/apple/android/music/utils/y;->m:Lcom/apple/android/music/utils/y$e;

    .line 37
    .line 38
    new-instance p1, Lcom/apple/android/music/utils/A;

    .line 39
    .line 40
    invoke-direct {p1, p0}, Lcom/apple/android/music/utils/A;-><init>(Lcom/apple/android/music/utils/y;)V

    .line 41
    .line 42
    .line 43
    iput-object p1, p0, Lcom/apple/android/music/utils/y;->r:Lcom/apple/android/music/utils/A;

    .line 44
    .line 45
    return-void
.end method

.method public static final a(Lcom/apple/android/music/utils/y;Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;Lcom/apple/android/music/utils/y$a;)V
    .locals 10

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_11

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->getFuseCarrierBundleStatus()Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierBundleStatus;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_11

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->getFuseCarrierBundleStatus()Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierBundleStatus;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->getFuseHeaderEnrichmentSessionId()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->getFuseHeaderEnrichmentSessionId()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iput-object v0, p0, Lcom/apple/android/music/utils/y;->h:Ljava/lang/String;

    .line 30
    .line 31
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->isFamily()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    iput-boolean v0, p0, Lcom/apple/android/music/utils/y;->k:Z

    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->getMsisdn()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    iput-object v0, p0, Lcom/apple/android/music/utils/y;->o:Ljava/lang/String;

    .line 42
    .line 43
    if-eqz v0, :cond_2

    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-nez v0, :cond_1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/utils/y;->c:Lcom/apple/android/music/commerce/WebViewModel$b$b;

    .line 53
    .line 54
    if-eqz v0, :cond_2

    .line 55
    .line 56
    iget-object v1, p0, Lcom/apple/android/music/utils/y;->o:Ljava/lang/String;

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Lcom/apple/android/music/commerce/WebViewModel$b$b;->a(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    :cond_2
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->getErrorCode()I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_3

    .line 66
    .line 67
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    :goto_1
    move-object v5, v0

    .line 72
    goto :goto_2

    .line 73
    :cond_3
    const-string v0, ""

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :goto_2
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->getFuseCarrierBundleStatus()Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierBundleStatus;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    if-nez v0, :cond_4

    .line 81
    .line 82
    const/4 v0, -0x1

    .line 83
    goto :goto_3

    .line 84
    :cond_4
    sget-object v1, Lcom/apple/android/music/utils/y$g;->a:[I

    .line 85
    .line 86
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    aget v0, v1, v0

    .line 91
    .line 92
    :goto_3
    iget-object v1, p0, Lcom/apple/android/music/utils/y;->f:Landroid/os/Handler;

    .line 93
    .line 94
    const/4 v2, 0x0

    .line 95
    const/4 v3, 0x0

    .line 96
    iget-object v4, p0, Lcom/apple/android/music/utils/y;->d:Landroid/content/Context;

    .line 97
    .line 98
    packed-switch v0, :pswitch_data_0

    .line 99
    .line 100
    .line 101
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->getFuseCarrierBundleStatus()Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierBundleStatus;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    return-void

    .line 109
    :pswitch_0
    new-instance v0, Lcom/apple/android/music/utils/B;

    .line 110
    .line 111
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/utils/B;-><init>(Lcom/apple/android/music/utils/y;Lcom/apple/android/music/utils/y$a;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->getWaitTime()I

    .line 115
    .line 116
    .line 117
    move-result p0

    .line 118
    int-to-long p0, p0

    .line 119
    invoke-virtual {v1, v0, p0, p1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 120
    .line 121
    .line 122
    return-void

    .line 123
    :pswitch_1
    iget-object p1, p0, Lcom/apple/android/music/utils/y;->c:Lcom/apple/android/music/commerce/WebViewModel$b$b;

    .line 124
    .line 125
    if-eqz p1, :cond_8

    .line 126
    .line 127
    iget-object p1, p1, Lcom/apple/android/music/commerce/WebViewModel$b$b;->a:Lcom/apple/android/music/commerce/WebViewModel;

    .line 128
    .line 129
    const-string p2, "javascript:Android.carrierPhoneNumberRequestStarted();"

    .line 130
    .line 131
    invoke-virtual {p1, p2}, Lcom/apple/android/music/commerce/WebViewModel;->postJs(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    sget-object p1, Lje/e;->d:Lje/e;

    .line 135
    .line 136
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 137
    .line 138
    .line 139
    sget p2, Lje/f;->a:I

    .line 140
    .line 141
    invoke-virtual {p1, v4, p2}, Lje/f;->b(Landroid/content/Context;I)I

    .line 142
    .line 143
    .line 144
    move-result p1

    .line 145
    if-nez p1, :cond_7

    .line 146
    .line 147
    iget-object p1, p0, Lcom/apple/android/music/utils/y;->a:Landroidx/fragment/app/o;

    .line 148
    .line 149
    instance-of p2, p1, Lcom/apple/android/music/commerce/fragments/StorePageFragment;

    .line 150
    .line 151
    if-eqz p2, :cond_5

    .line 152
    .line 153
    check-cast p1, Lcom/apple/android/music/commerce/fragments/StorePageFragment;

    .line 154
    .line 155
    goto :goto_4

    .line 156
    :cond_5
    move-object p1, v2

    .line 157
    :goto_4
    if-eqz p1, :cond_6

    .line 158
    .line 159
    iget-object v2, p1, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->H:Lh/c;

    .line 160
    .line 161
    :cond_6
    new-instance p1, LXd/c;

    .line 162
    .line 163
    invoke-direct {p1, v3}, LXd/c;-><init>(I)V

    .line 164
    .line 165
    .line 166
    new-instance p2, LEe/l;

    .line 167
    .line 168
    new-instance v0, LXd/s;

    .line 169
    .line 170
    invoke-direct {v0}, LXd/s;-><init>()V

    .line 171
    .line 172
    .line 173
    invoke-direct {p2, v4, v0}, LEe/l;-><init>(Landroid/content/Context;LXd/s;)V

    .line 174
    .line 175
    .line 176
    invoke-static {}, Lle/p;->a()Lle/p$a;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    sget-object v1, LEe/n;->c:Lje/d;

    .line 181
    .line 182
    filled-new-array {v1}, [Lje/d;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    iput-object v1, v0, Lle/p$a;->c:[Lje/d;

    .line 187
    .line 188
    new-instance v1, LEe/e;

    .line 189
    .line 190
    invoke-direct {v1, p2, p1}, LEe/e;-><init>(Lke/f;Ljava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    iput-object v1, v0, Lle/p$a;->a:Lle/n;

    .line 194
    .line 195
    const/16 p1, 0x675

    .line 196
    .line 197
    iput p1, v0, Lle/p$a;->d:I

    .line 198
    .line 199
    invoke-virtual {v0}, Lle/p$a;->a()Lle/P;

    .line 200
    .line 201
    .line 202
    move-result-object p1

    .line 203
    invoke-virtual {p2, v3, p1}, Lke/f;->d(ILle/P;)LVe/F;

    .line 204
    .line 205
    .line 206
    move-result-object p1

    .line 207
    new-instance p2, LI/y0;

    .line 208
    .line 209
    const/4 v0, 0x3

    .line 210
    invoke-direct {p2, v2, v0, p0}, LI/y0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    new-instance v0, LI3/v;

    .line 214
    .line 215
    const/16 v1, 0x9

    .line 216
    .line 217
    invoke-direct {v0, p2, v1}, LI3/v;-><init>(Ljava/lang/Object;I)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 221
    .line 222
    .line 223
    sget-object p2, LVe/m;->a:LVe/E;

    .line 224
    .line 225
    invoke-virtual {p1, p2, v0}, LVe/F;->g(Ljava/util/concurrent/Executor;LVe/g;)LVe/F;

    .line 226
    .line 227
    .line 228
    new-instance v0, LI3/w;

    .line 229
    .line 230
    const/4 v1, 0x4

    .line 231
    invoke-direct {v0, p0, v1}, LI3/w;-><init>(Ljava/lang/Object;I)V

    .line 232
    .line 233
    .line 234
    invoke-virtual {p1, p2, v0}, LVe/F;->e(Ljava/util/concurrent/Executor;LVe/f;)LVe/F;

    .line 235
    .line 236
    .line 237
    goto :goto_5

    .line 238
    :cond_7
    iget-object p1, p0, Lcom/apple/android/music/utils/y;->c:Lcom/apple/android/music/commerce/WebViewModel$b$b;

    .line 239
    .line 240
    if-eqz p1, :cond_8

    .line 241
    .line 242
    invoke-virtual {p1, v2}, Lcom/apple/android/music/commerce/WebViewModel$b$b;->a(Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    :cond_8
    :goto_5
    sget-object p1, Lcom/apple/android/music/utils/y$c;->STATUS_NEEDS_MANUAL_VERIFICATION:Lcom/apple/android/music/utils/y$c;

    .line 246
    .line 247
    invoke-virtual {p0, p1}, Lcom/apple/android/music/utils/y;->d(Lcom/apple/android/music/utils/y$c;)V

    .line 248
    .line 249
    .line 250
    return-void

    .line 251
    :pswitch_2
    iput-boolean v3, p0, Lcom/apple/android/music/utils/y;->n:Z

    .line 252
    .line 253
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->getFuseHeaderEnrichmentUrl()Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object p2

    .line 257
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->getFuseHeaderEnrichmentMessage()Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    iput-object v0, p0, Lcom/apple/android/music/utils/y;->q:Ljava/lang/String;

    .line 262
    .line 263
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->getFuseHeaderEnrichmentSessionId()Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v0

    .line 267
    iput-object v0, p0, Lcom/apple/android/music/utils/y;->h:Ljava/lang/String;

    .line 268
    .line 269
    if-eqz p2, :cond_f

    .line 270
    .line 271
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 272
    .line 273
    .line 274
    const-string v0, "phone"

    .line 275
    .line 276
    invoke-virtual {v4, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    move-result-object v0

    .line 280
    const-string v5, "null cannot be cast to non-null type android.telephony.TelephonyManager"

    .line 281
    .line 282
    invoke-static {v0, v5}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 283
    .line 284
    .line 285
    check-cast v0, Landroid/telephony/TelephonyManager;

    .line 286
    .line 287
    invoke-virtual {v0}, Landroid/telephony/TelephonyManager;->getSimState()I

    .line 288
    .line 289
    .line 290
    move-result v0

    .line 291
    const-string v5, "connectivity"

    .line 292
    .line 293
    invoke-virtual {v4, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 294
    .line 295
    .line 296
    move-result-object v6

    .line 297
    const-string v7, "null cannot be cast to non-null type android.net.ConnectivityManager"

    .line 298
    .line 299
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 300
    .line 301
    .line 302
    check-cast v6, Landroid/net/ConnectivityManager;

    .line 303
    .line 304
    invoke-virtual {v6, v3}, Landroid/net/ConnectivityManager;->getNetworkInfo(I)Landroid/net/NetworkInfo;

    .line 305
    .line 306
    .line 307
    move-result-object v6

    .line 308
    invoke-static {v6}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 309
    .line 310
    .line 311
    const/4 v8, 0x5

    .line 312
    const/16 v9, 0x190

    .line 313
    .line 314
    if-ne v0, v8, :cond_e

    .line 315
    .line 316
    if-eqz v6, :cond_e

    .line 317
    .line 318
    invoke-virtual {v6}, Landroid/net/NetworkInfo;->isAvailable()Z

    .line 319
    .line 320
    .line 321
    move-result v0

    .line 322
    if-eqz v0, :cond_e

    .line 323
    .line 324
    invoke-virtual {v4, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 325
    .line 326
    .line 327
    move-result-object v0

    .line 328
    invoke-static {v0, v7}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 329
    .line 330
    .line 331
    check-cast v0, Landroid/net/ConnectivityManager;

    .line 332
    .line 333
    const/4 v6, 0x1

    .line 334
    invoke-virtual {v0, v6}, Landroid/net/ConnectivityManager;->getNetworkInfo(I)Landroid/net/NetworkInfo;

    .line 335
    .line 336
    .line 337
    move-result-object v0

    .line 338
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 339
    .line 340
    .line 341
    if-eqz v0, :cond_b

    .line 342
    .line 343
    invoke-virtual {v0}, Landroid/net/NetworkInfo;->isConnectedOrConnecting()Z

    .line 344
    .line 345
    .line 346
    move-result v0

    .line 347
    if-eqz v0, :cond_b

    .line 348
    .line 349
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->getWaitTime()I

    .line 350
    .line 351
    .line 352
    move-result p1

    .line 353
    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 354
    .line 355
    .line 356
    move-result-object v0

    .line 357
    if-eqz v0, :cond_9

    .line 358
    .line 359
    invoke-virtual {v0, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 360
    .line 361
    .line 362
    move-result-object v0

    .line 363
    goto :goto_6

    .line 364
    :cond_9
    move-object v0, v2

    .line 365
    :goto_6
    instance-of v4, v0, Landroid/net/ConnectivityManager;

    .line 366
    .line 367
    if-eqz v4, :cond_a

    .line 368
    .line 369
    move-object v2, v0

    .line 370
    check-cast v2, Landroid/net/ConnectivityManager;

    .line 371
    .line 372
    :cond_a
    iput-object v2, p0, Lcom/apple/android/music/utils/y;->j:Landroid/net/ConnectivityManager;

    .line 373
    .line 374
    new-instance v0, Landroid/net/NetworkRequest$Builder;

    .line 375
    .line 376
    invoke-direct {v0}, Landroid/net/NetworkRequest$Builder;-><init>()V

    .line 377
    .line 378
    .line 379
    const/16 v2, 0xc

    .line 380
    .line 381
    invoke-virtual {v0, v2}, Landroid/net/NetworkRequest$Builder;->addCapability(I)Landroid/net/NetworkRequest$Builder;

    .line 382
    .line 383
    .line 384
    move-result-object v0

    .line 385
    const/16 v2, 0xd

    .line 386
    .line 387
    invoke-virtual {v0, v2}, Landroid/net/NetworkRequest$Builder;->addCapability(I)Landroid/net/NetworkRequest$Builder;

    .line 388
    .line 389
    .line 390
    move-result-object v0

    .line 391
    invoke-virtual {v0, v3}, Landroid/net/NetworkRequest$Builder;->addTransportType(I)Landroid/net/NetworkRequest$Builder;

    .line 392
    .line 393
    .line 394
    move-result-object v0

    .line 395
    invoke-virtual {v0}, Landroid/net/NetworkRequest$Builder;->build()Landroid/net/NetworkRequest;

    .line 396
    .line 397
    .line 398
    move-result-object v0

    .line 399
    iget-object v2, p0, Lcom/apple/android/music/utils/y;->m:Lcom/apple/android/music/utils/y$e;

    .line 400
    .line 401
    iput-object p2, v2, Lcom/apple/android/music/utils/y$e;->a:Ljava/lang/String;

    .line 402
    .line 403
    iput p1, v2, Lcom/apple/android/music/utils/y$e;->b:I

    .line 404
    .line 405
    iget-object p0, p0, Lcom/apple/android/music/utils/y;->j:Landroid/net/ConnectivityManager;

    .line 406
    .line 407
    if-eqz p0, :cond_f

    .line 408
    .line 409
    const/16 p1, 0xfa0

    .line 410
    .line 411
    invoke-virtual {p0, v0, v2, v1, p1}, Landroid/net/ConnectivityManager;->requestNetwork(Landroid/net/NetworkRequest;Landroid/net/ConnectivityManager$NetworkCallback;Landroid/os/Handler;I)V

    .line 412
    .line 413
    .line 414
    return-void

    .line 415
    :cond_b
    invoke-virtual {v4, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 416
    .line 417
    .line 418
    move-result-object v0

    .line 419
    invoke-static {v0, v7}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 420
    .line 421
    .line 422
    check-cast v0, Landroid/net/ConnectivityManager;

    .line 423
    .line 424
    invoke-virtual {v0, v3}, Landroid/net/ConnectivityManager;->getNetworkInfo(I)Landroid/net/NetworkInfo;

    .line 425
    .line 426
    .line 427
    move-result-object v0

    .line 428
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 429
    .line 430
    .line 431
    if-eqz v0, :cond_c

    .line 432
    .line 433
    invoke-virtual {v0}, Landroid/net/NetworkInfo;->isConnectedOrConnecting()Z

    .line 434
    .line 435
    .line 436
    :cond_c
    if-eqz v0, :cond_d

    .line 437
    .line 438
    invoke-virtual {v0}, Landroid/net/NetworkInfo;->isConnectedOrConnecting()Z

    .line 439
    .line 440
    .line 441
    move-result v0

    .line 442
    if-eqz v0, :cond_d

    .line 443
    .line 444
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->getWaitTime()I

    .line 445
    .line 446
    .line 447
    move-result p1

    .line 448
    new-instance v0, Lcom/apple/android/music/utils/D;

    .line 449
    .line 450
    invoke-direct {v0, p0, p2, v2}, Lcom/apple/android/music/utils/D;-><init>(Lcom/apple/android/music/utils/y;Ljava/lang/String;Landroid/net/Network;)V

    .line 451
    .line 452
    .line 453
    int-to-long p0, p1

    .line 454
    invoke-virtual {v1, v0, p0, p1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 455
    .line 456
    .line 457
    return-void

    .line 458
    :cond_d
    iput v9, p0, Lcom/apple/android/music/utils/y;->p:I

    .line 459
    .line 460
    invoke-virtual {p0}, Lcom/apple/android/music/utils/y;->c()V

    .line 461
    .line 462
    .line 463
    return-void

    .line 464
    :cond_e
    iput v9, p0, Lcom/apple/android/music/utils/y;->p:I

    .line 465
    .line 466
    invoke-virtual {p0}, Lcom/apple/android/music/utils/y;->c()V

    .line 467
    .line 468
    .line 469
    :cond_f
    return-void

    .line 470
    :pswitch_3
    iget-object p1, p0, Lcom/apple/android/music/utils/y;->e:Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;

    .line 471
    .line 472
    sget-object p2, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;->LAUNCHED:Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;

    .line 473
    .line 474
    if-ne p1, p2, :cond_10

    .line 475
    .line 476
    sget-object p1, Lcom/apple/android/music/utils/y$c;->STATUS_UNKNOWN:Lcom/apple/android/music/utils/y$c;

    .line 477
    .line 478
    invoke-virtual {p0, p1, v5}, Lcom/apple/android/music/utils/y;->e(Lcom/apple/android/music/utils/y$c;Ljava/lang/String;)V

    .line 479
    .line 480
    .line 481
    return-void

    .line 482
    :cond_10
    sget-object p1, Lcom/apple/android/music/utils/y$c;->STATUS_DISABLED:Lcom/apple/android/music/utils/y$c;

    .line 483
    .line 484
    invoke-virtual {p0, p1, v5}, Lcom/apple/android/music/utils/y;->e(Lcom/apple/android/music/utils/y$c;Ljava/lang/String;)V

    .line 485
    .line 486
    .line 487
    return-void

    .line 488
    :pswitch_4
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->getFuseCarrierSubscribeUrl()Ljava/lang/String;

    .line 489
    .line 490
    .line 491
    move-result-object v6

    .line 492
    sget-object v2, Lcom/apple/android/music/utils/y$c;->STATUS_DISABLED:Lcom/apple/android/music/utils/y$c;

    .line 493
    .line 494
    const-string p1, "state"

    .line 495
    .line 496
    invoke-static {v2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 497
    .line 498
    .line 499
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 500
    .line 501
    .line 502
    iget-object v1, p0, Lcom/apple/android/music/utils/y;->b:Lcom/apple/android/music/commerce/WebViewModel$b$a;

    .line 503
    .line 504
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 505
    .line 506
    .line 507
    iget-object v3, p0, Lcom/apple/android/music/utils/y;->h:Ljava/lang/String;

    .line 508
    .line 509
    iget-boolean v4, p0, Lcom/apple/android/music/utils/y;->k:Z

    .line 510
    .line 511
    invoke-virtual/range {v1 .. v6}, Lcom/apple/android/music/commerce/WebViewModel$b$a;->a(Lcom/apple/android/music/utils/y$c;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V

    .line 512
    .line 513
    .line 514
    return-void

    .line 515
    :pswitch_5
    sget-object p1, Lcom/apple/android/music/utils/y$c;->STATUS_UNLINKED:Lcom/apple/android/music/utils/y$c;

    .line 516
    .line 517
    invoke-virtual {p0, p1}, Lcom/apple/android/music/utils/y;->d(Lcom/apple/android/music/utils/y$c;)V

    .line 518
    .line 519
    .line 520
    return-void

    .line 521
    :cond_11
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 522
    .line 523
    .line 524
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->getErrorMessageKey()Ljava/lang/String;

    .line 525
    .line 526
    .line 527
    move-result-object p2

    .line 528
    if-eqz p2, :cond_12

    .line 529
    .line 530
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;->getErrorMessageKey()Ljava/lang/String;

    .line 531
    .line 532
    .line 533
    move-result-object p1

    .line 534
    const-string p2, "MZCommerce.FuseSmsSendingFailed"

    .line 535
    .line 536
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 537
    .line 538
    .line 539
    move-result p1

    .line 540
    if-eqz p1, :cond_12

    .line 541
    .line 542
    invoke-virtual {p0}, Lcom/apple/android/music/utils/y;->g()V

    .line 543
    .line 544
    .line 545
    sget-object p1, Lcom/apple/android/music/utils/y$c;->STATUS_NEEDS_MANUAL_VERIFICATION:Lcom/apple/android/music/utils/y$c;

    .line 546
    .line 547
    invoke-virtual {p0, p1}, Lcom/apple/android/music/utils/y;->d(Lcom/apple/android/music/utils/y$c;)V

    .line 548
    .line 549
    .line 550
    return-void

    .line 551
    :cond_12
    sget-object p1, Lcom/apple/android/music/utils/y$c;->STATUS_UNKNOWN:Lcom/apple/android/music/utils/y$c;

    .line 552
    .line 553
    invoke-virtual {p0, p1}, Lcom/apple/android/music/utils/y;->d(Lcom/apple/android/music/utils/y$c;)V

    .line 554
    .line 555
    .line 556
    return-void

    .line 557
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final b()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/utils/y;->d:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    const-string v1, "phone"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "null cannot be cast to non-null type android.telephony.TelephonyManager"

    .line 13
    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    check-cast v0, Landroid/telephony/TelephonyManager;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/telephony/TelephonyManager;->getSimOperator()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/utils/y;->f()V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    :goto_0
    sget-object v0, Lcom/apple/android/music/utils/y$c;->STATUS_CANCEL:Lcom/apple/android/music/utils/y$c;

    .line 37
    .line 38
    invoke-virtual {p0, v0}, Lcom/apple/android/music/utils/y;->d(Lcom/apple/android/music/utils/y$c;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final c()V
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "CheckResult"
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/utils/y;->j:Landroid/net/ConnectivityManager;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/utils/y;->m:Lcom/apple/android/music/utils/y$e;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/net/ConnectivityManager;->unregisterNetworkCallback(Landroid/net/ConnectivityManager$NetworkCallback;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/utils/y;->f:Landroid/os/Handler;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    .line 15
    .line 16
    :catch_0
    :cond_0
    new-instance v0, Ljava/lang/Thread;

    .line 17
    .line 18
    new-instance v1, LSb/h5;

    .line 19
    .line 20
    const/4 v2, 0x3

    .line 21
    invoke-direct {v1, p0, v2}, LSb/h5;-><init>(Ljava/lang/Object;I)V

    .line 22
    .line 23
    .line 24
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final d(Lcom/apple/android/music/utils/y$c;)V
    .locals 7

    .line 1
    const-string v0, "state"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/music/utils/y;->b:Lcom/apple/android/music/commerce/WebViewModel$b$a;

    .line 10
    .line 11
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    iget-object v3, p0, Lcom/apple/android/music/utils/y;->h:Ljava/lang/String;

    .line 15
    .line 16
    iget-boolean v4, p0, Lcom/apple/android/music/utils/y;->k:Z

    .line 17
    .line 18
    const/4 v6, 0x0

    .line 19
    const-string v5, ""

    .line 20
    .line 21
    move-object v2, p1

    .line 22
    invoke-virtual/range {v1 .. v6}, Lcom/apple/android/music/commerce/WebViewModel$b$a;->a(Lcom/apple/android/music/utils/y$c;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final e(Lcom/apple/android/music/utils/y$c;Ljava/lang/String;)V
    .locals 7

    .line 1
    const-string v0, "state"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/music/utils/y;->b:Lcom/apple/android/music/commerce/WebViewModel$b$a;

    .line 10
    .line 11
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    iget-object v3, p0, Lcom/apple/android/music/utils/y;->h:Ljava/lang/String;

    .line 15
    .line 16
    iget-boolean v4, p0, Lcom/apple/android/music/utils/y;->k:Z

    .line 17
    .line 18
    const/4 v6, 0x0

    .line 19
    move-object v2, p1

    .line 20
    move-object v5, p2

    .line 21
    invoke-virtual/range {v1 .. v6}, Lcom/apple/android/music/commerce/WebViewModel$b$a;->a(Lcom/apple/android/music/utils/y$c;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final f()V
    .locals 5
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "CheckResult"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/utils/y;->c:Lcom/apple/android/music/commerce/WebViewModel$b$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v1, "javascript:Android.carrierHeaderEnrichmentStart();"

    .line 6
    .line 7
    iget-object v0, v0, Lcom/apple/android/music/commerce/WebViewModel$b$b;->a:Lcom/apple/android/music/commerce/WebViewModel;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lcom/apple/android/music/commerce/WebViewModel;->postJs(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/utils/y;->d:Landroid/content/Context;

    .line 13
    .line 14
    invoke-static {v0}, Lcom/apple/android/music/utils/y$d;->a(Landroid/content/Context;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const/4 v2, 0x0

    .line 19
    const/4 v3, 0x3

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    invoke-static {v0}, Lcom/apple/android/music/utils/y$d;->a(Landroid/content/Context;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    invoke-virtual {v0, v1, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const-string v1, "substring(...)"

    .line 35
    .line 36
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    move-object v0, v2

    .line 41
    :goto_0
    iget-object v1, p0, Lcom/apple/android/music/utils/y;->d:Landroid/content/Context;

    .line 42
    .line 43
    invoke-static {v1}, Lcom/apple/android/music/utils/y$d;->a(Landroid/content/Context;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    if-eqz v4, :cond_2

    .line 48
    .line 49
    invoke-static {v1}, Lcom/apple/android/music/utils/y$d;->a(Landroid/content/Context;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    const-string v1, "substring(...)"

    .line 61
    .line 62
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    :cond_2
    if-eqz v0, :cond_9

    .line 66
    .line 67
    if-nez v2, :cond_3

    .line 68
    .line 69
    goto/16 :goto_3

    .line 70
    .line 71
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/utils/y;->e:Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;

    .line 72
    .line 73
    if-nez v1, :cond_4

    .line 74
    .line 75
    invoke-static {}, Lja/a1;->c()Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    iput-object v1, p0, Lcom/apple/android/music/utils/y;->e:Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;

    .line 80
    .line 81
    :cond_4
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-virtual {v1}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-virtual {v1}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    :try_start_0
    new-instance v3, Lorg/json/JSONObject;

    .line 94
    .line 95
    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    .line 96
    .line 97
    .line 98
    const-string v4, "MCC"

    .line 99
    .line 100
    invoke-virtual {v3, v4, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 101
    .line 102
    .line 103
    const-string v0, "MNC"

    .line 104
    .line 105
    invoke-virtual {v3, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 106
    .line 107
    .line 108
    const-string v0, "guid"

    .line 109
    .line 110
    invoke-virtual {v3, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 111
    .line 112
    .line 113
    iget-boolean v0, p0, Lcom/apple/android/music/utils/y;->g:Z

    .line 114
    .line 115
    if-eqz v0, :cond_5

    .line 116
    .line 117
    const-string v0, "deepLink"

    .line 118
    .line 119
    const-string v1, "true"

    .line 120
    .line 121
    invoke-virtual {v3, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 122
    .line 123
    .line 124
    :cond_5
    sget-object v0, Lja/c;->W:Ljava/lang/String;

    .line 125
    .line 126
    if-eqz v0, :cond_6

    .line 127
    .line 128
    goto :goto_2

    .line 129
    :cond_6
    sget-object v0, Lja/c;->a:Lja/c;

    .line 130
    .line 131
    monitor-enter v0
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 132
    :try_start_1
    sget-object v1, Lja/c;->W:Ljava/lang/String;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 133
    .line 134
    if-eqz v1, :cond_7

    .line 135
    .line 136
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_0

    .line 137
    :goto_1
    move-object v0, v1

    .line 138
    goto :goto_2

    .line 139
    :cond_7
    :try_start_3
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    sget-object v2, Lja/c;->p:LO2/e$a;

    .line 144
    .line 145
    const-string v4, ""

    .line 146
    .line 147
    invoke-virtual {v1, v2, v4}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    check-cast v1, Ljava/lang/String;

    .line 152
    .line 153
    sput-object v1, Lja/c;->W:Ljava/lang/String;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 154
    .line 155
    :try_start_4
    monitor-exit v0

    .line 156
    goto :goto_1

    .line 157
    :goto_2
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    if-lez v0, :cond_8

    .line 162
    .line 163
    const-string v0, "highConfidence"

    .line 164
    .line 165
    const-string v1, "true"

    .line 166
    .line 167
    invoke-virtual {v3, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 168
    .line 169
    .line 170
    :cond_8
    invoke-virtual {v3}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    const-string v1, "toString(...)"

    .line 175
    .line 176
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    new-instance v1, LH7/d;

    .line 180
    .line 181
    invoke-direct {v1, v0}, LH7/d;-><init>(Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    new-instance v0, LMh/a;

    .line 185
    .line 186
    invoke-direct {v0, v1}, LMh/a;-><init>(Lzh/p;)V

    .line 187
    .line 188
    .line 189
    new-instance v1, Lcom/apple/android/music/utils/y$i;

    .line 190
    .line 191
    invoke-direct {v1, p0}, Lcom/apple/android/music/utils/y$i;-><init>(Lcom/apple/android/music/utils/y;)V

    .line 192
    .line 193
    .line 194
    new-instance v2, Lcom/apple/android/music/common/D0;

    .line 195
    .line 196
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 197
    .line 198
    .line 199
    new-instance v3, LG8/t;

    .line 200
    .line 201
    const/4 v4, 0x6

    .line 202
    invoke-direct {v3, p0, v4}, LG8/t;-><init>(Ljava/lang/Object;I)V

    .line 203
    .line 204
    .line 205
    iput-object v3, v2, Lcom/apple/android/music/common/D0;->a:LDh/e;

    .line 206
    .line 207
    invoke-virtual {v2}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 208
    .line 209
    .line 210
    move-result-object v2

    .line 211
    invoke-virtual {v0, v1, v2}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 212
    .line 213
    .line 214
    return-void

    .line 215
    :catchall_0
    move-exception v1

    .line 216
    monitor-exit v0

    .line 217
    throw v1
    :try_end_4
    .catch Lorg/json/JSONException; {:try_start_4 .. :try_end_4} :catch_0

    .line 218
    :catch_0
    sget-object v0, Lcom/apple/android/music/utils/y$c;->STATUS_UNKNOWN:Lcom/apple/android/music/utils/y$c;

    .line 219
    .line 220
    invoke-virtual {p0, v0}, Lcom/apple/android/music/utils/y;->d(Lcom/apple/android/music/utils/y$c;)V

    .line 221
    .line 222
    .line 223
    return-void

    .line 224
    :cond_9
    :goto_3
    sget-object v0, Lcom/apple/android/music/utils/y$c;->STATUS_UNKNOWN:Lcom/apple/android/music/utils/y$c;

    .line 225
    .line 226
    invoke-virtual {p0, v0}, Lcom/apple/android/music/utils/y;->d(Lcom/apple/android/music/utils/y$c;)V

    .line 227
    .line 228
    .line 229
    return-void
.end method

.method public final g()V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lcom/apple/android/music/utils/y;->d:Landroid/content/Context;

    .line 3
    .line 4
    if-nez v1, :cond_1

    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/utils/y;->c:Lcom/apple/android/music/commerce/WebViewModel$b$b;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/WebViewModel$b$b;->b(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void

    .line 14
    :cond_1
    new-instance v2, Landroid/content/IntentFilter;

    .line 15
    .line 16
    const-string v3, "android.net.conn.CONNECTIVITY_CHANGE"

    .line 17
    .line 18
    invoke-direct {v2, v3}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v3, "com.google.android.gms.auth.api.phone.SMS_RETRIEVED"

    .line 22
    .line 23
    invoke-virtual {v2, v3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object v3, p0, Lcom/apple/android/music/utils/y;->l:Lcom/apple/android/music/utils/y$b;

    .line 27
    .line 28
    if-nez v3, :cond_2

    .line 29
    .line 30
    new-instance v3, Lcom/apple/android/music/utils/y$b;

    .line 31
    .line 32
    iget-object v4, p0, Lcom/apple/android/music/utils/y;->c:Lcom/apple/android/music/commerce/WebViewModel$b$b;

    .line 33
    .line 34
    invoke-direct {v3, v4}, Lcom/apple/android/music/utils/y$b;-><init>(Lcom/apple/android/music/commerce/WebViewModel$b$b;)V

    .line 35
    .line 36
    .line 37
    iput-object v3, p0, Lcom/apple/android/music/utils/y;->l:Lcom/apple/android/music/utils/y$b;

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    :try_start_0
    invoke-virtual {v1, v3}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 41
    .line 42
    .line 43
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    .line 45
    :catch_0
    :goto_0
    iget-object v3, p0, Lcom/apple/android/music/utils/y;->l:Lcom/apple/android/music/utils/y$b;

    .line 46
    .line 47
    const/4 v4, 0x4

    .line 48
    invoke-static {v1, v3, v2, v0, v4}, Ll2/a;->c(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Ljava/lang/String;I)Landroid/content/Intent;

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lcom/apple/android/music/utils/y;->c:Lcom/apple/android/music/commerce/WebViewModel$b$b;

    .line 52
    .line 53
    if-eqz v0, :cond_3

    .line 54
    .line 55
    iget-object v0, v0, Lcom/apple/android/music/commerce/WebViewModel$b$b;->a:Lcom/apple/android/music/commerce/WebViewModel;

    .line 56
    .line 57
    const-string v1, "javascript:Android.carrierSMSListenerStarted();"

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Lcom/apple/android/music/commerce/WebViewModel;->postJs(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    :cond_3
    new-instance v0, Ljava/lang/Thread;

    .line 63
    .line 64
    new-instance v1, Lcom/apple/android/music/utils/y$f;

    .line 65
    .line 66
    invoke-direct {v1, p0}, Lcom/apple/android/music/utils/y$f;-><init>(Lcom/apple/android/music/utils/y;)V

    .line 67
    .line 68
    .line 69
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 73
    .line 74
    .line 75
    return-void
.end method
