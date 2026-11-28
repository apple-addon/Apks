.class public Lcom/hierynomus/ntlm/functions/NtlmFunctions;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field static final LMOWFv1_SECRET:[B

.field public static final UNICODE:Ljava/nio/charset/Charset;


# instance fields
.field private final random:Ljava/util/Random;

.field private final securityProvider:Lcom/hierynomus/security/SecurityProvider;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    new-array v0, v0, [B

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/hierynomus/ntlm/functions/NtlmFunctions;->LMOWFv1_SECRET:[B

    .line 9
    .line 10
    sget-object v0, Lcom/hierynomus/protocol/commons/Charsets;->UTF_16LE:Ljava/nio/charset/Charset;

    .line 11
    .line 12
    sput-object v0, Lcom/hierynomus/ntlm/functions/NtlmFunctions;->UNICODE:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    return-void

    .line 15
    :array_0
    .array-data 1
        0x4bt
        0x47t
        0x53t
        0x21t
        0x40t
        0x23t
        0x24t
        0x25t
    .end array-data
.end method

.method public constructor <init>(Ljava/util/Random;Lcom/hierynomus/security/SecurityProvider;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/hierynomus/ntlm/functions/NtlmFunctions;->random:Ljava/util/Random;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/hierynomus/ntlm/functions/NtlmFunctions;->securityProvider:Lcom/hierynomus/security/SecurityProvider;

    .line 7
    .line 8
    return-void
.end method

.method private getDESCipher([B)Lcom/hierynomus/security/Cipher;
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hierynomus/ntlm/functions/NtlmFunctions;->securityProvider:Lcom/hierynomus/security/SecurityProvider;

    .line 2
    .line 3
    const-string v1, "DES/ECB/NoPadding"

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lcom/hierynomus/security/SecurityProvider;->getCipher(Ljava/lang/String;)Lcom/hierynomus/security/Cipher;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lcom/hierynomus/security/Cipher$CryptMode;->ENCRYPT:Lcom/hierynomus/security/Cipher$CryptMode;

    .line 10
    .line 11
    invoke-static {p1}, Lcom/hierynomus/ntlm/functions/NtlmFunctions;->setupKey([B)[B

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-interface {v0, v1, p1}, Lcom/hierynomus/security/Cipher;->init(Lcom/hierynomus/security/Cipher$CryptMode;[B)V
    :try_end_0
    .catch Lcom/hierynomus/security/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    .line 18
    return-object v0

    .line 19
    :catch_0
    move-exception p1

    .line 20
    new-instance v0, Lcom/hierynomus/ntlm/NtlmException;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lcom/hierynomus/ntlm/NtlmException;-><init>(Ljava/lang/Throwable;)V

    .line 23
    .line 24
    .line 25
    throw v0
.end method

.method private getRC4Cipher([B)Lcom/hierynomus/security/Cipher;
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hierynomus/ntlm/functions/NtlmFunctions;->securityProvider:Lcom/hierynomus/security/SecurityProvider;

    .line 2
    .line 3
    const-string v1, "RC4"

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lcom/hierynomus/security/SecurityProvider;->getCipher(Ljava/lang/String;)Lcom/hierynomus/security/Cipher;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lcom/hierynomus/security/Cipher$CryptMode;->ENCRYPT:Lcom/hierynomus/security/Cipher$CryptMode;

    .line 10
    .line 11
    invoke-interface {v0, v1, p1}, Lcom/hierynomus/security/Cipher;->init(Lcom/hierynomus/security/Cipher$CryptMode;[B)V
    :try_end_0
    .catch Lcom/hierynomus/security/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    .line 13
    .line 14
    return-object v0

    .line 15
    :catch_0
    move-exception p1

    .line 16
    new-instance v0, Lcom/hierynomus/ntlm/NtlmException;

    .line 17
    .line 18
    invoke-direct {v0, p1}, Lcom/hierynomus/ntlm/NtlmException;-><init>(Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    throw v0
.end method

.method private static setupKey([B)[B
    .locals 16

    .line 1
    const/4 v0, 0x0

    .line 2
    aget-byte v1, p0, v0

    .line 3
    .line 4
    const/4 v2, 0x1

    .line 5
    shr-int/lit8 v3, v1, 0x1

    .line 6
    .line 7
    and-int/lit16 v3, v3, 0xff

    .line 8
    .line 9
    int-to-byte v3, v3

    .line 10
    and-int/2addr v1, v2

    .line 11
    const/4 v4, 0x6

    .line 12
    shl-int/2addr v1, v4

    .line 13
    aget-byte v5, p0, v2

    .line 14
    .line 15
    and-int/lit16 v6, v5, 0xff

    .line 16
    .line 17
    const/4 v7, 0x2

    .line 18
    shr-int/2addr v6, v7

    .line 19
    and-int/lit16 v6, v6, 0xff

    .line 20
    .line 21
    or-int/2addr v1, v6

    .line 22
    and-int/lit16 v1, v1, 0xff

    .line 23
    .line 24
    int-to-byte v1, v1

    .line 25
    const/4 v6, 0x3

    .line 26
    and-int/2addr v5, v6

    .line 27
    const/4 v8, 0x5

    .line 28
    shl-int/2addr v5, v8

    .line 29
    aget-byte v9, p0, v7

    .line 30
    .line 31
    and-int/lit16 v10, v9, 0xff

    .line 32
    .line 33
    shr-int/2addr v10, v6

    .line 34
    and-int/lit16 v10, v10, 0xff

    .line 35
    .line 36
    or-int/2addr v5, v10

    .line 37
    and-int/lit16 v5, v5, 0xff

    .line 38
    .line 39
    int-to-byte v5, v5

    .line 40
    const/4 v10, 0x7

    .line 41
    and-int/2addr v9, v10

    .line 42
    const/4 v11, 0x4

    .line 43
    shl-int/2addr v9, v11

    .line 44
    aget-byte v12, p0, v6

    .line 45
    .line 46
    and-int/lit16 v13, v12, 0xff

    .line 47
    .line 48
    shr-int/2addr v13, v11

    .line 49
    and-int/lit16 v13, v13, 0xff

    .line 50
    .line 51
    or-int/2addr v9, v13

    .line 52
    and-int/lit16 v9, v9, 0xff

    .line 53
    .line 54
    int-to-byte v9, v9

    .line 55
    and-int/lit8 v12, v12, 0xf

    .line 56
    .line 57
    shl-int/2addr v12, v6

    .line 58
    aget-byte v13, p0, v11

    .line 59
    .line 60
    and-int/lit16 v14, v13, 0xff

    .line 61
    .line 62
    shr-int/2addr v14, v8

    .line 63
    and-int/lit16 v14, v14, 0xff

    .line 64
    .line 65
    or-int/2addr v12, v14

    .line 66
    and-int/lit16 v12, v12, 0xff

    .line 67
    .line 68
    int-to-byte v12, v12

    .line 69
    and-int/lit8 v13, v13, 0x1f

    .line 70
    .line 71
    shl-int/2addr v13, v7

    .line 72
    aget-byte v14, p0, v8

    .line 73
    .line 74
    and-int/lit16 v15, v14, 0xff

    .line 75
    .line 76
    shr-int/2addr v15, v4

    .line 77
    and-int/lit16 v15, v15, 0xff

    .line 78
    .line 79
    or-int/2addr v13, v15

    .line 80
    and-int/lit16 v13, v13, 0xff

    .line 81
    .line 82
    int-to-byte v13, v13

    .line 83
    and-int/lit8 v14, v14, 0x3f

    .line 84
    .line 85
    shl-int/2addr v14, v2

    .line 86
    aget-byte v15, p0, v4

    .line 87
    .line 88
    and-int/lit16 v4, v15, 0xff

    .line 89
    .line 90
    shr-int/2addr v4, v10

    .line 91
    and-int/lit16 v4, v4, 0xff

    .line 92
    .line 93
    or-int/2addr v4, v14

    .line 94
    and-int/lit16 v4, v4, 0xff

    .line 95
    .line 96
    int-to-byte v4, v4

    .line 97
    and-int/lit8 v14, v15, 0x7f

    .line 98
    .line 99
    int-to-byte v14, v14

    .line 100
    const/16 v15, 0x8

    .line 101
    .line 102
    new-array v10, v15, [B

    .line 103
    .line 104
    aput-byte v3, v10, v0

    .line 105
    .line 106
    aput-byte v1, v10, v2

    .line 107
    .line 108
    aput-byte v5, v10, v7

    .line 109
    .line 110
    aput-byte v9, v10, v6

    .line 111
    .line 112
    aput-byte v12, v10, v11

    .line 113
    .line 114
    aput-byte v13, v10, v8

    .line 115
    .line 116
    const/4 v1, 0x6

    .line 117
    aput-byte v4, v10, v1

    .line 118
    .line 119
    const/4 v1, 0x7

    .line 120
    aput-byte v14, v10, v1

    .line 121
    .line 122
    :goto_0
    if-ge v0, v15, :cond_0

    .line 123
    .line 124
    aget-byte v1, v10, v0

    .line 125
    .line 126
    shl-int/2addr v1, v2

    .line 127
    int-to-byte v1, v1

    .line 128
    aput-byte v1, v10, v0

    .line 129
    .line 130
    add-int/2addr v0, v2

    .line 131
    goto :goto_0

    .line 132
    :cond_0
    return-object v10
.end method

.method public static unicode(Ljava/lang/String;)[B
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    new-array p0, p0, [B

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    sget-object v0, Lcom/hierynomus/ntlm/functions/NtlmFunctions;->UNICODE:Ljava/nio/charset/Charset;

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    :goto_0
    return-object p0
.end method


# virtual methods
.method public LMOWFv1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)[B
    .locals 9

    .line 1
    :try_start_0
    invoke-virtual {p1}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string p2, "US-ASCII"

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    array-length p2, p1

    .line 12
    const/16 p3, 0xe

    .line 13
    .line 14
    if-eq p2, p3, :cond_0

    .line 15
    .line 16
    invoke-static {p1, p3}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    goto :goto_0

    .line 21
    :catch_0
    move-exception p1

    .line 22
    goto :goto_1

    .line 23
    :catch_1
    move-exception p1

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    :goto_0
    const/4 p2, 0x0

    .line 26
    const/4 v0, 0x7

    .line 27
    invoke-static {p1, p2, v0}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    invoke-direct {p0, p2}, Lcom/hierynomus/ntlm/functions/NtlmFunctions;->getDESCipher([B)Lcom/hierynomus/security/Cipher;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    invoke-static {p1, v0, p3}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-direct {p0, p1}, Lcom/hierynomus/ntlm/functions/NtlmFunctions;->getDESCipher([B)Lcom/hierynomus/security/Cipher;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    const/16 p3, 0x10

    .line 44
    .line 45
    new-array v7, p3, [B

    .line 46
    .line 47
    sget-object v8, Lcom/hierynomus/ntlm/functions/NtlmFunctions;->LMOWFv1_SECRET:[B

    .line 48
    .line 49
    array-length v4, v8

    .line 50
    const/4 v6, 0x0

    .line 51
    const/4 v3, 0x0

    .line 52
    move-object v1, p2

    .line 53
    move-object v2, v8

    .line 54
    move-object v5, v7

    .line 55
    invoke-interface/range {v1 .. v6}, Lcom/hierynomus/security/Cipher;->update([BII[BI)I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    invoke-interface {p2, v7, v0}, Lcom/hierynomus/security/Cipher;->doFinal([BI)I

    .line 60
    .line 61
    .line 62
    move-result p2

    .line 63
    add-int/2addr p2, v0

    .line 64
    array-length v3, v8

    .line 65
    const/4 v2, 0x0

    .line 66
    move-object v0, p1

    .line 67
    move-object v1, v8

    .line 68
    move-object v4, v7

    .line 69
    move v5, p2

    .line 70
    invoke-interface/range {v0 .. v5}, Lcom/hierynomus/security/Cipher;->update([BII[BI)I

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    add-int/2addr p2, v0

    .line 75
    invoke-interface {p1, v7, p2}, Lcom/hierynomus/security/Cipher;->doFinal([BI)I

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    add-int/2addr p2, p1

    .line 80
    if-ne p2, p3, :cond_1

    .line 81
    .line 82
    return-object v7

    .line 83
    :cond_1
    new-instance p1, Lcom/hierynomus/ntlm/NtlmException;

    .line 84
    .line 85
    const-string p2, "Incorrect lmHash calculated"

    .line 86
    .line 87
    invoke-direct {p1, p2}, Lcom/hierynomus/ntlm/NtlmException;-><init>(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    throw p1
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lcom/hierynomus/security/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 91
    :goto_1
    new-instance p2, Lcom/hierynomus/ntlm/NtlmException;

    .line 92
    .line 93
    invoke-direct {p2, p1}, Lcom/hierynomus/ntlm/NtlmException;-><init>(Ljava/lang/Throwable;)V

    .line 94
    .line 95
    .line 96
    throw p2
.end method

.method public LMOWFv2(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)[B
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/hierynomus/ntlm/functions/NtlmFunctions;->NTOWFv2(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)[B

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public NTOWFv1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)[B
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/hierynomus/ntlm/functions/NtlmFunctions;->unicode(Ljava/lang/String;)[B

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    :try_start_0
    iget-object p2, p0, Lcom/hierynomus/ntlm/functions/NtlmFunctions;->securityProvider:Lcom/hierynomus/security/SecurityProvider;

    .line 6
    .line 7
    const-string p3, "MD4"

    .line 8
    .line 9
    invoke-interface {p2, p3}, Lcom/hierynomus/security/SecurityProvider;->getDigest(Ljava/lang/String;)Lcom/hierynomus/security/MessageDigest;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-interface {p2, p1}, Lcom/hierynomus/security/MessageDigest;->update([B)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p2}, Lcom/hierynomus/security/MessageDigest;->digest()[B

    .line 17
    .line 18
    .line 19
    move-result-object p1
    :try_end_0
    .catch Lcom/hierynomus/security/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    return-object p1

    .line 21
    :catch_0
    move-exception p1

    .line 22
    new-instance p2, Lcom/hierynomus/ntlm/NtlmException;

    .line 23
    .line 24
    invoke-direct {p2, p1}, Lcom/hierynomus/ntlm/NtlmException;-><init>(Ljava/lang/Throwable;)V

    .line 25
    .line 26
    .line 27
    throw p2
.end method

.method public NTOWFv2(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)[B
    .locals 2

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/hierynomus/ntlm/functions/NtlmFunctions;->NTOWFv1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)[B

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p2}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-static {p2}, Lcom/hierynomus/ntlm/functions/NtlmFunctions;->unicode(Ljava/lang/String;)[B

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-static {p3}, Lcom/hierynomus/ntlm/functions/NtlmFunctions;->unicode(Ljava/lang/String;)[B

    .line 14
    .line 15
    .line 16
    move-result-object p3

    .line 17
    const/4 v0, 0x2

    .line 18
    new-array v0, v0, [[B

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    aput-object p2, v0, v1

    .line 22
    .line 23
    const/4 p2, 0x1

    .line 24
    aput-object p3, v0, p2

    .line 25
    .line 26
    invoke-virtual {p0, p1, v0}, Lcom/hierynomus/ntlm/functions/NtlmFunctions;->hmac_md5([B[[B)[B

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method public encryptRc4([B[B)[B
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/ntlm/NtlmException;
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/hierynomus/ntlm/functions/NtlmFunctions;->getRC4Cipher([B)Lcom/hierynomus/security/Cipher;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    array-length v0, p2

    .line 6
    new-array v6, v0, [B

    .line 7
    .line 8
    :try_start_0
    array-length v3, p2

    .line 9
    const/4 v5, 0x0

    .line 10
    const/4 v2, 0x0

    .line 11
    move-object v0, p1

    .line 12
    move-object v1, p2

    .line 13
    move-object v4, v6

    .line 14
    invoke-interface/range {v0 .. v5}, Lcom/hierynomus/security/Cipher;->update([BII[BI)I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    invoke-interface {p1, v6, p2}, Lcom/hierynomus/security/Cipher;->doFinal([BI)I
    :try_end_0
    .catch Lcom/hierynomus/security/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    .line 21
    return-object v6

    .line 22
    :catch_0
    move-exception p1

    .line 23
    new-instance p2, Lcom/hierynomus/ntlm/NtlmException;

    .line 24
    .line 25
    invoke-direct {p2, p1}, Lcom/hierynomus/ntlm/NtlmException;-><init>(Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    throw p2
.end method

.method public getNTLMv2ClientChallenge([B)[B
    .locals 7

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    new-array v0, v0, [B

    .line 4
    .line 5
    iget-object v1, p0, Lcom/hierynomus/ntlm/functions/NtlmFunctions;->random:Ljava/util/Random;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Ljava/util/Random;->nextBytes([B)V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lcom/hierynomus/msdtyp/MsDataTypes;->nowAsFileTime()J

    .line 11
    .line 12
    .line 13
    move-result-wide v1

    .line 14
    const/4 v3, 0x0

    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    new-array p1, v3, [B

    .line 18
    .line 19
    :cond_0
    new-instance v4, Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;

    .line 20
    .line 21
    sget-object v5, Lcom/hierynomus/protocol/commons/buffer/Endian;->LE:Lcom/hierynomus/protocol/commons/buffer/Endian;

    .line 22
    .line 23
    invoke-direct {v4, v5}, Lcom/hierynomus/protocol/commons/buffer/Buffer$PlainBuffer;-><init>(Lcom/hierynomus/protocol/commons/buffer/Endian;)V

    .line 24
    .line 25
    .line 26
    const/4 v5, 0x1

    .line 27
    invoke-virtual {v4, v5}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putByte(B)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v4, v5}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putByte(B)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v4, v3}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putUInt16(I)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 34
    .line 35
    .line 36
    const-wide/16 v5, 0x0

    .line 37
    .line 38
    invoke-virtual {v4, v5, v6}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putUInt32(J)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v4, v1, v2}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putLong(J)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v4, v0}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putRawBytes([B)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v4, v5, v6}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putUInt32(J)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v4, p1}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putRawBytes([B)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v4, v5, v6}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->putUInt32(J)Lcom/hierynomus/protocol/commons/buffer/Buffer;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v4}, Lcom/hierynomus/protocol/commons/buffer/Buffer;->getCompactData()[B

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    return-object p1
.end method

.method public getNTLMv2Response([B[B[B)[B
    .locals 2

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [[B

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    aput-object p2, v0, v1

    .line 6
    .line 7
    const/4 p2, 0x1

    .line 8
    aput-object p3, v0, p2

    .line 9
    .line 10
    invoke-virtual {p0, p1, v0}, Lcom/hierynomus/ntlm/functions/NtlmFunctions;->hmac_md5([B[[B)[B

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    array-length p2, p1

    .line 15
    array-length v0, p3

    .line 16
    add-int/2addr p2, v0

    .line 17
    new-array p2, p2, [B

    .line 18
    .line 19
    array-length v0, p1

    .line 20
    invoke-static {p1, v1, p2, v1, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 21
    .line 22
    .line 23
    array-length p1, p1

    .line 24
    array-length v0, p3

    .line 25
    invoke-static {p3, v1, p2, p1, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 26
    .line 27
    .line 28
    return-object p2
.end method

.method public varargs hmac_md5([B[[B)[B
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hierynomus/ntlm/functions/NtlmFunctions;->securityProvider:Lcom/hierynomus/security/SecurityProvider;

    .line 2
    .line 3
    const-string v1, "HmacMD5"

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lcom/hierynomus/security/SecurityProvider;->getMac(Ljava/lang/String;)Lcom/hierynomus/security/Mac;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0, p1}, Lcom/hierynomus/security/Mac;->init([B)V

    .line 10
    .line 11
    .line 12
    array-length p1, p2

    .line 13
    const/4 v1, 0x0

    .line 14
    :goto_0
    if-ge v1, p1, :cond_0

    .line 15
    .line 16
    aget-object v2, p2, v1

    .line 17
    .line 18
    invoke-interface {v0, v2}, Lcom/hierynomus/security/Mac;->update([B)V

    .line 19
    .line 20
    .line 21
    add-int/lit8 v1, v1, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catch_0
    move-exception p1

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    invoke-interface {v0}, Lcom/hierynomus/security/Mac;->doFinal()[B

    .line 27
    .line 28
    .line 29
    move-result-object p1
    :try_end_0
    .catch Lcom/hierynomus/security/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    return-object p1

    .line 31
    :goto_1
    new-instance p2, Lcom/hierynomus/ntlm/NtlmException;

    .line 32
    .line 33
    invoke-direct {p2, p1}, Lcom/hierynomus/ntlm/NtlmException;-><init>(Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    throw p2
.end method
