.class public final Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAssetRequestUtils;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAssetRequestUtils$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001f\u0010\u0012\u001a\u00020\u00112\u0008\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016\u00a8\u0006\u0017"
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAssetRequestUtils;",
        "",
        "<init>",
        "()V",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;",
        "response",
        "",
        "isRenewAction",
        "",
        "importSubKeyBagIfPresent",
        "(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;Z)V",
        "importKeyBagIfPresent",
        "(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;)V",
        "",
        "itemID",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;",
        "action",
        "Ltb/c;",
        "createRequestOperation",
        "(Ljava/lang/Long;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;)Ltb/c;",
        "",
        "TAG",
        "Ljava/lang/String;",
        "SV_MediaPlayback_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final INSTANCE:Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAssetRequestUtils;

.field private static final TAG:Ljava/lang/String; = "LeaseAssetRequestUtils"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAssetRequestUtils;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAssetRequestUtils;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAssetRequestUtils;->INSTANCE:Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAssetRequestUtils;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final importSubKeyBagIfPresent(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LR8/b;
        }
    .end annotation

    .line 1
    const-string v0, "response"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->getSubKeyBag()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-eqz p0, :cond_2

    .line 14
    .line 15
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 p1, 0x0

    .line 23
    invoke-static {p0, p1}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    array-length p1, p0

    .line 28
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1}, Llb/b;->h()Llb/b$b;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    iget-object p1, p1, Llb/b$b;->b:Lcom/apple/android/music/foothill/impl/e;

    .line 37
    .line 38
    invoke-virtual {p1, p0}, Lcom/apple/android/music/foothill/impl/e;->e([B)Ljava/util/List;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 43
    .line 44
    .line 45
    :cond_2
    :goto_0
    return-void
.end method


# virtual methods
.method public final createRequestOperation(Ljava/lang/Long;Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAction;)Ltb/c;
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string p0, "action"

    .line 2
    .line 3
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->activeAccount()Lcom/apple/android/music/storeapi/model/Account;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_11

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/Account;->getDsid()J

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    sget-object v2, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseAssetRequestUtils$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 25
    .line 26
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 27
    .line 28
    .line 29
    move-result p2

    .line 30
    aget p2, v2, p2

    .line 31
    .line 32
    const/4 v2, 0x3

    .line 33
    const/4 v3, 0x2

    .line 34
    const/4 v4, 0x1

    .line 35
    if-eq p2, v4, :cond_2

    .line 36
    .line 37
    if-eq p2, v3, :cond_1

    .line 38
    .line 39
    if-ne p2, v2, :cond_0

    .line 40
    .line 41
    sget-object p2, Lzb/f;->Download:Lzb/f;

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    new-instance p0, Lai/n;

    .line 45
    .line 46
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_1
    sget-object p2, Lzb/f;->Renew:Lzb/f;

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    sget-object p2, Lzb/f;->Begin:Lzb/f;

    .line 54
    .line 55
    :goto_0
    new-instance v5, Ltb/c$a;

    .line 56
    .line 57
    invoke-direct {v5}, Ltb/c$a;-><init>()V

    .line 58
    .line 59
    .line 60
    sget-object v6, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 61
    .line 62
    invoke-virtual {v5, v6}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 63
    .line 64
    .line 65
    const-string v6, "subDownload"

    .line 66
    .line 67
    iput-object v6, v5, Ltb/c$a;->a:Ljava/lang/String;

    .line 68
    .line 69
    const-string v6, "Content-Type"

    .line 70
    .line 71
    const-string v7, "application/json"

    .line 72
    .line 73
    invoke-virtual {v5, v6, v7}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    iget-object v6, v5, Ltb/c$a;->j:Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 77
    .line 78
    const/16 v7, 0xfa0

    .line 79
    .line 80
    invoke-virtual {v6, v7}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->setConnectTimeout(I)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v6, v7}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->setReadTimeout(I)Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 84
    .line 85
    .line 86
    iput-boolean v4, v5, Ltb/c$a;->f:Z

    .line 87
    .line 88
    iput-boolean v4, v5, Ltb/c$a;->e:Z

    .line 89
    .line 90
    if-nez p2, :cond_3

    .line 91
    .line 92
    sget-object p2, Lzb/f;->Begin:Lzb/f;

    .line 93
    .line 94
    :cond_3
    const/4 v6, 0x0

    .line 95
    :try_start_0
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 96
    .line 97
    .line 98
    move-result-object v7

    .line 99
    invoke-virtual {v7}, Llb/b;->h()Llb/b$b;

    .line 100
    .line 101
    .line 102
    move-result-object v7

    .line 103
    iget-object v7, v7, Llb/b$b;->c:Lcom/apple/android/music/foothill/impl/a;

    .line 104
    .line 105
    sget-object v8, Lcom/apple/android/music/foothill/javanative/ADIInterface;->a:Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;

    .line 106
    .line 107
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 108
    .line 109
    .line 110
    sget-wide v8, Lcom/apple/android/music/foothill/javanative/ADIInterface;->f:J

    .line 111
    .line 112
    invoke-virtual {v7, v8, v9}, Lcom/apple/android/music/foothill/impl/a;->a(J)LS8/a;

    .line 113
    .line 114
    .line 115
    move-result-object v7
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 116
    goto :goto_1

    .line 117
    :catch_0
    move-object v7, v6

    .line 118
    :goto_1
    invoke-static {v7}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    if-eqz v7, :cond_6

    .line 122
    .line 123
    iget-object v7, v7, LS8/a;->a:[B

    .line 124
    .line 125
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 126
    .line 127
    .line 128
    move-result-object v8

    .line 129
    invoke-virtual {v8}, Llb/b;->h()Llb/b$b;

    .line 130
    .line 131
    .line 132
    move-result-object v8

    .line 133
    iget-object v8, v8, Llb/b$b;->b:Lcom/apple/android/music/foothill/impl/e;

    .line 134
    .line 135
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 136
    .line 137
    .line 138
    sget-object v9, Lzb/f$a;->a:[I

    .line 139
    .line 140
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 141
    .line 142
    .line 143
    move-result v10

    .line 144
    aget v9, v9, v10

    .line 145
    .line 146
    if-eq v9, v4, :cond_5

    .line 147
    .line 148
    if-eq v9, v3, :cond_5

    .line 149
    .line 150
    if-ne v9, v2, :cond_4

    .line 151
    .line 152
    sget-object v9, Lcom/apple/android/music/foothill/javanative/ADIInterface;->a:Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;

    .line 153
    .line 154
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 155
    .line 156
    .line 157
    sget-wide v9, Lcom/apple/android/music/foothill/javanative/ADIInterface;->c:J

    .line 158
    .line 159
    :goto_2
    long-to-int v9, v9

    .line 160
    goto :goto_3

    .line 161
    :cond_4
    new-instance p0, Lai/n;

    .line 162
    .line 163
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 164
    .line 165
    .line 166
    throw p0

    .line 167
    :cond_5
    sget-object v9, Lcom/apple/android/music/foothill/javanative/ADIInterface;->a:Lcom/apple/android/music/foothill/javanative/ADIInterface$Companion;

    .line 168
    .line 169
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 170
    .line 171
    .line 172
    sget-wide v9, Lcom/apple/android/music/foothill/javanative/ADIInterface;->d:J

    .line 173
    .line 174
    goto :goto_2

    .line 175
    :goto_3
    invoke-virtual {v8, v0, v1, v7, v9}, Lcom/apple/android/music/foothill/impl/e;->j(J[BI)[B

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    invoke-static {v0}, Lcom/apple/android/music/storeapi/bplist/e;->b([B)[B

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    invoke-static {v0}, LGj/w;->w([B)Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 188
    .line 189
    .line 190
    move-result v1

    .line 191
    if-nez v1, :cond_7

    .line 192
    .line 193
    :cond_6
    move-object v0, v6

    .line 194
    :cond_7
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 195
    .line 196
    .line 197
    move-result-object v1

    .line 198
    invoke-virtual {v1}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 199
    .line 200
    .line 201
    move-result-object v1

    .line 202
    invoke-virtual {v1}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    new-instance v7, Lkotlin/Pair;

    .line 207
    .line 208
    const-string v8, "guid"

    .line 209
    .line 210
    invoke-direct {v7, v8, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    const-string v1, ""

    .line 214
    .line 215
    if-nez v0, :cond_8

    .line 216
    .line 217
    move-object v0, v1

    .line 218
    :cond_8
    new-instance v8, Lkotlin/Pair;

    .line 219
    .line 220
    const-string v9, "sbsync"

    .line 221
    .line 222
    invoke-direct {v8, v9, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 226
    .line 227
    .line 228
    sget-object v0, Lzb/f$a;->a:[I

    .line 229
    .line 230
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 231
    .line 232
    .line 233
    move-result p2

    .line 234
    aget p2, v0, p2

    .line 235
    .line 236
    if-eq p2, v4, :cond_b

    .line 237
    .line 238
    if-eq p2, v3, :cond_a

    .line 239
    .line 240
    if-ne p2, v2, :cond_9

    .line 241
    .line 242
    const-string p2, "lease-renew"

    .line 243
    .line 244
    goto :goto_4

    .line 245
    :cond_9
    new-instance p0, Lai/n;

    .line 246
    .line 247
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 248
    .line 249
    .line 250
    throw p0

    .line 251
    :cond_a
    const-string p2, "lease-download"

    .line 252
    .line 253
    goto :goto_4

    .line 254
    :cond_b
    const-string p2, "lease-start"

    .line 255
    .line 256
    :goto_4
    new-instance v0, Lkotlin/Pair;

    .line 257
    .line 258
    invoke-direct {v0, p0, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 259
    .line 260
    .line 261
    if-eqz p1, :cond_d

    .line 262
    .line 263
    invoke-virtual {p1}, Ljava/lang/Long;->toString()Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object p0

    .line 267
    if-nez p0, :cond_c

    .line 268
    .line 269
    goto :goto_5

    .line 270
    :cond_c
    move-object v1, p0

    .line 271
    :cond_d
    :goto_5
    new-instance p0, Lkotlin/Pair;

    .line 272
    .line 273
    const-string p1, "salableAdamId"

    .line 274
    .line 275
    invoke-direct {p0, p1, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 276
    .line 277
    .line 278
    filled-new-array {v7, v8, v0, p0}, [Lkotlin/Pair;

    .line 279
    .line 280
    .line 281
    move-result-object p0

    .line 282
    invoke-static {p0}, Lbi/H;->t([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    .line 283
    .line 284
    .line 285
    move-result-object p0

    .line 286
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 287
    .line 288
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 289
    .line 290
    .line 291
    invoke-virtual {p0}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 292
    .line 293
    .line 294
    move-result-object p0

    .line 295
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 296
    .line 297
    .line 298
    move-result-object p0

    .line 299
    :cond_e
    :goto_6
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 300
    .line 301
    .line 302
    move-result p2

    .line 303
    if-eqz p2, :cond_10

    .line 304
    .line 305
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 306
    .line 307
    .line 308
    move-result-object p2

    .line 309
    check-cast p2, Ljava/util/Map$Entry;

    .line 310
    .line 311
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 312
    .line 313
    .line 314
    move-result-object v0

    .line 315
    instance-of v1, v0, Ljava/lang/String;

    .line 316
    .line 317
    if-eqz v1, :cond_f

    .line 318
    .line 319
    check-cast v0, Ljava/lang/String;

    .line 320
    .line 321
    goto :goto_7

    .line 322
    :cond_f
    move-object v0, v6

    .line 323
    :goto_7
    if-eqz v0, :cond_e

    .line 324
    .line 325
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 326
    .line 327
    .line 328
    move-result v0

    .line 329
    if-lez v0, :cond_e

    .line 330
    .line 331
    invoke-interface {p2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 332
    .line 333
    .line 334
    move-result-object v0

    .line 335
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 336
    .line 337
    .line 338
    move-result-object p2

    .line 339
    invoke-virtual {p1, v0, p2}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 340
    .line 341
    .line 342
    goto :goto_6

    .line 343
    :cond_10
    new-instance p0, Lcom/google/gson/Gson;

    .line 344
    .line 345
    invoke-direct {p0}, Lcom/google/gson/Gson;-><init>()V

    .line 346
    .line 347
    .line 348
    invoke-virtual {p0, p1}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object p0

    .line 352
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 353
    .line 354
    .line 355
    sget-object p1, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 356
    .line 357
    const-string p2, "getBytes(...)"

    .line 358
    .line 359
    invoke-static {p0, p1, p2, v5}, LG4/c;->d(Ljava/lang/String;Ljava/nio/charset/Charset;Ljava/lang/String;Ltb/c$a;)Ltb/b;

    .line 360
    .line 361
    .line 362
    move-result-object p0

    .line 363
    return-object p0

    .line 364
    :cond_11
    new-instance p0, Ljava/io/IOException;

    .line 365
    .line 366
    const-string p1, "Cannot retrieve active account"

    .line 367
    .line 368
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 369
    .line 370
    .line 371
    throw p0
.end method

.method public final importKeyBagIfPresent(Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;)V
    .locals 0

    .line 1
    const-string p0, "response"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->getKeyBag()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    invoke-static {p0, p1}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    array-length p1, p0

    .line 25
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1}, Llb/b;->h()Llb/b$b;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iget-object p1, p1, Llb/b$b;->b:Lcom/apple/android/music/foothill/impl/e;

    .line 34
    .line 35
    invoke-virtual {p1, p0}, Lcom/apple/android/music/foothill/impl/e;->d([B)V

    .line 36
    .line 37
    .line 38
    :cond_1
    :goto_0
    return-void
.end method
