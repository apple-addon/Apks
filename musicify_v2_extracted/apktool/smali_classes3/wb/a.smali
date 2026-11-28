.class public final Lwb/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lxb/d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lwb/a$a;
    }
.end annotation


# instance fields
.field public final a:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Ljava/lang/Long;

.field public final d:Ljava/lang/String;

.field public e:Ljava/lang/String;

.field public final f:Ljava/lang/String;

.field public final g:Ljava/lang/String;

.field public final h:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

.field public final i:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 9

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    move-object v0, p0

    .line 1
    invoke-direct/range {v0 .. v8}, Lwb/a;-><init>(Ljava/util/Map;Ljava/util/Map;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/Map;Ljava/util/Map;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/Long;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;",
            ")V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lwb/a;->a:Ljava/util/Map;

    .line 4
    iput-object p2, p0, Lwb/a;->b:Ljava/util/Map;

    .line 5
    iput-object p3, p0, Lwb/a;->c:Ljava/lang/Long;

    .line 6
    iput-object p4, p0, Lwb/a;->d:Ljava/lang/String;

    .line 7
    iput-object p5, p0, Lwb/a;->e:Ljava/lang/String;

    .line 8
    iput-object p6, p0, Lwb/a;->f:Ljava/lang/String;

    .line 9
    iput-object p7, p0, Lwb/a;->g:Ljava/lang/String;

    .line 10
    iput-object p8, p0, Lwb/a;->h:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 11
    const-class p1, Lwb/a;

    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lwb/a;->i:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final a(Lxb/a;Lgi/c;)Ljava/lang/Object;
    .locals 8

    .line 1
    new-instance p1, Lcom/apple/android/music/storeapi/model/Account;

    .line 2
    .line 3
    invoke-direct {p1}, Lcom/apple/android/music/storeapi/model/Account;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lwb/a;->a:Ljava/util/Map;

    .line 7
    .line 8
    const-string v0, ""

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz p2, :cond_1

    .line 12
    .line 13
    const-string v2, "appleId"

    .line 14
    .line 15
    invoke-interface {p2, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    instance-of v3, v2, Ljava/lang/String;

    .line 20
    .line 21
    if-nez v3, :cond_0

    .line 22
    .line 23
    move-object v2, v1

    .line 24
    :cond_0
    check-cast v2, Ljava/lang/String;

    .line 25
    .line 26
    if-nez v2, :cond_4

    .line 27
    .line 28
    :cond_1
    if-eqz p2, :cond_3

    .line 29
    .line 30
    const-string v2, "accountName"

    .line 31
    .line 32
    invoke-interface {p2, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    instance-of v3, v2, Ljava/lang/String;

    .line 37
    .line 38
    if-nez v3, :cond_2

    .line 39
    .line 40
    move-object v2, v1

    .line 41
    :cond_2
    check-cast v2, Ljava/lang/String;

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_3
    move-object v2, v1

    .line 45
    :goto_0
    if-nez v2, :cond_4

    .line 46
    .line 47
    move-object v2, v0

    .line 48
    :cond_4
    invoke-virtual {p1, v2}, Lcom/apple/android/music/storeapi/model/Account;->setId(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    iget-object v2, p0, Lwb/a;->b:Ljava/util/Map;

    .line 52
    .line 53
    const-string v3, "creditDisplay"

    .line 54
    .line 55
    if-eqz p2, :cond_6

    .line 56
    .line 57
    invoke-interface {p2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    instance-of v5, v4, Ljava/lang/String;

    .line 62
    .line 63
    if-nez v5, :cond_5

    .line 64
    .line 65
    move-object v4, v1

    .line 66
    :cond_5
    check-cast v4, Ljava/lang/String;

    .line 67
    .line 68
    if-nez v4, :cond_9

    .line 69
    .line 70
    :cond_6
    if-eqz v2, :cond_8

    .line 71
    .line 72
    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    instance-of v4, v3, Ljava/lang/String;

    .line 77
    .line 78
    if-nez v4, :cond_7

    .line 79
    .line 80
    move-object v3, v1

    .line 81
    :cond_7
    check-cast v3, Ljava/lang/String;

    .line 82
    .line 83
    move-object v4, v3

    .line 84
    goto :goto_1

    .line 85
    :cond_8
    move-object v4, v1

    .line 86
    :goto_1
    if-nez v4, :cond_9

    .line 87
    .line 88
    move-object v4, v0

    .line 89
    :cond_9
    invoke-virtual {p1, v4}, Lcom/apple/android/music/storeapi/model/Account;->setCreditString(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    const-wide/16 v3, 0x0

    .line 93
    .line 94
    const-string v5, "dsPersonId"

    .line 95
    .line 96
    if-eqz p2, :cond_b

    .line 97
    .line 98
    invoke-interface {p2, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v6

    .line 102
    instance-of v7, v6, Ljava/lang/Long;

    .line 103
    .line 104
    if-nez v7, :cond_a

    .line 105
    .line 106
    move-object v6, v1

    .line 107
    :cond_a
    check-cast v6, Ljava/lang/Long;

    .line 108
    .line 109
    if-eqz v6, :cond_b

    .line 110
    .line 111
    :goto_2
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 112
    .line 113
    .line 114
    move-result-wide v5

    .line 115
    goto :goto_4

    .line 116
    :cond_b
    iget-object v6, p0, Lwb/a;->c:Ljava/lang/Long;

    .line 117
    .line 118
    if-eqz v6, :cond_c

    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_c
    if-eqz v2, :cond_e

    .line 122
    .line 123
    invoke-interface {v2, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v5

    .line 127
    instance-of v6, v5, Ljava/lang/Long;

    .line 128
    .line 129
    if-nez v6, :cond_d

    .line 130
    .line 131
    move-object v5, v1

    .line 132
    :cond_d
    check-cast v5, Ljava/lang/Long;

    .line 133
    .line 134
    goto :goto_3

    .line 135
    :cond_e
    move-object v5, v1

    .line 136
    :goto_3
    if-eqz v5, :cond_f

    .line 137
    .line 138
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 139
    .line 140
    .line 141
    move-result-wide v5

    .line 142
    goto :goto_4

    .line 143
    :cond_f
    move-wide v5, v3

    .line 144
    :goto_4
    invoke-virtual {p1, v5, v6}, Lcom/apple/android/music/storeapi/model/Account;->setDsid(J)V

    .line 145
    .line 146
    .line 147
    if-eqz p2, :cond_11

    .line 148
    .line 149
    const-string v5, "address"

    .line 150
    .line 151
    invoke-interface {p2, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object p2

    .line 155
    instance-of v5, p2, Ljava/util/Map;

    .line 156
    .line 157
    if-nez v5, :cond_10

    .line 158
    .line 159
    move-object p2, v1

    .line 160
    :cond_10
    check-cast p2, Ljava/util/Map;

    .line 161
    .line 162
    goto :goto_5

    .line 163
    :cond_11
    move-object p2, v1

    .line 164
    :goto_5
    if-eqz p2, :cond_13

    .line 165
    .line 166
    const-string v5, "firstName"

    .line 167
    .line 168
    invoke-interface {p2, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v5

    .line 172
    instance-of v6, v5, Ljava/lang/String;

    .line 173
    .line 174
    if-nez v6, :cond_12

    .line 175
    .line 176
    move-object v5, v1

    .line 177
    :cond_12
    check-cast v5, Ljava/lang/String;

    .line 178
    .line 179
    if-nez v5, :cond_14

    .line 180
    .line 181
    :cond_13
    move-object v5, v0

    .line 182
    :cond_14
    invoke-virtual {p1, v5}, Lcom/apple/android/music/storeapi/model/Account;->setFirstName(Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    if-eqz p2, :cond_16

    .line 186
    .line 187
    const-string v5, "lastName"

    .line 188
    .line 189
    invoke-interface {p2, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object p2

    .line 193
    instance-of v5, p2, Ljava/lang/String;

    .line 194
    .line 195
    if-nez v5, :cond_15

    .line 196
    .line 197
    move-object p2, v1

    .line 198
    :cond_15
    check-cast p2, Ljava/lang/String;

    .line 199
    .line 200
    if-nez p2, :cond_17

    .line 201
    .line 202
    :cond_16
    move-object p2, v0

    .line 203
    :cond_17
    invoke-virtual {p1, p2}, Lcom/apple/android/music/storeapi/model/Account;->setLastName(Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    iget-object p2, p0, Lwb/a;->d:Ljava/lang/String;

    .line 207
    .line 208
    if-nez p2, :cond_18

    .line 209
    .line 210
    move-object p2, v0

    .line 211
    :cond_18
    invoke-virtual {p1, p2}, Lcom/apple/android/music/storeapi/model/Account;->setStoreFront(Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    iget-object p2, p0, Lwb/a;->e:Ljava/lang/String;

    .line 215
    .line 216
    if-nez p2, :cond_1e

    .line 217
    .line 218
    if-eqz v2, :cond_1b

    .line 219
    .line 220
    const-string p2, "xToken"

    .line 221
    .line 222
    invoke-interface {v2, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object p2

    .line 226
    instance-of v5, p2, Ljava/lang/String;

    .line 227
    .line 228
    if-nez v5, :cond_19

    .line 229
    .line 230
    move-object p2, v1

    .line 231
    :cond_19
    check-cast p2, Ljava/lang/String;

    .line 232
    .line 233
    if-nez p2, :cond_1a

    .line 234
    .line 235
    goto :goto_6

    .line 236
    :cond_1a
    move-object v1, p2

    .line 237
    goto :goto_8

    .line 238
    :cond_1b
    :goto_6
    if-eqz v2, :cond_1d

    .line 239
    .line 240
    const-string p2, "passwordToken"

    .line 241
    .line 242
    invoke-interface {v2, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object p2

    .line 246
    instance-of v2, p2, Ljava/lang/String;

    .line 247
    .line 248
    if-nez v2, :cond_1c

    .line 249
    .line 250
    goto :goto_7

    .line 251
    :cond_1c
    move-object v1, p2

    .line 252
    :goto_7
    check-cast v1, Ljava/lang/String;

    .line 253
    .line 254
    :cond_1d
    :goto_8
    iput-object v1, p0, Lwb/a;->e:Ljava/lang/String;

    .line 255
    .line 256
    :cond_1e
    iget-object p2, p0, Lwb/a;->e:Ljava/lang/String;

    .line 257
    .line 258
    if-eqz p2, :cond_1f

    .line 259
    .line 260
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 261
    .line 262
    .line 263
    move-result-object v1

    .line 264
    invoke-virtual {v1}, Llb/b;->f()Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    invoke-virtual {p1, v1, p2}, Lcom/apple/android/music/storeapi/model/Account;->setxToken(Lcom/apple/android/music/storeapi/stores/interfaces/DeviceStoreInterface;Ljava/lang/String;)V

    .line 269
    .line 270
    .line 271
    :cond_1f
    iget-object p2, p0, Lwb/a;->f:Ljava/lang/String;

    .line 272
    .line 273
    if-nez p2, :cond_20

    .line 274
    .line 275
    move-object p2, v0

    .line 276
    :cond_20
    invoke-virtual {p1, p2}, Lcom/apple/android/music/storeapi/model/Account;->setAccountFlagsJson(Ljava/lang/String;)V

    .line 277
    .line 278
    .line 279
    iget-object p2, p0, Lwb/a;->g:Ljava/lang/String;

    .line 280
    .line 281
    if-nez p2, :cond_21

    .line 282
    .line 283
    goto :goto_9

    .line 284
    :cond_21
    move-object v0, p2

    .line 285
    :goto_9
    invoke-virtual {p1, v0}, Lcom/apple/android/music/storeapi/model/Account;->setPrivacyAcknowledgement(Ljava/lang/String;)V

    .line 286
    .line 287
    .line 288
    iget-object p2, p0, Lwb/a;->h:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 289
    .line 290
    invoke-virtual {p1, p2}, Lcom/apple/android/music/storeapi/model/Account;->setSubscriptionStatus(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;)V

    .line 291
    .line 292
    .line 293
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 294
    .line 295
    .line 296
    move-result-wide v0

    .line 297
    new-instance p2, Ljava/lang/Long;

    .line 298
    .line 299
    invoke-direct {p2, v0, v1}, Ljava/lang/Long;-><init>(J)V

    .line 300
    .line 301
    .line 302
    invoke-virtual {p1, p2}, Lcom/apple/android/music/storeapi/model/Account;->setLastSigninTimestamp(Ljava/lang/Long;)V

    .line 303
    .line 304
    .line 305
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/Account;->getDsid()J

    .line 306
    .line 307
    .line 308
    move-result-wide v0

    .line 309
    cmp-long p2, v0, v3

    .line 310
    .line 311
    if-eqz p2, :cond_22

    .line 312
    .line 313
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/Account;->getId()Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object p2

    .line 317
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 318
    .line 319
    .line 320
    move-result p2

    .line 321
    if-lez p2, :cond_22

    .line 322
    .line 323
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/Account;->toString()Ljava/lang/String;

    .line 324
    .line 325
    .line 326
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 327
    .line 328
    .line 329
    move-result-object p0

    .line 330
    invoke-virtual {p0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 331
    .line 332
    .line 333
    move-result-object p0

    .line 334
    invoke-interface {p0, p1}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->addAccount(Lcom/apple/android/music/storeapi/model/Account;)V

    .line 335
    .line 336
    .line 337
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 338
    .line 339
    .line 340
    move-result-object p0

    .line 341
    invoke-virtual {p0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 342
    .line 343
    .line 344
    move-result-object p0

    .line 345
    invoke-interface {p0, p1}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->markActive(Lcom/apple/android/music/storeapi/model/Account;)V

    .line 346
    .line 347
    .line 348
    goto :goto_a

    .line 349
    :cond_22
    new-instance p2, Ljava/lang/StringBuilder;

    .line 350
    .line 351
    const-string v0, "Account not valid "

    .line 352
    .line 353
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 354
    .line 355
    .line 356
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 357
    .line 358
    .line 359
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 360
    .line 361
    .line 362
    move-result-object p1

    .line 363
    iget-object p0, p0, Lwb/a;->i:Ljava/lang/String;

    .line 364
    .line 365
    invoke-static {p0, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 366
    .line 367
    .line 368
    move-result p0

    .line 369
    invoke-static {p0}, LNj/K;->c(I)V

    .line 370
    .line 371
    .line 372
    :goto_a
    sget-object p0, Lxb/d$a;->Success:Lxb/d$a;

    .line 373
    .line 374
    return-object p0
.end method

.method public final type()Lxb/d$c;
    .locals 0

    .line 1
    sget-object p0, Lxb/d$c;->CreateAccount:Lxb/d$c;

    .line 2
    .line 3
    return-object p0
.end method
