.class public final enum LN9/z;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LN9/z;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum f:LN9/z;

.field public static final enum g:LN9/z;

.field public static final enum h:LN9/z;

.field public static final enum i:LN9/z;

.field public static final enum j:LN9/z;

.field public static final enum k:LN9/z;

.field public static final enum l:LN9/z;

.field public static final enum m:LN9/z;

.field public static final enum n:LN9/z;

.field public static final enum o:LN9/z;

.field public static final enum p:LN9/z;

.field public static final enum q:LN9/z;

.field public static final enum r:LN9/z;

.field public static final synthetic s:[LN9/z;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/String;

.field public final c:Ljava/lang/String;

.field public final d:Ljava/lang/String;

.field public final e:Z


# direct methods
.method static constructor <clinit>()V
    .locals 34

    .line 1
    new-instance v8, LN9/z;

    .line 2
    .line 3
    const/4 v6, 0x0

    .line 4
    const/4 v7, 0x0

    .line 5
    const-string v1, "NONE"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const-string v3, "none"

    .line 9
    .line 10
    const-string v4, "No digital signature or MAC performed"

    .line 11
    .line 12
    const-string v5, "None"

    .line 13
    .line 14
    move-object v0, v8

    .line 15
    invoke-direct/range {v0 .. v7}, LN9/z;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 16
    .line 17
    .line 18
    sput-object v8, LN9/z;->f:LN9/z;

    .line 19
    .line 20
    new-instance v0, LN9/z;

    .line 21
    .line 22
    const-string v15, "HmacSHA256"

    .line 23
    .line 24
    const/16 v16, 0x1

    .line 25
    .line 26
    const-string v10, "HS256"

    .line 27
    .line 28
    const/4 v11, 0x1

    .line 29
    const-string v12, "HS256"

    .line 30
    .line 31
    const-string v13, "HMAC using SHA-256"

    .line 32
    .line 33
    const-string v14, "HMAC"

    .line 34
    .line 35
    move-object v9, v0

    .line 36
    invoke-direct/range {v9 .. v16}, LN9/z;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 37
    .line 38
    .line 39
    sput-object v0, LN9/z;->g:LN9/z;

    .line 40
    .line 41
    new-instance v1, LN9/z;

    .line 42
    .line 43
    const-string v23, "HmacSHA384"

    .line 44
    .line 45
    const/16 v24, 0x1

    .line 46
    .line 47
    const-string v18, "HS384"

    .line 48
    .line 49
    const/16 v19, 0x2

    .line 50
    .line 51
    const-string v20, "HS384"

    .line 52
    .line 53
    const-string v21, "HMAC using SHA-384"

    .line 54
    .line 55
    const-string v22, "HMAC"

    .line 56
    .line 57
    move-object/from16 v17, v1

    .line 58
    .line 59
    invoke-direct/range {v17 .. v24}, LN9/z;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 60
    .line 61
    .line 62
    sput-object v1, LN9/z;->h:LN9/z;

    .line 63
    .line 64
    new-instance v2, LN9/z;

    .line 65
    .line 66
    const-string v15, "HmacSHA512"

    .line 67
    .line 68
    const-string v10, "HS512"

    .line 69
    .line 70
    const/4 v11, 0x3

    .line 71
    const-string v12, "HS512"

    .line 72
    .line 73
    const-string v13, "HMAC using SHA-512"

    .line 74
    .line 75
    const-string v14, "HMAC"

    .line 76
    .line 77
    move-object v9, v2

    .line 78
    invoke-direct/range {v9 .. v16}, LN9/z;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 79
    .line 80
    .line 81
    sput-object v2, LN9/z;->i:LN9/z;

    .line 82
    .line 83
    new-instance v3, LN9/z;

    .line 84
    .line 85
    const-string v23, "SHA256withRSA"

    .line 86
    .line 87
    const-string v18, "RS256"

    .line 88
    .line 89
    const/16 v19, 0x4

    .line 90
    .line 91
    const-string v20, "RS256"

    .line 92
    .line 93
    const-string v21, "RSASSA-PKCS-v1_5 using SHA-256"

    .line 94
    .line 95
    const-string v22, "RSA"

    .line 96
    .line 97
    move-object/from16 v17, v3

    .line 98
    .line 99
    invoke-direct/range {v17 .. v24}, LN9/z;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 100
    .line 101
    .line 102
    sput-object v3, LN9/z;->j:LN9/z;

    .line 103
    .line 104
    new-instance v4, LN9/z;

    .line 105
    .line 106
    const-string v15, "SHA384withRSA"

    .line 107
    .line 108
    const-string v10, "RS384"

    .line 109
    .line 110
    const/4 v11, 0x5

    .line 111
    const-string v12, "RS384"

    .line 112
    .line 113
    const-string v13, "RSASSA-PKCS-v1_5 using SHA-384"

    .line 114
    .line 115
    const-string v14, "RSA"

    .line 116
    .line 117
    move-object v9, v4

    .line 118
    invoke-direct/range {v9 .. v16}, LN9/z;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 119
    .line 120
    .line 121
    sput-object v4, LN9/z;->k:LN9/z;

    .line 122
    .line 123
    new-instance v5, LN9/z;

    .line 124
    .line 125
    const-string v23, "SHA512withRSA"

    .line 126
    .line 127
    const-string v18, "RS512"

    .line 128
    .line 129
    const/16 v19, 0x6

    .line 130
    .line 131
    const-string v20, "RS512"

    .line 132
    .line 133
    const-string v21, "RSASSA-PKCS-v1_5 using SHA-512"

    .line 134
    .line 135
    const-string v22, "RSA"

    .line 136
    .line 137
    move-object/from16 v17, v5

    .line 138
    .line 139
    invoke-direct/range {v17 .. v24}, LN9/z;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 140
    .line 141
    .line 142
    sput-object v5, LN9/z;->l:LN9/z;

    .line 143
    .line 144
    new-instance v6, LN9/z;

    .line 145
    .line 146
    const-string v15, "SHA256withECDSA"

    .line 147
    .line 148
    const/16 v16, 0x0

    .line 149
    .line 150
    const-string v10, "ES256"

    .line 151
    .line 152
    const/4 v11, 0x7

    .line 153
    const-string v12, "ES256"

    .line 154
    .line 155
    const-string v13, "ECDSA using P-256 and SHA-256"

    .line 156
    .line 157
    const-string v14, "Elliptic Curve"

    .line 158
    .line 159
    move-object v9, v6

    .line 160
    invoke-direct/range {v9 .. v16}, LN9/z;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 161
    .line 162
    .line 163
    sput-object v6, LN9/z;->m:LN9/z;

    .line 164
    .line 165
    new-instance v7, LN9/z;

    .line 166
    .line 167
    const-string v23, "SHA384withECDSA"

    .line 168
    .line 169
    const/16 v24, 0x0

    .line 170
    .line 171
    const-string v18, "ES384"

    .line 172
    .line 173
    const/16 v19, 0x8

    .line 174
    .line 175
    const-string v20, "ES384"

    .line 176
    .line 177
    const-string v21, "ECDSA using P-384 and SHA-384"

    .line 178
    .line 179
    const-string v22, "Elliptic Curve"

    .line 180
    .line 181
    move-object/from16 v17, v7

    .line 182
    .line 183
    invoke-direct/range {v17 .. v24}, LN9/z;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 184
    .line 185
    .line 186
    sput-object v7, LN9/z;->n:LN9/z;

    .line 187
    .line 188
    new-instance v17, LN9/z;

    .line 189
    .line 190
    const-string v15, "SHA512withECDSA"

    .line 191
    .line 192
    const-string v10, "ES512"

    .line 193
    .line 194
    const/16 v11, 0x9

    .line 195
    .line 196
    const-string v12, "ES512"

    .line 197
    .line 198
    const-string v13, "ECDSA using P-512 and SHA-512"

    .line 199
    .line 200
    const-string v14, "Elliptic Curve"

    .line 201
    .line 202
    move-object/from16 v9, v17

    .line 203
    .line 204
    invoke-direct/range {v9 .. v16}, LN9/z;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 205
    .line 206
    .line 207
    sput-object v17, LN9/z;->o:LN9/z;

    .line 208
    .line 209
    new-instance v9, LN9/z;

    .line 210
    .line 211
    const-string v24, "SHA256withRSAandMGF1"

    .line 212
    .line 213
    const/16 v25, 0x0

    .line 214
    .line 215
    const-string v19, "PS256"

    .line 216
    .line 217
    const/16 v20, 0xa

    .line 218
    .line 219
    const-string v21, "PS256"

    .line 220
    .line 221
    const-string v22, "RSASSA-PSS using SHA-256 and MGF1 with SHA-256"

    .line 222
    .line 223
    const-string v23, "RSA"

    .line 224
    .line 225
    move-object/from16 v18, v9

    .line 226
    .line 227
    invoke-direct/range {v18 .. v25}, LN9/z;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 228
    .line 229
    .line 230
    sput-object v9, LN9/z;->p:LN9/z;

    .line 231
    .line 232
    new-instance v10, LN9/z;

    .line 233
    .line 234
    const-string v32, "SHA384withRSAandMGF1"

    .line 235
    .line 236
    const/16 v33, 0x0

    .line 237
    .line 238
    const-string v27, "PS384"

    .line 239
    .line 240
    const/16 v28, 0xb

    .line 241
    .line 242
    const-string v29, "PS384"

    .line 243
    .line 244
    const-string v30, "RSASSA-PSS using SHA-384 and MGF1 with SHA-384"

    .line 245
    .line 246
    const-string v31, "RSA"

    .line 247
    .line 248
    move-object/from16 v26, v10

    .line 249
    .line 250
    invoke-direct/range {v26 .. v33}, LN9/z;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 251
    .line 252
    .line 253
    sput-object v10, LN9/z;->q:LN9/z;

    .line 254
    .line 255
    new-instance v11, LN9/z;

    .line 256
    .line 257
    const-string v24, "SHA512withRSAandMGF1"

    .line 258
    .line 259
    const-string v19, "PS512"

    .line 260
    .line 261
    const/16 v20, 0xc

    .line 262
    .line 263
    const-string v21, "PS512"

    .line 264
    .line 265
    const-string v22, "RSASSA-PSS using SHA-512 and MGF1 with SHA-512"

    .line 266
    .line 267
    const-string v23, "RSA"

    .line 268
    .line 269
    move-object/from16 v18, v11

    .line 270
    .line 271
    invoke-direct/range {v18 .. v25}, LN9/z;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 272
    .line 273
    .line 274
    sput-object v11, LN9/z;->r:LN9/z;

    .line 275
    .line 276
    const/16 v12, 0xd

    .line 277
    .line 278
    new-array v12, v12, [LN9/z;

    .line 279
    .line 280
    const/4 v13, 0x0

    .line 281
    aput-object v8, v12, v13

    .line 282
    .line 283
    const/4 v8, 0x1

    .line 284
    aput-object v0, v12, v8

    .line 285
    .line 286
    const/4 v0, 0x2

    .line 287
    aput-object v1, v12, v0

    .line 288
    .line 289
    const/4 v0, 0x3

    .line 290
    aput-object v2, v12, v0

    .line 291
    .line 292
    const/4 v0, 0x4

    .line 293
    aput-object v3, v12, v0

    .line 294
    .line 295
    const/4 v0, 0x5

    .line 296
    aput-object v4, v12, v0

    .line 297
    .line 298
    const/4 v0, 0x6

    .line 299
    aput-object v5, v12, v0

    .line 300
    .line 301
    const/4 v0, 0x7

    .line 302
    aput-object v6, v12, v0

    .line 303
    .line 304
    const/16 v0, 0x8

    .line 305
    .line 306
    aput-object v7, v12, v0

    .line 307
    .line 308
    const/16 v0, 0x9

    .line 309
    .line 310
    aput-object v17, v12, v0

    .line 311
    .line 312
    const/16 v0, 0xa

    .line 313
    .line 314
    aput-object v9, v12, v0

    .line 315
    .line 316
    const/16 v0, 0xb

    .line 317
    .line 318
    aput-object v10, v12, v0

    .line 319
    .line 320
    const/16 v0, 0xc

    .line 321
    .line 322
    aput-object v11, v12, v0

    .line 323
    .line 324
    sput-object v12, LN9/z;->s:[LN9/z;

    .line 325
    .line 326
    invoke-static {}, LR9/g;->a()V

    .line 327
    .line 328
    .line 329
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, LN9/z;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p4, p0, LN9/z;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p5, p0, LN9/z;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p6, p0, LN9/z;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-boolean p7, p0, LN9/z;->e:Z

    .line 13
    .line 14
    return-void
.end method

.method public static a(Ljava/lang/String;)LN9/z;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LN9/A;
        }
    .end annotation

    .line 1
    invoke-static {}, LN9/z;->values()[LN9/z;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    array-length v1, v0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    if-ge v2, v1, :cond_1

    .line 8
    .line 9
    aget-object v3, v0, v2

    .line 10
    .line 11
    invoke-virtual {v3}, LN9/z;->e()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    invoke-virtual {v4, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    if-eqz v4, :cond_0

    .line 20
    .line 21
    return-object v3

    .line 22
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    new-instance v0, LN9/A;

    .line 26
    .line 27
    new-instance v1, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    const-string v2, "Unsupported signature algorithm \'"

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string p0, "\'"

    .line 41
    .line 42
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    invoke-direct {v0, p0}, LN9/A;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw v0
.end method

.method public static valueOf(Ljava/lang/String;)LN9/z;
    .locals 1

    .line 1
    const-class v0, LN9/z;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LN9/z;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LN9/z;
    .locals 1

    .line 1
    sget-object v0, LN9/z;->s:[LN9/z;

    .line 2
    .line 3
    invoke-virtual {v0}, [LN9/z;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LN9/z;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public b()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LN9/z;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LN9/z;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LN9/z;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public e()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LN9/z;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public f()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "ES"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public g()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "HS"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public h()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LN9/z;->e:Z

    .line 2
    .line 3
    return v0
.end method

.method public i()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, LN9/z;->b()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "RSASSA"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method
