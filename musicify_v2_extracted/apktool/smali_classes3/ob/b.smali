.class public final Lob/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/AutoCloseable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lob/b$a;,
        Lob/b$b;
    }
.end annotation


# instance fields
.field public final a:Lcom/apple/android/music/foothill/impl/b;

.field public final b:Lob/b$a;

.field public final c:Ljava/lang/String;

.field public d:Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIContextRef;

.field public e:Lob/b$b;

.field public volatile f:Ljava/lang/Exception;

.field public final g:LZj/c;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/foothill/impl/b;Lob/b$a;)V
    .locals 1

    .line 1
    const-string v0, "sessionType"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lob/b;->a:Lcom/apple/android/music/foothill/impl/b;

    .line 10
    .line 11
    iput-object p2, p0, Lob/b;->b:Lob/b$a;

    .line 12
    .line 13
    const-class p1, Lob/b;

    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Lob/b;->c:Ljava/lang/String;

    .line 20
    .line 21
    sget-object p1, Lob/b$b;->Invalid:Lob/b$b;

    .line 22
    .line 23
    iput-object p1, p0, Lob/b;->e:Lob/b$b;

    .line 24
    .line 25
    invoke-static {}, LZj/d;->a()LZj/c;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iput-object p1, p0, Lob/b;->g:LZj/c;

    .line 30
    .line 31
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 32
    .line 33
    sget-object p1, LXj/b;->b:LXj/b;

    .line 34
    .line 35
    invoke-static {p1}, LNj/H;->a(Lei/e;)LUj/d;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    new-instance p2, Lob/a;

    .line 40
    .line 41
    const/4 v0, 0x0

    .line 42
    invoke-direct {p2, p0, v0}, Lob/a;-><init>(Lob/b;Lkotlin/coroutines/Continuation;)V

    .line 43
    .line 44
    .line 45
    const/4 p0, 0x3

    .line 46
    invoke-static {p1, v0, v0, p2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 47
    .line 48
    .line 49
    return-void
.end method


# virtual methods
.method public final a(Lob/b$a;Lgi/c;)Ljava/lang/Object;
    .locals 13

    .line 1
    instance-of v0, p2, Lob/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lob/c;

    .line 7
    .line 8
    iget v1, v0, Lob/c;->e:I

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
    iput v1, v0, Lob/c;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lob/c;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lob/c;-><init>(Lob/b;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lob/c;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lob/c;->e:I

    .line 30
    .line 31
    const-string v3, "session"

    .line 32
    .line 33
    const/4 v4, 0x1

    .line 34
    const-string v5, "getBytes(...)"

    .line 35
    .line 36
    const/4 v6, 0x2

    .line 37
    if-eqz v2, :cond_3

    .line 38
    .line 39
    if-eq v2, v4, :cond_2

    .line 40
    .line 41
    if-ne v2, v6, :cond_1

    .line 42
    .line 43
    iget-object p0, v0, Lob/c;->b:Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIContextRef;

    .line 44
    .line 45
    iget-object p1, v0, Lob/c;->a:Lob/b;

    .line 46
    .line 47
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 48
    .line 49
    .line 50
    move-object v8, p0

    .line 51
    move-object p0, p1

    .line 52
    goto/16 :goto_6

    .line 53
    .line 54
    :catch_0
    move-exception v0

    .line 55
    move-object p0, v0

    .line 56
    move-object v4, p0

    .line 57
    move-object p0, p1

    .line 58
    goto/16 :goto_7

    .line 59
    .line 60
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 61
    .line 62
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 63
    .line 64
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw p0

    .line 68
    :cond_2
    iget-object p0, v0, Lob/c;->b:Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIContextRef;

    .line 69
    .line 70
    iget-object p1, v0, Lob/c;->a:Lob/b;

    .line 71
    .line 72
    :try_start_1
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 73
    .line 74
    .line 75
    move-object v8, p0

    .line 76
    move-object p0, p1

    .line 77
    goto/16 :goto_4

    .line 78
    .line 79
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    :try_start_2
    invoke-virtual {p0}, Lob/b;->close()V

    .line 86
    .line 87
    .line 88
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 89
    .line 90
    :catch_1
    :try_start_3
    new-instance p2, Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIAttrRef;

    .line 91
    .line 92
    invoke-direct {p2}, Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIAttrRef;-><init>()V

    .line 93
    .line 94
    .line 95
    new-instance v2, Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIContextRef;

    .line 96
    .line 97
    invoke-direct {v2}, Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIContextRef;-><init>()V

    .line 98
    .line 99
    .line 100
    iput-object v2, p0, Lob/b;->d:Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIContextRef;

    .line 101
    .line 102
    sget-object v7, Lob/b$a;->Full:Lob/b$a;

    .line 103
    .line 104
    if-ne p1, v7, :cond_4

    .line 105
    .line 106
    iget-object v8, p0, Lob/b;->a:Lcom/apple/android/music/foothill/impl/b;

    .line 107
    .line 108
    new-instance v9, Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers;

    .line 109
    .line 110
    invoke-direct {v9}, Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers;-><init>()V

    .line 111
    .line 112
    .line 113
    new-instance v10, Lcom/apple/android/music/foothill/impl/FPDIImpl$FPDIPlatformInit$1;

    .line 114
    .line 115
    invoke-direct {v10, v8}, Lcom/apple/android/music/foothill/impl/FPDIImpl$FPDIPlatformInit$1;-><init>(Lcom/apple/android/music/foothill/impl/b;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v9, v10}, Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers;->getPlatformID(Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers$PlatformIDCallback;)V

    .line 119
    .line 120
    .line 121
    new-instance v10, Lcom/apple/android/music/foothill/impl/FPDIImpl$FPDIPlatformInit$2;

    .line 122
    .line 123
    invoke-direct {v10, v8}, Lcom/apple/android/music/foothill/impl/FPDIImpl$FPDIPlatformInit$2;-><init>(Lcom/apple/android/music/foothill/impl/b;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v9, v10}, Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers;->getDRMLicenseChallenge(Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers$DRMLicenseChallengeCallback;)V

    .line 127
    .line 128
    .line 129
    sget-object v8, Lcom/apple/android/music/foothill/javanative/FPDIInterface;->a:Lcom/apple/android/music/foothill/javanative/FPDIInterface$Companion;

    .line 130
    .line 131
    invoke-virtual {v8, v9}, Lcom/apple/android/music/foothill/javanative/FPDIInterface$Companion;->FPDIPlatformInit(Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers;)I

    .line 132
    .line 133
    .line 134
    move-result v8

    .line 135
    invoke-static {v8}, LH1/a;->n(I)V

    .line 136
    .line 137
    .line 138
    goto :goto_2

    .line 139
    :goto_1
    move-object v4, p1

    .line 140
    goto/16 :goto_7

    .line 141
    .line 142
    :catch_2
    move-exception v0

    .line 143
    move-object p1, v0

    .line 144
    goto :goto_1

    .line 145
    :cond_4
    :goto_2
    sget-object v8, Lcom/apple/android/music/foothill/javanative/FPDIInterface;->a:Lcom/apple/android/music/foothill/javanative/FPDIInterface$Companion;

    .line 146
    .line 147
    invoke-virtual {v8, p2}, Lcom/apple/android/music/foothill/javanative/FPDIInterface$Companion;->FPDIAttrInit(Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIAttrRef;)I

    .line 148
    .line 149
    .line 150
    move-result v9

    .line 151
    invoke-static {v9}, LH1/a;->n(I)V

    .line 152
    .line 153
    .line 154
    sget-object v9, LS8/d;->Low:LS8/d;

    .line 155
    .line 156
    const-string v10, "privacyLevel"

    .line 157
    .line 158
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v9}, LS8/d;->a()I

    .line 162
    .line 163
    .line 164
    move-result v9

    .line 165
    invoke-virtual {v8, p2, v9}, Lcom/apple/android/music/foothill/javanative/FPDIInterface$Companion;->FPDIAttrSetPrivacyLevel(Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIAttrRef;I)I

    .line 166
    .line 167
    .line 168
    move-result v9

    .line 169
    invoke-static {v9}, LH1/a;->n(I)V

    .line 170
    .line 171
    .line 172
    if-ne p1, v7, :cond_5

    .line 173
    .line 174
    sget-object v7, LS8/b;->Full:LS8/b;

    .line 175
    .line 176
    goto :goto_3

    .line 177
    :cond_5
    sget-object v7, LS8/b;->Basic:LS8/b;

    .line 178
    .line 179
    :goto_3
    const-string v9, "attestationMode"

    .line 180
    .line 181
    invoke-static {v7, v9}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v7}, LS8/b;->a()I

    .line 185
    .line 186
    .line 187
    move-result v7

    .line 188
    invoke-virtual {v8, p2, v7}, Lcom/apple/android/music/foothill/javanative/FPDIInterface$Companion;->FPDIAttrSetAttestationMode(Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIAttrRef;I)I

    .line 189
    .line 190
    .line 191
    move-result v7

    .line 192
    invoke-static {v7}, LH1/a;->n(I)V

    .line 193
    .line 194
    .line 195
    sget-object v7, Lob/b$a;->Basic_Prime:Lob/b$a;

    .line 196
    .line 197
    if-ne p1, v7, :cond_6

    .line 198
    .line 199
    sget-object p1, LS8/c;->Twenty:LS8/c;

    .line 200
    .line 201
    const-string v7, "primeMode"

    .line 202
    .line 203
    invoke-static {p1, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {p1}, LS8/c;->a()I

    .line 207
    .line 208
    .line 209
    move-result p1

    .line 210
    invoke-virtual {v8, p2, p1}, Lcom/apple/android/music/foothill/javanative/FPDIInterface$Companion;->FPDIAttrSetPrimeMode(Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIAttrRef;I)I

    .line 211
    .line 212
    .line 213
    move-result p1

    .line 214
    invoke-static {p1}, LH1/a;->n(I)V

    .line 215
    .line 216
    .line 217
    :cond_6
    new-instance p1, Lorg/bytedeco/javacpp/BytePointer;

    .line 218
    .line 219
    invoke-direct {p1}, Lorg/bytedeco/javacpp/BytePointer;-><init>()V

    .line 220
    .line 221
    .line 222
    new-instance v7, Lorg/bytedeco/javacpp/IntPointer;

    .line 223
    .line 224
    filled-new-array {v4}, [I

    .line 225
    .line 226
    .line 227
    move-result-object v9

    .line 228
    invoke-direct {v7, v9}, Lorg/bytedeco/javacpp/IntPointer;-><init>([I)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v8, v2, p2, p1, v7}, Lcom/apple/android/music/foothill/javanative/FPDIInterface$Companion;->FPDICreate(Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIContextRef;Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIAttrRef;Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;)I

    .line 232
    .line 233
    .line 234
    move-result v9

    .line 235
    invoke-static {v9}, LH1/a;->n(I)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {v7}, Lorg/bytedeco/javacpp/IntPointer;->get()I

    .line 239
    .line 240
    .line 241
    move-result v7

    .line 242
    int-to-long v9, v7

    .line 243
    invoke-static {p1, v9, v10}, LPb/e;->f(Lorg/bytedeco/javacpp/BytePointer;J)[B

    .line 244
    .line 245
    .line 246
    move-result-object v7

    .line 247
    invoke-virtual {v8, p1}, Lcom/apple/android/music/foothill/javanative/FPDIInterface$Companion;->FPDIDataDestroy(Lorg/bytedeco/javacpp/BytePointer;)I

    .line 248
    .line 249
    .line 250
    invoke-virtual {v8, p2}, Lcom/apple/android/music/foothill/javanative/FPDIInterface$Companion;->FPDIAttrDestroy(Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIAttrRef;)I

    .line 251
    .line 252
    .line 253
    move-result p1

    .line 254
    invoke-static {p1}, LH1/a;->n(I)V

    .line 255
    .line 256
    .line 257
    sget-object p1, Lcom/apple/android/music/storeapi/modelprivate/PrivateStoreApi;->Companion:Lcom/apple/android/music/storeapi/modelprivate/PrivateStoreApi$Companion;

    .line 258
    .line 259
    iput-object p0, v0, Lob/c;->a:Lob/b;

    .line 260
    .line 261
    iput-object v2, v0, Lob/c;->b:Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIContextRef;

    .line 262
    .line 263
    iput v4, v0, Lob/c;->e:I

    .line 264
    .line 265
    invoke-static {v7, v0}, LHb/k;->a([BLgi/c;)Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object p2

    .line 269
    if-ne p2, v1, :cond_7

    .line 270
    .line 271
    goto :goto_5

    .line 272
    :cond_7
    move-object v8, v2

    .line 273
    :goto_4
    check-cast p2, Lcom/apple/android/music/storeapi/model/responses/private/FpdiInitStatus;

    .line 274
    .line 275
    invoke-virtual {p2}, Lcom/apple/android/music/storeapi/model/responses/private/FpdiInitStatus;->getData()Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object p1

    .line 279
    sget-object p2, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 280
    .line 281
    invoke-virtual {p1, p2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 282
    .line 283
    .line 284
    move-result-object p1

    .line 285
    invoke-static {p1, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 286
    .line 287
    .line 288
    invoke-static {p1}, Lcom/apple/android/music/storeapi/bplist/e;->a([B)[B

    .line 289
    .line 290
    .line 291
    move-result-object v9

    .line 292
    iget-object p1, p0, Lob/b;->a:Lcom/apple/android/music/foothill/impl/b;

    .line 293
    .line 294
    invoke-static {v9}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 295
    .line 296
    .line 297
    invoke-static {v8, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 298
    .line 299
    .line 300
    new-instance v11, Lorg/bytedeco/javacpp/BytePointer;

    .line 301
    .line 302
    invoke-direct {v11}, Lorg/bytedeco/javacpp/BytePointer;-><init>()V

    .line 303
    .line 304
    .line 305
    new-instance v12, Lorg/bytedeco/javacpp/IntPointer;

    .line 306
    .line 307
    const/4 p1, 0x0

    .line 308
    filled-new-array {p1}, [I

    .line 309
    .line 310
    .line 311
    move-result-object p1

    .line 312
    invoke-direct {v12, p1}, Lorg/bytedeco/javacpp/IntPointer;-><init>([I)V

    .line 313
    .line 314
    .line 315
    sget-object v7, Lcom/apple/android/music/foothill/javanative/FPDIInterface;->a:Lcom/apple/android/music/foothill/javanative/FPDIInterface$Companion;

    .line 316
    .line 317
    array-length v10, v9

    .line 318
    invoke-virtual/range {v7 .. v12}, Lcom/apple/android/music/foothill/javanative/FPDIInterface$Companion;->FPDIInit(Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIContextRef;[BILorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;)I

    .line 319
    .line 320
    .line 321
    move-result p1

    .line 322
    invoke-static {p1}, LH1/a;->n(I)V

    .line 323
    .line 324
    .line 325
    invoke-virtual {v12}, Lorg/bytedeco/javacpp/IntPointer;->get()I

    .line 326
    .line 327
    .line 328
    move-result p1

    .line 329
    int-to-long p1, p1

    .line 330
    invoke-static {v11, p1, p2}, LPb/e;->f(Lorg/bytedeco/javacpp/BytePointer;J)[B

    .line 331
    .line 332
    .line 333
    move-result-object p1

    .line 334
    invoke-virtual {v7, v11}, Lcom/apple/android/music/foothill/javanative/FPDIInterface$Companion;->FPDIDataDestroy(Lorg/bytedeco/javacpp/BytePointer;)I

    .line 335
    .line 336
    .line 337
    sget-object p2, Lcom/apple/android/music/storeapi/modelprivate/PrivateStoreApi;->Companion:Lcom/apple/android/music/storeapi/modelprivate/PrivateStoreApi$Companion;

    .line 338
    .line 339
    iput-object p0, v0, Lob/c;->a:Lob/b;

    .line 340
    .line 341
    iput-object v8, v0, Lob/c;->b:Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIContextRef;

    .line 342
    .line 343
    iput v6, v0, Lob/c;->e:I

    .line 344
    .line 345
    invoke-static {p1, v0}, LHb/m;->a([BLgi/c;)Ljava/lang/Object;

    .line 346
    .line 347
    .line 348
    move-result-object p2

    .line 349
    if-ne p2, v1, :cond_8

    .line 350
    .line 351
    :goto_5
    return-object v1

    .line 352
    :cond_8
    :goto_6
    check-cast p2, Lcom/apple/android/music/storeapi/model/responses/private/FpdiSetupStatus;

    .line 353
    .line 354
    invoke-virtual {p2}, Lcom/apple/android/music/storeapi/model/responses/private/FpdiSetupStatus;->getData()Ljava/lang/String;

    .line 355
    .line 356
    .line 357
    move-result-object p1

    .line 358
    sget-object p2, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 359
    .line 360
    invoke-virtual {p1, p2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 361
    .line 362
    .line 363
    move-result-object p1

    .line 364
    invoke-static {p1, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 365
    .line 366
    .line 367
    invoke-static {p1}, Lcom/apple/android/music/storeapi/bplist/e;->a([B)[B

    .line 368
    .line 369
    .line 370
    move-result-object p1

    .line 371
    iget-object p2, p0, Lob/b;->a:Lcom/apple/android/music/foothill/impl/b;

    .line 372
    .line 373
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 374
    .line 375
    .line 376
    invoke-static {v8, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 377
    .line 378
    .line 379
    sget-object p2, Lcom/apple/android/music/foothill/javanative/FPDIInterface;->a:Lcom/apple/android/music/foothill/javanative/FPDIInterface$Companion;

    .line 380
    .line 381
    array-length v0, p1

    .line 382
    invoke-virtual {p2, v8, p1, v0}, Lcom/apple/android/music/foothill/javanative/FPDIInterface$Companion;->FPDISetup(Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIContextRef;[BI)I

    .line 383
    .line 384
    .line 385
    move-result p1

    .line 386
    invoke-static {p1}, LH1/a;->n(I)V

    .line 387
    .line 388
    .line 389
    sget-object p1, Lob/b$b;->Established:Lob/b$b;

    .line 390
    .line 391
    iput-object p1, p0, Lob/b;->e:Lob/b$b;

    .line 392
    .line 393
    const/4 p1, 0x0

    .line 394
    iput-object p1, p0, Lob/b;->f:Ljava/lang/Exception;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    .line 395
    .line 396
    goto :goto_8

    .line 397
    :goto_7
    iget-object p1, p0, Lob/b;->c:Ljava/lang/String;

    .line 398
    .line 399
    iput-object v4, p0, Lob/b;->f:Ljava/lang/Exception;

    .line 400
    .line 401
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 402
    .line 403
    .line 404
    move-result-object p1

    .line 405
    new-instance v0, LR8/b;

    .line 406
    .line 407
    sget-object v1, LR8/a;->Failed:LR8/a;

    .line 408
    .line 409
    const-string v2, "Failed to establish the FPDI session!"

    .line 410
    .line 411
    const/4 v3, 0x0

    .line 412
    const/4 v5, 0x4

    .line 413
    invoke-direct/range {v0 .. v5}, LR8/b;-><init>(LR8/a;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Exception;I)V

    .line 414
    .line 415
    .line 416
    invoke-virtual {p1, v0}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->recordException(Ljava/lang/Throwable;)V

    .line 417
    .line 418
    .line 419
    invoke-virtual {p0}, Lob/b;->close()V

    .line 420
    .line 421
    .line 422
    :goto_8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 423
    .line 424
    return-object p0
.end method

.method public final b([BLgi/c;)Ljava/io/Serializable;
    .locals 6

    .line 1
    instance-of v0, p2, Lob/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lob/d;

    .line 7
    .line 8
    iget v1, v0, Lob/d;->f:I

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
    iput v1, v0, Lob/d;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lob/d;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lob/d;-><init>(Lob/b;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lob/d;->d:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lob/d;->f:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    const/4 v5, 0x0

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    if-eq v2, v4, :cond_2

    .line 37
    .line 38
    if-ne v2, v3, :cond_1

    .line 39
    .line 40
    iget-object p0, v0, Lob/d;->c:LZj/a;

    .line 41
    .line 42
    iget-object p1, v0, Lob/d;->b:[B

    .line 43
    .line 44
    iget-object v0, v0, Lob/d;->a:Lob/b;

    .line 45
    .line 46
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    .line 48
    .line 49
    goto :goto_3

    .line 50
    :catchall_0
    move-exception p1

    .line 51
    goto/16 :goto_8

    .line 52
    .line 53
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 54
    .line 55
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 56
    .line 57
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw p0

    .line 61
    :cond_2
    iget-object p0, v0, Lob/d;->c:LZj/a;

    .line 62
    .line 63
    iget-object p1, v0, Lob/d;->b:[B

    .line 64
    .line 65
    iget-object v2, v0, Lob/d;->a:Lob/b;

    .line 66
    .line 67
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    move-object p2, p0

    .line 71
    move-object p0, v2

    .line 72
    goto :goto_1

    .line 73
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    iput-object p0, v0, Lob/d;->a:Lob/b;

    .line 77
    .line 78
    iput-object p1, v0, Lob/d;->b:[B

    .line 79
    .line 80
    iget-object p2, p0, Lob/b;->g:LZj/c;

    .line 81
    .line 82
    iput-object p2, v0, Lob/d;->c:LZj/a;

    .line 83
    .line 84
    iput v4, v0, Lob/d;->f:I

    .line 85
    .line 86
    invoke-virtual {p2, v0}, LZj/c;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    if-ne v2, v1, :cond_4

    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_4
    :goto_1
    :try_start_1
    iget-object v2, p0, Lob/b;->e:Lob/b$b;

    .line 94
    .line 95
    sget-object v4, Lob/b$b;->Established:Lob/b$b;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    .line 96
    .line 97
    if-ne v2, v4, :cond_5

    .line 98
    .line 99
    goto :goto_4

    .line 100
    :cond_5
    :try_start_2
    iget-object v2, p0, Lob/b;->b:Lob/b$a;

    .line 101
    .line 102
    iput-object p0, v0, Lob/d;->a:Lob/b;

    .line 103
    .line 104
    iput-object p1, v0, Lob/d;->b:[B

    .line 105
    .line 106
    iput-object p2, v0, Lob/d;->c:LZj/a;

    .line 107
    .line 108
    iput v3, v0, Lob/d;->f:I

    .line 109
    .line 110
    invoke-virtual {p0, v2, v0}, Lob/b;->a(Lob/b$a;Lgi/c;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 114
    if-ne v0, v1, :cond_6

    .line 115
    .line 116
    :goto_2
    return-object v1

    .line 117
    :cond_6
    move-object v0, p0

    .line 118
    move-object p0, p2

    .line 119
    :goto_3
    move-object p2, p0

    .line 120
    move-object p0, v0

    .line 121
    :goto_4
    :try_start_3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 122
    .line 123
    .line 124
    array-length v0, p1

    .line 125
    iget-object v0, p0, Lob/b;->b:Lob/b$a;

    .line 126
    .line 127
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 128
    .line 129
    .line 130
    :try_start_4
    iget-object v0, p0, Lob/b;->d:Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIContextRef;

    .line 131
    .line 132
    if-eqz v0, :cond_7

    .line 133
    .line 134
    iget-object p0, p0, Lob/b;->a:Lcom/apple/android/music/foothill/impl/b;

    .line 135
    .line 136
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/foothill/impl/b;->a(Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIContextRef;[B)[B

    .line 137
    .line 138
    .line 139
    move-result-object p0
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 140
    goto :goto_5

    .line 141
    :catch_0
    :cond_7
    move-object p0, v5

    .line 142
    :goto_5
    invoke-interface {p2, v5}, LZj/a;->b(Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    return-object p0

    .line 146
    :goto_6
    move-object p1, p0

    .line 147
    goto :goto_7

    .line 148
    :catchall_1
    move-exception p0

    .line 149
    goto :goto_6

    .line 150
    :goto_7
    move-object p0, p2

    .line 151
    goto :goto_8

    .line 152
    :catchall_2
    move-exception p1

    .line 153
    goto :goto_7

    .line 154
    :catchall_3
    move-exception p0

    .line 155
    goto :goto_6

    .line 156
    :goto_8
    invoke-interface {p0, v5}, LZj/a;->b(Ljava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    throw p1
.end method

.method public final close()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, Lob/b;->d:Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIContextRef;

    .line 3
    .line 4
    if-eqz v1, :cond_0

    .line 5
    .line 6
    sget-object v2, Lcom/apple/android/music/foothill/javanative/FPDIInterface;->a:Lcom/apple/android/music/foothill/javanative/FPDIInterface$Companion;

    .line 7
    .line 8
    invoke-virtual {v2, v1}, Lcom/apple/android/music/foothill/javanative/FPDIInterface$Companion;->FPDIDestroy(Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIContextRef;)I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    invoke-static {v1}, LH1/a;->n(I)V
    :try_end_0
    .catch LR8/b; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    .line 14
    .line 15
    :cond_0
    iput-object v0, p0, Lob/b;->d:Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIContextRef;

    .line 16
    .line 17
    sget-object v0, Lob/b$b;->Invalid:Lob/b$b;

    .line 18
    .line 19
    iput-object v0, p0, Lob/b;->e:Lob/b$b;

    .line 20
    .line 21
    return-void

    .line 22
    :catchall_0
    move-exception v1

    .line 23
    goto :goto_0

    .line 24
    :catch_0
    move-exception v1

    .line 25
    :try_start_1
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    iget-object v2, v1, LR8/b;->a:LR8/a;

    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {v2, v1}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->recordException(Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 38
    .line 39
    .line 40
    iput-object v0, p0, Lob/b;->d:Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIContextRef;

    .line 41
    .line 42
    sget-object v0, Lob/b$b;->Invalid:Lob/b$b;

    .line 43
    .line 44
    iput-object v0, p0, Lob/b;->e:Lob/b$b;

    .line 45
    .line 46
    return-void

    .line 47
    :goto_0
    iput-object v0, p0, Lob/b;->d:Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIContextRef;

    .line 48
    .line 49
    sget-object v0, Lob/b$b;->Invalid:Lob/b$b;

    .line 50
    .line 51
    iput-object v0, p0, Lob/b;->e:Lob/b$b;

    .line 52
    .line 53
    throw v1
.end method
