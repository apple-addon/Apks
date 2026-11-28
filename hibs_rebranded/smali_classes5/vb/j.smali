.class public final Lvb/j;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:[B

.field public static final b:[B

.field public static final c:[B

.field public static final d:[B

.field public static final e:[B

.field public static final f:[B

.field public static final g:[B

.field public static final h:[B

.field public static final i:[B

.field public static final j:[B

.field public static final k:[B

.field public static final l:[B


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "SmbSign"

    .line 2
    .line 3
    invoke-static {v0}, Lvb/j;->f(Ljava/lang/String;)[B

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lvb/j;->a:[B

    .line 8
    .line 9
    const-string v0, "SMB2AESCMAC"

    .line 10
    .line 11
    invoke-static {v0}, Lvb/j;->f(Ljava/lang/String;)[B

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lvb/j;->b:[B

    .line 16
    .line 17
    const-string v0, "SMBSigningKey"

    .line 18
    .line 19
    invoke-static {v0}, Lvb/j;->f(Ljava/lang/String;)[B

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sput-object v0, Lvb/j;->c:[B

    .line 24
    .line 25
    const-string v0, "SmbRpc"

    .line 26
    .line 27
    invoke-static {v0}, Lvb/j;->f(Ljava/lang/String;)[B

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sput-object v0, Lvb/j;->d:[B

    .line 32
    .line 33
    const-string v0, "SMB2APP"

    .line 34
    .line 35
    invoke-static {v0}, Lvb/j;->f(Ljava/lang/String;)[B

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    sput-object v0, Lvb/j;->e:[B

    .line 40
    .line 41
    const-string v0, "SMBAppKey"

    .line 42
    .line 43
    invoke-static {v0}, Lvb/j;->f(Ljava/lang/String;)[B

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    sput-object v0, Lvb/j;->f:[B

    .line 48
    .line 49
    const-string v0, "ServerIn "

    .line 50
    .line 51
    invoke-static {v0}, Lvb/j;->f(Ljava/lang/String;)[B

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    sput-object v0, Lvb/j;->g:[B

    .line 56
    .line 57
    const-string v0, "SMB2AESCCM"

    .line 58
    .line 59
    invoke-static {v0}, Lvb/j;->f(Ljava/lang/String;)[B

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    sput-object v1, Lvb/j;->h:[B

    .line 64
    .line 65
    const-string v1, "SMB2C2SCipherKey"

    .line 66
    .line 67
    invoke-static {v1}, Lvb/j;->f(Ljava/lang/String;)[B

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    sput-object v1, Lvb/j;->i:[B

    .line 72
    .line 73
    const-string v1, "ServerOut"

    .line 74
    .line 75
    invoke-static {v1}, Lvb/j;->f(Ljava/lang/String;)[B

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    sput-object v1, Lvb/j;->j:[B

    .line 80
    .line 81
    invoke-static {v0}, Lvb/j;->f(Ljava/lang/String;)[B

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    sput-object v0, Lvb/j;->k:[B

    .line 86
    .line 87
    const-string v0, "SMB2S2CCipherKey"

    .line 88
    .line 89
    invoke-static {v0}, Lvb/j;->f(Ljava/lang/String;)[B

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    sput-object v0, Lvb/j;->l:[B

    .line 94
    .line 95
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

.method public static a([B[B[B)[B
    .locals 5

    .line 1
    new-instance v0, Lorg/bouncycastle/crypto/generators/KDFCounterBytesGenerator;

    .line 2
    .line 3
    new-instance v1, Lorg/bouncycastle/crypto/macs/HMac;

    .line 4
    .line 5
    new-instance v2, Lorg/bouncycastle/crypto/digests/SHA256Digest;

    .line 6
    .line 7
    invoke-direct {v2}, Lorg/bouncycastle/crypto/digests/SHA256Digest;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-direct {v1, v2}, Lorg/bouncycastle/crypto/macs/HMac;-><init>(Lorg/bouncycastle/crypto/Digest;)V

    .line 11
    .line 12
    .line 13
    invoke-direct {v0, v1}, Lorg/bouncycastle/crypto/generators/KDFCounterBytesGenerator;-><init>(Lorg/bouncycastle/crypto/Mac;)V

    .line 14
    .line 15
    .line 16
    array-length v1, p1

    .line 17
    array-length v2, p2

    .line 18
    add-int/2addr v1, v2

    .line 19
    add-int/lit8 v2, v1, 0x5

    .line 20
    .line 21
    new-array v2, v2, [B

    .line 22
    .line 23
    array-length v3, p1

    .line 24
    const/4 v4, 0x0

    .line 25
    invoke-static {p1, v4, v2, v4, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 26
    .line 27
    .line 28
    array-length p1, p1

    .line 29
    add-int/lit8 p1, p1, 0x1

    .line 30
    .line 31
    array-length v3, p2

    .line 32
    invoke-static {p2, v4, v2, p1, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 33
    .line 34
    .line 35
    add-int/lit8 v1, v1, 0x4

    .line 36
    .line 37
    const/16 p1, -0x80

    .line 38
    .line 39
    aput-byte p1, v2, v1

    .line 40
    .line 41
    new-instance p1, Lorg/bouncycastle/crypto/params/KDFCounterParameters;

    .line 42
    .line 43
    const/4 p2, 0x0

    .line 44
    const/16 v1, 0x20

    .line 45
    .line 46
    invoke-direct {p1, p0, p2, v2, v1}, Lorg/bouncycastle/crypto/params/KDFCounterParameters;-><init>([B[B[BI)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, p1}, Lorg/bouncycastle/crypto/generators/KDFCounterBytesGenerator;->init(Lorg/bouncycastle/crypto/DerivationParameters;)V

    .line 50
    .line 51
    .line 52
    const/16 p0, 0x10

    .line 53
    .line 54
    new-array p1, p0, [B

    .line 55
    .line 56
    invoke-virtual {v0, p1, v4, p0}, Lorg/bouncycastle/crypto/generators/KDFCounterBytesGenerator;->generateBytes([BII)I

    .line 57
    .line 58
    .line 59
    return-object p1
.end method

.method public static b(I[B[B)[B
    .locals 2

    .line 1
    const/16 v0, 0x311

    .line 2
    .line 3
    if-ne p0, v0, :cond_0

    .line 4
    .line 5
    sget-object v1, Lvb/j;->l:[B

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget-object v1, Lvb/j;->k:[B

    .line 9
    .line 10
    :goto_0
    if-ne p0, v0, :cond_1

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_1
    sget-object p2, Lvb/j;->j:[B

    .line 14
    .line 15
    :goto_1
    invoke-static {p1, v1, p2}, Lvb/j;->a([B[B[B)[B

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public static c(I[B[B)[B
    .locals 2

    .line 1
    const/16 v0, 0x311

    .line 2
    .line 3
    if-ne p0, v0, :cond_0

    .line 4
    .line 5
    sget-object v1, Lvb/j;->i:[B

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget-object v1, Lvb/j;->h:[B

    .line 9
    .line 10
    :goto_0
    if-ne p0, v0, :cond_1

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_1
    sget-object p2, Lvb/j;->g:[B

    .line 14
    .line 15
    :goto_1
    invoke-static {p1, v1, p2}, Lvb/j;->a([B[B[B)[B

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public static d(I[B[B)[B
    .locals 2

    .line 1
    const/16 v0, 0x311

    .line 2
    .line 3
    if-ne p0, v0, :cond_0

    .line 4
    .line 5
    sget-object v1, Lvb/j;->c:[B

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget-object v1, Lvb/j;->b:[B

    .line 9
    .line 10
    :goto_0
    if-ne p0, v0, :cond_1

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_1
    sget-object p2, Lvb/j;->a:[B

    .line 14
    .line 15
    :goto_1
    invoke-static {p1, v1, p2}, Lvb/j;->a([B[B[B)[B

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public static e(I[B[B)[B
    .locals 2

    .line 1
    const/16 v0, 0x311

    .line 2
    .line 3
    if-ne p0, v0, :cond_0

    .line 4
    .line 5
    sget-object v1, Lvb/j;->f:[B

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget-object v1, Lvb/j;->e:[B

    .line 9
    .line 10
    :goto_0
    if-ne p0, v0, :cond_1

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_1
    sget-object p2, Lvb/j;->d:[B

    .line 14
    .line 15
    :goto_1
    invoke-static {p1, v1, p2}, Lvb/j;->a([B[B[B)[B

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public static f(Ljava/lang/String;)[B
    .locals 3

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, 0x1

    .line 6
    .line 7
    new-array v0, v0, [B

    .line 8
    .line 9
    sget-object v1, Ljava/nio/charset/StandardCharsets;->US_ASCII:Ljava/nio/charset/Charset;

    .line 10
    .line 11
    invoke-virtual {p0, v1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    invoke-static {v1, v2, v0, v2, p0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method
