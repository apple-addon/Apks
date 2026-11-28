.class public final Lcom/apple/android/music/commerce/WebViewModel$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/commerce/WebViewModel;->checkCarrierStatus(Landroidx/fragment/app/o;Ljava/lang/String;ZZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.commerce.WebViewModel$checkCarrierStatus$1"
    f = "WebViewModel.kt"
    l = {
        0xe6
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lcom/apple/android/music/commerce/WebViewModel;

.field public final synthetic d:Z

.field public final synthetic e:Z

.field public final synthetic f:Landroidx/fragment/app/o;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/apple/android/music/commerce/WebViewModel;ZZLandroidx/fragment/app/o;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/commerce/WebViewModel;",
            "ZZ",
            "Landroidx/fragment/app/o;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/WebViewModel$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel$b;->b:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/commerce/WebViewModel$b;->c:Lcom/apple/android/music/commerce/WebViewModel;

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/apple/android/music/commerce/WebViewModel$b;->d:Z

    .line 6
    .line 7
    iput-boolean p4, p0, Lcom/apple/android/music/commerce/WebViewModel$b;->e:Z

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/android/music/commerce/WebViewModel$b;->f:Landroidx/fragment/app/o;

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/commerce/WebViewModel$b;

    .line 2
    .line 3
    iget-boolean v4, p0, Lcom/apple/android/music/commerce/WebViewModel$b;->e:Z

    .line 4
    .line 5
    iget-object v5, p0, Lcom/apple/android/music/commerce/WebViewModel$b;->f:Landroidx/fragment/app/o;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/commerce/WebViewModel$b;->b:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/commerce/WebViewModel$b;->c:Lcom/apple/android/music/commerce/WebViewModel;

    .line 10
    .line 11
    iget-boolean v3, p0, Lcom/apple/android/music/commerce/WebViewModel$b;->d:Z

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/commerce/WebViewModel$b;-><init>(Ljava/lang/String;Lcom/apple/android/music/commerce/WebViewModel;ZZLandroidx/fragment/app/o;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/commerce/WebViewModel$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/commerce/WebViewModel$b;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/WebViewModel$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/commerce/WebViewModel$b;->a:I

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v4, :cond_0

    .line 11
    .line 12
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    sget-object p1, LQb/a;->a:LQb/a;

    .line 28
    .line 29
    iput v4, p0, Lcom/apple/android/music/commerce/WebViewModel$b;->a:I

    .line 30
    .line 31
    invoke-static {p1, v3, p0, v2}, LQb/a;->d(LQb/a;ZLkotlin/coroutines/Continuation;I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    if-ne p1, v0, :cond_2

    .line 36
    .line 37
    return-object v0

    .line 38
    :cond_2
    :goto_0
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 39
    .line 40
    iget-object v0, p0, Lcom/apple/android/music/commerce/WebViewModel$b;->c:Lcom/apple/android/music/commerce/WebViewModel;

    .line 41
    .line 42
    const-string v1, "javascript:"

    .line 43
    .line 44
    iget-object v4, p0, Lcom/apple/android/music/commerce/WebViewModel$b;->b:Ljava/lang/String;

    .line 45
    .line 46
    if-eqz p1, :cond_b

    .line 47
    .line 48
    invoke-static {}, Lcom/apple/android/music/commerce/WebViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    if-eqz v4, :cond_4

    .line 55
    .line 56
    new-instance v5, Lcom/apple/android/music/commerce/jsinterface/ITunes$CarrierWrapper;

    .line 57
    .line 58
    invoke-static {p1}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->getSubscriptionWrapper(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;)Lcom/apple/android/music/commerce/jsinterface/ITunes$SubscriptionWrapper;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-direct {v5, p1}, Lcom/apple/android/music/commerce/jsinterface/ITunes$CarrierWrapper;-><init>(Lcom/apple/android/music/commerce/jsinterface/ITunes$SubscriptionWrapper;)V

    .line 63
    .line 64
    .line 65
    invoke-static {v5}, Lcom/apple/android/music/commerce/WebViewModel;->access$setCarrierWrapper$cp(Lcom/apple/android/music/commerce/jsinterface/ITunes$CarrierWrapper;)V

    .line 66
    .line 67
    .line 68
    invoke-static {}, Lcom/apple/android/music/commerce/WebViewModel;->access$getCarrierWrapper$cp()Lcom/apple/android/music/commerce/jsinterface/ITunes$CarrierWrapper;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    if-eqz p1, :cond_3

    .line 73
    .line 74
    invoke-virtual {p1, v3}, Lcom/apple/android/music/commerce/jsinterface/ITunes$CarrierWrapper;->setFinal(Z)V

    .line 75
    .line 76
    .line 77
    :cond_3
    new-instance p1, Lcom/google/gson/Gson;

    .line 78
    .line 79
    invoke-direct {p1}, Lcom/google/gson/Gson;-><init>()V

    .line 80
    .line 81
    .line 82
    invoke-static {}, Lcom/apple/android/music/commerce/WebViewModel;->access$getCarrierWrapper$cp()Lcom/apple/android/music/commerce/jsinterface/ITunes$CarrierWrapper;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    invoke-virtual {p1, v5}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    const-string v5, "(\'"

    .line 91
    .line 92
    const-string v6, "\');"

    .line 93
    .line 94
    invoke-static {v1, v4, v5, p1, v6}, LJ3/j;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-virtual {v0, p1}, Lcom/apple/android/music/commerce/WebViewModel;->postJs(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    :cond_4
    invoke-static {}, Lcom/apple/android/music/commerce/WebViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    new-instance p1, Lcom/apple/android/music/utils/y;

    .line 105
    .line 106
    new-instance v1, Lcom/apple/android/music/commerce/WebViewModel$b$a;

    .line 107
    .line 108
    invoke-direct {v1, v0, v4}, Lcom/apple/android/music/commerce/WebViewModel$b$a;-><init>(Lcom/apple/android/music/commerce/WebViewModel;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    new-instance v4, Lcom/apple/android/music/commerce/WebViewModel$b$b;

    .line 112
    .line 113
    invoke-direct {v4, v0}, Lcom/apple/android/music/commerce/WebViewModel$b$b;-><init>(Lcom/apple/android/music/commerce/WebViewModel;)V

    .line 114
    .line 115
    .line 116
    iget-object v5, p0, Lcom/apple/android/music/commerce/WebViewModel$b;->f:Landroidx/fragment/app/o;

    .line 117
    .line 118
    invoke-direct {p1, v5, v1, v4}, Lcom/apple/android/music/utils/y;-><init>(Landroidx/fragment/app/o;Lcom/apple/android/music/commerce/WebViewModel$b$a;Lcom/apple/android/music/commerce/WebViewModel$b$b;)V

    .line 119
    .line 120
    .line 121
    invoke-static {v0, p1}, Lcom/apple/android/music/commerce/WebViewModel;->access$setCarrierHandler$p(Lcom/apple/android/music/commerce/WebViewModel;Lcom/apple/android/music/utils/y;)V

    .line 122
    .line 123
    .line 124
    invoke-static {v0}, Lcom/apple/android/music/commerce/WebViewModel;->access$getCarrierHandler$p(Lcom/apple/android/music/commerce/WebViewModel;)Lcom/apple/android/music/utils/y;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    if-eqz p1, :cond_c

    .line 129
    .line 130
    iget-boolean v0, p0, Lcom/apple/android/music/commerce/WebViewModel$b;->d:Z

    .line 131
    .line 132
    iput-boolean v0, p1, Lcom/apple/android/music/utils/y;->g:Z

    .line 133
    .line 134
    invoke-static {}, Lja/a1;->c()Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    sget-object v4, Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;->UNDEFINED:Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;

    .line 139
    .line 140
    if-ne v1, v4, :cond_9

    .line 141
    .line 142
    iget-object v1, p1, Lcom/apple/android/music/utils/y;->d:Landroid/content/Context;

    .line 143
    .line 144
    invoke-static {v1}, Lcom/apple/android/music/utils/y$d;->a(Landroid/content/Context;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    const-string v5, "substring(...)"

    .line 149
    .line 150
    const/4 v6, 0x0

    .line 151
    if-eqz v4, :cond_5

    .line 152
    .line 153
    invoke-static {v1}, Lcom/apple/android/music/utils/y$d;->a(Landroid/content/Context;)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v4

    .line 157
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v4, v3, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    goto :goto_1

    .line 168
    :cond_5
    move-object v3, v6

    .line 169
    :goto_1
    invoke-static {v1}, Lcom/apple/android/music/utils/y$d;->a(Landroid/content/Context;)Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v4

    .line 173
    if-eqz v4, :cond_6

    .line 174
    .line 175
    invoke-static {v1}, Lcom/apple/android/music/utils/y$d;->a(Landroid/content/Context;)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v4

    .line 179
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v4, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v2

    .line 186
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    goto :goto_2

    .line 190
    :cond_6
    move-object v2, v6

    .line 191
    :goto_2
    new-instance v4, Lcom/apple/android/music/utils/C;

    .line 192
    .line 193
    invoke-direct {v4, p1}, Lcom/apple/android/music/utils/C;-><init>(Lcom/apple/android/music/utils/y;)V

    .line 194
    .line 195
    .line 196
    iget-object p1, p1, Lcom/apple/android/music/utils/y;->c:Lcom/apple/android/music/commerce/WebViewModel$b$b;

    .line 197
    .line 198
    if-eqz p1, :cond_7

    .line 199
    .line 200
    iget-object v5, p1, Lcom/apple/android/music/commerce/WebViewModel$b$b;->a:Lcom/apple/android/music/commerce/WebViewModel;

    .line 201
    .line 202
    const-string v7, "javascript:Android.carrierCheckRequestStarted();"

    .line 203
    .line 204
    invoke-virtual {v5, v7}, Lcom/apple/android/music/commerce/WebViewModel;->postJs(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    :cond_7
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 208
    .line 209
    .line 210
    move-result-object v5

    .line 211
    invoke-virtual {v5}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 212
    .line 213
    .line 214
    move-result-object v5

    .line 215
    invoke-virtual {v5}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v5

    .line 219
    invoke-static {v1}, Lcom/apple/android/music/utils/y$d;->b(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    .line 220
    .line 221
    .line 222
    invoke-static {v1}, Lcom/apple/android/music/utils/y$d;->b(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    .line 223
    .line 224
    .line 225
    move-result-object v7

    .line 226
    invoke-virtual {v7}, Landroid/telephony/TelephonyManager;->getSimState()I

    .line 227
    .line 228
    .line 229
    move-result v7

    .line 230
    const/4 v8, 0x5

    .line 231
    if-ne v7, v8, :cond_8

    .line 232
    .line 233
    invoke-static {v1}, Lcom/apple/android/music/utils/y$d;->b(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    .line 234
    .line 235
    .line 236
    invoke-static {v1}, Lcom/apple/android/music/utils/y$d;->b(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    .line 237
    .line 238
    .line 239
    move-result-object v1

    .line 240
    invoke-virtual {v1}, Landroid/telephony/TelephonyManager;->getSimOperatorName()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v6

    .line 244
    :cond_8
    const-string v1, "guid"

    .line 245
    .line 246
    invoke-static {v5, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 247
    .line 248
    .line 249
    new-instance v1, LH7/a;

    .line 250
    .line 251
    invoke-direct {v1, v3, v2, v5, v6}, LH7/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 252
    .line 253
    .line 254
    new-instance v2, LMh/a;

    .line 255
    .line 256
    invoke-direct {v2, v1}, LMh/a;-><init>(Lzh/p;)V

    .line 257
    .line 258
    .line 259
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 260
    .line 261
    .line 262
    move-result-object v1

    .line 263
    invoke-virtual {v2, v1}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 264
    .line 265
    .line 266
    move-result-object v1

    .line 267
    new-instance v2, Lcom/apple/android/music/utils/z;

    .line 268
    .line 269
    iget-boolean p0, p0, Lcom/apple/android/music/commerce/WebViewModel$b;->e:Z

    .line 270
    .line 271
    invoke-direct {v2, v0, p0, v4, p1}, Lcom/apple/android/music/utils/z;-><init>(ZZLcom/apple/android/music/utils/C;Lcom/apple/android/music/commerce/WebViewModel$b$b;)V

    .line 272
    .line 273
    .line 274
    new-instance p0, Lcom/apple/android/music/common/D0;

    .line 275
    .line 276
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 277
    .line 278
    .line 279
    new-instance p1, LI3/x;

    .line 280
    .line 281
    const/4 v0, 0x6

    .line 282
    invoke-direct {p1, v4, v0}, LI3/x;-><init>(Ljava/lang/Object;I)V

    .line 283
    .line 284
    .line 285
    iput-object p1, p0, Lcom/apple/android/music/common/D0;->a:LDh/e;

    .line 286
    .line 287
    invoke-virtual {p0}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 288
    .line 289
    .line 290
    move-result-object p0

    .line 291
    invoke-virtual {v1, v2, p0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 292
    .line 293
    .line 294
    goto :goto_3

    .line 295
    :cond_9
    sget-object p0, Lja/a1;->H:LQj/y0;

    .line 296
    .line 297
    invoke-virtual {p0}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    move-result-object p0

    .line 301
    check-cast p0, LO2/e;

    .line 302
    .line 303
    if-eqz p0, :cond_a

    .line 304
    .line 305
    sget-object v0, Lja/a1;->b:LO2/e$a;

    .line 306
    .line 307
    invoke-virtual {p0, v0}, LO2/e;->c(LO2/e$a;)Ljava/lang/Object;

    .line 308
    .line 309
    .line 310
    move-result-object p0

    .line 311
    check-cast p0, Ljava/lang/String;

    .line 312
    .line 313
    :cond_a
    invoke-virtual {p1}, Lcom/apple/android/music/utils/y;->b()V

    .line 314
    .line 315
    .line 316
    goto :goto_3

    .line 317
    :cond_b
    invoke-static {}, Lcom/apple/android/music/commerce/WebViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    if-eqz v4, :cond_c

    .line 321
    .line 322
    new-instance p0, Ljava/lang/StringBuilder;

    .line 323
    .line 324
    invoke-direct {p0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 325
    .line 326
    .line 327
    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 328
    .line 329
    .line 330
    const-string p1, "(null);"

    .line 331
    .line 332
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 333
    .line 334
    .line 335
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object p0

    .line 339
    invoke-virtual {v0, p0}, Lcom/apple/android/music/commerce/WebViewModel;->postJs(Ljava/lang/String;)V

    .line 340
    .line 341
    .line 342
    :cond_c
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 343
    .line 344
    return-object p0
.end method
