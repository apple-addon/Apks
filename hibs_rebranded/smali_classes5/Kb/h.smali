.class public LKb/h;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Ljava/lang/String;

.field public b:Ljava/lang/String;

.field public c:LKb/e;


# direct methods
.method public constructor <init>([BB[Ljavax/security/auth/kerberos/KerberosKey;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LJb/b;
        }
    .end annotation

    .line 1
    const-class p2, Lorg/bouncycastle/asn1/DLSequence;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    array-length v0, p1

    .line 7
    if-lez v0, :cond_b

    .line 8
    .line 9
    :try_start_0
    new-instance v0, Lorg/bouncycastle/asn1/ASN1InputStream;

    .line 10
    .line 11
    new-instance v1, Ljava/io/ByteArrayInputStream;

    .line 12
    .line 13
    invoke-direct {v1, p1}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 14
    .line 15
    .line 16
    invoke-direct {v0, v1}, Lorg/bouncycastle/asn1/ASN1InputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_2

    .line 17
    .line 18
    .line 19
    :try_start_1
    invoke-static {p2, v0}, LJb/a;->c(Ljava/lang/Class;Lorg/bouncycastle/asn1/ASN1InputStream;)Lorg/bouncycastle/asn1/ASN1Primitive;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Lorg/bouncycastle/asn1/DLSequence;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    .line 25
    :try_start_2
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1}, Lorg/bouncycastle/asn1/ASN1Sequence;->getObjects()Ljava/util/Enumeration;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    :goto_0
    invoke-interface {p1}, Ljava/util/Enumeration;->hasMoreElements()Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_a

    .line 37
    .line 38
    const-class v0, Lorg/bouncycastle/asn1/ASN1TaggedObject;

    .line 39
    .line 40
    invoke-static {v0, p1}, LJb/a;->b(Ljava/lang/Class;Ljava/util/Enumeration;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Lorg/bouncycastle/asn1/ASN1TaggedObject;

    .line 45
    .line 46
    invoke-virtual {v0}, Lorg/bouncycastle/asn1/ASN1TaggedObject;->getTagNo()I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    const-class v2, Lorg/bouncycastle/asn1/ASN1Integer;

    .line 51
    .line 52
    if-eqz v1, :cond_8

    .line 53
    .line 54
    const-class v3, Lorg/bouncycastle/asn1/DERGeneralString;

    .line 55
    .line 56
    const/4 v4, 0x1

    .line 57
    if-eq v1, v4, :cond_7

    .line 58
    .line 59
    const/4 v5, 0x2

    .line 60
    const-class v6, Lorg/bouncycastle/asn1/DERTaggedObject;

    .line 61
    .line 62
    if-eq v1, v5, :cond_4

    .line 63
    .line 64
    const/4 v3, 0x3

    .line 65
    if-ne v1, v3, :cond_3

    .line 66
    .line 67
    invoke-static {p2, v0}, LJb/a;->d(Ljava/lang/Class;Lorg/bouncycastle/asn1/ASN1TaggedObject;)Lorg/bouncycastle/asn1/ASN1Primitive;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    check-cast v0, Lorg/bouncycastle/asn1/DLSequence;

    .line 72
    .line 73
    const/4 v1, 0x0

    .line 74
    invoke-static {v6, v0, v1}, LJb/a;->e(Ljava/lang/Class;Lorg/bouncycastle/asn1/DLSequence;I)Lorg/bouncycastle/asn1/ASN1Primitive;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    check-cast v3, Lorg/bouncycastle/asn1/ASN1TaggedObject;

    .line 79
    .line 80
    invoke-static {v2, v3}, LJb/a;->d(Ljava/lang/Class;Lorg/bouncycastle/asn1/ASN1TaggedObject;)Lorg/bouncycastle/asn1/ASN1Primitive;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    check-cast v2, Lorg/bouncycastle/asn1/ASN1Integer;

    .line 85
    .line 86
    invoke-static {v6, v0, v5}, LJb/a;->e(Ljava/lang/Class;Lorg/bouncycastle/asn1/DLSequence;I)Lorg/bouncycastle/asn1/ASN1Primitive;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    check-cast v0, Lorg/bouncycastle/asn1/ASN1TaggedObject;

    .line 91
    .line 92
    const-class v3, Lorg/bouncycastle/asn1/DEROctetString;

    .line 93
    .line 94
    invoke-static {v3, v0}, LJb/a;->d(Ljava/lang/Class;Lorg/bouncycastle/asn1/ASN1TaggedObject;)Lorg/bouncycastle/asn1/ASN1Primitive;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    check-cast v0, Lorg/bouncycastle/asn1/DEROctetString;

    .line 99
    .line 100
    invoke-virtual {v0}, Lorg/bouncycastle/asn1/ASN1OctetString;->getOctets()[B

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    if-nez p3, :cond_0

    .line 105
    .line 106
    :try_start_3
    new-instance p3, LKb/d;

    .line 107
    .line 108
    invoke-direct {p3}, LKb/d;-><init>()V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p3}, LKb/d;->b()[Ljavax/security/auth/kerberos/KerberosKey;

    .line 112
    .line 113
    .line 114
    move-result-object p3
    :try_end_3
    .catch Ljavax/security/auth/login/LoginException; {:try_start_3 .. :try_end_3} :catch_0

    .line 115
    goto :goto_1

    .line 116
    :catch_0
    move-exception p1

    .line 117
    new-instance p2, LJb/b;

    .line 118
    .line 119
    const-string p3, "Login failure"

    .line 120
    .line 121
    invoke-direct {p2, p3, p1}, LJb/b;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 122
    .line 123
    .line 124
    throw p2

    .line 125
    :cond_0
    :goto_1
    new-instance v3, Ljava/util/HashMap;

    .line 126
    .line 127
    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 128
    .line 129
    .line 130
    array-length v4, p3

    .line 131
    :goto_2
    if-ge v1, v4, :cond_1

    .line 132
    .line 133
    aget-object v5, p3, v1

    .line 134
    .line 135
    invoke-virtual {v5}, Ljavax/security/auth/kerberos/KerberosKey;->getKeyType()I

    .line 136
    .line 137
    .line 138
    move-result v6

    .line 139
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 140
    .line 141
    .line 142
    move-result-object v6

    .line 143
    invoke-interface {v3, v6, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    add-int/lit8 v1, v1, 0x1

    .line 147
    .line 148
    goto :goto_2

    .line 149
    :cond_1
    invoke-virtual {v2}, Lorg/bouncycastle/asn1/ASN1Integer;->getValue()Ljava/math/BigInteger;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    invoke-virtual {v1}, Ljava/math/BigInteger;->intValue()I

    .line 154
    .line 155
    .line 156
    move-result v1

    .line 157
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    invoke-interface {v3, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    check-cast v1, Ljavax/security/auth/kerberos/KerberosKey;

    .line 166
    .line 167
    invoke-interface {v3}, Ljava/util/Map;->isEmpty()Z

    .line 168
    .line 169
    .line 170
    move-result v4

    .line 171
    if-nez v4, :cond_2

    .line 172
    .line 173
    if-eqz v1, :cond_2

    .line 174
    .line 175
    :try_start_4
    invoke-virtual {v1}, Ljavax/security/auth/kerberos/KerberosKey;->getKeyType()I

    .line 176
    .line 177
    .line 178
    move-result v2

    .line 179
    invoke-static {v0, v1, v2}, LKb/e;->a([BLjava/security/Key;I)[B

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    new-instance v2, LKb/e;

    .line 184
    .line 185
    invoke-direct {v2, v0, v3}, LKb/e;-><init>([BLjava/util/Map;)V

    .line 186
    .line 187
    .line 188
    iput-object v2, p0, LKb/h;->c:LKb/e;
    :try_end_4
    .catch Ljava/security/GeneralSecurityException; {:try_start_4 .. :try_end_4} :catch_1

    .line 189
    .line 190
    goto/16 :goto_0

    .line 191
    .line 192
    :catch_1
    move-exception p1

    .line 193
    new-instance p2, LJb/b;

    .line 194
    .line 195
    new-instance p3, Ljava/lang/StringBuilder;

    .line 196
    .line 197
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 198
    .line 199
    .line 200
    const-string v0, "Decryption failed "

    .line 201
    .line 202
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 203
    .line 204
    .line 205
    invoke-virtual {v1}, Ljavax/security/auth/kerberos/KerberosKey;->getKeyType()I

    .line 206
    .line 207
    .line 208
    move-result v0

    .line 209
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 210
    .line 211
    .line 212
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object p3

    .line 216
    invoke-direct {p2, p3, p1}, LJb/b;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 217
    .line 218
    .line 219
    throw p2

    .line 220
    :cond_2
    new-instance p1, LJb/b;

    .line 221
    .line 222
    new-instance p2, Ljava/lang/StringBuilder;

    .line 223
    .line 224
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 225
    .line 226
    .line 227
    const-string p3, "Kerberos key not found for eType "

    .line 228
    .line 229
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 230
    .line 231
    .line 232
    invoke-virtual {v2}, Lorg/bouncycastle/asn1/ASN1Integer;->getValue()Ljava/math/BigInteger;

    .line 233
    .line 234
    .line 235
    move-result-object p3

    .line 236
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 237
    .line 238
    .line 239
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object p2

    .line 243
    invoke-direct {p1, p2}, LJb/b;-><init>(Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    throw p1

    .line 247
    :cond_3
    new-instance p1, LJb/b;

    .line 248
    .line 249
    new-instance p2, Ljava/lang/StringBuilder;

    .line 250
    .line 251
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 252
    .line 253
    .line 254
    const-string p3, "Unrecognized field "

    .line 255
    .line 256
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 257
    .line 258
    .line 259
    invoke-virtual {v0}, Lorg/bouncycastle/asn1/ASN1TaggedObject;->getTagNo()I

    .line 260
    .line 261
    .line 262
    move-result p3

    .line 263
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 264
    .line 265
    .line 266
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object p2

    .line 270
    invoke-direct {p1, p2}, LJb/b;-><init>(Ljava/lang/String;)V

    .line 271
    .line 272
    .line 273
    throw p1

    .line 274
    :cond_4
    invoke-static {p2, v0}, LJb/a;->d(Ljava/lang/Class;Lorg/bouncycastle/asn1/ASN1TaggedObject;)Lorg/bouncycastle/asn1/ASN1Primitive;

    .line 275
    .line 276
    .line 277
    move-result-object v0

    .line 278
    check-cast v0, Lorg/bouncycastle/asn1/DLSequence;

    .line 279
    .line 280
    invoke-static {v6, v0, v4}, LJb/a;->e(Ljava/lang/Class;Lorg/bouncycastle/asn1/DLSequence;I)Lorg/bouncycastle/asn1/ASN1Primitive;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    check-cast v0, Lorg/bouncycastle/asn1/ASN1TaggedObject;

    .line 285
    .line 286
    invoke-static {p2, v0}, LJb/a;->d(Ljava/lang/Class;Lorg/bouncycastle/asn1/ASN1TaggedObject;)Lorg/bouncycastle/asn1/ASN1Primitive;

    .line 287
    .line 288
    .line 289
    move-result-object v0

    .line 290
    check-cast v0, Lorg/bouncycastle/asn1/DLSequence;

    .line 291
    .line 292
    new-instance v1, Ljava/lang/StringBuilder;

    .line 293
    .line 294
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 295
    .line 296
    .line 297
    invoke-virtual {v0}, Lorg/bouncycastle/asn1/ASN1Sequence;->getObjects()Ljava/util/Enumeration;

    .line 298
    .line 299
    .line 300
    move-result-object v0

    .line 301
    :cond_5
    :goto_3
    invoke-interface {v0}, Ljava/util/Enumeration;->hasMoreElements()Z

    .line 302
    .line 303
    .line 304
    move-result v2

    .line 305
    if-eqz v2, :cond_6

    .line 306
    .line 307
    invoke-interface {v0}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    .line 308
    .line 309
    .line 310
    move-result-object v2

    .line 311
    invoke-static {v3, v2}, LJb/a;->a(Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;

    .line 312
    .line 313
    .line 314
    move-result-object v2

    .line 315
    check-cast v2, Lorg/bouncycastle/asn1/DERGeneralString;

    .line 316
    .line 317
    invoke-virtual {v2}, Lorg/bouncycastle/asn1/DERGeneralString;->getString()Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object v2

    .line 321
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 322
    .line 323
    .line 324
    invoke-interface {v0}, Ljava/util/Enumeration;->hasMoreElements()Z

    .line 325
    .line 326
    .line 327
    move-result v2

    .line 328
    if-eqz v2, :cond_5

    .line 329
    .line 330
    const/16 v2, 0x2f

    .line 331
    .line 332
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 333
    .line 334
    .line 335
    goto :goto_3

    .line 336
    :cond_6
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v0

    .line 340
    iput-object v0, p0, LKb/h;->a:Ljava/lang/String;

    .line 341
    .line 342
    goto/16 :goto_0

    .line 343
    .line 344
    :cond_7
    invoke-static {v3, v0}, LJb/a;->d(Ljava/lang/Class;Lorg/bouncycastle/asn1/ASN1TaggedObject;)Lorg/bouncycastle/asn1/ASN1Primitive;

    .line 345
    .line 346
    .line 347
    move-result-object v0

    .line 348
    check-cast v0, Lorg/bouncycastle/asn1/DERGeneralString;

    .line 349
    .line 350
    invoke-virtual {v0}, Lorg/bouncycastle/asn1/DERGeneralString;->getString()Ljava/lang/String;

    .line 351
    .line 352
    .line 353
    move-result-object v0

    .line 354
    iput-object v0, p0, LKb/h;->b:Ljava/lang/String;

    .line 355
    .line 356
    goto/16 :goto_0

    .line 357
    .line 358
    :cond_8
    invoke-static {v2, v0}, LJb/a;->d(Ljava/lang/Class;Lorg/bouncycastle/asn1/ASN1TaggedObject;)Lorg/bouncycastle/asn1/ASN1Primitive;

    .line 359
    .line 360
    .line 361
    move-result-object v0

    .line 362
    check-cast v0, Lorg/bouncycastle/asn1/ASN1Integer;

    .line 363
    .line 364
    invoke-virtual {v0}, Lorg/bouncycastle/asn1/ASN1Integer;->getValue()Ljava/math/BigInteger;

    .line 365
    .line 366
    .line 367
    move-result-object v1

    .line 368
    new-instance v2, Ljava/math/BigInteger;

    .line 369
    .line 370
    const-string v3, "5"

    .line 371
    .line 372
    invoke-direct {v2, v3}, Ljava/math/BigInteger;-><init>(Ljava/lang/String;)V

    .line 373
    .line 374
    .line 375
    invoke-virtual {v1, v2}, Ljava/math/BigInteger;->equals(Ljava/lang/Object;)Z

    .line 376
    .line 377
    .line 378
    move-result v1

    .line 379
    if-eqz v1, :cond_9

    .line 380
    .line 381
    goto/16 :goto_0

    .line 382
    .line 383
    :cond_9
    new-instance p1, LJb/b;

    .line 384
    .line 385
    new-instance p2, Ljava/lang/StringBuilder;

    .line 386
    .line 387
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 388
    .line 389
    .line 390
    const-string p3, "Invalid kerberos version "

    .line 391
    .line 392
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 393
    .line 394
    .line 395
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 396
    .line 397
    .line 398
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 399
    .line 400
    .line 401
    move-result-object p2

    .line 402
    invoke-direct {p1, p2}, LJb/b;-><init>(Ljava/lang/String;)V

    .line 403
    .line 404
    .line 405
    throw p1

    .line 406
    :cond_a
    return-void

    .line 407
    :catch_2
    move-exception p1

    .line 408
    goto :goto_5

    .line 409
    :catchall_0
    move-exception p1

    .line 410
    :try_start_5
    throw p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 411
    :catchall_1
    move-exception p2

    .line 412
    :try_start_6
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 413
    .line 414
    .line 415
    goto :goto_4

    .line 416
    :catchall_2
    move-exception p3

    .line 417
    :try_start_7
    invoke-virtual {p1, p3}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 418
    .line 419
    .line 420
    :goto_4
    throw p2
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_2

    .line 421
    :goto_5
    new-instance p2, LJb/b;

    .line 422
    .line 423
    const-string p3, "Malformed kerberos ticket"

    .line 424
    .line 425
    invoke-direct {p2, p3, p1}, LJb/b;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 426
    .line 427
    .line 428
    throw p2

    .line 429
    :cond_b
    new-instance p1, LJb/b;

    .line 430
    .line 431
    const-string p2, "Empty kerberos ticket"

    .line 432
    .line 433
    invoke-direct {p1, p2}, LJb/b;-><init>(Ljava/lang/String;)V

    .line 434
    .line 435
    .line 436
    throw p1
.end method


# virtual methods
.method public a()LKb/e;
    .locals 1

    .line 1
    iget-object v0, p0, LKb/h;->c:LKb/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LKb/h;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LKb/h;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LKb/h;->c:LKb/e;

    .line 2
    .line 3
    invoke-virtual {v0}, LKb/e;->g()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public e()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LKb/h;->c:LKb/e;

    .line 2
    .line 3
    invoke-virtual {v0}, LKb/e;->h()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
