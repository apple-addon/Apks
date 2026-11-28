.class public LLb/w;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LLb/G;


# static fields
.field public static final u:Ljava/lang/String; = "session key to server-to-client signing key magic constant"

.field public static final v:Ljava/lang/String; = "session key to server-to-client sealing key magic constant"

.field public static final w:Ljava/lang/String; = "session key to client-to-server signing key magic constant"

.field public static final x:Ljava/lang/String; = "session key to client-to-server sealing key magic constant"

.field public static final y:Lorg/slf4j/Logger;

.field public static z:Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;


# instance fields
.field public a:LLb/z;

.field public b:I

.field public c:Ljava/lang/String;

.field public d:Z

.field public e:[B

.field public f:[B

.field public g:Ljava/lang/String;

.field public final h:Z

.field public final i:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final j:Ljava/util/concurrent/atomic/AtomicInteger;

.field public k:I

.field public l:Ldb/d;

.field public m:Ljava/lang/String;

.field public n:[B

.field public o:[B

.field public p:[B

.field public q:[B

.field public r:[B

.field public s:Ljavax/crypto/Cipher;

.field public t:Ljavax/crypto/Cipher;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-class v0, LLb/w;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LLb/w;->y:Lorg/slf4j/Logger;

    .line 8
    .line 9
    :try_start_0
    new-instance v0, Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 10
    .line 11
    const-string v1, "1.3.6.1.4.1.311.2.2.10"

    .line 12
    .line 13
    invoke-direct {v0, v1}, Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sput-object v0, LLb/w;->z:Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catch_0
    move-exception v0

    .line 20
    sget-object v1, LLb/w;->y:Lorg/slf4j/Logger;

    .line 21
    .line 22
    const-string v2, "Failed to parse OID"

    .line 23
    .line 24
    invoke-interface {v1, v2, v0}, Lorg/slf4j/Logger;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    return-void
.end method

.method public constructor <init>(Ldb/d;LLb/z;Z)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, LLb/w;->d:Z

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    iput-object v1, p0, LLb/w;->e:[B

    .line 9
    .line 10
    iput-object v1, p0, LLb/w;->f:[B

    .line 11
    .line 12
    iput-object v1, p0, LLb/w;->g:Ljava/lang/String;

    .line 13
    .line 14
    new-instance v1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 15
    .line 16
    invoke-direct {v1, v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 17
    .line 18
    .line 19
    iput-object v1, p0, LLb/w;->i:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 20
    .line 21
    new-instance v1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 22
    .line 23
    invoke-direct {v1, v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 24
    .line 25
    .line 26
    iput-object v1, p0, LLb/w;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 27
    .line 28
    const/4 v0, 0x1

    .line 29
    iput v0, p0, LLb/w;->k:I

    .line 30
    .line 31
    iput-object p1, p0, LLb/w;->l:Ldb/d;

    .line 32
    .line 33
    iput-object p2, p0, LLb/w;->a:LLb/z;

    .line 34
    .line 35
    iget v0, p0, LLb/w;->b:I

    .line 36
    .line 37
    const v1, 0x20080004

    .line 38
    .line 39
    .line 40
    or-int/2addr v0, v1

    .line 41
    iput v0, p0, LLb/w;->b:I

    .line 42
    .line 43
    invoke-virtual {p2}, LLb/z;->c()Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-nez v0, :cond_0

    .line 48
    .line 49
    iget p2, p0, LLb/w;->b:I

    .line 50
    .line 51
    const v0, 0x40008010

    .line 52
    .line 53
    .line 54
    or-int/2addr p2, v0

    .line 55
    iput p2, p0, LLb/w;->b:I

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    invoke-virtual {p2}, LLb/z;->d()Z

    .line 59
    .line 60
    .line 61
    move-result p2

    .line 62
    if-eqz p2, :cond_1

    .line 63
    .line 64
    iget p2, p0, LLb/w;->b:I

    .line 65
    .line 66
    const/high16 v0, 0x40000000    # 2.0f

    .line 67
    .line 68
    or-int/2addr p2, v0

    .line 69
    iput p2, p0, LLb/w;->b:I

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_1
    iget p2, p0, LLb/w;->b:I

    .line 73
    .line 74
    or-int/lit16 p2, p2, 0x800

    .line 75
    .line 76
    iput p2, p0, LLb/w;->b:I

    .line 77
    .line 78
    :goto_0
    iput-boolean p3, p0, LLb/w;->h:Z

    .line 79
    .line 80
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-interface {p1}, Ldb/i;->E()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    iput-object p1, p0, LLb/w;->c:Ljava/lang/String;

    .line 89
    .line 90
    return-void
.end method

.method public static m([BLjava/lang/String;)[B
    .locals 1

    .line 1
    invoke-static {}, LNb/b;->f()Ljava/security/MessageDigest;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Ljava/security/MessageDigest;->update([B)V

    .line 6
    .line 7
    .line 8
    sget-object p0, Ljava/nio/charset/StandardCharsets;->US_ASCII:Ljava/nio/charset/Charset;

    .line 9
    .line 10
    invoke-virtual {p1, p0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {v0, p0}, Ljava/security/MessageDigest;->update([B)V

    .line 15
    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    invoke-virtual {v0, p0}, Ljava/security/MessageDigest;->update(B)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/security/MessageDigest;->digest()[B

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method


# virtual methods
.method public a()Z
    .locals 1

    .line 1
    iget-object v0, p0, LLb/w;->a:LLb/z;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/z;->d()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LLb/w;->o:[B

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, LLb/w;->p:[B

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    :goto_0
    return v0
.end method

.method public b(Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;)Z
    .locals 1

    .line 1
    sget-object v0, LLb/w;->z:Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lorg/bouncycastle/asn1/ASN1Primitive;->equals(Lorg/bouncycastle/asn1/ASN1Primitive;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public c([B[B)V
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    iget-object v3, p0, LLb/w;->p:[B

    .line 5
    .line 6
    if-eqz v3, :cond_7

    .line 7
    .line 8
    invoke-static {p2, v2}, LFb/a;->b([BI)I

    .line 9
    .line 10
    .line 11
    move-result v4

    .line 12
    if-ne v4, v1, :cond_6

    .line 13
    .line 14
    invoke-static {v3}, LNb/b;->d([B)Ljava/security/MessageDigest;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    const/16 v5, 0xc

    .line 19
    .line 20
    invoke-static {p2, v5}, LFb/a;->b([BI)I

    .line 21
    .line 22
    .line 23
    move-result v6

    .line 24
    const/4 v7, 0x4

    .line 25
    invoke-virtual {v3, p2, v5, v7}, Ljava/security/MessageDigest;->update([BII)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v3, p1}, Ljava/security/MessageDigest;->digest([B)[B

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    const/16 v3, 0x8

    .line 33
    .line 34
    invoke-static {p1, v3}, Lorg/bouncycastle/util/Arrays;->copyOf([BI)[B

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    sget-object v8, LLb/w;->y:Lorg/slf4j/Logger;

    .line 39
    .line 40
    invoke-interface {v8}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 41
    .line 42
    .line 43
    move-result v9

    .line 44
    if-eqz v9, :cond_0

    .line 45
    .line 46
    new-instance v9, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    .line 50
    .line 51
    const-string v10, "Digest "

    .line 52
    .line 53
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-static {p1}, LNb/e;->e([B)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {v9, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-interface {v8, p1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    new-instance p1, Ljava/lang/StringBuilder;

    .line 71
    .line 72
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 73
    .line 74
    .line 75
    const-string v9, "Truncated "

    .line 76
    .line 77
    invoke-virtual {p1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-static {v5}, LNb/e;->e([B)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v9

    .line 84
    invoke-virtual {p1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-interface {v8, p1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    :cond_0
    iget p1, p0, LLb/w;->b:I

    .line 95
    .line 96
    const/high16 v9, 0x40000000    # 2.0f

    .line 97
    .line 98
    and-int/2addr p1, v9

    .line 99
    if-eqz p1, :cond_1

    .line 100
    .line 101
    const/4 p1, 0x1

    .line 102
    goto :goto_0

    .line 103
    :cond_1
    const/4 p1, 0x0

    .line 104
    :goto_0
    if-eqz p1, :cond_2

    .line 105
    .line 106
    :try_start_0
    iget-object v9, p0, LLb/w;->t:Ljavax/crypto/Cipher;

    .line 107
    .line 108
    invoke-virtual {v9, v5}, Ljavax/crypto/Cipher;->doFinal([B)[B

    .line 109
    .line 110
    .line 111
    move-result-object v5

    .line 112
    invoke-interface {v8}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 113
    .line 114
    .line 115
    move-result v9

    .line 116
    if-eqz v9, :cond_2

    .line 117
    .line 118
    new-instance v9, Ljava/lang/StringBuilder;

    .line 119
    .line 120
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 121
    .line 122
    .line 123
    const-string v10, "Decrypted "

    .line 124
    .line 125
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-static {v5}, LNb/e;->e([B)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v10

    .line 132
    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v9

    .line 139
    invoke-interface {v8, v9}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/security/GeneralSecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 140
    .line 141
    .line 142
    goto :goto_1

    .line 143
    :catch_0
    move-exception p1

    .line 144
    new-instance p2, Ldb/e;

    .line 145
    .line 146
    const-string v0, "Failed to decrypt MIC"

    .line 147
    .line 148
    invoke-direct {p2, v0, p1}, Ldb/e;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 149
    .line 150
    .line 151
    throw p2

    .line 152
    :cond_2
    :goto_1
    iget-object v9, p0, LLb/w;->j:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 153
    .line 154
    invoke-virtual {v9}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 155
    .line 156
    .line 157
    move-result v9

    .line 158
    if-ne v9, v6, :cond_5

    .line 159
    .line 160
    new-array v9, v3, [B

    .line 161
    .line 162
    invoke-static {p2, v7, v9, v2, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 163
    .line 164
    .line 165
    invoke-static {v5, v9}, Ljava/security/MessageDigest;->isEqual([B[B)Z

    .line 166
    .line 167
    .line 168
    move-result p2

    .line 169
    if-nez p2, :cond_4

    .line 170
    .line 171
    invoke-interface {v8}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 172
    .line 173
    .line 174
    move-result p2

    .line 175
    if-eqz p2, :cond_3

    .line 176
    .line 177
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 178
    .line 179
    .line 180
    move-result-object p2

    .line 181
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 182
    .line 183
    .line 184
    move-result-object v3

    .line 185
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    const/4 v4, 0x3

    .line 190
    new-array v4, v4, [Ljava/lang/Object;

    .line 191
    .line 192
    aput-object p2, v4, v2

    .line 193
    .line 194
    aput-object v3, v4, v1

    .line 195
    .line 196
    aput-object p1, v4, v0

    .line 197
    .line 198
    const-string p1, "Seq = %d ver = %d encrypted = %s"

    .line 199
    .line 200
    invoke-static {p1, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object p1

    .line 204
    invoke-interface {v8, p1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 205
    .line 206
    .line 207
    invoke-static {v5}, LNb/e;->e([B)Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object p1

    .line 211
    invoke-static {v9}, LNb/e;->e([B)Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object p2

    .line 215
    new-array v0, v0, [Ljava/lang/Object;

    .line 216
    .line 217
    aput-object p1, v0, v2

    .line 218
    .line 219
    aput-object p2, v0, v1

    .line 220
    .line 221
    const-string p1, "Expected MIC %s != %s"

    .line 222
    .line 223
    invoke-static {p1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object p1

    .line 227
    invoke-interface {v8, p1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 228
    .line 229
    .line 230
    :cond_3
    new-instance p1, Ldb/e;

    .line 231
    .line 232
    const-string p2, "Invalid MIC"

    .line 233
    .line 234
    invoke-direct {p1, p2}, Ldb/e;-><init>(Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    throw p1

    .line 238
    :cond_4
    return-void

    .line 239
    :cond_5
    new-instance p1, Ldb/e;

    .line 240
    .line 241
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 242
    .line 243
    .line 244
    move-result-object p2

    .line 245
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 246
    .line 247
    .line 248
    move-result-object v3

    .line 249
    new-array v0, v0, [Ljava/lang/Object;

    .line 250
    .line 251
    aput-object p2, v0, v2

    .line 252
    .line 253
    aput-object v3, v0, v1

    .line 254
    .line 255
    const-string p2, "Invalid MIC sequence, expect %d have %d"

    .line 256
    .line 257
    invoke-static {p2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object p2

    .line 261
    invoke-direct {p1, p2}, Ldb/e;-><init>(Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    throw p1

    .line 265
    :cond_6
    new-instance p1, LLb/q0;

    .line 266
    .line 267
    const-string p2, "Invalid signature version"

    .line 268
    .line 269
    invoke-direct {p1, p2}, LLb/q0;-><init>(Ljava/lang/String;)V

    .line 270
    .line 271
    .line 272
    throw p1

    .line 273
    :cond_7
    new-instance p1, Ldb/e;

    .line 274
    .line 275
    const-string p2, "Signing is not initialized"

    .line 276
    .line 277
    invoke-direct {p1, p2}, Ldb/e;-><init>(Ljava/lang/String;)V

    .line 278
    .line 279
    .line 280
    throw p1
.end method

.method public d()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public dispose()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LLb/w;->d:Z

    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, LLb/w;->s:Ljavax/crypto/Cipher;

    .line 6
    .line 7
    iput-object v0, p0, LLb/w;->t:Ljavax/crypto/Cipher;

    .line 8
    .line 9
    iput-object v0, p0, LLb/w;->q:[B

    .line 10
    .line 11
    iput-object v0, p0, LLb/w;->r:[B

    .line 12
    .line 13
    iput-object v0, p0, LLb/w;->f:[B

    .line 14
    .line 15
    iput-object v0, p0, LLb/w;->o:[B

    .line 16
    .line 17
    iput-object v0, p0, LLb/w;->p:[B

    .line 18
    .line 19
    iput-object v0, p0, LLb/w;->n:[B

    .line 20
    .line 21
    return-void
.end method

.method public e()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LLb/w;->d:Z

    .line 2
    .line 3
    return v0
.end method

.method public f()[Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    new-array v0, v0, [Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 3
    .line 4
    sget-object v1, LLb/w;->z:Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aput-object v1, v0, v2

    .line 8
    .line 9
    return-object v0
.end method

.method public g(Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LLb/w;->a:LLb/z;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LLb/z;->r(Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public getFlags()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public h()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/w;->g:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public i()[B
    .locals 1

    .line 1
    iget-object v0, p0, LLb/w;->f:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public j([B)[B
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/w;->o:[B

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-object v1, p0, LLb/w;->i:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x4

    .line 12
    new-array v3, v2, [B

    .line 13
    .line 14
    int-to-long v4, v1

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-static {v4, v5, v3, v1}, LFb/a;->g(J[BI)V

    .line 17
    .line 18
    .line 19
    invoke-static {v0}, LNb/b;->d([B)Ljava/security/MessageDigest;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0, v3}, Ljava/security/MessageDigest;->update([B)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, p1}, Ljava/security/MessageDigest;->update([B)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/security/MessageDigest;->digest()[B

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    const/16 v0, 0x8

    .line 34
    .line 35
    new-array v3, v0, [B

    .line 36
    .line 37
    invoke-static {p1, v1, v3, v1, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 38
    .line 39
    .line 40
    sget-object v6, LLb/w;->y:Lorg/slf4j/Logger;

    .line 41
    .line 42
    invoke-interface {v6}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 43
    .line 44
    .line 45
    move-result v7

    .line 46
    if-eqz v7, :cond_0

    .line 47
    .line 48
    new-instance v7, Ljava/lang/StringBuilder;

    .line 49
    .line 50
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 51
    .line 52
    .line 53
    const-string v8, "Digest "

    .line 54
    .line 55
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-static {p1}, LNb/e;->e([B)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {v7, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-interface {v6, p1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    new-instance p1, Ljava/lang/StringBuilder;

    .line 73
    .line 74
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 75
    .line 76
    .line 77
    const-string v7, "Truncated "

    .line 78
    .line 79
    invoke-virtual {p1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-static {v3}, LNb/e;->e([B)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v7

    .line 86
    invoke-virtual {p1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-interface {v6, p1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    :cond_0
    iget p1, p0, LLb/w;->b:I

    .line 97
    .line 98
    const/high16 v7, 0x40000000    # 2.0f

    .line 99
    .line 100
    and-int/2addr p1, v7

    .line 101
    if-eqz p1, :cond_1

    .line 102
    .line 103
    :try_start_0
    iget-object p1, p0, LLb/w;->s:Ljavax/crypto/Cipher;

    .line 104
    .line 105
    invoke-virtual {p1, v3}, Ljavax/crypto/Cipher;->doFinal([B)[B

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    invoke-interface {v6}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 110
    .line 111
    .line 112
    move-result p1

    .line 113
    if-eqz p1, :cond_1

    .line 114
    .line 115
    new-instance p1, Ljava/lang/StringBuilder;

    .line 116
    .line 117
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 118
    .line 119
    .line 120
    const-string v7, "Encrypted "

    .line 121
    .line 122
    invoke-virtual {p1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-static {v3}, LNb/e;->e([B)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v7

    .line 129
    invoke-virtual {p1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    invoke-interface {v6, p1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/security/GeneralSecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 137
    .line 138
    .line 139
    goto :goto_0

    .line 140
    :catch_0
    move-exception p1

    .line 141
    new-instance v0, Ldb/e;

    .line 142
    .line 143
    const-string v1, "Failed to encrypt MIC"

    .line 144
    .line 145
    invoke-direct {v0, v1, p1}, Ldb/e;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 146
    .line 147
    .line 148
    throw v0

    .line 149
    :cond_1
    :goto_0
    const/16 p1, 0x10

    .line 150
    .line 151
    new-array p1, p1, [B

    .line 152
    .line 153
    const-wide/16 v6, 0x1

    .line 154
    .line 155
    invoke-static {v6, v7, p1, v1}, LFb/a;->g(J[BI)V

    .line 156
    .line 157
    .line 158
    invoke-static {v3, v1, p1, v2, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 159
    .line 160
    .line 161
    const/16 v0, 0xc

    .line 162
    .line 163
    invoke-static {v4, v5, p1, v0}, LFb/a;->g(J[BI)V

    .line 164
    .line 165
    .line 166
    return-object p1

    .line 167
    :cond_2
    new-instance p1, Ldb/e;

    .line 168
    .line 169
    const-string v0, "Signing is not initialized"

    .line 170
    .line 171
    invoke-direct {p1, v0}, Ldb/e;-><init>(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    throw p1
.end method

.method public k([BII)[B
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget p2, p0, LLb/w;->k:I

    .line 2
    .line 3
    const/4 p3, 0x1

    .line 4
    if-eq p2, p3, :cond_1

    .line 5
    .line 6
    const/4 p3, 0x2

    .line 7
    if-ne p2, p3, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, p1}, LLb/w;->p([B)[B

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    new-instance p1, LLb/O;

    .line 15
    .line 16
    const-string p2, "Invalid state"

    .line 17
    .line 18
    invoke-direct {p1, p2}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p1

    .line 22
    :cond_1
    invoke-virtual {p0, p1}, LLb/w;->q([B)[B

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public l(LHb/d;)LHb/e;
    .locals 21
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;,
            Ldb/e;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LLb/w;->a:LLb/z;

    .line 4
    .line 5
    instance-of v1, v1, LLb/x;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    new-instance v1, LHb/e;

    .line 10
    .line 11
    iget-object v3, v0, LLb/w;->l:Ldb/d;

    .line 12
    .line 13
    iget-object v5, v0, LLb/w;->m:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v2, v0, LLb/w;->a:LLb/z;

    .line 16
    .line 17
    invoke-virtual {v2}, LLb/z;->h()[B

    .line 18
    .line 19
    .line 20
    move-result-object v6

    .line 21
    iget-object v2, v0, LLb/w;->a:LLb/z;

    .line 22
    .line 23
    invoke-virtual {v2}, LLb/z;->b()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v7

    .line 27
    iget-object v2, v0, LLb/w;->a:LLb/z;

    .line 28
    .line 29
    invoke-virtual {v2}, LLb/z;->o()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v8

    .line 33
    iget-object v9, v0, LLb/w;->c:Ljava/lang/String;

    .line 34
    .line 35
    iget v10, v0, LLb/w;->b:I

    .line 36
    .line 37
    move-object v2, v1

    .line 38
    move-object/from16 v4, p1

    .line 39
    .line 40
    invoke-direct/range {v2 .. v10}, LHb/e;-><init>(Ldb/d;LHb/d;Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 41
    .line 42
    .line 43
    return-object v1

    .line 44
    :cond_0
    new-instance v1, LHb/e;

    .line 45
    .line 46
    iget-object v12, v0, LLb/w;->l:Ldb/d;

    .line 47
    .line 48
    iget-object v14, v0, LLb/w;->m:Ljava/lang/String;

    .line 49
    .line 50
    iget-object v2, v0, LLb/w;->a:LLb/z;

    .line 51
    .line 52
    invoke-virtual {v2}, LLb/z;->d()Z

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    if-eqz v2, :cond_1

    .line 57
    .line 58
    iget-object v2, v0, LLb/w;->l:Ldb/d;

    .line 59
    .line 60
    invoke-interface {v2}, Ldb/d;->b()Ldb/i;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    invoke-interface {v2}, Ldb/i;->j()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    :goto_0
    move-object v15, v2

    .line 69
    goto :goto_1

    .line 70
    :cond_1
    iget-object v2, v0, LLb/w;->a:LLb/z;

    .line 71
    .line 72
    invoke-virtual {v2}, LLb/z;->i()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    goto :goto_0

    .line 77
    :goto_1
    iget-object v2, v0, LLb/w;->a:LLb/z;

    .line 78
    .line 79
    invoke-virtual {v2}, LLb/z;->d()Z

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    if-eqz v2, :cond_2

    .line 84
    .line 85
    const/4 v2, 0x0

    .line 86
    :goto_2
    move-object/from16 v16, v2

    .line 87
    .line 88
    goto :goto_3

    .line 89
    :cond_2
    iget-object v2, v0, LLb/w;->a:LLb/z;

    .line 90
    .line 91
    invoke-virtual {v2}, LLb/z;->b()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    goto :goto_2

    .line 96
    :goto_3
    iget-object v2, v0, LLb/w;->a:LLb/z;

    .line 97
    .line 98
    invoke-virtual {v2}, LLb/z;->d()Z

    .line 99
    .line 100
    .line 101
    move-result v2

    .line 102
    if-eqz v2, :cond_3

    .line 103
    .line 104
    iget-object v2, v0, LLb/w;->l:Ldb/d;

    .line 105
    .line 106
    invoke-interface {v2}, Ldb/d;->b()Ldb/i;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    invoke-interface {v2}, Ldb/i;->D()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v2

    .line 114
    :goto_4
    move-object/from16 v17, v2

    .line 115
    .line 116
    goto :goto_5

    .line 117
    :cond_3
    iget-object v2, v0, LLb/w;->a:LLb/z;

    .line 118
    .line 119
    invoke-virtual {v2}, LLb/z;->o()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    goto :goto_4

    .line 124
    :goto_5
    iget-object v2, v0, LLb/w;->c:Ljava/lang/String;

    .line 125
    .line 126
    iget v3, v0, LLb/w;->b:I

    .line 127
    .line 128
    iget-object v4, v0, LLb/w;->a:LLb/z;

    .line 129
    .line 130
    invoke-virtual {v4}, LLb/z;->d()Z

    .line 131
    .line 132
    .line 133
    move-result v4

    .line 134
    if-nez v4, :cond_5

    .line 135
    .line 136
    iget-object v4, v0, LLb/w;->a:LLb/z;

    .line 137
    .line 138
    invoke-virtual {v4}, LLb/z;->c()Z

    .line 139
    .line 140
    .line 141
    move-result v4

    .line 142
    if-nez v4, :cond_4

    .line 143
    .line 144
    goto :goto_6

    .line 145
    :cond_4
    const/4 v4, 0x0

    .line 146
    const/16 v20, 0x0

    .line 147
    .line 148
    goto :goto_7

    .line 149
    :cond_5
    :goto_6
    const/4 v4, 0x1

    .line 150
    const/16 v20, 0x1

    .line 151
    .line 152
    :goto_7
    move-object v11, v1

    .line 153
    move-object/from16 v13, p1

    .line 154
    .line 155
    move-object/from16 v18, v2

    .line 156
    .line 157
    move/from16 v19, v3

    .line 158
    .line 159
    invoke-direct/range {v11 .. v20}, LHb/e;-><init>(Ldb/d;LHb/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZ)V

    .line 160
    .line 161
    .line 162
    return-object v1
.end method

.method public n()[B
    .locals 1

    .line 1
    iget-object v0, p0, LLb/w;->e:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public o([B)V
    .locals 3

    .line 1
    const-string v0, "session key to client-to-server signing key magic constant"

    .line 2
    .line 3
    invoke-static {p1, v0}, LLb/w;->m([BLjava/lang/String;)[B

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, LLb/w;->o:[B

    .line 8
    .line 9
    const-string v0, "session key to server-to-client signing key magic constant"

    .line 10
    .line 11
    invoke-static {p1, v0}, LLb/w;->m([BLjava/lang/String;)[B

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, LLb/w;->p:[B

    .line 16
    .line 17
    sget-object v0, LLb/w;->y:Lorg/slf4j/Logger;

    .line 18
    .line 19
    invoke-interface {v0}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    new-instance v1, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v2, "Sign key is "

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget-object v2, p0, LLb/w;->o:[B

    .line 36
    .line 37
    invoke-static {v2}, LNb/e;->e([B)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    new-instance v1, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 54
    .line 55
    .line 56
    const-string v2, "Verify key is "

    .line 57
    .line 58
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    iget-object v2, p0, LLb/w;->p:[B

    .line 62
    .line 63
    invoke-static {v2}, LNb/e;->e([B)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    :cond_0
    const-string v1, "session key to client-to-server sealing key magic constant"

    .line 78
    .line 79
    invoke-static {p1, v1}, LLb/w;->m([BLjava/lang/String;)[B

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    iput-object v1, p0, LLb/w;->q:[B

    .line 84
    .line 85
    invoke-static {v1}, LNb/b;->b([B)Ljavax/crypto/Cipher;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    iput-object v1, p0, LLb/w;->s:Ljavax/crypto/Cipher;

    .line 90
    .line 91
    invoke-interface {v0}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    if-eqz v1, :cond_1

    .line 96
    .line 97
    new-instance v1, Ljava/lang/StringBuilder;

    .line 98
    .line 99
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 100
    .line 101
    .line 102
    const-string v2, "Seal key is "

    .line 103
    .line 104
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    iget-object v2, p0, LLb/w;->q:[B

    .line 108
    .line 109
    invoke-static {v2}, LNb/e;->e([B)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    :cond_1
    const-string v1, "session key to server-to-client sealing key magic constant"

    .line 124
    .line 125
    invoke-static {p1, v1}, LLb/w;->m([BLjava/lang/String;)[B

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    iput-object p1, p0, LLb/w;->r:[B

    .line 130
    .line 131
    invoke-static {p1}, LNb/b;->b([B)Ljavax/crypto/Cipher;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    iput-object p1, p0, LLb/w;->t:Ljavax/crypto/Cipher;

    .line 136
    .line 137
    invoke-interface {v0}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 138
    .line 139
    .line 140
    move-result p1

    .line 141
    if-eqz p1, :cond_2

    .line 142
    .line 143
    new-instance p1, Ljava/lang/StringBuilder;

    .line 144
    .line 145
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 146
    .line 147
    .line 148
    const-string v1, "Server seal key is "

    .line 149
    .line 150
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    iget-object v1, p0, LLb/w;->r:[B

    .line 154
    .line 155
    invoke-static {v1}, LNb/e;->e([B)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    invoke-interface {v0, p1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    :cond_2
    return-void
.end method

.method public p([B)[B
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    :try_start_0
    new-instance v0, LHb/d;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LHb/d;-><init>([B)V

    .line 4
    .line 5
    .line 6
    sget-object v1, LLb/w;->y:Lorg/slf4j/Logger;

    .line 7
    .line 8
    invoke-interface {v1}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, LHb/d;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-interface {v1, v2}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-static {p1}, LNb/e;->e([B)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-interface {v1, v2}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catch_0
    move-exception p1

    .line 30
    goto/16 :goto_3

    .line 31
    .line 32
    :catch_1
    move-exception p1

    .line 33
    goto/16 :goto_4

    .line 34
    .line 35
    :cond_0
    :goto_0
    invoke-virtual {v0}, LHb/d;->o()[B

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    iput-object v2, p0, LLb/w;->e:[B

    .line 40
    .line 41
    iget-boolean v2, p0, LLb/w;->h:Z

    .line 42
    .line 43
    const/high16 v3, 0x80000

    .line 44
    .line 45
    if-eqz v2, :cond_4

    .line 46
    .line 47
    iget-object v2, p0, LLb/w;->l:Ldb/d;

    .line 48
    .line 49
    invoke-interface {v2}, Ldb/d;->b()Ldb/i;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-interface {v2}, Ldb/i;->e0()Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-eqz v2, :cond_2

    .line 58
    .line 59
    const/high16 v2, 0x40000000    # 2.0f

    .line 60
    .line 61
    invoke-virtual {v0, v2}, LHb/b;->a(I)Z

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    if-eqz v2, :cond_1

    .line 66
    .line 67
    invoke-virtual {v0, v3}, LHb/b;->a(I)Z

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    if-eqz v2, :cond_1

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_1
    new-instance p1, LLb/q0;

    .line 75
    .line 76
    const-string v0, "Server does not support extended NTLMv2 key exchange"

    .line 77
    .line 78
    invoke-direct {p1, v0}, LLb/q0;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    throw p1

    .line 82
    :cond_2
    :goto_1
    const/high16 v2, 0x20000000

    .line 83
    .line 84
    invoke-virtual {v0, v2}, LHb/b;->a(I)Z

    .line 85
    .line 86
    .line 87
    move-result v2

    .line 88
    if-eqz v2, :cond_3

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_3
    new-instance p1, LLb/q0;

    .line 92
    .line 93
    const-string v0, "Server does not support 128-bit keys"

    .line 94
    .line 95
    invoke-direct {p1, v0}, LLb/q0;-><init>(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    throw p1

    .line 99
    :cond_4
    :goto_2
    iget v2, p0, LLb/w;->b:I

    .line 100
    .line 101
    invoke-virtual {v0}, LHb/b;->b()I

    .line 102
    .line 103
    .line 104
    move-result v4

    .line 105
    and-int/2addr v2, v4

    .line 106
    iput v2, p0, LLb/w;->b:I

    .line 107
    .line 108
    invoke-virtual {p0, v0}, LLb/w;->l(LHb/d;)LHb/e;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    iget-object v2, p0, LLb/w;->n:[B

    .line 113
    .line 114
    invoke-virtual {v0, v2, p1}, LHb/e;->N([B[B)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v0}, LHb/e;->i()[B

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    invoke-interface {v1}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 122
    .line 123
    .line 124
    move-result v4

    .line 125
    if-eqz v4, :cond_5

    .line 126
    .line 127
    invoke-virtual {v0}, LHb/e;->toString()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v4

    .line 131
    invoke-interface {v1, v4}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    invoke-static {p1}, LNb/e;->e([B)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    invoke-interface {v1, p1}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    :cond_5
    invoke-virtual {v0}, LHb/e;->v()[B

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    iput-object p1, p0, LLb/w;->f:[B

    .line 146
    .line 147
    if-eqz p1, :cond_6

    .line 148
    .line 149
    iget p1, p0, LLb/w;->b:I

    .line 150
    .line 151
    and-int/2addr p1, v3

    .line 152
    if-eqz p1, :cond_6

    .line 153
    .line 154
    invoke-virtual {v0}, LHb/e;->v()[B

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    invoke-virtual {p0, p1}, LLb/w;->o([B)V

    .line 159
    .line 160
    .line 161
    :cond_6
    const/4 p1, 0x1

    .line 162
    iput-boolean p1, p0, LLb/w;->d:Z

    .line 163
    .line 164
    iget v0, p0, LLb/w;->k:I

    .line 165
    .line 166
    add-int/2addr v0, p1

    .line 167
    iput v0, p0, LLb/w;->k:I
    :try_end_0
    .catch LLb/O; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 168
    .line 169
    return-object v2

    .line 170
    :goto_3
    new-instance v0, LLb/O;

    .line 171
    .line 172
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    invoke-direct {v0, v1, p1}, LLb/O;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 177
    .line 178
    .line 179
    throw v0

    .line 180
    :goto_4
    throw p1
.end method

.method public q([B)[B
    .locals 4

    .line 1
    new-instance p1, LHb/c;

    .line 2
    .line 3
    iget-object v0, p0, LLb/w;->l:Ldb/d;

    .line 4
    .line 5
    iget v1, p0, LLb/w;->b:I

    .line 6
    .line 7
    iget-object v2, p0, LLb/w;->a:LLb/z;

    .line 8
    .line 9
    invoke-virtual {v2}, LLb/z;->b()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    iget-object v3, p0, LLb/w;->c:Ljava/lang/String;

    .line 14
    .line 15
    invoke-direct {p1, v0, v1, v2, v3}, LHb/c;-><init>(Ldb/d;ILjava/lang/String;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1}, LHb/c;->i()[B

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iput-object v0, p0, LLb/w;->n:[B

    .line 23
    .line 24
    sget-object v1, LLb/w;->y:Lorg/slf4j/Logger;

    .line 25
    .line 26
    invoke-interface {v1}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    invoke-virtual {p1}, LHb/c;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-interface {v1, p1}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-static {v0}, LNb/e;->e([B)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-interface {v1, p1}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    :cond_0
    iget p1, p0, LLb/w;->k:I

    .line 47
    .line 48
    add-int/lit8 p1, p1, 0x1

    .line 49
    .line 50
    iput p1, p0, LLb/w;->k:I

    .line 51
    .line 52
    return-object v0
.end method

.method public r(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LLb/w;->m:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "NtlmContext[auth="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, LLb/w;->a:LLb/z;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ",ntlmsspFlags=0x"

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget v1, p0, LLb/w;->b:I

    .line 22
    .line 23
    const/16 v2, 0x8

    .line 24
    .line 25
    invoke-static {v1, v2}, LNb/e;->c(II)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string v1, ",workstation="

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    iget-object v1, p0, LLb/w;->c:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string v1, ",isEstablished="

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    iget-boolean v1, p0, LLb/w;->d:Z

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    const-string v1, ",state="

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    iget v1, p0, LLb/w;->k:I

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const-string v1, ",serverChallenge="

    .line 63
    .line 64
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    iget-object v1, p0, LLb/w;->e:[B

    .line 72
    .line 73
    const-string v2, "null"

    .line 74
    .line 75
    if-nez v1, :cond_0

    .line 76
    .line 77
    new-instance v1, Ljava/lang/StringBuilder;

    .line 78
    .line 79
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    goto :goto_0

    .line 93
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 94
    .line 95
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    iget-object v0, p0, LLb/w;->e:[B

    .line 102
    .line 103
    invoke-static {v0}, LNb/e;->e([B)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 115
    .line 116
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    const-string v0, ",signingKey="

    .line 123
    .line 124
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    iget-object v1, p0, LLb/w;->f:[B

    .line 132
    .line 133
    if-nez v1, :cond_1

    .line 134
    .line 135
    new-instance v1, Ljava/lang/StringBuilder;

    .line 136
    .line 137
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    goto :goto_1

    .line 151
    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 152
    .line 153
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    iget-object v0, p0, LLb/w;->f:[B

    .line 160
    .line 161
    invoke-static {v0}, LNb/e;->e([B)Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    :goto_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 173
    .line 174
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 178
    .line 179
    .line 180
    const-string v0, "]"

    .line 181
    .line 182
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    return-object v0
.end method
