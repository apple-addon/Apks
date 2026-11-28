.class public final LNb/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static a:Ljava/security/Provider;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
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

.method public static a([B)[B
    .locals 16

    .line 1
    const/4 v0, 0x0

    .line 2
    aget-byte v1, p0, v0

    .line 3
    .line 4
    and-int/lit16 v2, v1, 0xfe

    .line 5
    .line 6
    int-to-byte v2, v2

    .line 7
    const/4 v3, 0x7

    .line 8
    shl-int/2addr v1, v3

    .line 9
    const/4 v4, 0x1

    .line 10
    aget-byte v5, p0, v4

    .line 11
    .line 12
    and-int/lit16 v6, v5, 0xff

    .line 13
    .line 14
    ushr-int/2addr v6, v4

    .line 15
    or-int/2addr v1, v6

    .line 16
    int-to-byte v1, v1

    .line 17
    const/4 v6, 0x6

    .line 18
    shl-int/2addr v5, v6

    .line 19
    const/4 v7, 0x2

    .line 20
    aget-byte v8, p0, v7

    .line 21
    .line 22
    and-int/lit16 v9, v8, 0xff

    .line 23
    .line 24
    ushr-int/2addr v9, v7

    .line 25
    or-int/2addr v5, v9

    .line 26
    int-to-byte v5, v5

    .line 27
    const/4 v9, 0x5

    .line 28
    shl-int/2addr v8, v9

    .line 29
    const/4 v10, 0x3

    .line 30
    aget-byte v11, p0, v10

    .line 31
    .line 32
    and-int/lit16 v12, v11, 0xff

    .line 33
    .line 34
    ushr-int/2addr v12, v10

    .line 35
    or-int/2addr v8, v12

    .line 36
    int-to-byte v8, v8

    .line 37
    const/4 v12, 0x4

    .line 38
    shl-int/2addr v11, v12

    .line 39
    aget-byte v13, p0, v12

    .line 40
    .line 41
    and-int/lit16 v14, v13, 0xff

    .line 42
    .line 43
    ushr-int/2addr v14, v12

    .line 44
    or-int/2addr v11, v14

    .line 45
    int-to-byte v11, v11

    .line 46
    shl-int/2addr v13, v10

    .line 47
    aget-byte v14, p0, v9

    .line 48
    .line 49
    and-int/lit16 v15, v14, 0xff

    .line 50
    .line 51
    ushr-int/2addr v15, v9

    .line 52
    or-int/2addr v13, v15

    .line 53
    int-to-byte v13, v13

    .line 54
    shl-int/2addr v14, v7

    .line 55
    aget-byte v15, p0, v6

    .line 56
    .line 57
    and-int/lit16 v3, v15, 0xff

    .line 58
    .line 59
    ushr-int/2addr v3, v6

    .line 60
    or-int/2addr v3, v14

    .line 61
    int-to-byte v3, v3

    .line 62
    shl-int/lit8 v14, v15, 0x1

    .line 63
    .line 64
    int-to-byte v14, v14

    .line 65
    const/16 v15, 0x8

    .line 66
    .line 67
    new-array v6, v15, [B

    .line 68
    .line 69
    aput-byte v2, v6, v0

    .line 70
    .line 71
    aput-byte v1, v6, v4

    .line 72
    .line 73
    aput-byte v5, v6, v7

    .line 74
    .line 75
    aput-byte v8, v6, v10

    .line 76
    .line 77
    aput-byte v11, v6, v12

    .line 78
    .line 79
    aput-byte v13, v6, v9

    .line 80
    .line 81
    const/4 v1, 0x6

    .line 82
    aput-byte v3, v6, v1

    .line 83
    .line 84
    const/4 v1, 0x7

    .line 85
    aput-byte v14, v6, v1

    .line 86
    .line 87
    :goto_0
    if-ge v0, v15, :cond_0

    .line 88
    .line 89
    aget-byte v1, v6, v0

    .line 90
    .line 91
    xor-int/lit8 v2, v1, 0x1

    .line 92
    .line 93
    invoke-static {v2}, Ljava/lang/Integer;->bitCount(I)I

    .line 94
    .line 95
    .line 96
    move-result v2

    .line 97
    and-int/2addr v2, v4

    .line 98
    xor-int/2addr v1, v2

    .line 99
    int-to-byte v1, v1

    .line 100
    aput-byte v1, v6, v0

    .line 101
    .line 102
    add-int/2addr v0, v4

    .line 103
    goto :goto_0

    .line 104
    :cond_0
    return-object v6
.end method

.method public static b([B)Ljavax/crypto/Cipher;
    .locals 3

    .line 1
    const-string v0, "RC4"

    .line 2
    .line 3
    :try_start_0
    invoke-static {v0}, Ljavax/crypto/Cipher;->getInstance(Ljava/lang/String;)Ljavax/crypto/Cipher;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    new-instance v2, Ljavax/crypto/spec/SecretKeySpec;

    .line 8
    .line 9
    invoke-direct {v2, p0, v0}, Ljavax/crypto/spec/SecretKeySpec;-><init>([BLjava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const/4 p0, 0x1

    .line 13
    invoke-virtual {v1, p0, v2}, Ljavax/crypto/Cipher;->init(ILjava/security/Key;)V
    :try_end_0
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljavax/crypto/NoSuchPaddingException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/security/InvalidKeyException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    .line 15
    .line 16
    return-object v1

    .line 17
    :catch_0
    move-exception p0

    .line 18
    goto :goto_0

    .line 19
    :catch_1
    move-exception p0

    .line 20
    goto :goto_0

    .line 21
    :catch_2
    move-exception p0

    .line 22
    :goto_0
    new-instance v0, Ldb/f;

    .line 23
    .line 24
    invoke-direct {v0, p0}, Ldb/f;-><init>(Ljava/lang/Throwable;)V

    .line 25
    .line 26
    .line 27
    throw v0
.end method

.method public static c([B)Ljavax/crypto/Cipher;
    .locals 3

    .line 1
    array-length v0, p0

    .line 2
    const/4 v1, 0x7

    .line 3
    if-ne v0, v1, :cond_0

    .line 4
    .line 5
    invoke-static {p0}, LNb/b;->a([B)[B

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-static {p0}, LNb/b;->c([B)Ljavax/crypto/Cipher;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    :try_start_0
    const-string v0, "DES/ECB/NoPadding"

    .line 15
    .line 16
    invoke-static {v0}, Ljavax/crypto/Cipher;->getInstance(Ljava/lang/String;)Ljavax/crypto/Cipher;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v1, Ljavax/crypto/spec/SecretKeySpec;

    .line 21
    .line 22
    const-string v2, "DES"

    .line 23
    .line 24
    invoke-direct {v1, p0, v2}, Ljavax/crypto/spec/SecretKeySpec;-><init>([BLjava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const/4 p0, 0x1

    .line 28
    invoke-virtual {v0, p0, v1}, Ljavax/crypto/Cipher;->init(ILjava/security/Key;)V
    :try_end_0
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljavax/crypto/NoSuchPaddingException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/security/InvalidKeyException; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    .line 30
    .line 31
    return-object v0

    .line 32
    :catch_0
    move-exception p0

    .line 33
    goto :goto_0

    .line 34
    :catch_1
    move-exception p0

    .line 35
    goto :goto_0

    .line 36
    :catch_2
    move-exception p0

    .line 37
    :goto_0
    new-instance v0, Ldb/f;

    .line 38
    .line 39
    invoke-direct {v0, p0}, Ldb/f;-><init>(Ljava/lang/Throwable;)V

    .line 40
    .line 41
    .line 42
    throw v0
.end method

.method public static d([B)Ljava/security/MessageDigest;
    .locals 1

    .line 1
    new-instance v0, LNb/d;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LNb/d;-><init>([B)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static e()Ljava/security/MessageDigest;
    .locals 2

    .line 1
    :try_start_0
    const-string v0, "MD4"

    .line 2
    .line 3
    invoke-static {}, LNb/b;->g()Ljava/security/Provider;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0, v1}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;Ljava/security/Provider;)Ljava/security/MessageDigest;

    .line 8
    .line 9
    .line 10
    move-result-object v0
    :try_end_0
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    return-object v0

    .line 12
    :catch_0
    move-exception v0

    .line 13
    new-instance v1, Ldb/f;

    .line 14
    .line 15
    invoke-direct {v1, v0}, Ldb/f;-><init>(Ljava/lang/Throwable;)V

    .line 16
    .line 17
    .line 18
    throw v1
.end method

.method public static f()Ljava/security/MessageDigest;
    .locals 2

    .line 1
    :try_start_0
    const-string v0, "MD5"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    .line 4
    .line 5
    .line 6
    move-result-object v0
    :try_end_0
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return-object v0

    .line 8
    :catch_0
    move-exception v0

    .line 9
    new-instance v1, Ldb/f;

    .line 10
    .line 11
    invoke-direct {v1, v0}, Ldb/f;-><init>(Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    throw v1
.end method

.method public static g()Ljava/security/Provider;
    .locals 1

    .line 1
    sget-object v0, LNb/b;->a:Ljava/security/Provider;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Lorg/bouncycastle/jce/provider/BouncyCastleProvider;

    .line 7
    .line 8
    invoke-direct {v0}, Lorg/bouncycastle/jce/provider/BouncyCastleProvider;-><init>()V

    .line 9
    .line 10
    .line 11
    sput-object v0, LNb/b;->a:Ljava/security/Provider;

    .line 12
    .line 13
    return-object v0
.end method

.method public static h()Ljava/security/MessageDigest;
    .locals 2

    .line 1
    :try_start_0
    const-string v0, "SHA-512"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    .line 4
    .line 5
    .line 6
    move-result-object v0
    :try_end_0
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return-object v0

    .line 8
    :catch_0
    move-exception v0

    .line 9
    new-instance v1, Ldb/f;

    .line 10
    .line 11
    invoke-direct {v1, v0}, Ldb/f;-><init>(Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    throw v1
.end method

.method public static i(Ljava/security/Provider;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/f;
        }
    .end annotation

    .line 1
    sget-object v0, LNb/b;->a:Ljava/security/Provider;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sput-object p0, LNb/b;->a:Ljava/security/Provider;

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance p0, Ldb/f;

    .line 9
    .line 10
    new-instance v0, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    const-string v1, "Provider can\'t be re-initialized. Provider has already been initialized with "

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    sget-object v1, LNb/b;->a:Ljava/security/Provider;

    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/security/Provider;->getInfo()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-direct {p0, v0}, Ldb/f;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw p0
.end method
