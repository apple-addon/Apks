.class public LJb/i;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/lang/String; = "HMAC"

.field public static final b:[B

.field public static final c:[B


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "signaturekey\u0000"

    .line 2
    .line 3
    sget-object v1, Ljava/nio/charset/StandardCharsets;->US_ASCII:Ljava/nio/charset/Charset;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, LJb/i;->b:[B

    .line 10
    .line 11
    const/16 v0, 0x10

    .line 12
    .line 13
    new-array v0, v0, [B

    .line 14
    .line 15
    fill-array-data v0, :array_0

    .line 16
    .line 17
    .line 18
    sput-object v0, LJb/i;->c:[B

    .line 19
    .line 20
    return-void

    .line 21
    :array_0
    .array-data 1
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
    .end array-data
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a(ILjava/util/Map;[B)[B
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljavax/security/auth/kerberos/KerberosKey;",
            ">;[B)[B"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LJb/b;
        }
    .end annotation

    .line 1
    const/16 v0, -0x8a

    .line 2
    .line 3
    const-string v1, "Missing key"

    .line 4
    .line 5
    const/16 v2, 0x11

    .line 6
    .line 7
    if-ne p0, v0, :cond_1

    .line 8
    .line 9
    const/16 p0, 0x17

    .line 10
    .line 11
    :try_start_0
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-interface {p1, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Ljavax/security/auth/kerberos/KerberosKey;

    .line 20
    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    invoke-static {v2, p0, p2}, LJb/i;->b(ILjava/security/Key;[B)[B

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0

    .line 28
    :catch_0
    move-exception p0

    .line 29
    goto :goto_2

    .line 30
    :cond_0
    new-instance p0, LJb/b;

    .line 31
    .line 32
    invoke-direct {p0, v1}, LJb/b;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw p0

    .line 36
    :cond_1
    const/16 v0, 0xf

    .line 37
    .line 38
    if-eq p0, v0, :cond_3

    .line 39
    .line 40
    const/16 v3, 0x10

    .line 41
    .line 42
    if-ne p0, v3, :cond_2

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    new-instance p0, LJb/b;

    .line 46
    .line 47
    const-string p1, "Invalid MAC algorithm"

    .line 48
    .line 49
    invoke-direct {p0, p1}, LJb/b;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_3
    :goto_0
    if-ne p0, v0, :cond_4

    .line 54
    .line 55
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-interface {p1, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    check-cast p0, Ljavax/security/auth/kerberos/KerberosKey;

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_4
    const/16 p0, 0x12

    .line 67
    .line 68
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    invoke-interface {p1, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    check-cast p0, Ljavax/security/auth/kerberos/KerberosKey;

    .line 77
    .line 78
    :goto_1
    if-eqz p0, :cond_5

    .line 79
    .line 80
    invoke-static {v2, p0, p2}, LJb/i;->c(ILjavax/security/auth/kerberos/KerberosKey;[B)[B

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    return-object p0

    .line 85
    :cond_5
    new-instance p0, LJb/b;

    .line 86
    .line 87
    invoke-direct {p0, v1}, LJb/b;-><init>(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    throw p0
    :try_end_0
    .catch Ljava/security/GeneralSecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 91
    :goto_2
    new-instance p1, LJb/b;

    .line 92
    .line 93
    const-string p2, "Failed to calculate MAC"

    .line 94
    .line 95
    invoke-direct {p1, p2, p0}, LJb/b;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 96
    .line 97
    .line 98
    throw p1
.end method

.method public static b(ILjava/security/Key;[B)[B
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .line 1
    invoke-static {p0}, LJb/i;->h(I)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const-string v0, "HmacMD5"

    .line 6
    .line 7
    invoke-static {v0}, Ljavax/crypto/Mac;->getInstance(Ljava/lang/String;)Ljavax/crypto/Mac;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "MD5"

    .line 12
    .line 13
    invoke-static {v1}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, p1}, Ljavax/crypto/Mac;->init(Ljava/security/Key;)V

    .line 18
    .line 19
    .line 20
    sget-object p1, LJb/i;->b:[B

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Ljavax/crypto/Mac;->doFinal([B)[B

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    and-int/lit16 v2, p0, 0xff

    .line 27
    .line 28
    int-to-byte v2, v2

    .line 29
    const/4 v3, 0x0

    .line 30
    :try_start_0
    invoke-virtual {v1, v2}, Ljava/security/MessageDigest;->update(B)V

    .line 31
    .line 32
    .line 33
    shr-int/lit8 v2, p0, 0x8

    .line 34
    .line 35
    and-int/lit16 v2, v2, 0xff

    .line 36
    .line 37
    int-to-byte v2, v2

    .line 38
    invoke-virtual {v1, v2}, Ljava/security/MessageDigest;->update(B)V

    .line 39
    .line 40
    .line 41
    shr-int/lit8 v2, p0, 0x10

    .line 42
    .line 43
    and-int/lit16 v2, v2, 0xff

    .line 44
    .line 45
    int-to-byte v2, v2

    .line 46
    invoke-virtual {v1, v2}, Ljava/security/MessageDigest;->update(B)V

    .line 47
    .line 48
    .line 49
    shr-int/lit8 p0, p0, 0x18

    .line 50
    .line 51
    and-int/lit16 p0, p0, 0xff

    .line 52
    .line 53
    int-to-byte p0, p0

    .line 54
    invoke-virtual {v1, p0}, Ljava/security/MessageDigest;->update(B)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1, p2}, Ljava/security/MessageDigest;->digest([B)[B

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    invoke-virtual {v0}, Ljavax/crypto/Mac;->reset()V

    .line 62
    .line 63
    .line 64
    new-instance p2, Ljavax/crypto/spec/SecretKeySpec;

    .line 65
    .line 66
    const-string v1, "HMAC"

    .line 67
    .line 68
    invoke-direct {p2, p1, v1}, Ljavax/crypto/spec/SecretKeySpec;-><init>([BLjava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, p2}, Ljavax/crypto/Mac;->init(Ljava/security/Key;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0, p0}, Ljavax/crypto/Mac;->doFinal([B)[B

    .line 75
    .line 76
    .line 77
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 78
    array-length p2, p1

    .line 79
    invoke-static {p1, v3, p2, v3}, Ljava/util/Arrays;->fill([BIIB)V

    .line 80
    .line 81
    .line 82
    return-object p0

    .line 83
    :catchall_0
    move-exception p0

    .line 84
    array-length p2, p1

    .line 85
    invoke-static {p1, v3, p2, v3}, Ljava/util/Arrays;->fill([BIIB)V

    .line 86
    .line 87
    .line 88
    throw p0
.end method

.method public static c(ILjavax/security/auth/kerberos/KerberosKey;[B)[B
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .line 1
    shr-int/lit8 v0, p0, 0x18

    .line 2
    .line 3
    and-int/lit16 v0, v0, 0xff

    .line 4
    .line 5
    int-to-byte v0, v0

    .line 6
    shr-int/lit8 v1, p0, 0x10

    .line 7
    .line 8
    and-int/lit16 v1, v1, 0xff

    .line 9
    .line 10
    int-to-byte v1, v1

    .line 11
    shr-int/lit8 v2, p0, 0x8

    .line 12
    .line 13
    and-int/lit16 v2, v2, 0xff

    .line 14
    .line 15
    int-to-byte v2, v2

    .line 16
    and-int/lit16 p0, p0, 0xff

    .line 17
    .line 18
    int-to-byte p0, p0

    .line 19
    const/4 v3, 0x5

    .line 20
    new-array v3, v3, [B

    .line 21
    .line 22
    const/4 v4, 0x0

    .line 23
    aput-byte v0, v3, v4

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    aput-byte v1, v3, v0

    .line 27
    .line 28
    const/4 v0, 0x2

    .line 29
    aput-byte v2, v3, v0

    .line 30
    .line 31
    const/4 v0, 0x3

    .line 32
    aput-byte p0, v3, v0

    .line 33
    .line 34
    const/16 p0, -0x67

    .line 35
    .line 36
    const/4 v0, 0x4

    .line 37
    aput-byte p0, v3, v0

    .line 38
    .line 39
    const/16 p0, 0xc

    .line 40
    .line 41
    new-array v0, p0, [B

    .line 42
    .line 43
    invoke-static {p1, v3}, LJb/i;->e(Ljavax/security/auth/kerberos/KerberosKey;[B)[B

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    :try_start_0
    const-string v1, "HmacSHA1"

    .line 48
    .line 49
    invoke-static {v1}, Ljavax/crypto/Mac;->getInstance(Ljava/lang/String;)Ljavax/crypto/Mac;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    new-instance v2, Ljavax/crypto/spec/SecretKeySpec;

    .line 54
    .line 55
    const-string v3, "HMAC"

    .line 56
    .line 57
    invoke-direct {v2, p1, v3}, Ljavax/crypto/spec/SecretKeySpec;-><init>([BLjava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1, v2}, Ljavax/crypto/Mac;->init(Ljava/security/Key;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1, p2}, Ljavax/crypto/Mac;->doFinal([B)[B

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    invoke-static {p2, v4, v0, v4, p0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 68
    .line 69
    .line 70
    array-length p0, p1

    .line 71
    invoke-static {p1, v4, p0, v4}, Ljava/util/Arrays;->fill([BIIB)V

    .line 72
    .line 73
    .line 74
    return-object v0

    .line 75
    :catchall_0
    move-exception p0

    .line 76
    array-length p2, p1

    .line 77
    invoke-static {p1, v4, p2, v4}, Ljava/util/Arrays;->fill([BIIB)V

    .line 78
    .line 79
    .line 80
    throw p0
.end method

.method public static d([B[BII)I
    .locals 6

    .line 1
    array-length v0, p0

    .line 2
    array-length v1, p1

    .line 3
    shl-int/lit8 v2, v0, 0x3

    .line 4
    .line 5
    add-int/lit8 v3, v2, -0x1

    .line 6
    .line 7
    add-int/lit8 v4, v2, 0xd

    .line 8
    .line 9
    div-int v5, p3, v0

    .line 10
    .line 11
    mul-int v4, v4, v5

    .line 12
    .line 13
    add-int/2addr v3, v4

    .line 14
    rem-int v4, p3, v0

    .line 15
    .line 16
    sub-int v4, v0, v4

    .line 17
    .line 18
    shl-int/lit8 v4, v4, 0x3

    .line 19
    .line 20
    add-int/2addr v3, v4

    .line 21
    rem-int/2addr v3, v2

    .line 22
    ushr-int/lit8 v2, v3, 0x3

    .line 23
    .line 24
    and-int/lit8 v3, v3, 0x7

    .line 25
    .line 26
    rem-int/2addr p3, v1

    .line 27
    aget-byte v1, p1, p3

    .line 28
    .line 29
    and-int/lit16 v1, v1, 0xff

    .line 30
    .line 31
    add-int/2addr p2, v1

    .line 32
    add-int/lit8 v1, v0, -0x1

    .line 33
    .line 34
    sub-int/2addr v1, v2

    .line 35
    rem-int/2addr v1, v0

    .line 36
    aget-byte v1, p0, v1

    .line 37
    .line 38
    and-int/lit16 v1, v1, 0xff

    .line 39
    .line 40
    shl-int/lit8 v1, v1, 0x8

    .line 41
    .line 42
    sub-int v2, v0, v2

    .line 43
    .line 44
    rem-int/2addr v2, v0

    .line 45
    aget-byte p0, p0, v2

    .line 46
    .line 47
    and-int/lit16 p0, p0, 0xff

    .line 48
    .line 49
    or-int/2addr p0, v1

    .line 50
    add-int/lit8 v3, v3, 0x1

    .line 51
    .line 52
    ushr-int/2addr p0, v3

    .line 53
    and-int/lit16 p0, p0, 0xff

    .line 54
    .line 55
    add-int/2addr p2, p0

    .line 56
    and-int/lit16 p0, p2, 0xff

    .line 57
    .line 58
    int-to-byte p0, p0

    .line 59
    aput-byte p0, p1, p3

    .line 60
    .line 61
    ushr-int/lit8 p0, p2, 0x8

    .line 62
    .line 63
    return p0
.end method

.method public static e(Ljavax/security/auth/kerberos/KerberosKey;[B)[B
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljavax/security/auth/kerberos/KerberosKey;->getEncoded()[B

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "AES/CBC/NoPadding"

    .line 6
    .line 7
    invoke-static {v0}, Ljavax/crypto/Cipher;->getInstance(Ljava/lang/String;)Ljavax/crypto/Cipher;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Ljavax/crypto/spec/SecretKeySpec;

    .line 12
    .line 13
    const-string v2, "AES"

    .line 14
    .line 15
    invoke-direct {v1, p0, v2}, Ljavax/crypto/spec/SecretKeySpec;-><init>([BLjava/lang/String;)V

    .line 16
    .line 17
    .line 18
    new-instance v2, Ljavax/crypto/spec/IvParameterSpec;

    .line 19
    .line 20
    sget-object v3, LJb/i;->c:[B

    .line 21
    .line 22
    array-length v4, v3

    .line 23
    const/4 v5, 0x0

    .line 24
    invoke-direct {v2, v3, v5, v4}, Ljavax/crypto/spec/IvParameterSpec;-><init>([BII)V

    .line 25
    .line 26
    .line 27
    const/4 v3, 0x1

    .line 28
    invoke-virtual {v0, v3, v1, v2}, Ljavax/crypto/Cipher;->init(ILjava/security/Key;Ljava/security/spec/AlgorithmParameterSpec;)V

    .line 29
    .line 30
    .line 31
    array-length v1, p1

    .line 32
    invoke-virtual {v0}, Ljavax/crypto/Cipher;->getBlockSize()I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eq v1, v2, :cond_0

    .line 37
    .line 38
    invoke-virtual {v0}, Ljavax/crypto/Cipher;->getBlockSize()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    invoke-static {p1, v1}, LJb/i;->f([BI)[B

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    :cond_0
    array-length p0, p0

    .line 47
    new-array v1, p0, [B

    .line 48
    .line 49
    const/4 v2, 0x0

    .line 50
    :goto_0
    if-ge v2, p0, :cond_1

    .line 51
    .line 52
    invoke-virtual {v0, p1}, Ljavax/crypto/Cipher;->doFinal([B)[B

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    sub-int v3, p0, v2

    .line 57
    .line 58
    array-length v4, p1

    .line 59
    invoke-static {v3, v4}, Ljava/lang/Math;->min(II)I

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    invoke-static {p1, v5, v1, v2, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 64
    .line 65
    .line 66
    add-int/2addr v2, v3

    .line 67
    goto :goto_0

    .line 68
    :cond_1
    return-object v1
.end method

.method public static f([BI)[B
    .locals 3

    .line 1
    array-length v0, p0

    .line 2
    invoke-static {p1, v0}, LJb/i;->g(II)I

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    new-array v1, p1, [B

    .line 7
    .line 8
    add-int/lit8 v0, v0, -0x1

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    :goto_0
    if-ltz v0, :cond_0

    .line 12
    .line 13
    invoke-static {p0, v1, v2, v0}, LJb/i;->d([B[BII)I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    add-int/lit8 v0, v0, -0x1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    if-eqz v2, :cond_1

    .line 21
    .line 22
    add-int/lit8 p1, p1, -0x1

    .line 23
    .line 24
    :goto_1
    if-ltz p1, :cond_1

    .line 25
    .line 26
    aget-byte p0, v1, p1

    .line 27
    .line 28
    and-int/lit16 p0, p0, 0xff

    .line 29
    .line 30
    add-int/2addr v2, p0

    .line 31
    and-int/lit16 p0, v2, 0xff

    .line 32
    .line 33
    int-to-byte p0, p0

    .line 34
    aput-byte p0, v1, p1

    .line 35
    .line 36
    ushr-int/lit8 v2, v2, 0x8

    .line 37
    .line 38
    add-int/lit8 p1, p1, -0x1

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    return-object v1
.end method

.method public static g(II)I
    .locals 3

    .line 1
    move v1, p0

    .line 2
    move v0, p1

    .line 3
    :goto_0
    if-eqz v0, :cond_0

    .line 4
    .line 5
    rem-int/2addr v1, v0

    .line 6
    move v2, v1

    .line 7
    move v1, v0

    .line 8
    move v0, v2

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    mul-int p0, p0, p1

    .line 11
    .line 12
    div-int/2addr p0, v1

    .line 13
    return p0
.end method

.method public static h(I)I
    .locals 1

    .line 1
    const/4 v0, 0x3

    .line 2
    if-eq p0, v0, :cond_0

    .line 3
    .line 4
    const/16 v0, 0x9

    .line 5
    .line 6
    if-eq p0, v0, :cond_0

    .line 7
    .line 8
    const/16 v0, 0x17

    .line 9
    .line 10
    if-eq p0, v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/16 p0, 0xd

    .line 14
    .line 15
    :goto_0
    return p0
.end method
