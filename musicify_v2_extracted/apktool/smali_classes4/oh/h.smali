.class public final enum Loh/h;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Loh/h;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Loh/h;

.field public static final enum ES256:Loh/h;

.field public static final enum ES384:Loh/h;

.field public static final enum ES512:Loh/h;

.field public static final enum HS256:Loh/h;

.field public static final enum HS384:Loh/h;

.field public static final enum HS512:Loh/h;

.field public static final enum NONE:Loh/h;

.field private static final PREFERRED_EC_ALGS:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Loh/h;",
            ">;"
        }
    .end annotation
.end field

.field private static final PREFERRED_HMAC_ALGS:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Loh/h;",
            ">;"
        }
    .end annotation
.end field

.field public static final enum PS256:Loh/h;

.field public static final enum PS384:Loh/h;

.field public static final enum PS512:Loh/h;

.field public static final enum RS256:Loh/h;

.field public static final enum RS384:Loh/h;

.field public static final enum RS512:Loh/h;


# instance fields
.field private final description:Ljava/lang/String;

.field private final digestLength:I

.field private final familyName:Ljava/lang/String;

.field private final jcaName:Ljava/lang/String;

.field private final jdkStandard:Z

.field private final minKeyLength:I

.field private final pkcs12Name:Ljava/lang/String;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field private final value:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 23

    .line 1
    new-instance v0, Loh/h;

    .line 2
    .line 3
    const-string v1, "NONE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const-string v3, "none"

    .line 7
    .line 8
    const-string v4, "No digital signature or MAC performed"

    .line 9
    .line 10
    const-string v5, "None"

    .line 11
    .line 12
    const/4 v6, 0x0

    .line 13
    const/4 v7, 0x0

    .line 14
    const/4 v8, 0x0

    .line 15
    const/4 v9, 0x0

    .line 16
    move-object v10, v6

    .line 17
    invoke-direct/range {v0 .. v10}, Loh/h;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZIILjava/lang/String;)V

    .line 18
    .line 19
    .line 20
    sput-object v0, Loh/h;->NONE:Loh/h;

    .line 21
    .line 22
    new-instance v1, Loh/h;

    .line 23
    .line 24
    const/16 v10, 0x100

    .line 25
    .line 26
    const-string v11, "1.2.840.113549.2.9"

    .line 27
    .line 28
    const-string v2, "HS256"

    .line 29
    .line 30
    const/4 v3, 0x1

    .line 31
    const-string v4, "HS256"

    .line 32
    .line 33
    const-string v5, "HMAC using SHA-256"

    .line 34
    .line 35
    const-string v6, "HMAC"

    .line 36
    .line 37
    const-string v7, "HmacSHA256"

    .line 38
    .line 39
    const/4 v8, 0x1

    .line 40
    const/16 v9, 0x100

    .line 41
    .line 42
    invoke-direct/range {v1 .. v11}, Loh/h;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZIILjava/lang/String;)V

    .line 43
    .line 44
    .line 45
    sput-object v1, Loh/h;->HS256:Loh/h;

    .line 46
    .line 47
    new-instance v2, Loh/h;

    .line 48
    .line 49
    const/16 v11, 0x180

    .line 50
    .line 51
    const-string v12, "1.2.840.113549.2.10"

    .line 52
    .line 53
    const-string v3, "HS384"

    .line 54
    .line 55
    const/4 v4, 0x2

    .line 56
    const-string v5, "HS384"

    .line 57
    .line 58
    const-string v6, "HMAC using SHA-384"

    .line 59
    .line 60
    const-string v7, "HMAC"

    .line 61
    .line 62
    const-string v8, "HmacSHA384"

    .line 63
    .line 64
    const/4 v9, 0x1

    .line 65
    const/16 v10, 0x180

    .line 66
    .line 67
    invoke-direct/range {v2 .. v12}, Loh/h;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZIILjava/lang/String;)V

    .line 68
    .line 69
    .line 70
    sput-object v2, Loh/h;->HS384:Loh/h;

    .line 71
    .line 72
    new-instance v3, Loh/h;

    .line 73
    .line 74
    const/16 v12, 0x200

    .line 75
    .line 76
    const-string v13, "1.2.840.113549.2.11"

    .line 77
    .line 78
    const-string v4, "HS512"

    .line 79
    .line 80
    const/4 v5, 0x3

    .line 81
    const-string v6, "HS512"

    .line 82
    .line 83
    const-string v7, "HMAC using SHA-512"

    .line 84
    .line 85
    const-string v8, "HMAC"

    .line 86
    .line 87
    const-string v9, "HmacSHA512"

    .line 88
    .line 89
    const/4 v10, 0x1

    .line 90
    const/16 v11, 0x200

    .line 91
    .line 92
    invoke-direct/range {v3 .. v13}, Loh/h;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZIILjava/lang/String;)V

    .line 93
    .line 94
    .line 95
    sput-object v3, Loh/h;->HS512:Loh/h;

    .line 96
    .line 97
    new-instance v4, Loh/h;

    .line 98
    .line 99
    const-string v5, "RS256"

    .line 100
    .line 101
    const/4 v6, 0x4

    .line 102
    const-string v7, "RS256"

    .line 103
    .line 104
    const-string v8, "RSASSA-PKCS-v1_5 using SHA-256"

    .line 105
    .line 106
    const-string v9, "RSA"

    .line 107
    .line 108
    const-string v10, "SHA256withRSA"

    .line 109
    .line 110
    const/4 v11, 0x1

    .line 111
    const/16 v12, 0x100

    .line 112
    .line 113
    const/16 v13, 0x800

    .line 114
    .line 115
    move-object v14, v10

    .line 116
    invoke-direct/range {v4 .. v14}, Loh/h;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZIILjava/lang/String;)V

    .line 117
    .line 118
    .line 119
    sput-object v4, Loh/h;->RS256:Loh/h;

    .line 120
    .line 121
    new-instance v5, Loh/h;

    .line 122
    .line 123
    const-string v6, "RS384"

    .line 124
    .line 125
    const/4 v7, 0x5

    .line 126
    const-string v8, "RS384"

    .line 127
    .line 128
    const-string v9, "RSASSA-PKCS-v1_5 using SHA-384"

    .line 129
    .line 130
    const-string v10, "RSA"

    .line 131
    .line 132
    const-string v11, "SHA384withRSA"

    .line 133
    .line 134
    const/4 v12, 0x1

    .line 135
    const/16 v13, 0x180

    .line 136
    .line 137
    const/16 v14, 0x800

    .line 138
    .line 139
    move-object v15, v11

    .line 140
    invoke-direct/range {v5 .. v15}, Loh/h;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZIILjava/lang/String;)V

    .line 141
    .line 142
    .line 143
    sput-object v5, Loh/h;->RS384:Loh/h;

    .line 144
    .line 145
    new-instance v6, Loh/h;

    .line 146
    .line 147
    const-string v7, "RS512"

    .line 148
    .line 149
    const/4 v8, 0x6

    .line 150
    const-string v9, "RS512"

    .line 151
    .line 152
    const-string v10, "RSASSA-PKCS-v1_5 using SHA-512"

    .line 153
    .line 154
    const-string v11, "RSA"

    .line 155
    .line 156
    const-string v12, "SHA512withRSA"

    .line 157
    .line 158
    const/4 v13, 0x1

    .line 159
    const/16 v14, 0x200

    .line 160
    .line 161
    const/16 v15, 0x800

    .line 162
    .line 163
    move-object/from16 v16, v12

    .line 164
    .line 165
    invoke-direct/range {v6 .. v16}, Loh/h;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZIILjava/lang/String;)V

    .line 166
    .line 167
    .line 168
    sput-object v6, Loh/h;->RS512:Loh/h;

    .line 169
    .line 170
    new-instance v7, Loh/h;

    .line 171
    .line 172
    const-string v8, "ES256"

    .line 173
    .line 174
    const/4 v9, 0x7

    .line 175
    const-string v10, "ES256"

    .line 176
    .line 177
    const-string v11, "ECDSA using P-256 and SHA-256"

    .line 178
    .line 179
    const-string v12, "ECDSA"

    .line 180
    .line 181
    const-string v13, "SHA256withECDSA"

    .line 182
    .line 183
    const/4 v14, 0x1

    .line 184
    const/16 v15, 0x100

    .line 185
    .line 186
    const/16 v16, 0x100

    .line 187
    .line 188
    move-object/from16 v17, v13

    .line 189
    .line 190
    invoke-direct/range {v7 .. v17}, Loh/h;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZIILjava/lang/String;)V

    .line 191
    .line 192
    .line 193
    sput-object v7, Loh/h;->ES256:Loh/h;

    .line 194
    .line 195
    new-instance v8, Loh/h;

    .line 196
    .line 197
    const-string v9, "ES384"

    .line 198
    .line 199
    const/16 v10, 0x8

    .line 200
    .line 201
    const-string v11, "ES384"

    .line 202
    .line 203
    const-string v12, "ECDSA using P-384 and SHA-384"

    .line 204
    .line 205
    const-string v13, "ECDSA"

    .line 206
    .line 207
    const-string v14, "SHA384withECDSA"

    .line 208
    .line 209
    const/4 v15, 0x1

    .line 210
    const/16 v16, 0x180

    .line 211
    .line 212
    const/16 v17, 0x180

    .line 213
    .line 214
    move-object/from16 v18, v14

    .line 215
    .line 216
    invoke-direct/range {v8 .. v18}, Loh/h;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZIILjava/lang/String;)V

    .line 217
    .line 218
    .line 219
    sput-object v8, Loh/h;->ES384:Loh/h;

    .line 220
    .line 221
    new-instance v9, Loh/h;

    .line 222
    .line 223
    const-string v10, "ES512"

    .line 224
    .line 225
    const/16 v11, 0x9

    .line 226
    .line 227
    const-string v12, "ES512"

    .line 228
    .line 229
    const-string v13, "ECDSA using P-521 and SHA-512"

    .line 230
    .line 231
    const-string v14, "ECDSA"

    .line 232
    .line 233
    const-string v15, "SHA512withECDSA"

    .line 234
    .line 235
    const/16 v16, 0x1

    .line 236
    .line 237
    const/16 v17, 0x200

    .line 238
    .line 239
    const/16 v18, 0x209

    .line 240
    .line 241
    move-object/from16 v19, v15

    .line 242
    .line 243
    invoke-direct/range {v9 .. v19}, Loh/h;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZIILjava/lang/String;)V

    .line 244
    .line 245
    .line 246
    sput-object v9, Loh/h;->ES512:Loh/h;

    .line 247
    .line 248
    new-instance v10, Loh/h;

    .line 249
    .line 250
    const-string v11, "PS256"

    .line 251
    .line 252
    const/16 v12, 0xa

    .line 253
    .line 254
    const-string v13, "PS256"

    .line 255
    .line 256
    const-string v14, "RSASSA-PSS using SHA-256 and MGF1 with SHA-256"

    .line 257
    .line 258
    const-string v15, "RSA"

    .line 259
    .line 260
    const-string v16, "RSASSA-PSS"

    .line 261
    .line 262
    const/16 v17, 0x0

    .line 263
    .line 264
    const/16 v18, 0x100

    .line 265
    .line 266
    const/16 v19, 0x800

    .line 267
    .line 268
    move-object/from16 v20, v16

    .line 269
    .line 270
    invoke-direct/range {v10 .. v20}, Loh/h;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZIILjava/lang/String;)V

    .line 271
    .line 272
    .line 273
    sput-object v10, Loh/h;->PS256:Loh/h;

    .line 274
    .line 275
    new-instance v11, Loh/h;

    .line 276
    .line 277
    const-string v12, "PS384"

    .line 278
    .line 279
    const/16 v13, 0xb

    .line 280
    .line 281
    const-string v14, "PS384"

    .line 282
    .line 283
    const-string v15, "RSASSA-PSS using SHA-384 and MGF1 with SHA-384"

    .line 284
    .line 285
    const-string v16, "RSA"

    .line 286
    .line 287
    const-string v17, "RSASSA-PSS"

    .line 288
    .line 289
    const/16 v18, 0x0

    .line 290
    .line 291
    const/16 v19, 0x180

    .line 292
    .line 293
    const/16 v20, 0x800

    .line 294
    .line 295
    move-object/from16 v21, v17

    .line 296
    .line 297
    invoke-direct/range {v11 .. v21}, Loh/h;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZIILjava/lang/String;)V

    .line 298
    .line 299
    .line 300
    sput-object v11, Loh/h;->PS384:Loh/h;

    .line 301
    .line 302
    new-instance v12, Loh/h;

    .line 303
    .line 304
    const-string v13, "PS512"

    .line 305
    .line 306
    const/16 v14, 0xc

    .line 307
    .line 308
    const-string v15, "PS512"

    .line 309
    .line 310
    const-string v16, "RSASSA-PSS using SHA-512 and MGF1 with SHA-512"

    .line 311
    .line 312
    const-string v17, "RSA"

    .line 313
    .line 314
    const-string v18, "RSASSA-PSS"

    .line 315
    .line 316
    const/16 v19, 0x0

    .line 317
    .line 318
    const/16 v20, 0x200

    .line 319
    .line 320
    const/16 v21, 0x800

    .line 321
    .line 322
    move-object/from16 v22, v18

    .line 323
    .line 324
    invoke-direct/range {v12 .. v22}, Loh/h;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZIILjava/lang/String;)V

    .line 325
    .line 326
    .line 327
    sput-object v12, Loh/h;->PS512:Loh/h;

    .line 328
    .line 329
    filled-new-array/range {v0 .. v12}, [Loh/h;

    .line 330
    .line 331
    .line 332
    move-result-object v0

    .line 333
    sput-object v0, Loh/h;->$VALUES:[Loh/h;

    .line 334
    .line 335
    filled-new-array {v3, v2, v1}, [Loh/h;

    .line 336
    .line 337
    .line 338
    move-result-object v0

    .line 339
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 340
    .line 341
    .line 342
    move-result-object v0

    .line 343
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 344
    .line 345
    .line 346
    move-result-object v0

    .line 347
    sput-object v0, Loh/h;->PREFERRED_HMAC_ALGS:Ljava/util/List;

    .line 348
    .line 349
    filled-new-array {v9, v8, v7}, [Loh/h;

    .line 350
    .line 351
    .line 352
    move-result-object v0

    .line 353
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 354
    .line 355
    .line 356
    move-result-object v0

    .line 357
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 358
    .line 359
    .line 360
    move-result-object v0

    .line 361
    sput-object v0, Loh/h;->PREFERRED_EC_ALGS:Ljava/util/List;

    .line 362
    .line 363
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZIILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "ZII",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    iput-object p3, p0, Loh/h;->value:Ljava/lang/String;

    .line 3
    iput-object p4, p0, Loh/h;->description:Ljava/lang/String;

    .line 4
    iput-object p5, p0, Loh/h;->familyName:Ljava/lang/String;

    .line 5
    iput-object p6, p0, Loh/h;->jcaName:Ljava/lang/String;

    .line 6
    iput-boolean p7, p0, Loh/h;->jdkStandard:Z

    .line 7
    iput p8, p0, Loh/h;->digestLength:I

    .line 8
    iput p9, p0, Loh/h;->minKeyLength:I

    .line 9
    iput-object p10, p0, Loh/h;->pkcs12Name:Ljava/lang/String;

    return-void
.end method

.method public static e(Ljava/security/Key;)Loh/h;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lwh/a;
        }
    .end annotation

    .line 1
    instance-of v0, p0, Ljavax/crypto/SecretKey;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    instance-of v1, p0, Ljava/security/PrivateKey;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    instance-of v1, p0, Ljava/security/interfaces/ECKey;

    .line 10
    .line 11
    if-nez v1, :cond_1

    .line 12
    .line 13
    instance-of v1, p0, Ljava/security/interfaces/RSAKey;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    const-string v0, "JWT standard signing algorithms require either 1) a SecretKey for HMAC-SHA algorithms or 2) a private RSAKey for RSA algorithms or 3) a private ECKey for Elliptic Curve algorithms.  The specified key is of type "

    .line 27
    .line 28
    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    new-instance v0, Lwh/a;

    .line 33
    .line 34
    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw v0

    .line 38
    :cond_1
    :goto_0
    if-eqz v0, :cond_5

    .line 39
    .line 40
    check-cast p0, Ljavax/crypto/SecretKey;

    .line 41
    .line 42
    invoke-interface {p0}, Ljava/security/Key;->getEncoded()[B

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    if-eqz p0, :cond_2

    .line 47
    .line 48
    array-length p0, p0

    .line 49
    goto :goto_1

    .line 50
    :cond_2
    const/4 p0, 0x0

    .line 51
    :goto_1
    mul-int/lit8 p0, p0, 0x8

    .line 52
    .line 53
    sget-object v0, Loh/h;->PREFERRED_HMAC_ALGS:Ljava/util/List;

    .line 54
    .line 55
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    :cond_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-eqz v1, :cond_4

    .line 64
    .line 65
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    check-cast v1, Loh/h;

    .line 70
    .line 71
    iget v2, v1, Loh/h;->minKeyLength:I

    .line 72
    .line 73
    if-lt p0, v2, :cond_3

    .line 74
    .line 75
    return-object v1

    .line 76
    :cond_4
    const-string v0, "The specified SecretKey is not strong enough to be used with JWT HMAC signature algorithms.  The JWT specification requires HMAC keys to be >= 256 bits long.  The specified key is "

    .line 77
    .line 78
    const-string v1, " bits.  See https://tools.ietf.org/html/rfc7518#section-3.2 for more information."

    .line 79
    .line 80
    invoke-static {p0, v0, v1}, LJ3/q;->d(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    new-instance v0, Lwh/d;

    .line 85
    .line 86
    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    throw v0

    .line 90
    :cond_5
    instance-of v0, p0, Ljava/security/interfaces/RSAKey;

    .line 91
    .line 92
    if-eqz v0, :cond_9

    .line 93
    .line 94
    move-object v0, p0

    .line 95
    check-cast v0, Ljava/security/interfaces/RSAKey;

    .line 96
    .line 97
    invoke-interface {v0}, Ljava/security/interfaces/RSAKey;->getModulus()Ljava/math/BigInteger;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-virtual {v0}, Ljava/math/BigInteger;->bitLength()I

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    const/16 v1, 0x1000

    .line 106
    .line 107
    if-lt v0, v1, :cond_6

    .line 108
    .line 109
    sget-object v0, Loh/h;->RS512:Loh/h;

    .line 110
    .line 111
    invoke-virtual {v0, p0}, Loh/h;->a(Ljava/security/Key;)V

    .line 112
    .line 113
    .line 114
    return-object v0

    .line 115
    :cond_6
    const/16 v1, 0xc00

    .line 116
    .line 117
    if-lt v0, v1, :cond_7

    .line 118
    .line 119
    sget-object v0, Loh/h;->RS384:Loh/h;

    .line 120
    .line 121
    invoke-virtual {v0, p0}, Loh/h;->a(Ljava/security/Key;)V

    .line 122
    .line 123
    .line 124
    return-object v0

    .line 125
    :cond_7
    sget-object v1, Loh/h;->RS256:Loh/h;

    .line 126
    .line 127
    iget v2, v1, Loh/h;->minKeyLength:I

    .line 128
    .line 129
    if-lt v0, v2, :cond_8

    .line 130
    .line 131
    invoke-virtual {v1, p0}, Loh/h;->a(Ljava/security/Key;)V

    .line 132
    .line 133
    .line 134
    return-object v1

    .line 135
    :cond_8
    const-string p0, "The specified RSA signing key is not strong enough to be used with JWT RSA signature algorithms.  The JWT specification requires RSA keys to be >= 2048 bits long.  The specified RSA key is "

    .line 136
    .line 137
    const-string v1, " bits.  See https://tools.ietf.org/html/rfc7518#section-3.3 for more information."

    .line 138
    .line 139
    invoke-static {v0, p0, v1}, LJ3/q;->d(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    new-instance v0, Lwh/d;

    .line 144
    .line 145
    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    throw v0

    .line 149
    :cond_9
    move-object v0, p0

    .line 150
    check-cast v0, Ljava/security/interfaces/ECKey;

    .line 151
    .line 152
    invoke-interface {v0}, Ljava/security/interfaces/ECKey;->getParams()Ljava/security/spec/ECParameterSpec;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    invoke-virtual {v0}, Ljava/security/spec/ECParameterSpec;->getOrder()Ljava/math/BigInteger;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    invoke-virtual {v0}, Ljava/math/BigInteger;->bitLength()I

    .line 161
    .line 162
    .line 163
    move-result v0

    .line 164
    sget-object v1, Loh/h;->PREFERRED_EC_ALGS:Ljava/util/List;

    .line 165
    .line 166
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 167
    .line 168
    .line 169
    move-result-object v1

    .line 170
    :cond_a
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 171
    .line 172
    .line 173
    move-result v2

    .line 174
    if-eqz v2, :cond_b

    .line 175
    .line 176
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v2

    .line 180
    check-cast v2, Loh/h;

    .line 181
    .line 182
    iget v3, v2, Loh/h;->minKeyLength:I

    .line 183
    .line 184
    if-lt v0, v3, :cond_a

    .line 185
    .line 186
    invoke-virtual {v2, p0}, Loh/h;->a(Ljava/security/Key;)V

    .line 187
    .line 188
    .line 189
    return-object v2

    .line 190
    :cond_b
    const-string p0, "The specified Elliptic Curve signing key is not strong enough to be used with JWT ECDSA signature algorithms.  The JWT specification requires ECDSA keys to be >= 256 bits long.  The specified ECDSA key is "

    .line 191
    .line 192
    const-string v1, " bits.  See https://tools.ietf.org/html/rfc7518#section-3.4 for more information."

    .line 193
    .line 194
    invoke-static {v0, p0, v1}, LJ3/q;->d(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object p0

    .line 198
    new-instance v0, Lwh/d;

    .line 199
    .line 200
    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    throw v0
.end method

.method public static valueOf(Ljava/lang/String;)Loh/h;
    .locals 1

    .line 1
    const-class v0, Loh/h;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Loh/h;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Loh/h;
    .locals 1

    .line 1
    sget-object v0, Loh/h;->$VALUES:[Loh/h;

    .line 2
    .line 3
    invoke-virtual {v0}, [Loh/h;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Loh/h;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a(Ljava/security/Key;)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lwh/a;
        }
    .end annotation

    .line 1
    sget-object v0, Loh/h;->NONE:Loh/h;

    .line 2
    .line 3
    if-eq p0, v0, :cond_e

    .line 4
    .line 5
    invoke-virtual {p0}, Loh/h;->q()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const-string v1, "The signing key\'s size is "

    .line 10
    .line 11
    const-class v2, Lwh/b;

    .line 12
    .line 13
    const-string v3, " MUST have a size >= "

    .line 14
    .line 15
    const-string v4, " bits which is not secure enough for the "

    .line 16
    .line 17
    if-eqz v0, :cond_6

    .line 18
    .line 19
    instance-of v0, p1, Ljavax/crypto/SecretKey;

    .line 20
    .line 21
    if-eqz v0, :cond_5

    .line 22
    .line 23
    check-cast p1, Ljavax/crypto/SecretKey;

    .line 24
    .line 25
    invoke-interface {p1}, Ljava/security/Key;->getEncoded()[B

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-eqz v0, :cond_4

    .line 30
    .line 31
    invoke-interface {p1}, Ljava/security/Key;->getAlgorithm()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    if-eqz p1, :cond_3

    .line 36
    .line 37
    sget-object v5, Loh/h;->HS256:Loh/h;

    .line 38
    .line 39
    iget-object v6, v5, Loh/h;->jcaName:Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {v6, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 42
    .line 43
    .line 44
    move-result v6

    .line 45
    if-nez v6, :cond_1

    .line 46
    .line 47
    sget-object v6, Loh/h;->HS384:Loh/h;

    .line 48
    .line 49
    iget-object v7, v6, Loh/h;->jcaName:Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual {v7, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 52
    .line 53
    .line 54
    move-result v7

    .line 55
    if-nez v7, :cond_1

    .line 56
    .line 57
    sget-object v7, Loh/h;->HS512:Loh/h;

    .line 58
    .line 59
    iget-object v8, v7, Loh/h;->jcaName:Ljava/lang/String;

    .line 60
    .line 61
    invoke-virtual {v8, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 62
    .line 63
    .line 64
    move-result v8

    .line 65
    if-nez v8, :cond_1

    .line 66
    .line 67
    iget-object v5, v5, Loh/h;->pkcs12Name:Ljava/lang/String;

    .line 68
    .line 69
    invoke-virtual {v5, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    if-nez v5, :cond_1

    .line 74
    .line 75
    iget-object v5, v6, Loh/h;->pkcs12Name:Ljava/lang/String;

    .line 76
    .line 77
    invoke-virtual {v5, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v5

    .line 81
    if-nez v5, :cond_1

    .line 82
    .line 83
    iget-object v5, v7, Loh/h;->pkcs12Name:Ljava/lang/String;

    .line 84
    .line 85
    invoke-virtual {v5, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v5

    .line 89
    if-eqz v5, :cond_0

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_0
    new-instance v0, Lwh/a;

    .line 93
    .line 94
    const-string v1, "The signing key\'s algorithm \'"

    .line 95
    .line 96
    const-string v2, "\' does not equal a valid HmacSHA* algorithm name and cannot be used with "

    .line 97
    .line 98
    invoke-static {v1, p1, v2}, LH/a;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    const-string p0, "."

    .line 110
    .line 111
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    throw v0

    .line 122
    :cond_1
    :goto_0
    array-length p1, v0

    .line 123
    mul-int/lit8 p1, p1, 0x8

    .line 124
    .line 125
    iget v0, p0, Loh/h;->minKeyLength:I

    .line 126
    .line 127
    if-lt p1, v0, :cond_2

    .line 128
    .line 129
    goto/16 :goto_2

    .line 130
    .line 131
    :cond_2
    invoke-static {p1, v1, v4}, LJ3/e;->c(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    const-string v0, " algorithm.  The JWT JWA Specification (RFC 7518, Section 3.2) states that keys used with "

    .line 143
    .line 144
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    iget v0, p0, Loh/h;->minKeyLength:I

    .line 158
    .line 159
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    const-string v0, " bits (the key size must be greater than or equal to the hash output size).  Consider using the "

    .line 163
    .line 164
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    const-string v0, " class\'s \'secretKeyFor(SignatureAlgorithm."

    .line 175
    .line 176
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    const-string v0, ")\' method to create a key guaranteed to be secure enough for "

    .line 187
    .line 188
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object p0

    .line 195
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    const-string p0, ".  See https://tools.ietf.org/html/rfc7518#section-3.2 for more information."

    .line 199
    .line 200
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object p0

    .line 207
    new-instance p1, Lwh/d;

    .line 208
    .line 209
    invoke-direct {p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    throw p1

    .line 213
    :cond_3
    new-instance p0, Lwh/a;

    .line 214
    .line 215
    const-string p1, "The signing key\'s algorithm cannot be null."

    .line 216
    .line 217
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    throw p0

    .line 221
    :cond_4
    new-instance p0, Lwh/a;

    .line 222
    .line 223
    const-string p1, "The signing key\'s encoded bytes cannot be null."

    .line 224
    .line 225
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    throw p0

    .line 229
    :cond_5
    new-instance p1, Ljava/lang/StringBuilder;

    .line 230
    .line 231
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 232
    .line 233
    .line 234
    iget-object p0, p0, Loh/h;->familyName:Ljava/lang/String;

    .line 235
    .line 236
    const-string v0, " signing keys must be SecretKey instances."

    .line 237
    .line 238
    invoke-static {p1, p0, v0}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object p0

    .line 242
    new-instance p1, Lwh/a;

    .line 243
    .line 244
    invoke-direct {p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    throw p1

    .line 248
    :cond_6
    instance-of v0, p1, Ljava/security/PrivateKey;

    .line 249
    .line 250
    if-eqz v0, :cond_d

    .line 251
    .line 252
    invoke-virtual {p0}, Loh/h;->p()Z

    .line 253
    .line 254
    .line 255
    move-result v0

    .line 256
    const-string v5, ")\' method to create a key pair guaranteed to be secure enough for "

    .line 257
    .line 258
    const-string v6, " class\'s \'keyPairFor(SignatureAlgorithm."

    .line 259
    .line 260
    const-string v7, " bits.  Consider using the "

    .line 261
    .line 262
    if-eqz v0, :cond_9

    .line 263
    .line 264
    instance-of v0, p1, Ljava/security/interfaces/ECKey;

    .line 265
    .line 266
    if-eqz v0, :cond_8

    .line 267
    .line 268
    check-cast p1, Ljava/security/interfaces/ECKey;

    .line 269
    .line 270
    invoke-interface {p1}, Ljava/security/interfaces/ECKey;->getParams()Ljava/security/spec/ECParameterSpec;

    .line 271
    .line 272
    .line 273
    move-result-object p1

    .line 274
    invoke-virtual {p1}, Ljava/security/spec/ECParameterSpec;->getOrder()Ljava/math/BigInteger;

    .line 275
    .line 276
    .line 277
    move-result-object p1

    .line 278
    invoke-virtual {p1}, Ljava/math/BigInteger;->bitLength()I

    .line 279
    .line 280
    .line 281
    move-result p1

    .line 282
    iget v0, p0, Loh/h;->minKeyLength:I

    .line 283
    .line 284
    if-lt p1, v0, :cond_7

    .line 285
    .line 286
    goto/16 :goto_2

    .line 287
    .line 288
    :cond_7
    const-string v0, "The signing key\'s size (ECParameterSpec order) is "

    .line 289
    .line 290
    invoke-static {p1, v0, v4}, LJ3/e;->c(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 291
    .line 292
    .line 293
    move-result-object p1

    .line 294
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 299
    .line 300
    .line 301
    const-string v0, " algorithm.  The JWT JWA Specification (RFC 7518, Section 3.4) states that keys used with "

    .line 302
    .line 303
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 304
    .line 305
    .line 306
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 307
    .line 308
    .line 309
    move-result-object v0

    .line 310
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 311
    .line 312
    .line 313
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 314
    .line 315
    .line 316
    iget v0, p0, Loh/h;->minKeyLength:I

    .line 317
    .line 318
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 319
    .line 320
    .line 321
    invoke-virtual {p1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 322
    .line 323
    .line 324
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object v0

    .line 328
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 329
    .line 330
    .line 331
    invoke-virtual {p1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 332
    .line 333
    .line 334
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 335
    .line 336
    .line 337
    move-result-object v0

    .line 338
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 339
    .line 340
    .line 341
    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 342
    .line 343
    .line 344
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    move-result-object p0

    .line 348
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 349
    .line 350
    .line 351
    const-string p0, ".  See https://tools.ietf.org/html/rfc7518#section-3.4 for more information."

    .line 352
    .line 353
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 354
    .line 355
    .line 356
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object p0

    .line 360
    new-instance p1, Lwh/d;

    .line 361
    .line 362
    invoke-direct {p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 363
    .line 364
    .line 365
    throw p1

    .line 366
    :cond_8
    new-instance p1, Ljava/lang/StringBuilder;

    .line 367
    .line 368
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 369
    .line 370
    .line 371
    iget-object p0, p0, Loh/h;->familyName:Ljava/lang/String;

    .line 372
    .line 373
    const-string v0, " signing keys must be ECKey instances."

    .line 374
    .line 375
    invoke-static {p1, p0, v0}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 376
    .line 377
    .line 378
    move-result-object p0

    .line 379
    new-instance p1, Lwh/a;

    .line 380
    .line 381
    invoke-direct {p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 382
    .line 383
    .line 384
    throw p1

    .line 385
    :cond_9
    instance-of v0, p1, Ljava/security/interfaces/RSAKey;

    .line 386
    .line 387
    if-eqz v0, :cond_c

    .line 388
    .line 389
    check-cast p1, Ljava/security/interfaces/RSAKey;

    .line 390
    .line 391
    invoke-interface {p1}, Ljava/security/interfaces/RSAKey;->getModulus()Ljava/math/BigInteger;

    .line 392
    .line 393
    .line 394
    move-result-object p1

    .line 395
    invoke-virtual {p1}, Ljava/math/BigInteger;->bitLength()I

    .line 396
    .line 397
    .line 398
    move-result p1

    .line 399
    iget v0, p0, Loh/h;->minKeyLength:I

    .line 400
    .line 401
    if-ge p1, v0, :cond_b

    .line 402
    .line 403
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object v0

    .line 407
    const-string v8, "P"

    .line 408
    .line 409
    invoke-virtual {v0, v8}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 410
    .line 411
    .line 412
    move-result v0

    .line 413
    if-eqz v0, :cond_a

    .line 414
    .line 415
    const-string v0, "3.5"

    .line 416
    .line 417
    goto :goto_1

    .line 418
    :cond_a
    const-string v0, "3.3"

    .line 419
    .line 420
    :goto_1
    invoke-static {p1, v1, v4}, LJ3/e;->c(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 421
    .line 422
    .line 423
    move-result-object p1

    .line 424
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 425
    .line 426
    .line 427
    move-result-object v1

    .line 428
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 429
    .line 430
    .line 431
    const-string v1, " algorithm.  The JWT JWA Specification (RFC 7518, Section "

    .line 432
    .line 433
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 434
    .line 435
    .line 436
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 437
    .line 438
    .line 439
    const-string v1, ") states that keys used with "

    .line 440
    .line 441
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 442
    .line 443
    .line 444
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 445
    .line 446
    .line 447
    move-result-object v1

    .line 448
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 449
    .line 450
    .line 451
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 452
    .line 453
    .line 454
    iget v1, p0, Loh/h;->minKeyLength:I

    .line 455
    .line 456
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 457
    .line 458
    .line 459
    invoke-virtual {p1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 460
    .line 461
    .line 462
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 463
    .line 464
    .line 465
    move-result-object v1

    .line 466
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 467
    .line 468
    .line 469
    invoke-virtual {p1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 470
    .line 471
    .line 472
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 473
    .line 474
    .line 475
    move-result-object v1

    .line 476
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 477
    .line 478
    .line 479
    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 480
    .line 481
    .line 482
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 483
    .line 484
    .line 485
    move-result-object p0

    .line 486
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 487
    .line 488
    .line 489
    const-string p0, ".  See https://tools.ietf.org/html/rfc7518#section-"

    .line 490
    .line 491
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 492
    .line 493
    .line 494
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 495
    .line 496
    .line 497
    const-string p0, " for more information."

    .line 498
    .line 499
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 500
    .line 501
    .line 502
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 503
    .line 504
    .line 505
    move-result-object p0

    .line 506
    new-instance p1, Lwh/d;

    .line 507
    .line 508
    invoke-direct {p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 509
    .line 510
    .line 511
    throw p1

    .line 512
    :cond_b
    :goto_2
    return-void

    .line 513
    :cond_c
    new-instance p1, Ljava/lang/StringBuilder;

    .line 514
    .line 515
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 516
    .line 517
    .line 518
    iget-object p0, p0, Loh/h;->familyName:Ljava/lang/String;

    .line 519
    .line 520
    const-string v0, " signing keys must be RSAKey instances."

    .line 521
    .line 522
    invoke-static {p1, p0, v0}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 523
    .line 524
    .line 525
    move-result-object p0

    .line 526
    new-instance p1, Lwh/a;

    .line 527
    .line 528
    invoke-direct {p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 529
    .line 530
    .line 531
    throw p1

    .line 532
    :cond_d
    new-instance p1, Ljava/lang/StringBuilder;

    .line 533
    .line 534
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 535
    .line 536
    .line 537
    iget-object p0, p0, Loh/h;->familyName:Ljava/lang/String;

    .line 538
    .line 539
    const-string v0, " signing keys must be PrivateKey instances."

    .line 540
    .line 541
    invoke-static {p1, p0, v0}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 542
    .line 543
    .line 544
    move-result-object p0

    .line 545
    new-instance p1, Lwh/a;

    .line 546
    .line 547
    invoke-direct {p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 548
    .line 549
    .line 550
    throw p1

    .line 551
    :cond_e
    new-instance p0, Lwh/a;

    .line 552
    .line 553
    const-string p1, "The \'NONE\' signature algorithm does not support cryptographic keys."

    .line 554
    .line 555
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 556
    .line 557
    .line 558
    throw p0
.end method

.method public final g()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Loh/h;->familyName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final n()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Loh/h;->jcaName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final o()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Loh/h;->value:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final p()Z
    .locals 1

    .line 1
    iget-object p0, p0, Loh/h;->familyName:Ljava/lang/String;

    .line 2
    .line 3
    const-string v0, "ECDSA"

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final q()Z
    .locals 1

    .line 1
    iget-object p0, p0, Loh/h;->familyName:Ljava/lang/String;

    .line 2
    .line 3
    const-string v0, "HMAC"

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final r()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Loh/h;->jdkStandard:Z

    .line 2
    .line 3
    return p0
.end method

.method public final s()Z
    .locals 1

    .line 1
    iget-object p0, p0, Loh/h;->familyName:Ljava/lang/String;

    .line 2
    .line 3
    const-string v0, "RSA"

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method
